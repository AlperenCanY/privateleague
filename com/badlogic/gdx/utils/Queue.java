/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.utils.reflect.ArrayReflection;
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
/*     */ public class Queue<T>
/*     */   implements Iterable<T>
/*     */ {
/*     */   protected T[] values;
/*  32 */   protected int head = 0;
/*     */ 
/*     */ 
/*     */   
/*  36 */   protected int tail = 0;
/*     */ 
/*     */   
/*  39 */   public int size = 0;
/*     */   
/*     */   private transient QueueIterable iterable;
/*     */ 
/*     */   
/*     */   public Queue() {
/*  45 */     this(16);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Queue(int initialSize) {
/*  51 */     this.values = (T[])new Object[initialSize];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Queue(int initialSize, Class<T> type) {
/*  58 */     this.values = (T[])ArrayReflection.newInstance(type, initialSize);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addLast(@Null T object) {
/*  64 */     T[] values = this.values;
/*     */     
/*  66 */     if (this.size == values.length) {
/*  67 */       resize(values.length << 1);
/*  68 */       values = this.values;
/*     */     } 
/*     */     
/*  71 */     values[this.tail++] = object;
/*  72 */     if (this.tail == values.length) {
/*  73 */       this.tail = 0;
/*     */     }
/*  75 */     this.size++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addFirst(@Null T object) {
/*  82 */     T[] values = this.values;
/*     */     
/*  84 */     if (this.size == values.length) {
/*  85 */       resize(values.length << 1);
/*  86 */       values = this.values;
/*     */     } 
/*     */     
/*  89 */     int head = this.head;
/*  90 */     head--;
/*  91 */     if (head == -1) {
/*  92 */       head = values.length - 1;
/*     */     }
/*  94 */     values[head] = object;
/*     */     
/*  96 */     this.head = head;
/*  97 */     this.size++;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ensureCapacity(int additional) {
/* 103 */     int needed = this.size + additional;
/* 104 */     if (this.values.length < needed) {
/* 105 */       resize(needed);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void resize(int newSize) {
/* 111 */     T[] values = this.values;
/* 112 */     int head = this.head;
/* 113 */     int tail = this.tail;
/*     */     
/* 115 */     T[] newArray = (T[])ArrayReflection.newInstance(values.getClass().getComponentType(), newSize);
/* 116 */     if (head < tail) {
/*     */       
/* 118 */       System.arraycopy(values, head, newArray, 0, tail - head);
/* 119 */     } else if (this.size > 0) {
/*     */       
/* 121 */       int rest = values.length - head;
/* 122 */       System.arraycopy(values, head, newArray, 0, rest);
/* 123 */       System.arraycopy(values, 0, newArray, rest, tail);
/*     */     } 
/* 125 */     this.values = newArray;
/* 126 */     this.head = 0;
/* 127 */     this.tail = this.size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T removeFirst() {
/* 134 */     if (this.size == 0)
/*     */     {
/* 136 */       throw new NoSuchElementException("Queue is empty.");
/*     */     }
/*     */     
/* 139 */     T[] values = this.values;
/*     */     
/* 141 */     T result = values[this.head];
/* 142 */     values[this.head] = null;
/* 143 */     this.head++;
/* 144 */     if (this.head == values.length) {
/* 145 */       this.head = 0;
/*     */     }
/* 147 */     this.size--;
/*     */     
/* 149 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T removeLast() {
/* 157 */     if (this.size == 0) {
/* 158 */       throw new NoSuchElementException("Queue is empty.");
/*     */     }
/*     */     
/* 161 */     T[] values = this.values;
/* 162 */     int tail = this.tail;
/* 163 */     tail--;
/* 164 */     if (tail == -1) {
/* 165 */       tail = values.length - 1;
/*     */     }
/* 167 */     T result = values[tail];
/* 168 */     values[tail] = null;
/* 169 */     this.tail = tail;
/* 170 */     this.size--;
/*     */     
/* 172 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int indexOf(T value, boolean identity) {
/* 179 */     if (this.size == 0) return -1; 
/* 180 */     T[] values = this.values;
/* 181 */     int head = this.head, tail = this.tail;
/* 182 */     if (identity || value == null)
/* 183 */     { if (head < tail)
/* 184 */       { for (int i = head; i < tail; i++) {
/* 185 */           if (values[i] == value) return i - head; 
/*     */         }  }
/* 187 */       else { int i; int n; for (i = head, n = values.length; i < n; i++) {
/* 188 */           if (values[i] == value) return i - head; 
/* 189 */         }  for (i = 0; i < tail; i++) {
/* 190 */           if (values[i] == value) return i + values.length - head; 
/*     */         }  }
/*     */        }
/* 193 */     else if (head < tail)
/* 194 */     { for (int i = head; i < tail; i++) {
/* 195 */         if (value.equals(values[i])) return i - head; 
/*     */       }  }
/* 197 */     else { int i; int n; for (i = head, n = values.length; i < n; i++) {
/* 198 */         if (value.equals(values[i])) return i - head; 
/* 199 */       }  for (i = 0; i < tail; i++) {
/* 200 */         if (value.equals(values[i])) return i + values.length - head; 
/*     */       }  }
/*     */     
/* 203 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeValue(T value, boolean identity) {
/* 210 */     int index = indexOf(value, identity);
/* 211 */     if (index == -1) return false; 
/* 212 */     removeIndex(index);
/* 213 */     return true;
/*     */   }
/*     */   
/*     */   public T removeIndex(int index) {
/*     */     T value;
/* 218 */     if (index < 0) throw new IndexOutOfBoundsException("index can't be < 0: " + index); 
/* 219 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size);
/*     */     
/* 221 */     T[] values = this.values;
/* 222 */     int head = this.head, tail = this.tail;
/* 223 */     index += head;
/*     */     
/* 225 */     if (head < tail) {
/* 226 */       value = values[index];
/* 227 */       System.arraycopy(values, index + 1, values, index, tail - index);
/* 228 */       values[tail] = null;
/* 229 */       this.tail--;
/* 230 */     } else if (index >= values.length) {
/* 231 */       index -= values.length;
/* 232 */       value = values[index];
/* 233 */       System.arraycopy(values, index + 1, values, index, tail - index);
/* 234 */       this.tail--;
/*     */     } else {
/* 236 */       value = values[index];
/* 237 */       System.arraycopy(values, head, values, head + 1, index - head);
/* 238 */       values[head] = null;
/* 239 */       this.head++;
/* 240 */       if (this.head == values.length) {
/* 241 */         this.head = 0;
/*     */       }
/*     */     } 
/* 244 */     this.size--;
/* 245 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 250 */     return (this.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 255 */     return (this.size == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T first() {
/* 263 */     if (this.size == 0)
/*     */     {
/* 265 */       throw new NoSuchElementException("Queue is empty.");
/*     */     }
/* 267 */     return this.values[this.head];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T last() {
/* 275 */     if (this.size == 0)
/*     */     {
/* 277 */       throw new NoSuchElementException("Queue is empty.");
/*     */     }
/* 279 */     T[] values = this.values;
/* 280 */     int tail = this.tail;
/* 281 */     tail--;
/* 282 */     if (tail == -1) {
/* 283 */       tail = values.length - 1;
/*     */     }
/* 285 */     return values[tail];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T get(int index) {
/* 292 */     if (index < 0) throw new IndexOutOfBoundsException("index can't be < 0: " + index); 
/* 293 */     if (index >= this.size) throw new IndexOutOfBoundsException("index can't be >= size: " + index + " >= " + this.size); 
/* 294 */     T[] values = this.values;
/*     */     
/* 296 */     int i = this.head + index;
/* 297 */     if (i >= values.length) {
/* 298 */       i -= values.length;
/*     */     }
/* 300 */     return values[i];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 306 */     if (this.size == 0)
/* 307 */       return;  T[] values = this.values;
/* 308 */     int head = this.head;
/* 309 */     int tail = this.tail;
/*     */     
/* 311 */     if (head < tail) {
/*     */       
/* 313 */       for (int i = head; i < tail; i++) {
/* 314 */         values[i] = null;
/*     */       }
/*     */     } else {
/*     */       int i;
/* 318 */       for (i = head; i < values.length; i++) {
/* 319 */         values[i] = null;
/*     */       }
/* 321 */       for (i = 0; i < tail; i++) {
/* 322 */         values[i] = null;
/*     */       }
/*     */     } 
/* 325 */     this.head = 0;
/* 326 */     this.tail = 0;
/* 327 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator<T> iterator() {
/* 335 */     if (Collections.allocateIterators) return new QueueIterator<>(this, true); 
/* 336 */     if (this.iterable == null) this.iterable = new QueueIterable<>(this); 
/* 337 */     return this.iterable.iterator();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 341 */     if (this.size == 0) {
/* 342 */       return "[]";
/*     */     }
/* 344 */     T[] values = this.values;
/* 345 */     int head = this.head;
/* 346 */     int tail = this.tail;
/*     */     
/* 348 */     StringBuilder sb = new StringBuilder(64);
/* 349 */     sb.append('[');
/* 350 */     sb.append(values[head]); int i;
/* 351 */     for (i = (head + 1) % values.length; i != tail; i = (i + 1) % values.length) {
/* 352 */       sb.append(", ").append(values[i]);
/*     */     }
/* 354 */     sb.append(']');
/* 355 */     return sb.toString();
/*     */   }
/*     */   
/*     */   public String toString(String separator) {
/* 359 */     if (this.size == 0) return ""; 
/* 360 */     T[] values = this.values;
/* 361 */     int head = this.head;
/* 362 */     int tail = this.tail;
/*     */     
/* 364 */     StringBuilder sb = new StringBuilder(64);
/* 365 */     sb.append(values[head]); int i;
/* 366 */     for (i = (head + 1) % values.length; i != tail; i = (i + 1) % values.length)
/* 367 */       sb.append(separator).append(values[i]); 
/* 368 */     return sb.toString();
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 372 */     int size = this.size;
/* 373 */     T[] values = this.values;
/* 374 */     int backingLength = values.length;
/* 375 */     int index = this.head;
/*     */     
/* 377 */     int hash = size + 1;
/* 378 */     for (int s = 0; s < size; s++) {
/* 379 */       T value = values[index];
/*     */       
/* 381 */       hash *= 31;
/* 382 */       if (value != null) hash += value.hashCode();
/*     */       
/* 384 */       index++;
/* 385 */       if (index == backingLength) index = 0;
/*     */     
/*     */     } 
/* 388 */     return hash;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 392 */     if (this == o) return true; 
/* 393 */     if (o == null || !(o instanceof Queue)) return false;
/*     */     
/* 395 */     Queue<?> q = (Queue)o;
/* 396 */     int size = this.size;
/*     */     
/* 398 */     if (q.size != size) return false;
/*     */     
/* 400 */     T[] myValues = this.values;
/* 401 */     int myBackingLength = myValues.length;
/* 402 */     T[] arrayOfT1 = q.values;
/* 403 */     int itsBackingLength = arrayOfT1.length;
/*     */     
/* 405 */     int myIndex = this.head;
/* 406 */     int itsIndex = q.head;
/* 407 */     for (int s = 0; s < size; ) {
/* 408 */       T myValue = myValues[myIndex];
/* 409 */       Object itsValue = arrayOfT1[itsIndex];
/*     */       
/* 411 */       if ((myValue == null) ? (itsValue == null) : myValue.equals(itsValue)) {
/* 412 */         myIndex++;
/* 413 */         itsIndex++;
/* 414 */         if (myIndex == myBackingLength) myIndex = 0; 
/* 415 */         if (itsIndex == itsBackingLength) itsIndex = 0;  s++;
/*     */       }  return false;
/* 417 */     }  return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equalsIdentity(Object o) {
/* 422 */     if (this == o) return true; 
/* 423 */     if (o == null || !(o instanceof Queue)) return false;
/*     */     
/* 425 */     Queue<?> q = (Queue)o;
/* 426 */     int size = this.size;
/*     */     
/* 428 */     if (q.size != size) return false;
/*     */     
/* 430 */     T[] myValues = this.values;
/* 431 */     int myBackingLength = myValues.length;
/* 432 */     T[] arrayOfT1 = q.values;
/* 433 */     int itsBackingLength = arrayOfT1.length;
/*     */     
/* 435 */     int myIndex = this.head;
/* 436 */     int itsIndex = q.head;
/* 437 */     for (int s = 0; s < size; s++) {
/* 438 */       if (myValues[myIndex] != arrayOfT1[itsIndex]) return false; 
/* 439 */       myIndex++;
/* 440 */       itsIndex++;
/* 441 */       if (myIndex == myBackingLength) myIndex = 0; 
/* 442 */       if (itsIndex == itsBackingLength) itsIndex = 0; 
/*     */     } 
/* 444 */     return true;
/*     */   }
/*     */   
/*     */   public static class QueueIterator<T>
/*     */     implements Iterator<T>, Iterable<T>
/*     */   {
/*     */     private final Queue<T> queue;
/*     */     private final boolean allowRemove;
/*     */     int index;
/*     */     boolean valid = true;
/*     */     
/*     */     public QueueIterator(Queue<T> queue) {
/* 456 */       this(queue, true);
/*     */     }
/*     */     
/*     */     public QueueIterator(Queue<T> queue, boolean allowRemove) {
/* 460 */       this.queue = queue;
/* 461 */       this.allowRemove = allowRemove;
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 465 */       if (!this.valid)
/*     */       {
/* 467 */         throw new GdxRuntimeException("#iterator() cannot be used nested.");
/*     */       }
/* 469 */       return (this.index < this.queue.size);
/*     */     }
/*     */     
/*     */     public T next() {
/* 473 */       if (this.index >= this.queue.size) throw new NoSuchElementException(String.valueOf(this.index)); 
/* 474 */       if (!this.valid)
/*     */       {
/* 476 */         throw new GdxRuntimeException("#iterator() cannot be used nested.");
/*     */       }
/* 478 */       return this.queue.get(this.index++);
/*     */     }
/*     */     
/*     */     public void remove() {
/* 482 */       if (!this.allowRemove) throw new GdxRuntimeException("Remove not allowed."); 
/* 483 */       this.index--;
/* 484 */       this.queue.removeIndex(this.index);
/*     */     }
/*     */     
/*     */     public void reset() {
/* 488 */       this.index = 0;
/*     */     }
/*     */     
/*     */     public Iterator<T> iterator() {
/* 492 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class QueueIterable<T>
/*     */     implements Iterable<T> {
/*     */     private final Queue<T> queue;
/*     */     private final boolean allowRemove;
/*     */     private Queue.QueueIterator iterator1;
/*     */     private Queue.QueueIterator iterator2;
/*     */     
/*     */     public QueueIterable(Queue<T> queue) {
/* 504 */       this(queue, true);
/*     */     }
/*     */     
/*     */     public QueueIterable(Queue<T> queue, boolean allowRemove) {
/* 508 */       this.queue = queue;
/* 509 */       this.allowRemove = allowRemove;
/*     */     }
/*     */ 
/*     */     
/*     */     public Iterator<T> iterator() {
/* 514 */       if (Collections.allocateIterators) return new Queue.QueueIterator<>(this.queue, this.allowRemove);
/*     */ 
/*     */       
/* 517 */       if (this.iterator1 == null) {
/* 518 */         this.iterator1 = new Queue.QueueIterator<>(this.queue, this.allowRemove);
/* 519 */         this.iterator2 = new Queue.QueueIterator<>(this.queue, this.allowRemove);
/*     */       } 
/*     */ 
/*     */       
/* 523 */       if (!this.iterator1.valid) {
/* 524 */         this.iterator1.index = 0;
/* 525 */         this.iterator1.valid = true;
/* 526 */         this.iterator2.valid = false;
/* 527 */         return this.iterator1;
/*     */       } 
/* 529 */       this.iterator2.index = 0;
/* 530 */       this.iterator2.valid = true;
/* 531 */       this.iterator1.valid = false;
/* 532 */       return this.iterator2;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Queue.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */