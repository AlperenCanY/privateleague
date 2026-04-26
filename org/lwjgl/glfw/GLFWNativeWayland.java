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
/*    */ public class GLFWNativeWayland
/*    */ {
/*    */   protected GLFWNativeWayland() {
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
/* 28 */     public static final long GetWaylandDisplay = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetWaylandDisplay");
/* 29 */     public static final long GetWaylandMonitor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetWaylandMonitor");
/* 30 */     public static final long GetWaylandWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetWaylandWindow");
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
/*    */   @NativeType("struct wl_display *")
/*    */   public static long glfwGetWaylandDisplay() {
/* 47 */     long __functionAddress = Functions.GetWaylandDisplay;
/* 48 */     return JNI.invokeP(__functionAddress);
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
/*    */   @NativeType("struct wl_output *")
/*    */   public static long glfwGetWaylandMonitor(@NativeType("GLFWmonitor *") long monitor) {
/* 64 */     long __functionAddress = Functions.GetWaylandMonitor;
/* 65 */     if (Checks.CHECKS) {
/* 66 */       Checks.check(monitor);
/*    */     }
/* 68 */     return JNI.invokePP(monitor, __functionAddress);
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
/*    */   @NativeType("struct wl_surface *")
/*    */   public static long glfwGetWaylandWindow(@NativeType("GLFWwindow *") long window) {
/* 84 */     long __functionAddress = Functions.GetWaylandWindow;
/* 85 */     if (Checks.CHECKS) {
/* 86 */       Checks.check(window);
/*    */     }
/* 88 */     return JNI.invokePP(window, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWNativeWayland.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */