/*    */ package aoc.kingdoms.lukasz.menu_element.pieChart;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class PieChart_Data
/*    */ {
/* 10 */   private List<PieChart_Value> pieChartValues = new ArrayList<>();
/* 11 */   private int pieChartValuesSize = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public float getPieChartValue_ColorR(int i) {
/* 16 */     return Game.getCiv(getPieChartValue(i).getDataID()).getR();
/*    */   }
/*    */   
/*    */   public float getPieChartValue_ColorG(int i) {
/* 20 */     return Game.getCiv(getPieChartValue(i).getDataID()).getG();
/*    */   }
/*    */   
/*    */   public float getPieChartValue_ColorB(int i) {
/* 24 */     return Game.getCiv(getPieChartValue(i).getDataID()).getB();
/*    */   }
/*    */   
/*    */   public int getCivID(int i) {
/* 28 */     return getPieChartValue(i).getDataID();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void sortAndBuild_PieChartValues() {
/* 34 */     List<PieChart_Value> tempPieChartValues = new ArrayList<>();
/*    */     
/* 36 */     float countedValues = 0.0F;
/*    */     int i;
/* 38 */     for (i = 0; i < getPieChartValuesSize(); i++) {
/* 39 */       tempPieChartValues.add(getPieChartValue(i));
/* 40 */       countedValues = (float)(countedValues + getPieChartValue(i).getValue());
/*    */     } 
/*    */     
/* 43 */     this.pieChartValues.clear();
/*    */     
/* 45 */     while (tempPieChartValues.size() > 0) {
/* 46 */       int nMinID = 0;
/*    */       
/* 48 */       for (int j = 1; j < tempPieChartValues.size(); j++) {
/* 49 */         if (((PieChart_Value)tempPieChartValues.get(nMinID)).getValue() < ((PieChart_Value)tempPieChartValues.get(j)).getValue()) {
/* 50 */           nMinID = j;
/*    */         }
/*    */       } 
/*    */       
/* 54 */       this.pieChartValues.add(tempPieChartValues.get(nMinID));
/* 55 */       tempPieChartValues.remove(nMinID);
/*    */     } 
/*    */     
/* 58 */     for (i = 0; i < getPieChartValuesSize(); i++) {
/* 59 */       getPieChartValue(i).setPercentage((float)(getPieChartValue(i).getValue() * 100.0D / countedValues));
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void addPieChartValues(PieChart_Value nPieChartValue) {
/* 67 */     this.pieChartValues.add(nPieChartValue);
/* 68 */     this.pieChartValuesSize = this.pieChartValues.size();
/*    */   }
/*    */   
/*    */   public final PieChart_Value getPieChartValue(int i) {
/* 72 */     return this.pieChartValues.get(i);
/*    */   }
/*    */   
/*    */   public final int getPieChartValuesSize() {
/* 76 */     return this.pieChartValuesSize;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart_Data.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */