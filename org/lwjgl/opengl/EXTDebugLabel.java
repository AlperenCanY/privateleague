/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.system.Checks;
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
/*     */ public class EXTDebugLabel
/*     */ {
/*     */   public static final int GL_BUFFER_OBJECT_EXT = 37201;
/*     */   public static final int GL_SHADER_OBJECT_EXT = 35656;
/*     */   public static final int GL_PROGRAM_OBJECT_EXT = 35648;
/*     */   public static final int GL_VERTEX_ARRAY_OBJECT_EXT = 37204;
/*     */   public static final int GL_QUERY_OBJECT_EXT = 37203;
/*     */   public static final int GL_PROGRAM_PIPELINE_OBJECT_EXT = 35407;
/*     */   
/*     */   static {
/*  40 */     GL.initialize();
/*     */   }
/*     */   protected EXTDebugLabel() {
/*  43 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  47 */     return Checks.checkFunctions(new long[] { caps.glLabelObjectEXT, caps.glGetObjectLabelEXT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glLabelObjectEXT(@NativeType("GLenum") int type, @NativeType("GLuint") int object, @NativeType("GLchar const *") ByteBuffer label) {
/*  57 */     nglLabelObjectEXT(type, object, label.remaining(), MemoryUtil.memAddress(label));
/*     */   }
/*     */   
/*     */   public static void glLabelObjectEXT(@NativeType("GLenum") int type, @NativeType("GLuint") int object, @NativeType("GLchar const *") CharSequence label) {
/*  61 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  63 */       int labelEncodedLength = stack.nUTF8(label, false);
/*  64 */       long labelEncoded = stack.getPointerAddress();
/*  65 */       nglLabelObjectEXT(type, object, labelEncodedLength, labelEncoded);
/*     */     } finally {
/*  67 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetObjectLabelEXT(@NativeType("GLenum") int type, @NativeType("GLuint") int object, @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer label) {
/*  76 */     if (Checks.CHECKS) {
/*  77 */       Checks.check(length, 1);
/*     */     }
/*  79 */     nglGetObjectLabelEXT(type, object, label.remaining(), MemoryUtil.memAddress(length), MemoryUtil.memAddress(label));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static String glGetObjectLabelEXT(@NativeType("GLenum") int type, @NativeType("GLuint") int object, @NativeType("GLsizei") int bufSize) {
/*  84 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  86 */       IntBuffer length = stack.ints(0);
/*  87 */       ByteBuffer label = stack.malloc(bufSize);
/*  88 */       nglGetObjectLabelEXT(type, object, bufSize, MemoryUtil.memAddress(length), MemoryUtil.memAddress(label));
/*  89 */       return MemoryUtil.memUTF8(label, length.get(0));
/*     */     } finally {
/*  91 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetObjectLabelEXT(@NativeType("GLenum") int type, @NativeType("GLuint") int object, @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer label) {
/*  97 */     long __functionAddress = (GL.getICD()).glGetObjectLabelEXT;
/*  98 */     if (Checks.CHECKS) {
/*  99 */       Checks.check(__functionAddress);
/* 100 */       Checks.check(length, 1);
/*     */     } 
/* 102 */     JNI.callPPV(type, object, label.remaining(), length, MemoryUtil.memAddress(label), __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglLabelObjectEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void nglGetObjectLabelEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTDebugLabel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */