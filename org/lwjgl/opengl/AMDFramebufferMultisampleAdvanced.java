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
/*    */ public class AMDFramebufferMultisampleAdvanced
/*    */ {
/*    */   public static final int GL_RENDERBUFFER_STORAGE_SAMPLES_AMD = 37298;
/*    */   public static final int GL_MAX_COLOR_FRAMEBUFFER_SAMPLES_AMD = 37299;
/*    */   public static final int GL_MAX_COLOR_FRAMEBUFFER_STORAGE_SAMPLES_AMD = 37300;
/*    */   public static final int GL_MAX_DEPTH_STENCIL_FRAMEBUFFER_SAMPLES_AMD = 37301;
/*    */   public static final int GL_NUM_SUPPORTED_MULTISAMPLE_MODES_AMD = 37302;
/*    */   public static final int GL_SUPPORTED_MULTISAMPLE_MODES_AMD = 37303;
/*    */   
/*    */   static {
/* 42 */     GL.initialize();
/*    */   }
/*    */   protected AMDFramebufferMultisampleAdvanced() {
/* 45 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 49 */     return Checks.checkFunctions(new long[] { caps.glRenderbufferStorageMultisampleAdvancedAMD, caps.glNamedRenderbufferStorageMultisampleAdvancedAMD });
/*    */   }
/*    */   
/*    */   public static native void glRenderbufferStorageMultisampleAdvancedAMD(@NativeType("GLenum") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLsizei") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLsizei") int paramInt6);
/*    */   
/*    */   public static native void glNamedRenderbufferStorageMultisampleAdvancedAMD(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLsizei") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLsizei") int paramInt6);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\AMDFramebufferMultisampleAdvanced.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */