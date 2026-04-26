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
/*    */ public class NVConservativeRaster
/*    */ {
/*    */   public static final int GL_CONSERVATIVE_RASTERIZATION_NV = 37702;
/*    */   public static final int GL_SUBPIXEL_PRECISION_BIAS_X_BITS_NV = 37703;
/*    */   public static final int GL_SUBPIXEL_PRECISION_BIAS_Y_BITS_NV = 37704;
/*    */   public static final int GL_MAX_SUBPIXEL_PRECISION_BIAS_BITS_NV = 37705;
/*    */   
/*    */   static {
/* 36 */     GL.initialize();
/*    */   }
/*    */   protected NVConservativeRaster() {
/* 39 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 43 */     return Checks.checkFunctions(new long[] { caps.glSubpixelPrecisionBiasNV });
/*    */   }
/*    */   
/*    */   public static native void glSubpixelPrecisionBiasNV(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVConservativeRaster.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */