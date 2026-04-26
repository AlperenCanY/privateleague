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
/*    */ public class WGLEXTSwapControl
/*    */ {
/*    */   protected WGLEXTSwapControl() {
/* 23 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(WGLCapabilities caps) {
/* 27 */     return Checks.checkFunctions(new long[] { caps.wglSwapIntervalEXT, caps.wglGetSwapIntervalEXT });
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
/*    */   @NativeType("BOOL")
/*    */   public static boolean wglSwapIntervalEXT(int interval) {
/* 51 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglSwapIntervalEXT;
/* 52 */     if (Checks.CHECKS) {
/* 53 */       Checks.check(__functionAddress);
/*    */     }
/* 55 */     return (JNI.callI(interval, __functionAddress) != 0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int wglGetSwapIntervalEXT() {
/* 62 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetSwapIntervalEXT;
/* 63 */     if (Checks.CHECKS) {
/* 64 */       Checks.check(__functionAddress);
/*    */     }
/* 66 */     return JNI.callI(__functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLEXTSwapControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */