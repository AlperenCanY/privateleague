/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.reflect.ArrayReflection;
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
/*     */ public class ArrayMap<K, V>
/*     */   implements Iterable<ObjectMap.Entry<K, V>>
/*     */ {
/*     */   public K[] keys;
/*     */   public V[] values;
/*     */   public int size;
/*     */   public boolean ordered;
/*     */   private transient Entries entries1;
/*     */   private transient Entries entries2;
/*     */   private transient Values values1;
/*     */   private transient Values values2;
/*     */   private transient Keys keys1;
/*     */   private transient Keys keys2;
/*     */   
/*     */   public ArrayMap() {
/*  45 */     this(true, 16);
/*     */   }
/*     */ 
/*     */   
/*     */   public ArrayMap(int capacity) {
/*  50 */     this(true, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayMap(boolean ordered, int capacity) {
/*  57 */     this.ordered = ordered;
/*  58 */     this.keys = (K[])new Object[capacity];
/*  59 */     this.values = (V[])new Object[capacity];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayMap(boolean ordered, int capacity, Class keyArrayType, Class valueArrayType) {
/*  67 */     this.ordered = ordered;
/*  68 */     this.keys = (K[])ArrayReflection.newInstance(keyArrayType, capacity);
/*  69 */     this.values = (V[])ArrayReflection.newInstance(valueArrayType, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   public ArrayMap(Class keyArrayType, Class valueArrayType) {
/*  74 */     this(false, 16, keyArrayType, valueArrayType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayMap(ArrayMap array) {
/*  81 */     this(array.ordered, array.size, array.keys.getClass().getComponentType(), array.values.getClass().getComponentType());
/*  82 */     this.size = array.size;
/*  83 */     System.arraycopy(array.keys, 0, this.keys, 0, this.size);
/*  84 */     System.arraycopy(array.values, 0, this.values, 0, this.size);
/*     */   }
/*     */   
/*     */   public int put(K key, V value) {
/*  88 */     int index = indexOfKey(key);
/*  89 */     if (index == -1) {
/*  90 */       if (this.size == this.keys.length) resize(Math.max(8, (int)(this.size * 1.75F))); 
/*  91 */       index = this.size++;
/*     */     } 
/*  93 */     this.keys[index] = key;
/*  94 */     this.values[index] = value;
/*  95 */     return index;
/*     */   }
/*     */   
/*     */   public int put(K key, V value, int index) {
/*  99 */     int existingIndex = indexOfKey(key);
/* 100 */     if (existingIndex != -1) {
/* 101 */       removeIndex(existingIndex);
/* 102 */     } else if (this.size == this.keys.length) {
/* 103 */       resize(Math.max(8, (int)(this.size * 1.75F)));
/* 104 */     }  System.arraycopy(this.keys, index, this.keys, index + 1, this.size - index);
/* 105 */     System.arraycopy(this.values, index, this.values, index + 1, this.size - index);
/* 106 */     this.keys[index] = key;
/* 107 */     this.values[index] = value;
/* 108 */     this.size++;
/* 109 */     return index;
/*     */   }
/*     */   
/*     */   public void putAll(ArrayMap<? extends K, ? extends V> map) {
/* 113 */     putAll(map, 0, map.size);
/*     */   }
/*     */   
/*     */   public void putAll(ArrayMap<? extends K, ? extends V> map, int offset, int length) {
/* 117 */     if (offset + length > map.size)
/* 118 */       throw new IllegalArgumentException("offset + length must be <= size: " + offset + " + " + length + " <= " + map.size); 
/* 119 */     int sizeNeeded = this.size + length - offset;
/* 120 */     if (sizeNeeded >= this.keys.length) resize(Math.max(8, (int)(sizeNeeded * 1.75F))); 
/* 121 */     System.arraycopy(map.keys, offset, this.keys, this.size, length);
/* 122 */     System.arraycopy(map.values, offset, this.values, this.size, length);
/* 123 */     this.size += length;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public V get(K key) {
/* 129 */     return get(key, null);
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public V get(K key, @Null V defaultValue) {
/* 135 */     K[] arrayOfK = this.keys;
/* 136 */     int i = this.size - 1;
/* 137 */     if (key == null)
/* 138 */     { for (; i >= 0; i--) {
/* 139 */         if (arrayOfK[i] == key) return this.values[i]; 
/*     */       }  }
/* 141 */     else { for (; i >= 0; i--) {
/* 142 */         if (key.equals(arrayOfK[i])) return this.values[i]; 
/*     */       }  }
/* 144 */      return defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public K getKey(V value, boolean identity) {
/* 151 */     V[] arrayOfV = this.values;
/* 152 */     int i = this.size - 1;
/* 153 */     if (identity || value == null)
/* 154 */     { for (; i >= 0; i--) {
/* 155 */         if (arrayOfV[i] == value) return this.keys[i]; 
/*     */       }  }
/* 157 */     else { for (; i >= 0; i--) {
/* 158 */         if (value.equals(arrayOfV[i])) return this.keys[i]; 
/*     */       }  }
/* 160 */      return null;
/*     */   }
/*     */   
/*     */   public K getKeyAt(int index) {
/* 164 */     if (index >= this.size) throw new IndexOutOfBoundsException(String.valueOf(index)); 
/* 165 */     return this.keys[index];
/*     */   }
/*     */   
/*     */   public V getValueAt(int index) {
/* 169 */     if (index >= this.size) throw new IndexOutOfBoundsException(String.valueOf(index)); 
/* 170 */     return this.values[index];
/*     */   }
/*     */   
/*     */   public K firstKey() {
/* 174 */     if (this.size == 0) throw new IllegalStateException("Map is empty."); 
/* 175 */     return this.keys[0];
/*     */   }
/*     */   
/*     */   public V firstValue() {
/* 179 */     if (this.size == 0) throw new IllegalStateException("Map is empty."); 
/* 180 */     return this.values[0];
/*     */   }
/*     */   
/*     */   public void setKey(int index, K key) {
/* 184 */     if (index >= this.size) throw new IndexOutOfBoundsException(String.valueOf(index)); 
/* 185 */     this.keys[index] = key;
/*     */   }
/*     */   
/*     */   public void setValue(int index, V value) {
/* 189 */     if (index >= this.size) throw new IndexOutOfBoundsException(String.valueOf(index)); 
/* 190 */     this.values[index] = value;
/*     */   }
/*     */   
/*     */   public void insert(int index, K key, V value) {
/* 194 */     if (index > this.size) throw new IndexOutOfBoundsException(String.valueOf(index)); 
/* 195 */     if (this.size == this.keys.length) resize(Math.max(8, (int)(this.size * 1.75F))); 
/* 196 */     if (this.ordered) {
/* 197 */       System.arraycopy(this.keys, index, this.keys, index + 1, this.size - index);
/* 198 */       System.arraycopy(this.values, index, this.values, index + 1, this.size - index);
/*     */     } else {
/* 200 */       this.keys[this.size] = this.keys[index];
/* 201 */       this.values[this.size] = this.values[index];
/*     */     } 
/* 203 */     this.size++;
/* 204 */     this.keys[index] = key;
/* 205 */     this.values[index] = value;
/*     */   }
/*     */   
/*     */   public boolean containsKey(K key) {
/* 209 */     K[] keys = this.keys;
/* 210 */     int i = this.size - 1;
/* 211 */     if (key == null)
/* 212 */     { while (i >= 0) {
/* 213 */         if (keys[i--] == key) return true; 
/*     */       }  }
/* 215 */     else { while (i >= 0) {
/* 216 */         if (key.equals(keys[i--])) return true; 
/*     */       }  }
/* 218 */      return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsValue(V value, boolean identity) {
/* 223 */     V[] values = this.values;
/* 224 */     int i = this.size - 1;
/* 225 */     if (identity || value == null)
/* 226 */     { while (i >= 0) {
/* 227 */         if (values[i--] == value) return true; 
/*     */       }  }
/* 229 */     else { while (i >= 0) {
/* 230 */         if (value.equals(values[i--])) return true; 
/*     */       }  }
/* 232 */      return false;
/*     */   }
/*     */   
/*     */   public int indexOfKey(K key) {
/* 236 */     K[] arrayOfK = this.keys;
/* 237 */     if (key == null)
/* 238 */     { for (int i = 0, n = this.size; i < n; i++) {
/* 239 */         if (arrayOfK[i] == key) return i; 
/*     */       }  }
/* 241 */     else { for (int i = 0, n = this.size; i < n; i++) {
/* 242 */         if (key.equals(arrayOfK[i])) return i; 
/*     */       }  }
/* 244 */      return -1;
/*     */   }
/*     */   
/*     */   public int indexOfValue(V value, boolean identity) {
/* 248 */     V[] arrayOfV = this.values;
/* 249 */     if (identity || value == null)
/* 250 */     { for (int i = 0, n = this.size; i < n; i++) {
/* 251 */         if (arrayOfV[i] == value) return i; 
/*     */       }  }
/* 253 */     else { for (int i = 0, n = this.size; i < n; i++) {
/* 254 */         if (value.equals(arrayOfV[i])) return i; 
/*     */       }  }
/* 256 */      return -1;
/*     */   }
/*     */   @Null
/*     */   public V removeKey(K key) {
/* 260 */     K[] arrayOfK = this.keys;
/* 261 */     if (key == null) {
/* 262 */       for (int i = 0, n = this.size; i < n; i++) {
/* 263 */         if (arrayOfK[i] == key) {
/* 264 */           V value = this.values[i];
/* 265 */           removeIndex(i);
/* 266 */           return value;
/*     */         } 
/*     */       } 
/*     */     } else {
/* 270 */       for (int i = 0, n = this.size; i < n; i++) {
/* 271 */         if (key.equals(arrayOfK[i])) {
/* 272 */           V value = this.values[i];
/* 273 */           removeIndex(i);
/* 274 */           return value;
/*     */         } 
/*     */       } 
/*     */     } 
/* 278 */     return null;
/*     */   }
/*     */   
/*     */   public boolean removeValue(V value, boolean identity) {
/* 282 */     V[] arrayOfV = this.values;
/* 283 */     if (identity || value == null) {
/* 284 */       for (int i = 0, n = this.size; i < n; i++) {
/* 285 */         if (arrayOfV[i] == value) {
/* 286 */           removeIndex(i);
/* 287 */           return true;
/*     */         } 
/*     */       } 
/*     */     } else {
/* 291 */       for (int i = 0, n = this.size; i < n; i++) {
/* 292 */         if (value.equals(arrayOfV[i])) {
/* 293 */           removeIndex(i);
/* 294 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/* 298 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeIndex(int index) {
/* 303 */     if (index >= this.size) throw new IndexOutOfBoundsException(String.valueOf(index)); 
/* 304 */     K[] arrayOfK = this.keys;
/* 305 */     this.size--;
/* 306 */     if (this.ordered) {
/* 307 */       System.arraycopy(arrayOfK, index + 1, arrayOfK, index, this.size - index);
/* 308 */       System.arraycopy(this.values, index + 1, this.values, index, this.size - index);
/*     */     } else {
/* 310 */       arrayOfK[index] = arrayOfK[this.size];
/* 311 */       this.values[index] = this.values[this.size];
/*     */     } 
/* 313 */     arrayOfK[this.size] = null;
/* 314 */     this.values[this.size] = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 319 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 324 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public K peekKey() {
/* 329 */     return this.keys[this.size - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   public V peekValue() {
/* 334 */     return this.values[this.size - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 339 */     if (this.keys.length <= maximumCapacity) {
/* 340 */       clear();
/*     */       return;
/*     */     } 
/* 343 */     this.size = 0;
/* 344 */     resize(maximumCapacity);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 348 */     Arrays.fill((Object[])this.keys, 0, this.size, (Object)null);
/* 349 */     Arrays.fill((Object[])this.values, 0, this.size, (Object)null);
/* 350 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink() {
/* 356 */     if (this.keys.length == this.size)
/* 357 */       return;  resize(this.size);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 363 */     if (additionalCapacity < 0) throw new IllegalArgumentException("additionalCapacity must be >= 0: " + additionalCapacity); 
/* 364 */     int sizeNeeded = this.size + additionalCapacity;
/* 365 */     if (sizeNeeded > this.keys.length) resize(Math.max(Math.max(8, sizeNeeded), (int)(this.size * 1.75F))); 
/*     */   }
/*     */   
/*     */   protected void resize(int newSize) {
/* 369 */     K[] newKeys = (K[])ArrayReflection.newInstance(this.keys.getClass().getComponentType(), newSize);
/* 370 */     System.arraycopy(this.keys, 0, newKeys, 0, Math.min(this.size, newKeys.length));
/* 371 */     this.keys = newKeys;
/*     */     
/* 373 */     V[] newValues = (V[])ArrayReflection.newInstance(this.values.getClass().getComponentType(), newSize);
/* 374 */     System.arraycopy(this.values, 0, newValues, 0, Math.min(this.size, newValues.length));
/* 375 */     this.values = newValues;
/*     */   }
/*     */   
/*     */   public void reverse() {
/* 379 */     for (int i = 0, lastIndex = this.size - 1, n = this.size / 2; i < n; i++) {
/* 380 */       int ii = lastIndex - i;
/* 381 */       K tempKey = this.keys[i];
/* 382 */       this.keys[i] = this.keys[ii];
/* 383 */       this.keys[ii] = tempKey;
/*     */       
/* 385 */       V tempValue = this.values[i];
/* 386 */       this.values[i] = this.values[ii];
/* 387 */       this.values[ii] = tempValue;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void shuffle() {
/* 392 */     for (int i = this.size - 1; i >= 0; i--) {
/* 393 */       int ii = MathUtils.random(i);
/* 394 */       K tempKey = this.keys[i];
/* 395 */       this.keys[i] = this.keys[ii];
/* 396 */       this.keys[ii] = tempKey;
/*     */       
/* 398 */       V tempValue = this.values[i];
/* 399 */       this.values[i] = this.values[ii];
/* 400 */       this.values[ii] = tempValue;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void truncate(int newSize) {
/* 407 */     if (this.size <= newSize)
/* 408 */       return;  for (int i = newSize; i < this.size; i++) {
/* 409 */       this.keys[i] = null;
/* 410 */       this.values[i] = null;
/*     */     } 
/* 412 */     this.size = newSize;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 416 */     K[] keys = this.keys;
/* 417 */     V[] values = this.values;
/* 418 */     int h = 0;
/* 419 */     for (int i = 0, n = this.size; i < n; i++) {
/* 420 */       K key = keys[i];
/* 421 */       V value = values[i];
/* 422 */       if (key != null) h += key.hashCode() * 31; 
/* 423 */       if (value != null) h += value.hashCode(); 
/*     */     } 
/* 425 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 429 */     if (obj == this) return true; 
/* 430 */     if (!(obj instanceof ArrayMap)) return false; 
/* 431 */     ArrayMap<K, Object> other = (ArrayMap)obj;
/* 432 */     if (other.size != this.size) return false; 
/* 433 */     K[] keys = this.keys;
/* 434 */     V[] values = this.values;
/* 435 */     for (int i = 0, n = this.size; i < n; i++) {
/* 436 */       K key = keys[i];
/* 437 */       V value = values[i];
/* 438 */       if (value == null)
/* 439 */       { if (other.get(key, ObjectMap.dummy) != null) return false;
/*     */          }
/* 441 */       else if (!value.equals(other.get(key))) { return false; }
/*     */     
/*     */     } 
/* 444 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equalsIdentity(Object obj) {
/* 449 */     if (obj == this) return true; 
/* 450 */     if (!(obj instanceof ArrayMap)) return false; 
/* 451 */     ArrayMap<K, V> other = (ArrayMap)obj;
/* 452 */     if (other.size != this.size) return false; 
/* 453 */     K[] keys = this.keys;
/* 454 */     V[] values = this.values;
/* 455 */     for (int i = 0, n = this.size; i < n; i++) {
/* 456 */       if (values[i] != other.get(keys[i], (V)ObjectMap.dummy)) return false; 
/* 457 */     }  return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 461 */     if (this.size == 0) return "{}"; 
/* 462 */     K[] keys = this.keys;
/* 463 */     V[] values = this.values;
/* 464 */     StringBuilder buffer = new StringBuilder(32);
/* 465 */     buffer.append('{');
/* 466 */     buffer.append(keys[0]);
/* 467 */     buffer.append('=');
/* 468 */     buffer.append(values[0]);
/* 469 */     for (int i = 1; i < this.size; i++) {
/* 470 */       buffer.append(", ");
/* 471 */       buffer.append(keys[i]);
/* 472 */       buffer.append('=');
/* 473 */       buffer.append(values[i]);
/*     */     } 
/* 475 */     buffer.append('}');
/* 476 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public Iterator<ObjectMap.Entry<K, V>> iterator() {
/* 480 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entries<K, V> entries() {
/* 489 */     if (Collections.allocateIterators) return new Entries<>(this); 
/* 490 */     if (this.entries1 == null) {
/* 491 */       this.entries1 = new Entries<>(this);
/* 492 */       this.entries2 = new Entries<>(this);
/*     */     } 
/* 494 */     if (!this.entries1.valid) {
/* 495 */       this.entries1.index = 0;
/* 496 */       this.entries1.valid = true;
/* 497 */       this.entries2.valid = false;
/* 498 */       return this.entries1;
/*     */     } 
/* 500 */     this.entries2.index = 0;
/* 501 */     this.entries2.valid = true;
/* 502 */     this.entries1.valid = false;
/* 503 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Values<V> values() {
/* 512 */     if (Collections.allocateIterators) return new Values<>((ArrayMap)this); 
/* 513 */     if (this.values1 == null) {
/* 514 */       this.values1 = new Values<>((ArrayMap)this);
/* 515 */       this.values2 = new Values<>((ArrayMap)this);
/*     */     } 
/* 517 */     if (!this.values1.valid) {
/* 518 */       this.values1.index = 0;
/* 519 */       this.values1.valid = true;
/* 520 */       this.values2.valid = false;
/* 521 */       return this.values1;
/*     */     } 
/* 523 */     this.values2.index = 0;
/* 524 */     this.values2.valid = true;
/* 525 */     this.values1.valid = false;
/* 526 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Keys<K> keys() {
/* 535 */     if (Collections.allocateIterators) return new Keys<>((ArrayMap)this); 
/* 536 */     if (this.keys1 == null) {
/* 537 */       this.keys1 = new Keys<>((ArrayMap)this);
/* 538 */       this.keys2 = new Keys<>((ArrayMap)this);
/*     */     } 
/* 540 */     if (!this.keys1.valid) {
/* 541 */       this.keys1.index = 0;
/* 542 */       this.keys1.valid = true;
/* 543 */       this.keys2.valid = false;
/* 544 */       return this.keys1;
/*     */     } 
/* 546 */     this.keys2.index = 0;
/* 547 */     this.keys2.valid = true;
/* 548 */     this.keys1.valid = false;
/* 549 */     return this.keys2;
/*     */   }
/*     */   
/*     */   public static class Entries<K, V> implements Iterable<ObjectMap.Entry<K, V>>, Iterator<ObjectMap.Entry<K, V>> {
/*     */     private final ArrayMap<K, V> map;
/* 554 */     ObjectMap.Entry<K, V> entry = new ObjectMap.Entry<>();
/*     */     int index;
/*     */     boolean valid = true;
/*     */     
/*     */     public Entries(ArrayMap<K, V> map) {
/* 559 */       this.map = map;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 563 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 564 */       return (this.index < this.map.size);
/*     */     }
/*     */     
/*     */     public Iterator<ObjectMap.Entry<K, V>> iterator() {
/* 568 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public ObjectMap.Entry<K, V> next() {
/* 573 */       if (this.index >= this.map.size) throw new NoSuchElementException(String.valueOf(this.index)); 
/* 574 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 575 */       this.entry.key = this.map.keys[this.index];
/* 576 */       this.entry.value = this.map.values[this.index++];
/* 577 */       return this.entry;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 581 */       this.index--;
/* 582 */       this.map.removeIndex(this.index);
/*     */     }
/*     */     
/*     */     public void reset() {
/* 586 */       this.index = 0;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Values<V> implements Iterable<V>, Iterator<V> {
/*     */     private final ArrayMap<Object, V> map;
/*     */     int index;
/*     */     boolean valid = true;
/*     */     
/*     */     public Values(ArrayMap<Object, V> map) {
/* 596 */       this.map = map;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 600 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 601 */       return (this.index < this.map.size);
/*     */     }
/*     */     
/*     */     public Iterator<V> iterator() {
/* 605 */       return this;
/*     */     }
/*     */     
/*     */     public V next() {
/* 609 */       if (this.index >= this.map.size) throw new NoSuchElementException(String.valueOf(this.index)); 
/* 610 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 611 */       return this.map.values[this.index++];
/*     */     }
/*     */     
/*     */     public void remove() {
/* 615 */       this.index--;
/* 616 */       this.map.removeIndex(this.index);
/*     */     }
/*     */     
/*     */     public void reset() {
/* 620 */       this.index = 0;
/*     */     }
/*     */     
/*     */     public Array<V> toArray() {
/* 624 */       return new Array<>(true, this.map.values, this.index, this.map.size - this.index);
/*     */     }
/*     */     
/*     */     public Array<V> toArray(Array<V> array) {
/* 628 */       array.addAll(this.map.values, this.index, this.map.size - this.index);
/* 629 */       return array;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Keys<K> implements Iterable<K>, Iterator<K> {
/*     */     private final ArrayMap<K, Object> map;
/*     */     int index;
/*     */     boolean valid = true;
/*     */     
/*     */     public Keys(ArrayMap<K, Object> map) {
/* 639 */       this.map = map;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 643 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 644 */       return (this.index < this.map.size);
/*     */     }
/*     */     
/*     */     public Iterator<K> iterator() {
/* 648 */       return this;
/*     */     }
/*     */     
/*     */     public K next() {
/* 652 */       if (this.index >= this.map.size) throw new NoSuchElementException(String.valueOf(this.index)); 
/* 653 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 654 */       return this.map.keys[this.index++];
/*     */     }
/*     */     
/*     */     public void remove() {
/* 658 */       this.index--;
/* 659 */       this.map.removeIndex(this.index);
/*     */     }
/*     */     
/*     */     public void reset() {
/* 663 */       this.index = 0;
/*     */     }
/*     */     
/*     */     public Array<K> toArray() {
/* 667 */       return new Array<>(true, this.map.keys, this.index, this.map.size - this.index);
/*     */     }
/*     */     
/*     */     public Array<K> toArray(Array<K> array) {
/* 671 */       array.addAll(this.map.keys, this.index, this.map.size - this.index);
/* 672 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\ArrayMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */