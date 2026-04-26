/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ProvinceHasBuilding
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int provID;
/*    */   public int building;
/*    */   public int buildingID;
/*    */   
/*    */   public EventTrigger_ProvinceHasBuilding(int provID, int building, int buildingID) {
/* 15 */     this.provID = provID;
/* 16 */     this.building = building;
/* 17 */     this.buildingID = buildingID;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 22 */     if (this.provID >= 0) {
/* 23 */       return Game.getProvince(this.provID).buildingBuilt(this.building, this.buildingID);
/*    */     }
/*    */     
/* 26 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 31 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("BuildingConstructed") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 36 */     return "" + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).Name[this.buildingID];
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 41 */     return " [" + Game.lang.get("Currently") + ": " + Game.getProvince(this.provID).buildingBuilt(this.building, this.buildingID) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 46 */     return Images.buildings;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceHasBuilding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */