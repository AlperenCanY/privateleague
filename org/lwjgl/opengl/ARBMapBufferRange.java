/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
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
/*     */ public class ARBMapBufferRange
/*     */ {
/*     */   public static final int GL_MAP_READ_BIT = 1;
/*     */   public static final int GL_MAP_WRITE_BIT = 2;
/*     */   public static final int GL_MAP_INVALIDATE_RANGE_BIT = 4;
/*     */   public static final int GL_MAP_INVALIDATE_BUFFER_BIT = 8;
/*     */   public static final int GL_MAP_FLUSH_EXPLICIT_BIT = 16;
/*     */   public static final int GL_MAP_UNSYNCHRONIZED_BIT = 32;
/*     */   
/*     */   static {
/*  45 */     GL.initialize();
/*     */   }
/*     */   protected ARBMapBufferRange() {
/*  48 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  52 */     return Checks.checkFunctions(new long[] { caps.glMapBufferRange, caps.glFlushMappedBufferRange });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglMapBufferRange(int target, long offset, long length, int access) {
/*  61 */     return GL30C.nglMapBufferRange(target, offset, length, access);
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapBufferRange(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long length, @NativeType("GLbitfield") int access) {
/*  82 */     return GL30C.glMapBufferRange(target, offset, length, access);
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapBufferRange(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long length, @NativeType("GLbitfield") int access, @Nullable ByteBuffer old_buffer) {
/* 103 */     return GL30C.glMapBufferRange(target, offset, length, access, old_buffer);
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
/*     */   public static void glFlushMappedBufferRange(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long length) {
/* 116 */     GL30C.glFlushMappedBufferRange(target, offset, length);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBMapBufferRange.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */