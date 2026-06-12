/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivPopulationBelow
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivPopulationBelow(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     return (Game.getCiv(iCivID).getPopulationTotal() < this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 22 */     return Game.lang.get("Population") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 27 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 32 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((float)Game.getCiv(Game.player.iCivID).getPopulationTotal(), 100) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 37 */     return Images.population;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivPopulationBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */