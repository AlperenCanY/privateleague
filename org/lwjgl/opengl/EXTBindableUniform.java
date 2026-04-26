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
/*    */ public class EXTBindableUniform
/*    */ {
/*    */   public static final int GL_MAX_VERTEX_BINDABLE_UNIFORMS_EXT = 36322;
/*    */   public static final int GL_MAX_FRAGMENT_BINDABLE_UNIFORMS_EXT = 36323;
/*    */   public static final int GL_MAX_GEOMETRY_BINDABLE_UNIFORMS_EXT = 36324;
/*    */   public static final int GL_MAX_BINDABLE_UNIFORM_SIZE_EXT = 36333;
/*    */   public static final int GL_UNIFORM_BUFFER_BINDING_EXT = 36335;
/*    */   public static final int GL_UNIFORM_BUFFER_EXT = 36334;
/*    */   
/*    */   static {
/* 39 */     GL.initialize();
/*    */   }
/*    */   protected EXTBindableUniform() {
/* 42 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 46 */     return Checks.checkFunctions(new long[] { caps.glUniformBufferEXT, caps.glGetUniformBufferSizeEXT, caps.glGetUniformOffsetEXT });
/*    */   }
/*    */   
/*    */   public static native void glUniformBufferEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*    */   
/*    */   @NativeType("GLint")
/*    */   public static native int glGetUniformBufferSizeEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2);
/*    */   
/*    */   @NativeType("GLintptr")
/*    */   public static native long glGetUniformOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTBindableUniform.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */