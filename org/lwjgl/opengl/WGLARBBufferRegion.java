/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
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
/*     */ public class WGLARBBufferRegion
/*     */ {
/*     */   public static final int WGL_FRONT_COLOR_BUFFER_BIT_ARB = 1;
/*     */   public static final int WGL_BACK_COLOR_BUFFER_BIT_ARB = 2;
/*     */   public static final int WGL_DEPTH_BUFFER_BIT_ARB = 4;
/*     */   public static final int WGL_STENCIL_BUFFER_BIT_ARB = 8;
/*     */   
/*     */   protected WGLARBBufferRegion() {
/*  32 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(WGLCapabilities caps) {
/*  36 */     return Checks.checkFunctions(new long[] { caps.wglCreateBufferRegionARB, caps.wglDeleteBufferRegionARB, caps.wglSaveBufferRegionARB, caps.wglRestoreBufferRegionARB });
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
/*     */   @NativeType("HANDLE")
/*     */   public static long wglCreateBufferRegionARB(@NativeType("HDC") long hdc, int layerPlane, @NativeType("UINT") int type) {
/*  53 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreateBufferRegionARB;
/*  54 */     if (Checks.CHECKS) {
/*  55 */       Checks.check(__functionAddress);
/*  56 */       Checks.check(hdc);
/*     */     } 
/*  58 */     return JNI.callPP(hdc, layerPlane, type, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("VOID")
/*     */   public static void wglDeleteBufferRegionARB(@NativeType("HANDLE") long region) {
/*  70 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDeleteBufferRegionARB;
/*  71 */     if (Checks.CHECKS) {
/*  72 */       Checks.check(__functionAddress);
/*  73 */       Checks.check(region);
/*     */     } 
/*  75 */     JNI.callPV(region, __functionAddress);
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglSaveBufferRegionARB(@NativeType("HANDLE") long region, int x, int y, int width, int height) {
/*  98 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglSaveBufferRegionARB;
/*  99 */     if (Checks.CHECKS) {
/* 100 */       Checks.check(__functionAddress);
/* 101 */       Checks.check(region);
/*     */     } 
/* 103 */     return (JNI.callPI(region, x, y, width, height, __functionAddress) != 0);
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglRestoreBufferRegionARB(@NativeType("HANDLE") long region, int x, int y, int width, int height, int xSrc, int ySrc) {
/* 121 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglRestoreBufferRegionARB;
/* 122 */     if (Checks.CHECKS) {
/* 123 */       Checks.check(__functionAddress);
/* 124 */       Checks.check(region);
/*     */     } 
/* 126 */     return (JNI.callPI(region, x, y, width, height, xSrc, ySrc, __functionAddress) != 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLARBBufferRegion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */