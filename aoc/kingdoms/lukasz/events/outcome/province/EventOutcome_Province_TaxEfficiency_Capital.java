/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_TaxEfficiency_Capital
/*    */   extends EventOutcome {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_TaxEfficiency_Capital(float value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 19 */       Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).setTaxEfficiency(Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getTaxEfficiency() + this.value);
/*    */       
/* 21 */       Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).updateProvinceIncome();
/* 22 */       Game.getCiv(iCivID).updateTotalIncomePerMonth();
/* 23 */     } catch (Exception ex) {
/* 24 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 30 */     return Game.lang.get("TaxEfficiency") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 35 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 41 */       return Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName();
/* 42 */     } catch (Exception ex) {
/* 43 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 46 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 51 */     return Images.tax;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_TaxEfficiency_Capital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */