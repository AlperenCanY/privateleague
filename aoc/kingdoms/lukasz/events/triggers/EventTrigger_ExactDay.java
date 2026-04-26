/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ExactDay
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int day;
/*    */   public int month;
/*    */   public int year;
/*    */   
/*    */   public EventTrigger_ExactDay(int day, int month, int year) {
/* 15 */     this.day = day;
/* 16 */     this.month = month;
/* 17 */     this.year = year;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 22 */     return (Game_Calendar.currentYear > this.year || (Game_Calendar.currentYear >= this.year && Game_Calendar.currentMonth > this.month) || (Game_Calendar.currentYear >= this.year && Game_Calendar.currentMonth >= this.month && Game_Calendar.currentDay >= this.day));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 27 */     return Game.lang.get("Date") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 32 */     return "" + this.day + " " + Game_Calendar.getMonthName(this.month) + " " + this.year;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 37 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 42 */     return Images.time;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ExactDay.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */