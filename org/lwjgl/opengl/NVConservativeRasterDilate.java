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
/*    */ public class NVConservativeRasterDilate
/*    */ {
/*    */   public static final int GL_CONSERVATIVE_RASTER_DILATE_NV = 37753;
/*    */   public static final int GL_CONSERVATIVE_RASTER_DILATE_RANGE_NV = 37754;
/*    */   public static final int GL_CONSERVATIVE_RASTER_DILATE_GRANULARITY_NV = 37755;
/*    */   
/*    */   static {
/* 32 */     GL.initialize();
/*    */   }
/*    */   protected NVConservativeRasterDilate() {
/* 35 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 39 */     return Checks.checkFunctions(new long[] { caps.glConservativeRasterParameterfNV });
/*    */   }
/*    */   
/*    */   public static native void glConservativeRasterParameterfNV(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\NVConservativeRasterDilate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */