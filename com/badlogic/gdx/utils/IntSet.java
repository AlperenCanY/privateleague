/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.util.Arrays;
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
/*     */ 
/*     */ public class IntSet
/*     */ {
/*     */   public int size;
/*     */   int[] keyTable;
/*     */   boolean hasZeroValue;
/*     */   private final float loadFactor;
/*     */   private int threshold;
/*     */   protected int shift;
/*     */   protected int mask;
/*     */   private transient IntSetIterator iterator1;
/*     */   private transient IntSetIterator iterator2;
/*     */   
/*     */   public IntSet() {
/*  67 */     this(51, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public IntSet(int initialCapacity) {
/*  73 */     this(initialCapacity, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IntSet(int initialCapacity, float loadFactor) {
/*  80 */     if (loadFactor <= 0.0F || loadFactor >= 1.0F)
/*  81 */       throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + loadFactor); 
/*  82 */     this.loadFactor = loadFactor;
/*     */     
/*  84 */     int tableSize = ObjectSet.tableSize(initialCapacity, loadFactor);
/*  85 */     this.threshold = (int)(tableSize * loadFactor);
/*  86 */     this.mask = tableSize - 1;
/*  87 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/*  89 */     this.keyTable = new int[tableSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public IntSet(IntSet set) {
/*  94 */     this((int)(set.keyTable.length * set.loadFactor), set.loadFactor);
/*  95 */     System.arraycopy(set.keyTable, 0, this.keyTable, 0, set.keyTable.length);
/*  96 */     this.size = set.size;
/*  97 */     this.hasZeroValue = set.hasZeroValue;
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
/* 115 */     return (int)(item * -7046029254386353131L >>> this.shift);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int locateKey(int key) {
/* 121 */     int[] keyTable = this.keyTable;
/* 122 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 123 */       int other = keyTable[i];
/* 124 */       if (other == 0) return -(i + 1); 
/* 125 */       if (other == key) return i;
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean add(int key) {
/* 131 */     if (key == 0) {
/* 132 */       if (this.hasZeroValue) return false; 
/* 133 */       this.hasZeroValue = true;
/* 134 */       this.size++;
/* 135 */       return true;
/*     */     } 
/* 137 */     int i = locateKey(key);
/* 138 */     if (i >= 0) return false; 
/* 139 */     i = -(i + 1);
/* 140 */     this.keyTable[i] = key;
/* 141 */     if (++this.size >= this.threshold) resize(this.keyTable.length << 1); 
/* 142 */     return true;
/*     */   }
/*     */   
/*     */   public void addAll(IntArray array) {
/* 146 */     addAll(array.items, 0, array.size);
/*     */   }
/*     */   
/*     */   public void addAll(IntArray array, int offset, int length) {
/* 150 */     if (offset + length > array.size)
/* 151 */       throw new IllegalArgumentException("offset + length must be <= size: " + offset + " + " + length + " <= " + array.size); 
/* 152 */     addAll(array.items, offset, length);
/*     */   }
/*     */   
/*     */   public void addAll(int... array) {
/* 156 */     addAll(array, 0, array.length);
/*     */   }
/*     */   
/*     */   public void addAll(int[] array, int offset, int length) {
/* 160 */     ensureCapacity(length);
/* 161 */     for (int i = offset, n = i + length; i < n; i++)
/* 162 */       add(array[i]); 
/*     */   }
/*     */   
/*     */   public void addAll(IntSet set) {
/* 166 */     ensureCapacity(set.size);
/* 167 */     if (set.hasZeroValue) add(0); 
/* 168 */     int[] keyTable = set.keyTable;
/* 169 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 170 */       int key = keyTable[i];
/* 171 */       if (key != 0) add(key);
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addResize(int key) {
/* 177 */     int[] keyTable = this.keyTable;
/* 178 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 179 */       if (keyTable[i] == 0) {
/* 180 */         keyTable[i] = key;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(int key) {
/* 188 */     if (key == 0) {
/* 189 */       if (!this.hasZeroValue) return false; 
/* 190 */       this.hasZeroValue = false;
/* 191 */       this.size--;
/* 192 */       return true;
/*     */     } 
/*     */     
/* 195 */     int i = locateKey(key);
/* 196 */     if (i < 0) return false; 
/* 197 */     int[] keyTable = this.keyTable;
/* 198 */     int mask = this.mask, next = i + 1 & mask;
/* 199 */     while ((key = keyTable[next]) != 0) {
/* 200 */       int placement = place(key);
/* 201 */       if ((next - placement & mask) > (i - placement & mask)) {
/* 202 */         keyTable[i] = key;
/* 203 */         i = next;
/*     */       } 
/* 205 */       next = next + 1 & mask;
/*     */     } 
/* 207 */     keyTable[i] = 0;
/* 208 */     this.size--;
/* 209 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 214 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 219 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shrink(int maximumCapacity) {
/* 226 */     if (maximumCapacity < 0) throw new IllegalArgumentException("maximumCapacity must be >= 0: " + maximumCapacity); 
/* 227 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 228 */     if (this.keyTable.length > tableSize) resize(tableSize);
/*     */   
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 233 */     int tableSize = ObjectSet.tableSize(maximumCapacity, this.loadFactor);
/* 234 */     if (this.keyTable.length <= tableSize) {
/* 235 */       clear();
/*     */       return;
/*     */     } 
/* 238 */     this.size = 0;
/* 239 */     this.hasZeroValue = false;
/* 240 */     resize(tableSize);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 244 */     if (this.size == 0)
/* 245 */       return;  this.size = 0;
/* 246 */     Arrays.fill(this.keyTable, 0);
/* 247 */     this.hasZeroValue = false;
/*     */   }
/*     */   
/*     */   public boolean contains(int key) {
/* 251 */     if (key == 0) return this.hasZeroValue; 
/* 252 */     return (locateKey(key) >= 0);
/*     */   }
/*     */   
/*     */   public int first() {
/* 256 */     if (this.hasZeroValue) return 0; 
/* 257 */     int[] keyTable = this.keyTable;
/* 258 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 259 */       if (keyTable[i] != 0) return keyTable[i]; 
/* 260 */     }  throw new IllegalStateException("IntSet is empty.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additionalCapacity) {
/* 266 */     int tableSize = ObjectSet.tableSize(this.size + additionalCapacity, this.loadFactor);
/* 267 */     if (this.keyTable.length < tableSize) resize(tableSize); 
/*     */   }
/*     */   
/*     */   private void resize(int newSize) {
/* 271 */     int oldCapacity = this.keyTable.length;
/* 272 */     this.threshold = (int)(newSize * this.loadFactor);
/* 273 */     this.mask = newSize - 1;
/* 274 */     this.shift = Long.numberOfLeadingZeros(this.mask);
/*     */     
/* 276 */     int[] oldKeyTable = this.keyTable;
/*     */     
/* 278 */     this.keyTable = new int[newSize];
/*     */     
/* 280 */     if (this.size > 0)
/* 281 */       for (int i = 0; i < oldCapacity; i++) {
/* 282 */         int key = oldKeyTable[i];
/* 283 */         if (key != 0) addResize(key);
/*     */       
/*     */       }  
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 289 */     int h = this.size;
/* 290 */     int[] keyTable = this.keyTable;
/* 291 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 292 */       int key = keyTable[i];
/* 293 */       if (key != 0) h += key; 
/*     */     } 
/* 295 */     return h;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 299 */     if (!(obj instanceof IntSet)) return false; 
/* 300 */     IntSet other = (IntSet)obj;
/* 301 */     if (other.size != this.size) return false; 
/* 302 */     if (other.hasZeroValue != this.hasZeroValue) return false; 
/* 303 */     int[] keyTable = this.keyTable;
/* 304 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 305 */       if (keyTable[i] != 0 && !other.contains(keyTable[i])) return false; 
/* 306 */     }  return true;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 310 */     if (this.size == 0) return "[]"; 
/* 311 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 312 */     buffer.append('[');
/* 313 */     int[] keyTable = this.keyTable;
/* 314 */     int i = keyTable.length;
/* 315 */     if (this.hasZeroValue) {
/* 316 */       buffer.append("0");
/*     */     } else {
/* 318 */       while (i-- > 0) {
/* 319 */         int key = keyTable[i];
/* 320 */         if (key == 0)
/* 321 */           continue;  buffer.append(key);
/*     */       } 
/*     */     } 
/*     */     
/* 325 */     while (i-- > 0) {
/* 326 */       int key = keyTable[i];
/* 327 */       if (key == 0)
/* 328 */         continue;  buffer.append(", ");
/* 329 */       buffer.append(key);
/*     */     } 
/* 331 */     buffer.append(']');
/* 332 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IntSetIterator iterator() {
/* 340 */     if (Collections.allocateIterators) return new IntSetIterator(this); 
/* 341 */     if (this.iterator1 == null) {
/* 342 */       this.iterator1 = new IntSetIterator(this);
/* 343 */       this.iterator2 = new IntSetIterator(this);
/*     */     } 
/* 345 */     if (!this.iterator1.valid) {
/* 346 */       this.iterator1.reset();
/* 347 */       this.iterator1.valid = true;
/* 348 */       this.iterator2.valid = false;
/* 349 */       return this.iterator1;
/*     */     } 
/* 351 */     this.iterator2.reset();
/* 352 */     this.iterator2.valid = true;
/* 353 */     this.iterator1.valid = false;
/* 354 */     return this.iterator2;
/*     */   }
/*     */   
/*     */   public static IntSet with(int... array) {
/* 358 */     IntSet set = new IntSet();
/* 359 */     set.addAll(array);
/* 360 */     return set;
/*     */   }
/*     */   
/*     */   public static class IntSetIterator {
/*     */     private static final int INDEX_ILLEGAL = -2;
/*     */     private static final int INDEX_ZERO = -1;
/*     */     public boolean hasNext;
/*     */     final IntSet set;
/*     */     int nextIndex;
/*     */     int currentIndex;
/*     */     boolean valid = true;
/*     */     
/*     */     public IntSetIterator(IntSet set) {
/* 373 */       this.set = set;
/* 374 */       reset();
/*     */     }
/*     */     
/*     */     public void reset() {
/* 378 */       this.currentIndex = -2;
/* 379 */       this.nextIndex = -1;
/* 380 */       if (this.set.hasZeroValue) {
/* 381 */         this.hasNext = true;
/*     */       } else {
/* 383 */         findNextIndex();
/*     */       } 
/*     */     }
/*     */     void findNextIndex() {
/* 387 */       int[] keyTable = this.set.keyTable;
/* 388 */       for (int n = keyTable.length; ++this.nextIndex < n;) {
/* 389 */         if (keyTable[this.nextIndex] != 0) {
/* 390 */           this.hasNext = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 394 */       this.hasNext = false;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 398 */       int i = this.currentIndex;
/* 399 */       if (i == -1 && this.set.hasZeroValue)
/* 400 */       { this.set.hasZeroValue = false; }
/* 401 */       else { if (i < 0) {
/* 402 */           throw new IllegalStateException("next must be called before remove.");
/*     */         }
/* 404 */         int[] keyTable = this.set.keyTable;
/* 405 */         int mask = this.set.mask, next = i + 1 & mask; int key;
/* 406 */         while ((key = keyTable[next]) != 0) {
/* 407 */           int placement = this.set.place(key);
/* 408 */           if ((next - placement & mask) > (i - placement & mask)) {
/* 409 */             keyTable[i] = key;
/* 410 */             i = next;
/*     */           } 
/* 412 */           next = next + 1 & mask;
/*     */         } 
/* 414 */         keyTable[i] = 0;
/* 415 */         if (i != this.currentIndex) this.nextIndex--;  }
/*     */       
/* 417 */       this.currentIndex = -2;
/* 418 */       this.set.size--;
/*     */     }
/*     */     
/*     */     public int next() {
/* 422 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 423 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 424 */       int key = (this.nextIndex == -1) ? 0 : this.set.keyTable[this.nextIndex];
/* 425 */       this.currentIndex = this.nextIndex;
/* 426 */       findNextIndex();
/* 427 */       return key;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntArray toArray() {
/* 432 */       IntArray array = new IntArray(true, this.set.size);
/* 433 */       while (this.hasNext)
/* 434 */         array.add(next()); 
/* 435 */       return array;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\IntSet.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */