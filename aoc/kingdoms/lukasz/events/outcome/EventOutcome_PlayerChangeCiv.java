/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventOutcome_PlayerChangeCiv
/*    */   extends EventOutcome
/*    */ {
/*    */   public String value;
/*    */   
/*    */   public EventOutcome_PlayerChangeCiv(String value) {
/* 16 */     this.value = value;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 26 */     return Game.lang.get("Player") + ", " + Game.lang.get("Civilization") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 31 */     int tID = Game.getCivID(this.value);
/*    */     
/* 33 */     if (tID > 0) {
/* 34 */       return Game.getCiv(tID).getCivName();
/*    */     }
/*    */     
/* 37 */     return " -- ";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 43 */     return Images.play;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_PlayerChangeCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */