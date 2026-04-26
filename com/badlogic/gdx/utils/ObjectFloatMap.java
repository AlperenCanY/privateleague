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
/*     */ public class ObjectFloatMap<K>
/*     */   implements Iterable<ObjectFloatMap.Entry<K>>
/*     */ {
/*     */   public int size;
/*     */   K[] keyTable;
/*     */   float[] valueTable;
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
/*     */   public ObjectFloatMap() {
/*  71 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectFloatMap(int initialCapacity) {
/*  77 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectFloatMap(int initialCapacity, float loadFactor) {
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
/*  94 */     this.valueTable = new float[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public ObjectFloatMap(ObjectFloatMap<? extends K> map) {
/*  99 */     this((int)Math.floor((map.keyTable.length * map.loadFactor)), map.loadFactor);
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
/*     */   public void put(K key, float value) {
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
/*     */   
/*     */   public float put(K key, float value, float defaultValue) {
/* 150 */     int i = locateKey(key);
/* 151 */     if (i >= 0) {
/* 152 */       float oldValue = this.valueTable[i];
/* 153 */       this.valueTable[i] = value;
/* 154 */       return oldValue;
/*     */     } 
/* 156 */     i = -(i + 1);
/* 157 */     this.keyTable[i] = key;
/* 158 */     this.valueTable[i] = value;
/* 159 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 160 */     return defaultValue;
/*     */   }
/*     */   
/*     */   public void putAll(ObjectFloatMap<? extends K> map) {
/* 164 */     ensureCapacity(map.size);
/* 165 */     K[] keyTable = map.keyTable;
/* 166 */     float[] valueTable = map.valueTable;
/*     */     
/* 168 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 169 */       K key = keyTable[i];
/* 170 */       if (key != null) put(key, valueTable[i]);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void putResize(K key, float value) {
/* 176 */     K[] keyTable = this.keyTable; int i;
/* 177 */     for (i = place(key);; i = i + 1 & this.mask) {
/* 178 */       if (keyTable[i] == null) {
/* 179 */         keyTable[i] = key;
/* 180 */         this.valueTable[i] = value;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float get(K key, float defaultValue) {
/* 189 */     int i = locateKey(key);
/* 190 */     return (i < 0) ? defaultValue : this.valueTable[i];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAndIncrement(K key, float defaultValue, float increment) {
/* 196 */     int i = locateKey(key);
/* 197 */     if (i >= 0) {
/* 198 */       float oldValue = this.valueTable[i];
/* 199 */       this.valueTable[i] = this.valueTable[i] + increment;
/* 200 */       return oldValue;
/*     */     } 
/* 202 */     i = -(i + 1);
/* 203 */     this.keyTable[i] = key;
/* 204 */     this.valueTable[i] = defaultValue + increment;
/* 205 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 206 */     return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float remove(K key, float defaultValue) {
/* 212 */     int i = locateKey(key);
/* 213 */     if (i < 0) return defaultValue; 
/* 214 */     K[] keyTable = this.keyTable;
/* 215 */     float[] valueTable = this.valueTable;
/* 216 */     float oldValue = valueTable[i];
/* 217 */     int mask = this.mask, next = i + 1 & mask;
/* 218 */     while ((key = keyTable[next]) != null) {
/* 219 */       int placement = place(key);
/* 220 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 221 */         keyTable[i] = key;
/* 222 */         valueTable[i] = valueTable[next];
/* 223 */         i = next;
/*     */       } 
/* 225 */       next = next + 1 & mask;
/*     */     } 
/* 227 */     keyTable[i] = null;
/* 228 */     this.size--;
/* 229 */     return oldValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 234 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 239 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink(int maximumCapacity) {
/* 246 */     if (maximumCapacity < 0) throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity); 
/* 247 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 248 */     if (this.keyTable.length > tableSize) resize(tableSize);
/*     */   
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 253 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 254 */     if (this.keyTable.length <= tableSize) {
/* 255 */       clear();
/*     */       return;
/*     */     } 
/* 258 */     this.size = 0;
/* 259 */     resize(tableSize);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 263 */     if (this.size == 0)
/* 264 */       return;  this.size = 0;
/* 265 */     Arrays.fill((Object[])this.keyTable, (Object)null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(float value) {
/* 271 */     K[] keyTable = this.keyTable;
/* 272 */     float[] valueTable = this.valueTable;
/* 273 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 274 */       if (keyTable[i] != null && valueTable[i] == value) return true; 
/* 275 */     }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(float value, float epsilon) {
/* 281 */     K[] keyTable = this.keyTable;
/* 282 */     float[] valueTable = this.valueTable;
/* 283 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 284 */       if (keyTable[i] != null && Math.abs(valueTable[i] - value) <= epsilon) return true; 
/* 285 */     }  return false;
/*     */   }
/*     */   
/*     */   public boolean containsKey(K key) {
/* 289 */     return (locateKey(key) >= 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public K findKey(float value) {
/* 295 */     K[] keyTable = this.keyTable;
/* 296 */     float[] valueTable = this.valueTable;
/* 297 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 298 */       K key = keyTable[i];
/* 299 */       if (key != null && valueTable[i] == value) return key; 
/*     */     } 
/* 301 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public K findKey(float value, float epsilon) {
/* 307 */     K[] keyTable = this.keyTable;
/* 308 */     float[] valueTable = this.valueTable;
/* 309 */     for (int i = valueTable.length - 1; i >= 0; i--) {
/* 310 */       K key = keyTable[i];
/* 311 */       if (key != null && Math.abs(valueTable[i] - value) <= epsilon) return key; 
/*     */     } 
/* 313 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 319 */     int tableSize = ObjectSet.tableSize(this.size + additionalCapacity, this.loadFactor);
/* 320 */     if (this.keyTable.length < tableSize) resize(tableSize); 
/*     */   }
/*     */   
/*     */   final void resize(int newSize) {
/* 324 */     int oldCapacity = this.keyTable.length;
/* 325 */     this.threshold = (int)(newSize * this.loadFactor);
/* 326 */     this.mask = newSize - 1;
/* 327 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/* 329 */     K[] oldKeyTable = this.keyTable;
/* 330 */     float[] oldValueTable = this.valueTable;
/*     */     
/* 332 */     this.keyTable = (K[])new Object[newSize];
/* 333 */     this.valueTable = new float[newSize];
/*     */     
/* 335 */     if (this.size > 0)
/* 336 */       for (int i = 0; i < oldCapacity; i++) {
/* 337 */         K key = oldKeyTable[i];
/* 338 */         if (key != null) putResize(key, oldValueTable[i]);
/*     */       
/*     */       }  
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 344 */     int h = this.size;
/* 345 */     K[] keyTable = this.keyTable;
/* 346 */     float[] valueTable = this.valueTable;
/* 347 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 348 */       K key = keyTable[i];
/* 349 */       if (key != null) h += key.hashCode() + NumberUtils.floatToRawIntBits(valueTable[i]); 
/*     */     } 
/* 351 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 355 */     if (obj == this) return true; 
/* 356 */     if (!(obj instanceof ObjectFloatMap)) return false; 
/* 357 */     ObjectFloatMap<K> other = (ObjectFloatMap)obj;
/* 358 */     if (other.size != this.size) return false; 
/* 359 */     K[] keyTable = this.keyTable;
/* 360 */     float[] valueTable = this.valueTable;
/* 361 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 362 */       K key = keyTable[i];
/* 363 */       if (key != null) {
/* 364 */         float otherValue = other.get(key, 0.0F);
/* 365 */         if (otherValue == 0.0F && !other.containsKey(key)) return false; 
/* 366 */         if (otherValue != valueTable[i]) return false; 
/*     */       } 
/*     */     } 
/* 369 */     return true;
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 373 */     return toString(separator, false);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 377 */     return toString(", ", true);
/*     */   }
/*     */   
/*     */   private String toString(String separator, boolean braces) {
/* 381 */     if (this.size == 0) return braces ? "{}" : ""; 
/* 382 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 383 */     if (braces) buffer.append('{'); 
/* 384 */     K[] keyTable = this.keyTable;
/* 385 */     float[] valueTable = this.valueTable;
/* 386 */     int i = keyTable.length;
/* 387 */     while (i-- > 0) {
/* 388 */       K key = keyTable[i];
/* 389 */       if (key == null)
/* 390 */         continue;  buffer.append(key);
/* 391 */       buffer.append('=');
/* 392 */       buffer.append(valueTable[i]);
/*     */     } 
/*     */     
/* 395 */     while (i-- > 0) {
/* 396 */       K key = keyTable[i];
/* 397 */       if (key == null)
/* 398 */         continue;  buffer.append(separator);
/* 399 */       buffer.append(key);
/* 400 */       buffer.append('=');
/* 401 */       buffer.append(valueTable[i]);
/*     */     } 
/* 403 */     if (braces) buffer.append('}'); 
/* 404 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public Entries<K> iterator() {
/* 408 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entries<K> entries() {
/* 416 */     if (Collections.allocateIterators) return new Entries<>(this); 
/* 417 */     if (this.entries1 == null) {
/* 418 */       this.entries1 = new Entries<>(this);
/* 419 */       this.entries2 = new Entries<>(this);
/*     */     } 
/* 421 */     if (!this.entries1.valid) {
/* 422 */       this.entries1.reset();
/* 423 */       this.entries1.valid = true;
/* 424 */       this.entries2.valid = false;
/* 425 */       return this.entries1;
/*     */     } 
/* 427 */     this.entries2.reset();
/* 428 */     this.entries2.valid = true;
/* 429 */     this.entries1.valid = false;
/* 430 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Values values() {
/* 438 */     if (Collections.allocateIterators) return new Values(this); 
/* 439 */     if (this.values1 == null) {
/* 440 */       this.values1 = new Values(this);
/* 441 */       this.values2 = new Values(this);
/*     */     } 
/* 443 */     if (!this.values1.valid) {
/* 444 */       this.values1.reset();
/* 445 */       this.values1.valid = true;
/* 446 */       this.values2.valid = false;
/* 447 */       return this.values1;
/*     */     } 
/* 449 */     this.values2.reset();
/* 450 */     this.values2.valid = true;
/* 451 */     this.values1.valid = false;
/* 452 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keys<K> keys() {
/* 460 */     if (Collections.allocateIterators) return new Keys<>(this); 
/* 461 */     if (this.keys1 == null) {
/* 462 */       this.keys1 = new Keys<>(this);
/* 463 */       this.keys2 = new Keys<>(this);
/*     */     } 
/* 465 */     if (!this.keys1.valid) {
/* 466 */       this.keys1.reset();
/* 467 */       this.keys1.valid = true;
/* 468 */       this.keys2.valid = false;
/* 469 */       return this.keys1;
/*     */     } 
/* 471 */     this.keys2.reset();
/* 472 */     this.keys2.valid = true;
/* 473 */     this.keys1.valid = false;
/* 474 */     return this.keys2;
/*     */   }
/*     */   
/*     */   public static class Entry<K> {
/*     */     public K key;
/*     */     public float value;
/*     */     
/*     */     public String toString() {
/* 482 */       return (new java.lang.StringBuilder()).append(this.key).append("=").append(this.value).toString();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class MapIterator<K> {
/*     */     public boolean hasNext;
/*     */     final ObjectFloatMap<K> map;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public MapIterator(ObjectFloatMap<K> map) {
/* 494 */       this.map = map;
/* 495 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 499 */       this.currentIndex = -1;
/* 500 */       this.nextIndex = -1;
/* 501 */       findNextIndex();
/*     */     }
/*     */     
/*     */     void findNextIndex() {
/* 505 */       K[] keyTable = this.map.keyTable;
/* 506 */       for (int n = keyTable.length; ++this.nextIndex < n;) {
/* 507 */         if (keyTable[this.nextIndex] != null) {
/* 508 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 512 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 516 */       int i = this.currentIndex;
/* 517 */       if (i < 0) throw new IllegalStateException("next must be called before remove."); 
/* 518 */       K[] keyTable = this.map.keyTable;
/* 519 */       float[] valueTable = this.map.valueTable;
/* 520 */       int mask = this.map.mask, next = i + 1 & mask;
/*     */       K key;
/* 522 */       while ((key = keyTable[next]) != null) {
/* 523 */         int placement = this.map.place(key);
/* 524 */         if ((next - placement & mask) > (i - placement & mask)) {
/* 525 */           keyTable[i] = key;
/* 526 */           valueTable[i] = valueTable[next];
/* 527 */           i = next;
/*     */         } 
/* 529 */         next = next + 1 & mask;
/*     */       } 
/* 531 */       keyTable[i] = null;
/* 532 */       this.map.size--;
/* 533 */       if (i != this.currentIndex) this.nextIndex--; 
/* 534 */       this.currentIndex = -1;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Entries<K> extends MapIterator<K> implements Iterable<Entry<K>>, Iterator<Entry<K>> {
/* 539 */     ObjectFloatMap.Entry<K> entry = new ObjectFloatMap.Entry<>();
/*     */     
/*     */     public Entries(ObjectFloatMap<K> map) {
/* 542 */       super(map);
/*     */     }
/*     */ 
/*     */     
/*     */     public ObjectFloatMap.Entry<K> next() {
/* 547 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 548 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 549 */       K[] keyTable = this.map.keyTable;
/* 550 */       this.entry.key = keyTable[this.nextIndex];
/* 551 */       this.entry.value = this.map.valueTable[this.nextIndex];
/* 552 */       this.currentIndex = this.nextIndex;
/* 553 */       findNextIndex();
/* 554 */       return this.entry;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 558 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 559 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public Entries<K> iterator() {
/* 563 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Values extends MapIterator<Object> {
/*     */     public Values(ObjectFloatMap<?> map) {
/* 569 */       super(map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 573 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 574 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public float next() {
/* 578 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 579 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 580 */       float value = this.map.valueTable[this.nextIndex];
/* 581 */       this.currentIndex = this.nextIndex;
/* 582 */       findNextIndex();
/* 583 */       return value;
/*     */     }
/*     */     
/*     */     public Values iterator() {
/* 587 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public FloatArray toArray() {
/* 592 */       FloatArray array = new FloatArray(true, this.map.size);
/* 593 */       while (this.hasNext)
/* 594 */         array.add(next()); 
/* 595 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public FloatArray toArray(FloatArray array) {
/* 600 */       while (this.hasNext)
/* 601 */         array.add(next()); 
/* 602 */       return array;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Keys<K> extends MapIterator<K> implements Iterable<K>, Iterator<K> {
/*     */     public Keys(ObjectFloatMap<K> map) {
/* 608 */       super(map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 612 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 613 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public K next() {
/* 617 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 618 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 619 */       K key = this.map.keyTable[this.nextIndex];
/* 620 */       this.currentIndex = this.nextIndex;
/* 621 */       findNextIndex();
/* 622 */       return key;
/*     */     }
/*     */     
/*     */     public Keys<K> iterator() {
/* 626 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<K> toArray() {
/* 631 */       return toArray(new Array<>(true, this.map.size));
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<K> toArray(Array<K> array) {
/* 636 */       while (this.hasNext)
/* 637 */         array.add(next()); 
/* 638 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\ObjectFloatMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */