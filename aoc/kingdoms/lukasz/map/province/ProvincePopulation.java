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


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\province\ProvincePopulation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */