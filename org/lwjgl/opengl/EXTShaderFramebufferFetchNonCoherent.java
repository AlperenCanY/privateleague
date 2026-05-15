/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import org.lwjgl.system.Checks;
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
/*    */ public class EXTShaderFramebufferFetchNonCoherent
/*    */ {
/*    */   static {
/* 19 */     GL.initialize();
/*    */   }
/*    */   protected EXTShaderFramebufferFetchNonCoherent() {
/* 22 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 26 */     return Checks.checkFunctions(new long[] { caps.glFramebufferFetchBarrierEXT });
/*    */   }
/*    */   
/*    */   public static native void glFramebufferFetchBarrierEXT();
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\org\lwjgl\opengl\EXTShaderFramebufferFetchNonCoherent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */