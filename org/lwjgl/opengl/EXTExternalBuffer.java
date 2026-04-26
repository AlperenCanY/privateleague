/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.util.Set;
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
/*    */ public class EXTExternalBuffer
/*    */ {
/*    */   static {
/* 41 */     GL.initialize();
/*    */   }
/*    */   protected EXTExternalBuffer() {
/* 44 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/* 48 */     return Checks.checkFunctions(new long[] { caps.glBufferStorageExternalEXT, 
/* 49 */           caps.hasDSA(ext) ? caps.glNamedBufferStorageExternalEXT : -1L });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glBufferStorageExternalEXT(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long size, @NativeType("GLeglClientBufferEXT") long clientBuffer, @NativeType("GLbitfield") int flags) {
/* 58 */     if (Checks.CHECKS) {
/* 59 */       Checks.check(clientBuffer);
/*    */     }
/* 61 */     nglBufferStorageExternalEXT(target, offset, size, clientBuffer, flags);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glNamedBufferStorageExternalEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long size, @NativeType("GLeglClientBufferEXT") long clientBuffer, @NativeType("GLbitfield") int flags) {
/* 69 */     if (Checks.CHECKS) {
/* 70 */       Checks.check(clientBuffer);
/*    */     }
/* 72 */     nglNamedBufferStorageExternalEXT(buffer, offset, size, clientBuffer, flags);
/*    */   }
/*    */   
/*    */   public static native void nglBufferStorageExternalEXT(int paramInt1, long paramLong1, long paramLong2, long paramLong3, int paramInt2);
/*    */   
/*    */   public static native void nglNamedBufferStorageExternalEXT(int paramInt1, long paramLong1, long paramLong2, long paramLong3, int paramInt2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTExternalBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */