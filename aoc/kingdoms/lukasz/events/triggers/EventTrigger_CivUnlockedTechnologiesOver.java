/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventTrigger_CivUnlockedTechnologiesOver
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivUnlockedTechnologiesOver(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     return (Game.getCiv(iCivID).getResearchedTechnologies() > this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 23 */     return Game.lang.get("UnlockedTechnologies") + " > ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 28 */     return "" + CFG.getPrecision2(this.value, 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 33 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getResearchedTechnologies(), 1) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 38 */     return Game_Calendar.IMG_TECHNOLOGY;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivUnlockedTechnologiesOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */