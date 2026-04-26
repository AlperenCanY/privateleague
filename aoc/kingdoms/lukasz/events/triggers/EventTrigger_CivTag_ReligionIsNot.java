/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivTag_ReligionIsNot
/*    */   extends EventTrigger_Value {
/*    */   public String civA;
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivTag_ReligionIsNot(String civA, int value) {
/* 12 */     this.civA = civA;
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 20 */     if (idA > 0) {
/* 21 */       return (Game.getCiv(idA).getReligionID() != this.value);
/*    */     }
/*    */     
/* 24 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 29 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 31 */     if (idA > 0) {
/* 32 */       return Game.getCiv(idA).getCivName() + ", " + Game.lang.get("Religion") + ", " + Game.lang.get("NOT") + ": ";
/*    */     }
/*    */     
/* 35 */     return Game.lang.get("Religion") + " != ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 40 */     return "" + (Game.religionManager.getReligion(this.value)).Name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 45 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 50 */     return Images.religion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivTag_ReligionIsNot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */