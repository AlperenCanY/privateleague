/*     */ package org.lwjgl;
/*     */ 
/*     */ import java.nio.BufferOverflowException;
/*     */ import java.nio.BufferUnderflowException;
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.CheckIntrinsics;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CLongBuffer
/*     */   extends CustomBuffer<CLongBuffer>
/*     */   implements Comparable<CLongBuffer>
/*     */ {
/*     */   protected CLongBuffer(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
/*  25 */     super(address, container, mark, position, limit, capacity);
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
/*     */   public static CLongBuffer allocateDirect(int capacity) {
/*  40 */     ByteBuffer source = BufferUtils.createByteBuffer(BufferUtils.getAllocationSize(capacity, CLONG_SHIFT));
/*  41 */     return (CLongBuffer)wrap(CLongBuffer.class, MemoryUtil.memAddress(source), capacity, source);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CLongBuffer create(long address, int capacity) {
/*  51 */     return (CLongBuffer)wrap(CLongBuffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CLongBuffer create(ByteBuffer source) {
/*  60 */     int capacity = source.remaining() >> CLONG_SHIFT;
/*  61 */     return (CLongBuffer)wrap(CLongBuffer.class, MemoryUtil.memAddress(source), capacity, source);
/*     */   }
/*     */ 
/*     */   
/*     */   protected CLongBuffer self() {
/*  66 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public int sizeof() {
/*  71 */     return CLONG_SIZE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long get() {
/*  82 */     return MemoryUtil.memGetCLong(this.address + Integer.toUnsignedLong(nextGetIndex()) * CLONG_SIZE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long get(ByteBuffer source) {
/*  91 */     if (source.remaining() < CLONG_SIZE) {
/*  92 */       throw new BufferUnderflowException();
/*     */     }
/*     */     
/*     */     try {
/*  96 */       return MemoryUtil.memGetCLong(MemoryUtil.memAddress(source));
/*     */     } finally {
/*  98 */       source.position(source.position() + CLONG_SIZE);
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
/*     */   public CLongBuffer put(long p) {
/* 114 */     MemoryUtil.memPutCLong(this.address + Integer.toUnsignedLong(nextPutIndex()) * CLONG_SIZE, p);
/* 115 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void put(ByteBuffer target, long p) {
/* 125 */     if (target.remaining() < CLONG_SIZE) {
/* 126 */       throw new BufferOverflowException();
/*     */     }
/*     */     
/*     */     try {
/* 130 */       MemoryUtil.memPutCLong(MemoryUtil.memAddress(target), p);
/*     */     } finally {
/* 132 */       target.position(target.position() + CLONG_SIZE);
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
/*     */   public long get(int index) {
/* 146 */     return MemoryUtil.memGetCLong(this.address + Checks.check(index, this.limit) * CLONG_SIZE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long get(ByteBuffer source, int index) {
/* 156 */     CheckIntrinsics.checkFromIndexSize(index, CLONG_SIZE, source.limit());
/* 157 */     return MemoryUtil.memGetCLong(MemoryUtil.memAddress0(source) + index);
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
/*     */   public CLongBuffer put(int index, long p) {
/* 173 */     MemoryUtil.memPutCLong(this.address + Checks.check(index, this.limit) * CLONG_SIZE, p);
/* 174 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void put(ByteBuffer target, int index, long p) {
/* 185 */     CheckIntrinsics.checkFromIndexSize(index, CLONG_SIZE, target.limit());
/* 186 */     MemoryUtil.memPutCLong(MemoryUtil.memAddress0(target) + index, p);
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
/*     */   public CLongBuffer get(long[] dst) {
/* 205 */     return get(dst, 0, dst.length);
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
/*     */   public CLongBuffer get(long[] dst, int offset, int length) {
/* 236 */     if (CLONG_SIZE == 8) {
/* 237 */       MemoryUtil.memLongBuffer(address(), remaining()).get(dst, offset, length);
/* 238 */       position(position() + length);
/*     */     } else {
/* 240 */       get32(dst, offset, length);
/*     */     } 
/*     */     
/* 243 */     return this;
/*     */   }
/*     */   
/*     */   private void get32(long[] dst, int offset, int length) {
/* 247 */     CheckIntrinsics.checkFromIndexSize(offset, length, dst.length);
/* 248 */     if (remaining() < length) {
/* 249 */       throw new BufferUnderflowException();
/*     */     }
/* 251 */     for (int i = offset, end = offset + length; i < end; i++) {
/* 252 */       dst[i] = get();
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
/*     */   public CLongBuffer put(long[] src) {
/* 270 */     return put(src, 0, src.length);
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
/*     */   public CLongBuffer put(long[] src, int offset, int length) {
/* 301 */     if (CLONG_SIZE == 8) {
/* 302 */       MemoryUtil.memLongBuffer(address(), remaining()).put(src, offset, length);
/* 303 */       position(position() + length);
/*     */     } else {
/* 305 */       put32(src, offset, length);
/*     */     } 
/*     */     
/* 308 */     return this;
/*     */   }
/*     */   
/*     */   private void put32(long[] src, int offset, int length) {
/* 312 */     CheckIntrinsics.checkFromIndexSize(offset, length, src.length);
/* 313 */     if (remaining() < length) {
/* 314 */       throw new BufferOverflowException();
/*     */     }
/* 316 */     int end = offset + length;
/* 317 */     for (int i = offset; i < end; i++) {
/* 318 */       put(src[i]);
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
/*     */   public int hashCode() {
/* 334 */     int h = 1;
/* 335 */     int p = position();
/* 336 */     for (int i = limit() - 1; i >= p; i--) {
/* 337 */       h = 31 * h + (int)get(i);
/*     */     }
/* 339 */     return h;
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
/*     */   public boolean equals(Object ob) {
/* 362 */     if (!(ob instanceof CLongBuffer)) {
/* 363 */       return false;
/*     */     }
/* 365 */     CLongBuffer that = (CLongBuffer)ob;
/* 366 */     if (remaining() != that.remaining()) {
/* 367 */       return false;
/*     */     }
/* 369 */     int p = position();
/* 370 */     for (int i = limit() - 1, j = that.limit() - 1; i >= p; i--, j--) {
/* 371 */       long v1 = get(i);
/* 372 */       long v2 = that.get(j);
/* 373 */       if (v1 != v2) {
/* 374 */         return false;
/*     */       }
/*     */     } 
/* 377 */     return true;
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
/*     */   public int compareTo(CLongBuffer that) {
/* 392 */     int n = position() + Math.min(remaining(), that.remaining());
/* 393 */     for (int i = position(), j = that.position(); i < n; ) {
/* 394 */       long v1 = get(i);
/* 395 */       long v2 = that.get(j);
/* 396 */       if (v1 == v2) {
/*     */         i++; j++; continue;
/*     */       } 
/* 399 */       if (v1 < v2) {
/* 400 */         return -1;
/*     */       }
/* 402 */       return 1;
/*     */     } 
/* 404 */     return remaining() - that.remaining();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\CLongBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */