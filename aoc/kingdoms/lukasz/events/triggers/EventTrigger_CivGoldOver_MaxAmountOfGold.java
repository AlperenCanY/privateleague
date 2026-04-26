/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivGoldOver_MaxAmountOfGold
/*    */   extends EventTrigger_Value {
/*    */   public boolean value;
/*    */   
/*    */   public EventTrigger_CivGoldOver_MaxAmountOfGold(boolean value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     if (this.value) {
/* 18 */       return ((Game.getCiv(iCivID)).fGold >= Game.getMaxAmountOfGold(iCivID));
/*    */     }
/*    */     
/* 21 */     return ((Game.getCiv(iCivID)).fGold < Game.getMaxAmountOfGold(iCivID));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 26 */     return Game.lang.get("Gold") + (this.value ? " >= " : " < ");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 31 */     return "" + Game.lang.get("MaximumAmountOfGold");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 36 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fGold, 1) + " | " + Game.getMaxAmountOfGold(Game.player.iCivID) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 41 */     return Images.gold;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivGoldOver_MaxAmountOfGold.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */