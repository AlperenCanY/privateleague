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
/*    */ public abstract class GLFWMouseButtonCallback
/*    */   extends Callback
/*    */   implements GLFWMouseButtonCallbackI
/*    */ {
/*    */   public static GLFWMouseButtonCallback create(long functionPointer) {
/* 37 */     GLFWMouseButtonCallbackI instance = (GLFWMouseButtonCallbackI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof GLFWMouseButtonCallback) ? (GLFWMouseButtonCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWMouseButtonCallback createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWMouseButtonCallback create(GLFWMouseButtonCallbackI instance) {
/* 51 */     return (instance instanceof GLFWMouseButtonCallback) ? (GLFWMouseButtonCallback)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWMouseButtonCallback() {
/* 57 */     super("(piii)v");
/*    */   }
/*    */   
/*    */   GLFWMouseButtonCallback(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWMouseButtonCallback set(long window) {
/* 66 */     GLFW.glfwSetMouseButtonCallback(window, this);
/* 67 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWMouseButtonCallback {
/*    */     private final GLFWMouseButtonCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWMouseButtonCallbackI delegate) {
/* 75 */       super(functionPointer);
/* 76 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, int button, int action, int mods) {
/* 81 */       this.delegate.invoke(window, button, action, mods);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWMouseButtonCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */