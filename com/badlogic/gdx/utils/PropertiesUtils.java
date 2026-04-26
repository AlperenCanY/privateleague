/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.Reader;
/*     */ import java.io.Writer;
/*     */ import java.util.Date;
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
/*     */ public final class PropertiesUtils
/*     */ {
/*     */   private static final int NONE = 0;
/*     */   private static final int SLASH = 1;
/*     */   private static final int UNICODE = 2;
/*     */   private static final int CONTINUE = 3;
/*     */   private static final int KEY_DONE = 4;
/*     */   private static final int IGNORE = 5;
/*     */   private static final String LINE_SEPARATOR = "\n";
/*     */   
/*     */   public static void load(ObjectMap<String, String> properties, Reader reader) throws IOException {
/*  50 */     if (properties == null) throw new NullPointerException("properties cannot be null"); 
/*  51 */     if (reader == null) throw new NullPointerException("reader cannot be null"); 
/*  52 */     int mode = 0, unicode = 0, count = 0;
/*  53 */     char[] buf = new char[40];
/*  54 */     int offset = 0, keyLength = -1;
/*  55 */     boolean firstChar = true;
/*     */     
/*  57 */     BufferedReader br = new BufferedReader(reader);
/*     */     
/*     */     label104: while (true) {
/*  60 */       int intVal = br.read();
/*  61 */       if (intVal == -1) {
/*     */         break;
/*     */       }
/*  64 */       char nextChar = (char)intVal;
/*     */       
/*  66 */       if (offset == buf.length) {
/*  67 */         char[] newBuf = new char[buf.length * 2];
/*  68 */         System.arraycopy(buf, 0, newBuf, 0, offset);
/*  69 */         buf = newBuf;
/*     */       } 
/*  71 */       if (mode == 2) {
/*  72 */         int digit = Character.digit(nextChar, 16);
/*  73 */         if (digit >= 0) {
/*  74 */           unicode = (unicode << 4) + digit;
/*  75 */           if (++count < 4) {
/*     */             continue;
/*     */           }
/*  78 */         } else if (count <= 4) {
/*  79 */           throw new IllegalArgumentException("Invalid Unicode sequence: illegal character");
/*     */         } 
/*  81 */         mode = 0;
/*  82 */         buf[offset++] = (char)unicode;
/*  83 */         if (nextChar != '\n') {
/*     */           continue;
/*     */         }
/*     */       } 
/*  87 */       if (mode == 1) {
/*  88 */         mode = 0;
/*  89 */         switch (nextChar) {
/*     */           case '\r':
/*  91 */             mode = 3;
/*     */             continue;
/*     */           case '\n':
/*  94 */             mode = 5;
/*     */             continue;
/*     */           case 'b':
/*  97 */             nextChar = '\b';
/*     */             break;
/*     */           case 'f':
/* 100 */             nextChar = '\f';
/*     */             break;
/*     */           case 'n':
/* 103 */             nextChar = '\n';
/*     */             break;
/*     */           case 'r':
/* 106 */             nextChar = '\r';
/*     */             break;
/*     */           case 't':
/* 109 */             nextChar = '\t';
/*     */             break;
/*     */           case 'u':
/* 112 */             mode = 2;
/* 113 */             unicode = count = 0;
/*     */             continue;
/*     */         } 
/*     */       } else {
/* 117 */         switch (nextChar) {
/*     */           case '!':
/*     */           case '#':
/* 120 */             if (firstChar)
/*     */               while (true) {
/* 122 */                 intVal = br.read();
/* 123 */                 if (intVal == -1) {
/*     */                   continue label104;
/*     */                 }
/* 126 */                 nextChar = (char)intVal;
/* 127 */                 if (nextChar != '\r') { if (nextChar == '\n')
/*     */                     continue label104; 
/*     */                   continue; }
/*     */                 
/*     */                 continue label104;
/*     */               }  
/*     */             break;
/*     */           case '\n':
/* 135 */             if (mode == 3) {
/* 136 */               mode = 5;
/*     */               continue;
/*     */             } 
/*     */           
/*     */           case '\r':
/* 141 */             mode = 0;
/* 142 */             firstChar = true;
/* 143 */             if (offset > 0 || (offset == 0 && keyLength == 0)) {
/* 144 */               if (keyLength == -1) {
/* 145 */                 keyLength = offset;
/*     */               }
/* 147 */               String temp = new String(buf, 0, offset);
/* 148 */               properties.put(temp.substring(0, keyLength), temp.substring(keyLength));
/*     */             } 
/* 150 */             keyLength = -1;
/* 151 */             offset = 0;
/*     */             continue;
/*     */           case '\\':
/* 154 */             if (mode == 4) {
/* 155 */               keyLength = offset;
/*     */             }
/* 157 */             mode = 1;
/*     */             continue;
/*     */           case ':':
/*     */           case '=':
/* 161 */             if (keyLength == -1) {
/* 162 */               mode = 0;
/* 163 */               keyLength = offset;
/*     */               continue;
/*     */             } 
/*     */             break;
/*     */         } 
/*     */         
/* 169 */         if (Character.isSpace(nextChar)) {
/* 170 */           if (mode == 3) {
/* 171 */             mode = 5;
/*     */           }
/*     */           
/* 174 */           if (offset == 0 || offset == keyLength || mode == 5) {
/*     */             continue;
/*     */           }
/* 177 */           if (keyLength == -1) {
/* 178 */             mode = 4;
/*     */             continue;
/*     */           } 
/*     */         } 
/* 182 */         if (mode == 5 || mode == 3) {
/* 183 */           mode = 0;
/*     */         }
/*     */       } 
/* 186 */       firstChar = false;
/* 187 */       if (mode == 4) {
/* 188 */         keyLength = offset;
/* 189 */         mode = 0;
/*     */       } 
/* 191 */       buf[offset++] = nextChar;
/*     */     } 
/* 193 */     if (mode == 2 && count <= 4) {
/* 194 */       throw new IllegalArgumentException("Invalid Unicode sequence: expected format \\uxxxx");
/*     */     }
/* 196 */     if (keyLength == -1 && offset > 0) {
/* 197 */       keyLength = offset;
/*     */     }
/* 199 */     if (keyLength >= 0) {
/* 200 */       String temp = new String(buf, 0, offset);
/* 201 */       String key = temp.substring(0, keyLength);
/* 202 */       String value = temp.substring(keyLength);
/* 203 */       if (mode == 1) {
/* 204 */         value = value + "\000";
/*     */       }
/* 206 */       properties.put(key, value);
/*     */     } 
/*     */   }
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
/*     */   public static void store(ObjectMap<String, String> properties, Writer writer, String comment) throws IOException {
/* 227 */     storeImpl(properties, writer, comment, false);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void storeImpl(ObjectMap<String, String> properties, Writer writer, String comment, boolean escapeUnicode) throws IOException {
/* 232 */     if (comment != null) {
/* 233 */       writeComment(writer, comment);
/*     */     }
/* 235 */     writer.write("#");
/* 236 */     writer.write((new Date()).toString());
/* 237 */     writer.write("\n");
/*     */     
/* 239 */     StringBuilder sb = new StringBuilder(200);
/* 240 */     for (ObjectMap.Entries<ObjectMap.Entry<String, String>> entries = properties.entries().iterator(); entries.hasNext(); ) { ObjectMap.Entry<String, String> entry = entries.next();
/* 241 */       dumpString(sb, (String)entry.key, true, escapeUnicode);
/* 242 */       sb.append('=');
/* 243 */       dumpString(sb, (String)entry.value, false, escapeUnicode);
/* 244 */       writer.write("\n");
/* 245 */       writer.write(sb.toString());
/* 246 */       sb.setLength(0); }
/*     */     
/* 248 */     writer.flush();
/*     */   }
/*     */   
/*     */   private static void dumpString(StringBuilder outBuffer, String string, boolean escapeSpace, boolean escapeUnicode) {
/* 252 */     int len = string.length();
/* 253 */     for (int i = 0; i < len; i++) {
/* 254 */       char ch = string.charAt(i);
/*     */       
/* 256 */       if (ch > '=' && ch < '') {
/* 257 */         outBuffer.append((ch == '\\') ? "\\\\" : Character.valueOf(ch));
/*     */       } else {
/*     */         
/* 260 */         switch (ch) {
/*     */           case ' ':
/* 262 */             if (i == 0 || escapeSpace) {
/* 263 */               outBuffer.append("\\ "); break;
/*     */             } 
/* 265 */             outBuffer.append(ch);
/*     */             break;
/*     */           
/*     */           case '\n':
/* 269 */             outBuffer.append("\\n");
/*     */             break;
/*     */           case '\r':
/* 272 */             outBuffer.append("\\r");
/*     */             break;
/*     */           case '\t':
/* 275 */             outBuffer.append("\\t");
/*     */             break;
/*     */           case '\f':
/* 278 */             outBuffer.append("\\f");
/*     */             break;
/*     */           case '!':
/*     */           case '#':
/*     */           case ':':
/*     */           case '=':
/* 284 */             outBuffer.append('\\').append(ch);
/*     */             break;
/*     */           default:
/* 287 */             if ((((ch < ' ' || ch > '~') ? 1 : 0) & escapeUnicode) != 0) {
/* 288 */               String hex = Integer.toHexString(ch);
/* 289 */               outBuffer.append("\\u");
/* 290 */               for (int j = 0; j < 4 - hex.length(); j++) {
/* 291 */                 outBuffer.append('0');
/*     */               }
/* 293 */               outBuffer.append(hex); break;
/*     */             } 
/* 295 */             outBuffer.append(ch);
/*     */             break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void writeComment(Writer writer, String comment) throws IOException {
/* 303 */     writer.write("#");
/* 304 */     int len = comment.length();
/* 305 */     int curIndex = 0;
/* 306 */     int lastIndex = 0;
/* 307 */     while (curIndex < len) {
/* 308 */       char c = comment.charAt(curIndex);
/* 309 */       if (c > 'ÿ' || c == '\n' || c == '\r') {
/* 310 */         if (lastIndex != curIndex) writer.write(comment.substring(lastIndex, curIndex)); 
/* 311 */         if (c > 'ÿ') {
/* 312 */           String hex = Integer.toHexString(c);
/* 313 */           writer.write("\\u");
/* 314 */           for (int j = 0; j < 4 - hex.length(); j++) {
/* 315 */             writer.write(48);
/*     */           }
/* 317 */           writer.write(hex);
/*     */         } else {
/* 319 */           writer.write("\n");
/* 320 */           if (c == '\r' && curIndex != len - 1 && comment.charAt(curIndex + 1) == '\n') {
/* 321 */             curIndex++;
/*     */           }
/* 323 */           if (curIndex == len - 1 || (comment.charAt(curIndex + 1) != '#' && comment.charAt(curIndex + 1) != '!'))
/* 324 */             writer.write("#"); 
/*     */         } 
/* 326 */         lastIndex = curIndex + 1;
/*     */       } 
/* 328 */       curIndex++;
/*     */     } 
/* 330 */     if (lastIndex != curIndex) writer.write(comment.substring(lastIndex, curIndex)); 
/* 331 */     writer.write("\n");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\PropertiesUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */