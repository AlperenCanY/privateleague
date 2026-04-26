/*     */ package org.lwjgl.system.libc;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.Library;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ 
/*     */ public class LibCString
/*     */ {
/*     */   static {
/*  18 */     Library.initialize();
/*     */   }
/*     */   protected LibCString() {
/*  21 */     throw new UnsupportedOperationException();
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
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") ByteBuffer dest, int c) {
/*  43 */     return nmemset(MemoryUtil.memAddress(dest), c, dest.remaining());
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
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") ShortBuffer dest, int c) {
/*  56 */     return nmemset(MemoryUtil.memAddress(dest), c, Integer.toUnsignedLong(dest.remaining()) << 1L);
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
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") IntBuffer dest, int c) {
/*  69 */     return nmemset(MemoryUtil.memAddress(dest), c, Integer.toUnsignedLong(dest.remaining()) << 2L);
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
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") LongBuffer dest, int c) {
/*  82 */     return nmemset(MemoryUtil.memAddress(dest), c, Integer.toUnsignedLong(dest.remaining()) << 3L);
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
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") FloatBuffer dest, int c) {
/*  95 */     return nmemset(MemoryUtil.memAddress(dest), c, Integer.toUnsignedLong(dest.remaining()) << 2L);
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
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") DoubleBuffer dest, int c) {
/* 108 */     return nmemset(MemoryUtil.memAddress(dest), c, Integer.toUnsignedLong(dest.remaining()) << 3L);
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
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") ByteBuffer dest, @NativeType("void const *") ByteBuffer src) {
/* 130 */     if (Checks.CHECKS) {
/* 131 */       Checks.check(dest, src.remaining());
/*     */     }
/* 133 */     return nmemcpy(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), src.remaining());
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
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") ShortBuffer dest, @NativeType("void const *") ShortBuffer src) {
/* 146 */     if (Checks.CHECKS) {
/* 147 */       Checks.check(dest, src.remaining());
/*     */     }
/* 149 */     return nmemcpy(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 1L);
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
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") IntBuffer dest, @NativeType("void const *") IntBuffer src) {
/* 162 */     if (Checks.CHECKS) {
/* 163 */       Checks.check(dest, src.remaining());
/*     */     }
/* 165 */     return nmemcpy(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 2L);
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
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") LongBuffer dest, @NativeType("void const *") LongBuffer src) {
/* 178 */     if (Checks.CHECKS) {
/* 179 */       Checks.check(dest, src.remaining());
/*     */     }
/* 181 */     return nmemcpy(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 3L);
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
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") FloatBuffer dest, @NativeType("void const *") FloatBuffer src) {
/* 194 */     if (Checks.CHECKS) {
/* 195 */       Checks.check(dest, src.remaining());
/*     */     }
/* 197 */     return nmemcpy(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 2L);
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
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") DoubleBuffer dest, @NativeType("void const *") DoubleBuffer src) {
/* 210 */     if (Checks.CHECKS) {
/* 211 */       Checks.check(dest, src.remaining());
/*     */     }
/* 213 */     return nmemcpy(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 3L);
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
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") ByteBuffer dest, @NativeType("void const *") ByteBuffer src) {
/* 238 */     if (Checks.CHECKS) {
/* 239 */       Checks.check(dest, src.remaining());
/*     */     }
/* 241 */     return nmemmove(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), src.remaining());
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
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") ShortBuffer dest, @NativeType("void const *") ShortBuffer src) {
/* 257 */     if (Checks.CHECKS) {
/* 258 */       Checks.check(dest, src.remaining());
/*     */     }
/* 260 */     return nmemmove(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 1L);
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
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") IntBuffer dest, @NativeType("void const *") IntBuffer src) {
/* 276 */     if (Checks.CHECKS) {
/* 277 */       Checks.check(dest, src.remaining());
/*     */     }
/* 279 */     return nmemmove(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 2L);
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
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") LongBuffer dest, @NativeType("void const *") LongBuffer src) {
/* 295 */     if (Checks.CHECKS) {
/* 296 */       Checks.check(dest, src.remaining());
/*     */     }
/* 298 */     return nmemmove(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 3L);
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
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") FloatBuffer dest, @NativeType("void const *") FloatBuffer src) {
/* 314 */     if (Checks.CHECKS) {
/* 315 */       Checks.check(dest, src.remaining());
/*     */     }
/* 317 */     return nmemmove(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 2L);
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
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") DoubleBuffer dest, @NativeType("void const *") DoubleBuffer src) {
/* 333 */     if (Checks.CHECKS) {
/* 334 */       Checks.check(dest, src.remaining());
/*     */     }
/* 336 */     return nmemmove(MemoryUtil.memAddress(dest), MemoryUtil.memAddress(src), Integer.toUnsignedLong(src.remaining()) << 3L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") byte[] dest, int c) {
/* 345 */     return nmemset(dest, c, Integer.toUnsignedLong(dest.length) << 0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") short[] dest, int c) {
/* 354 */     return nmemset(dest, c, Integer.toUnsignedLong(dest.length) << 1L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") int[] dest, int c) {
/* 363 */     return nmemset(dest, c, Integer.toUnsignedLong(dest.length) << 2L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") long[] dest, int c) {
/* 372 */     return nmemset(dest, c, Integer.toUnsignedLong(dest.length) << 3L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") float[] dest, int c) {
/* 381 */     return nmemset(dest, c, Integer.toUnsignedLong(dest.length) << 2L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memset(@NativeType("void *") double[] dest, int c) {
/* 390 */     return nmemset(dest, c, Integer.toUnsignedLong(dest.length) << 3L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") byte[] dest, @NativeType("void const *") byte[] src) {
/* 399 */     if (Checks.CHECKS) {
/* 400 */       Checks.check(dest, src.length);
/*     */     }
/* 402 */     return nmemcpy(dest, src, Integer.toUnsignedLong(src.length) << 0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") short[] dest, @NativeType("void const *") short[] src) {
/* 411 */     if (Checks.CHECKS) {
/* 412 */       Checks.check(dest, src.length);
/*     */     }
/* 414 */     return nmemcpy(dest, src, Integer.toUnsignedLong(src.length) << 1L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") int[] dest, @NativeType("void const *") int[] src) {
/* 423 */     if (Checks.CHECKS) {
/* 424 */       Checks.check(dest, src.length);
/*     */     }
/* 426 */     return nmemcpy(dest, src, Integer.toUnsignedLong(src.length) << 2L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") long[] dest, @NativeType("void const *") long[] src) {
/* 435 */     if (Checks.CHECKS) {
/* 436 */       Checks.check(dest, src.length);
/*     */     }
/* 438 */     return nmemcpy(dest, src, Integer.toUnsignedLong(src.length) << 3L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") float[] dest, @NativeType("void const *") float[] src) {
/* 447 */     if (Checks.CHECKS) {
/* 448 */       Checks.check(dest, src.length);
/*     */     }
/* 450 */     return nmemcpy(dest, src, Integer.toUnsignedLong(src.length) << 2L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memcpy(@NativeType("void *") double[] dest, @NativeType("void const *") double[] src) {
/* 459 */     if (Checks.CHECKS) {
/* 460 */       Checks.check(dest, src.length);
/*     */     }
/* 462 */     return nmemcpy(dest, src, Integer.toUnsignedLong(src.length) << 3L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") byte[] dest, @NativeType("void const *") byte[] src) {
/* 471 */     if (Checks.CHECKS) {
/* 472 */       Checks.check(dest, src.length);
/*     */     }
/* 474 */     return nmemmove(dest, src, Integer.toUnsignedLong(src.length) << 0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") short[] dest, @NativeType("void const *") short[] src) {
/* 483 */     if (Checks.CHECKS) {
/* 484 */       Checks.check(dest, src.length);
/*     */     }
/* 486 */     return nmemmove(dest, src, Integer.toUnsignedLong(src.length) << 1L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") int[] dest, @NativeType("void const *") int[] src) {
/* 495 */     if (Checks.CHECKS) {
/* 496 */       Checks.check(dest, src.length);
/*     */     }
/* 498 */     return nmemmove(dest, src, Integer.toUnsignedLong(src.length) << 2L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") long[] dest, @NativeType("void const *") long[] src) {
/* 507 */     if (Checks.CHECKS) {
/* 508 */       Checks.check(dest, src.length);
/*     */     }
/* 510 */     return nmemmove(dest, src, Integer.toUnsignedLong(src.length) << 3L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") float[] dest, @NativeType("void const *") float[] src) {
/* 519 */     if (Checks.CHECKS) {
/* 520 */       Checks.check(dest, src.length);
/*     */     }
/* 522 */     return nmemmove(dest, src, Integer.toUnsignedLong(src.length) << 2L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long memmove(@NativeType("void *") double[] dest, @NativeType("void const *") double[] src) {
/* 531 */     if (Checks.CHECKS) {
/* 532 */       Checks.check(dest, src.length);
/*     */     }
/* 534 */     return nmemmove(dest, src, Integer.toUnsignedLong(src.length) << 3L);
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
/*     */   @NativeType("void *")
/*     */   public static <T extends CustomBuffer<T>> long memset(@NativeType("void *") T dest, @NativeType("int") int c) {
/* 547 */     return nmemset(MemoryUtil.memAddress((CustomBuffer)dest), c, Integer.toUnsignedLong(dest.remaining()) * dest.sizeof());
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
/*     */   @NativeType("void *")
/*     */   public static <T extends CustomBuffer<T>> long memcpy(@NativeType("void *") T dest, @NativeType("void const *") T src) {
/* 560 */     if (Checks.CHECKS) {
/* 561 */       Checks.check((CustomBuffer)src, dest.remaining());
/*     */     }
/* 563 */     return nmemcpy(MemoryUtil.memAddress((CustomBuffer)dest), MemoryUtil.memAddress((CustomBuffer)src), src.remaining() * src.sizeof());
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
/*     */   @NativeType("void *")
/*     */   public static <T extends CustomBuffer<T>> long memmove(@NativeType("void *") T dest, @NativeType("void const *") T src) {
/* 579 */     if (Checks.CHECKS) {
/* 580 */       Checks.check((CustomBuffer)src, dest.remaining());
/*     */     }
/* 582 */     return nmemmove(MemoryUtil.memAddress((CustomBuffer)dest), MemoryUtil.memAddress((CustomBuffer)src), src.remaining() * src.sizeof());
/*     */   }
/*     */   
/*     */   public static native long nmemset(long paramLong1, int paramInt, long paramLong2);
/*     */   
/*     */   public static native long nmemcpy(long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native long nmemmove(long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native long nmemset(byte[] paramArrayOfbyte, int paramInt, long paramLong);
/*     */   
/*     */   public static native long nmemset(short[] paramArrayOfshort, int paramInt, long paramLong);
/*     */   
/*     */   public static native long nmemset(int[] paramArrayOfint, int paramInt, long paramLong);
/*     */   
/*     */   public static native long nmemset(long[] paramArrayOflong, int paramInt, long paramLong);
/*     */   
/*     */   public static native long nmemset(float[] paramArrayOffloat, int paramInt, long paramLong);
/*     */   
/*     */   public static native long nmemset(double[] paramArrayOfdouble, int paramInt, long paramLong);
/*     */   
/*     */   public static native long nmemcpy(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, long paramLong);
/*     */   
/*     */   public static native long nmemcpy(short[] paramArrayOfshort1, short[] paramArrayOfshort2, long paramLong);
/*     */   
/*     */   public static native long nmemcpy(int[] paramArrayOfint1, int[] paramArrayOfint2, long paramLong);
/*     */   
/*     */   public static native long nmemcpy(long[] paramArrayOflong1, long[] paramArrayOflong2, long paramLong);
/*     */   
/*     */   public static native long nmemcpy(float[] paramArrayOffloat1, float[] paramArrayOffloat2, long paramLong);
/*     */   
/*     */   public static native long nmemcpy(double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, long paramLong);
/*     */   
/*     */   public static native long nmemmove(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, long paramLong);
/*     */   
/*     */   public static native long nmemmove(short[] paramArrayOfshort1, short[] paramArrayOfshort2, long paramLong);
/*     */   
/*     */   public static native long nmemmove(int[] paramArrayOfint1, int[] paramArrayOfint2, long paramLong);
/*     */   
/*     */   public static native long nmemmove(long[] paramArrayOflong1, long[] paramArrayOflong2, long paramLong);
/*     */   
/*     */   public static native long nmemmove(float[] paramArrayOffloat1, float[] paramArrayOffloat2, long paramLong);
/*     */   
/*     */   public static native long nmemmove(double[] paramArrayOfdouble1, double[] paramArrayOfdouble2, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\libc\LibCString.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */