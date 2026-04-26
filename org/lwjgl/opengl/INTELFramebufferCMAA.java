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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\INTELFramebufferCMAA.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */