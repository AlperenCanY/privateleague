/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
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
/*     */ public class ARBTransposeMatrix
/*     */ {
/*     */   public static final int GL_TRANSPOSE_MODELVIEW_MATRIX_ARB = 34019;
/*     */   public static final int GL_TRANSPOSE_PROJECTION_MATRIX_ARB = 34020;
/*     */   public static final int GL_TRANSPOSE_TEXTURE_MATRIX_ARB = 34021;
/*     */   public static final int GL_TRANSPOSE_COLOR_MATRIX_ARB = 34022;
/*     */   
/*     */   static {
/*  38 */     GL.initialize();
/*     */   }
/*     */   protected ARBTransposeMatrix() {
/*  41 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  45 */     return Checks.checkFunctions(new long[] { caps.glLoadTransposeMatrixfARB, caps.glLoadTransposeMatrixdARB, caps.glMultTransposeMatrixfARB, caps.glMultTransposeMatrixdARB });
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glLoadTransposeMatrixfARB(@NativeType("GLfloat const *") FloatBuffer m) {
/*  70 */     if (Checks.CHECKS) {
/*  71 */       Checks.check(m, 16);
/*     */     }
/*  73 */     nglLoadTransposeMatrixfARB(MemoryUtil.memAddress(m));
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
/*     */   public static void glLoadTransposeMatrixdARB(@NativeType("GLdouble const *") DoubleBuffer m) {
/*  87 */     if (Checks.CHECKS) {
/*  88 */       Checks.check(m, 16);
/*     */     }
/*  90 */     nglLoadTransposeMatrixdARB(MemoryUtil.memAddress(m));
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
/*     */   public static void glMultTransposeMatrixfARB(@NativeType("GLfloat const *") FloatBuffer m) {
/* 104 */     if (Checks.CHECKS) {
/* 105 */       Checks.check(m, 16);
/*     */     }
/* 107 */     nglMultTransposeMatrixfARB(MemoryUtil.memAddress(m));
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
/*     */   public static void glMultTransposeMatrixdARB(@NativeType("GLdouble const *") DoubleBuffer m) {
/* 121 */     if (Checks.CHECKS) {
/* 122 */       Checks.check(m, 16);
/*     */     }
/* 124 */     nglMultTransposeMatrixdARB(MemoryUtil.memAddress(m));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glLoadTransposeMatrixfARB(@NativeType("GLfloat const *") float[] m) {
/* 129 */     long __functionAddress = (GL.getICD()).glLoadTransposeMatrixfARB;
/* 130 */     if (Checks.CHECKS) {
/* 131 */       Checks.check(__functionAddress);
/* 132 */       Checks.check(m, 16);
/*     */     } 
/* 134 */     JNI.callPV(m, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glLoadTransposeMatrixdARB(@NativeType("GLdouble const *") double[] m) {
/* 139 */     long __functionAddress = (GL.getICD()).glLoadTransposeMatrixdARB;
/* 140 */     if (Checks.CHECKS) {
/* 141 */       Checks.check(__functionAddress);
/* 142 */       Checks.check(m, 16);
/*     */     } 
/* 144 */     JNI.callPV(m, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultTransposeMatrixfARB(@NativeType("GLfloat const *") float[] m) {
/* 149 */     long __functionAddress = (GL.getICD()).glMultTransposeMatrixfARB;
/* 150 */     if (Checks.CHECKS) {
/* 151 */       Checks.check(__functionAddress);
/* 152 */       Checks.check(m, 16);
/*     */     } 
/* 154 */     JNI.callPV(m, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultTransposeMatrixdARB(@NativeType("GLdouble const *") double[] m) {
/* 159 */     long __functionAddress = (GL.getICD()).glMultTransposeMatrixdARB;
/* 160 */     if (Checks.CHECKS) {
/* 161 */       Checks.check(__functionAddress);
/* 162 */       Checks.check(m, 16);
/*     */     } 
/* 164 */     JNI.callPV(m, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglLoadTransposeMatrixfARB(long paramLong);
/*     */   
/*     */   public static native void nglLoadTransposeMatrixdARB(long paramLong);
/*     */   
/*     */   public static native void nglMultTransposeMatrixfARB(long paramLong);
/*     */   
/*     */   public static native void nglMultTransposeMatrixdARB(long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBTransposeMatrix.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */