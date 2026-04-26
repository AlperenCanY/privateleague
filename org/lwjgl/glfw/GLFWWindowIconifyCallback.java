/*    */ package org.lwjgl.glfw;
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
/*    */ public abstract class GLFWWindowIconifyCallback
/*    */   extends Callback
/*    */   implements GLFWWindowIconifyCallbackI
/*    */ {
/*    */   public static GLFWWindowIconifyCallback create(long functionPointer) {
/* 37 */     GLFWWindowIconifyCallbackI instance = (GLFWWindowIconifyCallbackI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof GLFWWindowIconifyCallback) ? (GLFWWindowIconifyCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWWindowIconifyCallback createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWWindowIconifyCallback create(GLFWWindowIconifyCallbackI instance) {
/* 51 */     return (instance instanceof GLFWWindowIconifyCallback) ? (GLFWWindowIconifyCallback)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWWindowIconifyCallback() {
/* 57 */     super("(pi)v");
/*    */   }
/*    */   
/*    */   GLFWWindowIconifyCallback(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWWindowIconifyCallback set(long window) {
/* 66 */     GLFW.glfwSetWindowIconifyCallback(window, this);
/* 67 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWWindowIconifyCallback {
/*    */     private final GLFWWindowIconifyCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWWindowIconifyCallbackI delegate) {
/* 75 */       super(functionPointer);
/* 76 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, boolean iconified) {
/* 81 */       this.delegate.invoke(window, iconified);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWWindowIconifyCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */