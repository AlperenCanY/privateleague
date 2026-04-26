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
/*     */ public class ARBGPUShaderInt64
/*     */ {
/*     */   public static final int GL_INT64_ARB = 5134;
/*     */   public static final int GL_UNSIGNED_INT64_ARB = 5135;
/*     */   public static final int GL_INT64_VEC2_ARB = 36841;
/*     */   public static final int GL_INT64_VEC3_ARB = 36842;
/*     */   public static final int GL_INT64_VEC4_ARB = 36843;
/*     */   public static final int GL_UNSIGNED_INT64_VEC2_ARB = 36853;
/*     */   public static final int GL_UNSIGNED_INT64_VEC3_ARB = 36854;
/*     */   public static final int GL_UNSIGNED_INT64_VEC4_ARB = 36855;
/*     */   
/*     */   static {
/*  46 */     GL.initialize();
/*     */   }
/*     */   protected ARBGPUShaderInt64() {
/*  49 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  53 */     return Checks.checkFunctions(new long[] { caps.glUniform1i64ARB, caps.glUniform1i64vARB, caps.glProgramUniform1i64ARB, caps.glProgramUniform1i64vARB, caps.glUniform2i64ARB, caps.glUniform2i64vARB, caps.glProgramUniform2i64ARB, caps.glProgramUniform2i64vARB, caps.glUniform3i64ARB, caps.glUniform3i64vARB, caps.glProgramUniform3i64ARB, caps.glProgramUniform3i64vARB, caps.glUniform4i64ARB, caps.glUniform4i64vARB, caps.glProgramUniform4i64ARB, caps.glProgramUniform4i64vARB, caps.glUniform1ui64ARB, caps.glUniform1ui64vARB, caps.glProgramUniform1ui64ARB, caps.glProgramUniform1ui64vARB, caps.glUniform2ui64ARB, caps.glUniform2ui64vARB, caps.glProgramUniform2ui64ARB, caps.glProgramUniform2ui64vARB, caps.glUniform3ui64ARB, caps.glUniform3ui64vARB, caps.glProgramUniform3ui64ARB, caps.glProgramUniform3ui64vARB, caps.glUniform4ui64ARB, caps.glUniform4ui64vARB, caps.glProgramUniform4ui64ARB, caps.glProgramUniform4ui64vARB, caps.glGetUniformi64vARB, caps.glGetUniformui64vARB, caps.glGetnUniformi64vARB, caps.glGetnUniformui64vARB });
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
/*     */   public static void glUniform1i64vARB(@NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer value) {
/*  91 */     nglUniform1i64vARB(location, value.remaining(), MemoryUtil.memAddress(value));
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
/*     */   public static void glProgramUniform1i64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer value) {
/* 122 */     nglProgramUniform1i64vARB(program, location, value.remaining(), MemoryUtil.memAddress(value));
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
/*     */   public static void glUniform2i64vARB(@NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer value) {
/* 152 */     nglUniform2i64vARB(location, value.remaining() >> 1, MemoryUtil.memAddress(value));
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
/*     */   public static void glProgramUniform2i64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer value) {
/* 184 */     nglProgramUniform2i64vARB(program, location, value.remaining() >> 1, MemoryUtil.memAddress(value));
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
/*     */   public static void glUniform3i64vARB(@NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer value) {
/* 215 */     nglUniform3i64vARB(location, value.remaining() / 3, MemoryUtil.memAddress(value));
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
/*     */   public static void glProgramUniform3i64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer value) {
/* 248 */     nglProgramUniform3i64vARB(program, location, value.remaining() / 3, MemoryUtil.memAddress(value));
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
/*     */   public static void glUniform4i64vARB(@NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer value) {
/* 280 */     nglUniform4i64vARB(location, value.remaining() >> 2, MemoryUtil.memAddress(value));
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
/*     */   public static void glProgramUniform4i64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer value) {
/* 314 */     nglProgramUniform4i64vARB(program, location, value.remaining() >> 2, MemoryUtil.memAddress(value));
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
/*     */   public static void glUniform1ui64vARB(@NativeType("GLint") int location, @NativeType("GLuint64 const *") LongBuffer value) {
/* 343 */     nglUniform1ui64vARB(location, value.remaining(), MemoryUtil.memAddress(value));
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
/*     */   public static void glProgramUniform1ui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 const *") LongBuffer value) {
/* 374 */     nglProgramUniform1ui64vARB(program, location, value.remaining(), MemoryUtil.memAddress(value));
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
/*     */   public static void glUniform2ui64vARB(@NativeType("GLint") int location, @NativeType("GLuint64 const *") LongBuffer value) {
/* 404 */     nglUniform2ui64vARB(location, value.remaining() >> 1, MemoryUtil.memAddress(value));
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
/*     */   public static void glProgramUniform2ui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 const *") LongBuffer value) {
/* 436 */     nglProgramUniform2ui64vARB(program, location, value.remaining() >> 1, MemoryUtil.memAddress(value));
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
/*     */   public static void glUniform3ui64vARB(@NativeType("GLint") int location, @NativeType("GLuint64 const *") LongBuffer value) {
/* 467 */     nglUniform3ui64vARB(location, value.remaining() / 3, MemoryUtil.memAddress(value));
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
/*     */   public static void glProgramUniform3ui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 const *") LongBuffer value) {
/* 500 */     nglProgramUniform3ui64vARB(program, location, value.remaining() / 3, MemoryUtil.memAddress(value));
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
/*     */   public static void glUniform4ui64vARB(@NativeType("GLint") int location, @NativeType("GLuint64 const *") LongBuffer value) {
/* 532 */     nglUniform4ui64vARB(location, value.remaining() >> 2, MemoryUtil.memAddress(value));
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
/*     */   public static void glProgramUniform4ui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 const *") LongBuffer value) {
/* 566 */     nglProgramUniform4ui64vARB(program, location, value.remaining() >> 2, MemoryUtil.memAddress(value));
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
/*     */   public static void glGetUniformi64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer params) {
/* 582 */     if (Checks.CHECKS) {
/* 583 */       Checks.check(params, 1);
/*     */     }
/* 585 */     nglGetUniformi64vARB(program, location, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetUniformi64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 596 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 598 */       LongBuffer params = stack.callocLong(1);
/* 599 */       nglGetUniformi64vARB(program, location, MemoryUtil.memAddress(params));
/* 600 */       return params.get(0);
/*     */     } finally {
/* 602 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetUniformui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 *") LongBuffer params) {
/* 619 */     if (Checks.CHECKS) {
/* 620 */       Checks.check(params, 1);
/*     */     }
/* 622 */     nglGetUniformui64vARB(program, location, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetUniformui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 633 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 635 */       LongBuffer params = stack.callocLong(1);
/* 636 */       nglGetUniformui64vARB(program, location, MemoryUtil.memAddress(params));
/* 637 */       return params.get(0);
/*     */     } finally {
/* 639 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetnUniformi64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") LongBuffer params) {
/* 660 */     nglGetnUniformi64vARB(program, location, params.remaining(), MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetnUniformi64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 671 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 673 */       LongBuffer params = stack.callocLong(1);
/* 674 */       nglGetnUniformi64vARB(program, location, 1, MemoryUtil.memAddress(params));
/* 675 */       return params.get(0);
/*     */     } finally {
/* 677 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetnUniformui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 *") LongBuffer params) {
/* 698 */     nglGetnUniformui64vARB(program, location, params.remaining(), MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetnUniformui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 709 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 711 */       LongBuffer params = stack.callocLong(1);
/* 712 */       nglGetnUniformui64vARB(program, location, 1, MemoryUtil.memAddress(params));
/* 713 */       return params.get(0);
/*     */     } finally {
/* 715 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform1i64vARB(@NativeType("GLint") int location, @NativeType("GLint64 *") long[] value) {
/* 721 */     long __functionAddress = (GL.getICD()).glUniform1i64vARB;
/* 722 */     if (Checks.CHECKS) {
/* 723 */       Checks.check(__functionAddress);
/*     */     }
/* 725 */     JNI.callPV(location, value.length, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform1i64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") long[] value) {
/* 730 */     long __functionAddress = (GL.getICD()).glProgramUniform1i64vARB;
/* 731 */     if (Checks.CHECKS) {
/* 732 */       Checks.check(__functionAddress);
/*     */     }
/* 734 */     JNI.callPV(program, location, value.length, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform2i64vARB(@NativeType("GLint") int location, @NativeType("GLint64 *") long[] value) {
/* 739 */     long __functionAddress = (GL.getICD()).glUniform2i64vARB;
/* 740 */     if (Checks.CHECKS) {
/* 741 */       Checks.check(__functionAddress);
/*     */     }
/* 743 */     JNI.callPV(location, value.length >> 1, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform2i64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") long[] value) {
/* 748 */     long __functionAddress = (GL.getICD()).glProgramUniform2i64vARB;
/* 749 */     if (Checks.CHECKS) {
/* 750 */       Checks.check(__functionAddress);
/*     */     }
/* 752 */     JNI.callPV(program, location, value.length >> 1, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform3i64vARB(@NativeType("GLint") int location, @NativeType("GLint64 *") long[] value) {
/* 757 */     long __functionAddress = (GL.getICD()).glUniform3i64vARB;
/* 758 */     if (Checks.CHECKS) {
/* 759 */       Checks.check(__functionAddress);
/*     */     }
/* 761 */     JNI.callPV(location, value.length / 3, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform3i64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") long[] value) {
/* 766 */     long __functionAddress = (GL.getICD()).glProgramUniform3i64vARB;
/* 767 */     if (Checks.CHECKS) {
/* 768 */       Checks.check(__functionAddress);
/*     */     }
/* 770 */     JNI.callPV(program, location, value.length / 3, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform4i64vARB(@NativeType("GLint") int location, @NativeType("GLint64 *") long[] value) {
/* 775 */     long __functionAddress = (GL.getICD()).glUniform4i64vARB;
/* 776 */     if (Checks.CHECKS) {
/* 777 */       Checks.check(__functionAddress);
/*     */     }
/* 779 */     JNI.callPV(location, value.length >> 2, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform4i64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") long[] value) {
/* 784 */     long __functionAddress = (GL.getICD()).glProgramUniform4i64vARB;
/* 785 */     if (Checks.CHECKS) {
/* 786 */       Checks.check(__functionAddress);
/*     */     }
/* 788 */     JNI.callPV(program, location, value.length >> 2, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform1ui64vARB(@NativeType("GLint") int location, @NativeType("GLuint64 const *") long[] value) {
/* 793 */     long __functionAddress = (GL.getICD()).glUniform1ui64vARB;
/* 794 */     if (Checks.CHECKS) {
/* 795 */       Checks.check(__functionAddress);
/*     */     }
/* 797 */     JNI.callPV(location, value.length, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform1ui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 const *") long[] value) {
/* 802 */     long __functionAddress = (GL.getICD()).glProgramUniform1ui64vARB;
/* 803 */     if (Checks.CHECKS) {
/* 804 */       Checks.check(__functionAddress);
/*     */     }
/* 806 */     JNI.callPV(program, location, value.length, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform2ui64vARB(@NativeType("GLint") int location, @NativeType("GLuint64 const *") long[] value) {
/* 811 */     long __functionAddress = (GL.getICD()).glUniform2ui64vARB;
/* 812 */     if (Checks.CHECKS) {
/* 813 */       Checks.check(__functionAddress);
/*     */     }
/* 815 */     JNI.callPV(location, value.length >> 1, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform2ui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 const *") long[] value) {
/* 820 */     long __functionAddress = (GL.getICD()).glProgramUniform2ui64vARB;
/* 821 */     if (Checks.CHECKS) {
/* 822 */       Checks.check(__functionAddress);
/*     */     }
/* 824 */     JNI.callPV(program, location, value.length >> 1, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform3ui64vARB(@NativeType("GLint") int location, @NativeType("GLuint64 const *") long[] value) {
/* 829 */     long __functionAddress = (GL.getICD()).glUniform3ui64vARB;
/* 830 */     if (Checks.CHECKS) {
/* 831 */       Checks.check(__functionAddress);
/*     */     }
/* 833 */     JNI.callPV(location, value.length / 3, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform3ui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 const *") long[] value) {
/* 838 */     long __functionAddress = (GL.getICD()).glProgramUniform3ui64vARB;
/* 839 */     if (Checks.CHECKS) {
/* 840 */       Checks.check(__functionAddress);
/*     */     }
/* 842 */     JNI.callPV(program, location, value.length / 3, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform4ui64vARB(@NativeType("GLint") int location, @NativeType("GLuint64 const *") long[] value) {
/* 847 */     long __functionAddress = (GL.getICD()).glUniform4ui64vARB;
/* 848 */     if (Checks.CHECKS) {
/* 849 */       Checks.check(__functionAddress);
/*     */     }
/* 851 */     JNI.callPV(location, value.length >> 2, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform4ui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 const *") long[] value) {
/* 856 */     long __functionAddress = (GL.getICD()).glProgramUniform4ui64vARB;
/* 857 */     if (Checks.CHECKS) {
/* 858 */       Checks.check(__functionAddress);
/*     */     }
/* 860 */     JNI.callPV(program, location, value.length >> 2, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetUniformi64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") long[] params) {
/* 865 */     long __functionAddress = (GL.getICD()).glGetUniformi64vARB;
/* 866 */     if (Checks.CHECKS) {
/* 867 */       Checks.check(__functionAddress);
/* 868 */       Checks.check(params, 1);
/*     */     } 
/* 870 */     JNI.callPV(program, location, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetUniformui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 *") long[] params) {
/* 875 */     long __functionAddress = (GL.getICD()).glGetUniformui64vARB;
/* 876 */     if (Checks.CHECKS) {
/* 877 */       Checks.check(__functionAddress);
/* 878 */       Checks.check(params, 1);
/*     */     } 
/* 880 */     JNI.callPV(program, location, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetnUniformi64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64 *") long[] params) {
/* 885 */     long __functionAddress = (GL.getICD()).glGetnUniformi64vARB;
/* 886 */     if (Checks.CHECKS) {
/* 887 */       Checks.check(__functionAddress);
/*     */     }
/* 889 */     JNI.callPV(program, location, params.length, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetnUniformui64vARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64 *") long[] params) {
/* 894 */     long __functionAddress = (GL.getICD()).glGetnUniformui64vARB;
/* 895 */     if (Checks.CHECKS) {
/* 896 */       Checks.check(__functionAddress);
/*     */     }
/* 898 */     JNI.callPV(program, location, params.length, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glUniform1i64ARB(@NativeType("GLint") int paramInt, @NativeType("GLint64") long paramLong);
/*     */   
/*     */   public static native void nglUniform1i64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniform1i64ARB(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint64") long paramLong);
/*     */   
/*     */   public static native void nglProgramUniform1i64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glUniform2i64ARB(@NativeType("GLint") int paramInt, @NativeType("GLint64") long paramLong1, @NativeType("GLint64") long paramLong2);
/*     */   
/*     */   public static native void nglUniform2i64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniform2i64ARB(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint64") long paramLong1, @NativeType("GLint64") long paramLong2);
/*     */   
/*     */   public static native void nglProgramUniform2i64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glUniform3i64ARB(@NativeType("GLint") int paramInt, @NativeType("GLint64") long paramLong1, @NativeType("GLint64") long paramLong2, @NativeType("GLint64") long paramLong3);
/*     */   
/*     */   public static native void nglUniform3i64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniform3i64ARB(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint64") long paramLong1, @NativeType("GLint64") long paramLong2, @NativeType("GLint64") long paramLong3);
/*     */   
/*     */   public static native void nglProgramUniform3i64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glUniform4i64ARB(@NativeType("GLint") int paramInt, @NativeType("GLint64") long paramLong1, @NativeType("GLint64") long paramLong2, @NativeType("GLint64") long paramLong3, @NativeType("GLint64") long paramLong4);
/*     */   
/*     */   public static native void nglUniform4i64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniform4i64ARB(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint64") long paramLong1, @NativeType("GLint64") long paramLong2, @NativeType("GLint64") long paramLong3, @NativeType("GLint64") long paramLong4);
/*     */   
/*     */   public static native void nglProgramUniform4i64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glUniform1ui64ARB(@NativeType("GLint") int paramInt, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void nglUniform1ui64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniform1ui64ARB(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void nglProgramUniform1ui64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glUniform2ui64ARB(@NativeType("GLint") int paramInt, @NativeType("GLuint64") long paramLong1, @NativeType("GLuint64") long paramLong2);
/*     */   
/*     */   public static native void nglUniform2ui64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniform2ui64ARB(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint64") long paramLong1, @NativeType("GLuint64") long paramLong2);
/*     */   
/*     */   public static native void nglProgramUniform2ui64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glUniform3ui64ARB(@NativeType("GLint") int paramInt, @NativeType("GLuint64") long paramLong1, @NativeType("GLuint64") long paramLong2, @NativeType("GLuint64") long paramLong3);
/*     */   
/*     */   public static native void nglUniform3ui64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniform3ui64ARB(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint64") long paramLong1, @NativeType("GLuint64") long paramLong2, @NativeType("GLuint64") long paramLong3);
/*     */   
/*     */   public static native void nglProgramUniform3ui64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glUniform4ui64ARB(@NativeType("GLint") int paramInt, @NativeType("GLuint64") long paramLong1, @NativeType("GLuint64") long paramLong2, @NativeType("GLuint64") long paramLong3, @NativeType("GLuint64") long paramLong4);
/*     */   
/*     */   public static native void nglUniform4ui64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniform4ui64ARB(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint64") long paramLong1, @NativeType("GLuint64") long paramLong2, @NativeType("GLuint64") long paramLong3, @NativeType("GLuint64") long paramLong4);
/*     */   
/*     */   public static native void nglProgramUniform4ui64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void nglGetUniformi64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetUniformui64vARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetnUniformi64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void nglGetnUniformui64vARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBGPUShaderInt64.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */