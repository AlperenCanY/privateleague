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
/*    */ public abstract class GLFWWindowPosCallback
/*    */   extends Callback
/*    */   implements GLFWWindowPosCallbackI
/*    */ {
/*    */   public static GLFWWindowPosCallback create(long functionPointer) {
/* 38 */     GLFWWindowPosCallbackI instance = (GLFWWindowPosCallbackI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof GLFWWindowPosCallback) ? (GLFWWindowPosCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWWindowPosCallback createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWWindowPosCallback create(GLFWWindowPosCallbackI instance) {
/* 52 */     return (instance instanceof GLFWWindowPosCallback) ? (GLFWWindowPosCallback)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWWindowPosCallback() {
/* 58 */     super("(pii)v");
/*    */   }
/*    */   
/*    */   GLFWWindowPosCallback(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWWindowPosCallback set(long window) {
/* 67 */     GLFW.glfwSetWindowPosCallback(window, this);
/* 68 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWWindowPosCallback {
/*    */     private final GLFWWindowPosCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWWindowPosCallbackI delegate) {
/* 76 */       super(functionPointer);
/* 77 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, int xpos, int ypos) {
/* 82 */       this.delegate.invoke(window, xpos, ypos);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWWindowPosCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */