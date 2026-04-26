/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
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
/*     */ public class ARBIndirectParameters
/*     */ {
/*     */   public static final int GL_PARAMETER_BUFFER_ARB = 33006;
/*     */   public static final int GL_PARAMETER_BUFFER_BINDING_ARB = 33007;
/*     */   
/*     */   static {
/*  43 */     GL.initialize();
/*     */   }
/*     */   protected ARBIndirectParameters() {
/*  46 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  50 */     return Checks.checkFunctions(new long[] { caps.glMultiDrawArraysIndirectCountARB, caps.glMultiDrawElementsIndirectCountARB });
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
/*     */   public static void glMultiDrawArraysIndirectCountARB(@NativeType("GLenum") int mode, @NativeType("void const *") ByteBuffer indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/*  73 */     if (Checks.CHECKS) {
/*  74 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 16 : stride));
/*     */     }
/*  76 */     nglMultiDrawArraysIndirectCountARB(mode, MemoryUtil.memAddress(indirect), drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawArraysIndirectCountARB(@NativeType("GLenum") int mode, @NativeType("void const *") long indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/*  92 */     nglMultiDrawArraysIndirectCountARB(mode, indirect, drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawArraysIndirectCountARB(@NativeType("GLenum") int mode, @NativeType("void const *") IntBuffer indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 108 */     if (Checks.CHECKS) {
/* 109 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 16 : stride) >> 2);
/*     */     }
/* 111 */     nglMultiDrawArraysIndirectCountARB(mode, MemoryUtil.memAddress(indirect), drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawElementsIndirectCountARB(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 133 */     if (Checks.CHECKS) {
/* 134 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 20 : stride));
/*     */     }
/* 136 */     nglMultiDrawElementsIndirectCountARB(mode, type, MemoryUtil.memAddress(indirect), drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawElementsIndirectCountARB(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") long indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 153 */     nglMultiDrawElementsIndirectCountARB(mode, type, indirect, drawcount, maxdrawcount, stride);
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
/*     */   public static void glMultiDrawElementsIndirectCountARB(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 170 */     if (Checks.CHECKS) {
/* 171 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 20 : stride) >> 2);
/*     */     }
/* 173 */     nglMultiDrawElementsIndirectCountARB(mode, type, MemoryUtil.memAddress(indirect), drawcount, maxdrawcount, stride);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiDrawArraysIndirectCountARB(@NativeType("GLenum") int mode, @NativeType("void const *") int[] indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 178 */     long __functionAddress = (GL.getICD()).glMultiDrawArraysIndirectCountARB;
/* 179 */     if (Checks.CHECKS) {
/* 180 */       Checks.check(__functionAddress);
/* 181 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 16 : stride) >> 2);
/*     */     } 
/* 183 */     JNI.callPPV(mode, indirect, drawcount, maxdrawcount, stride, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiDrawElementsIndirectCountARB(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") int[] indirect, @NativeType("GLintptr") long drawcount, @NativeType("GLsizei") int maxdrawcount, @NativeType("GLsizei") int stride) {
/* 188 */     long __functionAddress = (GL.getICD()).glMultiDrawElementsIndirectCountARB;
/* 189 */     if (Checks.CHECKS) {
/* 190 */       Checks.check(__functionAddress);
/* 191 */       Checks.check(indirect, maxdrawcount * ((stride == 0) ? 20 : stride) >> 2);
/*     */     } 
/* 193 */     JNI.callPPV(mode, type, indirect, drawcount, maxdrawcount, stride, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglMultiDrawArraysIndirectCountARB(int paramInt1, long paramLong1, long paramLong2, int paramInt2, int paramInt3);
/*     */   
/*     */   public static native void nglMultiDrawElementsIndirectCountARB(int paramInt1, int paramInt2, long paramLong1, long paramLong2, int paramInt3, int paramInt4);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBIndirectParameters.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */