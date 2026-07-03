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
/*    */ 
/*    */ public class ARBColorBufferFloat
/*    */ {
/*    */   public static final int GL_RGBA_FLOAT_MODE_ARB = 34848;
/*    */   public static final int GL_CLAMP_VERTEX_COLOR_ARB = 35098;
/*    */   public static final int GL_CLAMP_FRAGMENT_COLOR_ARB = 35099;
/*    */   public static final int GL_CLAMP_READ_COLOR_ARB = 35100;
/*    */   public static final int GL_FIXED_ONLY_ARB = 35101;
/*    */   
/*    */   static {
/* 48 */     GL.initialize();
/*    */   }
/*    */   protected ARBColorBufferFloat() {
/* 51 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 55 */     return Checks.checkFunctions(new long[] { caps.glClampColorARB });
/*    */   }
/*    */   
/*    */   public static native void glClampColorARB(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\ARBColorBufferFloat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */