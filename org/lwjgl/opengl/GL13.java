/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import javax.annotation.Nullable;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class GL13
/*      */   extends GL12
/*      */ {
/*      */   public static final int GL_COMPRESSED_ALPHA = 34025;
/*      */   public static final int GL_COMPRESSED_LUMINANCE = 34026;
/*      */   public static final int GL_COMPRESSED_LUMINANCE_ALPHA = 34027;
/*      */   public static final int GL_COMPRESSED_INTENSITY = 34028;
/*      */   public static final int GL_COMPRESSED_RGB = 34029;
/*      */   public static final int GL_COMPRESSED_RGBA = 34030;
/*      */   public static final int GL_TEXTURE_COMPRESSION_HINT = 34031;
/*      */   public static final int GL_TEXTURE_COMPRESSED_IMAGE_SIZE = 34464;
/*      */   public static final int GL_TEXTURE_COMPRESSED = 34465;
/*      */   public static final int GL_NUM_COMPRESSED_TEXTURE_FORMATS = 34466;
/*      */   public static final int GL_COMPRESSED_TEXTURE_FORMATS = 34467;
/*      */   public static final int GL_NORMAL_MAP = 34065;
/*      */   public static final int GL_REFLECTION_MAP = 34066;
/*      */   public static final int GL_TEXTURE_CUBE_MAP = 34067;
/*      */   public static final int GL_TEXTURE_BINDING_CUBE_MAP = 34068;
/*      */   public static final int GL_TEXTURE_CUBE_MAP_POSITIVE_X = 34069;
/*      */   public static final int GL_TEXTURE_CUBE_MAP_NEGATIVE_X = 34070;
/*      */   public static final int GL_TEXTURE_CUBE_MAP_POSITIVE_Y = 34071;
/*      */   public static final int GL_TEXTURE_CUBE_MAP_NEGATIVE_Y = 34072;
/*      */   public static final int GL_TEXTURE_CUBE_MAP_POSITIVE_Z = 34073;
/*      */   public static final int GL_TEXTURE_CUBE_MAP_NEGATIVE_Z = 34074;
/*      */   public static final int GL_PROXY_TEXTURE_CUBE_MAP = 34075;
/*      */   public static final int GL_MAX_CUBE_MAP_TEXTURE_SIZE = 34076;
/*      */   public static final int GL_MULTISAMPLE = 32925;
/*      */   public static final int GL_SAMPLE_ALPHA_TO_COVERAGE = 32926;
/*      */   public static final int GL_SAMPLE_ALPHA_TO_ONE = 32927;
/*      */   public static final int GL_SAMPLE_COVERAGE = 32928;
/*      */   public static final int GL_MULTISAMPLE_BIT = 536870912;
/*      */   public static final int GL_SAMPLE_BUFFERS = 32936;
/*      */   public static final int GL_SAMPLES = 32937;
/*      */   public static final int GL_SAMPLE_COVERAGE_VALUE = 32938;
/*      */   public static final int GL_SAMPLE_COVERAGE_INVERT = 32939;
/*      */   public static final int GL_TEXTURE0 = 33984;
/*      */   public static final int GL_TEXTURE1 = 33985;
/*      */   public static final int GL_TEXTURE2 = 33986;
/*      */   public static final int GL_TEXTURE3 = 33987;
/*      */   public static final int GL_TEXTURE4 = 33988;
/*      */   public static final int GL_TEXTURE5 = 33989;
/*      */   public static final int GL_TEXTURE6 = 33990;
/*      */   public static final int GL_TEXTURE7 = 33991;
/*      */   public static final int GL_TEXTURE8 = 33992;
/*      */   public static final int GL_TEXTURE9 = 33993;
/*      */   public static final int GL_TEXTURE10 = 33994;
/*      */   public static final int GL_TEXTURE11 = 33995;
/*      */   public static final int GL_TEXTURE12 = 33996;
/*      */   public static final int GL_TEXTURE13 = 33997;
/*      */   public static final int GL_TEXTURE14 = 33998;
/*      */   public static final int GL_TEXTURE15 = 33999;
/*      */   public static final int GL_TEXTURE16 = 34000;
/*      */   public static final int GL_TEXTURE17 = 34001;
/*      */   public static final int GL_TEXTURE18 = 34002;
/*      */   public static final int GL_TEXTURE19 = 34003;
/*      */   public static final int GL_TEXTURE20 = 34004;
/*      */   public static final int GL_TEXTURE21 = 34005;
/*      */   public static final int GL_TEXTURE22 = 34006;
/*      */   public static final int GL_TEXTURE23 = 34007;
/*      */   public static final int GL_TEXTURE24 = 34008;
/*      */   public static final int GL_TEXTURE25 = 34009;
/*      */   public static final int GL_TEXTURE26 = 34010;
/*      */   public static final int GL_TEXTURE27 = 34011;
/*      */   public static final int GL_TEXTURE28 = 34012;
/*      */   public static final int GL_TEXTURE29 = 34013;
/*      */   public static final int GL_TEXTURE30 = 34014;
/*      */   public static final int GL_TEXTURE31 = 34015;
/*      */   public static final int GL_ACTIVE_TEXTURE = 34016;
/*      */   public static final int GL_CLIENT_ACTIVE_TEXTURE = 34017;
/*      */   public static final int GL_MAX_TEXTURE_UNITS = 34018;
/*      */   public static final int GL_COMBINE = 34160;
/*      */   public static final int GL_COMBINE_RGB = 34161;
/*      */   public static final int GL_COMBINE_ALPHA = 34162;
/*      */   public static final int GL_SOURCE0_RGB = 34176;
/*      */   public static final int GL_SOURCE1_RGB = 34177;
/*      */   public static final int GL_SOURCE2_RGB = 34178;
/*      */   public static final int GL_SOURCE0_ALPHA = 34184;
/*      */   public static final int GL_SOURCE1_ALPHA = 34185;
/*      */   public static final int GL_SOURCE2_ALPHA = 34186;
/*      */   public static final int GL_OPERAND0_RGB = 34192;
/*      */   public static final int GL_OPERAND1_RGB = 34193;
/*      */   public static final int GL_OPERAND2_RGB = 34194;
/*      */   public static final int GL_OPERAND0_ALPHA = 34200;
/*      */   public static final int GL_OPERAND1_ALPHA = 34201;
/*      */   public static final int GL_OPERAND2_ALPHA = 34202;
/*      */   public static final int GL_RGB_SCALE = 34163;
/*      */   public static final int GL_ADD_SIGNED = 34164;
/*      */   public static final int GL_INTERPOLATE = 34165;
/*      */   public static final int GL_SUBTRACT = 34023;
/*      */   public static final int GL_CONSTANT = 34166;
/*      */   public static final int GL_PRIMARY_COLOR = 34167;
/*      */   public static final int GL_PREVIOUS = 34168;
/*      */   public static final int GL_DOT3_RGB = 34478;
/*      */   public static final int GL_DOT3_RGBA = 34479;
/*      */   public static final int GL_CLAMP_TO_BORDER = 33069;
/*      */   public static final int GL_TRANSPOSE_MODELVIEW_MATRIX = 34019;
/*      */   public static final int GL_TRANSPOSE_PROJECTION_MATRIX = 34020;
/*      */   public static final int GL_TRANSPOSE_TEXTURE_MATRIX = 34021;
/*      */   public static final int GL_TRANSPOSE_COLOR_MATRIX = 34022;
/*      */   
/*      */   static {
/*  211 */     GL.initialize();
/*      */   }
/*      */   protected GL13() {
/*  214 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps, boolean fc) {
/*  218 */     return ((fc || Checks.checkFunctions(new long[] { caps.glClientActiveTexture, caps.glMultiTexCoord1f, caps.glMultiTexCoord1s, caps.glMultiTexCoord1i, caps.glMultiTexCoord1d, caps.glMultiTexCoord1fv, caps.glMultiTexCoord1sv, caps.glMultiTexCoord1iv, caps.glMultiTexCoord1dv, caps.glMultiTexCoord2f, caps.glMultiTexCoord2s, caps.glMultiTexCoord2i, caps.glMultiTexCoord2d, caps.glMultiTexCoord2fv, caps.glMultiTexCoord2sv, caps.glMultiTexCoord2iv, caps.glMultiTexCoord2dv, caps.glMultiTexCoord3f, caps.glMultiTexCoord3s, caps.glMultiTexCoord3i, caps.glMultiTexCoord3d, caps.glMultiTexCoord3fv, caps.glMultiTexCoord3sv, caps.glMultiTexCoord3iv, caps.glMultiTexCoord3dv, caps.glMultiTexCoord4f, caps.glMultiTexCoord4s, caps.glMultiTexCoord4i, caps.glMultiTexCoord4d, caps.glMultiTexCoord4fv, caps.glMultiTexCoord4sv, caps.glMultiTexCoord4iv, caps.glMultiTexCoord4dv, caps.glLoadTransposeMatrixf, caps.glLoadTransposeMatrixd, caps.glMultTransposeMatrixf, caps.glMultTransposeMatrixd
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  226 */         })) && Checks.checkFunctions(new long[] { caps.glCompressedTexImage3D, caps.glCompressedTexImage2D, caps.glCompressedTexImage1D, caps.glCompressedTexSubImage3D, caps.glCompressedTexSubImage2D, caps.glCompressedTexSubImage1D, caps.glGetCompressedTexImage, caps.glSampleCoverage, caps.glActiveTexture }));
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
/*      */   public static void nglCompressedTexImage3D(int target, int level, int internalformat, int width, int height, int depth, int border, int imageSize, long data) {
/*  240 */     GL13C.nglCompressedTexImage3D(target, level, internalformat, width, height, depth, border, imageSize, data);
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
/*      */   public static void glCompressedTexImage3D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/*  259 */     GL13C.glCompressedTexImage3D(target, level, internalformat, width, height, depth, border, imageSize, data);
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
/*      */   public static void glCompressedTexImage3D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/*  277 */     GL13C.glCompressedTexImage3D(target, level, internalformat, width, height, depth, border, data);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglCompressedTexImage2D(int target, int level, int internalformat, int width, int height, int border, int imageSize, long data) {
/*  288 */     GL13C.nglCompressedTexImage2D(target, level, internalformat, width, height, border, imageSize, data);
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
/*      */   public static void glCompressedTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/*  306 */     GL13C.glCompressedTexImage2D(target, level, internalformat, width, height, border, imageSize, data);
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
/*      */   public static void glCompressedTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/*  323 */     GL13C.glCompressedTexImage2D(target, level, internalformat, width, height, border, data);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglCompressedTexImage1D(int target, int level, int internalformat, int width, int border, int imageSize, long data) {
/*  334 */     GL13C.nglCompressedTexImage1D(target, level, internalformat, width, border, imageSize, data);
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
/*      */   public static void glCompressedTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/*  351 */     GL13C.glCompressedTexImage1D(target, level, internalformat, width, border, imageSize, data);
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
/*      */   public static void glCompressedTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/*  367 */     GL13C.glCompressedTexImage1D(target, level, internalformat, width, border, data);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglCompressedTexSubImage3D(int target, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int imageSize, long data) {
/*  378 */     GL13C.nglCompressedTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, imageSize, data);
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
/*      */   public static void glCompressedTexSubImage3D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/*  399 */     GL13C.glCompressedTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, imageSize, data);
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
/*      */   public static void glCompressedTexSubImage3D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/*  419 */     GL13C.glCompressedTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, data);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglCompressedTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int imageSize, long data) {
/*  430 */     GL13C.nglCompressedTexSubImage2D(target, level, xoffset, yoffset, width, height, format, imageSize, data);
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
/*      */   public static void glCompressedTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/*  449 */     GL13C.glCompressedTexSubImage2D(target, level, xoffset, yoffset, width, height, format, imageSize, data);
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
/*      */   public static void glCompressedTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/*  467 */     GL13C.glCompressedTexSubImage2D(target, level, xoffset, yoffset, width, height, format, data);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglCompressedTexSubImage1D(int target, int level, int xoffset, int width, int format, int imageSize, long data) {
/*  478 */     GL13C.nglCompressedTexSubImage1D(target, level, xoffset, width, format, imageSize, data);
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
/*      */   public static void glCompressedTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/*  495 */     GL13C.glCompressedTexSubImage1D(target, level, xoffset, width, format, imageSize, data);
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
/*      */   public static void glCompressedTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/*  511 */     GL13C.glCompressedTexSubImage1D(target, level, xoffset, width, format, data);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetCompressedTexImage(int target, int level, long pixels) {
/*  518 */     GL13C.nglGetCompressedTexImage(target, level, pixels);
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
/*      */   public static void glGetCompressedTexImage(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("void *") ByteBuffer pixels) {
/*  531 */     GL13C.glGetCompressedTexImage(target, level, pixels);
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
/*      */   public static void glGetCompressedTexImage(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("void *") long pixels) {
/*  544 */     GL13C.glGetCompressedTexImage(target, level, pixels);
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
/*      */   public static void glSampleCoverage(@NativeType("GLfloat") float value, @NativeType("GLboolean") boolean invert) {
/*  571 */     GL13C.glSampleCoverage(value, invert);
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
/*      */   public static void glActiveTexture(@NativeType("GLenum") int texture) {
/*  585 */     GL13C.glActiveTexture(texture);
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
/*      */   public static void glMultiTexCoord1fv(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") FloatBuffer v) {
/*  662 */     if (Checks.CHECKS) {
/*  663 */       Checks.check(v, 1);
/*      */     }
/*  665 */     nglMultiTexCoord1fv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord1sv(@NativeType("GLenum") int texture, @NativeType("GLshort const *") ShortBuffer v) {
/*  682 */     if (Checks.CHECKS) {
/*  683 */       Checks.check(v, 1);
/*      */     }
/*  685 */     nglMultiTexCoord1sv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord1iv(@NativeType("GLenum") int texture, @NativeType("GLint const *") IntBuffer v) {
/*  702 */     if (Checks.CHECKS) {
/*  703 */       Checks.check(v, 1);
/*      */     }
/*  705 */     nglMultiTexCoord1iv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord1dv(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  722 */     if (Checks.CHECKS) {
/*  723 */       Checks.check(v, 1);
/*      */     }
/*  725 */     nglMultiTexCoord1dv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord2fv(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") FloatBuffer v) {
/*  794 */     if (Checks.CHECKS) {
/*  795 */       Checks.check(v, 2);
/*      */     }
/*  797 */     nglMultiTexCoord2fv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord2sv(@NativeType("GLenum") int texture, @NativeType("GLshort const *") ShortBuffer v) {
/*  814 */     if (Checks.CHECKS) {
/*  815 */       Checks.check(v, 2);
/*      */     }
/*  817 */     nglMultiTexCoord2sv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord2iv(@NativeType("GLenum") int texture, @NativeType("GLint const *") IntBuffer v) {
/*  834 */     if (Checks.CHECKS) {
/*  835 */       Checks.check(v, 2);
/*      */     }
/*  837 */     nglMultiTexCoord2iv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord2dv(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  854 */     if (Checks.CHECKS) {
/*  855 */       Checks.check(v, 2);
/*      */     }
/*  857 */     nglMultiTexCoord2dv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord3fv(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") FloatBuffer v) {
/*  930 */     if (Checks.CHECKS) {
/*  931 */       Checks.check(v, 3);
/*      */     }
/*  933 */     nglMultiTexCoord3fv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord3sv(@NativeType("GLenum") int texture, @NativeType("GLshort const *") ShortBuffer v) {
/*  950 */     if (Checks.CHECKS) {
/*  951 */       Checks.check(v, 3);
/*      */     }
/*  953 */     nglMultiTexCoord3sv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord3iv(@NativeType("GLenum") int texture, @NativeType("GLint const *") IntBuffer v) {
/*  970 */     if (Checks.CHECKS) {
/*  971 */       Checks.check(v, 3);
/*      */     }
/*  973 */     nglMultiTexCoord3iv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord3dv(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  990 */     if (Checks.CHECKS) {
/*  991 */       Checks.check(v, 3);
/*      */     }
/*  993 */     nglMultiTexCoord3dv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord4fv(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") FloatBuffer v) {
/* 1070 */     if (Checks.CHECKS) {
/* 1071 */       Checks.check(v, 4);
/*      */     }
/* 1073 */     nglMultiTexCoord4fv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord4sv(@NativeType("GLenum") int texture, @NativeType("GLshort const *") ShortBuffer v) {
/* 1090 */     if (Checks.CHECKS) {
/* 1091 */       Checks.check(v, 4);
/*      */     }
/* 1093 */     nglMultiTexCoord4sv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord4iv(@NativeType("GLenum") int texture, @NativeType("GLint const *") IntBuffer v) {
/* 1110 */     if (Checks.CHECKS) {
/* 1111 */       Checks.check(v, 4);
/*      */     }
/* 1113 */     nglMultiTexCoord4iv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glMultiTexCoord4dv(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 1130 */     if (Checks.CHECKS) {
/* 1131 */       Checks.check(v, 4);
/*      */     }
/* 1133 */     nglMultiTexCoord4dv(texture, MemoryUtil.memAddress(v));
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
/*      */   public static void glLoadTransposeMatrixf(@NativeType("GLfloat const *") FloatBuffer m) {
/* 1158 */     if (Checks.CHECKS) {
/* 1159 */       Checks.check(m, 16);
/*      */     }
/* 1161 */     nglLoadTransposeMatrixf(MemoryUtil.memAddress(m));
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
/*      */   public static void glLoadTransposeMatrixd(@NativeType("GLdouble const *") DoubleBuffer m) {
/* 1177 */     if (Checks.CHECKS) {
/* 1178 */       Checks.check(m, 16);
/*      */     }
/* 1180 */     nglLoadTransposeMatrixd(MemoryUtil.memAddress(m));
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
/*      */   public static void glMultTransposeMatrixf(@NativeType("GLfloat const *") FloatBuffer m) {
/* 1196 */     if (Checks.CHECKS) {
/* 1197 */       Checks.check(m, 16);
/*      */     }
/* 1199 */     nglMultTransposeMatrixf(MemoryUtil.memAddress(m));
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
/*      */   public static void glMultTransposeMatrixd(@NativeType("GLdouble const *") DoubleBuffer m) {
/* 1215 */     if (Checks.CHECKS) {
/* 1216 */       Checks.check(m, 16);
/*      */     }
/* 1218 */     nglMultTransposeMatrixd(MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord1fv(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") float[] v) {
/* 1227 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1fv;
/* 1228 */     if (Checks.CHECKS) {
/* 1229 */       Checks.check(__functionAddress);
/* 1230 */       Checks.check(v, 1);
/*      */     } 
/* 1232 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord1sv(@NativeType("GLenum") int texture, @NativeType("GLshort const *") short[] v) {
/* 1241 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1sv;
/* 1242 */     if (Checks.CHECKS) {
/* 1243 */       Checks.check(__functionAddress);
/* 1244 */       Checks.check(v, 1);
/*      */     } 
/* 1246 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord1iv(@NativeType("GLenum") int texture, @NativeType("GLint const *") int[] v) {
/* 1255 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1iv;
/* 1256 */     if (Checks.CHECKS) {
/* 1257 */       Checks.check(__functionAddress);
/* 1258 */       Checks.check(v, 1);
/*      */     } 
/* 1260 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord1dv(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") double[] v) {
/* 1269 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1dv;
/* 1270 */     if (Checks.CHECKS) {
/* 1271 */       Checks.check(__functionAddress);
/* 1272 */       Checks.check(v, 1);
/*      */     } 
/* 1274 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord2fv(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") float[] v) {
/* 1283 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2fv;
/* 1284 */     if (Checks.CHECKS) {
/* 1285 */       Checks.check(__functionAddress);
/* 1286 */       Checks.check(v, 2);
/*      */     } 
/* 1288 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord2sv(@NativeType("GLenum") int texture, @NativeType("GLshort const *") short[] v) {
/* 1297 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2sv;
/* 1298 */     if (Checks.CHECKS) {
/* 1299 */       Checks.check(__functionAddress);
/* 1300 */       Checks.check(v, 2);
/*      */     } 
/* 1302 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord2iv(@NativeType("GLenum") int texture, @NativeType("GLint const *") int[] v) {
/* 1311 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2iv;
/* 1312 */     if (Checks.CHECKS) {
/* 1313 */       Checks.check(__functionAddress);
/* 1314 */       Checks.check(v, 2);
/*      */     } 
/* 1316 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord2dv(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") double[] v) {
/* 1325 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2dv;
/* 1326 */     if (Checks.CHECKS) {
/* 1327 */       Checks.check(__functionAddress);
/* 1328 */       Checks.check(v, 2);
/*      */     } 
/* 1330 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord3fv(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") float[] v) {
/* 1339 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3fv;
/* 1340 */     if (Checks.CHECKS) {
/* 1341 */       Checks.check(__functionAddress);
/* 1342 */       Checks.check(v, 3);
/*      */     } 
/* 1344 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord3sv(@NativeType("GLenum") int texture, @NativeType("GLshort const *") short[] v) {
/* 1353 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3sv;
/* 1354 */     if (Checks.CHECKS) {
/* 1355 */       Checks.check(__functionAddress);
/* 1356 */       Checks.check(v, 3);
/*      */     } 
/* 1358 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord3iv(@NativeType("GLenum") int texture, @NativeType("GLint const *") int[] v) {
/* 1367 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3iv;
/* 1368 */     if (Checks.CHECKS) {
/* 1369 */       Checks.check(__functionAddress);
/* 1370 */       Checks.check(v, 3);
/*      */     } 
/* 1372 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord3dv(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") double[] v) {
/* 1381 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3dv;
/* 1382 */     if (Checks.CHECKS) {
/* 1383 */       Checks.check(__functionAddress);
/* 1384 */       Checks.check(v, 3);
/*      */     } 
/* 1386 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord4fv(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") float[] v) {
/* 1395 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4fv;
/* 1396 */     if (Checks.CHECKS) {
/* 1397 */       Checks.check(__functionAddress);
/* 1398 */       Checks.check(v, 4);
/*      */     } 
/* 1400 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord4sv(@NativeType("GLenum") int texture, @NativeType("GLshort const *") short[] v) {
/* 1409 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4sv;
/* 1410 */     if (Checks.CHECKS) {
/* 1411 */       Checks.check(__functionAddress);
/* 1412 */       Checks.check(v, 4);
/*      */     } 
/* 1414 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord4iv(@NativeType("GLenum") int texture, @NativeType("GLint const *") int[] v) {
/* 1423 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4iv;
/* 1424 */     if (Checks.CHECKS) {
/* 1425 */       Checks.check(__functionAddress);
/* 1426 */       Checks.check(v, 4);
/*      */     } 
/* 1428 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoord4dv(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") double[] v) {
/* 1437 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4dv;
/* 1438 */     if (Checks.CHECKS) {
/* 1439 */       Checks.check(__functionAddress);
/* 1440 */       Checks.check(v, 4);
/*      */     } 
/* 1442 */     JNI.callPV(texture, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glLoadTransposeMatrixf(@NativeType("GLfloat const *") float[] m) {
/* 1451 */     long __functionAddress = (GL.getICD()).glLoadTransposeMatrixf;
/* 1452 */     if (Checks.CHECKS) {
/* 1453 */       Checks.check(__functionAddress);
/* 1454 */       Checks.check(m, 16);
/*      */     } 
/* 1456 */     JNI.callPV(m, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glLoadTransposeMatrixd(@NativeType("GLdouble const *") double[] m) {
/* 1465 */     long __functionAddress = (GL.getICD()).glLoadTransposeMatrixd;
/* 1466 */     if (Checks.CHECKS) {
/* 1467 */       Checks.check(__functionAddress);
/* 1468 */       Checks.check(m, 16);
/*      */     } 
/* 1470 */     JNI.callPV(m, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultTransposeMatrixf(@NativeType("GLfloat const *") float[] m) {
/* 1479 */     long __functionAddress = (GL.getICD()).glMultTransposeMatrixf;
/* 1480 */     if (Checks.CHECKS) {
/* 1481 */       Checks.check(__functionAddress);
/* 1482 */       Checks.check(m, 16);
/*      */     } 
/* 1484 */     JNI.callPV(m, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultTransposeMatrixd(@NativeType("GLdouble const *") double[] m) {
/* 1493 */     long __functionAddress = (GL.getICD()).glMultTransposeMatrixd;
/* 1494 */     if (Checks.CHECKS) {
/* 1495 */       Checks.check(__functionAddress);
/* 1496 */       Checks.check(m, 16);
/*      */     } 
/* 1498 */     JNI.callPV(m, __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void glClientActiveTexture(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void glMultiTexCoord1f(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void glMultiTexCoord1s(@NativeType("GLenum") int paramInt, @NativeType("GLshort") short paramShort);
/*      */   
/*      */   public static native void glMultiTexCoord1i(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2);
/*      */   
/*      */   public static native void glMultiTexCoord1d(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble);
/*      */   
/*      */   public static native void nglMultiTexCoord1fv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord1sv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord1iv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord1dv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glMultiTexCoord2f(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   public static native void glMultiTexCoord2s(@NativeType("GLenum") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*      */   
/*      */   public static native void glMultiTexCoord2i(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void glMultiTexCoord2d(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*      */   
/*      */   public static native void nglMultiTexCoord2fv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord2sv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord2iv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord2dv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glMultiTexCoord3f(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glMultiTexCoord3s(@NativeType("GLenum") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*      */   
/*      */   public static native void glMultiTexCoord3i(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void glMultiTexCoord3d(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*      */   
/*      */   public static native void nglMultiTexCoord3fv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord3sv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord3iv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord3dv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glMultiTexCoord4f(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void glMultiTexCoord4s(@NativeType("GLenum") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*      */   
/*      */   public static native void glMultiTexCoord4i(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*      */   
/*      */   public static native void glMultiTexCoord4d(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*      */   
/*      */   public static native void nglMultiTexCoord4fv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord4sv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord4iv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexCoord4dv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglLoadTransposeMatrixf(long paramLong);
/*      */   
/*      */   public static native void nglLoadTransposeMatrixd(long paramLong);
/*      */   
/*      */   public static native void nglMultTransposeMatrixf(long paramLong);
/*      */   
/*      */   public static native void nglMultTransposeMatrixd(long paramLong);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL13.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */