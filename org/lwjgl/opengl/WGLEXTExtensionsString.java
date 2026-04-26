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
/*    */ public class WGLEXTExtensionsString
/*    */ {
/*    */   protected WGLEXTExtensionsString() {
/* 20 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(WGLCapabilities caps) {
/* 24 */     return Checks.checkFunctions(new long[] { caps.wglGetExtensionsStringEXT });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long nwglGetExtensionsStringEXT() {
/* 33 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetExtensionsStringEXT;
/* 34 */     if (Checks.CHECKS) {
/* 35 */       Checks.check(__functionAddress);
/*    */     }
/* 37 */     return JNI.callP(__functionAddress);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   @NativeType("char const *")
/*    */   public static String wglGetExtensionsStringEXT() {
/* 48 */     long __result = nwglGetExtensionsStringEXT();
/* 49 */     return MemoryUtil.memASCIISafe(__result);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLEXTExtensionsString.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */