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
/*    */ public abstract class GLFWWindowCloseCallback
/*    */   extends Callback
/*    */   implements GLFWWindowCloseCallbackI
/*    */ {
/*    */   public static GLFWWindowCloseCallback create(long functionPointer) {
/* 36 */     GLFWWindowCloseCallbackI instance = (GLFWWindowCloseCallbackI)Callback.get(functionPointer);
/* 37 */     return (instance instanceof GLFWWindowCloseCallback) ? (GLFWWindowCloseCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWWindowCloseCallback createSafe(long functionPointer) {
/* 45 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWWindowCloseCallback create(GLFWWindowCloseCallbackI instance) {
/* 50 */     return (instance instanceof GLFWWindowCloseCallback) ? (GLFWWindowCloseCallback)instance : new Container(instance
/*    */         
/* 52 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWWindowCloseCallback() {
/* 56 */     super("(p)v");
/*    */   }
/*    */   
/*    */   GLFWWindowCloseCallback(long functionPointer) {
/* 60 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWWindowCloseCallback set(long window) {
/* 65 */     GLFW.glfwSetWindowCloseCallback(window, this);
/* 66 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWWindowCloseCallback {
/*    */     private final GLFWWindowCloseCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWWindowCloseCallbackI delegate) {
/* 74 */       super(functionPointer);
/* 75 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window) {
/* 80 */       this.delegate.invoke(window);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWWindowCloseCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */