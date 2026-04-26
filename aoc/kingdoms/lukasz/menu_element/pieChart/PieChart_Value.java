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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart_Value.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */