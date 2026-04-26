/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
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
/*     */ public class ARBVertexBlend
/*     */ {
/*     */   public static final int GL_MAX_VERTEX_UNITS_ARB = 34468;
/*     */   public static final int GL_ACTIVE_VERTEX_UNITS_ARB = 34469;
/*     */   public static final int GL_WEIGHT_SUM_UNITY_ARB = 34470;
/*     */   public static final int GL_VERTEX_BLEND_ARB = 34471;
/*     */   public static final int GL_MODELVIEW0_ARB = 5888;
/*     */   public static final int GL_MODELVIEW1_ARB = 34058;
/*     */   public static final int GL_MODELVIEW2_ARB = 34594;
/*     */   public static final int GL_MODELVIEW3_ARB = 34595;
/*     */   public static final int GL_MODELVIEW4_ARB = 34596;
/*     */   public static final int GL_MODELVIEW5_ARB = 34597;
/*     */   public static final int GL_MODELVIEW6_ARB = 34598;
/*     */   public static final int GL_MODELVIEW7_ARB = 34599;
/*     */   public static final int GL_MODELVIEW8_ARB = 34600;
/*     */   public static final int GL_MODELVIEW9_ARB = 34601;
/*     */   public static final int GL_MODELVIEW10_ARB = 34602;
/*     */   public static final int GL_MODELVIEW11_ARB = 34603;
/*     */   public static final int GL_MODELVIEW12_ARB = 34604;
/*     */   public static final int GL_MODELVIEW13_ARB = 34605;
/*     */   public static final int GL_MODELVIEW14_ARB = 34606;
/*     */   public static final int GL_MODELVIEW15_ARB = 34607;
/*     */   public static final int GL_MODELVIEW16_ARB = 34608;
/*     */   public static final int GL_MODELVIEW17_ARB = 34609;
/*     */   public static final int GL_MODELVIEW18_ARB = 34610;
/*     */   public static final int GL_MODELVIEW19_ARB = 34611;
/*     */   public static final int GL_MODELVIEW20_ARB = 34612;
/*     */   public static final int GL_MODELVIEW21_ARB = 34613;
/*     */   public static final int GL_MODELVIEW22_ARB = 34614;
/*     */   public static final int GL_MODELVIEW23_ARB = 34615;
/*     */   public static final int GL_MODELVIEW24_ARB = 34616;
/*     */   public static final int GL_MODELVIEW25_ARB = 34617;
/*     */   public static final int GL_MODELVIEW26_ARB = 34618;
/*     */   public static final int GL_MODELVIEW27_ARB = 34619;
/*     */   public static final int GL_MODELVIEW28_ARB = 34620;
/*     */   public static final int GL_MODELVIEW29_ARB = 34621;
/*     */   public static final int GL_MODELVIEW30_ARB = 34622;
/*     */   public static final int GL_MODELVIEW31_ARB = 34623;
/*     */   public static final int GL_CURRENT_WEIGHT_ARB = 34472;
/*     */   public static final int GL_WEIGHT_ARRAY_TYPE_ARB = 34473;
/*     */   public static final int GL_WEIGHT_ARRAY_STRIDE_ARB = 34474;
/*     */   public static final int GL_WEIGHT_ARRAY_SIZE_ARB = 34475;
/*     */   public static final int GL_WEIGHT_ARRAY_POINTER_ARB = 34476;
/*     */   public static final int GL_WEIGHT_ARRAY_ARB = 34477;
/*     */   
/*     */   static {
/*  93 */     GL.initialize();
/*     */   }
/*     */   protected ARBVertexBlend() {
/*  96 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/* 100 */     return Checks.checkFunctions(new long[] { caps.glWeightfvARB, caps.glWeightbvARB, caps.glWeightubvARB, caps.glWeightsvARB, caps.glWeightusvARB, caps.glWeightivARB, caps.glWeightuivARB, caps.glWeightdvARB, caps.glWeightPointerARB, caps.glVertexBlendARB });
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
/*     */   public static void glWeightfvARB(@NativeType("GLfloat *") FloatBuffer weights) {
/* 121 */     nglWeightfvARB(weights.remaining(), MemoryUtil.memAddress(weights));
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
/*     */   public static void glWeightbvARB(@NativeType("GLbyte *") ByteBuffer weights) {
/* 139 */     nglWeightbvARB(weights.remaining(), MemoryUtil.memAddress(weights));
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
/*     */   public static void glWeightubvARB(@NativeType("GLubyte *") ByteBuffer weights) {
/* 157 */     nglWeightubvARB(weights.remaining(), MemoryUtil.memAddress(weights));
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
/*     */   public static void glWeightsvARB(@NativeType("GLshort *") ShortBuffer weights) {
/* 175 */     nglWeightsvARB(weights.remaining(), MemoryUtil.memAddress(weights));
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
/*     */   public static void glWeightusvARB(@NativeType("GLushort *") ShortBuffer weights) {
/* 193 */     nglWeightusvARB(weights.remaining(), MemoryUtil.memAddress(weights));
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
/*     */   public static void glWeightivARB(@NativeType("GLint *") IntBuffer weights) {
/* 211 */     nglWeightivARB(weights.remaining(), MemoryUtil.memAddress(weights));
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
/*     */   public static void glWeightuivARB(@NativeType("GLuint *") IntBuffer weights) {
/* 229 */     nglWeightuivARB(weights.remaining(), MemoryUtil.memAddress(weights));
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
/*     */   public static void glWeightdvARB(@NativeType("GLdouble *") DoubleBuffer weights) {
/* 247 */     nglWeightdvARB(weights.remaining(), MemoryUtil.memAddress(weights));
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
/*     */   public static void glWeightPointerARB(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/* 264 */     nglWeightPointerARB(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glWeightPointerARB(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/* 276 */     nglWeightPointerARB(size, type, stride, pointer);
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
/*     */   public static void glWeightPointerARB(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/* 288 */     nglWeightPointerARB(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glWeightPointerARB(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/* 300 */     nglWeightPointerARB(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glWeightPointerARB(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/* 312 */     nglWeightPointerARB(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glWeightfvARB(@NativeType("GLfloat *") float[] weights) {
/* 326 */     long __functionAddress = (GL.getICD()).glWeightfvARB;
/* 327 */     if (Checks.CHECKS) {
/* 328 */       Checks.check(__functionAddress);
/*     */     }
/* 330 */     JNI.callPV(weights.length, weights, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWeightsvARB(@NativeType("GLshort *") short[] weights) {
/* 335 */     long __functionAddress = (GL.getICD()).glWeightsvARB;
/* 336 */     if (Checks.CHECKS) {
/* 337 */       Checks.check(__functionAddress);
/*     */     }
/* 339 */     JNI.callPV(weights.length, weights, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWeightusvARB(@NativeType("GLushort *") short[] weights) {
/* 344 */     long __functionAddress = (GL.getICD()).glWeightusvARB;
/* 345 */     if (Checks.CHECKS) {
/* 346 */       Checks.check(__functionAddress);
/*     */     }
/* 348 */     JNI.callPV(weights.length, weights, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWeightivARB(@NativeType("GLint *") int[] weights) {
/* 353 */     long __functionAddress = (GL.getICD()).glWeightivARB;
/* 354 */     if (Checks.CHECKS) {
/* 355 */       Checks.check(__functionAddress);
/*     */     }
/* 357 */     JNI.callPV(weights.length, weights, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWeightuivARB(@NativeType("GLuint *") int[] weights) {
/* 362 */     long __functionAddress = (GL.getICD()).glWeightuivARB;
/* 363 */     if (Checks.CHECKS) {
/* 364 */       Checks.check(__functionAddress);
/*     */     }
/* 366 */     JNI.callPV(weights.length, weights, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWeightdvARB(@NativeType("GLdouble *") double[] weights) {
/* 371 */     long __functionAddress = (GL.getICD()).glWeightdvARB;
/* 372 */     if (Checks.CHECKS) {
/* 373 */       Checks.check(__functionAddress);
/*     */     }
/* 375 */     JNI.callPV(weights.length, weights, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWeightPointerARB(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") short[] pointer) {
/* 380 */     long __functionAddress = (GL.getICD()).glWeightPointerARB;
/* 381 */     if (Checks.CHECKS) {
/* 382 */       Checks.check(__functionAddress);
/*     */     }
/* 384 */     JNI.callPV(size, type, stride, pointer, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWeightPointerARB(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") int[] pointer) {
/* 389 */     long __functionAddress = (GL.getICD()).glWeightPointerARB;
/* 390 */     if (Checks.CHECKS) {
/* 391 */       Checks.check(__functionAddress);
/*     */     }
/* 393 */     JNI.callPV(size, type, stride, pointer, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWeightPointerARB(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") float[] pointer) {
/* 398 */     long __functionAddress = (GL.getICD()).glWeightPointerARB;
/* 399 */     if (Checks.CHECKS) {
/* 400 */       Checks.check(__functionAddress);
/*     */     }
/* 402 */     JNI.callPV(size, type, stride, pointer, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglWeightfvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglWeightbvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglWeightubvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglWeightsvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglWeightusvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglWeightivARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglWeightuivARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglWeightdvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglWeightPointerARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glVertexBlendARB(@NativeType("GLint") int paramInt);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBVertexBlend.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */