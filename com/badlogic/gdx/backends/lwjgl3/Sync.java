/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import org.lwjgl.glfw.GLFW;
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
/*     */ class Sync
/*     */ {
/*     */   private static final long NANOS_IN_SECOND = 1000000000L;
/*  50 */   private long nextFrame = 0L;
/*     */ 
/*     */   
/*     */   private boolean initialised = false;
/*     */ 
/*     */   
/*  56 */   private RunningAvg sleepDurations = new RunningAvg(10);
/*  57 */   private RunningAvg yieldDurations = new RunningAvg(10);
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
/*     */   public void sync(int fps) {
/*  70 */     if (fps <= 0)
/*  71 */       return;  if (!this.initialised) initialise();
/*     */     
/*     */     try {
/*     */       long t0;
/*  75 */       for (t0 = getTime(); this.nextFrame - t0 > this.sleepDurations.avg(); t0 = t1) {
/*  76 */         Thread.sleep(1L); long t1;
/*  77 */         this.sleepDurations.add((t1 = getTime()) - t0);
/*     */       } 
/*     */ 
/*     */       
/*  81 */       this.sleepDurations.dampenForLowResTicker();
/*     */ 
/*     */       
/*  84 */       for (t0 = getTime(); this.nextFrame - t0 > this.yieldDurations.avg(); t0 = t1) {
/*  85 */         Thread.yield(); long t1;
/*  86 */         this.yieldDurations.add((t1 = getTime()) - t0);
/*     */       } 
/*  88 */     } catch (InterruptedException interruptedException) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  93 */     this.nextFrame = Math.max(this.nextFrame + 1000000000L / fps, getTime());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initialise() {
/* 103 */     this.initialised = true;
/*     */     
/* 105 */     this.sleepDurations.init(1000000L);
/* 106 */     this.yieldDurations.init((int)(-(getTime() - getTime()) * 1.333D));
/*     */     
/* 108 */     this.nextFrame = getTime();
/*     */     
/* 110 */     String osName = System.getProperty("os.name");
/*     */     
/* 112 */     if (osName.startsWith("Win")) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 117 */       Thread timerAccuracyThread = new Thread(new Runnable() {
/*     */             public void run() {
/*     */               try {
/* 120 */                 Thread.sleep(Long.MAX_VALUE);
/* 121 */               } catch (Exception exception) {}
/*     */             }
/*     */           });
/*     */       
/* 125 */       timerAccuracyThread.setName("LWJGL3 Timer");
/* 126 */       timerAccuracyThread.setDaemon(true);
/* 127 */       timerAccuracyThread.start();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private long getTime() {
/* 137 */     return (long)(GLFW.glfwGetTime() * 1.0E9D);
/*     */   }
/*     */   
/*     */   private class RunningAvg
/*     */   {
/*     */     private final long[] slots;
/*     */     private int offset;
/*     */     private static final long DAMPEN_THRESHOLD = 10000000L;
/*     */     private static final float DAMPEN_FACTOR = 0.9F;
/*     */     
/*     */     public RunningAvg(int slotCount) {
/* 148 */       this.slots = new long[slotCount];
/* 149 */       this.offset = 0;
/*     */     }
/*     */     
/*     */     public void init(long value) {
/* 153 */       while (this.offset < this.slots.length) {
/* 154 */         this.slots[this.offset++] = value;
/*     */       }
/*     */     }
/*     */     
/*     */     public void add(long value) {
/* 159 */       this.slots[this.offset++ % this.slots.length] = value;
/* 160 */       this.offset %= this.slots.length;
/*     */     }
/*     */     
/*     */     public long avg() {
/* 164 */       long sum = 0L;
/* 165 */       for (int i = 0; i < this.slots.length; i++) {
/* 166 */         sum += this.slots[i];
/*     */       }
/* 168 */       return sum / this.slots.length;
/*     */     }
/*     */     
/*     */     public void dampenForLowResTicker() {
/* 172 */       if (avg() > 10000000L)
/* 173 */         for (int i = 0; i < this.slots.length; i++)
/* 174 */           this.slots[i] = (long)((float)this.slots[i] * 0.9F);  
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Sync.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */