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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NVShaderBufferLoad
/*     */ {
/*     */   public static final int GL_BUFFER_GPU_ADDRESS_NV = 36637;
/*     */   public static final int GL_GPU_ADDRESS_NV = 36660;
/*     */   public static final int GL_MAX_SHADER_BUFFER_ADDRESS_NV = 36661;
/*     */   
/*     */   static {
/* 101 */     GL.initialize();
/*     */   }
/*     */   protected NVShaderBufferLoad() {
/* 104 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/* 108 */     return Checks.checkFunctions(new long[] { caps.glMakeBufferResidentNV, caps.glMakeBufferNonResidentNV, caps.glIsBufferResidentNV, caps.glMakeNamedBufferResidentNV, caps.glMakeNamedBufferNonResidentNV, caps.glIsNamedBufferResidentNV, caps.glGetBufferParameterui64vNV, caps.glGetNamedBufferParameterui64vNV, caps.glGetIntegerui64vNV, caps.glUniformui64NV, caps.glUniformui64vNV, caps.glGetUniformui64vNV, caps.glProgramUniformui64NV, caps.glProgramUniformui64vNV });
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
/*     */   public static void glGetBufferParameterui64vNV(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint64EXT *") LongBuffer params) {
/* 147 */     if (Checks.CHECKS) {
/* 148 */       Checks.check(params, 1);
/*     */     }
/* 150 */     nglGetBufferParameterui64vNV(target, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetBufferParameterui64NV(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 155 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 157 */       LongBuffer params = stack.callocLong(1);
/* 158 */       nglGetBufferParameterui64vNV(target, pname, MemoryUtil.memAddress(params));
/* 159 */       return params.get(0);
/*     */     } finally {
/* 161 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetNamedBufferParameterui64vNV(@NativeType("GLuint") int buffer, @NativeType("GLenum") int pname, @NativeType("GLuint64EXT *") LongBuffer params) {
/* 170 */     if (Checks.CHECKS) {
/* 171 */       Checks.check(params, 1);
/*     */     }
/* 173 */     nglGetNamedBufferParameterui64vNV(buffer, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetNamedBufferParameterui64NV(@NativeType("GLuint") int buffer, @NativeType("GLenum") int pname) {
/* 178 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 180 */       LongBuffer params = stack.callocLong(1);
/* 181 */       nglGetNamedBufferParameterui64vNV(buffer, pname, MemoryUtil.memAddress(params));
/* 182 */       return params.get(0);
/*     */     } finally {
/* 184 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetIntegerui64vNV(@NativeType("GLenum") int value, @NativeType("GLuint64EXT *") LongBuffer result) {
/* 193 */     if (Checks.CHECKS) {
/* 194 */       Checks.check(result, 1);
/*     */     }
/* 196 */     nglGetIntegerui64vNV(value, MemoryUtil.memAddress(result));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetIntegerui64NV(@NativeType("GLenum") int value) {
/* 201 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 203 */       LongBuffer result = stack.callocLong(1);
/* 204 */       nglGetIntegerui64vNV(value, MemoryUtil.memAddress(result));
/* 205 */       return result.get(0);
/*     */     } finally {
/* 207 */       stack.setPointer(stackPointer);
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
/*     */   public static void glUniformui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 220 */     nglUniformui64vNV(location, value.remaining(), MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetUniformui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT *") LongBuffer params) {
/* 228 */     if (Checks.CHECKS) {
/* 229 */       Checks.check(params, 1);
/*     */     }
/* 231 */     nglGetUniformui64vNV(program, location, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetUniformui64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 236 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 238 */       LongBuffer params = stack.callocLong(1);
/* 239 */       nglGetUniformui64vNV(program, location, MemoryUtil.memAddress(params));
/* 240 */       return params.get(0);
/*     */     } finally {
/* 242 */       stack.setPointer(stackPointer);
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
/*     */   public static void glProgramUniformui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 255 */     nglProgramUniformui64vNV(program, location, value.remaining(), MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetBufferParameterui64vNV(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint64EXT *") long[] params) {
/* 260 */     long __functionAddress = (GL.getICD()).glGetBufferParameterui64vNV;
/* 261 */     if (Checks.CHECKS) {
/* 262 */       Checks.check(__functionAddress);
/* 263 */       Checks.check(params, 1);
/*     */     } 
/* 265 */     JNI.callPV(target, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetNamedBufferParameterui64vNV(@NativeType("GLuint") int buffer, @NativeType("GLenum") int pname, @NativeType("GLuint64EXT *") long[] params) {
/* 270 */     long __functionAddress = (GL.getICD()).glGetNamedBufferParameterui64vNV;
/* 271 */     if (Checks.CHECKS) {
/* 272 */       Checks.check(__functionAddress);
/* 273 */       Checks.check(params, 1);
/*     */     } 
/* 275 */     JNI.callPV(buffer, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetIntegerui64vNV(@NativeType("GLenum") int value, @NativeType("GLuint64EXT *") long[] result) {
/* 280 */     long __functionAddress = (GL.getICD()).glGetIntegerui64vNV;
/* 281 */     if (Checks.CHECKS) {
/* 282 */       Checks.check(__functionAddress);
/* 283 */       Checks.check(result, 1);
/*     */     } 
/* 285 */     JNI.callPV(value, result, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniformui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 290 */     long __functionAddress = (GL.getICD()).glUniformui64vNV;
/* 291 */     if (Checks.CHECKS) {
/* 292 */       Checks.check(__functionAddress);
/*     */     }
/* 294 */     JNI.callPV(location, value.length, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetUniformui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT *") long[] params) {
/* 299 */     long __functionAddress = (GL.getICD()).glGetUniformui64vNV;
/* 300 */     if (Checks.CHECKS) {
/* 301 */       Checks.check(__functionAddress);
/* 302 */       Checks.check(params, 1);
/*     */     } 
/* 304 */     JNI.callPV(program, location, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniformui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 309 */     long __functionAddress = (GL.getICD()).glProgramUniformui64vNV;
/* 310 */     if (Checks.CHECKS) {
/* 311 */       Checks.check(__functionAddress);
/*     */     }
/* 313 */     JNI.callPV(program, location, value.length, value, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glMakeBufferResidentNV(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2);
/*     */   
/*     */   public static native void glMakeBufferNonResidentNV(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsBufferResidentNV(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   public static native void glMakeNamedBufferResidentNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*     */   
/*     */   public static native void glMakeNamedBufferNonResidentNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsNamedBufferResidentNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglGetBufferParameterui64vNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetNamedBufferParameterui64vNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetIntegerui64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glUniformui64NV(@NativeType("GLint") int paramInt, @NativeType("GLuint64EXT") long paramLong);
/*     */   
/*     */   public static native void nglUniformui64vNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetUniformui64vNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glProgramUniformui64NV(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint64EXT") long paramLong);
/*     */   
/*     */   public static native void nglProgramUniformui64vNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVShaderBufferLoad.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */