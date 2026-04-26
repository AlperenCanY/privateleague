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
/*     */ 
/*     */ public class IntFloatMap
/*     */   implements Iterable<IntFloatMap.Entry>
/*     */ {
/*     */   public int size;
/*     */   int[] keyTable;
/*     */   float[] valueTable;
/*     */   float zeroValue;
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
/*     */   public IntFloatMap() {
/*  74 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IntFloatMap(int initialCapacity) {
/*  81 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IntFloatMap(int initialCapacity, float loadFactor) {
/*  88 */     if (loadFactor <= 0.0F || loadFactor >= 1.0F)
/*  89 */       throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor); 
/*  90 */     this.loadFactor = loadFactor;
/*     */     
/*  92 */     int tableSize = ObjectSet.tableSize(initialCapacity, loadFactor);
/*  93 */     this.threshold = (int)(tableSize * loadFactor);
/*  94 */     this.mask = tableSize - 1;
/*  95 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/*  97 */     this.keyTable = new int[tableSize];
/*  98 */     this.valueTable = new float[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public IntFloatMap(IntFloatMap map) {
/* 103 */     this((int)(map.keyTable.length * map.loadFactor), map.loadFactor);
/* 104 */     System.arraycopy(map.keyTable, 0, this.keyTable, 0, map.keyTable.length);
/* 105 */     System.arraycopy(map.valueTable, 0, this.valueTable, 0, map.valueTable.length);
/* 106 */     this.size = map.size;
/* 107 */     this.zeroValue = map.zeroValue;
/* 108 */     this.hasZeroValue = map.hasZeroValue;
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
/* 126 */     return (int)(item * -7046029254386353131L >>> this.shift);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int locateKey(int key) {
/* 132 */     int[] keyTable = this.keyTable;
/* 133 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 134 */       int other = keyTable[i];
/* 135 */       if (other == 0) return -(i + 1); 
/* 136 */       if (other == key) return i; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void put(int key, float value) {
/* 141 */     if (key == 0) {
/* 142 */       this.zeroValue = value;
/* 143 */       if (!this.hasZeroValue) {
/* 144 */         this.hasZeroValue = true;
/* 145 */         this.size++;
/*     */       } 
/*     */       return;
/*     */     } 
/* 149 */     int i = locateKey(key);
/* 150 */     if (i >= 0) {
/* 151 */       this.valueTable[i] = value;
/*     */       return;
/*     */     } 
/* 154 */     i = -(i + 1);
/* 155 */     this.keyTable[i] = key;
/* 156 */     this.valueTable[i] = value;
/* 157 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1);
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public float put(int key, float value, float defaultValue) {
/* 163 */     if (key == 0) {
/* 164 */       float oldValue = this.zeroValue;
/* 165 */       this.zeroValue = value;
/* 166 */       if (!this.hasZeroValue) {
/* 167 */         this.hasZeroValue = true;
/* 168 */         this.size++;
/* 169 */         return defaultValue;
/*     */       } 
/* 171 */       return oldValue;
/*     */     } 
/* 173 */     int i = locateKey(key);
/* 174 */     if (i >= 0) {
/* 175 */       float oldValue = this.valueTable[i];
/* 176 */       this.valueTable[i] = value;
/* 177 */       return oldValue;
/*     */     } 
/* 179 */     i = -(i + 1);
/* 180 */     this.keyTable[i] = key;
/* 181 */     this.valueTable[i] = value;
/* 182 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 183 */     return defaultValue;
/*     */   }
/*     */   
/*     */   public void putAll(IntFloatMap map) {
/* 187 */     ensureCapacity(map.size);
/* 188 */     if (map.hasZeroValue) put(0, map.zeroValue); 
/* 189 */     int[] keyTable = map.keyTable;
/* 190 */     float[] valueTable = map.valueTable;
/* 191 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 192 */       int key = keyTable[i];
/* 193 */       if (key != 0) put(key, valueTable[i]);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void putResize(int key, float value) {
/* 199 */     int[] keyTable = this.keyTable; int i;
/* 200 */     for (i = place(key);; i = i + 1 & this.mask) {
/* 201 */       if (keyTable[i] == 0) {
/* 202 */         keyTable[i] = key;
/* 203 */         this.valueTable[i] = value;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public float get(int key, float defaultValue) {
/* 211 */     if (key == 0) return this.hasZeroValue ? this.zeroValue : defaultValue; 
/* 212 */     int i = locateKey(key);
/* 213 */     return (i >= 0) ? this.valueTable[i] : defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAndIncrement(int key, float defaultValue, float increment) {
/* 219 */     if (key == 0) {
/* 220 */       if (!this.hasZeroValue) {
/* 221 */         this.hasZeroValue = true;
/* 222 */         this.zeroValue = defaultValue + increment;
/* 223 */         this.size++;
/* 224 */         return defaultValue;
/*     */       } 
/* 226 */       float oldValue = this.zeroValue;
/* 227 */       this.zeroValue += increment;
/* 228 */       return oldValue;
/*     */     } 
/* 230 */     int i = locateKey(key);
/* 231 */     if (i >= 0) {
/* 232 */       float oldValue = this.valueTable[i];
/* 233 */       this.valueTable[i] = this.valueTable[i] + increment;
/* 234 */       return oldValue;
/*     */     } 
/* 236 */     i = -(i + 1);
/* 237 */     this.keyTable[i] = key;
/* 238 */     this.valueTable[i] = defaultValue + increment;
/* 239 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 240 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float remove(int key, float defaultValue) {
/* 246 */     if (key == 0) {
/* 247 */       if (!this.hasZeroValue) return defaultValue; 
/* 248 */       this.hasZeroValue = false;
/* 249 */       this.size--;
/* 250 */       return this.zeroValue;
/*     */     } 
/*     */     
/* 253 */     int i = locateKey(key);
/* 254 */     if (i < 0) return defaultValue; 
/* 255 */     int[] keyTable = this.keyTable;
/* 256 */     float[] valueTable = this.valueTable;
/* 257 */     float oldValue = valueTable[i];
/* 258 */     int mask = this.mask, next = i + 1 & mask;
/* 259 */     while ((key = keyTable[next]) != 0) {
/* 260 */       int placement = place(key);
/* 261 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 262 */         keyTable[i] = key;
/* 263 */         valueTable[i] = valueTable[next];
/* 264 */         i = next;
/*     */       } 
/* 266 */       next = next + 1 & mask;
/*     */     } 
/* 268 */     keyTable[i] = 0;
/* 269 */     this.size--;
/* 270 */     return oldValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 275 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 280 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink(int maximumCapacity) {
/* 287 */     if (maximumCapacity < 0) throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity); 
/* 288 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 289 */     if (this.keyTable.length > tableSize) resize(tableSize);
/*     */   
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 294 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 295 */     if (this.keyTable.length <= tableSize) {
/* 296 */       clear();
/*     */       return;
/*     */     } 
/* 299 */     this.size = 0;
/* 300 */     this.hasZeroValue = false;
/* 301 */     resize(tableSize);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 305 */     if (this.size == 0)
/* 306 */       return;  Arrays.fill(this.keyTable, 0);
/* 307 */     this.size = 0;
/* 308 */     this.hasZeroValue = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(float value) {
/* 314 */     if (this.hasZeroValue && this.zeroValue == value) return true; 
/* 315 */     int[] keyTable = this.keyTable;
/* 316 */     float[] valueTable = this.valueTable;
/* 317 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 318 */       if (keyTable[i] != 0 && valueTable[i] == value) return true; 
/* 319 */     }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(float value, float epsilon) {
/* 325 */     if (this.hasZeroValue && Math.abs(this.zeroValue - value) <= epsilon) return true; 
/* 326 */     int[] keyTable = this.keyTable;
/* 327 */     float[] valueTable = this.valueTable;
/* 328 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 329 */       if (keyTable[i] != 0 && Math.abs(valueTable[i] - value) <= epsilon) return true; 
/* 330 */     }  return false;
/*     */   }
/*     */   
/*     */   public boolean containsKey(int key) {
/* 334 */     if (key == 0) return this.hasZeroValue; 
/* 335 */     return (locateKey(key) >= 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int findKey(float value, int notFound) {
/* 341 */     if (this.hasZeroValue && this.zeroValue == value) return 0; 
/* 342 */     int[] keyTable = this.keyTable;
/* 343 */     float[] valueTable = this.valueTable;
/* 344 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 345 */       if (keyTable[i] != 0 && valueTable[i] == value) return keyTable[i]; 
/* 346 */     }  return notFound;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int findKey(float value, float epsilon, int notFound) {
/* 352 */     if (this.hasZeroValue && Math.abs(this.zeroValue - value) <= epsilon) return 0; 
/* 353 */     int[] keyTable = this.keyTable;
/* 354 */     float[] valueTable = this.valueTable;
/* 355 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 356 */       if (keyTable[i] != 0 && Math.abs(valueTable[i] - value) <= epsilon) return keyTable[i]; 
/* 357 */     }  return notFound;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 363 */     int tableSize = ObjectSet.tableSize(this.size + additionalCapacity, this.loadFactor);
/* 364 */     if (this.keyTable.length < tableSize) resize(tableSize); 
/*     */   }
/*     */   
/*     */   private void resize(int newSize) {
/* 368 */     int oldCapacity = this.keyTable.length;
/* 369 */     this.threshold = (int)(newSize * this.loadFactor);
/* 370 */     this.mask = newSize - 1;
/* 371 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/* 373 */     int[] oldKeyTable = this.keyTable;
/* 374 */     float[] oldValueTable = this.valueTable;
/*     */     
/* 376 */     this.keyTable = new int[newSize];
/* 377 */     this.valueTable = new float[newSize];
/*     */     
/* 379 */     if (this.size > 0)
/* 380 */       for (int i = 0; i < oldCapacity; i++) {
/* 381 */         int key = oldKeyTable[i];
/* 382 */         if (key != 0) putResize(key, oldValueTable[i]);
/*     */       
/*     */       }  
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 388 */     int h = this.size;
/* 389 */     if (this.hasZeroValue) h += NumberUtils.floatToRawIntBits(this.zeroValue); 
/* 390 */     int[] keyTable = this.keyTable;
/* 391 */     float[] valueTable = this.valueTable;
/* 392 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 393 */       int key = keyTable[i];
/* 394 */       if (key != 0) h += key * 31 + NumberUtils.floatToRawIntBits(valueTable[i]); 
/*     */     } 
/* 396 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 400 */     if (obj == this) return true; 
/* 401 */     if (!(obj instanceof IntFloatMap)) return false; 
/* 402 */     IntFloatMap other = (IntFloatMap)obj;
/* 403 */     if (other.size != this.size) return false; 
/* 404 */     if (other.hasZeroValue != this.hasZeroValue) return false; 
/* 405 */     if (this.hasZeroValue && 
/* 406 */       other.zeroValue != this.zeroValue) return false;
/*     */     
/* 408 */     int[] keyTable = this.keyTable;
/* 409 */     float[] valueTable = this.valueTable;
/* 410 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 411 */       int key = keyTable[i];
/* 412 */       if (key != 0) {
/* 413 */         float otherValue = other.get(key, 0.0F);
/* 414 */         if (otherValue == 0.0F && !other.containsKey(key)) return false; 
/* 415 */         if (otherValue != valueTable[i]) return false; 
/*     */       } 
/*     */     } 
/* 418 */     return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 422 */     if (this.size == 0) return "[]"; 
/* 423 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 424 */     buffer.append('[');
/* 425 */     int[] keyTable = this.keyTable;
/* 426 */     float[] valueTable = this.valueTable;
/* 427 */     int i = keyTable.length;
/* 428 */     if (this.hasZeroValue) {
/* 429 */       buffer.append("0=");
/* 430 */       buffer.append(this.zeroValue);
/*     */     } else {
/* 432 */       while (i-- > 0) {
/* 433 */         int key = keyTable[i];
/* 434 */         if (key == 0)
/* 435 */           continue;  buffer.append(key);
/* 436 */         buffer.append('=');
/* 437 */         buffer.append(valueTable[i]);
/*     */       } 
/*     */     } 
/*     */     
/* 441 */     while (i-- > 0) {
/* 442 */       int key = keyTable[i];
/* 443 */       if (key == 0)
/* 444 */         continue;  buffer.append(", ");
/* 445 */       buffer.append(key);
/* 446 */       buffer.append('=');
/* 447 */       buffer.append(valueTable[i]);
/*     */     } 
/* 449 */     buffer.append(']');
/* 450 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public Iterator<Entry> iterator() {
/* 454 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entries entries() {
/* 462 */     if (Collections.allocateIterators) return new Entries(this); 
/* 463 */     if (this.entries1 == null) {
/* 464 */       this.entries1 = new Entries(this);
/* 465 */       this.entries2 = new Entries(this);
/*     */     } 
/* 467 */     if (!this.entries1.valid) {
/* 468 */       this.entries1.reset();
/* 469 */       this.entries1.valid = true;
/* 470 */       this.entries2.valid = false;
/* 471 */       return this.entries1;
/*     */     } 
/* 473 */     this.entries2.reset();
/* 474 */     this.entries2.valid = true;
/* 475 */     this.entries1.valid = false;
/* 476 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Values values() {
/* 484 */     if (Collections.allocateIterators) return new Values(this); 
/* 485 */     if (this.values1 == null) {
/* 486 */       this.values1 = new Values(this);
/* 487 */       this.values2 = new Values(this);
/*     */     } 
/* 489 */     if (!this.values1.valid) {
/* 490 */       this.values1.reset();
/* 491 */       this.values1.valid = true;
/* 492 */       this.values2.valid = false;
/* 493 */       return this.values1;
/*     */     } 
/* 495 */     this.values2.reset();
/* 496 */     this.values2.valid = true;
/* 497 */     this.values1.valid = false;
/* 498 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keys keys() {
/* 506 */     if (Collections.allocateIterators) return new Keys(this); 
/* 507 */     if (this.keys1 == null) {
/* 508 */       this.keys1 = new Keys(this);
/* 509 */       this.keys2 = new Keys(this);
/*     */     } 
/* 511 */     if (!this.keys1.valid) {
/* 512 */       this.keys1.reset();
/* 513 */       this.keys1.valid = true;
/* 514 */       this.keys2.valid = false;
/* 515 */       return this.keys1;
/*     */     } 
/* 517 */     this.keys2.reset();
/* 518 */     this.keys2.valid = true;
/* 519 */     this.keys1.valid = false;
/* 520 */     return this.keys2;
/*     */   }
/*     */   
/*     */   public static class Entry {
/*     */     public int key;
/*     */     public float value;
/*     */     
/*     */     public String toString() {
/* 528 */       return this.key + "=" + this.value;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class MapIterator
/*     */   {
/*     */     private static final int INDEX_ILLEGAL = -2;
/*     */     static final int INDEX_ZERO = -1;
/*     */     public boolean hasNext;
/*     */     final IntFloatMap map;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public MapIterator(IntFloatMap map) {
/* 543 */       this.map = map;
/* 544 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 548 */       this.currentIndex = -2;
/* 549 */       this.nextIndex = -1;
/* 550 */       if (this.map.hasZeroValue) {
/* 551 */         this.hasNext = true;
/*     */       } else {
/* 553 */         findNextIndex();
/*     */       } 
/*     */     }
/*     */     void findNextIndex() {
/* 557 */       int[] keyTable = this.map.keyTable;
/* 558 */       for (int n = keyTable.length; ++this.nextIndex < n;) {
/* 559 */         if (keyTable[this.nextIndex] != 0) {
/* 560 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 564 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 568 */       int i = this.currentIndex;
/* 569 */       if (i == -1 && this.map.hasZeroValue)
/* 570 */       { this.map.hasZeroValue = false; }
/* 571 */       else { if (i < 0) {
/* 572 */           throw new IllegalStateException("next must be called before remove.");
/*     */         }
/* 574 */         int[] keyTable = this.map.keyTable;
/* 575 */         float[] valueTable = this.map.valueTable;
/* 576 */         int mask = this.map.mask, next = i + 1 & mask; int key;
/* 577 */         while ((key = keyTable[next]) != 0) {
/* 578 */           int placement = this.map.place(key);
/* 579 */           if ((next - placement & mask) > (i - placement & mask)) {
/* 580 */             keyTable[i] = key;
/* 581 */             valueTable[i] = valueTable[next];
/* 582 */             i = next;
/*     */           } 
/* 584 */           next = next + 1 & mask;
/*     */         } 
/* 586 */         keyTable[i] = 0;
/* 587 */         if (i != this.currentIndex) this.nextIndex--;  }
/*     */       
/* 589 */       this.currentIndex = -2;
/* 590 */       this.map.size--;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Entries extends MapIterator implements Iterable<Entry>, Iterator<Entry> {
/* 595 */     private final IntFloatMap.Entry entry = new IntFloatMap.Entry();
/*     */     
/*     */     public Entries(IntFloatMap map) {
/* 598 */       super(map);
/*     */     }
/*     */ 
/*     */     
/*     */     public IntFloatMap.Entry next() {
/* 603 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 604 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 605 */       int[] keyTable = this.map.keyTable;
/* 606 */       if (this.nextIndex == -1) {
/* 607 */         this.entry.key = 0;
/* 608 */         this.entry.value = this.map.zeroValue;
/*     */       } else {
/* 610 */         this.entry.key = keyTable[this.nextIndex];
/* 611 */         this.entry.value = this.map.valueTable[this.nextIndex];
/*     */       } 
/* 613 */       this.currentIndex = this.nextIndex;
/* 614 */       findNextIndex();
/* 615 */       return this.entry;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 619 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 620 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public Iterator<IntFloatMap.Entry> iterator() {
/* 624 */       return this;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 628 */       super.remove();
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Values extends MapIterator {
/*     */     public Values(IntFloatMap map) {
/* 634 */       super(map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 638 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 639 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public float next() {
/* 643 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 644 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 645 */       float value = (this.nextIndex == -1) ? this.map.zeroValue : this.map.valueTable[this.nextIndex];
/* 646 */       this.currentIndex = this.nextIndex;
/* 647 */       findNextIndex();
/* 648 */       return value;
/*     */     }
/*     */     
/*     */     public Values iterator() {
/* 652 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public FloatArray toArray() {
/* 657 */       FloatArray array = new FloatArray(true, this.map.size);
/* 658 */       while (this.hasNext)
/* 659 */         array.add(next()); 
/* 660 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public FloatArray toArray(FloatArray array) {
/* 665 */       while (this.hasNext)
/* 666 */         array.add(next()); 
/* 667 */       return array;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Keys extends MapIterator {
/*     */     public Keys(IntFloatMap map) {
/* 673 */       super(map);
/*     */     }
/*     */     
/*     */     public int next() {
/* 677 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 678 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 679 */       int key = (this.nextIndex == -1) ? 0 : this.map.keyTable[this.nextIndex];
/* 680 */       this.currentIndex = this.nextIndex;
/* 681 */       findNextIndex();
/* 682 */       return key;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray() {
/* 687 */       IntArray array = new IntArray(true, this.map.size);
/* 688 */       while (this.hasNext)
/* 689 */         array.add(next()); 
/* 690 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray(IntArray array) {
/* 695 */       while (this.hasNext)
/* 696 */         array.add(next()); 
/* 697 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\IntFloatMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */