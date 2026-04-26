/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.LongBuffer;
/*     */ import java.util.Set;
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
/*     */ public class NVVertexAttribInteger64bit
/*     */ {
/*     */   public static final int GL_INT64_NV = 5134;
/*     */   public static final int GL_UNSIGNED_INT64_NV = 5135;
/*     */   
/*     */   static {
/*  35 */     GL.initialize();
/*     */   }
/*     */   protected NVVertexAttribInteger64bit() {
/*  38 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  42 */     return Checks.checkFunctions(new long[] { caps.glVertexAttribL1i64NV, caps.glVertexAttribL2i64NV, caps.glVertexAttribL3i64NV, caps.glVertexAttribL4i64NV, caps.glVertexAttribL1i64vNV, caps.glVertexAttribL2i64vNV, caps.glVertexAttribL3i64vNV, caps.glVertexAttribL4i64vNV, caps.glVertexAttribL1ui64NV, caps.glVertexAttribL2ui64NV, caps.glVertexAttribL3ui64NV, caps.glVertexAttribL4ui64NV, caps.glVertexAttribL1ui64vNV, caps.glVertexAttribL2ui64vNV, caps.glVertexAttribL3ui64vNV, caps.glVertexAttribL4ui64vNV, caps.glGetVertexAttribLi64vNV, caps.glGetVertexAttribLui64vNV, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  47 */           ext.contains("GL_NV_vertex_buffer_unified_memory") ? caps.glVertexAttribLFormatNV : -1L });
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
/*     */   public static void glVertexAttribL1i64vNV(@NativeType("GLuint") int index, @NativeType("GLint64EXT const *") LongBuffer v) {
/*  72 */     if (Checks.CHECKS) {
/*  73 */       Checks.check(v, 1);
/*     */     }
/*  75 */     nglVertexAttribL1i64vNV(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL2i64vNV(@NativeType("GLuint") int index, @NativeType("GLint64EXT const *") LongBuffer v) {
/*  83 */     if (Checks.CHECKS) {
/*  84 */       Checks.check(v, 2);
/*     */     }
/*  86 */     nglVertexAttribL2i64vNV(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL3i64vNV(@NativeType("GLuint") int index, @NativeType("GLint64EXT const *") LongBuffer v) {
/*  94 */     if (Checks.CHECKS) {
/*  95 */       Checks.check(v, 3);
/*     */     }
/*  97 */     nglVertexAttribL3i64vNV(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL4i64vNV(@NativeType("GLuint") int index, @NativeType("GLint64EXT const *") LongBuffer v) {
/* 105 */     if (Checks.CHECKS) {
/* 106 */       Checks.check(v, 4);
/*     */     }
/* 108 */     nglVertexAttribL4i64vNV(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttribL1ui64vNV(@NativeType("GLuint") int index, @NativeType("GLuint64EXT const *") LongBuffer v) {
/* 132 */     if (Checks.CHECKS) {
/* 133 */       Checks.check(v, 1);
/*     */     }
/* 135 */     nglVertexAttribL1ui64vNV(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL2ui64vNV(@NativeType("GLuint") int index, @NativeType("GLuint64EXT const *") LongBuffer v) {
/* 143 */     if (Checks.CHECKS) {
/* 144 */       Checks.check(v, 2);
/*     */     }
/* 146 */     nglVertexAttribL2ui64vNV(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL3ui64vNV(@NativeType("GLuint") int index, @NativeType("GLuint64EXT const *") LongBuffer v) {
/* 154 */     if (Checks.CHECKS) {
/* 155 */       Checks.check(v, 3);
/*     */     }
/* 157 */     nglVertexAttribL3ui64vNV(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL4ui64vNV(@NativeType("GLuint") int index, @NativeType("GLuint64EXT const *") LongBuffer v) {
/* 165 */     if (Checks.CHECKS) {
/* 166 */       Checks.check(v, 4);
/*     */     }
/* 168 */     nglVertexAttribL4ui64vNV(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetVertexAttribLi64vNV(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint64EXT *") LongBuffer params) {
/* 176 */     if (Checks.CHECKS) {
/* 177 */       Checks.check(params, 1);
/*     */     }
/* 179 */     nglGetVertexAttribLi64vNV(index, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetVertexAttribLi64NV(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 184 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 186 */       LongBuffer params = stack.callocLong(1);
/* 187 */       nglGetVertexAttribLi64vNV(index, pname, MemoryUtil.memAddress(params));
/* 188 */       return params.get(0);
/*     */     } finally {
/* 190 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetVertexAttribLui64vNV(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLuint64EXT *") LongBuffer params) {
/* 199 */     if (Checks.CHECKS) {
/* 200 */       Checks.check(params, 1);
/*     */     }
/* 202 */     nglGetVertexAttribLui64vNV(index, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetVertexAttribLui64NV(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 207 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 209 */       LongBuffer params = stack.callocLong(1);
/* 210 */       nglGetVertexAttribLui64vNV(index, pname, MemoryUtil.memAddress(params));
/* 211 */       return params.get(0);
/*     */     } finally {
/* 213 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL1i64vNV(@NativeType("GLuint") int index, @NativeType("GLint64EXT const *") long[] v) {
/* 223 */     long __functionAddress = (GL.getICD()).glVertexAttribL1i64vNV;
/* 224 */     if (Checks.CHECKS) {
/* 225 */       Checks.check(__functionAddress);
/* 226 */       Checks.check(v, 1);
/*     */     } 
/* 228 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL2i64vNV(@NativeType("GLuint") int index, @NativeType("GLint64EXT const *") long[] v) {
/* 233 */     long __functionAddress = (GL.getICD()).glVertexAttribL2i64vNV;
/* 234 */     if (Checks.CHECKS) {
/* 235 */       Checks.check(__functionAddress);
/* 236 */       Checks.check(v, 2);
/*     */     } 
/* 238 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL3i64vNV(@NativeType("GLuint") int index, @NativeType("GLint64EXT const *") long[] v) {
/* 243 */     long __functionAddress = (GL.getICD()).glVertexAttribL3i64vNV;
/* 244 */     if (Checks.CHECKS) {
/* 245 */       Checks.check(__functionAddress);
/* 246 */       Checks.check(v, 3);
/*     */     } 
/* 248 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL4i64vNV(@NativeType("GLuint") int index, @NativeType("GLint64EXT const *") long[] v) {
/* 253 */     long __functionAddress = (GL.getICD()).glVertexAttribL4i64vNV;
/* 254 */     if (Checks.CHECKS) {
/* 255 */       Checks.check(__functionAddress);
/* 256 */       Checks.check(v, 4);
/*     */     } 
/* 258 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL1ui64vNV(@NativeType("GLuint") int index, @NativeType("GLuint64EXT const *") long[] v) {
/* 263 */     long __functionAddress = (GL.getICD()).glVertexAttribL1ui64vNV;
/* 264 */     if (Checks.CHECKS) {
/* 265 */       Checks.check(__functionAddress);
/* 266 */       Checks.check(v, 1);
/*     */     } 
/* 268 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL2ui64vNV(@NativeType("GLuint") int index, @NativeType("GLuint64EXT const *") long[] v) {
/* 273 */     long __functionAddress = (GL.getICD()).glVertexAttribL2ui64vNV;
/* 274 */     if (Checks.CHECKS) {
/* 275 */       Checks.check(__functionAddress);
/* 276 */       Checks.check(v, 2);
/*     */     } 
/* 278 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL3ui64vNV(@NativeType("GLuint") int index, @NativeType("GLuint64EXT const *") long[] v) {
/* 283 */     long __functionAddress = (GL.getICD()).glVertexAttribL3ui64vNV;
/* 284 */     if (Checks.CHECKS) {
/* 285 */       Checks.check(__functionAddress);
/* 286 */       Checks.check(v, 3);
/*     */     } 
/* 288 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL4ui64vNV(@NativeType("GLuint") int index, @NativeType("GLuint64EXT const *") long[] v) {
/* 293 */     long __functionAddress = (GL.getICD()).glVertexAttribL4ui64vNV;
/* 294 */     if (Checks.CHECKS) {
/* 295 */       Checks.check(__functionAddress);
/* 296 */       Checks.check(v, 4);
/*     */     } 
/* 298 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetVertexAttribLi64vNV(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint64EXT *") long[] params) {
/* 303 */     long __functionAddress = (GL.getICD()).glGetVertexAttribLi64vNV;
/* 304 */     if (Checks.CHECKS) {
/* 305 */       Checks.check(__functionAddress);
/* 306 */       Checks.check(params, 1);
/*     */     } 
/* 308 */     JNI.callPV(index, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetVertexAttribLui64vNV(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLuint64EXT *") long[] params) {
/* 313 */     long __functionAddress = (GL.getICD()).glGetVertexAttribLui64vNV;
/* 314 */     if (Checks.CHECKS) {
/* 315 */       Checks.check(__functionAddress);
/* 316 */       Checks.check(params, 1);
/*     */     } 
/* 318 */     JNI.callPV(index, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glVertexAttribL1i64NV(@NativeType("GLuint") int paramInt, @NativeType("GLint64EXT") long paramLong);
/*     */   
/*     */   public static native void glVertexAttribL2i64NV(@NativeType("GLuint") int paramInt, @NativeType("GLint64EXT") long paramLong1, @NativeType("GLint64EXT") long paramLong2);
/*     */   
/*     */   public static native void glVertexAttribL3i64NV(@NativeType("GLuint") int paramInt, @NativeType("GLint64EXT") long paramLong1, @NativeType("GLint64EXT") long paramLong2, @NativeType("GLint64EXT") long paramLong3);
/*     */   
/*     */   public static native void glVertexAttribL4i64NV(@NativeType("GLuint") int paramInt, @NativeType("GLint64EXT") long paramLong1, @NativeType("GLint64EXT") long paramLong2, @NativeType("GLint64EXT") long paramLong3, @NativeType("GLint64EXT") long paramLong4);
/*     */   
/*     */   public static native void nglVertexAttribL1i64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL2i64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL3i64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL4i64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glVertexAttribL1ui64NV(@NativeType("GLuint") int paramInt, @NativeType("GLuint64EXT") long paramLong);
/*     */   
/*     */   public static native void glVertexAttribL2ui64NV(@NativeType("GLuint") int paramInt, @NativeType("GLuint64EXT") long paramLong1, @NativeType("GLuint64EXT") long paramLong2);
/*     */   
/*     */   public static native void glVertexAttribL3ui64NV(@NativeType("GLuint") int paramInt, @NativeType("GLuint64EXT") long paramLong1, @NativeType("GLuint64EXT") long paramLong2, @NativeType("GLuint64EXT") long paramLong3);
/*     */   
/*     */   public static native void glVertexAttribL4ui64NV(@NativeType("GLuint") int paramInt, @NativeType("GLuint64EXT") long paramLong1, @NativeType("GLuint64EXT") long paramLong2, @NativeType("GLuint64EXT") long paramLong3, @NativeType("GLuint64EXT") long paramLong4);
/*     */   
/*     */   public static native void nglVertexAttribL1ui64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL2ui64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL3ui64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL4ui64vNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGetVertexAttribLi64vNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetVertexAttribLui64vNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glVertexAttribLFormatNV(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVVertexAttribInteger64bit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */