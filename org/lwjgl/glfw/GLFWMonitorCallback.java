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
/*    */ public abstract class GLFWMonitorCallback
/*    */   extends Callback
/*    */   implements GLFWMonitorCallbackI
/*    */ {
/*    */   public static GLFWMonitorCallback create(long functionPointer) {
/* 37 */     GLFWMonitorCallbackI instance = (GLFWMonitorCallbackI)Callback.get(functionPointer);
/* 38 */     return (instance instanceof GLFWMonitorCallback) ? (GLFWMonitorCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWMonitorCallback createSafe(long functionPointer) {
/* 46 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWMonitorCallback create(GLFWMonitorCallbackI instance) {
/* 51 */     return (instance instanceof GLFWMonitorCallback) ? (GLFWMonitorCallback)instance : new Container(instance
/*    */         
/* 53 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWMonitorCallback() {
/* 57 */     super("(pi)v");
/*    */   }
/*    */   
/*    */   GLFWMonitorCallback(long functionPointer) {
/* 61 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWMonitorCallback set() {
/* 66 */     GLFW.glfwSetMonitorCallback(this);
/* 67 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWMonitorCallback {
/*    */     private final GLFWMonitorCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWMonitorCallbackI delegate) {
/* 75 */       super(functionPointer);
/* 76 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long monitor, int event) {
/* 81 */       this.delegate.invoke(monitor, event);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWMonitorCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */