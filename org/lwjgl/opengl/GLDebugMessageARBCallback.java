/*    */ package org.lwjgl.opengl;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class GLDebugMessageARBCallback
/*    */   extends Callback
/*    */   implements GLDebugMessageARBCallbackI
/*    */ {
/*    */   public static GLDebugMessageARBCallback create(long functionPointer) {
/* 38 */     GLDebugMessageARBCallbackI instance = (GLDebugMessageARBCallbackI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof GLDebugMessageARBCallback) ? (GLDebugMessageARBCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLDebugMessageARBCallback createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLDebugMessageARBCallback create(GLDebugMessageARBCallbackI instance) {
/* 52 */     return (instance instanceof GLDebugMessageARBCallback) ? (GLDebugMessageARBCallback)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLDebugMessageARBCallback() {
/* 58 */     super(SIGNATURE);
/*    */   }
/*    */   
/*    */   GLDebugMessageARBCallback(long functionPointer) {
/* 62 */     super(functionPointer);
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
/*    */   
/*    */   public static String getMessage(int length, long message) {
/* 76 */     return MemoryUtil.memUTF8(MemoryUtil.memByteBuffer(message, length));
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLDebugMessageARBCallback {
/*    */     private final GLDebugMessageARBCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLDebugMessageARBCallbackI delegate) {
/* 84 */       super(functionPointer);
/* 85 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(int source, int type, int id, int severity, int length, long message, long userParam) {
/* 90 */       this.delegate.invoke(source, type, id, severity, length, message, userParam);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLDebugMessageARBCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */