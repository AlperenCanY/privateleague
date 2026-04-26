/*     */ package META-INF.versions.10.org.lwjgl.system;
/*     */ 
/*     */ import org.lwjgl.system.APIUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   static {
/*  20 */     APIUtil.apiLog("Java 10 multiplyHigh enabled");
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
/*     */   public static boolean mathIsPoT(int value) {
/*  36 */     return (Integer.bitCount(value) == 1);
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
/*  50 */     return 1 << 32 - Integer.numberOfLeadingZeros(value - 1);
/*     */   }
/*     */   
/*     */   public static boolean mathHasZeroByte(int value) {
/*  54 */     return ((value - 16843009 & (value ^ 0xFFFFFFFF) & 0x80808080) != 0);
/*     */   }
/*     */   
/*     */   public static boolean mathHasZeroByte(long value) {
/*  58 */     return ((value - 72340172838076673L & (value ^ 0xFFFFFFFFFFFFFFFFL) & 0x8080808080808080L) != 0L);
/*     */   }
/*     */   
/*     */   public static boolean mathHasZeroShort(int value) {
/*  62 */     return ((value & 0xFFFF) == 0 || value >>> 16 == 0);
/*     */   }
/*     */   
/*     */   public static boolean mathHasZeroShort(long value) {
/*  66 */     return ((value - 281479271743489L & (value ^ 0xFFFFFFFFFFFFFFFFL) & 0x8000800080008000L) != 0L);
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
/*  78 */     long result = Math.multiplyHigh(x, y);
/*  79 */     if (x < 0L) {
/*  80 */       result += y;
/*     */     }
/*  82 */     if (y < 0L) {
/*  83 */       result += x;
/*     */     }
/*  85 */     return result;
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
/*  97 */     return Math.multiplyHigh(x, y);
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
/* 112 */     if (0L <= divisor) {
/* 113 */       if (0L <= dividend) {
/* 114 */         return dividend / divisor;
/*     */       }
/* 116 */       return udivdi3(dividend, divisor);
/*     */     } 
/*     */     
/* 119 */     return (Long.compareUnsigned(dividend, divisor) < 0) ? 0L : 1L;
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
/* 135 */     if (0L < dividend && 0L < divisor) {
/* 136 */       return dividend % divisor;
/*     */     }
/* 138 */     return (Long.compareUnsigned(dividend, divisor) < 0) ? 
/* 139 */       dividend : (
/* 140 */       dividend - divisor * udivdi3(dividend, divisor));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static long udivdi3(long u, long v) {
/* 147 */     if (v >>> 32L == 0L) {
/*     */       
/* 149 */       if (u >>> 32L < v) {
/* 150 */         long l = (u >>> 1L) / v << Long.numberOfLeadingZeros(v) >>> 31L;
/* 151 */         if (u - l * v >= v) {
/* 152 */           l++;
/*     */         }
/* 154 */         return l;
/*     */       } 
/* 156 */       long u1 = u >>> 32L;
/* 157 */       long q1 = u1 / v;
/* 158 */       long l1 = (u1 - q1 * v << 32L | u & 0xFFFFFFFFL) / v;
/* 159 */       return q1 << 32L | l1;
/*     */     } 
/*     */ 
/*     */     
/* 163 */     int n = Long.numberOfLeadingZeros(v);
/* 164 */     long q0 = (u >>> 1L) / (v << n >>> 32L) << n >>> 31L;
/* 165 */     if (q0 != 0L) {
/* 166 */       q0--;
/*     */     }
/* 168 */     if (Long.compareUnsigned(u - q0 * v, v) >= 0) {
/* 169 */       q0++;
/*     */     }
/* 171 */     return q0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\META-INF\versions\10\org\lwjgl\system\MathUtil.class
 * Java compiler version: 10 (54.0)
 * JD-Core Version:       1.1.3
 */