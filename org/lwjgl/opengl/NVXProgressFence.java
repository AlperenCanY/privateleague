/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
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
/*     */ public class NVXProgressFence
/*     */ {
/*     */   static {
/*  34 */     GL.initialize();
/*     */   }
/*     */   protected NVXProgressFence() {
/*  37 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  41 */     return Checks.checkFunctions(new long[] { caps.glCreateProgressFenceNVX, caps.glSignalSemaphoreui64NVX, caps.glWaitSemaphoreui64NVX, caps.glClientWaitSemaphoreui64NVX });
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
/*     */   public static void glSignalSemaphoreui64NVX(@NativeType("GLuint") int signalGpu, @NativeType("GLuint const *") IntBuffer semaphoreArray, @NativeType("GLuint64 const *") LongBuffer fenceValueArray) {
/*  56 */     if (Checks.CHECKS) {
/*  57 */       Checks.check(fenceValueArray, semaphoreArray.remaining());
/*     */     }
/*  59 */     nglSignalSemaphoreui64NVX(signalGpu, semaphoreArray.remaining(), MemoryUtil.memAddress(semaphoreArray), MemoryUtil.memAddress(fenceValueArray));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glWaitSemaphoreui64NVX(@NativeType("GLuint") int waitGpu, @NativeType("GLuint const *") IntBuffer semaphoreArray, @NativeType("GLuint64 const *") LongBuffer fenceValueArray) {
/*  67 */     if (Checks.CHECKS) {
/*  68 */       Checks.check(fenceValueArray, semaphoreArray.remaining());
/*     */     }
/*  70 */     nglWaitSemaphoreui64NVX(waitGpu, semaphoreArray.remaining(), MemoryUtil.memAddress(semaphoreArray), MemoryUtil.memAddress(fenceValueArray));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glClientWaitSemaphoreui64NVX(@NativeType("GLuint const *") IntBuffer semaphoreArray, @NativeType("GLuint64 const *") LongBuffer fenceValueArray) {
/*  78 */     if (Checks.CHECKS) {
/*  79 */       Checks.check(fenceValueArray, semaphoreArray.remaining());
/*     */     }
/*  81 */     nglClientWaitSemaphoreui64NVX(semaphoreArray.remaining(), MemoryUtil.memAddress(semaphoreArray), MemoryUtil.memAddress(fenceValueArray));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSignalSemaphoreui64NVX(@NativeType("GLuint") int signalGpu, @NativeType("GLuint const *") int[] semaphoreArray, @NativeType("GLuint64 const *") long[] fenceValueArray) {
/*  86 */     long __functionAddress = (GL.getICD()).glSignalSemaphoreui64NVX;
/*  87 */     if (Checks.CHECKS) {
/*  88 */       Checks.check(__functionAddress);
/*  89 */       Checks.check(fenceValueArray, semaphoreArray.length);
/*     */     } 
/*  91 */     JNI.callPPV(signalGpu, semaphoreArray.length, semaphoreArray, fenceValueArray, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWaitSemaphoreui64NVX(@NativeType("GLuint") int waitGpu, @NativeType("GLuint const *") int[] semaphoreArray, @NativeType("GLuint64 const *") long[] fenceValueArray) {
/*  96 */     long __functionAddress = (GL.getICD()).glWaitSemaphoreui64NVX;
/*  97 */     if (Checks.CHECKS) {
/*  98 */       Checks.check(__functionAddress);
/*  99 */       Checks.check(fenceValueArray, semaphoreArray.length);
/*     */     } 
/* 101 */     JNI.callPPV(waitGpu, semaphoreArray.length, semaphoreArray, fenceValueArray, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glClientWaitSemaphoreui64NVX(@NativeType("GLuint const *") int[] semaphoreArray, @NativeType("GLuint64 const *") long[] fenceValueArray) {
/* 106 */     long __functionAddress = (GL.getICD()).glClientWaitSemaphoreui64NVX;
/* 107 */     if (Checks.CHECKS) {
/* 108 */       Checks.check(__functionAddress);
/* 109 */       Checks.check(fenceValueArray, semaphoreArray.length);
/*     */     } 
/* 111 */     JNI.callPPV(semaphoreArray.length, semaphoreArray, fenceValueArray, __functionAddress);
/*     */   }
/*     */   
/*     */   @NativeType("GLuint")
/*     */   public static native int glCreateProgressFenceNVX();
/*     */   
/*     */   public static native void nglSignalSemaphoreui64NVX(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nglWaitSemaphoreui64NVX(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nglClientWaitSemaphoreui64NVX(int paramInt, long paramLong1, long paramLong2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVXProgressFence.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */