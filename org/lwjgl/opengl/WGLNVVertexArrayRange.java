/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.nio.ByteBuffer;
/*    */ import javax.annotation.Nullable;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.JNI;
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
/*    */ public class WGLNVVertexArrayRange
/*    */ {
/*    */   protected WGLNVVertexArrayRange() {
/* 21 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(WGLCapabilities caps) {
/* 25 */     return Checks.checkFunctions(new long[] { caps.wglAllocateMemoryNV, caps.wglFreeMemoryNV });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long nwglAllocateMemoryNV(int size, float readfreq, float writefreq, float priority) {
/* 33 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglAllocateMemoryNV;
/* 34 */     if (Checks.CHECKS) {
/* 35 */       Checks.check(__functionAddress);
/*    */     }
/* 37 */     return JNI.callP(size, readfreq, writefreq, priority, __functionAddress);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   @NativeType("void *")
/*    */   public static ByteBuffer wglAllocateMemoryNV(@NativeType("GLsizei") int size, @NativeType("GLfloat") float readfreq, @NativeType("GLfloat") float writefreq, @NativeType("GLfloat") float priority) {
/* 43 */     long __result = nwglAllocateMemoryNV(size, readfreq, writefreq, priority);
/* 44 */     return MemoryUtil.memByteBufferSafe(__result, size);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void nwglFreeMemoryNV(long pointer) {
/* 50 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglFreeMemoryNV;
/* 51 */     if (Checks.CHECKS) {
/* 52 */       Checks.check(__functionAddress);
/*    */     }
/* 54 */     JNI.callPV(pointer, __functionAddress);
/*    */   }
/*    */   
/*    */   public static void wglFreeMemoryNV(@NativeType("void *") ByteBuffer pointer) {
/* 58 */     nwglFreeMemoryNV(MemoryUtil.memAddress(pointer));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLNVVertexArrayRange.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */