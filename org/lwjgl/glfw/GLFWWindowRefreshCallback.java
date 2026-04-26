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
/*    */ public abstract class GLFWWindowRefreshCallback
/*    */   extends Callback
/*    */   implements GLFWWindowRefreshCallbackI
/*    */ {
/*    */   public static GLFWWindowRefreshCallback create(long functionPointer) {
/* 36 */     GLFWWindowRefreshCallbackI instance = (GLFWWindowRefreshCallbackI)Callback.get(functionPointer);
/* 37 */     return (instance instanceof GLFWWindowRefreshCallback) ? (GLFWWindowRefreshCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWWindowRefreshCallback createSafe(long functionPointer) {
/* 45 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWWindowRefreshCallback create(GLFWWindowRefreshCallbackI instance) {
/* 50 */     return (instance instanceof GLFWWindowRefreshCallback) ? (GLFWWindowRefreshCallback)instance : new Container(instance
/*    */         
/* 52 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWWindowRefreshCallback() {
/* 56 */     super("(p)v");
/*    */   }
/*    */   
/*    */   GLFWWindowRefreshCallback(long functionPointer) {
/* 60 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWWindowRefreshCallback set(long window) {
/* 65 */     GLFW.glfwSetWindowRefreshCallback(window, this);
/* 66 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWWindowRefreshCallback {
/*    */     private final GLFWWindowRefreshCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWWindowRefreshCallbackI delegate) {
/* 74 */       super(functionPointer);
/* 75 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window) {
/* 80 */       this.delegate.invoke(window);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWWindowRefreshCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */