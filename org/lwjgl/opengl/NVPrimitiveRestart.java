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
/*    */ public class NVPrimitiveRestart
/*    */ {
/*    */   public static final int GL_PRIMITIVE_RESTART_NV = 34136;
/*    */   public static final int GL_PRIMITIVE_RESTART_INDEX_NV = 34137;
/*    */   
/*    */   static {
/* 40 */     GL.initialize();
/*    */   }
/*    */   protected NVPrimitiveRestart() {
/* 43 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 47 */     return Checks.checkFunctions(new long[] { caps.glPrimitiveRestartNV, caps.glPrimitiveRestartIndexNV });
/*    */   }
/*    */   
/*    */   public static native void glPrimitiveRestartNV();
/*    */   
/*    */   public static native void glPrimitiveRestartIndexNV(@NativeType("GLuint") int paramInt);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVPrimitiveRestart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */