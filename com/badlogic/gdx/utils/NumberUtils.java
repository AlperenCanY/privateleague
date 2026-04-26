/*    */ package com.badlogic.gdx.utils;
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
/*    */ public final class NumberUtils
/*    */ {
/*    */   public static int floatToIntBits(float value) {
/* 21 */     return Float.floatToIntBits(value);
/*    */   }
/*    */   
/*    */   public static int floatToRawIntBits(float value) {
/* 25 */     return Float.floatToRawIntBits(value);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int floatToIntColor(float value) {
/* 32 */     int intBits = Float.floatToRawIntBits(value);
/* 33 */     intBits |= (int)((intBits >>> 24) * 1.003937F) << 24;
/* 34 */     return intBits;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static float intToFloatColor(int value) {
/* 41 */     return Float.intBitsToFloat(value & 0xFEFFFFFF);
/*    */   }
/*    */   
/*    */   public static float intBitsToFloat(int value) {
/* 45 */     return Float.intBitsToFloat(value);
/*    */   }
/*    */   
/*    */   public static long doubleToLongBits(double value) {
/* 49 */     return Double.doubleToLongBits(value);
/*    */   }
/*    */   
/*    */   public static double longBitsToDouble(long value) {
/* 53 */     return Double.longBitsToDouble(value);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\NumberUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */