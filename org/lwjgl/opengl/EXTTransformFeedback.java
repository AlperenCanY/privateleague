/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EXTTransformFeedback
/*     */ {
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_EXT = 35982;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_START_EXT = 35972;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_SIZE_EXT = 35973;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_BINDING_EXT = 35983;
/*     */   public static final int GL_INTERLEAVED_ATTRIBS_EXT = 35980;
/*     */   public static final int GL_SEPARATE_ATTRIBS_EXT = 35981;
/*     */   public static final int GL_PRIMITIVES_GENERATED_EXT = 35975;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_PRIMITIVES_WRITTEN_EXT = 35976;
/*     */   public static final int GL_RASTERIZER_DISCARD_EXT = 35977;
/*     */   public static final int GL_MAX_TRANSFORM_FEEDBACK_INTERLEAVED_COMPONENTS_EXT = 35978;
/*     */   public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_ATTRIBS_EXT = 35979;
/*     */   public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_COMPONENTS_EXT = 35968;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_VARYINGS_EXT = 35971;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_MODE_EXT = 35967;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_VARYING_MAX_LENGTH_EXT = 35958;
/*     */   
/*     */   static {
/*  90 */     GL.initialize();
/*     */   }
/*     */   protected EXTTransformFeedback() {
/*  93 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  97 */     return Checks.checkFunctions(new long[] { caps.glBindBufferRangeEXT, caps.glBindBufferOffsetEXT, caps.glBindBufferBaseEXT, caps.glBeginTransformFeedbackEXT, caps.glEndTransformFeedbackEXT, caps.glTransformFeedbackVaryingsEXT, caps.glGetTransformFeedbackVaryingEXT, caps.glGetIntegerIndexedvEXT, caps.glGetBooleanIndexedvEXT });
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
/*     */   public static void glTransformFeedbackVaryingsEXT(@NativeType("GLuint") int program, @NativeType("GLchar const * const *") PointerBuffer varyings, @NativeType("GLenum") int bufferMode) {
/* 128 */     nglTransformFeedbackVaryingsEXT(program, varyings.remaining(), MemoryUtil.memAddress((CustomBuffer)varyings), bufferMode);
/*     */   }
/*     */   
/*     */   public static void glTransformFeedbackVaryingsEXT(@NativeType("GLuint") int program, @NativeType("GLchar const * const *") CharSequence[] varyings, @NativeType("GLenum") int bufferMode) {
/* 132 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 134 */       long varyingsAddress = APIUtil.apiArray(stack, MemoryUtil::memASCII, varyings);
/* 135 */       nglTransformFeedbackVaryingsEXT(program, varyings.length, varyingsAddress, bufferMode);
/* 136 */       APIUtil.apiArrayFree(varyingsAddress, varyings.length);
/*     */     } finally {
/* 138 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void glTransformFeedbackVaryingsEXT(@NativeType("GLuint") int program, @NativeType("GLchar const * const *") CharSequence varying, @NativeType("GLenum") int bufferMode) {
/* 143 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 145 */       long varyingsAddress = APIUtil.apiArray(stack, MemoryUtil::memASCII, new CharSequence[] { varying });
/* 146 */       nglTransformFeedbackVaryingsEXT(program, 1, varyingsAddress, bufferMode);
/* 147 */       APIUtil.apiArrayFree(varyingsAddress, 1);
/*     */     } finally {
/* 149 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetTransformFeedbackVaryingEXT(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLsizei *") IntBuffer size, @NativeType("GLenum *") IntBuffer type, @NativeType("GLchar *") ByteBuffer name) {
/* 158 */     if (Checks.CHECKS) {
/* 159 */       Checks.checkSafe(length, 1);
/* 160 */       Checks.check(size, 1);
/* 161 */       Checks.check(type, 1);
/*     */     } 
/* 163 */     nglGetTransformFeedbackVaryingEXT(program, index, name.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static String glGetTransformFeedbackVaryingEXT(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLsizei") int bufSize, @NativeType("GLsizei *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/* 168 */     if (Checks.CHECKS) {
/* 169 */       Checks.check(size, 1);
/* 170 */       Checks.check(type, 1);
/*     */     } 
/* 172 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 174 */       IntBuffer length = stack.ints(0);
/* 175 */       ByteBuffer name = stack.malloc(bufSize);
/* 176 */       nglGetTransformFeedbackVaryingEXT(program, index, bufSize, MemoryUtil.memAddress(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name));
/* 177 */       return MemoryUtil.memASCII(name, length.get(0));
/*     */     } finally {
/* 179 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static String glGetTransformFeedbackVaryingEXT(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @NativeType("GLsizei *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
/* 185 */     return glGetTransformFeedbackVaryingEXT(program, index, (GL.getCapabilities()).OpenGL20 ? 
/* 186 */         GL20.glGetProgrami(program, 35958) : 
/* 187 */         ARBShaderObjects.glGetObjectParameteriARB(program, 35958), size, type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetIntegerIndexedvEXT(int target, int index, long data) {
/* 193 */     EXTDrawBuffers2.nglGetIntegerIndexedvEXT(target, index, data);
/*     */   }
/*     */   
/*     */   public static void glGetIntegerIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer data) {
/* 197 */     EXTDrawBuffers2.glGetIntegerIndexedvEXT(target, index, data);
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetIntegerIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 202 */     return EXTDrawBuffers2.glGetIntegerIndexedEXT(target, index);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetBooleanIndexedvEXT(int target, int index, long data) {
/* 208 */     EXTDrawBuffers2.nglGetBooleanIndexedvEXT(target, index, data);
/*     */   }
/*     */   
/*     */   public static void glGetBooleanIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLboolean *") ByteBuffer data) {
/* 212 */     EXTDrawBuffers2.glGetBooleanIndexedvEXT(target, index, data);
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static boolean glGetBooleanIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 217 */     return EXTDrawBuffers2.glGetBooleanIndexedEXT(target, index);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetTransformFeedbackVaryingEXT(@NativeType("GLuint") int program, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLsizei *") int[] size, @NativeType("GLenum *") int[] type, @NativeType("GLchar *") ByteBuffer name) {
/* 222 */     long __functionAddress = (GL.getICD()).glGetTransformFeedbackVaryingEXT;
/* 223 */     if (Checks.CHECKS) {
/* 224 */       Checks.check(__functionAddress);
/* 225 */       Checks.checkSafe(length, 1);
/* 226 */       Checks.check(size, 1);
/* 227 */       Checks.check(type, 1);
/*     */     } 
/* 229 */     JNI.callPPPPV(program, index, name.remaining(), length, size, type, MemoryUtil.memAddress(name), __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetIntegerIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") int[] data) {
/* 234 */     EXTDrawBuffers2.glGetIntegerIndexedvEXT(target, index, data);
/*     */   }
/*     */   
/*     */   public static native void glBindBufferRangeEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLintptr") long paramLong1, @NativeType("GLsizeiptr") long paramLong2);
/*     */   
/*     */   public static native void glBindBufferOffsetEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLintptr") long paramLong);
/*     */   
/*     */   public static native void glBindBufferBaseEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*     */   
/*     */   public static native void glBeginTransformFeedbackEXT(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   public static native void glEndTransformFeedbackEXT();
/*     */   
/*     */   public static native void nglTransformFeedbackVaryingsEXT(int paramInt1, int paramInt2, long paramLong, int paramInt3);
/*     */   
/*     */   public static native void nglGetTransformFeedbackVaryingEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTTransformFeedback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */