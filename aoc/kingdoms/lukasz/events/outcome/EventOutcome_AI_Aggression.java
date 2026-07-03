/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_AI_Aggression
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_AI_Aggression(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 18 */       Game.getCiv(iCivID).setExtraAggressiveness(Game.getCiv(iCivID).getExtraAggressiveness() + this.value);
/* 19 */     } catch (Exception ex) {
/* 20 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 26 */     return Game.lang.get("AI");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 31 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 36 */     return Images.ai;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AI_Aggression.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */