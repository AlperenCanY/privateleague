/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EXTPointParameters
/*     */ {
/*     */   public static final int GL_POINT_SIZE_MIN_EXT = 33062;
/*     */   public static final int GL_POINT_SIZE_MAX_EXT = 33063;
/*     */   public static final int GL_POINT_FADE_THRESHOLD_SIZE_EXT = 33064;
/*     */   public static final int GL_DISTANCE_ATTENUATION_EXT = 33065;
/*     */   
/*     */   static {
/*  69 */     GL.initialize();
/*     */   }
/*     */   protected EXTPointParameters() {
/*  72 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  76 */     return Checks.checkFunctions(new long[] { caps.glPointParameterfEXT, caps.glPointParameterfvEXT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glPointParameterfvEXT(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  90 */     if (Checks.CHECKS) {
/*  91 */       Checks.check(params, 1);
/*     */     }
/*  93 */     nglPointParameterfvEXT(pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glPointParameterfvEXT(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  98 */     long __functionAddress = (GL.getICD()).glPointParameterfvEXT;
/*  99 */     if (Checks.CHECKS) {
/* 100 */       Checks.check(__functionAddress);
/* 101 */       Checks.check(params, 1);
/*     */     } 
/* 103 */     JNI.callPV(pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glPointParameterfEXT(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*     */   
/*     */   public static native void nglPointParameterfvEXT(int paramInt, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTPointParameters.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */