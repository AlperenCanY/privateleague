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
/*    */ 
/*    */ 
/*    */ public abstract class ExtentSplit
/*    */   extends Callback
/*    */   implements ExtentSplitI
/*    */ {
/*    */   public static ExtentSplit create(long functionPointer) {
/* 38 */     ExtentSplitI instance = (ExtentSplitI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof ExtentSplit) ? (ExtentSplit)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static ExtentSplit createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ExtentSplit create(ExtentSplitI instance) {
/* 52 */     return (instance instanceof ExtentSplit) ? (ExtentSplit)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected ExtentSplit() {
/* 58 */     super("(pppppBi)B");
/*    */   }
/*    */   
/*    */   ExtentSplit(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends ExtentSplit {
/*    */     private final ExtentSplitI delegate;
/*    */     
/*    */     Container(long functionPointer, ExtentSplitI delegate) {
/* 70 */       super(functionPointer);
/* 71 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean invoke(long extent_hooks, long addr, long size, long size_a, long size_b, boolean committed, int arena_ind) {
/* 76 */       return this.delegate.invoke(extent_hooks, addr, size, size_a, size_b, committed, arena_ind);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentSplit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */