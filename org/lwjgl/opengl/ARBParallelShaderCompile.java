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
/*    */ public class ARBParallelShaderCompile
/*    */ {
/*    */   public static final int GL_MAX_SHADER_COMPILER_THREADS_ARB = 37296;
/*    */   public static final int GL_COMPLETION_STATUS_ARB = 37297;
/*    */   
/*    */   static {
/* 29 */     GL.initialize();
/*    */   }
/*    */   protected ARBParallelShaderCompile() {
/* 32 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 36 */     return Checks.checkFunctions(new long[] { caps.glMaxShaderCompilerThreadsARB });
/*    */   }
/*    */   
/*    */   public static native void glMaxShaderCompilerThreadsARB(@NativeType("GLuint") int paramInt);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBParallelShaderCompile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */