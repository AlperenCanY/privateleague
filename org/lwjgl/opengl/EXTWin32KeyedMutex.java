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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTWin32KeyedMutex.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */