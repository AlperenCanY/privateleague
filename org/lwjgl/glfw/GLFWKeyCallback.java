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
/*    */ public abstract class GLFWKeyCallback
/*    */   extends Callback
/*    */   implements GLFWKeyCallbackI
/*    */ {
/*    */   public static GLFWKeyCallback create(long functionPointer) {
/* 38 */     GLFWKeyCallbackI instance = (GLFWKeyCallbackI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof GLFWKeyCallback) ? (GLFWKeyCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWKeyCallback createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWKeyCallback create(GLFWKeyCallbackI instance) {
/* 52 */     return (instance instanceof GLFWKeyCallback) ? (GLFWKeyCallback)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWKeyCallback() {
/* 58 */     super("(piiii)v");
/*    */   }
/*    */   
/*    */   GLFWKeyCallback(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWKeyCallback set(long window) {
/* 67 */     GLFW.glfwSetKeyCallback(window, this);
/* 68 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWKeyCallback {
/*    */     private final GLFWKeyCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWKeyCallbackI delegate) {
/* 76 */       super(functionPointer);
/* 77 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, int key, int scancode, int action, int mods) {
/* 82 */       this.delegate.invoke(window, key, scancode, action, mods);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWKeyCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */