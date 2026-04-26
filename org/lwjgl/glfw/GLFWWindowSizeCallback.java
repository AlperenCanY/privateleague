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
/*    */ public abstract class GLFWWindowSizeCallback
/*    */   extends Callback
/*    */   implements GLFWWindowSizeCallbackI
/*    */ {
/*    */   public static GLFWWindowSizeCallback create(long functionPointer) {
/* 36 */     GLFWWindowSizeCallbackI instance = (GLFWWindowSizeCallbackI)Callback.get(functionPointer);
/* 37 */     return (instance instanceof GLFWWindowSizeCallback) ? (GLFWWindowSizeCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWWindowSizeCallback createSafe(long functionPointer) {
/* 45 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWWindowSizeCallback create(GLFWWindowSizeCallbackI instance) {
/* 50 */     return (instance instanceof GLFWWindowSizeCallback) ? (GLFWWindowSizeCallback)instance : new Container(instance
/*    */         
/* 52 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWWindowSizeCallback() {
/* 56 */     super("(pii)v");
/*    */   }
/*    */   
/*    */   GLFWWindowSizeCallback(long functionPointer) {
/* 60 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWWindowSizeCallback set(long window) {
/* 65 */     GLFW.glfwSetWindowSizeCallback(window, this);
/* 66 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWWindowSizeCallback {
/*    */     private final GLFWWindowSizeCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWWindowSizeCallbackI delegate) {
/* 74 */       super(functionPointer);
/* 75 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, int width, int height) {
/* 80 */       this.delegate.invoke(window, width, height);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWWindowSizeCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */