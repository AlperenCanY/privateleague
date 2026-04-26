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
/*    */ 
/*    */ 
/*    */ public class GLFWNativeEGL
/*    */ {
/*    */   protected GLFWNativeEGL() {
/* 20 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final class Functions
/*    */   {
/* 30 */     public static final long GetEGLDisplay = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetEGLDisplay");
/* 31 */     public static final long GetEGLContext = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetEGLContext");
/* 32 */     public static final long GetEGLSurface = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetEGLSurface");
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
/*    */   @NativeType("EGLDisplay")
/*    */   public static long glfwGetEGLDisplay() {
/* 49 */     long __functionAddress = Functions.GetEGLDisplay;
/* 50 */     return JNI.invokeP(__functionAddress);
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
/*    */   @NativeType("EGLContext")
/*    */   public static long glfwGetEGLContext(@NativeType("GLFWwindow *") long window) {
/* 68 */     long __functionAddress = Functions.GetEGLContext;
/* 69 */     if (Checks.CHECKS) {
/* 70 */       Checks.check(window);
/*    */     }
/* 72 */     return JNI.invokePP(window, __functionAddress);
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
/*    */   @NativeType("EGLSurface")
/*    */   public static long glfwGetEGLSurface(@NativeType("GLFWwindow *") long window) {
/* 88 */     long __functionAddress = Functions.GetEGLSurface;
/* 89 */     if (Checks.CHECKS) {
/* 90 */       Checks.check(window);
/*    */     }
/* 92 */     return JNI.invokePP(window, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWNativeEGL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */