/*    */ package aoc.kingdoms.lukasz.map.province;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProvinceConstructionBuilding
/*    */ {
/*    */   private int building;
/*    */   private int buildingID;
/*    */   private int iConstructionTime;
/*    */   public int iConstructionTimeLeft;
/*    */   
/*    */   public ProvinceConstructionBuilding() {}
/*    */   
/*    */   public ProvinceConstructionBuilding(int building, int buildingID, int iConstructionTime, int iConstructionTimeLeft) {
/* 18 */     this.building = building;
/* 19 */     this.buildingID = buildingID;
/* 20 */     this.iConstructionTime = iConstructionTime;
/* 21 */     this.iConstructionTimeLeft = iConstructionTimeLeft;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getBuilding() {
/* 27 */     return this.building;
/*    */   }
/*    */   
/*    */   public void setBuilding(int building) {
/* 31 */     this.building = building;
/*    */   }
/*    */   
/*    */   public int getBuildingID() {
/* 35 */     return this.buildingID;
/*    */   }
/*    */   
/*    */   public void setBuildingID(int buildingID) {
/* 39 */     this.buildingID = buildingID;
/*    */   }
/*    */   
/*    */   public int getConstructionTime() {
/* 43 */     return this.iConstructionTime;
/*    */   }
/*    */   
/*    */   public void setConstructionTime(int iConstructionTime) {
/* 47 */     this.iConstructionTime = iConstructionTime;
/*    */   }
/*    */   
/*    */   public int getConstructionTimeLeft() {
/* 51 */     return this.iConstructionTimeLeft;
/*    */   }
/*    */   
/*    */   public void setConstructionTimeLeft(int iConstructionTimeLeft) {
/* 55 */     this.iConstructionTimeLeft = iConstructionTimeLeft;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceConstructionBuilding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */