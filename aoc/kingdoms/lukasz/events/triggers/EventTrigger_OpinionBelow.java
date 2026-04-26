/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_OpinionBelow
/*    */   extends EventTrigger_Value {
/*    */   public String civA;
/*    */   public String civB;
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_OpinionBelow(String civA, String civB, float value) {
/* 14 */     this.civA = civA;
/* 15 */     this.civB = civB;
/* 16 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 21 */     int idA = Game.getCivID(this.civA);
/* 22 */     int idB = Game.getCivID(this.civB);
/*    */     
/* 24 */     if (idA > 0 && idB > 0) {
/* 25 */       return ((Game.getCiv(idA)).diplomacy.getRelation(idB) < this.value);
/*    */     }
/*    */     
/* 28 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 33 */     return Game.lang.get("Opinion") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 38 */     return Game.lang.getCiv(this.civA) + " - " + Game.lang.getCiv(this.civB) + " < " + this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 43 */     int idA = Game.getCivID(this.civA);
/* 44 */     int idB = Game.getCivID(this.civB);
/*    */     
/* 46 */     if (idA > 0 && idB > 0) {
/* 47 */       return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((Game.getCiv(idA)).diplomacy.getRelation(idB), 1) + "]";
/*    */     }
/*    */     
/* 50 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 55 */     return Images.relations;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_OpinionBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */