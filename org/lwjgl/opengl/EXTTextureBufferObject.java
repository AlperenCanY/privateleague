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
/*    */ public class EXTTextureBufferObject
/*    */ {
/*    */   public static final int GL_TEXTURE_BUFFER_EXT = 35882;
/*    */   public static final int GL_MAX_TEXTURE_BUFFER_SIZE_EXT = 35883;
/*    */   public static final int GL_TEXTURE_BINDING_BUFFER_EXT = 35884;
/*    */   public static final int GL_TEXTURE_BUFFER_DATA_STORE_BINDING_EXT = 35885;
/*    */   public static final int GL_TEXTURE_BUFFER_FORMAT_EXT = 35886;
/*    */   
/*    */   static {
/* 51 */     GL.initialize();
/*    */   }
/*    */   protected EXTTextureBufferObject() {
/* 54 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 58 */     return Checks.checkFunctions(new long[] { caps.glTexBufferEXT });
/*    */   }
/*    */   
/*    */   public static native void glTexBufferEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTTextureBufferObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */