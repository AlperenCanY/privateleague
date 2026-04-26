/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.nio.BufferOverflowException;
/*     */ import java.nio.BufferUnderflowException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.InvalidMarkException;
/*     */ import javax.annotation.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class CustomBuffer<SELF extends CustomBuffer<SELF>>
/*     */   extends Pointer.Default
/*     */ {
/*     */   @Nullable
/*     */   protected ByteBuffer container;
/*     */   protected int mark;
/*     */   protected int position;
/*     */   protected int limit;
/*     */   protected int capacity;
/*     */   
/*     */   protected CustomBuffer(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
/*  25 */     super(address);
/*     */     
/*  27 */     this.container = container;
/*     */     
/*  29 */     this.mark = mark;
/*  30 */     this.position = position;
/*  31 */     this.limit = limit;
/*  32 */     this.capacity = capacity;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract int sizeof();
/*     */ 
/*     */   
/*     */   public long address0() {
/*  40 */     return this.address;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long address() {
/*  46 */     return this.address + Integer.toUnsignedLong(this.position) * sizeof();
/*     */   }
/*     */ 
/*     */   
/*     */   public long address(int position) {
/*  51 */     return this.address + Integer.toUnsignedLong(position) * sizeof();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void free() {
/*  60 */     MemoryUtil.nmemFree(this.address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int capacity() {
/*  69 */     return this.capacity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int position() {
/*  78 */     return this.position;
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
/*     */   public SELF position(int position) {
/*  91 */     if (position < 0 || this.limit < position) {
/*  92 */       throw new IllegalArgumentException();
/*     */     }
/*  94 */     this.position = position;
/*  95 */     if (position < this.mark) {
/*  96 */       this.mark = -1;
/*     */     }
/*  98 */     return self();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int limit() {
/* 107 */     return this.limit;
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
/*     */   public SELF limit(int limit) {
/* 121 */     if (limit < 0 || this.capacity < limit) {
/* 122 */       throw new IllegalArgumentException();
/*     */     }
/* 124 */     this.limit = limit;
/* 125 */     if (limit < this.position) {
/* 126 */       this.position = limit;
/*     */     }
/* 128 */     if (limit < this.mark) {
/* 129 */       this.mark = -1;
/*     */     }
/* 131 */     return self();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SELF mark() {
/* 140 */     this.mark = this.position;
/* 141 */     return self();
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
/*     */   public SELF reset() {
/* 154 */     int m = this.mark;
/* 155 */     if (m < 0) {
/* 156 */       throw new InvalidMarkException();
/*     */     }
/* 158 */     this.position = m;
/* 159 */     return self();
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
/*     */   public SELF clear() {
/* 177 */     this.position = 0;
/* 178 */     this.limit = this.capacity;
/* 179 */     this.mark = -1;
/* 180 */     return self();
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
/*     */   public SELF flip() {
/* 200 */     this.limit = this.position;
/* 201 */     this.position = 0;
/* 202 */     this.mark = -1;
/* 203 */     return self();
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
/*     */   public SELF rewind() {
/* 220 */     this.position = 0;
/* 221 */     this.mark = -1;
/* 222 */     return self();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int remaining() {
/* 231 */     return this.limit - this.position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasRemaining() {
/* 240 */     return (this.position < this.limit);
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
/*     */   public SELF slice() {
/*     */     CustomBuffer customBuffer;
/*     */     try {
/* 258 */       customBuffer = (CustomBuffer)UNSAFE.allocateInstance(getClass());
/* 259 */     } catch (InstantiationException e) {
/* 260 */       throw new UnsupportedOperationException(e);
/*     */     } 
/*     */     
/* 263 */     UNSAFE.putLong(customBuffer, ADDRESS, this.address + Integer.toUnsignedLong(this.position) * sizeof());
/* 264 */     UNSAFE.putInt(customBuffer, BUFFER_MARK, -1);
/* 265 */     UNSAFE.putInt(customBuffer, BUFFER_LIMIT, remaining());
/* 266 */     UNSAFE.putInt(customBuffer, BUFFER_CAPACITY, remaining());
/* 267 */     UNSAFE.putObject(customBuffer, BUFFER_CONTAINER, this.container);
/*     */     
/* 269 */     return (SELF)customBuffer;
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
/*     */   public SELF slice(int offset, int capacity) {
/*     */     CustomBuffer customBuffer;
/* 284 */     int position = this.position + offset;
/* 285 */     if (offset < 0 || this.limit < offset) {
/* 286 */       throw new IllegalArgumentException();
/*     */     }
/*     */     
/* 289 */     if (capacity < 0 || this.capacity - position < capacity) {
/* 290 */       throw new IllegalArgumentException();
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/* 295 */       customBuffer = (CustomBuffer)UNSAFE.allocateInstance(getClass());
/* 296 */     } catch (InstantiationException e) {
/* 297 */       throw new UnsupportedOperationException(e);
/*     */     } 
/*     */     
/* 300 */     UNSAFE.putLong(customBuffer, ADDRESS, this.address + Integer.toUnsignedLong(position) * sizeof());
/* 301 */     UNSAFE.putInt(customBuffer, BUFFER_MARK, -1);
/* 302 */     UNSAFE.putInt(customBuffer, BUFFER_LIMIT, capacity);
/* 303 */     UNSAFE.putInt(customBuffer, BUFFER_CAPACITY, capacity);
/* 304 */     UNSAFE.putObject(customBuffer, BUFFER_CONTAINER, this.container);
/*     */     
/* 306 */     return (SELF)customBuffer;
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
/*     */   public SELF duplicate() {
/*     */     CustomBuffer customBuffer;
/*     */     try {
/* 323 */       customBuffer = (CustomBuffer)UNSAFE.allocateInstance(getClass());
/* 324 */     } catch (InstantiationException e) {
/* 325 */       throw new UnsupportedOperationException(e);
/*     */     } 
/*     */     
/* 328 */     UNSAFE.putLong(customBuffer, ADDRESS, this.address);
/* 329 */     UNSAFE.putInt(customBuffer, BUFFER_MARK, this.mark);
/* 330 */     UNSAFE.putInt(customBuffer, BUFFER_POSITION, this.position);
/* 331 */     UNSAFE.putInt(customBuffer, BUFFER_LIMIT, this.limit);
/* 332 */     UNSAFE.putInt(customBuffer, BUFFER_CAPACITY, this.capacity);
/* 333 */     UNSAFE.putObject(customBuffer, BUFFER_CONTAINER, this.container);
/*     */     
/* 335 */     return (SELF)customBuffer;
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
/*     */   public SELF put(SELF src) {
/* 367 */     if (src == this) {
/* 368 */       throw new IllegalArgumentException();
/*     */     }
/* 370 */     int n = src.remaining();
/* 371 */     if (remaining() < n) {
/* 372 */       throw new BufferOverflowException();
/*     */     }
/*     */     
/* 375 */     MemoryUtil.memCopy(src.address(), address(), Integer.toUnsignedLong(n) * sizeof());
/* 376 */     this.position += n;
/*     */     
/* 378 */     return self();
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
/*     */   public SELF compact() {
/* 398 */     MemoryUtil.memCopy(address(), this.address, Integer.toUnsignedLong(remaining()) * sizeof());
/* 399 */     position(remaining());
/* 400 */     limit(capacity());
/* 401 */     this.mark = -1;
/*     */     
/* 403 */     return self();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 412 */     return getClass().getName() + "[pos=" + position() + " lim=" + limit() + " cap=" + capacity() + "]";
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract SELF self();
/*     */ 
/*     */   
/*     */   protected final int nextGetIndex() {
/* 420 */     if (this.position < this.limit) {
/* 421 */       return this.position++;
/*     */     }
/* 423 */     throw new BufferUnderflowException();
/*     */   }
/*     */   
/*     */   protected final int nextPutIndex() {
/* 427 */     if (this.position < this.limit) {
/* 428 */       return this.position++;
/*     */     }
/* 430 */     throw new BufferOverflowException();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\CustomBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */