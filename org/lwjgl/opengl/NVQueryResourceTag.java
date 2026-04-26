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
/*     */ public class NVQueryResourceTag
/*     */ {
/*     */   static {
/*  28 */     GL.initialize();
/*     */   }
/*     */   protected NVQueryResourceTag() {
/*  31 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  35 */     return Checks.checkFunctions(new long[] { caps.glGenQueryResourceTagNV, caps.glDeleteQueryResourceTagNV, caps.glQueryResourceTagNV });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenQueryResourceTagNV(@NativeType("GLuint *") IntBuffer tagIds) {
/*  45 */     nglGenQueryResourceTagNV(tagIds.remaining(), MemoryUtil.memAddress(tagIds));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenQueryResourceTagNV() {
/*  50 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  52 */       IntBuffer tagIds = stack.callocInt(1);
/*  53 */       nglGenQueryResourceTagNV(1, MemoryUtil.memAddress(tagIds));
/*  54 */       return tagIds.get(0);
/*     */     } finally {
/*  56 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteQueryResourceTagNV(@NativeType("GLuint const *") IntBuffer tagIds) {
/*  65 */     nglDeleteQueryResourceTagNV(tagIds.remaining(), MemoryUtil.memAddress(tagIds));
/*     */   }
/*     */   
/*     */   public static void glDeleteQueryResourceTagNV(@NativeType("GLuint const *") int tagId) {
/*  69 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  71 */       IntBuffer tagIds = stack.ints(tagId);
/*  72 */       nglDeleteQueryResourceTagNV(1, MemoryUtil.memAddress(tagIds));
/*     */     } finally {
/*  74 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glQueryResourceTagNV(@NativeType("GLuint") int tagId, @NativeType("GLchar const *") ByteBuffer tagString) {
/*  83 */     if (Checks.CHECKS) {
/*  84 */       Checks.checkNT1(tagString);
/*     */     }
/*  86 */     nglQueryResourceTagNV(tagId, MemoryUtil.memAddress(tagString));
/*     */   }
/*     */   
/*     */   public static void glQueryResourceTagNV(@NativeType("GLuint") int tagId, @NativeType("GLchar const *") CharSequence tagString) {
/*  90 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  92 */       stack.nASCII(tagString, true);
/*  93 */       long tagStringEncoded = stack.getPointerAddress();
/*  94 */       nglQueryResourceTagNV(tagId, tagStringEncoded);
/*     */     } finally {
/*  96 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenQueryResourceTagNV(@NativeType("GLuint *") int[] tagIds) {
/* 102 */     long __functionAddress = (GL.getICD()).glGenQueryResourceTagNV;
/* 103 */     if (Checks.CHECKS) {
/* 104 */       Checks.check(__functionAddress);
/*     */     }
/* 106 */     JNI.callPV(tagIds.length, tagIds, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteQueryResourceTagNV(@NativeType("GLuint const *") int[] tagIds) {
/* 111 */     long __functionAddress = (GL.getICD()).glDeleteQueryResourceTagNV;
/* 112 */     if (Checks.CHECKS) {
/* 113 */       Checks.check(__functionAddress);
/*     */     }
/* 115 */     JNI.callPV(tagIds.length, tagIds, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglGenQueryResourceTagNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglDeleteQueryResourceTagNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglQueryResourceTagNV(int paramInt, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVQueryResourceTag.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */