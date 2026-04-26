/*     */ package org.lwjgl.opengl;
/*     */ 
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
/*     */ public class GLX11
/*     */   extends GLX
/*     */ {
/*     */   public static final int GLX_VENDOR = 1;
/*     */   public static final int GLX_VERSION = 2;
/*     */   public static final int GLX_EXTENSIONS = 3;
/*     */   
/*     */   protected GLX11() {
/*  26 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  30 */     return Checks.checkFunctions(new long[] { caps.glXQueryExtensionsString, caps.glXGetClientString, caps.glXQueryServerString });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXQueryExtensionsString(long display, int screen) {
/*  39 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryExtensionsString;
/*  40 */     if (Checks.CHECKS) {
/*  41 */       Checks.check(__functionAddress);
/*  42 */       Checks.check(display);
/*     */     } 
/*  44 */     return JNI.callPP(display, screen, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("char const *")
/*     */   public static String glXQueryExtensionsString(@NativeType("Display *") long display, int screen) {
/*  56 */     long __result = nglXQueryExtensionsString(display, screen);
/*  57 */     return MemoryUtil.memASCIISafe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXGetClientString(long display, int name) {
/*  64 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetClientString;
/*  65 */     if (Checks.CHECKS) {
/*  66 */       Checks.check(__functionAddress);
/*  67 */       Checks.check(display);
/*     */     } 
/*  69 */     return JNI.callPP(display, name, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("char const *")
/*     */   public static String glXGetClientString(@NativeType("Display *") long display, int name) {
/*  81 */     long __result = nglXGetClientString(display, name);
/*  82 */     return MemoryUtil.memASCIISafe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXQueryServerString(long display, int screen, int name) {
/*  89 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryServerString;
/*  90 */     if (Checks.CHECKS) {
/*  91 */       Checks.check(__functionAddress);
/*  92 */       Checks.check(display);
/*     */     } 
/*  94 */     return JNI.callPP(display, screen, name, __functionAddress);
/*     */   }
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
/*     */   public static String glXQueryServerString(@NativeType("Display *") long display, int screen, int name) {
/* 107 */     long __result = nglXQueryServerString(display, screen, name);
/* 108 */     return MemoryUtil.memASCIISafe(__result);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLX11.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */