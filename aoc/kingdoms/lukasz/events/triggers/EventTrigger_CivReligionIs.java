/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivReligionIs
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivReligionIs(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     return (Game.getCiv(iCivID).getReligionID() == this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 22 */     return Game.lang.get("Religion") + " == ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 27 */     return "" + (Game.religionManager.getReligion(this.value)).Name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 32 */     return " [" + Game.lang.get("Currently") + ": " + (Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).Name + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 37 */     return Images.religion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivReligionIs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */