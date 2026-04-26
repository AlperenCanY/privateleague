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
/*    */ public class ARBPointParameters
/*    */ {
/*    */   public static final int GL_POINT_SIZE_MIN_ARB = 33062;
/*    */   public static final int GL_POINT_SIZE_MAX_ARB = 33063;
/*    */   public static final int GL_POINT_FADE_THRESHOLD_SIZE_ARB = 33064;
/*    */   public static final int GL_POINT_DISTANCE_ATTENUATION_ARB = 33065;
/*    */   
/*    */   static {
/* 44 */     GL.initialize();
/*    */   }
/*    */   protected ARBPointParameters() {
/* 47 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 51 */     return Checks.checkFunctions(new long[] { caps.glPointParameterfARB, caps.glPointParameterfvARB });
/*    */   }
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
/*    */   public static void glPointParameterfvARB(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/* 78 */     if (Checks.CHECKS) {
/* 79 */       Checks.check(params, 3);
/*    */     }
/* 81 */     nglPointParameterfvARB(pname, MemoryUtil.memAddress(params));
/*    */   }
/*    */ 
/*    */   
/*    */   public static void glPointParameterfvARB(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/* 86 */     long __functionAddress = (GL.getICD()).glPointParameterfvARB;
/* 87 */     if (Checks.CHECKS) {
/* 88 */       Checks.check(__functionAddress);
/* 89 */       Checks.check(params, 3);
/*    */     } 
/* 91 */     JNI.callPV(pname, params, __functionAddress);
/*    */   }
/*    */   
/*    */   public static native void glPointParameterfARB(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*    */   
/*    */   public static native void nglPointParameterfvARB(int paramInt, long paramLong);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBPointParameters.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */