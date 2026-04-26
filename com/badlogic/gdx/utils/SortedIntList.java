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
/*     */ public class SortedIntList<E>
/*     */   implements Iterable<SortedIntList.Node<E>>
/*     */ {
/*  23 */   private NodePool<E> nodePool = new NodePool<>();
/*     */   private transient Iterator iterator;
/*  25 */   int size = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Node<E> first;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public E insert(int index, E value) {
/*  39 */     if (this.first != null) {
/*  40 */       Node<E> c = this.first;
/*     */       
/*  42 */       while (c.n != null && c.n.index <= index) {
/*  43 */         c = c.n;
/*     */       }
/*     */       
/*  46 */       if (index > c.index) {
/*  47 */         c.n = this.nodePool.obtain(c, c.n, value, index);
/*  48 */         if (c.n.n != null) {
/*  49 */           c.n.n.p = c.n;
/*     */         }
/*  51 */         this.size++;
/*     */       
/*     */       }
/*  54 */       else if (index < c.index) {
/*  55 */         Node<E> newFirst = this.nodePool.obtain(null, this.first, value, index);
/*  56 */         this.first.p = newFirst;
/*  57 */         this.first = newFirst;
/*  58 */         this.size++;
/*     */       }
/*     */       else {
/*     */         
/*  62 */         c.value = value;
/*     */       } 
/*     */     } else {
/*  65 */       this.first = this.nodePool.obtain(null, null, value, index);
/*  66 */       this.size++;
/*     */     } 
/*  68 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public E get(int index) {
/*  76 */     E match = null;
/*  77 */     if (this.first != null) {
/*  78 */       Node<E> c = this.first;
/*  79 */       while (c.n != null && c.index < index) {
/*  80 */         c = c.n;
/*     */       }
/*  82 */       if (c.index == index) {
/*  83 */         match = c.value;
/*     */       }
/*     */     } 
/*  86 */     return match;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  91 */     for (; this.first != null; this.first = this.first.n) {
/*  92 */       this.nodePool.free(this.first);
/*     */     }
/*  94 */     this.size = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  99 */     return this.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 104 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 109 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public java.util.Iterator<Node<E>> iterator() {
/* 117 */     if (Collections.allocateIterators) return new Iterator(); 
/* 118 */     if (this.iterator == null) this.iterator = new Iterator(); 
/* 119 */     return this.iterator.reset();
/*     */   }
/*     */   
/*     */   public class Iterator
/*     */     implements java.util.Iterator<Node<E>> {
/*     */     private SortedIntList.Node<E> position;
/*     */     private SortedIntList.Node<E> previousPosition;
/*     */     
/*     */     public boolean hasNext() {
/* 128 */       return (this.position != null);
/*     */     }
/*     */ 
/*     */     
/*     */     public SortedIntList.Node<E> next() {
/* 133 */       this.previousPosition = this.position;
/* 134 */       this.position = this.position.n;
/* 135 */       return this.previousPosition;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void remove() {
/* 141 */       if (this.previousPosition != null) {
/*     */         
/* 143 */         if (this.previousPosition == SortedIntList.this.first) {
/* 144 */           SortedIntList.this.first = this.position;
/*     */         }
/*     */         else {
/*     */           
/* 148 */           this.previousPosition.p.n = this.position;
/* 149 */           if (this.position != null) {
/* 150 */             this.position.p = this.previousPosition.p;
/*     */           }
/*     */         } 
/* 153 */         SortedIntList.this.size--;
/*     */       } 
/*     */     }
/*     */     
/*     */     public Iterator reset() {
/* 158 */       this.position = SortedIntList.this.first;
/* 159 */       this.previousPosition = null;
/* 160 */       return this;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Node<E>
/*     */   {
/*     */     protected Node<E> p;
/*     */     
/*     */     protected Node<E> n;
/*     */     public E value;
/*     */     public int index;
/*     */   }
/*     */   
/*     */   static class NodePool<E>
/*     */     extends Pool<Node<E>>
/*     */   {
/*     */     protected SortedIntList.Node<E> newObject() {
/* 178 */       return new SortedIntList.Node<>();
/*     */     }
/*     */     
/*     */     public SortedIntList.Node<E> obtain(SortedIntList.Node<E> p, SortedIntList.Node<E> n, E value, int index) {
/* 182 */       SortedIntList.Node<E> newNode = (SortedIntList.Node<E>)obtain();
/* 183 */       newNode.p = p;
/* 184 */       newNode.n = n;
/* 185 */       newNode.value = value;
/* 186 */       newNode.index = index;
/* 187 */       return newNode;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\SortedIntList.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */