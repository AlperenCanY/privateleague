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
/*     */ public class ObjectMap<K, V>
/*     */   implements Iterable<ObjectMap.Entry<K, V>>
/*     */ {
/*  42 */   static final Object dummy = new Object();
/*     */ 
/*     */   
/*     */   public int size;
/*     */   
/*     */   K[] keyTable;
/*     */   
/*     */   V[] valueTable;
/*     */   
/*     */   float loadFactor;
/*     */   
/*     */   int threshold;
/*     */   
/*     */   protected int shift;
/*     */   
/*     */   protected int mask;
/*     */   
/*     */   transient Entries entries1;
/*     */   
/*     */   transient Entries entries2;
/*     */   
/*     */   transient Values values1;
/*     */   
/*     */   transient Values values2;
/*     */   
/*     */   transient Keys keys1;
/*     */   
/*     */   transient Keys keys2;
/*     */ 
/*     */   
/*     */   public ObjectMap() {
/*  73 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectMap(int initialCapacity) {
/*  79 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectMap(int initialCapacity, float loadFactor) {
/*  86 */     if (loadFactor <= 0.0F || loadFactor >= 1.0F)
/*  87 */       throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor); 
/*  88 */     this.loadFactor = loadFactor;
/*     */     
/*  90 */     int tableSize = ObjectSet.tableSize(initialCapacity, loadFactor);
/*  91 */     this.threshold = (int)(tableSize * loadFactor);
/*  92 */     this.mask = tableSize - 1;
/*  93 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/*  95 */     this.keyTable = (K[])new Object[tableSize];
/*  96 */     this.valueTable = (V[])new Object[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public ObjectMap(ObjectMap<? extends K, ? extends V> map) {
/* 101 */     this((int)(map.keyTable.length * map.loadFactor), map.loadFactor);
/* 102 */     System.arraycopy(map.keyTable, 0, this.keyTable, 0, map.keyTable.length);
/* 103 */     System.arraycopy(map.valueTable, 0, this.valueTable, 0, map.valueTable.length);
/* 104 */     this.size = map.size;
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
/* 122 */     return (int)(item.hashCode() * -7046029254386353131L >>> this.shift);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   int locateKey(K key) {
/* 128 */     if (key == null) throw new IllegalArgumentException("key cannot be null."); 
/* 129 */     K[] keyTable = this.keyTable;
/* 130 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 131 */       K other = keyTable[i];
/* 132 */       if (other == null) return -(i + 1); 
/* 133 */       if (other.equals(key)) return i; 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Null
/*     */   public V put(K key, @Null V value) {
/* 139 */     int i = locateKey(key);
/* 140 */     if (i >= 0) {
/* 141 */       V oldValue = this.valueTable[i];
/* 142 */       this.valueTable[i] = value;
/* 143 */       return oldValue;
/*     */     } 
/* 145 */     i = -(i + 1);
/* 146 */     this.keyTable[i] = key;
/* 147 */     this.valueTable[i] = value;
/* 148 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 149 */     return null;
/*     */   }
/*     */   
/*     */   public void putAll(ObjectMap<? extends K, ? extends V> map) {
/* 153 */     ensureCapacity(map.size);
/* 154 */     K[] keyTable = map.keyTable;
/* 155 */     V[] valueTable = map.valueTable;
/*     */     
/* 157 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 158 */       K key = keyTable[i];
/* 159 */       if (key != null) put(key, valueTable[i]);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void putResize(K key, @Null V value) {
/* 165 */     K[] keyTable = this.keyTable; int i;
/* 166 */     for (i = place(key);; i = i + 1 & this.mask) {
/* 167 */       if (keyTable[i] == null) {
/* 168 */         keyTable[i] = key;
/* 169 */         this.valueTable[i] = value;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Null
/*     */   public <T extends K> V get(T key) {
/* 177 */     int i = locateKey((K)key);
/* 178 */     return (i < 0) ? null : this.valueTable[i];
/*     */   }
/*     */ 
/*     */   
/*     */   public V get(K key, @Null V defaultValue) {
/* 183 */     int i = locateKey(key);
/* 184 */     return (i < 0) ? defaultValue : this.valueTable[i];
/*     */   }
/*     */   
/*     */   @Null
/*     */   public V remove(K key) {
/* 189 */     int i = locateKey(key);
/* 190 */     if (i < 0) return null; 
/* 191 */     K[] keyTable = this.keyTable;
/* 192 */     V[] valueTable = this.valueTable;
/* 193 */     V oldValue = valueTable[i];
/* 194 */     int mask = this.mask, next = i + 1 & mask;
/* 195 */     while ((key = keyTable[next]) != null) {
/* 196 */       int placement = place(key);
/* 197 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 198 */         keyTable[i] = key;
/* 199 */         valueTable[i] = valueTable[next];
/* 200 */         i = next;
/*     */       } 
/* 202 */       next = next + 1 & mask;
/*     */     } 
/* 204 */     keyTable[i] = null;
/* 205 */     valueTable[i] = null;
/* 206 */     this.size--;
/* 207 */     return oldValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 212 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 217 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink(int maximumCapacity) {
/* 224 */     if (maximumCapacity < 0) throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity); 
/* 225 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 226 */     if (this.keyTable.length > tableSize) resize(tableSize);
/*     */   
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 231 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 232 */     if (this.keyTable.length <= tableSize) {
/* 233 */       clear();
/*     */       return;
/*     */     } 
/* 236 */     this.size = 0;
/* 237 */     resize(tableSize);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 241 */     if (this.size == 0)
/* 242 */       return;  this.size = 0;
/* 243 */     Arrays.fill((Object[])this.keyTable, (Object)null);
/* 244 */     Arrays.fill((Object[])this.valueTable, (Object)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(@Null Object value, boolean identity) {
/* 252 */     V[] valueTable = this.valueTable;
/* 253 */     if (value == null)
/* 254 */     { K[] keyTable = this.keyTable;
/* 255 */       for (int i = valueTable.length - 1; i >= 0; i--)
/* 256 */       { if (keyTable[i] != null && valueTable[i] == null) return true;  }  }
/* 257 */     else if (identity)
/* 258 */     { for (int i = valueTable.length - 1; i >= 0; i--) {
/* 259 */         if (valueTable[i] == value) return true; 
/*     */       }  }
/* 261 */     else { for (int i = valueTable.length - 1; i >= 0; i--) {
/* 262 */         if (value.equals(valueTable[i])) return true; 
/*     */       }  }
/* 264 */      return false;
/*     */   }
/*     */   
/*     */   public boolean containsKey(K key) {
/* 268 */     return (locateKey(key) >= 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public K findKey(@Null Object value, boolean identity) {
/* 276 */     V[] valueTable = this.valueTable;
/* 277 */     if (value == null)
/* 278 */     { K[] keyTable = this.keyTable;
/* 279 */       for (int i = valueTable.length - 1; i >= 0; i--)
/* 280 */       { if (keyTable[i] != null && valueTable[i] == null) return keyTable[i];  }  }
/* 281 */     else if (identity)
/* 282 */     { for (int i = valueTable.length - 1; i >= 0; i--) {
/* 283 */         if (valueTable[i] == value) return this.keyTable[i]; 
/*     */       }  }
/* 285 */     else { for (int i = valueTable.length - 1; i >= 0; i--) {
/* 286 */         if (value.equals(valueTable[i])) return this.keyTable[i]; 
/*     */       }  }
/* 288 */      return null;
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
/* 305 */     V[] oldValueTable = this.valueTable;
/*     */     
/* 307 */     this.keyTable = (K[])new Object[newSize];
/* 308 */     this.valueTable = (V[])new Object[newSize];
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
/* 321 */     V[] valueTable = this.valueTable;
/* 322 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 323 */       K key = keyTable[i];
/* 324 */       if (key != null) {
/* 325 */         h += key.hashCode();
/* 326 */         V value = valueTable[i];
/* 327 */         if (value != null) h += value.hashCode(); 
/*     */       } 
/*     */     } 
/* 330 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 334 */     if (obj == this) return true; 
/* 335 */     if (!(obj instanceof ObjectMap)) return false; 
/* 336 */     ObjectMap<K, Object> other = (ObjectMap)obj;
/* 337 */     if (other.size != this.size) return false; 
/* 338 */     K[] keyTable = this.keyTable;
/* 339 */     V[] valueTable = this.valueTable;
/* 340 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 341 */       K key = keyTable[i];
/* 342 */       if (key != null) {
/* 343 */         V value = valueTable[i];
/* 344 */         if (value == null)
/* 345 */         { if (other.get(key, dummy) != null) return false;
/*     */            }
/* 347 */         else if (!value.equals(other.get(key))) { return false; }
/*     */       
/*     */       } 
/*     */     } 
/* 351 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equalsIdentity(@Null Object obj) {
/* 356 */     if (obj == this) return true; 
/* 357 */     if (!(obj instanceof ObjectMap)) return false; 
/* 358 */     ObjectMap<K, V> other = (ObjectMap)obj;
/* 359 */     if (other.size != this.size) return false; 
/* 360 */     K[] keyTable = this.keyTable;
/* 361 */     V[] valueTable = this.valueTable;
/* 362 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 363 */       K key = keyTable[i];
/* 364 */       if (key != null && valueTable[i] != other.get(key, (V)dummy)) return false; 
/*     */     } 
/* 366 */     return true;
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 370 */     return toString(separator, false);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 374 */     return toString(", ", true);
/*     */   }
/*     */   
/*     */   protected String toString(String separator, boolean braces) {
/* 378 */     if (this.size == 0) return braces ? "{}" : ""; 
/* 379 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 380 */     if (braces) buffer.append('{'); 
/* 381 */     K[] keyTable = this.keyTable;
/* 382 */     V[] valueTable = this.valueTable;
/* 383 */     int i = keyTable.length;
/* 384 */     while (i-- > 0) {
/* 385 */       K key = keyTable[i];
/* 386 */       if (key == null)
/* 387 */         continue;  buffer.append((key == this) ? "(this)" : key);
/* 388 */       buffer.append('=');
/* 389 */       V value = valueTable[i];
/* 390 */       buffer.append((value == this) ? "(this)" : value);
/*     */     } 
/*     */     
/* 393 */     while (i-- > 0) {
/* 394 */       K key = keyTable[i];
/* 395 */       if (key == null)
/* 396 */         continue;  buffer.append(separator);
/* 397 */       buffer.append((key == this) ? "(this)" : key);
/* 398 */       buffer.append('=');
/* 399 */       V value = valueTable[i];
/* 400 */       buffer.append((value == this) ? "(this)" : value);
/*     */     } 
/* 402 */     if (braces) buffer.append('}'); 
/* 403 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public Entries<K, V> iterator() {
/* 407 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entries<K, V> entries() {
/* 415 */     if (Collections.allocateIterators) return new Entries<>(this); 
/* 416 */     if (this.entries1 == null) {
/* 417 */       this.entries1 = new Entries<>(this);
/* 418 */       this.entries2 = new Entries<>(this);
/*     */     } 
/* 420 */     if (!this.entries1.valid) {
/* 421 */       this.entries1.reset();
/* 422 */       this.entries1.valid = true;
/* 423 */       this.entries2.valid = false;
/* 424 */       return this.entries1;
/*     */     } 
/* 426 */     this.entries2.reset();
/* 427 */     this.entries2.valid = true;
/* 428 */     this.entries1.valid = false;
/* 429 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Values<V> values() {
/* 437 */     if (Collections.allocateIterators) return new Values<>(this); 
/* 438 */     if (this.values1 == null) {
/* 439 */       this.values1 = new Values<>(this);
/* 440 */       this.values2 = new Values<>(this);
/*     */     } 
/* 442 */     if (!this.values1.valid) {
/* 443 */       this.values1.reset();
/* 444 */       this.values1.valid = true;
/* 445 */       this.values2.valid = false;
/* 446 */       return this.values1;
/*     */     } 
/* 448 */     this.values2.reset();
/* 449 */     this.values2.valid = true;
/* 450 */     this.values1.valid = false;
/* 451 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keys<K> keys() {
/* 459 */     if (Collections.allocateIterators) return new Keys<>(this); 
/* 460 */     if (this.keys1 == null) {
/* 461 */       this.keys1 = new Keys<>(this);
/* 462 */       this.keys2 = new Keys<>(this);
/*     */     } 
/* 464 */     if (!this.keys1.valid) {
/* 465 */       this.keys1.reset();
/* 466 */       this.keys1.valid = true;
/* 467 */       this.keys2.valid = false;
/* 468 */       return this.keys1;
/*     */     } 
/* 470 */     this.keys2.reset();
/* 471 */     this.keys2.valid = true;
/* 472 */     this.keys1.valid = false;
/* 473 */     return this.keys2;
/*     */   }
/*     */   
/*     */   public static class Entry<K, V> { public K key;
/*     */     @Null
/*     */     public V value;
/*     */     
/*     */     public String toString() {
/* 481 */       return (new java.lang.StringBuilder()).append(this.key).append("=").append(this.value).toString();
/*     */     } }
/*     */ 
/*     */   
/*     */   private static abstract class MapIterator<K, V, I> implements Iterable<I>, Iterator<I> {
/*     */     public boolean hasNext;
/*     */     final ObjectMap<K, V> map;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public MapIterator(ObjectMap<K, V> map) {
/* 493 */       this.map = map;
/* 494 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 498 */       this.currentIndex = -1;
/* 499 */       this.nextIndex = -1;
/* 500 */       findNextIndex();
/*     */     }
/*     */     
/*     */     void findNextIndex() {
/* 504 */       K[] keyTable = this.map.keyTable;
/* 505 */       for (int n = keyTable.length; ++this.nextIndex < n;) {
/* 506 */         if (keyTable[this.nextIndex] != null) {
/* 507 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 511 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 515 */       int i = this.currentIndex;
/* 516 */       if (i < 0) throw new IllegalStateException("next must be called before remove."); 
/* 517 */       K[] keyTable = this.map.keyTable;
/* 518 */       V[] valueTable = this.map.valueTable;
/* 519 */       int mask = this.map.mask, next = i + 1 & mask;
/*     */       K key;
/* 521 */       while ((key = keyTable[next]) != null) {
/* 522 */         int placement = this.map.place(key);
/* 523 */         if ((next - placement & mask) > (i - placement & mask)) {
/* 524 */           keyTable[i] = key;
/* 525 */           valueTable[i] = valueTable[next];
/* 526 */           i = next;
/*     */         } 
/* 528 */         next = next + 1 & mask;
/*     */       } 
/* 530 */       keyTable[i] = null;
/* 531 */       valueTable[i] = null;
/* 532 */       this.map.size--;
/* 533 */       if (i != this.currentIndex) this.nextIndex--; 
/* 534 */       this.currentIndex = -1;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Entries<K, V> extends MapIterator<K, V, Entry<K, V>> {
/* 539 */     ObjectMap.Entry<K, V> entry = new ObjectMap.Entry<>();
/*     */     
/*     */     public Entries(ObjectMap<K, V> map) {
/* 542 */       super(map);
/*     */     }
/*     */ 
/*     */     
/*     */     public ObjectMap.Entry<K, V> next() {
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
/*     */     public Entries<K, V> iterator() {
/* 563 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Values<V> extends MapIterator<Object, V, V> {
/*     */     public Values(ObjectMap<?, V> map) {
/* 569 */       super((ObjectMap)map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 573 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 574 */       return this.hasNext;
/*     */     }
/*     */     @Null
/*     */     public V next() {
/* 578 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 579 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 580 */       V value = this.map.valueTable[this.nextIndex];
/* 581 */       this.currentIndex = this.nextIndex;
/* 582 */       findNextIndex();
/* 583 */       return value;
/*     */     }
/*     */     
/*     */     public Values<V> iterator() {
/* 587 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<V> toArray() {
/* 592 */       return toArray(new Array<>(true, this.map.size));
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<V> toArray(Array<V> array) {
/* 597 */       while (this.hasNext)
/* 598 */         array.add(next()); 
/* 599 */       return array;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Keys<K> extends MapIterator<K, Object, K> {
/*     */     public Keys(ObjectMap<K, ?> map) {
/* 605 */       super((ObjectMap)map);
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 609 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 610 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public K next() {
/* 614 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 615 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 616 */       K key = this.map.keyTable[this.nextIndex];
/* 617 */       this.currentIndex = this.nextIndex;
/* 618 */       findNextIndex();
/* 619 */       return key;
/*     */     }
/*     */     
/*     */     public Keys<K> iterator() {
/* 623 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<K> toArray() {
/* 628 */       return toArray(new Array<>(true, this.map.size));
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<K> toArray(Array<K> array) {
/* 633 */       while (this.hasNext)
/* 634 */         array.add(next()); 
/* 635 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\ObjectMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */