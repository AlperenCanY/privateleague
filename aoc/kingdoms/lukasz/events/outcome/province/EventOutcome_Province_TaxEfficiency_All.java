/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_TaxEfficiency_All
/*    */   extends EventOutcome {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_TaxEfficiency_All(float value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 19 */       for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 20 */         Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).setTaxEfficiency(Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getTaxEfficiency() + this.value);
/*    */         
/* 22 */         Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).updateProvinceIncome();
/*    */       } 
/*    */       
/* 25 */       Game.getCiv(iCivID).updateTotalIncomePerMonth();
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 33 */     return Game.lang.get("TaxEfficiency") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 38 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/* 43 */     return Game.lang.get("AllProvinces");
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 48 */     return Images.tax;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_TaxEfficiency_All.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */