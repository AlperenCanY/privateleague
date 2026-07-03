/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_Population
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_Province_Population(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateProvince(int iProvinceID) {
/*    */     try {
/* 19 */       Game.getProvince(iProvinceID).setPopulationOfCivID(Game.getProvince(iProvinceID).getCivID(), Game.getProvince(iProvinceID).getPopulationOfCivID(Game.getProvince(iProvinceID).getCivID()) + this.value);
/* 20 */     } catch (Exception ex) {
/* 21 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 27 */     return Game.lang.get("Population") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 32 */     return ((this.value > 0) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 38 */       return Game.getProvince((Game.getCiv(Game.player.iCivID)).eventProvinceID).getProvinceName();
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 43 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 48 */     return Images.population;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Population.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */