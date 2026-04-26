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
/*     */ public class NVTransformFeedback2
/*     */ {
/*     */   public static final int GL_TRANSFORM_FEEDBACK_NV = 36386;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_PAUSED_NV = 36387;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_ACTIVE_NV = 36388;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BINDING_NV = 36389;
/*     */   
/*     */   static {
/*  46 */     GL.initialize();
/*     */   }
/*     */   protected NVTransformFeedback2() {
/*  49 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  53 */     return Checks.checkFunctions(new long[] { caps.glBindTransformFeedbackNV, caps.glDeleteTransformFeedbacksNV, caps.glGenTransformFeedbacksNV, caps.glIsTransformFeedbackNV, caps.glPauseTransformFeedbackNV, caps.glResumeTransformFeedbackNV, caps.glDrawTransformFeedbackNV });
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
/*     */   public static void glDeleteTransformFeedbacksNV(@NativeType("GLuint const *") IntBuffer ids) {
/*  68 */     nglDeleteTransformFeedbacksNV(ids.remaining(), MemoryUtil.memAddress(ids));
/*     */   }
/*     */   
/*     */   public static void glDeleteTransformFeedbacksNV(@NativeType("GLuint const *") int id) {
/*  72 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  74 */       IntBuffer ids = stack.ints(id);
/*  75 */       nglDeleteTransformFeedbacksNV(1, MemoryUtil.memAddress(ids));
/*     */     } finally {
/*  77 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenTransformFeedbacksNV(@NativeType("GLuint *") IntBuffer ids) {
/*  86 */     if (Checks.CHECKS) {
/*  87 */       Checks.check(ids, 1);
/*     */     }
/*  89 */     nglGenTransformFeedbacksNV(ids.remaining(), MemoryUtil.memAddress(ids));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenTransformFeedbacksNV() {
/*  94 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  96 */       IntBuffer ids = stack.callocInt(1);
/*  97 */       nglGenTransformFeedbacksNV(1, MemoryUtil.memAddress(ids));
/*  98 */       return ids.get(0);
/*     */     } finally {
/* 100 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteTransformFeedbacksNV(@NativeType("GLuint const *") int[] ids) {
/* 123 */     long __functionAddress = (GL.getICD()).glDeleteTransformFeedbacksNV;
/* 124 */     if (Checks.CHECKS) {
/* 125 */       Checks.check(__functionAddress);
/*     */     }
/* 127 */     JNI.callPV(ids.length, ids, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenTransformFeedbacksNV(@NativeType("GLuint *") int[] ids) {
/* 132 */     long __functionAddress = (GL.getICD()).glGenTransformFeedbacksNV;
/* 133 */     if (Checks.CHECKS) {
/* 134 */       Checks.check(__functionAddress);
/* 135 */       Checks.check(ids, 1);
/*     */     } 
/* 137 */     JNI.callPV(ids.length, ids, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glBindTransformFeedbackNV(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void nglDeleteTransformFeedbacksNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGenTransformFeedbacksNV(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsTransformFeedbackNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glPauseTransformFeedbackNV();
/*     */   
/*     */   public static native void glResumeTransformFeedbackNV();
/*     */   
/*     */   public static native void glDrawTransformFeedbackNV(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVTransformFeedback2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */