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
/*     */ public class EXTSecondaryColor
/*     */ {
/*     */   public static final int GL_COLOR_SUM_EXT = 33880;
/*     */   public static final int GL_CURRENT_SECONDARY_COLOR_EXT = 33881;
/*     */   public static final int GL_SECONDARY_COLOR_ARRAY_SIZE_EXT = 33882;
/*     */   public static final int GL_SECONDARY_COLOR_ARRAY_TYPE_EXT = 33883;
/*     */   public static final int GL_SECONDARY_COLOR_ARRAY_STRIDE_EXT = 33884;
/*     */   public static final int GL_SECONDARY_COLOR_ARRAY_POINTER_EXT = 33885;
/*     */   public static final int GL_SECONDARY_COLOR_ARRAY_EXT = 33886;
/*     */   
/*     */   static {
/*  43 */     GL.initialize();
/*     */   }
/*     */   protected EXTSecondaryColor() {
/*  46 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  50 */     return Checks.checkFunctions(new long[] { caps.glSecondaryColor3bEXT, caps.glSecondaryColor3sEXT, caps.glSecondaryColor3iEXT, caps.glSecondaryColor3fEXT, caps.glSecondaryColor3dEXT, caps.glSecondaryColor3ubEXT, caps.glSecondaryColor3usEXT, caps.glSecondaryColor3uiEXT, caps.glSecondaryColor3bvEXT, caps.glSecondaryColor3svEXT, caps.glSecondaryColor3ivEXT, caps.glSecondaryColor3fvEXT, caps.glSecondaryColor3dvEXT, caps.glSecondaryColor3ubvEXT, caps.glSecondaryColor3usvEXT, caps.glSecondaryColor3uivEXT, caps.glSecondaryColorPointerEXT });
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSecondaryColor3bvEXT(@NativeType("GLbyte const *") ByteBuffer v) {
/* 157 */     if (Checks.CHECKS) {
/* 158 */       Checks.check(v, 3);
/*     */     }
/* 160 */     nglSecondaryColor3bvEXT(MemoryUtil.memAddress(v));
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
/*     */   public static void glSecondaryColor3svEXT(@NativeType("GLshort const *") ShortBuffer v) {
/* 174 */     if (Checks.CHECKS) {
/* 175 */       Checks.check(v, 3);
/*     */     }
/* 177 */     nglSecondaryColor3svEXT(MemoryUtil.memAddress(v));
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
/*     */   public static void glSecondaryColor3ivEXT(@NativeType("GLint const *") IntBuffer v) {
/* 191 */     if (Checks.CHECKS) {
/* 192 */       Checks.check(v, 3);
/*     */     }
/* 194 */     nglSecondaryColor3ivEXT(MemoryUtil.memAddress(v));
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
/*     */   public static void glSecondaryColor3fvEXT(@NativeType("GLfloat const *") FloatBuffer v) {
/* 208 */     if (Checks.CHECKS) {
/* 209 */       Checks.check(v, 3);
/*     */     }
/* 211 */     nglSecondaryColor3fvEXT(MemoryUtil.memAddress(v));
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
/*     */   public static void glSecondaryColor3dvEXT(@NativeType("GLdouble const *") DoubleBuffer v) {
/* 225 */     if (Checks.CHECKS) {
/* 226 */       Checks.check(v, 3);
/*     */     }
/* 228 */     nglSecondaryColor3dvEXT(MemoryUtil.memAddress(v));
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
/*     */   public static void glSecondaryColor3ubvEXT(@NativeType("GLubyte const *") ByteBuffer v) {
/* 242 */     if (Checks.CHECKS) {
/* 243 */       Checks.check(v, 3);
/*     */     }
/* 245 */     nglSecondaryColor3ubvEXT(MemoryUtil.memAddress(v));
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
/*     */   public static void glSecondaryColor3usvEXT(@NativeType("GLushort const *") ShortBuffer v) {
/* 259 */     if (Checks.CHECKS) {
/* 260 */       Checks.check(v, 3);
/*     */     }
/* 262 */     nglSecondaryColor3usvEXT(MemoryUtil.memAddress(v));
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
/*     */   public static void glSecondaryColor3uivEXT(@NativeType("GLuint const *") IntBuffer v) {
/* 276 */     if (Checks.CHECKS) {
/* 277 */       Checks.check(v, 3);
/*     */     }
/* 279 */     nglSecondaryColor3uivEXT(MemoryUtil.memAddress(v));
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
/*     */   public static void glSecondaryColorPointerEXT(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/* 296 */     nglSecondaryColorPointerEXT(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glSecondaryColorPointerEXT(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/* 308 */     nglSecondaryColorPointerEXT(size, type, stride, pointer);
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
/*     */   public static void glSecondaryColorPointerEXT(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/* 320 */     nglSecondaryColorPointerEXT(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glSecondaryColorPointerEXT(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/* 332 */     nglSecondaryColorPointerEXT(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glSecondaryColorPointerEXT(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/* 344 */     nglSecondaryColorPointerEXT(size, type, stride, MemoryUtil.memAddress(pointer));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColor3svEXT(@NativeType("GLshort const *") short[] v) {
/* 349 */     long __functionAddress = (GL.getICD()).glSecondaryColor3svEXT;
/* 350 */     if (Checks.CHECKS) {
/* 351 */       Checks.check(__functionAddress);
/* 352 */       Checks.check(v, 3);
/*     */     } 
/* 354 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColor3ivEXT(@NativeType("GLint const *") int[] v) {
/* 359 */     long __functionAddress = (GL.getICD()).glSecondaryColor3ivEXT;
/* 360 */     if (Checks.CHECKS) {
/* 361 */       Checks.check(__functionAddress);
/* 362 */       Checks.check(v, 3);
/*     */     } 
/* 364 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColor3fvEXT(@NativeType("GLfloat const *") float[] v) {
/* 369 */     long __functionAddress = (GL.getICD()).glSecondaryColor3fvEXT;
/* 370 */     if (Checks.CHECKS) {
/* 371 */       Checks.check(__functionAddress);
/* 372 */       Checks.check(v, 3);
/*     */     } 
/* 374 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColor3dvEXT(@NativeType("GLdouble const *") double[] v) {
/* 379 */     long __functionAddress = (GL.getICD()).glSecondaryColor3dvEXT;
/* 380 */     if (Checks.CHECKS) {
/* 381 */       Checks.check(__functionAddress);
/* 382 */       Checks.check(v, 3);
/*     */     } 
/* 384 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColor3usvEXT(@NativeType("GLushort const *") short[] v) {
/* 389 */     long __functionAddress = (GL.getICD()).glSecondaryColor3usvEXT;
/* 390 */     if (Checks.CHECKS) {
/* 391 */       Checks.check(__functionAddress);
/* 392 */       Checks.check(v, 3);
/*     */     } 
/* 394 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColor3uivEXT(@NativeType("GLuint const *") int[] v) {
/* 399 */     long __functionAddress = (GL.getICD()).glSecondaryColor3uivEXT;
/* 400 */     if (Checks.CHECKS) {
/* 401 */       Checks.check(__functionAddress);
/* 402 */       Checks.check(v, 3);
/*     */     } 
/* 404 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColorPointerEXT(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") short[] pointer) {
/* 409 */     long __functionAddress = (GL.getICD()).glSecondaryColorPointerEXT;
/* 410 */     if (Checks.CHECKS) {
/* 411 */       Checks.check(__functionAddress);
/*     */     }
/* 413 */     JNI.callPV(size, type, stride, pointer, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColorPointerEXT(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") int[] pointer) {
/* 418 */     long __functionAddress = (GL.getICD()).glSecondaryColorPointerEXT;
/* 419 */     if (Checks.CHECKS) {
/* 420 */       Checks.check(__functionAddress);
/*     */     }
/* 422 */     JNI.callPV(size, type, stride, pointer, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColorPointerEXT(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") float[] pointer) {
/* 427 */     long __functionAddress = (GL.getICD()).glSecondaryColorPointerEXT;
/* 428 */     if (Checks.CHECKS) {
/* 429 */       Checks.check(__functionAddress);
/*     */     }
/* 431 */     JNI.callPV(size, type, stride, pointer, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glSecondaryColor3bEXT(@NativeType("GLbyte") byte paramByte1, @NativeType("GLbyte") byte paramByte2, @NativeType("GLbyte") byte paramByte3);
/*     */   
/*     */   public static native void glSecondaryColor3sEXT(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*     */   
/*     */   public static native void glSecondaryColor3iEXT(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*     */   
/*     */   public static native void glSecondaryColor3fEXT(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*     */   
/*     */   public static native void glSecondaryColor3dEXT(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*     */   
/*     */   public static native void glSecondaryColor3ubEXT(@NativeType("GLubyte") byte paramByte1, @NativeType("GLubyte") byte paramByte2, @NativeType("GLubyte") byte paramByte3);
/*     */   
/*     */   public static native void glSecondaryColor3usEXT(@NativeType("GLushort") short paramShort1, @NativeType("GLushort") short paramShort2, @NativeType("GLushort") short paramShort3);
/*     */   
/*     */   public static native void glSecondaryColor3uiEXT(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*     */   
/*     */   public static native void nglSecondaryColor3bvEXT(long paramLong);
/*     */   
/*     */   public static native void nglSecondaryColor3svEXT(long paramLong);
/*     */   
/*     */   public static native void nglSecondaryColor3ivEXT(long paramLong);
/*     */   
/*     */   public static native void nglSecondaryColor3fvEXT(long paramLong);
/*     */   
/*     */   public static native void nglSecondaryColor3dvEXT(long paramLong);
/*     */   
/*     */   public static native void nglSecondaryColor3ubvEXT(long paramLong);
/*     */   
/*     */   public static native void nglSecondaryColor3usvEXT(long paramLong);
/*     */   
/*     */   public static native void nglSecondaryColor3uivEXT(long paramLong);
/*     */   
/*     */   public static native void nglSecondaryColorPointerEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTSecondaryColor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */