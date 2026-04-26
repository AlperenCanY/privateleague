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
/*    */ public class EXTFramebufferBlit
/*    */ {
/*    */   public static final int GL_READ_FRAMEBUFFER_EXT = 36008;
/*    */   public static final int GL_DRAW_FRAMEBUFFER_EXT = 36009;
/*    */   public static final int GL_DRAW_FRAMEBUFFER_BINDING_EXT = 36006;
/*    */   public static final int GL_READ_FRAMEBUFFER_BINDING_EXT = 36010;
/*    */   
/*    */   static {
/* 36 */     GL.initialize();
/*    */   }
/*    */   protected EXTFramebufferBlit() {
/* 39 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 43 */     return Checks.checkFunctions(new long[] { caps.glBlitFramebufferEXT });
/*    */   }
/*    */   
/*    */   public static native void glBlitFramebufferEXT(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLint") int paramInt7, @NativeType("GLint") int paramInt8, @NativeType("GLbitfield") int paramInt9, @NativeType("GLenum") int paramInt10);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTFramebufferBlit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */