/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.Set;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryStack;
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
/*     */ 
/*     */ 
/*     */ public class EXTMemoryObject
/*     */ {
/*     */   public static final int GL_TEXTURE_TILING_EXT = 38272;
/*     */   public static final int GL_DEDICATED_MEMORY_OBJECT_EXT = 38273;
/*     */   public static final int GL_NUM_TILING_TYPES_EXT = 38274;
/*     */   public static final int GL_TILING_TYPES_EXT = 38275;
/*     */   public static final int GL_OPTIMAL_TILING_EXT = 38276;
/*     */   public static final int GL_LINEAR_TILING_EXT = 38277;
/*     */   public static final int GL_NUM_DEVICE_UUIDS_EXT = 38294;
/*     */   public static final int GL_DEVICE_UUID_EXT = 38295;
/*     */   public static final int GL_DRIVER_UUID_EXT = 38296;
/*     */   public static final int GL_UUID_SIZE_EXT = 16;
/*     */   
/*     */   static {
/*  80 */     GL.initialize();
/*     */   }
/*     */   protected EXTMemoryObject() {
/*  83 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  87 */     return Checks.checkFunctions(new long[] { caps.glGetUnsignedBytevEXT, caps.glGetUnsignedBytei_vEXT, caps.glDeleteMemoryObjectsEXT, caps.glIsMemoryObjectEXT, caps.glCreateMemoryObjectsEXT, caps.glMemoryObjectParameterivEXT, caps.glGetMemoryObjectParameterivEXT, caps.glTexStorageMem2DEXT, caps.glTexStorageMem2DMultisampleEXT, caps.glTexStorageMem3DEXT, caps.glTexStorageMem3DMultisampleEXT, caps.glBufferStorageMemEXT, 
/*     */ 
/*     */           
/*  90 */           caps.hasDSA(ext) ? caps.glTextureStorageMem2DEXT : -1L, 
/*  91 */           caps.hasDSA(ext) ? caps.glTextureStorageMem2DMultisampleEXT : -1L, caps.hasDSA(ext) ? caps.glTextureStorageMem3DEXT : -1L, 
/*  92 */           caps.hasDSA(ext) ? caps.glTextureStorageMem3DMultisampleEXT : -1L, caps.hasDSA(ext) ? caps.glNamedBufferStorageMemEXT : -1L, caps.glTexStorageMem1DEXT, 
/*  93 */           caps.hasDSA(ext) ? caps.glTextureStorageMem1DEXT : -1L });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetUnsignedBytevEXT(@NativeType("GLenum") int pname, @NativeType("GLubyte *") ByteBuffer data) {
/* 102 */     nglGetUnsignedBytevEXT(pname, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetUnsignedBytei_vEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLubyte *") ByteBuffer data) {
/* 110 */     nglGetUnsignedBytei_vEXT(target, index, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteMemoryObjectsEXT(@NativeType("GLuint const *") IntBuffer memoryObjects) {
/* 118 */     nglDeleteMemoryObjectsEXT(memoryObjects.remaining(), MemoryUtil.memAddress(memoryObjects));
/*     */   }
/*     */   
/*     */   public static void glDeleteMemoryObjectsEXT(@NativeType("GLuint const *") int memoryObject) {
/* 122 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 124 */       IntBuffer memoryObjects = stack.ints(memoryObject);
/* 125 */       nglDeleteMemoryObjectsEXT(1, MemoryUtil.memAddress(memoryObjects));
/*     */     } finally {
/* 127 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */   public static void glCreateMemoryObjectsEXT(@NativeType("GLuint *") IntBuffer memoryObjects) {
/* 141 */     nglCreateMemoryObjectsEXT(memoryObjects.remaining(), MemoryUtil.memAddress(memoryObjects));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glCreateMemoryObjectsEXT() {
/* 146 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 148 */       IntBuffer memoryObjects = stack.callocInt(1);
/* 149 */       nglCreateMemoryObjectsEXT(1, MemoryUtil.memAddress(memoryObjects));
/* 150 */       return memoryObjects.get(0);
/*     */     } finally {
/* 152 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMemoryObjectParameterivEXT(@NativeType("GLuint") int memoryObject, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/* 161 */     if (Checks.CHECKS) {
/* 162 */       Checks.check(params, 1);
/*     */     }
/* 164 */     nglMemoryObjectParameterivEXT(memoryObject, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   public static void glMemoryObjectParameteriEXT(@NativeType("GLuint") int memoryObject, @NativeType("GLenum") int pname, @NativeType("GLint const *") int param) {
/* 168 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 170 */       IntBuffer params = stack.ints(param);
/* 171 */       nglMemoryObjectParameterivEXT(memoryObject, pname, MemoryUtil.memAddress(params));
/*     */     } finally {
/* 173 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetMemoryObjectParameterivEXT(@NativeType("GLuint") int memoryObject, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 182 */     if (Checks.CHECKS) {
/* 183 */       Checks.check(params, 1);
/*     */     }
/* 185 */     nglGetMemoryObjectParameterivEXT(memoryObject, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetMemoryObjectParameteriEXT(@NativeType("GLuint") int memoryObject, @NativeType("GLenum") int pname) {
/* 190 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 192 */       IntBuffer params = stack.callocInt(1);
/* 193 */       nglGetMemoryObjectParameterivEXT(memoryObject, pname, MemoryUtil.memAddress(params));
/* 194 */       return params.get(0);
/*     */     } finally {
/* 196 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteMemoryObjectsEXT(@NativeType("GLuint const *") int[] memoryObjects) {
/* 250 */     long __functionAddress = (GL.getICD()).glDeleteMemoryObjectsEXT;
/* 251 */     if (Checks.CHECKS) {
/* 252 */       Checks.check(__functionAddress);
/*     */     }
/* 254 */     JNI.callPV(memoryObjects.length, memoryObjects, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glCreateMemoryObjectsEXT(@NativeType("GLuint *") int[] memoryObjects) {
/* 259 */     long __functionAddress = (GL.getICD()).glCreateMemoryObjectsEXT;
/* 260 */     if (Checks.CHECKS) {
/* 261 */       Checks.check(__functionAddress);
/*     */     }
/* 263 */     JNI.callPV(memoryObjects.length, memoryObjects, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMemoryObjectParameterivEXT(@NativeType("GLuint") int memoryObject, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 268 */     long __functionAddress = (GL.getICD()).glMemoryObjectParameterivEXT;
/* 269 */     if (Checks.CHECKS) {
/* 270 */       Checks.check(__functionAddress);
/* 271 */       Checks.check(params, 1);
/*     */     } 
/* 273 */     JNI.callPV(memoryObject, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetMemoryObjectParameterivEXT(@NativeType("GLuint") int memoryObject, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 278 */     long __functionAddress = (GL.getICD()).glGetMemoryObjectParameterivEXT;
/* 279 */     if (Checks.CHECKS) {
/* 280 */       Checks.check(__functionAddress);
/* 281 */       Checks.check(params, 1);
/*     */     } 
/* 283 */     JNI.callPV(memoryObject, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglGetUnsignedBytevEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGetUnsignedBytei_vEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglDeleteMemoryObjectsEXT(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsMemoryObjectEXT(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglCreateMemoryObjectsEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMemoryObjectParameterivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetMemoryObjectParameterivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void glTexStorageMem2DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLuint") int paramInt6, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glTexStorageMem2DMultisampleEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLuint") int paramInt6, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glTexStorageMem3DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLsizei") int paramInt6, @NativeType("GLuint") int paramInt7, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glTexStorageMem3DMultisampleEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLsizei") int paramInt6, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLuint") int paramInt7, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glBufferStorageMemEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLsizeiptr") long paramLong1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint64") long paramLong2);
/*     */   
/*     */   public static native void glTextureStorageMem2DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLuint") int paramInt6, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glTextureStorageMem2DMultisampleEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLuint") int paramInt6, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glTextureStorageMem3DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLsizei") int paramInt6, @NativeType("GLuint") int paramInt7, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glTextureStorageMem3DMultisampleEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLsizei") int paramInt6, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLuint") int paramInt7, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glNamedBufferStorageMemEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLsizeiptr") long paramLong1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint64") long paramLong2);
/*     */   
/*     */   public static native void glTexStorageMem1DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLuint") int paramInt5, @NativeType("GLuint64") long paramLong);
/*     */   
/*     */   public static native void glTextureStorageMem1DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLuint") int paramInt5, @NativeType("GLuint64") long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTMemoryObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */