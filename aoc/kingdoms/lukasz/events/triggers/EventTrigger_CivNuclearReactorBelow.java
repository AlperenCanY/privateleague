/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivNuclearReactorBelow
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivNuclearReactorBelow(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     return (Game.getCiv(iCivID).getNuclearReactorLevel() < this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 22 */     return Game.lang.get("NuclearReactor") + ", " + Game.lang.get("Level") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 27 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 32 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getNuclearReactorLevel(), 1) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 37 */     return Images.nuke;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivNuclearReactorBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */