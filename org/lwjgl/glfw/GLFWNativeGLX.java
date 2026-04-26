/*    */ package org.lwjgl.glfw;
/*    */ 
/*    */ import org.lwjgl.system.APIUtil;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.FunctionProvider;
/*    */ import org.lwjgl.system.JNI;
/*    */ import org.lwjgl.system.NativeType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GLFWNativeGLX
/*    */ {
/*    */   protected GLFWNativeGLX() {
/* 18 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final class Functions
/*    */   {
/* 28 */     public static final long GetGLXContext = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetGLXContext");
/* 29 */     public static final long GetGLXWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetGLXWindow");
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
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("GLXContext")
/*    */   public static long glfwGetGLXContext(@NativeType("GLFWwindow *") long window) {
/* 48 */     long __functionAddress = Functions.GetGLXContext;
/* 49 */     if (Checks.CHECKS) {
/* 50 */       Checks.check(window);
/*    */     }
/* 52 */     return JNI.invokePP(window, __functionAddress);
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
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("GLXWindow")
/*    */   public static long glfwGetGLXWindow(@NativeType("GLFWwindow *") long window) {
/* 70 */     long __functionAddress = Functions.GetGLXWindow;
/* 71 */     if (Checks.CHECKS) {
/* 72 */       Checks.check(window);
/*    */     }
/* 74 */     return JNI.invokePP(window, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWNativeGLX.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */