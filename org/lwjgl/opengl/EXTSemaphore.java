/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EXTSemaphore
/*     */ {
/*     */   public static final int GL_NUM_DEVICE_UUIDS_EXT = 38294;
/*     */   public static final int GL_DEVICE_UUID_EXT = 38295;
/*     */   public static final int GL_DRIVER_UUID_EXT = 38296;
/*     */   public static final int GL_UUID_SIZE_EXT = 16;
/*     */   public static final int GL_LAYOUT_GENERAL_EXT = 38285;
/*     */   public static final int GL_LAYOUT_COLOR_ATTACHMENT_EXT = 38286;
/*     */   public static final int GL_LAYOUT_DEPTH_STENCIL_ATTACHMENT_EXT = 38287;
/*     */   public static final int GL_LAYOUT_DEPTH_STENCIL_READ_ONLY_EXT = 38288;
/*     */   public static final int GL_LAYOUT_SHADER_READ_ONLY_EXT = 38289;
/*     */   public static final int GL_LAYOUT_TRANSFER_SRC_EXT = 38290;
/*     */   public static final int GL_LAYOUT_TRANSFER_DST_EXT = 38291;
/*     */   public static final int GL_LAYOUT_DEPTH_READ_ONLY_STENCIL_ATTACHMENT_EXT = 38192;
/*     */   public static final int GL_LAYOUT_DEPTH_ATTACHMENT_STENCIL_READ_ONLY_EXT = 38193;
/*     */   
/*     */   static {
/*  66 */     GL.initialize();
/*     */   }
/*     */   protected EXTSemaphore() {
/*  69 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  73 */     return Checks.checkFunctions(new long[] { caps.glGetUnsignedBytevEXT, caps.glGetUnsignedBytei_vEXT, caps.glGenSemaphoresEXT, caps.glDeleteSemaphoresEXT, caps.glIsSemaphoreEXT, caps.glSemaphoreParameterui64vEXT, caps.glGetSemaphoreParameterui64vEXT, caps.glWaitSemaphoreEXT, caps.glSignalSemaphoreEXT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetUnsignedBytevEXT(int pname, long data) {
/*  82 */     EXTMemoryObject.nglGetUnsignedBytevEXT(pname, data);
/*     */   }
/*     */   
/*     */   public static void glGetUnsignedBytevEXT(@NativeType("GLenum") int pname, @NativeType("GLubyte *") ByteBuffer data) {
/*  86 */     EXTMemoryObject.glGetUnsignedBytevEXT(pname, data);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetUnsignedBytei_vEXT(int target, int index, long data) {
/*  92 */     EXTMemoryObject.nglGetUnsignedBytei_vEXT(target, index, data);
/*     */   }
/*     */   
/*     */   public static void glGetUnsignedBytei_vEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLubyte *") ByteBuffer data) {
/*  96 */     EXTMemoryObject.glGetUnsignedBytei_vEXT(target, index, data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenSemaphoresEXT(@NativeType("GLuint *") IntBuffer semaphores) {
/* 104 */     nglGenSemaphoresEXT(semaphores.remaining(), MemoryUtil.memAddress(semaphores));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenSemaphoresEXT() {
/* 109 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 111 */       IntBuffer semaphores = stack.callocInt(1);
/* 112 */       nglGenSemaphoresEXT(1, MemoryUtil.memAddress(semaphores));
/* 113 */       return semaphores.get(0);
/*     */     } finally {
/* 115 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteSemaphoresEXT(@NativeType("GLuint const *") IntBuffer semaphores) {
/* 124 */     nglDeleteSemaphoresEXT(semaphores.remaining(), MemoryUtil.memAddress(semaphores));
/*     */   }
/*     */   
/*     */   public static void glDeleteSemaphoresEXT(@NativeType("GLuint const *") int semaphore) {
/* 128 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 130 */       IntBuffer semaphores = stack.ints(semaphore);
/* 131 */       nglDeleteSemaphoresEXT(1, MemoryUtil.memAddress(semaphores));
/*     */     } finally {
/* 133 */       stack.setPointer(stackPointer);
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
/*     */   public static void glSemaphoreParameterui64vEXT(@NativeType("GLuint") int semaphore, @NativeType("GLenum") int pname, @NativeType("GLuint64 const *") LongBuffer params) {
/* 147 */     if (Checks.CHECKS) {
/* 148 */       Checks.check(params, 1);
/*     */     }
/* 150 */     nglSemaphoreParameterui64vEXT(semaphore, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   public static void glSemaphoreParameterui64EXT(@NativeType("GLuint") int semaphore, @NativeType("GLenum") int pname, @NativeType("GLuint64 const *") long param) {
/* 154 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 156 */       LongBuffer params = stack.longs(param);
/* 157 */       nglSemaphoreParameterui64vEXT(semaphore, pname, MemoryUtil.memAddress(params));
/*     */     } finally {
/* 159 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetSemaphoreParameterui64vEXT(@NativeType("GLuint") int semaphore, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") LongBuffer params) {
/* 168 */     if (Checks.CHECKS) {
/* 169 */       Checks.check(params, 1);
/*     */     }
/* 171 */     nglGetSemaphoreParameterui64vEXT(semaphore, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetSemaphoreParameterui64EXT(@NativeType("GLuint") int semaphore, @NativeType("GLenum") int pname) {
/* 176 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 178 */       LongBuffer params = stack.callocLong(1);
/* 179 */       nglGetSemaphoreParameterui64vEXT(semaphore, pname, MemoryUtil.memAddress(params));
/* 180 */       return params.get(0);
/*     */     } finally {
/* 182 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glWaitSemaphoreEXT(@NativeType("GLuint") int semaphore, @NativeType("GLuint const *") IntBuffer buffers, @NativeType("GLuint const *") IntBuffer textures, @NativeType("GLenum const *") IntBuffer srcLayouts) {
/* 191 */     if (Checks.CHECKS) {
/* 192 */       Checks.check(srcLayouts, textures.remaining());
/*     */     }
/* 194 */     nglWaitSemaphoreEXT(semaphore, buffers.remaining(), MemoryUtil.memAddress(buffers), textures.remaining(), MemoryUtil.memAddress(textures), MemoryUtil.memAddress(srcLayouts));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSignalSemaphoreEXT(@NativeType("GLuint") int semaphore, @NativeType("GLuint const *") IntBuffer buffers, @NativeType("GLuint const *") IntBuffer textures, @NativeType("GLenum const *") IntBuffer dstLayouts) {
/* 202 */     if (Checks.CHECKS) {
/* 203 */       Checks.check(dstLayouts, textures.remaining());
/*     */     }
/* 205 */     nglSignalSemaphoreEXT(semaphore, buffers.remaining(), MemoryUtil.memAddress(buffers), textures.remaining(), MemoryUtil.memAddress(textures), MemoryUtil.memAddress(dstLayouts));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenSemaphoresEXT(@NativeType("GLuint *") int[] semaphores) {
/* 210 */     long __functionAddress = (GL.getICD()).glGenSemaphoresEXT;
/* 211 */     if (Checks.CHECKS) {
/* 212 */       Checks.check(__functionAddress);
/*     */     }
/* 214 */     JNI.callPV(semaphores.length, semaphores, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteSemaphoresEXT(@NativeType("GLuint const *") int[] semaphores) {
/* 219 */     long __functionAddress = (GL.getICD()).glDeleteSemaphoresEXT;
/* 220 */     if (Checks.CHECKS) {
/* 221 */       Checks.check(__functionAddress);
/*     */     }
/* 223 */     JNI.callPV(semaphores.length, semaphores, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSemaphoreParameterui64vEXT(@NativeType("GLuint") int semaphore, @NativeType("GLenum") int pname, @NativeType("GLuint64 const *") long[] params) {
/* 228 */     long __functionAddress = (GL.getICD()).glSemaphoreParameterui64vEXT;
/* 229 */     if (Checks.CHECKS) {
/* 230 */       Checks.check(__functionAddress);
/* 231 */       Checks.check(params, 1);
/*     */     } 
/* 233 */     JNI.callPV(semaphore, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetSemaphoreParameterui64vEXT(@NativeType("GLuint") int semaphore, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") long[] params) {
/* 238 */     long __functionAddress = (GL.getICD()).glGetSemaphoreParameterui64vEXT;
/* 239 */     if (Checks.CHECKS) {
/* 240 */       Checks.check(__functionAddress);
/* 241 */       Checks.check(params, 1);
/*     */     } 
/* 243 */     JNI.callPV(semaphore, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glWaitSemaphoreEXT(@NativeType("GLuint") int semaphore, @NativeType("GLuint const *") int[] buffers, @NativeType("GLuint const *") int[] textures, @NativeType("GLenum const *") int[] srcLayouts) {
/* 248 */     long __functionAddress = (GL.getICD()).glWaitSemaphoreEXT;
/* 249 */     if (Checks.CHECKS) {
/* 250 */       Checks.check(__functionAddress);
/* 251 */       Checks.check(srcLayouts, textures.length);
/*     */     } 
/* 253 */     JNI.callPPPV(semaphore, buffers.length, buffers, textures.length, textures, srcLayouts, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSignalSemaphoreEXT(@NativeType("GLuint") int semaphore, @NativeType("GLuint const *") int[] buffers, @NativeType("GLuint const *") int[] textures, @NativeType("GLenum const *") int[] dstLayouts) {
/* 258 */     long __functionAddress = (GL.getICD()).glSignalSemaphoreEXT;
/* 259 */     if (Checks.CHECKS) {
/* 260 */       Checks.check(__functionAddress);
/* 261 */       Checks.check(dstLayouts, textures.length);
/*     */     } 
/* 263 */     JNI.callPPPV(semaphore, buffers.length, buffers, textures.length, textures, dstLayouts, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglGenSemaphoresEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglDeleteSemaphoresEXT(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsSemaphoreEXT(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglSemaphoreParameterui64vEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetSemaphoreParameterui64vEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglWaitSemaphoreEXT(int paramInt1, int paramInt2, long paramLong1, int paramInt3, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native void nglSignalSemaphoreEXT(int paramInt1, int paramInt2, long paramLong1, int paramInt3, long paramLong2, long paramLong3);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTSemaphore.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */