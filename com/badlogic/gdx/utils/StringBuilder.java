/*      */ package com.badlogic.gdx.utils;
/*      */ 
/*      */ import java.io.IOException;
/*      */ import java.util.Arrays;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class StringBuilder
/*      */   implements Appendable, CharSequence
/*      */ {
/*      */   static final int INITIAL_CAPACITY = 16;
/*      */   public char[] chars;
/*      */   public int length;
/*   33 */   private static final char[] digits = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
/*      */ 
/*      */   
/*      */   public static int numChars(int value, int radix) {
/*   37 */     int result = (value < 0) ? 2 : 1;
/*   38 */     while ((value /= radix) != 0)
/*   39 */       result++; 
/*   40 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public static int numChars(long value, int radix) {
/*   45 */     int result = (value < 0L) ? 2 : 1;
/*   46 */     while ((value /= radix) != 0L)
/*   47 */       result++; 
/*   48 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final char[] getValue() {
/*   55 */     return this.chars;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder() {
/*   62 */     this.chars = new char[16];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder(int capacity) {
/*   71 */     if (capacity < 0) {
/*   72 */       throw new NegativeArraySizeException();
/*      */     }
/*   74 */     this.chars = new char[capacity];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder(CharSequence seq) {
/*   83 */     this(seq.toString());
/*      */   }
/*      */   
/*      */   public StringBuilder(StringBuilder builder) {
/*   87 */     this.length = builder.length;
/*   88 */     this.chars = new char[this.length + 16];
/*   89 */     System.arraycopy(builder.chars, 0, this.chars, 0, this.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder(String string) {
/*   98 */     this.length = string.length();
/*   99 */     this.chars = new char[this.length + 16];
/*  100 */     string.getChars(0, this.length, this.chars, 0);
/*      */   }
/*      */   
/*      */   private void enlargeBuffer(int min) {
/*  104 */     int newSize = (this.chars.length >> 1) + this.chars.length + 2;
/*  105 */     char[] newData = new char[(min > newSize) ? min : newSize];
/*  106 */     System.arraycopy(this.chars, 0, newData, 0, this.length);
/*  107 */     this.chars = newData;
/*      */   }
/*      */   
/*      */   final void appendNull() {
/*  111 */     int newSize = this.length + 4;
/*  112 */     if (newSize > this.chars.length) {
/*  113 */       enlargeBuffer(newSize);
/*      */     }
/*  115 */     this.chars[this.length++] = 'n';
/*  116 */     this.chars[this.length++] = 'u';
/*  117 */     this.chars[this.length++] = 'l';
/*  118 */     this.chars[this.length++] = 'l';
/*      */   }
/*      */   
/*      */   final void append0(char[] value) {
/*  122 */     int newSize = this.length + value.length;
/*  123 */     if (newSize > this.chars.length) {
/*  124 */       enlargeBuffer(newSize);
/*      */     }
/*  126 */     System.arraycopy(value, 0, this.chars, this.length, value.length);
/*  127 */     this.length = newSize;
/*      */   }
/*      */ 
/*      */   
/*      */   final void append0(char[] value, int offset, int length) {
/*  132 */     if (offset > value.length || offset < 0) {
/*  133 */       throw new ArrayIndexOutOfBoundsException("Offset out of bounds: " + offset);
/*      */     }
/*  135 */     if (length < 0 || value.length - offset < length) {
/*  136 */       throw new ArrayIndexOutOfBoundsException("Length out of bounds: " + length);
/*      */     }
/*      */     
/*  139 */     int newSize = this.length + length;
/*  140 */     if (newSize > this.chars.length) {
/*  141 */       enlargeBuffer(newSize);
/*      */     }
/*  143 */     System.arraycopy(value, offset, this.chars, this.length, length);
/*  144 */     this.length = newSize;
/*      */   }
/*      */   
/*      */   final void append0(char ch) {
/*  148 */     if (this.length == this.chars.length) {
/*  149 */       enlargeBuffer(this.length + 1);
/*      */     }
/*  151 */     this.chars[this.length++] = ch;
/*      */   }
/*      */   
/*      */   final void append0(String string) {
/*  155 */     if (string == null) {
/*  156 */       appendNull();
/*      */       return;
/*      */     } 
/*  159 */     int adding = string.length();
/*  160 */     int newSize = this.length + adding;
/*  161 */     if (newSize > this.chars.length) {
/*  162 */       enlargeBuffer(newSize);
/*      */     }
/*  164 */     string.getChars(0, adding, this.chars, this.length);
/*  165 */     this.length = newSize;
/*      */   }
/*      */   
/*      */   final void append0(CharSequence s, int start, int end) {
/*  169 */     if (s == null) {
/*  170 */       s = "null";
/*      */     }
/*  172 */     if (start < 0 || end < 0 || start > end || end > s.length()) {
/*  173 */       throw new IndexOutOfBoundsException();
/*      */     }
/*      */     
/*  176 */     append0(s.subSequence(start, end).toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int capacity() {
/*  185 */     return this.chars.length;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public char charAt(int index) {
/*  194 */     if (index < 0 || index >= this.length) {
/*  195 */       throw new StringIndexOutOfBoundsException(index);
/*      */     }
/*  197 */     return this.chars[index];
/*      */   }
/*      */   
/*      */   final void delete0(int start, int end) {
/*  201 */     if (start >= 0) {
/*  202 */       if (end > this.length) {
/*  203 */         end = this.length;
/*      */       }
/*  205 */       if (end == start) {
/*      */         return;
/*      */       }
/*  208 */       if (end > start) {
/*  209 */         int count = this.length - end;
/*  210 */         if (count >= 0) System.arraycopy(this.chars, end, this.chars, start, count); 
/*  211 */         this.length -= end - start;
/*      */         return;
/*      */       } 
/*      */     } 
/*  215 */     throw new StringIndexOutOfBoundsException();
/*      */   }
/*      */   
/*      */   final void deleteCharAt0(int location) {
/*  219 */     if (0 > location || location >= this.length) {
/*  220 */       throw new StringIndexOutOfBoundsException(location);
/*      */     }
/*  222 */     int count = this.length - location - 1;
/*  223 */     if (count > 0) {
/*  224 */       System.arraycopy(this.chars, location + 1, this.chars, location, count);
/*      */     }
/*  226 */     this.length--;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void ensureCapacity(int min) {
/*  236 */     if (min > this.chars.length) {
/*  237 */       int twice = (this.chars.length << 1) + 2;
/*  238 */       enlargeBuffer((twice > min) ? twice : min);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getChars(int start, int end, char[] dest, int destStart) {
/*  252 */     if (start > this.length || end > this.length || start > end) {
/*  253 */       throw new StringIndexOutOfBoundsException();
/*      */     }
/*  255 */     System.arraycopy(this.chars, start, dest, destStart, end - start);
/*      */   }
/*      */   
/*      */   final void insert0(int index, char[] value) {
/*  259 */     if (0 > index || index > this.length) {
/*  260 */       throw new StringIndexOutOfBoundsException(index);
/*      */     }
/*  262 */     if (value.length != 0) {
/*  263 */       move(value.length, index);
/*  264 */       System.arraycopy(value, 0, value, index, value.length);
/*  265 */       this.length += value.length;
/*      */     } 
/*      */   }
/*      */   
/*      */   final void insert0(int index, char[] value, int start, int length) {
/*  270 */     if (0 <= index && index <= length) {
/*      */       
/*  272 */       if (start >= 0 && 0 <= length && length <= value.length - start) {
/*  273 */         if (length != 0) {
/*  274 */           move(length, index);
/*  275 */           System.arraycopy(value, start, this.chars, index, length);
/*  276 */           this.length += length;
/*      */         } 
/*      */         return;
/*      */       } 
/*  280 */       throw new StringIndexOutOfBoundsException("offset " + start + ", length " + length + ", char[].length " + value.length);
/*      */     } 
/*  282 */     throw new StringIndexOutOfBoundsException(index);
/*      */   }
/*      */   
/*      */   final void insert0(int index, char ch) {
/*  286 */     if (0 > index || index > this.length)
/*      */     {
/*  288 */       throw new ArrayIndexOutOfBoundsException(index);
/*      */     }
/*  290 */     move(1, index);
/*  291 */     this.chars[index] = ch;
/*  292 */     this.length++;
/*      */   }
/*      */   
/*      */   final void insert0(int index, String string) {
/*  296 */     if (0 <= index && index <= this.length) {
/*  297 */       if (string == null) {
/*  298 */         string = "null";
/*      */       }
/*  300 */       int min = string.length();
/*  301 */       if (min != 0) {
/*  302 */         move(min, index);
/*  303 */         string.getChars(0, min, this.chars, index);
/*  304 */         this.length += min;
/*      */       } 
/*      */     } else {
/*  307 */       throw new StringIndexOutOfBoundsException(index);
/*      */     } 
/*      */   }
/*      */   
/*      */   final void insert0(int index, CharSequence s, int start, int end) {
/*  312 */     if (s == null) {
/*  313 */       s = "null";
/*      */     }
/*  315 */     if (index < 0 || index > this.length || start < 0 || end < 0 || start > end || end > s.length()) {
/*  316 */       throw new IndexOutOfBoundsException();
/*      */     }
/*  318 */     insert0(index, s.subSequence(start, end).toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int length() {
/*  325 */     return this.length;
/*      */   }
/*      */   
/*      */   private void move(int size, int index) {
/*  329 */     if (this.chars.length - this.length >= size) {
/*  330 */       System.arraycopy(this.chars, index, this.chars, index + size, this.length - index);
/*      */       return;
/*      */     } 
/*  333 */     int a = this.length + size, b = (this.chars.length << 1) + 2;
/*  334 */     int newSize = (a > b) ? a : b;
/*  335 */     char[] newData = new char[newSize];
/*  336 */     System.arraycopy(this.chars, 0, newData, 0, index);
/*      */     
/*  338 */     System.arraycopy(this.chars, index, newData, index + size, this.length - index);
/*  339 */     this.chars = newData;
/*      */   }
/*      */   
/*      */   final void replace0(int start, int end, String string) {
/*  343 */     if (start >= 0) {
/*  344 */       if (end > this.length) {
/*  345 */         end = this.length;
/*      */       }
/*  347 */       if (end > start) {
/*  348 */         int stringLength = string.length();
/*  349 */         int diff = end - start - stringLength;
/*  350 */         if (diff > 0) {
/*      */           
/*  352 */           System.arraycopy(this.chars, end, this.chars, start + stringLength, this.length - end);
/*  353 */         } else if (diff < 0) {
/*      */           
/*  355 */           move(-diff, end);
/*      */         } 
/*  357 */         string.getChars(0, stringLength, this.chars, start);
/*  358 */         this.length -= diff;
/*      */         return;
/*      */       } 
/*  361 */       if (start == end) {
/*  362 */         if (string == null) {
/*  363 */           throw new NullPointerException();
/*      */         }
/*  365 */         insert0(start, string);
/*      */         return;
/*      */       } 
/*      */     } 
/*  369 */     throw new StringIndexOutOfBoundsException();
/*      */   }
/*      */   
/*      */   final void reverse0() {
/*  373 */     if (this.length < 2) {
/*      */       return;
/*      */     }
/*  376 */     int end = this.length - 1;
/*  377 */     char frontHigh = this.chars[0];
/*  378 */     char endLow = this.chars[end];
/*  379 */     boolean allowFrontSur = true, allowEndSur = true;
/*  380 */     for (int i = 0, mid = this.length / 2; i < mid; i++, end--) {
/*  381 */       char frontLow = this.chars[i + 1];
/*  382 */       char endHigh = this.chars[end - 1];
/*  383 */       boolean surAtFront = (allowFrontSur && frontLow >= '?' && frontLow <= '?' && frontHigh >= '?' && frontHigh <= '?');
/*      */       
/*  385 */       if (surAtFront && this.length < 3) {
/*      */         return;
/*      */       }
/*  388 */       boolean surAtEnd = (allowEndSur && endHigh >= '?' && endHigh <= '?' && endLow >= '?' && endLow <= '?');
/*  389 */       allowFrontSur = allowEndSur = true;
/*  390 */       if (surAtFront == surAtEnd) {
/*  391 */         if (surAtFront) {
/*      */           
/*  393 */           this.chars[end] = frontLow;
/*  394 */           this.chars[end - 1] = frontHigh;
/*  395 */           this.chars[i] = endHigh;
/*  396 */           this.chars[i + 1] = endLow;
/*  397 */           frontHigh = this.chars[i + 2];
/*  398 */           endLow = this.chars[end - 2];
/*  399 */           i++;
/*  400 */           end--;
/*      */         } else {
/*      */           
/*  403 */           this.chars[end] = frontHigh;
/*  404 */           this.chars[i] = endLow;
/*  405 */           frontHigh = frontLow;
/*  406 */           endLow = endHigh;
/*      */         }
/*      */       
/*  409 */       } else if (surAtFront) {
/*      */         
/*  411 */         this.chars[end] = frontLow;
/*  412 */         this.chars[i] = endLow;
/*  413 */         endLow = endHigh;
/*  414 */         allowFrontSur = false;
/*      */       } else {
/*      */         
/*  417 */         this.chars[end] = frontHigh;
/*  418 */         this.chars[i] = endHigh;
/*  419 */         frontHigh = frontLow;
/*  420 */         allowEndSur = false;
/*      */       } 
/*      */     } 
/*      */     
/*  424 */     if ((this.length & 0x1) == 1 && (!allowFrontSur || !allowEndSur)) {
/*  425 */       this.chars[end] = allowFrontSur ? endLow : frontHigh;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCharAt(int index, char ch) {
/*  435 */     if (0 > index || index >= this.length) {
/*  436 */       throw new StringIndexOutOfBoundsException(index);
/*      */     }
/*  438 */     this.chars[index] = ch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLength(int newLength) {
/*  448 */     if (newLength < 0) {
/*  449 */       throw new StringIndexOutOfBoundsException(newLength);
/*      */     }
/*  451 */     if (newLength > this.chars.length) {
/*  452 */       enlargeBuffer(newLength);
/*      */     }
/*  454 */     else if (this.length < newLength) {
/*  455 */       Arrays.fill(this.chars, this.length, newLength, false);
/*      */     } 
/*      */     
/*  458 */     this.length = newLength;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String substring(int start) {
/*  467 */     if (0 <= start && start <= this.length) {
/*  468 */       if (start == this.length) {
/*  469 */         return "";
/*      */       }
/*      */ 
/*      */       
/*  473 */       return new String(this.chars, start, this.length - start);
/*      */     } 
/*  475 */     throw new StringIndexOutOfBoundsException(start);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String substring(int start, int end) {
/*  486 */     if (0 <= start && start <= end && end <= this.length) {
/*  487 */       if (start == end) {
/*  488 */         return "";
/*      */       }
/*      */ 
/*      */       
/*  492 */       return new String(this.chars, start, end - start);
/*      */     } 
/*  494 */     throw new StringIndexOutOfBoundsException();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/*  501 */     if (this.length == 0) return ""; 
/*  502 */     return new String(this.chars, 0, this.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CharSequence subSequence(int start, int end) {
/*  514 */     return substring(start, end);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int indexOf(String string) {
/*  525 */     return indexOf(string, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int indexOf(String subString, int start) {
/*  537 */     if (start < 0) {
/*  538 */       start = 0;
/*      */     }
/*  540 */     int subCount = subString.length();
/*  541 */     if (subCount == 0) return (start < this.length || start == 0) ? start : this.length; 
/*  542 */     int maxIndex = this.length - subCount;
/*  543 */     if (start > maxIndex) return -1; 
/*  544 */     char firstChar = subString.charAt(0);
/*      */     while (true) {
/*  546 */       int i = start;
/*  547 */       boolean found = false;
/*  548 */       for (; i <= maxIndex; i++) {
/*  549 */         if (this.chars[i] == firstChar) {
/*  550 */           found = true;
/*      */           break;
/*      */         } 
/*      */       } 
/*  554 */       if (!found) return -1; 
/*  555 */       int o1 = i, o2 = 0;
/*  556 */       while (++o2 < subCount && this.chars[++o1] == subString.charAt(o2));
/*      */ 
/*      */       
/*  559 */       if (o2 == subCount) return i; 
/*  560 */       start = i + 1;
/*      */     } 
/*      */   }
/*      */   
/*      */   public int indexOfIgnoreCase(String subString, int start) {
/*  565 */     if (start < 0) {
/*  566 */       start = 0;
/*      */     }
/*  568 */     int subCount = subString.length();
/*  569 */     if (subCount == 0) return (start < this.length || start == 0) ? start : this.length; 
/*  570 */     int maxIndex = this.length - subCount;
/*  571 */     if (start > maxIndex) return -1; 
/*  572 */     char firstUpper = Character.toUpperCase(subString.charAt(0));
/*  573 */     char firstLower = Character.toLowerCase(firstUpper);
/*      */     while (true) {
/*  575 */       int i = start;
/*  576 */       boolean found = false;
/*  577 */       for (; i <= maxIndex; i++) {
/*  578 */         char c = this.chars[i];
/*  579 */         if (c == firstUpper || c == firstLower) {
/*  580 */           found = true;
/*      */           break;
/*      */         } 
/*      */       } 
/*  584 */       if (!found) return -1; 
/*  585 */       int o1 = i, o2 = 0;
/*  586 */       while (++o2 < subCount) {
/*  587 */         char c = this.chars[++o1];
/*  588 */         char upper = Character.toUpperCase(subString.charAt(o2));
/*  589 */         if (c != upper && c != Character.toLowerCase(upper))
/*      */           break; 
/*  591 */       }  if (o2 == subCount) return i; 
/*  592 */       start = i + 1;
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean contains(String subString) {
/*  597 */     return (indexOf(subString, 0) != -1);
/*      */   }
/*      */   
/*      */   public boolean containsIgnoreCase(String subString) {
/*  601 */     return (indexOfIgnoreCase(subString, 0) != -1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int lastIndexOf(String string) {
/*  613 */     return lastIndexOf(string, this.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int lastIndexOf(String subString, int start) {
/*  626 */     int subCount = subString.length();
/*  627 */     if (subCount <= this.length && start >= 0) {
/*  628 */       if (subCount > 0) {
/*  629 */         if (start > this.length - subCount) {
/*  630 */           start = this.length - subCount;
/*      */         }
/*      */         
/*  633 */         char firstChar = subString.charAt(0);
/*      */         while (true) {
/*  635 */           int i = start;
/*  636 */           boolean found = false;
/*  637 */           for (; i >= 0; i--) {
/*  638 */             if (this.chars[i] == firstChar) {
/*  639 */               found = true;
/*      */               break;
/*      */             } 
/*      */           } 
/*  643 */           if (!found) {
/*  644 */             return -1;
/*      */           }
/*  646 */           int o1 = i, o2 = 0;
/*  647 */           while (++o2 < subCount && this.chars[++o1] == subString.charAt(o2));
/*      */ 
/*      */           
/*  650 */           if (o2 == subCount) {
/*  651 */             return i;
/*      */           }
/*  653 */           start = i - 1;
/*      */         } 
/*      */       } 
/*  656 */       return (start < this.length) ? start : this.length;
/*      */     } 
/*  658 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void trimToSize() {
/*  666 */     if (this.length < this.chars.length) {
/*  667 */       char[] newValue = new char[this.length];
/*  668 */       System.arraycopy(this.chars, 0, newValue, 0, this.length);
/*  669 */       this.chars = newValue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int codePointAt(int index) {
/*  682 */     if (index < 0 || index >= this.length) {
/*  683 */       throw new StringIndexOutOfBoundsException(index);
/*      */     }
/*  685 */     return Character.codePointAt(this.chars, index, this.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int codePointBefore(int index) {
/*  697 */     if (index < 1 || index > this.length) {
/*  698 */       throw new StringIndexOutOfBoundsException(index);
/*      */     }
/*  700 */     return Character.codePointBefore(this.chars, index);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int codePointCount(int beginIndex, int endIndex) {
/*  714 */     if (beginIndex < 0 || endIndex > this.length || beginIndex > endIndex) {
/*  715 */       throw new StringIndexOutOfBoundsException();
/*      */     }
/*  717 */     return Character.codePointCount(this.chars, beginIndex, endIndex - beginIndex);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int offsetByCodePoints(int index, int codePointOffset) {
/*  731 */     return Character.offsetByCodePoints(this.chars, 0, this.length, index, codePointOffset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(boolean b) {
/*  741 */     append0(b ? "true" : "false");
/*  742 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(char c) {
/*  752 */     append0(c);
/*  753 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(int value) {
/*  763 */     return append(value, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(int value, int minLength) {
/*  774 */     return append(value, minLength, '0');
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(int value, int minLength, char prefix) {
/*  786 */     if (value == Integer.MIN_VALUE) {
/*  787 */       append0("-2147483648");
/*  788 */       return this;
/*      */     } 
/*  790 */     if (value < 0) {
/*  791 */       append0('-');
/*  792 */       value = -value;
/*      */     } 
/*  794 */     if (minLength > 1)
/*  795 */       for (int j = minLength - numChars(value, 10); j > 0; j--) {
/*  796 */         append(prefix);
/*      */       } 
/*  798 */     if (value >= 10000) {
/*  799 */       if (value >= 1000000000) append0(digits[(int)(value % 10000000000L / 1000000000L)]); 
/*  800 */       if (value >= 100000000) append0(digits[value % 1000000000 / 100000000]); 
/*  801 */       if (value >= 10000000) append0(digits[value % 100000000 / 10000000]); 
/*  802 */       if (value >= 1000000) append0(digits[value % 10000000 / 1000000]); 
/*  803 */       if (value >= 100000) append0(digits[value % 1000000 / 100000]); 
/*  804 */       append0(digits[value % 100000 / 10000]);
/*      */     } 
/*  806 */     if (value >= 1000) append0(digits[value % 10000 / 1000]); 
/*  807 */     if (value >= 100) append0(digits[value % 1000 / 100]); 
/*  808 */     if (value >= 10) append0(digits[value % 100 / 10]); 
/*  809 */     append0(digits[value % 10]);
/*  810 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(long value) {
/*  819 */     return append(value, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(long value, int minLength) {
/*  829 */     return append(value, minLength, '0');
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(long value, int minLength, char prefix) {
/*  840 */     if (value == Long.MIN_VALUE) {
/*  841 */       append0("-9223372036854775808");
/*  842 */       return this;
/*      */     } 
/*  844 */     if (value < 0L) {
/*  845 */       append0('-');
/*  846 */       value = -value;
/*      */     } 
/*  848 */     if (minLength > 1)
/*  849 */       for (int j = minLength - numChars(value, 10); j > 0; j--) {
/*  850 */         append(prefix);
/*      */       } 
/*  852 */     if (value >= 10000L) {
/*  853 */       if (value >= 1000000000000000000L) append0(digits[(int)(value % 1.0E19D / 1.0E18D)]); 
/*  854 */       if (value >= 100000000000000000L) append0(digits[(int)(value % 1000000000000000000L / 100000000000000000L)]); 
/*  855 */       if (value >= 10000000000000000L) append0(digits[(int)(value % 100000000000000000L / 10000000000000000L)]); 
/*  856 */       if (value >= 1000000000000000L) append0(digits[(int)(value % 10000000000000000L / 1000000000000000L)]); 
/*  857 */       if (value >= 100000000000000L) append0(digits[(int)(value % 1000000000000000L / 100000000000000L)]); 
/*  858 */       if (value >= 10000000000000L) append0(digits[(int)(value % 100000000000000L / 10000000000000L)]); 
/*  859 */       if (value >= 1000000000000L) append0(digits[(int)(value % 10000000000000L / 1000000000000L)]); 
/*  860 */       if (value >= 100000000000L) append0(digits[(int)(value % 1000000000000L / 100000000000L)]); 
/*  861 */       if (value >= 10000000000L) append0(digits[(int)(value % 100000000000L / 10000000000L)]); 
/*  862 */       if (value >= 1000000000L) append0(digits[(int)(value % 10000000000L / 1000000000L)]); 
/*  863 */       if (value >= 100000000L) append0(digits[(int)(value % 1000000000L / 100000000L)]); 
/*  864 */       if (value >= 10000000L) append0(digits[(int)(value % 100000000L / 10000000L)]); 
/*  865 */       if (value >= 1000000L) append0(digits[(int)(value % 10000000L / 1000000L)]); 
/*  866 */       if (value >= 100000L) append0(digits[(int)(value % 1000000L / 100000L)]); 
/*  867 */       append0(digits[(int)(value % 100000L / 10000L)]);
/*      */     } 
/*  869 */     if (value >= 1000L) append0(digits[(int)(value % 10000L / 1000L)]); 
/*  870 */     if (value >= 100L) append0(digits[(int)(value % 1000L / 100L)]); 
/*  871 */     if (value >= 10L) append0(digits[(int)(value % 100L / 10L)]); 
/*  872 */     append0(digits[(int)(value % 10L)]);
/*  873 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(float f) {
/*  882 */     append0(Float.toString(f));
/*  883 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(double d) {
/*  893 */     append0(Double.toString(d));
/*  894 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(Object obj) {
/*  904 */     if (obj == null) {
/*  905 */       appendNull();
/*      */     } else {
/*  907 */       append0(obj.toString());
/*      */     } 
/*  909 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(String str) {
/*  917 */     append0(str);
/*  918 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder appendLine(String str) {
/*  927 */     append0(str);
/*  928 */     append0('\n');
/*  929 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(char[] ch) {
/*  939 */     append0(ch);
/*  940 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(char[] str, int offset, int len) {
/*  953 */     append0(str, offset, len);
/*  954 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(CharSequence csq) {
/*  963 */     if (csq == null) {
/*  964 */       appendNull();
/*  965 */     } else if (csq instanceof StringBuilder) {
/*  966 */       StringBuilder builder = (StringBuilder)csq;
/*  967 */       append0(builder.chars, 0, builder.length);
/*      */     } else {
/*  969 */       append0(csq.toString());
/*      */     } 
/*  971 */     return this;
/*      */   }
/*      */   
/*      */   public StringBuilder append(StringBuilder builder) {
/*  975 */     if (builder == null) {
/*  976 */       appendNull();
/*      */     } else {
/*  978 */       append0(builder.chars, 0, builder.length);
/*  979 */     }  return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder append(CharSequence csq, int start, int end) {
/*  992 */     append0(csq, start, end);
/*  993 */     return this;
/*      */   }
/*      */   
/*      */   public StringBuilder append(StringBuilder builder, int start, int end) {
/*  997 */     if (builder == null) {
/*  998 */       appendNull();
/*      */     } else {
/* 1000 */       append0(builder.chars, start, end);
/* 1001 */     }  return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder appendCodePoint(int codePoint) {
/* 1011 */     append0(Character.toChars(codePoint));
/* 1012 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder delete(int start, int end) {
/* 1023 */     delete0(start, end);
/* 1024 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder deleteCharAt(int index) {
/* 1034 */     deleteCharAt0(index);
/* 1035 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public void clear() {
/* 1040 */     this.length = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, boolean b) {
/* 1052 */     insert0(offset, b ? "true" : "false");
/* 1053 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, char c) {
/* 1065 */     insert0(offset, c);
/* 1066 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, int i) {
/* 1078 */     insert0(offset, Integer.toString(i));
/* 1079 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, long l) {
/* 1091 */     insert0(offset, Long.toString(l));
/* 1092 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, float f) {
/* 1104 */     insert0(offset, Float.toString(f));
/* 1105 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, double d) {
/* 1117 */     insert0(offset, Double.toString(d));
/* 1118 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, Object obj) {
/* 1130 */     insert0(offset, (obj == null) ? "null" : obj.toString());
/* 1131 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, String str) {
/* 1142 */     insert0(offset, str);
/* 1143 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, char[] ch) {
/* 1155 */     insert0(offset, ch);
/* 1156 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, char[] str, int strOffset, int strLen) {
/* 1171 */     insert0(offset, str, strOffset, strLen);
/* 1172 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, CharSequence s) {
/* 1185 */     insert0(offset, (s == null) ? "null" : s.toString());
/* 1186 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder insert(int offset, CharSequence s, int start, int end) {
/* 1202 */     insert0(offset, s, start, end);
/* 1203 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StringBuilder replace(int start, int end, String str) {
/* 1216 */     replace0(start, end, str);
/* 1217 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public StringBuilder replace(String find, String replace) {
/* 1222 */     int findLength = find.length(), replaceLength = replace.length();
/* 1223 */     int index = 0;
/*      */     while (true) {
/* 1225 */       index = indexOf(find, index);
/* 1226 */       if (index == -1)
/* 1227 */         break;  replace0(index, index + findLength, replace);
/* 1228 */       index += replaceLength;
/*      */     } 
/* 1230 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public StringBuilder replace(char find, String replace) {
/* 1235 */     int replaceLength = replace.length();
/* 1236 */     int index = 0;
/*      */     
/*      */     while (true) {
/* 1239 */       if (index == this.length) return this; 
/* 1240 */       if (this.chars[index] == find) {
/*      */ 
/*      */         
/* 1243 */         replace0(index, index + 1, replace);
/* 1244 */         index += replaceLength;
/*      */         continue;
/*      */       } 
/*      */       index++;
/*      */     } 
/*      */   }
/*      */   
/*      */   public StringBuilder reverse() {
/* 1252 */     reverse0();
/* 1253 */     return this;
/*      */   }
/*      */   
/*      */   public boolean isEmpty() {
/* 1257 */     return (this.length == 0);
/*      */   }
/*      */   
/*      */   public boolean notEmpty() {
/* 1261 */     return (this.length != 0);
/*      */   }
/*      */   
/*      */   public int hashCode() {
/* 1265 */     int result = 31 + this.length;
/* 1266 */     for (int index = 0; index < this.length; index++)
/* 1267 */       result = 31 * result + this.chars[index]; 
/* 1268 */     return result;
/*      */   }
/*      */   
/*      */   public boolean equals(Object obj) {
/* 1272 */     if (this == obj) return true; 
/* 1273 */     if (obj == null) return false; 
/* 1274 */     if (getClass() != obj.getClass()) return false; 
/* 1275 */     StringBuilder other = (StringBuilder)obj;
/* 1276 */     int length = this.length;
/* 1277 */     if (length != other.length) return false; 
/* 1278 */     char[] chars = this.chars, chars2 = other.chars;
/* 1279 */     for (int i = 0; i < length; i++) {
/* 1280 */       if (chars[i] != chars2[i]) return false; 
/* 1281 */     }  return true;
/*      */   }
/*      */   
/*      */   public boolean equalsIgnoreCase(@Null StringBuilder other) {
/* 1285 */     if (this == other) return true; 
/* 1286 */     if (other == null) return false; 
/* 1287 */     int length = this.length;
/* 1288 */     if (length != other.length) return false; 
/* 1289 */     char[] chars = this.chars, chars2 = other.chars;
/* 1290 */     for (int i = 0; i < length; i++) {
/* 1291 */       char c = chars[i];
/* 1292 */       char upper = Character.toUpperCase(chars2[i]);
/* 1293 */       if (c != upper && c != Character.toLowerCase(upper)) return false; 
/*      */     } 
/* 1295 */     return true;
/*      */   }
/*      */   
/*      */   public boolean equalsIgnoreCase(@Null String other) {
/* 1299 */     if (other == null) return false; 
/* 1300 */     int length = this.length;
/* 1301 */     if (length != other.length()) return false; 
/* 1302 */     char[] chars = this.chars;
/* 1303 */     for (int i = 0; i < length; i++) {
/* 1304 */       char c = chars[i];
/* 1305 */       char upper = Character.toUpperCase(other.charAt(i));
/* 1306 */       if (c != upper && c != Character.toLowerCase(upper)) return false; 
/*      */     } 
/* 1308 */     return true;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\StringBuilder.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */