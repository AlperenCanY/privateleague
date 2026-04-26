/*    */ package com.badlogic.gdx.utils;
/*    */ 
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.OutputStream;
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
/*    */ public class DataOutput
/*    */   extends DataOutputStream
/*    */ {
/*    */   public DataOutput(OutputStream out) {
/* 27 */     super(out);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int writeInt(int value, boolean optimizePositive) throws IOException {
/* 34 */     if (!optimizePositive) value = value << 1 ^ value >> 31; 
/* 35 */     if (value >>> 7 == 0) {
/* 36 */       write((byte)value);
/* 37 */       return 1;
/*    */     } 
/* 39 */     write((byte)(value & 0x7F | 0x80));
/* 40 */     if (value >>> 14 == 0) {
/* 41 */       write((byte)(value >>> 7));
/* 42 */       return 2;
/*    */     } 
/* 44 */     write((byte)(value >>> 7 | 0x80));
/* 45 */     if (value >>> 21 == 0) {
/* 46 */       write((byte)(value >>> 14));
/* 47 */       return 3;
/*    */     } 
/* 49 */     write((byte)(value >>> 14 | 0x80));
/* 50 */     if (value >>> 28 == 0) {
/* 51 */       write((byte)(value >>> 21));
/* 52 */       return 4;
/*    */     } 
/* 54 */     write((byte)(value >>> 21 | 0x80));
/* 55 */     write((byte)(value >>> 28));
/* 56 */     return 5;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void writeString(@Null String value) throws IOException {
/* 62 */     if (value == null) {
/* 63 */       write(0);
/*    */       return;
/*    */     } 
/* 66 */     int charCount = value.length();
/* 67 */     if (charCount == 0) {
/* 68 */       writeByte(1);
/*    */       return;
/*    */     } 
/* 71 */     writeInt(charCount + 1, true);
/*    */     
/* 73 */     int charIndex = 0;
/* 74 */     for (; charIndex < charCount; charIndex++) {
/* 75 */       int c = value.charAt(charIndex);
/* 76 */       if (c > 127)
/* 77 */         break;  write((byte)c);
/*    */     } 
/* 79 */     if (charIndex < charCount) writeString_slow(value, charCount, charIndex); 
/*    */   }
/*    */   
/*    */   private void writeString_slow(String value, int charCount, int charIndex) throws IOException {
/* 83 */     for (; charIndex < charCount; charIndex++) {
/* 84 */       int c = value.charAt(charIndex);
/* 85 */       if (c <= 127) {
/* 86 */         write((byte)c);
/* 87 */       } else if (c > 2047) {
/* 88 */         write((byte)(0xE0 | c >> 12 & 0xF));
/* 89 */         write((byte)(0x80 | c >> 6 & 0x3F));
/* 90 */         write((byte)(0x80 | c & 0x3F));
/*    */       } else {
/* 92 */         write((byte)(0xC0 | c >> 6 & 0x1F));
/* 93 */         write((byte)(0x80 | c & 0x3F));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\DataOutput.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */