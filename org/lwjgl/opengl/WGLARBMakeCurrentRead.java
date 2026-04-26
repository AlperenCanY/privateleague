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
/*    */ public class WGLARBMakeCurrentRead
/*    */ {
/*    */   public static final int ERROR_INVALID_PIXEL_TYPE_ARB = 8259;
/*    */   public static final int ERROR_INCOMPATIBLE_DEVICE_CONTEXTS_ARB = 8276;
/*    */   
/*    */   protected WGLARBMakeCurrentRead() {
/* 29 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(WGLCapabilities caps) {
/* 33 */     return Checks.checkFunctions(new long[] { caps.wglMakeContextCurrentARB, caps.wglGetCurrentReadDCARB });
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
/*    */   public static boolean wglMakeContextCurrentARB(@NativeType("HDC") long drawDC, @NativeType("HDC") long readDC, @NativeType("HGLRC") long hglrc) {
/* 69 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglMakeContextCurrentARB;
/* 70 */     if (Checks.CHECKS) {
/* 71 */       Checks.check(__functionAddress);
/* 72 */       Checks.check(drawDC);
/* 73 */       Checks.check(readDC);
/* 74 */       Checks.check(hglrc);
/*    */     } 
/* 76 */     return (JNI.callPPPI(drawDC, readDC, hglrc, __functionAddress) != 0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("HDC")
/*    */   public static long wglGetCurrentReadDCARB() {
/* 84 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetCurrentReadDCARB;
/* 85 */     if (Checks.CHECKS) {
/* 86 */       Checks.check(__functionAddress);
/*    */     }
/* 88 */     return JNI.callP(__functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLARBMakeCurrentRead.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */