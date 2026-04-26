/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_LeaveAllianceSpecial extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_LeaveAllianceSpecial(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 18 */       if (this.value < Game.alliancesSpecialSize) {
/* 19 */         ((Alliance)Game.alliancesSpecial.get(this.value)).removeCiv(iCivID);
/* 20 */         Game.getCiv(iCivID).removeInAllianceSpecial(this.value);
/*    */       } 
/* 22 */     } catch (Exception ex) {
/* 23 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 29 */     return Game.lang.get("LeaveAlliance") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 34 */     if (this.value < Game.alliancesSpecialSize) {
/* 35 */       return Game.lang.get(((Alliance)Game.alliancesSpecial.get(this.value)).Name_Alliance);
/*    */     }
/*    */     
/* 38 */     return "--";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 43 */     return Images.alliance;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_LeaveAllianceSpecial.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */