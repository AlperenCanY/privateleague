/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_MilitaryAccess
/*    */   extends EventOutcome {
/*    */   public String fromCivTAG;
/*    */   public String toCivTag;
/*    */   
/*    */   public EventOutcome_MilitaryAccess(String fromCivTAG, String toCivTag) {
/* 14 */     this.fromCivTAG = fromCivTAG;
/* 15 */     this.toCivTag = toCivTag;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 21 */       int fromCivID = Game.getCivID(this.fromCivTAG);
/* 22 */       int toCivID = Game.getCivID(this.toCivTag);
/*    */       
/* 24 */       if (fromCivID > 0 && toCivID > 0 && !DiplomacyManager.isAtWar(fromCivID, toCivID)) {
/* 25 */         DiplomacyManager.addMilitaryAccess(fromCivID, toCivID);
/*    */       }
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 34 */     return Game.lang.get("MilitaryAccess") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 39 */     return Game.lang.getCiv(this.fromCivTAG) + " -> " + Game.lang.getCiv(this.toCivTag);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 44 */     return Images.militaryAccess;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_MilitaryAccess.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */