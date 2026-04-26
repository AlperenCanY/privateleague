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
/*    */ public class GLFWNativeCocoa
/*    */ {
/*    */   protected GLFWNativeCocoa() {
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
/* 28 */     public static final long GetCocoaMonitor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetCocoaMonitor");
/* 29 */     public static final long GetCocoaWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetCocoaWindow");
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
/*    */   @NativeType("CGDirectDisplayID")
/*    */   public static int glfwGetCocoaMonitor(@NativeType("GLFWmonitor *") long monitor) {
/* 48 */     long __functionAddress = Functions.GetCocoaMonitor;
/* 49 */     if (Checks.CHECKS) {
/* 50 */       Checks.check(monitor);
/*    */     }
/* 52 */     return JNI.invokePI(monitor, __functionAddress);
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
/*    */   @NativeType("id")
/*    */   public static long glfwGetCocoaWindow(@NativeType("GLFWwindow *") long window) {
/* 70 */     long __functionAddress = Functions.GetCocoaWindow;
/* 71 */     if (Checks.CHECKS) {
/* 72 */       Checks.check(window);
/*    */     }
/* 74 */     return JNI.invokePP(window, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWNativeCocoa.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */