/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivAdvisor_AgeOver extends EventTrigger_Value {
/*    */   public int value;
/*    */   public int advisorType;
/*    */   
/*    */   public EventTrigger_CivAdvisor_AgeOver(int advisorType, int value) {
/* 14 */     this.advisorType = advisorType;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 20 */     if ((AdvisorManager.getAdvisor(iCivID, this.advisorType)).sName == null) {
/* 21 */       return false;
/*    */     }
/*    */     
/* 24 */     return (Game_Calendar.currentYear - (AdvisorManager.getAdvisor(iCivID, this.advisorType)).iYearOfBirth > this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 29 */     return AdvisorManager.getAdvisorGroupName(this.advisorType) + ", " + Game.lang.get("Age") + " > ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 34 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 39 */     if ((AdvisorManager.getAdvisor(Game.player.iCivID, this.advisorType)).sName == null) {
/* 40 */       return " [" + Game.lang.get("Currently") + ": " + Game.lang.get("NoAdvisor") + "]";
/*    */     }
/*    */     
/* 43 */     return " [" + Game.lang.get("Currently") + ": " + Game.lang
/* 44 */       .get("XYearsOld", Game_Calendar.currentYear - (AdvisorManager.getAdvisor(Game.player.iCivID, this.advisorType)).iYearOfBirth) + "]";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 50 */     return Images.council;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivAdvisor_AgeOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */