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


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\NVPrimitiveRestart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */