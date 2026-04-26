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
/*    */ public class NVClipSpaceWScaling
/*    */ {
/*    */   public static final int GL_VIEWPORT_POSITION_W_SCALE_NV = 37756;
/*    */   public static final int GL_VIEWPORT_POSITION_W_SCALE_X_COEFF = 37757;
/*    */   public static final int GL_VIEWPORT_POSITION_W_SCALE_Y_COEFF = 37758;
/*    */   
/*    */   static {
/* 42 */     GL.initialize();
/*    */   }
/*    */   protected NVClipSpaceWScaling() {
/* 45 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 49 */     return Checks.checkFunctions(new long[] { caps.glViewportPositionWScaleNV });
/*    */   }
/*    */   
/*    */   public static native void glViewportPositionWScaleNV(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVClipSpaceWScaling.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */