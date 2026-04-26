/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.nio.IntBuffer;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.JNI;
/*    */ import org.lwjgl.system.MemoryUtil;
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
/*    */ public class GLXSGIXSwapBarrier
/*    */ {
/*    */   protected GLXSGIXSwapBarrier() {
/* 26 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLXCapabilities caps) {
/* 30 */     return Checks.checkFunctions(new long[] { caps.glXBindSwapBarrierSGIX, caps.glXQueryMaxSwapBarriersSGIX });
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
/*    */   public static void glXBindSwapBarrierSGIX(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, int barrier) {
/* 46 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXBindSwapBarrierSGIX;
/* 47 */     if (Checks.CHECKS) {
/* 48 */       Checks.check(__functionAddress);
/* 49 */       Checks.check(display);
/* 50 */       Checks.check(drawable);
/*    */     } 
/* 52 */     JNI.callPPV(display, drawable, barrier, __functionAddress);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int nglXQueryMaxSwapBarriersSGIX(long display, int screen, long max) {
/* 59 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryMaxSwapBarriersSGIX;
/* 60 */     if (Checks.CHECKS) {
/* 61 */       Checks.check(__functionAddress);
/* 62 */       Checks.check(display);
/*    */     } 
/* 64 */     return JNI.callPPI(display, screen, max, __functionAddress);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("Bool")
/*    */   public static boolean glXQueryMaxSwapBarriersSGIX(@NativeType("Display *") long display, int screen, @NativeType("int *") IntBuffer max) {
/* 76 */     if (Checks.CHECKS) {
/* 77 */       Checks.check(max, 1);
/*    */     }
/* 79 */     return (nglXQueryMaxSwapBarriersSGIX(display, screen, MemoryUtil.memAddress(max)) != 0);
/*    */   }
/*    */ 
/*    */   
/*    */   @NativeType("Bool")
/*    */   public static boolean glXQueryMaxSwapBarriersSGIX(@NativeType("Display *") long display, int screen, @NativeType("int *") int[] max) {
/* 85 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryMaxSwapBarriersSGIX;
/* 86 */     if (Checks.CHECKS) {
/* 87 */       Checks.check(__functionAddress);
/* 88 */       Checks.check(display);
/* 89 */       Checks.check(max, 1);
/*    */     } 
/* 91 */     return (JNI.callPPI(display, screen, max, __functionAddress) != 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXSGIXSwapBarrier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */