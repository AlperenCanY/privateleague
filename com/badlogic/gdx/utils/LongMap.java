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
/*     */ public class LongMap<V>
/*     */   implements Iterable<LongMap.Entry<V>>
/*     */ {
/*     */   public int size;
/*     */   long[] keyTable;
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
/*     */   public LongMap() {
/*  74 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LongMap(int initialCapacity) {
/*  80 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LongMap(int initialCapacity, float loadFactor) {
/*  87 */     if (loadFactor <= 0.0F || loadFactor >= 1.0F)
/*  88 */       throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor); 
/*  89 */     this.loadFactor = loadFactor;
/*     */     
/*  91 */     int tableSize = ObjectSet.tableSize(initialCapacity, loadFactor);
/*  92 */     this.threshold = (int)(tableSize * loadFactor);
/*  93 */     this.mask = tableSize - 1;
/*  94 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/*  96 */     this.keyTable = new long[tableSize];
/*  97 */     this.valueTable = (V[])new Object[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public LongMap(LongMap<? extends V> map) {
/* 102 */     this((int)(map.keyTable.length * map.loadFactor), map.loadFactor);
/* 103 */     System.arraycopy(map.keyTable, 0, this.keyTable, 0, map.keyTable.length);
/* 104 */     System.arraycopy(map.valueTable, 0, this.valueTable, 0, map.valueTable.length);
/* 105 */     this.size = map.size;
/* 106 */     this.zeroValue = map.zeroValue;
/* 107 */     this.hasZeroValue = map.hasZeroValue;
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
/*     */   protected int place(long item) {
/* 125 */     return (int)((item ^ item >>> 32L) * -7046029254386353131L >>> this.shift);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int locateKey(long key) {
/* 131 */     long[] keyTable = this.keyTable; int i;
/* 132 */     for (i = place(key);; i = i + 1 & this.mask) {
/* 133 */       long other = keyTable[i];
/* 134 */       if (other == 0L) return -(i + 1); 
/* 135 */       if (other == key) return i; 
/*     */     } 
/*     */   }
/*     */   @Null
/*     */   public V put(long key, @Null V value) {
/* 140 */     if (key == 0L) {
/* 141 */       V oldValue = this.zeroValue;
/* 142 */       this.zeroValue = value;
/* 143 */       if (!this.hasZeroValue) {
/* 144 */         this.hasZeroValue = true;
/* 145 */         this.size++;
/*     */       } 
/* 147 */       return oldValue;
/*     */     } 
/* 149 */     int i = locateKey(key);
/* 150 */     if (i >= 0) {
/* 151 */       V oldValue = this.valueTable[i];
/* 152 */       this.valueTable[i] = value;
/* 153 */       return oldValue;
/*     */     } 
/* 155 */     i = -(i + 1);
/* 156 */     this.keyTable[i] = key;
/* 157 */     this.valueTable[i] = value;
/* 158 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 159 */     return null;
/*     */   }
/*     */   
/*     */   public void putAll(LongMap<? extends V> map) {
/* 163 */     ensureCapacity(map.size);
/* 164 */     if (map.hasZeroValue) put(0L, map.zeroValue); 
/* 165 */     long[] keyTable = map.keyTable;
/* 166 */     V[] valueTable = map.valueTable;
/* 167 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 168 */       long key = keyTable[i];
/* 169 */       if (key != 0L) put(key, valueTable[i]);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void putResize(long key, @Null V value) {
/* 175 */     long[] keyTable = this.keyTable; int i;
/* 176 */     for (i = place(key);; i = i + 1 & this.mask) {
/* 177 */       if (keyTable[i] == 0L) {
/* 178 */         keyTable[i] = key;
/* 179 */         this.valueTable[i] = value;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   @Null
/*     */   public V get(long key) {
/* 186 */     if (key == 0L) return this.hasZeroValue ? this.zeroValue : null; 
/* 187 */     int i = locateKey(key);
/* 188 */     return (i >= 0) ? this.valueTable[i] : null;
/*     */   }
/*     */   
/*     */   public V get(long key, @Null V defaultValue) {
/* 192 */     if (key == 0L) return this.hasZeroValue ? this.zeroValue : defaultValue; 
/* 193 */     int i = locateKey(key);
/* 194 */     return (i >= 0) ? this.valueTable[i] : defaultValue;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public V remove(long key) {
/* 199 */     if (key == 0L) {
/* 200 */       if (!this.hasZeroValue) return null; 
/* 201 */       this.hasZeroValue = false;
/* 202 */       V v = this.zeroValue;
/* 203 */       this.zeroValue = null;
/* 204 */       this.size--;
/* 205 */       return v;
/*     */     } 
/*     */     
/* 208 */     int i = locateKey(key);
/* 209 */     if (i < 0) return null; 
/* 210 */     long[] keyTable = this.keyTable;
/* 211 */     V[] valueTable = this.valueTable;
/* 212 */     V oldValue = valueTable[i];
/* 213 */     int mask = this.mask, next = i + 1 & mask;
/* 214 */     while ((key = keyTable[next]) != 0L) {
/* 215 */       int placement = place(key);
/* 216 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 217 */         keyTable[i] = key;
/* 218 */         valueTable[i] = valueTable[next];
/* 219 */         i = next;
/*     */       } 
/* 221 */       next = next + 1 & mask;
/*     */     } 
/* 223 */     keyTable[i] = 0L;
/* 224 */     valueTable[i] = null;
/* 225 */     this.size--;
/* 226 */     return oldValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 231 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 236 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink(int maximumCapacity) {
/* 243 */     if (maximumCapacity < 0) throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity); 
/* 244 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 245 */     if (this.keyTable.length > tableSize) resize(tableSize);
/*     */   
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 250 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 251 */     if (this.keyTable.length <= tableSize) {
/* 252 */       clear();
/*     */       return;
/*     */     } 
/* 255 */     this.size = 0;
/* 256 */     this.hasZeroValue = false;
/* 257 */     this.zeroValue = null;
/* 258 */     resize(tableSize);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 262 */     if (this.size == 0)
/* 263 */       return;  this.size = 0;
/* 264 */     Arrays.fill(this.keyTable, 0L);
/* 265 */     Arrays.fill((Object[])this.valueTable, (Object)null);
/* 266 */     this.zeroValue = null;
/* 267 */     this.hasZeroValue = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(@Null Object value, boolean identity) {
/* 275 */     V[] valueTable = this.valueTable;
/* 276 */     if (value == null)
/* 277 */     { if (this.hasZeroValue && this.zeroValue == null) return true; 
/* 278 */       long[] keyTable = this.keyTable;
/* 279 */       for (int i = valueTable.length - 1; i >= 0; i--)
/* 280 */       { if (keyTable[i] != 0L && valueTable[i] == null) return true;  }  }
/* 281 */     else if (identity)
/* 282 */     { if (value == this.zeroValue) return true; 
/* 283 */       for (int i = valueTable.length - 1; i >= 0; i--) {
/* 284 */         if (valueTable[i] == value) return true; 
/*     */       }  }
/* 286 */     else { if (this.hasZeroValue && value.equals(this.zeroValue)) return true; 
/* 287 */       for (int i = valueTable.length - 1; i >= 0; i--) {
/* 288 */         if (value.equals(valueTable[i])) return true; 
/*     */       }  }
/* 290 */      return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsKey(long key) {
/* 295 */     if (key == 0L) return this.hasZeroValue; 
/* 296 */     return (locateKey(key) >= 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long findKey(@Null Object value, boolean identity, long notFound) {
/* 304 */     V[] valueTable = this.valueTable;
/* 305 */     if (value == null)
/* 306 */     { if (this.hasZeroValue && this.zeroValue == null) return 0L; 
/* 307 */       long[] keyTable = this.keyTable;
/* 308 */       for (int i = valueTable.length - 1; i >= 0; i--)
/* 309 */       { if (keyTable[i] != 0L && valueTable[i] == null) return keyTable[i];  }  }
/* 310 */     else if (identity)
/* 311 */     { if (value == this.zeroValue) return 0L; 
/* 312 */       for (int i = valueTable.length - 1; i >= 0; i--) {
/* 313 */         if (valueTable[i] == value) return this.keyTable[i]; 
/*     */       }  }
/* 315 */     else { if (this.hasZeroValue && value.equals(this.zeroValue)) return 0L; 
/* 316 */       for (int i = valueTable.length - 1; i >= 0; i--) {
/* 317 */         if (value.equals(valueTable[i])) return this.keyTable[i]; 
/*     */       }  }
/* 319 */      return notFound;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 325 */     int tableSize = ObjectSet.tableSize(this.size + additionalCapacity, this.loadFactor);
/* 326 */     if (this.keyTable.length < tableSize) resize(tableSize); 
/*     */   }
/*     */   
/*     */   private void resize(int newSize) {
/* 330 */     int oldCapacity = this.keyTable.length;
/* 331 */     this.threshold = (int)(newSize * this.loadFactor);
/* 332 */     this.mask = newSize - 1;
/* 333 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/* 335 */     long[] oldKeyTable = this.keyTable;
/* 336 */     V[] oldValueTable = this.valueTable;
/*     */     
/* 338 */     this.keyTable = new long[newSize];
/* 339 */     this.valueTable = (V[])new Object[newSize];
/*     */     
/* 341 */     if (this.size > 0)
/* 342 */       for (int i = 0; i < oldCapacity; i++) {
/* 343 */         long key = oldKeyTable[i];
/* 344 */         if (key != 0L) putResize(key, oldValueTable[i]);
/*     */       
/*     */       }  
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 350 */     int h = this.size;
/* 351 */     if (this.hasZeroValue && this.zeroValue != null) h += this.zeroValue.hashCode(); 
/* 352 */     long[] keyTable = this.keyTable;
/* 353 */     V[] valueTable = this.valueTable;
/* 354 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 355 */       long key = keyTable[i];
/* 356 */       if (key != 0L) {
/* 357 */         h = (int)(h + key * 31L);
/* 358 */         V value = valueTable[i];
/* 359 */         if (value != null) h += value.hashCode(); 
/*     */       } 
/*     */     } 
/* 362 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 366 */     if (obj == this) return true; 
/* 367 */     if (!(obj instanceof LongMap)) return false; 
/* 368 */     LongMap<Object> other = (LongMap)obj;
/* 369 */     if (other.size != this.size) return false; 
/* 370 */     if (other.hasZeroValue != this.hasZeroValue) return false; 
/* 371 */     if (this.hasZeroValue) {
/* 372 */       if (other.zeroValue == null)
/* 373 */       { if (this.zeroValue != null) return false;
/*     */          }
/* 375 */       else if (!other.zeroValue.equals(this.zeroValue)) { return false; }
/*     */     
/*     */     }
/* 378 */     long[] keyTable = this.keyTable;
/* 379 */     V[] valueTable = this.valueTable;
/* 380 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 381 */       long key = keyTable[i];
/* 382 */       if (key != 0L) {
/* 383 */         V value = valueTable[i];
/* 384 */         if (value == null)
/* 385 */         { if (other.get(key, ObjectMap.dummy) != null) return false;
/*     */            }
/* 387 */         else if (!value.equals(other.get(key))) { return false; }
/*     */       
/*     */       } 
/*     */     } 
/* 391 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equalsIdentity(@Null Object obj) {
/* 396 */     if (obj == this) return true; 
/* 397 */     if (!(obj instanceof LongMap)) return false; 
/* 398 */     LongMap<V> other = (LongMap)obj;
/* 399 */     if (other.size != this.size) return false; 
/* 400 */     if (other.hasZeroValue != this.hasZeroValue) return false; 
/* 401 */     if (this.hasZeroValue && this.zeroValue != other.zeroValue) return false; 
/* 402 */     long[] keyTable = this.keyTable;
/* 403 */     V[] valueTable = this.valueTable;
/* 404 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 405 */       long key = keyTable[i];
/* 406 */       if (key != 0L && valueTable[i] != other.get(key, (V)ObjectMap.dummy)) return false; 
/*     */     } 
/* 408 */     return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 412 */     if (this.size == 0) return "[]"; 
/* 413 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 414 */     buffer.append('[');
/* 415 */     long[] keyTable = this.keyTable;
/* 416 */     V[] valueTable = this.valueTable;
/* 417 */     int i = keyTable.length;
/* 418 */     if (this.hasZeroValue) {
/* 419 */       buffer.append("0=");
/* 420 */       buffer.append(this.zeroValue);
/*     */     } else {
/* 422 */       while (i-- > 0) {
/* 423 */         long key = keyTable[i];
/* 424 */         if (key == 0L)
/* 425 */           continue;  buffer.append(key);
/* 426 */         buffer.append('=');
/* 427 */         buffer.append(valueTable[i]);
/*     */       } 
/*     */     } 
/*     */     
/* 431 */     while (i-- > 0) {
/* 432 */       long key = keyTable[i];
/* 433 */       if (key == 0L)
/* 434 */         continue;  buffer.append(", ");
/* 435 */       buffer.append(key);
/* 436 */       buffer.append('=');
/* 437 */       buffer.append(valueTable[i]);
/*     */     } 
/* 439 */     buffer.append(']');
/* 440 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public Iterator<Entry<V>> iterator() {
/* 444 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entries<V> entries() {
/* 452 */     if (Collections.allocateIterators) return new Entries<>(this); 
/* 453 */     if (this.entries1 == null) {
/* 454 */       this.entries1 = new Entries(this);
/* 455 */       this.entries2 = new Entries(this);
/*     */     } 
/* 457 */     if (!this.entries1.valid) {
/* 458 */       this.entries1.reset();
/* 459 */       this.entries1.valid = true;
/* 460 */       this.entries2.valid = false;
/* 461 */       return this.entries1;
/*     */     } 
/* 463 */     this.entries2.reset();
/* 464 */     this.entries2.valid = true;
/* 465 */     this.entries1.valid = false;
/* 466 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Values<V> values() {
/* 474 */     if (Collections.allocateIterators) return new Values<>(this); 
/* 475 */     if (this.values1 == null) {
/* 476 */       this.values1 = new Values<>(this);
/* 477 */       this.values2 = new Values<>(this);
/*     */     } 
/* 479 */     if (!this.values1.valid) {
/* 480 */       this.values1.reset();
/* 481 */       this.values1.valid = true;
/* 482 */       this.values2.valid = false;
/* 483 */       return this.values1;
/*     */     } 
/* 485 */     this.values2.reset();
/* 486 */     this.values2.valid = true;
/* 487 */     this.values1.valid = false;
/* 488 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keys keys() {
/* 496 */     if (Collections.allocateIterators) return new Keys(this); 
/* 497 */     if (this.keys1 == null) {
/* 498 */       this.keys1 = new Keys(this);
/* 499 */       this.keys2 = new Keys(this);
/*     */     } 
/* 501 */     if (!this.keys1.valid) {
/* 502 */       this.keys1.reset();
/* 503 */       this.keys1.valid = true;
/* 504 */       this.keys2.valid = false;
/* 505 */       return this.keys1;
/*     */     } 
/* 507 */     this.keys2.reset();
/* 508 */     this.keys2.valid = true;
/* 509 */     this.keys1.valid = false;
/* 510 */     return this.keys2;
/*     */   }
/*     */   
/*     */   public static class Entry<V> { public long key;
/*     */     @Null
/*     */     public V value;
/*     */     
/*     */     public String toString() {
/* 518 */       return this.key + "=" + this.value;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class MapIterator<V>
/*     */   {
/*     */     private static final int INDEX_ILLEGAL = -2;
/*     */     static final int INDEX_ZERO = -1;
/*     */     public boolean hasNext;
/*     */     final LongMap<V> map;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public MapIterator(LongMap<V> map) {
/* 533 */       this.map = map;
/* 534 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 538 */       this.currentIndex = -2;
/* 539 */       this.nextIndex = -1;
/* 540 */       if (this.map.hasZeroValue) {
/* 541 */         this.hasNext = true;
/*     */       } else {
/* 543 */         findNextIndex();
/*     */       } 
/*     */     }
/*     */     void findNextIndex() {
/* 547 */       long[] keyTable = this.map.keyTable;
/* 548 */       for (int n = keyTable.length; ++this.nextIndex < n;) {
/* 549 */         if (keyTable[this.nextIndex] != 0L) {
/* 550 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 554 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 558 */       int i = this.currentIndex;
/* 559 */       if (i == -1 && this.map.hasZeroValue)
/* 560 */       { this.map.hasZeroValue = false;
/* 561 */         this.map.zeroValue = null; }
/* 562 */       else { if (i < 0) {
/* 563 */           throw new IllegalStateException("next must be called before remove.");
/*     */         }
/* 565 */         long[] keyTable = this.map.keyTable;
/* 566 */         V[] valueTable = this.map.valueTable;
/* 567 */         int mask = this.map.mask, next = i + 1 & mask;
/*     */         long key;
/* 569 */         while ((key = keyTable[next]) != 0L) {
/* 570 */           int placement = this.map.place(key);
/* 571 */           if ((next - placement & mask) > (i - placement & mask)) {
/* 572 */             keyTable[i] = key;
/* 573 */             valueTable[i] = valueTable[next];
/* 574 */             i = next;
/*     */           } 
/* 576 */           next = next + 1 & mask;
/*     */         } 
/* 578 */         keyTable[i] = 0L;
/* 579 */         valueTable[i] = null;
/* 580 */         if (i != this.currentIndex) this.nextIndex--;  }
/*     */       
/* 582 */       this.currentIndex = -2;
/* 583 */       this.map.size--;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Entries<V> extends MapIterator<V> implements Iterable<Entry<V>>, Iterator<Entry<V>> {
/* 588 */     private final LongMap.Entry<V> entry = new LongMap.Entry<>();
/*     */     
/*     */     public Entries(LongMap<V> map) {
/* 591 */       super(map);
/*     */     }
/*     */ 
/*     */     
/*     */     public LongMap.Entry<V> next() {
/* 596 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 597 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 598 */       long[] keyTable = this.map.keyTable;
/* 599 */       if (this.nextIndex == -1) {
/* 600 */         this.entry.key = 0L;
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
/*     */     public Iterator<LongMap.Entry<V>> iterator() {
/* 617 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Values<V> extends MapIterator<V> implements Iterable<V>, Iterator<V> {
/*     */     public Values(LongMap<V> map) {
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
/*     */     public Keys(LongMap<V> map) {
/* 659 */       super(map);
/*     */     }
/*     */     
/*     */     public long next() {
/* 663 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 664 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 665 */       long key = (this.nextIndex == -1) ? 0L : this.map.keyTable[this.nextIndex];
/* 666 */       this.currentIndex = this.nextIndex;
/* 667 */       findNextIndex();
/* 668 */       return key;
/*     */     }
/*     */ 
/*     */     
/*     */     public LongArray toArray() {
/* 673 */       LongArray array = new LongArray(true, this.map.size);
/* 674 */       while (this.hasNext)
/* 675 */         array.add(next()); 
/* 676 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public LongArray toArray(LongArray array) {
/* 681 */       while (this.hasNext)
/* 682 */         array.add(next()); 
/* 683 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\LongMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */