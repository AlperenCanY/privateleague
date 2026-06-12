/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.CharactersManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_AddAdvisor_Character
/*    */   extends EventOutcome {
/*    */   public String sName;
/*    */   public int advisorTypeID;
/*    */   
/*    */   public EventOutcome_AddAdvisor_Character(String sName, int advisorTypeID) {
/* 15 */     this.sName = sName;
/* 16 */     this.advisorTypeID = advisorTypeID;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 22 */       CharactersManager.loadAdvisor(iCivID, this.sName, this.advisorTypeID);
/* 23 */     } catch (Exception ex) {
/* 24 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 30 */     return Game.lang.get("HireAdvisor") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 35 */     return "" + this.sName + " - " + AdvisorManager.getAdvisorGroupName(this.advisorTypeID);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 40 */     return Images.council;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AddAdvisor_Character.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */