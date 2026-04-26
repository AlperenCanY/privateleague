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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ARBGLSPIRV
/*     */ {
/*     */   public static final int GL_SHADER_BINARY_FORMAT_SPIR_V_ARB = 38225;
/*     */   public static final int GL_SPIR_V_BINARY_ARB = 38226;
/*     */   
/*     */   static {
/*  41 */     GL.initialize();
/*     */   }
/*     */   protected ARBGLSPIRV() {
/*  44 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  48 */     return Checks.checkFunctions(new long[] { caps.glSpecializeShaderARB });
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
/*     */   public static void glSpecializeShaderARB(@NativeType("GLuint") int shader, @NativeType("GLchar const *") ByteBuffer pEntryPoint, @NativeType("GLuint const *") IntBuffer pConstantIndex, @NativeType("GLuint const *") IntBuffer pConstantValue) {
/*  93 */     if (Checks.CHECKS) {
/*  94 */       Checks.checkNT1(pEntryPoint);
/*  95 */       Checks.check(pConstantValue, pConstantIndex.remaining());
/*     */     } 
/*  97 */     nglSpecializeShaderARB(shader, MemoryUtil.memAddress(pEntryPoint), pConstantIndex.remaining(), MemoryUtil.memAddress(pConstantIndex), MemoryUtil.memAddress(pConstantValue));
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSpecializeShaderARB(@NativeType("GLuint") int shader, @NativeType("GLchar const *") CharSequence pEntryPoint, @NativeType("GLuint const *") IntBuffer pConstantIndex, @NativeType("GLuint const *") IntBuffer pConstantValue) {
/* 131 */     if (Checks.CHECKS) {
/* 132 */       Checks.check(pConstantValue, pConstantIndex.remaining());
/*     */     }
/* 134 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 136 */       stack.nUTF8(pEntryPoint, true);
/* 137 */       long pEntryPointEncoded = stack.getPointerAddress();
/* 138 */       nglSpecializeShaderARB(shader, pEntryPointEncoded, pConstantIndex.remaining(), MemoryUtil.memAddress(pConstantIndex), MemoryUtil.memAddress(pConstantValue));
/*     */     } finally {
/* 140 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSpecializeShaderARB(@NativeType("GLuint") int shader, @NativeType("GLchar const *") ByteBuffer pEntryPoint, @NativeType("GLuint const *") int[] pConstantIndex, @NativeType("GLuint const *") int[] pConstantValue) {
/* 146 */     long __functionAddress = (GL.getICD()).glSpecializeShaderARB;
/* 147 */     if (Checks.CHECKS) {
/* 148 */       Checks.check(__functionAddress);
/* 149 */       Checks.checkNT1(pEntryPoint);
/* 150 */       Checks.check(pConstantValue, pConstantIndex.length);
/*     */     } 
/* 152 */     JNI.callPPPV(shader, MemoryUtil.memAddress(pEntryPoint), pConstantIndex.length, pConstantIndex, pConstantValue, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSpecializeShaderARB(@NativeType("GLuint") int shader, @NativeType("GLchar const *") CharSequence pEntryPoint, @NativeType("GLuint const *") int[] pConstantIndex, @NativeType("GLuint const *") int[] pConstantValue) {
/* 157 */     long __functionAddress = (GL.getICD()).glSpecializeShaderARB;
/* 158 */     if (Checks.CHECKS) {
/* 159 */       Checks.check(__functionAddress);
/* 160 */       Checks.check(pConstantValue, pConstantIndex.length);
/*     */     } 
/* 162 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 164 */       stack.nUTF8(pEntryPoint, true);
/* 165 */       long pEntryPointEncoded = stack.getPointerAddress();
/* 166 */       JNI.callPPPV(shader, pEntryPointEncoded, pConstantIndex.length, pConstantIndex, pConstantValue, __functionAddress);
/*     */     } finally {
/* 168 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static native void nglSpecializeShaderARB(int paramInt1, long paramLong1, int paramInt2, long paramLong2, long paramLong3);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBGLSPIRV.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */