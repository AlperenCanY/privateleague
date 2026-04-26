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
/*    */ public abstract class ExtentCommit
/*    */   extends Callback
/*    */   implements ExtentCommitI
/*    */ {
/*    */   public static ExtentCommit create(long functionPointer) {
/* 37 */     ExtentCommitI instance = (ExtentCommitI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof ExtentCommit) ? (ExtentCommit)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static ExtentCommit createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ExtentCommit create(ExtentCommitI instance) {
/* 51 */     return (instance instanceof ExtentCommit) ? (ExtentCommit)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected ExtentCommit() {
/* 57 */     super("(pppppi)B");
/*    */   }
/*    */   
/*    */   ExtentCommit(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends ExtentCommit {
/*    */     private final ExtentCommitI delegate;
/*    */     
/*    */     Container(long functionPointer, ExtentCommitI delegate) {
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentCommit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */