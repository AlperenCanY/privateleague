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
/*    */ public abstract class GLFWWindowMaximizeCallback
/*    */   extends Callback
/*    */   implements GLFWWindowMaximizeCallbackI
/*    */ {
/*    */   public static GLFWWindowMaximizeCallback create(long functionPointer) {
/* 37 */     GLFWWindowMaximizeCallbackI instance = (GLFWWindowMaximizeCallbackI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof GLFWWindowMaximizeCallback) ? (GLFWWindowMaximizeCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWWindowMaximizeCallback createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWWindowMaximizeCallback create(GLFWWindowMaximizeCallbackI instance) {
/* 51 */     return (instance instanceof GLFWWindowMaximizeCallback) ? (GLFWWindowMaximizeCallback)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWWindowMaximizeCallback() {
/* 57 */     super("(pi)v");
/*    */   }
/*    */   
/*    */   GLFWWindowMaximizeCallback(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWWindowMaximizeCallback set(long window) {
/* 66 */     GLFW.glfwSetWindowMaximizeCallback(window, this);
/* 67 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWWindowMaximizeCallback {
/*    */     private final GLFWWindowMaximizeCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWWindowMaximizeCallbackI delegate) {
/* 75 */       super(functionPointer);
/* 76 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, boolean maximized) {
/* 81 */       this.delegate.invoke(window, maximized);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWWindowMaximizeCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */