/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.Checks;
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
/*     */ public class WGLARBPbuffer
/*     */ {
/*     */   public static final int WGL_DRAW_TO_PBUFFER_ARB = 8237;
/*     */   public static final int WGL_MAX_PBUFFER_PIXELS_ARB = 8238;
/*     */   public static final int WGL_MAX_PBUFFER_WIDTH_ARB = 8239;
/*     */   public static final int WGL_MAX_PBUFFER_HEIGHT_ARB = 8240;
/*     */   public static final int WGL_PBUFFER_LARGEST_ARB = 8243;
/*     */   public static final int WGL_PBUFFER_WIDTH_ARB = 8244;
/*     */   public static final int WGL_PBUFFER_HEIGHT_ARB = 8245;
/*     */   public static final int WGL_PBUFFER_LOST_ARB = 8246;
/*     */   
/*     */   protected WGLARBPbuffer() {
/*  65 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(WGLCapabilities caps) {
/*  69 */     return Checks.checkFunctions(new long[] { caps.wglCreatePbufferARB, caps.wglGetPbufferDCARB, caps.wglReleasePbufferDCARB, caps.wglDestroyPbufferARB, caps.wglQueryPbufferARB });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nwglCreatePbufferARB(long hdc, int pixelFormat, int width, int height, long attribList) {
/*  78 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreatePbufferARB;
/*  79 */     if (Checks.CHECKS) {
/*  80 */       Checks.check(__functionAddress);
/*  81 */       Checks.check(hdc);
/*     */     } 
/*  83 */     return JNI.callPPP(hdc, pixelFormat, width, height, attribList, __functionAddress);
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
/*     */   @NativeType("HPBUFFERARB")
/*     */   public static long wglCreatePbufferARB(@NativeType("HDC") long hdc, int pixelFormat, int width, int height, @Nullable @NativeType("int const *") IntBuffer attribList) {
/* 100 */     if (Checks.CHECKS) {
/* 101 */       Checks.checkNTSafe(attribList);
/*     */     }
/* 103 */     return nwglCreatePbufferARB(hdc, pixelFormat, width, height, MemoryUtil.memAddressSafe(attribList));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("HDC")
/*     */   public static long wglGetPbufferDCARB(@NativeType("HPBUFFERARB") long pbuffer) {
/* 115 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetPbufferDCARB;
/* 116 */     if (Checks.CHECKS) {
/* 117 */       Checks.check(__functionAddress);
/* 118 */       Checks.check(pbuffer);
/*     */     } 
/* 120 */     return JNI.callPP(pbuffer, __functionAddress);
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
/*     */   public static int wglReleasePbufferDCARB(@NativeType("HPBUFFERARB") long pbuffer, @NativeType("HDC") long hdc) {
/* 132 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglReleasePbufferDCARB;
/* 133 */     if (Checks.CHECKS) {
/* 134 */       Checks.check(__functionAddress);
/* 135 */       Checks.check(pbuffer);
/* 136 */       Checks.check(hdc);
/*     */     } 
/* 138 */     return JNI.callPPI(pbuffer, hdc, __functionAddress);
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglDestroyPbufferARB(@NativeType("HPBUFFERARB") long pbuffer) {
/* 153 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDestroyPbufferARB;
/* 154 */     if (Checks.CHECKS) {
/* 155 */       Checks.check(__functionAddress);
/* 156 */       Checks.check(pbuffer);
/*     */     } 
/* 158 */     return (JNI.callPI(pbuffer, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglQueryPbufferARB(long pbuffer, int attribute, long value) {
/* 165 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglQueryPbufferARB;
/* 166 */     if (Checks.CHECKS) {
/* 167 */       Checks.check(__functionAddress);
/* 168 */       Checks.check(pbuffer);
/*     */     } 
/* 170 */     return JNI.callPPI(pbuffer, attribute, value, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglQueryPbufferARB(@NativeType("HPBUFFERARB") long pbuffer, int attribute, @NativeType("int *") IntBuffer value) {
/* 182 */     if (Checks.CHECKS) {
/* 183 */       Checks.check(value, 1);
/*     */     }
/* 185 */     return (nwglQueryPbufferARB(pbuffer, attribute, MemoryUtil.memAddress(value)) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("HPBUFFERARB")
/*     */   public static long wglCreatePbufferARB(@NativeType("HDC") long hdc, int pixelFormat, int width, int height, @Nullable @NativeType("int const *") int[] attribList) {
/* 191 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreatePbufferARB;
/* 192 */     if (Checks.CHECKS) {
/* 193 */       Checks.check(__functionAddress);
/* 194 */       Checks.check(hdc);
/* 195 */       Checks.checkNTSafe(attribList);
/*     */     } 
/* 197 */     return JNI.callPPP(hdc, pixelFormat, width, height, attribList, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglQueryPbufferARB(@NativeType("HPBUFFERARB") long pbuffer, int attribute, @NativeType("int *") int[] value) {
/* 203 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglQueryPbufferARB;
/* 204 */     if (Checks.CHECKS) {
/* 205 */       Checks.check(__functionAddress);
/* 206 */       Checks.check(pbuffer);
/* 207 */       Checks.check(value, 1);
/*     */     } 
/* 209 */     return (JNI.callPPI(pbuffer, attribute, value, __functionAddress) != 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLARBPbuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */