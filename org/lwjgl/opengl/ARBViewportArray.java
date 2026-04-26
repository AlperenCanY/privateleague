/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.DoubleBuffer;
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
/*     */ 
/*     */ 
/*     */ public class ARBViewportArray
/*     */ {
/*     */   public static final int GL_MAX_VIEWPORTS = 33371;
/*     */   public static final int GL_VIEWPORT_SUBPIXEL_BITS = 33372;
/*     */   public static final int GL_VIEWPORT_BOUNDS_RANGE = 33373;
/*     */   public static final int GL_LAYER_PROVOKING_VERTEX = 33374;
/*     */   public static final int GL_VIEWPORT_INDEX_PROVOKING_VERTEX = 33375;
/*     */   public static final int GL_UNDEFINED_VERTEX = 33376;
/*     */   
/*     */   static {
/*  45 */     GL.initialize();
/*     */   }
/*     */   protected ARBViewportArray() {
/*  48 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  52 */     return Checks.checkFunctions(new long[] { caps.glViewportArrayv, caps.glViewportIndexedf, caps.glViewportIndexedfv, caps.glScissorArrayv, caps.glScissorIndexed, caps.glScissorIndexedv, caps.glDepthRangeArrayv, caps.glDepthRangeIndexed, caps.glGetFloati_v, caps.glGetDoublei_v });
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
/*     */   public static void nglViewportArrayv(int first, int count, long v) {
/*  66 */     GL41C.nglViewportArrayv(first, count, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glViewportArrayv(@NativeType("GLuint") int first, @NativeType("GLfloat const *") FloatBuffer v) {
/*  76 */     GL41C.glViewportArrayv(first, v);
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
/*     */   public static void glViewportIndexedf(@NativeType("GLuint") int index, @NativeType("GLfloat") float x, @NativeType("GLfloat") float y, @NativeType("GLfloat") float w, @NativeType("GLfloat") float h) {
/*  91 */     GL41C.glViewportIndexedf(index, x, y, w, h);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglViewportIndexedfv(int index, long v) {
/*  98 */     GL41C.nglViewportIndexedfv(index, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glViewportIndexedfv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/* 108 */     GL41C.glViewportIndexedfv(index, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglScissorArrayv(int first, int count, long v) {
/* 119 */     GL41C.nglScissorArrayv(first, count, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glScissorArrayv(@NativeType("GLuint") int first, @NativeType("GLint const *") IntBuffer v) {
/* 129 */     GL41C.glScissorArrayv(first, v);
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
/*     */   public static void glScissorIndexed(@NativeType("GLuint") int index, @NativeType("GLint") int left, @NativeType("GLint") int bottom, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height) {
/* 144 */     GL41C.glScissorIndexed(index, left, bottom, width, height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglScissorIndexedv(int index, long v) {
/* 151 */     GL41C.nglScissorIndexedv(index, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glScissorIndexedv(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/* 161 */     GL41C.glScissorIndexedv(index, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglDepthRangeArrayv(int first, int count, long v) {
/* 172 */     GL41C.nglDepthRangeArrayv(first, count, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDepthRangeArrayv(@NativeType("GLuint") int first, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 182 */     GL41C.glDepthRangeArrayv(first, v);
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
/*     */   public static void glDepthRangeIndexed(@NativeType("GLuint") int index, @NativeType("GLdouble") double zNear, @NativeType("GLdouble") double zFar) {
/* 195 */     GL41C.glDepthRangeIndexed(index, zNear, zFar);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetFloati_v(int target, int index, long data) {
/* 202 */     GL41C.nglGetFloati_v(target, index, data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetFloati_v(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") FloatBuffer data) {
/* 213 */     GL41C.glGetFloati_v(target, index, data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static float glGetFloati(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 224 */     return GL41C.glGetFloati(target, index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetDoublei_v(int target, int index, long data) {
/* 231 */     GL41C.nglGetDoublei_v(target, index, data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetDoublei_v(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") DoubleBuffer data) {
/* 242 */     GL41C.glGetDoublei_v(target, index, data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static double glGetDoublei(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 253 */     return GL41C.glGetDoublei(target, index);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glViewportArrayv(@NativeType("GLuint") int first, @NativeType("GLfloat const *") float[] v) {
/* 258 */     GL41C.glViewportArrayv(first, v);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glViewportIndexedfv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 263 */     GL41C.glViewportIndexedfv(index, v);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glScissorArrayv(@NativeType("GLuint") int first, @NativeType("GLint const *") int[] v) {
/* 268 */     GL41C.glScissorArrayv(first, v);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glScissorIndexedv(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 273 */     GL41C.glScissorIndexedv(index, v);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDepthRangeArrayv(@NativeType("GLuint") int first, @NativeType("GLdouble const *") double[] v) {
/* 278 */     GL41C.glDepthRangeArrayv(first, v);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetFloati_v(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") float[] data) {
/* 283 */     GL41C.glGetFloati_v(target, index, data);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetDoublei_v(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") double[] data) {
/* 288 */     GL41C.glGetDoublei_v(target, index, data);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBViewportArray.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */