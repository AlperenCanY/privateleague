/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.system.Checks;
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
/*     */ public class ARBTransformFeedback2
/*     */ {
/*     */   public static final int GL_TRANSFORM_FEEDBACK = 36386;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_PAUSED = 36387;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BUFFER_ACTIVE = 36388;
/*     */   public static final int GL_TRANSFORM_FEEDBACK_BINDING = 36389;
/*     */   
/*     */   static {
/*  45 */     GL.initialize();
/*     */   }
/*     */   protected ARBTransformFeedback2() {
/*  48 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  52 */     return Checks.checkFunctions(new long[] { caps.glBindTransformFeedback, caps.glDeleteTransformFeedbacks, caps.glGenTransformFeedbacks, caps.glIsTransformFeedback, caps.glPauseTransformFeedback, caps.glResumeTransformFeedback, caps.glDrawTransformFeedback });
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
/*     */   
/*     */   public static void glBindTransformFeedback(@NativeType("GLenum") int target, @NativeType("GLuint") int id) {
/*  67 */     GL40C.glBindTransformFeedback(target, id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglDeleteTransformFeedbacks(int n, long ids) {
/*  78 */     GL40C.nglDeleteTransformFeedbacks(n, ids);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteTransformFeedbacks(@NativeType("GLuint const *") IntBuffer ids) {
/*  87 */     GL40C.glDeleteTransformFeedbacks(ids);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteTransformFeedbacks(@NativeType("GLuint const *") int id) {
/*  92 */     GL40C.glDeleteTransformFeedbacks(id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGenTransformFeedbacks(int n, long ids) {
/* 103 */     GL40C.nglGenTransformFeedbacks(n, ids);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenTransformFeedbacks(@NativeType("GLuint *") IntBuffer ids) {
/* 112 */     GL40C.glGenTransformFeedbacks(ids);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenTransformFeedbacks() {
/* 118 */     return GL40C.glGenTransformFeedbacks();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static boolean glIsTransformFeedback(@NativeType("GLuint") int id) {
/* 130 */     return GL40C.glIsTransformFeedback(id);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glPauseTransformFeedback() {
/* 149 */     GL40C.glPauseTransformFeedback();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glResumeTransformFeedback() {
/* 160 */     GL40C.glResumeTransformFeedback();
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
/*     */   public static void glDrawTransformFeedback(@NativeType("GLenum") int mode, @NativeType("GLuint") int id) {
/* 172 */     GL40C.glDrawTransformFeedback(mode, id);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteTransformFeedbacks(@NativeType("GLuint const *") int[] ids) {
/* 177 */     GL40C.glDeleteTransformFeedbacks(ids);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenTransformFeedbacks(@NativeType("GLuint *") int[] ids) {
/* 182 */     GL40C.glGenTransformFeedbacks(ids);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBTransformFeedback2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */