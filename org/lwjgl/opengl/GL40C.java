/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class GL40C
/*      */   extends GL33C
/*      */ {
/*      */   public static final int GL_DRAW_INDIRECT_BUFFER = 36671;
/*      */   public static final int GL_DRAW_INDIRECT_BUFFER_BINDING = 36675;
/*      */   public static final int GL_GEOMETRY_SHADER_INVOCATIONS = 34943;
/*      */   public static final int GL_MAX_GEOMETRY_SHADER_INVOCATIONS = 36442;
/*      */   public static final int GL_MIN_FRAGMENT_INTERPOLATION_OFFSET = 36443;
/*      */   public static final int GL_MAX_FRAGMENT_INTERPOLATION_OFFSET = 36444;
/*      */   public static final int GL_FRAGMENT_INTERPOLATION_OFFSET_BITS = 36445;
/*      */   public static final int GL_DOUBLE_VEC2 = 36860;
/*      */   public static final int GL_DOUBLE_VEC3 = 36861;
/*      */   public static final int GL_DOUBLE_VEC4 = 36862;
/*      */   public static final int GL_DOUBLE_MAT2 = 36678;
/*      */   public static final int GL_DOUBLE_MAT3 = 36679;
/*      */   public static final int GL_DOUBLE_MAT4 = 36680;
/*      */   public static final int GL_DOUBLE_MAT2x3 = 36681;
/*      */   public static final int GL_DOUBLE_MAT2x4 = 36682;
/*      */   public static final int GL_DOUBLE_MAT3x2 = 36683;
/*      */   public static final int GL_DOUBLE_MAT3x4 = 36684;
/*      */   public static final int GL_DOUBLE_MAT4x2 = 36685;
/*      */   public static final int GL_DOUBLE_MAT4x3 = 36686;
/*      */   public static final int GL_SAMPLE_SHADING = 35894;
/*      */   public static final int GL_MIN_SAMPLE_SHADING_VALUE = 35895;
/*      */   public static final int GL_ACTIVE_SUBROUTINES = 36325;
/*      */   public static final int GL_ACTIVE_SUBROUTINE_UNIFORMS = 36326;
/*      */   public static final int GL_ACTIVE_SUBROUTINE_UNIFORM_LOCATIONS = 36423;
/*      */   public static final int GL_ACTIVE_SUBROUTINE_MAX_LENGTH = 36424;
/*      */   public static final int GL_ACTIVE_SUBROUTINE_UNIFORM_MAX_LENGTH = 36425;
/*      */   public static final int GL_MAX_SUBROUTINES = 36327;
/*      */   public static final int GL_MAX_SUBROUTINE_UNIFORM_LOCATIONS = 36328;
/*      */   public static final int GL_NUM_COMPATIBLE_SUBROUTINES = 36426;
/*      */   public static final int GL_COMPATIBLE_SUBROUTINES = 36427;
/*      */   public static final int GL_PATCHES = 14;
/*      */   public static final int GL_PATCH_VERTICES = 36466;
/*      */   public static final int GL_PATCH_DEFAULT_INNER_LEVEL = 36467;
/*      */   public static final int GL_PATCH_DEFAULT_OUTER_LEVEL = 36468;
/*      */   public static final int GL_TESS_CONTROL_OUTPUT_VERTICES = 36469;
/*      */   public static final int GL_TESS_GEN_MODE = 36470;
/*      */   public static final int GL_TESS_GEN_SPACING = 36471;
/*      */   public static final int GL_TESS_GEN_VERTEX_ORDER = 36472;
/*      */   public static final int GL_TESS_GEN_POINT_MODE = 36473;
/*      */   public static final int GL_ISOLINES = 36474;
/*      */   public static final int GL_FRACTIONAL_ODD = 36475;
/*      */   public static final int GL_FRACTIONAL_EVEN = 36476;
/*      */   public static final int GL_MAX_PATCH_VERTICES = 36477;
/*      */   public static final int GL_MAX_TESS_GEN_LEVEL = 36478;
/*      */   public static final int GL_MAX_TESS_CONTROL_UNIFORM_COMPONENTS = 36479;
/*      */   public static final int GL_MAX_TESS_EVALUATION_UNIFORM_COMPONENTS = 36480;
/*      */   public static final int GL_MAX_TESS_CONTROL_TEXTURE_IMAGE_UNITS = 36481;
/*      */   public static final int GL_MAX_TESS_EVALUATION_TEXTURE_IMAGE_UNITS = 36482;
/*      */   public static final int GL_MAX_TESS_CONTROL_OUTPUT_COMPONENTS = 36483;
/*      */   public static final int GL_MAX_TESS_PATCH_COMPONENTS = 36484;
/*      */   public static final int GL_MAX_TESS_CONTROL_TOTAL_OUTPUT_COMPONENTS = 36485;
/*      */   public static final int GL_MAX_TESS_EVALUATION_OUTPUT_COMPONENTS = 36486;
/*      */   public static final int GL_MAX_TESS_CONTROL_UNIFORM_BLOCKS = 36489;
/*      */   public static final int GL_MAX_TESS_EVALUATION_UNIFORM_BLOCKS = 36490;
/*      */   public static final int GL_MAX_TESS_CONTROL_INPUT_COMPONENTS = 34924;
/*      */   public static final int GL_MAX_TESS_EVALUATION_INPUT_COMPONENTS = 34925;
/*      */   public static final int GL_MAX_COMBINED_TESS_CONTROL_UNIFORM_COMPONENTS = 36382;
/*      */   public static final int GL_MAX_COMBINED_TESS_EVALUATION_UNIFORM_COMPONENTS = 36383;
/*      */   public static final int GL_UNIFORM_BLOCK_REFERENCED_BY_TESS_CONTROL_SHADER = 34032;
/*      */   public static final int GL_UNIFORM_BLOCK_REFERENCED_BY_TESS_EVALUATION_SHADER = 34033;
/*      */   public static final int GL_TESS_EVALUATION_SHADER = 36487;
/*      */   public static final int GL_TESS_CONTROL_SHADER = 36488;
/*      */   public static final int GL_TEXTURE_CUBE_MAP_ARRAY = 36873;
/*      */   public static final int GL_TEXTURE_BINDING_CUBE_MAP_ARRAY = 36874;
/*      */   public static final int GL_PROXY_TEXTURE_CUBE_MAP_ARRAY = 36875;
/*      */   public static final int GL_SAMPLER_CUBE_MAP_ARRAY = 36876;
/*      */   public static final int GL_SAMPLER_CUBE_MAP_ARRAY_SHADOW = 36877;
/*      */   public static final int GL_INT_SAMPLER_CUBE_MAP_ARRAY = 36878;
/*      */   public static final int GL_UNSIGNED_INT_SAMPLER_CUBE_MAP_ARRAY = 36879;
/*      */   public static final int GL_MIN_PROGRAM_TEXTURE_GATHER_OFFSET = 36446;
/*      */   public static final int GL_MAX_PROGRAM_TEXTURE_GATHER_OFFSET = 36447;
/*      */   public static final int GL_TRANSFORM_FEEDBACK = 36386;
/*      */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_PAUSED = 36387;
/*      */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_ACTIVE = 36388;
/*      */   public static final int GL_TRANSFORM_FEEDBACK_BINDING = 36389;
/*      */   public static final int GL_MAX_TRANSFORM_FEEDBACK_BUFFERS = 36464;
/*      */   public static final int GL_MAX_VERTEX_STREAMS = 36465;
/*      */   
/*      */   static {
/*  196 */     GL.initialize();
/*      */   }
/*      */   protected GL40C() {
/*  199 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawArraysIndirect(@NativeType("GLenum") int mode, @NativeType("void const *") ByteBuffer indirect) {
/*  285 */     if (Checks.CHECKS) {
/*  286 */       Checks.check(indirect, 16);
/*      */     }
/*  288 */     nglDrawArraysIndirect(mode, MemoryUtil.memAddress(indirect));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawArraysIndirect(@NativeType("GLenum") int mode, @NativeType("void const *") long indirect) {
/*  316 */     nglDrawArraysIndirect(mode, indirect);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawArraysIndirect(@NativeType("GLenum") int mode, @NativeType("void const *") IntBuffer indirect) {
/*  344 */     if (Checks.CHECKS) {
/*  345 */       Checks.check(indirect, 4);
/*      */     }
/*  347 */     nglDrawArraysIndirect(mode, MemoryUtil.memAddress(indirect));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawElementsIndirect(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer indirect) {
/*  395 */     if (Checks.CHECKS) {
/*  396 */       Checks.check(indirect, 20);
/*      */     }
/*  398 */     nglDrawElementsIndirect(mode, type, MemoryUtil.memAddress(indirect));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawElementsIndirect(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") long indirect) {
/*  441 */     nglDrawElementsIndirect(mode, type, indirect);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawElementsIndirect(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer indirect) {
/*  484 */     if (Checks.CHECKS) {
/*  485 */       Checks.check(indirect, 5);
/*      */     }
/*  487 */     nglDrawElementsIndirect(mode, type, MemoryUtil.memAddress(indirect));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform1dv(@NativeType("GLint") int location, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  562 */     nglUniform1dv(location, value.remaining(), MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform2dv(@NativeType("GLint") int location, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  583 */     nglUniform2dv(location, value.remaining() >> 1, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform3dv(@NativeType("GLint") int location, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  604 */     nglUniform3dv(location, value.remaining() / 3, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform4dv(@NativeType("GLint") int location, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  625 */     nglUniform4dv(location, value.remaining() >> 2, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  647 */     nglUniformMatrix2dv(location, value.remaining() >> 2, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  669 */     nglUniformMatrix3dv(location, value.remaining() / 9, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  691 */     nglUniformMatrix4dv(location, value.remaining() >> 4, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2x3dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  713 */     nglUniformMatrix2x3dv(location, value.remaining() / 6, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2x4dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  735 */     nglUniformMatrix2x4dv(location, value.remaining() >> 3, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3x2dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  757 */     nglUniformMatrix3x2dv(location, value.remaining() / 6, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3x4dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  779 */     nglUniformMatrix3x4dv(location, value.remaining() / 12, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4x2dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  801 */     nglUniformMatrix4x2dv(location, value.remaining() >> 3, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4x3dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") DoubleBuffer value) {
/*  823 */     nglUniformMatrix4x3dv(location, value.remaining() / 12, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetUniformdv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLdouble *") DoubleBuffer params) {
/*  841 */     if (Checks.CHECKS) {
/*  842 */       Checks.check(params, 1);
/*      */     }
/*  844 */     nglGetUniformdv(program, location, MemoryUtil.memAddress(params));
/*      */   }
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
/*      */   public static double glGetUniformd(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
/*  857 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  859 */       DoubleBuffer params = stack.callocDouble(1);
/*  860 */       nglGetUniformdv(program, location, MemoryUtil.memAddress(params));
/*  861 */       return params.get(0);
/*      */     } finally {
/*  863 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("GLint")
/*      */   public static int glGetSubroutineUniformLocation(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLchar const *") ByteBuffer name) {
/*  894 */     if (Checks.CHECKS) {
/*  895 */       Checks.checkNT1(name);
/*      */     }
/*  897 */     return nglGetSubroutineUniformLocation(program, shadertype, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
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
/*      */   public static int glGetSubroutineUniformLocation(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLchar const *") CharSequence name) {
/*  911 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  913 */       stack.nASCII(name, true);
/*  914 */       long nameEncoded = stack.getPointerAddress();
/*  915 */       return nglGetSubroutineUniformLocation(program, shadertype, nameEncoded);
/*      */     } finally {
/*  917 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("GLuint")
/*      */   public static int glGetSubroutineIndex(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLchar const *") ByteBuffer name) {
/*  937 */     if (Checks.CHECKS) {
/*  938 */       Checks.checkNT1(name);
/*      */     }
/*  940 */     return nglGetSubroutineIndex(program, shadertype, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLuint")
/*      */   public static int glGetSubroutineIndex(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLchar const *") CharSequence name) {
/*  954 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  956 */       stack.nASCII(name, true);
/*  957 */       long nameEncoded = stack.getPointerAddress();
/*  958 */       return nglGetSubroutineIndex(program, shadertype, nameEncoded);
/*      */     } finally {
/*  960 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetActiveSubroutineUniformiv(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer values) {
/*  981 */     if (Checks.CHECKS) {
/*  982 */       Checks.check(values, 1);
/*      */     }
/*  984 */     nglGetActiveSubroutineUniformiv(program, shadertype, index, pname, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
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
/*      */   public static int glGetActiveSubroutineUniformi(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/*  999 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1001 */       IntBuffer values = stack.callocInt(1);
/* 1002 */       nglGetActiveSubroutineUniformiv(program, shadertype, index, pname, MemoryUtil.memAddress(values));
/* 1003 */       return values.get(0);
/*      */     } finally {
/* 1005 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetActiveSubroutineUniformName(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer name) {
/* 1030 */     if (Checks.CHECKS) {
/* 1031 */       Checks.checkSafe(length, 1);
/*      */     }
/* 1033 */     nglGetActiveSubroutineUniformName(program, shadertype, index, name.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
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
/*      */   public static String glGetActiveSubroutineUniformName(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @NativeType("GLsizei") int bufsize) {
/* 1048 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1050 */       IntBuffer length = stack.ints(0);
/* 1051 */       ByteBuffer name = stack.malloc(bufsize);
/* 1052 */       nglGetActiveSubroutineUniformName(program, shadertype, index, bufsize, MemoryUtil.memAddress(length), MemoryUtil.memAddress(name));
/* 1053 */       return MemoryUtil.memASCII(name, length.get(0));
/*      */     } finally {
/* 1055 */       stack.setPointer(stackPointer);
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
/*      */   public static String glGetActiveSubroutineUniformName(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index) {
/* 1070 */     return glGetActiveSubroutineUniformName(program, shadertype, index, glGetActiveSubroutineUniformi(program, shadertype, index, 35385));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetActiveSubroutineName(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer name) {
/* 1094 */     if (Checks.CHECKS) {
/* 1095 */       Checks.checkSafe(length, 1);
/*      */     }
/* 1097 */     nglGetActiveSubroutineName(program, shadertype, index, name.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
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
/*      */   public static String glGetActiveSubroutineName(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @NativeType("GLsizei") int bufsize) {
/* 1112 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1114 */       IntBuffer length = stack.ints(0);
/* 1115 */       ByteBuffer name = stack.malloc(bufsize);
/* 1116 */       nglGetActiveSubroutineName(program, shadertype, index, bufsize, MemoryUtil.memAddress(length), MemoryUtil.memAddress(name));
/* 1117 */       return MemoryUtil.memASCII(name, length.get(0));
/*      */     } finally {
/* 1119 */       stack.setPointer(stackPointer);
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
/*      */   public static String glGetActiveSubroutineName(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index) {
/* 1134 */     return glGetActiveSubroutineName(program, shadertype, index, glGetProgramStagei(program, shadertype, 36424));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformSubroutinesuiv(@NativeType("GLenum") int shadertype, @NativeType("GLuint const *") IntBuffer indices) {
/* 1155 */     nglUniformSubroutinesuiv(shadertype, indices.remaining(), MemoryUtil.memAddress(indices));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformSubroutinesui(@NativeType("GLenum") int shadertype, @NativeType("GLuint const *") int index) {
/* 1166 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1168 */       IntBuffer indices = stack.ints(index);
/* 1169 */       nglUniformSubroutinesuiv(shadertype, 1, MemoryUtil.memAddress(indices));
/*      */     } finally {
/* 1171 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetUniformSubroutineuiv(@NativeType("GLenum") int shadertype, @NativeType("GLint") int location, @NativeType("GLuint *") IntBuffer params) {
/* 1190 */     if (Checks.CHECKS) {
/* 1191 */       Checks.check(params, 1);
/*      */     }
/* 1193 */     nglGetUniformSubroutineuiv(shadertype, location, MemoryUtil.memAddress(params));
/*      */   }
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
/*      */   public static int glGetUniformSubroutineui(@NativeType("GLenum") int shadertype, @NativeType("GLint") int location) {
/* 1206 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1208 */       IntBuffer params = stack.callocInt(1);
/* 1209 */       nglGetUniformSubroutineuiv(shadertype, location, MemoryUtil.memAddress(params));
/* 1210 */       return params.get(0);
/*      */     } finally {
/* 1212 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetProgramStageiv(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer values) {
/* 1232 */     if (Checks.CHECKS) {
/* 1233 */       Checks.check(values, 1);
/*      */     }
/* 1235 */     nglGetProgramStageiv(program, shadertype, pname, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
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
/*      */   public static int glGetProgramStagei(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLenum") int pname) {
/* 1249 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1251 */       IntBuffer values = stack.callocInt(1);
/* 1252 */       nglGetProgramStageiv(program, shadertype, pname, MemoryUtil.memAddress(values));
/* 1253 */       return values.get(0);
/*      */     } finally {
/* 1255 */       stack.setPointer(stackPointer);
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
/*      */   public static void glPatchParameterfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer values) {
/* 1285 */     if (Checks.CHECKS && 
/* 1286 */       Checks.DEBUG) {
/* 1287 */       Checks.check(values, GL11.glGetInteger(36466));
/*      */     }
/*      */     
/* 1290 */     nglPatchParameterfv(pname, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteTransformFeedbacks(@NativeType("GLuint const *") IntBuffer ids) {
/* 1322 */     nglDeleteTransformFeedbacks(ids.remaining(), MemoryUtil.memAddress(ids));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteTransformFeedbacks(@NativeType("GLuint const *") int id) {
/* 1331 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1333 */       IntBuffer ids = stack.ints(id);
/* 1334 */       nglDeleteTransformFeedbacks(1, MemoryUtil.memAddress(ids));
/*      */     } finally {
/* 1336 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGenTransformFeedbacks(@NativeType("GLuint *") IntBuffer ids) {
/* 1357 */     nglGenTransformFeedbacks(ids.remaining(), MemoryUtil.memAddress(ids));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGenTransformFeedbacks() {
/* 1367 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1369 */       IntBuffer ids = stack.callocInt(1);
/* 1370 */       nglGenTransformFeedbacks(1, MemoryUtil.memAddress(ids));
/* 1371 */       return ids.get(0);
/*      */     } finally {
/* 1373 */       stack.setPointer(stackPointer);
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
/*      */   public static void glGetQueryIndexediv(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1485 */     if (Checks.CHECKS) {
/* 1486 */       Checks.check(params, 1);
/*      */     }
/* 1488 */     nglGetQueryIndexediv(target, index, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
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
/*      */   public static int glGetQueryIndexedi(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 1502 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1504 */       IntBuffer params = stack.callocInt(1);
/* 1505 */       nglGetQueryIndexediv(target, index, pname, MemoryUtil.memAddress(params));
/* 1506 */       return params.get(0);
/*      */     } finally {
/* 1508 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawArraysIndirect(@NativeType("GLenum") int mode, @NativeType("void const *") int[] indirect) {
/* 1518 */     long __functionAddress = (GL.getICD()).glDrawArraysIndirect;
/* 1519 */     if (Checks.CHECKS) {
/* 1520 */       Checks.check(__functionAddress);
/* 1521 */       Checks.check(indirect, 4);
/*      */     } 
/* 1523 */     JNI.callPV(mode, indirect, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDrawElementsIndirect(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") int[] indirect) {
/* 1532 */     long __functionAddress = (GL.getICD()).glDrawElementsIndirect;
/* 1533 */     if (Checks.CHECKS) {
/* 1534 */       Checks.check(__functionAddress);
/* 1535 */       Checks.check(indirect, 5);
/*      */     } 
/* 1537 */     JNI.callPV(mode, type, indirect, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform1dv(@NativeType("GLint") int location, @NativeType("GLdouble const *") double[] value) {
/* 1546 */     long __functionAddress = (GL.getICD()).glUniform1dv;
/* 1547 */     if (Checks.CHECKS) {
/* 1548 */       Checks.check(__functionAddress);
/*      */     }
/* 1550 */     JNI.callPV(location, value.length, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform2dv(@NativeType("GLint") int location, @NativeType("GLdouble const *") double[] value) {
/* 1559 */     long __functionAddress = (GL.getICD()).glUniform2dv;
/* 1560 */     if (Checks.CHECKS) {
/* 1561 */       Checks.check(__functionAddress);
/*      */     }
/* 1563 */     JNI.callPV(location, value.length >> 1, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform3dv(@NativeType("GLint") int location, @NativeType("GLdouble const *") double[] value) {
/* 1572 */     long __functionAddress = (GL.getICD()).glUniform3dv;
/* 1573 */     if (Checks.CHECKS) {
/* 1574 */       Checks.check(__functionAddress);
/*      */     }
/* 1576 */     JNI.callPV(location, value.length / 3, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniform4dv(@NativeType("GLint") int location, @NativeType("GLdouble const *") double[] value) {
/* 1585 */     long __functionAddress = (GL.getICD()).glUniform4dv;
/* 1586 */     if (Checks.CHECKS) {
/* 1587 */       Checks.check(__functionAddress);
/*      */     }
/* 1589 */     JNI.callPV(location, value.length >> 2, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1598 */     long __functionAddress = (GL.getICD()).glUniformMatrix2dv;
/* 1599 */     if (Checks.CHECKS) {
/* 1600 */       Checks.check(__functionAddress);
/*      */     }
/* 1602 */     JNI.callPV(location, value.length >> 2, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1611 */     long __functionAddress = (GL.getICD()).glUniformMatrix3dv;
/* 1612 */     if (Checks.CHECKS) {
/* 1613 */       Checks.check(__functionAddress);
/*      */     }
/* 1615 */     JNI.callPV(location, value.length / 9, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1624 */     long __functionAddress = (GL.getICD()).glUniformMatrix4dv;
/* 1625 */     if (Checks.CHECKS) {
/* 1626 */       Checks.check(__functionAddress);
/*      */     }
/* 1628 */     JNI.callPV(location, value.length >> 4, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2x3dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1637 */     long __functionAddress = (GL.getICD()).glUniformMatrix2x3dv;
/* 1638 */     if (Checks.CHECKS) {
/* 1639 */       Checks.check(__functionAddress);
/*      */     }
/* 1641 */     JNI.callPV(location, value.length / 6, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix2x4dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1650 */     long __functionAddress = (GL.getICD()).glUniformMatrix2x4dv;
/* 1651 */     if (Checks.CHECKS) {
/* 1652 */       Checks.check(__functionAddress);
/*      */     }
/* 1654 */     JNI.callPV(location, value.length >> 3, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3x2dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1663 */     long __functionAddress = (GL.getICD()).glUniformMatrix3x2dv;
/* 1664 */     if (Checks.CHECKS) {
/* 1665 */       Checks.check(__functionAddress);
/*      */     }
/* 1667 */     JNI.callPV(location, value.length / 6, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix3x4dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1676 */     long __functionAddress = (GL.getICD()).glUniformMatrix3x4dv;
/* 1677 */     if (Checks.CHECKS) {
/* 1678 */       Checks.check(__functionAddress);
/*      */     }
/* 1680 */     JNI.callPV(location, value.length / 12, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4x2dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1689 */     long __functionAddress = (GL.getICD()).glUniformMatrix4x2dv;
/* 1690 */     if (Checks.CHECKS) {
/* 1691 */       Checks.check(__functionAddress);
/*      */     }
/* 1693 */     JNI.callPV(location, value.length >> 3, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformMatrix4x3dv(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLdouble const *") double[] value) {
/* 1702 */     long __functionAddress = (GL.getICD()).glUniformMatrix4x3dv;
/* 1703 */     if (Checks.CHECKS) {
/* 1704 */       Checks.check(__functionAddress);
/*      */     }
/* 1706 */     JNI.callPV(location, value.length / 12, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetUniformdv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLdouble *") double[] params) {
/* 1715 */     long __functionAddress = (GL.getICD()).glGetUniformdv;
/* 1716 */     if (Checks.CHECKS) {
/* 1717 */       Checks.check(__functionAddress);
/* 1718 */       Checks.check(params, 1);
/*      */     } 
/* 1720 */     JNI.callPV(program, location, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetActiveSubroutineUniformiv(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] values) {
/* 1729 */     long __functionAddress = (GL.getICD()).glGetActiveSubroutineUniformiv;
/* 1730 */     if (Checks.CHECKS) {
/* 1731 */       Checks.check(__functionAddress);
/* 1732 */       Checks.check(values, 1);
/*      */     } 
/* 1734 */     JNI.callPV(program, shadertype, index, pname, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetActiveSubroutineUniformName(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer name) {
/* 1743 */     long __functionAddress = (GL.getICD()).glGetActiveSubroutineUniformName;
/* 1744 */     if (Checks.CHECKS) {
/* 1745 */       Checks.check(__functionAddress);
/* 1746 */       Checks.checkSafe(length, 1);
/*      */     } 
/* 1748 */     JNI.callPPV(program, shadertype, index, name.remaining(), length, MemoryUtil.memAddress(name), __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetActiveSubroutineName(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer name) {
/* 1757 */     long __functionAddress = (GL.getICD()).glGetActiveSubroutineName;
/* 1758 */     if (Checks.CHECKS) {
/* 1759 */       Checks.check(__functionAddress);
/* 1760 */       Checks.checkSafe(length, 1);
/*      */     } 
/* 1762 */     JNI.callPPV(program, shadertype, index, name.remaining(), length, MemoryUtil.memAddress(name), __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glUniformSubroutinesuiv(@NativeType("GLenum") int shadertype, @NativeType("GLuint const *") int[] indices) {
/* 1771 */     long __functionAddress = (GL.getICD()).glUniformSubroutinesuiv;
/* 1772 */     if (Checks.CHECKS) {
/* 1773 */       Checks.check(__functionAddress);
/*      */     }
/* 1775 */     JNI.callPV(shadertype, indices.length, indices, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetUniformSubroutineuiv(@NativeType("GLenum") int shadertype, @NativeType("GLint") int location, @NativeType("GLuint *") int[] params) {
/* 1784 */     long __functionAddress = (GL.getICD()).glGetUniformSubroutineuiv;
/* 1785 */     if (Checks.CHECKS) {
/* 1786 */       Checks.check(__functionAddress);
/* 1787 */       Checks.check(params, 1);
/*      */     } 
/* 1789 */     JNI.callPV(shadertype, location, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetProgramStageiv(@NativeType("GLuint") int program, @NativeType("GLenum") int shadertype, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] values) {
/* 1798 */     long __functionAddress = (GL.getICD()).glGetProgramStageiv;
/* 1799 */     if (Checks.CHECKS) {
/* 1800 */       Checks.check(__functionAddress);
/* 1801 */       Checks.check(values, 1);
/*      */     } 
/* 1803 */     JNI.callPV(program, shadertype, pname, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPatchParameterfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] values) {
/* 1812 */     long __functionAddress = (GL.getICD()).glPatchParameterfv;
/* 1813 */     if (Checks.CHECKS) {
/* 1814 */       Checks.check(__functionAddress);
/* 1815 */       if (Checks.DEBUG) {
/* 1816 */         Checks.check(values, GL11.glGetInteger(36466));
/*      */       }
/*      */     } 
/* 1819 */     JNI.callPV(pname, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteTransformFeedbacks(@NativeType("GLuint const *") int[] ids) {
/* 1828 */     long __functionAddress = (GL.getICD()).glDeleteTransformFeedbacks;
/* 1829 */     if (Checks.CHECKS) {
/* 1830 */       Checks.check(__functionAddress);
/*      */     }
/* 1832 */     JNI.callPV(ids.length, ids, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenTransformFeedbacks(@NativeType("GLuint *") int[] ids) {
/* 1841 */     long __functionAddress = (GL.getICD()).glGenTransformFeedbacks;
/* 1842 */     if (Checks.CHECKS) {
/* 1843 */       Checks.check(__functionAddress);
/*      */     }
/* 1845 */     JNI.callPV(ids.length, ids, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryIndexediv(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1854 */     long __functionAddress = (GL.getICD()).glGetQueryIndexediv;
/* 1855 */     if (Checks.CHECKS) {
/* 1856 */       Checks.check(__functionAddress);
/* 1857 */       Checks.check(params, 1);
/*      */     } 
/* 1859 */     JNI.callPV(target, index, pname, params, __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void glBlendEquationi(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void glBlendEquationSeparatei(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3);
/*      */   
/*      */   public static native void glBlendFunci(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3);
/*      */   
/*      */   public static native void glBlendFuncSeparatei(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLenum") int paramInt5);
/*      */   
/*      */   public static native void nglDrawArraysIndirect(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglDrawElementsIndirect(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glUniform1d(@NativeType("GLint") int paramInt, @NativeType("GLdouble") double paramDouble);
/*      */   
/*      */   public static native void glUniform2d(@NativeType("GLint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*      */   
/*      */   public static native void glUniform3d(@NativeType("GLint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*      */   
/*      */   public static native void glUniform4d(@NativeType("GLint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*      */   
/*      */   public static native void nglUniform1dv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform2dv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform3dv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniform4dv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix2dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix3dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix4dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix2x3dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix2x4dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix3x2dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix3x4dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix4x2dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglUniformMatrix4x3dv(int paramInt1, int paramInt2, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglGetUniformdv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glMinSampleShading(@NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native int nglGetSubroutineUniformLocation(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native int nglGetSubroutineIndex(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetActiveSubroutineUniformiv(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetActiveSubroutineUniformName(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void nglGetActiveSubroutineName(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void nglUniformSubroutinesuiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetUniformSubroutineuiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramStageiv(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glPatchParameteri(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2);
/*      */   
/*      */   public static native void nglPatchParameterfv(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glBindTransformFeedback(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglDeleteTransformFeedbacks(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGenTransformFeedbacks(int paramInt, long paramLong);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsTransformFeedback(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glPauseTransformFeedback();
/*      */   
/*      */   public static native void glResumeTransformFeedback();
/*      */   
/*      */   public static native void glDrawTransformFeedback(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glDrawTransformFeedbackStream(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glBeginQueryIndexed(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glEndQueryIndexed(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglGetQueryIndexediv(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL40C.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */