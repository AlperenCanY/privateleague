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
/*    */ public class GLX12
/*    */   extends GLX11
/*    */ {
/*    */   protected GLX12() {
/* 17 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLXCapabilities caps) {
/* 21 */     return Checks.checkFunctions(new long[] { caps.glXGetCurrentDisplay });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("Display *")
/*    */   public static long glXGetCurrentDisplay() {
/* 31 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetCurrentDisplay;
/* 32 */     if (Checks.CHECKS) {
/* 33 */       Checks.check(__functionAddress);
/*    */     }
/* 35 */     return JNI.callP(__functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLX12.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */