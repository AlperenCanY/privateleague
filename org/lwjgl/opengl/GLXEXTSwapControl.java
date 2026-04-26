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
/*    */ public class GLXEXTSwapControl
/*    */ {
/*    */   public static final int GLX_SWAP_INTERVAL_EXT = 8433;
/*    */   public static final int GLX_MAX_SWAP_INTERVAL_EXT = 8434;
/*    */   
/*    */   protected GLXEXTSwapControl() {
/* 27 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLXCapabilities caps) {
/* 31 */     return Checks.checkFunctions(new long[] { caps.glXSwapIntervalEXT });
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
/*    */   public static void glXSwapIntervalEXT(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, int interval) {
/* 48 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXSwapIntervalEXT;
/* 49 */     if (Checks.CHECKS) {
/* 50 */       Checks.check(__functionAddress);
/* 51 */       Checks.check(display);
/* 52 */       Checks.check(drawable);
/*    */     } 
/* 54 */     JNI.callPPV(display, drawable, interval, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXEXTSwapControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */