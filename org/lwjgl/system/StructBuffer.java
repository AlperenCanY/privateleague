/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.NoSuchElementException;
/*     */ import java.util.Objects;
/*     */ import java.util.Spliterator;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import javax.annotation.Nullable;
/*     */ 
/*     */ 
/*     */ public abstract class StructBuffer<T extends Struct, SELF extends StructBuffer<T, SELF>>
/*     */   extends CustomBuffer<SELF>
/*     */   implements Iterable<T>
/*     */ {
/*     */   protected StructBuffer(ByteBuffer container, int remaining) {
/*  20 */     super(MemoryUtil.memAddress(container), container, -1, 0, remaining, remaining);
/*     */   }
/*     */   
/*     */   protected StructBuffer(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
/*  24 */     super(address, container, mark, position, limit, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   public int sizeof() {
/*  29 */     return getElementFactory().sizeof();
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
/*     */   public T get() {
/*  43 */     return getElementFactory().wrap(this.address, nextGetIndex(), this.container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SELF get(T value) {
/*  54 */     int sizeof = getElementFactory().sizeof();
/*  55 */     MemoryUtil.memCopy(this.address + Integer.toUnsignedLong(nextGetIndex()) * sizeof, value.address(), sizeof);
/*  56 */     return self();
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
/*     */   public SELF put(T value) {
/*  72 */     int sizeof = getElementFactory().sizeof();
/*  73 */     MemoryUtil.memCopy(value.address(), this.address + Integer.toUnsignedLong(nextPutIndex()) * sizeof, sizeof);
/*  74 */     return self();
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
/*     */   public T get(int index) {
/*  90 */     return getElementFactory().wrap(this.address, check(index, this.limit), this.container);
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
/*     */   public SELF get(int index, T value) {
/* 103 */     int sizeof = getElementFactory().sizeof();
/* 104 */     MemoryUtil.memCopy(this.address + Checks.check(index, this.limit) * sizeof, value.address(), sizeof);
/* 105 */     return self();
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
/*     */   public SELF put(int index, T value) {
/* 122 */     int sizeof = getElementFactory().sizeof();
/* 123 */     MemoryUtil.memCopy(value.address(), this.address + Checks.check(index, this.limit) * sizeof, sizeof);
/* 124 */     return self();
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
/*     */   public SELF apply(Consumer<T> consumer) {
/* 137 */     consumer.accept(get());
/* 138 */     return self();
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
/*     */   public SELF apply(int index, Consumer<T> consumer) {
/* 153 */     consumer.accept(get(index));
/* 154 */     return self();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator<T> iterator() {
/* 161 */     return new StructIterator<>(this.address, this.container, getElementFactory(), this.position, this.limit);
/*     */   }
/*     */ 
/*     */   
/*     */   private static class StructIterator<T extends Struct, SELF extends StructBuffer<T, SELF>>
/*     */     implements Iterator<T>
/*     */   {
/*     */     private long address;
/*     */     
/*     */     @Nullable
/*     */     private ByteBuffer container;
/*     */     
/*     */     private T factory;
/*     */     
/*     */     private int index;
/*     */     private int fence;
/*     */     
/*     */     StructIterator(long address, @Nullable ByteBuffer container, T factory, int position, int limit) {
/* 179 */       this.address = address;
/* 180 */       this.container = container;
/* 181 */       this.factory = factory;
/* 182 */       this.index = position;
/* 183 */       this.fence = limit;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 187 */       return (this.index < this.fence);
/*     */     }
/*     */     
/*     */     public T next() {
/* 191 */       if (Checks.CHECKS && this.fence <= this.index) {
/* 192 */         throw new NoSuchElementException();
/*     */       }
/* 194 */       return this.factory.wrap(this.address, this.index++, this.container);
/*     */     }
/*     */     
/*     */     public void forEachRemaining(Consumer<? super T> action) {
/* 198 */       Objects.requireNonNull(action);
/* 199 */       int i = this.index;
/*     */       try {
/* 201 */         for (; i < this.fence; i++) {
/* 202 */           action.accept(this.factory.wrap(this.address, i, this.container));
/*     */         }
/*     */       } finally {
/* 205 */         this.index = i;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEach(Consumer<? super T> action) {
/* 212 */     Objects.requireNonNull(action);
/* 213 */     T factory = getElementFactory();
/* 214 */     for (int i = this.position, fence = this.limit; i < fence; i++) {
/* 215 */       action.accept(factory.wrap(this.address, i, this.container));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Spliterator<T> spliterator() {
/* 221 */     return new StructSpliterator<>(this.address, this.container, getElementFactory(), this.position, this.limit);
/*     */   }
/*     */ 
/*     */   
/*     */   private static class StructSpliterator<T extends Struct, SELF extends StructBuffer<T, SELF>>
/*     */     implements Spliterator<T>
/*     */   {
/*     */     private long address;
/*     */     @Nullable
/*     */     private ByteBuffer container;
/*     */     private T factory;
/*     */     private int index;
/*     */     private int fence;
/*     */     
/*     */     StructSpliterator(long address, @Nullable ByteBuffer container, T factory, int position, int limit) {
/* 236 */       this.address = address;
/* 237 */       this.container = container;
/* 238 */       this.factory = factory;
/* 239 */       this.index = position;
/* 240 */       this.fence = limit;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean tryAdvance(Consumer<? super T> action) {
/* 245 */       Objects.requireNonNull(action);
/*     */       
/* 247 */       if (this.index < this.fence) {
/* 248 */         action.accept(this.factory.wrap(this.address, this.index++, this.container));
/* 249 */         return true;
/*     */       } 
/*     */       
/* 252 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public Spliterator<T> trySplit() {
/* 258 */       int lo = this.index;
/* 259 */       int mid = lo + this.fence >>> 1;
/*     */       
/* 261 */       return (lo < mid) ? new StructSpliterator(this.address, this.container, this.factory, lo, this.index = mid) : null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public long estimateSize() {
/* 268 */       return (this.fence - this.index);
/*     */     }
/*     */ 
/*     */     
/*     */     public int characteristics() {
/* 273 */       return 17744;
/*     */     }
/*     */ 
/*     */     
/*     */     public void forEachRemaining(Consumer<? super T> action) {
/* 278 */       Objects.requireNonNull(action);
/* 279 */       int i = this.index;
/*     */       try {
/* 281 */         for (; i < this.fence; i++) {
/* 282 */           action.accept(this.factory.wrap(this.address, i, this.container));
/*     */         }
/*     */       } finally {
/* 285 */         this.index = i;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public Comparator<? super T> getComparator() {
/* 291 */       throw new IllegalStateException();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<T> stream() {
/* 297 */     return StreamSupport.stream(spliterator(), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<T> parallelStream() {
/* 302 */     return StreamSupport.stream(spliterator(), true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract T getElementFactory();
/*     */ 
/*     */   
/*     */   private static int check(int index, int length) {
/* 310 */     if (Checks.CHECKS && (index < 0 || length <= index)) {
/* 311 */       throw new IndexOutOfBoundsException();
/*     */     }
/* 313 */     return index;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\StructBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */