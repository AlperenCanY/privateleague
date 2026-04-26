/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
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
/*     */ public class NVGPUMulticast
/*     */ {
/*     */   public static final int GL_PER_GPU_STORAGE_BIT_NV = 2048;
/*     */   public static final int GL_MULTICAST_GPUS_NV = 37562;
/*     */   public static final int GL_RENDER_GPU_MASK_NV = 38232;
/*     */   public static final int GL_PER_GPU_STORAGE_NV = 38216;
/*     */   public static final int GL_MULTICAST_PROGRAMMABLE_SAMPLE_LOCATION_NV = 38217;
/*     */   
/*     */   static {
/*  66 */     GL.initialize();
/*     */   }
/*     */   protected NVGPUMulticast() {
/*  69 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  73 */     return Checks.checkFunctions(new long[] { caps.glRenderGpuMaskNV, caps.glMulticastBufferSubDataNV, caps.glMulticastCopyBufferSubDataNV, caps.glMulticastCopyImageSubDataNV, caps.glMulticastBlitFramebufferNV, caps.glMulticastFramebufferSampleLocationsfvNV, caps.glMulticastBarrierNV, caps.glMulticastWaitSyncNV, caps.glMulticastGetQueryObjectivNV, caps.glMulticastGetQueryObjectuivNV, caps.glMulticastGetQueryObjecti64vNV, caps.glMulticastGetQueryObjectui64vNV });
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
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") ByteBuffer data) {
/*  91 */     nglMulticastBufferSubDataNV(gpuMask, buffer, offset, data.remaining(), MemoryUtil.memAddress(data));
/*     */   }
/*     */   
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") ShortBuffer data) {
/*  95 */     nglMulticastBufferSubDataNV(gpuMask, buffer, offset, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data));
/*     */   }
/*     */   
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") IntBuffer data) {
/*  99 */     nglMulticastBufferSubDataNV(gpuMask, buffer, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*     */   }
/*     */   
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") FloatBuffer data) {
/* 103 */     nglMulticastBufferSubDataNV(gpuMask, buffer, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*     */   }
/*     */   
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") DoubleBuffer data) {
/* 107 */     nglMulticastBufferSubDataNV(gpuMask, buffer, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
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
/*     */   public static void glMulticastFramebufferSampleLocationsfvNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int framebuffer, @NativeType("GLuint") int start, @NativeType("GLfloat const *") FloatBuffer v) {
/* 127 */     nglMulticastFramebufferSampleLocationsfvNV(gpu, framebuffer, start, v.remaining() >> 1, MemoryUtil.memAddress(v));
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
/*     */   public static void glMulticastGetQueryObjectivNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 143 */     if (Checks.CHECKS) {
/* 144 */       Checks.check(params, 1);
/*     */     }
/* 146 */     nglMulticastGetQueryObjectivNV(gpu, id, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glMulticastGetQueryObjectiNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/* 151 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 153 */       IntBuffer params = stack.callocInt(1);
/* 154 */       nglMulticastGetQueryObjectivNV(gpu, id, pname, MemoryUtil.memAddress(params));
/* 155 */       return params.get(0);
/*     */     } finally {
/* 157 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMulticastGetQueryObjectuivNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/* 166 */     if (Checks.CHECKS) {
/* 167 */       Checks.check(params, 1);
/*     */     }
/* 169 */     nglMulticastGetQueryObjectuivNV(gpu, id, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glMulticastGetQueryObjectuiNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/* 174 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 176 */       IntBuffer params = stack.callocInt(1);
/* 177 */       nglMulticastGetQueryObjectuivNV(gpu, id, pname, MemoryUtil.memAddress(params));
/* 178 */       return params.get(0);
/*     */     } finally {
/* 180 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMulticastGetQueryObjecti64vNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") LongBuffer params) {
/* 189 */     if (Checks.CHECKS) {
/* 190 */       Checks.check(params, 1);
/*     */     }
/* 192 */     nglMulticastGetQueryObjecti64vNV(gpu, id, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glMulticastGetQueryObjecti64NV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/* 197 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 199 */       LongBuffer params = stack.callocLong(1);
/* 200 */       nglMulticastGetQueryObjecti64vNV(gpu, id, pname, MemoryUtil.memAddress(params));
/* 201 */       return params.get(0);
/*     */     } finally {
/* 203 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMulticastGetQueryObjectui64vNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") LongBuffer params) {
/* 212 */     if (Checks.CHECKS) {
/* 213 */       Checks.check(params, 1);
/*     */     }
/* 215 */     nglMulticastGetQueryObjectui64vNV(gpu, id, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glMulticastGetQueryObjectui64NV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/* 220 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 222 */       LongBuffer params = stack.callocLong(1);
/* 223 */       nglMulticastGetQueryObjectui64vNV(gpu, id, pname, MemoryUtil.memAddress(params));
/* 224 */       return params.get(0);
/*     */     } finally {
/* 226 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") short[] data) {
/* 232 */     long __functionAddress = (GL.getICD()).glMulticastBufferSubDataNV;
/* 233 */     if (Checks.CHECKS) {
/* 234 */       Checks.check(__functionAddress);
/*     */     }
/* 236 */     JNI.callPPPV(gpuMask, buffer, offset, Integer.toUnsignedLong(data.length) << 1L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") int[] data) {
/* 241 */     long __functionAddress = (GL.getICD()).glMulticastBufferSubDataNV;
/* 242 */     if (Checks.CHECKS) {
/* 243 */       Checks.check(__functionAddress);
/*     */     }
/* 245 */     JNI.callPPPV(gpuMask, buffer, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") float[] data) {
/* 250 */     long __functionAddress = (GL.getICD()).glMulticastBufferSubDataNV;
/* 251 */     if (Checks.CHECKS) {
/* 252 */       Checks.check(__functionAddress);
/*     */     }
/* 254 */     JNI.callPPPV(gpuMask, buffer, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastBufferSubDataNV(@NativeType("GLbitfield") int gpuMask, @NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") double[] data) {
/* 259 */     long __functionAddress = (GL.getICD()).glMulticastBufferSubDataNV;
/* 260 */     if (Checks.CHECKS) {
/* 261 */       Checks.check(__functionAddress);
/*     */     }
/* 263 */     JNI.callPPPV(gpuMask, buffer, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastFramebufferSampleLocationsfvNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int framebuffer, @NativeType("GLuint") int start, @NativeType("GLfloat const *") float[] v) {
/* 268 */     long __functionAddress = (GL.getICD()).glMulticastFramebufferSampleLocationsfvNV;
/* 269 */     if (Checks.CHECKS) {
/* 270 */       Checks.check(__functionAddress);
/*     */     }
/* 272 */     JNI.callPV(gpu, framebuffer, start, v.length >> 1, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastGetQueryObjectivNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 277 */     long __functionAddress = (GL.getICD()).glMulticastGetQueryObjectivNV;
/* 278 */     if (Checks.CHECKS) {
/* 279 */       Checks.check(__functionAddress);
/* 280 */       Checks.check(params, 1);
/*     */     } 
/* 282 */     JNI.callPV(gpu, id, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastGetQueryObjectuivNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/* 287 */     long __functionAddress = (GL.getICD()).glMulticastGetQueryObjectuivNV;
/* 288 */     if (Checks.CHECKS) {
/* 289 */       Checks.check(__functionAddress);
/* 290 */       Checks.check(params, 1);
/*     */     } 
/* 292 */     JNI.callPV(gpu, id, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastGetQueryObjecti64vNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") long[] params) {
/* 297 */     long __functionAddress = (GL.getICD()).glMulticastGetQueryObjecti64vNV;
/* 298 */     if (Checks.CHECKS) {
/* 299 */       Checks.check(__functionAddress);
/* 300 */       Checks.check(params, 1);
/*     */     } 
/* 302 */     JNI.callPV(gpu, id, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMulticastGetQueryObjectui64vNV(@NativeType("GLuint") int gpu, @NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") long[] params) {
/* 307 */     long __functionAddress = (GL.getICD()).glMulticastGetQueryObjectui64vNV;
/* 308 */     if (Checks.CHECKS) {
/* 309 */       Checks.check(__functionAddress);
/* 310 */       Checks.check(params, 1);
/*     */     } 
/* 312 */     JNI.callPV(gpu, id, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glRenderGpuMaskNV(@NativeType("GLbitfield") int paramInt);
/*     */   
/*     */   public static native void nglMulticastBufferSubDataNV(int paramInt1, int paramInt2, long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native void glMulticastCopyBufferSubDataNV(@NativeType("GLuint") int paramInt1, @NativeType("GLbitfield") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLintptr") long paramLong1, @NativeType("GLintptr") long paramLong2, @NativeType("GLsizeiptr") long paramLong3);
/*     */   
/*     */   public static native void glMulticastCopyImageSubDataNV(@NativeType("GLuint") int paramInt1, @NativeType("GLbitfield") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLint") int paramInt7, @NativeType("GLint") int paramInt8, @NativeType("GLuint") int paramInt9, @NativeType("GLenum") int paramInt10, @NativeType("GLint") int paramInt11, @NativeType("GLint") int paramInt12, @NativeType("GLint") int paramInt13, @NativeType("GLint") int paramInt14, @NativeType("GLsizei") int paramInt15, @NativeType("GLsizei") int paramInt16, @NativeType("GLsizei") int paramInt17);
/*     */   
/*     */   public static native void glMulticastBlitFramebufferNV(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLint") int paramInt7, @NativeType("GLint") int paramInt8, @NativeType("GLint") int paramInt9, @NativeType("GLint") int paramInt10, @NativeType("GLbitfield") int paramInt11, @NativeType("GLenum") int paramInt12);
/*     */   
/*     */   public static native void nglMulticastFramebufferSampleLocationsfvNV(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*     */   
/*     */   public static native void glMulticastBarrierNV();
/*     */   
/*     */   public static native void glMulticastWaitSyncNV(@NativeType("GLuint") int paramInt1, @NativeType("GLbitfield") int paramInt2);
/*     */   
/*     */   public static native void nglMulticastGetQueryObjectivNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void nglMulticastGetQueryObjectuivNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void nglMulticastGetQueryObjecti64vNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void nglMulticastGetQueryObjectui64vNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVGPUMulticast.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */