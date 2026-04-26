/*     */ package org.lwjgl;
/*     */ 
/*     */ import java.nio.BufferOverflowException;
/*     */ import java.nio.BufferUnderflowException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.CheckIntrinsics;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.Pointer;
/*     */ 
/*     */ public class PointerBuffer extends CustomBuffer<PointerBuffer> implements Comparable<PointerBuffer> {
/*     */   protected PointerBuffer(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
/*  20 */     super(address, container, mark, position, limit, capacity);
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
/*     */   public static PointerBuffer allocateDirect(int capacity) {
/*  35 */     ByteBuffer source = BufferUtils.createByteBuffer(BufferUtils.getAllocationSize(capacity, POINTER_SHIFT));
/*  36 */     return (PointerBuffer)wrap(PointerBuffer.class, MemoryUtil.memAddress(source), capacity, source);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PointerBuffer create(long address, int capacity) {
/*  46 */     return (PointerBuffer)wrap(PointerBuffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PointerBuffer create(ByteBuffer source) {
/*  55 */     int capacity = source.remaining() >> POINTER_SHIFT;
/*  56 */     return (PointerBuffer)wrap(PointerBuffer.class, MemoryUtil.memAddress(source), capacity, source);
/*     */   }
/*     */ 
/*     */   
/*     */   protected PointerBuffer self() {
/*  61 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public int sizeof() {
/*  66 */     return POINTER_SIZE;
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
/*  77 */     return MemoryUtil.memGetAddress(this.address + Integer.toUnsignedLong(nextGetIndex()) * POINTER_SIZE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long get(ByteBuffer source) {
/*  86 */     if (source.remaining() < POINTER_SIZE) {
/*  87 */       throw new BufferUnderflowException();
/*     */     }
/*     */     
/*     */     try {
/*  91 */       return MemoryUtil.memGetAddress(MemoryUtil.memAddress(source));
/*     */     } finally {
/*  93 */       source.position(source.position() + POINTER_SIZE);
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
/*     */   public PointerBuffer put(long p) {
/* 109 */     MemoryUtil.memPutAddress(this.address + Integer.toUnsignedLong(nextPutIndex()) * POINTER_SIZE, p);
/* 110 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void put(ByteBuffer target, long p) {
/* 120 */     if (target.remaining() < POINTER_SIZE) {
/* 121 */       throw new BufferOverflowException();
/*     */     }
/*     */     
/*     */     try {
/* 125 */       MemoryUtil.memPutAddress(MemoryUtil.memAddress(target), p);
/*     */     } finally {
/* 127 */       target.position(target.position() + POINTER_SIZE);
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
/* 141 */     return MemoryUtil.memGetAddress(this.address + Checks.check(index, this.limit) * POINTER_SIZE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long get(ByteBuffer source, int index) {
/* 151 */     CheckIntrinsics.checkFromIndexSize(index, POINTER_SIZE, source.limit());
/* 152 */     return MemoryUtil.memGetAddress(MemoryUtil.memAddress0(source) + index);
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
/*     */   public PointerBuffer put(int index, long p) {
/* 168 */     MemoryUtil.memPutAddress(this.address + Checks.check(index, this.limit) * POINTER_SIZE, p);
/* 169 */     return this;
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
/* 180 */     CheckIntrinsics.checkFromIndexSize(index, POINTER_SIZE, target.limit());
/* 181 */     MemoryUtil.memPutAddress(MemoryUtil.memAddress0(target) + index, p);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PointerBuffer put(Pointer pointer) {
/* 188 */     put(pointer.address());
/* 189 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public PointerBuffer put(int index, Pointer pointer) {
/* 194 */     put(index, pointer.address());
/* 195 */     return this;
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
/*     */   public PointerBuffer put(ByteBuffer buffer) {
/* 210 */     put(MemoryUtil.memAddress(buffer));
/* 211 */     return this;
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
/*     */   public PointerBuffer put(ShortBuffer buffer) {
/* 224 */     put(MemoryUtil.memAddress(buffer));
/* 225 */     return this;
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
/*     */   public PointerBuffer put(IntBuffer buffer) {
/* 238 */     put(MemoryUtil.memAddress(buffer));
/* 239 */     return this;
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
/*     */   public PointerBuffer put(LongBuffer buffer) {
/* 252 */     put(MemoryUtil.memAddress(buffer));
/* 253 */     return this;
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
/*     */   public PointerBuffer put(FloatBuffer buffer) {
/* 266 */     put(MemoryUtil.memAddress(buffer));
/* 267 */     return this;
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
/*     */   public PointerBuffer put(DoubleBuffer buffer) {
/* 280 */     put(MemoryUtil.memAddress(buffer));
/* 281 */     return this;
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
/*     */   public PointerBuffer putAddressOf(CustomBuffer<?> buffer) {
/* 294 */     put(MemoryUtil.memAddress(buffer));
/* 295 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PointerBuffer put(int index, ByteBuffer buffer) {
/* 302 */     put(index, MemoryUtil.memAddress(buffer));
/* 303 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public PointerBuffer put(int index, ShortBuffer buffer) {
/* 308 */     put(index, MemoryUtil.memAddress(buffer));
/* 309 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public PointerBuffer put(int index, IntBuffer buffer) {
/* 314 */     put(index, MemoryUtil.memAddress(buffer));
/* 315 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public PointerBuffer put(int index, LongBuffer buffer) {
/* 320 */     put(index, MemoryUtil.memAddress(buffer));
/* 321 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public PointerBuffer put(int index, FloatBuffer buffer) {
/* 326 */     put(index, MemoryUtil.memAddress(buffer));
/* 327 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public PointerBuffer put(int index, DoubleBuffer buffer) {
/* 332 */     put(index, MemoryUtil.memAddress(buffer));
/* 333 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public PointerBuffer putAddressOf(int index, CustomBuffer<?> buffer) {
/* 338 */     put(index, MemoryUtil.memAddress(buffer));
/* 339 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getByteBuffer(int size) {
/* 350 */     return MemoryUtil.memByteBuffer(get(), size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortBuffer getShortBuffer(int size) {
/* 358 */     return MemoryUtil.memShortBuffer(get(), size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IntBuffer getIntBuffer(int size) {
/* 366 */     return MemoryUtil.memIntBuffer(get(), size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LongBuffer getLongBuffer(int size) {
/* 374 */     return MemoryUtil.memLongBuffer(get(), size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FloatBuffer getFloatBuffer(int size) {
/* 382 */     return MemoryUtil.memFloatBuffer(get(), size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DoubleBuffer getDoubleBuffer(int size) {
/* 390 */     return MemoryUtil.memDoubleBuffer(get(), size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PointerBuffer getPointerBuffer(int size) {
/* 398 */     return MemoryUtil.memPointerBuffer(get(), size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStringASCII() {
/* 406 */     return MemoryUtil.memASCII(get());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStringUTF8() {
/* 414 */     return MemoryUtil.memUTF8(get());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStringUTF16() {
/* 422 */     return MemoryUtil.memUTF16(get());
/*     */   }
/*     */ 
/*     */   
/*     */   public ByteBuffer getByteBuffer(int index, int size) {
/* 427 */     return MemoryUtil.memByteBuffer(get(index), size);
/*     */   }
/*     */   public ShortBuffer getShortBuffer(int index, int size) {
/* 430 */     return MemoryUtil.memShortBuffer(get(index), size);
/*     */   }
/*     */   public IntBuffer getIntBuffer(int index, int size) {
/* 433 */     return MemoryUtil.memIntBuffer(get(index), size);
/*     */   }
/*     */   public LongBuffer getLongBuffer(int index, int size) {
/* 436 */     return MemoryUtil.memLongBuffer(get(index), size);
/*     */   }
/*     */   public FloatBuffer getFloatBuffer(int index, int size) {
/* 439 */     return MemoryUtil.memFloatBuffer(get(index), size);
/*     */   }
/*     */   public DoubleBuffer getDoubleBuffer(int index, int size) {
/* 442 */     return MemoryUtil.memDoubleBuffer(get(index), size);
/*     */   }
/*     */   public PointerBuffer getPointerBuffer(int index, int size) {
/* 445 */     return MemoryUtil.memPointerBuffer(get(index), size);
/*     */   }
/*     */   public String getStringASCII(int index) {
/* 448 */     return MemoryUtil.memASCII(get(index));
/*     */   }
/*     */   public String getStringUTF8(int index) {
/* 451 */     return MemoryUtil.memUTF8(get(index));
/*     */   }
/*     */   public String getStringUTF16(int index) {
/* 454 */     return MemoryUtil.memUTF16(get(index));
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
/*     */   public PointerBuffer get(long[] dst) {
/* 472 */     return get(dst, 0, dst.length);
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
/*     */   public PointerBuffer get(long[] dst, int offset, int length) {
/* 503 */     if (BITS64) {
/* 504 */       MemoryUtil.memLongBuffer(address(), remaining()).get(dst, offset, length);
/* 505 */       position(position() + length);
/*     */     } else {
/* 507 */       get32(dst, offset, length);
/*     */     } 
/*     */     
/* 510 */     return this;
/*     */   }
/*     */   
/*     */   private void get32(long[] dst, int offset, int length) {
/* 514 */     CheckIntrinsics.checkFromIndexSize(offset, length, dst.length);
/* 515 */     if (remaining() < length) {
/* 516 */       throw new BufferUnderflowException();
/*     */     }
/* 518 */     for (int i = offset, end = offset + length; i < end; i++) {
/* 519 */       dst[i] = get();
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
/*     */   public PointerBuffer put(long[] src) {
/* 537 */     return put(src, 0, src.length);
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
/*     */   public PointerBuffer put(long[] src, int offset, int length) {
/* 568 */     if (BITS64) {
/* 569 */       MemoryUtil.memLongBuffer(address(), remaining()).put(src, offset, length);
/* 570 */       position(position() + length);
/*     */     } else {
/* 572 */       put32(src, offset, length);
/*     */     } 
/*     */     
/* 575 */     return this;
/*     */   }
/*     */   
/*     */   private void put32(long[] src, int offset, int length) {
/* 579 */     CheckIntrinsics.checkFromIndexSize(offset, length, src.length);
/* 580 */     if (remaining() < length) {
/* 581 */       throw new BufferOverflowException();
/*     */     }
/* 583 */     int end = offset + length;
/* 584 */     for (int i = offset; i < end; i++) {
/* 585 */       put(src[i]);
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
/* 601 */     int h = 1;
/* 602 */     int p = position();
/* 603 */     for (int i = limit() - 1; i >= p; i--) {
/* 604 */       h = 31 * h + (int)get(i);
/*     */     }
/* 606 */     return h;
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
/* 629 */     if (!(ob instanceof PointerBuffer)) {
/* 630 */       return false;
/*     */     }
/* 632 */     PointerBuffer that = (PointerBuffer)ob;
/* 633 */     if (remaining() != that.remaining()) {
/* 634 */       return false;
/*     */     }
/* 636 */     int p = position();
/* 637 */     for (int i = limit() - 1, j = that.limit() - 1; i >= p; i--, j--) {
/* 638 */       long v1 = get(i);
/* 639 */       long v2 = that.get(j);
/* 640 */       if (v1 != v2) {
/* 641 */         return false;
/*     */       }
/*     */     } 
/* 644 */     return true;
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
/*     */   public int compareTo(PointerBuffer that) {
/* 659 */     int n = position() + Math.min(remaining(), that.remaining());
/* 660 */     for (int i = position(), j = that.position(); i < n; ) {
/* 661 */       long v1 = get(i);
/* 662 */       long v2 = that.get(j);
/* 663 */       if (v1 == v2) {
/*     */         i++; j++; continue;
/*     */       } 
/* 666 */       if (v1 < v2) {
/* 667 */         return -1;
/*     */       }
/* 669 */       return 1;
/*     */     } 
/* 671 */     return remaining() - that.remaining();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\PointerBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */