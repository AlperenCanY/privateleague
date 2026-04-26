/*     */ package com.badlogic.gdx.math;
/*     */ 
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class MathUtils
/*     */ {
/*     */   public static final float nanoToSec = 1.0E-9F;
/*     */   public static final float FLOAT_ROUNDING_ERROR = 1.0E-6F;
/*     */   public static final float PI = 3.1415927F;
/*     */   public static final float PI2 = 6.2831855F;
/*     */   public static final float HALF_PI = 1.5707964F;
/*     */   public static final float E = 2.7182817F;
/*     */   private static final int SIN_BITS = 14;
/*     */   private static final int SIN_MASK = 16383;
/*     */   private static final int SIN_COUNT = 16384;
/*     */   private static final float radFull = 6.2831855F;
/*     */   private static final float degFull = 360.0F;
/*     */   private static final float radToIndex = 2607.5945F;
/*     */   private static final float degToIndex = 45.511112F;
/*     */   public static final float radiansToDegrees = 57.295776F;
/*     */   public static final float radDeg = 57.295776F;
/*     */   public static final float degreesToRadians = 0.017453292F;
/*     */   public static final float degRad = 0.017453292F;
/*     */   
/*     */   private static class Sin
/*     */   {
/*  57 */     static final float[] table = new float[16384];
/*     */     static {
/*     */       int i;
/*  60 */       for (i = 0; i < 16384; i++)
/*  61 */         table[i] = (float)Math.sin(((i + 0.5F) / 16384.0F * 6.2831855F)); 
/*  62 */       for (i = 0; i < 360; i += 90) {
/*  63 */         table[(int)(i * 45.511112F) & 0x3FFF] = (float)Math.sin((i * 0.017453292F));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static float sin(float radians) {
/*  70 */     return Sin.table[(int)(radians * 2607.5945F) & 0x3FFF];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static float cos(float radians) {
/*  76 */     return Sin.table[(int)((radians + 1.5707964F) * 2607.5945F) & 0x3FFF];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static float sinDeg(float degrees) {
/*  82 */     return Sin.table[(int)(degrees * 45.511112F) & 0x3FFF];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static float cosDeg(float degrees) {
/*  88 */     return Sin.table[(int)((degrees + 90.0F) * 45.511112F) & 0x3FFF];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float atan2(float y, float x) {
/*  96 */     if (x == 0.0F) {
/*  97 */       if (y > 0.0F) return 1.5707964F; 
/*  98 */       if (y == 0.0F) return 0.0F; 
/*  99 */       return -1.5707964F;
/*     */     } 
/* 101 */     float z = y / x;
/* 102 */     if (Math.abs(z) < 1.0F) {
/* 103 */       float f = z / (1.0F + 0.28F * z * z);
/* 104 */       if (x < 0.0F) return f + ((y < 0.0F) ? -3.1415927F : 3.1415927F); 
/* 105 */       return f;
/*     */     } 
/* 107 */     float atan = 1.5707964F - z / (z * z + 0.28F);
/* 108 */     return (y < 0.0F) ? (atan - 3.1415927F) : atan;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float acos(float a) {
/* 117 */     float a2 = a * a;
/* 118 */     float a3 = a * a2;
/* 119 */     if (a >= 0.0F) {
/* 120 */       return (float)Math.sqrt((1.0F - a)) * (1.5707288F - 0.2121144F * a + 0.074261F * a2 - 0.0187293F * a3);
/*     */     }
/*     */ 
/*     */     
/* 124 */     return 3.1415927F - (float)Math.sqrt((1.0F + a)) * (1.5707288F + 0.2121144F * a + 0.074261F * a2 + 0.0187293F * a3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float asin(float a) {
/* 135 */     float a2 = a * a;
/* 136 */     float a3 = a * a2;
/* 137 */     if (a >= 0.0F) {
/* 138 */       return 1.5707964F - (float)Math.sqrt((1.0F - a)) * (1.5707288F - 0.2121144F * a + 0.074261F * a2 - 0.0187293F * a3);
/*     */     }
/*     */ 
/*     */     
/* 142 */     return -1.5707964F + (float)Math.sqrt((1.0F + a)) * (1.5707288F + 0.2121144F * a + 0.074261F * a2 + 0.0187293F * a3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 149 */   public static Random random = new RandomXS128(); private static final int BIG_ENOUGH_INT = 16384;
/*     */   private static final double BIG_ENOUGH_FLOOR = 16384.0D;
/*     */   
/*     */   public static int random(int range) {
/* 153 */     return random.nextInt(range + 1);
/*     */   }
/*     */   private static final double CEIL = 0.9999999D; private static final double BIG_ENOUGH_CEIL = 16384.999999999996D; private static final double BIG_ENOUGH_ROUND = 16384.5D;
/*     */   
/*     */   public static int random(int start, int end) {
/* 158 */     return start + random.nextInt(end - start + 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static long random(long range) {
/* 164 */     return random(0L, range);
/*     */   }
/*     */ 
/*     */   
/*     */   public static long random(long start, long end) {
/* 169 */     long rand = random.nextLong();
/*     */ 
/*     */     
/* 172 */     if (end < start) {
/* 173 */       long t = end;
/* 174 */       end = start;
/* 175 */       start = t;
/*     */     } 
/* 177 */     long bound = end - start + 1L;
/*     */ 
/*     */     
/* 180 */     long randLow = rand & 0xFFFFFFFFL;
/* 181 */     long boundLow = bound & 0xFFFFFFFFL;
/* 182 */     long randHigh = rand >>> 32L;
/* 183 */     long boundHigh = bound >>> 32L;
/* 184 */     return start + (randHigh * boundLow >>> 32L) + (randLow * boundHigh >>> 32L) + randHigh * boundHigh;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean randomBoolean() {
/* 189 */     return random.nextBoolean();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean randomBoolean(float chance) {
/* 194 */     return (random() < chance);
/*     */   }
/*     */ 
/*     */   
/*     */   public static float random() {
/* 199 */     return random.nextFloat();
/*     */   }
/*     */ 
/*     */   
/*     */   public static float random(float range) {
/* 204 */     return random.nextFloat() * range;
/*     */   }
/*     */ 
/*     */   
/*     */   public static float random(float start, float end) {
/* 209 */     return start + random.nextFloat() * (end - start);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int randomSign() {
/* 214 */     return 0x1 | random.nextInt() >> 31;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float randomTriangular() {
/* 222 */     return random.nextFloat() - random.nextFloat();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float randomTriangular(float max) {
/* 231 */     return (random.nextFloat() - random.nextFloat()) * max;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float randomTriangular(float min, float max) {
/* 241 */     return randomTriangular(min, max, (min + max) * 0.5F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float randomTriangular(float min, float max, float mode) {
/* 250 */     float u = random.nextFloat();
/* 251 */     float d = max - min;
/* 252 */     if (u <= (mode - min) / d) return min + (float)Math.sqrt((u * d * (mode - min))); 
/* 253 */     return max - (float)Math.sqrt(((1.0F - u) * d * (max - mode)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nextPowerOfTwo(int value) {
/* 260 */     if (value == 0) return 1; 
/* 261 */     value--;
/* 262 */     value |= value >> 1;
/* 263 */     value |= value >> 2;
/* 264 */     value |= value >> 4;
/* 265 */     value |= value >> 8;
/* 266 */     value |= value >> 16;
/* 267 */     return value + 1;
/*     */   }
/*     */   
/*     */   public static boolean isPowerOfTwo(int value) {
/* 271 */     return (value != 0 && (value & value - 1) == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static short clamp(short value, short min, short max) {
/* 277 */     if (value < min) return min; 
/* 278 */     if (value > max) return max; 
/* 279 */     return value;
/*     */   }
/*     */   
/*     */   public static int clamp(int value, int min, int max) {
/* 283 */     if (value < min) return min; 
/* 284 */     if (value > max) return max; 
/* 285 */     return value;
/*     */   }
/*     */   
/*     */   public static long clamp(long value, long min, long max) {
/* 289 */     if (value < min) return min; 
/* 290 */     if (value > max) return max; 
/* 291 */     return value;
/*     */   }
/*     */   
/*     */   public static float clamp(float value, float min, float max) {
/* 295 */     if (value < min) return min; 
/* 296 */     if (value > max) return max; 
/* 297 */     return value;
/*     */   }
/*     */   
/*     */   public static double clamp(double value, double min, double max) {
/* 301 */     if (value < min) return min; 
/* 302 */     if (value > max) return max; 
/* 303 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float lerp(float fromValue, float toValue, float progress) {
/* 310 */     return fromValue + (toValue - fromValue) * progress;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float norm(float rangeStart, float rangeEnd, float value) {
/* 319 */     return (value - rangeStart) / (rangeEnd - rangeStart);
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
/*     */   public static float map(float inRangeStart, float inRangeEnd, float outRangeStart, float outRangeEnd, float value) {
/* 331 */     return outRangeStart + (value - inRangeStart) * (outRangeEnd - outRangeStart) / (inRangeEnd - inRangeStart);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float lerpAngle(float fromRadians, float toRadians, float progress) {
/* 342 */     float delta = (toRadians - fromRadians + 6.2831855F + 3.1415927F) % 6.2831855F - 3.1415927F;
/* 343 */     return (fromRadians + delta * progress + 6.2831855F) % 6.2831855F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float lerpAngleDeg(float fromDegrees, float toDegrees, float progress) {
/* 354 */     float delta = (toDegrees - fromDegrees + 360.0F + 180.0F) % 360.0F - 180.0F;
/* 355 */     return (fromDegrees + delta * progress + 360.0F) % 360.0F;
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
/*     */   public static int floor(float value) {
/* 369 */     return (int)(value + 16384.0D) - 16384;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int floorPositive(float value) {
/* 375 */     return (int)value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ceil(float value) {
/* 381 */     return 16384 - (int)(16384.0D - value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ceilPositive(float value) {
/* 387 */     return (int)(value + 0.9999999D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int round(float value) {
/* 393 */     return (int)(value + 16384.5D) - 16384;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int roundPositive(float value) {
/* 398 */     return (int)(value + 0.5F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isZero(float value) {
/* 403 */     return (Math.abs(value) <= 1.0E-6F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isZero(float value, float tolerance) {
/* 409 */     return (Math.abs(value) <= tolerance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEqual(float a, float b) {
/* 416 */     return (Math.abs(a - b) <= 1.0E-6F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEqual(float a, float b, float tolerance) {
/* 424 */     return (Math.abs(a - b) <= tolerance);
/*     */   }
/*     */ 
/*     */   
/*     */   public static float log(float a, float value) {
/* 429 */     return (float)(Math.log(value) / Math.log(a));
/*     */   }
/*     */ 
/*     */   
/*     */   public static float log2(float value) {
/* 434 */     return log(2.0F, value);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\MathUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */