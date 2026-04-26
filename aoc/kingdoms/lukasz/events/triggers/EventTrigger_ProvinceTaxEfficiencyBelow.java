/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ProvinceTaxEfficiencyBelow
/*    */   extends EventTrigger_Value {
/*    */   public int provID;
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_ProvinceTaxEfficiencyBelow(int provID, float value) {
/* 13 */     this.provID = provID;
/* 14 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 19 */     if (this.provID >= 0) {
/* 20 */       return (Game.getProvince(this.provID).getTaxEfficiencyWithBonuses() < this.value);
/*    */     }
/*    */     
/* 23 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 28 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("TaxEfficiency") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 33 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 38 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(Game.getProvince(this.provID).getTaxEfficiencyWithBonuses(), 100) + "%]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 43 */     return Images.tax;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceTaxEfficiencyBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */