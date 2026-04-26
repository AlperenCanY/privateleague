/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import java.util.Set;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.MemoryStack;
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
/*      */ public class ARBRobustness
/*      */ {
/*      */   public static final int GL_GUILTY_CONTEXT_RESET_ARB = 33363;
/*      */   public static final int GL_INNOCENT_CONTEXT_RESET_ARB = 33364;
/*      */   public static final int GL_UNKNOWN_CONTEXT_RESET_ARB = 33365;
/*      */   public static final int GL_RESET_NOTIFICATION_STRATEGY_ARB = 33366;
/*      */   public static final int GL_LOSE_CONTEXT_ON_RESET_ARB = 33362;
/*      */   public static final int GL_NO_RESET_NOTIFICATION_ARB = 33377;
/*      */   public static final int GL_CONTEXT_FLAG_ROBUST_ACCESS_BIT_ARB = 4;
/*      */   
/*      */   static {
/*   95 */     GL.initialize();
/*      */   }
/*      */   protected ARBRobustness() {
/*   98 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  102 */     return Checks.checkFunctions(new long[] { caps.glGetGraphicsResetStatusARB, (caps.glGetMapdv != 0L) ? caps.glGetnMapdvARB : -1L, (caps.glGetMapfv != 0L) ? caps.glGetnMapfvARB : -1L, (caps.glGetMapiv != 0L) ? caps.glGetnMapivARB : -1L, (caps.glGetPixelMapfv != 0L) ? caps.glGetnPixelMapfvARB : -1L, (caps.glGetPixelMapuiv != 0L) ? caps.glGetnPixelMapuivARB : -1L, (caps.glGetPixelMapusv != 0L) ? caps.glGetnPixelMapusvARB : -1L, (caps.glGetPolygonStipple != 0L) ? caps.glGetnPolygonStippleARB : -1L, caps.glGetnTexImageARB, caps.glReadnPixelsARB, (ext
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  107 */           .contains("GL_ARB_imaging") && caps.glGetColorTable != 0L) ? caps.glGetnColorTableARB : -1L, (ext
/*  108 */           .contains("GL_ARB_imaging") && caps.glGetConvolutionFilter != 0L) ? caps.glGetnConvolutionFilterARB : -1L, (ext
/*  109 */           .contains("GL_ARB_imaging") && caps.glGetSeparableFilter != 0L) ? caps.glGetnSeparableFilterARB : -1L, (ext
/*  110 */           .contains("GL_ARB_imaging") && caps.glGetHistogram != 0L) ? caps.glGetnHistogramARB : -1L, (ext
/*  111 */           .contains("GL_ARB_imaging") && caps.glGetMinmax != 0L) ? caps.glGetnMinmaxARB : -1L, 
/*  112 */           ext.contains("OpenGL13") ? caps.glGetnCompressedTexImageARB : -1L, ext.contains("OpenGL20") ? caps.glGetnUniformfvARB : -1L, 
/*  113 */           ext.contains("OpenGL20") ? caps.glGetnUniformivARB : -1L, ext.contains("OpenGL30") ? caps.glGetnUniformuivARB : -1L, 
/*  114 */           ext.contains("OpenGL40") ? caps.glGetnUniformdvARB : -1L });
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
/*      */   public static void glGetnMapdvARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLdouble *") DoubleBuffer data) {
/*  160 */     nglGetnMapdvARB(target, query, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static double glGetnMapdARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
/*  171 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  173 */       DoubleBuffer data = stack.callocDouble(1);
/*  174 */       nglGetnMapdvARB(target, query, 1, MemoryUtil.memAddress(data));
/*  175 */       return data.get(0);
/*      */     } finally {
/*  177 */       stack.setPointer(stackPointer);
/*      */     } 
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
/*      */   public static void glGetnMapfvARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLfloat *") FloatBuffer data) {
/*  198 */     nglGetnMapfvARB(target, query, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetnMapfARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
/*  209 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  211 */       FloatBuffer data = stack.callocFloat(1);
/*  212 */       nglGetnMapfvARB(target, query, 1, MemoryUtil.memAddress(data));
/*  213 */       return data.get(0);
/*      */     } finally {
/*  215 */       stack.setPointer(stackPointer);
/*      */     } 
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
/*      */   public static void glGetnMapivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLint *") IntBuffer data) {
/*  236 */     nglGetnMapivARB(target, query, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetnMapiARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
/*  247 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  249 */       IntBuffer data = stack.callocInt(1);
/*  250 */       nglGetnMapivARB(target, query, 1, MemoryUtil.memAddress(data));
/*  251 */       return data.get(0);
/*      */     } finally {
/*  253 */       stack.setPointer(stackPointer);
/*      */     } 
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
/*      */   public static void glGetnPixelMapfvARB(@NativeType("GLenum") int map, @NativeType("GLfloat *") FloatBuffer data) {
/*  273 */     nglGetnPixelMapfvARB(map, data.remaining(), MemoryUtil.memAddress(data));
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
/*      */   public static void glGetnPixelMapuivARB(@NativeType("GLenum") int map, @NativeType("GLuint *") IntBuffer data) {
/*  292 */     nglGetnPixelMapuivARB(map, data.remaining(), MemoryUtil.memAddress(data));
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
/*      */   public static void glGetnPixelMapusvARB(@NativeType("GLenum") int map, @NativeType("GLushort *") ShortBuffer data) {
/*  311 */     nglGetnPixelMapusvARB(map, data.remaining(), MemoryUtil.memAddress(data));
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
/*      */   public static void glGetnPolygonStippleARB(@NativeType("GLsizei") int bufSize, @NativeType("GLubyte *") long pattern) {
/*  330 */     nglGetnPolygonStippleARB(bufSize, pattern);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetnPolygonStippleARB(@NativeType("GLubyte *") ByteBuffer pattern) {
/*  339 */     nglGetnPolygonStippleARB(pattern.remaining(), MemoryUtil.memAddress(pattern));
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
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long img) {
/*  362 */     nglGetnTexImageARB(tex, level, format, type, bufSize, img);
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
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer img) {
/*  375 */     nglGetnTexImageARB(tex, level, format, type, img.remaining(), MemoryUtil.memAddress(img));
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
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer img) {
/*  388 */     nglGetnTexImageARB(tex, level, format, type, img.remaining() << 1, MemoryUtil.memAddress(img));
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
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer img) {
/*  401 */     nglGetnTexImageARB(tex, level, format, type, img.remaining() << 2, MemoryUtil.memAddress(img));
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
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer img) {
/*  414 */     nglGetnTexImageARB(tex, level, format, type, img.remaining() << 2, MemoryUtil.memAddress(img));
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
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") DoubleBuffer img) {
/*  427 */     nglGetnTexImageARB(tex, level, format, type, img.remaining() << 3, MemoryUtil.memAddress(img));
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
/*      */   public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long data) {
/*  452 */     nglReadnPixelsARB(x, y, width, height, format, type, bufSize, data);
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
/*      */   public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer data) {
/*  467 */     nglReadnPixelsARB(x, y, width, height, format, type, data.remaining(), MemoryUtil.memAddress(data));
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
/*      */   public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer data) {
/*  482 */     nglReadnPixelsARB(x, y, width, height, format, type, data.remaining() << 1, MemoryUtil.memAddress(data));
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
/*      */   public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer data) {
/*  497 */     nglReadnPixelsARB(x, y, width, height, format, type, data.remaining() << 2, MemoryUtil.memAddress(data));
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
/*      */   public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer data) {
/*  512 */     nglReadnPixelsARB(x, y, width, height, format, type, data.remaining() << 2, MemoryUtil.memAddress(data));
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
/*      */   public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long table) {
/*  534 */     nglGetnColorTableARB(target, format, type, bufSize, table);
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
/*      */   public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer table) {
/*  546 */     nglGetnColorTableARB(target, format, type, table.remaining(), MemoryUtil.memAddress(table));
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
/*      */   public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer table) {
/*  558 */     nglGetnColorTableARB(target, format, type, table.remaining() << 1, MemoryUtil.memAddress(table));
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
/*      */   public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer table) {
/*  570 */     nglGetnColorTableARB(target, format, type, table.remaining() << 2, MemoryUtil.memAddress(table));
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
/*      */   public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer table) {
/*  582 */     nglGetnColorTableARB(target, format, type, table.remaining() << 2, MemoryUtil.memAddress(table));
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
/*      */   public static void glGetnConvolutionFilterARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long image) {
/*  604 */     nglGetnConvolutionFilterARB(target, format, type, bufSize, image);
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
/*      */   public static void glGetnConvolutionFilterARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer image) {
/*  616 */     nglGetnConvolutionFilterARB(target, format, type, image.remaining(), MemoryUtil.memAddress(image));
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
/*      */   public static void glGetnSeparableFilterARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int rowBufSize, @NativeType("void *") long row, @NativeType("GLsizei") int columnBufSize, @NativeType("void *") long column, @Nullable @NativeType("void *") ByteBuffer span) {
/*  641 */     nglGetnSeparableFilterARB(target, format, type, rowBufSize, row, columnBufSize, column, MemoryUtil.memAddressSafe(span));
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
/*      */   public static void glGetnSeparableFilterARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer row, @NativeType("void *") ByteBuffer column, @Nullable @NativeType("void *") ByteBuffer span) {
/*  654 */     nglGetnSeparableFilterARB(target, format, type, row.remaining(), MemoryUtil.memAddress(row), column.remaining(), MemoryUtil.memAddress(column), MemoryUtil.memAddressSafe(span));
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
/*      */   public static void glGetnHistogramARB(@NativeType("GLenum") int target, @NativeType("GLboolean") boolean reset, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long values) {
/*  677 */     nglGetnHistogramARB(target, reset, format, type, bufSize, values);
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
/*      */   public static void glGetnHistogramARB(@NativeType("GLenum") int target, @NativeType("GLboolean") boolean reset, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer values) {
/*  690 */     nglGetnHistogramARB(target, reset, format, type, values.remaining(), MemoryUtil.memAddress(values));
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
/*      */   public static void glGetnMinmaxARB(@NativeType("GLenum") int target, @NativeType("GLboolean") boolean reset, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long values) {
/*  714 */     nglGetnMinmaxARB(target, reset, format, type, bufSize, values);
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
/*      */   public static void glGetnMinmaxARB(@NativeType("GLenum") int target, @NativeType("GLboolean") boolean reset, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer values) {
/*  728 */     nglGetnMinmaxARB(target, reset, format, type, values.remaining(), MemoryUtil.memAddress(values));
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
/*      */   public static void glGetnCompressedTexImageARB(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLsizei") int bufSize, @NativeType("void *") long img) {
/*  749 */     nglGetnCompressedTexImageARB(target, level, bufSize, img);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetnCompressedTexImageARB(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("void *") ByteBuffer img) {
/*  760 */     if (Checks.CHECKS && 
/*  761 */       Checks.DEBUG) {
/*  762 */       Checks.check(img, GL11.glGetTexLevelParameteri(target, level, 34464));
/*      */     }
/*      */     
/*  765 */     nglGetnCompressedTexImageARB(target, level, img.remaining(), MemoryUtil.memAddress(img));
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
/*      */   public static void glGetnUniformfvARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat *") FloatBuffer params) {
/*  785 */     nglGetnUniformfvARB(program, location, params.remaining(), MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetnUniformfARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/*  796 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  798 */       FloatBuffer params = stack.callocFloat(1);
/*  799 */       nglGetnUniformfvARB(program, location, 1, MemoryUtil.memAddress(params));
/*  800 */       return params.get(0);
/*      */     } finally {
/*  802 */       stack.setPointer(stackPointer);
/*      */     } 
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
/*      */   public static void glGetnUniformivARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint *") IntBuffer params) {
/*  823 */     nglGetnUniformivARB(program, location, params.remaining(), MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetnUniformiARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/*  834 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  836 */       IntBuffer params = stack.callocInt(1);
/*  837 */       nglGetnUniformivARB(program, location, 1, MemoryUtil.memAddress(params));
/*  838 */       return params.get(0);
/*      */     } finally {
/*  840 */       stack.setPointer(stackPointer);
/*      */     } 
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
/*      */   public static void glGetnUniformuivARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint *") IntBuffer params) {
/*  861 */     nglGetnUniformuivARB(program, location, params.remaining(), MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetnUniformuiARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/*  872 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  874 */       IntBuffer params = stack.callocInt(1);
/*  875 */       nglGetnUniformuivARB(program, location, 1, MemoryUtil.memAddress(params));
/*  876 */       return params.get(0);
/*      */     } finally {
/*  878 */       stack.setPointer(stackPointer);
/*      */     } 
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
/*      */   public static void glGetnUniformdvARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLdouble *") DoubleBuffer params) {
/*  899 */     nglGetnUniformdvARB(program, location, params.remaining(), MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static double glGetnUniformdARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/*  910 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  912 */       DoubleBuffer params = stack.callocDouble(1);
/*  913 */       nglGetnUniformdvARB(program, location, 1, MemoryUtil.memAddress(params));
/*  914 */       return params.get(0);
/*      */     } finally {
/*  916 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnMapdvARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLdouble *") double[] data) {
/*  922 */     long __functionAddress = (GL.getICD()).glGetnMapdvARB;
/*  923 */     if (Checks.CHECKS) {
/*  924 */       Checks.check(__functionAddress);
/*      */     }
/*  926 */     JNI.callPV(target, query, data.length, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnMapfvARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLfloat *") float[] data) {
/*  931 */     long __functionAddress = (GL.getICD()).glGetnMapfvARB;
/*  932 */     if (Checks.CHECKS) {
/*  933 */       Checks.check(__functionAddress);
/*      */     }
/*  935 */     JNI.callPV(target, query, data.length, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnMapivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLint *") int[] data) {
/*  940 */     long __functionAddress = (GL.getICD()).glGetnMapivARB;
/*  941 */     if (Checks.CHECKS) {
/*  942 */       Checks.check(__functionAddress);
/*      */     }
/*  944 */     JNI.callPV(target, query, data.length, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnPixelMapfvARB(@NativeType("GLenum") int map, @NativeType("GLfloat *") float[] data) {
/*  949 */     long __functionAddress = (GL.getICD()).glGetnPixelMapfvARB;
/*  950 */     if (Checks.CHECKS) {
/*  951 */       Checks.check(__functionAddress);
/*      */     }
/*  953 */     JNI.callPV(map, data.length, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnPixelMapuivARB(@NativeType("GLenum") int map, @NativeType("GLuint *") int[] data) {
/*  958 */     long __functionAddress = (GL.getICD()).glGetnPixelMapuivARB;
/*  959 */     if (Checks.CHECKS) {
/*  960 */       Checks.check(__functionAddress);
/*      */     }
/*  962 */     JNI.callPV(map, data.length, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnPixelMapusvARB(@NativeType("GLenum") int map, @NativeType("GLushort *") short[] data) {
/*  967 */     long __functionAddress = (GL.getICD()).glGetnPixelMapusvARB;
/*  968 */     if (Checks.CHECKS) {
/*  969 */       Checks.check(__functionAddress);
/*      */     }
/*  971 */     JNI.callPV(map, data.length, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") short[] img) {
/*  976 */     long __functionAddress = (GL.getICD()).glGetnTexImageARB;
/*  977 */     if (Checks.CHECKS) {
/*  978 */       Checks.check(__functionAddress);
/*      */     }
/*  980 */     JNI.callPV(tex, level, format, type, img.length << 1, img, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") int[] img) {
/*  985 */     long __functionAddress = (GL.getICD()).glGetnTexImageARB;
/*  986 */     if (Checks.CHECKS) {
/*  987 */       Checks.check(__functionAddress);
/*      */     }
/*  989 */     JNI.callPV(tex, level, format, type, img.length << 2, img, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") float[] img) {
/*  994 */     long __functionAddress = (GL.getICD()).glGetnTexImageARB;
/*  995 */     if (Checks.CHECKS) {
/*  996 */       Checks.check(__functionAddress);
/*      */     }
/*  998 */     JNI.callPV(tex, level, format, type, img.length << 2, img, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") double[] img) {
/* 1003 */     long __functionAddress = (GL.getICD()).glGetnTexImageARB;
/* 1004 */     if (Checks.CHECKS) {
/* 1005 */       Checks.check(__functionAddress);
/*      */     }
/* 1007 */     JNI.callPV(tex, level, format, type, img.length << 3, img, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") short[] data) {
/* 1012 */     long __functionAddress = (GL.getICD()).glReadnPixelsARB;
/* 1013 */     if (Checks.CHECKS) {
/* 1014 */       Checks.check(__functionAddress);
/*      */     }
/* 1016 */     JNI.callPV(x, y, width, height, format, type, data.length << 1, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") int[] data) {
/* 1021 */     long __functionAddress = (GL.getICD()).glReadnPixelsARB;
/* 1022 */     if (Checks.CHECKS) {
/* 1023 */       Checks.check(__functionAddress);
/*      */     }
/* 1025 */     JNI.callPV(x, y, width, height, format, type, data.length << 2, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") float[] data) {
/* 1030 */     long __functionAddress = (GL.getICD()).glReadnPixelsARB;
/* 1031 */     if (Checks.CHECKS) {
/* 1032 */       Checks.check(__functionAddress);
/*      */     }
/* 1034 */     JNI.callPV(x, y, width, height, format, type, data.length << 2, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") short[] table) {
/* 1039 */     long __functionAddress = (GL.getICD()).glGetnColorTableARB;
/* 1040 */     if (Checks.CHECKS) {
/* 1041 */       Checks.check(__functionAddress);
/*      */     }
/* 1043 */     JNI.callPV(target, format, type, table.length << 1, table, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") int[] table) {
/* 1048 */     long __functionAddress = (GL.getICD()).glGetnColorTableARB;
/* 1049 */     if (Checks.CHECKS) {
/* 1050 */       Checks.check(__functionAddress);
/*      */     }
/* 1052 */     JNI.callPV(target, format, type, table.length << 2, table, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") float[] table) {
/* 1057 */     long __functionAddress = (GL.getICD()).glGetnColorTableARB;
/* 1058 */     if (Checks.CHECKS) {
/* 1059 */       Checks.check(__functionAddress);
/*      */     }
/* 1061 */     JNI.callPV(target, format, type, table.length << 2, table, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnUniformfvARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat *") float[] params) {
/* 1066 */     long __functionAddress = (GL.getICD()).glGetnUniformfvARB;
/* 1067 */     if (Checks.CHECKS) {
/* 1068 */       Checks.check(__functionAddress);
/*      */     }
/* 1070 */     JNI.callPV(program, location, params.length, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnUniformivARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint *") int[] params) {
/* 1075 */     long __functionAddress = (GL.getICD()).glGetnUniformivARB;
/* 1076 */     if (Checks.CHECKS) {
/* 1077 */       Checks.check(__functionAddress);
/*      */     }
/* 1079 */     JNI.callPV(program, location, params.length, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnUniformuivARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint *") int[] params) {
/* 1084 */     long __functionAddress = (GL.getICD()).glGetnUniformuivARB;
/* 1085 */     if (Checks.CHECKS) {
/* 1086 */       Checks.check(__functionAddress);
/*      */     }
/* 1088 */     JNI.callPV(program, location, params.length, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetnUniformdvARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLdouble *") double[] params) {
/* 1093 */     long __functionAddress = (GL.getICD()).glGetnUniformdvARB;
/* 1094 */     if (Checks.CHECKS) {
/* 1095 */       Checks.check(__functionAddress);
/*      */     }
/* 1097 */     JNI.callPV(program, location, params.length, params, __functionAddress);
/*      */   }
/*      */   
/*      */   @NativeType("GLenum")
/*      */   public static native int glGetGraphicsResetStatusARB();
/*      */   
/*      */   public static native void nglGetnMapdvARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetnMapfvARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetnMapivARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetnPixelMapfvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetnPixelMapuivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetnPixelMapusvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetnPolygonStippleARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetnTexImageARB(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, long paramLong);
/*      */   
/*      */   public static native void nglReadnPixelsARB(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong);
/*      */   
/*      */   public static native void nglGetnColorTableARB(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetnConvolutionFilterARB(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetnSeparableFilterARB(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong1, int paramInt5, long paramLong2, long paramLong3);
/*      */   
/*      */   public static native void nglGetnHistogramARB(int paramInt1, boolean paramBoolean, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetnMinmaxARB(int paramInt1, boolean paramBoolean, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetnCompressedTexImageARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetnUniformfvARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetnUniformivARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetnUniformuivARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetnUniformdvARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBRobustness.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */