/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivAdvisor_ConstructionCostOver extends EventTrigger_Value {
/*    */   public float value;
/*    */   public int advisorType;
/*    */   
/*    */   public EventTrigger_CivAdvisor_ConstructionCostOver(int advisorType, float value) {
/* 13 */     this.advisorType = advisorType;
/* 14 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 19 */     if ((AdvisorManager.getAdvisor(iCivID, this.advisorType)).sName == null) {
/* 20 */       return false;
/*    */     }
/*    */     
/* 23 */     return ((AdvisorManager.getAdvisor(iCivID, this.advisorType)).ConstructionCost * 100.0F < this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 28 */     return AdvisorManager.getAdvisorGroupName(this.advisorType) + ", " + Game.lang.get("ConstructionCost") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 33 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 38 */     if ((AdvisorManager.getAdvisor(Game.player.iCivID, this.advisorType)).sName == null) {
/* 39 */       return " [" + Game.lang.get("Currently") + ": " + Game.lang.get("NoAdvisor") + "]";
/*    */     }
/*    */     
/* 42 */     return " [" + Game.lang.get("Currently") + ": " + 
/* 43 */       CFG.getPrecision2((AdvisorManager.getAdvisor(Game.player.iCivID, this.advisorType)).ConstructionCost * 100.0F, 100) + "%]";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 49 */     return Images.construction;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivAdvisor_ConstructionCostOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */