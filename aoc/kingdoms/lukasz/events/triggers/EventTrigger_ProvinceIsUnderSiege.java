/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventTrigger_ProvinceIsUnderSiege
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int provID;
/*    */   
/*    */   public EventTrigger_ProvinceIsUnderSiege(int provID) {
/* 12 */     this.provID = provID;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     if (this.provID >= 0) {
/* 18 */       return Game.getProvinceData4(this.provID).isUnderSiege();
/*    */     }
/*    */     
/* 21 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 26 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("UnderSiege");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 31 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 36 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 41 */     return Game_Calendar.IMG_FORT_DEFENSE;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceIsUnderSiege.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */