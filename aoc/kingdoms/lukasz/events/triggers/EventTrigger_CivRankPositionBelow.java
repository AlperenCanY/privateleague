/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivRankPositionBelow
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivRankPositionBelow(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     return ((Game.getCiv(iCivID)).iCivRankPosition < this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 22 */     return Game.lang.get("CivilizationRanking") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 27 */     return "" + CFG.getPrecision2(this.value, 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 32 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).iCivRankPosition, 1) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 37 */     return Images.rankGold;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivRankPositionBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */