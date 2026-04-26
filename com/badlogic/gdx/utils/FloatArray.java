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
/*     */ public class FloatArray
/*     */ {
/*     */   public float[] items;
/*     */   public int size;
/*     */   public boolean ordered;
/*     */   
/*     */   public FloatArray() {
/*  33 */     this(true, 16);
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatArray(int capacity) {
/*  38 */     this(true, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FloatArray(boolean ordered, int capacity) {
/*  45 */     this.ordered = ordered;
/*  46 */     this.items = new float[capacity];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FloatArray(FloatArray array) {
/*  53 */     this.ordered = array.ordered;
/*  54 */     this.size = array.size;
/*  55 */     this.items = new float[this.size];
/*  56 */     System.arraycopy(array.items, 0, this.items, 0, this.size);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FloatArray(float[] array) {
/*  62 */     this(true, array, 0, array.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FloatArray(boolean ordered, float[] array, int startIndex, int count) {
/*  70 */     this(ordered, count);
/*  71 */     this.size = count;
/*  72 */     System.arraycopy(array, startIndex, this.items, 0, count);
/*     */   }
/*     */   
/*     */   public void add(float value) {
/*  76 */     float[] items = this.items;
/*  77 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  78 */     items[this.size++] = value;
/*     */   }
/*     */   
/*     */   public void add(float value1, float value2) {
/*  82 */     float[] items = this.items;
/*  83 */     if (this.size + 1 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  84 */     items[this.size] = value1;
/*  85 */     items[this.size + 1] = value2;
/*  86 */     this.size += 2;
/*     */   }
/*     */   
/*     */   public void add(float value1, float value2, float value3) {
/*  90 */     float[] items = this.items;
/*  91 */     if (this.size + 2 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  92 */     items[this.size] = value1;
/*  93 */     items[this.size + 1] = value2;
/*  94 */     items[this.size + 2] = value3;
/*  95 */     this.size += 3;
/*     */   }
/*     */   
/*     */   public void add(float value1, float value2, float value3, float value4) {
/*  99 */     float[] items = this.items;
/* 100 */     if (this.size + 3 >= items.length) items = resize(Math.max(8, (int)(this.size * 1.8F))); 
/* 101 */     items[this.size] = value1;
/* 102 */     items[this.size + 1] = value2;
/* 103 */     items[this.size + 2] = value3;
/* 104 */     items[this.size + 3] = value4;
/* 105 */     this.size += 4;
/*     */   }
/*     */   
/*     */   public void addAll(FloatArray array) {
/* 109 */     addAll(array.items, 0, array.size);
/*     */   }
/*     */   
/*     */   public void addAll(FloatArray array, int offset, int length) {
/* 113 */     if (offset + length > array.size)
/* 114 */       throw new IllegalArgumentException("offset + length must be <= size: " + offset + " + " + length + " <= " + array.size); 
/* 115 */     addAll(array.items, offset, length);
/*     */   }
/*     */   
/*     */   public void addAll(float... array) {
/* 119 */     addAll(array, 0, array.length);
/*     */   }
/*     */   
/*     */   public void addAll(float[] array, int offset, int length) {
/* 123 */     float[] items = this.items;
/* 124 */     int sizeNeeded = this.size + length;
/* 125 */     if (sizeNeeded > items.length) items = resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 126 */     System.arraycopy(array, offset, items, this.size, length);
/* 127 */     this.size += length;
/*     */   }
/*     */   
/*     */   public float get(int index) {
/* 131 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 132 */     return this.items[index];
/*     */   }
/*     */   
/*     */   public void set(int index, float value) {
/* 136 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 137 */     this.items[index] = value;
/*     */   }
/*     */   
/*     */   public void incr(int index, float value) {
/* 141 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 142 */     this.items[index] = this.items[index] + value;
/*     */   }
/*     */   
/*     */   public void incr(float value) {
/* 146 */     float[] items = this.items;
/* 147 */     for (int i = 0, n = this.size; i < n; i++)
/* 148 */       items[i] = items[i] + value; 
/*     */   }
/*     */   
/*     */   public void mul(int index, float value) {
/* 152 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 153 */     this.items[index] = this.items[index] * value;
/*     */   }
/*     */   
/*     */   public void mul(float value) {
/* 157 */     float[] items = this.items;
/* 158 */     for (int i = 0, n = this.size; i < n; i++)
/* 159 */       items[i] = items[i] * value; 
/*     */   }
/*     */   
/*     */   public void insert(int index, float value) {
/* 163 */     if (index > this.size) throw new IndexOutOfBoundsException("index can't be > size: " + index + " > " + this.size); 
/* 164 */     float[] items = this.items;
/* 165 */     if (this.size == items.length) items = resize(Math.max(8, (int)(this.size * 1.75F))); 
/* 166 */     if (this.ordered) {
/* 167 */       System.arraycopy(items, index, items, index + 1, this.size - index);
/*     */     } else {
/* 169 */       items[this.size] = items[index];
/* 170 */     }  this.size++;
/* 171 */     items[index] = value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertRange(int index, int count) {
/* 177 */     if (index > this.size) throw new IndexOutOfBoundsException("index can't be > size: " + index + " > " + this.size); 
/* 178 */     int sizeNeeded = this.size + count;
/* 179 */     if (sizeNeeded > this.items.length) this.items = resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 180 */     System.arraycopy(this.items, index, this.items, index + count, this.size - index);
/* 181 */     this.size = sizeNeeded;
/*     */   }
/*     */   
/*     */   public void swap(int first, int second) {
/* 185 */     if (first >= this.size) throw new IndexOutOfBoundsException("first can't be >= size: " + first + " >= " + this.size); 
/* 186 */     if (second >= this.size) throw new IndexOutOfBoundsException("second can't be >= size: " + second + " >= " + this.size); 
/* 187 */     float[] items = this.items;
/* 188 */     float firstValue = items[first];
/* 189 */     items[first] = items[second];
/* 190 */     items[second] = firstValue;
/*     */   }
/*     */   
/*     */   public boolean contains(float value) {
/* 194 */     int i = this.size - 1;
/* 195 */     float[] items = this.items;
/* 196 */     while (i >= 0) {
/* 197 */       if (items[i--] == value) return true; 
/* 198 */     }  return false;
/*     */   }
/*     */   
/*     */   public int indexOf(float value) {
/* 202 */     float[] items = this.items;
/* 203 */     for (int i = 0, n = this.size; i < n; i++) {
/* 204 */       if (items[i] == value) return i; 
/* 205 */     }  return -1;
/*     */   }
/*     */   
/*     */   public int lastIndexOf(float value) {
/* 209 */     float[] items = this.items;
/* 210 */     for (int i = this.size - 1; i >= 0; i--) {
/* 211 */       if (items[i] == value) return i; 
/* 212 */     }  return -1;
/*     */   }
/*     */   
/*     */   public boolean removeValue(float value) {
/* 216 */     float[] items = this.items;
/* 217 */     for (int i = 0, n = this.size; i < n; i++) {
/* 218 */       if (items[i] == value) {
/* 219 */         removeIndex(i);
/* 220 */         return true;
/*     */       } 
/*     */     } 
/* 223 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float removeIndex(int index) {
/* 228 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 229 */     float[] items = this.items;
/* 230 */     float value = items[index];
/* 231 */     this.size--;
/* 232 */     if (this.ordered) {
/* 233 */       System.arraycopy(items, index + 1, items, index, this.size - index);
/*     */     } else {
/* 235 */       items[index] = items[this.size];
/* 236 */     }  return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeRange(int start, int end) {
/* 241 */     int n = this.size;
/* 242 */     if (end >= n) throw new IndexOutOfBoundsException("end can't be >= size: " + end + " >= " + this.size); 
/* 243 */     if (start > end) throw new IndexOutOfBoundsException("start can't be > end: " + start + " > " + end); 
/* 244 */     int count = end - start + 1, lastIndex = n - count;
/* 245 */     if (this.ordered) {
/* 246 */       System.arraycopy(this.items, start + count, this.items, start, n - start + count);
/*     */     } else {
/* 248 */       int i = Math.max(lastIndex, end + 1);
/* 249 */       System.arraycopy(this.items, i, this.items, start, n - i);
/*     */     } 
/* 251 */     this.size = n - count;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeAll(FloatArray array) {
/* 257 */     int size = this.size;
/* 258 */     int startSize = size;
/* 259 */     float[] items = this.items;
/* 260 */     for (int i = 0, n = array.size; i < n; i++) {
/* 261 */       float item = array.get(i);
/* 262 */       for (int ii = 0; ii < size; ii++) {
/* 263 */         if (item == items[ii]) {
/* 264 */           removeIndex(ii);
/* 265 */           size--;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 270 */     return (size != startSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public float pop() {
/* 275 */     return this.items[--this.size];
/*     */   }
/*     */ 
/*     */   
/*     */   public float peek() {
/* 280 */     return this.items[this.size - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   public float first() {
/* 285 */     if (this.size == 0) throw new IllegalStateException("Array is empty."); 
/* 286 */     return this.items[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 291 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 296 */     return (this.size == 0);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 300 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] shrink() {
/* 307 */     if (this.items.length != this.size) resize(this.size); 
/* 308 */     return this.items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] ensureCapacity(int additionalCapacity) {
/* 315 */     if (additionalCapacity < 0) throw new IllegalArgumentException("additionalCapacity must be >= 0: " + additionalCapacity); 
/* 316 */     int sizeNeeded = this.size + additionalCapacity;
/* 317 */     if (sizeNeeded > this.items.length) resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/* 318 */     return this.items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] setSize(int newSize) {
/* 324 */     if (newSize < 0) throw new IllegalArgumentException("newSize must be >= 0: " + newSize); 
/* 325 */     if (newSize > this.items.length) resize(Math.max(8, newSize)); 
/* 326 */     this.size = newSize;
/* 327 */     return this.items;
/*     */   }
/*     */   
/*     */   protected float[] resize(int newSize) {
/* 331 */     float[] newItems = new float[newSize];
/* 332 */     float[] items = this.items;
/* 333 */     System.arraycopy(items, 0, newItems, 0, Math.min(this.size, newItems.length));
/* 334 */     this.items = newItems;
/* 335 */     return newItems;
/*     */   }
/*     */   
/*     */   public void sort() {
/* 339 */     Arrays.sort(this.items, 0, this.size);
/*     */   }
/*     */   
/*     */   public void reverse() {
/* 343 */     float[] items = this.items;
/* 344 */     for (int i = 0, lastIndex = this.size - 1, n = this.size / 2; i < n; i++) {
/* 345 */       int ii = lastIndex - i;
/* 346 */       float temp = items[i];
/* 347 */       items[i] = items[ii];
/* 348 */       items[ii] = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void shuffle() {
/* 353 */     float[] items = this.items;
/* 354 */     for (int i = this.size - 1; i >= 0; i--) {
/* 355 */       int ii = MathUtils.random(i);
/* 356 */       float temp = items[i];
/* 357 */       items[i] = items[ii];
/* 358 */       items[ii] = temp;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void truncate(int newSize) {
/* 365 */     if (this.size > newSize) this.size = newSize;
/*     */   
/*     */   }
/*     */   
/*     */   public float random() {
/* 370 */     if (this.size == 0) return 0.0F; 
/* 371 */     return this.items[MathUtils.random(0, this.size - 1)];
/*     */   }
/*     */   
/*     */   public float[] toArray() {
/* 375 */     float[] array = new float[this.size];
/* 376 */     System.arraycopy(this.items, 0, array, 0, this.size);
/* 377 */     return array;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 381 */     if (!this.ordered) return super.hashCode(); 
/* 382 */     float[] items = this.items;
/* 383 */     int h = 1;
/* 384 */     for (int i = 0, n = this.size; i < n; i++)
/* 385 */       h = h * 31 + NumberUtils.floatToRawIntBits(items[i]); 
/* 386 */     return h;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 391 */     if (object == this) return true; 
/* 392 */     if (!this.ordered) return false; 
/* 393 */     if (!(object instanceof FloatArray)) return false; 
/* 394 */     FloatArray array = (FloatArray)object;
/* 395 */     if (!array.ordered) return false; 
/* 396 */     int n = this.size;
/* 397 */     if (n != array.size) return false; 
/* 398 */     float[] items1 = this.items, items2 = array.items;
/* 399 */     for (int i = 0; i < n; i++) {
/* 400 */       if (items1[i] != items2[i]) return false; 
/* 401 */     }  return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object object, float epsilon) {
/* 406 */     if (object == this) return true; 
/* 407 */     if (!(object instanceof FloatArray)) return false; 
/* 408 */     FloatArray array = (FloatArray)object;
/* 409 */     int n = this.size;
/* 410 */     if (n != array.size) return false; 
/* 411 */     if (!this.ordered) return false; 
/* 412 */     if (!array.ordered) return false; 
/* 413 */     float[] items1 = this.items, items2 = array.items;
/* 414 */     for (int i = 0; i < n; i++) {
/* 415 */       if (Math.abs(items1[i] - items2[i]) > epsilon) return false; 
/* 416 */     }  return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 420 */     if (this.size == 0) return "[]"; 
/* 421 */     float[] items = this.items;
/* 422 */     StringBuilder buffer = new StringBuilder(32);
/* 423 */     buffer.append('[');
/* 424 */     buffer.append(items[0]);
/* 425 */     for (int i = 1; i < this.size; i++) {
/* 426 */       buffer.append(", ");
/* 427 */       buffer.append(items[i]);
/*     */     } 
/* 429 */     buffer.append(']');
/* 430 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 434 */     if (this.size == 0) return ""; 
/* 435 */     float[] items = this.items;
/* 436 */     StringBuilder buffer = new StringBuilder(32);
/* 437 */     buffer.append(items[0]);
/* 438 */     for (int i = 1; i < this.size; i++) {
/* 439 */       buffer.append(separator);
/* 440 */       buffer.append(items[i]);
/*     */     } 
/* 442 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static FloatArray with(float... array) {
/* 447 */     return new FloatArray(array);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\FloatArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */