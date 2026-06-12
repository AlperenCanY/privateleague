/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_RandomChance
/*    */   extends EventTrigger_Value {
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_RandomChance(float value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     return (Game.oR.nextInt(1000000) < this.value * 10000.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 22 */     return Game.lang.get("Random") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 27 */     return "" + CFG.getPrecision2(this.value, 10) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 32 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 37 */     return Images.dice;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_RandomChance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */