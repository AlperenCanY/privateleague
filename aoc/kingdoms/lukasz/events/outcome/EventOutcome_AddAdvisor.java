/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationAdvisorsPool;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_AddAdvisor
/*    */   extends EventOutcome {
/*    */   public int advisorTypeID;
/*    */   
/*    */   public EventOutcome_AddAdvisor(int advisorTypeID) {
/* 14 */     this.advisorTypeID = advisorTypeID;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       switch (this.advisorTypeID) {
/*    */         case 0:
/* 22 */           if ((Game.getCiv(iCivID)).advisorAdministration.sName != null) {
/* 23 */             AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorAdministration, iCivID, -1);
/*    */           }
/* 25 */           (Game.getCiv(iCivID)).advisorAdministration = CivilizationAdvisorsPool.generateAdvisor_Random(iCivID, this.advisorTypeID);
/* 26 */           AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorAdministration, iCivID, 1);
/*    */           return;
/*    */         case 1:
/* 29 */           if ((Game.getCiv(iCivID)).advisorEconomy.sName != null) {
/* 30 */             AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorEconomy, iCivID, -1);
/*    */           }
/* 32 */           (Game.getCiv(iCivID)).advisorEconomy = CivilizationAdvisorsPool.generateAdvisor_Random(iCivID, this.advisorTypeID);
/* 33 */           AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorEconomy, iCivID, 1);
/*    */           return;
/*    */         case 2:
/* 36 */           if ((Game.getCiv(iCivID)).advisorTechnology.sName != null) {
/* 37 */             AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorTechnology, iCivID, -1);
/*    */           }
/* 39 */           (Game.getCiv(iCivID)).advisorTechnology = CivilizationAdvisorsPool.generateAdvisor_Random(iCivID, this.advisorTypeID);
/* 40 */           AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorTechnology, iCivID, 1);
/*    */           return;
/*    */       } 
/* 43 */       if ((Game.getCiv(iCivID)).advisorMilitary.sName != null) {
/* 44 */         AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorMilitary, iCivID, -1);
/*    */       }
/* 46 */       (Game.getCiv(iCivID)).advisorMilitary = CivilizationAdvisorsPool.generateAdvisor_Random(iCivID, this.advisorTypeID);
/* 47 */       AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorMilitary, iCivID, 1);
/*    */ 
/*    */     
/*    */     }
/* 51 */     catch (Exception ex) {
/* 52 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 58 */     return Game.lang.get("HireAdvisor") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 63 */     return "" + AdvisorManager.getAdvisorGroupName(this.advisorTypeID);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 68 */     return Images.council;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AddAdvisor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */