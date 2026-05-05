/*    */ package aoc.kingdoms.lukasz.map.diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Vassal
/*    */ {
/*    */   public int c;
/*    */   public int tL;
/*    */   public int mL;
/*    */   public boolean cW;
/*    */   public boolean tO;
/* 21 */   public float lD = 0.0F;
/*    */   
/*    */   public Vassal() {}
/*    */   
/*    */   public Vassal(int iCivID) {
/* 26 */     this.c = iCivID;
/* 27 */     this.tL = 1;
/* 28 */     this.mL = 1;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 33 */     this.cW = GameValues.vassal.VASSAL_CAN_DECLARE_WAR_DEFAULT;
/*    */   }
/*    */   
/*    */   public final void setTribute(int iTribute) {
/* 37 */     this.tL = Math.max(0, Math.min(GameValues.vassal.VASSAL_INCOME_TO_LORD.length - 1, iTribute));
/*    */     
/* 39 */     if (this.tL == 2) {
/* 40 */       this.mL = 0;
/*    */     }
/* 42 */     else if (this.tL == 1) {
/* 43 */       this.mL = Math.min(1, this.mL);
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void setManpower(int iManpowerLevel) {
/* 48 */     this.mL = Math.max(0, Math.min(GameValues.vassal.VASSAL_MANPOWER_TO_LORD.length - 1, iManpowerLevel));
/*    */     
/* 50 */     if (iManpowerLevel == 2) {
/* 51 */       this.tL = 0;
/*    */     }
/* 53 */     else if (iManpowerLevel == 1) {
/* 54 */       this.tL = Math.min(1, this.tL);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void setLibertyDesire_Change(float value) {
/* 59 */     this.lD = Math.min(Math.max(GameValues.vassal.LIBERTY_DESIRE_MIN, this.lD + value), GameValues.vassal.LIBERTY_DESIRE_MAX);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\diplomacy\Vassal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
