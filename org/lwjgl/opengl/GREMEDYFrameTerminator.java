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


/* Location:              C:\Users\PC\Downloads\Test16.jar!\org\lwjgl\opengl\GREMEDYFrameTerminator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */