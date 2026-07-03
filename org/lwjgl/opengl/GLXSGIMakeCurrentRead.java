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
/*    */ public class GLXSGIMakeCurrentRead
/*    */ {
/*    */   protected GLXSGIMakeCurrentRead() {
/* 23 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLXCapabilities caps) {
/* 27 */     return Checks.checkFunctions(new long[] { caps.glXMakeCurrentReadSGI, caps.glXGetCurrentReadDrawableSGI });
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
/*    */   @NativeType("Bool")
/*    */   public static boolean glXMakeCurrentReadSGI(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("GLXDrawable") long read, @NativeType("GLXContext") long ctx) {
/* 44 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXMakeCurrentReadSGI;
/* 45 */     if (Checks.CHECKS) {
/* 46 */       Checks.check(__functionAddress);
/* 47 */       Checks.check(display);
/*    */     } 
/* 49 */     return (JNI.callPPPPI(display, draw, read, ctx, __functionAddress) != 0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("GLXDrawable")
/*    */   public static long glXGetCurrentReadDrawableSGI() {
/* 57 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetCurrentReadDrawableSGI;
/* 58 */     if (Checks.CHECKS) {
/* 59 */       Checks.check(__functionAddress);
/*    */     }
/* 61 */     return JNI.callP(__functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\GLXSGIMakeCurrentRead.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */