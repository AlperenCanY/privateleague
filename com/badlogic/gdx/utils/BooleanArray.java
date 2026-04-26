/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BooleanArray
/*     */ {
/*     */   public boolean[] items;
/*     */   public int size;
/*     */   public boolean ordered;
/*     */   
/*     */   public BooleanArray() {
/*  35 */     this(true, 16);
/*     */   }
/*     */ 
/*     */   
/*     */   public BooleanArray(int capacity) {
/*  40 */     this(true, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BooleanArray(boolean ordered, int capacity) {
/*  47 */     this.ordered = ordered;
/*  48 */     this.items = new boolean[capacity];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BooleanArray(BooleanArray array) {
/*  55 */     this.ordered = array.ordered;
/*  56 */     this.size = array.size;
/*  57 */     this.items = new boolean[this.size];
/*  58 */     System.arraycopy(array.items, 0, this.items, 0, this.size);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BooleanArray(boolean[] array) {
/*  64 */     this(true, array, 0, array.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BooleanArray(boolean ordered, boolean[] array, int startIndex, int count) {
/*  72 */     this(ordered, count);
/*  73 */     this.size = count;
/*  74 */     System.arraycopy(array, startIndex, this.items, 0, count);
/*     */   }
/*     */   
/*     */   public void add(boolean value) {
/*  78 */     boolean[] items = this.items;
/*  79 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  80 */     items[this.size++] = value;
/*     */   }
/*     */   
/*     */   public void add(boolean value1, boolean value2) {
/*  84 */     boolean[] items = this.items;
/*  85 */     if (this.size + 1 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  86 */     items[this.size] = value1;
/*  87 */     items[this.size + 1] = value2;
/*  88 */     this.size += 2;
/*     */   }
/*     */   
/*     */   public void add(boolean value1, boolean value2, boolean value3) {
/*  92 */     boolean[] items = this.items;
/*  93 */     if (this.size + 2 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  94 */     items[this.size] = value1;
/*  95 */     items[this.size + 1] = value2;
/*  96 */     items[this.size + 2] = value3;
/*  97 */     this.size += 3;
/*     */   }
/*     */   
/*     */   public void add(boolean value1, boolean value2, boolean value3, boolean value4) {
/* 101 */     boolean[] items = this.items;
/* 102 */     if (this.size + 3 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.8F))); 
/* 103 */     items[this.size] = value1;
/* 104 */     items[this.size + 1] = value2;
/* 105 */     items[this.size + 2] = value3;
/* 106 */     items[this.size + 3] = value4;
/* 107 */     this.size += 4;
/*     */   }
/*     */   
/*     */   public void addAll(BooleanArray array) {
/* 111 */     addAll(array.items, 0, array.size);
/*     */   }
/*     */   
/*     */   public void addAll(BooleanArray array, int offset, int length) {
/* 115 */     if (offset + length > array.size)
/* 116 */       throw new IllegalArgumentException("offset + length must be <= size: " + offset + " + " + length + " <= " + array.size); 
/* 117 */     addAll(array.items, offset, length);
/*     */   }
/*     */   
/*     */   public void addAll(boolean... array) {
/* 121 */     addAll(array, 0, array.length);
/*     */   }
/*     */   
/*     */   public void addAll(boolean[] array, int offset, int length) {
/* 125 */     boolean[] items = this.items;
/* 126 */     int sizeNeeded = this.size + length;
/* 127 */     if (sizeNeeded > items.length) items = resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 128 */     System.arraycopy(array, offset, items, this.size, length);
/* 129 */     this.size += length;
/*     */   }
/*     */   
/*     */   public boolean get(int index) {
/* 133 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 134 */     return this.items[index];
/*     */   }
/*     */   
/*     */   public void set(int index, boolean value) {
/* 138 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 139 */     this.items[index] = value;
/*     */   }
/*     */   
/*     */   public void insert(int index, boolean value) {
/* 143 */     if (index > this.size) throw new IndexOutOfBoundsException("index can't be > size: " + index + " > " + this.size); 
/* 144 */     boolean[] items = this.items;
/* 145 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/* 146 */     if (this.ordered) {
/* 147 */       System.arraycopy(items, index, items, index + 1, this.size - index);
/*     */     } else {
/* 149 */       items[this.size] = items[index];
/* 150 */     }  this.size++;
/* 151 */     items[index] = value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertRange(int index, int count) {
/* 157 */     if (index > this.size) throw new IndexOutOfBoundsException("index can't be > size: " + index + " > " + this.size); 
/* 158 */     int sizeNeeded = this.size + count;
/* 159 */     if (sizeNeeded > this.items.length) this.items = resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 160 */     System.arraycopy(this.items, index, this.items, index + count, this.size - index);
/* 161 */     this.size = sizeNeeded;
/*     */   }
/*     */   
/*     */   public void swap(int first, int second) {
/* 165 */     if (first >= this.size) throw new IndexOutOfBoundsException("first can't be >= size: " + first + " >= " + this.size); 
/* 166 */     if (second >= this.size) throw new IndexOutOfBoundsException("second can't be >= size: " + second + " >= " + this.size); 
/* 167 */     boolean[] items = this.items;
/* 168 */     boolean firstValue = items[first];
/* 169 */     items[first] = items[second];
/* 170 */     items[second] = firstValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeIndex(int index) {
/* 175 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 176 */     boolean[] items = this.items;
/* 177 */     boolean value = items[index];
/* 178 */     this.size--;
/* 179 */     if (this.ordered) {
/* 180 */       System.arraycopy(items, index + 1, items, index, this.size - index);
/*     */     } else {
/* 182 */       items[index] = items[this.size];
/* 183 */     }  return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeRange(int start, int end) {
/* 188 */     int n = this.size;
/* 189 */     if (end >= n) throw new IndexOutOfBoundsException("end can't be >= size: " + end + " >= " + this.size); 
/* 190 */     if (start > end) throw new IndexOutOfBoundsException("start can't be > end: " + start + " > " + end); 
/* 191 */     int count = end - start + 1, lastIndex = n - count;
/* 192 */     if (this.ordered) {
/* 193 */       System.arraycopy(this.items, start + count, this.items, start, n - start + count);
/*     */     } else {
/* 195 */       int i = Math.max(lastIndex, end + 1);
/* 196 */       System.arraycopy(this.items, i, this.items, start, n - i);
/*     */     } 
/* 198 */     this.size = n - count;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeAll(BooleanArray array) {
/* 204 */     int size = this.size;
/* 205 */     int startSize = size;
/* 206 */     boolean[] items = this.items;
/* 207 */     for (int i = 0, n = array.size; i < n; i++) {
/* 208 */       boolean item = array.get(i);
/* 209 */       for (int ii = 0; ii < size; ii++) {
/* 210 */         if (item == items[ii]) {
/* 211 */           removeIndex(ii);
/* 212 */           size--;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 217 */     return (size != startSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean pop() {
/* 222 */     return this.items[--this.size];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean peek() {
/* 227 */     return this.items[this.size - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean first() {
/* 232 */     if (this.size == 0) throw new IllegalStateException("Array is empty."); 
/* 233 */     return this.items[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 238 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 243 */     return (this.size == 0);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 247 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean[] shrink() {
/* 254 */     if (this.items.length != this.size) resize(this.size); 
/* 255 */     return this.items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean[] ensureCapacity(int additionalCapacity) {
/* 262 */     if (additionalCapacity < 0) throw new IllegalArgumentException("additionalCapacity must be >= 0: " + additionalCapacity); 
/* 263 */     int sizeNeeded = this.size + additionalCapacity;
/* 264 */     if (sizeNeeded > this.items.length) resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 265 */     return this.items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean[] setSize(int newSize) {
/* 271 */     if (newSize < 0) throw new IllegalArgumentException("newSize must be >= 0: " + newSize); 
/* 272 */     if (newSize > this.items.length) resize(Math.max(8, newSize)); 
/* 273 */     this.size = newSize;
/* 274 */     return this.items;
/*     */   }
/*     */   
/*     */   protected boolean[] resize(int newSize) {
/* 278 */     boolean[] newItems = new boolean[newSize];
/* 279 */     boolean[] items = this.items;
/* 280 */     System.arraycopy(items, 0, newItems, 0, Math.min(this.size, newItems.length));
/* 281 */     this.items = newItems;
/* 282 */     return newItems;
/*     */   }
/*     */   
/*     */   public void reverse() {
/* 286 */     boolean[] items = this.items;
/* 287 */     for (int i = 0, lastIndex = this.size - 1, n = this.size / 2; i < n; i++) {
/* 288 */       int ii = lastIndex - i;
/* 289 */       boolean temp = items[i];
/* 290 */       items[i] = items[ii];
/* 291 */       items[ii] = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void shuffle() {
/* 296 */     boolean[] items = this.items;
/* 297 */     for (int i = this.size - 1; i >= 0; i--) {
/* 298 */       int ii = MathUtils.random(i);
/* 299 */       boolean temp = items[i];
/* 300 */       items[i] = items[ii];
/* 301 */       items[ii] = temp;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void truncate(int newSize) {
/* 308 */     if (this.size > newSize) this.size = newSize;
/*     */   
/*     */   }
/*     */   
/*     */   public boolean random() {
/* 313 */     if (this.size == 0) return false; 
/* 314 */     return this.items[MathUtils.random(0, this.size - 1)];
/*     */   }
/*     */   
/*     */   public boolean[] toArray() {
/* 318 */     boolean[] array = new boolean[this.size];
/* 319 */     System.arraycopy(this.items, 0, array, 0, this.size);
/* 320 */     return array;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 324 */     if (!this.ordered) return super.hashCode(); 
/* 325 */     boolean[] items = this.items;
/* 326 */     int h = 1;
/* 327 */     for (int i = 0, n = this.size; i < n; i++)
/* 328 */       h = h * 31 + (items[i] ? 1231 : 1237); 
/* 329 */     return h;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 334 */     if (object == this) return true; 
/* 335 */     if (!this.ordered) return false; 
/* 336 */     if (!(object instanceof BooleanArray)) return false; 
/* 337 */     BooleanArray array = (BooleanArray)object;
/* 338 */     if (!array.ordered) return false; 
/* 339 */     int n = this.size;
/* 340 */     if (n != array.size) return false; 
/* 341 */     boolean[] items1 = this.items, items2 = array.items;
/* 342 */     for (int i = 0; i < n; i++) {
/* 343 */       if (items1[i] != items2[i]) return false; 
/* 344 */     }  return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 348 */     if (this.size == 0) return "[]"; 
/* 349 */     boolean[] items = this.items;
/* 350 */     StringBuilder buffer = new StringBuilder(32);
/* 351 */     buffer.append('[');
/* 352 */     buffer.append(items[0]);
/* 353 */     for (int i = 1; i < this.size; i++) {
/* 354 */       buffer.append(", ");
/* 355 */       buffer.append(items[i]);
/*     */     } 
/* 357 */     buffer.append(']');
/* 358 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 362 */     if (this.size == 0) return ""; 
/* 363 */     boolean[] items = this.items;
/* 364 */     StringBuilder buffer = new StringBuilder(32);
/* 365 */     buffer.append(items[0]);
/* 366 */     for (int i = 1; i < this.size; i++) {
/* 367 */       buffer.append(separator);
/* 368 */       buffer.append(items[i]);
/*     */     } 
/* 370 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static BooleanArray with(boolean... array) {
/* 375 */     return new BooleanArray(array);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\BooleanArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */