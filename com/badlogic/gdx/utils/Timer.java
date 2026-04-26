/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Files;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.LifecycleListener;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Timer
/*     */ {
/*  31 */   static final Object threadLock = new Object();
/*     */   
/*     */   static TimerThread thread;
/*     */ 
/*     */   
/*     */   public static Timer instance() {
/*  37 */     synchronized (threadLock) {
/*  38 */       TimerThread thread = thread();
/*  39 */       if (thread.instance == null) thread.instance = new Timer(); 
/*  40 */       return thread.instance;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static TimerThread thread() {
/*  45 */     synchronized (threadLock) {
/*  46 */       if (thread == null || thread.files != Gdx.files) {
/*  47 */         if (thread != null) thread.dispose(); 
/*  48 */         thread = new TimerThread();
/*     */       } 
/*  50 */       return thread;
/*     */     } 
/*     */   }
/*     */   
/*  54 */   final Array<Task> tasks = new Array<>(false, 8);
/*     */   
/*     */   public Timer() {
/*  57 */     start();
/*     */   }
/*     */ 
/*     */   
/*     */   public Task postTask(Task task) {
/*  62 */     return scheduleTask(task, 0.0F, 0.0F, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public Task scheduleTask(Task task, float delaySeconds) {
/*  67 */     return scheduleTask(task, delaySeconds, 0.0F, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public Task scheduleTask(Task task, float delaySeconds, float intervalSeconds) {
/*  72 */     return scheduleTask(task, delaySeconds, intervalSeconds, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Task scheduleTask(Task task, float delaySeconds, float intervalSeconds, int repeatCount) {
/*  78 */     synchronized (threadLock) {
/*  79 */       synchronized (this) {
/*  80 */         synchronized (task) {
/*  81 */           if (task.timer != null) throw new IllegalArgumentException("The same task may not be scheduled twice."); 
/*  82 */           task.timer = this;
/*  83 */           long timeMillis = System.nanoTime() / 1000000L;
/*  84 */           long executeTimeMillis = timeMillis + (long)(delaySeconds * 1000.0F);
/*  85 */           if (thread.pauseTimeMillis > 0L) executeTimeMillis -= timeMillis - thread.pauseTimeMillis; 
/*  86 */           task.executeTimeMillis = executeTimeMillis;
/*  87 */           task.intervalMillis = (long)(intervalSeconds * 1000.0F);
/*  88 */           task.repeatCount = repeatCount;
/*  89 */           this.tasks.add(task);
/*     */         } 
/*     */       } 
/*  92 */       threadLock.notifyAll();
/*     */     } 
/*  94 */     return task;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/*  99 */     synchronized (threadLock) {
/* 100 */       (thread()).instances.removeValue(this, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 106 */     synchronized (threadLock) {
/* 107 */       TimerThread thread = thread();
/* 108 */       Array<Timer> instances = thread.instances;
/* 109 */       if (instances.contains(this, true))
/* 110 */         return;  instances.add(this);
/* 111 */       threadLock.notifyAll();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void clear() {
/* 117 */     for (int i = 0, n = this.tasks.size; i < n; i++) {
/* 118 */       Task task = this.tasks.get(i);
/* 119 */       synchronized (task) {
/* 120 */         task.executeTimeMillis = 0L;
/* 121 */         task.timer = null;
/*     */       } 
/*     */     } 
/* 124 */     this.tasks.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean isEmpty() {
/* 130 */     return (this.tasks.size == 0);
/*     */   }
/*     */   
/*     */   synchronized long update(long timeMillis, long waitMillis) {
/* 134 */     for (int i = 0, n = this.tasks.size; i < n; i++) {
/* 135 */       Task task = this.tasks.get(i);
/* 136 */       synchronized (task) {
/* 137 */         if (task.executeTimeMillis > timeMillis) {
/* 138 */           waitMillis = Math.min(waitMillis, task.executeTimeMillis - timeMillis);
/*     */         } else {
/*     */           
/* 141 */           if (task.repeatCount == 0) {
/* 142 */             task.timer = null;
/* 143 */             this.tasks.removeIndex(i);
/* 144 */             i--;
/* 145 */             n--;
/*     */           } else {
/* 147 */             task.executeTimeMillis = timeMillis + task.intervalMillis;
/* 148 */             waitMillis = Math.min(waitMillis, task.intervalMillis);
/* 149 */             if (task.repeatCount > 0) task.repeatCount--; 
/*     */           } 
/* 151 */           task.app.postRunnable(task);
/*     */         } 
/*     */       } 
/* 154 */     }  return waitMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void delay(long delayMillis) {
/* 159 */     for (int i = 0, n = this.tasks.size; i < n; i++) {
/* 160 */       Task task = this.tasks.get(i);
/* 161 */       synchronized (task) {
/* 162 */         task.executeTimeMillis += delayMillis;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Task post(Task task) {
/* 170 */     return instance().postTask(task);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Task schedule(Task task, float delaySeconds) {
/* 176 */     return instance().scheduleTask(task, delaySeconds);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Task schedule(Task task, float delaySeconds, float intervalSeconds) {
/* 182 */     return instance().scheduleTask(task, delaySeconds, intervalSeconds);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Task schedule(Task task, float delaySeconds, float intervalSeconds, int repeatCount) {
/* 188 */     return instance().scheduleTask(task, delaySeconds, intervalSeconds, repeatCount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static abstract class Task
/*     */     implements Runnable
/*     */   {
/* 200 */     final Application app = Gdx.app; long executeTimeMillis; public Task() {
/* 201 */       if (this.app == null) throw new IllegalStateException("Gdx.app not available."); 
/*     */     }
/*     */     long intervalMillis;
/*     */     int repeatCount;
/*     */     volatile Timer timer;
/*     */     
/*     */     public abstract void run();
/*     */     
/*     */     public void cancel() {
/* 210 */       Timer timer = this.timer;
/* 211 */       if (timer != null) {
/* 212 */         synchronized (timer) {
/* 213 */           synchronized (this) {
/* 214 */             this.executeTimeMillis = 0L;
/* 215 */             this.timer = null;
/* 216 */             timer.tasks.removeValue(this, true);
/*     */           } 
/*     */         } 
/*     */       } else {
/* 220 */         synchronized (this) {
/* 221 */           this.executeTimeMillis = 0L;
/* 222 */           this.timer = null;
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isScheduled() {
/* 238 */       return (this.timer != null);
/*     */     }
/*     */ 
/*     */     
/*     */     public synchronized long getExecuteTimeMillis() {
/* 243 */       return this.executeTimeMillis;
/*     */     }
/*     */   }
/*     */   
/*     */   static class TimerThread
/*     */     implements Runnable, LifecycleListener
/*     */   {
/*     */     final Files files;
/*     */     final Application app;
/* 252 */     final Array<Timer> instances = new Array<>(1);
/*     */     Timer instance;
/*     */     long pauseTimeMillis;
/*     */     
/*     */     public TimerThread() {
/* 257 */       this.files = Gdx.files;
/* 258 */       this.app = Gdx.app;
/* 259 */       this.app.addLifecycleListener(this);
/* 260 */       resume();
/*     */       
/* 262 */       Thread thread = new Thread(this, "Timer");
/* 263 */       thread.setDaemon(true);
/* 264 */       thread.start();
/*     */     }
/*     */     
/*     */     public void run() {
/*     */       while (true) {
/* 269 */         synchronized (Timer.threadLock) {
/* 270 */           if (Timer.thread != this || this.files != Gdx.files)
/*     */             break; 
/* 272 */           long waitMillis = 5000L;
/* 273 */           if (this.pauseTimeMillis == 0L) {
/* 274 */             long timeMillis = System.nanoTime() / 1000000L;
/* 275 */             for (int i = 0, n = this.instances.size; i < n; i++) {
/*     */               try {
/* 277 */                 waitMillis = ((Timer)this.instances.get(i)).update(timeMillis, waitMillis);
/* 278 */               } catch (Throwable ex) {
/* 279 */                 throw new GdxRuntimeException("Task failed: " + ((Timer)this.instances.get(i)).getClass().getName(), ex);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           
/* 284 */           if (Timer.thread != this || this.files != Gdx.files)
/*     */             break; 
/*     */           try {
/* 287 */             if (waitMillis > 0L) Timer.threadLock.wait(waitMillis); 
/* 288 */           } catch (InterruptedException interruptedException) {}
/*     */         } 
/*     */       } 
/*     */       
/* 292 */       dispose();
/*     */     }
/*     */     
/*     */     public void resume() {
/* 296 */       synchronized (Timer.threadLock) {
/* 297 */         long delayMillis = System.nanoTime() / 1000000L - this.pauseTimeMillis;
/* 298 */         for (int i = 0, n = this.instances.size; i < n; i++)
/* 299 */           ((Timer)this.instances.get(i)).delay(delayMillis); 
/* 300 */         this.pauseTimeMillis = 0L;
/* 301 */         Timer.threadLock.notifyAll();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void pause() {
/* 306 */       synchronized (Timer.threadLock) {
/* 307 */         this.pauseTimeMillis = System.nanoTime() / 1000000L;
/* 308 */         Timer.threadLock.notifyAll();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void dispose() {
/* 313 */       synchronized (Timer.threadLock) {
/* 314 */         if (Timer.thread == this) Timer.thread = null; 
/* 315 */         this.instances.clear();
/* 316 */         Timer.threadLock.notifyAll();
/*     */       } 
/* 318 */       this.app.removeLifecycleListener(this);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Timer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */