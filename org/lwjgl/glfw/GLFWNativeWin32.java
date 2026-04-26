/*     */ package org.lwjgl.glfw;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GLFWNativeWin32
/*     */ {
/*     */   protected GLFWNativeWin32() {
/*  21 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Functions
/*     */   {
/*  31 */     public static final long GetWin32Adapter = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetWin32Adapter");
/*  32 */     public static final long GetWin32Monitor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetWin32Monitor");
/*  33 */     public static final long GetWin32Window = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetWin32Window");
/*  34 */     public static final long AttachWin32Window = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwAttachWin32Window");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglfwGetWin32Adapter(long monitor) {
/*  42 */     long __functionAddress = Functions.GetWin32Adapter;
/*  43 */     if (Checks.CHECKS) {
/*  44 */       Checks.check(monitor);
/*     */     }
/*  46 */     return JNI.invokePP(monitor, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("char const *")
/*     */   public static String glfwGetWin32Adapter(@NativeType("GLFWmonitor *") long monitor) {
/*  63 */     long __result = nglfwGetWin32Adapter(monitor);
/*  64 */     return MemoryUtil.memUTF8Safe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglfwGetWin32Monitor(long monitor) {
/*  71 */     long __functionAddress = Functions.GetWin32Monitor;
/*  72 */     if (Checks.CHECKS) {
/*  73 */       Checks.check(monitor);
/*     */     }
/*  75 */     return JNI.invokePP(monitor, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("char const *")
/*     */   public static String glfwGetWin32Monitor(@NativeType("GLFWmonitor *") long monitor) {
/*  92 */     long __result = nglfwGetWin32Monitor(monitor);
/*  93 */     return MemoryUtil.memUTF8Safe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("HWND")
/*     */   public static long glfwGetWin32Window(@NativeType("GLFWwindow *") long window) {
/* 111 */     long __functionAddress = Functions.GetWin32Window;
/* 112 */     if (Checks.CHECKS) {
/* 113 */       Checks.check(window);
/*     */     }
/* 115 */     return JNI.invokePP(window, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLFWwindow *")
/*     */   public static long glfwAttachWin32Window(@NativeType("HWND") long handle, @NativeType("GLFWwindow *") long share) {
/* 139 */     long __functionAddress = Functions.AttachWin32Window;
/* 140 */     if (Checks.CHECKS) {
/* 141 */       Checks.check(handle);
/*     */     }
/* 143 */     return JNI.invokePPP(handle, share, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWNativeWin32.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */