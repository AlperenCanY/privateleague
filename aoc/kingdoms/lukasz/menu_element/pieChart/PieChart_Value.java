/*    */ package aoc.kingdoms.lukasz.menu_element.pieChart;
/*    */ 
/*    */ 
/*    */ public class PieChart_Value
/*    */ {
/*    */   private int iDataID;
/*  7 */   private double fValue = 1.0D;
/*    */   
/*    */   private float fPercentage;
/*    */   
/*    */   public PieChart_Value(int iDataID, float fValue) {
/* 12 */     this.iDataID = iDataID;
/* 13 */     this.fValue = fValue;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getDataID() {
/* 19 */     return this.iDataID;
/*    */   }
/*    */   
/*    */   public final double getValue() {
/* 23 */     return this.fValue;
/*    */   }
/*    */   
/*    */   public final float getPercentage() {
/* 27 */     return this.fPercentage;
/*    */   }
/*    */   
/*    */   public final void setPercentage(float fPercentage) {
/* 31 */     this.fPercentage = fPercentage;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart_Value.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */