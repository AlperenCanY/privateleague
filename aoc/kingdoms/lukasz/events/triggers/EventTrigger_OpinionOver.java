/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_OpinionOver
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public String civA;
/*    */   public String civB;
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_OpinionOver(String civA, String civB, float value) {
/* 15 */     this.civA = civA;
/* 16 */     this.civB = civB;
/* 17 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 22 */     int idA = Game.getCivID(this.civA);
/* 23 */     int idB = Game.getCivID(this.civB);
/*    */     
/* 25 */     if (idA > 0 && idB > 0) {
/* 26 */       return ((Game.getCiv(idA)).diplomacy.getRelation(idB) > this.value);
/*    */     }
/*    */     
/* 29 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 34 */     return Game.lang.get("Opinion") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 39 */     return Game.lang.getCiv(this.civA) + " - " + Game.lang.getCiv(this.civB) + " > " + this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 44 */     int idA = Game.getCivID(this.civA);
/* 45 */     int idB = Game.getCivID(this.civB);
/*    */     
/* 47 */     if (idA > 0 && idB > 0) {
/* 48 */       return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((Game.getCiv(idA)).diplomacy.getRelation(idB), 1) + "]";
/*    */     }
/*    */     
/* 51 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 56 */     return Images.relations;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_OpinionOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */