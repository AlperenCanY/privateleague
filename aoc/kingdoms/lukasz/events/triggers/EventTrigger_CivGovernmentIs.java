/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivGovernmentIs
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivGovernmentIs(int value) {
/* 11 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 16 */     return (Game.getCiv(iCivID).getIdeologyID() == this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 21 */     return Game.lang.get("Government") + " == ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 26 */     return "" + (Game.ideologiesManager.getIdeology(this.value)).Name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 31 */     return " [" + Game.lang.get("Currently") + ": " + (Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).Name + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 36 */     return Images.government;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivGovernmentIs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */