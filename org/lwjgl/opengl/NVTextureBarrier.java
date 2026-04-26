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
/*    */ public class NVTextureBarrier
/*    */ {
/*    */   static {
/* 19 */     GL.initialize();
/*    */   }
/*    */   protected NVTextureBarrier() {
/* 22 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 26 */     return Checks.checkFunctions(new long[] { caps.glTextureBarrierNV });
/*    */   }
/*    */   
/*    */   public static native void glTextureBarrierNV();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVTextureBarrier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */