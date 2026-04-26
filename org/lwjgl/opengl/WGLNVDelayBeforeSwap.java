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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WGLNVDelayBeforeSwap
/*    */ {
/*    */   protected WGLNVDelayBeforeSwap() {
/* 27 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(WGLCapabilities caps) {
/* 31 */     return Checks.checkFunctions(new long[] { caps.wglDelayBeforeSwapNV });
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
/*    */   @NativeType("BOOL")
/*    */   public static boolean wglDelayBeforeSwapNV(@NativeType("HDC") long hDC, @NativeType("GLfloat") float seconds) {
/* 67 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDelayBeforeSwapNV;
/* 68 */     if (Checks.CHECKS) {
/* 69 */       Checks.check(__functionAddress);
/* 70 */       Checks.check(hDC);
/*    */     } 
/* 72 */     return (JNI.callPI(hDC, seconds, __functionAddress) != 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLNVDelayBeforeSwap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */