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
/*    */ public class ARBTextureBarrier
/*    */ {
/*    */   static {
/* 21 */     GL.initialize();
/*    */   }
/*    */   protected ARBTextureBarrier() {
/* 24 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 28 */     return Checks.checkFunctions(new long[] { caps.glTextureBarrier });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glTextureBarrier() {
/* 37 */     GL45C.glTextureBarrier();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBTextureBarrier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */