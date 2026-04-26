/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivAdministrativeAdvisorSkillBelow
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivAdministrativeAdvisorSkillBelow(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     if ((Game.getCiv(iCivID)).advisorAdministration.sName == null) {
/* 19 */       return false;
/*    */     }
/*    */     
/* 22 */     return ((Game.getCiv(iCivID)).advisorAdministration.iLevel < this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 27 */     return Game.lang.get(GameValues.court.ADVISOR_NAME_ADMINISTRATIVE) + ", " + Game.lang.get("AdvisorSkillLevel") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 32 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 37 */     if ((Game.getCiv(Game.player.iCivID)).advisorAdministration.sName == null) {
/* 38 */       return " [" + Game.lang.get("Currently") + ": " + Game.lang.get("NoAdvisor") + "]";
/*    */     }
/*    */     
/* 41 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).advisorAdministration.iLevel, 1) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 46 */     return Images.skill;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivAdministrativeAdvisorSkillBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */