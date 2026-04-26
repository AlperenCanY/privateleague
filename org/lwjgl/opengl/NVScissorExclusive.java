/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.nio.IntBuffer;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.JNI;
/*    */ import org.lwjgl.system.MemoryUtil;
/*    */ import org.lwjgl.system.NativeType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NVScissorExclusive
/*    */ {
/*    */   public static final int GL_SCISSOR_TEST_EXCLUSIVE_NV = 38229;
/*    */   public static final int GL_SCISSOR_BOX_EXCLUSIVE_NV = 38230;
/*    */   
/*    */   static {
/* 46 */     GL.initialize();
/*    */   }
/*    */   protected NVScissorExclusive() {
/* 49 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 53 */     return Checks.checkFunctions(new long[] { caps.glScissorExclusiveArrayvNV, caps.glScissorExclusiveNV });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glScissorExclusiveArrayvNV(@NativeType("GLuint") int first, @NativeType("GLint const *") IntBuffer v) {
/* 63 */     nglScissorExclusiveArrayvNV(first, v.remaining() >> 2, MemoryUtil.memAddress(v));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glScissorExclusiveArrayvNV(@NativeType("GLuint") int first, @NativeType("GLint const *") int[] v) {
/* 72 */     long __functionAddress = (GL.getICD()).glScissorExclusiveArrayvNV;
/* 73 */     if (Checks.CHECKS) {
/* 74 */       Checks.check(__functionAddress);
/*    */     }
/* 76 */     JNI.callPV(first, v.length >> 2, v, __functionAddress);
/*    */   }
/*    */   
/*    */   public static native void nglScissorExclusiveArrayvNV(int paramInt1, int paramInt2, long paramLong);
/*    */   
/*    */   public static native void glScissorExclusiveNV(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLsizei") int paramInt3, @NativeType("GLsizei") int paramInt4);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVScissorExclusive.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */