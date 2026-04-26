/*    */ package aoc.kingdoms.lukasz.map.province;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProvincePopulation
/*    */ {
/*    */   private int c;
/*    */   private int n;
/*    */   
/*    */   public ProvincePopulation() {}
/*    */   
/*    */   public ProvincePopulation(int iCivID, int iPopulation) {
/* 18 */     this.c = iCivID;
/* 19 */     this.n = iPopulation;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getCivID() {
/* 25 */     return this.c;
/*    */   }
/*    */   
/*    */   public final int getPopulation() {
/* 29 */     return this.n;
/*    */   }
/*    */   
/*    */   public final void setPopulation(int iPopulation) {
/* 33 */     this.n = iPopulation;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvincePopulation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */