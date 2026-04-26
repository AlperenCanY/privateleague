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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GREMEDYFrameTerminator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */