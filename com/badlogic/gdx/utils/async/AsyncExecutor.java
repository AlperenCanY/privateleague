/*    */ package com.badlogic.gdx.utils.async;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Disposable;
/*    */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*    */ import java.util.concurrent.Callable;
/*    */ import java.util.concurrent.ExecutorService;
/*    */ import java.util.concurrent.Executors;
/*    */ import java.util.concurrent.ThreadFactory;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AsyncExecutor
/*    */   implements Disposable
/*    */ {
/*    */   private final ExecutorService executor;
/*    */   
/*    */   public AsyncExecutor(int maxConcurrent) {
/* 37 */     this(maxConcurrent, "AsynchExecutor-Thread");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AsyncExecutor(int maxConcurrent, final String name) {
/* 44 */     this.executor = Executors.newFixedThreadPool(maxConcurrent, new ThreadFactory()
/*    */         {
/*    */           public Thread newThread(Runnable r) {
/* 47 */             Thread thread = new Thread(r, name);
/* 48 */             thread.setDaemon(true);
/* 49 */             return thread;
/*    */           }
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public <T> AsyncResult<T> submit(final AsyncTask<T> task) {
/* 58 */     if (this.executor.isShutdown()) {
/* 59 */       throw new GdxRuntimeException("Cannot run tasks on an executor that has been shutdown (disposed)");
/*    */     }
/* 61 */     return new AsyncResult<>(this.executor.submit(new Callable<T>()
/*    */           {
/*    */             public T call() throws Exception {
/* 64 */               return task.call();
/*    */             }
/*    */           }));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dispose() {
/* 73 */     this.executor.shutdown();
/*    */     try {
/* 75 */       this.executor.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
/* 76 */     } catch (InterruptedException e) {
/* 77 */       throw new GdxRuntimeException("Couldn't shutdown loading thread", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\async\AsyncExecutor.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */