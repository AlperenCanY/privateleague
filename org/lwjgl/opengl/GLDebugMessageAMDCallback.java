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
/*    */ public abstract class GLDebugMessageAMDCallback
/*    */   extends Callback
/*    */   implements GLDebugMessageAMDCallbackI
/*    */ {
/*    */   public static GLDebugMessageAMDCallback create(long functionPointer) {
/* 37 */     GLDebugMessageAMDCallbackI instance = (GLDebugMessageAMDCallbackI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof GLDebugMessageAMDCallback) ? (GLDebugMessageAMDCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLDebugMessageAMDCallback createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLDebugMessageAMDCallback create(GLDebugMessageAMDCallbackI instance) {
/* 51 */     return (instance instanceof GLDebugMessageAMDCallback) ? (GLDebugMessageAMDCallback)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLDebugMessageAMDCallback() {
/* 57 */     super(SIGNATURE);
/*    */   }
/*    */   
/*    */   GLDebugMessageAMDCallback(long functionPointer) {
/* 61 */     super(functionPointer);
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
/* 75 */     return MemoryUtil.memUTF8(MemoryUtil.memByteBuffer(message, length));
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLDebugMessageAMDCallback {
/*    */     private final GLDebugMessageAMDCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLDebugMessageAMDCallbackI delegate) {
/* 83 */       super(functionPointer);
/* 84 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(int id, int category, int severity, int length, long message, long userParam) {
/* 89 */       this.delegate.invoke(id, category, severity, length, message, userParam);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLDebugMessageAMDCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */