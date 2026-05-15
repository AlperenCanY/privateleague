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
/*    */ public class KHRParallelShaderCompile
/*    */ {
/*    */   public static final int GL_MAX_SHADER_COMPILER_THREADS_KHR = 37296;
/*    */   public static final int GL_COMPLETION_STATUS_KHR = 37297;
/*    */   
/*    */   static {
/* 27 */     GL.initialize();
/*    */   }
/*    */   protected KHRParallelShaderCompile() {
/* 30 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 34 */     return Checks.checkFunctions(new long[] { caps.glMaxShaderCompilerThreadsKHR });
/*    */   }
/*    */   
/*    */   public static native void glMaxShaderCompilerThreadsKHR(@NativeType("GLuint") int paramInt);
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\org\lwjgl\opengl\KHRParallelShaderCompile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */