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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ARBTextureView
/*    */ {
/*    */   public static final int GL_TEXTURE_VIEW_MIN_LEVEL = 33499;
/*    */   public static final int GL_TEXTURE_VIEW_NUM_LEVELS = 33500;
/*    */   public static final int GL_TEXTURE_VIEW_MIN_LAYER = 33501;
/*    */   public static final int GL_TEXTURE_VIEW_NUM_LAYERS = 33502;
/*    */   public static final int GL_TEXTURE_IMMUTABLE_LEVELS = 33503;
/*    */   
/*    */   static {
/* 47 */     GL.initialize();
/*    */   }
/*    */   protected ARBTextureView() {
/* 50 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 54 */     return Checks.checkFunctions(new long[] { caps.glTextureView });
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
/*    */   public static void glTextureView(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLuint") int origtexture, @NativeType("GLenum") int internalformat, @NativeType("GLuint") int minlevel, @NativeType("GLuint") int numlevels, @NativeType("GLuint") int minlayer, @NativeType("GLuint") int numlayers) {
/* 74 */     GL43C.glTextureView(texture, target, origtexture, internalformat, minlevel, numlevels, minlayer, numlayers);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBTextureView.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */