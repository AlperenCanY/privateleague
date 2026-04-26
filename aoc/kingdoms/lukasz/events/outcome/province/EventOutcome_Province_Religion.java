/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_Religion
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_Province_Religion(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateProvince(int iProvinceID) {
/*    */     try {
/* 19 */       Game.getProvince(iProvinceID).setReligion(this.value);
/* 20 */       Game.getProvince(iProvinceID).updateAfterReligionConversion();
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
/* 45 */       return Game.getProvince((Game.getCiv(Game.player.iCivID)).eventProvinceID).getProvinceName();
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Religion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */