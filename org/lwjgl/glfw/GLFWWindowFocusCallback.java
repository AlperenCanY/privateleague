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
/*    */ public abstract class GLFWWindowFocusCallback
/*    */   extends Callback
/*    */   implements GLFWWindowFocusCallbackI
/*    */ {
/*    */   public static GLFWWindowFocusCallback create(long functionPointer) {
/* 37 */     GLFWWindowFocusCallbackI instance = (GLFWWindowFocusCallbackI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof GLFWWindowFocusCallback) ? (GLFWWindowFocusCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWWindowFocusCallback createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWWindowFocusCallback create(GLFWWindowFocusCallbackI instance) {
/* 51 */     return (instance instanceof GLFWWindowFocusCallback) ? (GLFWWindowFocusCallback)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWWindowFocusCallback() {
/* 57 */     super("(pi)v");
/*    */   }
/*    */   
/*    */   GLFWWindowFocusCallback(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWWindowFocusCallback set(long window) {
/* 66 */     GLFW.glfwSetWindowFocusCallback(window, this);
/* 67 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWWindowFocusCallback {
/*    */     private final GLFWWindowFocusCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWWindowFocusCallbackI delegate) {
/* 75 */       super(functionPointer);
/* 76 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, boolean focused) {
/* 81 */       this.delegate.invoke(window, focused);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWWindowFocusCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */