/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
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
/*     */ public class INTELMapTexture
/*     */ {
/*     */   public static final int GL_TEXTURE_MEMORY_LAYOUT_INTEL = 33791;
/*     */   public static final int GL_LAYOUT_DEFAULT_INTEL = 0;
/*     */   public static final int GL_LAYOUT_LINEAR_INTEL = 1;
/*     */   public static final int GL_LAYOUT_LINEAR_CPU_CACHED_INTEL = 2;
/*     */   
/*     */   static {
/*  45 */     GL.initialize();
/*     */   }
/*     */   protected INTELMapTexture() {
/*  48 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  52 */     return Checks.checkFunctions(new long[] { caps.glSyncTextureINTEL, caps.glUnmapTexture2DINTEL, caps.glMapTexture2DINTEL });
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapTexture2DINTEL(@NativeType("GLuint") int texture, @NativeType("GLint") int level, @NativeType("GLbitfield") int access, @NativeType("GLint *") IntBuffer stride, @NativeType("GLenum *") IntBuffer layout) {
/* 103 */     if (Checks.CHECKS) {
/* 104 */       Checks.check(stride, 1);
/* 105 */       Checks.check(layout, 1);
/*     */     } 
/* 107 */     long __result = nglMapTexture2DINTEL(texture, level, access, MemoryUtil.memAddress(stride), MemoryUtil.memAddress(layout));
/* 108 */     return MemoryUtil.memByteBufferSafe(__result, getStride(stride) * GLChecks.getTexLevelParameteri(texture, 3553, level, 4097));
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapTexture2DINTEL(@NativeType("GLuint") int texture, @NativeType("GLint") int level, @NativeType("GLbitfield") int access, @NativeType("GLint *") IntBuffer stride, @NativeType("GLenum *") IntBuffer layout, @Nullable ByteBuffer old_buffer) {
/* 126 */     if (Checks.CHECKS) {
/* 127 */       Checks.check(stride, 1);
/* 128 */       Checks.check(layout, 1);
/*     */     } 
/* 130 */     long __result = nglMapTexture2DINTEL(texture, level, access, MemoryUtil.memAddress(stride), MemoryUtil.memAddress(layout));
/* 131 */     int length = getStride(stride) * GLChecks.getTexLevelParameteri(texture, 3553, level, 4097);
/* 132 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, length);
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapTexture2DINTEL(@NativeType("GLuint") int texture, @NativeType("GLint") int level, @NativeType("GLbitfield") int access, @NativeType("GLint *") IntBuffer stride, @NativeType("GLenum *") IntBuffer layout, long length, @Nullable ByteBuffer old_buffer) {
/* 150 */     if (Checks.CHECKS) {
/* 151 */       Checks.check(stride, 1);
/* 152 */       Checks.check(layout, 1);
/*     */     } 
/* 154 */     long __result = nglMapTexture2DINTEL(texture, level, access, MemoryUtil.memAddress(stride), MemoryUtil.memAddress(layout));
/* 155 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, (int)length);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapTexture2DINTEL(@NativeType("GLuint") int texture, @NativeType("GLint") int level, @NativeType("GLbitfield") int access, @NativeType("GLint *") int[] stride, @NativeType("GLenum *") int[] layout) {
/* 162 */     long __functionAddress = (GL.getICD()).glMapTexture2DINTEL;
/* 163 */     if (Checks.CHECKS) {
/* 164 */       Checks.check(__functionAddress);
/* 165 */       Checks.check(stride, 1);
/* 166 */       Checks.check(layout, 1);
/*     */     } 
/* 168 */     long __result = JNI.callPPP(texture, level, access, stride, layout, __functionAddress);
/* 169 */     return MemoryUtil.memByteBufferSafe(__result, getStride(stride) * GLChecks.getTexLevelParameteri(texture, 3553, level, 4097));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapTexture2DINTEL(@NativeType("GLuint") int texture, @NativeType("GLint") int level, @NativeType("GLbitfield") int access, @NativeType("GLint *") int[] stride, @NativeType("GLenum *") int[] layout, @Nullable ByteBuffer old_buffer) {
/* 176 */     long __functionAddress = (GL.getICD()).glMapTexture2DINTEL;
/* 177 */     if (Checks.CHECKS) {
/* 178 */       Checks.check(__functionAddress);
/* 179 */       Checks.check(stride, 1);
/* 180 */       Checks.check(layout, 1);
/*     */     } 
/* 182 */     long __result = JNI.callPPP(texture, level, access, stride, layout, __functionAddress);
/* 183 */     int length = getStride(stride) * GLChecks.getTexLevelParameteri(texture, 3553, level, 4097);
/* 184 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, length);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapTexture2DINTEL(@NativeType("GLuint") int texture, @NativeType("GLint") int level, @NativeType("GLbitfield") int access, @NativeType("GLint *") int[] stride, @NativeType("GLenum *") int[] layout, long length, @Nullable ByteBuffer old_buffer) {
/* 191 */     long __functionAddress = (GL.getICD()).glMapTexture2DINTEL;
/* 192 */     if (Checks.CHECKS) {
/* 193 */       Checks.check(__functionAddress);
/* 194 */       Checks.check(stride, 1);
/* 195 */       Checks.check(layout, 1);
/*     */     } 
/* 197 */     long __result = JNI.callPPP(texture, level, access, stride, layout, __functionAddress);
/* 198 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, (int)length);
/*     */   }
/*     */   
/*     */   private static int getStride(IntBuffer stride) {
/* 202 */     return stride.get(stride.position());
/*     */   }
/*     */   
/*     */   private static int getStride(int[] stride) {
/* 206 */     return stride[0];
/*     */   }
/*     */   
/*     */   public static native void glSyncTextureINTEL(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glUnmapTexture2DINTEL(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2);
/*     */   
/*     */   public static native long nglMapTexture2DINTEL(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\INTELMapTexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */