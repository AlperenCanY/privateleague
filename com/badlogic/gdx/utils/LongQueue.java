/*     */ package com.badlogic.gdx.utils;
/*     */ 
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
/*     */ public class LongQueue
/*     */ {
/*     */   protected long[] values;
/*  29 */   protected int head = 0;
/*     */ 
/*     */ 
/*     */   
/*  33 */   protected int tail = 0;
/*     */ 
/*     */   
/*  36 */   public int size = 0;
/*     */ 
/*     */   
/*     */   public LongQueue() {
/*  40 */     this(16);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LongQueue(int initialSize) {
/*  46 */     this.values = new long[initialSize];
/*     */   }
/*     */ 
/*     */   
/*     */   public void addLast(long value) {
/*  51 */     long[] values = this.values;
/*     */     
/*  53 */     if (this.size == values.length) {
/*  54 */       resize(values.length << 1);
/*  55 */       values = this.values;
/*     */     } 
/*     */     
/*  58 */     values[this.tail++] = value;
/*  59 */     if (this.tail == values.length) {
/*  60 */       this.tail = 0;
/*     */     }
/*  62 */     this.size++;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addFirst(long value) {
/*  68 */     long[] values = this.values;
/*     */     
/*  70 */     if (this.size == values.length) {
/*  71 */       resize(values.length << 1);
/*  72 */       values = this.values;
/*     */     } 
/*     */     
/*  75 */     int head = this.head;
/*  76 */     head--;
/*  77 */     if (head == -1) {
/*  78 */       head = values.length - 1;
/*     */     }
/*  80 */     values[head] = value;
/*     */     
/*  82 */     this.head = head;
/*  83 */     this.size++;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additional) {
/*  89 */     int needed = this.size + additional;
/*  90 */     if (this.values.length < needed) {
/*  91 */       resize(needed);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void resize(int newSize) {
/*  97 */     long[] values = this.values;
/*  98 */     int head = this.head;
/*  99 */     int tail = this.tail;
/*     */     
/* 101 */     long[] newArray = new long[newSize];
/* 102 */     if (head < tail) {
/*     */       
/* 104 */       System.arraycopy(values, head, newArray, 0, tail - head);
/* 105 */     } else if (this.size > 0) {
/*     */       
/* 107 */       int rest = values.length - head;
/* 108 */       System.arraycopy(values, head, newArray, 0, rest);
/* 109 */       System.arraycopy(values, 0, newArray, rest, tail);
/*     */     } 
/* 111 */     this.values = newArray;
/* 112 */     this.head = 0;
/* 113 */     this.tail = this.size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long removeFirst() {
/* 120 */     if (this.size == 0)
/*     */     {
/* 122 */       throw new NoSuchElementException("Queue is empty.");
/*     */     }
/*     */     
/* 125 */     long[] values = this.values;
/*     */     
/* 127 */     long result = values[this.head];
/* 128 */     this.head++;
/* 129 */     if (this.head == values.length) {
/* 130 */       this.head = 0;
/*     */     }
/* 132 */     this.size--;
/*     */     
/* 134 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long removeLast() {
/* 142 */     if (this.size == 0) {
/* 143 */       throw new NoSuchElementException("Queue is empty.");
/*     */     }
/*     */     
/* 146 */     long[] values = this.values;
/* 147 */     int tail = this.tail;
/* 148 */     tail--;
/* 149 */     if (tail == -1) {
/* 150 */       tail = values.length - 1;
/*     */     }
/* 152 */     long result = values[tail];
/* 153 */     this.tail = tail;
/* 154 */     this.size--;
/*     */     
/* 156 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int indexOf(long value) {
/* 162 */     if (this.size == 0) return -1; 
/* 163 */     long[] values = this.values;
/* 164 */     int head = this.head, tail = this.tail;
/* 165 */     if (head < tail)
/* 166 */     { for (int i = head; i < tail; i++) {
/* 167 */         if (values[i] == value) return i - head; 
/*     */       }  }
/* 169 */     else { int i; int n; for (i = head, n = values.length; i < n; i++) {
/* 170 */         if (values[i] == value) return i - head; 
/* 171 */       }  for (i = 0; i < tail; i++) {
/* 172 */         if (values[i] == value) return i + values.length - head; 
/*     */       }  }
/* 174 */      return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeValue(long value) {
/* 180 */     int index = indexOf(value);
/* 181 */     if (index == -1) return false; 
/* 182 */     removeIndex(index);
/* 183 */     return true;
/*     */   }
/*     */   
/*     */   public long removeIndex(int index) {
/*     */     long value;
/* 188 */     if (index < 0) throw new IndexOutOfBoundsException("index can't be < 0: " + index); 
/* 189 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size);
/*     */     
/* 191 */     long[] values = this.values;
/* 192 */     int head = this.head, tail = this.tail;
/* 193 */     index += head;
/*     */     
/* 195 */     if (head < tail) {
/* 196 */       value = values[index];
/* 197 */       System.arraycopy(values, index + 1, values, index, tail - index);
/* 198 */       this.tail--;
/* 199 */     } else if (index >= values.length) {
/* 200 */       index -= values.length;
/* 201 */       value = values[index];
/* 202 */       System.arraycopy(values, index + 1, values, index, tail - index);
/* 203 */       this.tail--;
/*     */     } else {
/* 205 */       value = values[index];
/* 206 */       System.arraycopy(values, head, values, head + 1, index - head);
/* 207 */       this.head++;
/* 208 */       if (this.head == values.length) {
/* 209 */         this.head = 0;
/*     */       }
/*     */     } 
/* 212 */     this.size--;
/* 213 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 218 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 223 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long first() {
/* 231 */     if (this.size == 0)
/*     */     {
/* 233 */       throw new NoSuchElementException("Queue is empty.");
/*     */     }
/* 235 */     return this.values[this.head];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long last() {
/* 243 */     if (this.size == 0)
/*     */     {
/* 245 */       throw new NoSuchElementException("Queue is empty.");
/*     */     }
/* 247 */     long[] values = this.values;
/* 248 */     int tail = this.tail;
/* 249 */     tail--;
/* 250 */     if (tail == -1) {
/* 251 */       tail = values.length - 1;
/*     */     }
/* 253 */     return values[tail];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long get(int index) {
/* 260 */     if (index < 0) throw new IndexOutOfBoundsException("index can't be < 0: " + index); 
/* 261 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 262 */     long[] values = this.values;
/*     */     
/* 264 */     int i = this.head + index;
/* 265 */     if (i >= values.length) {
/* 266 */       i -= values.length;
/*     */     }
/* 268 */     return values[i];
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 273 */     if (this.size == 0)
/*     */       return; 
/* 275 */     this.head = 0;
/* 276 */     this.tail = 0;
/* 277 */     this.size = 0;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 281 */     if (this.size == 0) {
/* 282 */       return "[]";
/*     */     }
/* 284 */     long[] values = this.values;
/* 285 */     int head = this.head;
/* 286 */     int tail = this.tail;
/*     */     
/* 288 */     StringBuilder sb = new StringBuilder(64);
/* 289 */     sb.append('[');
/* 290 */     sb.append(values[head]); int i;
/* 291 */     for (i = (head + 1) % values.length; i != tail; i = (i + 1) % values.length) {
/* 292 */       sb.append(", ").append(values[i]);
/*     */     }
/* 294 */     sb.append(']');
/* 295 */     return sb.toString();
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 299 */     if (this.size == 0) return ""; 
/* 300 */     long[] values = this.values;
/* 301 */     int head = this.head;
/* 302 */     int tail = this.tail;
/*     */     
/* 304 */     StringBuilder sb = new StringBuilder(64);
/* 305 */     sb.append(values[head]); int i;
/* 306 */     for (i = (head + 1) % values.length; i != tail; i = (i + 1) % values.length)
/* 307 */       sb.append(separator).append(values[i]); 
/* 308 */     return sb.toString();
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 312 */     int size = this.size;
/* 313 */     long[] values = this.values;
/* 314 */     int backingLength = values.length;
/* 315 */     int index = this.head;
/*     */     
/* 317 */     int hash = size + 1;
/* 318 */     for (int s = 0; s < size; s++) {
/* 319 */       long value = values[index];
/*     */       
/* 321 */       hash += (int)(value ^ value >>> 32L) * 31;
/*     */       
/* 323 */       index++;
/* 324 */       if (index == backingLength) index = 0;
/*     */     
/*     */     } 
/* 327 */     return hash;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 331 */     if (this == o) return true; 
/* 332 */     if (o == null || !(o instanceof LongQueue)) return false;
/*     */     
/* 334 */     LongQueue q = (LongQueue)o;
/* 335 */     int size = this.size;
/*     */     
/* 337 */     if (q.size != size) return false;
/*     */     
/* 339 */     long[] myValues = this.values;
/* 340 */     int myBackingLength = myValues.length;
/* 341 */     long[] itsValues = q.values;
/* 342 */     int itsBackingLength = itsValues.length;
/*     */     
/* 344 */     int myIndex = this.head;
/* 345 */     int itsIndex = q.head;
/* 346 */     for (int s = 0; s < size; s++) {
/* 347 */       if (myValues[myIndex] != itsValues[itsIndex]) return false; 
/* 348 */       myIndex++;
/* 349 */       itsIndex++;
/* 350 */       if (myIndex == myBackingLength) myIndex = 0; 
/* 351 */       if (itsIndex == itsBackingLength) itsIndex = 0; 
/*     */     } 
/* 353 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\LongQueue.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */