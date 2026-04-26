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
/*    */ public abstract class ExtentDecommit
/*    */   extends Callback
/*    */   implements ExtentDecommitI
/*    */ {
/*    */   public static ExtentDecommit create(long functionPointer) {
/* 37 */     ExtentDecommitI instance = (ExtentDecommitI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof ExtentDecommit) ? (ExtentDecommit)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static ExtentDecommit createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ExtentDecommit create(ExtentDecommitI instance) {
/* 51 */     return (instance instanceof ExtentDecommit) ? (ExtentDecommit)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected ExtentDecommit() {
/* 57 */     super("(pppppi)B");
/*    */   }
/*    */   
/*    */   ExtentDecommit(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends ExtentDecommit {
/*    */     private final ExtentDecommitI delegate;
/*    */     
/*    */     Container(long functionPointer, ExtentDecommitI delegate) {
/* 69 */       super(functionPointer);
/* 70 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean invoke(long extent_hooks, long addr, long size, long offset, long length, int arena_ind) {
/* 75 */       return this.delegate.invoke(extent_hooks, addr, size, offset, length, arena_ind);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentDecommit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */