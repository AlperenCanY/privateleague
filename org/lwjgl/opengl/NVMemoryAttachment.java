/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.Set;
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
/*     */ public class NVMemoryAttachment
/*     */ {
/*     */   public static final int GL_ATTACHED_MEMORY_OBJECT_NV = 38308;
/*     */   public static final int GL_ATTACHED_MEMORY_OFFSET_NV = 38309;
/*     */   public static final int GL_MEMORY_ATTACHABLE_ALIGNMENT_NV = 38310;
/*     */   public static final int GL_MEMORY_ATTACHABLE_SIZE_NV = 38311;
/*     */   public static final int GL_MEMORY_ATTACHABLE_NV = 38312;
/*     */   public static final int GL_DETACHED_MEMORY_INCARNATION_NV = 38313;
/*     */   public static final int GL_DETACHED_TEXTURES_NV = 38314;
/*     */   public static final int GL_DETACHED_BUFFERS_NV = 38315;
/*     */   public static final int GL_MAX_DETACHED_TEXTURES_NV = 38316;
/*     */   public static final int GL_MAX_DETACHED_BUFFERS_NV = 38317;
/*     */   
/*     */   static {
/*  56 */     GL.initialize();
/*     */   }
/*     */   protected NVMemoryAttachment() {
/*  59 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  63 */     return Checks.checkFunctions(new long[] { caps.glGetMemoryObjectDetachedResourcesuivNV, caps.glResetMemoryObjectParameterNV, caps.glTexAttachMemoryNV, caps.glBufferAttachMemoryNV, 
/*     */           
/*  65 */           caps.hasDSA(ext) ? caps.glTextureAttachMemoryNV : -1L, caps.hasDSA(ext) ? caps.glNamedBufferAttachMemoryNV : -1L });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetMemoryObjectDetachedResourcesuivNV(@NativeType("GLuint") int memory, @NativeType("GLenum") int pname, @NativeType("GLint") int first, @NativeType("GLuint *") IntBuffer params) {
/*  74 */     nglGetMemoryObjectDetachedResourcesuivNV(memory, pname, first, params.remaining(), MemoryUtil.memAddress(params));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetMemoryObjectDetachedResourcesuivNV(@NativeType("GLuint") int memory, @NativeType("GLenum") int pname, @NativeType("GLint") int first, @NativeType("GLuint *") int[] params) {
/*  99 */     long __functionAddress = (GL.getICD()).glGetMemoryObjectDetachedResourcesuivNV;
/* 100 */     if (Checks.CHECKS) {
/* 101 */       Checks.check(__functionAddress);
/*     */     }
/* 103 */     JNI.callPV(memory, pname, first, params.length, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglGetMemoryObjectDetachedResourcesuivNV(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*     */   
/*     */   public static native void glResetMemoryObjectParameterNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*     */   
/*     */   public static native void glTexAttachMemoryNV(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glBufferAttachMemoryNV(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glTextureAttachMemoryNV(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glNamedBufferAttachMemoryNV(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint64") long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVMemoryAttachment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */