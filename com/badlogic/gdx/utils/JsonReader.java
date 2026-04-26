/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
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
/*     */ public class JsonReader
/*     */   implements BaseJsonReader
/*     */ {
/*     */   public JsonValue parse(String json) {
/*  38 */     char[] data = json.toCharArray();
/*  39 */     return parse(data, 0, data.length);
/*     */   }
/*     */   
/*     */   public JsonValue parse(Reader reader) {
/*  43 */     char[] data = new char[1024];
/*  44 */     int offset = 0;
/*     */     try {
/*     */       while (true) {
/*  47 */         int length = reader.read(data, offset, data.length - offset);
/*  48 */         if (length == -1)
/*  49 */           break;  if (length == 0) {
/*  50 */           char[] newData = new char[data.length * 2];
/*  51 */           System.arraycopy(data, 0, newData, 0, data.length);
/*  52 */           data = newData; continue;
/*     */         } 
/*  54 */         offset += length;
/*     */       } 
/*  56 */     } catch (IOException ex) {
/*  57 */       throw new SerializationException("Error reading input.", ex);
/*     */     } finally {
/*  59 */       StreamUtils.closeQuietly(reader);
/*     */     } 
/*  61 */     return parse(data, 0, offset);
/*     */   }
/*     */   
/*     */   public JsonValue parse(InputStream input) {
/*     */     Reader reader;
/*     */     try {
/*  67 */       reader = new InputStreamReader(input, "UTF-8");
/*  68 */     } catch (Exception ex) {
/*  69 */       throw new SerializationException("Error reading stream.", ex);
/*     */     } 
/*  71 */     return parse(reader);
/*     */   }
/*     */   
/*     */   public JsonValue parse(FileHandle file) {
/*     */     Reader reader;
/*     */     try {
/*  77 */       reader = file.reader("UTF-8");
/*  78 */     } catch (Exception ex) {
/*  79 */       throw new SerializationException("Error reading file: " + file, ex);
/*     */     } 
/*     */     try {
/*  82 */       return parse(reader);
/*  83 */     } catch (Exception ex) {
/*  84 */       throw new SerializationException("Error parsing file: " + file, ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public JsonValue parse(char[] data, int offset, int length) {
/*  89 */     int p = offset, pe = length, eof = pe, top = 0;
/*  90 */     int[] stack = new int[4];
/*     */     
/*  92 */     int s = 0;
/*  93 */     Array<String> names = new Array<>(8);
/*  94 */     boolean needsUnescape = false, stringIsName = false, stringIsUnquoted = false;
/*  95 */     RuntimeException parseRuntimeEx = null;
/*     */     
/*  97 */     boolean debug = false;
/*  98 */     if (debug) System.out.println();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 104 */       int cs = 1;
/* 105 */       top = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 111 */       int _trans = 0;
/*     */ 
/*     */ 
/*     */       
/* 115 */       int _goto_targ = 0;
/*     */       label308: while (true) {
/*     */         int _klen;
/*     */         int _keys;
/* 119 */         switch (_goto_targ) {
/*     */           case 0:
/* 121 */             if (p == pe) {
/* 122 */               _goto_targ = 4;
/*     */               continue;
/*     */             } 
/* 125 */             if (cs == 0) {
/* 126 */               _goto_targ = 5;
/*     */               continue;
/*     */             } 
/*     */ 
/*     */           
/*     */           case 1:
/* 132 */             _keys = _json_key_offsets[cs];
/* 133 */             _trans = _json_index_offsets[cs];
/* 134 */             _klen = _json_single_lengths[cs];
/* 135 */             if (_klen > 0) {
/* 136 */               int _lower = _keys;
/*     */               
/* 138 */               int _upper = _keys + _klen - 1;
/*     */               
/* 140 */               while (_upper >= _lower) {
/*     */                 
/* 142 */                 int _mid = _lower + (_upper - _lower >> 1);
/* 143 */                 if (data[p] < _json_trans_keys[_mid]) {
/* 144 */                   _upper = _mid - 1; continue;
/* 145 */                 }  if (data[p] > _json_trans_keys[_mid]) {
/* 146 */                   _lower = _mid + 1; continue;
/*     */                 } 
/* 148 */                 _trans += _mid - _keys;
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
/*     */ 
/*     */                 
/* 178 */                 _trans = _json_indicies[_trans];
/* 179 */                 cs = _json_trans_targs[_trans];
/*     */                 
/* 181 */                 if (_json_trans_actions[_trans] != 0)
/* 182 */                 { int _acts = _json_trans_actions[_trans];
/* 183 */                   int _nacts = _json_actions[_acts++]; while (true)
/* 184 */                   { if (_nacts-- > 0)
/* 185 */                     { String value; String name; int start; switch (_json_actions[_acts++])
/*     */                       
/*     */                       { 
/*     */                         case 0:
/* 189 */                           stringIsName = true;
/*     */                           continue;
/*     */ 
/*     */ 
/*     */                         
/*     */                         case 1:
/* 195 */                           value = new String(data, s, p - s);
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
/*     */                         case 2:
/* 272 */                           name = (names.size > 0) ? names.pop() : null;
/* 273 */                           if (debug) System.out.println("startObject: " + name); 
/* 274 */                           startObject(name);
/*     */                           
/* 276 */                           if (top == stack.length) {
/* 277 */                             int[] newStack = new int[stack.length * 2];
/* 278 */                             System.arraycopy(stack, 0, newStack, 0, stack.length);
/* 279 */                             stack = newStack;
/*     */                           } 
/*     */                           
/* 282 */                           stack[top++] = cs;
/* 283 */                           cs = 5;
/* 284 */                           _goto_targ = 2;
/*     */                           continue label308;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/*     */                         case 3:
/* 293 */                           if (debug) System.out.println("endObject"); 
/* 294 */                           pop();
/*     */                           
/* 296 */                           cs = stack[--top];
/* 297 */                           _goto_targ = 2;
/*     */                           continue label308;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/*     */                         case 4:
/* 305 */                           name = (names.size > 0) ? names.pop() : null;
/* 306 */                           if (debug) System.out.println("startArray: " + name); 
/* 307 */                           startArray(name);
/*     */                           
/* 309 */                           if (top == stack.length) {
/* 310 */                             int[] newStack = new int[stack.length * 2];
/* 311 */                             System.arraycopy(stack, 0, newStack, 0, stack.length);
/* 312 */                             stack = newStack;
/*     */                           } 
/*     */                           
/* 315 */                           stack[top++] = cs;
/* 316 */                           cs = 23;
/* 317 */                           _goto_targ = 2;
/*     */                           continue label308;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/*     */                         case 5:
/* 326 */                           if (debug) System.out.println("endArray"); 
/* 327 */                           pop();
/*     */                           
/* 329 */                           cs = stack[--top];
/* 330 */                           _goto_targ = 2;
/*     */                           continue label308;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/*     */                         case 6:
/* 338 */                           start = p - 1;
/* 339 */                           if (data[p++] == '/') {
/* 340 */                             while (p != eof && data[p] != '\n')
/* 341 */                               p++; 
/* 342 */                             p--;
/*     */                           } else {
/* 344 */                             while ((p + 1 < eof && data[p] != '*') || data[p + 1] != '/')
/* 345 */                               p++; 
/* 346 */                             p++;
/*     */                           } 
/* 348 */                           if (debug) System.out.println("comment " + new String(data, start, p - start));
/*     */                           
/*     */                           continue;
/*     */ 
/*     */                         
/*     */                         case 7:
/* 354 */                           if (debug) System.out.println("unquotedChars"); 
/* 355 */                           s = p;
/* 356 */                           needsUnescape = false;
/* 357 */                           stringIsUnquoted = true;
/* 358 */                           if (stringIsName) {
/*     */                             do {
/*     */                               char c;
/* 361 */                               switch (data[p]) {
/*     */                                 case '\\':
/* 363 */                                   needsUnescape = true;
/*     */                                   break;
/*     */                                 case '/':
/* 366 */                                   if (p + 1 == eof)
/* 367 */                                     break;  c = data[p + 1];
/* 368 */                                   if (c == '/' || c == '*')
/*     */                                     break;  break;
/*     */                                 case '\n':
/*     */                                 case '\r':
/*     */                                 case ':':
/*     */                                   break;
/*     */                               } 
/* 375 */                               if (!debug) continue;  System.out.println("unquotedChar (name): '" + data[p] + "'");
/* 376 */                               ++p;
/* 377 */                             } while (p != eof);
/*     */                           } else {
/*     */                             do {
/*     */                               char c;
/*     */                               
/* 382 */                               switch (data[p]) {
/*     */                                 case '\\':
/* 384 */                                   needsUnescape = true;
/*     */                                   break;
/*     */                                 case '/':
/* 387 */                                   if (p + 1 == eof)
/* 388 */                                     break;  c = data[p + 1];
/* 389 */                                   if (c == '/' || c == '*')
/*     */                                     break;  break;
/*     */                                 case '\n':
/*     */                                 case '\r':
/*     */                                 case ',':
/*     */                                 case ']':
/*     */                                 case '}':
/*     */                                   break;
/*     */                               } 
/* 398 */                               if (!debug) continue;  System.out.println("unquotedChar (value): '" + data[p] + "'");
/* 399 */                               ++p;
/* 400 */                             } while (p != eof);
/*     */                           } 
/*     */                           
/* 403 */                           p--;
/* 404 */                           while (Character.isSpace(data[p])) {
/* 405 */                             p--;
/*     */                           }
/*     */                           continue;
/*     */ 
/*     */                         
/*     */                         case 8:
/* 411 */                           if (debug) System.out.println("quotedChars"); 
/* 412 */                           s = ++p;
/* 413 */                           needsUnescape = false;
/*     */                           
/*     */                           do {
/* 416 */                             switch (data[p]) {
/*     */                               case '\\':
/* 418 */                                 needsUnescape = true;
/* 419 */                                 p++;
/*     */                                 break;
/*     */                               
/*     */                               case '"':
/*     */                                 break;
/*     */                             } 
/* 425 */                             ++p;
/* 426 */                           } while (p != eof);
/*     */                           
/* 428 */                           p--; continue; }  continue; }  continue label308; }  } else { continue; } 
/*     */               }  _keys += _klen; _trans += _klen;
/*     */             }  _klen = _json_range_lengths[cs]; if (_klen > 0) { int _lower = _keys; int _upper = _keys + (_klen << 1) - 2; while (true) { if (_upper < _lower) { _trans += _klen; break; }
/*     */                  int _mid = _lower + (_upper - _lower >> 1 & 0xFFFFFFFE); if (data[p] < _json_trans_keys[_mid]) { _upper = _mid - 2; continue; }
/*     */                  if (data[p] > _json_trans_keys[_mid + 1]) { _lower = _mid + 2; continue; }
/*     */                  _trans += _mid - _keys >> 1; break; }
/*     */                continue; }
/*     */              continue;
/*     */           case 2:
/* 437 */             if (cs == 0) {
/* 438 */               _goto_targ = 5;
/*     */               continue;
/*     */             } 
/* 441 */             if (++p != pe) {
/* 442 */               _goto_targ = 1;
/*     */               continue;
/*     */             } 
/*     */           case 4:
/* 446 */             if (p == eof) {
/* 447 */               int __acts = _json_eof_actions[cs];
/* 448 */               int __nacts = _json_actions[__acts++];
/* 449 */               while (__nacts-- > 0) {
/* 450 */                 String value; switch (_json_actions[__acts++]) {
/*     */ 
/*     */                   
/*     */                   case 1:
/* 454 */                     value = new String(data, s, p - s);
/*     */                 } 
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
/*     */               } 
/*     */             } 
/*     */             break;
/*     */         } 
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
/*     */         break;
/*     */       } 
/* 541 */     } catch (RuntimeException ex) {
/* 542 */       parseRuntimeEx = ex;
/*     */     } 
/*     */     
/* 545 */     JsonValue root = this.root;
/* 546 */     this.root = null;
/* 547 */     this.current = null;
/* 548 */     this.lastChild.clear();
/*     */     
/* 550 */     if (p < pe) {
/* 551 */       int lineNumber = 1;
/* 552 */       for (int i = 0; i < p; i++) {
/* 553 */         if (data[i] == '\n') lineNumber++; 
/* 554 */       }  int start = Math.max(0, p - 32);
/* 555 */       throw new SerializationException("Error parsing JSON on line " + lineNumber + " near: " + new String(data, start, p - start) + "*ERROR*" + new String(data, p, 
/* 556 */             Math.min(64, pe - p)), parseRuntimeEx);
/*     */     } 
/* 558 */     if (this.elements.size != 0) {
/* 559 */       JsonValue element = this.elements.peek();
/* 560 */       this.elements.clear();
/* 561 */       if (element != null && element.isObject()) {
/* 562 */         throw new SerializationException("Error parsing JSON, unmatched brace.");
/*     */       }
/* 564 */       throw new SerializationException("Error parsing JSON, unmatched bracket.");
/*     */     } 
/* 566 */     if (parseRuntimeEx != null) throw new SerializationException("Error parsing JSON: " + new String(data), parseRuntimeEx); 
/* 567 */     return root;
/*     */   }
/*     */ 
/*     */   
/*     */   private static byte[] init__json_actions_0() {
/* 572 */     return new byte[] { 0, 1, 1, 1, 2, 1, 3, 1, 4, 1, 5, 1, 6, 1, 7, 1, 8, 2, 0, 7, 2, 0, 8, 2, 1, 3, 2, 1, 5 };
/*     */   }
/*     */   
/* 575 */   private static final byte[] _json_actions = init__json_actions_0();
/*     */   
/*     */   private static short[] init__json_key_offsets_0() {
/* 578 */     return new short[] { 0, 0, 11, 13, 14, 16, 25, 31, 37, 39, 50, 57, 64, 73, 74, 83, 85, 87, 96, 98, 100, 101, 103, 105, 116, 123, 130, 141, 142, 153, 155, 157, 168, 170, 172, 174, 179, 184, 184 };
/*     */   }
/*     */ 
/*     */   
/* 582 */   private static final short[] _json_key_offsets = init__json_key_offsets_0();
/*     */   
/*     */   private static char[] init__json_trans_keys_0() {
/* 585 */     return new char[] { '\r', ' ', '"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '"', '*', '/', '\r', ' ', '"', ',', '/', ':', '}', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '*', '/', '\r', ' ', '"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', '}', '\t', '\n', '\r', ' ', ',', '/', '}', '\r', ' ', '"', ',', '/', ':', '}', '\t', '\n', '"', '\r', ' ', '"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '"', '*', '/', '*', '/', '\r', ' ', '"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', ']', '\t', '\n', '\r', ' ', ',', '/', ']', '\r', ' ', '"', ',', '/', ':', '[', ']', '{', '\t', '\n', '"', '\r', ' ', '"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '*', '/', '\r', ' ', '/', '\t', '\n', '\r', ' ', '/', '\t', '\n', Character.MIN_VALUE };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 594 */   private static final char[] _json_trans_keys = init__json_trans_keys_0();
/*     */   
/*     */   private static byte[] init__json_single_lengths_0() {
/* 597 */     return new byte[] { 0, 9, 2, 1, 2, 7, 4, 4, 2, 9, 7, 7, 7, 1, 7, 2, 2, 7, 2, 2, 1, 2, 2, 9, 7, 7, 9, 1, 9, 2, 2, 9, 2, 2, 2, 3, 3, 0, 0 };
/*     */   }
/*     */ 
/*     */   
/* 601 */   private static final byte[] _json_single_lengths = init__json_single_lengths_0();
/*     */   
/*     */   private static byte[] init__json_range_lengths_0() {
/* 604 */     return new byte[] { 0, 1, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0 };
/*     */   }
/*     */ 
/*     */   
/* 608 */   private static final byte[] _json_range_lengths = init__json_range_lengths_0();
/*     */   
/*     */   private static short[] init__json_index_offsets_0() {
/* 611 */     return new short[] { 0, 0, 11, 14, 16, 19, 28, 34, 40, 43, 54, 62, 70, 79, 81, 90, 93, 96, 105, 108, 111, 113, 116, 119, 130, 138, 146, 157, 159, 170, 173, 176, 187, 190, 193, 196, 201, 206, 207 };
/*     */   }
/*     */ 
/*     */   
/* 615 */   private static final short[] _json_index_offsets = init__json_index_offsets_0();
/*     */   
/*     */   private static byte[] init__json_indicies_0() {
/* 618 */     return new byte[] { 1, 1, 2, 3, 4, 3, 5, 3, 6, 1, 0, 7, 7, 3, 8, 3, 9, 9, 3, 11, 11, 12, 13, 14, 3, 15, 11, 10, 16, 16, 17, 18, 16, 3, 19, 19, 20, 21, 19, 3, 22, 22, 3, 21, 21, 24, 3, 25, 3, 26, 3, 27, 21, 23, 28, 29, 29, 28, 30, 31, 32, 3, 33, 34, 34, 33, 13, 35, 15, 3, 34, 34, 12, 36, 37, 3, 15, 34, 10, 16, 3, 36, 36, 12, 3, 38, 3, 3, 36, 10, 39, 39, 3, 40, 40, 3, 13, 13, 12, 3, 41, 3, 15, 13, 10, 42, 42, 3, 43, 43, 3, 28, 3, 44, 44, 3, 45, 45, 3, 47, 47, 48, 49, 50, 3, 51, 52, 53, 47, 46, 54, 55, 55, 54, 56, 57, 58, 3, 59, 60, 60, 59, 49, 61, 52, 3, 60, 60, 48, 62, 63, 3, 51, 52, 53, 60, 46, 54, 3, 62, 62, 48, 3, 64, 3, 51, 3, 53, 62, 46, 65, 65, 3, 66, 66, 3, 49, 49, 48, 3, 67, 3, 51, 52, 53, 49, 46, 68, 68, 3, 69, 69, 3, 70, 70, 3, 8, 8, 71, 8, 3, 72, 72, 73, 72, 3, 3, 3, 0 };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 627 */   private static final byte[] _json_indicies = init__json_indicies_0();
/*     */   
/*     */   private static byte[] init__json_trans_targs_0() {
/* 630 */     return new byte[] { 35, 1, 3, 0, 4, 36, 36, 36, 36, 1, 6, 5, 13, 17, 22, 37, 7, 8, 9, 7, 8, 9, 7, 10, 20, 21, 11, 11, 11, 12, 17, 19, 37, 11, 12, 19, 14, 16, 15, 14, 12, 18, 17, 11, 9, 5, 24, 23, 27, 31, 34, 25, 38, 25, 25, 26, 31, 33, 38, 25, 26, 33, 28, 30, 29, 28, 26, 32, 31, 25, 23, 2, 36, 2 };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 635 */   private static final byte[] _json_trans_targs = init__json_trans_targs_0();
/*     */   
/*     */   private static byte[] init__json_trans_actions_0() {
/* 638 */     return new byte[] { 13, 0, 15, 0, 0, 7, 3, 11, 1, 11, 17, 0, 20, 0, 0, 5, 1, 1, 1, 0, 0, 0, 11, 13, 15, 0, 7, 3, 1, 1, 1, 1, 23, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 11, 13, 0, 15, 0, 0, 7, 9, 3, 1, 1, 1, 1, 26, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 1, 0, 0 };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 643 */   private static final byte[] _json_trans_actions = init__json_trans_actions_0();
/*     */   
/*     */   private static byte[] init__json_eof_actions_0() {
/* 646 */     return new byte[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0 };
/*     */   }
/*     */ 
/*     */   
/* 650 */   private static final byte[] _json_eof_actions = init__json_eof_actions_0();
/*     */   
/*     */   static final int json_start = 1;
/*     */   
/*     */   static final int json_first_final = 35;
/*     */   
/*     */   static final int json_error = 0;
/*     */   
/*     */   static final int json_en_object = 5;
/*     */   
/*     */   static final int json_en_array = 23;
/*     */   static final int json_en_main = 1;
/* 662 */   private final Array<JsonValue> elements = new Array<>(8);
/* 663 */   private final Array<JsonValue> lastChild = new Array<>(8);
/*     */   private JsonValue root;
/*     */   private JsonValue current;
/*     */   
/*     */   private void addChild(@Null String name, JsonValue child) {
/* 668 */     child.setName(name);
/* 669 */     if (this.current == null) {
/* 670 */       this.current = child;
/* 671 */       this.root = child;
/* 672 */     } else if (this.current.isArray() || this.current.isObject()) {
/* 673 */       child.parent = this.current;
/* 674 */       if (this.current.size == 0) {
/* 675 */         this.current.child = child;
/*     */       } else {
/* 677 */         JsonValue last = this.lastChild.pop();
/* 678 */         last.next = child;
/* 679 */         child.prev = last;
/*     */       } 
/* 681 */       this.lastChild.add(child);
/* 682 */       this.current.size++;
/*     */     } else {
/* 684 */       this.root = this.current;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void startObject(@Null String name) {
/* 689 */     JsonValue value = new JsonValue(JsonValue.ValueType.object);
/* 690 */     if (this.current != null) addChild(name, value); 
/* 691 */     this.elements.add(value);
/* 692 */     this.current = value;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void startArray(@Null String name) {
/* 697 */     JsonValue value = new JsonValue(JsonValue.ValueType.array);
/* 698 */     if (this.current != null) addChild(name, value); 
/* 699 */     this.elements.add(value);
/* 700 */     this.current = value;
/*     */   }
/*     */   
/*     */   protected void pop() {
/* 704 */     this.root = this.elements.pop();
/* 705 */     if (this.current.size > 0) this.lastChild.pop(); 
/* 706 */     this.current = (this.elements.size > 0) ? this.elements.peek() : null;
/*     */   }
/*     */   
/*     */   protected void string(String name, String value) {
/* 710 */     addChild(name, new JsonValue(value));
/*     */   }
/*     */   
/*     */   protected void number(String name, double value, String stringValue) {
/* 714 */     addChild(name, new JsonValue(value, stringValue));
/*     */   }
/*     */   
/*     */   protected void number(String name, long value, String stringValue) {
/* 718 */     addChild(name, new JsonValue(value, stringValue));
/*     */   }
/*     */   
/*     */   protected void bool(String name, boolean value) {
/* 722 */     addChild(name, new JsonValue(value));
/*     */   }
/*     */   
/*     */   private String unescape(String value) {
/* 726 */     int length = value.length();
/* 727 */     StringBuilder buffer = new StringBuilder(length + 16);
/* 728 */     for (int i = 0; i < length; ) {
/* 729 */       char c = value.charAt(i++);
/* 730 */       if (c != '\\') {
/* 731 */         buffer.append(c);
/*     */         continue;
/*     */       } 
/* 734 */       if (i == length)
/* 735 */         break;  c = value.charAt(i++);
/* 736 */       if (c == 'u') {
/* 737 */         buffer.append(Character.toChars(Integer.parseInt(value.substring(i, i + 4), 16)));
/* 738 */         i += 4;
/*     */         continue;
/*     */       } 
/* 741 */       switch (c) {
/*     */         case '"':
/*     */         case '/':
/*     */         case '\\':
/*     */           break;
/*     */         case 'b':
/* 747 */           c = '\b';
/*     */           break;
/*     */         case 'f':
/* 750 */           c = '\f';
/*     */           break;
/*     */         case 'n':
/* 753 */           c = '\n';
/*     */           break;
/*     */         case 'r':
/* 756 */           c = '\r';
/*     */           break;
/*     */         case 't':
/* 759 */           c = '\t';
/*     */           break;
/*     */         default:
/* 762 */           throw new SerializationException("Illegal escaped character: \\" + c);
/*     */       } 
/* 764 */       buffer.append(c);
/*     */     } 
/* 766 */     return buffer.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\JsonReader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */