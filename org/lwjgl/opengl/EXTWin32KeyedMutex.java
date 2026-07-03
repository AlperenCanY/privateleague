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
/*    */ public class EXTWin32KeyedMutex
/*    */ {
/*    */   static {
/* 23 */     GL.initialize();
/*    */   }
/*    */   protected EXTWin32KeyedMutex() {
/* 26 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 30 */     return Checks.checkFunctions(new long[] { caps.glAcquireKeyedMutexWin32EXT, caps.glReleaseKeyedMutexWin32EXT });
/*    */   }
/*    */   
/*    */   @NativeType("GLboolean")
/*    */   public static native boolean glAcquireKeyedMutexWin32EXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint64") long paramLong, @NativeType("GLuint") int paramInt2);
/*    */   
/*    */   @NativeType("GLboolean")
/*    */   public static native boolean glReleaseKeyedMutexWin32EXT(@NativeType("GLuint") int paramInt, @NativeType("GLuint64") long paramLong);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\EXTWin32KeyedMutex.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */