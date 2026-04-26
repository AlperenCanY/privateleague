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
/*    */ public class GLXSGIXSwapGroup
/*    */ {
/*    */   protected GLXSGIXSwapGroup() {
/* 24 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLXCapabilities caps) {
/* 28 */     return Checks.checkFunctions(new long[] { caps.glXJoinSwapGroupSGIX });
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
/*    */   public static void glXJoinSwapGroupSGIX(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("GLXDrawable") long member) {
/* 45 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXJoinSwapGroupSGIX;
/* 46 */     if (Checks.CHECKS) {
/* 47 */       Checks.check(__functionAddress);
/* 48 */       Checks.check(display);
/* 49 */       Checks.check(drawable);
/*    */     } 
/* 51 */     JNI.callPPPV(display, drawable, member, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXSGIXSwapGroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */