/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import javax.annotation.Nullable;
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
/*    */ public class WGLARBExtensionsString
/*    */ {
/*    */   protected WGLARBExtensionsString() {
/* 25 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(WGLCapabilities caps) {
/* 29 */     return Checks.checkFunctions(new long[] { caps.wglGetExtensionsStringARB });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long nwglGetExtensionsStringARB(long hdc) {
/* 38 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetExtensionsStringARB;
/* 39 */     if (Checks.CHECKS) {
/* 40 */       Checks.check(__functionAddress);
/* 41 */       Checks.check(hdc);
/*    */     } 
/* 43 */     return JNI.callPP(hdc, __functionAddress);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   @NativeType("char const *")
/*    */   public static String wglGetExtensionsStringARB(@NativeType("HDC") long hdc) {
/* 56 */     long __result = nwglGetExtensionsStringARB(hdc);
/* 57 */     return MemoryUtil.memASCIISafe(__result);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLARBExtensionsString.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */