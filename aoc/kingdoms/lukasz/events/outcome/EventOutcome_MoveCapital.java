/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_MoveCapital
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_MoveCapital(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 18 */       if (this.value >= 0 && this.value < Game.getProvincesSize() && Game.getProvince(this.value).getCivID() == iCivID) {
/* 19 */         Game.getCiv(iCivID).setCapitalProvinceID(this.value);
/*    */       }
/* 21 */     } catch (Exception ex) {
/* 22 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 28 */     return Game.lang.get("MoveCapitalTo") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 33 */     return (this.value >= 0 && this.value < Game.getProvincesSize() && Game.getProvince(this.value).getCivID() == Game.player.iCivID) ? Game.getProvince(this.value).getProvinceName() : Game.lang.get("MaintainStatusQuo");
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 38 */     return Images.capital;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_MoveCapital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */