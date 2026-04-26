/*     */ package com.badlogic.gdx.utils;
/*     */ 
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
/*     */ public class OrderedMap<K, V>
/*     */   extends ObjectMap<K, V>
/*     */ {
/*     */   final Array<K> keys;
/*     */   
/*     */   public OrderedMap() {
/*  48 */     this.keys = new Array<>();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public OrderedMap(int initialCapacity) {
/*  54 */     super(initialCapacity);
/*  55 */     this.keys = new Array<>(initialCapacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrderedMap(int initialCapacity, float loadFactor) {
/*  62 */     super(initialCapacity, loadFactor);
/*  63 */     this.keys = new Array<>(initialCapacity);
/*     */   }
/*     */ 
/*     */   
/*     */   public OrderedMap(OrderedMap<? extends K, ? extends V> map) {
/*  68 */     super(map);
/*  69 */     this.keys = new Array<>(map.keys);
/*     */   }
/*     */   
/*     */   public V put(K key, V value) {
/*  73 */     int i = locateKey(key);
/*  74 */     if (i >= 0) {
/*  75 */       V oldValue = this.valueTable[i];
/*  76 */       this.valueTable[i] = value;
/*  77 */       return oldValue;
/*     */     } 
/*  79 */     i = -(i + 1);
/*  80 */     this.keyTable[i] = key;
/*  81 */     this.valueTable[i] = value;
/*  82 */     this.keys.add(key);
/*  83 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/*  84 */     return null;
/*     */   }
/*     */   
/*     */   public <T extends K> void putAll(OrderedMap<T, ? extends V> map) {
/*  88 */     ensureCapacity(map.size);
/*  89 */     T[] arrayOfT = map.keys.items;
/*  90 */     for (int i = 0, n = map.keys.size; i < n; i++) {
/*  91 */       T t = arrayOfT[i];
/*  92 */       put((K)t, map.get(t));
/*     */     } 
/*     */   }
/*     */   
/*     */   public V remove(K key) {
/*  97 */     this.keys.removeValue(key, false);
/*  98 */     return super.remove(key);
/*     */   }
/*     */   
/*     */   public V removeIndex(int index) {
/* 102 */     return super.remove(this.keys.removeIndex(index));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean alter(K before, K after) {
/* 113 */     if (containsKey(after)) return false; 
/* 114 */     int index = this.keys.indexOf(before, false);
/* 115 */     if (index == -1) return false; 
/* 116 */     super.put(after, super.remove(before));
/* 117 */     this.keys.set(index, after);
/* 118 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean alterIndex(int index, K after) {
/* 128 */     if (index < 0 || index >= this.size || containsKey(after)) return false; 
/* 129 */     super.put(after, super.remove(this.keys.get(index)));
/* 130 */     this.keys.set(index, after);
/* 131 */     return true;
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 135 */     this.keys.clear();
/* 136 */     super.clear(maximumCapacity);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 140 */     this.keys.clear();
/* 141 */     super.clear();
/*     */   }
/*     */   
/*     */   public Array<K> orderedKeys() {
/* 145 */     return this.keys;
/*     */   }
/*     */   
/*     */   public ObjectMap.Entries<K, V> iterator() {
/* 149 */     return entries();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectMap.Entries<K, V> entries() {
/* 157 */     if (Collections.allocateIterators) return new OrderedMapEntries<>(this); 
/* 158 */     if (this.entries1 == null) {
/* 159 */       this.entries1 = new OrderedMapEntries<>(this);
/* 160 */       this.entries2 = new OrderedMapEntries<>(this);
/*     */     } 
/* 162 */     if (!this.entries1.valid) {
/* 163 */       this.entries1.reset();
/* 164 */       this.entries1.valid = true;
/* 165 */       this.entries2.valid = false;
/* 166 */       return this.entries1;
/*     */     } 
/* 168 */     this.entries2.reset();
/* 169 */     this.entries2.valid = true;
/* 170 */     this.entries1.valid = false;
/* 171 */     return this.entries2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectMap.Values<V> values() {
/* 179 */     if (Collections.allocateIterators) return new OrderedMapValues<>(this); 
/* 180 */     if (this.values1 == null) {
/* 181 */       this.values1 = new OrderedMapValues<>(this);
/* 182 */       this.values2 = new OrderedMapValues<>(this);
/*     */     } 
/* 184 */     if (!this.values1.valid) {
/* 185 */       this.values1.reset();
/* 186 */       this.values1.valid = true;
/* 187 */       this.values2.valid = false;
/* 188 */       return this.values1;
/*     */     } 
/* 190 */     this.values2.reset();
/* 191 */     this.values2.valid = true;
/* 192 */     this.values1.valid = false;
/* 193 */     return this.values2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectMap.Keys<K> keys() {
/* 201 */     if (Collections.allocateIterators) return new OrderedMapKeys<>(this); 
/* 202 */     if (this.keys1 == null) {
/* 203 */       this.keys1 = new OrderedMapKeys<>(this);
/* 204 */       this.keys2 = new OrderedMapKeys<>(this);
/*     */     } 
/* 206 */     if (!this.keys1.valid) {
/* 207 */       this.keys1.reset();
/* 208 */       this.keys1.valid = true;
/* 209 */       this.keys2.valid = false;
/* 210 */       return this.keys1;
/*     */     } 
/* 212 */     this.keys2.reset();
/* 213 */     this.keys2.valid = true;
/* 214 */     this.keys1.valid = false;
/* 215 */     return this.keys2;
/*     */   }
/*     */   
/*     */   protected String toString(String separator, boolean braces) {
/* 219 */     if (this.size == 0) return braces ? "{}" : ""; 
/* 220 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 221 */     if (braces) buffer.append('{'); 
/* 222 */     Array<K> keys = this.keys;
/* 223 */     for (int i = 0, n = keys.size; i < n; i++) {
/* 224 */       K key = keys.get(i);
/* 225 */       if (i > 0) buffer.append(separator); 
/* 226 */       buffer.append((key == this) ? "(this)" : key);
/* 227 */       buffer.append('=');
/* 228 */       V value = get(key);
/* 229 */       buffer.append((value == this) ? "(this)" : value);
/*     */     } 
/* 231 */     if (braces) buffer.append('}'); 
/* 232 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public static class OrderedMapEntries<K, V> extends ObjectMap.Entries<K, V> {
/*     */     private Array<K> keys;
/*     */     
/*     */     public OrderedMapEntries(OrderedMap<K, V> map) {
/* 239 */       super(map);
/* 240 */       this.keys = map.keys;
/*     */     }
/*     */     
/*     */     public void reset() {
/* 244 */       this.currentIndex = -1;
/* 245 */       this.nextIndex = 0;
/* 246 */       this.hasNext = (this.map.size > 0);
/*     */     }
/*     */     
/*     */     public ObjectMap.Entry next() {
/* 250 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 251 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 252 */       this.currentIndex = this.nextIndex;
/* 253 */       this.entry.key = this.keys.get(this.nextIndex);
/* 254 */       this.entry.value = this.map.get(this.entry.key);
/* 255 */       this.nextIndex++;
/* 256 */       this.hasNext = (this.nextIndex < this.map.size);
/* 257 */       return this.entry;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 261 */       if (this.currentIndex < 0) throw new IllegalStateException("next must be called before remove."); 
/* 262 */       this.map.remove(this.entry.key);
/* 263 */       this.nextIndex--;
/* 264 */       this.currentIndex = -1;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class OrderedMapKeys<K> extends ObjectMap.Keys<K> {
/*     */     private Array<K> keys;
/*     */     
/*     */     public OrderedMapKeys(OrderedMap<K, ?> map) {
/* 272 */       super(map);
/* 273 */       this.keys = map.keys;
/*     */     }
/*     */     
/*     */     public void reset() {
/* 277 */       this.currentIndex = -1;
/* 278 */       this.nextIndex = 0;
/* 279 */       this.hasNext = (this.map.size > 0);
/*     */     }
/*     */     
/*     */     public K next() {
/* 283 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 284 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 285 */       K key = this.keys.get(this.nextIndex);
/* 286 */       this.currentIndex = this.nextIndex;
/* 287 */       this.nextIndex++;
/* 288 */       this.hasNext = (this.nextIndex < this.map.size);
/* 289 */       return key;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 293 */       if (this.currentIndex < 0) throw new IllegalStateException("next must be called before remove."); 
/* 294 */       ((OrderedMap)this.map).removeIndex(this.currentIndex);
/* 295 */       this.nextIndex = this.currentIndex;
/* 296 */       this.currentIndex = -1;
/*     */     }
/*     */     
/*     */     public Array<K> toArray(Array<K> array) {
/* 300 */       array.addAll(this.keys, this.nextIndex, this.keys.size - this.nextIndex);
/* 301 */       this.nextIndex = this.keys.size;
/* 302 */       this.hasNext = false;
/* 303 */       return array;
/*     */     }
/*     */     
/*     */     public Array<K> toArray() {
/* 307 */       return toArray(new Array<>(true, this.keys.size - this.nextIndex));
/*     */     }
/*     */   }
/*     */   
/*     */   public static class OrderedMapValues<V> extends ObjectMap.Values<V> {
/*     */     private Array keys;
/*     */     
/*     */     public OrderedMapValues(OrderedMap<?, V> map) {
/* 315 */       super(map);
/* 316 */       this.keys = map.keys;
/*     */     }
/*     */     
/*     */     public void reset() {
/* 320 */       this.currentIndex = -1;
/* 321 */       this.nextIndex = 0;
/* 322 */       this.hasNext = (this.map.size > 0);
/*     */     }
/*     */     
/*     */     public V next() {
/* 326 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 327 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 328 */       V value = this.map.get(this.keys.get(this.nextIndex));
/* 329 */       this.currentIndex = this.nextIndex;
/* 330 */       this.nextIndex++;
/* 331 */       this.hasNext = (this.nextIndex < this.map.size);
/* 332 */       return value;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 336 */       if (this.currentIndex < 0) throw new IllegalStateException("next must be called before remove."); 
/* 337 */       ((OrderedMap)this.map).removeIndex(this.currentIndex);
/* 338 */       this.nextIndex = this.currentIndex;
/* 339 */       this.currentIndex = -1;
/*     */     }
/*     */     
/*     */     public Array<V> toArray(Array<V> array) {
/* 343 */       int n = this.keys.size;
/* 344 */       array.ensureCapacity(n - this.nextIndex);
/* 345 */       T[] arrayOfT = this.keys.items;
/* 346 */       for (int i = this.nextIndex; i < n; i++)
/* 347 */         array.add(this.map.get(arrayOfT[i])); 
/* 348 */       this.currentIndex = n - 1;
/* 349 */       this.nextIndex = n;
/* 350 */       this.hasNext = false;
/* 351 */       return array;
/*     */     }
/*     */     
/*     */     public Array<V> toArray() {
/* 355 */       return toArray(new Array<>(true, this.keys.size - this.nextIndex));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\OrderedMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */