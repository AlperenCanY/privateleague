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
/*    */ 
/*    */ public abstract class GLFWFramebufferSizeCallback
/*    */   extends Callback
/*    */   implements GLFWFramebufferSizeCallbackI
/*    */ {
/*    */   public static GLFWFramebufferSizeCallback create(long functionPointer) {
/* 38 */     GLFWFramebufferSizeCallbackI instance = (GLFWFramebufferSizeCallbackI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof GLFWFramebufferSizeCallback) ? (GLFWFramebufferSizeCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWFramebufferSizeCallback createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWFramebufferSizeCallback create(GLFWFramebufferSizeCallbackI instance) {
/* 52 */     return (instance instanceof GLFWFramebufferSizeCallback) ? (GLFWFramebufferSizeCallback)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWFramebufferSizeCallback() {
/* 58 */     super("(pii)v");
/*    */   }
/*    */   
/*    */   GLFWFramebufferSizeCallback(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWFramebufferSizeCallback set(long window) {
/* 67 */     GLFW.glfwSetFramebufferSizeCallback(window, this);
/* 68 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWFramebufferSizeCallback {
/*    */     private final GLFWFramebufferSizeCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWFramebufferSizeCallbackI delegate) {
/* 76 */       super(functionPointer);
/* 77 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, int width, int height) {
/* 82 */       this.delegate.invoke(window, width, height);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWFramebufferSizeCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */