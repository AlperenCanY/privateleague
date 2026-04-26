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
/*     */ public class OrderedSet<T>
/*     */   extends ObjectSet<T>
/*     */ {
/*     */   final Array<T> items;
/*     */   transient OrderedSetIterator iterator1;
/*     */   transient OrderedSetIterator iterator2;
/*     */   
/*     */   public OrderedSet() {
/*  48 */     this.items = new Array<>();
/*     */   }
/*     */   
/*     */   public OrderedSet(int initialCapacity, float loadFactor) {
/*  52 */     super(initialCapacity, loadFactor);
/*  53 */     this.items = new Array<>(initialCapacity);
/*     */   }
/*     */   
/*     */   public OrderedSet(int initialCapacity) {
/*  57 */     super(initialCapacity);
/*  58 */     this.items = new Array<>(initialCapacity);
/*     */   }
/*     */   
/*     */   public OrderedSet(OrderedSet<? extends T> set) {
/*  62 */     super(set);
/*  63 */     this.items = new Array<>(set.items);
/*     */   }
/*     */   
/*     */   public boolean add(T key) {
/*  67 */     if (!super.add(key)) return false; 
/*  68 */     this.items.add(key);
/*  69 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean add(T key, int index) {
/*  75 */     if (!super.add(key)) {
/*  76 */       int oldIndex = this.items.indexOf(key, true);
/*  77 */       if (oldIndex != index) this.items.insert(index, this.items.removeIndex(oldIndex)); 
/*  78 */       return false;
/*     */     } 
/*  80 */     this.items.insert(index, key);
/*  81 */     return true;
/*     */   }
/*     */   
/*     */   public void addAll(OrderedSet<T> set) {
/*  85 */     ensureCapacity(set.size);
/*  86 */     T[] keys = set.items.items;
/*  87 */     for (int i = 0, n = set.items.size; i < n; i++)
/*  88 */       add(keys[i]); 
/*     */   }
/*     */   
/*     */   public boolean remove(T key) {
/*  92 */     if (!super.remove(key)) return false; 
/*  93 */     this.items.removeValue(key, false);
/*  94 */     return true;
/*     */   }
/*     */   
/*     */   public T removeIndex(int index) {
/*  98 */     T key = this.items.removeIndex(index);
/*  99 */     super.remove(key);
/* 100 */     return key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean alter(T before, T after) {
/* 111 */     if (contains(after)) return false; 
/* 112 */     if (!super.remove(before)) return false; 
/* 113 */     super.add(after);
/* 114 */     this.items.set(this.items.indexOf(before, false), after);
/* 115 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean alterIndex(int index, T after) {
/* 125 */     if (index < 0 || index >= this.size || contains(after)) return false; 
/* 126 */     super.remove(this.items.get(index));
/* 127 */     super.add(after);
/* 128 */     this.items.set(index, after);
/* 129 */     return true;
/*     */   }
/*     */   
/*     */   public void clear(int maximumCapacity) {
/* 133 */     this.items.clear();
/* 134 */     super.clear(maximumCapacity);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 138 */     this.items.clear();
/* 139 */     super.clear();
/*     */   }
/*     */   
/*     */   public Array<T> orderedItems() {
/* 143 */     return this.items;
/*     */   }
/*     */   
/*     */   public OrderedSetIterator<T> iterator() {
/* 147 */     if (Collections.allocateIterators) return new OrderedSetIterator<>(this); 
/* 148 */     if (this.iterator1 == null) {
/* 149 */       this.iterator1 = new OrderedSetIterator<>(this);
/* 150 */       this.iterator2 = new OrderedSetIterator<>(this);
/*     */     } 
/* 152 */     if (!this.iterator1.valid) {
/* 153 */       this.iterator1.reset();
/* 154 */       this.iterator1.valid = true;
/* 155 */       this.iterator2.valid = false;
/* 156 */       return this.iterator1;
/*     */     } 
/* 158 */     this.iterator2.reset();
/* 159 */     this.iterator2.valid = true;
/* 160 */     this.iterator1.valid = false;
/* 161 */     return this.iterator2;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 165 */     if (this.size == 0) return "{}"; 
/* 166 */     T[] items = this.items.items;
/* 167 */     java.lang.StringBuilder buffer = new java.lang.StringBuilder(32);
/* 168 */     buffer.append('{');
/* 169 */     buffer.append(items[0]);
/* 170 */     for (int i = 1; i < this.size; i++) {
/* 171 */       buffer.append(", ");
/* 172 */       buffer.append(items[i]);
/*     */     } 
/* 174 */     buffer.append('}');
/* 175 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 179 */     return this.items.toString(separator);
/*     */   }
/*     */   
/*     */   public static class OrderedSetIterator<K> extends ObjectSet.ObjectSetIterator<K> {
/*     */     private Array<K> items;
/*     */     
/*     */     public OrderedSetIterator(OrderedSet<K> set) {
/* 186 */       super(set);
/* 187 */       this.items = set.items;
/*     */     }
/*     */     
/*     */     public void reset() {
/* 191 */       this.nextIndex = 0;
/* 192 */       this.hasNext = (this.set.size > 0);
/*     */     }
/*     */     
/*     */     public K next() {
/* 196 */       if (!this.hasNext) throw new NoSuchElementException(); 
/* 197 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 198 */       K key = this.items.get(this.nextIndex);
/* 199 */       this.nextIndex++;
/* 200 */       this.hasNext = (this.nextIndex < this.set.size);
/* 201 */       return key;
/*     */     }
/*     */     
/*     */     public void remove() {
/* 205 */       if (this.nextIndex < 0) throw new IllegalStateException("next must be called before remove."); 
/* 206 */       this.nextIndex--;
/* 207 */       ((OrderedSet)this.set).removeIndex(this.nextIndex);
/*     */     }
/*     */     
/*     */     public Array<K> toArray(Array<K> array) {
/* 211 */       array.addAll(this.items, this.nextIndex, this.items.size - this.nextIndex);
/* 212 */       this.nextIndex = this.items.size;
/* 213 */       this.hasNext = false;
/* 214 */       return array;
/*     */     }
/*     */     
/*     */     public Array<K> toArray() {
/* 218 */       return toArray(new Array<>(true, this.set.size - this.nextIndex));
/*     */     }
/*     */   }
/*     */   
/*     */   public static <T> OrderedSet<T> with(T... array) {
/* 223 */     OrderedSet<T> set = new OrderedSet<>();
/* 224 */     set.addAll(array);
/* 225 */     return set;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\OrderedSet.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */