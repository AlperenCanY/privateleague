/*    */ package aoc.kingdoms.lukasz.map.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProvinceCut
/*    */ {
/*    */   private List<Short> lPointsX;
/*    */   private List<Short> lPointsY;
/* 12 */   public int iMinX = 0;
/* 13 */   public int iMaxX = 0;
/* 14 */   public int iMinY = 0;
/* 15 */   public int iMaxY = 0;
/*    */ 
/*    */   
/*    */   private int iPointsSize;
/*    */ 
/*    */ 
/*    */   
/*    */   public ProvinceCut(List<Short> nPointsX, List<Short> nPointsY) {
/* 23 */     this.lPointsX = nPointsX;
/* 24 */     this.lPointsY = nPointsY;
/*    */     
/* 26 */     this.iPointsSize = this.lPointsX.size();
/*    */     
/* 28 */     if (this.iPointsSize > 0) {
/* 29 */       this.iMinX = ((Short)this.lPointsX.get(0)).shortValue();
/* 30 */       this.iMaxX = ((Short)this.lPointsX.get(0)).shortValue();
/* 31 */       this.iMinY = ((Short)this.lPointsY.get(0)).shortValue();
/* 32 */       this.iMaxY = ((Short)this.lPointsY.get(0)).shortValue();
/*    */       
/* 34 */       for (int i = 1; i < this.iPointsSize; i++) {
/* 35 */         if (((Short)this.lPointsX.get(i)).shortValue() > this.iMaxX) {
/* 36 */           this.iMaxX = ((Short)this.lPointsX.get(i)).shortValue();
/*    */         }
/*    */         
/* 39 */         if (((Short)this.lPointsX.get(i)).shortValue() < this.iMinX) {
/* 40 */           this.iMinX = ((Short)this.lPointsX.get(i)).shortValue();
/*    */         }
/*    */         
/* 43 */         if (((Short)this.lPointsY.get(i)).shortValue() > this.iMaxY) {
/* 44 */           this.iMaxY = ((Short)this.lPointsY.get(i)).shortValue();
/*    */         }
/*    */         
/* 47 */         if (((Short)this.lPointsY.get(i)).shortValue() < this.iMinY) {
/* 48 */           this.iMinY = ((Short)this.lPointsY.get(i)).shortValue();
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getPointsX(int i) {
/* 57 */     return ((Short)this.lPointsX.get(i)).shortValue() * Game.mapBG.iMapScale;
/*    */   }
/*    */   
/*    */   public final int getPointsY(int i) {
/* 61 */     return ((Short)this.lPointsY.get(i)).shortValue() * Game.mapBG.iMapScale;
/*    */   }
/*    */   
/*    */   public final int getPointsSize() {
/* 65 */     return this.iPointsSize;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceCut.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */