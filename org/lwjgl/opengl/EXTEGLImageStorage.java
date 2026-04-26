/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.nio.IntBuffer;
/*    */ import java.util.Set;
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
/*    */ public class EXTEGLImageStorage
/*    */ {
/*    */   static {
/* 35 */     GL.initialize();
/*    */   }
/*    */   protected EXTEGLImageStorage() {
/* 38 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/* 42 */     return Checks.checkFunctions(new long[] { caps.glEGLImageTargetTexStorageEXT, 
/* 43 */           caps.hasDSA(ext) ? caps.glEGLImageTargetTextureStorageEXT : -1L });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glEGLImageTargetTexStorageEXT(@NativeType("GLenum") int target, @NativeType("GLeglImageOES") long image, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/* 52 */     if (Checks.CHECKS) {
/* 53 */       Checks.check(image);
/* 54 */       Checks.checkNTSafe(attrib_list);
/*    */     } 
/* 56 */     nglEGLImageTargetTexStorageEXT(target, image, MemoryUtil.memAddressSafe(attrib_list));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glEGLImageTargetTextureStorageEXT(@NativeType("GLuint") int texture, @NativeType("GLeglImageOES") long image, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/* 64 */     if (Checks.CHECKS) {
/* 65 */       Checks.check(image);
/* 66 */       Checks.checkNTSafe(attrib_list);
/*    */     } 
/* 68 */     nglEGLImageTargetTextureStorageEXT(texture, image, MemoryUtil.memAddressSafe(attrib_list));
/*    */   }
/*    */ 
/*    */   
/*    */   public static void glEGLImageTargetTexStorageEXT(@NativeType("GLenum") int target, @NativeType("GLeglImageOES") long image, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 73 */     long __functionAddress = (GL.getICD()).glEGLImageTargetTexStorageEXT;
/* 74 */     if (Checks.CHECKS) {
/* 75 */       Checks.check(__functionAddress);
/* 76 */       Checks.check(image);
/* 77 */       Checks.checkNTSafe(attrib_list);
/*    */     } 
/* 79 */     JNI.callPPV(target, image, attrib_list, __functionAddress);
/*    */   }
/*    */ 
/*    */   
/*    */   public static void glEGLImageTargetTextureStorageEXT(@NativeType("GLuint") int texture, @NativeType("GLeglImageOES") long image, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 84 */     long __functionAddress = (GL.getICD()).glEGLImageTargetTextureStorageEXT;
/* 85 */     if (Checks.CHECKS) {
/* 86 */       Checks.check(__functionAddress);
/* 87 */       Checks.check(image);
/* 88 */       Checks.checkNTSafe(attrib_list);
/*    */     } 
/* 90 */     JNI.callPPV(texture, image, attrib_list, __functionAddress);
/*    */   }
/*    */   
/*    */   public static native void nglEGLImageTargetTexStorageEXT(int paramInt, long paramLong1, long paramLong2);
/*    */   
/*    */   public static native void nglEGLImageTargetTextureStorageEXT(int paramInt, long paramLong1, long paramLong2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTEGLImageStorage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */