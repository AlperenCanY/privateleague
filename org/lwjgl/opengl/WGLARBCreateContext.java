/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.nio.IntBuffer;
/*    */ import javax.annotation.Nullable;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.JNI;
/*    */ import org.lwjgl.system.MemoryUtil;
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
/*    */ public class WGLARBCreateContext
/*    */ {
/*    */   public static final int WGL_CONTEXT_MAJOR_VERSION_ARB = 8337;
/*    */   public static final int WGL_CONTEXT_MINOR_VERSION_ARB = 8338;
/*    */   public static final int WGL_CONTEXT_LAYER_PLANE_ARB = 8339;
/*    */   public static final int WGL_CONTEXT_FLAGS_ARB = 8340;
/*    */   public static final int WGL_CONTEXT_DEBUG_BIT_ARB = 1;
/*    */   public static final int WGL_CONTEXT_FORWARD_COMPATIBLE_BIT_ARB = 2;
/*    */   public static final int ERROR_INVALID_VERSION_ARB = 8341;
/*    */   
/*    */   protected WGLARBCreateContext() {
/* 45 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(WGLCapabilities caps) {
/* 49 */     return Checks.checkFunctions(new long[] { caps.wglCreateContextAttribsARB });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long nwglCreateContextAttribsARB(long hdc, long shareContext, long attribList) {
/* 58 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreateContextAttribsARB;
/* 59 */     if (Checks.CHECKS) {
/* 60 */       Checks.check(__functionAddress);
/* 61 */       Checks.check(hdc);
/*    */     } 
/* 63 */     return JNI.callPPPP(hdc, shareContext, attribList, __functionAddress);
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
/*    */   @NativeType("HGLRC")
/*    */   public static long wglCreateContextAttribsARB(@NativeType("HDC") long hdc, @NativeType("HGLRC") long shareContext, @Nullable @NativeType("int const *") IntBuffer attribList) {
/* 78 */     if (Checks.CHECKS) {
/* 79 */       Checks.checkNTSafe(attribList);
/*    */     }
/* 81 */     return nwglCreateContextAttribsARB(hdc, shareContext, MemoryUtil.memAddressSafe(attribList));
/*    */   }
/*    */ 
/*    */   
/*    */   @NativeType("HGLRC")
/*    */   public static long wglCreateContextAttribsARB(@NativeType("HDC") long hdc, @NativeType("HGLRC") long shareContext, @Nullable @NativeType("int const *") int[] attribList) {
/* 87 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreateContextAttribsARB;
/* 88 */     if (Checks.CHECKS) {
/* 89 */       Checks.check(__functionAddress);
/* 90 */       Checks.check(hdc);
/* 91 */       Checks.checkNTSafe(attribList);
/*    */     } 
/* 93 */     return JNI.callPPPP(hdc, shareContext, attribList, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLARBCreateContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */