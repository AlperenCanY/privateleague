/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShortArray
/*     */ {
/*     */   public short[] items;
/*     */   public int size;
/*     */   public boolean ordered;
/*     */   
/*     */   public ShortArray() {
/*  33 */     this(true, 16);
/*     */   }
/*     */ 
/*     */   
/*     */   public ShortArray(int capacity) {
/*  38 */     this(true, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortArray(boolean ordered, int capacity) {
/*  45 */     this.ordered = ordered;
/*  46 */     this.items = new short[capacity];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortArray(ShortArray array) {
/*  53 */     this.ordered = array.ordered;
/*  54 */     this.size = array.size;
/*  55 */     this.items = new short[this.size];
/*  56 */     System.arraycopy(array.items, 0, this.items, 0, this.size);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortArray(short[] array) {
/*  62 */     this(true, array, 0, array.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortArray(boolean ordered, short[] array, int startIndex, int count) {
/*  70 */     this(ordered, count);
/*  71 */     this.size = count;
/*  72 */     System.arraycopy(array, startIndex, this.items, 0, count);
/*     */   }
/*     */ 
/*     */   
/*     */   public void add(int value) {
/*  77 */     short[] items = this.items;
/*  78 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  79 */     items[this.size++] = (short)value;
/*     */   }
/*     */   
/*     */   public void add(short value) {
/*  83 */     short[] items = this.items;
/*  84 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  85 */     items[this.size++] = value;
/*     */   }
/*     */   
/*     */   public void add(short value1, short value2) {
/*  89 */     short[] items = this.items;
/*  90 */     if (this.size + 1 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  91 */     items[this.size] = value1;
/*  92 */     items[this.size + 1] = value2;
/*  93 */     this.size += 2;
/*     */   }
/*     */   
/*     */   public void add(short value1, short value2, short value3) {
/*  97 */     short[] items = this.items;
/*  98 */     if (this.size + 2 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  99 */     items[this.size] = value1;
/* 100 */     items[this.size + 1] = value2;
/* 101 */     items[this.size + 2] = value3;
/* 102 */     this.size += 3;
/*     */   }
/*     */   
/*     */   public void add(short value1, short value2, short value3, short value4) {
/* 106 */     short[] items = this.items;
/* 107 */     if (this.size + 3 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.8F))); 
/* 108 */     items[this.size] = value1;
/* 109 */     items[this.size + 1] = value2;
/* 110 */     items[this.size + 2] = value3;
/* 111 */     items[this.size + 3] = value4;
/* 112 */     this.size += 4;
/*     */   }
/*     */   
/*     */   public void addAll(ShortArray array) {
/* 116 */     addAll(array.items, 0, array.size);
/*     */   }
/*     */   
/*     */   public void addAll(ShortArray array, int offset, int length) {
/* 120 */     if (offset + length > array.size)
/* 121 */       throw new IllegalArgumentException("offset + length must be <= size: " + offset + " + " + length + " <= " + array.size); 
/* 122 */     addAll(array.items, offset, length);
/*     */   }
/*     */   
/*     */   public void addAll(short... array) {
/* 126 */     addAll(array, 0, array.length);
/*     */   }
/*     */   
/*     */   public void addAll(short[] array, int offset, int length) {
/* 130 */     short[] items = this.items;
/* 131 */     int sizeNeeded = this.size + length;
/* 132 */     if (sizeNeeded > items.length) items = resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 133 */     System.arraycopy(array, offset, items, this.size, length);
/* 134 */     this.size += length;
/*     */   }
/*     */   
/*     */   public short get(int index) {
/* 138 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 139 */     return this.items[index];
/*     */   }
/*     */   
/*     */   public void set(int index, short value) {
/* 143 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 144 */     this.items[index] = value;
/*     */   }
/*     */   
/*     */   public void incr(int index, short value) {
/* 148 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 149 */     this.items[index] = (short)(this.items[index] + value);
/*     */   }
/*     */   
/*     */   public void incr(short value) {
/* 153 */     short[] items = this.items;
/* 154 */     for (int i = 0, n = this.size; i < n; i++)
/* 155 */       items[i] = (short)(items[i] + value); 
/*     */   }
/*     */   
/*     */   public void mul(int index, short value) {
/* 159 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 160 */     this.items[index] = (short)(this.items[index] * value);
/*     */   }
/*     */   
/*     */   public void mul(short value) {
/* 164 */     short[] items = this.items;
/* 165 */     for (int i = 0, n = this.size; i < n; i++)
/* 166 */       items[i] = (short)(items[i] * value); 
/*     */   }
/*     */   
/*     */   public void insert(int index, short value) {
/* 170 */     if (index > this.size) throw new IndexOutOfBoundsException("index can't be > size: " + index + " > " + this.size); 
/* 171 */     short[] items = this.items;
/* 172 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/* 173 */     if (this.ordered) {
/* 174 */       System.arraycopy(items, index, items, index + 1, this.size - index);
/*     */     } else {
/* 176 */       items[this.size] = items[index];
/* 177 */     }  this.size++;
/* 178 */     items[index] = value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertRange(int index, int count) {
/* 184 */     if (index > this.size) throw new IndexOutOfBoundsException("index can't be > size: " + index + " > " + this.size); 
/* 185 */     int sizeNeeded = this.size + count;
/* 186 */     if (sizeNeeded > this.items.length) this.items = resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 187 */     System.arraycopy(this.items, index, this.items, index + count, this.size - index);
/* 188 */     this.size = sizeNeeded;
/*     */   }
/*     */   
/*     */   public void swap(int first, int second) {
/* 192 */     if (first >= this.size) throw new IndexOutOfBoundsException("first can't be >= size: " + first + " >= " + this.size); 
/* 193 */     if (second >= this.size) throw new IndexOutOfBoundsException("second can't be >= size: " + second + " >= " + this.size); 
/* 194 */     short[] items = this.items;
/* 195 */     short firstValue = items[first];
/* 196 */     items[first] = items[second];
/* 197 */     items[second] = firstValue;
/*     */   }
/*     */   
/*     */   public boolean contains(short value) {
/* 201 */     int i = this.size - 1;
/* 202 */     short[] items = this.items;
/* 203 */     while (i >= 0) {
/* 204 */       if (items[i--] == value) return true; 
/* 205 */     }  return false;
/*     */   }
/*     */   
/*     */   public int indexOf(short value) {
/* 209 */     short[] items = this.items;
/* 210 */     for (int i = 0, n = this.size; i < n; i++) {
/* 211 */       if (items[i] == value) return i; 
/* 212 */     }  return -1;
/*     */   }
/*     */   
/*     */   public int lastIndexOf(char value) {
/* 216 */     short[] items = this.items;
/* 217 */     for (int i = this.size - 1; i >= 0; i--) {
/* 218 */       if (items[i] == value) return i; 
/* 219 */     }  return -1;
/*     */   }
/*     */   
/*     */   public boolean removeValue(short value) {
/* 223 */     short[] items = this.items;
/* 224 */     for (int i = 0, n = this.size; i < n; i++) {
/* 225 */       if (items[i] == value) {
/* 226 */         removeIndex(i);
/* 227 */         return true;
/*     */       } 
/*     */     } 
/* 230 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public short removeIndex(int index) {
/* 235 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 236 */     short[] items = this.items;
/* 237 */     short value = items[index];
/* 238 */     this.size--;
/* 239 */     if (this.ordered) {
/* 240 */       System.arraycopy(items, index + 1, items, index, this.size - index);
/*     */     } else {
/* 242 */       items[index] = items[this.size];
/* 243 */     }  return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeRange(int start, int end) {
/* 248 */     int n = this.size;
/* 249 */     if (end >= n) throw new IndexOutOfBoundsException("end can't be >= size: " + end + " >= " + this.size); 
/* 250 */     if (start > end) throw new IndexOutOfBoundsException("start can't be > end: " + start + " > " + end); 
/* 251 */     int count = end - start + 1, lastIndex = n - count;
/* 252 */     if (this.ordered) {
/* 253 */       System.arraycopy(this.items, start + count, this.items, start, n - start + count);
/*     */     } else {
/* 255 */       int i = Math.max(lastIndex, end + 1);
/* 256 */       System.arraycopy(this.items, i, this.items, start, n - i);
/*     */     } 
/* 258 */     this.size = n - count;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeAll(ShortArray array) {
/* 264 */     int size = this.size;
/* 265 */     int startSize = size;
/* 266 */     short[] items = this.items;
/* 267 */     for (int i = 0, n = array.size; i < n; i++) {
/* 268 */       short item = array.get(i);
/* 269 */       for (int ii = 0; ii < size; ii++) {
/* 270 */         if (item == items[ii]) {
/* 271 */           removeIndex(ii);
/* 272 */           size--;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 277 */     return (size != startSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public short pop() {
/* 282 */     return this.items[--this.size];
/*     */   }
/*     */ 
/*     */   
/*     */   public short peek() {
/* 287 */     return this.items[this.size - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   public short first() {
/* 292 */     if (this.size == 0) throw new IllegalStateException("Array is empty."); 
/* 293 */     return this.items[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 298 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 303 */     return (this.size == 0);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 307 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short[] shrink() {
/* 314 */     if (this.items.length != this.size) resize(this.size); 
/* 315 */     return this.items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short[] ensureCapacity(int additionalCapacity) {
/* 322 */     if (additionalCapacity < 0) throw new IllegalArgumentException("additionalCapacity must be >= 0: " + additionalCapacity); 
/* 323 */     int sizeNeeded = this.size + additionalCapacity;
/* 324 */     if (sizeNeeded > this.items.length) resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 325 */     return this.items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short[] setSize(int newSize) {
/* 331 */     if (newSize < 0) throw new IllegalArgumentException("newSize must be >= 0: " + newSize); 
/* 332 */     if (newSize > this.items.length) resize(Math.max(8, newSize)); 
/* 333 */     this.size = newSize;
/* 334 */     return this.items;
/*     */   }
/*     */   
/*     */   protected short[] resize(int newSize) {
/* 338 */     short[] newItems = new short[newSize];
/* 339 */     short[] items = this.items;
/* 340 */     System.arraycopy(items, 0, newItems, 0, Math.min(this.size, newItems.length));
/* 341 */     this.items = newItems;
/* 342 */     return newItems;
/*     */   }
/*     */   
/*     */   public void sort() {
/* 346 */     Arrays.sort(this.items, 0, this.size);
/*     */   }
/*     */   
/*     */   public void reverse() {
/* 350 */     short[] items = this.items;
/* 351 */     for (int i = 0, lastIndex = this.size - 1, n = this.size / 2; i < n; i++) {
/* 352 */       int ii = lastIndex - i;
/* 353 */       short temp = items[i];
/* 354 */       items[i] = items[ii];
/* 355 */       items[ii] = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void shuffle() {
/* 360 */     short[] items = this.items;
/* 361 */     for (int i = this.size - 1; i >= 0; i--) {
/* 362 */       int ii = MathUtils.random(i);
/* 363 */       short temp = items[i];
/* 364 */       items[i] = items[ii];
/* 365 */       items[ii] = temp;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void truncate(int newSize) {
/* 372 */     if (this.size > newSize) this.size = newSize;
/*     */   
/*     */   }
/*     */   
/*     */   public short random() {
/* 377 */     if (this.size == 0) return 0; 
/* 378 */     return this.items[MathUtils.random(0, this.size - 1)];
/*     */   }
/*     */   
/*     */   public short[] toArray() {
/* 382 */     short[] array = new short[this.size];
/* 383 */     System.arraycopy(this.items, 0, array, 0, this.size);
/* 384 */     return array;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 388 */     if (!this.ordered) return super.hashCode(); 
/* 389 */     short[] items = this.items;
/* 390 */     int h = 1;
/* 391 */     for (int i = 0, n = this.size; i < n; i++)
/* 392 */       h = h * 31 + items[i]; 
/* 393 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object object) {
/* 397 */     if (object == this) return true; 
/* 398 */     if (!this.ordered) return false; 
/* 399 */     if (!(object instanceof ShortArray)) return false; 
/* 400 */     ShortArray array = (ShortArray)object;
/* 401 */     if (!array.ordered) return false; 
/* 402 */     int n = this.size;
/* 403 */     if (n != array.size) return false; 
/* 404 */     short[] items1 = this.items, items2 = array.items;
/* 405 */     for (int i = 0; i < n; i++) {
/* 406 */       if (items1[i] != items2[i]) return false; 
/* 407 */     }  return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 411 */     if (this.size == 0) return "[]"; 
/* 412 */     short[] items = this.items;
/* 413 */     StringBuilder buffer = new StringBuilder(32);
/* 414 */     buffer.append('[');
/* 415 */     buffer.append(items[0]);
/* 416 */     for (int i = 1; i < this.size; i++) {
/* 417 */       buffer.append(", ");
/* 418 */       buffer.append(items[i]);
/*     */     } 
/* 420 */     buffer.append(']');
/* 421 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 425 */     if (this.size == 0) return ""; 
/* 426 */     short[] items = this.items;
/* 427 */     StringBuilder buffer = new StringBuilder(32);
/* 428 */     buffer.append(items[0]);
/* 429 */     for (int i = 1; i < this.size; i++) {
/* 430 */       buffer.append(separator);
/* 431 */       buffer.append(items[i]);
/*     */     } 
/* 433 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static ShortArray with(short... array) {
/* 438 */     return new ShortArray(array);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\ShortArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */