/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ public class ARBSamplerObjects
/*     */ {
/*     */   public static final int GL_SAMPLER_BINDING = 35097;
/*     */   
/*     */   static {
/*  37 */     GL.initialize();
/*     */   }
/*     */   protected ARBSamplerObjects() {
/*  40 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  44 */     return Checks.checkFunctions(new long[] { caps.glGenSamplers, caps.glDeleteSamplers, caps.glIsSampler, caps.glBindSampler, caps.glSamplerParameteri, caps.glSamplerParameterf, caps.glSamplerParameteriv, caps.glSamplerParameterfv, caps.glSamplerParameterIiv, caps.glSamplerParameterIuiv, caps.glGetSamplerParameteriv, caps.glGetSamplerParameterfv, caps.glGetSamplerParameterIiv, caps.glGetSamplerParameterIuiv });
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
/*     */   public static void nglGenSamplers(int count, long samplers) {
/*  59 */     GL33C.nglGenSamplers(count, samplers);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenSamplers(@NativeType("GLuint *") IntBuffer samplers) {
/*  68 */     GL33C.glGenSamplers(samplers);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenSamplers() {
/*  74 */     return GL33C.glGenSamplers();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglDeleteSamplers(int count, long samplers) {
/*  85 */     GL33C.nglDeleteSamplers(count, samplers);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteSamplers(@NativeType("GLuint const *") IntBuffer samplers) {
/*  94 */     GL33C.glDeleteSamplers(samplers);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteSamplers(@NativeType("GLuint const *") int sampler) {
/*  99 */     GL33C.glDeleteSamplers(sampler);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static boolean glIsSampler(@NativeType("GLuint") int sampler) {
/* 111 */     return GL33C.glIsSampler(sampler);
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
/*     */   public static void glBindSampler(@NativeType("GLuint") int unit, @NativeType("GLuint") int sampler) {
/* 123 */     GL33C.glBindSampler(unit, sampler);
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
/*     */   public static void glSamplerParameteri(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint") int param) {
/* 136 */     GL33C.glSamplerParameteri(sampler, pname, param);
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
/*     */   public static void glSamplerParameterf(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param) {
/* 149 */     GL33C.glSamplerParameterf(sampler, pname, param);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglSamplerParameteriv(int sampler, int pname, long params) {
/* 156 */     GL33C.nglSamplerParameteriv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/* 167 */     GL33C.glSamplerParameteriv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglSamplerParameterfv(int sampler, int pname, long params) {
/* 174 */     GL33C.nglSamplerParameterfv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/* 185 */     GL33C.glSamplerParameterfv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglSamplerParameterIiv(int sampler, int pname, long params) {
/* 192 */     GL33C.nglSamplerParameterIiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/* 203 */     GL33C.glSamplerParameterIiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglSamplerParameterIuiv(int sampler, int pname, long params) {
/* 210 */     GL33C.nglSamplerParameterIuiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint const *") IntBuffer params) {
/* 221 */     GL33C.glSamplerParameterIuiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetSamplerParameteriv(int sampler, int pname, long params) {
/* 228 */     GL33C.nglGetSamplerParameteriv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 239 */     GL33C.glGetSamplerParameteriv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetSamplerParameteri(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname) {
/* 250 */     return GL33C.glGetSamplerParameteri(sampler, pname);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetSamplerParameterfv(int sampler, int pname, long params) {
/* 257 */     GL33C.nglGetSamplerParameterfv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/* 268 */     GL33C.glGetSamplerParameterfv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static float glGetSamplerParameterf(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname) {
/* 279 */     return GL33C.glGetSamplerParameterf(sampler, pname);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetSamplerParameterIiv(int sampler, int pname, long params) {
/* 286 */     GL33C.nglGetSamplerParameterIiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 297 */     GL33C.glGetSamplerParameterIiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetSamplerParameterIi(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname) {
/* 308 */     return GL33C.glGetSamplerParameterIi(sampler, pname);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetSamplerParameterIuiv(int sampler, int pname, long params) {
/* 315 */     GL33C.nglGetSamplerParameterIuiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/* 326 */     GL33C.glGetSamplerParameterIuiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetSamplerParameterIui(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname) {
/* 337 */     return GL33C.glGetSamplerParameterIui(sampler, pname);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenSamplers(@NativeType("GLuint *") int[] samplers) {
/* 342 */     GL33C.glGenSamplers(samplers);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteSamplers(@NativeType("GLuint const *") int[] samplers) {
/* 347 */     GL33C.glDeleteSamplers(samplers);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 352 */     GL33C.glSamplerParameteriv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/* 357 */     GL33C.glSamplerParameterfv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 362 */     GL33C.glSamplerParameterIiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint const *") int[] params) {
/* 367 */     GL33C.glSamplerParameterIuiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 372 */     GL33C.glGetSamplerParameteriv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 377 */     GL33C.glGetSamplerParameterfv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 382 */     GL33C.glGetSamplerParameterIiv(sampler, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/* 387 */     GL33C.glGetSamplerParameterIuiv(sampler, pname, params);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBSamplerObjects.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */