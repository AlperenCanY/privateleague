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
/*     */ public class ObjectLongMap<K>
/*     */   implements Iterable<ObjectLongMap.Entry<K>>
/*     */ {
/*     */   public int size;
/*     */   K[] keyTable;
/*     */   long[] valueTable;
/*     */   float loadFactor;
/*     */   int threshold;
/*     */   protected int shift;
/*     */   protected int mask;
/*     */   transient Entries entries1;
/*     */   transient Entries entries2;
/*     */   transient Values values1;
/*     */   transient Values values2;
/*     */   transient Keys keys1;
/*     */   transient Keys keys2;
/*     */   
/*     */   public ObjectLongMap() {
/*  71 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectLongMap(int initialCapacity) {
/*  77 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectLongMap(int initialCapacity, float loadFactor) {
/*  84 */     if (loadFactor <= 0.0F || loadFactor >= 1.0F)
/*  85 */       throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor); 
/*  86 */     this.loadFactor = loadFactor;
/*     */     
/*  88 */     int tableSize = ObjectSet.tableSize(initialCapacity, loadFactor);
/*  89 */     this.threshold = (int)(tableSize * loadFactor);
/*  90 */     this.mask = tableSize - 1;
/*  91 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/*  93 */     this.keyTable = (K[])new Object[tableSize];
/*  94 */     this.valueTable = new long[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public ObjectLongMap(ObjectLongMap<? extends K> map) {
/*  99 */     this((int)(map.keyTable.length * map.loadFactor), map.loadFactor);
/* 100 */     System.arraycopy(map.keyTable, 0, this.keyTable, 0, map.keyTable.length);
/* 101 */     System.arraycopy(map.valueTable, 0, this.valueTable, 0, map.valueTable.length);
/* 102 */     this.size = map.size;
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
/*     */   protected int place(K item) {
/* 120 */     return (int)(item.hashCode() * -7046029254386353131L >>> this.shift);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   int locateKey(K key) {
/* 126 */     if (key == null) throw new IllegalArgumentException("key cannot be null."); 
/* 127 */     K[] keyTable = this.keyTable;
/* 128 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 129 */       K other = keyTable[i];
/* 130 */       if (other == null) return -(i + 1); 
/* 131 */       if (other.equals(key)) return i; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void put(K key, long value) {
/* 136 */     int i = locateKey(key);
/* 137 */     if (i >= 0) {
/* 138 */       this.valueTable[i] = value;
/*     */       return;
/*     */     } 
/* 141 */     i = -(i + 1);
/* 142 */     this.keyTable[i] = key;
/* 143 */     this.valueTable[i] = value;
/* 144 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1);
/*     */   
/*     */   }
/*     */   
/*     */   public long put(K key, long value, long defaultValue) {
/* 149 */     int i = locateKey(key);
/* 150 */     if (i >= 0) {
/* 151 */       long oldValue = this.valueTable[i];
/* 152 */       this.valueTable[i] = value;
/* 153 */       return oldValue;
/*     */     } 
/* 155 */     i = -(i + 1);
/* 156 */     this.keyTable[i] = key;
/* 157 */     this.valueTable[i] = value;
/* 158 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 159 */     return defaultValue;
/*     */   }
/*     */   
/*     */   public void putAll(ObjectLongMap<? extends K> map) {
/* 163 */     ensureCapacity(map.size);
/* 164 */     K[] keyTable = map.keyTable;
/* 165 */     long[] valueTable = map.valueTable;
/*     */     
/* 167 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 168 */       K key = keyTable[i];
/* 169 */       if (key != null) put(key, valueTable[i]);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void putResize(K key, long value) {
/* 175 */     K[] keyTable = this.keyTable; int i;
/* 176 */     for (i = place(key);; i = i + 1 & this.mask) {
/* 177 */       if (keyTable[i] == null) {
/* 178 */         keyTable[i] = key;
/* 179 */         this.valueTable[i] = value;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public long get(K key, long defaultValue) {
/* 187 */     int i = locateKey(key);
/* 188 */     return (i < 0) ? defaultValue : this.valueTable[i];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getAndIncrement(K key, long defaultValue, long increment) {
/* 194 */     int i = locateKey(key);
/* 195 */     if (i >= 0) {
/* 196 */       long oldValue = this.valueTable[i];
/* 197 */       this.valueTable[i] = this.valueTable[i] + increment;
/* 198 */       return oldValue;
/*     */     } 
/* 200 */     i = -(i + 1);
/* 201 */     this.keyTable[i] = key;
/* 202 */     this.valueTable[i] = defaultValue + increment;
/* 203 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 204 */     return defaultValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public long remove(K key, long defaultValue) {
/* 209 */     int i = locateKey(key);
/* 210 */     if (i < 0) return defaultValue; 
/* 211 */     K[] keyTable = this.keyTable;
/* 212 */     long[] valueTable = this.valueTable;
/* 213 */     long oldValue = valueTable[i];
/* 214 */     int mask = this.mask, next = i + 1 & mask;
/* 215 */     while ((key = keyTable[next]) != null) {
/* 216 */       int placement = place(key);
/* 217 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 218 */         keyTable[i] = key;
/* 219 */         valueTable[i] = valueTable[next];
/* 220 */         i = next;
/*     */       } 
/* 222 */       next = next + 1 & mask;
/*     */     } 
/* 224 */     keyTable[i] = null;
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
/* 256 */     resize(tableSize);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 260 */     if (this.size == 0)
/* 261 */       return;  this.size = 0;
/* 262 */     Arrays.fill((Object[])this.keyTable, (Object)null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(long value) {
/* 268 */     K[] keyTable = this.keyTable;
/* 269 */     long[] valueTable = this.valueTable;
/* 270 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 271 */       if (keyTable[i] != null && valueTable[i] == value) return true; 
/* 272 */     }  return false;
/*     */   }
/*     */   
/*     */   public boolean containsKey(K key) {
/* 276 */     return (locateKey(key) >= 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public K findKey(long value) {
/* 282 */     K[] keyTable = this.keyTable;
/* 283 */     long[] valueTable = this.valueTable;
/* 284 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 285 */       K key = keyTable[i];
/* 286 */       if (key != null && valueTable[i] == value) return key; 
/*     */     } 
/* 288 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 294 */     int tableSize = ObjectSet.tableSize(this.size + additionalCapacity, this.loadFactor);
/* 295 */     if (this.keyTable.length < tableSize) resize(tableSize); 
/*     */   }
/*     */   
/*     */   final void resize(int newSize) {
/* 299 */     int oldCapacity = this.keyTable.length;
/* 300 */     this.threshold = (int)(newSize * this.loadFactor);
/* 301 */     this.mask = newSize - 1;
/* 302 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/* 304 */     K[] oldKeyTable = this.keyTable;
/* 305 */     long[] oldValueTable = this.valueTable;
/*     */     
/* 307 */     this.keyTable = (K[])new Object[newSize];
/* 308 */     this.valueTable = new long[newSize];
/*     */     
/* 310 */     if (this.size > 0)
/* 311 */       for (int i = 0; i < oldCapacity; i++) {
/* 312 */         K key = oldKeyTable[i];
/* 313 */         if (key != null) putResize(key, oldValueTable[i]);
/*     */       
/*     */       }  
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 319 */     int h = this.size;
/* 320 */     K[] keyTable = this.keyTable;
/* 321 */     long[] valueTable = this.valueTable;
/* 322 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 323 */       K key = keyTable[i];
/* 324 */       if (key != null) h = (int)(h + key.hashCode() + valueTable[i]); 
/*     */     } 
/* 326 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 330 */     if (obj == this) return true; 
/* 331 */     if (!(obj instanceof ObjectLongMap)) return false; 
/* 332 */     ObjectLongMap<K> other = (ObjectLongMap)obj;
/* 333 */     if (other.size != this.size) return false; 
/* 334 */     K[] keyTable = this.keyTable;
/* 335 */     long[] valueTable = this.valueTable;
/* 336 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 337 */       K key = keyTable[i];
/* 338 */       if (key != null) {
/* 339 */         long otherValue = other.get(key, 0L);
/* 340 */         if (otherValue == 0L && !other.containsKey(key)) return false; 
/* 341 */         if (otherValue != valueTable[i]) return false; 
/*     */       } 
/*     */     } 
/* 344 */     return true;
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 348 */     return toString(separator, false);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 352 */     return toString(", ", true);
/*     */   }
/*     */   
/*     */   private String toString(String separator, boolean braces) {
/* 356 */     if (this.size == 0) return braces ? "{}" : ""; 
/* 357 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 358 */     if (braces) buffer.append('{'); 
/* 359 */     K[] keyTable = this.keyTable;
/* 360 */     long[] valueTable = this.valueTable;
/* 361 */     int i = keyTable.length;
/* 362 */     while (i-- > 0) {
/* 363 */       K key = keyTable[i];
/* 364 */       if (key == null)
/* 365 */         continue;  buffer.append(key);
/* 366 */       buffer.append('=');
/* 367 */       buffer.append(valueTable[i]);
/*     */     } 
/*     */     
/* 370 */     while (i-- > 0) {
/* 371 */       K key = keyTable[i];
/* 372 */       if (key == null)
/* 373 */         continue;  buffer.append(separator);
/* 374 */       buffer.append(key);
/* 375 */       buffer.append('=');
/* 376 */       buffer.append(valueTable[i]);
/*     */     } 
/* 378 */     if (braces) buffer.append('}'); 
/* 379 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public Entries<K> iterator() {
/* 383 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entries<K> entries() {
/* 391 */     if (Collections.allocateIterators) return new Entries<>(this); 
/* 392 */     if (this.entries1 == null) {
/* 393 */       this.entries1 = new Entries<>(this);
/* 394 */       this.entries2 = new Entries<>(this);
/*     */     } 
/* 396 */     if (!this.entries1.valid) {
/* 397 */       this.entries1.reset();
/* 398 */       this.entries1.valid = true;
/* 399 */       this.entries2.valid = false;
/* 400 */       return this.entries1;
/*     */     } 
/* 402 */     this.entries2.reset();
/* 403 */     this.entries2.valid = true;
/* 404 */     this.entries1.valid = false;
/* 405 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Values values() {
/* 413 */     if (Collections.allocateIterators) return new Values(this); 
/* 414 */     if (this.values1 == null) {
/* 415 */       this.values1 = new Values(this);
/* 416 */       this.values2 = new Values(this);
/*     */     } 
/* 418 */     if (!this.values1.valid) {
/* 419 */       this.values1.reset();
/* 420 */       this.values1.valid = true;
/* 421 */       this.values2.valid = false;
/* 422 */       return this.values1;
/*     */     } 
/* 424 */     this.values2.reset();
/* 425 */     this.values2.valid = true;
/* 426 */     this.values1.valid = false;
/* 427 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keys<K> keys() {
/* 435 */     if (Collections.allocateIterators) return new Keys<>(this); 
/* 436 */     if (this.keys1 == null) {
/* 437 */       this.keys1 = new Keys<>(this);
/* 438 */       this.keys2 = new Keys<>(this);
/*     */     } 
/* 440 */     if (!this.keys1.valid) {
/* 441 */       this.keys1.reset();
/* 442 */       this.keys1.valid = true;
/* 443 */       this.keys2.valid = false;
/* 444 */       return this.keys1;
/*     */     } 
/* 446 */     this.keys2.reset();
/* 447 */     this.keys2.valid = true;
/* 448 */     this.keys1.valid = false;
/* 449 */     return this.keys2;
/*     */   }
/*     */   
/*     */   public static class Entry<K> {
/*     */     public K key;
/*     */     public long value;
/*     */     
/*     */     public String toString() {
/* 457 */       return (new java.lang.StringBuilder()).append(this.key).append("=").append(this.value).toString();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class MapIterator<K> {
/*     */     public boolean hasNext;
/*     */     final ObjectLongMap<K> map;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public MapIterator(ObjectLongMap<K> map) {
/* 469 */       this.map = map;
/* 470 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 474 */       this.currentIndex = -1;
/* 475 */       this.nextIndex = -1;
/* 476 */       findNextIndex();
/*     */     }
/*     */     
/*     */     void findNextIndex() {
/* 480 */       K[] keyTable = this.map.keyTable;
/* 481 */       for (int n = keyTable.length; ++this.nextIndex < n;) {
/* 482 */         if (keyTable[this.nextIndex] != null) {
/* 483 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 487 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 491 */       int i = this.currentIndex;
/* 492 */       if (i < 0) throw new IllegalStateException("next must be called before remove."); 
/* 493 */       K[] keyTable = this.map.keyTable;
/* 494 */       long[] valueTable = this.map.valueTable;
/* 495 */       int mask = this.map.mask, next = i + 1 & mask;
/*     */       K key;
/* 497 */       while ((key = keyTable[next]) != null) {
/* 498 */         int placement = this.map.place(key);
/* 499 */         if ((next - placement & mask) > (i - placement & mask)) {
/* 500 */           keyTable[i] = key;
/* 501 */           valueTable[i] = valueTable[next];
/* 502 */           i = next;
/*     */         } 
/* 504 */         next = next + 1 & mask;
/*     */       } 
/* 506 */       keyTable[i] = null;
/* 507 */       this.map.size--;
/* 508 */       if (i != this.currentIndex) this.nextIndex--; 
/* 509 */       this.currentIndex = -1;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Entries<K> extends MapIterator<K> implements Iterable<Entry<K>>, Iterator<Entry<K>> {
/* 514 */     ObjectLongMap.Entry<K> entry = new ObjectLongMap.Entry<>();
/*     */     
/*     */     public Entries(ObjectLongMap<K> map) {
/* 517 */       super(map);
/*     */     }
/*     */ 
/*     */     
/*     */     public ObjectLongMap.Entry<K> next() {
/* 522 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 523 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 524 */       K[] keyTable = this.map.keyTable;
/* 525 */       this.entry.key = keyTable[this.nextIndex];
/* 526 */       this.entry.value = this.map.valueTable[this.nextIndex];
/* 527 */       this.currentIndex = this.nextIndex;
/* 528 */       findNextIndex();
/* 529 */       return this.entry;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 533 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 534 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public Entries<K> iterator() {
/* 538 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Values extends MapIterator<Object> {
/*     */     public Values(ObjectLongMap<?> map) {
/* 544 */       super(map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 548 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 549 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public long next() {
/* 553 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 554 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 555 */       long value = this.map.valueTable[this.nextIndex];
/* 556 */       this.currentIndex = this.nextIndex;
/* 557 */       findNextIndex();
/* 558 */       return value;
/*     */     }
/*     */     
/*     */     public Values iterator() {
/* 562 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public LongArray toArray() {
/* 567 */       LongArray array = new LongArray(true, this.map.size);
/* 568 */       while (this.hasNext)
/* 569 */         array.add(next()); 
/* 570 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public LongArray toArray(LongArray array) {
/* 575 */       while (this.hasNext)
/* 576 */         array.add(next()); 
/* 577 */       return array;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Keys<K> extends MapIterator<K> implements Iterable<K>, Iterator<K> {
/*     */     public Keys(ObjectLongMap<K> map) {
/* 583 */       super(map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 587 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 588 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public K next() {
/* 592 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 593 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 594 */       K key = this.map.keyTable[this.nextIndex];
/* 595 */       this.currentIndex = this.nextIndex;
/* 596 */       findNextIndex();
/* 597 */       return key;
/*     */     }
/*     */     
/*     */     public Keys<K> iterator() {
/* 601 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<K> toArray() {
/* 606 */       return toArray(new Array<>(true, this.map.size));
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<K> toArray(Array<K> array) {
/* 611 */       while (this.hasNext)
/* 612 */         array.add(next()); 
/* 613 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\ObjectLongMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */