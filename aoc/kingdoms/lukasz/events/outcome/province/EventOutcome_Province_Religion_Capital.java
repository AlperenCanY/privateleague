/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_Religion_Capital
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_Province_Religion_Capital(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 19 */       Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).setReligion(this.value);
/* 20 */       Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).updateAfterReligionConversion();
/* 21 */     } catch (Exception ex) {
/* 22 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 28 */     return Game.lang.get("Religion") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/*    */     try {
/* 34 */       return (Game.religionManager.getReligion(this.value)).Name;
/* 35 */     } catch (Exception ex) {
/* 36 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 39 */       return "";
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 45 */       return Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName();
/* 46 */     } catch (Exception ex) {
/* 47 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 50 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 55 */     return Images.religion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Religion_Capital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */