/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ 
/*    */ public class ProvinceData
/*    */ {
/*  8 */   public int c = 0;
/*    */   
/* 10 */   public int o = 0;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 15 */   public int w = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public int getCivID() {
/* 20 */     return this.c;
/*    */   }
/*    */   
/*    */   public void setCivID(int iCivID) {
/* 24 */     this.c = iCivID;
/*    */   }
/*    */   
/*    */   public int getOccupiedByCivID() {
/* 28 */     return this.o;
/*    */   }
/*    */   
/*    */   public void setOccupiedByCivID(int provinceID, int iOccupiedByCivID) {
/* 32 */     this.o = iOccupiedByCivID;
/*    */     
/* 34 */     if (iOccupiedByCivID != 0) {
/* 35 */       Game.getCiv(Game.getProvince(provinceID).getCivID()).addOccupiedProvince(provinceID);
/*    */     } else {
/*    */       
/* 38 */       Game.getCiv(Game.getProvince(provinceID).getCivID()).removeOccupiedProvince(provinceID);
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getWastelandLevel() {
/* 43 */     return this.w;
/*    */   }
/*    */   
/*    */   public void setWastelandLevel(int wa) {
/* 47 */     this.w = wa;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */