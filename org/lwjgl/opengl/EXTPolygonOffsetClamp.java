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
/*    */ public class EXTPolygonOffsetClamp
/*    */ {
/*    */   public static final int GL_POLYGON_OFFSET_CLAMP_EXT = 36379;
/*    */   
/*    */   static {
/* 27 */     GL.initialize();
/*    */   }
/*    */   protected EXTPolygonOffsetClamp() {
/* 30 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 34 */     return Checks.checkFunctions(new long[] { caps.glPolygonOffsetClampEXT });
/*    */   }
/*    */   
/*    */   public static native void glPolygonOffsetClampEXT(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\EXTPolygonOffsetClamp.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */