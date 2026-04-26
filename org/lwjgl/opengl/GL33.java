/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.LongBuffer;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.JNI;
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
/*      */ public class GL33
/*      */   extends GL32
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
/*   90 */     GL.initialize();
/*      */   }
/*      */   protected GL33() {
/*   93 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps, boolean fc) {
/*   97 */     return ((fc || Checks.checkFunctions(new long[] { caps.glVertexP2ui, caps.glVertexP3ui, caps.glVertexP4ui, caps.glVertexP2uiv, caps.glVertexP3uiv, caps.glVertexP4uiv, caps.glTexCoordP1ui, caps.glTexCoordP2ui, caps.glTexCoordP3ui, caps.glTexCoordP4ui, caps.glTexCoordP1uiv, caps.glTexCoordP2uiv, caps.glTexCoordP3uiv, caps.glTexCoordP4uiv, caps.glMultiTexCoordP1ui, caps.glMultiTexCoordP2ui, caps.glMultiTexCoordP3ui, caps.glMultiTexCoordP4ui, caps.glMultiTexCoordP1uiv, caps.glMultiTexCoordP2uiv, caps.glMultiTexCoordP3uiv, caps.glMultiTexCoordP4uiv, caps.glNormalP3ui, caps.glNormalP3uiv, caps.glColorP3ui, caps.glColorP4ui, caps.glColorP3uiv, caps.glColorP4uiv, caps.glSecondaryColorP3ui, caps.glSecondaryColorP3uiv
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  103 */         })) && Checks.checkFunctions(new long[] { 
/*      */           caps.glBindFragDataLocationIndexed, caps.glGetFragDataIndex, caps.glGenSamplers, caps.glDeleteSamplers, caps.glIsSampler, caps.glBindSampler, caps.glSamplerParameteri, caps.glSamplerParameterf, caps.glSamplerParameteriv, caps.glSamplerParameterfv, 
/*      */           caps.glSamplerParameterIiv, caps.glSamplerParameterIuiv, caps.glGetSamplerParameteriv, caps.glGetSamplerParameterfv, caps.glGetSamplerParameterIiv, caps.glGetSamplerParameterIuiv, caps.glQueryCounter, caps.glGetQueryObjecti64v, caps.glGetQueryObjectui64v, caps.glVertexAttribDivisor, 
/*      */           caps.glVertexAttribP1ui, caps.glVertexAttribP2ui, caps.glVertexAttribP3ui, caps.glVertexAttribP4ui, caps.glVertexAttribP1uiv, caps.glVertexAttribP2uiv, caps.glVertexAttribP3uiv, caps.glVertexAttribP4uiv }));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglBindFragDataLocationIndexed(int program, int colorNumber, int index, long name) {
/*  117 */     GL33C.nglBindFragDataLocationIndexed(program, colorNumber, index, name);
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
/*      */   public static void glBindFragDataLocationIndexed(@NativeType("GLuint") int program, @NativeType("GLuint") int colorNumber, @NativeType("GLuint") int index, @NativeType("GLchar const *") ByteBuffer name) {
/*  131 */     GL33C.glBindFragDataLocationIndexed(program, colorNumber, index, name);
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
/*  145 */     GL33C.glBindFragDataLocationIndexed(program, colorNumber, index, name);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nglGetFragDataIndex(int program, long name) {
/*  152 */     return GL33C.nglGetFragDataIndex(program, name);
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
/*      */   public static int glGetFragDataIndex(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer name) {
/*  165 */     return GL33C.glGetFragDataIndex(program, name);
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
/*  178 */     return GL33C.glGetFragDataIndex(program, name);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGenSamplers(int count, long samplers) {
/*  189 */     GL33C.nglGenSamplers(count, samplers);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenSamplers(@NativeType("GLuint *") IntBuffer samplers) {
/*  200 */     GL33C.glGenSamplers(samplers);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGenSamplers() {
/*  210 */     return GL33C.glGenSamplers();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglDeleteSamplers(int count, long samplers) {
/*  221 */     GL33C.nglDeleteSamplers(count, samplers);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteSamplers(@NativeType("GLuint const *") IntBuffer samplers) {
/*  232 */     GL33C.glDeleteSamplers(samplers);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteSamplers(@NativeType("GLuint const *") int sampler) {
/*  241 */     GL33C.glDeleteSamplers(sampler);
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
/*      */   @NativeType("GLboolean")
/*      */   public static boolean glIsSampler(@NativeType("GLuint") int sampler) {
/*  255 */     return GL33C.glIsSampler(sampler);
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
/*      */   public static void glBindSampler(@NativeType("GLuint") int unit, @NativeType("GLuint") int sampler) {
/*  269 */     GL33C.glBindSampler(unit, sampler);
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
/*      */   public static void glSamplerParameteri(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint") int param) {
/*  284 */     GL33C.glSamplerParameteri(sampler, pname, param);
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
/*      */   public static void glSamplerParameterf(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param) {
/*  299 */     GL33C.glSamplerParameterf(sampler, pname, param);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglSamplerParameteriv(int sampler, int pname, long params) {
/*  306 */     GL33C.nglSamplerParameteriv(sampler, pname, params);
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
/*      */   public static void glSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  319 */     GL33C.glSamplerParameteriv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglSamplerParameterfv(int sampler, int pname, long params) {
/*  326 */     GL33C.nglSamplerParameterfv(sampler, pname, params);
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
/*      */   public static void glSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  339 */     GL33C.glSamplerParameterfv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglSamplerParameterIiv(int sampler, int pname, long params) {
/*  346 */     GL33C.nglSamplerParameterIiv(sampler, pname, params);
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
/*      */   public static void glSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  359 */     GL33C.glSamplerParameterIiv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglSamplerParameterIuiv(int sampler, int pname, long params) {
/*  366 */     GL33C.nglSamplerParameterIuiv(sampler, pname, params);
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
/*      */   public static void glSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint const *") IntBuffer params) {
/*  379 */     GL33C.glSamplerParameterIuiv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetSamplerParameteriv(int sampler, int pname, long params) {
/*  386 */     GL33C.nglGetSamplerParameteriv(sampler, pname, params);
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
/*      */   public static void glGetSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  399 */     GL33C.glGetSamplerParameteriv(sampler, pname, params);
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
/*  412 */     return GL33C.glGetSamplerParameteri(sampler, pname);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetSamplerParameterfv(int sampler, int pname, long params) {
/*  419 */     GL33C.nglGetSamplerParameterfv(sampler, pname, params);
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
/*      */   public static void glGetSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  432 */     GL33C.glGetSamplerParameterfv(sampler, pname, params);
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
/*  445 */     return GL33C.glGetSamplerParameterf(sampler, pname);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetSamplerParameterIiv(int sampler, int pname, long params) {
/*  452 */     GL33C.nglGetSamplerParameterIiv(sampler, pname, params);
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
/*      */   public static void glGetSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  465 */     GL33C.glGetSamplerParameterIiv(sampler, pname, params);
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
/*  478 */     return GL33C.glGetSamplerParameterIi(sampler, pname);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetSamplerParameterIuiv(int sampler, int pname, long params) {
/*  485 */     GL33C.nglGetSamplerParameterIuiv(sampler, pname, params);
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
/*      */   public static void glGetSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/*  498 */     GL33C.glGetSamplerParameterIuiv(sampler, pname, params);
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
/*  511 */     return GL33C.glGetSamplerParameterIui(sampler, pname);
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
/*      */   public static void glQueryCounter(@NativeType("GLuint") int id, @NativeType("GLenum") int target) {
/*  525 */     GL33C.glQueryCounter(id, target);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetQueryObjecti64v(int id, int pname, long params) {
/*  532 */     GL33C.nglGetQueryObjecti64v(id, pname, params);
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
/*      */   public static void glGetQueryObjecti64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") LongBuffer params) {
/*  545 */     GL33C.glGetQueryObjecti64v(id, pname, params);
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
/*  558 */     return GL33C.glGetQueryObjecti64(id, pname);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetQueryObjectui64v(int id, int pname, long params) {
/*  565 */     GL33C.nglGetQueryObjectui64v(id, pname, params);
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
/*      */   public static void glGetQueryObjectui64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") LongBuffer params) {
/*  578 */     GL33C.glGetQueryObjectui64v(id, pname, params);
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
/*  591 */     return GL33C.glGetQueryObjectui64(id, pname);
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
/*      */   public static void glVertexAttribDivisor(@NativeType("GLuint") int index, @NativeType("GLuint") int divisor) {
/*  605 */     GL33C.glVertexAttribDivisor(index, divisor);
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
/*      */   public static void glVertexP2uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer value) {
/*  658 */     if (Checks.CHECKS) {
/*  659 */       Checks.check(value, 1);
/*      */     }
/*  661 */     nglVertexP2uiv(type, MemoryUtil.memAddress(value));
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
/*      */   public static void glVertexP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer value) {
/*  678 */     if (Checks.CHECKS) {
/*  679 */       Checks.check(value, 1);
/*      */     }
/*  681 */     nglVertexP3uiv(type, MemoryUtil.memAddress(value));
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
/*      */   public static void glVertexP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer value) {
/*  698 */     if (Checks.CHECKS) {
/*  699 */       Checks.check(value, 1);
/*      */     }
/*  701 */     nglVertexP4uiv(type, MemoryUtil.memAddress(value));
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
/*      */   public static void glTexCoordP1uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  766 */     if (Checks.CHECKS) {
/*  767 */       Checks.check(coords, 1);
/*      */     }
/*  769 */     nglTexCoordP1uiv(type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glTexCoordP2uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  786 */     if (Checks.CHECKS) {
/*  787 */       Checks.check(coords, 1);
/*      */     }
/*  789 */     nglTexCoordP2uiv(type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glTexCoordP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  806 */     if (Checks.CHECKS) {
/*  807 */       Checks.check(coords, 1);
/*      */     }
/*  809 */     nglTexCoordP3uiv(type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glTexCoordP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  826 */     if (Checks.CHECKS) {
/*  827 */       Checks.check(coords, 1);
/*      */     }
/*  829 */     nglTexCoordP4uiv(type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glMultiTexCoordP1uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  899 */     if (Checks.CHECKS) {
/*  900 */       Checks.check(coords, 1);
/*      */     }
/*  902 */     nglMultiTexCoordP1uiv(texture, type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glMultiTexCoordP2uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  920 */     if (Checks.CHECKS) {
/*  921 */       Checks.check(coords, 1);
/*      */     }
/*  923 */     nglMultiTexCoordP2uiv(texture, type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glMultiTexCoordP3uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  941 */     if (Checks.CHECKS) {
/*  942 */       Checks.check(coords, 1);
/*      */     }
/*  944 */     nglMultiTexCoordP3uiv(texture, type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glMultiTexCoordP4uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  962 */     if (Checks.CHECKS) {
/*  963 */       Checks.check(coords, 1);
/*      */     }
/*  965 */     nglMultiTexCoordP4uiv(texture, type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glNormalP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/*  994 */     if (Checks.CHECKS) {
/*  995 */       Checks.check(coords, 1);
/*      */     }
/*  997 */     nglNormalP3uiv(type, MemoryUtil.memAddress(coords));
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
/*      */   public static void glColorP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer color) {
/* 1038 */     if (Checks.CHECKS) {
/* 1039 */       Checks.check(color, 1);
/*      */     }
/* 1041 */     nglColorP3uiv(type, MemoryUtil.memAddress(color));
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
/*      */   public static void glColorP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer color) {
/* 1058 */     if (Checks.CHECKS) {
/* 1059 */       Checks.check(color, 1);
/*      */     }
/* 1061 */     nglColorP4uiv(type, MemoryUtil.memAddress(color));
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
/*      */   public static void glSecondaryColorP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer color) {
/* 1090 */     if (Checks.CHECKS) {
/* 1091 */       Checks.check(color, 1);
/*      */     }
/* 1093 */     nglSecondaryColorP3uiv(type, MemoryUtil.memAddress(color));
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
/*      */   public static void glVertexAttribP1ui(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint") int value) {
/* 1109 */     GL33C.glVertexAttribP1ui(index, type, normalized, value);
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
/*      */   public static void glVertexAttribP2ui(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint") int value) {
/* 1125 */     GL33C.glVertexAttribP2ui(index, type, normalized, value);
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
/*      */   public static void glVertexAttribP3ui(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint") int value) {
/* 1141 */     GL33C.glVertexAttribP3ui(index, type, normalized, value);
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
/*      */   public static void glVertexAttribP4ui(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint") int value) {
/* 1157 */     GL33C.glVertexAttribP4ui(index, type, normalized, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttribP1uiv(int index, int type, boolean normalized, long value) {
/* 1164 */     GL33C.nglVertexAttribP1uiv(index, type, normalized, value);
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
/*      */   public static void glVertexAttribP1uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/* 1178 */     GL33C.glVertexAttribP1uiv(index, type, normalized, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttribP2uiv(int index, int type, boolean normalized, long value) {
/* 1185 */     GL33C.nglVertexAttribP2uiv(index, type, normalized, value);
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
/*      */   public static void glVertexAttribP2uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/* 1199 */     GL33C.glVertexAttribP2uiv(index, type, normalized, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttribP3uiv(int index, int type, boolean normalized, long value) {
/* 1206 */     GL33C.nglVertexAttribP3uiv(index, type, normalized, value);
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
/*      */   public static void glVertexAttribP3uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/* 1220 */     GL33C.glVertexAttribP3uiv(index, type, normalized, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttribP4uiv(int index, int type, boolean normalized, long value) {
/* 1227 */     GL33C.nglVertexAttribP4uiv(index, type, normalized, value);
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
/*      */   public static void glVertexAttribP4uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/* 1241 */     GL33C.glVertexAttribP4uiv(index, type, normalized, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenSamplers(@NativeType("GLuint *") int[] samplers) {
/* 1250 */     GL33C.glGenSamplers(samplers);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteSamplers(@NativeType("GLuint const *") int[] samplers) {
/* 1259 */     GL33C.glDeleteSamplers(samplers);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 1268 */     GL33C.glSamplerParameteriv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/* 1277 */     GL33C.glSamplerParameterfv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 1286 */     GL33C.glSamplerParameterIiv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint const *") int[] params) {
/* 1295 */     GL33C.glSamplerParameterIuiv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1304 */     GL33C.glGetSamplerParameteriv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 1313 */     GL33C.glGetSamplerParameterfv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterIiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1322 */     GL33C.glGetSamplerParameterIiv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetSamplerParameterIuiv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/* 1331 */     GL33C.glGetSamplerParameterIuiv(sampler, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjecti64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") long[] params) {
/* 1340 */     GL33C.glGetQueryObjecti64v(id, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjectui64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") long[] params) {
/* 1349 */     GL33C.glGetQueryObjectui64v(id, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexP2uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] value) {
/* 1358 */     long __functionAddress = (GL.getICD()).glVertexP2uiv;
/* 1359 */     if (Checks.CHECKS) {
/* 1360 */       Checks.check(__functionAddress);
/* 1361 */       Checks.check(value, 1);
/*      */     } 
/* 1363 */     JNI.callPV(type, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] value) {
/* 1372 */     long __functionAddress = (GL.getICD()).glVertexP3uiv;
/* 1373 */     if (Checks.CHECKS) {
/* 1374 */       Checks.check(__functionAddress);
/* 1375 */       Checks.check(value, 1);
/*      */     } 
/* 1377 */     JNI.callPV(type, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] value) {
/* 1386 */     long __functionAddress = (GL.getICD()).glVertexP4uiv;
/* 1387 */     if (Checks.CHECKS) {
/* 1388 */       Checks.check(__functionAddress);
/* 1389 */       Checks.check(value, 1);
/*      */     } 
/* 1391 */     JNI.callPV(type, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTexCoordP1uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1400 */     long __functionAddress = (GL.getICD()).glTexCoordP1uiv;
/* 1401 */     if (Checks.CHECKS) {
/* 1402 */       Checks.check(__functionAddress);
/* 1403 */       Checks.check(coords, 1);
/*      */     } 
/* 1405 */     JNI.callPV(type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTexCoordP2uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1414 */     long __functionAddress = (GL.getICD()).glTexCoordP2uiv;
/* 1415 */     if (Checks.CHECKS) {
/* 1416 */       Checks.check(__functionAddress);
/* 1417 */       Checks.check(coords, 1);
/*      */     } 
/* 1419 */     JNI.callPV(type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTexCoordP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1428 */     long __functionAddress = (GL.getICD()).glTexCoordP3uiv;
/* 1429 */     if (Checks.CHECKS) {
/* 1430 */       Checks.check(__functionAddress);
/* 1431 */       Checks.check(coords, 1);
/*      */     } 
/* 1433 */     JNI.callPV(type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTexCoordP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1442 */     long __functionAddress = (GL.getICD()).glTexCoordP4uiv;
/* 1443 */     if (Checks.CHECKS) {
/* 1444 */       Checks.check(__functionAddress);
/* 1445 */       Checks.check(coords, 1);
/*      */     } 
/* 1447 */     JNI.callPV(type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoordP1uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1456 */     long __functionAddress = (GL.getICD()).glMultiTexCoordP1uiv;
/* 1457 */     if (Checks.CHECKS) {
/* 1458 */       Checks.check(__functionAddress);
/* 1459 */       Checks.check(coords, 1);
/*      */     } 
/* 1461 */     JNI.callPV(texture, type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoordP2uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1470 */     long __functionAddress = (GL.getICD()).glMultiTexCoordP2uiv;
/* 1471 */     if (Checks.CHECKS) {
/* 1472 */       Checks.check(__functionAddress);
/* 1473 */       Checks.check(coords, 1);
/*      */     } 
/* 1475 */     JNI.callPV(texture, type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoordP3uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1484 */     long __functionAddress = (GL.getICD()).glMultiTexCoordP3uiv;
/* 1485 */     if (Checks.CHECKS) {
/* 1486 */       Checks.check(__functionAddress);
/* 1487 */       Checks.check(coords, 1);
/*      */     } 
/* 1489 */     JNI.callPV(texture, type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoordP4uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1498 */     long __functionAddress = (GL.getICD()).glMultiTexCoordP4uiv;
/* 1499 */     if (Checks.CHECKS) {
/* 1500 */       Checks.check(__functionAddress);
/* 1501 */       Checks.check(coords, 1);
/*      */     } 
/* 1503 */     JNI.callPV(texture, type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNormalP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 1512 */     long __functionAddress = (GL.getICD()).glNormalP3uiv;
/* 1513 */     if (Checks.CHECKS) {
/* 1514 */       Checks.check(__functionAddress);
/* 1515 */       Checks.check(coords, 1);
/*      */     } 
/* 1517 */     JNI.callPV(type, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glColorP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] color) {
/* 1526 */     long __functionAddress = (GL.getICD()).glColorP3uiv;
/* 1527 */     if (Checks.CHECKS) {
/* 1528 */       Checks.check(__functionAddress);
/* 1529 */       Checks.check(color, 1);
/*      */     } 
/* 1531 */     JNI.callPV(type, color, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glColorP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] color) {
/* 1540 */     long __functionAddress = (GL.getICD()).glColorP4uiv;
/* 1541 */     if (Checks.CHECKS) {
/* 1542 */       Checks.check(__functionAddress);
/* 1543 */       Checks.check(color, 1);
/*      */     } 
/* 1545 */     JNI.callPV(type, color, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSecondaryColorP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] color) {
/* 1554 */     long __functionAddress = (GL.getICD()).glSecondaryColorP3uiv;
/* 1555 */     if (Checks.CHECKS) {
/* 1556 */       Checks.check(__functionAddress);
/* 1557 */       Checks.check(color, 1);
/*      */     } 
/* 1559 */     JNI.callPV(type, color, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP1uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 1568 */     GL33C.glVertexAttribP1uiv(index, type, normalized, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP2uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 1577 */     GL33C.glVertexAttribP2uiv(index, type, normalized, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP3uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 1586 */     GL33C.glVertexAttribP3uiv(index, type, normalized, value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttribP4uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 1595 */     GL33C.glVertexAttribP4uiv(index, type, normalized, value);
/*      */   }
/*      */   
/*      */   public static native void glVertexP2ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glVertexP3ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glVertexP4ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglVertexP2uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexP3uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexP4uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glTexCoordP1ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glTexCoordP2ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glTexCoordP3ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glTexCoordP4ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglTexCoordP1uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglTexCoordP2uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglTexCoordP3uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglTexCoordP4uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glMultiTexCoordP1ui(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glMultiTexCoordP2ui(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glMultiTexCoordP3ui(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glMultiTexCoordP4ui(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void nglMultiTexCoordP1uiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoordP2uiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoordP3uiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoordP4uiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glNormalP3ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglNormalP3uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glColorP3ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glColorP4ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglColorP3uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglColorP4uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glSecondaryColorP3ui(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglSecondaryColorP3uiv(int paramInt, long paramLong);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL33.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */