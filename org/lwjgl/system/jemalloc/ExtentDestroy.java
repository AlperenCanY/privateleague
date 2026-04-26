/*    */ package org.lwjgl.system.jemalloc;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import org.lwjgl.system.Callback;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ExtentDestroy
/*    */   extends Callback
/*    */   implements ExtentDestroyI
/*    */ {
/*    */   public static ExtentDestroy create(long functionPointer) {
/* 36 */     ExtentDestroyI instance = (ExtentDestroyI)Callback.get(functionPointer);
/* 37 */     return (instance instanceof ExtentDestroy) ? (ExtentDestroy)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static ExtentDestroy createSafe(long functionPointer) {
/* 45 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ExtentDestroy create(ExtentDestroyI instance) {
/* 50 */     return (instance instanceof ExtentDestroy) ? (ExtentDestroy)instance : new Container(instance
/*    */         
/* 52 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected ExtentDestroy() {
/* 56 */     super("(pppBi)B");
/*    */   }
/*    */   
/*    */   ExtentDestroy(long functionPointer) {
/* 60 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends ExtentDestroy {
/*    */     private final ExtentDestroyI delegate;
/*    */     
/*    */     Container(long functionPointer, ExtentDestroyI delegate) {
/* 68 */       super(functionPointer);
/* 69 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean invoke(long extent_hooks, long addr, long size, boolean committed, int arena_ind) {
/* 74 */       return this.delegate.invoke(extent_hooks, addr, size, committed, arena_ind);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentDestroy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */