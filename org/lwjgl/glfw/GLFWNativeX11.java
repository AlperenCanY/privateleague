/*     */ package org.lwjgl.glfw;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryStack;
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
/*     */ 
/*     */ public class GLFWNativeX11
/*     */ {
/*     */   protected GLFWNativeX11() {
/*  24 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Functions
/*     */   {
/*  34 */     public static final long GetX11Display = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetX11Display");
/*  35 */     public static final long GetX11Adapter = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetX11Adapter");
/*  36 */     public static final long GetX11Monitor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetX11Monitor");
/*  37 */     public static final long GetX11Window = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetX11Window");
/*  38 */     public static final long SetX11SelectionString = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwSetX11SelectionString");
/*  39 */     public static final long GetX11SelectionString = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetX11SelectionString");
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
/*     */   @NativeType("Display *")
/*     */   public static long glfwGetX11Display() {
/*  56 */     long __functionAddress = Functions.GetX11Display;
/*  57 */     return JNI.invokeP(__functionAddress);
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
/*     */   @NativeType("RRCrtc")
/*     */   public static long glfwGetX11Adapter(@NativeType("GLFWmonitor *") long monitor) {
/*  75 */     long __functionAddress = Functions.GetX11Adapter;
/*  76 */     if (Checks.CHECKS) {
/*  77 */       Checks.check(monitor);
/*     */     }
/*  79 */     return JNI.invokePN(monitor, __functionAddress);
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
/*     */   @NativeType("RROutput")
/*     */   public static long glfwGetX11Monitor(@NativeType("GLFWmonitor *") long monitor) {
/*  97 */     long __functionAddress = Functions.GetX11Monitor;
/*  98 */     if (Checks.CHECKS) {
/*  99 */       Checks.check(monitor);
/*     */     }
/* 101 */     return JNI.invokePN(monitor, __functionAddress);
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
/*     */   @NativeType("Window")
/*     */   public static long glfwGetX11Window(@NativeType("GLFWwindow *") long window) {
/* 119 */     long __functionAddress = Functions.GetX11Window;
/* 120 */     if (Checks.CHECKS) {
/* 121 */       Checks.check(window);
/*     */     }
/* 123 */     return JNI.invokePN(window, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglfwSetX11SelectionString(long string) {
/* 130 */     long __functionAddress = Functions.SetX11SelectionString;
/* 131 */     JNI.invokePV(string, __functionAddress);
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
/*     */   public static void glfwSetX11SelectionString(@NativeType("char const *") ByteBuffer string) {
/* 144 */     if (Checks.CHECKS) {
/* 145 */       Checks.checkNT1(string);
/*     */     }
/* 147 */     nglfwSetX11SelectionString(MemoryUtil.memAddress(string));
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
/*     */   public static void glfwSetX11SelectionString(@NativeType("char const *") CharSequence string) {
/* 160 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 162 */       stack.nUTF8(string, true);
/* 163 */       long stringEncoded = stack.getPointerAddress();
/* 164 */       nglfwSetX11SelectionString(stringEncoded);
/*     */     } finally {
/* 166 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglfwGetX11SelectionString() {
/* 174 */     long __functionAddress = Functions.GetX11SelectionString;
/* 175 */     return JNI.invokeP(__functionAddress);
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
/*     */   @Nullable
/*     */   @NativeType("char const *")
/*     */   public static String glfwGetX11SelectionString() {
/* 195 */     long __result = nglfwGetX11SelectionString();
/* 196 */     return MemoryUtil.memUTF8Safe(__result);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWNativeX11.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */