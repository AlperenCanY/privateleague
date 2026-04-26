/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ProvinceControlledByCivNot
/*    */   extends EventTrigger_Value {
/*    */   public int provID;
/*    */   public String civA;
/*    */   
/*    */   public EventTrigger_ProvinceControlledByCivNot(int provID, String civA) {
/* 12 */     this.provID = provID;
/* 13 */     this.civA = civA;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 20 */     if (idA > 0) {
/* 21 */       return (Game.getProvince(this.provID).getCivID() != idA);
/*    */     }
/*    */     
/* 24 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 29 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("ControlledBy") + ", " + Game.lang.get("NOT") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 34 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 36 */     if (idA > 0) {
/* 37 */       return Game.getCiv(idA).getCivName();
/*    */     }
/*    */     
/* 40 */     return " -- ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 45 */     return " [" + Game.lang.get("Currently") + ": " + Game.getCiv(Game.getProvince(this.provID).getCivID()).getCivName() + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 50 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceControlledByCivNot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */