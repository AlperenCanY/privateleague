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
/*      */ public class ARBVertexProgram
/*      */ {
/*      */   public static final int GL_VERTEX_PROGRAM_ARB = 34336;
/*      */   public static final int GL_VERTEX_PROGRAM_POINT_SIZE_ARB = 34370;
/*      */   public static final int GL_VERTEX_PROGRAM_TWO_SIDE_ARB = 34371;
/*      */   public static final int GL_COLOR_SUM_ARB = 33880;
/*      */   public static final int GL_PROGRAM_FORMAT_ASCII_ARB = 34933;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_ENABLED_ARB = 34338;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_SIZE_ARB = 34339;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_STRIDE_ARB = 34340;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_TYPE_ARB = 34341;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_NORMALIZED_ARB = 34922;
/*      */   public static final int GL_CURRENT_VERTEX_ATTRIB_ARB = 34342;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_POINTER_ARB = 34373;
/*      */   public static final int GL_PROGRAM_LENGTH_ARB = 34343;
/*      */   public static final int GL_PROGRAM_FORMAT_ARB = 34934;
/*      */   public static final int GL_PROGRAM_BINDING_ARB = 34423;
/*      */   public static final int GL_PROGRAM_INSTRUCTIONS_ARB = 34976;
/*      */   public static final int GL_MAX_PROGRAM_INSTRUCTIONS_ARB = 34977;
/*      */   public static final int GL_PROGRAM_NATIVE_INSTRUCTIONS_ARB = 34978;
/*      */   public static final int GL_MAX_PROGRAM_NATIVE_INSTRUCTIONS_ARB = 34979;
/*      */   public static final int GL_PROGRAM_TEMPORARIES_ARB = 34980;
/*      */   public static final int GL_MAX_PROGRAM_TEMPORARIES_ARB = 34981;
/*      */   public static final int GL_PROGRAM_NATIVE_TEMPORARIES_ARB = 34982;
/*      */   public static final int GL_MAX_PROGRAM_NATIVE_TEMPORARIES_ARB = 34983;
/*      */   public static final int GL_PROGRAM_PARAMETERS_ARB = 34984;
/*      */   public static final int GL_MAX_PROGRAM_PARAMETERS_ARB = 34985;
/*      */   public static final int GL_PROGRAM_NATIVE_PARAMETERS_ARB = 34986;
/*      */   public static final int GL_MAX_PROGRAM_NATIVE_PARAMETERS_ARB = 34987;
/*      */   public static final int GL_PROGRAM_ATTRIBS_ARB = 34988;
/*      */   public static final int GL_MAX_PROGRAM_ATTRIBS_ARB = 34989;
/*      */   public static final int GL_PROGRAM_NATIVE_ATTRIBS_ARB = 34990;
/*      */   public static final int GL_MAX_PROGRAM_NATIVE_ATTRIBS_ARB = 34991;
/*      */   public static final int GL_PROGRAM_ADDRESS_REGISTERS_ARB = 34992;
/*      */   public static final int GL_MAX_PROGRAM_ADDRESS_REGISTERS_ARB = 34993;
/*      */   public static final int GL_PROGRAM_NATIVE_ADDRESS_REGISTERS_ARB = 34994;
/*      */   public static final int GL_MAX_PROGRAM_NATIVE_ADDRESS_REGISTERS_ARB = 34995;
/*      */   public static final int GL_MAX_PROGRAM_LOCAL_PARAMETERS_ARB = 34996;
/*      */   public static final int GL_MAX_PROGRAM_ENV_PARAMETERS_ARB = 34997;
/*      */   public static final int GL_PROGRAM_UNDER_NATIVE_LIMITS_ARB = 34998;
/*      */   public static final int GL_PROGRAM_STRING_ARB = 34344;
/*      */   public static final int GL_PROGRAM_ERROR_POSITION_ARB = 34379;
/*      */   public static final int GL_CURRENT_MATRIX_ARB = 34369;
/*      */   public static final int GL_TRANSPOSE_CURRENT_MATRIX_ARB = 34999;
/*      */   public static final int GL_CURRENT_MATRIX_STACK_DEPTH_ARB = 34368;
/*      */   public static final int GL_MAX_VERTEX_ATTRIBS_ARB = 34921;
/*      */   public static final int GL_MAX_PROGRAM_MATRICES_ARB = 34351;
/*      */   public static final int GL_MAX_PROGRAM_MATRIX_STACK_DEPTH_ARB = 34350;
/*      */   public static final int GL_PROGRAM_ERROR_STRING_ARB = 34932;
/*      */   public static final int GL_MATRIX0_ARB = 35008;
/*      */   public static final int GL_MATRIX1_ARB = 35009;
/*      */   public static final int GL_MATRIX2_ARB = 35010;
/*      */   public static final int GL_MATRIX3_ARB = 35011;
/*      */   public static final int GL_MATRIX4_ARB = 35012;
/*      */   public static final int GL_MATRIX5_ARB = 35013;
/*      */   public static final int GL_MATRIX6_ARB = 35014;
/*      */   public static final int GL_MATRIX7_ARB = 35015;
/*      */   public static final int GL_MATRIX8_ARB = 35016;
/*      */   public static final int GL_MATRIX9_ARB = 35017;
/*      */   public static final int GL_MATRIX10_ARB = 35018;
/*      */   public static final int GL_MATRIX11_ARB = 35019;
/*      */   public static final int GL_MATRIX12_ARB = 35020;
/*      */   public static final int GL_MATRIX13_ARB = 35021;
/*      */   public static final int GL_MATRIX14_ARB = 35022;
/*      */   public static final int GL_MATRIX15_ARB = 35023;
/*      */   public static final int GL_MATRIX16_ARB = 35024;
/*      */   public static final int GL_MATRIX17_ARB = 35025;
/*      */   public static final int GL_MATRIX18_ARB = 35026;
/*      */   public static final int GL_MATRIX19_ARB = 35027;
/*      */   public static final int GL_MATRIX20_ARB = 35028;
/*      */   public static final int GL_MATRIX21_ARB = 35029;
/*      */   public static final int GL_MATRIX22_ARB = 35030;
/*      */   public static final int GL_MATRIX23_ARB = 35031;
/*      */   public static final int GL_MATRIX24_ARB = 35032;
/*      */   public static final int GL_MATRIX25_ARB = 35033;
/*      */   public static final int GL_MATRIX26_ARB = 35034;
/*      */   public static final int GL_MATRIX27_ARB = 35035;
/*      */   public static final int GL_MATRIX28_ARB = 35036;
/*      */   public static final int GL_MATRIX29_ARB = 35037;
/*      */   public static final int GL_MATRIX30_ARB = 35038;
/*      */   public static final int GL_MATRIX31_ARB = 35039;
/*      */   
/*      */   static {
/*  164 */     GL.initialize();
/*      */   }
/*      */   protected ARBVertexProgram() {
/*  167 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps) {
/*  171 */     return Checks.checkFunctions(new long[] { caps.glVertexAttrib1sARB, caps.glVertexAttrib1fARB, caps.glVertexAttrib1dARB, caps.glVertexAttrib2sARB, caps.glVertexAttrib2fARB, caps.glVertexAttrib2dARB, caps.glVertexAttrib3sARB, caps.glVertexAttrib3fARB, caps.glVertexAttrib3dARB, caps.glVertexAttrib4sARB, caps.glVertexAttrib4fARB, caps.glVertexAttrib4dARB, caps.glVertexAttrib4NubARB, caps.glVertexAttrib1svARB, caps.glVertexAttrib1fvARB, caps.glVertexAttrib1dvARB, caps.glVertexAttrib2svARB, caps.glVertexAttrib2fvARB, caps.glVertexAttrib2dvARB, caps.glVertexAttrib3svARB, caps.glVertexAttrib3fvARB, caps.glVertexAttrib3dvARB, caps.glVertexAttrib4fvARB, caps.glVertexAttrib4bvARB, caps.glVertexAttrib4svARB, caps.glVertexAttrib4ivARB, caps.glVertexAttrib4ubvARB, caps.glVertexAttrib4usvARB, caps.glVertexAttrib4uivARB, caps.glVertexAttrib4dvARB, caps.glVertexAttrib4NbvARB, caps.glVertexAttrib4NsvARB, caps.glVertexAttrib4NivARB, caps.glVertexAttrib4NubvARB, caps.glVertexAttrib4NusvARB, caps.glVertexAttrib4NuivARB, caps.glVertexAttribPointerARB, caps.glEnableVertexAttribArrayARB, caps.glDisableVertexAttribArrayARB, caps.glProgramStringARB, caps.glBindProgramARB, caps.glDeleteProgramsARB, caps.glGenProgramsARB, caps.glProgramEnvParameter4dARB, caps.glProgramEnvParameter4dvARB, caps.glProgramEnvParameter4fARB, caps.glProgramEnvParameter4fvARB, caps.glProgramLocalParameter4dARB, caps.glProgramLocalParameter4dvARB, caps.glProgramLocalParameter4fARB, caps.glProgramLocalParameter4fvARB, caps.glGetProgramEnvParameterfvARB, caps.glGetProgramEnvParameterdvARB, caps.glGetProgramLocalParameterfvARB, caps.glGetProgramLocalParameterdvARB, caps.glGetProgramivARB, caps.glGetProgramStringARB, caps.glGetVertexAttribfvARB, caps.glGetVertexAttribdvARB, caps.glGetVertexAttribivARB, caps.glGetVertexAttribPointervARB, caps.glIsProgramARB });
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
/*      */   public static void glVertexAttrib1sARB(@NativeType("GLuint") int index, @NativeType("GLshort") short v0) {
/*  198 */     ARBVertexShader.glVertexAttrib1sARB(index, v0);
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
/*      */   public static void glVertexAttrib1fARB(@NativeType("GLuint") int index, @NativeType("GLfloat") float v0) {
/*  210 */     ARBVertexShader.glVertexAttrib1fARB(index, v0);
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
/*      */   public static void glVertexAttrib1dARB(@NativeType("GLuint") int index, @NativeType("GLdouble") double v0) {
/*  222 */     ARBVertexShader.glVertexAttrib1dARB(index, v0);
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
/*      */   public static void glVertexAttrib2sARB(@NativeType("GLuint") int index, @NativeType("GLshort") short v0, @NativeType("GLshort") short v1) {
/*  235 */     ARBVertexShader.glVertexAttrib2sARB(index, v0, v1);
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
/*      */   public static void glVertexAttrib2fARB(@NativeType("GLuint") int index, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1) {
/*  248 */     ARBVertexShader.glVertexAttrib2fARB(index, v0, v1);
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
/*      */   public static void glVertexAttrib2dARB(@NativeType("GLuint") int index, @NativeType("GLdouble") double v0, @NativeType("GLdouble") double v1) {
/*  261 */     ARBVertexShader.glVertexAttrib2dARB(index, v0, v1);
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
/*      */   public static void glVertexAttrib3sARB(@NativeType("GLuint") int index, @NativeType("GLshort") short v0, @NativeType("GLshort") short v1, @NativeType("GLshort") short v2) {
/*  275 */     ARBVertexShader.glVertexAttrib3sARB(index, v0, v1, v2);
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
/*      */   public static void glVertexAttrib3fARB(@NativeType("GLuint") int index, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2) {
/*  289 */     ARBVertexShader.glVertexAttrib3fARB(index, v0, v1, v2);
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
/*      */   public static void glVertexAttrib3dARB(@NativeType("GLuint") int index, @NativeType("GLdouble") double v0, @NativeType("GLdouble") double v1, @NativeType("GLdouble") double v2) {
/*  303 */     ARBVertexShader.glVertexAttrib3dARB(index, v0, v1, v2);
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
/*      */   public static void glVertexAttrib4sARB(@NativeType("GLuint") int index, @NativeType("GLshort") short v0, @NativeType("GLshort") short v1, @NativeType("GLshort") short v2, @NativeType("GLshort") short v3) {
/*  318 */     ARBVertexShader.glVertexAttrib4sARB(index, v0, v1, v2, v3);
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
/*      */   public static void glVertexAttrib4fARB(@NativeType("GLuint") int index, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2, @NativeType("GLfloat") float v3) {
/*  333 */     ARBVertexShader.glVertexAttrib4fARB(index, v0, v1, v2, v3);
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
/*      */   public static void glVertexAttrib4dARB(@NativeType("GLuint") int index, @NativeType("GLdouble") double v0, @NativeType("GLdouble") double v1, @NativeType("GLdouble") double v2, @NativeType("GLdouble") double v3) {
/*  348 */     ARBVertexShader.glVertexAttrib4dARB(index, v0, v1, v2, v3);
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
/*      */   public static void glVertexAttrib4NubARB(@NativeType("GLuint") int index, @NativeType("GLubyte") byte x, @NativeType("GLubyte") byte y, @NativeType("GLubyte") byte z, @NativeType("GLubyte") byte w) {
/*  363 */     ARBVertexShader.glVertexAttrib4NubARB(index, x, y, z, w);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib1svARB(int index, long v) {
/*  370 */     ARBVertexShader.nglVertexAttrib1svARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  380 */     ARBVertexShader.glVertexAttrib1svARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib1fvARB(int index, long v) {
/*  387 */     ARBVertexShader.nglVertexAttrib1fvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/*  397 */     ARBVertexShader.glVertexAttrib1fvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib1dvARB(int index, long v) {
/*  404 */     ARBVertexShader.nglVertexAttrib1dvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  414 */     ARBVertexShader.glVertexAttrib1dvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib2svARB(int index, long v) {
/*  421 */     ARBVertexShader.nglVertexAttrib2svARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  431 */     ARBVertexShader.glVertexAttrib2svARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib2fvARB(int index, long v) {
/*  438 */     ARBVertexShader.nglVertexAttrib2fvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/*  448 */     ARBVertexShader.glVertexAttrib2fvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib2dvARB(int index, long v) {
/*  455 */     ARBVertexShader.nglVertexAttrib2dvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  465 */     ARBVertexShader.glVertexAttrib2dvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib3svARB(int index, long v) {
/*  472 */     ARBVertexShader.nglVertexAttrib3svARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  482 */     ARBVertexShader.glVertexAttrib3svARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib3fvARB(int index, long v) {
/*  489 */     ARBVertexShader.nglVertexAttrib3fvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/*  499 */     ARBVertexShader.glVertexAttrib3fvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib3dvARB(int index, long v) {
/*  506 */     ARBVertexShader.nglVertexAttrib3dvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  516 */     ARBVertexShader.glVertexAttrib3dvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4fvARB(int index, long v) {
/*  523 */     ARBVertexShader.nglVertexAttrib4fvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/*  533 */     ARBVertexShader.glVertexAttrib4fvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4bvARB(int index, long v) {
/*  540 */     ARBVertexShader.nglVertexAttrib4bvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4bvARB(@NativeType("GLuint") int index, @NativeType("GLbyte const *") ByteBuffer v) {
/*  550 */     ARBVertexShader.glVertexAttrib4bvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4svARB(int index, long v) {
/*  557 */     ARBVertexShader.nglVertexAttrib4svARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  567 */     ARBVertexShader.glVertexAttrib4svARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4ivARB(int index, long v) {
/*  574 */     ARBVertexShader.nglVertexAttrib4ivARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4ivARB(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/*  584 */     ARBVertexShader.glVertexAttrib4ivARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4ubvARB(int index, long v) {
/*  591 */     ARBVertexShader.nglVertexAttrib4ubvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4ubvARB(@NativeType("GLuint") int index, @NativeType("GLubyte const *") ByteBuffer v) {
/*  601 */     ARBVertexShader.glVertexAttrib4ubvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4usvARB(int index, long v) {
/*  608 */     ARBVertexShader.nglVertexAttrib4usvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4usvARB(@NativeType("GLuint") int index, @NativeType("GLushort const *") ShortBuffer v) {
/*  618 */     ARBVertexShader.glVertexAttrib4usvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4uivARB(int index, long v) {
/*  625 */     ARBVertexShader.nglVertexAttrib4uivARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4uivARB(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/*  635 */     ARBVertexShader.glVertexAttrib4uivARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4dvARB(int index, long v) {
/*  642 */     ARBVertexShader.nglVertexAttrib4dvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  652 */     ARBVertexShader.glVertexAttrib4dvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4NbvARB(int index, long v) {
/*  659 */     ARBVertexShader.nglVertexAttrib4NbvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NbvARB(@NativeType("GLuint") int index, @NativeType("GLbyte const *") ByteBuffer v) {
/*  669 */     ARBVertexShader.glVertexAttrib4NbvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4NsvARB(int index, long v) {
/*  676 */     ARBVertexShader.nglVertexAttrib4NsvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NsvARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/*  686 */     ARBVertexShader.glVertexAttrib4NsvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4NivARB(int index, long v) {
/*  693 */     ARBVertexShader.nglVertexAttrib4NivARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NivARB(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/*  703 */     ARBVertexShader.glVertexAttrib4NivARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4NubvARB(int index, long v) {
/*  710 */     ARBVertexShader.nglVertexAttrib4NubvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NubvARB(@NativeType("GLuint") int index, @NativeType("GLubyte const *") ByteBuffer v) {
/*  720 */     ARBVertexShader.glVertexAttrib4NubvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4NusvARB(int index, long v) {
/*  727 */     ARBVertexShader.nglVertexAttrib4NusvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NusvARB(@NativeType("GLuint") int index, @NativeType("GLushort const *") ShortBuffer v) {
/*  737 */     ARBVertexShader.glVertexAttrib4NusvARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttrib4NuivARB(int index, long v) {
/*  744 */     ARBVertexShader.nglVertexAttrib4NuivARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NuivARB(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/*  754 */     ARBVertexShader.glVertexAttrib4NuivARB(index, v);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglVertexAttribPointerARB(int index, int size, int type, boolean normalized, int stride, long pointer) {
/*  761 */     ARBVertexShader.nglVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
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
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  777 */     ARBVertexShader.glVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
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
/*  793 */     ARBVertexShader.glVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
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
/*  809 */     ARBVertexShader.glVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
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
/*  825 */     ARBVertexShader.glVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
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
/*  841 */     ARBVertexShader.glVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glEnableVertexAttribArrayARB(@NativeType("GLuint") int index) {
/*  852 */     ARBVertexShader.glEnableVertexAttribArrayARB(index);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDisableVertexAttribArrayARB(@NativeType("GLuint") int index) {
/*  863 */     ARBVertexShader.glDisableVertexAttribArrayARB(index);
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
/*      */   public static void glProgramStringARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer string) {
/*  894 */     nglProgramStringARB(target, format, string.remaining(), MemoryUtil.memAddress(string));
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
/*      */   public static void glDeleteProgramsARB(@NativeType("GLuint const *") IntBuffer programs) {
/*  924 */     nglDeleteProgramsARB(programs.remaining(), MemoryUtil.memAddress(programs));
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
/*      */   public static void glGenProgramsARB(@NativeType("GLuint *") IntBuffer programs) {
/*  943 */     nglGenProgramsARB(programs.remaining(), MemoryUtil.memAddress(programs));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGenProgramsARB() {
/*  952 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  954 */       IntBuffer programs = stack.callocInt(1);
/*  955 */       nglGenProgramsARB(1, MemoryUtil.memAddress(programs));
/*  956 */       return programs.get(0);
/*      */     } finally {
/*  958 */       stack.setPointer(stackPointer);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramEnvParameter4dvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer params) {
/*  989 */     if (Checks.CHECKS) {
/*  990 */       Checks.check(params, 4);
/*      */     }
/*  992 */     nglProgramEnvParameter4dvARB(target, index, MemoryUtil.memAddress(params));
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
/*      */   public static void glProgramEnvParameter4fvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer params) {
/* 1022 */     if (Checks.CHECKS) {
/* 1023 */       Checks.check(params, 4);
/*      */     }
/* 1025 */     nglProgramEnvParameter4fvARB(target, index, MemoryUtil.memAddress(params));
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
/*      */   public static void glProgramLocalParameter4dvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer params) {
/* 1055 */     if (Checks.CHECKS) {
/* 1056 */       Checks.check(params, 4);
/*      */     }
/* 1058 */     nglProgramLocalParameter4dvARB(target, index, MemoryUtil.memAddress(params));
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
/*      */   public static void glProgramLocalParameter4fvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer params) {
/* 1088 */     if (Checks.CHECKS) {
/* 1089 */       Checks.check(params, 4);
/*      */     }
/* 1091 */     nglProgramLocalParameter4fvARB(target, index, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetProgramEnvParameterfvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") FloatBuffer params) {
/* 1108 */     if (Checks.CHECKS) {
/* 1109 */       Checks.check(params, 4);
/*      */     }
/* 1111 */     nglGetProgramEnvParameterfvARB(target, index, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetProgramEnvParameterdvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") DoubleBuffer params) {
/* 1127 */     if (Checks.CHECKS) {
/* 1128 */       Checks.check(params, 4);
/*      */     }
/* 1130 */     nglGetProgramEnvParameterdvARB(target, index, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetProgramLocalParameterfvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") FloatBuffer params) {
/* 1147 */     if (Checks.CHECKS) {
/* 1148 */       Checks.check(params, 4);
/*      */     }
/* 1150 */     nglGetProgramLocalParameterfvARB(target, index, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetProgramLocalParameterdvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") DoubleBuffer params) {
/* 1166 */     if (Checks.CHECKS) {
/* 1167 */       Checks.check(params, 4);
/*      */     }
/* 1169 */     nglGetProgramLocalParameterdvARB(target, index, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetProgramivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1186 */     if (Checks.CHECKS) {
/* 1187 */       Checks.check(params, 1);
/*      */     }
/* 1189 */     nglGetProgramivARB(target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetProgramiARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 1201 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1203 */       IntBuffer params = stack.callocInt(1);
/* 1204 */       nglGetProgramivARB(target, pname, MemoryUtil.memAddress(params));
/* 1205 */       return params.get(0);
/*      */     } finally {
/* 1207 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetProgramStringARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("void *") ByteBuffer string) {
/* 1227 */     if (Checks.CHECKS && 
/* 1228 */       Checks.DEBUG) {
/* 1229 */       Checks.check(string, glGetProgramiARB(target, 34343));
/*      */     }
/*      */     
/* 1232 */     nglGetProgramStringARB(target, pname, MemoryUtil.memAddress(string));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetVertexAttribfvARB(int index, int pname, long params) {
/* 1239 */     ARBVertexShader.nglGetVertexAttribfvARB(index, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribfvARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/* 1250 */     ARBVertexShader.glGetVertexAttribfvARB(index, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetVertexAttribdvARB(int index, int pname, long params) {
/* 1257 */     ARBVertexShader.nglGetVertexAttribdvARB(index, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribdvARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer params) {
/* 1268 */     ARBVertexShader.glGetVertexAttribdvARB(index, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetVertexAttribivARB(int index, int pname, long params) {
/* 1275 */     ARBVertexShader.nglGetVertexAttribivARB(index, pname, params);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribivARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1286 */     ARBVertexShader.glGetVertexAttribivARB(index, pname, params);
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
/* 1297 */     return ARBVertexShader.glGetVertexAttribiARB(index, pname);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetVertexAttribPointervARB(int index, int pname, long pointer) {
/* 1304 */     ARBVertexShader.nglGetVertexAttribPointervARB(index, pname, pointer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribPointervARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer pointer) {
/* 1315 */     ARBVertexShader.glGetVertexAttribPointervARB(index, pname, pointer);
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
/* 1326 */     return ARBVertexShader.glGetVertexAttribPointerARB(index, pname);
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
/*      */   public static void glVertexAttrib1svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1343 */     ARBVertexShader.glVertexAttrib1svARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 1348 */     ARBVertexShader.glVertexAttrib1fvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 1353 */     ARBVertexShader.glVertexAttrib1dvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1358 */     ARBVertexShader.glVertexAttrib2svARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 1363 */     ARBVertexShader.glVertexAttrib2fvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 1368 */     ARBVertexShader.glVertexAttrib2dvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1373 */     ARBVertexShader.glVertexAttrib3svARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 1378 */     ARBVertexShader.glVertexAttrib3fvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 1383 */     ARBVertexShader.glVertexAttrib3dvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4fvARB(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 1388 */     ARBVertexShader.glVertexAttrib4fvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4svARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1393 */     ARBVertexShader.glVertexAttrib4svARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4ivARB(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 1398 */     ARBVertexShader.glVertexAttrib4ivARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4usvARB(@NativeType("GLuint") int index, @NativeType("GLushort const *") short[] v) {
/* 1403 */     ARBVertexShader.glVertexAttrib4usvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4uivARB(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 1408 */     ARBVertexShader.glVertexAttrib4uivARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4dvARB(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 1413 */     ARBVertexShader.glVertexAttrib4dvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NsvARB(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 1418 */     ARBVertexShader.glVertexAttrib4NsvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NivARB(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 1423 */     ARBVertexShader.glVertexAttrib4NivARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NusvARB(@NativeType("GLuint") int index, @NativeType("GLushort const *") short[] v) {
/* 1428 */     ARBVertexShader.glVertexAttrib4NusvARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4NuivARB(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 1433 */     ARBVertexShader.glVertexAttrib4NuivARB(index, v);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") short[] pointer) {
/* 1438 */     ARBVertexShader.glVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") int[] pointer) {
/* 1443 */     ARBVertexShader.glVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glVertexAttribPointerARB(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") float[] pointer) {
/* 1448 */     ARBVertexShader.glVertexAttribPointerARB(index, size, type, normalized, stride, pointer);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glDeleteProgramsARB(@NativeType("GLuint const *") int[] programs) {
/* 1453 */     long __functionAddress = (GL.getICD()).glDeleteProgramsARB;
/* 1454 */     if (Checks.CHECKS) {
/* 1455 */       Checks.check(__functionAddress);
/*      */     }
/* 1457 */     JNI.callPV(programs.length, programs, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGenProgramsARB(@NativeType("GLuint *") int[] programs) {
/* 1462 */     long __functionAddress = (GL.getICD()).glGenProgramsARB;
/* 1463 */     if (Checks.CHECKS) {
/* 1464 */       Checks.check(__functionAddress);
/*      */     }
/* 1466 */     JNI.callPV(programs.length, programs, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramEnvParameter4dvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] params) {
/* 1471 */     long __functionAddress = (GL.getICD()).glProgramEnvParameter4dvARB;
/* 1472 */     if (Checks.CHECKS) {
/* 1473 */       Checks.check(__functionAddress);
/* 1474 */       Checks.check(params, 4);
/*      */     } 
/* 1476 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramEnvParameter4fvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] params) {
/* 1481 */     long __functionAddress = (GL.getICD()).glProgramEnvParameter4fvARB;
/* 1482 */     if (Checks.CHECKS) {
/* 1483 */       Checks.check(__functionAddress);
/* 1484 */       Checks.check(params, 4);
/*      */     } 
/* 1486 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramLocalParameter4dvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] params) {
/* 1491 */     long __functionAddress = (GL.getICD()).glProgramLocalParameter4dvARB;
/* 1492 */     if (Checks.CHECKS) {
/* 1493 */       Checks.check(__functionAddress);
/* 1494 */       Checks.check(params, 4);
/*      */     } 
/* 1496 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramLocalParameter4fvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] params) {
/* 1501 */     long __functionAddress = (GL.getICD()).glProgramLocalParameter4fvARB;
/* 1502 */     if (Checks.CHECKS) {
/* 1503 */       Checks.check(__functionAddress);
/* 1504 */       Checks.check(params, 4);
/*      */     } 
/* 1506 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetProgramEnvParameterfvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") float[] params) {
/* 1511 */     long __functionAddress = (GL.getICD()).glGetProgramEnvParameterfvARB;
/* 1512 */     if (Checks.CHECKS) {
/* 1513 */       Checks.check(__functionAddress);
/* 1514 */       Checks.check(params, 4);
/*      */     } 
/* 1516 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetProgramEnvParameterdvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") double[] params) {
/* 1521 */     long __functionAddress = (GL.getICD()).glGetProgramEnvParameterdvARB;
/* 1522 */     if (Checks.CHECKS) {
/* 1523 */       Checks.check(__functionAddress);
/* 1524 */       Checks.check(params, 4);
/*      */     } 
/* 1526 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetProgramLocalParameterfvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") float[] params) {
/* 1531 */     long __functionAddress = (GL.getICD()).glGetProgramLocalParameterfvARB;
/* 1532 */     if (Checks.CHECKS) {
/* 1533 */       Checks.check(__functionAddress);
/* 1534 */       Checks.check(params, 4);
/*      */     } 
/* 1536 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetProgramLocalParameterdvARB(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") double[] params) {
/* 1541 */     long __functionAddress = (GL.getICD()).glGetProgramLocalParameterdvARB;
/* 1542 */     if (Checks.CHECKS) {
/* 1543 */       Checks.check(__functionAddress);
/* 1544 */       Checks.check(params, 4);
/*      */     } 
/* 1546 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetProgramivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1551 */     long __functionAddress = (GL.getICD()).glGetProgramivARB;
/* 1552 */     if (Checks.CHECKS) {
/* 1553 */       Checks.check(__functionAddress);
/* 1554 */       Checks.check(params, 1);
/*      */     } 
/* 1556 */     JNI.callPV(target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribfvARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 1561 */     ARBVertexShader.glGetVertexAttribfvARB(index, pname, params);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribdvARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] params) {
/* 1566 */     ARBVertexShader.glGetVertexAttribdvARB(index, pname, params);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribivARB(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1571 */     ARBVertexShader.glGetVertexAttribivARB(index, pname, params);
/*      */   }
/*      */   
/*      */   public static native void nglProgramStringARB(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glBindProgramARB(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglDeleteProgramsARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGenProgramsARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glProgramEnvParameter4dARB(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*      */   
/*      */   public static native void nglProgramEnvParameter4dvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glProgramEnvParameter4fARB(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void nglProgramEnvParameter4fvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glProgramLocalParameter4dARB(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*      */   
/*      */   public static native void nglProgramLocalParameter4dvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glProgramLocalParameter4fARB(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void nglProgramLocalParameter4fvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramEnvParameterfvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramEnvParameterdvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramLocalParameterfvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramLocalParameterdvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramStringARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsProgramARB(@NativeType("GLuint") int paramInt);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBVertexProgram.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */