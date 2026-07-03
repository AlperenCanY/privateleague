/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ProvinceIsOccupiedNot
/*    */   extends EventTrigger_Value {
/*    */   public int provID;
/*    */   
/*    */   public EventTrigger_ProvinceIsOccupiedNot(int provID) {
/* 11 */     this.provID = provID;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 16 */     if (this.provID >= 0) {
/* 17 */       return !Game.getProvince(this.provID).isOccupied();
/*    */     }
/*    */     
/* 20 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 25 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("Occupied") + ": " + Game.lang.get("NOT");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 30 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 35 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 40 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceIsOccupiedNot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */