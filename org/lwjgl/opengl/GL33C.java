/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.LongBuffer;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ import org.lwjgl.system.MemoryUtil;
/*      */ import org.lwjgl.system.NativeType;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class GL33C
/*      */   extends GL32C
/*      */ {
/*      */   public static final int GL_SRC1_COLOR = 35065;
/*      */   public static final int GL_ONE_MINUS_SRC1_COLOR = 35066;
/*      */   public static final int GL_ONE_MINUS_SRC1_ALPHA = 35067;
/*      */   public static final int GL_MAX_DUAL_SOURCE_DRAW_BUFFERS = 35068;
/*      */   public static final int GL_ANY_SAMPLES_PASSED = 35887;
/*      */   public static final int GL_SAMPLER_BINDING = 35097;
/*      */   public static final int GL_RGB10_A2UI = 36975;
/*      */   public static final int GL_TEXTURE_SWIZZLE_R = 36418;
/*      */   public static final int GL_TEXTURE_SWIZZLE_G = 36419;
/*      */   public static final int GL_TEXTURE_SWIZZLE_B = 36420;
/*      */   public static final int GL_TEXTURE_SWIZZLE_A = 36421;
/*      */   public static final int GL_TEXTURE_SWIZZLE_RGBA = 36422;
/*      */   public static final int GL_TIME_ELAPSED = 35007;
/*      */   public static final int GL_TIMESTAMP = 36392;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_DIVISOR = 35070;
/*      */   public static final int GL_INT_2_10_10_10_REV = 36255;
/*      */   
/*      */   static {
/*   91 */     GL.initialize();
/*      */   }
/*      */   protected GL33C() {
/*   94 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBindFragDataLocationIndexed(@NativeType("GLuint") int program, @NativeType("GLuint") int colorNumber, @NativeType("GLuint") int index, @NativeType("GLchar const *") ByteBuffer name) {
/*  113 */     if (Checks.CHECKS) {
/*  114 */       Checks.checkNT1(name);
/*      */     }
/*  116 */     nglBindFragDataLocationIndexed(program, colorNumber, index, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBindFragDataLocationIndexed(@NativeType("GLuint") int program, @NativeType("GLuint") int colorNumber, @NativeType("GLuint") int index, @NativeType("GLchar const *") CharSequence name) {
/*  130 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  132 */       stack.nASCII(name, true);
/*  133 */       long nameEncoded = stack.getPointerAddress();
/*  134 */       nglBindFragDataLocationIndexed(program, colorNumber, index, nameEncoded);
/*      */     } finally {
/*  136 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLint")
/*      */   public static int glGetFragDataIndex(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer name) {
/*  155 */     if (Checks.CHECKS) {
/*  156 */       Checks.checkNT1(name);
/*      */     }
/*  158 */     return nglGetFragDataIndex(program, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLint")
/*      */   public static int glGetFragDataIndex(@NativeType("GLuint") int program, @NativeType("GLchar const *") CharSequence name) {
/*  171 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  173 */       stack.nASCII(name, true);
/*  174 */       long nameEncoded = stack.getPointerAddress();
/*  175 */       return nglGetFragDataIndex(program, nameEncoded);
/*      */     } finally {
/*  177 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenSamplers(@NativeType("GLuint *") IntBuffer samplers) {
/*  198 */     nglGenSamplers(samplers.remaining(), MemoryUtil.memAddress(samplers));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGenSamplers() {
/*  208 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  210 */       IntBuffer samplers = stack.callocInt(1);
/*  211 */       nglGenSamplers(1, MemoryUtil.memAddress(samplers));
/*  212 */       return samplers.get(0);
/*      */     } finally {
/*  214 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteSamplers(@NativeType("GLuint const *") IntBuffer samplers) {
/*  235 */     nglDeleteSamplers(samplers.remaining(), MemoryUtil.memAddress(samplers));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteSamplers(@NativeType("GLuint const *") int sampler) {
/*  244 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  246 */       IntBuffer samplers = stack.ints(sampler);
/*  247 */       nglDeleteSamplers(1, MemoryUtil.memAddress(samplers));
/*      */     } finally {
/*  249 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  318 */     if (Checks.CHECKS) {
/*  319 */       Checks.check(params, 1);
/*      */     }
/*  321 */     nglSamplerParameteriv(sampler, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  339 */     if (Checks.CHECKS) {
/*  340 */       Checks.check(params, 1);
/*      */     }
/*  342 */     nglSamplerParameterfv(sampler, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  360 */     if (Checks.CHECKS) {
/*  361 */       Checks.check(params, 1);
/*      */     }
/*  363 */     nglSamplerParameterIiv(sampler, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint const *") IntBuffer params) {
/*  381 */     if (Checks.CHECKS) {
/*  382 */       Checks.check(params, 1);
/*      */     }
/*  384 */     nglSamplerParameterIuiv(sampler, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  402 */     if (Checks.CHECKS) {
/*  403 */       Checks.check(params, 1);
/*      */     }
/*  405 */     nglGetSamplerParameteriv(sampler, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetSamplerParameteri(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname) {
/*  418 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  420 */       IntBuffer params = stack.callocInt(1);
/*  421 */       nglGetSamplerParameteriv(sampler, pname, MemoryUtil.memAddress(params));
/*  422 */       return params.get(0);
/*      */     } finally {
/*  424 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  443 */     if (Checks.CHECKS) {
/*  444 */       Checks.check(params, 1);
/*      */     }
/*  446 */     nglGetSamplerParameterfv(sampler, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetSamplerParameterf(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname) {
/*  459 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  461 */       FloatBuffer params = stack.callocFloat(1);
/*  462 */       nglGetSamplerParameterfv(sampler, pname, MemoryUtil.memAddress(params));
/*  463 */       return params.get(0);
/*      */     } finally {
/*  465 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  484 */     if (Checks.CHECKS) {
/*  485 */       Checks.check(params, 1);
/*      */     }
/*  487 */     nglGetSamplerParameterIiv(sampler, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetSamplerParameterIi(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname) {
/*  500 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  502 */       IntBuffer params = stack.callocInt(1);
/*  503 */       nglGetSamplerParameterIiv(sampler, pname, MemoryUtil.memAddress(params));
/*  504 */       return params.get(0);
/*      */     } finally {
/*  506 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/*  525 */     if (Checks.CHECKS) {
/*  526 */       Checks.check(params, 1);
/*      */     }
/*  528 */     nglGetSamplerParameterIuiv(sampler, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetSamplerParameterIui(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname) {
/*  541 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  543 */       IntBuffer params = stack.callocInt(1);
/*  544 */       nglGetSamplerParameterIuiv(sampler, pname, MemoryUtil.memAddress(params));
/*  545 */       return params.get(0);
/*      */     } finally {
/*  547 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjecti64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") LongBuffer params) {
/*  578 */     if (Checks.CHECKS) {
/*  579 */       Checks.check(params, 1);
/*      */     }
/*  581 */     nglGetQueryObjecti64v(id, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static long glGetQueryObjecti64(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/*  594 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  596 */       LongBuffer params = stack.callocLong(1);
/*  597 */       nglGetQueryObjecti64v(id, pname, MemoryUtil.memAddress(params));
/*  598 */       return params.get(0);
/*      */     } finally {
/*  600 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjectui64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") LongBuffer params) {
/*  619 */     if (Checks.CHECKS) {
/*  620 */       Checks.check(params, 1);
/*      */     }
/*  622 */     nglGetQueryObjectui64v(id, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static long glGetQueryObjectui64(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/*  635 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  637 */       LongBuffer params = stack.callocLong(1);
/*  638 */       nglGetQueryObjectui64v(id, pname, MemoryUtil.memAddress(params));
/*  639 */       return params.get(0);
/*      */     } finally {
/*  641 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP1uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/*  729 */     if (Checks.CHECKS) {
/*  730 */       Checks.check(value, 1);
/*      */     }
/*  732 */     nglVertexAttribP1uiv(index, type, normalized, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP2uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/*  751 */     if (Checks.CHECKS) {
/*  752 */       Checks.check(value, 1);
/*      */     }
/*  754 */     nglVertexAttribP2uiv(index, type, normalized, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP3uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/*  773 */     if (Checks.CHECKS) {
/*  774 */       Checks.check(value, 1);
/*      */     }
/*  776 */     nglVertexAttribP3uiv(index, type, normalized, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP4uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/*  795 */     if (Checks.CHECKS) {
/*  796 */       Checks.check(value, 1);
/*      */     }
/*  798 */     nglVertexAttribP4uiv(index, type, normalized, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenSamplers(@NativeType("GLuint *") int[] samplers) {
/*  807 */     long __functionAddress = (GL.getICD()).glGenSamplers;
/*  808 */     if (Checks.CHECKS) {
/*  809 */       Checks.check(__functionAddress);
/*      */     }
/*  811 */     JNI.callPV(samplers.length, samplers, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteSamplers(@NativeType("GLuint const *") int[] samplers) {
/*  820 */     long __functionAddress = (GL.getICD()).glDeleteSamplers;
/*  821 */     if (Checks.CHECKS) {
/*  822 */       Checks.check(__functionAddress);
/*      */     }
/*  824 */     JNI.callPV(samplers.length, samplers, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  833 */     long __functionAddress = (GL.getICD()).glSamplerParameteriv;
/*  834 */     if (Checks.CHECKS) {
/*  835 */       Checks.check(__functionAddress);
/*  836 */       Checks.check(params, 1);
/*      */     } 
/*  838 */     JNI.callPV(sampler, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  847 */     long __functionAddress = (GL.getICD()).glSamplerParameterfv;
/*  848 */     if (Checks.CHECKS) {
/*  849 */       Checks.check(__functionAddress);
/*  850 */       Checks.check(params, 1);
/*      */     } 
/*  852 */     JNI.callPV(sampler, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  861 */     long __functionAddress = (GL.getICD()).glSamplerParameterIiv;
/*  862 */     if (Checks.CHECKS) {
/*  863 */       Checks.check(__functionAddress);
/*  864 */       Checks.check(params, 1);
/*      */     } 
/*  866 */     JNI.callPV(sampler, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint const *") int[] params) {
/*  875 */     long __functionAddress = (GL.getICD()).glSamplerParameterIuiv;
/*  876 */     if (Checks.CHECKS) {
/*  877 */       Checks.check(__functionAddress);
/*  878 */       Checks.check(params, 1);
/*      */     } 
/*  880 */     JNI.callPV(sampler, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/*  889 */     long __functionAddress = (GL.getICD()).glGetSamplerParameteriv;
/*  890 */     if (Checks.CHECKS) {
/*  891 */       Checks.check(__functionAddress);
/*  892 */       Checks.check(params, 1);
/*      */     } 
/*  894 */     JNI.callPV(sampler, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/*  903 */     long __functionAddress = (GL.getICD()).glGetSamplerParameterfv;
/*  904 */     if (Checks.CHECKS) {
/*  905 */       Checks.check(__functionAddress);
/*  906 */       Checks.check(params, 1);
/*      */     } 
/*  908 */     JNI.callPV(sampler, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/*  917 */     long __functionAddress = (GL.getICD()).glGetSamplerParameterIiv;
/*  918 */     if (Checks.CHECKS) {
/*  919 */       Checks.check(__functionAddress);
/*  920 */       Checks.check(params, 1);
/*      */     } 
/*  922 */     JNI.callPV(sampler, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/*  931 */     long __functionAddress = (GL.getICD()).glGetSamplerParameterIuiv;
/*  932 */     if (Checks.CHECKS) {
/*  933 */       Checks.check(__functionAddress);
/*  934 */       Checks.check(params, 1);
/*      */     } 
/*  936 */     JNI.callPV(sampler, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjecti64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") long[] params) {
/*  945 */     long __functionAddress = (GL.getICD()).glGetQueryObjecti64v;
/*  946 */     if (Checks.CHECKS) {
/*  947 */       Checks.check(__functionAddress);
/*  948 */       Checks.check(params, 1);
/*      */     } 
/*  950 */     JNI.callPV(id, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjectui64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") long[] params) {
/*  959 */     long __functionAddress = (GL.getICD()).glGetQueryObjectui64v;
/*  960 */     if (Checks.CHECKS) {
/*  961 */       Checks.check(__functionAddress);
/*  962 */       Checks.check(params, 1);
/*      */     } 
/*  964 */     JNI.callPV(id, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP1uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/*  973 */     long __functionAddress = (GL.getICD()).glVertexAttribP1uiv;
/*  974 */     if (Checks.CHECKS) {
/*  975 */       Checks.check(__functionAddress);
/*  976 */       Checks.check(value, 1);
/*      */     } 
/*  978 */     JNI.callPV(index, type, normalized, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP2uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/*  987 */     long __functionAddress = (GL.getICD()).glVertexAttribP2uiv;
/*  988 */     if (Checks.CHECKS) {
/*  989 */       Checks.check(__functionAddress);
/*  990 */       Checks.check(value, 1);
/*      */     } 
/*  992 */     JNI.callPV(index, type, normalized, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP3uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 1001 */     long __functionAddress = (GL.getICD()).glVertexAttribP3uiv;
/* 1002 */     if (Checks.CHECKS) {
/* 1003 */       Checks.check(__functionAddress);
/* 1004 */       Checks.check(value, 1);
/*      */     } 
/* 1006 */     JNI.callPV(index, type, normalized, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP4uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 1015 */     long __functionAddress = (GL.getICD()).glVertexAttribP4uiv;
/* 1016 */     if (Checks.CHECKS) {
/* 1017 */       Checks.check(__functionAddress);
/* 1018 */       Checks.check(value, 1);
/*      */     } 
/* 1020 */     JNI.callPV(index, type, normalized, value, __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void nglBindFragDataLocationIndexed(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native int nglGetFragDataIndex(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGenSamplers(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglDeleteSamplers(int paramInt, long paramLong);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsSampler(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glBindSampler(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glSamplerParameteri(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void glSamplerParameterf(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void nglSamplerParameteriv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglSamplerParameterfv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglSamplerParameterIiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglSamplerParameterIuiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetSamplerParameteriv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetSamplerParameterfv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetSamplerParameterIiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetSamplerParameterIuiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glQueryCounter(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void nglGetQueryObjecti64v(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetQueryObjectui64v(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glVertexAttribDivisor(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glVertexAttribP1ui(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glVertexAttribP2ui(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glVertexAttribP3ui(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glVertexAttribP4ui(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void nglVertexAttribP1uiv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttribP2uiv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttribP3uiv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttribP4uiv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL33C.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */