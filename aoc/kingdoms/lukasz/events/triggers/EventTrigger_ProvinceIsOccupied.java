/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ public class EventTrigger_ProvinceIsOccupied
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int provID;
/*    */   
/*    */   public EventTrigger_ProvinceIsOccupied(int provID) {
/* 13 */     this.provID = provID;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     if (this.provID >= 0) {
/* 19 */       return Game.getProvince(this.provID).isOccupied();
/*    */     }
/*    */     
/* 22 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 27 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("Occupied");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 32 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 37 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 42 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceIsOccupied.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */