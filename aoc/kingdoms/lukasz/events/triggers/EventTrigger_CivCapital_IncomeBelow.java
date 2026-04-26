/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivCapital_IncomeBelow
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_CivCapital_IncomeBelow(float value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0) {
/* 19 */       return ((Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID())).fProvinceIncome < this.value);
/*    */     }
/*    */     
/* 22 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 27 */     return Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName() + ", " + Game.lang.get("Income") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 32 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 37 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2((Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID())).fProvinceIncome, 100) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 42 */     return Images.gold;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivCapital_IncomeBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */