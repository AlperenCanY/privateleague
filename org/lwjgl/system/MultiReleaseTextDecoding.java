/*    */ package org.lwjgl.system;
/*    */ 
/*    */ import java.nio.charset.StandardCharsets;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class MultiReleaseTextDecoding
/*    */ {
/*    */   static String decodeUTF8(long source, int length) {
/* 25 */     if (length <= 0) {
/* 26 */       return "";
/*    */     }
/*    */     
/* 29 */     if (Checks.DEBUG) {
/*    */       
/* 31 */       byte[] bytes = (length <= MemoryUtil.ARRAY_TLC_SIZE) ? MemoryUtil.ARRAY_TLC_BYTE.get() : new byte[length];
/* 32 */       MemoryUtil.memByteBuffer(source, length).get(bytes, 0, length);
/* 33 */       return new String(bytes, 0, length, StandardCharsets.UTF_8);
/*    */     } 
/*    */     
/* 36 */     char[] string = (length <= MemoryUtil.ARRAY_TLC_SIZE) ? MemoryUtil.ARRAY_TLC_CHAR.get() : new char[length];
/*    */     
/* 38 */     int i = 0, position = 0;
/*    */     
/* 40 */     while (position < length) {
/*    */       char c;
/*    */       
/* 43 */       int b0 = MemoryUtil.UNSAFE.getByte(null, source + position++) & 0xFF;
/* 44 */       if (b0 < 128) {
/* 45 */         c = (char)b0;
/*    */       } else {
/* 47 */         int b1 = MemoryUtil.UNSAFE.getByte(null, source + position++) & 0x3F;
/* 48 */         if ((b0 & 0xE0) == 192) {
/* 49 */           c = (char)((b0 & 0x1F) << 6 | b1);
/*    */         } else {
/* 51 */           int b2 = MemoryUtil.UNSAFE.getByte(null, source + position++) & 0x3F;
/* 52 */           if ((b0 & 0xF0) == 224) {
/* 53 */             c = (char)((b0 & 0xF) << 12 | b1 << 6 | b2);
/*    */           } else {
/* 55 */             int b3 = MemoryUtil.UNSAFE.getByte(null, source + position++) & 0x3F;
/* 56 */             int cp = (b0 & 0x7) << 18 | b1 << 12 | b2 << 6 | b3;
/*    */             
/* 58 */             if (i < length) {
/* 59 */               string[i++] = (char)((cp >>> 10) + 55232);
/*    */             }
/* 61 */             c = (char)((cp & 0x3FF) + 56320);
/*    */           } 
/*    */         } 
/*    */       } 
/* 65 */       if (i < length) {
/* 66 */         string[i++] = c;
/*    */       }
/*    */     } 
/*    */     
/* 70 */     return new String(string, 0, Math.min(i, length));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\MultiReleaseTextDecoding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */