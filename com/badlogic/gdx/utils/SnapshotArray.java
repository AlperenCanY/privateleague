/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SnapshotArray<T>
/*     */   extends Array<T>
/*     */ {
/*     */   private T[] snapshot;
/*     */   private T[] recycled;
/*     */   private int snapshots;
/*     */   
/*     */   public SnapshotArray() {}
/*     */   
/*     */   public SnapshotArray(Array<? extends T> array) {
/*  52 */     super(array);
/*     */   }
/*     */   
/*     */   public SnapshotArray(boolean ordered, int capacity, Class arrayType) {
/*  56 */     super(ordered, capacity, arrayType);
/*     */   }
/*     */   
/*     */   public SnapshotArray(boolean ordered, int capacity) {
/*  60 */     super(ordered, capacity);
/*     */   }
/*     */   
/*     */   public SnapshotArray(boolean ordered, T[] array, int startIndex, int count) {
/*  64 */     super(ordered, array, startIndex, count);
/*     */   }
/*     */   
/*     */   public SnapshotArray(Class arrayType) {
/*  68 */     super(arrayType);
/*     */   }
/*     */   
/*     */   public SnapshotArray(int capacity) {
/*  72 */     super(capacity);
/*     */   }
/*     */   
/*     */   public SnapshotArray(T[] array) {
/*  76 */     super(array);
/*     */   }
/*     */ 
/*     */   
/*     */   public T[] begin() {
/*  81 */     modified();
/*  82 */     this.snapshot = this.items;
/*  83 */     this.snapshots++;
/*  84 */     return this.items;
/*     */   }
/*     */ 
/*     */   
/*     */   public void end() {
/*  89 */     this.snapshots = Math.max(0, this.snapshots - 1);
/*  90 */     if (this.snapshot == null)
/*  91 */       return;  if (this.snapshot != this.items && this.snapshots == 0) {
/*     */       
/*  93 */       this.recycled = this.snapshot;
/*  94 */       for (int i = 0, n = this.recycled.length; i < n; i++)
/*  95 */         this.recycled[i] = null; 
/*     */     } 
/*  97 */     this.snapshot = null;
/*     */   }
/*     */   
/*     */   private void modified() {
/* 101 */     if (this.snapshot == null || this.snapshot != this.items)
/*     */       return; 
/* 103 */     if (this.recycled != null && this.recycled.length >= this.size) {
/* 104 */       System.arraycopy(this.items, 0, this.recycled, 0, this.size);
/* 105 */       this.items = this.recycled;
/* 106 */       this.recycled = null;
/*     */     } else {
/* 108 */       resize(this.items.length);
/*     */     } 
/*     */   }
/*     */   public void set(int index, T value) {
/* 112 */     modified();
/* 113 */     super.set(index, value);
/*     */   }
/*     */   
/*     */   public void insert(int index, T value) {
/* 117 */     modified();
/* 118 */     super.insert(index, value);
/*     */   }
/*     */   
/*     */   public void insertRange(int index, int count) {
/* 122 */     modified();
/* 123 */     super.insertRange(index, count);
/*     */   }
/*     */   
/*     */   public void swap(int first, int second) {
/* 127 */     modified();
/* 128 */     super.swap(first, second);
/*     */   }
/*     */   
/*     */   public boolean removeValue(T value, boolean identity) {
/* 132 */     modified();
/* 133 */     return super.removeValue(value, identity);
/*     */   }
/*     */   
/*     */   public T removeIndex(int index) {
/* 137 */     modified();
/* 138 */     return super.removeIndex(index);
/*     */   }
/*     */   
/*     */   public void removeRange(int start, int end) {
/* 142 */     modified();
/* 143 */     super.removeRange(start, end);
/*     */   }
/*     */   
/*     */   public boolean removeAll(Array<? extends T> array, boolean identity) {
/* 147 */     modified();
/* 148 */     return super.removeAll(array, identity);
/*     */   }
/*     */   
/*     */   public T pop() {
/* 152 */     modified();
/* 153 */     return super.pop();
/*     */   }
/*     */   
/*     */   public void clear() {
/* 157 */     modified();
/* 158 */     super.clear();
/*     */   }
/*     */   
/*     */   public void sort() {
/* 162 */     modified();
/* 163 */     super.sort();
/*     */   }
/*     */   
/*     */   public void sort(Comparator<? super T> comparator) {
/* 167 */     modified();
/* 168 */     super.sort(comparator);
/*     */   }
/*     */   
/*     */   public void reverse() {
/* 172 */     modified();
/* 173 */     super.reverse();
/*     */   }
/*     */   
/*     */   public void shuffle() {
/* 177 */     modified();
/* 178 */     super.shuffle();
/*     */   }
/*     */   
/*     */   public void truncate(int newSize) {
/* 182 */     modified();
/* 183 */     super.truncate(newSize);
/*     */   }
/*     */   
/*     */   public T[] setSize(int newSize) {
/* 187 */     modified();
/* 188 */     return super.setSize(newSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> SnapshotArray<T> with(T... array) {
/* 193 */     return new SnapshotArray<>(array);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\SnapshotArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */