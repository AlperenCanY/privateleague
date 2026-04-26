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
/*    */ public abstract class GLFWCursorEnterCallback
/*    */   extends Callback
/*    */   implements GLFWCursorEnterCallbackI
/*    */ {
/*    */   public static GLFWCursorEnterCallback create(long functionPointer) {
/* 37 */     GLFWCursorEnterCallbackI instance = (GLFWCursorEnterCallbackI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof GLFWCursorEnterCallback) ? (GLFWCursorEnterCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWCursorEnterCallback createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWCursorEnterCallback create(GLFWCursorEnterCallbackI instance) {
/* 51 */     return (instance instanceof GLFWCursorEnterCallback) ? (GLFWCursorEnterCallback)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWCursorEnterCallback() {
/* 57 */     super("(pi)v");
/*    */   }
/*    */   
/*    */   GLFWCursorEnterCallback(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWCursorEnterCallback set(long window) {
/* 66 */     GLFW.glfwSetCursorEnterCallback(window, this);
/* 67 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWCursorEnterCallback {
/*    */     private final GLFWCursorEnterCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWCursorEnterCallbackI delegate) {
/* 75 */       super(functionPointer);
/* 76 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, boolean entered) {
/* 81 */       this.delegate.invoke(window, entered);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWCursorEnterCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */