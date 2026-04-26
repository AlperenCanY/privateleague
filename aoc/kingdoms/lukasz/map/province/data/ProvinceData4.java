/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProvinceData4
/*    */ {
/*    */   public boolean u = false;
/* 11 */   public float s = 0.0F;
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isUnderSiege() {
/* 16 */     return this.u;
/*    */   }
/*    */   
/*    */   public void setIsUnderSiege(int provinceID, boolean isUnderSiege) {
/* 20 */     this.u = isUnderSiege;
/*    */     
/* 22 */     if (isUnderSiege) {
/* 23 */       Game.getCiv(Game.getProvince(provinceID).getCivID()).addUnderSiege(provinceID);
/*    */     } else {
/*    */       
/* 26 */       Game.getCiv(Game.getProvince(provinceID).getCivID()).removeUnderSiege(provinceID);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void setIsUnderSiege_Just(boolean isUnderSiege) {
/* 31 */     this.u = isUnderSiege;
/*    */   }
/*    */   
/*    */   public float getSiegeProgress() {
/* 35 */     return this.s;
/*    */   }
/*    */   
/*    */   public void setSiegeProgress(float siegeProgress) {
/* 39 */     this.s = siegeProgress;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData4.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */