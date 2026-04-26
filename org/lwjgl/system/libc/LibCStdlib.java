/*     */ package org.lwjgl.system.libc;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.Library;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Pointer;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LibCStdlib
/*     */ {
/*     */   static {
/*  21 */     Library.initialize();
/*     */   }
/*     */   protected LibCStdlib() {
/*  24 */     throw new UnsupportedOperationException();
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer malloc(@NativeType("size_t") long size) {
/*  41 */     long __result = nmalloc(size);
/*  42 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer calloc(@NativeType("size_t") long nmemb, @NativeType("size_t") long size) {
/*  61 */     long __result = ncalloc(nmemb, size);
/*  62 */     return MemoryUtil.memByteBufferSafe(__result, (int)nmemb * (int)size);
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
/*     */   public static ByteBuffer realloc(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size) {
/*  83 */     long __result = nrealloc(MemoryUtil.memAddressSafe(ptr), size);
/*  84 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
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
/*     */   public static void free(@Nullable @NativeType("void *") ByteBuffer ptr) {
/*  99 */     nfree(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void free(@Nullable @NativeType("void *") ShortBuffer ptr) {
/* 109 */     nfree(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void free(@Nullable @NativeType("void *") IntBuffer ptr) {
/* 119 */     nfree(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void free(@Nullable @NativeType("void *") LongBuffer ptr) {
/* 129 */     nfree(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void free(@Nullable @NativeType("void *") FloatBuffer ptr) {
/* 139 */     nfree(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void free(@Nullable @NativeType("void *") DoubleBuffer ptr) {
/* 149 */     nfree(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void free(@Nullable @NativeType("void *") PointerBuffer ptr) {
/* 159 */     nfree(MemoryUtil.memAddressSafe((Pointer)ptr));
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
/*     */   public static ByteBuffer aligned_alloc(@NativeType("size_t") long alignment, @NativeType("size_t") long size) {
/* 177 */     long __result = naligned_alloc(alignment, size);
/* 178 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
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
/*     */   public static void aligned_free(@Nullable @NativeType("void *") ByteBuffer ptr) {
/* 192 */     naligned_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void aligned_free(@Nullable @NativeType("void *") ShortBuffer ptr) {
/* 201 */     naligned_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void aligned_free(@Nullable @NativeType("void *") IntBuffer ptr) {
/* 210 */     naligned_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void aligned_free(@Nullable @NativeType("void *") LongBuffer ptr) {
/* 219 */     naligned_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void aligned_free(@Nullable @NativeType("void *") FloatBuffer ptr) {
/* 228 */     naligned_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void aligned_free(@Nullable @NativeType("void *") DoubleBuffer ptr) {
/* 237 */     naligned_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void aligned_free(@Nullable @NativeType("void *") PointerBuffer ptr) {
/* 246 */     naligned_free(MemoryUtil.memAddressSafe((Pointer)ptr));
/*     */   }
/*     */   
/*     */   public static native long nmalloc(long paramLong);
/*     */   
/*     */   public static native long ncalloc(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native long nrealloc(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nfree(long paramLong);
/*     */   
/*     */   public static native long naligned_alloc(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void naligned_free(long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\libc\LibCStdlib.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */