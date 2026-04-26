/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.MathUtils;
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
/*     */ public class ObjectSet<T>
/*     */   implements Iterable<T>
/*     */ {
/*     */   public int size;
/*     */   T[] keyTable;
/*     */   float loadFactor;
/*     */   int threshold;
/*     */   protected int shift;
/*     */   protected int mask;
/*     */   private transient ObjectSetIterator iterator1;
/*     */   private transient ObjectSetIterator iterator2;
/*     */   
/*     */   public ObjectSet() {
/*  68 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectSet(int initialCapacity) {
/*  74 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectSet(int initialCapacity, float loadFactor) {
/*  81 */     if (loadFactor <= 0.0F || loadFactor >= 1.0F)
/*  82 */       throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor); 
/*  83 */     this.loadFactor = loadFactor;
/*     */     
/*  85 */     int tableSize = tableSize(initialCapacity, loadFactor);
/*  86 */     this.threshold = (int)(tableSize * loadFactor);
/*  87 */     this.mask = tableSize - 1;
/*  88 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/*  90 */     this.keyTable = (T[])new Object[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public ObjectSet(ObjectSet<? extends T> set) {
/*  95 */     this((int)(set.keyTable.length * set.loadFactor), set.loadFactor);
/*  96 */     System.arraycopy(set.keyTable, 0, this.keyTable, 0, set.keyTable.length);
/*  97 */     this.size = set.size;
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
/*     */   protected int place(T item) {
/* 115 */     return (int)(item.hashCode() * -7046029254386353131L >>> this.shift);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   int locateKey(T key) {
/* 121 */     if (key == null) throw new IllegalArgumentException("key cannot be null."); 
/* 122 */     T[] keyTable = this.keyTable;
/* 123 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 124 */       T other = keyTable[i];
/* 125 */       if (other == null) return -(i + 1); 
/* 126 */       if (other.equals(key)) return i;
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean add(T key) {
/* 133 */     int i = locateKey(key);
/* 134 */     if (i >= 0) return false; 
/* 135 */     i = -(i + 1);
/* 136 */     this.keyTable[i] = key;
/* 137 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 138 */     return true;
/*     */   }
/*     */   
/*     */   public void addAll(Array<? extends T> array) {
/* 142 */     addAll(array.items, 0, array.size);
/*     */   }
/*     */   
/*     */   public void addAll(Array<? extends T> array, int offset, int length) {
/* 146 */     if (offset + length > array.size)
/* 147 */       throw new IllegalArgumentException("offset + length must be <= size: " + offset + " + " + length + " <= " + array.size); 
/* 148 */     addAll(array.items, offset, length);
/*     */   }
/*     */   
/*     */   public boolean addAll(T... array) {
/* 152 */     return addAll(array, 0, array.length);
/*     */   }
/*     */   
/*     */   public boolean addAll(T[] array, int offset, int length) {
/* 156 */     ensureCapacity(length);
/* 157 */     int oldSize = this.size;
/* 158 */     for (int i = offset, n = i + length; i < n; i++)
/* 159 */       add(array[i]); 
/* 160 */     return (oldSize != this.size);
/*     */   }
/*     */   
/*     */   public void addAll(ObjectSet<T> set) {
/* 164 */     ensureCapacity(set.size);
/* 165 */     T[] keyTable = set.keyTable;
/* 166 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 167 */       T key = keyTable[i];
/* 168 */       if (key != null) add(key);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addResize(T key) {
/* 174 */     T[] keyTable = this.keyTable;
/* 175 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 176 */       if (keyTable[i] == null) {
/* 177 */         keyTable[i] = key;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(T key) {
/* 185 */     int i = locateKey(key);
/* 186 */     if (i < 0) return false; 
/* 187 */     T[] keyTable = this.keyTable;
/* 188 */     int mask = this.mask, next = i + 1 & mask;
/* 189 */     while ((key = keyTable[next]) != null) {
/* 190 */       int placement = place(key);
/* 191 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 192 */         keyTable[i] = key;
/* 193 */         i = next;
/*     */       } 
/* 195 */       next = next + 1 & mask;
/*     */     } 
/* 197 */     keyTable[i] = null;
/* 198 */     this.size--;
/* 199 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 204 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 209 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink(int maximumCapacity) {
/* 216 */     if (maximumCapacity < 0) throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity); 
/* 217 */     int tableSize = tableSize(maximumCapacity, this.loadFactor);
/* 218 */     if (this.keyTable.length > tableSize) resize(tableSize);
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 225 */     int tableSize = tableSize(maximumCapacity, this.loadFactor);
/* 226 */     if (this.keyTable.length <= tableSize) {
/* 227 */       clear();
/*     */       return;
/*     */     } 
/* 230 */     this.size = 0;
/* 231 */     resize(tableSize);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 237 */     if (this.size == 0)
/* 238 */       return;  this.size = 0;
/* 239 */     Arrays.fill((Object[])this.keyTable, (Object)null);
/*     */   }
/*     */   
/*     */   public boolean contains(T key) {
/* 243 */     return (locateKey(key) >= 0);
/*     */   }
/*     */   @Null
/*     */   public T get(T key) {
/* 247 */     int i = locateKey(key);
/* 248 */     return (i < 0) ? null : this.keyTable[i];
/*     */   }
/*     */   
/*     */   public T first() {
/* 252 */     T[] keyTable = this.keyTable;
/* 253 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 254 */       if (keyTable[i] != null) return keyTable[i]; 
/* 255 */     }  throw new IllegalStateException("ObjectSet is empty.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 261 */     int tableSize = tableSize(this.size + additionalCapacity, this.loadFactor);
/* 262 */     if (this.keyTable.length < tableSize) resize(tableSize); 
/*     */   }
/*     */   
/*     */   private void resize(int newSize) {
/* 266 */     int oldCapacity = this.keyTable.length;
/* 267 */     this.threshold = (int)(newSize * this.loadFactor);
/* 268 */     this.mask = newSize - 1;
/* 269 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/* 270 */     T[] oldKeyTable = this.keyTable;
/*     */     
/* 272 */     this.keyTable = (T[])new Object[newSize];
/*     */     
/* 274 */     if (this.size > 0)
/* 275 */       for (int i = 0; i < oldCapacity; i++) {
/* 276 */         T key = oldKeyTable[i];
/* 277 */         if (key != null) addResize(key);
/*     */       
/*     */       }  
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 283 */     int h = this.size;
/* 284 */     T[] keyTable = this.keyTable;
/* 285 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 286 */       T key = keyTable[i];
/* 287 */       if (key != null) h += key.hashCode(); 
/*     */     } 
/* 289 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 293 */     if (!(obj instanceof ObjectSet)) return false; 
/* 294 */     ObjectSet<T> other = (ObjectSet)obj;
/* 295 */     if (other.size != this.size) return false; 
/* 296 */     T[] keyTable = this.keyTable;
/* 297 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 298 */       if (keyTable[i] != null && !other.contains(keyTable[i])) return false; 
/* 299 */     }  return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 303 */     return '{' + toString(", ") + '}';
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 307 */     if (this.size == 0) return ""; 
/* 308 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 309 */     T[] keyTable = this.keyTable;
/* 310 */     int i = keyTable.length;
/* 311 */     while (i-- > 0) {
/* 312 */       T key = keyTable[i];
/* 313 */       if (key == null)
/* 314 */         continue;  buffer.append((key == this) ? "(this)" : key);
/*     */     } 
/*     */     
/* 317 */     while (i-- > 0) {
/* 318 */       T key = keyTable[i];
/* 319 */       if (key == null)
/* 320 */         continue;  buffer.append(separator);
/* 321 */       buffer.append((key == this) ? "(this)" : key);
/*     */     } 
/* 323 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectSetIterator<T> iterator() {
/* 331 */     if (Collections.allocateIterators) return new ObjectSetIterator<>(this); 
/* 332 */     if (this.iterator1 == null) {
/* 333 */       this.iterator1 = new ObjectSetIterator<>(this);
/* 334 */       this.iterator2 = new ObjectSetIterator<>(this);
/*     */     } 
/* 336 */     if (!this.iterator1.valid) {
/* 337 */       this.iterator1.reset();
/* 338 */       this.iterator1.valid = true;
/* 339 */       this.iterator2.valid = false;
/* 340 */       return this.iterator1;
/*     */     } 
/* 342 */     this.iterator2.reset();
/* 343 */     this.iterator2.valid = true;
/* 344 */     this.iterator1.valid = false;
/* 345 */     return this.iterator2;
/*     */   }
/*     */   
/*     */   public static <T> ObjectSet<T> with(T... array) {
/* 349 */     ObjectSet<T> set = new ObjectSet<>();
/* 350 */     set.addAll(array);
/* 351 */     return set;
/*     */   }
/*     */   
/*     */   static int tableSize(int capacity, float loadFactor) {
/* 355 */     if (capacity < 0) throw new IllegalArgumentException("capacity must be >= 0: " + capacity); 
/* 356 */     int tableSize = MathUtils.nextPowerOfTwo(Math.max(2, (int)Math.ceil((capacity / loadFactor))));
/* 357 */     if (tableSize > 1073741824) throw new IllegalArgumentException("The required capacity is too large: " + capacity); 
/* 358 */     return tableSize;
/*     */   }
/*     */   
/*     */   public static class ObjectSetIterator<K> implements Iterable<K>, Iterator<K> {
/*     */     public boolean hasNext;
/*     */     final ObjectSet<K> set;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public ObjectSetIterator(ObjectSet<K> set) {
/* 369 */       this.set = set;
/* 370 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 374 */       this.currentIndex = -1;
/* 375 */       this.nextIndex = -1;
/* 376 */       findNextIndex();
/*     */     }
/*     */     
/*     */     private void findNextIndex() {
/* 380 */       T[] arrayOfT = this.set.keyTable;
/* 381 */       for (int n = this.set.keyTable.length; ++this.nextIndex < n;) {
/* 382 */         if (arrayOfT[this.nextIndex] != null) {
/* 383 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 387 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 391 */       int i = this.currentIndex;
/* 392 */       if (i < 0) throw new IllegalStateException("next must be called before remove."); 
/* 393 */       T[] arrayOfT = this.set.keyTable;
/* 394 */       int mask = this.set.mask, next = i + 1 & mask;
/*     */       T t;
/* 396 */       while ((t = arrayOfT[next]) != null) {
/* 397 */         int placement = this.set.place((K)t);
/* 398 */         if ((next - placement & mask) > (i - placement & mask)) {
/* 399 */           arrayOfT[i] = t;
/* 400 */           i = next;
/*     */         } 
/* 402 */         next = next + 1 & mask;
/*     */       } 
/* 404 */       arrayOfT[i] = null;
/* 405 */       this.set.size--;
/* 406 */       if (i != this.currentIndex) this.nextIndex--; 
/* 407 */       this.currentIndex = -1;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 411 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 412 */       return this.hasNext;
/*     */     }
/*     */     
/*     */     public K next() {
/* 416 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 417 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 418 */       T t = this.set.keyTable[this.nextIndex];
/* 419 */       this.currentIndex = this.nextIndex;
/* 420 */       findNextIndex();
/* 421 */       return (K)t;
/*     */     }
/*     */     
/*     */     public ObjectSetIterator<K> iterator() {
/* 425 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<K> toArray(Array<K> array) {
/* 430 */       while (this.hasNext)
/* 431 */         array.add(next()); 
/* 432 */       return array;
/*     */     }
/*     */ 
/*     */     
/*     */     public Array<K> toArray() {
/* 437 */       return toArray(new Array<>(true, this.set.size));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\ObjectSet.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */