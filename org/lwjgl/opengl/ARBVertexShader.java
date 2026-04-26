/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.CustomBuffer;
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
/*      */ public class ARBVertexShader
/*      */ {
/*      */   public static final int GL_VERTEX_SHADER_ARB = 35633;
/*      */   public static final int GL_MAX_VERTEX_UNIFORM_COMPONENTS_ARB = 35658;
/*      */   public static final int GL_MAX_VARYING_FLOATS_ARB = 35659;
/*      */   public static final int GL_MAX_VERTEX_ATTRIBS_ARB = 34921;
/*      */   public static final int GL_MAX_TEXTURE_IMAGE_UNITS_ARB = 34930;
/*      */   public static final int GL_MAX_VERTEX_TEXTURE_IMAGE_UNITS_ARB = 35660;
/*      */   public static final int GL_MAX_COMBINED_TEXTURE_IMAGE_UNITS_ARB = 35661;
/*      */   public static final int GL_MAX_TEXTURE_COORDS_ARB = 34929;
/*      */   public static final int GL_VERTEX_PROGRAM_POINT_SIZE_ARB = 34370;
/*      */   public static final int GL_VERTEX_PROGRAM_TWO_SIDE_ARB = 34371;
/*      */   public static final int GL_OBJECT_ACTIVE_ATTRIBUTES_ARB = 35721;
/*      */   public static final int GL_OBJECT_ACTIVE_ATTRIBUTE_MAX_LENGTH_ARB = 35722;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_ENABLED_ARB = 34338;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_SIZE_ARB = 34339;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_STRIDE_ARB = 34340;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_TYPE_ARB = 34341;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_NORMALIZED_ARB = 34922;
/*      */   public static final int GL_CURRENT_VERTEX_ATTRIB_ARB = 34342;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_POINTER_ARB = 34373;
/*      */   public static final int GL_FLOAT_VEC2_ARB = 35664;
/*      */   public static final int GL_FLOAT_VEC3_ARB = 35665;
/*      */   public static final int GL_FLOAT_VEC4_ARB = 35666;
/*      */   public static final int GL_FLOAT_MAT2_ARB = 35674;
/*      */   public static final int GL_FLOAT_MAT3_ARB = 35675;
/*      */   public static final int GL_FLOAT_MAT4_ARB = 35676;
/*      */   
/*      */   static {
/*   81 */     GL.initialize();
/*      */   }
/*      */   protected ARBVertexShader() {
/*   84 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps) {
/*   88 */     return Checks.checkFunctions(new long[] { caps.glVertexAttrib1fARB, caps.glVertexAttrib1sARB, caps.glVertexAttrib1dARB, caps.glVertexAttrib2fARB, caps.glVertexAttrib2sARB, caps.glVertexAttrib2dARB, caps.glVertexAttrib3fARB, caps.glVertexAttrib3sARB, caps.glVertexAttrib3dARB, caps.glVertexAttrib4fARB, caps.glVertexAttrib4sARB, caps.glVertexAttrib4dARB, caps.glVertexAttrib4NubARB, caps.glVertexAttrib1fvARB, caps.glVertexAttrib1svARB, caps.glVertexAttrib1dvARB, caps.glVertexAttrib2fvARB, caps.glVertexAttrib2svARB, caps.glVertexAttrib2dvARB, caps.glVertexAttrib3fvARB, caps.glVertexAttrib3svARB, caps.glVertexAttrib3dvARB, caps.glVertexAttrib4fvARB, caps.glVertexAttrib4svARB, caps.glVertexAttrib4dvARB, caps.glVertexAttrib4ivARB, caps.glVertexAttrib4bvARB, caps.glVertexAttrib4ubvARB, caps.glVertexAttrib4usvARB, caps.glVertexAttrib4uivARB, caps.glVertexAttrib4NbvARB, caps.glVertexAttrib4NsvARB, caps.glVertexAttrib4NivARB, caps.glVertexAttrib4NubvARB, caps.glVertexAttrib4NusvARB, caps.glVertexAttrib4NuivARB, caps.glVertexAttribPointerARB, caps.glEnableVertexAttribArrayARB, caps.glDisableVertexAttribArrayARB, caps.glBindAttribLocationARB, caps.glGetActiveAttribARB, caps.glGetAttribLocationARB, caps.glGetVertexAttribivARB, caps.glGetVertexAttribfvARB, caps.glGetVertexAttribdvARB, caps.glGetVertexAttribPointervARB });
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/*  265 */     if (Checks.CHECKS) {
/*  266 */       Checks.check(v, 1);
/*      */     }
/*  268 */     nglVertexAttrib1fvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib1svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  283 */     if (Checks.CHECKS) {
/*  284 */       Checks.check(v, 1);
/*      */     }
/*  286 */     nglVertexAttrib1svARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib1dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  301 */     if (Checks.CHECKS) {
/*  302 */       Checks.check(v, 1);
/*      */     }
/*  304 */     nglVertexAttrib1dvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib2fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/*  319 */     if (Checks.CHECKS) {
/*  320 */       Checks.check(v, 2);
/*      */     }
/*  322 */     nglVertexAttrib2fvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib2svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  337 */     if (Checks.CHECKS) {
/*  338 */       Checks.check(v, 2);
/*      */     }
/*  340 */     nglVertexAttrib2svARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib2dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  355 */     if (Checks.CHECKS) {
/*  356 */       Checks.check(v, 2);
/*      */     }
/*  358 */     nglVertexAttrib2dvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib3fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/*  373 */     if (Checks.CHECKS) {
/*  374 */       Checks.check(v, 3);
/*      */     }
/*  376 */     nglVertexAttrib3fvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib3svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  391 */     if (Checks.CHECKS) {
/*  392 */       Checks.check(v, 3);
/*      */     }
/*  394 */     nglVertexAttrib3svARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib3dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  409 */     if (Checks.CHECKS) {
/*  410 */       Checks.check(v, 3);
/*      */     }
/*  412 */     nglVertexAttrib3dvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/*  427 */     if (Checks.CHECKS) {
/*  428 */       Checks.check(v, 4);
/*      */     }
/*  430 */     nglVertexAttrib4fvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  445 */     if (Checks.CHECKS) {
/*  446 */       Checks.check(v, 4);
/*      */     }
/*  448 */     nglVertexAttrib4svARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  463 */     if (Checks.CHECKS) {
/*  464 */       Checks.check(v, 4);
/*      */     }
/*  466 */     nglVertexAttrib4dvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4ivARB(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/*  481 */     if (Checks.CHECKS) {
/*  482 */       Checks.check(v, 4);
/*      */     }
/*  484 */     nglVertexAttrib4ivARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4bvARB(@NativeType("GLuint") int index, @NativeType("GLbyte const *") ByteBuffer v) {
/*  499 */     if (Checks.CHECKS) {
/*  500 */       Checks.check(v, 4);
/*      */     }
/*  502 */     nglVertexAttrib4bvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4ubvARB(@NativeType("GLuint") int index, @NativeType("GLubyte const *") ByteBuffer v) {
/*  517 */     if (Checks.CHECKS) {
/*  518 */       Checks.check(v, 4);
/*      */     }
/*  520 */     nglVertexAttrib4ubvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4usvARB(@NativeType("GLuint") int index, @NativeType("GLushort const *") ShortBuffer v) {
/*  535 */     if (Checks.CHECKS) {
/*  536 */       Checks.check(v, 4);
/*      */     }
/*  538 */     nglVertexAttrib4usvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4uivARB(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/*  553 */     if (Checks.CHECKS) {
/*  554 */       Checks.check(v, 4);
/*      */     }
/*  556 */     nglVertexAttrib4uivARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4NbvARB(@NativeType("GLuint") int index, @NativeType("GLbyte const *") ByteBuffer v) {
/*  571 */     if (Checks.CHECKS) {
/*  572 */       Checks.check(v, 4);
/*      */     }
/*  574 */     nglVertexAttrib4NbvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4NsvARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  589 */     if (Checks.CHECKS) {
/*  590 */       Checks.check(v, 4);
/*      */     }
/*  592 */     nglVertexAttrib4NsvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4NivARB(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/*  607 */     if (Checks.CHECKS) {
/*  608 */       Checks.check(v, 4);
/*      */     }
/*  610 */     nglVertexAttrib4NivARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4NubvARB(@NativeType("GLuint") int index, @NativeType("GLubyte const *") ByteBuffer v) {
/*  625 */     if (Checks.CHECKS) {
/*  626 */       Checks.check(v, 4);
/*      */     }
/*  628 */     nglVertexAttrib4NubvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4NusvARB(@NativeType("GLuint") int index, @NativeType("GLushort const *") ShortBuffer v) {
/*  643 */     if (Checks.CHECKS) {
/*  644 */       Checks.check(v, 4);
/*      */     }
/*  646 */     nglVertexAttrib4NusvARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4NuivARB(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/*  661 */     if (Checks.CHECKS) {
/*  662 */       Checks.check(v, 4);
/*      */     }
/*  664 */     nglVertexAttrib4NuivARB(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  685 */     nglVertexAttribPointerARB(index, size, type, normalized, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  701 */     nglVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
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
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  717 */     nglVertexAttribPointerARB(index, size, type, normalized, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  733 */     nglVertexAttribPointerARB(index, size, type, normalized, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  749 */     nglVertexAttribPointerARB(index, size, type, normalized, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glBindAttribLocationARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @NativeType("GLchar const *") ByteBuffer name) {
/*  783 */     if (Checks.CHECKS) {
/*  784 */       Checks.checkNT1(name);
/*      */     }
/*  786 */     nglBindAttribLocationARB(programObj, index, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBindAttribLocationARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @NativeType("GLchar const *") CharSequence name) {
/*  797 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  799 */       stack.nASCII(name, true);
/*  800 */       long nameEncoded = stack.getPointerAddress();
/*  801 */       nglBindAttribLocationARB(programObj, index, nameEncoded);
/*      */     } finally {
/*  803 */       stack.setPointer(stackPointer);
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetActiveAttribARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type, @NativeType("GLchar *") ByteBuffer name) {
/*  828 */     if (Checks.CHECKS) {
/*  829 */       Checks.checkSafe(length, 1);
/*  830 */       Checks.check(size, 1);
/*  831 */       Checks.check(type, 1);
/*      */     } 
/*  833 */     nglGetActiveAttribARB(programObj, index, name.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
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
/*      */   @NativeType("void")
/*      */   public static String glGetActiveAttribARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @NativeType("GLsizei") int maxLength, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/*  847 */     if (Checks.CHECKS) {
/*  848 */       Checks.check(size, 1);
/*  849 */       Checks.check(type, 1);
/*      */     } 
/*  851 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  853 */       IntBuffer length = stack.ints(0);
/*  854 */       ByteBuffer name = stack.malloc(maxLength);
/*  855 */       nglGetActiveAttribARB(programObj, index, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
/*  856 */       return MemoryUtil.memASCII(name, length.get(0));
/*      */     } finally {
/*  858 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetActiveAttribARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/*  872 */     return glGetActiveAttribARB(programObj, index, ARBShaderObjects.glGetObjectParameteriARB(programObj, 35722), size, type);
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
/*      */   @NativeType("GLint")
/*      */   public static int glGetAttribLocationARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLchar const *") ByteBuffer name) {
/*  888 */     if (Checks.CHECKS) {
/*  889 */       Checks.checkNT1(name);
/*      */     }
/*  891 */     return nglGetAttribLocationARB(programObj, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLint")
/*      */   public static int glGetAttribLocationARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLchar const *") CharSequence name) {
/*  902 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  904 */       stack.nASCII(name, true);
/*  905 */       long nameEncoded = stack.getPointerAddress();
/*  906 */       return nglGetAttribLocationARB(programObj, nameEncoded);
/*      */     } finally {
/*  908 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetVertexAttribivARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  925 */     if (Checks.CHECKS) {
/*  926 */       Checks.check(params, 1);
/*      */     }
/*  928 */     nglGetVertexAttribivARB(index, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetVertexAttribiARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/*  939 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  941 */       IntBuffer params = stack.callocInt(1);
/*  942 */       nglGetVertexAttribivARB(index, pname, MemoryUtil.memAddress(params));
/*  943 */       return params.get(0);
/*      */     } finally {
/*  945 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetVertexAttribfvARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  962 */     if (Checks.CHECKS) {
/*  963 */       Checks.check(params, 4);
/*      */     }
/*  965 */     nglGetVertexAttribfvARB(index, pname, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetVertexAttribdvARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer params) {
/*  981 */     if (Checks.CHECKS) {
/*  982 */       Checks.check(params, 4);
/*      */     }
/*  984 */     nglGetVertexAttribdvARB(index, pname, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetVertexAttribPointervARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer pointer) {
/* 1000 */     if (Checks.CHECKS) {
/* 1001 */       Checks.check((CustomBuffer)pointer, 1);
/*      */     }
/* 1003 */     nglGetVertexAttribPointervARB(index, pname, MemoryUtil.memAddress((CustomBuffer)pointer));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static long glGetVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 1014 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1016 */       PointerBuffer pointer = stack.callocPointer(1);
/* 1017 */       nglGetVertexAttribPointervARB(index, pname, MemoryUtil.memAddress((CustomBuffer)pointer));
/* 1018 */       return pointer.get(0);
/*      */     } finally {
/* 1020 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 1026 */     long __functionAddress = (GL.getICD()).glVertexAttrib1fvARB;
/* 1027 */     if (Checks.CHECKS) {
/* 1028 */       Checks.check(__functionAddress);
/* 1029 */       Checks.check(v, 1);
/*      */     } 
/* 1031 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1036 */     long __functionAddress = (GL.getICD()).glVertexAttrib1svARB;
/* 1037 */     if (Checks.CHECKS) {
/* 1038 */       Checks.check(__functionAddress);
/* 1039 */       Checks.check(v, 1);
/*      */     } 
/* 1041 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 1046 */     long __functionAddress = (GL.getICD()).glVertexAttrib1dvARB;
/* 1047 */     if (Checks.CHECKS) {
/* 1048 */       Checks.check(__functionAddress);
/* 1049 */       Checks.check(v, 1);
/*      */     } 
/* 1051 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 1056 */     long __functionAddress = (GL.getICD()).glVertexAttrib2fvARB;
/* 1057 */     if (Checks.CHECKS) {
/* 1058 */       Checks.check(__functionAddress);
/* 1059 */       Checks.check(v, 2);
/*      */     } 
/* 1061 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1066 */     long __functionAddress = (GL.getICD()).glVertexAttrib2svARB;
/* 1067 */     if (Checks.CHECKS) {
/* 1068 */       Checks.check(__functionAddress);
/* 1069 */       Checks.check(v, 2);
/*      */     } 
/* 1071 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 1076 */     long __functionAddress = (GL.getICD()).glVertexAttrib2dvARB;
/* 1077 */     if (Checks.CHECKS) {
/* 1078 */       Checks.check(__functionAddress);
/* 1079 */       Checks.check(v, 2);
/*      */     } 
/* 1081 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 1086 */     long __functionAddress = (GL.getICD()).glVertexAttrib3fvARB;
/* 1087 */     if (Checks.CHECKS) {
/* 1088 */       Checks.check(__functionAddress);
/* 1089 */       Checks.check(v, 3);
/*      */     } 
/* 1091 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1096 */     long __functionAddress = (GL.getICD()).glVertexAttrib3svARB;
/* 1097 */     if (Checks.CHECKS) {
/* 1098 */       Checks.check(__functionAddress);
/* 1099 */       Checks.check(v, 3);
/*      */     } 
/* 1101 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 1106 */     long __functionAddress = (GL.getICD()).glVertexAttrib3dvARB;
/* 1107 */     if (Checks.CHECKS) {
/* 1108 */       Checks.check(__functionAddress);
/* 1109 */       Checks.check(v, 3);
/*      */     } 
/* 1111 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 1116 */     long __functionAddress = (GL.getICD()).glVertexAttrib4fvARB;
/* 1117 */     if (Checks.CHECKS) {
/* 1118 */       Checks.check(__functionAddress);
/* 1119 */       Checks.check(v, 4);
/*      */     } 
/* 1121 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1126 */     long __functionAddress = (GL.getICD()).glVertexAttrib4svARB;
/* 1127 */     if (Checks.CHECKS) {
/* 1128 */       Checks.check(__functionAddress);
/* 1129 */       Checks.check(v, 4);
/*      */     } 
/* 1131 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 1136 */     long __functionAddress = (GL.getICD()).glVertexAttrib4dvARB;
/* 1137 */     if (Checks.CHECKS) {
/* 1138 */       Checks.check(__functionAddress);
/* 1139 */       Checks.check(v, 4);
/*      */     } 
/* 1141 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4ivARB(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 1146 */     long __functionAddress = (GL.getICD()).glVertexAttrib4ivARB;
/* 1147 */     if (Checks.CHECKS) {
/* 1148 */       Checks.check(__functionAddress);
/* 1149 */       Checks.check(v, 4);
/*      */     } 
/* 1151 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4usvARB(@NativeType("GLuint") int index, @NativeType("GLushort const *") short[] v) {
/* 1156 */     long __functionAddress = (GL.getICD()).glVertexAttrib4usvARB;
/* 1157 */     if (Checks.CHECKS) {
/* 1158 */       Checks.check(__functionAddress);
/* 1159 */       Checks.check(v, 4);
/*      */     } 
/* 1161 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4uivARB(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 1166 */     long __functionAddress = (GL.getICD()).glVertexAttrib4uivARB;
/* 1167 */     if (Checks.CHECKS) {
/* 1168 */       Checks.check(__functionAddress);
/* 1169 */       Checks.check(v, 4);
/*      */     } 
/* 1171 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NsvARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1176 */     long __functionAddress = (GL.getICD()).glVertexAttrib4NsvARB;
/* 1177 */     if (Checks.CHECKS) {
/* 1178 */       Checks.check(__functionAddress);
/* 1179 */       Checks.check(v, 4);
/*      */     } 
/* 1181 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NivARB(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 1186 */     long __functionAddress = (GL.getICD()).glVertexAttrib4NivARB;
/* 1187 */     if (Checks.CHECKS) {
/* 1188 */       Checks.check(__functionAddress);
/* 1189 */       Checks.check(v, 4);
/*      */     } 
/* 1191 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NusvARB(@NativeType("GLuint") int index, @NativeType("GLushort const *") short[] v) {
/* 1196 */     long __functionAddress = (GL.getICD()).glVertexAttrib4NusvARB;
/* 1197 */     if (Checks.CHECKS) {
/* 1198 */       Checks.check(__functionAddress);
/* 1199 */       Checks.check(v, 4);
/*      */     } 
/* 1201 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NuivARB(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 1206 */     long __functionAddress = (GL.getICD()).glVertexAttrib4NuivARB;
/* 1207 */     if (Checks.CHECKS) {
/* 1208 */       Checks.check(__functionAddress);
/* 1209 */       Checks.check(v, 4);
/*      */     } 
/* 1211 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") short[] pointer) {
/* 1216 */     long __functionAddress = (GL.getICD()).glVertexAttribPointerARB;
/* 1217 */     if (Checks.CHECKS) {
/* 1218 */       Checks.check(__functionAddress);
/*      */     }
/* 1220 */     JNI.callPV(index, size, type, normalized, stride, pointer, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") int[] pointer) {
/* 1225 */     long __functionAddress = (GL.getICD()).glVertexAttribPointerARB;
/* 1226 */     if (Checks.CHECKS) {
/* 1227 */       Checks.check(__functionAddress);
/*      */     }
/* 1229 */     JNI.callPV(index, size, type, normalized, stride, pointer, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") float[] pointer) {
/* 1234 */     long __functionAddress = (GL.getICD()).glVertexAttribPointerARB;
/* 1235 */     if (Checks.CHECKS) {
/* 1236 */       Checks.check(__functionAddress);
/*      */     }
/* 1238 */     JNI.callPV(index, size, type, normalized, stride, pointer, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetActiveAttribARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLint *") int[] size, @NativeType("GLenum *") int[] type, @NativeType("GLchar *") ByteBuffer name) {
/* 1243 */     long __functionAddress = (GL.getICD()).glGetActiveAttribARB;
/* 1244 */     if (Checks.CHECKS) {
/* 1245 */       Checks.check(__functionAddress);
/* 1246 */       Checks.checkSafe(length, 1);
/* 1247 */       Checks.check(size, 1);
/* 1248 */       Checks.check(type, 1);
/*      */     } 
/* 1250 */     JNI.callPPPPV(programObj, index, name.remaining(), length, size, type, MemoryUtil.memAddress(name), __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribivARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1255 */     long __functionAddress = (GL.getICD()).glGetVertexAttribivARB;
/* 1256 */     if (Checks.CHECKS) {
/* 1257 */       Checks.check(__functionAddress);
/* 1258 */       Checks.check(params, 1);
/*      */     } 
/* 1260 */     JNI.callPV(index, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribfvARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 1265 */     long __functionAddress = (GL.getICD()).glGetVertexAttribfvARB;
/* 1266 */     if (Checks.CHECKS) {
/* 1267 */       Checks.check(__functionAddress);
/* 1268 */       Checks.check(params, 4);
/*      */     } 
/* 1270 */     JNI.callPV(index, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribdvARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] params) {
/* 1275 */     long __functionAddress = (GL.getICD()).glGetVertexAttribdvARB;
/* 1276 */     if (Checks.CHECKS) {
/* 1277 */       Checks.check(__functionAddress);
/* 1278 */       Checks.check(params, 4);
/*      */     } 
/* 1280 */     JNI.callPV(index, pname, params, __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void glVertexAttrib1fARB(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void glVertexAttrib1sARB(@NativeType("GLuint") int paramInt, @NativeType("GLshort") short paramShort);
/*      */   
/*      */   public static native void glVertexAttrib1dARB(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble);
/*      */   
/*      */   public static native void glVertexAttrib2fARB(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   public static native void glVertexAttrib2sARB(@NativeType("GLuint") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*      */   
/*      */   public static native void glVertexAttrib2dARB(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*      */   
/*      */   public static native void glVertexAttrib3fARB(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glVertexAttrib3sARB(@NativeType("GLuint") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*      */   
/*      */   public static native void glVertexAttrib3dARB(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*      */   
/*      */   public static native void glVertexAttrib4fARB(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void glVertexAttrib4sARB(@NativeType("GLuint") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*      */   
/*      */   public static native void glVertexAttrib4dARB(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*      */   
/*      */   public static native void glVertexAttrib4NubARB(@NativeType("GLuint") int paramInt, @NativeType("GLubyte") byte paramByte1, @NativeType("GLubyte") byte paramByte2, @NativeType("GLubyte") byte paramByte3, @NativeType("GLubyte") byte paramByte4);
/*      */   
/*      */   public static native void nglVertexAttrib1fvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib1svARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib1dvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib2fvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib2svARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib2dvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib3fvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib3svARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib3dvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4fvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4svARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4dvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4ivARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4bvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4ubvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4usvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4uivARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4NbvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4NsvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4NivARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4NubvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4NusvARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4NuivARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttribPointerARB(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void glEnableVertexAttribArrayARB(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glDisableVertexAttribArrayARB(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void nglBindAttribLocationARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetActiveAttribARB(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*      */   
/*      */   public static native int nglGetAttribLocationARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexAttribivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexAttribfvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexAttribdvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexAttribPointervARB(int paramInt1, int paramInt2, long paramLong);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBVertexShader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */