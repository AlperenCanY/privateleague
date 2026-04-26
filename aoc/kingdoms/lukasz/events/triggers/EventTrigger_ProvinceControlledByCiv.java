/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ public class EventTrigger_ProvinceControlledByCiv
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int provID;
/*    */   public String civA;
/*    */   
/*    */   public EventTrigger_ProvinceControlledByCiv(int provID, String civA) {
/* 14 */     this.provID = provID;
/* 15 */     this.civA = civA;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 20 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 22 */     if (idA > 0) {
/* 23 */       return (Game.getProvince(this.provID).getCivID() == idA);
/*    */     }
/*    */     
/* 26 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 31 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("ControlledBy") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 36 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 38 */     if (idA > 0) {
/* 39 */       return Game.getCiv(idA).getCivName();
/*    */     }
/*    */     
/* 42 */     return " -- ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 47 */     return " [" + Game.lang.get("Currently") + ": " + Game.getCiv(Game.getProvince(this.provID).getCivID()).getCivName() + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 52 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceControlledByCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */