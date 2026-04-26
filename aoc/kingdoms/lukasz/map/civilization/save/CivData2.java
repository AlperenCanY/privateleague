/*    */ package aoc.kingdoms.lukasz.map.civilization.save;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ 
/*    */ public class CivData2
/*    */ {
/*  8 */   public int g = 0;
/*    */ 
/*    */   
/* 11 */   public int l = 0;
/*    */ 
/*    */   
/* 14 */   public int m = 0;
/*    */ 
/*    */   
/* 17 */   public int d = 0;
/*    */ 
/*    */   
/*    */   public CivData2() {}
/*    */ 
/*    */   
/*    */   public CivData2(int civID) {
/* 24 */     this.g = (int)((Game.getCiv(civID)).fGold * 100.0F);
/* 25 */     this.l = (int)((Game.getCiv(civID)).fLegacy * 100.0F);
/* 26 */     this.m = (int)((Game.getCiv(civID)).fManpower * 100.0D);
/* 27 */     this.d = (int)((Game.getCiv(civID)).fDiplomacy * 100.0F);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void update(int civID) {
/* 33 */     (Game.getCiv(civID)).fGold = this.g / 100.0F;
/* 34 */     (Game.getCiv(civID)).fLegacy = this.l / 100.0F;
/* 35 */     (Game.getCiv(civID)).fManpower = (this.m / 100.0F);
/* 36 */     (Game.getCiv(civID)).fDiplomacy = this.d / 100.0F;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\save\CivData2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */