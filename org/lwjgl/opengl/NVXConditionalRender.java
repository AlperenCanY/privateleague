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
/*    */ public class NVXConditionalRender
/*    */ {
/*    */   static {
/* 26 */     GL.initialize();
/*    */   }
/*    */   protected NVXConditionalRender() {
/* 29 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 33 */     return Checks.checkFunctions(new long[] { caps.glBeginConditionalRenderNVX, caps.glEndConditionalRenderNVX });
/*    */   }
/*    */   
/*    */   public static native void glBeginConditionalRenderNVX(@NativeType("GLuint") int paramInt);
/*    */   
/*    */   public static native void glEndConditionalRenderNVX();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVXConditionalRender.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */