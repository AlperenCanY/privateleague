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
/*    */ public abstract class ExtentMerge
/*    */   extends Callback
/*    */   implements ExtentMergeI
/*    */ {
/*    */   public static ExtentMerge create(long functionPointer) {
/* 38 */     ExtentMergeI instance = (ExtentMergeI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof ExtentMerge) ? (ExtentMerge)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static ExtentMerge createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ExtentMerge create(ExtentMergeI instance) {
/* 52 */     return (instance instanceof ExtentMerge) ? (ExtentMerge)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected ExtentMerge() {
/* 58 */     super("(pppppBi)B");
/*    */   }
/*    */   
/*    */   ExtentMerge(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends ExtentMerge {
/*    */     private final ExtentMergeI delegate;
/*    */     
/*    */     Container(long functionPointer, ExtentMergeI delegate) {
/* 70 */       super(functionPointer);
/* 71 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean invoke(long extent_hooks, long addr_a, long size_a, long addr_b, long size_b, boolean committed, int arena_ind) {
/* 76 */       return this.delegate.invoke(extent_hooks, addr_a, size_a, addr_b, size_b, committed, arena_ind);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentMerge.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */