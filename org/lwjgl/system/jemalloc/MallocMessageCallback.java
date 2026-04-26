/*    */ package org.lwjgl.system.jemalloc;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import org.lwjgl.system.Callback;
/*    */ import org.lwjgl.system.MemoryUtil;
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
/*    */ public abstract class MallocMessageCallback
/*    */   extends Callback
/*    */   implements MallocMessageCallbackI
/*    */ {
/*    */   public static MallocMessageCallback create(long functionPointer) {
/* 33 */     MallocMessageCallbackI instance = (MallocMessageCallbackI)Callback.get(functionPointer);
/* 34 */     return (instance instanceof MallocMessageCallback) ? (MallocMessageCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static MallocMessageCallback createSafe(long functionPointer) {
/* 42 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static MallocMessageCallback create(MallocMessageCallbackI instance) {
/* 47 */     return (instance instanceof MallocMessageCallback) ? (MallocMessageCallback)instance : new Container(instance
/*    */         
/* 49 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected MallocMessageCallback() {
/* 53 */     super("(pp)v");
/*    */   }
/*    */   
/*    */   MallocMessageCallback(long functionPointer) {
/* 57 */     super(functionPointer);
/*    */   }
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
/*    */   public static String getMessage(long s) {
/* 70 */     return MemoryUtil.memASCII(s);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends MallocMessageCallback {
/*    */     private final MallocMessageCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, MallocMessageCallbackI delegate) {
/* 78 */       super(functionPointer);
/* 79 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long cbopaque, long s) {
/* 84 */       this.delegate.invoke(cbopaque, s);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\MallocMessageCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */