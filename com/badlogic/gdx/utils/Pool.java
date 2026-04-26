/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Pool<T>
/*     */ {
/*     */   public final int max;
/*     */   public int peak;
/*     */   private final Array<T> freeObjects;
/*     */   
/*     */   public Pool() {
/*  32 */     this(16, 2147483647);
/*     */   }
/*     */ 
/*     */   
/*     */   public Pool(int initialCapacity) {
/*  37 */     this(initialCapacity, 2147483647);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pool(int initialCapacity, int max) {
/*  44 */     this.freeObjects = new Array<>(false, initialCapacity);
/*  45 */     this.max = max;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract T newObject();
/*     */ 
/*     */   
/*     */   public T obtain() {
/*  53 */     return (this.freeObjects.size == 0) ? newObject() : this.freeObjects.pop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void free(T object) {
/*  61 */     if (object == null) throw new IllegalArgumentException("object cannot be null."); 
/*  62 */     if (this.freeObjects.size < this.max) {
/*  63 */       this.freeObjects.add(object);
/*  64 */       this.peak = Math.max(this.peak, this.freeObjects.size);
/*  65 */       reset(object);
/*     */     } else {
/*  67 */       discard(object);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fill(int size) {
/*  76 */     for (int i = 0; i < size; i++) {
/*  77 */       if (this.freeObjects.size < this.max) this.freeObjects.add(newObject()); 
/*  78 */     }  this.peak = Math.max(this.peak, this.freeObjects.size);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void reset(T object) {
/*  84 */     if (object instanceof Poolable) ((Poolable)object).reset();
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void discard(T object) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void freeAll(Array<T> objects) {
/*  97 */     if (objects == null) throw new IllegalArgumentException("objects cannot be null."); 
/*  98 */     Array<T> freeObjects = this.freeObjects;
/*  99 */     int max = this.max;
/* 100 */     for (int i = 0, n = objects.size; i < n; i++) {
/* 101 */       T object = objects.get(i);
/* 102 */       if (object != null)
/* 103 */         if (freeObjects.size < max) {
/* 104 */           freeObjects.add(object);
/* 105 */           reset(object);
/*     */         } else {
/* 107 */           discard(object);
/*     */         }  
/*     */     } 
/* 110 */     this.peak = Math.max(this.peak, freeObjects.size);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 115 */     for (int i = 0; i < this.freeObjects.size; i++) {
/* 116 */       T obj = this.freeObjects.pop();
/* 117 */       discard(obj);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFree() {
/* 123 */     return this.freeObjects.size;
/*     */   }
/*     */   
/*     */   public static interface Poolable {
/*     */     void reset();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Pool.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */