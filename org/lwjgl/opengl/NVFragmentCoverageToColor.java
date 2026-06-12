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
/*    */ public class NVFragmentCoverageToColor
/*    */ {
/*    */   public static final int GL_FRAGMENT_COVERAGE_TO_COLOR_NV = 37597;
/*    */   public static final int GL_FRAGMENT_COVERAGE_COLOR_NV = 37598;
/*    */   
/*    */   static {
/* 32 */     GL.initialize();
/*    */   }
/*    */   protected NVFragmentCoverageToColor() {
/* 35 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 39 */     return Checks.checkFunctions(new long[] { caps.glFragmentCoverageColorNV });
/*    */   }
/*    */   
/*    */   public static native void glFragmentCoverageColorNV(@NativeType("GLuint") int paramInt);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\NVFragmentCoverageToColor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */