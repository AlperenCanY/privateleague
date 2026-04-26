/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.io.UnsupportedEncodingException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Base64Coder
/*     */ {
/*     */   private static final String systemLineSeparator = "\n";
/*     */   
/*     */   public static class CharMap
/*     */   {
/*  36 */     protected final char[] encodingMap = new char[64];
/*  37 */     protected final byte[] decodingMap = new byte[128];
/*     */     
/*     */     public CharMap(char char63, char char64) {
/*  40 */       int i = 0; char c;
/*  41 */       for (c = 'A'; c <= 'Z'; c = (char)(c + 1)) {
/*  42 */         this.encodingMap[i++] = c;
/*     */       }
/*  44 */       for (c = 'a'; c <= 'z'; c = (char)(c + 1)) {
/*  45 */         this.encodingMap[i++] = c;
/*     */       }
/*  47 */       for (c = '0'; c <= '9'; c = (char)(c + 1)) {
/*  48 */         this.encodingMap[i++] = c;
/*     */       }
/*  50 */       this.encodingMap[i++] = char63;
/*  51 */       this.encodingMap[i++] = char64;
/*  52 */       for (i = 0; i < this.decodingMap.length; i++) {
/*  53 */         this.decodingMap[i] = -1;
/*     */       }
/*  55 */       for (i = 0; i < 64; i++) {
/*  56 */         this.decodingMap[this.encodingMap[i]] = (byte)i;
/*     */       }
/*     */     }
/*     */     
/*     */     public byte[] getDecodingMap() {
/*  61 */       return this.decodingMap;
/*     */     }
/*     */     
/*     */     public char[] getEncodingMap() {
/*  65 */       return this.encodingMap;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  72 */   public static final CharMap regularMap = new CharMap('+', '/'), urlsafeMap = new CharMap('-', '_');
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String encodeString(String s) {
/*  78 */     return encodeString(s, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String encodeString(String s, boolean useUrlsafeEncoding) {
/*     */     try {
/*  88 */       return new String(encode(s.getBytes("UTF-8"), useUrlsafeEncoding ? urlsafeMap.encodingMap : regularMap.encodingMap));
/*  89 */     } catch (UnsupportedEncodingException e) {
/*     */       
/*  91 */       return "";
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String encodeLines(byte[] in) {
/* 100 */     return encodeLines(in, 0, in.length, 76, "\n", regularMap.encodingMap);
/*     */   }
/*     */   
/*     */   public static String encodeLines(byte[] in, int iOff, int iLen, int lineLen, String lineSeparator, CharMap charMap) {
/* 104 */     return encodeLines(in, iOff, iLen, lineLen, lineSeparator, charMap.encodingMap);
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
/*     */   public static String encodeLines(byte[] in, int iOff, int iLen, int lineLen, String lineSeparator, char[] charMap) {
/* 116 */     int blockLen = lineLen * 3 / 4;
/* 117 */     if (blockLen <= 0) {
/* 118 */       throw new IllegalArgumentException();
/*     */     }
/* 120 */     int lines = (iLen + blockLen - 1) / blockLen;
/* 121 */     int bufLen = (iLen + 2) / 3 * 4 + lines * lineSeparator.length();
/* 122 */     StringBuilder buf = new StringBuilder(bufLen);
/* 123 */     int ip = 0;
/* 124 */     while (ip < iLen) {
/* 125 */       int l = Math.min(iLen - ip, blockLen);
/* 126 */       buf.append(encode(in, iOff + ip, l, charMap));
/* 127 */       buf.append(lineSeparator);
/* 128 */       ip += l;
/*     */     } 
/* 130 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static char[] encode(byte[] in) {
/* 137 */     return encode(in, regularMap.encodingMap);
/*     */   }
/*     */   
/*     */   public static char[] encode(byte[] in, CharMap charMap) {
/* 141 */     return encode(in, 0, in.length, charMap);
/*     */   }
/*     */   
/*     */   public static char[] encode(byte[] in, char[] charMap) {
/* 145 */     return encode(in, 0, in.length, charMap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static char[] encode(byte[] in, int iLen) {
/* 153 */     return encode(in, 0, iLen, regularMap.encodingMap);
/*     */   }
/*     */   
/*     */   public static char[] encode(byte[] in, int iOff, int iLen, CharMap charMap) {
/* 157 */     return encode(in, iOff, iLen, charMap.encodingMap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static char[] encode(byte[] in, int iOff, int iLen, char[] charMap) {
/* 167 */     int oDataLen = (iLen * 4 + 2) / 3;
/* 168 */     int oLen = (iLen + 2) / 3 * 4;
/* 169 */     char[] out = new char[oLen];
/* 170 */     int ip = iOff;
/* 171 */     int iEnd = iOff + iLen;
/* 172 */     int op = 0;
/* 173 */     while (ip < iEnd) {
/* 174 */       int i0 = in[ip++] & 0xFF;
/* 175 */       int i1 = (ip < iEnd) ? (in[ip++] & 0xFF) : 0;
/* 176 */       int i2 = (ip < iEnd) ? (in[ip++] & 0xFF) : 0;
/* 177 */       int o0 = i0 >>> 2;
/* 178 */       int o1 = (i0 & 0x3) << 4 | i1 >>> 4;
/* 179 */       int o2 = (i1 & 0xF) << 2 | i2 >>> 6;
/* 180 */       int o3 = i2 & 0x3F;
/* 181 */       out[op++] = charMap[o0];
/* 182 */       out[op++] = charMap[o1];
/* 183 */       out[op] = (op < oDataLen) ? charMap[o2] : '=';
/* 184 */       op++;
/* 185 */       out[op] = (op < oDataLen) ? charMap[o3] : '=';
/* 186 */       op++;
/*     */     } 
/* 188 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String decodeString(String s) {
/* 196 */     return decodeString(s, false);
/*     */   }
/*     */   
/*     */   public static String decodeString(String s, boolean useUrlSafeEncoding) {
/* 200 */     return new String(decode(s.toCharArray(), useUrlSafeEncoding ? urlsafeMap.decodingMap : regularMap.decodingMap));
/*     */   }
/*     */   
/*     */   public static byte[] decodeLines(String s) {
/* 204 */     return decodeLines(s, regularMap.decodingMap);
/*     */   }
/*     */   
/*     */   public static byte[] decodeLines(String s, CharMap inverseCharMap) {
/* 208 */     return decodeLines(s, inverseCharMap.decodingMap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] decodeLines(String s, byte[] inverseCharMap) {
/* 218 */     char[] buf = new char[s.length()];
/* 219 */     int p = 0;
/* 220 */     for (int ip = 0; ip < s.length(); ip++) {
/* 221 */       char c = s.charAt(ip);
/* 222 */       if (c != ' ' && c != '\r' && c != '\n' && c != '\t') {
/* 223 */         buf[p++] = c;
/*     */       }
/*     */     } 
/* 226 */     return decode(buf, 0, p, inverseCharMap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] decode(String s) {
/* 234 */     return decode(s.toCharArray());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] decode(String s, CharMap inverseCharMap) {
/* 243 */     return decode(s.toCharArray(), inverseCharMap);
/*     */   }
/*     */   
/*     */   public static byte[] decode(char[] in, byte[] inverseCharMap) {
/* 247 */     return decode(in, 0, in.length, inverseCharMap);
/*     */   }
/*     */   
/*     */   public static byte[] decode(char[] in, CharMap inverseCharMap) {
/* 251 */     return decode(in, 0, in.length, inverseCharMap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] decode(char[] in) {
/* 259 */     return decode(in, 0, in.length, regularMap.decodingMap);
/*     */   }
/*     */   
/*     */   public static byte[] decode(char[] in, int iOff, int iLen, CharMap inverseCharMap) {
/* 263 */     return decode(in, iOff, iLen, inverseCharMap.decodingMap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] decode(char[] in, int iOff, int iLen, byte[] inverseCharMap) {
/* 274 */     if (iLen % 4 != 0) {
/* 275 */       throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
/*     */     }
/* 277 */     while (iLen > 0 && in[iOff + iLen - 1] == '=') {
/* 278 */       iLen--;
/*     */     }
/* 280 */     int oLen = iLen * 3 / 4;
/* 281 */     byte[] out = new byte[oLen];
/* 282 */     int ip = iOff;
/* 283 */     int iEnd = iOff + iLen;
/* 284 */     int op = 0;
/* 285 */     while (ip < iEnd) {
/* 286 */       int i0 = in[ip++];
/* 287 */       int i1 = in[ip++];
/* 288 */       int i2 = (ip < iEnd) ? in[ip++] : 65;
/* 289 */       int i3 = (ip < iEnd) ? in[ip++] : 65;
/* 290 */       if (i0 > 127 || i1 > 127 || i2 > 127 || i3 > 127) {
/* 291 */         throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
/*     */       }
/* 293 */       int b0 = inverseCharMap[i0];
/* 294 */       int b1 = inverseCharMap[i1];
/* 295 */       int b2 = inverseCharMap[i2];
/* 296 */       int b3 = inverseCharMap[i3];
/* 297 */       if (b0 < 0 || b1 < 0 || b2 < 0 || b3 < 0) {
/* 298 */         throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
/*     */       }
/* 300 */       int o0 = b0 << 2 | b1 >>> 4;
/* 301 */       int o1 = (b1 & 0xF) << 4 | b2 >>> 2;
/* 302 */       int o2 = (b2 & 0x3) << 6 | b3;
/* 303 */       out[op++] = (byte)o0;
/* 304 */       if (op < oLen) {
/* 305 */         out[op++] = (byte)o1;
/*     */       }
/* 307 */       if (op < oLen) {
/* 308 */         out[op++] = (byte)o2;
/*     */       }
/*     */     } 
/* 311 */     return out;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Base64Coder.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */