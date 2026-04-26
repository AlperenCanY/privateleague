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
/*    */ 
/*    */ 
/*    */ public abstract class GLFWCharModsCallback
/*    */   extends Callback
/*    */   implements GLFWCharModsCallbackI
/*    */ {
/*    */   public static GLFWCharModsCallback create(long functionPointer) {
/* 40 */     GLFWCharModsCallbackI instance = (GLFWCharModsCallbackI)Callback.get(functionPointer);
/* 41 */     return (instance instanceof GLFWCharModsCallback) ? (GLFWCharModsCallback)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static GLFWCharModsCallback createSafe(long functionPointer) {
/* 49 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static GLFWCharModsCallback create(GLFWCharModsCallbackI instance) {
/* 54 */     return (instance instanceof GLFWCharModsCallback) ? (GLFWCharModsCallback)instance : new Container(instance
/*    */         
/* 56 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected GLFWCharModsCallback() {
/* 60 */     super("(pii)v");
/*    */   }
/*    */   
/*    */   GLFWCharModsCallback(long functionPointer) {
/* 64 */     super(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public GLFWCharModsCallback set(long window) {
/* 69 */     GLFW.glfwSetCharModsCallback(window, this);
/* 70 */     return this;
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends GLFWCharModsCallback {
/*    */     private final GLFWCharModsCallbackI delegate;
/*    */     
/*    */     Container(long functionPointer, GLFWCharModsCallbackI delegate) {
/* 78 */       super(functionPointer);
/* 79 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long window, int codepoint, int mods) {
/* 84 */       this.delegate.invoke(window, codepoint, mods);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWCharModsCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */