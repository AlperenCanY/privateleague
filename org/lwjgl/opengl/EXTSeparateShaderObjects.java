/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.nio.ByteBuffer;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.MemoryStack;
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
/*    */ public class EXTSeparateShaderObjects
/*    */ {
/*    */   public static final int GL_ACTIVE_PROGRAM_EXT = 35725;
/*    */   
/*    */   static {
/* 58 */     GL.initialize();
/*    */   }
/*    */   protected EXTSeparateShaderObjects() {
/* 61 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 65 */     return Checks.checkFunctions(new long[] { caps.glUseShaderProgramEXT, caps.glActiveProgramEXT, caps.glCreateShaderProgramEXT });
/*    */   }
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
/*    */   @NativeType("GLuint")
/*    */   public static int glCreateShaderProgramEXT(@NativeType("GLenum") int type, @NativeType("GLchar const *") ByteBuffer string) {
/* 84 */     if (Checks.CHECKS) {
/* 85 */       Checks.checkNT1(string);
/*    */     }
/* 87 */     return nglCreateShaderProgramEXT(type, MemoryUtil.memAddress(string));
/*    */   }
/*    */   
/*    */   @NativeType("GLuint")
/*    */   public static int glCreateShaderProgramEXT(@NativeType("GLenum") int type, @NativeType("GLchar const *") CharSequence string) {
/* 92 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*    */     try {
/* 94 */       stack.nUTF8(string, true);
/* 95 */       long stringEncoded = stack.getPointerAddress();
/* 96 */       return nglCreateShaderProgramEXT(type, stringEncoded);
/*    */     } finally {
/* 98 */       stack.setPointer(stackPointer);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static native void glUseShaderProgramEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*    */   
/*    */   public static native void glActiveProgramEXT(@NativeType("GLuint") int paramInt);
/*    */   
/*    */   public static native int nglCreateShaderProgramEXT(int paramInt, long paramLong);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTSeparateShaderObjects.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */