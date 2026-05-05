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
/* 22 */   public float lD = 0.0F;
/*    */   
/*    */   public Vassal() {}
/*    */   
/*    */   public Vassal(int paramInt) {
/* 27 */     this.c = paramInt;
/* 28 */     this.tL = 1;
/* 29 */     this.mL = 1;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 34 */     this.cW = GameValues.vassal.VASSAL_CAN_DECLARE_WAR_DEFAULT;
/*    */   }
/*    */   
/*    */   public final void setTribute(int paramInt) {
/* 38 */     this.tL = Math.max(0, Math.min(GameValues.vassal.VASSAL_INCOME_TO_LORD.length - 1, paramInt));
/*    */     
/* 40 */     if (this.tL == 2) {
/* 41 */       this.mL = 0;
/*    */     }
/* 43 */     else if (this.tL == 1) {
/* 44 */       this.mL = Math.min(1, this.mL);
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void setManpower(int paramInt) {
/* 49 */     this.mL = Math.max(0, Math.min(GameValues.vassal.VASSAL_MANPOWER_TO_LORD.length - 1, paramInt));
/*    */     
/* 51 */     if (paramInt == 2) {
/* 52 */       this.tL = 0;
/*    */     }
/* 54 */     else if (paramInt == 1) {
/* 55 */       this.tL = Math.min(1, this.tL);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void setLibertyDesire_Change(float paramFloat) {
/* 60 */     this.lD = Math.min(Math.max(GameValues.vassal.LIBERTY_DESIRE_MIN, this.lD + paramFloat), GameValues.vassal.LIBERTY_DESIRE_MAX);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\map\diplomacy\Vassal.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */