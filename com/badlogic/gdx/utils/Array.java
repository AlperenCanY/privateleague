/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.reflect.ArrayReflection;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.NoSuchElementException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Array<T>
/*     */   implements Iterable<T>
/*     */ {
/*     */   public T[] items;
/*     */   public int size;
/*     */   public boolean ordered;
/*     */   private ArrayIterable iterable;
/*     */   private Predicate.PredicateIterable<T> predicateIterable;
/*     */   
/*     */   public Array() {
/*  43 */     this(true, 16);
/*     */   }
/*     */ 
/*     */   
/*     */   public Array(int capacity) {
/*  48 */     this(true, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array(boolean ordered, int capacity) {
/*  55 */     this.ordered = ordered;
/*  56 */     this.items = (T[])new Object[capacity];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array(boolean ordered, int capacity, Class arrayType) {
/*  64 */     this.ordered = ordered;
/*  65 */     this.items = (T[])ArrayReflection.newInstance(arrayType, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   public Array(Class arrayType) {
/*  70 */     this(true, 16, arrayType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array(Array<? extends T> array) {
/*  77 */     this(array.ordered, array.size, array.items.getClass().getComponentType());
/*  78 */     this.size = array.size;
/*  79 */     System.arraycopy(array.items, 0, this.items, 0, this.size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array(T[] array) {
/*  86 */     this(true, array, 0, array.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array(boolean ordered, T[] array, int start, int count) {
/*  94 */     this(ordered, count, array.getClass().getComponentType());
/*  95 */     this.size = count;
/*  96 */     System.arraycopy(array, start, this.items, 0, this.size);
/*     */   }
/*     */   
/*     */   public void add(T value) {
/* 100 */     T[] items = this.items;
/* 101 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/* 102 */     items[this.size++] = value;
/*     */   }
/*     */   
/*     */   public void add(T value1, T value2) {
/* 106 */     T[] items = this.items;
/* 107 */     if (this.size + 1 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/* 108 */     items[this.size] = value1;
/* 109 */     items[this.size + 1] = value2;
/* 110 */     this.size += 2;
/*     */   }
/*     */   
/*     */   public void add(T value1, T value2, T value3) {
/* 114 */     T[] items = this.items;
/* 115 */     if (this.size + 2 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/* 116 */     items[this.size] = value1;
/* 117 */     items[this.size + 1] = value2;
/* 118 */     items[this.size + 2] = value3;
/* 119 */     this.size += 3;
/*     */   }
/*     */   
/*     */   public void add(T value1, T value2, T value3, T value4) {
/* 123 */     T[] items = this.items;
/* 124 */     if (this.size + 3 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.8F))); 
/* 125 */     items[this.size] = value1;
/* 126 */     items[this.size + 1] = value2;
/* 127 */     items[this.size + 2] = value3;
/* 128 */     items[this.size + 3] = value4;
/* 129 */     this.size += 4;
/*     */   }
/*     */   
/*     */   public void addAll(Array<? extends T> array) {
/* 133 */     addAll(array.items, 0, array.size);
/*     */   }
/*     */   
/*     */   public void addAll(Array<? extends T> array, int start, int count) {
/* 137 */     if (start + count > array.size)
/* 138 */       throw new IllegalArgumentException("start + count must be <= size: " + start + " + " + count + " <= " + array.size); 
/* 139 */     addAll(array.items, start, count);
/*     */   }
/*     */   
/*     */   public void addAll(T... array) {
/* 143 */     addAll(array, 0, array.length);
/*     */   }
/*     */   
/*     */   public void addAll(T[] array, int start, int count) {
/* 147 */     T[] items = this.items;
/* 148 */     int sizeNeeded = this.size + count;
/* 149 */     if (sizeNeeded > items.length) items = resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 150 */     System.arraycopy(array, start, items, this.size, count);
/* 151 */     this.size = sizeNeeded;
/*     */   }
/*     */   
/*     */   public T get(int index) {
/* 155 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 156 */     return this.items[index];
/*     */   }
/*     */   
/*     */   public void set(int index, T value) {
/* 160 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 161 */     this.items[index] = value;
/*     */   }
/*     */   
/*     */   public void insert(int index, T value) {
/* 165 */     if (index > this.size) throw new IndexOutOfBoundsException("index can't be > size: " + index + " > " + this.size); 
/* 166 */     T[] items = this.items;
/* 167 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/* 168 */     if (this.ordered) {
/* 169 */       System.arraycopy(items, index, items, index + 1, this.size - index);
/*     */     } else {
/* 171 */       items[this.size] = items[index];
/* 172 */     }  this.size++;
/* 173 */     items[index] = value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertRange(int index, int count) {
/* 179 */     if (index > this.size) throw new IndexOutOfBoundsException("index can't be > size: " + index + " > " + this.size); 
/* 180 */     int sizeNeeded = this.size + count;
/* 181 */     if (sizeNeeded > this.items.length) this.items = resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 182 */     System.arraycopy(this.items, index, this.items, index + count, this.size - index);
/* 183 */     this.size = sizeNeeded;
/*     */   }
/*     */   
/*     */   public void swap(int first, int second) {
/* 187 */     if (first >= this.size) throw new IndexOutOfBoundsException("first can't be >= size: " + first + " >= " + this.size); 
/* 188 */     if (second >= this.size) throw new IndexOutOfBoundsException("second can't be >= size: " + second + " >= " + this.size); 
/* 189 */     T[] items = this.items;
/* 190 */     T firstValue = items[first];
/* 191 */     items[first] = items[second];
/* 192 */     items[second] = firstValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(@Null T value, boolean identity) {
/* 199 */     T[] items = this.items;
/* 200 */     int i = this.size - 1;
/* 201 */     if (identity || value == null)
/* 202 */     { while (i >= 0) {
/* 203 */         if (items[i--] == value) return true; 
/*     */       }  }
/* 205 */     else { while (i >= 0) {
/* 206 */         if (value.equals(items[i--])) return true; 
/*     */       }  }
/* 208 */      return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsAll(Array<? extends T> values, boolean identity) {
/* 215 */     T[] items = values.items;
/* 216 */     for (int i = 0, n = values.size; i < n; i++) {
/* 217 */       if (!contains(items[i], identity)) return false; 
/* 218 */     }  return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsAny(Array<? extends T> values, boolean identity) {
/* 225 */     T[] items = values.items;
/* 226 */     for (int i = 0, n = values.size; i < n; i++) {
/* 227 */       if (contains(items[i], identity)) return true; 
/* 228 */     }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int indexOf(@Null T value, boolean identity) {
/* 236 */     T[] items = this.items;
/* 237 */     if (identity || value == null)
/* 238 */     { for (int i = 0, n = this.size; i < n; i++) {
/* 239 */         if (items[i] == value) return i; 
/*     */       }  }
/* 241 */     else { for (int i = 0, n = this.size; i < n; i++) {
/* 242 */         if (value.equals(items[i])) return i; 
/*     */       }  }
/* 244 */      return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lastIndexOf(@Null T value, boolean identity) {
/* 253 */     T[] items = this.items;
/* 254 */     if (identity || value == null)
/* 255 */     { for (int i = this.size - 1; i >= 0; i--) {
/* 256 */         if (items[i] == value) return i; 
/*     */       }  }
/* 258 */     else { for (int i = this.size - 1; i >= 0; i--) {
/* 259 */         if (value.equals(items[i])) return i; 
/*     */       }  }
/* 261 */      return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeValue(@Null T value, boolean identity) {
/* 269 */     T[] items = this.items;
/* 270 */     if (identity || value == null) {
/* 271 */       for (int i = 0, n = this.size; i < n; i++) {
/* 272 */         if (items[i] == value) {
/* 273 */           removeIndex(i);
/* 274 */           return true;
/*     */         } 
/*     */       } 
/*     */     } else {
/* 278 */       for (int i = 0, n = this.size; i < n; i++) {
/* 279 */         if (value.equals(items[i])) {
/* 280 */           removeIndex(i);
/* 281 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/* 285 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public T removeIndex(int index) {
/* 290 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 291 */     T[] items = this.items;
/* 292 */     T value = items[index];
/* 293 */     this.size--;
/* 294 */     if (this.ordered) {
/* 295 */       System.arraycopy(items, index + 1, items, index, this.size - index);
/*     */     } else {
/* 297 */       items[index] = items[this.size];
/* 298 */     }  items[this.size] = null;
/* 299 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeRange(int start, int end) {
/* 304 */     int n = this.size;
/* 305 */     if (end >= n) throw new IndexOutOfBoundsException("end can't be >= size: " + end + " >= " + this.size); 
/* 306 */     if (start > end) throw new IndexOutOfBoundsException("start can't be > end: " + start + " > " + end); 
/* 307 */     T[] items = this.items;
/* 308 */     int count = end - start + 1, lastIndex = n - count;
/* 309 */     if (this.ordered) {
/* 310 */       System.arraycopy(items, start + count, items, start, n - start + count);
/*     */     } else {
/* 312 */       int j = Math.max(lastIndex, end + 1);
/* 313 */       System.arraycopy(items, j, items, start, n - j);
/*     */     } 
/* 315 */     for (int i = lastIndex; i < n; i++)
/* 316 */       items[i] = null; 
/* 317 */     this.size = n - count;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeAll(Array<? extends T> array, boolean identity) {
/* 324 */     int size = this.size;
/* 325 */     int startSize = size;
/* 326 */     T[] items = this.items;
/* 327 */     if (identity) {
/* 328 */       for (int i = 0, n = array.size; i < n; i++) {
/* 329 */         T item = array.get(i);
/* 330 */         for (int ii = 0; ii < size; ii++) {
/* 331 */           if (item == items[ii]) {
/* 332 */             removeIndex(ii);
/* 333 */             size--;
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/* 339 */       for (int i = 0, n = array.size; i < n; i++) {
/* 340 */         T item = array.get(i);
/* 341 */         for (int ii = 0; ii < size; ii++) {
/* 342 */           if (item.equals(items[ii])) {
/* 343 */             removeIndex(ii);
/* 344 */             size--;
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 350 */     return (size != startSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public T pop() {
/* 355 */     if (this.size == 0) throw new IllegalStateException("Array is empty."); 
/* 356 */     this.size--;
/* 357 */     T item = this.items[this.size];
/* 358 */     this.items[this.size] = null;
/* 359 */     return item;
/*     */   }
/*     */ 
/*     */   
/*     */   public T peek() {
/* 364 */     if (this.size == 0) throw new IllegalStateException("Array is empty."); 
/* 365 */     return this.items[this.size - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   public T first() {
/* 370 */     if (this.size == 0) throw new IllegalStateException("Array is empty."); 
/* 371 */     return this.items[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 376 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 381 */     return (this.size == 0);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 385 */     Arrays.fill((Object[])this.items, 0, this.size, (Object)null);
/* 386 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T[] shrink() {
/* 393 */     if (this.items.length != this.size) resize(this.size); 
/* 394 */     return this.items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T[] ensureCapacity(int additionalCapacity) {
/* 401 */     if (additionalCapacity < 0) throw new IllegalArgumentException("additionalCapacity must be >= 0: " + additionalCapacity); 
/* 402 */     int sizeNeeded = this.size + additionalCapacity;
/* 403 */     if (sizeNeeded > this.items.length) resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 404 */     return this.items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T[] setSize(int newSize) {
/* 410 */     truncate(newSize);
/* 411 */     if (newSize > this.items.length) resize(Math.max(8, newSize)); 
/* 412 */     this.size = newSize;
/* 413 */     return this.items;
/*     */   }
/*     */ 
/*     */   
/*     */   protected T[] resize(int newSize) {
/* 418 */     T[] items = this.items;
/* 419 */     T[] newItems = (T[])ArrayReflection.newInstance(items.getClass().getComponentType(), newSize);
/* 420 */     System.arraycopy(items, 0, newItems, 0, Math.min(this.size, newItems.length));
/* 421 */     this.items = newItems;
/* 422 */     return newItems;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void sort() {
/* 428 */     Sort.instance().sort((Object[])this.items, 0, this.size);
/*     */   }
/*     */ 
/*     */   
/*     */   public void sort(Comparator<? super T> comparator) {
/* 433 */     Sort.instance().sort(this.items, comparator, 0, this.size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T selectRanked(Comparator<T> comparator, int kthLowest) {
/* 444 */     if (kthLowest < 1) {
/* 445 */       throw new GdxRuntimeException("nth_lowest must be greater than 0, 1 = first, 2 = second...");
/*     */     }
/* 447 */     return Select.instance().select(this.items, comparator, kthLowest, this.size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int selectRankedIndex(Comparator<T> comparator, int kthLowest) {
/* 456 */     if (kthLowest < 1) {
/* 457 */       throw new GdxRuntimeException("nth_lowest must be greater than 0, 1 = first, 2 = second...");
/*     */     }
/* 459 */     return Select.instance().selectIndex(this.items, comparator, kthLowest, this.size);
/*     */   }
/*     */   
/*     */   public void reverse() {
/* 463 */     T[] items = this.items;
/* 464 */     for (int i = 0, lastIndex = this.size - 1, n = this.size / 2; i < n; i++) {
/* 465 */       int ii = lastIndex - i;
/* 466 */       T temp = items[i];
/* 467 */       items[i] = items[ii];
/* 468 */       items[ii] = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void shuffle() {
/* 473 */     T[] items = this.items;
/* 474 */     for (int i = this.size - 1; i >= 0; i--) {
/* 475 */       int ii = MathUtils.random(i);
/* 476 */       T temp = items[i];
/* 477 */       items[i] = items[ii];
/* 478 */       items[ii] = temp;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayIterator<T> iterator() {
/* 487 */     if (Collections.allocateIterators) return new ArrayIterator<>(this, true); 
/* 488 */     if (this.iterable == null) this.iterable = new ArrayIterable<>(this); 
/* 489 */     return this.iterable.iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterable<T> select(Predicate<T> predicate) {
/* 497 */     if (Collections.allocateIterators) return new Predicate.PredicateIterable<>(this, predicate); 
/* 498 */     if (this.predicateIterable == null) {
/* 499 */       this.predicateIterable = new Predicate.PredicateIterable<>(this, predicate);
/*     */     } else {
/* 501 */       this.predicateIterable.set(this, predicate);
/* 502 */     }  return this.predicateIterable;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void truncate(int newSize) {
/* 508 */     if (newSize < 0) throw new IllegalArgumentException("newSize must be >= 0: " + newSize); 
/* 509 */     if (this.size <= newSize)
/* 510 */       return;  for (int i = newSize; i < this.size; i++)
/* 511 */       this.items[i] = null; 
/* 512 */     this.size = newSize;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T random() {
/* 517 */     if (this.size == 0) return null; 
/* 518 */     return this.items[MathUtils.random(0, this.size - 1)];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T[] toArray() {
/* 524 */     return (T[])toArray(this.items.getClass().getComponentType());
/*     */   }
/*     */   
/*     */   public <V> V[] toArray(Class<V> type) {
/* 528 */     V[] result = (V[])ArrayReflection.newInstance(type, this.size);
/* 529 */     System.arraycopy(this.items, 0, result, 0, this.size);
/* 530 */     return result;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 534 */     if (!this.ordered) return super.hashCode(); 
/* 535 */     T[] arrayOfT = this.items;
/* 536 */     int h = 1;
/* 537 */     for (int i = 0, n = this.size; i < n; i++) {
/* 538 */       h *= 31;
/* 539 */       Object item = arrayOfT[i];
/* 540 */       if (item != null) h += item.hashCode(); 
/*     */     } 
/* 542 */     return h;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 547 */     if (object == this) return true; 
/* 548 */     if (!this.ordered) return false; 
/* 549 */     if (!(object instanceof Array)) return false; 
/* 550 */     Array array = (Array)object;
/* 551 */     if (!array.ordered) return false; 
/* 552 */     int n = this.size;
/* 553 */     if (n != array.size) return false; 
/* 554 */     T[] arrayOfT1 = this.items, arrayOfT2 = array.items;
/* 555 */     for (int i = 0; i < n; ) {
/* 556 */       Object o1 = arrayOfT1[i], o2 = arrayOfT2[i];
/* 557 */       if ((o1 == null) ? (o2 == null) : o1.equals(o2)) { i++; continue; }  return false;
/*     */     } 
/* 559 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equalsIdentity(Object object) {
/* 564 */     if (object == this) return true; 
/* 565 */     if (!this.ordered) return false; 
/* 566 */     if (!(object instanceof Array)) return false; 
/* 567 */     Array array = (Array)object;
/* 568 */     if (!array.ordered) return false; 
/* 569 */     int n = this.size;
/* 570 */     if (n != array.size) return false; 
/* 571 */     T[] arrayOfT1 = this.items, arrayOfT2 = array.items;
/* 572 */     for (int i = 0; i < n; i++) {
/* 573 */       if (arrayOfT1[i] != arrayOfT2[i]) return false; 
/* 574 */     }  return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 578 */     if (this.size == 0) return "[]"; 
/* 579 */     T[] items = this.items;
/* 580 */     StringBuilder buffer = new StringBuilder(32);
/* 581 */     buffer.append('[');
/* 582 */     buffer.append(items[0]);
/* 583 */     for (int i = 1; i < this.size; i++) {
/* 584 */       buffer.append(", ");
/* 585 */       buffer.append(items[i]);
/*     */     } 
/* 587 */     buffer.append(']');
/* 588 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 592 */     if (this.size == 0) return ""; 
/* 593 */     T[] items = this.items;
/* 594 */     StringBuilder buffer = new StringBuilder(32);
/* 595 */     buffer.append(items[0]);
/* 596 */     for (int i = 1; i < this.size; i++) {
/* 597 */       buffer.append(separator);
/* 598 */       buffer.append(items[i]);
/*     */     } 
/* 600 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> Array<T> of(Class<T> arrayType) {
/* 605 */     return new Array<>(arrayType);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> Array<T> of(boolean ordered, int capacity, Class<T> arrayType) {
/* 610 */     return new Array<>(ordered, capacity, arrayType);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> Array<T> with(T... array) {
/* 615 */     return new Array<>(array);
/*     */   }
/*     */   
/*     */   public static class ArrayIterator<T>
/*     */     implements Iterator<T>, Iterable<T>
/*     */   {
/*     */     private final Array<T> array;
/*     */     private final boolean allowRemove;
/*     */     int index;
/*     */     boolean valid = true;
/*     */     
/*     */     public ArrayIterator(Array<T> array) {
/* 627 */       this(array, true);
/*     */     }
/*     */     
/*     */     public ArrayIterator(Array<T> array, boolean allowRemove) {
/* 631 */       this.array = array;
/* 632 */       this.allowRemove = allowRemove;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 636 */       if (!this.valid)
/*     */       {
/* 638 */         throw new GdxRuntimeException("#iterator() cannot be used nested.");
/*     */       }
/* 640 */       return (this.index < this.array.size);
/*     */     }
/*     */     
/*     */     public T next() {
/* 644 */       if (this.index >= this.array.size) throw new NoSuchElementException(String.valueOf(this.index)); 
/* 645 */       if (!this.valid)
/*     */       {
/* 647 */         throw new GdxRuntimeException("#iterator() cannot be used nested.");
/*     */       }
/* 649 */       return this.array.items[this.index++];
/*     */     }
/*     */     
/*     */     public void remove() {
/* 653 */       if (!this.allowRemove) throw new GdxRuntimeException("Remove not allowed."); 
/* 654 */       this.index--;
/* 655 */       this.array.removeIndex(this.index);
/*     */     }
/*     */     
/*     */     public void reset() {
/* 659 */       this.index = 0;
/*     */     }
/*     */     
/*     */     public ArrayIterator<T> iterator() {
/* 663 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class ArrayIterable<T>
/*     */     implements Iterable<T> {
/*     */     private final Array<T> array;
/*     */     private final boolean allowRemove;
/*     */     private Array.ArrayIterator iterator1;
/*     */     private Array.ArrayIterator iterator2;
/*     */     
/*     */     public ArrayIterable(Array<T> array) {
/* 675 */       this(array, true);
/*     */     }
/*     */     
/*     */     public ArrayIterable(Array<T> array, boolean allowRemove) {
/* 679 */       this.array = array;
/* 680 */       this.allowRemove = allowRemove;
/*     */     }
/*     */ 
/*     */     
/*     */     public Array.ArrayIterator<T> iterator() {
/* 685 */       if (Collections.allocateIterators) return new Array.ArrayIterator<>(this.array, this.allowRemove);
/*     */ 
/*     */       
/* 688 */       if (this.iterator1 == null) {
/* 689 */         this.iterator1 = new Array.ArrayIterator<>(this.array, this.allowRemove);
/* 690 */         this.iterator2 = new Array.ArrayIterator<>(this.array, this.allowRemove);
/*     */       } 
/*     */ 
/*     */       
/* 694 */       if (!this.iterator1.valid) {
/* 695 */         this.iterator1.index = 0;
/* 696 */         this.iterator1.valid = true;
/* 697 */         this.iterator2.valid = false;
/* 698 */         return this.iterator1;
/*     */       } 
/* 700 */       this.iterator2.index = 0;
/* 701 */       this.iterator2.valid = true;
/* 702 */       this.iterator1.valid = false;
/* 703 */       return this.iterator2;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Array.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */