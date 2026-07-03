/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_NonAggressionPact
/*    */   extends EventOutcome
/*    */ {
/*    */   public String fromCivTAG;
/*    */   public String toCivTag;
/*    */   
/*    */   public EventOutcome_NonAggressionPact(String fromCivTAG, String toCivTag) {
/* 15 */     this.fromCivTAG = fromCivTAG;
/* 16 */     this.toCivTag = toCivTag;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 22 */       int fromCivID = Game.getCivID(this.fromCivTAG);
/* 23 */       int toCivID = Game.getCivID(this.toCivTag);
/*    */       
/* 25 */       if (fromCivID > 0 && toCivID > 0 && !DiplomacyManager.isAtWar(fromCivID, toCivID)) {
/* 26 */         DiplomacyManager.addNonAggressionPact(fromCivID, toCivID);
/*    */       }
/* 28 */     } catch (Exception ex) {
/* 29 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 35 */     return Game.lang.get("NonAggressionPact") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 40 */     return Game.lang.getCiv(this.fromCivTAG) + " - " + Game.lang.getCiv(this.toCivTag);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 45 */     return Images.nonAggression;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_NonAggressionPact.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */