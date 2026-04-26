/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.util.Arrays;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IntIntMap
/*     */   implements Iterable<IntIntMap.Entry>
/*     */ {
/*     */   public int size;
/*     */   int[] keyTable;
/*     */   int[] valueTable;
/*     */   int zeroValue;
/*     */   boolean hasZeroValue;
/*     */   private final float loadFactor;
/*     */   private int threshold;
/*     */   protected int shift;
/*     */   protected int mask;
/*     */   private transient Entries entries1;
/*     */   private transient Entries entries2;
/*     */   private transient Values values1;
/*     */   private transient Values values2;
/*     */   private transient Keys keys1;
/*     */   private transient Keys keys2;
/*     */   
/*     */   public IntIntMap() {
/*  73 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public IntIntMap(int initialCapacity) {
/*  79 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IntIntMap(int initialCapacity, float loadFactor) {
/*  86 */     if (loadFactor <= 0.0F || loadFactor >= 1.0F)
/*  87 */       throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor); 
/*  88 */     this.loadFactor = loadFactor;
/*     */     
/*  90 */     int tableSize = ObjectSet.tableSize(initialCapacity, loadFactor);
/*  91 */     this.threshold = (int)(tableSize * loadFactor);
/*  92 */     this.mask = tableSize - 1;
/*  93 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/*  95 */     this.keyTable = new int[tableSize];
/*  96 */     this.valueTable = new int[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public IntIntMap(IntIntMap map) {
/* 101 */     this((int)(map.keyTable.length * map.loadFactor), map.loadFactor);
/* 102 */     System.arraycopy(map.keyTable, 0, this.keyTable, 0, map.keyTable.length);
/* 103 */     System.arraycopy(map.valueTable, 0, this.valueTable, 0, map.valueTable.length);
/* 104 */     this.size = map.size;
/* 105 */     this.zeroValue = map.zeroValue;
/* 106 */     this.hasZeroValue = map.hasZeroValue;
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
/*     */   protected int place(int item) {
/* 124 */     return (int)(item * -7046029254386353131L >>> this.shift);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int locateKey(int key) {
/* 130 */     int[] keyTable = this.keyTable;
/* 131 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 132 */       int other = keyTable[i];
/* 133 */       if (other == 0) return -(i + 1); 
/* 134 */       if (other == key) return i; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void put(int key, int value) {
/* 139 */     if (key == 0) {
/* 140 */       this.zeroValue = value;
/* 141 */       if (!this.hasZeroValue) {
/* 142 */         this.hasZeroValue = true;
/* 143 */         this.size++;
/*     */       } 
/*     */       return;
/*     */     } 
/* 147 */     int i = locateKey(key);
/* 148 */     if (i >= 0) {
/* 149 */       this.valueTable[i] = value;
/*     */       return;
/*     */     } 
/* 152 */     i = -(i + 1);
/* 153 */     this.keyTable[i] = key;
/* 154 */     this.valueTable[i] = value;
/* 155 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1);
/*     */   
/*     */   }
/*     */   
/*     */   public int put(int key, int value, int defaultValue) {
/* 160 */     if (key == 0) {
/* 161 */       int oldValue = this.zeroValue;
/* 162 */       this.zeroValue = value;
/* 163 */       if (!this.hasZeroValue) {
/* 164 */         this.hasZeroValue = true;
/* 165 */         this.size++;
/* 166 */         return defaultValue;
/*     */       } 
/* 168 */       return oldValue;
/*     */     } 
/* 170 */     int i = locateKey(key);
/* 171 */     if (i >= 0) {
/* 172 */       int oldValue = this.valueTable[i];
/* 173 */       this.valueTable[i] = value;
/* 174 */       return oldValue;
/*     */     } 
/* 176 */     i = -(i + 1);
/* 177 */     this.keyTable[i] = key;
/* 178 */     this.valueTable[i] = value;
/* 179 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 180 */     return defaultValue;
/*     */   }
/*     */   
/*     */   public void putAll(IntIntMap map) {
/* 184 */     ensureCapacity(map.size);
/* 185 */     if (map.hasZeroValue) put(0, map.zeroValue); 
/* 186 */     int[] keyTable = map.keyTable;
/* 187 */     int[] valueTable = map.valueTable;
/* 188 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 189 */       int key = keyTable[i];
/* 190 */       if (key != 0) put(key, valueTable[i]);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void putResize(int key, int value) {
/* 196 */     int[] keyTable = this.keyTable; int i;
/* 197 */     for (i = place(key);; i = i + 1 & this.mask) {
/* 198 */       if (keyTable[i] == 0) {
/* 199 */         keyTable[i] = key;
/* 200 */         this.valueTable[i] = value;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public int get(int key, int defaultValue) {
/* 207 */     if (key == 0) return this.hasZeroValue ? this.zeroValue : defaultValue; 
/* 208 */     int i = locateKey(key);
/* 209 */     return (i >= 0) ? this.valueTable[i] : defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getAndIncrement(int key, int defaultValue, int increment) {
/* 215 */     if (key == 0) {
/* 216 */       if (!this.hasZeroValue) {
/* 217 */         this.hasZeroValue = true;
/* 218 */         this.zeroValue = defaultValue + increment;
/* 219 */         this.size++;
/* 220 */         return defaultValue;
/*     */       } 
/* 222 */       int oldValue = this.zeroValue;
/* 223 */       this.zeroValue += increment;
/* 224 */       return oldValue;
/*     */     } 
/* 226 */     int i = locateKey(key);
/* 227 */     if (i >= 0) {
/* 228 */       int oldValue = this.valueTable[i];
/* 229 */       this.valueTable[i] = this.valueTable[i] + increment;
/* 230 */       return oldValue;
/*     */     } 
/* 232 */     i = -(i + 1);
/* 233 */     this.keyTable[i] = key;
/* 234 */     this.valueTable[i] = defaultValue + increment;
/* 235 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 236 */     return defaultValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public int remove(int key, int defaultValue) {
/* 241 */     if (key == 0) {
/* 242 */       if (!this.hasZeroValue) return defaultValue; 
/* 243 */       this.hasZeroValue = false;
/* 244 */       this.size--;
/* 245 */       return this.zeroValue;
/*     */     } 
/*     */     
/* 248 */     int i = locateKey(key);
/* 249 */     if (i < 0) return defaultValue; 
/* 250 */     int[] keyTable = this.keyTable;
/* 251 */     int[] valueTable = this.valueTable;
/* 252 */     int oldValue = valueTable[i], mask = this.mask, next = i + 1 & mask;
/* 253 */     while ((key = keyTable[next]) != 0) {
/* 254 */       int placement = place(key);
/* 255 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 256 */         keyTable[i] = key;
/* 257 */         valueTable[i] = valueTable[next];
/* 258 */         i = next;
/*     */       } 
/* 260 */       next = next + 1 & mask;
/*     */     } 
/* 262 */     keyTable[i] = 0;
/* 263 */     this.size--;
/* 264 */     return oldValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 269 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 274 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink(int maximumCapacity) {
/* 281 */     if (maximumCapacity < 0) throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity); 
/* 282 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 283 */     if (this.keyTable.length > tableSize) resize(tableSize);
/*     */   
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 288 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 289 */     if (this.keyTable.length <= tableSize) {
/* 290 */       clear();
/*     */       return;
/*     */     } 
/* 293 */     this.size = 0;
/* 294 */     this.hasZeroValue = false;
/* 295 */     resize(tableSize);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 299 */     if (this.size == 0)
/* 300 */       return;  Arrays.fill(this.keyTable, 0);
/* 301 */     this.size = 0;
/* 302 */     this.hasZeroValue = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(int value) {
/* 308 */     if (this.hasZeroValue && this.zeroValue == value) return true; 
/* 309 */     int[] keyTable = this.keyTable;
/* 310 */     int[] valueTable = this.valueTable;
/* 311 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 312 */       if (keyTable[i] != 0 && valueTable[i] == value) return true; 
/* 313 */     }  return false;
/*     */   }
/*     */   
/*     */   public boolean containsKey(int key) {
/* 317 */     if (key == 0) return this.hasZeroValue; 
/* 318 */     return (locateKey(key) >= 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int findKey(int value, int notFound) {
/* 324 */     if (this.hasZeroValue && this.zeroValue == value) return 0; 
/* 325 */     int[] keyTable = this.keyTable;
/* 326 */     int[] valueTable = this.valueTable;
/* 327 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 328 */       int key = keyTable[i];
/* 329 */       if (key != 0 && valueTable[i] == value) return key; 
/*     */     } 
/* 331 */     return notFound;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 337 */     int tableSize = ObjectSet.tableSize(this.size + additionalCapacity, this.loadFactor);
/* 338 */     if (this.keyTable.length < tableSize) resize(tableSize); 
/*     */   }
/*     */   
/*     */   private void resize(int newSize) {
/* 342 */     int oldCapacity = this.keyTable.length;
/* 343 */     this.threshold = (int)(newSize * this.loadFactor);
/* 344 */     this.mask = newSize - 1;
/* 345 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/* 347 */     int[] oldKeyTable = this.keyTable;
/* 348 */     int[] oldValueTable = this.valueTable;
/*     */     
/* 350 */     this.keyTable = new int[newSize];
/* 351 */     this.valueTable = new int[newSize];
/*     */     
/* 353 */     if (this.size > 0)
/* 354 */       for (int i = 0; i < oldCapacity; i++) {
/* 355 */         int key = oldKeyTable[i];
/* 356 */         if (key != 0) putResize(key, oldValueTable[i]);
/*     */       
/*     */       }  
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 362 */     int h = this.size;
/* 363 */     if (this.hasZeroValue) h += this.zeroValue; 
/* 364 */     int[] keyTable = this.keyTable;
/* 365 */     int[] valueTable = this.valueTable;
/* 366 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 367 */       int key = keyTable[i];
/* 368 */       if (key != 0) h += key * 31 + valueTable[i]; 
/*     */     } 
/* 370 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 374 */     if (obj == this) return true; 
/* 375 */     if (!(obj instanceof IntIntMap)) return false; 
/* 376 */     IntIntMap other = (IntIntMap)obj;
/* 377 */     if (other.size != this.size) return false; 
/* 378 */     if (other.hasZeroValue != this.hasZeroValue) return false; 
/* 379 */     if (this.hasZeroValue && 
/* 380 */       other.zeroValue != this.zeroValue) return false;
/*     */     
/* 382 */     int[] keyTable = this.keyTable;
/* 383 */     int[] valueTable = this.valueTable;
/* 384 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 385 */       int key = keyTable[i];
/* 386 */       if (key != 0) {
/* 387 */         int otherValue = other.get(key, 0);
/* 388 */         if (otherValue == 0 && !other.containsKey(key)) return false; 
/* 389 */         if (otherValue != valueTable[i]) return false; 
/*     */       } 
/*     */     } 
/* 392 */     return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 396 */     if (this.size == 0) return "[]"; 
/* 397 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 398 */     buffer.append('[');
/* 399 */     int[] keyTable = this.keyTable;
/* 400 */     int[] valueTable = this.valueTable;
/* 401 */     int i = keyTable.length;
/* 402 */     if (this.hasZeroValue) {
/* 403 */       buffer.append("0=");
/* 404 */       buffer.append(this.zeroValue);
/*     */     } else {
/* 406 */       while (i-- > 0) {
/* 407 */         int key = keyTable[i];
/* 408 */         if (key == 0)
/* 409 */           continue;  buffer.append(key);
/* 410 */         buffer.append('=');
/* 411 */         buffer.append(valueTable[i]);
/*     */       } 
/*     */     } 
/*     */     
/* 415 */     while (i-- > 0) {
/* 416 */       int key = keyTable[i];
/* 417 */       if (key == 0)
/* 418 */         continue;  buffer.append(", ");
/* 419 */       buffer.append(key);
/* 420 */       buffer.append('=');
/* 421 */       buffer.append(valueTable[i]);
/*     */     } 
/* 423 */     buffer.append(']');
/* 424 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public Iterator<Entry> iterator() {
/* 428 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entries entries() {
/* 436 */     if (Collections.allocateIterators) return new Entries(this); 
/* 437 */     if (this.entries1 == null) {
/* 438 */       this.entries1 = new Entries(this);
/* 439 */       this.entries2 = new Entries(this);
/*     */     } 
/* 441 */     if (!this.entries1.valid) {
/* 442 */       this.entries1.reset();
/* 443 */       this.entries1.valid = true;
/* 444 */       this.entries2.valid = false;
/* 445 */       return this.entries1;
/*     */     } 
/* 447 */     this.entries2.reset();
/* 448 */     this.entries2.valid = true;
/* 449 */     this.entries1.valid = false;
/* 450 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Values values() {
/* 458 */     if (Collections.allocateIterators) return new Values(this); 
/* 459 */     if (this.values1 == null) {
/* 460 */       this.values1 = new Values(this);
/* 461 */       this.values2 = new Values(this);
/*     */     } 
/* 463 */     if (!this.values1.valid) {
/* 464 */       this.values1.reset();
/* 465 */       this.values1.valid = true;
/* 466 */       this.values2.valid = false;
/* 467 */       return this.values1;
/*     */     } 
/* 469 */     this.values2.reset();
/* 470 */     this.values2.valid = true;
/* 471 */     this.values1.valid = false;
/* 472 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keys keys() {
/* 480 */     if (Collections.allocateIterators) return new Keys(this); 
/* 481 */     if (this.keys1 == null) {
/* 482 */       this.keys1 = new Keys(this);
/* 483 */       this.keys2 = new Keys(this);
/*     */     } 
/* 485 */     if (!this.keys1.valid) {
/* 486 */       this.keys1.reset();
/* 487 */       this.keys1.valid = true;
/* 488 */       this.keys2.valid = false;
/* 489 */       return this.keys1;
/*     */     } 
/* 491 */     this.keys2.reset();
/* 492 */     this.keys2.valid = true;
/* 493 */     this.keys1.valid = false;
/* 494 */     return this.keys2;
/*     */   }
/*     */   
/*     */   public static class Entry {
/*     */     public int key;
/*     */     public int value;
/*     */     
/*     */     public String toString() {
/* 502 */       return this.key + "=" + this.value;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class MapIterator
/*     */   {
/*     */     private static final int INDEX_ILLEGAL = -2;
/*     */     static final int INDEX_ZERO = -1;
/*     */     public boolean hasNext;
/*     */     final IntIntMap map;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public MapIterator(IntIntMap map) {
/* 517 */       this.map = map;
/* 518 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 522 */       this.currentIndex = -2;
/* 523 */       this.nextIndex = -1;
/* 524 */       if (this.map.hasZeroValue) {
/* 525 */         this.hasNext = true;
/*     */       } else {
/* 527 */         findNextIndex();
/*     */       } 
/*     */     }
/*     */     void findNextIndex() {
/* 531 */       int[] keyTable = this.map.keyTable;
/* 532 */       for (int n = keyTable.length; ++this.nextIndex < n;) {
/* 533 */         if (keyTable[this.nextIndex] != 0) {
/* 534 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 538 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 542 */       int i = this.currentIndex;
/* 543 */       if (i == -1 && this.map.hasZeroValue)
/* 544 */       { this.map.hasZeroValue = false; }
/* 545 */       else { if (i < 0) {
/* 546 */           throw new IllegalStateException("next must be called before remove.");
/*     */         }
/* 548 */         int[] keyTable = this.map.keyTable;
/* 549 */         int[] valueTable = this.map.valueTable;
/* 550 */         int mask = this.map.mask, next = i + 1 & mask; int key;
/* 551 */         while ((key = keyTable[next]) != 0) {
/* 552 */           int placement = this.map.place(key);
/* 553 */           if ((next - placement & mask) > (i - placement & mask)) {
/* 554 */             keyTable[i] = key;
/* 555 */             valueTable[i] = valueTable[next];
/* 556 */             i = next;
/*     */           } 
/* 558 */           next = next + 1 & mask;
/*     */         } 
/* 560 */         keyTable[i] = 0;
/* 561 */         if (i != this.currentIndex) this.nextIndex--;  }
/*     */       
/* 563 */       this.currentIndex = -2;
/* 564 */       this.map.size--;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Entries extends MapIterator implements Iterable<Entry>, Iterator<Entry> {
/* 569 */     private final IntIntMap.Entry entry = new IntIntMap.Entry();
/*     */     
/*     */     public Entries(IntIntMap map) {
/* 572 */       super(map);
/*     */     }
/*     */ 
/*     */     
/*     */     public IntIntMap.Entry next() {
/* 577 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 578 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 579 */       int[] keyTable = this.map.keyTable;
/* 580 */       if (this.nextIndex == -1) {
/* 581 */         this.entry.key = 0;
/* 582 */         this.entry.value = this.map.zeroValue;
/*     */       } else {
/* 584 */         this.entry.key = keyTable[this.nextIndex];
/* 585 */         this.entry.value = this.map.valueTable[this.nextIndex];
/*     */       } 
/* 587 */       this.currentIndex = this.nextIndex;
/* 588 */       findNextIndex();
/* 589 */       return this.entry;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 593 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 594 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public Iterator<IntIntMap.Entry> iterator() {
/* 598 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Values extends MapIterator {
/*     */     public Values(IntIntMap map) {
/* 604 */       super(map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 608 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 609 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public int next() {
/* 613 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 614 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 615 */       int value = (this.nextIndex == -1) ? this.map.zeroValue : this.map.valueTable[this.nextIndex];
/* 616 */       this.currentIndex = this.nextIndex;
/* 617 */       findNextIndex();
/* 618 */       return value;
/*     */     }
/*     */     
/*     */     public Values iterator() {
/* 622 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray() {
/* 627 */       IntArray array = new IntArray(true, this.map.size);
/* 628 */       while (this.hasNext)
/* 629 */         array.add(next()); 
/* 630 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray(IntArray array) {
/* 635 */       while (this.hasNext)
/* 636 */         array.add(next()); 
/* 637 */       return array;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Keys extends MapIterator {
/*     */     public Keys(IntIntMap map) {
/* 643 */       super(map);
/*     */     }
/*     */     
/*     */     public int next() {
/* 647 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 648 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 649 */       int key = (this.nextIndex == -1) ? 0 : this.map.keyTable[this.nextIndex];
/* 650 */       this.currentIndex = this.nextIndex;
/* 651 */       findNextIndex();
/* 652 */       return key;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray() {
/* 657 */       IntArray array = new IntArray(true, this.map.size);
/* 658 */       while (this.hasNext)
/* 659 */         array.add(next()); 
/* 660 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray(IntArray array) {
/* 665 */       while (this.hasNext)
/* 666 */         array.add(next()); 
/* 667 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\IntIntMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */