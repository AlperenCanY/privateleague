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
/*    */ public class AMDStencilOperationExtended
/*    */ {
/*    */   public static final int GL_SET_AMD = 34634;
/*    */   public static final int GL_REPLACE_VALUE_AMD = 34635;
/*    */   public static final int GL_STENCIL_OP_VALUE_AMD = 34636;
/*    */   public static final int GL_STENCIL_BACK_OP_VALUE_AMD = 34637;
/*    */   
/*    */   static {
/* 36 */     GL.initialize();
/*    */   }
/*    */   protected AMDStencilOperationExtended() {
/* 39 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 43 */     return Checks.checkFunctions(new long[] { caps.glStencilOpValueAMD });
/*    */   }
/*    */   
/*    */   public static native void glStencilOpValueAMD(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\AMDStencilOperationExtended.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */