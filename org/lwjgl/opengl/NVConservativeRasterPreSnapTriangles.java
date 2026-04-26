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
/*    */ public class NVConservativeRasterPreSnapTriangles
/*    */ {
/*    */   public static final int GL_CONSERVATIVE_RASTER_MODE_NV = 38221;
/*    */   public static final int GL_CONSERVATIVE_RASTER_MODE_POST_SNAP_NV = 38222;
/*    */   public static final int GL_CONSERVATIVE_RASTER_MODE_PRE_SNAP_TRIANGLES_NV = 38223;
/*    */   
/*    */   static {
/* 37 */     GL.initialize();
/*    */   }
/*    */   protected NVConservativeRasterPreSnapTriangles() {
/* 40 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 44 */     return Checks.checkFunctions(new long[] { caps.glConservativeRasterParameteriNV });
/*    */   }
/*    */   
/*    */   public static native void glConservativeRasterParameteriNV(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVConservativeRasterPreSnapTriangles.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */