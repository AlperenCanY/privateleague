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
/*     */ public class IntMap<V>
/*     */   implements Iterable<IntMap.Entry<V>>
/*     */ {
/*     */   public int size;
/*     */   int[] keyTable;
/*     */   V[] valueTable;
/*     */   V zeroValue;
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
/*     */   public IntMap() {
/*  74 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IntMap(int initialCapacity) {
/*  81 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IntMap(int initialCapacity, float loadFactor) {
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
/*  98 */     this.valueTable = (V[])new Object[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public IntMap(IntMap<? extends V> map) {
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
/*     */   @Null
/*     */   public V put(int key, @Null V value) {
/* 141 */     if (key == 0) {
/* 142 */       V oldValue = this.zeroValue;
/* 143 */       this.zeroValue = value;
/* 144 */       if (!this.hasZeroValue) {
/* 145 */         this.hasZeroValue = true;
/* 146 */         this.size++;
/*     */       } 
/* 148 */       return oldValue;
/*     */     } 
/* 150 */     int i = locateKey(key);
/* 151 */     if (i >= 0) {
/* 152 */       V oldValue = this.valueTable[i];
/* 153 */       this.valueTable[i] = value;
/* 154 */       return oldValue;
/*     */     } 
/* 156 */     i = -(i + 1);
/* 157 */     this.keyTable[i] = key;
/* 158 */     this.valueTable[i] = value;
/* 159 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 160 */     return null;
/*     */   }
/*     */   
/*     */   public void putAll(IntMap<? extends V> map) {
/* 164 */     ensureCapacity(map.size);
/* 165 */     if (map.hasZeroValue) put(0, map.zeroValue); 
/* 166 */     int[] keyTable = map.keyTable;
/* 167 */     V[] valueTable = map.valueTable;
/* 168 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 169 */       int key = keyTable[i];
/* 170 */       if (key != 0) put(key, valueTable[i]);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void putResize(int key, @Null V value) {
/* 176 */     int[] keyTable = this.keyTable; int i;
/* 177 */     for (i = place(key);; i = i + 1 & this.mask) {
/* 178 */       if (keyTable[i] == 0) {
/* 179 */         keyTable[i] = key;
/* 180 */         this.valueTable[i] = value;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public V get(int key) {
/* 187 */     if (key == 0) return this.hasZeroValue ? this.zeroValue : null; 
/* 188 */     int i = locateKey(key);
/* 189 */     return (i >= 0) ? this.valueTable[i] : null;
/*     */   }
/*     */   
/*     */   public V get(int key, @Null V defaultValue) {
/* 193 */     if (key == 0) return this.hasZeroValue ? this.zeroValue : defaultValue; 
/* 194 */     int i = locateKey(key);
/* 195 */     return (i >= 0) ? this.valueTable[i] : defaultValue;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public V remove(int key) {
/* 200 */     if (key == 0) {
/* 201 */       if (!this.hasZeroValue) return null; 
/* 202 */       this.hasZeroValue = false;
/* 203 */       V v = this.zeroValue;
/* 204 */       this.zeroValue = null;
/* 205 */       this.size--;
/* 206 */       return v;
/*     */     } 
/*     */     
/* 209 */     int i = locateKey(key);
/* 210 */     if (i < 0) return null; 
/* 211 */     int[] keyTable = this.keyTable;
/* 212 */     V[] valueTable = this.valueTable;
/* 213 */     V oldValue = valueTable[i];
/* 214 */     int mask = this.mask, next = i + 1 & mask;
/* 215 */     while ((key = keyTable[next]) != 0) {
/* 216 */       int placement = place(key);
/* 217 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 218 */         keyTable[i] = key;
/* 219 */         valueTable[i] = valueTable[next];
/* 220 */         i = next;
/*     */       } 
/* 222 */       next = next + 1 & mask;
/*     */     } 
/* 224 */     keyTable[i] = 0;
/* 225 */     valueTable[i] = null;
/* 226 */     this.size--;
/* 227 */     return oldValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 232 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 237 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink(int maximumCapacity) {
/* 244 */     if (maximumCapacity < 0) throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity); 
/* 245 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 246 */     if (this.keyTable.length > tableSize) resize(tableSize);
/*     */   
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 251 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 252 */     if (this.keyTable.length <= tableSize) {
/* 253 */       clear();
/*     */       return;
/*     */     } 
/* 256 */     this.size = 0;
/* 257 */     this.hasZeroValue = false;
/* 258 */     this.zeroValue = null;
/* 259 */     resize(tableSize);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 263 */     if (this.size == 0)
/* 264 */       return;  this.size = 0;
/* 265 */     Arrays.fill(this.keyTable, 0);
/* 266 */     Arrays.fill((Object[])this.valueTable, (Object)null);
/* 267 */     this.zeroValue = null;
/* 268 */     this.hasZeroValue = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(@Null Object value, boolean identity) {
/* 276 */     V[] valueTable = this.valueTable;
/* 277 */     if (value == null)
/* 278 */     { if (this.hasZeroValue && this.zeroValue == null) return true; 
/* 279 */       int[] keyTable = this.keyTable;
/* 280 */       for (int i = valueTable.length - 1; i >= 0; i--)
/* 281 */       { if (keyTable[i] != 0 && valueTable[i] == null) return true;  }  }
/* 282 */     else if (identity)
/* 283 */     { if (value == this.zeroValue) return true; 
/* 284 */       for (int i = valueTable.length - 1; i >= 0; i--) {
/* 285 */         if (valueTable[i] == value) return true; 
/*     */       }  }
/* 287 */     else { if (this.hasZeroValue && value.equals(this.zeroValue)) return true; 
/* 288 */       for (int i = valueTable.length - 1; i >= 0; i--) {
/* 289 */         if (value.equals(valueTable[i])) return true; 
/*     */       }  }
/* 291 */      return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsKey(int key) {
/* 296 */     if (key == 0) return this.hasZeroValue; 
/* 297 */     return (locateKey(key) >= 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int findKey(@Null Object value, boolean identity, int notFound) {
/* 305 */     V[] valueTable = this.valueTable;
/* 306 */     if (value == null)
/* 307 */     { if (this.hasZeroValue && this.zeroValue == null) return 0; 
/* 308 */       int[] keyTable = this.keyTable;
/* 309 */       for (int i = valueTable.length - 1; i >= 0; i--)
/* 310 */       { if (keyTable[i] != 0 && valueTable[i] == null) return keyTable[i];  }  }
/* 311 */     else if (identity)
/* 312 */     { if (value == this.zeroValue) return 0; 
/* 313 */       for (int i = valueTable.length - 1; i >= 0; i--) {
/* 314 */         if (valueTable[i] == value) return this.keyTable[i]; 
/*     */       }  }
/* 316 */     else { if (this.hasZeroValue && value.equals(this.zeroValue)) return 0; 
/* 317 */       for (int i = valueTable.length - 1; i >= 0; i--) {
/* 318 */         if (value.equals(valueTable[i])) return this.keyTable[i]; 
/*     */       }  }
/* 320 */      return notFound;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 326 */     int tableSize = ObjectSet.tableSize(this.size + additionalCapacity, this.loadFactor);
/* 327 */     if (this.keyTable.length < tableSize) resize(tableSize); 
/*     */   }
/*     */   
/*     */   private void resize(int newSize) {
/* 331 */     int oldCapacity = this.keyTable.length;
/* 332 */     this.threshold = (int)(newSize * this.loadFactor);
/* 333 */     this.mask = newSize - 1;
/* 334 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/* 336 */     int[] oldKeyTable = this.keyTable;
/* 337 */     V[] oldValueTable = this.valueTable;
/*     */     
/* 339 */     this.keyTable = new int[newSize];
/* 340 */     this.valueTable = (V[])new Object[newSize];
/*     */     
/* 342 */     if (this.size > 0)
/* 343 */       for (int i = 0; i < oldCapacity; i++) {
/* 344 */         int key = oldKeyTable[i];
/* 345 */         if (key != 0) putResize(key, oldValueTable[i]);
/*     */       
/*     */       }  
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 351 */     int h = this.size;
/* 352 */     if (this.hasZeroValue && this.zeroValue != null) h += this.zeroValue.hashCode(); 
/* 353 */     int[] keyTable = this.keyTable;
/* 354 */     V[] valueTable = this.valueTable;
/* 355 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 356 */       int key = keyTable[i];
/* 357 */       if (key != 0) {
/* 358 */         h += key * 31;
/* 359 */         V value = valueTable[i];
/* 360 */         if (value != null) h += value.hashCode(); 
/*     */       } 
/*     */     } 
/* 363 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 367 */     if (obj == this) return true; 
/* 368 */     if (!(obj instanceof IntMap)) return false; 
/* 369 */     IntMap<Object> other = (IntMap)obj;
/* 370 */     if (other.size != this.size) return false; 
/* 371 */     if (other.hasZeroValue != this.hasZeroValue) return false; 
/* 372 */     if (this.hasZeroValue) {
/* 373 */       if (other.zeroValue == null)
/* 374 */       { if (this.zeroValue != null) return false;
/*     */          }
/* 376 */       else if (!other.zeroValue.equals(this.zeroValue)) { return false; }
/*     */     
/*     */     }
/* 379 */     int[] keyTable = this.keyTable;
/* 380 */     V[] valueTable = this.valueTable;
/* 381 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 382 */       int key = keyTable[i];
/* 383 */       if (key != 0) {
/* 384 */         V value = valueTable[i];
/* 385 */         if (value == null)
/* 386 */         { if (other.get(key, ObjectMap.dummy) != null) return false;
/*     */            }
/* 388 */         else if (!value.equals(other.get(key))) { return false; }
/*     */       
/*     */       } 
/*     */     } 
/* 392 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equalsIdentity(@Null Object obj) {
/* 397 */     if (obj == this) return true; 
/* 398 */     if (!(obj instanceof IntMap)) return false; 
/* 399 */     IntMap<V> other = (IntMap)obj;
/* 400 */     if (other.size != this.size) return false; 
/* 401 */     if (other.hasZeroValue != this.hasZeroValue) return false; 
/* 402 */     if (this.hasZeroValue && this.zeroValue != other.zeroValue) return false; 
/* 403 */     int[] keyTable = this.keyTable;
/* 404 */     V[] valueTable = this.valueTable;
/* 405 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 406 */       int key = keyTable[i];
/* 407 */       if (key != 0 && valueTable[i] != other.get(key, (V)ObjectMap.dummy)) return false; 
/*     */     } 
/* 409 */     return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 413 */     if (this.size == 0) return "[]"; 
/* 414 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 415 */     buffer.append('[');
/* 416 */     int[] keyTable = this.keyTable;
/* 417 */     V[] valueTable = this.valueTable;
/* 418 */     int i = keyTable.length;
/* 419 */     if (this.hasZeroValue) {
/* 420 */       buffer.append("0=");
/* 421 */       buffer.append(this.zeroValue);
/*     */     } else {
/* 423 */       while (i-- > 0) {
/* 424 */         int key = keyTable[i];
/* 425 */         if (key == 0)
/* 426 */           continue;  buffer.append(key);
/* 427 */         buffer.append('=');
/* 428 */         buffer.append(valueTable[i]);
/*     */       } 
/*     */     } 
/*     */     
/* 432 */     while (i-- > 0) {
/* 433 */       int key = keyTable[i];
/* 434 */       if (key == 0)
/* 435 */         continue;  buffer.append(", ");
/* 436 */       buffer.append(key);
/* 437 */       buffer.append('=');
/* 438 */       buffer.append(valueTable[i]);
/*     */     } 
/* 440 */     buffer.append(']');
/* 441 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public Iterator<Entry<V>> iterator() {
/* 445 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entries<V> entries() {
/* 453 */     if (Collections.allocateIterators) return new Entries<>(this); 
/* 454 */     if (this.entries1 == null) {
/* 455 */       this.entries1 = new Entries(this);
/* 456 */       this.entries2 = new Entries(this);
/*     */     } 
/* 458 */     if (!this.entries1.valid) {
/* 459 */       this.entries1.reset();
/* 460 */       this.entries1.valid = true;
/* 461 */       this.entries2.valid = false;
/* 462 */       return this.entries1;
/*     */     } 
/* 464 */     this.entries2.reset();
/* 465 */     this.entries2.valid = true;
/* 466 */     this.entries1.valid = false;
/* 467 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Values<V> values() {
/* 475 */     if (Collections.allocateIterators) return new Values<>(this); 
/* 476 */     if (this.values1 == null) {
/* 477 */       this.values1 = new Values<>(this);
/* 478 */       this.values2 = new Values<>(this);
/*     */     } 
/* 480 */     if (!this.values1.valid) {
/* 481 */       this.values1.reset();
/* 482 */       this.values1.valid = true;
/* 483 */       this.values2.valid = false;
/* 484 */       return this.values1;
/*     */     } 
/* 486 */     this.values2.reset();
/* 487 */     this.values2.valid = true;
/* 488 */     this.values1.valid = false;
/* 489 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keys keys() {
/* 497 */     if (Collections.allocateIterators) return new Keys(this); 
/* 498 */     if (this.keys1 == null) {
/* 499 */       this.keys1 = new Keys(this);
/* 500 */       this.keys2 = new Keys(this);
/*     */     } 
/* 502 */     if (!this.keys1.valid) {
/* 503 */       this.keys1.reset();
/* 504 */       this.keys1.valid = true;
/* 505 */       this.keys2.valid = false;
/* 506 */       return this.keys1;
/*     */     } 
/* 508 */     this.keys2.reset();
/* 509 */     this.keys2.valid = true;
/* 510 */     this.keys1.valid = false;
/* 511 */     return this.keys2;
/*     */   }
/*     */   
/*     */   public static class Entry<V> { public int key;
/*     */     @Null
/*     */     public V value;
/*     */     
/*     */     public String toString() {
/* 519 */       return this.key + "=" + this.value;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class MapIterator<V>
/*     */   {
/*     */     private static final int INDEX_ILLEGAL = -2;
/*     */     static final int INDEX_ZERO = -1;
/*     */     public boolean hasNext;
/*     */     final IntMap<V> map;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public MapIterator(IntMap<V> map) {
/* 534 */       this.map = map;
/* 535 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 539 */       this.currentIndex = -2;
/* 540 */       this.nextIndex = -1;
/* 541 */       if (this.map.hasZeroValue) {
/* 542 */         this.hasNext = true;
/*     */       } else {
/* 544 */         findNextIndex();
/*     */       } 
/*     */     }
/*     */     void findNextIndex() {
/* 548 */       int[] keyTable = this.map.keyTable;
/* 549 */       for (int n = keyTable.length; ++this.nextIndex < n;) {
/* 550 */         if (keyTable[this.nextIndex] != 0) {
/* 551 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 555 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 559 */       int i = this.currentIndex;
/* 560 */       if (i == -1 && this.map.hasZeroValue)
/* 561 */       { this.map.hasZeroValue = false;
/* 562 */         this.map.zeroValue = null; }
/* 563 */       else { if (i < 0) {
/* 564 */           throw new IllegalStateException("next must be called before remove.");
/*     */         }
/* 566 */         int[] keyTable = this.map.keyTable;
/* 567 */         V[] valueTable = this.map.valueTable;
/* 568 */         int mask = this.map.mask, next = i + 1 & mask; int key;
/* 569 */         while ((key = keyTable[next]) != 0) {
/* 570 */           int placement = this.map.place(key);
/* 571 */           if ((next - placement & mask) > (i - placement & mask)) {
/* 572 */             keyTable[i] = key;
/* 573 */             valueTable[i] = valueTable[next];
/* 574 */             i = next;
/*     */           } 
/* 576 */           next = next + 1 & mask;
/*     */         } 
/* 578 */         keyTable[i] = 0;
/* 579 */         valueTable[i] = null;
/* 580 */         if (i != this.currentIndex) this.nextIndex--;  }
/*     */       
/* 582 */       this.currentIndex = -2;
/* 583 */       this.map.size--;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Entries<V> extends MapIterator<V> implements Iterable<Entry<V>>, Iterator<Entry<V>> {
/* 588 */     private final IntMap.Entry<V> entry = new IntMap.Entry<>();
/*     */     
/*     */     public Entries(IntMap<V> map) {
/* 591 */       super(map);
/*     */     }
/*     */ 
/*     */     
/*     */     public IntMap.Entry<V> next() {
/* 596 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 597 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 598 */       int[] keyTable = this.map.keyTable;
/* 599 */       if (this.nextIndex == -1) {
/* 600 */         this.entry.key = 0;
/* 601 */         this.entry.value = this.map.zeroValue;
/*     */       } else {
/* 603 */         this.entry.key = keyTable[this.nextIndex];
/* 604 */         this.entry.value = this.map.valueTable[this.nextIndex];
/*     */       } 
/* 606 */       this.currentIndex = this.nextIndex;
/* 607 */       findNextIndex();
/* 608 */       return this.entry;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 612 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 613 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public Iterator<IntMap.Entry<V>> iterator() {
/* 617 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Values<V> extends MapIterator<V> implements Iterable<V>, Iterator<V> {
/*     */     public Values(IntMap<V> map) {
/* 623 */       super(map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 627 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 628 */       return this.hasNext;
/*     */     } @Null
/*     */     public V next() {
/*     */       V value;
/* 632 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 633 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested.");
/*     */       
/* 635 */       if (this.nextIndex == -1) {
/* 636 */         value = this.map.zeroValue;
/*     */       } else {
/* 638 */         value = this.map.valueTable[this.nextIndex];
/* 639 */       }  this.currentIndex = this.nextIndex;
/* 640 */       findNextIndex();
/* 641 */       return value;
/*     */     }
/*     */     
/*     */     public Iterator<V> iterator() {
/* 645 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<V> toArray() {
/* 650 */       Array<V> array = new Array(true, this.map.size);
/* 651 */       while (this.hasNext)
/* 652 */         array.add(next()); 
/* 653 */       return array;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Keys extends MapIterator {
/*     */     public Keys(IntMap<V> map) {
/* 659 */       super(map);
/*     */     }
/*     */     
/*     */     public int next() {
/* 663 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 664 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 665 */       int key = (this.nextIndex == -1) ? 0 : this.map.keyTable[this.nextIndex];
/* 666 */       this.currentIndex = this.nextIndex;
/* 667 */       findNextIndex();
/* 668 */       return key;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray() {
/* 673 */       IntArray array = new IntArray(true, this.map.size);
/* 674 */       while (this.hasNext)
/* 675 */         array.add(next()); 
/* 676 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray(IntArray array) {
/* 681 */       while (this.hasNext)
/* 682 */         array.add(next()); 
/* 683 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\IntMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */