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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AI_Aggression.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */