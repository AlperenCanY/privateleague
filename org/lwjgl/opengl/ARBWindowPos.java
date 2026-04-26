/*     */ package org.lwjgl.opengl;
/*     */ 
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
/*     */ public class ARBWindowPos
/*     */ {
/*     */   static {
/*  33 */     GL.initialize();
/*     */   }
/*     */   protected ARBWindowPos() {
/*  36 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  40 */     return Checks.checkFunctions(new long[] { caps.glWindowPos2iARB, caps.glWindowPos2sARB, caps.glWindowPos2fARB, caps.glWindowPos2dARB, caps.glWindowPos2ivARB, caps.glWindowPos2svARB, caps.glWindowPos2fvARB, caps.glWindowPos2dvARB, caps.glWindowPos3iARB, caps.glWindowPos3sARB, caps.glWindowPos3fARB, caps.glWindowPos3dARB, caps.glWindowPos3ivARB, caps.glWindowPos3svARB, caps.glWindowPos3fvARB, caps.glWindowPos3dvARB });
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
/*     */   public static void glWindowPos2ivARB(@NativeType("GLint const *") IntBuffer p) {
/*  98 */     if (Checks.CHECKS) {
/*  99 */       Checks.check(p, 2);
/*     */     }
/* 101 */     nglWindowPos2ivARB(MemoryUtil.memAddress(p));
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
/*     */   public static void glWindowPos2svARB(@NativeType("GLshort const *") ShortBuffer p) {
/* 115 */     if (Checks.CHECKS) {
/* 116 */       Checks.check(p, 2);
/*     */     }
/* 118 */     nglWindowPos2svARB(MemoryUtil.memAddress(p));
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
/*     */   public static void glWindowPos2fvARB(@NativeType("GLfloat const *") FloatBuffer p) {
/* 132 */     if (Checks.CHECKS) {
/* 133 */       Checks.check(p, 2);
/*     */     }
/* 135 */     nglWindowPos2fvARB(MemoryUtil.memAddress(p));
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
/*     */   public static void glWindowPos2dvARB(@NativeType("GLdouble const *") DoubleBuffer p) {
/* 149 */     if (Checks.CHECKS) {
/* 150 */       Checks.check(p, 2);
/*     */     }
/* 152 */     nglWindowPos2dvARB(MemoryUtil.memAddress(p));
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
/*     */   public static void glWindowPos3ivARB(@NativeType("GLint const *") IntBuffer p) {
/* 210 */     if (Checks.CHECKS) {
/* 211 */       Checks.check(p, 3);
/*     */     }
/* 213 */     nglWindowPos3ivARB(MemoryUtil.memAddress(p));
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
/*     */   public static void glWindowPos3svARB(@NativeType("GLshort const *") ShortBuffer p) {
/* 227 */     if (Checks.CHECKS) {
/* 228 */       Checks.check(p, 3);
/*     */     }
/* 230 */     nglWindowPos3svARB(MemoryUtil.memAddress(p));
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
/*     */   public static void glWindowPos3fvARB(@NativeType("GLfloat const *") FloatBuffer p) {
/* 244 */     if (Checks.CHECKS) {
/* 245 */       Checks.check(p, 3);
/*     */     }
/* 247 */     nglWindowPos3fvARB(MemoryUtil.memAddress(p));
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
/*     */   public static void glWindowPos3dvARB(@NativeType("GLdouble const *") DoubleBuffer p) {
/* 261 */     if (Checks.CHECKS) {
/* 262 */       Checks.check(p, 3);
/*     */     }
/* 264 */     nglWindowPos3dvARB(MemoryUtil.memAddress(p));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWindowPos2ivARB(@NativeType("GLint const *") int[] p) {
/* 269 */     long __functionAddress = (GL.getICD()).glWindowPos2ivARB;
/* 270 */     if (Checks.CHECKS) {
/* 271 */       Checks.check(__functionAddress);
/* 272 */       Checks.check(p, 2);
/*     */     } 
/* 274 */     JNI.callPV(p, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWindowPos2svARB(@NativeType("GLshort const *") short[] p) {
/* 279 */     long __functionAddress = (GL.getICD()).glWindowPos2svARB;
/* 280 */     if (Checks.CHECKS) {
/* 281 */       Checks.check(__functionAddress);
/* 282 */       Checks.check(p, 2);
/*     */     } 
/* 284 */     JNI.callPV(p, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWindowPos2fvARB(@NativeType("GLfloat const *") float[] p) {
/* 289 */     long __functionAddress = (GL.getICD()).glWindowPos2fvARB;
/* 290 */     if (Checks.CHECKS) {
/* 291 */       Checks.check(__functionAddress);
/* 292 */       Checks.check(p, 2);
/*     */     } 
/* 294 */     JNI.callPV(p, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWindowPos2dvARB(@NativeType("GLdouble const *") double[] p) {
/* 299 */     long __functionAddress = (GL.getICD()).glWindowPos2dvARB;
/* 300 */     if (Checks.CHECKS) {
/* 301 */       Checks.check(__functionAddress);
/* 302 */       Checks.check(p, 2);
/*     */     } 
/* 304 */     JNI.callPV(p, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWindowPos3ivARB(@NativeType("GLint const *") int[] p) {
/* 309 */     long __functionAddress = (GL.getICD()).glWindowPos3ivARB;
/* 310 */     if (Checks.CHECKS) {
/* 311 */       Checks.check(__functionAddress);
/* 312 */       Checks.check(p, 3);
/*     */     } 
/* 314 */     JNI.callPV(p, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWindowPos3svARB(@NativeType("GLshort const *") short[] p) {
/* 319 */     long __functionAddress = (GL.getICD()).glWindowPos3svARB;
/* 320 */     if (Checks.CHECKS) {
/* 321 */       Checks.check(__functionAddress);
/* 322 */       Checks.check(p, 3);
/*     */     } 
/* 324 */     JNI.callPV(p, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWindowPos3fvARB(@NativeType("GLfloat const *") float[] p) {
/* 329 */     long __functionAddress = (GL.getICD()).glWindowPos3fvARB;
/* 330 */     if (Checks.CHECKS) {
/* 331 */       Checks.check(__functionAddress);
/* 332 */       Checks.check(p, 3);
/*     */     } 
/* 334 */     JNI.callPV(p, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWindowPos3dvARB(@NativeType("GLdouble const *") double[] p) {
/* 339 */     long __functionAddress = (GL.getICD()).glWindowPos3dvARB;
/* 340 */     if (Checks.CHECKS) {
/* 341 */       Checks.check(__functionAddress);
/* 342 */       Checks.check(p, 3);
/*     */     } 
/* 344 */     JNI.callPV(p, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glWindowPos2iARB(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2);
/*     */   
/*     */   public static native void glWindowPos2sARB(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*     */   
/*     */   public static native void glWindowPos2fARB(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*     */   
/*     */   public static native void glWindowPos2dARB(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*     */   
/*     */   public static native void nglWindowPos2ivARB(long paramLong);
/*     */   
/*     */   public static native void nglWindowPos2svARB(long paramLong);
/*     */   
/*     */   public static native void nglWindowPos2fvARB(long paramLong);
/*     */   
/*     */   public static native void nglWindowPos2dvARB(long paramLong);
/*     */   
/*     */   public static native void glWindowPos3iARB(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*     */   
/*     */   public static native void glWindowPos3sARB(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*     */   
/*     */   public static native void glWindowPos3fARB(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*     */   
/*     */   public static native void glWindowPos3dARB(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*     */   
/*     */   public static native void nglWindowPos3ivARB(long paramLong);
/*     */   
/*     */   public static native void nglWindowPos3svARB(long paramLong);
/*     */   
/*     */   public static native void nglWindowPos3fvARB(long paramLong);
/*     */   
/*     */   public static native void nglWindowPos3dvARB(long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBWindowPos.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */