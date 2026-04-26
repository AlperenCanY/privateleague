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
/*    */ public abstract class GLFWCursorPosCallback
/*    */   extends Callback
/*    */   implements GLFWCursorPosCallbackI
/*    */ {
/*    */   public static GLFWCursorPosCallback create(long functionPointer) {
/* 38 */     GLFWCursorPosCallbackI instance = (GLFWCursorPosCallbackI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof GLFWCursorPosCallback) ? (GLFWCursorPosCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWCursorPosCallback createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWCursorPosCallback create(GLFWCursorPosCallbackI instance) {
/* 52 */     return (instance instanceof GLFWCursorPosCallback) ? (GLFWCursorPosCallback)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWCursorPosCallback() {
/* 58 */     super("(pdd)v");
/*    */   }
/*    */   
/*    */   GLFWCursorPosCallback(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWCursorPosCallback set(long window) {
/* 67 */     GLFW.glfwSetCursorPosCallback(window, this);
/* 68 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWCursorPosCallback {
/*    */     private final GLFWCursorPosCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWCursorPosCallbackI delegate) {
/* 76 */       super(functionPointer);
/* 77 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, double xpos, double ypos) {
/* 82 */       this.delegate.invoke(window, xpos, ypos);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWCursorPosCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */