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
/*     */ public class PooledLinkedList<T>
/*     */ {
/*     */   private Item<T> head;
/*     */   private Item<T> tail;
/*     */   private Item<T> iter;
/*     */   private Item<T> curr;
/*     */   
/*     */   static final class Item<T>
/*     */   {
/*     */     public T payload;
/*     */     public Item<T> next;
/*     */     public Item<T> prev;
/*     */   }
/*  32 */   private int size = 0;
/*     */   
/*     */   private final Pool<Item<T>> pool;
/*     */   
/*     */   public PooledLinkedList(int maxPoolSize) {
/*  37 */     this.pool = (Pool)new Pool<Item<Item<T>>>(16, maxPoolSize)
/*     */       {
/*     */         protected PooledLinkedList.Item<T> newObject() {
/*  40 */           return new PooledLinkedList.Item<>();
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public void add(T object) {
/*  47 */     Item<T> item = this.pool.obtain();
/*  48 */     item.payload = object;
/*  49 */     item.next = null;
/*  50 */     item.prev = null;
/*     */     
/*  52 */     if (this.head == null) {
/*  53 */       this.head = item;
/*  54 */       this.tail = item;
/*  55 */       this.size++;
/*     */       
/*     */       return;
/*     */     } 
/*  59 */     item.prev = this.tail;
/*  60 */     this.tail.next = item;
/*  61 */     this.tail = item;
/*  62 */     this.size++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addFirst(T object) {
/*  67 */     Item<T> item = this.pool.obtain();
/*  68 */     item.payload = object;
/*  69 */     item.next = this.head;
/*  70 */     item.prev = null;
/*     */     
/*  72 */     if (this.head != null) {
/*  73 */       this.head.prev = item;
/*     */     } else {
/*  75 */       this.tail = item;
/*     */     } 
/*     */     
/*  78 */     this.head = item;
/*     */     
/*  80 */     this.size++;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  85 */     return this.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public void iter() {
/*  90 */     this.iter = this.head;
/*     */   }
/*     */ 
/*     */   
/*     */   public void iterReverse() {
/*  95 */     this.iter = this.tail;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public T next() {
/* 102 */     if (this.iter == null) return null;
/*     */     
/* 104 */     T payload = this.iter.payload;
/* 105 */     this.curr = this.iter;
/* 106 */     this.iter = this.iter.next;
/* 107 */     return payload;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public T previous() {
/* 114 */     if (this.iter == null) return null;
/*     */     
/* 116 */     T payload = this.iter.payload;
/* 117 */     this.curr = this.iter;
/* 118 */     this.iter = this.iter.prev;
/* 119 */     return payload;
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove() {
/* 124 */     if (this.curr == null)
/*     */       return; 
/* 126 */     this.size--;
/*     */     
/* 128 */     Item<T> c = this.curr;
/* 129 */     Item<T> n = this.curr.next;
/* 130 */     Item<T> p = this.curr.prev;
/* 131 */     this.pool.free(this.curr);
/* 132 */     this.curr = null;
/*     */     
/* 134 */     if (this.size == 0) {
/* 135 */       this.head = null;
/* 136 */       this.tail = null;
/*     */       
/*     */       return;
/*     */     } 
/* 140 */     if (c == this.head) {
/* 141 */       n.prev = null;
/* 142 */       this.head = n;
/*     */       
/*     */       return;
/*     */     } 
/* 146 */     if (c == this.tail) {
/* 147 */       p.next = null;
/* 148 */       this.tail = p;
/*     */       
/*     */       return;
/*     */     } 
/* 152 */     p.next = n;
/* 153 */     n.prev = p;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T removeLast() {
/* 158 */     if (this.tail == null) {
/* 159 */       return null;
/*     */     }
/*     */     
/* 162 */     T payload = this.tail.payload;
/*     */     
/* 164 */     this.size--;
/*     */     
/* 166 */     Item<T> p = this.tail.prev;
/* 167 */     this.pool.free(this.tail);
/*     */     
/* 169 */     if (this.size == 0) {
/* 170 */       this.head = null;
/* 171 */       this.tail = null;
/*     */     } else {
/* 173 */       this.tail = p;
/* 174 */       this.tail.next = null;
/*     */     } 
/*     */     
/* 177 */     return payload;
/*     */   }
/*     */   
/*     */   public void clear() {
/* 181 */     iter();
/* 182 */     T v = null;
/* 183 */     while ((v = next()) != null)
/* 184 */       remove(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\PooledLinkedList.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */