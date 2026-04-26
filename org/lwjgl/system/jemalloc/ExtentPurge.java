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
/*    */ public abstract class ExtentPurge
/*    */   extends Callback
/*    */   implements ExtentPurgeI
/*    */ {
/*    */   public static ExtentPurge create(long functionPointer) {
/* 37 */     ExtentPurgeI instance = (ExtentPurgeI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof ExtentPurge) ? (ExtentPurge)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static ExtentPurge createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ExtentPurge create(ExtentPurgeI instance) {
/* 51 */     return (instance instanceof ExtentPurge) ? (ExtentPurge)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected ExtentPurge() {
/* 57 */     super("(pppppi)B");
/*    */   }
/*    */   
/*    */   ExtentPurge(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends ExtentPurge {
/*    */     private final ExtentPurgeI delegate;
/*    */     
/*    */     Container(long functionPointer, ExtentPurgeI delegate) {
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentPurge.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */