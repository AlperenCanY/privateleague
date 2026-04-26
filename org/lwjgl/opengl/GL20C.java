/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.APIUtil;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class GL20C
/*      */   extends GL15C
/*      */ {
/*      */   public static final int GL_SHADING_LANGUAGE_VERSION = 35724;
/*      */   public static final int GL_CURRENT_PROGRAM = 35725;
/*      */   public static final int GL_SHADER_TYPE = 35663;
/*      */   public static final int GL_DELETE_STATUS = 35712;
/*      */   public static final int GL_COMPILE_STATUS = 35713;
/*      */   public static final int GL_LINK_STATUS = 35714;
/*      */   public static final int GL_VALIDATE_STATUS = 35715;
/*      */   public static final int GL_INFO_LOG_LENGTH = 35716;
/*      */   public static final int GL_ATTACHED_SHADERS = 35717;
/*      */   public static final int GL_ACTIVE_UNIFORMS = 35718;
/*      */   public static final int GL_ACTIVE_UNIFORM_MAX_LENGTH = 35719;
/*      */   public static final int GL_ACTIVE_ATTRIBUTES = 35721;
/*      */   public static final int GL_ACTIVE_ATTRIBUTE_MAX_LENGTH = 35722;
/*      */   public static final int GL_SHADER_SOURCE_LENGTH = 35720;
/*      */   public static final int GL_FLOAT_VEC2 = 35664;
/*      */   public static final int GL_FLOAT_VEC3 = 35665;
/*      */   public static final int GL_FLOAT_VEC4 = 35666;
/*      */   public static final int GL_INT_VEC2 = 35667;
/*      */   public static final int GL_INT_VEC3 = 35668;
/*      */   public static final int GL_INT_VEC4 = 35669;
/*      */   public static final int GL_BOOL = 35670;
/*      */   public static final int GL_BOOL_VEC2 = 35671;
/*      */   public static final int GL_BOOL_VEC3 = 35672;
/*      */   public static final int GL_BOOL_VEC4 = 35673;
/*      */   public static final int GL_FLOAT_MAT2 = 35674;
/*      */   public static final int GL_FLOAT_MAT3 = 35675;
/*      */   public static final int GL_FLOAT_MAT4 = 35676;
/*      */   public static final int GL_SAMPLER_1D = 35677;
/*      */   public static final int GL_SAMPLER_2D = 35678;
/*      */   public static final int GL_SAMPLER_3D = 35679;
/*      */   public static final int GL_SAMPLER_CUBE = 35680;
/*      */   public static final int GL_SAMPLER_1D_SHADOW = 35681;
/*      */   public static final int GL_SAMPLER_2D_SHADOW = 35682;
/*      */   public static final int GL_VERTEX_SHADER = 35633;
/*      */   public static final int GL_MAX_VERTEX_UNIFORM_COMPONENTS = 35658;
/*      */   public static final int GL_MAX_VARYING_FLOATS = 35659;
/*      */   public static final int GL_MAX_VERTEX_ATTRIBS = 34921;
/*      */   public static final int GL_MAX_TEXTURE_IMAGE_UNITS = 34930;
/*      */   public static final int GL_MAX_VERTEX_TEXTURE_IMAGE_UNITS = 35660;
/*      */   public static final int GL_MAX_COMBINED_TEXTURE_IMAGE_UNITS = 35661;
/*      */   public static final int GL_VERTEX_PROGRAM_POINT_SIZE = 34370;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_ENABLED = 34338;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_SIZE = 34339;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_STRIDE = 34340;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_TYPE = 34341;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_NORMALIZED = 34922;
/*      */   public static final int GL_CURRENT_VERTEX_ATTRIB = 34342;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_POINTER = 34373;
/*      */   public static final int GL_FRAGMENT_SHADER = 35632;
/*      */   public static final int GL_MAX_FRAGMENT_UNIFORM_COMPONENTS = 35657;
/*      */   public static final int GL_FRAGMENT_SHADER_DERIVATIVE_HINT = 35723;
/*      */   public static final int GL_MAX_DRAW_BUFFERS = 34852;
/*      */   public static final int GL_DRAW_BUFFER0 = 34853;
/*      */   public static final int GL_DRAW_BUFFER1 = 34854;
/*      */   public static final int GL_DRAW_BUFFER2 = 34855;
/*      */   public static final int GL_DRAW_BUFFER3 = 34856;
/*      */   public static final int GL_DRAW_BUFFER4 = 34857;
/*      */   public static final int GL_DRAW_BUFFER5 = 34858;
/*      */   public static final int GL_DRAW_BUFFER6 = 34859;
/*      */   public static final int GL_DRAW_BUFFER7 = 34860;
/*      */   public static final int GL_DRAW_BUFFER8 = 34861;
/*      */   public static final int GL_DRAW_BUFFER9 = 34862;
/*      */   public static final int GL_DRAW_BUFFER10 = 34863;
/*      */   public static final int GL_DRAW_BUFFER11 = 34864;
/*      */   public static final int GL_DRAW_BUFFER12 = 34865;
/*      */   public static final int GL_DRAW_BUFFER13 = 34866;
/*      */   public static final int GL_DRAW_BUFFER14 = 34867;
/*      */   public static final int GL_DRAW_BUFFER15 = 34868;
/*      */   public static final int GL_POINT_SPRITE_COORD_ORIGIN = 36000;
/*      */   public static final int GL_LOWER_LEFT = 36001;
/*      */   public static final int GL_UPPER_LEFT = 36002;
/*      */   public static final int GL_BLEND_EQUATION_RGB = 32777;
/*      */   public static final int GL_BLEND_EQUATION_ALPHA = 34877;
/*      */   public static final int GL_STENCIL_BACK_FUNC = 34816;
/*      */   public static final int GL_STENCIL_BACK_FAIL = 34817;
/*      */   public static final int GL_STENCIL_BACK_PASS_DEPTH_FAIL = 34818;
/*      */   public static final int GL_STENCIL_BACK_PASS_DEPTH_PASS = 34819;
/*      */   public static final int GL_STENCIL_BACK_REF = 36003;
/*      */   public static final int GL_STENCIL_BACK_VALUE_MASK = 36004;
/*      */   public static final int GL_STENCIL_BACK_WRITEMASK = 36005;
/*      */   
/*      */   static {
/*  163 */     GL.initialize();
/*      */   }
/*      */   protected GL20C() {
/*  166 */     throw new UnsupportedOperationException();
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
/*      */   public static void glShaderSource(@NativeType("GLuint") int shader, @NativeType("GLchar const **") PointerBuffer strings, @Nullable @NativeType("GLint const *") IntBuffer length) {
/*  298 */     if (Checks.CHECKS) {
/*  299 */       Checks.checkSafe(length, strings.remaining());
/*      */     }
/*  301 */     nglShaderSource(shader, strings.remaining(), MemoryUtil.memAddress((CustomBuffer)strings), MemoryUtil.memAddressSafe(length));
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
/*      */   public static void glShaderSource(@NativeType("GLuint") int shader, @NativeType("GLchar const **") CharSequence... strings) {
/*  318 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  320 */       long stringsAddress = APIUtil.apiArrayi(stack, MemoryUtil::memUTF8, strings);
/*  321 */       nglShaderSource(shader, strings.length, stringsAddress, stringsAddress - (strings.length << 2));
/*  322 */       APIUtil.apiArrayFree(stringsAddress, strings.length);
/*      */     } finally {
/*  324 */       stack.setPointer(stackPointer);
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
/*      */   public static void glShaderSource(@NativeType("GLuint") int shader, @NativeType("GLchar const **") CharSequence string) {
/*  341 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  343 */       long stringsAddress = APIUtil.apiArrayi(stack, MemoryUtil::memUTF8, new CharSequence[] { string });
/*  344 */       nglShaderSource(shader, 1, stringsAddress, stringsAddress - 4L);
/*  345 */       APIUtil.apiArrayFree(stringsAddress, 1);
/*      */     } finally {
/*  347 */       stack.setPointer(stackPointer);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform1fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/*  521 */     nglUniform1fv(location, value.remaining(), MemoryUtil.memAddress(value));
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
/*      */   public static void glUniform2fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/*  542 */     nglUniform2fv(location, value.remaining() >> 1, MemoryUtil.memAddress(value));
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
/*      */   public static void glUniform3fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/*  563 */     nglUniform3fv(location, value.remaining() / 3, MemoryUtil.memAddress(value));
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
/*      */   public static void glUniform4fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/*  584 */     nglUniform4fv(location, value.remaining() >> 2, MemoryUtil.memAddress(value));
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
/*      */   public static void glUniform1iv(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/*  605 */     nglUniform1iv(location, value.remaining(), MemoryUtil.memAddress(value));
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
/*      */   public static void glUniform2iv(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/*  626 */     nglUniform2iv(location, value.remaining() >> 1, MemoryUtil.memAddress(value));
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
/*      */   public static void glUniform3iv(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/*  647 */     nglUniform3iv(location, value.remaining() / 3, MemoryUtil.memAddress(value));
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
/*      */   public static void glUniform4iv(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/*  668 */     nglUniform4iv(location, value.remaining() >> 2, MemoryUtil.memAddress(value));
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
/*      */   public static void glUniformMatrix2fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/*  690 */     nglUniformMatrix2fv(location, value.remaining() >> 2, transpose, MemoryUtil.memAddress(value));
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
/*      */   public static void glUniformMatrix3fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/*  712 */     nglUniformMatrix3fv(location, value.remaining() / 9, transpose, MemoryUtil.memAddress(value));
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
/*      */   public static void glUniformMatrix4fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/*  734 */     nglUniformMatrix4fv(location, value.remaining() >> 4, transpose, MemoryUtil.memAddress(value));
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
/*      */   public static void glGetShaderiv(@NativeType("GLuint") int shader, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  752 */     if (Checks.CHECKS) {
/*  753 */       Checks.check(params, 1);
/*      */     }
/*  755 */     nglGetShaderiv(shader, pname, MemoryUtil.memAddress(params));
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
/*      */   public static int glGetShaderi(@NativeType("GLuint") int shader, @NativeType("GLenum") int pname) {
/*  768 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  770 */       IntBuffer params = stack.callocInt(1);
/*  771 */       nglGetShaderiv(shader, pname, MemoryUtil.memAddress(params));
/*  772 */       return params.get(0);
/*      */     } finally {
/*  774 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetProgramiv(@NativeType("GLuint") int program, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  793 */     if (Checks.CHECKS) {
/*  794 */       Checks.check(params, 1);
/*      */     }
/*  796 */     nglGetProgramiv(program, pname, MemoryUtil.memAddress(params));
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
/*      */   public static int glGetProgrami(@NativeType("GLuint") int program, @NativeType("GLenum") int pname) {
/*  809 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  811 */       IntBuffer params = stack.callocInt(1);
/*  812 */       nglGetProgramiv(program, pname, MemoryUtil.memAddress(params));
/*  813 */       return params.get(0);
/*      */     } finally {
/*  815 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetShaderInfoLog(@NativeType("GLuint") int shader, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer infoLog) {
/*  838 */     if (Checks.CHECKS) {
/*  839 */       Checks.checkSafe(length, 1);
/*      */     }
/*  841 */     nglGetShaderInfoLog(shader, infoLog.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(infoLog));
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
/*      */   public static String glGetShaderInfoLog(@NativeType("GLuint") int shader, @NativeType("GLsizei") int maxLength) {
/*  854 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*  855 */     ByteBuffer infoLog = MemoryUtil.memAlloc(maxLength);
/*      */     try {
/*  857 */       IntBuffer length = stack.ints(0);
/*  858 */       nglGetShaderInfoLog(shader, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(infoLog));
/*  859 */       return MemoryUtil.memUTF8(infoLog, length.get(0));
/*      */     } finally {
/*  861 */       MemoryUtil.memFree(infoLog);
/*  862 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetShaderInfoLog(@NativeType("GLuint") int shader) {
/*  875 */     return glGetShaderInfoLog(shader, glGetShaderi(shader, 35716));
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
/*      */   public static void glGetProgramInfoLog(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer infoLog) {
/*  897 */     if (Checks.CHECKS) {
/*  898 */       Checks.checkSafe(length, 1);
/*      */     }
/*  900 */     nglGetProgramInfoLog(program, infoLog.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(infoLog));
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
/*      */   public static String glGetProgramInfoLog(@NativeType("GLuint") int program, @NativeType("GLsizei") int maxLength) {
/*  913 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*  914 */     ByteBuffer infoLog = MemoryUtil.memAlloc(maxLength);
/*      */     try {
/*  916 */       IntBuffer length = stack.ints(0);
/*  917 */       nglGetProgramInfoLog(program, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(infoLog));
/*  918 */       return MemoryUtil.memUTF8(infoLog, length.get(0));
/*      */     } finally {
/*  920 */       MemoryUtil.memFree(infoLog);
/*  921 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetProgramInfoLog(@NativeType("GLuint") int program) {
/*  934 */     return glGetProgramInfoLog(program, glGetProgrami(program, 35716));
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
/*      */   public static void glGetAttachedShaders(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") IntBuffer count, @NativeType("GLuint *") IntBuffer shaders) {
/*  956 */     if (Checks.CHECKS) {
/*  957 */       Checks.checkSafe(count, 1);
/*      */     }
/*  959 */     nglGetAttachedShaders(program, shaders.remaining(), MemoryUtil.memAddressSafe(count), MemoryUtil.memAddress(shaders));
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
/*      */   @NativeType("GLint")
/*      */   public static int glGetUniformLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer name) {
/*  977 */     if (Checks.CHECKS) {
/*  978 */       Checks.checkNT1(name);
/*      */     }
/*  980 */     return nglGetUniformLocation(program, MemoryUtil.memAddress(name));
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
/*      */   public static int glGetUniformLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") CharSequence name) {
/*  993 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  995 */       stack.nASCII(name, true);
/*  996 */       long nameEncoded = stack.getPointerAddress();
/*  997 */       return nglGetUniformLocation(program, nameEncoded);
/*      */     } finally {
/*  999 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetActiveUniform(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type, @NativeType("GLchar *") ByteBuffer name) {
/* 1025 */     if (Checks.CHECKS) {
/* 1026 */       Checks.checkSafe(length, 1);
/* 1027 */       Checks.check(size, 1);
/* 1028 */       Checks.check(type, 1);
/*      */     } 
/* 1030 */     nglGetActiveUniform(program, index, name.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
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
/*      */   @NativeType("void")
/*      */   public static String glGetActiveUniform(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLsizei") int maxLength, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/* 1046 */     if (Checks.CHECKS) {
/* 1047 */       Checks.check(size, 1);
/* 1048 */       Checks.check(type, 1);
/*      */     } 
/* 1050 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1052 */       IntBuffer length = stack.ints(0);
/* 1053 */       ByteBuffer name = stack.malloc(maxLength);
/* 1054 */       nglGetActiveUniform(program, index, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
/* 1055 */       return MemoryUtil.memASCII(name, length.get(0));
/*      */     } finally {
/* 1057 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetActiveUniform(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/* 1073 */     return glGetActiveUniform(program, index, glGetProgrami(program, 35719), size, type);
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
/*      */   public static void glGetUniformfv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat *") FloatBuffer params) {
/* 1091 */     if (Checks.CHECKS) {
/* 1092 */       Checks.check(params, 1);
/*      */     }
/* 1094 */     nglGetUniformfv(program, location, MemoryUtil.memAddress(params));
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
/*      */   public static float glGetUniformf(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 1107 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1109 */       FloatBuffer params = stack.callocFloat(1);
/* 1110 */       nglGetUniformfv(program, location, MemoryUtil.memAddress(params));
/* 1111 */       return params.get(0);
/*      */     } finally {
/* 1113 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetUniformiv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint *") IntBuffer params) {
/* 1132 */     if (Checks.CHECKS) {
/* 1133 */       Checks.check(params, 1);
/*      */     }
/* 1135 */     nglGetUniformiv(program, location, MemoryUtil.memAddress(params));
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
/*      */   public static int glGetUniformi(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/* 1148 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1150 */       IntBuffer params = stack.callocInt(1);
/* 1151 */       nglGetUniformiv(program, location, MemoryUtil.memAddress(params));
/* 1152 */       return params.get(0);
/*      */     } finally {
/* 1154 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetShaderSource(@NativeType("GLuint") int shader, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer source) {
/* 1177 */     if (Checks.CHECKS) {
/* 1178 */       Checks.checkSafe(length, 1);
/*      */     }
/* 1180 */     nglGetShaderSource(shader, source.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(source));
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
/*      */   public static String glGetShaderSource(@NativeType("GLuint") int shader, @NativeType("GLsizei") int maxLength) {
/* 1193 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 1194 */     ByteBuffer source = MemoryUtil.memAlloc(maxLength);
/*      */     try {
/* 1196 */       IntBuffer length = stack.ints(0);
/* 1197 */       nglGetShaderSource(shader, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(source));
/* 1198 */       return MemoryUtil.memUTF8(source, length.get(0));
/*      */     } finally {
/* 1200 */       MemoryUtil.memFree(source);
/* 1201 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetShaderSource(@NativeType("GLuint") int shader) {
/* 1214 */     return glGetShaderSource(shader, glGetShaderi(shader, 35720));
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/* 1408 */     if (Checks.CHECKS) {
/* 1409 */       Checks.check(v, 1);
/*      */     }
/* 1411 */     nglVertexAttrib1fv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib1sv(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/* 1428 */     if (Checks.CHECKS) {
/* 1429 */       Checks.check(v, 1);
/*      */     }
/* 1431 */     nglVertexAttrib1sv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib1dv(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 1448 */     if (Checks.CHECKS) {
/* 1449 */       Checks.check(v, 1);
/*      */     }
/* 1451 */     nglVertexAttrib1dv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib2fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/* 1468 */     if (Checks.CHECKS) {
/* 1469 */       Checks.check(v, 2);
/*      */     }
/* 1471 */     nglVertexAttrib2fv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib2sv(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/* 1488 */     if (Checks.CHECKS) {
/* 1489 */       Checks.check(v, 2);
/*      */     }
/* 1491 */     nglVertexAttrib2sv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib2dv(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 1508 */     if (Checks.CHECKS) {
/* 1509 */       Checks.check(v, 2);
/*      */     }
/* 1511 */     nglVertexAttrib2dv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib3fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/* 1528 */     if (Checks.CHECKS) {
/* 1529 */       Checks.check(v, 3);
/*      */     }
/* 1531 */     nglVertexAttrib3fv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib3sv(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/* 1548 */     if (Checks.CHECKS) {
/* 1549 */       Checks.check(v, 3);
/*      */     }
/* 1551 */     nglVertexAttrib3sv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib3dv(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 1568 */     if (Checks.CHECKS) {
/* 1569 */       Checks.check(v, 3);
/*      */     }
/* 1571 */     nglVertexAttrib3dv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer v) {
/* 1588 */     if (Checks.CHECKS) {
/* 1589 */       Checks.check(v, 4);
/*      */     }
/* 1591 */     nglVertexAttrib4fv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4sv(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/* 1608 */     if (Checks.CHECKS) {
/* 1609 */       Checks.check(v, 4);
/*      */     }
/* 1611 */     nglVertexAttrib4sv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4dv(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 1628 */     if (Checks.CHECKS) {
/* 1629 */       Checks.check(v, 4);
/*      */     }
/* 1631 */     nglVertexAttrib4dv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4iv(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/* 1648 */     if (Checks.CHECKS) {
/* 1649 */       Checks.check(v, 4);
/*      */     }
/* 1651 */     nglVertexAttrib4iv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4bv(@NativeType("GLuint") int index, @NativeType("GLbyte const *") ByteBuffer v) {
/* 1668 */     if (Checks.CHECKS) {
/* 1669 */       Checks.check(v, 4);
/*      */     }
/* 1671 */     nglVertexAttrib4bv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4ubv(@NativeType("GLuint") int index, @NativeType("GLubyte const *") ByteBuffer v) {
/* 1688 */     if (Checks.CHECKS) {
/* 1689 */       Checks.check(v, 4);
/*      */     }
/* 1691 */     nglVertexAttrib4ubv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4usv(@NativeType("GLuint") int index, @NativeType("GLushort const *") ShortBuffer v) {
/* 1708 */     if (Checks.CHECKS) {
/* 1709 */       Checks.check(v, 4);
/*      */     }
/* 1711 */     nglVertexAttrib4usv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4uiv(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/* 1728 */     if (Checks.CHECKS) {
/* 1729 */       Checks.check(v, 4);
/*      */     }
/* 1731 */     nglVertexAttrib4uiv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4Nbv(@NativeType("GLuint") int index, @NativeType("GLbyte const *") ByteBuffer v) {
/* 1748 */     if (Checks.CHECKS) {
/* 1749 */       Checks.check(v, 4);
/*      */     }
/* 1751 */     nglVertexAttrib4Nbv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4Nsv(@NativeType("GLuint") int index, @NativeType("GLshort const *") ShortBuffer v) {
/* 1768 */     if (Checks.CHECKS) {
/* 1769 */       Checks.check(v, 4);
/*      */     }
/* 1771 */     nglVertexAttrib4Nsv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4Niv(@NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer v) {
/* 1788 */     if (Checks.CHECKS) {
/* 1789 */       Checks.check(v, 4);
/*      */     }
/* 1791 */     nglVertexAttrib4Niv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4Nubv(@NativeType("GLuint") int index, @NativeType("GLubyte const *") ByteBuffer v) {
/* 1808 */     if (Checks.CHECKS) {
/* 1809 */       Checks.check(v, 4);
/*      */     }
/* 1811 */     nglVertexAttrib4Nubv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4Nusv(@NativeType("GLuint") int index, @NativeType("GLushort const *") ShortBuffer v) {
/* 1828 */     if (Checks.CHECKS) {
/* 1829 */       Checks.check(v, 4);
/*      */     }
/* 1831 */     nglVertexAttrib4Nusv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttrib4Nuiv(@NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer v) {
/* 1848 */     if (Checks.CHECKS) {
/* 1849 */       Checks.check(v, 4);
/*      */     }
/* 1851 */     nglVertexAttrib4Nuiv(index, MemoryUtil.memAddress(v));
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
/*      */   public static void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/* 1874 */     nglVertexAttribPointer(index, size, type, normalized, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/* 1892 */     nglVertexAttribPointer(index, size, type, normalized, stride, pointer);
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
/*      */   public static void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/* 1910 */     nglVertexAttribPointer(index, size, type, normalized, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/* 1928 */     nglVertexAttribPointer(index, size, type, normalized, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/* 1946 */     nglVertexAttribPointer(index, size, type, normalized, stride, MemoryUtil.memAddress(pointer));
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
/*      */   public static void glBindAttribLocation(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLchar const *") ByteBuffer name) {
/* 1986 */     if (Checks.CHECKS) {
/* 1987 */       Checks.checkNT1(name);
/*      */     }
/* 1989 */     nglBindAttribLocation(program, index, MemoryUtil.memAddress(name));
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
/*      */   public static void glBindAttribLocation(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLchar const *") CharSequence name) {
/* 2002 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2004 */       stack.nASCII(name, true);
/* 2005 */       long nameEncoded = stack.getPointerAddress();
/* 2006 */       nglBindAttribLocation(program, index, nameEncoded);
/*      */     } finally {
/* 2008 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetActiveAttrib(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type, @NativeType("GLchar *") ByteBuffer name) {
/* 2035 */     if (Checks.CHECKS) {
/* 2036 */       Checks.checkSafe(length, 1);
/* 2037 */       Checks.check(size, 1);
/* 2038 */       Checks.check(type, 1);
/*      */     } 
/* 2040 */     nglGetActiveAttrib(program, index, name.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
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
/*      */   @NativeType("void")
/*      */   public static String glGetActiveAttrib(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLsizei") int maxLength, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/* 2056 */     if (Checks.CHECKS) {
/* 2057 */       Checks.check(size, 1);
/* 2058 */       Checks.check(type, 1);
/*      */     } 
/* 2060 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2062 */       IntBuffer length = stack.ints(0);
/* 2063 */       ByteBuffer name = stack.malloc(maxLength);
/* 2064 */       nglGetActiveAttrib(program, index, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
/* 2065 */       return MemoryUtil.memASCII(name, length.get(0));
/*      */     } finally {
/* 2067 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetActiveAttrib(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/* 2083 */     return glGetActiveAttrib(program, index, glGetProgrami(program, 35722), size, type);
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
/*      */   @NativeType("GLint")
/*      */   public static int glGetAttribLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") ByteBuffer name) {
/* 2101 */     if (Checks.CHECKS) {
/* 2102 */       Checks.checkNT1(name);
/*      */     }
/* 2104 */     return nglGetAttribLocation(program, MemoryUtil.memAddress(name));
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
/*      */   public static int glGetAttribLocation(@NativeType("GLuint") int program, @NativeType("GLchar const *") CharSequence name) {
/* 2117 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2119 */       stack.nASCII(name, true);
/* 2120 */       long nameEncoded = stack.getPointerAddress();
/* 2121 */       return nglGetAttribLocation(program, nameEncoded);
/*      */     } finally {
/* 2123 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetVertexAttribiv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 2142 */     if (Checks.CHECKS) {
/* 2143 */       Checks.check(params, 1);
/*      */     }
/* 2145 */     nglGetVertexAttribiv(index, pname, MemoryUtil.memAddress(params));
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
/*      */   public static int glGetVertexAttribi(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 2158 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2160 */       IntBuffer params = stack.callocInt(1);
/* 2161 */       nglGetVertexAttribiv(index, pname, MemoryUtil.memAddress(params));
/* 2162 */       return params.get(0);
/*      */     } finally {
/* 2164 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetVertexAttribfv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/* 2183 */     if (Checks.CHECKS) {
/* 2184 */       Checks.check(params, 4);
/*      */     }
/* 2186 */     nglGetVertexAttribfv(index, pname, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetVertexAttribdv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer params) {
/* 2204 */     if (Checks.CHECKS) {
/* 2205 */       Checks.check(params, 4);
/*      */     }
/* 2207 */     nglGetVertexAttribdv(index, pname, MemoryUtil.memAddress(params));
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
/*      */   public static void glGetVertexAttribPointerv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer pointer) {
/* 2225 */     if (Checks.CHECKS) {
/* 2226 */       Checks.check((CustomBuffer)pointer, 1);
/*      */     }
/* 2228 */     nglGetVertexAttribPointerv(index, pname, MemoryUtil.memAddress((CustomBuffer)pointer));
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
/*      */   public static long glGetVertexAttribPointer(@NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 2241 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2243 */       PointerBuffer pointer = stack.callocPointer(1);
/* 2244 */       nglGetVertexAttribPointerv(index, pname, MemoryUtil.memAddress((CustomBuffer)pointer));
/* 2245 */       return pointer.get(0);
/*      */     } finally {
/* 2247 */       stack.setPointer(stackPointer);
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
/*      */   public static void glDrawBuffers(@NativeType("GLenum const *") IntBuffer bufs) {
/* 2268 */     nglDrawBuffers(bufs.remaining(), MemoryUtil.memAddress(bufs));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawBuffers(@NativeType("GLenum const *") int buf) {
/* 2277 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2279 */       IntBuffer bufs = stack.ints(buf);
/* 2280 */       nglDrawBuffers(1, MemoryUtil.memAddress(bufs));
/*      */     } finally {
/* 2282 */       stack.setPointer(stackPointer);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glShaderSource(@NativeType("GLuint") int shader, @NativeType("GLchar const **") PointerBuffer strings, @Nullable @NativeType("GLint const *") int[] length) {
/* 2346 */     long __functionAddress = (GL.getICD()).glShaderSource;
/* 2347 */     if (Checks.CHECKS) {
/* 2348 */       Checks.check(__functionAddress);
/* 2349 */       Checks.checkSafe(length, strings.remaining());
/*      */     } 
/* 2351 */     JNI.callPPV(shader, strings.remaining(), MemoryUtil.memAddress((CustomBuffer)strings), length, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform1fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 2360 */     long __functionAddress = (GL.getICD()).glUniform1fv;
/* 2361 */     if (Checks.CHECKS) {
/* 2362 */       Checks.check(__functionAddress);
/*      */     }
/* 2364 */     JNI.callPV(location, value.length, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform2fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 2373 */     long __functionAddress = (GL.getICD()).glUniform2fv;
/* 2374 */     if (Checks.CHECKS) {
/* 2375 */       Checks.check(__functionAddress);
/*      */     }
/* 2377 */     JNI.callPV(location, value.length >> 1, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform3fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 2386 */     long __functionAddress = (GL.getICD()).glUniform3fv;
/* 2387 */     if (Checks.CHECKS) {
/* 2388 */       Checks.check(__functionAddress);
/*      */     }
/* 2390 */     JNI.callPV(location, value.length / 3, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform4fv(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 2399 */     long __functionAddress = (GL.getICD()).glUniform4fv;
/* 2400 */     if (Checks.CHECKS) {
/* 2401 */       Checks.check(__functionAddress);
/*      */     }
/* 2403 */     JNI.callPV(location, value.length >> 2, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform1iv(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 2412 */     long __functionAddress = (GL.getICD()).glUniform1iv;
/* 2413 */     if (Checks.CHECKS) {
/* 2414 */       Checks.check(__functionAddress);
/*      */     }
/* 2416 */     JNI.callPV(location, value.length, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform2iv(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 2425 */     long __functionAddress = (GL.getICD()).glUniform2iv;
/* 2426 */     if (Checks.CHECKS) {
/* 2427 */       Checks.check(__functionAddress);
/*      */     }
/* 2429 */     JNI.callPV(location, value.length >> 1, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform3iv(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 2438 */     long __functionAddress = (GL.getICD()).glUniform3iv;
/* 2439 */     if (Checks.CHECKS) {
/* 2440 */       Checks.check(__functionAddress);
/*      */     }
/* 2442 */     JNI.callPV(location, value.length / 3, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform4iv(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 2451 */     long __functionAddress = (GL.getICD()).glUniform4iv;
/* 2452 */     if (Checks.CHECKS) {
/* 2453 */       Checks.check(__functionAddress);
/*      */     }
/* 2455 */     JNI.callPV(location, value.length >> 2, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 2464 */     long __functionAddress = (GL.getICD()).glUniformMatrix2fv;
/* 2465 */     if (Checks.CHECKS) {
/* 2466 */       Checks.check(__functionAddress);
/*      */     }
/* 2468 */     JNI.callPV(location, value.length >> 2, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 2477 */     long __functionAddress = (GL.getICD()).glUniformMatrix3fv;
/* 2478 */     if (Checks.CHECKS) {
/* 2479 */       Checks.check(__functionAddress);
/*      */     }
/* 2481 */     JNI.callPV(location, value.length / 9, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4fv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 2490 */     long __functionAddress = (GL.getICD()).glUniformMatrix4fv;
/* 2491 */     if (Checks.CHECKS) {
/* 2492 */       Checks.check(__functionAddress);
/*      */     }
/* 2494 */     JNI.callPV(location, value.length >> 4, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetShaderiv(@NativeType("GLuint") int shader, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 2503 */     long __functionAddress = (GL.getICD()).glGetShaderiv;
/* 2504 */     if (Checks.CHECKS) {
/* 2505 */       Checks.check(__functionAddress);
/* 2506 */       Checks.check(params, 1);
/*      */     } 
/* 2508 */     JNI.callPV(shader, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetProgramiv(@NativeType("GLuint") int program, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 2517 */     long __functionAddress = (GL.getICD()).glGetProgramiv;
/* 2518 */     if (Checks.CHECKS) {
/* 2519 */       Checks.check(__functionAddress);
/* 2520 */       Checks.check(params, 1);
/*      */     } 
/* 2522 */     JNI.callPV(program, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetShaderInfoLog(@NativeType("GLuint") int shader, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer infoLog) {
/* 2531 */     long __functionAddress = (GL.getICD()).glGetShaderInfoLog;
/* 2532 */     if (Checks.CHECKS) {
/* 2533 */       Checks.check(__functionAddress);
/* 2534 */       Checks.checkSafe(length, 1);
/*      */     } 
/* 2536 */     JNI.callPPV(shader, infoLog.remaining(), length, MemoryUtil.memAddress(infoLog), __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetProgramInfoLog(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer infoLog) {
/* 2545 */     long __functionAddress = (GL.getICD()).glGetProgramInfoLog;
/* 2546 */     if (Checks.CHECKS) {
/* 2547 */       Checks.check(__functionAddress);
/* 2548 */       Checks.checkSafe(length, 1);
/*      */     } 
/* 2550 */     JNI.callPPV(program, infoLog.remaining(), length, MemoryUtil.memAddress(infoLog), __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetAttachedShaders(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") int[] count, @NativeType("GLuint *") int[] shaders) {
/* 2559 */     long __functionAddress = (GL.getICD()).glGetAttachedShaders;
/* 2560 */     if (Checks.CHECKS) {
/* 2561 */       Checks.check(__functionAddress);
/* 2562 */       Checks.checkSafe(count, 1);
/*      */     } 
/* 2564 */     JNI.callPPV(program, shaders.length, count, shaders, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetActiveUniform(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLint *") int[] size, @NativeType("GLenum *") int[] type, @NativeType("GLchar *") ByteBuffer name) {
/* 2573 */     long __functionAddress = (GL.getICD()).glGetActiveUniform;
/* 2574 */     if (Checks.CHECKS) {
/* 2575 */       Checks.check(__functionAddress);
/* 2576 */       Checks.checkSafe(length, 1);
/* 2577 */       Checks.check(size, 1);
/* 2578 */       Checks.check(type, 1);
/*      */     } 
/* 2580 */     JNI.callPPPPV(program, index, name.remaining(), length, size, type, MemoryUtil.memAddress(name), __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetUniformfv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat *") float[] params) {
/* 2589 */     long __functionAddress = (GL.getICD()).glGetUniformfv;
/* 2590 */     if (Checks.CHECKS) {
/* 2591 */       Checks.check(__functionAddress);
/* 2592 */       Checks.check(params, 1);
/*      */     } 
/* 2594 */     JNI.callPV(program, location, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetUniformiv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint *") int[] params) {
/* 2603 */     long __functionAddress = (GL.getICD()).glGetUniformiv;
/* 2604 */     if (Checks.CHECKS) {
/* 2605 */       Checks.check(__functionAddress);
/* 2606 */       Checks.check(params, 1);
/*      */     } 
/* 2608 */     JNI.callPV(program, location, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetShaderSource(@NativeType("GLuint") int shader, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer source) {
/* 2617 */     long __functionAddress = (GL.getICD()).glGetShaderSource;
/* 2618 */     if (Checks.CHECKS) {
/* 2619 */       Checks.check(__functionAddress);
/* 2620 */       Checks.checkSafe(length, 1);
/*      */     } 
/* 2622 */     JNI.callPPV(shader, source.remaining(), length, MemoryUtil.memAddress(source), __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 2631 */     long __functionAddress = (GL.getICD()).glVertexAttrib1fv;
/* 2632 */     if (Checks.CHECKS) {
/* 2633 */       Checks.check(__functionAddress);
/* 2634 */       Checks.check(v, 1);
/*      */     } 
/* 2636 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1sv(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 2645 */     long __functionAddress = (GL.getICD()).glVertexAttrib1sv;
/* 2646 */     if (Checks.CHECKS) {
/* 2647 */       Checks.check(__functionAddress);
/* 2648 */       Checks.check(v, 1);
/*      */     } 
/* 2650 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib1dv(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 2659 */     long __functionAddress = (GL.getICD()).glVertexAttrib1dv;
/* 2660 */     if (Checks.CHECKS) {
/* 2661 */       Checks.check(__functionAddress);
/* 2662 */       Checks.check(v, 1);
/*      */     } 
/* 2664 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 2673 */     long __functionAddress = (GL.getICD()).glVertexAttrib2fv;
/* 2674 */     if (Checks.CHECKS) {
/* 2675 */       Checks.check(__functionAddress);
/* 2676 */       Checks.check(v, 2);
/*      */     } 
/* 2678 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2sv(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 2687 */     long __functionAddress = (GL.getICD()).glVertexAttrib2sv;
/* 2688 */     if (Checks.CHECKS) {
/* 2689 */       Checks.check(__functionAddress);
/* 2690 */       Checks.check(v, 2);
/*      */     } 
/* 2692 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib2dv(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 2701 */     long __functionAddress = (GL.getICD()).glVertexAttrib2dv;
/* 2702 */     if (Checks.CHECKS) {
/* 2703 */       Checks.check(__functionAddress);
/* 2704 */       Checks.check(v, 2);
/*      */     } 
/* 2706 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 2715 */     long __functionAddress = (GL.getICD()).glVertexAttrib3fv;
/* 2716 */     if (Checks.CHECKS) {
/* 2717 */       Checks.check(__functionAddress);
/* 2718 */       Checks.check(v, 3);
/*      */     } 
/* 2720 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3sv(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 2729 */     long __functionAddress = (GL.getICD()).glVertexAttrib3sv;
/* 2730 */     if (Checks.CHECKS) {
/* 2731 */       Checks.check(__functionAddress);
/* 2732 */       Checks.check(v, 3);
/*      */     } 
/* 2734 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib3dv(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 2743 */     long __functionAddress = (GL.getICD()).glVertexAttrib3dv;
/* 2744 */     if (Checks.CHECKS) {
/* 2745 */       Checks.check(__functionAddress);
/* 2746 */       Checks.check(v, 3);
/*      */     } 
/* 2748 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4fv(@NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] v) {
/* 2757 */     long __functionAddress = (GL.getICD()).glVertexAttrib4fv;
/* 2758 */     if (Checks.CHECKS) {
/* 2759 */       Checks.check(__functionAddress);
/* 2760 */       Checks.check(v, 4);
/*      */     } 
/* 2762 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4sv(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 2771 */     long __functionAddress = (GL.getICD()).glVertexAttrib4sv;
/* 2772 */     if (Checks.CHECKS) {
/* 2773 */       Checks.check(__functionAddress);
/* 2774 */       Checks.check(v, 4);
/*      */     } 
/* 2776 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4dv(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 2785 */     long __functionAddress = (GL.getICD()).glVertexAttrib4dv;
/* 2786 */     if (Checks.CHECKS) {
/* 2787 */       Checks.check(__functionAddress);
/* 2788 */       Checks.check(v, 4);
/*      */     } 
/* 2790 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4iv(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 2799 */     long __functionAddress = (GL.getICD()).glVertexAttrib4iv;
/* 2800 */     if (Checks.CHECKS) {
/* 2801 */       Checks.check(__functionAddress);
/* 2802 */       Checks.check(v, 4);
/*      */     } 
/* 2804 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4usv(@NativeType("GLuint") int index, @NativeType("GLushort const *") short[] v) {
/* 2813 */     long __functionAddress = (GL.getICD()).glVertexAttrib4usv;
/* 2814 */     if (Checks.CHECKS) {
/* 2815 */       Checks.check(__functionAddress);
/* 2816 */       Checks.check(v, 4);
/*      */     } 
/* 2818 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4uiv(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 2827 */     long __functionAddress = (GL.getICD()).glVertexAttrib4uiv;
/* 2828 */     if (Checks.CHECKS) {
/* 2829 */       Checks.check(__functionAddress);
/* 2830 */       Checks.check(v, 4);
/*      */     } 
/* 2832 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4Nsv(@NativeType("GLuint") int index, @NativeType("GLshort const *") short[] v) {
/* 2841 */     long __functionAddress = (GL.getICD()).glVertexAttrib4Nsv;
/* 2842 */     if (Checks.CHECKS) {
/* 2843 */       Checks.check(__functionAddress);
/* 2844 */       Checks.check(v, 4);
/*      */     } 
/* 2846 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4Niv(@NativeType("GLuint") int index, @NativeType("GLint const *") int[] v) {
/* 2855 */     long __functionAddress = (GL.getICD()).glVertexAttrib4Niv;
/* 2856 */     if (Checks.CHECKS) {
/* 2857 */       Checks.check(__functionAddress);
/* 2858 */       Checks.check(v, 4);
/*      */     } 
/* 2860 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4Nusv(@NativeType("GLuint") int index, @NativeType("GLushort const *") short[] v) {
/* 2869 */     long __functionAddress = (GL.getICD()).glVertexAttrib4Nusv;
/* 2870 */     if (Checks.CHECKS) {
/* 2871 */       Checks.check(__functionAddress);
/* 2872 */       Checks.check(v, 4);
/*      */     } 
/* 2874 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glVertexAttrib4Nuiv(@NativeType("GLuint") int index, @NativeType("GLuint const *") int[] v) {
/* 2883 */     long __functionAddress = (GL.getICD()).glVertexAttrib4Nuiv;
/* 2884 */     if (Checks.CHECKS) {
/* 2885 */       Checks.check(__functionAddress);
/* 2886 */       Checks.check(v, 4);
/*      */     } 
/* 2888 */     JNI.callPV(index, v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetActiveAttrib(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLint *") int[] size, @NativeType("GLenum *") int[] type, @NativeType("GLchar *") ByteBuffer name) {
/* 2897 */     long __functionAddress = (GL.getICD()).glGetActiveAttrib;
/* 2898 */     if (Checks.CHECKS) {
/* 2899 */       Checks.check(__functionAddress);
/* 2900 */       Checks.checkSafe(length, 1);
/* 2901 */       Checks.check(size, 1);
/* 2902 */       Checks.check(type, 1);
/*      */     } 
/* 2904 */     JNI.callPPPPV(program, index, name.remaining(), length, size, type, MemoryUtil.memAddress(name), __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribiv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 2913 */     long __functionAddress = (GL.getICD()).glGetVertexAttribiv;
/* 2914 */     if (Checks.CHECKS) {
/* 2915 */       Checks.check(__functionAddress);
/* 2916 */       Checks.check(params, 1);
/*      */     } 
/* 2918 */     JNI.callPV(index, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribfv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 2927 */     long __functionAddress = (GL.getICD()).glGetVertexAttribfv;
/* 2928 */     if (Checks.CHECKS) {
/* 2929 */       Checks.check(__functionAddress);
/* 2930 */       Checks.check(params, 4);
/*      */     } 
/* 2932 */     JNI.callPV(index, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexAttribdv(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] params) {
/* 2941 */     long __functionAddress = (GL.getICD()).glGetVertexAttribdv;
/* 2942 */     if (Checks.CHECKS) {
/* 2943 */       Checks.check(__functionAddress);
/* 2944 */       Checks.check(params, 4);
/*      */     } 
/* 2946 */     JNI.callPV(index, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawBuffers(@NativeType("GLenum const *") int[] bufs) {
/* 2955 */     long __functionAddress = (GL.getICD()).glDrawBuffers;
/* 2956 */     if (Checks.CHECKS) {
/* 2957 */       Checks.check(__functionAddress);
/*      */     }
/* 2959 */     JNI.callPV(bufs.length, bufs, __functionAddress);
/*      */   }
/*      */   
/*      */   @NativeType("GLuint")
/*      */   public static native int glCreateProgram();
/*      */   
/*      */   public static native void glDeleteProgram(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsProgram(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   @NativeType("GLuint")
/*      */   public static native int glCreateShader(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void glDeleteShader(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsShader(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glAttachShader(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glDetachShader(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglShaderSource(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void glCompileShader(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glLinkProgram(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glUseProgram(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glValidateProgram(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glUniform1f(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void glUniform2f(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   public static native void glUniform3f(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glUniform4f(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void glUniform1i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2);
/*      */   
/*      */   public static native void glUniform2i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void glUniform3i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void glUniform4i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*      */   
/*      */   public static native void nglUniform1fv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform2fv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform3fv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform4fv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform1iv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform2iv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform3iv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform4iv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix2fv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix3fv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix4fv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglGetShaderiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetShaderInfoLog(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void nglGetProgramInfoLog(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void nglGetAttachedShaders(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native int nglGetUniformLocation(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetActiveUniform(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*      */   
/*      */   public static native void nglGetUniformfv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetUniformiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetShaderSource(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void glVertexAttrib1f(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void glVertexAttrib1s(@NativeType("GLuint") int paramInt, @NativeType("GLshort") short paramShort);
/*      */   
/*      */   public static native void glVertexAttrib1d(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble);
/*      */   
/*      */   public static native void glVertexAttrib2f(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   public static native void glVertexAttrib2s(@NativeType("GLuint") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*      */   
/*      */   public static native void glVertexAttrib2d(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*      */   
/*      */   public static native void glVertexAttrib3f(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glVertexAttrib3s(@NativeType("GLuint") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*      */   
/*      */   public static native void glVertexAttrib3d(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*      */   
/*      */   public static native void glVertexAttrib4f(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void glVertexAttrib4s(@NativeType("GLuint") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*      */   
/*      */   public static native void glVertexAttrib4d(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*      */   
/*      */   public static native void glVertexAttrib4Nub(@NativeType("GLuint") int paramInt, @NativeType("GLubyte") byte paramByte1, @NativeType("GLubyte") byte paramByte2, @NativeType("GLubyte") byte paramByte3, @NativeType("GLubyte") byte paramByte4);
/*      */   
/*      */   public static native void nglVertexAttrib1fv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib1sv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib1dv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib2fv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib2sv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib2dv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib3fv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib3sv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib3dv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4fv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4sv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4dv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4iv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4bv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4ubv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4usv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4uiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4Nbv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4Nsv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4Niv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4Nubv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4Nusv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttrib4Nuiv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglVertexAttribPointer(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void glEnableVertexAttribArray(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glDisableVertexAttribArray(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void nglBindAttribLocation(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetActiveAttrib(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*      */   
/*      */   public static native int nglGetAttribLocation(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexAttribiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexAttribfv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexAttribdv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexAttribPointerv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglDrawBuffers(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glBlendEquationSeparate(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void glStencilOpSeparate(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLenum") int paramInt4);
/*      */   
/*      */   public static native void glStencilFuncSeparate(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLuint") int paramInt4);
/*      */   
/*      */   public static native void glStencilMaskSeparate(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL20C.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */