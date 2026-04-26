/*     */ package com.badlogic.gdx.graphics;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Collections;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public final class VertexAttributes
/*     */   implements Iterable<VertexAttribute>, Comparable<VertexAttributes>
/*     */ {
/*     */   private final VertexAttribute[] attributes;
/*     */   public final int vertexSize;
/*     */   
/*     */   public static final class Usage
/*     */   {
/*     */     public static final int Position = 1;
/*     */     public static final int ColorUnpacked = 2;
/*     */     public static final int ColorPacked = 4;
/*     */     public static final int Normal = 8;
/*     */     public static final int TextureCoordinates = 16;
/*     */     public static final int Generic = 32;
/*     */     public static final int BoneWeight = 64;
/*     */     public static final int Tangent = 128;
/*     */     public static final int BiNormal = 256;
/*     */   }
/*  52 */   private long mask = -1L;
/*     */   
/*     */   private ReadonlyIterable<VertexAttribute> iterable;
/*     */ 
/*     */   
/*     */   public VertexAttributes(VertexAttribute... attributes) {
/*  58 */     if (attributes.length == 0) throw new IllegalArgumentException("attributes must be >= 1");
/*     */     
/*  60 */     VertexAttribute[] list = new VertexAttribute[attributes.length];
/*  61 */     for (int i = 0; i < attributes.length; i++) {
/*  62 */       list[i] = attributes[i];
/*     */     }
/*  64 */     this.attributes = list;
/*  65 */     this.vertexSize = calculateOffsets();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getOffset(int usage, int defaultIfNotFound) {
/*  71 */     VertexAttribute vertexAttribute = findByUsage(usage);
/*  72 */     if (vertexAttribute == null) return defaultIfNotFound; 
/*  73 */     return vertexAttribute.offset / 4;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getOffset(int usage) {
/*  79 */     return getOffset(usage, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexAttribute findByUsage(int usage) {
/*  85 */     int len = size();
/*  86 */     for (int i = 0; i < len; i++) {
/*  87 */       if ((get(i)).usage == usage) return get(i); 
/*  88 */     }  return null;
/*     */   }
/*     */   
/*     */   private int calculateOffsets() {
/*  92 */     int count = 0;
/*  93 */     for (int i = 0; i < this.attributes.length; i++) {
/*  94 */       VertexAttribute attribute = this.attributes[i];
/*  95 */       attribute.offset = count;
/*  96 */       count += attribute.getSizeInBytes();
/*     */     } 
/*     */     
/*  99 */     return count;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 104 */     return this.attributes.length;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexAttribute get(int index) {
/* 110 */     return this.attributes[index];
/*     */   }
/*     */   
/*     */   public String toString() {
/* 114 */     StringBuilder builder = new StringBuilder();
/* 115 */     builder.append("[");
/* 116 */     for (int i = 0; i < this.attributes.length; i++) {
/* 117 */       builder.append("(");
/* 118 */       builder.append((this.attributes[i]).alias);
/* 119 */       builder.append(", ");
/* 120 */       builder.append((this.attributes[i]).usage);
/* 121 */       builder.append(", ");
/* 122 */       builder.append((this.attributes[i]).numComponents);
/* 123 */       builder.append(", ");
/* 124 */       builder.append((this.attributes[i]).offset);
/* 125 */       builder.append(")");
/* 126 */       builder.append("\n");
/*     */     } 
/* 128 */     builder.append("]");
/* 129 */     return builder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 134 */     if (obj == this) return true; 
/* 135 */     if (!(obj instanceof VertexAttributes)) return false; 
/* 136 */     VertexAttributes other = (VertexAttributes)obj;
/* 137 */     if (this.attributes.length != other.attributes.length) return false; 
/* 138 */     for (int i = 0; i < this.attributes.length; i++) {
/* 139 */       if (!this.attributes[i].equals(other.attributes[i])) return false; 
/*     */     } 
/* 141 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 146 */     long result = (61 * this.attributes.length);
/* 147 */     for (int i = 0; i < this.attributes.length; i++)
/* 148 */       result = result * 61L + this.attributes[i].hashCode(); 
/* 149 */     return (int)(result ^ result >> 32L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getMask() {
/* 156 */     if (this.mask == -1L) {
/* 157 */       long result = 0L;
/* 158 */       for (int i = 0; i < this.attributes.length; i++) {
/* 159 */         result |= (this.attributes[i]).usage;
/*     */       }
/* 161 */       this.mask = result;
/*     */     } 
/* 163 */     return this.mask;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getMaskWithSizePacked() {
/* 169 */     return getMask() | this.attributes.length << 32L;
/*     */   }
/*     */ 
/*     */   
/*     */   public int compareTo(VertexAttributes o) {
/* 174 */     if (this.attributes.length != o.attributes.length) return this.attributes.length - o.attributes.length; 
/* 175 */     long m1 = getMask();
/* 176 */     long m2 = o.getMask();
/* 177 */     if (m1 != m2) return (m1 < m2) ? -1 : 1; 
/* 178 */     for (int i = this.attributes.length - 1; i >= 0; i--) {
/* 179 */       VertexAttribute va0 = this.attributes[i];
/* 180 */       VertexAttribute va1 = o.attributes[i];
/* 181 */       if (va0.usage != va1.usage) return va0.usage - va1.usage; 
/* 182 */       if (va0.unit != va1.unit) return va0.unit - va1.unit; 
/* 183 */       if (va0.numComponents != va1.numComponents) return va0.numComponents - va1.numComponents; 
/* 184 */       if (va0.normalized != va1.normalized) return va0.normalized ? 1 : -1; 
/* 185 */       if (va0.type != va1.type) return va0.type - va1.type; 
/*     */     } 
/* 187 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator<VertexAttribute> iterator() {
/* 193 */     if (this.iterable == null) this.iterable = new ReadonlyIterable<>(this.attributes); 
/* 194 */     return this.iterable.iterator();
/*     */   }
/*     */   
/*     */   private static class ReadonlyIterator<T> implements Iterator<T>, Iterable<T> {
/*     */     private final T[] array;
/*     */     int index;
/*     */     boolean valid = true;
/*     */     
/*     */     public ReadonlyIterator(T[] array) {
/* 203 */       this.array = array;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean hasNext() {
/* 208 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 209 */       return (this.index < this.array.length);
/*     */     }
/*     */ 
/*     */     
/*     */     public T next() {
/* 214 */       if (this.index >= this.array.length) throw new NoSuchElementException(String.valueOf(this.index)); 
/* 215 */       if (!this.valid) throw new GdxRuntimeException("#iterator() cannot be used nested."); 
/* 216 */       return this.array[this.index++];
/*     */     }
/*     */ 
/*     */     
/*     */     public void remove() {
/* 221 */       throw new GdxRuntimeException("Remove not allowed.");
/*     */     }
/*     */     
/*     */     public void reset() {
/* 225 */       this.index = 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public Iterator<T> iterator() {
/* 230 */       return this;
/*     */     } }
/*     */   
/*     */   private static class ReadonlyIterable<T> implements Iterable<T> {
/*     */     private final T[] array;
/*     */     private VertexAttributes.ReadonlyIterator iterator1;
/*     */     private VertexAttributes.ReadonlyIterator iterator2;
/*     */     
/*     */     public ReadonlyIterable(T[] array) {
/* 239 */       this.array = array;
/*     */     }
/*     */ 
/*     */     
/*     */     public Iterator<T> iterator() {
/* 244 */       if (Collections.allocateIterators) return new VertexAttributes.ReadonlyIterator<>(this.array); 
/* 245 */       if (this.iterator1 == null) {
/* 246 */         this.iterator1 = new VertexAttributes.ReadonlyIterator<>(this.array);
/* 247 */         this.iterator2 = new VertexAttributes.ReadonlyIterator<>(this.array);
/*     */       } 
/* 249 */       if (!this.iterator1.valid) {
/* 250 */         this.iterator1.index = 0;
/* 251 */         this.iterator1.valid = true;
/* 252 */         this.iterator2.valid = false;
/* 253 */         return this.iterator1;
/*     */       } 
/* 255 */       this.iterator2.index = 0;
/* 256 */       this.iterator2.valid = true;
/* 257 */       this.iterator1.valid = false;
/* 258 */       return this.iterator2;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\VertexAttributes.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */