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
/*    */ public abstract class GLFWJoystickCallback
/*    */   extends Callback
/*    */   implements GLFWJoystickCallbackI
/*    */ {
/*    */   public static GLFWJoystickCallback create(long functionPointer) {
/* 37 */     GLFWJoystickCallbackI instance = (GLFWJoystickCallbackI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof GLFWJoystickCallback) ? (GLFWJoystickCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWJoystickCallback createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWJoystickCallback create(GLFWJoystickCallbackI instance) {
/* 51 */     return (instance instanceof GLFWJoystickCallback) ? (GLFWJoystickCallback)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWJoystickCallback() {
/* 57 */     super("(ii)v");
/*    */   }
/*    */   
/*    */   GLFWJoystickCallback(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWJoystickCallback set() {
/* 66 */     GLFW.glfwSetJoystickCallback(this);
/* 67 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWJoystickCallback {
/*    */     private final GLFWJoystickCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWJoystickCallbackI delegate) {
/* 75 */       super(functionPointer);
/* 76 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(int jid, int event) {
/* 81 */       this.delegate.invoke(jid, event);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWJoystickCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */