/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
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
/*     */ public class GLXEXTImportContext
/*     */ {
/*     */   public static final int GLX_SHARE_CONTEXT_EXT = 32778;
/*     */   public static final int GLX_VISUAL_ID_EXT = 32779;
/*     */   public static final int GLX_SCREEN_EXT = 32780;
/*     */   
/*     */   protected GLXEXTImportContext() {
/*  32 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  36 */     return Checks.checkFunctions(new long[] { caps.glXGetCurrentDisplayEXT, caps.glXQueryContextInfoEXT, caps.glXGetContextIDEXT, caps.glXImportContextEXT, caps.glXFreeContextEXT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("Display *")
/*     */   public static long glXGetCurrentDisplayEXT() {
/*  46 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetCurrentDisplayEXT;
/*  47 */     if (Checks.CHECKS) {
/*  48 */       Checks.check(__functionAddress);
/*     */     }
/*  50 */     return JNI.callP(__functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXQueryContextInfoEXT(long display, long context, int attribute, long value) {
/*  57 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryContextInfoEXT;
/*  58 */     if (Checks.CHECKS) {
/*  59 */       Checks.check(__functionAddress);
/*  60 */       Checks.check(display);
/*  61 */       Checks.check(context);
/*     */     } 
/*  63 */     return JNI.callPPPI(display, context, attribute, value, __functionAddress);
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
/*     */   public static int glXQueryContextInfoEXT(@NativeType("Display *") long display, @NativeType("GLXContext") long context, int attribute, @NativeType("int *") IntBuffer value) {
/*  75 */     if (Checks.CHECKS) {
/*  76 */       Checks.check(value, 1);
/*     */     }
/*  78 */     return nglXQueryContextInfoEXT(display, context, attribute, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXContextID")
/*     */   public static long glXGetContextIDEXT(@NativeType("GLXContext const") long context) {
/*  90 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetContextIDEXT;
/*  91 */     if (Checks.CHECKS) {
/*  92 */       Checks.check(__functionAddress);
/*  93 */       Checks.check(context);
/*     */     } 
/*  95 */     return JNI.callPN(context, __functionAddress);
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
/*     */   @NativeType("GLXContext")
/*     */   public static long glXImportContextEXT(@NativeType("Display *") long display, @NativeType("GLXContextID") long contextID) {
/* 108 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXImportContextEXT;
/* 109 */     if (Checks.CHECKS) {
/* 110 */       Checks.check(__functionAddress);
/* 111 */       Checks.check(display);
/*     */     } 
/* 113 */     return JNI.callPNP(display, contextID, __functionAddress);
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
/*     */   public static void glXFreeContextEXT(@NativeType("Display *") long display, @NativeType("GLXContext") long context) {
/* 125 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXFreeContextEXT;
/* 126 */     if (Checks.CHECKS) {
/* 127 */       Checks.check(__functionAddress);
/* 128 */       Checks.check(display);
/* 129 */       Checks.check(context);
/*     */     } 
/* 131 */     JNI.callPPV(display, context, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int glXQueryContextInfoEXT(@NativeType("Display *") long display, @NativeType("GLXContext") long context, int attribute, @NativeType("int *") int[] value) {
/* 136 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryContextInfoEXT;
/* 137 */     if (Checks.CHECKS) {
/* 138 */       Checks.check(__functionAddress);
/* 139 */       Checks.check(display);
/* 140 */       Checks.check(context);
/* 141 */       Checks.check(value, 1);
/*     */     } 
/* 143 */     return JNI.callPPPI(display, context, attribute, value, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXEXTImportContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */