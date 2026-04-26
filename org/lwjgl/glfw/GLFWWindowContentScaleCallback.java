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
/*    */ public abstract class GLFWWindowContentScaleCallback
/*    */   extends Callback
/*    */   implements GLFWWindowContentScaleCallbackI
/*    */ {
/*    */   public static GLFWWindowContentScaleCallback create(long functionPointer) {
/* 38 */     GLFWWindowContentScaleCallbackI instance = (GLFWWindowContentScaleCallbackI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof GLFWWindowContentScaleCallback) ? (GLFWWindowContentScaleCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWWindowContentScaleCallback createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWWindowContentScaleCallback create(GLFWWindowContentScaleCallbackI instance) {
/* 52 */     return (instance instanceof GLFWWindowContentScaleCallback) ? (GLFWWindowContentScaleCallback)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWWindowContentScaleCallback() {
/* 58 */     super("(pff)v");
/*    */   }
/*    */   
/*    */   GLFWWindowContentScaleCallback(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWWindowContentScaleCallback set(long window) {
/* 67 */     GLFW.glfwSetWindowContentScaleCallback(window, this);
/* 68 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWWindowContentScaleCallback {
/*    */     private final GLFWWindowContentScaleCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWWindowContentScaleCallbackI delegate) {
/* 76 */       super(functionPointer);
/* 77 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, float xscale, float yscale) {
/* 82 */       this.delegate.invoke(window, xscale, yscale);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWWindowContentScaleCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */