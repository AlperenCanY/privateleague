/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.LongBuffer;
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
/*     */ public class ARBTimerQuery
/*     */ {
/*     */   public static final int GL_TIME_ELAPSED = 35007;
/*     */   public static final int GL_TIMESTAMP = 36392;
/*     */   
/*     */   static {
/*  42 */     GL.initialize();
/*     */   }
/*     */   protected ARBTimerQuery() {
/*  45 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  49 */     return Checks.checkFunctions(new long[] { caps.glQueryCounter, caps.glGetQueryObjecti64v, caps.glGetQueryObjectui64v });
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
/*     */   public static void glQueryCounter(@NativeType("GLuint") int id, @NativeType("GLenum") int target) {
/*  63 */     GL33C.glQueryCounter(id, target);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetQueryObjecti64v(int id, int pname, long params) {
/*  70 */     GL33C.nglGetQueryObjecti64v(id, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjecti64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") LongBuffer params) {
/*  81 */     GL33C.glGetQueryObjecti64v(id, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetQueryObjecti64(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/*  92 */     return GL33C.glGetQueryObjecti64(id, pname);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetQueryObjectui64v(int id, int pname, long params) {
/*  99 */     GL33C.nglGetQueryObjectui64v(id, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjectui64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") LongBuffer params) {
/* 110 */     GL33C.glGetQueryObjectui64v(id, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetQueryObjectui64(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/* 121 */     return GL33C.glGetQueryObjectui64(id, pname);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjecti64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint64 *") long[] params) {
/* 126 */     GL33C.glGetQueryObjecti64v(id, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjectui64v(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint64 *") long[] params) {
/* 131 */     GL33C.glGetQueryObjectui64v(id, pname, params);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBTimerQuery.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */