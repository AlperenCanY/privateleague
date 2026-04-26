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
/*     */ public class DelayedRemovalArray<T>
/*     */   extends Array<T>
/*     */ {
/*     */   private int iterating;
/*  34 */   private IntArray remove = new IntArray(0);
/*     */   
/*     */   private int clear;
/*     */ 
/*     */   
/*     */   public DelayedRemovalArray() {}
/*     */   
/*     */   public DelayedRemovalArray(Array<? extends T> array) {
/*  42 */     super(array);
/*     */   }
/*     */   
/*     */   public DelayedRemovalArray(boolean ordered, int capacity, Class arrayType) {
/*  46 */     super(ordered, capacity, arrayType);
/*     */   }
/*     */   
/*     */   public DelayedRemovalArray(boolean ordered, int capacity) {
/*  50 */     super(ordered, capacity);
/*     */   }
/*     */   
/*     */   public DelayedRemovalArray(boolean ordered, T[] array, int startIndex, int count) {
/*  54 */     super(ordered, array, startIndex, count);
/*     */   }
/*     */   
/*     */   public DelayedRemovalArray(Class arrayType) {
/*  58 */     super(arrayType);
/*     */   }
/*     */   
/*     */   public DelayedRemovalArray(int capacity) {
/*  62 */     super(capacity);
/*     */   }
/*     */   
/*     */   public DelayedRemovalArray(T[] array) {
/*  66 */     super(array);
/*     */   }
/*     */   
/*     */   public void begin() {
/*  70 */     this.iterating++;
/*     */   }
/*     */   
/*     */   public void end() {
/*  74 */     if (this.iterating == 0) throw new IllegalStateException("begin must be called before end."); 
/*  75 */     this.iterating--;
/*  76 */     if (this.iterating == 0) {
/*  77 */       if (this.clear > 0 && this.clear == this.size) {
/*  78 */         this.remove.clear();
/*  79 */         clear();
/*     */       } else {
/*  81 */         int i; int n; for (i = 0, n = this.remove.size; i < n; i++) {
/*  82 */           int index = this.remove.pop();
/*  83 */           if (index >= this.clear) removeIndex(index); 
/*     */         } 
/*  85 */         for (i = this.clear - 1; i >= 0; i--)
/*  86 */           removeIndex(i); 
/*     */       } 
/*  88 */       this.clear = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void remove(int index) {
/*  93 */     if (index < this.clear)
/*  94 */       return;  for (int i = 0, n = this.remove.size; i < n; i++) {
/*  95 */       int removeIndex = this.remove.get(i);
/*  96 */       if (index == removeIndex)
/*  97 */         return;  if (index < removeIndex) {
/*  98 */         this.remove.insert(i, index);
/*     */         return;
/*     */       } 
/*     */     } 
/* 102 */     this.remove.add(index);
/*     */   }
/*     */   
/*     */   public boolean removeValue(T value, boolean identity) {
/* 106 */     if (this.iterating > 0) {
/* 107 */       int index = indexOf(value, identity);
/* 108 */       if (index == -1) return false; 
/* 109 */       remove(index);
/* 110 */       return true;
/*     */     } 
/* 112 */     return super.removeValue(value, identity);
/*     */   }
/*     */   
/*     */   public T removeIndex(int index) {
/* 116 */     if (this.iterating > 0) {
/* 117 */       remove(index);
/* 118 */       return get(index);
/*     */     } 
/* 120 */     return super.removeIndex(index);
/*     */   }
/*     */   
/*     */   public void removeRange(int start, int end) {
/* 124 */     if (this.iterating > 0) {
/* 125 */       for (int i = end; i >= start; i--)
/* 126 */         remove(i); 
/*     */     } else {
/* 128 */       super.removeRange(start, end);
/*     */     } 
/*     */   }
/*     */   public void clear() {
/* 132 */     if (this.iterating > 0) {
/* 133 */       this.clear = this.size;
/*     */       return;
/*     */     } 
/* 136 */     super.clear();
/*     */   }
/*     */   
/*     */   public void set(int index, T value) {
/* 140 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 141 */     super.set(index, value);
/*     */   }
/*     */   
/*     */   public void insert(int index, T value) {
/* 145 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 146 */     super.insert(index, value);
/*     */   }
/*     */   
/*     */   public void insertRange(int index, int count) {
/* 150 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 151 */     super.insertRange(index, count);
/*     */   }
/*     */   
/*     */   public void swap(int first, int second) {
/* 155 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 156 */     super.swap(first, second);
/*     */   }
/*     */   
/*     */   public T pop() {
/* 160 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 161 */     return super.pop();
/*     */   }
/*     */   
/*     */   public void sort() {
/* 165 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 166 */     super.sort();
/*     */   }
/*     */   
/*     */   public void sort(Comparator<? super T> comparator) {
/* 170 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 171 */     super.sort(comparator);
/*     */   }
/*     */   
/*     */   public void reverse() {
/* 175 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 176 */     super.reverse();
/*     */   }
/*     */   
/*     */   public void shuffle() {
/* 180 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 181 */     super.shuffle();
/*     */   }
/*     */   
/*     */   public void truncate(int newSize) {
/* 185 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 186 */     super.truncate(newSize);
/*     */   }
/*     */   
/*     */   public T[] setSize(int newSize) {
/* 190 */     if (this.iterating > 0) throw new IllegalStateException("Invalid between begin/end."); 
/* 191 */     return super.setSize(newSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> DelayedRemovalArray<T> with(T... array) {
/* 196 */     return new DelayedRemovalArray<>(array);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\DelayedRemovalArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */