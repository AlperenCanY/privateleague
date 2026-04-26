/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.util.Arrays;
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
/*     */ public class BinaryHeap<T extends BinaryHeap.Node>
/*     */ {
/*     */   public int size;
/*     */   private Node[] nodes;
/*     */   private final boolean isMaxHeap;
/*     */   
/*     */   public BinaryHeap() {
/*  31 */     this(16, false);
/*     */   }
/*     */   
/*     */   public BinaryHeap(int capacity, boolean isMaxHeap) {
/*  35 */     this.isMaxHeap = isMaxHeap;
/*  36 */     this.nodes = new Node[capacity];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T add(T node) {
/*  43 */     if (this.size == this.nodes.length) {
/*  44 */       Node[] newNodes = new Node[this.size << 1];
/*  45 */       System.arraycopy(this.nodes, 0, newNodes, 0, this.size);
/*  46 */       this.nodes = newNodes;
/*     */     } 
/*     */     
/*  49 */     ((Node)node).index = this.size;
/*  50 */     this.nodes[this.size] = (Node)node;
/*  51 */     up(this.size++);
/*  52 */     return node;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T add(T node, float value) {
/*  58 */     ((Node)node).value = value;
/*  59 */     return add(node);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(T node, boolean identity) {
/*  65 */     if (node == null) throw new IllegalArgumentException("node cannot be null."); 
/*  66 */     if (identity)
/*  67 */     { for (Node n : this.nodes) {
/*  68 */         if (n == node) return true; 
/*     */       }  }
/*  70 */     else { for (Node other : this.nodes) {
/*  71 */         if (other.equals(node)) return true; 
/*     */       }  }
/*  73 */      return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T peek() {
/*  79 */     if (this.size == 0) throw new IllegalStateException("The heap is empty."); 
/*  80 */     return (T)this.nodes[0];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T pop() {
/*  86 */     Node removed = this.nodes[0];
/*  87 */     if (--this.size > 0) {
/*  88 */       this.nodes[0] = this.nodes[this.size];
/*  89 */       this.nodes[this.size] = null;
/*  90 */       down(0);
/*     */     } else {
/*  92 */       this.nodes[0] = null;
/*  93 */     }  return (T)removed;
/*     */   }
/*     */ 
/*     */   
/*     */   public T remove(T node) {
/*  98 */     if (--this.size > 0)
/*  99 */     { Node moved = this.nodes[this.size];
/* 100 */       this.nodes[this.size] = null;
/* 101 */       this.nodes[((Node)node).index] = moved;
/* 102 */       if ((((moved.value < ((Node)node).value) ? 1 : 0) ^ this.isMaxHeap) != 0) {
/* 103 */         up(((Node)node).index);
/*     */       } else {
/* 105 */         down(((Node)node).index);
/*     */       }  }
/* 107 */     else { this.nodes[0] = null; }
/* 108 */      return node;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 113 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 118 */     return (this.size == 0);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 122 */     Arrays.fill((Object[])this.nodes, 0, this.size, (Object)null);
/* 123 */     this.size = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setValue(T node, float value) {
/* 128 */     float oldValue = ((Node)node).value;
/* 129 */     ((Node)node).value = value;
/* 130 */     if ((((value < oldValue) ? 1 : 0) ^ this.isMaxHeap) != 0) {
/* 131 */       up(((Node)node).index);
/*     */     } else {
/* 133 */       down(((Node)node).index);
/*     */     } 
/*     */   }
/*     */   private void up(int index) {
/* 137 */     Node[] nodes = this.nodes;
/* 138 */     Node node = nodes[index];
/* 139 */     float value = node.value;
/* 140 */     while (index > 0) {
/* 141 */       int parentIndex = index - 1 >> 1;
/* 142 */       Node parent = nodes[parentIndex];
/* 143 */       if ((((value < parent.value) ? 1 : 0) ^ this.isMaxHeap) != 0) {
/* 144 */         nodes[index] = parent;
/* 145 */         parent.index = index;
/* 146 */         index = parentIndex;
/*     */       } 
/*     */     } 
/*     */     
/* 150 */     nodes[index] = node;
/* 151 */     node.index = index;
/*     */   }
/*     */   
/*     */   private void down(int index) {
/* 155 */     Node[] nodes = this.nodes;
/* 156 */     int size = this.size;
/*     */     
/* 158 */     Node node = nodes[index];
/* 159 */     float value = node.value; while (true) {
/*     */       Node rightNode;
/*     */       float rightValue;
/* 162 */       int leftIndex = 1 + (index << 1);
/* 163 */       if (leftIndex >= size)
/* 164 */         break;  int rightIndex = leftIndex + 1;
/*     */ 
/*     */       
/* 167 */       Node leftNode = nodes[leftIndex];
/* 168 */       float leftValue = leftNode.value;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 173 */       if (rightIndex >= size) {
/* 174 */         rightNode = null;
/* 175 */         rightValue = this.isMaxHeap ? -3.4028235E38F : Float.MAX_VALUE;
/*     */       } else {
/* 177 */         rightNode = nodes[rightIndex];
/* 178 */         rightValue = rightNode.value;
/*     */       } 
/*     */ 
/*     */       
/* 182 */       if ((((leftValue < rightValue) ? 1 : 0) ^ this.isMaxHeap) != 0) {
/* 183 */         if (leftValue == value || (((leftValue > value) ? 1 : 0) ^ this.isMaxHeap) != 0)
/* 184 */           break;  nodes[index] = leftNode;
/* 185 */         leftNode.index = index;
/* 186 */         index = leftIndex; continue;
/*     */       } 
/* 188 */       if (rightValue == value || (((rightValue > value) ? 1 : 0) ^ this.isMaxHeap) != 0)
/* 189 */         break;  nodes[index] = rightNode;
/* 190 */       if (rightNode != null) rightNode.index = index; 
/* 191 */       index = rightIndex;
/*     */     } 
/*     */ 
/*     */     
/* 195 */     nodes[index] = node;
/* 196 */     node.index = index;
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 200 */     if (!(obj instanceof BinaryHeap)) return false; 
/* 201 */     BinaryHeap other = (BinaryHeap)obj;
/* 202 */     if (other.size != this.size) return false; 
/* 203 */     Node[] nodes1 = this.nodes, nodes2 = other.nodes;
/* 204 */     for (int i = 0, n = this.size; i < n; i++) {
/* 205 */       if ((nodes1[i]).value != (nodes2[i]).value) return false; 
/* 206 */     }  return true;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 210 */     int h = 1;
/* 211 */     Node[] nodes = this.nodes;
/* 212 */     for (int i = 0, n = this.size; i < n; i++)
/* 213 */       h = h * 31 + Float.floatToIntBits((nodes[i]).value); 
/* 214 */     return h;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 218 */     if (this.size == 0) return "[]"; 
/* 219 */     Node[] nodes = this.nodes;
/* 220 */     StringBuilder buffer = new StringBuilder(32);
/* 221 */     buffer.append('[');
/* 222 */     buffer.append((nodes[0]).value);
/* 223 */     for (int i = 1; i < this.size; i++) {
/* 224 */       buffer.append(", ");
/* 225 */       buffer.append((nodes[i]).value);
/*     */     } 
/* 227 */     buffer.append(']');
/* 228 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Node
/*     */   {
/*     */     float value;
/*     */     
/*     */     int index;
/*     */ 
/*     */     
/*     */     public Node(float value) {
/* 240 */       this.value = value;
/*     */     }
/*     */     
/*     */     public float getValue() {
/* 244 */       return this.value;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 248 */       return Float.toString(this.value);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\BinaryHeap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */