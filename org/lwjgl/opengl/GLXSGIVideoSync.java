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
/*     */ public class GLXSGIVideoSync
/*     */ {
/*     */   protected GLXSGIVideoSync() {
/*  24 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  28 */     return Checks.checkFunctions(new long[] { caps.glXGetVideoSyncSGI, caps.glXWaitVideoSyncSGI });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXGetVideoSyncSGI(long count) {
/*  37 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetVideoSyncSGI;
/*  38 */     if (Checks.CHECKS) {
/*  39 */       Checks.check(__functionAddress);
/*     */     }
/*  41 */     return JNI.callPI(count, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLint")
/*     */   public static int glXGetVideoSyncSGI(@NativeType("unsigned int *") IntBuffer count) {
/*  51 */     if (Checks.CHECKS) {
/*  52 */       Checks.check(count, 1);
/*     */     }
/*  54 */     return nglXGetVideoSyncSGI(MemoryUtil.memAddress(count));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXWaitVideoSyncSGI(int divisor, int remainder, long count) {
/*  61 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXWaitVideoSyncSGI;
/*  62 */     if (Checks.CHECKS) {
/*  63 */       Checks.check(__functionAddress);
/*     */     }
/*  65 */     return JNI.callPI(divisor, remainder, count, __functionAddress);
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
/*     */   @NativeType("GLint")
/*     */   public static int glXWaitVideoSyncSGI(int divisor, int remainder, @NativeType("unsigned int *") IntBuffer count) {
/*  83 */     if (Checks.CHECKS) {
/*  84 */       Checks.check(count, 1);
/*     */     }
/*  86 */     return nglXWaitVideoSyncSGI(divisor, remainder, MemoryUtil.memAddress(count));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLint")
/*     */   public static int glXGetVideoSyncSGI(@NativeType("unsigned int *") int[] count) {
/*  92 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetVideoSyncSGI;
/*  93 */     if (Checks.CHECKS) {
/*  94 */       Checks.check(__functionAddress);
/*  95 */       Checks.check(count, 1);
/*     */     } 
/*  97 */     return JNI.callPI(count, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLint")
/*     */   public static int glXWaitVideoSyncSGI(int divisor, int remainder, @NativeType("unsigned int *") int[] count) {
/* 103 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXWaitVideoSyncSGI;
/* 104 */     if (Checks.CHECKS) {
/* 105 */       Checks.check(__functionAddress);
/* 106 */       Checks.check(count, 1);
/*     */     } 
/* 108 */     return JNI.callPI(divisor, remainder, count, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXSGIVideoSync.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */