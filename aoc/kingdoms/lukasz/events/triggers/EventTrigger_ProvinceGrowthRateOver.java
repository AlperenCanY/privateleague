/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ProvinceGrowthRateOver
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int provID;
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_ProvinceGrowthRateOver(int provID, float value) {
/* 14 */     this.provID = provID;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 20 */     if (this.provID >= 0) {
/* 21 */       return (Game.getProvince(this.provID).getGrowthRateWithBonuses() > this.value);
/*    */     }
/*    */     
/* 24 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 29 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("GrowthRate") + " > ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 34 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 39 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(Game.getProvince(this.provID).getGrowthRateWithBonuses(), 100) + "%]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 44 */     return Images.populationGrowth;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceGrowthRateOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */