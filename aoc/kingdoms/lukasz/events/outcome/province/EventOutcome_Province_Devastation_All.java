/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_Devastation_All
/*    */   extends EventOutcome {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_Devastation_All(float value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 19 */       for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 20 */         Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).setDevastation(Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getDevastation() + this.value / 100.0F);
/*    */       }
/* 22 */     } catch (Exception ex) {
/* 23 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 29 */     return Game.lang.get("Devastation") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 34 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/* 39 */     return Game.lang.get("AllProvinces");
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 44 */     return Images.devastation;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Devastation_All.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */