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
/*    */ public class AMDInterleavedElements
/*    */ {
/*    */   public static final int GL_VERTEX_ELEMENT_SWIZZLE_AMD = 37284;
/*    */   public static final int GL_VERTEX_ID_SWIZZLE_AMD = 37285;
/*    */   
/*    */   static {
/* 40 */     GL.initialize();
/*    */   }
/*    */   protected AMDInterleavedElements() {
/* 43 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 47 */     return Checks.checkFunctions(new long[] { caps.glVertexAttribParameteriAMD });
/*    */   }
/*    */   
/*    */   public static native void glVertexAttribParameteriAMD(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\AMDInterleavedElements.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */