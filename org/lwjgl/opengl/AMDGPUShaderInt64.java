/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.LongBuffer;
/*     */ import java.util.Set;
/*     */ import org.lwjgl.system.Checks;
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
/*     */ public class AMDGPUShaderInt64
/*     */ {
/*     */   public static final int GL_INT64_NV = 5134;
/*     */   public static final int GL_UNSIGNED_INT64_NV = 5135;
/*     */   public static final int GL_INT8_NV = 36832;
/*     */   public static final int GL_INT8_VEC2_NV = 36833;
/*     */   public static final int GL_INT8_VEC3_NV = 36834;
/*     */   public static final int GL_INT8_VEC4_NV = 36835;
/*     */   public static final int GL_INT16_NV = 36836;
/*     */   public static final int GL_INT16_VEC2_NV = 36837;
/*     */   public static final int GL_INT16_VEC3_NV = 36838;
/*     */   public static final int GL_INT16_VEC4_NV = 36839;
/*     */   public static final int GL_INT64_VEC2_NV = 36841;
/*     */   public static final int GL_INT64_VEC3_NV = 36842;
/*     */   public static final int GL_INT64_VEC4_NV = 36843;
/*     */   public static final int GL_UNSIGNED_INT8_NV = 36844;
/*     */   public static final int GL_UNSIGNED_INT8_VEC2_NV = 36845;
/*     */   public static final int GL_UNSIGNED_INT8_VEC3_NV = 36846;
/*     */   public static final int GL_UNSIGNED_INT8_VEC4_NV = 36847;
/*     */   public static final int GL_UNSIGNED_INT16_NV = 36848;
/*     */   public static final int GL_UNSIGNED_INT16_VEC2_NV = 36849;
/*     */   public static final int GL_UNSIGNED_INT16_VEC3_NV = 36850;
/*     */   public static final int GL_UNSIGNED_INT16_VEC4_NV = 36851;
/*     */   public static final int GL_UNSIGNED_INT64_VEC2_NV = 36853;
/*     */   public static final int GL_UNSIGNED_INT64_VEC3_NV = 36854;
/*     */   public static final int GL_UNSIGNED_INT64_VEC4_NV = 36855;
/*     */   public static final int GL_FLOAT16_NV = 36856;
/*     */   public static final int GL_FLOAT16_VEC2_NV = 36857;
/*     */   public static final int GL_FLOAT16_VEC3_NV = 36858;
/*     */   public static final int GL_FLOAT16_VEC4_NV = 36859;
/*     */   
/*     */   static {
/*  69 */     GL.initialize();
/*     */   }
/*     */   protected AMDGPUShaderInt64() {
/*  72 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  76 */     return Checks.checkFunctions(new long[] { caps.glUniform1i64NV, caps.glUniform2i64NV, caps.glUniform3i64NV, caps.glUniform4i64NV, caps.glUniform1i64vNV, caps.glUniform2i64vNV, caps.glUniform3i64vNV, caps.glUniform4i64vNV, caps.glUniform1ui64NV, caps.glUniform2ui64NV, caps.glUniform3ui64NV, caps.glUniform4ui64NV, caps.glUniform1ui64vNV, caps.glUniform2ui64vNV, caps.glUniform3ui64vNV, caps.glUniform4ui64vNV, caps.glGetUniformi64vNV, caps.glGetUniformui64vNV, 
/*     */ 
/*     */ 
/*     */           
/*  80 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform1i64NV : -1L, 
/*  81 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform2i64NV : -1L, 
/*  82 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform3i64NV : -1L, 
/*  83 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform4i64NV : -1L, 
/*  84 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform1i64vNV : -1L, 
/*  85 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform2i64vNV : -1L, 
/*  86 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform3i64vNV : -1L, 
/*  87 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform4i64vNV : -1L, 
/*  88 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform1ui64NV : -1L, 
/*  89 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform2ui64NV : -1L, 
/*  90 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform3ui64NV : -1L, 
/*  91 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform4ui64NV : -1L, 
/*  92 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform1ui64vNV : -1L, 
/*  93 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform2ui64vNV : -1L, 
/*  94 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform3ui64vNV : -1L, 
/*  95 */           ext.contains("GL_EXT_direct_state_access") ? caps.glProgramUniform4ui64vNV : -1L });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform1i64NV(@NativeType("GLint") int location, @NativeType("GLint64EXT") long x) {
/* 102 */     NVGPUShader5.glUniform1i64NV(location, x);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform2i64NV(@NativeType("GLint") int location, @NativeType("GLint64EXT") long x, @NativeType("GLint64EXT") long y) {
/* 108 */     NVGPUShader5.glUniform2i64NV(location, x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform3i64NV(@NativeType("GLint") int location, @NativeType("GLint64EXT") long x, @NativeType("GLint64EXT") long y, @NativeType("GLint64EXT") long z) {
/* 114 */     NVGPUShader5.glUniform3i64NV(location, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform4i64NV(@NativeType("GLint") int location, @NativeType("GLint64EXT") long x, @NativeType("GLint64EXT") long y, @NativeType("GLint64EXT") long z, @NativeType("GLint64EXT") long w) {
/* 120 */     NVGPUShader5.glUniform4i64NV(location, x, y, z, w);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglUniform1i64vNV(int location, int count, long value) {
/* 126 */     NVGPUShader5.nglUniform1i64vNV(location, count, value);
/*     */   }
/*     */   
/*     */   public static void glUniform1i64vNV(@NativeType("GLint") int location, @NativeType("GLint64EXT const *") LongBuffer value) {
/* 130 */     NVGPUShader5.glUniform1i64vNV(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglUniform2i64vNV(int location, int count, long value) {
/* 136 */     NVGPUShader5.nglUniform2i64vNV(location, count, value);
/*     */   }
/*     */   
/*     */   public static void glUniform2i64vNV(@NativeType("GLint") int location, @NativeType("GLint64EXT const *") LongBuffer value) {
/* 140 */     NVGPUShader5.glUniform2i64vNV(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglUniform3i64vNV(int location, int count, long value) {
/* 146 */     NVGPUShader5.nglUniform3i64vNV(location, count, value);
/*     */   }
/*     */   
/*     */   public static void glUniform3i64vNV(@NativeType("GLint") int location, @NativeType("GLint64EXT const *") LongBuffer value) {
/* 150 */     NVGPUShader5.glUniform3i64vNV(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglUniform4i64vNV(int location, int count, long value) {
/* 156 */     NVGPUShader5.nglUniform4i64vNV(location, count, value);
/*     */   }
/*     */   
/*     */   public static void glUniform4i64vNV(@NativeType("GLint") int location, @NativeType("GLint64EXT const *") LongBuffer value) {
/* 160 */     NVGPUShader5.glUniform4i64vNV(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform1ui64NV(@NativeType("GLint") int location, @NativeType("GLuint64EXT") long x) {
/* 166 */     NVGPUShader5.glUniform1ui64NV(location, x);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform2ui64NV(@NativeType("GLint") int location, @NativeType("GLuint64EXT") long x, @NativeType("GLuint64EXT") long y) {
/* 172 */     NVGPUShader5.glUniform2ui64NV(location, x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform3ui64NV(@NativeType("GLint") int location, @NativeType("GLuint64EXT") long x, @NativeType("GLuint64EXT") long y, @NativeType("GLuint64EXT") long z) {
/* 178 */     NVGPUShader5.glUniform3ui64NV(location, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glUniform4ui64NV(@NativeType("GLint") int location, @NativeType("GLuint64EXT") long x, @NativeType("GLuint64EXT") long y, @NativeType("GLuint64EXT") long z, @NativeType("GLuint64EXT") long w) {
/* 184 */     NVGPUShader5.glUniform4ui64NV(location, x, y, z, w);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglUniform1ui64vNV(int location, int count, long value) {
/* 190 */     NVGPUShader5.nglUniform1ui64vNV(location, count, value);
/*     */   }
/*     */   
/*     */   public static void glUniform1ui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 194 */     NVGPUShader5.glUniform1ui64vNV(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglUniform2ui64vNV(int location, int count, long value) {
/* 200 */     NVGPUShader5.nglUniform2ui64vNV(location, count, value);
/*     */   }
/*     */   
/*     */   public static void glUniform2ui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT *") LongBuffer value) {
/* 204 */     NVGPUShader5.glUniform2ui64vNV(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglUniform3ui64vNV(int location, int count, long value) {
/* 210 */     NVGPUShader5.nglUniform3ui64vNV(location, count, value);
/*     */   }
/*     */   
/*     */   public static void glUniform3ui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 214 */     NVGPUShader5.glUniform3ui64vNV(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglUniform4ui64vNV(int location, int count, long value) {
/* 220 */     NVGPUShader5.nglUniform4ui64vNV(location, count, value);
/*     */   }
/*     */   
/*     */   public static void glUniform4ui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 224 */     NVGPUShader5.glUniform4ui64vNV(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetUniformi64vNV(int program, int location, long params) {
/* 230 */     NVGPUShader5.nglGetUniformi64vNV(program, location, params);
/*     */   }
/*     */   
/*     */   public static void glGetUniformi64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT *") LongBuffer params) {
/* 234 */     NVGPUShader5.glGetUniformi64vNV(program, location, params);
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetUniformi64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 239 */     return NVGPUShader5.glGetUniformi64NV(program, location);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetUniformui64vNV(int program, int location, long params) {
/* 245 */     NVShaderBufferLoad.nglGetUniformui64vNV(program, location, params);
/*     */   }
/*     */   
/*     */   public static void glGetUniformui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT *") LongBuffer params) {
/* 249 */     NVShaderBufferLoad.glGetUniformui64vNV(program, location, params);
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetUniformui64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 254 */     return NVShaderBufferLoad.glGetUniformui64NV(program, location);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramUniform1i64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT") long x) {
/* 260 */     NVGPUShader5.glProgramUniform1i64NV(program, location, x);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramUniform2i64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT") long x, @NativeType("GLint64EXT") long y) {
/* 266 */     NVGPUShader5.glProgramUniform2i64NV(program, location, x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramUniform3i64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT") long x, @NativeType("GLint64EXT") long y, @NativeType("GLint64EXT") long z) {
/* 272 */     NVGPUShader5.glProgramUniform3i64NV(program, location, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramUniform4i64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT") long x, @NativeType("GLint64EXT") long y, @NativeType("GLint64EXT") long z, @NativeType("GLint64EXT") long w) {
/* 278 */     NVGPUShader5.glProgramUniform4i64NV(program, location, x, y, z, w);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramUniform1i64vNV(int program, int location, int count, long value) {
/* 284 */     NVGPUShader5.nglProgramUniform1i64vNV(program, location, count, value);
/*     */   }
/*     */   
/*     */   public static void glProgramUniform1i64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT const *") LongBuffer value) {
/* 288 */     NVGPUShader5.glProgramUniform1i64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramUniform2i64vNV(int program, int location, int count, long value) {
/* 294 */     NVGPUShader5.nglProgramUniform2i64vNV(program, location, count, value);
/*     */   }
/*     */   
/*     */   public static void glProgramUniform2i64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT const *") LongBuffer value) {
/* 298 */     NVGPUShader5.glProgramUniform2i64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramUniform3i64vNV(int program, int location, int count, long value) {
/* 304 */     NVGPUShader5.nglProgramUniform3i64vNV(program, location, count, value);
/*     */   }
/*     */   
/*     */   public static void glProgramUniform3i64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT const *") LongBuffer value) {
/* 308 */     NVGPUShader5.glProgramUniform3i64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramUniform4i64vNV(int program, int location, int count, long value) {
/* 314 */     NVGPUShader5.nglProgramUniform4i64vNV(program, location, count, value);
/*     */   }
/*     */   
/*     */   public static void glProgramUniform4i64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT const *") LongBuffer value) {
/* 318 */     NVGPUShader5.glProgramUniform4i64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramUniform1ui64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT") long x) {
/* 324 */     NVGPUShader5.glProgramUniform1ui64NV(program, location, x);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramUniform2ui64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT") long x, @NativeType("GLuint64EXT") long y) {
/* 330 */     NVGPUShader5.glProgramUniform2ui64NV(program, location, x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramUniform3ui64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT") long x, @NativeType("GLuint64EXT") long y, @NativeType("GLuint64EXT") long z) {
/* 336 */     NVGPUShader5.glProgramUniform3ui64NV(program, location, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramUniform4ui64NV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT") long x, @NativeType("GLuint64EXT") long y, @NativeType("GLuint64EXT") long z, @NativeType("GLuint64EXT") long w) {
/* 342 */     NVGPUShader5.glProgramUniform4ui64NV(program, location, x, y, z, w);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramUniform1ui64vNV(int program, int location, int count, long value) {
/* 348 */     NVGPUShader5.nglProgramUniform1ui64vNV(program, location, count, value);
/*     */   }
/*     */   
/*     */   public static void glProgramUniform1ui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 352 */     NVGPUShader5.glProgramUniform1ui64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramUniform2ui64vNV(int program, int location, int count, long value) {
/* 358 */     NVGPUShader5.nglProgramUniform2ui64vNV(program, location, count, value);
/*     */   }
/*     */   
/*     */   public static void glProgramUniform2ui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 362 */     NVGPUShader5.glProgramUniform2ui64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramUniform3ui64vNV(int program, int location, int count, long value) {
/* 368 */     NVGPUShader5.nglProgramUniform3ui64vNV(program, location, count, value);
/*     */   }
/*     */   
/*     */   public static void glProgramUniform3ui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 372 */     NVGPUShader5.glProgramUniform3ui64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramUniform4ui64vNV(int program, int location, int count, long value) {
/* 378 */     NVGPUShader5.nglProgramUniform4ui64vNV(program, location, count, value);
/*     */   }
/*     */   
/*     */   public static void glProgramUniform4ui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") LongBuffer value) {
/* 382 */     NVGPUShader5.glProgramUniform4ui64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform1i64vNV(@NativeType("GLint") int location, @NativeType("GLint64EXT const *") long[] value) {
/* 387 */     NVGPUShader5.glUniform1i64vNV(location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform2i64vNV(@NativeType("GLint") int location, @NativeType("GLint64EXT const *") long[] value) {
/* 392 */     NVGPUShader5.glUniform2i64vNV(location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform3i64vNV(@NativeType("GLint") int location, @NativeType("GLint64EXT const *") long[] value) {
/* 397 */     NVGPUShader5.glUniform3i64vNV(location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform4i64vNV(@NativeType("GLint") int location, @NativeType("GLint64EXT const *") long[] value) {
/* 402 */     NVGPUShader5.glUniform4i64vNV(location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform1ui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 407 */     NVGPUShader5.glUniform1ui64vNV(location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform2ui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT *") long[] value) {
/* 412 */     NVGPUShader5.glUniform2ui64vNV(location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform3ui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 417 */     NVGPUShader5.glUniform3ui64vNV(location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glUniform4ui64vNV(@NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 422 */     NVGPUShader5.glUniform4ui64vNV(location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetUniformi64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT *") long[] params) {
/* 427 */     NVGPUShader5.glGetUniformi64vNV(program, location, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetUniformui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT *") long[] params) {
/* 432 */     NVShaderBufferLoad.glGetUniformui64vNV(program, location, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform1i64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT const *") long[] value) {
/* 437 */     NVGPUShader5.glProgramUniform1i64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform2i64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT const *") long[] value) {
/* 442 */     NVGPUShader5.glProgramUniform2i64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform3i64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT const *") long[] value) {
/* 447 */     NVGPUShader5.glProgramUniform3i64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform4i64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint64EXT const *") long[] value) {
/* 452 */     NVGPUShader5.glProgramUniform4i64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform1ui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 457 */     NVGPUShader5.glProgramUniform1ui64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform2ui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 462 */     NVGPUShader5.glProgramUniform2ui64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform3ui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 467 */     NVGPUShader5.glProgramUniform3ui64vNV(program, location, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glProgramUniform4ui64vNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint64EXT const *") long[] value) {
/* 472 */     NVGPUShader5.glProgramUniform4ui64vNV(program, location, value);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\AMDGPUShaderInt64.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */