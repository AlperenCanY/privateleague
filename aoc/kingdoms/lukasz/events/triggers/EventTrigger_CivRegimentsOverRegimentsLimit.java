/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivRegimentsOverRegimentsLimit
/*    */   extends EventTrigger_Value {
/*    */   public boolean value;
/*    */   
/*    */   public EventTrigger_CivRegimentsOverRegimentsLimit(boolean value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     if (this.value) {
/* 18 */       return (Game.getCiv(iCivID).getArmyRegimentSize() >= (Game.getCiv(iCivID)).iRegimentsLimit);
/*    */     }
/*    */     
/* 21 */     return (Game.getCiv(iCivID).getArmyRegimentSize() < (Game.getCiv(iCivID)).iRegimentsLimit);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 26 */     return Game.lang.get("NumberOfRegiments") + (this.value ? " >= " : " < ");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 31 */     return Game.lang.get("RegimentsLimit");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 36 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getArmyRegimentSize(), 100) + " | " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).iRegimentsLimit, 100) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 41 */     return Images.regimentsLimit;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivRegimentsOverRegimentsLimit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */