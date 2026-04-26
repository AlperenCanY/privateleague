/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import org.lwjgl.system.Checks;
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
/*    */ public class EXTSemaphoreFD
/*    */ {
/*    */   public static final int GL_HANDLE_TYPE_OPAQUE_FD_EXT = 38278;
/*    */   
/*    */   static {
/* 25 */     GL.initialize();
/*    */   }
/*    */   protected EXTSemaphoreFD() {
/* 28 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 32 */     return Checks.checkFunctions(new long[] { caps.glImportSemaphoreFdEXT });
/*    */   }
/*    */   
/*    */   public static native void glImportSemaphoreFdEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTSemaphoreFD.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */