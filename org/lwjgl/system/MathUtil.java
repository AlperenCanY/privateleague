/*     */ package org.lwjgl.system;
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
/*     */ public final class MathUtil
/*     */ {
/*     */   public static boolean mathIsPoT(int value) {
/*  28 */     return (Integer.bitCount(value) == 1);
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
/*     */   public static int mathRoundPoT(int value) {
/*  42 */     return 1 << 32 - Integer.numberOfLeadingZeros(value - 1);
/*     */   }
/*     */   
/*     */   public static boolean mathHasZeroByte(int value) {
/*  46 */     return ((value - 16843009 & (value ^ 0xFFFFFFFF) & 0x80808080) != 0);
/*     */   }
/*     */   
/*     */   public static boolean mathHasZeroByte(long value) {
/*  50 */     return ((value - 72340172838076673L & (value ^ 0xFFFFFFFFFFFFFFFFL) & 0x8080808080808080L) != 0L);
/*     */   }
/*     */   
/*     */   public static boolean mathHasZeroShort(int value) {
/*  54 */     return ((value & 0xFFFF) == 0 || value >>> 16 == 0);
/*     */   }
/*     */   
/*     */   public static boolean mathHasZeroShort(long value) {
/*  58 */     return ((value - 281479271743489L & (value ^ 0xFFFFFFFFFFFFFFFFL) & 0x8000800080008000L) != 0L);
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
/*     */   public static long mathMultiplyHighU64(long x, long y) {
/*  70 */     long x0 = x & 0xFFFFFFFFL;
/*  71 */     long x1 = x >>> 32L;
/*  72 */     long y0 = y & 0xFFFFFFFFL;
/*  73 */     long y1 = y >>> 32L;
/*     */     
/*  75 */     long t = x1 * y0 + (x0 * y0 >>> 32L);
/*     */     
/*  77 */     return x1 * y1 + (t >>> 32L) + ((t & 0xFFFFFFFFL) + x0 * y1 >>> 32L);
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
/*     */   public static long mathMultiplyHighS64(long x, long y) {
/*  89 */     long x0 = x & 0xFFFFFFFFL;
/*  90 */     long x1 = x >> 32L;
/*  91 */     long y0 = y & 0xFFFFFFFFL;
/*  92 */     long y1 = y >> 32L;
/*     */     
/*  94 */     long t = x1 * y0 + (x0 * y0 >>> 32L);
/*     */     
/*  96 */     return x1 * y1 + (t >> 32L) + ((t & 0xFFFFFFFFL) + x0 * y1 >> 32L);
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
/*     */   public static long mathDivideUnsigned(long dividend, long divisor) {
/* 111 */     if (0L <= divisor) {
/* 112 */       return (0L <= dividend) ? (dividend / divisor) : 
/*     */         
/* 114 */         udivdi3(dividend, divisor);
/*     */     }
/* 116 */     return (Long.compareUnsigned(dividend, divisor) < 0) ? 0L : 1L;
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
/*     */   public static long mathRemainderUnsigned(long dividend, long divisor) {
/* 132 */     if (0L < dividend && 0L < divisor) {
/* 133 */       return dividend % divisor;
/*     */     }
/* 135 */     return (Long.compareUnsigned(dividend, divisor) < 0) ? dividend : (dividend - divisor * 
/*     */       
/* 137 */       udivdi3(dividend, divisor));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static long udivdi3(long u, long v) {
/* 144 */     if (v >>> 32L == 0L) {
/*     */       
/* 146 */       if (u >>> 32L < v) {
/* 147 */         long l = (u >>> 1L) / v << Long.numberOfLeadingZeros(v) >>> 31L;
/* 148 */         if (u - l * v >= v) {
/* 149 */           l++;
/*     */         }
/* 151 */         return l;
/*     */       } 
/* 153 */       long u1 = u >>> 32L;
/* 154 */       long q1 = u1 / v;
/* 155 */       long l1 = (u1 - q1 * v << 32L | u & 0xFFFFFFFFL) / v;
/* 156 */       return q1 << 32L | l1;
/*     */     } 
/*     */ 
/*     */     
/* 160 */     int n = Long.numberOfLeadingZeros(v);
/* 161 */     long q0 = (u >>> 1L) / (v << n >>> 32L) << n >>> 31L;
/* 162 */     if (q0 != 0L) {
/* 163 */       q0--;
/*     */     }
/* 165 */     if (Long.compareUnsigned(u - q0 * v, v) >= 0) {
/* 166 */       q0++;
/*     */     }
/* 168 */     return q0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\MathUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */