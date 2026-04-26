/*    */ package org.lwjgl.glfw;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import org.lwjgl.system.Callback;
/*    */ import org.lwjgl.system.MemoryUtil;
/*    */ import org.lwjgl.system.Pointer;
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
/*    */ public abstract class GLFWDropCallback
/*    */   extends Callback
/*    */   implements GLFWDropCallbackI
/*    */ {
/*    */   public static GLFWDropCallback create(long functionPointer) {
/* 38 */     GLFWDropCallbackI instance = (GLFWDropCallbackI)Callback.get(functionPointer);
/* 39 */     return (instance instanceof GLFWDropCallback) ? (GLFWDropCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWDropCallback createSafe(long functionPointer) {
/* 47 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWDropCallback create(GLFWDropCallbackI instance) {
/* 52 */     return (instance instanceof GLFWDropCallback) ? (GLFWDropCallback)instance : new Container(instance
/*    */         
/* 54 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWDropCallback() {
/* 58 */     super("(pip)v");
/*    */   }
/*    */   
/*    */   GLFWDropCallback(long functionPointer) {
/* 62 */     super(functionPointer);
/*    */   }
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
/*    */   public static String getName(long names, int index) {
/* 76 */     return MemoryUtil.memUTF8(MemoryUtil.memGetAddress(names + (Pointer.POINTER_SIZE * index)));
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWDropCallback set(long window) {
/* 81 */     GLFW.glfwSetDropCallback(window, this);
/* 82 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWDropCallback {
/*    */     private final GLFWDropCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWDropCallbackI delegate) {
/* 90 */       super(functionPointer);
/* 91 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, int count, long names) {
/* 96 */       this.delegate.invoke(window, count, names);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWDropCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */