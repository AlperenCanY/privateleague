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
/*     */ public class EXTDrawBuffers2
/*     */ {
/*     */   static {
/*  30 */     GL.initialize();
/*     */   }
/*     */   protected EXTDrawBuffers2() {
/*  33 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  37 */     return Checks.checkFunctions(new long[] { caps.glColorMaskIndexedEXT, caps.glGetBooleanIndexedvEXT, caps.glGetIntegerIndexedvEXT, caps.glEnableIndexedEXT, caps.glDisableIndexedEXT, caps.glIsEnabledIndexedEXT });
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
/*     */   public static void glGetBooleanIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLboolean *") ByteBuffer data) {
/*  52 */     if (Checks.CHECKS) {
/*  53 */       Checks.check(data, 1);
/*     */     }
/*  55 */     nglGetBooleanIndexedvEXT(target, index, MemoryUtil.memAddress(data));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static boolean glGetBooleanIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/*  60 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  62 */       ByteBuffer data = stack.calloc(1);
/*  63 */       nglGetBooleanIndexedvEXT(target, index, MemoryUtil.memAddress(data));
/*  64 */       return (data.get(0) != 0);
/*     */     } finally {
/*  66 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetIntegerIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer data) {
/*  75 */     if (Checks.CHECKS) {
/*  76 */       Checks.check(data, 1);
/*     */     }
/*  78 */     nglGetIntegerIndexedvEXT(target, index, MemoryUtil.memAddress(data));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetIntegerIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/*  83 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  85 */       IntBuffer data = stack.callocInt(1);
/*  86 */       nglGetIntegerIndexedvEXT(target, index, MemoryUtil.memAddress(data));
/*  87 */       return data.get(0);
/*     */     } finally {
/*  89 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */   public static void glGetIntegerIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") int[] data) {
/* 108 */     long __functionAddress = (GL.getICD()).glGetIntegerIndexedvEXT;
/* 109 */     if (Checks.CHECKS) {
/* 110 */       Checks.check(__functionAddress);
/* 111 */       Checks.check(data, 1);
/*     */     } 
/* 113 */     JNI.callPV(target, index, data, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glColorMaskIndexedEXT(@NativeType("GLuint") int paramInt, @NativeType("GLboolean") boolean paramBoolean1, @NativeType("GLboolean") boolean paramBoolean2, @NativeType("GLboolean") boolean paramBoolean3, @NativeType("GLboolean") boolean paramBoolean4);
/*     */   
/*     */   public static native void nglGetBooleanIndexedvEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetIntegerIndexedvEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glEnableIndexedEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void glDisableIndexedEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsEnabledIndexedEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTDrawBuffers2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */