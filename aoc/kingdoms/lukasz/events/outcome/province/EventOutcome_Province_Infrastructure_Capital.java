/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_Infrastructure_Capital
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_Province_Infrastructure_Capital(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 19 */       Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).setInfrastructure(Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getInfrastructure() + this.value);
/* 20 */     } catch (Exception ex) {
/* 21 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 27 */     return Game.lang.get("Infrastructure") + ": ";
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
/* 38 */       return Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName();
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 43 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 48 */     return Images.infrastructure;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Infrastructure_Capital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */