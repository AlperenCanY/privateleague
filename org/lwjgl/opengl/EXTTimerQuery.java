/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.LongBuffer;
/*     */ import org.lwjgl.system.Checks;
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
/*     */ public class EXTTimerQuery
/*     */ {
/*     */   public static final int GL_TIME_ELAPSED_EXT = 35007;
/*     */   
/*     */   static {
/*  39 */     GL.initialize();
/*     */   }
/*     */   protected EXTTimerQuery() {
/*  42 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  46 */     return Checks.checkFunctions(new long[] { caps.glGetQueryObjecti64vEXT, caps.glGetQueryObjectui64vEXT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjecti64vEXT(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") LongBuffer params) {
/*  56 */     if (Checks.CHECKS) {
/*  57 */       Checks.check(params, 1);
/*     */     }
/*  59 */     nglGetQueryObjecti64vEXT(id, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetQueryObjecti64EXT(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/*  64 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  66 */       LongBuffer params = stack.callocLong(1);
/*  67 */       nglGetQueryObjecti64vEXT(id, pname, MemoryUtil.memAddress(params));
/*  68 */       return params.get(0);
/*     */     } finally {
/*  70 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjectui64vEXT(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") LongBuffer params) {
/*  79 */     if (Checks.CHECKS) {
/*  80 */       Checks.check(params, 1);
/*     */     }
/*  82 */     nglGetQueryObjectui64vEXT(id, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetQueryObjectui64EXT(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/*  87 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  89 */       LongBuffer params = stack.callocLong(1);
/*  90 */       nglGetQueryObjectui64vEXT(id, pname, MemoryUtil.memAddress(params));
/*  91 */       return params.get(0);
/*     */     } finally {
/*  93 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjecti64vEXT(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") long[] params) {
/*  99 */     long __functionAddress = (GL.getICD()).glGetQueryObjecti64vEXT;
/* 100 */     if (Checks.CHECKS) {
/* 101 */       Checks.check(__functionAddress);
/* 102 */       Checks.check(params, 1);
/*     */     } 
/* 104 */     JNI.callPV(id, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjectui64vEXT(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") long[] params) {
/* 109 */     long __functionAddress = (GL.getICD()).glGetQueryObjectui64vEXT;
/* 110 */     if (Checks.CHECKS) {
/* 111 */       Checks.check(__functionAddress);
/* 112 */       Checks.check(params, 1);
/*     */     } 
/* 114 */     JNI.callPV(id, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglGetQueryObjecti64vEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetQueryObjectui64vEXT(int paramInt1, int paramInt2, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTTimerQuery.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */