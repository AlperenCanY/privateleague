/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_PlayingTimeBelow
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_PlayingTimeBelow(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     return (Game_Calendar.TURN_ID < this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 23 */     return Game.lang.get("PlayingTime") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 28 */     return "" + Game.lang.get("DaysX", this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 33 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(Game_Calendar.TURN_ID, 1) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 38 */     return Images.time;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_PlayingTimeBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */