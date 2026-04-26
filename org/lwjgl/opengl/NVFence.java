/*     */ package org.lwjgl.opengl;
/*     */ 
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
/*     */ public class NVFence
/*     */ {
/*     */   public static final int GL_ALL_COMPLETED_NV = 34034;
/*     */   public static final int GL_FENCE_STATUS_NV = 34035;
/*     */   public static final int GL_FENCE_CONDITION_NV = 34036;
/*     */   
/*     */   static {
/*  46 */     GL.initialize();
/*     */   }
/*     */   protected NVFence() {
/*  49 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  53 */     return Checks.checkFunctions(new long[] { caps.glDeleteFencesNV, caps.glGenFencesNV, caps.glIsFenceNV, caps.glTestFenceNV, caps.glGetFenceivNV, caps.glFinishFenceNV, caps.glSetFenceNV });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteFencesNV(@NativeType("GLuint const *") IntBuffer fences) {
/*  63 */     nglDeleteFencesNV(fences.remaining(), MemoryUtil.memAddress(fences));
/*     */   }
/*     */   
/*     */   public static void glDeleteFencesNV(@NativeType("GLuint const *") int fence) {
/*  67 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  69 */       IntBuffer fences = stack.ints(fence);
/*  70 */       nglDeleteFencesNV(1, MemoryUtil.memAddress(fences));
/*     */     } finally {
/*  72 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenFencesNV(@NativeType("GLuint *") IntBuffer fences) {
/*  81 */     nglGenFencesNV(fences.remaining(), MemoryUtil.memAddress(fences));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenFencesNV() {
/*  86 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  88 */       IntBuffer fences = stack.callocInt(1);
/*  89 */       nglGenFencesNV(1, MemoryUtil.memAddress(fences));
/*  90 */       return fences.get(0);
/*     */     } finally {
/*  92 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */   public static void glGetFenceivNV(@NativeType("GLuint") int fence, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 111 */     if (Checks.CHECKS) {
/* 112 */       Checks.check(params, 1);
/*     */     }
/* 114 */     nglGetFenceivNV(fence, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetFenceiNV(@NativeType("GLuint") int fence, @NativeType("GLenum") int pname) {
/* 119 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 121 */       IntBuffer params = stack.callocInt(1);
/* 122 */       nglGetFenceivNV(fence, pname, MemoryUtil.memAddress(params));
/* 123 */       return params.get(0);
/*     */     } finally {
/* 125 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */   public static void glDeleteFencesNV(@NativeType("GLuint const *") int[] fences) {
/* 139 */     long __functionAddress = (GL.getICD()).glDeleteFencesNV;
/* 140 */     if (Checks.CHECKS) {
/* 141 */       Checks.check(__functionAddress);
/*     */     }
/* 143 */     JNI.callPV(fences.length, fences, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenFencesNV(@NativeType("GLuint *") int[] fences) {
/* 148 */     long __functionAddress = (GL.getICD()).glGenFencesNV;
/* 149 */     if (Checks.CHECKS) {
/* 150 */       Checks.check(__functionAddress);
/*     */     }
/* 152 */     JNI.callPV(fences.length, fences, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetFenceivNV(@NativeType("GLuint") int fence, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 157 */     long __functionAddress = (GL.getICD()).glGetFenceivNV;
/* 158 */     if (Checks.CHECKS) {
/* 159 */       Checks.check(__functionAddress);
/* 160 */       Checks.check(params, 1);
/*     */     } 
/* 162 */     JNI.callPV(fence, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglDeleteFencesNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGenFencesNV(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsFenceNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glTestFenceNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglGetFenceivNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glFinishFenceNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glSetFenceNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVFence.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */