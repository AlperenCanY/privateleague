/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ProvinceIsCapital
/*    */   extends EventTrigger_Value {
/*    */   public int provID;
/*    */   
/*    */   public EventTrigger_ProvinceIsCapital(int provID) {
/* 11 */     this.provID = provID;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 16 */     if (this.provID >= 0) {
/* 17 */       return (Game.getProvince(this.provID)).isCapital;
/*    */     }
/*    */     
/* 20 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 25 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("IsCapital");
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
/* 40 */     return Images.capital;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceIsCapital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */