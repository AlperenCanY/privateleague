/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivBattleWidthBelow
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivBattleWidthBelow(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     return (BattleManager.getBattleWidth(iCivID) < this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 23 */     return Game.lang.get("BattleWidth") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 28 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 33 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(BattleManager.getBattleWidth(Game.player.iCivID), 1) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 38 */     return Images.battleWidth;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivBattleWidthBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */