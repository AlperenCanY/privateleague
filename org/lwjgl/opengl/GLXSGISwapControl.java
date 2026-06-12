/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.JNI;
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
/*    */ public class GLXSGISwapControl
/*    */ {
/*    */   protected GLXSGISwapControl() {
/* 21 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLXCapabilities caps) {
/* 25 */     return Checks.checkFunctions(new long[] { caps.glXSwapIntervalSGI });
/*    */   }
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
/*    */   @NativeType("GLint")
/*    */   public static int glXSwapIntervalSGI(int interval) {
/* 44 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXSwapIntervalSGI;
/* 45 */     if (Checks.CHECKS) {
/* 46 */       Checks.check(__functionAddress);
/*    */     }
/* 48 */     return JNI.callI(interval, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\GLXSGISwapControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */