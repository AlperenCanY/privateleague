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
/*    */ public class EXTBlendEquationSeparate
/*    */ {
/*    */   public static final int GL_BLEND_EQUATION_RGB_EXT = 32777;
/*    */   public static final int GL_BLEND_EQUATION_ALPHA_EXT = 34877;
/*    */   
/*    */   static {
/* 33 */     GL.initialize();
/*    */   }
/*    */   protected EXTBlendEquationSeparate() {
/* 36 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 40 */     return Checks.checkFunctions(new long[] { caps.glBlendEquationSeparateEXT });
/*    */   }
/*    */   
/*    */   public static native void glBlendEquationSeparateEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTBlendEquationSeparate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */