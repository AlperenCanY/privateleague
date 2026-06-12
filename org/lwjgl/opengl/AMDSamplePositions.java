/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.nio.FloatBuffer;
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
/*    */ public class AMDSamplePositions
/*    */ {
/*    */   public static final int GL_SUBSAMPLE_DISTANCE_AMD = 34879;
/*    */   
/*    */   static {
/* 31 */     GL.initialize();
/*    */   }
/*    */   protected AMDSamplePositions() {
/* 34 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 38 */     return Checks.checkFunctions(new long[] { caps.glSetMultisamplefvAMD });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glSetMultisamplefvAMD(@NativeType("GLenum") int pname, @NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer val) {
/* 48 */     if (Checks.CHECKS) {
/* 49 */       Checks.check(val, 2);
/*    */     }
/* 51 */     nglSetMultisamplefvAMD(pname, index, MemoryUtil.memAddress(val));
/*    */   }
/*    */ 
/*    */   
/*    */   public static void glSetMultisamplefvAMD(@NativeType("GLenum") int pname, @NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] val) {
/* 56 */     long __functionAddress = (GL.getICD()).glSetMultisamplefvAMD;
/* 57 */     if (Checks.CHECKS) {
/* 58 */       Checks.check(__functionAddress);
/* 59 */       Checks.check(val, 2);
/*    */     } 
/* 61 */     JNI.callPV(pname, index, val, __functionAddress);
/*    */   }
/*    */   
/*    */   public static native void nglSetMultisamplefvAMD(int paramInt1, int paramInt2, long paramLong);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\AMDSamplePositions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */