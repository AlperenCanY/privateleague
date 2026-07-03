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
/*    */ public class EXTCompiledVertexArray
/*    */ {
/*    */   public static final int GL_ARRAY_ELEMENT_LOCK_FIRST_EXT = 33192;
/*    */   public static final int GL_ARRAY_ELEMENT_LOCK_COUNT_EXT = 33193;
/*    */   
/*    */   static {
/* 31 */     GL.initialize();
/*    */   }
/*    */   protected EXTCompiledVertexArray() {
/* 34 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 38 */     return Checks.checkFunctions(new long[] { caps.glLockArraysEXT, caps.glUnlockArraysEXT });
/*    */   }
/*    */   
/*    */   public static native void glLockArraysEXT(@NativeType("GLint") int paramInt1, @NativeType("GLsizei") int paramInt2);
/*    */   
/*    */   public static native void glUnlockArraysEXT();
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\EXTCompiledVertexArray.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */