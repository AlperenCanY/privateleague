/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import org.lwjgl.PointerBuffer;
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
/*      */ 
/*      */ public class GL14
/*      */   extends GL13
/*      */ {
/*      */   public static final int GL_GENERATE_MIPMAP = 33169;
/*      */   public static final int GL_GENERATE_MIPMAP_HINT = 33170;
/*      */   public static final int GL_CONSTANT_COLOR = 32769;
/*      */   public static final int GL_ONE_MINUS_CONSTANT_COLOR = 32770;
/*      */   public static final int GL_CONSTANT_ALPHA = 32771;
/*      */   public static final int GL_ONE_MINUS_CONSTANT_ALPHA = 32772;
/*      */   public static final int GL_FUNC_ADD = 32774;
/*      */   public static final int GL_MIN = 32775;
/*      */   public static final int GL_MAX = 32776;
/*      */   public static final int GL_FUNC_SUBTRACT = 32778;
/*      */   public static final int GL_FUNC_REVERSE_SUBTRACT = 32779;
/*      */   public static final int GL_DEPTH_COMPONENT16 = 33189;
/*      */   public static final int GL_DEPTH_COMPONENT24 = 33190;
/*      */   public static final int GL_DEPTH_COMPONENT32 = 33191;
/*      */   public static final int GL_TEXTURE_DEPTH_SIZE = 34890;
/*      */   public static final int GL_DEPTH_TEXTURE_MODE = 34891;
/*      */   public static final int GL_TEXTURE_COMPARE_MODE = 34892;
/*      */   public static final int GL_TEXTURE_COMPARE_FUNC = 34893;
/*      */   public static final int GL_COMPARE_R_TO_TEXTURE = 34894;
/*      */   public static final int GL_FOG_COORDINATE_SOURCE = 33872;
/*      */   public static final int GL_FOG_COORDINATE = 33873;
/*      */   public static final int GL_FRAGMENT_DEPTH = 33874;
/*      */   public static final int GL_CURRENT_FOG_COORDINATE = 33875;
/*      */   public static final int GL_FOG_COORDINATE_ARRAY_TYPE = 33876;
/*      */   public static final int GL_FOG_COORDINATE_ARRAY_STRIDE = 33877;
/*      */   public static final int GL_FOG_COORDINATE_ARRAY_POINTER = 33878;
/*      */   public static final int GL_FOG_COORDINATE_ARRAY = 33879;
/*      */   public static final int GL_POINT_SIZE_MIN = 33062;
/*      */   public static final int GL_POINT_SIZE_MAX = 33063;
/*      */   public static final int GL_POINT_FADE_THRESHOLD_SIZE = 33064;
/*      */   public static final int GL_POINT_DISTANCE_ATTENUATION = 33065;
/*      */   public static final int GL_COLOR_SUM = 33880;
/*      */   public static final int GL_CURRENT_SECONDARY_COLOR = 33881;
/*      */   public static final int GL_SECONDARY_COLOR_ARRAY_SIZE = 33882;
/*      */   public static final int GL_SECONDARY_COLOR_ARRAY_TYPE = 33883;
/*      */   public static final int GL_SECONDARY_COLOR_ARRAY_STRIDE = 33884;
/*      */   public static final int GL_SECONDARY_COLOR_ARRAY_POINTER = 33885;
/*      */   public static final int GL_SECONDARY_COLOR_ARRAY = 33886;
/*      */   public static final int GL_BLEND_DST_RGB = 32968;
/*      */   public static final int GL_BLEND_SRC_RGB = 32969;
/*      */   public static final int GL_BLEND_DST_ALPHA = 32970;
/*      */   public static final int GL_BLEND_SRC_ALPHA = 32971;
/*      */   public static final int GL_INCR_WRAP = 34055;
/*      */   public static final int GL_DECR_WRAP = 34056;
/*      */   public static final int GL_TEXTURE_FILTER_CONTROL = 34048;
/*      */   public static final int GL_TEXTURE_LOD_BIAS = 34049;
/*      */   public static final int GL_MAX_TEXTURE_LOD_BIAS = 34045;
/*      */   public static final int GL_MIRRORED_REPEAT = 33648;
/*      */   
/*      */   static {
/*  164 */     GL.initialize();
/*      */   }
/*      */   protected GL14() {
/*  167 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps, boolean fc) {
/*  171 */     return ((fc || Checks.checkFunctions(new long[] { caps.glFogCoordf, caps.glFogCoordd, caps.glFogCoordfv, caps.glFogCoorddv, caps.glFogCoordPointer, caps.glSecondaryColor3b, caps.glSecondaryColor3s, caps.glSecondaryColor3i, caps.glSecondaryColor3f, caps.glSecondaryColor3d, caps.glSecondaryColor3ub, caps.glSecondaryColor3us, caps.glSecondaryColor3ui, caps.glSecondaryColor3bv, caps.glSecondaryColor3sv, caps.glSecondaryColor3iv, caps.glSecondaryColor3fv, caps.glSecondaryColor3dv, caps.glSecondaryColor3ubv, caps.glSecondaryColor3usv, caps.glSecondaryColor3uiv, caps.glSecondaryColorPointer, caps.glWindowPos2i, caps.glWindowPos2s, caps.glWindowPos2f, caps.glWindowPos2d, caps.glWindowPos2iv, caps.glWindowPos2sv, caps.glWindowPos2fv, caps.glWindowPos2dv, caps.glWindowPos3i, caps.glWindowPos3s, caps.glWindowPos3f, caps.glWindowPos3d, caps.glWindowPos3iv, caps.glWindowPos3sv, caps.glWindowPos3fv, caps.glWindowPos3dv
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  179 */         })) && Checks.checkFunctions(new long[] { caps.glBlendColor, caps.glBlendEquation, caps.glMultiDrawArrays, caps.glMultiDrawElements, caps.glPointParameterf, caps.glPointParameteri, caps.glPointParameterfv, caps.glPointParameteriv, caps.glBlendFuncSeparate }));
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
/*      */   public static void glBlendColor(@NativeType("GLfloat") float red, @NativeType("GLfloat") float green, @NativeType("GLfloat") float blue, @NativeType("GLfloat") float alpha) {
/*  198 */     GL14C.glBlendColor(red, green, blue, alpha);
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
/*      */   public static void glBlendEquation(@NativeType("GLenum") int mode) {
/*  211 */     GL14C.glBlendEquation(mode);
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
/*      */   public static void glFogCoordfv(@NativeType("GLfloat const *") FloatBuffer coord) {
/*  249 */     if (Checks.CHECKS) {
/*  250 */       Checks.check(coord, 1);
/*      */     }
/*  252 */     nglFogCoordfv(MemoryUtil.memAddress(coord));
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
/*      */   public static void glFogCoorddv(@NativeType("GLdouble const *") DoubleBuffer coord) {
/*  268 */     if (Checks.CHECKS) {
/*  269 */       Checks.check(coord, 1);
/*      */     }
/*  271 */     nglFogCoorddv(MemoryUtil.memAddress(coord));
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
/*      */   public static void glFogCoordPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  289 */     nglFogCoordPointer(type, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glFogCoordPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  302 */     nglFogCoordPointer(type, stride, pointer);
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
/*      */   public static void glFogCoordPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  315 */     nglFogCoordPointer(type, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glFogCoordPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  328 */     nglFogCoordPointer(type, stride, MemoryUtil.memAddress(pointer));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglMultiDrawArrays(int mode, long first, long count, int drawcount) {
/*  339 */     GL14C.nglMultiDrawArrays(mode, first, count, drawcount);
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
/*      */   public static void glMultiDrawArrays(@NativeType("GLenum") int mode, @NativeType("GLint const *") IntBuffer first, @NativeType("GLsizei const *") IntBuffer count) {
/*  352 */     GL14C.glMultiDrawArrays(mode, first, count);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglMultiDrawElements(int mode, long count, int type, long indices, int drawcount) {
/*  363 */     GL14C.nglMultiDrawElements(mode, count, type, indices, drawcount);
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
/*      */   public static void glMultiDrawElements(@NativeType("GLenum") int mode, @NativeType("GLsizei *") IntBuffer count, @NativeType("GLenum") int type, @NativeType("void const **") PointerBuffer indices) {
/*  379 */     GL14C.glMultiDrawElements(mode, count, type, indices);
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
/*      */   public static void glPointParameterf(@NativeType("GLenum") int pname, @NativeType("GLfloat") float param) {
/*  393 */     GL14C.glPointParameterf(pname, param);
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
/*      */   public static void glPointParameteri(@NativeType("GLenum") int pname, @NativeType("GLint") int param) {
/*  407 */     GL14C.glPointParameteri(pname, param);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglPointParameterfv(int pname, long params) {
/*  414 */     GL14C.nglPointParameterfv(pname, params);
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
/*      */   public static void glPointParameterfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  426 */     GL14C.glPointParameterfv(pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglPointParameteriv(int pname, long params) {
/*  433 */     GL14C.nglPointParameteriv(pname, params);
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
/*      */   public static void glPointParameteriv(@NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  445 */     GL14C.glPointParameteriv(pname, params);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSecondaryColor3bv(@NativeType("GLbyte const *") ByteBuffer v) {
/*  565 */     if (Checks.CHECKS) {
/*  566 */       Checks.check(v, 3);
/*      */     }
/*  568 */     nglSecondaryColor3bv(MemoryUtil.memAddress(v));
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
/*      */   public static void glSecondaryColor3sv(@NativeType("GLshort const *") ShortBuffer v) {
/*  584 */     if (Checks.CHECKS) {
/*  585 */       Checks.check(v, 3);
/*      */     }
/*  587 */     nglSecondaryColor3sv(MemoryUtil.memAddress(v));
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
/*      */   public static void glSecondaryColor3iv(@NativeType("GLint const *") IntBuffer v) {
/*  603 */     if (Checks.CHECKS) {
/*  604 */       Checks.check(v, 3);
/*      */     }
/*  606 */     nglSecondaryColor3iv(MemoryUtil.memAddress(v));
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
/*      */   public static void glSecondaryColor3fv(@NativeType("GLfloat const *") FloatBuffer v) {
/*  622 */     if (Checks.CHECKS) {
/*  623 */       Checks.check(v, 3);
/*      */     }
/*  625 */     nglSecondaryColor3fv(MemoryUtil.memAddress(v));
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
/*      */   public static void glSecondaryColor3dv(@NativeType("GLdouble const *") DoubleBuffer v) {
/*  641 */     if (Checks.CHECKS) {
/*  642 */       Checks.check(v, 3);
/*      */     }
/*  644 */     nglSecondaryColor3dv(MemoryUtil.memAddress(v));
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
/*      */   public static void glSecondaryColor3ubv(@NativeType("GLubyte const *") ByteBuffer v) {
/*  660 */     if (Checks.CHECKS) {
/*  661 */       Checks.check(v, 3);
/*      */     }
/*  663 */     nglSecondaryColor3ubv(MemoryUtil.memAddress(v));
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
/*      */   public static void glSecondaryColor3usv(@NativeType("GLushort const *") ShortBuffer v) {
/*  679 */     if (Checks.CHECKS) {
/*  680 */       Checks.check(v, 3);
/*      */     }
/*  682 */     nglSecondaryColor3usv(MemoryUtil.memAddress(v));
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
/*      */   public static void glSecondaryColor3uiv(@NativeType("GLuint const *") IntBuffer v) {
/*  698 */     if (Checks.CHECKS) {
/*  699 */       Checks.check(v, 3);
/*      */     }
/*  701 */     nglSecondaryColor3uiv(MemoryUtil.memAddress(v));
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
/*      */   public static void glSecondaryColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  720 */     nglSecondaryColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glSecondaryColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  734 */     nglSecondaryColorPointer(size, type, stride, pointer);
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
/*      */   public static void glSecondaryColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  748 */     nglSecondaryColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glSecondaryColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  762 */     nglSecondaryColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glSecondaryColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  776 */     nglSecondaryColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glBlendFuncSeparate(@NativeType("GLenum") int sfactorRGB, @NativeType("GLenum") int dfactorRGB, @NativeType("GLenum") int sfactorAlpha, @NativeType("GLenum") int dfactorAlpha) {
/*  792 */     GL14C.glBlendFuncSeparate(sfactorRGB, dfactorRGB, sfactorAlpha, dfactorAlpha);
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
/*      */   public static void glWindowPos2iv(@NativeType("GLint const *") IntBuffer p) {
/*  856 */     if (Checks.CHECKS) {
/*  857 */       Checks.check(p, 2);
/*      */     }
/*  859 */     nglWindowPos2iv(MemoryUtil.memAddress(p));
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
/*      */   public static void glWindowPos2sv(@NativeType("GLshort const *") ShortBuffer p) {
/*  875 */     if (Checks.CHECKS) {
/*  876 */       Checks.check(p, 2);
/*      */     }
/*  878 */     nglWindowPos2sv(MemoryUtil.memAddress(p));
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
/*      */   public static void glWindowPos2fv(@NativeType("GLfloat const *") FloatBuffer p) {
/*  894 */     if (Checks.CHECKS) {
/*  895 */       Checks.check(p, 2);
/*      */     }
/*  897 */     nglWindowPos2fv(MemoryUtil.memAddress(p));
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
/*      */   public static void glWindowPos2dv(@NativeType("GLdouble const *") DoubleBuffer p) {
/*  913 */     if (Checks.CHECKS) {
/*  914 */       Checks.check(p, 2);
/*      */     }
/*  916 */     nglWindowPos2dv(MemoryUtil.memAddress(p));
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
/*      */   public static void glWindowPos3iv(@NativeType("GLint const *") IntBuffer p) {
/*  984 */     if (Checks.CHECKS) {
/*  985 */       Checks.check(p, 3);
/*      */     }
/*  987 */     nglWindowPos3iv(MemoryUtil.memAddress(p));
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
/*      */   public static void glWindowPos3sv(@NativeType("GLshort const *") ShortBuffer p) {
/* 1003 */     if (Checks.CHECKS) {
/* 1004 */       Checks.check(p, 3);
/*      */     }
/* 1006 */     nglWindowPos3sv(MemoryUtil.memAddress(p));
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
/*      */   public static void glWindowPos3fv(@NativeType("GLfloat const *") FloatBuffer p) {
/* 1022 */     if (Checks.CHECKS) {
/* 1023 */       Checks.check(p, 3);
/*      */     }
/* 1025 */     nglWindowPos3fv(MemoryUtil.memAddress(p));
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
/*      */   public static void glWindowPos3dv(@NativeType("GLdouble const *") DoubleBuffer p) {
/* 1041 */     if (Checks.CHECKS) {
/* 1042 */       Checks.check(p, 3);
/*      */     }
/* 1044 */     nglWindowPos3dv(MemoryUtil.memAddress(p));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glFogCoordfv(@NativeType("GLfloat const *") float[] coord) {
/* 1053 */     long __functionAddress = (GL.getICD()).glFogCoordfv;
/* 1054 */     if (Checks.CHECKS) {
/* 1055 */       Checks.check(__functionAddress);
/* 1056 */       Checks.check(coord, 1);
/*      */     } 
/* 1058 */     JNI.callPV(coord, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glFogCoorddv(@NativeType("GLdouble const *") double[] coord) {
/* 1067 */     long __functionAddress = (GL.getICD()).glFogCoorddv;
/* 1068 */     if (Checks.CHECKS) {
/* 1069 */       Checks.check(__functionAddress);
/* 1070 */       Checks.check(coord, 1);
/*      */     } 
/* 1072 */     JNI.callPV(coord, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiDrawArrays(@NativeType("GLenum") int mode, @NativeType("GLint const *") int[] first, @NativeType("GLsizei const *") int[] count) {
/* 1081 */     GL14C.glMultiDrawArrays(mode, first, count);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiDrawElements(@NativeType("GLenum") int mode, @NativeType("GLsizei *") int[] count, @NativeType("GLenum") int type, @NativeType("void const **") PointerBuffer indices) {
/* 1090 */     GL14C.glMultiDrawElements(mode, count, type, indices);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPointParameterfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/* 1099 */     GL14C.glPointParameterfv(pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPointParameteriv(@NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 1108 */     GL14C.glPointParameteriv(pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSecondaryColor3sv(@NativeType("GLshort const *") short[] v) {
/* 1117 */     long __functionAddress = (GL.getICD()).glSecondaryColor3sv;
/* 1118 */     if (Checks.CHECKS) {
/* 1119 */       Checks.check(__functionAddress);
/* 1120 */       Checks.check(v, 3);
/*      */     } 
/* 1122 */     JNI.callPV(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSecondaryColor3iv(@NativeType("GLint const *") int[] v) {
/* 1131 */     long __functionAddress = (GL.getICD()).glSecondaryColor3iv;
/* 1132 */     if (Checks.CHECKS) {
/* 1133 */       Checks.check(__functionAddress);
/* 1134 */       Checks.check(v, 3);
/*      */     } 
/* 1136 */     JNI.callPV(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSecondaryColor3fv(@NativeType("GLfloat const *") float[] v) {
/* 1145 */     long __functionAddress = (GL.getICD()).glSecondaryColor3fv;
/* 1146 */     if (Checks.CHECKS) {
/* 1147 */       Checks.check(__functionAddress);
/* 1148 */       Checks.check(v, 3);
/*      */     } 
/* 1150 */     JNI.callPV(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSecondaryColor3dv(@NativeType("GLdouble const *") double[] v) {
/* 1159 */     long __functionAddress = (GL.getICD()).glSecondaryColor3dv;
/* 1160 */     if (Checks.CHECKS) {
/* 1161 */       Checks.check(__functionAddress);
/* 1162 */       Checks.check(v, 3);
/*      */     } 
/* 1164 */     JNI.callPV(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSecondaryColor3usv(@NativeType("GLushort const *") short[] v) {
/* 1173 */     long __functionAddress = (GL.getICD()).glSecondaryColor3usv;
/* 1174 */     if (Checks.CHECKS) {
/* 1175 */       Checks.check(__functionAddress);
/* 1176 */       Checks.check(v, 3);
/*      */     } 
/* 1178 */     JNI.callPV(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glSecondaryColor3uiv(@NativeType("GLuint const *") int[] v) {
/* 1187 */     long __functionAddress = (GL.getICD()).glSecondaryColor3uiv;
/* 1188 */     if (Checks.CHECKS) {
/* 1189 */       Checks.check(__functionAddress);
/* 1190 */       Checks.check(v, 3);
/*      */     } 
/* 1192 */     JNI.callPV(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWindowPos2iv(@NativeType("GLint const *") int[] p) {
/* 1201 */     long __functionAddress = (GL.getICD()).glWindowPos2iv;
/* 1202 */     if (Checks.CHECKS) {
/* 1203 */       Checks.check(__functionAddress);
/* 1204 */       Checks.check(p, 2);
/*      */     } 
/* 1206 */     JNI.callPV(p, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWindowPos2sv(@NativeType("GLshort const *") short[] p) {
/* 1215 */     long __functionAddress = (GL.getICD()).glWindowPos2sv;
/* 1216 */     if (Checks.CHECKS) {
/* 1217 */       Checks.check(__functionAddress);
/* 1218 */       Checks.check(p, 2);
/*      */     } 
/* 1220 */     JNI.callPV(p, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWindowPos2fv(@NativeType("GLfloat const *") float[] p) {
/* 1229 */     long __functionAddress = (GL.getICD()).glWindowPos2fv;
/* 1230 */     if (Checks.CHECKS) {
/* 1231 */       Checks.check(__functionAddress);
/* 1232 */       Checks.check(p, 2);
/*      */     } 
/* 1234 */     JNI.callPV(p, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWindowPos2dv(@NativeType("GLdouble const *") double[] p) {
/* 1243 */     long __functionAddress = (GL.getICD()).glWindowPos2dv;
/* 1244 */     if (Checks.CHECKS) {
/* 1245 */       Checks.check(__functionAddress);
/* 1246 */       Checks.check(p, 2);
/*      */     } 
/* 1248 */     JNI.callPV(p, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWindowPos3iv(@NativeType("GLint const *") int[] p) {
/* 1257 */     long __functionAddress = (GL.getICD()).glWindowPos3iv;
/* 1258 */     if (Checks.CHECKS) {
/* 1259 */       Checks.check(__functionAddress);
/* 1260 */       Checks.check(p, 3);
/*      */     } 
/* 1262 */     JNI.callPV(p, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWindowPos3sv(@NativeType("GLshort const *") short[] p) {
/* 1271 */     long __functionAddress = (GL.getICD()).glWindowPos3sv;
/* 1272 */     if (Checks.CHECKS) {
/* 1273 */       Checks.check(__functionAddress);
/* 1274 */       Checks.check(p, 3);
/*      */     } 
/* 1276 */     JNI.callPV(p, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWindowPos3fv(@NativeType("GLfloat const *") float[] p) {
/* 1285 */     long __functionAddress = (GL.getICD()).glWindowPos3fv;
/* 1286 */     if (Checks.CHECKS) {
/* 1287 */       Checks.check(__functionAddress);
/* 1288 */       Checks.check(p, 3);
/*      */     } 
/* 1290 */     JNI.callPV(p, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWindowPos3dv(@NativeType("GLdouble const *") double[] p) {
/* 1299 */     long __functionAddress = (GL.getICD()).glWindowPos3dv;
/* 1300 */     if (Checks.CHECKS) {
/* 1301 */       Checks.check(__functionAddress);
/* 1302 */       Checks.check(p, 3);
/*      */     } 
/* 1304 */     JNI.callPV(p, __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void glFogCoordf(@NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void glFogCoordd(@NativeType("GLdouble") double paramDouble);
/*      */   
/*      */   public static native void nglFogCoordfv(long paramLong);
/*      */   
/*      */   public static native void nglFogCoorddv(long paramLong);
/*      */   
/*      */   public static native void nglFogCoordPointer(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glSecondaryColor3b(@NativeType("GLbyte") byte paramByte1, @NativeType("GLbyte") byte paramByte2, @NativeType("GLbyte") byte paramByte3);
/*      */   
/*      */   public static native void glSecondaryColor3s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*      */   
/*      */   public static native void glSecondaryColor3i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void glSecondaryColor3f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glSecondaryColor3d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*      */   
/*      */   public static native void glSecondaryColor3ub(@NativeType("GLubyte") byte paramByte1, @NativeType("GLubyte") byte paramByte2, @NativeType("GLubyte") byte paramByte3);
/*      */   
/*      */   public static native void glSecondaryColor3us(@NativeType("GLushort") short paramShort1, @NativeType("GLushort") short paramShort2, @NativeType("GLushort") short paramShort3);
/*      */   
/*      */   public static native void glSecondaryColor3ui(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void nglSecondaryColor3bv(long paramLong);
/*      */   
/*      */   public static native void nglSecondaryColor3sv(long paramLong);
/*      */   
/*      */   public static native void nglSecondaryColor3iv(long paramLong);
/*      */   
/*      */   public static native void nglSecondaryColor3fv(long paramLong);
/*      */   
/*      */   public static native void nglSecondaryColor3dv(long paramLong);
/*      */   
/*      */   public static native void nglSecondaryColor3ubv(long paramLong);
/*      */   
/*      */   public static native void nglSecondaryColor3usv(long paramLong);
/*      */   
/*      */   public static native void nglSecondaryColor3uiv(long paramLong);
/*      */   
/*      */   public static native void nglSecondaryColorPointer(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glWindowPos2i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2);
/*      */   
/*      */   public static native void glWindowPos2s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*      */   
/*      */   public static native void glWindowPos2f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   public static native void glWindowPos2d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*      */   
/*      */   public static native void nglWindowPos2iv(long paramLong);
/*      */   
/*      */   public static native void nglWindowPos2sv(long paramLong);
/*      */   
/*      */   public static native void nglWindowPos2fv(long paramLong);
/*      */   
/*      */   public static native void nglWindowPos2dv(long paramLong);
/*      */   
/*      */   public static native void glWindowPos3i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void glWindowPos3s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*      */   
/*      */   public static native void glWindowPos3f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glWindowPos3d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*      */   
/*      */   public static native void nglWindowPos3iv(long paramLong);
/*      */   
/*      */   public static native void nglWindowPos3sv(long paramLong);
/*      */   
/*      */   public static native void nglWindowPos3fv(long paramLong);
/*      */   
/*      */   public static native void nglWindowPos3dv(long paramLong);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL14.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */