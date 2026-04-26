/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EXTGPUShader4
/*     */ {
/*     */   public static final int GL_VERTEX_ATTRIB_ARRAY_INTEGER_EXT = 35069;
/*     */   public static final int GL_SAMPLER_1D_ARRAY_EXT = 36288;
/*     */   public static final int GL_SAMPLER_2D_ARRAY_EXT = 36289;
/*     */   public static final int GL_SAMPLER_BUFFER_EXT = 36290;
/*     */   public static final int GL_SAMPLER_1D_ARRAY_SHADOW_EXT = 36291;
/*     */   public static final int GL_SAMPLER_2D_ARRAY_SHADOW_EXT = 36292;
/*     */   public static final int GL_SAMPLER_CUBE_SHADOW_EXT = 36293;
/*     */   public static final int GL_UNSIGNED_INT_VEC2_EXT = 36294;
/*     */   public static final int GL_UNSIGNED_INT_VEC3_EXT = 36295;
/*     */   public static final int GL_UNSIGNED_INT_VEC4_EXT = 36296;
/*     */   public static final int GL_INT_SAMPLER_1D_EXT = 36297;
/*     */   public static final int GL_INT_SAMPLER_2D_EXT = 36298;
/*     */   public static final int GL_INT_SAMPLER_3D_EXT = 36299;
/*     */   public static final int GL_INT_SAMPLER_CUBE_EXT = 36300;
/*     */   public static final int GL_INT_SAMPLER_2D_RECT_EXT = 36301;
/*     */   public static final int GL_INT_SAMPLER_1D_ARRAY_EXT = 36302;
/*     */   public static final int GL_INT_SAMPLER_2D_ARRAY_EXT = 36303;
/*     */   public static final int GL_INT_SAMPLER_BUFFER_EXT = 36304;
/*     */   public static final int GL_UNSIGNED_INT_SAMPLER_1D_EXT = 36305;
/*     */   public static final int GL_UNSIGNED_INT_SAMPLER_2D_EXT = 36306;
/*     */   public static final int GL_UNSIGNED_INT_SAMPLER_3D_EXT = 36307;
/*     */   public static final int GL_UNSIGNED_INT_SAMPLER_CUBE_EXT = 36308;
/*     */   public static final int GL_UNSIGNED_INT_SAMPLER_2D_RECT_EXT = 36309;
/*     */   public static final int GL_UNSIGNED_INT_SAMPLER_1D_ARRAY_EXT = 36310;
/*     */   public static final int GL_UNSIGNED_INT_SAMPLER_2D_ARRAY_EXT = 36311;
/*     */   public static final int GL_UNSIGNED_INT_SAMPLER_BUFFER_EXT = 36312;
/*     */   public static final int GL_MIN_PROGRAM_TEXEL_OFFSET_EXT = 35076;
/*     */   public static final int GL_MAX_PROGRAM_TEXEL_OFFSET_EXT = 35077;
/*     */   
/*     */   static {
/* 108 */     GL.initialize();
/*     */   }
/*     */   protected EXTGPUShader4() {
/* 111 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/* 115 */     return Checks.checkFunctions(new long[] { caps.glVertexAttribI1iEXT, caps.glVertexAttribI2iEXT, caps.glVertexAttribI3iEXT, caps.glVertexAttribI4iEXT, caps.glVertexAttribI1uiEXT, caps.glVertexAttribI2uiEXT, caps.glVertexAttribI3uiEXT, caps.glVertexAttribI4uiEXT, caps.glVertexAttribI1ivEXT, caps.glVertexAttribI2ivEXT, caps.glVertexAttribI3ivEXT, caps.glVertexAttribI4ivEXT, caps.glVertexAttribI1uivEXT, caps.glVertexAttribI2uivEXT, caps.glVertexAttribI3uivEXT, caps.glVertexAttribI4uivEXT, caps.glVertexAttribI4bvEXT, caps.glVertexAttribI4svEXT, caps.glVertexAttribI4ubvEXT, caps.glVertexAttribI4usvEXT, caps.glVertexAttribIPointerEXT, caps.glGetVertexAttribIivEXT, caps.glGetVertexAttribIuivEXT, caps.glGetUniformuivEXT, caps.glBindFragDataLocationEXT, caps.glGetFragDataLocationEXT, caps.glUniform1uiEXT, caps.glUniform2uiEXT, caps.glUniform3uiEXT, caps.glUniform4uiEXT, caps.glUniform1uivEXT, caps.glUniform2uivEXT, caps.glUniform3uivEXT, caps.glUniform4uivEXT });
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI1ivEXT(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/* 230 */     if (Checks.CHECKS) {
/* 231 */       Checks.check(v, 1);
/*     */     }
/* 233 */     nglVertexAttribI1ivEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI2ivEXT(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/* 248 */     if (Checks.CHECKS) {
/* 249 */       Checks.check(v, 2);
/*     */     }
/* 251 */     nglVertexAttribI2ivEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI3ivEXT(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/* 266 */     if (Checks.CHECKS) {
/* 267 */       Checks.check(v, 3);
/*     */     }
/* 269 */     nglVertexAttribI3ivEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI4ivEXT(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/* 284 */     if (Checks.CHECKS) {
/* 285 */       Checks.check(v, 4);
/*     */     }
/* 287 */     nglVertexAttribI4ivEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI1uivEXT(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/* 302 */     if (Checks.CHECKS) {
/* 303 */       Checks.check(v, 1);
/*     */     }
/* 305 */     nglVertexAttribI1uivEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI2uivEXT(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/* 320 */     if (Checks.CHECKS) {
/* 321 */       Checks.check(v, 2);
/*     */     }
/* 323 */     nglVertexAttribI2uivEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI3uivEXT(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/* 338 */     if (Checks.CHECKS) {
/* 339 */       Checks.check(v, 3);
/*     */     }
/* 341 */     nglVertexAttribI3uivEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI4uivEXT(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/* 356 */     if (Checks.CHECKS) {
/* 357 */       Checks.check(v, 4);
/*     */     }
/* 359 */     nglVertexAttribI4uivEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI4bvEXT(@NativeType("GLuint") int index, @NativeType("GLbyte const *") ByteBuffer v) {
/* 374 */     if (Checks.CHECKS) {
/* 375 */       Checks.check(v, 4);
/*     */     }
/* 377 */     nglVertexAttribI4bvEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI4svEXT(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/* 392 */     if (Checks.CHECKS) {
/* 393 */       Checks.check(v, 4);
/*     */     }
/* 395 */     nglVertexAttribI4svEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI4ubvEXT(@NativeType("GLuint") int index, @NativeType("GLbyte const *") ByteBuffer v) {
/* 410 */     if (Checks.CHECKS) {
/* 411 */       Checks.check(v, 4);
/*     */     }
/* 413 */     nglVertexAttribI4ubvEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribI4usvEXT(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/* 428 */     if (Checks.CHECKS) {
/* 429 */       Checks.check(v, 4);
/*     */     }
/* 431 */     nglVertexAttribI4usvEXT(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribIPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/* 451 */     nglVertexAttribIPointerEXT(index, size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glVertexAttribIPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/* 466 */     nglVertexAttribIPointerEXT(index, size, type, stride, pointer);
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
/*     */   public static void glVertexAttribIPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/* 481 */     nglVertexAttribIPointerEXT(index, size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glVertexAttribIPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/* 496 */     nglVertexAttribIPointerEXT(index, size, type, stride, MemoryUtil.memAddress(pointer));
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
/*     */   public static void glGetVertexAttribIivEXT(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 512 */     if (Checks.CHECKS) {
/* 513 */       Checks.check(params, 4);
/*     */     }
/* 515 */     nglGetVertexAttribIivEXT(index, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetVertexAttribIiEXT(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 526 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 528 */       IntBuffer params = stack.callocInt(1);
/* 529 */       nglGetVertexAttribIivEXT(index, pname, MemoryUtil.memAddress(params));
/* 530 */       return params.get(0);
/*     */     } finally {
/* 532 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetVertexAttribIuivEXT(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/* 549 */     if (Checks.CHECKS) {
/* 550 */       Checks.check(params, 4);
/*     */     }
/* 552 */     nglGetVertexAttribIuivEXT(index, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetVertexAttribIuiEXT(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 563 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 565 */       IntBuffer params = stack.callocInt(1);
/* 566 */       nglGetVertexAttribIuivEXT(index, pname, MemoryUtil.memAddress(params));
/* 567 */       return params.get(0);
/*     */     } finally {
/* 569 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetUniformuivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint *") IntBuffer params) {
/* 578 */     if (Checks.CHECKS) {
/* 579 */       Checks.check(params, 1);
/*     */     }
/* 581 */     nglGetUniformuivEXT(program, location, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetUniformuiEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 586 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 588 */       IntBuffer params = stack.callocInt(1);
/* 589 */       nglGetUniformuivEXT(program, location, MemoryUtil.memAddress(params));
/* 590 */       return params.get(0);
/*     */     } finally {
/* 592 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glBindFragDataLocationEXT(@NativeType("GLuint") int program, @NativeType("GLuint") int color, @NativeType("GLchar const *") ByteBuffer name) {
/* 601 */     if (Checks.CHECKS) {
/* 602 */       Checks.checkNT1(name);
/*     */     }
/* 604 */     nglBindFragDataLocationEXT(program, color, MemoryUtil.memAddress(name));
/*     */   }
/*     */   
/*     */   public static void glBindFragDataLocationEXT(@NativeType("GLuint") int program, @NativeType("GLuint") int color, @NativeType("GLchar const *") CharSequence name) {
/* 608 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 610 */       stack.nASCII(name, true);
/* 611 */       long nameEncoded = stack.getPointerAddress();
/* 612 */       nglBindFragDataLocationEXT(program, color, nameEncoded);
/*     */     } finally {
/* 614 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLint")
/*     */   public static int glGetFragDataLocationEXT(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer name) {
/* 624 */     if (Checks.CHECKS) {
/* 625 */       Checks.checkNT1(name);
/*     */     }
/* 627 */     return nglGetFragDataLocationEXT(program, MemoryUtil.memAddress(name));
/*     */   }
/*     */   
/*     */   @NativeType("GLint")
/*     */   public static int glGetFragDataLocationEXT(@NativeType("GLuint") int program, @NativeType("GLchar const *") CharSequence name) {
/* 632 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 634 */       stack.nASCII(name, true);
/* 635 */       long nameEncoded = stack.getPointerAddress();
/* 636 */       return nglGetFragDataLocationEXT(program, nameEncoded);
/*     */     } finally {
/* 638 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */   
/*     */   public static void glUniform1uivEXT(@NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value) {
/* 663 */     nglUniform1uivEXT(location, value.remaining(), MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform2uivEXT(@NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value) {
/* 671 */     nglUniform2uivEXT(location, value.remaining() >> 1, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform3uivEXT(@NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value) {
/* 679 */     nglUniform3uivEXT(location, value.remaining() / 3, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform4uivEXT(@NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value) {
/* 687 */     nglUniform4uivEXT(location, value.remaining() >> 2, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI1ivEXT(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 692 */     long __functionAddress = (GL.getICD()).glVertexAttribI1ivEXT;
/* 693 */     if (Checks.CHECKS) {
/* 694 */       Checks.check(__functionAddress);
/* 695 */       Checks.check(v, 1);
/*     */     } 
/* 697 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI2ivEXT(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 702 */     long __functionAddress = (GL.getICD()).glVertexAttribI2ivEXT;
/* 703 */     if (Checks.CHECKS) {
/* 704 */       Checks.check(__functionAddress);
/* 705 */       Checks.check(v, 2);
/*     */     } 
/* 707 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI3ivEXT(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 712 */     long __functionAddress = (GL.getICD()).glVertexAttribI3ivEXT;
/* 713 */     if (Checks.CHECKS) {
/* 714 */       Checks.check(__functionAddress);
/* 715 */       Checks.check(v, 3);
/*     */     } 
/* 717 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI4ivEXT(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 722 */     long __functionAddress = (GL.getICD()).glVertexAttribI4ivEXT;
/* 723 */     if (Checks.CHECKS) {
/* 724 */       Checks.check(__functionAddress);
/* 725 */       Checks.check(v, 4);
/*     */     } 
/* 727 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI1uivEXT(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 732 */     long __functionAddress = (GL.getICD()).glVertexAttribI1uivEXT;
/* 733 */     if (Checks.CHECKS) {
/* 734 */       Checks.check(__functionAddress);
/* 735 */       Checks.check(v, 1);
/*     */     } 
/* 737 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI2uivEXT(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 742 */     long __functionAddress = (GL.getICD()).glVertexAttribI2uivEXT;
/* 743 */     if (Checks.CHECKS) {
/* 744 */       Checks.check(__functionAddress);
/* 745 */       Checks.check(v, 2);
/*     */     } 
/* 747 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI3uivEXT(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 752 */     long __functionAddress = (GL.getICD()).glVertexAttribI3uivEXT;
/* 753 */     if (Checks.CHECKS) {
/* 754 */       Checks.check(__functionAddress);
/* 755 */       Checks.check(v, 3);
/*     */     } 
/* 757 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI4uivEXT(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 762 */     long __functionAddress = (GL.getICD()).glVertexAttribI4uivEXT;
/* 763 */     if (Checks.CHECKS) {
/* 764 */       Checks.check(__functionAddress);
/* 765 */       Checks.check(v, 4);
/*     */     } 
/* 767 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI4svEXT(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 772 */     long __functionAddress = (GL.getICD()).glVertexAttribI4svEXT;
/* 773 */     if (Checks.CHECKS) {
/* 774 */       Checks.check(__functionAddress);
/* 775 */       Checks.check(v, 4);
/*     */     } 
/* 777 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribI4usvEXT(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 782 */     long __functionAddress = (GL.getICD()).glVertexAttribI4usvEXT;
/* 783 */     if (Checks.CHECKS) {
/* 784 */       Checks.check(__functionAddress);
/* 785 */       Checks.check(v, 4);
/*     */     } 
/* 787 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribIPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") short[] pointer) {
/* 792 */     long __functionAddress = (GL.getICD()).glVertexAttribIPointerEXT;
/* 793 */     if (Checks.CHECKS) {
/* 794 */       Checks.check(__functionAddress);
/*     */     }
/* 796 */     JNI.callPV(index, size, type, stride, pointer, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribIPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") int[] pointer) {
/* 801 */     long __functionAddress = (GL.getICD()).glVertexAttribIPointerEXT;
/* 802 */     if (Checks.CHECKS) {
/* 803 */       Checks.check(__functionAddress);
/*     */     }
/* 805 */     JNI.callPV(index, size, type, stride, pointer, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetVertexAttribIivEXT(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 810 */     long __functionAddress = (GL.getICD()).glGetVertexAttribIivEXT;
/* 811 */     if (Checks.CHECKS) {
/* 812 */       Checks.check(__functionAddress);
/* 813 */       Checks.check(params, 4);
/*     */     } 
/* 815 */     JNI.callPV(index, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetVertexAttribIuivEXT(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/* 820 */     long __functionAddress = (GL.getICD()).glGetVertexAttribIuivEXT;
/* 821 */     if (Checks.CHECKS) {
/* 822 */       Checks.check(__functionAddress);
/* 823 */       Checks.check(params, 4);
/*     */     } 
/* 825 */     JNI.callPV(index, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetUniformuivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint *") int[] params) {
/* 830 */     long __functionAddress = (GL.getICD()).glGetUniformuivEXT;
/* 831 */     if (Checks.CHECKS) {
/* 832 */       Checks.check(__functionAddress);
/* 833 */       Checks.check(params, 1);
/*     */     } 
/* 835 */     JNI.callPV(program, location, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform1uivEXT(@NativeType("GLint") int location, @NativeType("GLuint const *") int[] value) {
/* 840 */     long __functionAddress = (GL.getICD()).glUniform1uivEXT;
/* 841 */     if (Checks.CHECKS) {
/* 842 */       Checks.check(__functionAddress);
/*     */     }
/* 844 */     JNI.callPV(location, value.length, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform2uivEXT(@NativeType("GLint") int location, @NativeType("GLuint const *") int[] value) {
/* 849 */     long __functionAddress = (GL.getICD()).glUniform2uivEXT;
/* 850 */     if (Checks.CHECKS) {
/* 851 */       Checks.check(__functionAddress);
/*     */     }
/* 853 */     JNI.callPV(location, value.length >> 1, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform3uivEXT(@NativeType("GLint") int location, @NativeType("GLuint const *") int[] value) {
/* 858 */     long __functionAddress = (GL.getICD()).glUniform3uivEXT;
/* 859 */     if (Checks.CHECKS) {
/* 860 */       Checks.check(__functionAddress);
/*     */     }
/* 862 */     JNI.callPV(location, value.length / 3, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform4uivEXT(@NativeType("GLint") int location, @NativeType("GLuint const *") int[] value) {
/* 867 */     long __functionAddress = (GL.getICD()).glUniform4uivEXT;
/* 868 */     if (Checks.CHECKS) {
/* 869 */       Checks.check(__functionAddress);
/*     */     }
/* 871 */     JNI.callPV(location, value.length >> 2, value, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glVertexAttribI1iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2);
/*     */   
/*     */   public static native void glVertexAttribI2iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*     */   
/*     */   public static native void glVertexAttribI3iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*     */   
/*     */   public static native void glVertexAttribI4iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*     */   
/*     */   public static native void glVertexAttribI1uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void glVertexAttribI2uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*     */   
/*     */   public static native void glVertexAttribI3uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*     */   
/*     */   public static native void glVertexAttribI4uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*     */   
/*     */   public static native void nglVertexAttribI1ivEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI2ivEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI3ivEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI4ivEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI1uivEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI2uivEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI3uivEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI4uivEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI4bvEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI4svEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI4ubvEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribI4usvEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribIPointerEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*     */   
/*     */   public static native void nglGetVertexAttribIivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetVertexAttribIuivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetUniformuivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglBindFragDataLocationEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native int nglGetFragDataLocationEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glUniform1uiEXT(@NativeType("GLint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void glUniform2uiEXT(@NativeType("GLint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*     */   
/*     */   public static native void glUniform3uiEXT(@NativeType("GLint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLuint") int paramInt4);
/*     */   
/*     */   public static native void glUniform4uiEXT(@NativeType("GLint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLuint") int paramInt5);
/*     */   
/*     */   public static native void nglUniform1uivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglUniform2uivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglUniform3uivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglUniform4uivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTGPUShader4.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */