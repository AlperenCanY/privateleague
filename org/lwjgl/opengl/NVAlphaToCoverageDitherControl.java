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
/*    */ public class NVAlphaToCoverageDitherControl
/*    */ {
/*    */   public static final int GL_ALPHA_TO_COVERAGE_DITHER_DEFAULT_NV = 37709;
/*    */   public static final int GL_ALPHA_TO_COVERAGE_DITHER_ENABLE_NV = 37710;
/*    */   public static final int GL_ALPHA_TO_COVERAGE_DITHER_DISABLE_NV = 37711;
/*    */   public static final int GL_ALPHA_TO_COVERAGE_DITHER_MODE_NV = 37567;
/*    */   
/*    */   static {
/* 29 */     GL.initialize();
/*    */   }
/*    */   protected NVAlphaToCoverageDitherControl() {
/* 32 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 36 */     return Checks.checkFunctions(new long[] { caps.glAlphaToCoverageDitherControlNV });
/*    */   }
/*    */   
/*    */   public static native void glAlphaToCoverageDitherControlNV(@NativeType("GLenum") int paramInt);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\NVAlphaToCoverageDitherControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */