/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivInflationBelow
/*    */   extends EventTrigger_Value {
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_CivInflationBelow(float value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     return (Game.getCiv(iCivID).getInflation() > this.value / 100.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 22 */     return Game.lang.get("Inflation") + " > ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 27 */     return "" + CFG.getPrecision2(this.value, 100) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 32 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getInflation() * 100.0F, 100) + "%]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 37 */     return Images.inflation;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivInflationBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */