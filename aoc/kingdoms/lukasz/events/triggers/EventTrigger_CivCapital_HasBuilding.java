/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivCapital_HasBuilding
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int building;
/*    */   public int buildingID;
/*    */   
/*    */   public EventTrigger_CivCapital_HasBuilding(int building, int buildingID) {
/* 15 */     this.building = building;
/* 16 */     this.buildingID = buildingID;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 22 */       if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getCivID() == iCivID) {
/* 23 */         return Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).buildingBuilt(this.building, this.buildingID);
/*    */       }
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 29 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 34 */     return Game.lang.get("Capital") + ", " + Game.lang.get("BuildingConstructed") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 39 */     return "" + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).Name[this.buildingID];
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 44 */     return " [" + Game.lang.get("Currently") + ": " + Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).buildingBuilt(this.building, this.buildingID) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 49 */     return Images.buildings;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivCapital_HasBuilding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */