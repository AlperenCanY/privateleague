/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventTrigger_CivResearchPerMonthOver
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_CivResearchPerMonthOver(float value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     return ((Game.getCiv(iCivID)).fResearchPerMonth > this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 23 */     return Game.lang.get("ResearchPerMonth") + " > ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 28 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 33 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fResearchPerMonth, 100) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 38 */     return Game_Calendar.IMG_TECHNOLOGY;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivResearchPerMonthOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */