/*    */ package aoc.kingdoms.lukasz.map.civilization.stats;
/*    */ 
/*    */ 
/*    */ public class CivilizationEventsData2
/*    */ {
/*  6 */   public int b = 0;
/*    */ 
/*    */   
/*  9 */   public int a = 0;
/*    */ 
/*    */   
/* 12 */   public int e = 0;
/*    */ 
/*    */   
/* 15 */   public int m = 0;
/*    */ 
/*    */   
/* 18 */   public int c = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public int getBuildingsConstructed() {
/* 23 */     return this.b;
/*    */   }
/*    */   
/*    */   public void addBuildingsConstructed(int buildings_constructed) {
/* 27 */     this.b += buildings_constructed;
/*    */   }
/*    */   
/*    */   public int getAdministrativeBuildingsConstructed() {
/* 31 */     return this.a;
/*    */   }
/*    */   
/*    */   public void addAdministrativeBuildingsConstructed(int administrative_buildings_constructed) {
/* 35 */     this.a += administrative_buildings_constructed;
/*    */   }
/*    */   
/*    */   public int getEconomyBuildingsConstructed() {
/* 39 */     return this.e;
/*    */   }
/*    */   
/*    */   public void addEconomyBuildingsConstructed(int economy_buildings_constructed) {
/* 43 */     this.e += economy_buildings_constructed;
/*    */   }
/*    */   
/*    */   public int getMilitaryBuildingsConstructed() {
/* 47 */     return this.m;
/*    */   }
/*    */   
/*    */   public void addMilitaryBuildingsConstructed(int military_buildings_constructed) {
/* 51 */     this.m += military_buildings_constructed;
/*    */   }
/*    */   
/*    */   public int getCapitalBuildingsConstructed() {
/* 55 */     return this.c;
/*    */   }
/*    */   
/*    */   public void addCapitalBuildingsConstructed(int capital_buildings_constructed) {
/* 59 */     this.c += capital_buildings_constructed;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\stats\CivilizationEventsData2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */