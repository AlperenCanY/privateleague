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
/*    */ public abstract class GLFWScrollCallback
/*    */   extends Callback
/*    */   implements GLFWScrollCallbackI
/*    */ {
/*    */   public static GLFWScrollCallback create(long functionPointer) {
/* 38 */     GLFWScrollCallbackI instance = (GLFWScrollCallbackI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof GLFWScrollCallback) ? (GLFWScrollCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWScrollCallback createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWScrollCallback create(GLFWScrollCallbackI instance) {
/* 52 */     return (instance instanceof GLFWScrollCallback) ? (GLFWScrollCallback)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWScrollCallback() {
/* 58 */     super("(pdd)v");
/*    */   }
/*    */   
/*    */   GLFWScrollCallback(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWScrollCallback set(long window) {
/* 67 */     GLFW.glfwSetScrollCallback(window, this);
/* 68 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWScrollCallback {
/*    */     private final GLFWScrollCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWScrollCallbackI delegate) {
/* 76 */       super(functionPointer);
/* 77 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, double xoffset, double yoffset) {
/* 82 */       this.delegate.invoke(window, xoffset, yoffset);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWScrollCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */