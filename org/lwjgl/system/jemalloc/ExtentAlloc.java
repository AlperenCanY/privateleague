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
/*    */ public abstract class ExtentAlloc
/*    */   extends Callback
/*    */   implements ExtentAllocI
/*    */ {
/*    */   public static ExtentAlloc create(long functionPointer) {
/* 38 */     ExtentAllocI instance = (ExtentAllocI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof ExtentAlloc) ? (ExtentAlloc)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static ExtentAlloc createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ExtentAlloc create(ExtentAllocI instance) {
/* 52 */     return (instance instanceof ExtentAlloc) ? (ExtentAlloc)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected ExtentAlloc() {
/* 58 */     super("(ppppppi)p");
/*    */   }
/*    */   
/*    */   ExtentAlloc(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends ExtentAlloc {
/*    */     private final ExtentAllocI delegate;
/*    */     
/*    */     Container(long functionPointer, ExtentAllocI delegate) {
/* 70 */       super(functionPointer);
/* 71 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public long invoke(long extent_hooks, long new_addr, long size, long alignment, long zero, long commit, int arena_ind) {
/* 76 */       return this.delegate.invoke(extent_hooks, new_addr, size, alignment, zero, commit, arena_ind);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentAlloc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */