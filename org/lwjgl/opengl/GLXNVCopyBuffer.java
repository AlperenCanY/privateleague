/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.JNI;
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
/*    */ public class GLXNVCopyBuffer
/*    */ {
/*    */   protected GLXNVCopyBuffer() {
/* 21 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLXCapabilities caps) {
/* 25 */     return Checks.checkFunctions(new long[] { caps.glXCopyBufferSubDataNV, caps.glXNamedCopyBufferSubDataNV });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glXCopyBufferSubDataNV(@NativeType("Display *") long display, @NativeType("GLXContext") long readCtx, @NativeType("GLXContext") long writeCtx, @NativeType("GLenum") int readTarget, @NativeType("GLenum") int writeTarget, @NativeType("GLintptr") long readOffset, @NativeType("GLintptr") long writeOffset, @NativeType("GLsizeiptr") long size) {
/* 34 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCopyBufferSubDataNV;
/* 35 */     if (Checks.CHECKS) {
/* 36 */       Checks.check(__functionAddress);
/* 37 */       Checks.check(display);
/* 38 */       Checks.check(readCtx);
/* 39 */       Checks.check(writeCtx);
/*    */     } 
/* 41 */     JNI.callPPPPPPV(display, readCtx, writeCtx, readTarget, writeTarget, readOffset, writeOffset, size, __functionAddress);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glXNamedCopyBufferSubDataNV(@NativeType("Display *") long display, @NativeType("GLXContext") long readCtx, @NativeType("GLXContext") long writeCtx, @NativeType("GLuint") int readBuffer, @NativeType("GLuint") int writeBuffer, @NativeType("GLintptr") long readOffset, @NativeType("GLintptr") long writeOffset, @NativeType("GLsizeiptr") long size) {
/* 48 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXNamedCopyBufferSubDataNV;
/* 49 */     if (Checks.CHECKS) {
/* 50 */       Checks.check(__functionAddress);
/* 51 */       Checks.check(display);
/* 52 */       Checks.check(readCtx);
/* 53 */       Checks.check(writeCtx);
/*    */     } 
/* 55 */     JNI.callPPPPPPV(display, readCtx, writeCtx, readBuffer, writeBuffer, readOffset, writeOffset, size, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXNVCopyBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */