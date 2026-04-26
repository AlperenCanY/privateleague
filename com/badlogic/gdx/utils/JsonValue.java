/*      */ package com.badlogic.gdx.utils;
/*      */ 
/*      */ import java.io.IOException;
/*      */ import java.io.Writer;
/*      */ import java.util.Iterator;
/*      */ import java.util.NoSuchElementException;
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
/*      */ public class JsonValue
/*      */   implements Iterable<JsonValue>
/*      */ {
/*      */   private ValueType type;
/*      */   private String stringValue;
/*      */   private double doubleValue;
/*      */   private long longValue;
/*      */   public String name;
/*      */   public JsonValue child;
/*      */   public JsonValue parent;
/*      */   public JsonValue next;
/*      */   public JsonValue prev;
/*      */   public int size;
/*      */   
/*      */   public JsonValue(ValueType type) {
/*   55 */     this.type = type;
/*      */   }
/*      */ 
/*      */   
/*      */   public JsonValue(@Null String value) {
/*   60 */     set(value);
/*      */   }
/*      */   
/*      */   public JsonValue(double value) {
/*   64 */     set(value, (String)null);
/*      */   }
/*      */   
/*      */   public JsonValue(long value) {
/*   68 */     set(value, (String)null);
/*      */   }
/*      */   
/*      */   public JsonValue(double value, String stringValue) {
/*   72 */     set(value, stringValue);
/*      */   }
/*      */   
/*      */   public JsonValue(long value, String stringValue) {
/*   76 */     set(value, stringValue);
/*      */   }
/*      */   
/*      */   public JsonValue(boolean value) {
/*   80 */     set(value);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue get(int index) {
/*   87 */     JsonValue current = this.child;
/*   88 */     while (current != null && index > 0) {
/*   89 */       index--;
/*   90 */       current = current.next;
/*      */     } 
/*   92 */     return current;
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue get(String name) {
/*   98 */     JsonValue current = this.child;
/*   99 */     while (current != null && (current.name == null || !current.name.equalsIgnoreCase(name)))
/*  100 */       current = current.next; 
/*  101 */     return current;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean has(String name) {
/*  106 */     return (get(name) != null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public JsonValue require(int index) {
/*  113 */     JsonValue current = this.child;
/*  114 */     while (current != null && index > 0) {
/*  115 */       index--;
/*  116 */       current = current.next;
/*      */     } 
/*  118 */     if (current == null) throw new IllegalArgumentException("Child not found with index: " + index); 
/*  119 */     return current;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public JsonValue require(String name) {
/*  125 */     JsonValue current = this.child;
/*  126 */     while (current != null && (current.name == null || !current.name.equalsIgnoreCase(name)))
/*  127 */       current = current.next; 
/*  128 */     if (current == null) throw new IllegalArgumentException("Child not found with name: " + name); 
/*  129 */     return current;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue remove(int index) {
/*  136 */     JsonValue child = get(index);
/*  137 */     if (child == null) return null; 
/*  138 */     if (child.prev == null) {
/*  139 */       this.child = child.next;
/*  140 */       if (this.child != null) this.child.prev = null; 
/*      */     } else {
/*  142 */       child.prev.next = child.next;
/*  143 */       if (child.next != null) child.next.prev = child.prev; 
/*      */     } 
/*  145 */     this.size--;
/*  146 */     return child;
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue remove(String name) {
/*  152 */     JsonValue child = get(name);
/*  153 */     if (child == null) return null; 
/*  154 */     if (child.prev == null) {
/*  155 */       this.child = child.next;
/*  156 */       if (this.child != null) this.child.prev = null; 
/*      */     } else {
/*  158 */       child.prev.next = child.next;
/*  159 */       if (child.next != null) child.next.prev = child.prev; 
/*      */     } 
/*  161 */     this.size--;
/*  162 */     return child;
/*      */   }
/*      */ 
/*      */   
/*      */   public void remove() {
/*  167 */     if (this.parent == null) throw new IllegalStateException(); 
/*  168 */     if (this.prev == null) {
/*  169 */       this.parent.child = this.next;
/*  170 */       if (this.parent.child != null) this.parent.child.prev = null; 
/*      */     } else {
/*  172 */       this.prev.next = this.next;
/*  173 */       if (this.next != null) this.next.prev = this.prev; 
/*      */     } 
/*  175 */     this.parent.size--;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean notEmpty() {
/*  180 */     return (this.size > 0);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isEmpty() {
/*  185 */     return (this.size == 0);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public int size() {
/*  191 */     return this.size;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public String asString() {
/*  198 */     switch (this.type) {
/*      */       case stringValue:
/*  200 */         return this.stringValue;
/*      */       case doubleValue:
/*  202 */         return (this.stringValue != null) ? this.stringValue : Double.toString(this.doubleValue);
/*      */       case longValue:
/*  204 */         return (this.stringValue != null) ? this.stringValue : Long.toString(this.longValue);
/*      */       case booleanValue:
/*  206 */         return (this.longValue != 0L) ? "true" : "false";
/*      */       case nullValue:
/*  208 */         return null;
/*      */     } 
/*  210 */     throw new IllegalStateException("Value cannot be converted to string: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float asFloat() {
/*  216 */     switch (this.type) {
/*      */       case stringValue:
/*  218 */         return Float.parseFloat(this.stringValue);
/*      */       case doubleValue:
/*  220 */         return (float)this.doubleValue;
/*      */       case longValue:
/*  222 */         return (float)this.longValue;
/*      */       case booleanValue:
/*  224 */         return (this.longValue != 0L) ? 1.0F : 0.0F;
/*      */     } 
/*  226 */     throw new IllegalStateException("Value cannot be converted to float: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public double asDouble() {
/*  232 */     switch (this.type) {
/*      */       case stringValue:
/*  234 */         return Double.parseDouble(this.stringValue);
/*      */       case doubleValue:
/*  236 */         return this.doubleValue;
/*      */       case longValue:
/*  238 */         return this.longValue;
/*      */       case booleanValue:
/*  240 */         return (this.longValue != 0L) ? 1.0D : 0.0D;
/*      */     } 
/*  242 */     throw new IllegalStateException("Value cannot be converted to double: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long asLong() {
/*  248 */     switch (this.type) {
/*      */       case stringValue:
/*  250 */         return Long.parseLong(this.stringValue);
/*      */       case doubleValue:
/*  252 */         return (long)this.doubleValue;
/*      */       case longValue:
/*  254 */         return this.longValue;
/*      */       case booleanValue:
/*  256 */         return (this.longValue != 0L) ? 1L : 0L;
/*      */     } 
/*  258 */     throw new IllegalStateException("Value cannot be converted to long: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int asInt() {
/*  264 */     switch (this.type) {
/*      */       case stringValue:
/*  266 */         return Integer.parseInt(this.stringValue);
/*      */       case doubleValue:
/*  268 */         return (int)this.doubleValue;
/*      */       case longValue:
/*  270 */         return (int)this.longValue;
/*      */       case booleanValue:
/*  272 */         return (this.longValue != 0L) ? 1 : 0;
/*      */     } 
/*  274 */     throw new IllegalStateException("Value cannot be converted to int: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean asBoolean() {
/*  280 */     switch (this.type) {
/*      */       case stringValue:
/*  282 */         return this.stringValue.equalsIgnoreCase("true");
/*      */       case doubleValue:
/*  284 */         return (this.doubleValue != 0.0D);
/*      */       case longValue:
/*  286 */         return (this.longValue != 0L);
/*      */       case booleanValue:
/*  288 */         return (this.longValue != 0L);
/*      */     } 
/*  290 */     throw new IllegalStateException("Value cannot be converted to boolean: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte asByte() {
/*  296 */     switch (this.type) {
/*      */       case stringValue:
/*  298 */         return Byte.parseByte(this.stringValue);
/*      */       case doubleValue:
/*  300 */         return (byte)(int)this.doubleValue;
/*      */       case longValue:
/*  302 */         return (byte)(int)this.longValue;
/*      */       case booleanValue:
/*  304 */         return (this.longValue != 0L) ? 1 : 0;
/*      */     } 
/*  306 */     throw new IllegalStateException("Value cannot be converted to byte: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short asShort() {
/*  312 */     switch (this.type) {
/*      */       case stringValue:
/*  314 */         return Short.parseShort(this.stringValue);
/*      */       case doubleValue:
/*  316 */         return (short)(int)this.doubleValue;
/*      */       case longValue:
/*  318 */         return (short)(int)this.longValue;
/*      */       case booleanValue:
/*  320 */         return (this.longValue != 0L) ? 1 : 0;
/*      */     } 
/*  322 */     throw new IllegalStateException("Value cannot be converted to short: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public char asChar() {
/*  328 */     switch (this.type) {
/*      */       case stringValue:
/*  330 */         return (this.stringValue.length() == 0) ? Character.MIN_VALUE : this.stringValue.charAt(0);
/*      */       case doubleValue:
/*  332 */         return (char)(int)this.doubleValue;
/*      */       case longValue:
/*  334 */         return (char)(int)this.longValue;
/*      */       case booleanValue:
/*  336 */         return (this.longValue != 0L) ? '\001' : Character.MIN_VALUE;
/*      */     } 
/*  338 */     throw new IllegalStateException("Value cannot be converted to char: " + this.type);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] asStringArray() {
/*  344 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  345 */     String[] array = new String[this.size];
/*  346 */     int i = 0;
/*  347 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       String v;
/*  349 */       switch (value.type) {
/*      */         case stringValue:
/*  351 */           v = value.stringValue;
/*      */           break;
/*      */         case doubleValue:
/*  354 */           v = (this.stringValue != null) ? this.stringValue : Double.toString(value.doubleValue);
/*      */           break;
/*      */         case longValue:
/*  357 */           v = (this.stringValue != null) ? this.stringValue : Long.toString(value.longValue);
/*      */           break;
/*      */         case booleanValue:
/*  360 */           v = (value.longValue != 0L) ? "true" : "false";
/*      */           break;
/*      */         case nullValue:
/*  363 */           v = null;
/*      */           break;
/*      */         default:
/*  366 */           throw new IllegalStateException("Value cannot be converted to string: " + value.type);
/*      */       } 
/*  368 */       array[i] = v;
/*      */     } 
/*  370 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float[] asFloatArray() {
/*  376 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  377 */     float[] array = new float[this.size];
/*  378 */     int i = 0;
/*  379 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       float v;
/*  381 */       switch (value.type) {
/*      */         case stringValue:
/*  383 */           v = Float.parseFloat(value.stringValue);
/*      */           break;
/*      */         case doubleValue:
/*  386 */           v = (float)value.doubleValue;
/*      */           break;
/*      */         case longValue:
/*  389 */           v = (float)value.longValue;
/*      */           break;
/*      */         case booleanValue:
/*  392 */           v = (value.longValue != 0L) ? 1.0F : 0.0F;
/*      */           break;
/*      */         default:
/*  395 */           throw new IllegalStateException("Value cannot be converted to float: " + value.type);
/*      */       } 
/*  397 */       array[i] = v;
/*      */     } 
/*  399 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public double[] asDoubleArray() {
/*  405 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  406 */     double[] array = new double[this.size];
/*  407 */     int i = 0;
/*  408 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       double v;
/*  410 */       switch (value.type) {
/*      */         case stringValue:
/*  412 */           v = Double.parseDouble(value.stringValue);
/*      */           break;
/*      */         case doubleValue:
/*  415 */           v = value.doubleValue;
/*      */           break;
/*      */         case longValue:
/*  418 */           v = value.longValue;
/*      */           break;
/*      */         case booleanValue:
/*  421 */           v = (value.longValue != 0L) ? 1.0D : 0.0D;
/*      */           break;
/*      */         default:
/*  424 */           throw new IllegalStateException("Value cannot be converted to double: " + value.type);
/*      */       } 
/*  426 */       array[i] = v;
/*      */     } 
/*  428 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long[] asLongArray() {
/*  434 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  435 */     long[] array = new long[this.size];
/*  436 */     int i = 0;
/*  437 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       long v;
/*  439 */       switch (value.type) {
/*      */         case stringValue:
/*  441 */           v = Long.parseLong(value.stringValue);
/*      */           break;
/*      */         case doubleValue:
/*  444 */           v = (long)value.doubleValue;
/*      */           break;
/*      */         case longValue:
/*  447 */           v = value.longValue;
/*      */           break;
/*      */         case booleanValue:
/*  450 */           v = (value.longValue != 0L) ? 1L : 0L;
/*      */           break;
/*      */         default:
/*  453 */           throw new IllegalStateException("Value cannot be converted to long: " + value.type);
/*      */       } 
/*  455 */       array[i] = v;
/*      */     } 
/*  457 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int[] asIntArray() {
/*  463 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  464 */     int[] array = new int[this.size];
/*  465 */     int i = 0;
/*  466 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       int v;
/*  468 */       switch (value.type) {
/*      */         case stringValue:
/*  470 */           v = Integer.parseInt(value.stringValue);
/*      */           break;
/*      */         case doubleValue:
/*  473 */           v = (int)value.doubleValue;
/*      */           break;
/*      */         case longValue:
/*  476 */           v = (int)value.longValue;
/*      */           break;
/*      */         case booleanValue:
/*  479 */           v = (value.longValue != 0L) ? 1 : 0;
/*      */           break;
/*      */         default:
/*  482 */           throw new IllegalStateException("Value cannot be converted to int: " + value.type);
/*      */       } 
/*  484 */       array[i] = v;
/*      */     } 
/*  486 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean[] asBooleanArray() {
/*  492 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  493 */     boolean[] array = new boolean[this.size];
/*  494 */     int i = 0;
/*  495 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       boolean v;
/*  497 */       switch (value.type) {
/*      */         case stringValue:
/*  499 */           v = Boolean.parseBoolean(value.stringValue);
/*      */           break;
/*      */         case doubleValue:
/*  502 */           v = (value.doubleValue == 0.0D);
/*      */           break;
/*      */         case longValue:
/*  505 */           v = (value.longValue == 0L);
/*      */           break;
/*      */         case booleanValue:
/*  508 */           v = (value.longValue != 0L);
/*      */           break;
/*      */         default:
/*  511 */           throw new IllegalStateException("Value cannot be converted to boolean: " + value.type);
/*      */       } 
/*  513 */       array[i] = v;
/*      */     } 
/*  515 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] asByteArray() {
/*  521 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  522 */     byte[] array = new byte[this.size];
/*  523 */     int i = 0;
/*  524 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       byte v;
/*  526 */       switch (value.type) {
/*      */         case stringValue:
/*  528 */           v = Byte.parseByte(value.stringValue);
/*      */           break;
/*      */         case doubleValue:
/*  531 */           v = (byte)(int)value.doubleValue;
/*      */           break;
/*      */         case longValue:
/*  534 */           v = (byte)(int)value.longValue;
/*      */           break;
/*      */         case booleanValue:
/*  537 */           v = (value.longValue != 0L) ? 1 : 0;
/*      */           break;
/*      */         default:
/*  540 */           throw new IllegalStateException("Value cannot be converted to byte: " + value.type);
/*      */       } 
/*  542 */       array[i] = v;
/*      */     } 
/*  544 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short[] asShortArray() {
/*  550 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  551 */     short[] array = new short[this.size];
/*  552 */     int i = 0;
/*  553 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       short v;
/*  555 */       switch (value.type) {
/*      */         case stringValue:
/*  557 */           v = Short.parseShort(value.stringValue);
/*      */           break;
/*      */         case doubleValue:
/*  560 */           v = (short)(int)value.doubleValue;
/*      */           break;
/*      */         case longValue:
/*  563 */           v = (short)(int)value.longValue;
/*      */           break;
/*      */         case booleanValue:
/*  566 */           v = (value.longValue != 0L) ? 1 : 0;
/*      */           break;
/*      */         default:
/*  569 */           throw new IllegalStateException("Value cannot be converted to short: " + value.type);
/*      */       } 
/*  571 */       array[i] = v;
/*      */     } 
/*  573 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public char[] asCharArray() {
/*  579 */     if (this.type != ValueType.array) throw new IllegalStateException("Value is not an array: " + this.type); 
/*  580 */     char[] array = new char[this.size];
/*  581 */     int i = 0;
/*  582 */     for (JsonValue value = this.child; value != null; value = value.next, i++) {
/*      */       char v;
/*  584 */       switch (value.type) {
/*      */         case stringValue:
/*  586 */           v = (value.stringValue.length() == 0) ? Character.MIN_VALUE : value.stringValue.charAt(0);
/*      */           break;
/*      */         case doubleValue:
/*  589 */           v = (char)(int)value.doubleValue;
/*      */           break;
/*      */         case longValue:
/*  592 */           v = (char)(int)value.longValue;
/*      */           break;
/*      */         case booleanValue:
/*  595 */           v = (value.longValue != 0L) ? '\001' : Character.MIN_VALUE;
/*      */           break;
/*      */         default:
/*  598 */           throw new IllegalStateException("Value cannot be converted to char: " + value.type);
/*      */       } 
/*  600 */       array[i] = v;
/*      */     } 
/*  602 */     return array;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasChild(String name) {
/*  607 */     return (getChild(name) != null);
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue getChild(String name) {
/*  613 */     JsonValue child = get(name);
/*  614 */     return (child == null) ? null : child.child;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getString(String name, @Null String defaultValue) {
/*  620 */     JsonValue child = get(name);
/*  621 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asString();
/*      */   }
/*      */ 
/*      */   
/*      */   public float getFloat(String name, float defaultValue) {
/*  626 */     JsonValue child = get(name);
/*  627 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asFloat();
/*      */   }
/*      */ 
/*      */   
/*      */   public double getDouble(String name, double defaultValue) {
/*  632 */     JsonValue child = get(name);
/*  633 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asDouble();
/*      */   }
/*      */ 
/*      */   
/*      */   public long getLong(String name, long defaultValue) {
/*  638 */     JsonValue child = get(name);
/*  639 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asLong();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getInt(String name, int defaultValue) {
/*  644 */     JsonValue child = get(name);
/*  645 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asInt();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getBoolean(String name, boolean defaultValue) {
/*  650 */     JsonValue child = get(name);
/*  651 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asBoolean();
/*      */   }
/*      */ 
/*      */   
/*      */   public byte getByte(String name, byte defaultValue) {
/*  656 */     JsonValue child = get(name);
/*  657 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asByte();
/*      */   }
/*      */ 
/*      */   
/*      */   public short getShort(String name, short defaultValue) {
/*  662 */     JsonValue child = get(name);
/*  663 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asShort();
/*      */   }
/*      */ 
/*      */   
/*      */   public char getChar(String name, char defaultValue) {
/*  668 */     JsonValue child = get(name);
/*  669 */     return (child == null || !child.isValue() || child.isNull()) ? defaultValue : child.asChar();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getString(String name) {
/*  675 */     JsonValue child = get(name);
/*  676 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  677 */     return child.asString();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getFloat(String name) {
/*  683 */     JsonValue child = get(name);
/*  684 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  685 */     return child.asFloat();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public double getDouble(String name) {
/*  691 */     JsonValue child = get(name);
/*  692 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  693 */     return child.asDouble();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long getLong(String name) {
/*  699 */     JsonValue child = get(name);
/*  700 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  701 */     return child.asLong();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getInt(String name) {
/*  707 */     JsonValue child = get(name);
/*  708 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  709 */     return child.asInt();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getBoolean(String name) {
/*  715 */     JsonValue child = get(name);
/*  716 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  717 */     return child.asBoolean();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte getByte(String name) {
/*  723 */     JsonValue child = get(name);
/*  724 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  725 */     return child.asByte();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short getShort(String name) {
/*  731 */     JsonValue child = get(name);
/*  732 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  733 */     return child.asShort();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public char getChar(String name) {
/*  739 */     JsonValue child = get(name);
/*  740 */     if (child == null) throw new IllegalArgumentException("Named value not found: " + name); 
/*  741 */     return child.asChar();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getString(int index) {
/*  747 */     JsonValue child = get(index);
/*  748 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  749 */     return child.asString();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getFloat(int index) {
/*  755 */     JsonValue child = get(index);
/*  756 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  757 */     return child.asFloat();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public double getDouble(int index) {
/*  763 */     JsonValue child = get(index);
/*  764 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  765 */     return child.asDouble();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long getLong(int index) {
/*  771 */     JsonValue child = get(index);
/*  772 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  773 */     return child.asLong();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getInt(int index) {
/*  779 */     JsonValue child = get(index);
/*  780 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  781 */     return child.asInt();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getBoolean(int index) {
/*  787 */     JsonValue child = get(index);
/*  788 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  789 */     return child.asBoolean();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte getByte(int index) {
/*  795 */     JsonValue child = get(index);
/*  796 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  797 */     return child.asByte();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short getShort(int index) {
/*  803 */     JsonValue child = get(index);
/*  804 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  805 */     return child.asShort();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public char getChar(int index) {
/*  811 */     JsonValue child = get(index);
/*  812 */     if (child == null) throw new IllegalArgumentException("Indexed value not found: " + this.name); 
/*  813 */     return child.asChar();
/*      */   }
/*      */   
/*      */   public ValueType type() {
/*  817 */     return this.type;
/*      */   }
/*      */   
/*      */   public void setType(ValueType type) {
/*  821 */     if (type == null) throw new IllegalArgumentException("type cannot be null."); 
/*  822 */     this.type = type;
/*      */   }
/*      */   
/*      */   public boolean isArray() {
/*  826 */     return (this.type == ValueType.array);
/*      */   }
/*      */   
/*      */   public boolean isObject() {
/*  830 */     return (this.type == ValueType.object);
/*      */   }
/*      */   
/*      */   public boolean isString() {
/*  834 */     return (this.type == ValueType.stringValue);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isNumber() {
/*  839 */     return (this.type == ValueType.doubleValue || this.type == ValueType.longValue);
/*      */   }
/*      */   
/*      */   public boolean isDouble() {
/*  843 */     return (this.type == ValueType.doubleValue);
/*      */   }
/*      */   
/*      */   public boolean isLong() {
/*  847 */     return (this.type == ValueType.longValue);
/*      */   }
/*      */   
/*      */   public boolean isBoolean() {
/*  851 */     return (this.type == ValueType.booleanValue);
/*      */   }
/*      */   
/*      */   public boolean isNull() {
/*  855 */     return (this.type == ValueType.nullValue);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isValue() {
/*  860 */     switch (this.type) {
/*      */       case stringValue:
/*      */       case doubleValue:
/*      */       case longValue:
/*      */       case booleanValue:
/*      */       case nullValue:
/*  866 */         return true;
/*      */     } 
/*  868 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public String name() {
/*  874 */     return this.name;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setName(@Null String name) {
/*  879 */     this.name = name;
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue parent() {
/*  885 */     return this.parent;
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue child() {
/*  891 */     return this.child;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addChild(String name, JsonValue value) {
/*  896 */     if (name == null) throw new IllegalArgumentException("name cannot be null."); 
/*  897 */     value.name = name;
/*  898 */     addChild(value);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addChild(JsonValue value) {
/*  903 */     value.parent = this;
/*  904 */     this.size++;
/*  905 */     JsonValue current = this.child;
/*  906 */     if (current == null) {
/*  907 */       this.child = value;
/*      */     } else {
/*      */       while (true) {
/*  910 */         if (current.next == null) {
/*  911 */           current.next = value;
/*  912 */           value.prev = current;
/*      */           return;
/*      */         } 
/*  915 */         current = current.next;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue next() {
/*  923 */     return this.next;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNext(@Null JsonValue next) {
/*  929 */     this.next = next;
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public JsonValue prev() {
/*  935 */     return this.prev;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPrev(@Null JsonValue prev) {
/*  941 */     this.prev = prev;
/*      */   }
/*      */ 
/*      */   
/*      */   public void set(@Null String value) {
/*  946 */     this.stringValue = value;
/*  947 */     this.type = (value == null) ? ValueType.nullValue : ValueType.stringValue;
/*      */   }
/*      */ 
/*      */   
/*      */   public void set(double value, @Null String stringValue) {
/*  952 */     this.doubleValue = value;
/*  953 */     this.longValue = (long)value;
/*  954 */     this.stringValue = stringValue;
/*  955 */     this.type = ValueType.doubleValue;
/*      */   }
/*      */ 
/*      */   
/*      */   public void set(long value, @Null String stringValue) {
/*  960 */     this.longValue = value;
/*  961 */     this.doubleValue = value;
/*  962 */     this.stringValue = stringValue;
/*  963 */     this.type = ValueType.longValue;
/*      */   }
/*      */   
/*      */   public void set(boolean value) {
/*  967 */     this.longValue = value ? 1L : 0L;
/*  968 */     this.type = ValueType.booleanValue;
/*      */   }
/*      */   
/*      */   public String toJson(JsonWriter.OutputType outputType) {
/*  972 */     if (isValue()) return asString(); 
/*  973 */     StringBuilder buffer = new StringBuilder(512);
/*  974 */     json(this, buffer, outputType);
/*  975 */     return buffer.toString();
/*      */   }
/*      */   
/*      */   private void json(JsonValue object, StringBuilder buffer, JsonWriter.OutputType outputType) {
/*  979 */     if (object.isObject()) {
/*  980 */       if (object.child == null) {
/*  981 */         buffer.append("{}");
/*      */       } else {
/*  983 */         int start = buffer.length();
/*      */         
/*  985 */         buffer.append('{');
/*  986 */         int i = 0;
/*  987 */         for (JsonValue child = object.child; child != null; child = child.next) {
/*  988 */           buffer.append(outputType.quoteName(child.name));
/*  989 */           buffer.append(':');
/*  990 */           json(child, buffer, outputType);
/*  991 */           if (child.next != null) buffer.append(',');
/*      */         
/*      */         } 
/*      */         
/*  995 */         buffer.append('}');
/*      */       } 
/*  997 */     } else if (object.isArray()) {
/*  998 */       if (object.child == null) {
/*  999 */         buffer.append("[]");
/*      */       } else {
/* 1001 */         int start = buffer.length();
/*      */         
/* 1003 */         buffer.append('[');
/* 1004 */         for (JsonValue child = object.child; child != null; child = child.next) {
/* 1005 */           json(child, buffer, outputType);
/* 1006 */           if (child.next != null) buffer.append(',');
/*      */         
/*      */         } 
/*      */         
/* 1010 */         buffer.append(']');
/*      */       } 
/* 1012 */     } else if (object.isString()) {
/* 1013 */       buffer.append(outputType.quoteValue(object.asString()));
/* 1014 */     } else if (object.isDouble()) {
/* 1015 */       double doubleValue = object.asDouble();
/* 1016 */       long longValue = object.asLong();
/* 1017 */       buffer.append((doubleValue == longValue) ? longValue : doubleValue);
/* 1018 */     } else if (object.isLong()) {
/* 1019 */       buffer.append(object.asLong());
/* 1020 */     } else if (object.isBoolean()) {
/* 1021 */       buffer.append(object.asBoolean());
/* 1022 */     } else if (object.isNull()) {
/* 1023 */       buffer.append("null");
/*      */     } else {
/* 1025 */       throw new SerializationException("Unknown object type: " + object);
/*      */     } 
/*      */   }
/*      */   public JsonIterator iterator() {
/* 1029 */     return new JsonIterator();
/*      */   }
/*      */   
/*      */   public String toString() {
/* 1033 */     if (isValue()) return (this.name == null) ? asString() : (this.name + ": " + asString()); 
/* 1034 */     return ((this.name == null) ? "" : (this.name + ": ")) + prettyPrint(JsonWriter.OutputType.minimal, 0);
/*      */   }
/*      */   
/*      */   public String trace() {
/*      */     String trace;
/* 1039 */     if (this.parent == null) {
/* 1040 */       if (this.type == ValueType.array) return "[]"; 
/* 1041 */       if (this.type == ValueType.object) return "{}"; 
/* 1042 */       return "";
/*      */     } 
/*      */     
/* 1045 */     if (this.parent.type == ValueType.array) {
/* 1046 */       trace = "[]";
/* 1047 */       int i = 0;
/* 1048 */       for (JsonValue child = this.parent.child; child != null; child = child.next, i++) {
/* 1049 */         if (child == this) {
/* 1050 */           trace = "[" + i + "]";
/*      */           break;
/*      */         } 
/*      */       } 
/* 1054 */     } else if (this.name.indexOf('.') != -1) {
/* 1055 */       trace = ".\"" + this.name.replace("\"", "\\\"") + "\"";
/*      */     } else {
/* 1057 */       trace = '.' + this.name;
/* 1058 */     }  return this.parent.trace() + trace;
/*      */   }
/*      */   
/*      */   public String prettyPrint(JsonWriter.OutputType outputType, int singleLineColumns) {
/* 1062 */     PrettyPrintSettings settings = new PrettyPrintSettings();
/* 1063 */     settings.outputType = outputType;
/* 1064 */     settings.singleLineColumns = singleLineColumns;
/* 1065 */     return prettyPrint(settings);
/*      */   }
/*      */   
/*      */   public String prettyPrint(PrettyPrintSettings settings) {
/* 1069 */     StringBuilder buffer = new StringBuilder(512);
/* 1070 */     prettyPrint(this, buffer, 0, settings);
/* 1071 */     return buffer.toString();
/*      */   }
/*      */   
/*      */   private void prettyPrint(JsonValue object, StringBuilder buffer, int indent, PrettyPrintSettings settings) {
/* 1075 */     JsonWriter.OutputType outputType = settings.outputType;
/* 1076 */     if (object.isObject()) {
/* 1077 */       if (object.child == null) {
/* 1078 */         buffer.append("{}");
/*      */       } else {
/* 1080 */         boolean newLines = !isFlat(object);
/* 1081 */         int start = buffer.length();
/*      */         
/*      */         label103: while (true) {
/* 1084 */           buffer.append(newLines ? "{\n" : "{ ");
/* 1085 */           int i = 0;
/* 1086 */           for (JsonValue child = object.child; child != null; child = child.next) {
/* 1087 */             if (newLines) indent(indent, buffer); 
/* 1088 */             buffer.append(outputType.quoteName(child.name));
/* 1089 */             buffer.append(": ");
/* 1090 */             prettyPrint(child, buffer, indent + 1, settings);
/* 1091 */             if ((!newLines || outputType != JsonWriter.OutputType.minimal) && child.next != null) buffer.append(','); 
/* 1092 */             buffer.append(newLines ? 10 : 32);
/* 1093 */             if (!newLines && buffer.length() - start > settings.singleLineColumns) {
/* 1094 */               buffer.setLength(start);
/* 1095 */               newLines = true;
/*      */               continue label103;
/*      */             } 
/*      */           } 
/*      */           break;
/*      */         } 
/* 1101 */         if (newLines) indent(indent - 1, buffer); 
/* 1102 */         buffer.append('}');
/*      */       } 
/* 1104 */     } else if (object.isArray()) {
/* 1105 */       if (object.child == null) {
/* 1106 */         buffer.append("[]");
/*      */       } else {
/* 1108 */         boolean newLines = !isFlat(object);
/* 1109 */         boolean wrap = (settings.wrapNumericArrays || !isNumeric(object));
/* 1110 */         int start = buffer.length();
/*      */         
/*      */         label104: while (true) {
/* 1113 */           buffer.append(newLines ? "[\n" : "[ ");
/* 1114 */           for (JsonValue child = object.child; child != null; child = child.next) {
/* 1115 */             if (newLines) indent(indent, buffer); 
/* 1116 */             prettyPrint(child, buffer, indent + 1, settings);
/* 1117 */             if ((!newLines || outputType != JsonWriter.OutputType.minimal) && child.next != null) buffer.append(','); 
/* 1118 */             buffer.append(newLines ? 10 : 32);
/* 1119 */             if (wrap && !newLines && buffer.length() - start > settings.singleLineColumns) {
/* 1120 */               buffer.setLength(start);
/* 1121 */               newLines = true;
/*      */               continue label104;
/*      */             } 
/*      */           } 
/*      */           break;
/*      */         } 
/* 1127 */         if (newLines) indent(indent - 1, buffer); 
/* 1128 */         buffer.append(']');
/*      */       } 
/* 1130 */     } else if (object.isString()) {
/* 1131 */       buffer.append(outputType.quoteValue(object.asString()));
/* 1132 */     } else if (object.isDouble()) {
/* 1133 */       double doubleValue = object.asDouble();
/* 1134 */       long longValue = object.asLong();
/* 1135 */       buffer.append((doubleValue == longValue) ? longValue : doubleValue);
/* 1136 */     } else if (object.isLong()) {
/* 1137 */       buffer.append(object.asLong());
/* 1138 */     } else if (object.isBoolean()) {
/* 1139 */       buffer.append(object.asBoolean());
/* 1140 */     } else if (object.isNull()) {
/* 1141 */       buffer.append("null");
/*      */     } else {
/* 1143 */       throw new SerializationException("Unknown object type: " + object);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void prettyPrint(JsonWriter.OutputType outputType, Writer writer) throws IOException {
/* 1149 */     PrettyPrintSettings settings = new PrettyPrintSettings();
/* 1150 */     settings.outputType = outputType;
/* 1151 */     prettyPrint(this, writer, 0, settings);
/*      */   }
/*      */   
/*      */   private void prettyPrint(JsonValue object, Writer writer, int indent, PrettyPrintSettings settings) throws IOException {
/* 1155 */     JsonWriter.OutputType outputType = settings.outputType;
/* 1156 */     if (object.isObject()) {
/* 1157 */       if (object.child == null) {
/* 1158 */         writer.append("{}");
/*      */       } else {
/* 1160 */         boolean newLines = (!isFlat(object) || object.size > 6);
/* 1161 */         writer.append(newLines ? "{\n" : "{ ");
/* 1162 */         int i = 0;
/* 1163 */         for (JsonValue child = object.child; child != null; child = child.next) {
/* 1164 */           if (newLines) indent(indent, writer); 
/* 1165 */           writer.append(outputType.quoteName(child.name));
/* 1166 */           writer.append(": ");
/* 1167 */           prettyPrint(child, writer, indent + 1, settings);
/* 1168 */           if ((!newLines || outputType != JsonWriter.OutputType.minimal) && child.next != null) writer.append(','); 
/* 1169 */           writer.append(newLines ? 10 : 32);
/*      */         } 
/* 1171 */         if (newLines) indent(indent - 1, writer); 
/* 1172 */         writer.append('}');
/*      */       } 
/* 1174 */     } else if (object.isArray()) {
/* 1175 */       if (object.child == null) {
/* 1176 */         writer.append("[]");
/*      */       } else {
/* 1178 */         boolean newLines = !isFlat(object);
/* 1179 */         writer.append(newLines ? "[\n" : "[ ");
/* 1180 */         int i = 0;
/* 1181 */         for (JsonValue child = object.child; child != null; child = child.next) {
/* 1182 */           if (newLines) indent(indent, writer); 
/* 1183 */           prettyPrint(child, writer, indent + 1, settings);
/* 1184 */           if ((!newLines || outputType != JsonWriter.OutputType.minimal) && child.next != null) writer.append(','); 
/* 1185 */           writer.append(newLines ? 10 : 32);
/*      */         } 
/* 1187 */         if (newLines) indent(indent - 1, writer); 
/* 1188 */         writer.append(']');
/*      */       } 
/* 1190 */     } else if (object.isString()) {
/* 1191 */       writer.append(outputType.quoteValue(object.asString()));
/* 1192 */     } else if (object.isDouble()) {
/* 1193 */       double doubleValue = object.asDouble();
/* 1194 */       long longValue = object.asLong();
/* 1195 */       writer.append(Double.toString((doubleValue == longValue) ? longValue : doubleValue));
/* 1196 */     } else if (object.isLong()) {
/* 1197 */       writer.append(Long.toString(object.asLong()));
/* 1198 */     } else if (object.isBoolean()) {
/* 1199 */       writer.append(Boolean.toString(object.asBoolean()));
/* 1200 */     } else if (object.isNull()) {
/* 1201 */       writer.append("null");
/*      */     } else {
/* 1203 */       throw new SerializationException("Unknown object type: " + object);
/*      */     } 
/*      */   }
/*      */   private static boolean isFlat(JsonValue object) {
/* 1207 */     for (JsonValue child = object.child; child != null; child = child.next) {
/* 1208 */       if (child.isObject() || child.isArray()) return false; 
/* 1209 */     }  return true;
/*      */   }
/*      */   
/*      */   private static boolean isNumeric(JsonValue object) {
/* 1213 */     for (JsonValue child = object.child; child != null; child = child.next) {
/* 1214 */       if (!child.isNumber()) return false; 
/* 1215 */     }  return true;
/*      */   }
/*      */   
/*      */   private static void indent(int count, StringBuilder buffer) {
/* 1219 */     for (int i = 0; i < count; i++)
/* 1220 */       buffer.append('\t'); 
/*      */   }
/*      */   
/*      */   private static void indent(int count, Writer buffer) throws IOException {
/* 1224 */     for (int i = 0; i < count; i++)
/* 1225 */       buffer.append('\t'); 
/*      */   }
/*      */   
/*      */   public class JsonIterator implements Iterator<JsonValue>, Iterable<JsonValue> {
/* 1229 */     JsonValue entry = JsonValue.this.child;
/*      */     JsonValue current;
/*      */     
/*      */     public boolean hasNext() {
/* 1233 */       return (this.entry != null);
/*      */     }
/*      */     
/*      */     public JsonValue next() {
/* 1237 */       this.current = this.entry;
/* 1238 */       if (this.current == null) throw new NoSuchElementException(); 
/* 1239 */       this.entry = this.current.next;
/* 1240 */       return this.current;
/*      */     }
/*      */     
/*      */     public void remove() {
/* 1244 */       if (this.current.prev == null) {
/* 1245 */         JsonValue.this.child = this.current.next;
/* 1246 */         if (JsonValue.this.child != null) JsonValue.this.child.prev = null; 
/*      */       } else {
/* 1248 */         this.current.prev.next = this.current.next;
/* 1249 */         if (this.current.next != null) this.current.next.prev = this.current.prev; 
/*      */       } 
/* 1251 */       JsonValue.this.size--;
/*      */     }
/*      */     
/*      */     public Iterator<JsonValue> iterator() {
/* 1255 */       return this;
/*      */     }
/*      */   }
/*      */   
/*      */   public enum ValueType {
/* 1260 */     object, array, stringValue, doubleValue, longValue, booleanValue, nullValue;
/*      */   }
/*      */   
/*      */   public static class PrettyPrintSettings {
/*      */     public JsonWriter.OutputType outputType;
/*      */     public int singleLineColumns;
/*      */     public boolean wrapNumericArrays;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\JsonValue.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */