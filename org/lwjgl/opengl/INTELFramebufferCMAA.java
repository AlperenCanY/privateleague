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
/*    */ public class INTELFramebufferCMAA
/*    */ {
/*    */   static {
/* 31 */     GL.initialize();
/*    */   }
/*    */   protected INTELFramebufferCMAA() {
/* 34 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 38 */     return Checks.checkFunctions(new long[] { caps.glApplyFramebufferAttachmentCMAAINTEL });
/*    */   }
/*    */   
/*    */   public static native void glApplyFramebufferAttachmentCMAAINTEL();
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\INTELFramebufferCMAA.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */