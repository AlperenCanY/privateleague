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
/*    */ public class ARBClipControl
/*    */ {
/*    */   public static final int GL_LOWER_LEFT = 36001;
/*    */   public static final int GL_UPPER_LEFT = 36002;
/*    */   public static final int GL_NEGATIVE_ONE_TO_ONE = 37726;
/*    */   public static final int GL_ZERO_TO_ONE = 37727;
/*    */   public static final int GL_CLIP_ORIGIN = 37724;
/*    */   public static final int GL_CLIP_DEPTH_MODE = 37725;
/*    */   
/*    */   static {
/* 37 */     GL.initialize();
/*    */   }
/*    */   protected ARBClipControl() {
/* 40 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 44 */     return Checks.checkFunctions(new long[] { caps.glClipControl });
/*    */   }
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
/*    */   public static void glClipControl(@NativeType("GLenum") int origin, @NativeType("GLenum") int depth) {
/* 64 */     GL45C.glClipControl(origin, depth);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBClipControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */