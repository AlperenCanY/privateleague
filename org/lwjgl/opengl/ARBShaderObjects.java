/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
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
/*      */ public class ARBShaderObjects
/*      */ {
/*      */   public static final int GL_PROGRAM_OBJECT_ARB = 35648;
/*      */   public static final int GL_OBJECT_TYPE_ARB = 35662;
/*      */   public static final int GL_OBJECT_SUBTYPE_ARB = 35663;
/*      */   public static final int GL_OBJECT_DELETE_STATUS_ARB = 35712;
/*      */   public static final int GL_OBJECT_COMPILE_STATUS_ARB = 35713;
/*      */   public static final int GL_OBJECT_LINK_STATUS_ARB = 35714;
/*      */   public static final int GL_OBJECT_VALIDATE_STATUS_ARB = 35715;
/*      */   public static final int GL_OBJECT_INFO_LOG_LENGTH_ARB = 35716;
/*      */   public static final int GL_OBJECT_ATTACHED_OBJECTS_ARB = 35717;
/*      */   public static final int GL_OBJECT_ACTIVE_UNIFORMS_ARB = 35718;
/*      */   public static final int GL_OBJECT_ACTIVE_UNIFORM_MAX_LENGTH_ARB = 35719;
/*      */   public static final int GL_OBJECT_SHADER_SOURCE_LENGTH_ARB = 35720;
/*      */   public static final int GL_SHADER_OBJECT_ARB = 35656;
/*      */   public static final int GL_FLOAT_VEC2_ARB = 35664;
/*      */   public static final int GL_FLOAT_VEC3_ARB = 35665;
/*      */   public static final int GL_FLOAT_VEC4_ARB = 35666;
/*      */   public static final int GL_INT_VEC2_ARB = 35667;
/*      */   public static final int GL_INT_VEC3_ARB = 35668;
/*      */   public static final int GL_INT_VEC4_ARB = 35669;
/*      */   public static final int GL_BOOL_ARB = 35670;
/*      */   public static final int GL_BOOL_VEC2_ARB = 35671;
/*      */   public static final int GL_BOOL_VEC3_ARB = 35672;
/*      */   public static final int GL_BOOL_VEC4_ARB = 35673;
/*      */   public static final int GL_FLOAT_MAT2_ARB = 35674;
/*      */   public static final int GL_FLOAT_MAT3_ARB = 35675;
/*      */   public static final int GL_FLOAT_MAT4_ARB = 35676;
/*      */   public static final int GL_SAMPLER_1D_ARB = 35677;
/*      */   public static final int GL_SAMPLER_2D_ARB = 35678;
/*      */   public static final int GL_SAMPLER_3D_ARB = 35679;
/*      */   public static final int GL_SAMPLER_CUBE_ARB = 35680;
/*      */   public static final int GL_SAMPLER_1D_SHADOW_ARB = 35681;
/*      */   public static final int GL_SAMPLER_2D_SHADOW_ARB = 35682;
/*      */   public static final int GL_SAMPLER_2D_RECT_ARB = 35683;
/*      */   public static final int GL_SAMPLER_2D_RECT_SHADOW_ARB = 35684;
/*      */   
/*      */   static {
/*   89 */     GL.initialize();
/*      */   }
/*      */   protected ARBShaderObjects() {
/*   92 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps) {
/*   96 */     return Checks.checkFunctions(new long[] { caps.glDeleteObjectARB, caps.glGetHandleARB, caps.glDetachObjectARB, caps.glCreateShaderObjectARB, caps.glShaderSourceARB, caps.glCompileShaderARB, caps.glCreateProgramObjectARB, caps.glAttachObjectARB, caps.glLinkProgramARB, caps.glUseProgramObjectARB, caps.glValidateProgramARB, caps.glUniform1fARB, caps.glUniform2fARB, caps.glUniform3fARB, caps.glUniform4fARB, caps.glUniform1iARB, caps.glUniform2iARB, caps.glUniform3iARB, caps.glUniform4iARB, caps.glUniform1fvARB, caps.glUniform2fvARB, caps.glUniform3fvARB, caps.glUniform4fvARB, caps.glUniform1ivARB, caps.glUniform2ivARB, caps.glUniform3ivARB, caps.glUniform4ivARB, caps.glUniformMatrix2fvARB, caps.glUniformMatrix3fvARB, caps.glUniformMatrix4fvARB, caps.glGetObjectParameterfvARB, caps.glGetObjectParameterivARB, caps.glGetInfoLogARB, caps.glGetAttachedObjectsARB, caps.glGetUniformLocationARB, caps.glGetActiveUniformARB, caps.glGetUniformfvARB, caps.glGetUniformivARB, caps.glGetShaderSourceARB });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glShaderSourceARB(@NativeType("GLhandleARB") int shaderObj, @NativeType("GLcharARB const **") PointerBuffer string, @Nullable @NativeType("GLint const *") IntBuffer length) {
/*  179 */     if (Checks.CHECKS) {
/*  180 */       Checks.checkSafe(length, string.remaining());
/*      */     }
/*  182 */     nglShaderSourceARB(shaderObj, string.remaining(), MemoryUtil.memAddress((CustomBuffer)string), MemoryUtil.memAddressSafe(length));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glShaderSourceARB(@NativeType("GLhandleARB") int shaderObj, @NativeType("GLcharARB const **") CharSequence... string) {
/*  196 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  198 */       long stringAddress = APIUtil.apiArrayi(stack, MemoryUtil::memUTF8, string);
/*  199 */       nglShaderSourceARB(shaderObj, string.length, stringAddress, stringAddress - (string.length << 2));
/*  200 */       APIUtil.apiArrayFree(stringAddress, string.length);
/*      */     } finally {
/*  202 */       stack.setPointer(stackPointer);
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
/*      */   public static void glShaderSourceARB(@NativeType("GLhandleARB") int shaderObj, @NativeType("GLcharARB const **") CharSequence string) {
/*  217 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  219 */       long stringAddress = APIUtil.apiArrayi(stack, MemoryUtil::memUTF8, new CharSequence[] { string });
/*  220 */       nglShaderSourceARB(shaderObj, 1, stringAddress, stringAddress - 4L);
/*  221 */       APIUtil.apiArrayFree(stringAddress, 1);
/*      */     } finally {
/*  223 */       stack.setPointer(stackPointer);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform1fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/*  436 */     nglUniform1fvARB(location, value.remaining(), MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform2fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/*  455 */     nglUniform2fvARB(location, value.remaining() >> 1, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform3fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/*  474 */     nglUniform3fvARB(location, value.remaining() / 3, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform4fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/*  493 */     nglUniform4fvARB(location, value.remaining() >> 2, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform1ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/*  512 */     nglUniform1ivARB(location, value.remaining(), MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform2ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/*  531 */     nglUniform2ivARB(location, value.remaining() >> 1, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform3ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/*  550 */     nglUniform3ivARB(location, value.remaining() / 3, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform4ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/*  569 */     nglUniform4ivARB(location, value.remaining() >> 2, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/*  589 */     nglUniformMatrix2fvARB(location, value.remaining() >> 2, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/*  609 */     nglUniformMatrix3fvARB(location, value.remaining() / 9, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/*  629 */     nglUniformMatrix4fvARB(location, value.remaining() >> 4, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetObjectParameterfvARB(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  645 */     if (Checks.CHECKS) {
/*  646 */       Checks.check(params, 1);
/*      */     }
/*  648 */     nglGetObjectParameterfvARB(obj, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetObjectParameterivARB(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  664 */     if (Checks.CHECKS) {
/*  665 */       Checks.check(params, 1);
/*      */     }
/*  667 */     nglGetObjectParameterivARB(obj, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetObjectParameteriARB(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname) {
/*  678 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  680 */       IntBuffer params = stack.callocInt(1);
/*  681 */       nglGetObjectParameterivARB(obj, pname, MemoryUtil.memAddress(params));
/*  682 */       return params.get(0);
/*      */     } finally {
/*  684 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetInfoLogARB(@NativeType("GLhandleARB") int obj, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLcharARB *") ByteBuffer infoLog) {
/*  717 */     if (Checks.CHECKS) {
/*  718 */       Checks.checkSafe(length, 1);
/*      */     }
/*  720 */     nglGetInfoLogARB(obj, infoLog.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(infoLog));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/*      */   public static String glGetInfoLogARB(@NativeType("GLhandleARB") int obj, @NativeType("GLsizei") int maxLength) {
/*  742 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*  743 */     ByteBuffer infoLog = MemoryUtil.memAlloc(maxLength);
/*      */     try {
/*  745 */       IntBuffer length = stack.ints(0);
/*  746 */       nglGetInfoLogARB(obj, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(infoLog));
/*  747 */       return MemoryUtil.memUTF8(infoLog, length.get(0));
/*      */     } finally {
/*  749 */       MemoryUtil.memFree(infoLog);
/*  750 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetInfoLogARB(@NativeType("GLhandleARB") int obj) {
/*  772 */     return glGetInfoLogARB(obj, glGetObjectParameteriARB(obj, 35716));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetAttachedObjectsARB(@NativeType("GLhandleARB") int containerObj, @Nullable @NativeType("GLsizei *") IntBuffer count, @NativeType("GLhandleARB *") IntBuffer obj) {
/*  794 */     if (Checks.CHECKS) {
/*  795 */       Checks.checkSafe(count, 1);
/*      */     }
/*  797 */     nglGetAttachedObjectsARB(containerObj, obj.remaining(), MemoryUtil.memAddressSafe(count), MemoryUtil.memAddress(obj));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/*      */   public static int glGetUniformLocationARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLcharARB const *") ByteBuffer name) {
/*  823 */     if (Checks.CHECKS) {
/*  824 */       Checks.checkNT1(name);
/*      */     }
/*  826 */     return nglGetUniformLocationARB(programObj, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/*      */   public static int glGetUniformLocationARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLcharARB const *") CharSequence name) {
/*  847 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  849 */       stack.nUTF8(name, true);
/*  850 */       long nameEncoded = stack.getPointerAddress();
/*  851 */       return nglGetUniformLocationARB(programObj, nameEncoded);
/*      */     } finally {
/*  853 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetActiveUniformARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type, @NativeType("GLcharARB *") ByteBuffer name) {
/*  899 */     if (Checks.CHECKS) {
/*  900 */       Checks.checkSafe(length, 1);
/*  901 */       Checks.check(size, 1);
/*  902 */       Checks.check(type, 1);
/*      */     } 
/*  904 */     nglGetActiveUniformARB(programObj, index, name.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/*      */   public static String glGetActiveUniformARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @NativeType("GLsizei") int maxLength, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/*  939 */     if (Checks.CHECKS) {
/*  940 */       Checks.check(size, 1);
/*  941 */       Checks.check(type, 1);
/*      */     } 
/*  943 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  945 */       IntBuffer length = stack.ints(0);
/*  946 */       ByteBuffer name = stack.malloc(maxLength);
/*  947 */       nglGetActiveUniformARB(programObj, index, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
/*  948 */       return MemoryUtil.memUTF8(name, length.get(0));
/*      */     } finally {
/*  950 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetActiveUniformARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/*  985 */     return glGetActiveUniformARB(programObj, index, glGetObjectParameteriARB(programObj, 35719), size, type);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetUniformfvARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location, @NativeType("GLfloat *") FloatBuffer params) {
/* 1001 */     if (Checks.CHECKS) {
/* 1002 */       Checks.check(params, 1);
/*      */     }
/* 1004 */     nglGetUniformfvARB(programObj, location, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetUniformfARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location) {
/* 1015 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1017 */       FloatBuffer params = stack.callocFloat(1);
/* 1018 */       nglGetUniformfvARB(programObj, location, MemoryUtil.memAddress(params));
/* 1019 */       return params.get(0);
/*      */     } finally {
/* 1021 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetUniformivARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location, @NativeType("GLint *") IntBuffer params) {
/* 1038 */     if (Checks.CHECKS) {
/* 1039 */       Checks.check(params, 1);
/*      */     }
/* 1041 */     nglGetUniformivARB(programObj, location, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetUniformiARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location) {
/* 1052 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1054 */       IntBuffer params = stack.callocInt(1);
/* 1055 */       nglGetUniformivARB(programObj, location, MemoryUtil.memAddress(params));
/* 1056 */       return params.get(0);
/*      */     } finally {
/* 1058 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetShaderSourceARB(@NativeType("GLhandleARB") int obj, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLcharARB *") ByteBuffer source) {
/* 1084 */     if (Checks.CHECKS) {
/* 1085 */       Checks.checkSafe(length, 1);
/*      */     }
/* 1087 */     nglGetShaderSourceARB(obj, source.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(source));
/*      */   }
/*      */ 
/*      */ 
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
/*      */   public static String glGetShaderSourceARB(@NativeType("GLhandleARB") int obj, @NativeType("GLsizei") int maxLength) {
/* 1102 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 1103 */     ByteBuffer source = MemoryUtil.memAlloc(maxLength);
/*      */     try {
/* 1105 */       IntBuffer length = stack.ints(0);
/* 1106 */       nglGetShaderSourceARB(obj, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(source));
/* 1107 */       return MemoryUtil.memUTF8(source, length.get(0));
/*      */     } finally {
/* 1109 */       MemoryUtil.memFree(source);
/* 1110 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("void")
/*      */   public static String glGetShaderSourceARB(@NativeType("GLhandleARB") int obj) {
/* 1125 */     return glGetShaderSourceARB(obj, glGetObjectParameteriARB(obj, 35720));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glShaderSourceARB(@NativeType("GLhandleARB") int shaderObj, @NativeType("GLcharARB const **") PointerBuffer string, @Nullable @NativeType("GLint const *") int[] length) {
/* 1130 */     long __functionAddress = (GL.getICD()).glShaderSourceARB;
/* 1131 */     if (Checks.CHECKS) {
/* 1132 */       Checks.check(__functionAddress);
/* 1133 */       Checks.checkSafe(length, string.remaining());
/*      */     } 
/* 1135 */     JNI.callPPV(shaderObj, string.remaining(), MemoryUtil.memAddress((CustomBuffer)string), length, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniform1fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 1140 */     long __functionAddress = (GL.getICD()).glUniform1fvARB;
/* 1141 */     if (Checks.CHECKS) {
/* 1142 */       Checks.check(__functionAddress);
/*      */     }
/* 1144 */     JNI.callPV(location, value.length, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniform2fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 1149 */     long __functionAddress = (GL.getICD()).glUniform2fvARB;
/* 1150 */     if (Checks.CHECKS) {
/* 1151 */       Checks.check(__functionAddress);
/*      */     }
/* 1153 */     JNI.callPV(location, value.length >> 1, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniform3fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 1158 */     long __functionAddress = (GL.getICD()).glUniform3fvARB;
/* 1159 */     if (Checks.CHECKS) {
/* 1160 */       Checks.check(__functionAddress);
/*      */     }
/* 1162 */     JNI.callPV(location, value.length / 3, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniform4fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 1167 */     long __functionAddress = (GL.getICD()).glUniform4fvARB;
/* 1168 */     if (Checks.CHECKS) {
/* 1169 */       Checks.check(__functionAddress);
/*      */     }
/* 1171 */     JNI.callPV(location, value.length >> 2, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniform1ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 1176 */     long __functionAddress = (GL.getICD()).glUniform1ivARB;
/* 1177 */     if (Checks.CHECKS) {
/* 1178 */       Checks.check(__functionAddress);
/*      */     }
/* 1180 */     JNI.callPV(location, value.length, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniform2ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 1185 */     long __functionAddress = (GL.getICD()).glUniform2ivARB;
/* 1186 */     if (Checks.CHECKS) {
/* 1187 */       Checks.check(__functionAddress);
/*      */     }
/* 1189 */     JNI.callPV(location, value.length >> 1, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniform3ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 1194 */     long __functionAddress = (GL.getICD()).glUniform3ivARB;
/* 1195 */     if (Checks.CHECKS) {
/* 1196 */       Checks.check(__functionAddress);
/*      */     }
/* 1198 */     JNI.callPV(location, value.length / 3, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniform4ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 1203 */     long __functionAddress = (GL.getICD()).glUniform4ivARB;
/* 1204 */     if (Checks.CHECKS) {
/* 1205 */       Checks.check(__functionAddress);
/*      */     }
/* 1207 */     JNI.callPV(location, value.length >> 2, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 1212 */     long __functionAddress = (GL.getICD()).glUniformMatrix2fvARB;
/* 1213 */     if (Checks.CHECKS) {
/* 1214 */       Checks.check(__functionAddress);
/*      */     }
/* 1216 */     JNI.callPV(location, value.length >> 2, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 1221 */     long __functionAddress = (GL.getICD()).glUniformMatrix3fvARB;
/* 1222 */     if (Checks.CHECKS) {
/* 1223 */       Checks.check(__functionAddress);
/*      */     }
/* 1225 */     JNI.callPV(location, value.length / 9, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 1230 */     long __functionAddress = (GL.getICD()).glUniformMatrix4fvARB;
/* 1231 */     if (Checks.CHECKS) {
/* 1232 */       Checks.check(__functionAddress);
/*      */     }
/* 1234 */     JNI.callPV(location, value.length >> 4, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetObjectParameterfvARB(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 1239 */     long __functionAddress = (GL.getICD()).glGetObjectParameterfvARB;
/* 1240 */     if (Checks.CHECKS) {
/* 1241 */       Checks.check(__functionAddress);
/* 1242 */       Checks.check(params, 1);
/*      */     } 
/* 1244 */     JNI.callPV(obj, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetObjectParameterivARB(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1249 */     long __functionAddress = (GL.getICD()).glGetObjectParameterivARB;
/* 1250 */     if (Checks.CHECKS) {
/* 1251 */       Checks.check(__functionAddress);
/* 1252 */       Checks.check(params, 1);
/*      */     } 
/* 1254 */     JNI.callPV(obj, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetInfoLogARB(@NativeType("GLhandleARB") int obj, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLcharARB *") ByteBuffer infoLog) {
/* 1259 */     long __functionAddress = (GL.getICD()).glGetInfoLogARB;
/* 1260 */     if (Checks.CHECKS) {
/* 1261 */       Checks.check(__functionAddress);
/* 1262 */       Checks.checkSafe(length, 1);
/*      */     } 
/* 1264 */     JNI.callPPV(obj, infoLog.remaining(), length, MemoryUtil.memAddress(infoLog), __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetAttachedObjectsARB(@NativeType("GLhandleARB") int containerObj, @Nullable @NativeType("GLsizei *") int[] count, @NativeType("GLhandleARB *") int[] obj) {
/* 1269 */     long __functionAddress = (GL.getICD()).glGetAttachedObjectsARB;
/* 1270 */     if (Checks.CHECKS) {
/* 1271 */       Checks.check(__functionAddress);
/* 1272 */       Checks.checkSafe(count, 1);
/*      */     } 
/* 1274 */     JNI.callPPV(containerObj, obj.length, count, obj, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetActiveUniformARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLint *") int[] size, @NativeType("GLenum *") int[] type, @NativeType("GLcharARB *") ByteBuffer name) {
/* 1279 */     long __functionAddress = (GL.getICD()).glGetActiveUniformARB;
/* 1280 */     if (Checks.CHECKS) {
/* 1281 */       Checks.check(__functionAddress);
/* 1282 */       Checks.checkSafe(length, 1);
/* 1283 */       Checks.check(size, 1);
/* 1284 */       Checks.check(type, 1);
/*      */     } 
/* 1286 */     JNI.callPPPPV(programObj, index, name.remaining(), length, size, type, MemoryUtil.memAddress(name), __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetUniformfvARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location, @NativeType("GLfloat *") float[] params) {
/* 1291 */     long __functionAddress = (GL.getICD()).glGetUniformfvARB;
/* 1292 */     if (Checks.CHECKS) {
/* 1293 */       Checks.check(__functionAddress);
/* 1294 */       Checks.check(params, 1);
/*      */     } 
/* 1296 */     JNI.callPV(programObj, location, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetUniformivARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location, @NativeType("GLint *") int[] params) {
/* 1301 */     long __functionAddress = (GL.getICD()).glGetUniformivARB;
/* 1302 */     if (Checks.CHECKS) {
/* 1303 */       Checks.check(__functionAddress);
/* 1304 */       Checks.check(params, 1);
/*      */     } 
/* 1306 */     JNI.callPV(programObj, location, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetShaderSourceARB(@NativeType("GLhandleARB") int obj, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLcharARB *") ByteBuffer source) {
/* 1311 */     long __functionAddress = (GL.getICD()).glGetShaderSourceARB;
/* 1312 */     if (Checks.CHECKS) {
/* 1313 */       Checks.check(__functionAddress);
/* 1314 */       Checks.checkSafe(length, 1);
/*      */     } 
/* 1316 */     JNI.callPPV(obj, source.remaining(), length, MemoryUtil.memAddress(source), __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void glDeleteObjectARB(@NativeType("GLhandleARB") int paramInt);
/*      */   
/*      */   @NativeType("GLhandleARB")
/*      */   public static native int glGetHandleARB(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void glDetachObjectARB(@NativeType("GLhandleARB") int paramInt1, @NativeType("GLhandleARB") int paramInt2);
/*      */   
/*      */   @NativeType("GLhandleARB")
/*      */   public static native int glCreateShaderObjectARB(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void nglShaderSourceARB(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void glCompileShaderARB(@NativeType("GLhandleARB") int paramInt);
/*      */   
/*      */   @NativeType("GLhandleARB")
/*      */   public static native int glCreateProgramObjectARB();
/*      */   
/*      */   public static native void glAttachObjectARB(@NativeType("GLhandleARB") int paramInt1, @NativeType("GLhandleARB") int paramInt2);
/*      */   
/*      */   public static native void glLinkProgramARB(@NativeType("GLhandleARB") int paramInt);
/*      */   
/*      */   public static native void glUseProgramObjectARB(@NativeType("GLhandleARB") int paramInt);
/*      */   
/*      */   public static native void glValidateProgramARB(@NativeType("GLhandleARB") int paramInt);
/*      */   
/*      */   public static native void glUniform1fARB(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void glUniform2fARB(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   public static native void glUniform3fARB(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glUniform4fARB(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void glUniform1iARB(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2);
/*      */   
/*      */   public static native void glUniform2iARB(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void glUniform3iARB(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void glUniform4iARB(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*      */   
/*      */   public static native void nglUniform1fvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform2fvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform3fvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform4fvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform1ivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform2ivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform3ivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform4ivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix2fvARB(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix3fvARB(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix4fvARB(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglGetObjectParameterfvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetObjectParameterivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetInfoLogARB(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void nglGetAttachedObjectsARB(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native int nglGetUniformLocationARB(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetActiveUniformARB(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*      */   
/*      */   public static native void nglGetUniformfvARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetUniformivARB(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetShaderSourceARB(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBShaderObjects.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */