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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EXTFramebufferObject
/*     */ {
/*     */   public static final int GL_FRAMEBUFFER_EXT = 36160;
/*     */   public static final int GL_RENDERBUFFER_EXT = 36161;
/*     */   public static final int GL_STENCIL_INDEX1_EXT = 36166;
/*     */   public static final int GL_STENCIL_INDEX4_EXT = 36167;
/*     */   public static final int GL_STENCIL_INDEX8_EXT = 36168;
/*     */   public static final int GL_STENCIL_INDEX16_EXT = 36169;
/*     */   public static final int GL_RENDERBUFFER_WIDTH_EXT = 36162;
/*     */   public static final int GL_RENDERBUFFER_HEIGHT_EXT = 36163;
/*     */   public static final int GL_RENDERBUFFER_INTERNAL_FORMAT_EXT = 36164;
/*     */   public static final int GL_RENDERBUFFER_RED_SIZE_EXT = 36176;
/*     */   public static final int GL_RENDERBUFFER_GREEN_SIZE_EXT = 36177;
/*     */   public static final int GL_RENDERBUFFER_BLUE_SIZE_EXT = 36178;
/*     */   public static final int GL_RENDERBUFFER_ALPHA_SIZE_EXT = 36179;
/*     */   public static final int GL_RENDERBUFFER_DEPTH_SIZE_EXT = 36180;
/*     */   public static final int GL_RENDERBUFFER_STENCIL_SIZE_EXT = 36181;
/*     */   public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_TYPE_EXT = 36048;
/*     */   public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_NAME_EXT = 36049;
/*     */   public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_LEVEL_EXT = 36050;
/*     */   public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_CUBE_MAP_FACE_EXT = 36051;
/*     */   public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_3D_ZOFFSET_EXT = 36052;
/*     */   public static final int GL_COLOR_ATTACHMENT0_EXT = 36064;
/*     */   public static final int GL_COLOR_ATTACHMENT1_EXT = 36065;
/*     */   public static final int GL_COLOR_ATTACHMENT2_EXT = 36066;
/*     */   public static final int GL_COLOR_ATTACHMENT3_EXT = 36067;
/*     */   public static final int GL_COLOR_ATTACHMENT4_EXT = 36068;
/*     */   public static final int GL_COLOR_ATTACHMENT5_EXT = 36069;
/*     */   public static final int GL_COLOR_ATTACHMENT6_EXT = 36070;
/*     */   public static final int GL_COLOR_ATTACHMENT7_EXT = 36071;
/*     */   public static final int GL_COLOR_ATTACHMENT8_EXT = 36072;
/*     */   public static final int GL_COLOR_ATTACHMENT9_EXT = 36073;
/*     */   public static final int GL_COLOR_ATTACHMENT10_EXT = 36074;
/*     */   public static final int GL_COLOR_ATTACHMENT11_EXT = 36075;
/*     */   public static final int GL_COLOR_ATTACHMENT12_EXT = 36076;
/*     */   public static final int GL_COLOR_ATTACHMENT13_EXT = 36077;
/*     */   public static final int GL_COLOR_ATTACHMENT14_EXT = 36078;
/*     */   public static final int GL_COLOR_ATTACHMENT15_EXT = 36079;
/*     */   public static final int GL_DEPTH_ATTACHMENT_EXT = 36096;
/*     */   public static final int GL_STENCIL_ATTACHMENT_EXT = 36128;
/*     */   public static final int GL_FRAMEBUFFER_COMPLETE_EXT = 36053;
/*     */   public static final int GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT_EXT = 36054;
/*     */   public static final int GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT_EXT = 36055;
/*     */   public static final int GL_FRAMEBUFFER_INCOMPLETE_DIMENSIONS_EXT = 36057;
/*     */   public static final int GL_FRAMEBUFFER_INCOMPLETE_FORMATS_EXT = 36058;
/*     */   public static final int GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER_EXT = 36059;
/*     */   public static final int GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER_EXT = 36060;
/*     */   public static final int GL_FRAMEBUFFER_UNSUPPORTED_EXT = 36061;
/*     */   public static final int GL_FRAMEBUFFER_BINDING_EXT = 36006;
/*     */   public static final int GL_RENDERBUFFER_BINDING_EXT = 36007;
/*     */   public static final int GL_MAX_COLOR_ATTACHMENTS_EXT = 36063;
/*     */   public static final int GL_MAX_RENDERBUFFER_SIZE_EXT = 34024;
/*     */   public static final int GL_INVALID_FRAMEBUFFER_OPERATION_EXT = 1286;
/*     */   
/*     */   static {
/* 144 */     GL.initialize();
/*     */   }
/*     */   protected EXTFramebufferObject() {
/* 147 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/* 151 */     return Checks.checkFunctions(new long[] { caps.glIsRenderbufferEXT, caps.glBindRenderbufferEXT, caps.glDeleteRenderbuffersEXT, caps.glGenRenderbuffersEXT, caps.glRenderbufferStorageEXT, caps.glGetRenderbufferParameterivEXT, caps.glIsFramebufferEXT, caps.glBindFramebufferEXT, caps.glDeleteFramebuffersEXT, caps.glGenFramebuffersEXT, caps.glCheckFramebufferStatusEXT, caps.glFramebufferTexture1DEXT, caps.glFramebufferTexture2DEXT, caps.glFramebufferTexture3DEXT, caps.glFramebufferRenderbufferEXT, caps.glGetFramebufferAttachmentParameterivEXT, caps.glGenerateMipmapEXT });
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
/*     */   public static void glDeleteRenderbuffersEXT(@NativeType("GLuint const *") IntBuffer renderbuffers) {
/* 173 */     nglDeleteRenderbuffersEXT(renderbuffers.remaining(), MemoryUtil.memAddress(renderbuffers));
/*     */   }
/*     */   
/*     */   public static void glDeleteRenderbuffersEXT(@NativeType("GLuint const *") int renderbuffer) {
/* 177 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 179 */       IntBuffer renderbuffers = stack.ints(renderbuffer);
/* 180 */       nglDeleteRenderbuffersEXT(1, MemoryUtil.memAddress(renderbuffers));
/*     */     } finally {
/* 182 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenRenderbuffersEXT(@NativeType("GLuint *") IntBuffer renderbuffers) {
/* 191 */     nglGenRenderbuffersEXT(renderbuffers.remaining(), MemoryUtil.memAddress(renderbuffers));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenRenderbuffersEXT() {
/* 196 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 198 */       IntBuffer renderbuffers = stack.callocInt(1);
/* 199 */       nglGenRenderbuffersEXT(1, MemoryUtil.memAddress(renderbuffers));
/* 200 */       return renderbuffers.get(0);
/*     */     } finally {
/* 202 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetRenderbufferParameterivEXT(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 215 */     if (Checks.CHECKS) {
/* 216 */       Checks.check(params, 1);
/*     */     }
/* 218 */     nglGetRenderbufferParameterivEXT(target, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetRenderbufferParameteriEXT(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 223 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 225 */       IntBuffer params = stack.callocInt(1);
/* 226 */       nglGetRenderbufferParameterivEXT(target, pname, MemoryUtil.memAddress(params));
/* 227 */       return params.get(0);
/*     */     } finally {
/* 229 */       stack.setPointer(stackPointer);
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
/*     */   public static void glDeleteFramebuffersEXT(@NativeType("GLuint const *") IntBuffer framebuffers) {
/* 247 */     nglDeleteFramebuffersEXT(framebuffers.remaining(), MemoryUtil.memAddress(framebuffers));
/*     */   }
/*     */   
/*     */   public static void glDeleteFramebuffersEXT(@NativeType("GLuint const *") int framebuffer) {
/* 251 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 253 */       IntBuffer framebuffers = stack.ints(framebuffer);
/* 254 */       nglDeleteFramebuffersEXT(1, MemoryUtil.memAddress(framebuffers));
/*     */     } finally {
/* 256 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenFramebuffersEXT(@NativeType("GLuint *") IntBuffer framebuffers) {
/* 265 */     nglGenFramebuffersEXT(framebuffers.remaining(), MemoryUtil.memAddress(framebuffers));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenFramebuffersEXT() {
/* 270 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 272 */       IntBuffer framebuffers = stack.callocInt(1);
/* 273 */       nglGenFramebuffersEXT(1, MemoryUtil.memAddress(framebuffers));
/* 274 */       return framebuffers.get(0);
/*     */     } finally {
/* 276 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetFramebufferAttachmentParameterivEXT(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 306 */     if (Checks.CHECKS) {
/* 307 */       Checks.check(params, 1);
/*     */     }
/* 309 */     nglGetFramebufferAttachmentParameterivEXT(target, attachment, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetFramebufferAttachmentParameteriEXT(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname) {
/* 314 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 316 */       IntBuffer params = stack.callocInt(1);
/* 317 */       nglGetFramebufferAttachmentParameterivEXT(target, attachment, pname, MemoryUtil.memAddress(params));
/* 318 */       return params.get(0);
/*     */     } finally {
/* 320 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteRenderbuffersEXT(@NativeType("GLuint const *") int[] renderbuffers) {
/* 330 */     long __functionAddress = (GL.getICD()).glDeleteRenderbuffersEXT;
/* 331 */     if (Checks.CHECKS) {
/* 332 */       Checks.check(__functionAddress);
/*     */     }
/* 334 */     JNI.callPV(renderbuffers.length, renderbuffers, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenRenderbuffersEXT(@NativeType("GLuint *") int[] renderbuffers) {
/* 339 */     long __functionAddress = (GL.getICD()).glGenRenderbuffersEXT;
/* 340 */     if (Checks.CHECKS) {
/* 341 */       Checks.check(__functionAddress);
/*     */     }
/* 343 */     JNI.callPV(renderbuffers.length, renderbuffers, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetRenderbufferParameterivEXT(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 348 */     long __functionAddress = (GL.getICD()).glGetRenderbufferParameterivEXT;
/* 349 */     if (Checks.CHECKS) {
/* 350 */       Checks.check(__functionAddress);
/* 351 */       Checks.check(params, 1);
/*     */     } 
/* 353 */     JNI.callPV(target, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteFramebuffersEXT(@NativeType("GLuint const *") int[] framebuffers) {
/* 358 */     long __functionAddress = (GL.getICD()).glDeleteFramebuffersEXT;
/* 359 */     if (Checks.CHECKS) {
/* 360 */       Checks.check(__functionAddress);
/*     */     }
/* 362 */     JNI.callPV(framebuffers.length, framebuffers, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenFramebuffersEXT(@NativeType("GLuint *") int[] framebuffers) {
/* 367 */     long __functionAddress = (GL.getICD()).glGenFramebuffersEXT;
/* 368 */     if (Checks.CHECKS) {
/* 369 */       Checks.check(__functionAddress);
/*     */     }
/* 371 */     JNI.callPV(framebuffers.length, framebuffers, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetFramebufferAttachmentParameterivEXT(@NativeType("GLenum") int target, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 376 */     long __functionAddress = (GL.getICD()).glGetFramebufferAttachmentParameterivEXT;
/* 377 */     if (Checks.CHECKS) {
/* 378 */       Checks.check(__functionAddress);
/* 379 */       Checks.check(params, 1);
/*     */     } 
/* 381 */     JNI.callPV(target, attachment, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsRenderbufferEXT(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glBindRenderbufferEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void nglDeleteRenderbuffersEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGenRenderbuffersEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glRenderbufferStorageEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLsizei") int paramInt3, @NativeType("GLsizei") int paramInt4);
/*     */   
/*     */   public static native void nglGetRenderbufferParameterivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsFramebufferEXT(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glBindFramebufferEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void nglDeleteFramebuffersEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGenFramebuffersEXT(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLenum")
/*     */   public static native int glCheckFramebufferStatusEXT(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   public static native void glFramebufferTexture1DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLint") int paramInt5);
/*     */   
/*     */   public static native void glFramebufferTexture2DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLint") int paramInt5);
/*     */   
/*     */   public static native void glFramebufferTexture3DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6);
/*     */   
/*     */   public static native void glFramebufferRenderbufferEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4);
/*     */   
/*     */   public static native void nglGetFramebufferAttachmentParameterivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glGenerateMipmapEXT(@NativeType("GLenum") int paramInt);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTFramebufferObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */