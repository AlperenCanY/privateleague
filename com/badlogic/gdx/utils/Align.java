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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Align
/*    */ {
/*    */   public static final int center = 1;
/*    */   public static final int top = 2;
/*    */   public static final int bottom = 4;
/*    */   public static final int left = 8;
/*    */   public static final int right = 16;
/*    */   public static final int topLeft = 10;
/*    */   public static final int topRight = 18;
/*    */   public static final int bottomLeft = 12;
/*    */   public static final int bottomRight = 20;
/*    */   
/*    */   public static final boolean isLeft(int align) {
/* 34 */     return ((align & 0x8) != 0);
/*    */   }
/*    */   
/*    */   public static final boolean isRight(int align) {
/* 38 */     return ((align & 0x10) != 0);
/*    */   }
/*    */   
/*    */   public static final boolean isTop(int align) {
/* 42 */     return ((align & 0x2) != 0);
/*    */   }
/*    */   
/*    */   public static final boolean isBottom(int align) {
/* 46 */     return ((align & 0x4) != 0);
/*    */   }
/*    */   
/*    */   public static final boolean isCenterVertical(int align) {
/* 50 */     return ((align & 0x2) == 0 && (align & 0x4) == 0);
/*    */   }
/*    */   
/*    */   public static final boolean isCenterHorizontal(int align) {
/* 54 */     return ((align & 0x8) == 0 && (align & 0x10) == 0);
/*    */   }
/*    */   
/*    */   public static String toString(int align) {
/* 58 */     StringBuilder buffer = new StringBuilder(13);
/* 59 */     if ((align & 0x2) != 0) {
/* 60 */       buffer.append("top,");
/* 61 */     } else if ((align & 0x4) != 0) {
/* 62 */       buffer.append("bottom,");
/*    */     } else {
/* 64 */       buffer.append("center,");
/* 65 */     }  if ((align & 0x8) != 0) {
/* 66 */       buffer.append("left");
/* 67 */     } else if ((align & 0x10) != 0) {
/* 68 */       buffer.append("right");
/*    */     } else {
/* 70 */       buffer.append("center");
/* 71 */     }  return buffer.toString();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Align.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */