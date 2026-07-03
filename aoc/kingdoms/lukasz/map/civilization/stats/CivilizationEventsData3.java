/*    */ package aoc.kingdoms.lukasz.map.civilization.stats;
/*    */ 
/*    */ 
/*    */ public class CivilizationEventsData3
/*    */ {
/*  6 */   public int a = 0;
/*    */ 
/*    */   
/*  9 */   public int p = 0;
/*    */ 
/*    */   
/* 12 */   public int w = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public int getRecruitedAdvisors() {
/* 17 */     return this.a;
/*    */   }
/*    */   
/*    */   public void addRecruitedAdvisors(int recruitedAdvisors) {
/* 21 */     this.a += recruitedAdvisors;
/*    */   }
/*    */   
/*    */   public int getConqueredProvinces() {
/* 25 */     return this.p;
/*    */   }
/*    */   
/*    */   public void addConqueredProvinces(int conquered_provinces) {
/* 29 */     this.p += conquered_provinces;
/*    */   }
/*    */   
/*    */   public int getNumOfWars() {
/* 33 */     return this.w;
/*    */   }
/*    */   
/*    */   public void addNumOfWars(int wars) {
/* 37 */     this.w += wars;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\civilization\stats\CivilizationEventsData3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */