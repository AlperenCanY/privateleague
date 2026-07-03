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
/*    */ public class GREMEDYFrameTerminator
/*    */ {
/*    */   static {
/* 30 */     GL.initialize();
/*    */   }
/*    */   protected GREMEDYFrameTerminator() {
/* 33 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 37 */     return Checks.checkFunctions(new long[] { caps.glFrameTerminatorGREMEDY });
/*    */   }
/*    */   
/*    */   public static native void glFrameTerminatorGREMEDY();
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\GREMEDYFrameTerminator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */