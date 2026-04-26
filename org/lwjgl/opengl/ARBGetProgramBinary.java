/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ARBGetProgramBinary
/*     */ {
/*     */   public static final int GL_PROGRAM_BINARY_RETRIEVABLE_HINT = 33367;
/*     */   public static final int GL_PROGRAM_BINARY_LENGTH = 34625;
/*     */   public static final int GL_NUM_PROGRAM_BINARY_FORMATS = 34814;
/*     */   public static final int GL_PROGRAM_BINARY_FORMATS = 34815;
/*     */   
/*     */   static {
/*  46 */     GL.initialize();
/*     */   }
/*     */   protected ARBGetProgramBinary() {
/*  49 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  53 */     return Checks.checkFunctions(new long[] { caps.glGetProgramBinary, caps.glProgramBinary, caps.glProgramParameteri });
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
/*     */   public static void nglGetProgramBinary(int program, int bufSize, long length, long binaryFormat, long binary) {
/*  66 */     GL41C.nglGetProgramBinary(program, bufSize, length, binaryFormat, binary);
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
/*     */   public static void glGetProgramBinary(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLenum *") IntBuffer binaryFormat, @NativeType("void *") ByteBuffer binary) {
/*  78 */     GL41C.glGetProgramBinary(program, length, binaryFormat, binary);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglProgramBinary(int program, int binaryFormat, long binary, int length) {
/*  89 */     GL41C.nglProgramBinary(program, binaryFormat, binary, length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glProgramBinary(@NativeType("GLuint") int program, @NativeType("GLenum") int binaryFormat, @NativeType("void const *") ByteBuffer binary) {
/* 100 */     GL41C.glProgramBinary(program, binaryFormat, binary);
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
/*     */   public static void glProgramParameteri(@NativeType("GLuint") int program, @NativeType("GLenum") int pname, @NativeType("GLint") int value) {
/* 113 */     GL41C.glProgramParameteri(program, pname, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetProgramBinary(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLenum *") int[] binaryFormat, @NativeType("void *") ByteBuffer binary) {
/* 118 */     GL41C.glGetProgramBinary(program, length, binaryFormat, binary);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBGetProgramBinary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */