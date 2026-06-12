/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventTrigger_CivManpower_PercOfMax_Below
/*    */   extends EventTrigger_Value {
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_CivManpower_PercOfMax_Below(float value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     return ((Game.getCiv(iCivID)).fManpower / (Game.getCiv(iCivID)).fManpowerMax * 100.0D < this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 22 */     return Game.lang.get("Manpower") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 27 */     return "" + CFG.getPrecision2(this.value, 100) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 32 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower / (Game.getCiv(Game.player.iCivID)).fManpowerMax * 100.0D, 10) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 37 */     return Game_Calendar.IMG_MANPOWER;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivManpower_PercOfMax_Below.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */