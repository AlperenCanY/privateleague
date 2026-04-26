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
/*    */ public class EXTRasterMultisample
/*    */ {
/*    */   public static final int GL_RASTER_MULTISAMPLE_EXT = 37671;
/*    */   public static final int GL_RASTER_SAMPLES_EXT = 37672;
/*    */   public static final int GL_MAX_RASTER_SAMPLES_EXT = 37673;
/*    */   public static final int GL_RASTER_FIXED_SAMPLE_LOCATIONS_EXT = 37674;
/*    */   public static final int GL_MULTISAMPLE_RASTERIZATION_ALLOWED_EXT = 37675;
/*    */   public static final int GL_EFFECTIVE_RASTER_SAMPLES_EXT = 37676;
/*    */   
/*    */   static {
/* 39 */     GL.initialize();
/*    */   }
/*    */   protected EXTRasterMultisample() {
/* 42 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 46 */     return Checks.checkFunctions(new long[] { caps.glRasterSamplesEXT });
/*    */   }
/*    */   
/*    */   public static native void glRasterSamplesEXT(@NativeType("GLuint") int paramInt, @NativeType("GLboolean") boolean paramBoolean);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTRasterMultisample.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */