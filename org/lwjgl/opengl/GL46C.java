/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GL46C
/*     */   extends GL45C
/*     */ {
/*     */   public static final int GL_PARAMETER_BUFFER = 33006;
/*     */   public static final int GL_PARAMETER_BUFFER_BINDING = 33007;
/*     */   public static final int GL_VERTICES_SUBMITTED = 33518;
/*     */   public static final int GL_PRIMITIVES_SUBMITTED = 33519;
/*     */   public static final int GL_VERTEX_SHADER_INVOCATIONS = 33520;
/*     */   public static final int GL_TESS_CONTROL_SHADER_PATCHES = 33521;
/*     */   public static final int GL_TESS_EVALUATION_SHADER_INVOCATIONS = 33522;
/*     */   public static final int GL_GEOMETRY_SHADER_PRIMITIVES_EMITTED = 33523;
/*     */   public static final int GL_FRAGMENT_SHADER_INVOCATIONS = 33524;
/*     */   public static final int GL_COMPUTE_SHADER_INVOCATIONS = 33525;
/*     */   public static final int GL_CLIPPING_INPUT_PRIMITIVES = 33526;
/*     */   public static final int GL_CLIPPING_OUTPUT_PRIMITIVES = 33527;
/*     */   public static final int GL_POLYGON_OFFSET_CLAMP = 36379;
/*     */   public static final int GL_CONTEXT_FLAG_NO_ERROR_BIT = 8;
/*     */   public static final int GL_SHADER_BINARY_FORMAT_SPIR_V = 38225;
/*     */   public static final int GL_SPIR_V_BINARY = 38226;
/*     */   public static final int GL_SPIR_V_EXTENSIONS = 38227;
/*     */   public static final int GL_NUM_SPIR_V_EXTENSIONS = 38228;
/*     */   public static final int GL_TEXTURE_MAX_ANISOTROPY = 34046;
/*     */   public static final int GL_MAX_TEXTURE_MAX_ANISOTROPY = 34047;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_OVERFLOW = 33516;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_STREAM_OVERFLOW = 33517;
/*     */   
/*     */   static {
/*  97 */     GL.initialize();
/*     */   }
/*     */   protected GL46C() {
/* 100 */     throw new UnsupportedOperationException();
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
/*     */   public static void glMultiDrawArraysIndirectCount(@NativeType("GLenum") int mode, @NativeType("void const *") ByteBuffer indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 124 */     if (Checks.CHECKS) {
/* 125 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 16 : stride));
/*     */     }
/* 127 */     nglMultiDrawArraysIndirectCount(mode, MemoryUtil.memAddress(indirect), drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawArraysIndirectCount(@NativeType("GLenum") int mode, @NativeType("void const *") long indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 146 */     nglMultiDrawArraysIndirectCount(mode, indirect, drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawArraysIndirectCount(@NativeType("GLenum") int mode, @NativeType("void const *") IntBuffer indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 165 */     if (Checks.CHECKS) {
/* 166 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 16 : stride) >> 2);
/*     */     }
/* 168 */     nglMultiDrawArraysIndirectCount(mode, MemoryUtil.memAddress(indirect), drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawElementsIndirectCount(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 193 */     if (Checks.CHECKS) {
/* 194 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 20 : stride));
/*     */     }
/* 196 */     nglMultiDrawElementsIndirectCount(mode, type, MemoryUtil.memAddress(indirect), drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawElementsIndirectCount(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") long indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 216 */     nglMultiDrawElementsIndirectCount(mode, type, indirect, drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawElementsIndirectCount(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 236 */     if (Checks.CHECKS) {
/* 237 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 20 : stride) >> 2);
/*     */     }
/* 239 */     nglMultiDrawElementsIndirectCount(mode, type, MemoryUtil.memAddress(indirect), drawcount, maxdrawcount, stride);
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
/*     */   public static void glSpecializeShader(@NativeType("GLuint") int shader, @NativeType("GLchar const *") ByteBuffer pEntryPoint, @NativeType("GLuint const *") IntBuffer pConstantIndex, @NativeType("GLuint const *") IntBuffer pConstantValue) {
/* 305 */     if (Checks.CHECKS) {
/* 306 */       Checks.checkNT1(pEntryPoint);
/* 307 */       Checks.check(pConstantValue, pConstantIndex.remaining());
/*     */     } 
/* 309 */     nglSpecializeShader(shader, MemoryUtil.memAddress(pEntryPoint), pConstantIndex.remaining(), MemoryUtil.memAddress(pConstantIndex), MemoryUtil.memAddress(pConstantValue));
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
/*     */   public static void glSpecializeShader(@NativeType("GLuint") int shader, @NativeType("GLchar const *") CharSequence pEntryPoint, @NativeType("GLuint const *") IntBuffer pConstantIndex, @NativeType("GLuint const *") IntBuffer pConstantValue) {
/* 345 */     if (Checks.CHECKS) {
/* 346 */       Checks.check(pConstantValue, pConstantIndex.remaining());
/*     */     }
/* 348 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 350 */       stack.nUTF8(pEntryPoint, true);
/* 351 */       long pEntryPointEncoded = stack.getPointerAddress();
/* 352 */       nglSpecializeShader(shader, pEntryPointEncoded, pConstantIndex.remaining(), MemoryUtil.memAddress(pConstantIndex), MemoryUtil.memAddress(pConstantValue));
/*     */     } finally {
/* 354 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiDrawArraysIndirectCount(@NativeType("GLenum") int mode, @NativeType("void const *") int[] indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 364 */     long __functionAddress = (GL.getICD()).glMultiDrawArraysIndirectCount;
/* 365 */     if (Checks.CHECKS) {
/* 366 */       Checks.check(__functionAddress);
/* 367 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 16 : stride) >> 2);
/*     */     } 
/* 369 */     JNI.callPPV(mode, indirect, drawcount, maxdrawcount, stride, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiDrawElementsIndirectCount(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") int[] indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 378 */     long __functionAddress = (GL.getICD()).glMultiDrawElementsIndirectCount;
/* 379 */     if (Checks.CHECKS) {
/* 380 */       Checks.check(__functionAddress);
/* 381 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 20 : stride) >> 2);
/*     */     } 
/* 383 */     JNI.callPPV(mode, type, indirect, drawcount, maxdrawcount, stride, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSpecializeShader(@NativeType("GLuint") int shader, @NativeType("GLchar const *") ByteBuffer pEntryPoint, @NativeType("GLuint const *") int[] pConstantIndex, @NativeType("GLuint const *") int[] pConstantValue) {
/* 392 */     long __functionAddress = (GL.getICD()).glSpecializeShader;
/* 393 */     if (Checks.CHECKS) {
/* 394 */       Checks.check(__functionAddress);
/* 395 */       Checks.checkNT1(pEntryPoint);
/* 396 */       Checks.check(pConstantValue, pConstantIndex.length);
/*     */     } 
/* 398 */     JNI.callPPPV(shader, MemoryUtil.memAddress(pEntryPoint), pConstantIndex.length, pConstantIndex, pConstantValue, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSpecializeShader(@NativeType("GLuint") int shader, @NativeType("GLchar const *") CharSequence pEntryPoint, @NativeType("GLuint const *") int[] pConstantIndex, @NativeType("GLuint const *") int[] pConstantValue) {
/* 407 */     long __functionAddress = (GL.getICD()).glSpecializeShader;
/* 408 */     if (Checks.CHECKS) {
/* 409 */       Checks.check(__functionAddress);
/* 410 */       Checks.check(pConstantValue, pConstantIndex.length);
/*     */     } 
/* 412 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 414 */       stack.nUTF8(pEntryPoint, true);
/* 415 */       long pEntryPointEncoded = stack.getPointerAddress();
/* 416 */       JNI.callPPPV(shader, pEntryPointEncoded, pConstantIndex.length, pConstantIndex, pConstantValue, __functionAddress);
/*     */     } finally {
/* 418 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static native void nglMultiDrawArraysIndirectCount(int paramInt1, long paramLong1, long paramLong2, int paramInt2, int paramInt3);
/*     */   
/*     */   public static native void nglMultiDrawElementsIndirectCount(int paramInt1, int paramInt2, long paramLong1, long paramLong2, int paramInt3, int paramInt4);
/*     */   
/*     */   public static native void glPolygonOffsetClamp(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*     */   
/*     */   public static native void nglSpecializeShader(int paramInt1, long paramLong1, int paramInt2, long paramLong2, long paramLong3);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL46C.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */