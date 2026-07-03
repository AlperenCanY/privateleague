/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import org.lwjgl.system.Checks;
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
/*    */ 
/*    */ 
/*    */ public class ARBMultisample
/*    */ {
/*    */   public static final int GL_MULTISAMPLE_ARB = 32925;
/*    */   public static final int GL_SAMPLE_ALPHA_TO_COVERAGE_ARB = 32926;
/*    */   public static final int GL_SAMPLE_ALPHA_TO_ONE_ARB = 32927;
/*    */   public static final int GL_SAMPLE_COVERAGE_ARB = 32928;
/*    */   public static final int GL_MULTISAMPLE_BIT_ARB = 536870912;
/*    */   public static final int GL_SAMPLE_BUFFERS_ARB = 32936;
/*    */   public static final int GL_SAMPLES_ARB = 32937;
/*    */   public static final int GL_SAMPLE_COVERAGE_VALUE_ARB = 32938;
/*    */   public static final int GL_SAMPLE_COVERAGE_INVERT_ARB = 32939;
/*    */   
/*    */   static {
/* 52 */     GL.initialize();
/*    */   }
/*    */   protected ARBMultisample() {
/* 55 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 59 */     return Checks.checkFunctions(new long[] { caps.glSampleCoverageARB });
/*    */   }
/*    */   
/*    */   public static native void glSampleCoverageARB(@NativeType("GLfloat") float paramFloat, @NativeType("GLboolean") boolean paramBoolean);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\ARBMultisample.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */