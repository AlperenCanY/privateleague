/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ 
/*    */ public class AI_VassalLiberty
/*    */ {
/*    */   public static final void update() {
/*    */     try {
/* 13 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_VASSAL_PROCLAIM_INDEPENDENCE;
/*    */       
/* 15 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_VASSAL_PROCLAIM_INDEPENDENCE) {
/* 16 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && Game.getCiv(i).getPuppetOfCivID() != i && !M_Players.isPlayer(i)) {
/* 17 */           update(i);
/*    */         }
/*    */       } 
/* 20 */     } catch (Exception ex) {
/* 21 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static final void update(int civID) {
/* 26 */     if (Game.getCiv(Game.getCiv(civID).getPuppetOfCivID()).getNumOfProvinces() <= 0) {
/* 27 */       Game.getCiv(civID).setPuppetOfCivID(civID);
/*    */       
/*    */       return;
/*    */     } 
/* 31 */     if ((Game.getCiv(Game.getCiv(civID).getPuppetOfCivID())).diplomacy.getVassal_LibertyDesire(civID) > GameValues.vassal.DECLARE_INDEPENDENCE_MIN_LIBERTY_DESIRE) {
/*    */       
/* 33 */       if (M_Players.isPlayer(Game.getCiv(civID).getPuppetOfCivID()) && Game.difficultyID <= GameValues.difficulty.NORMAL_ID) {
/* 34 */         (Game.getCiv(Game.getCiv(civID).getPuppetOfCivID())).diplomacy.setLibertyDesire_Change(civID, -10000.0F);
/*    */         
/*    */         return;
/*    */       } 
/* 38 */       if ((Game.getCiv(civID)).aiCivDiplomacy.addPrepareForWar(Game.getCiv(civID).getPuppetOfCivID())) {
/* 39 */         Game.gameThread.addAI_SimpleTask(new Game.SimpleTask("update_ReorganizeArmiesAtPeace" + civID, civID)
/*    */             {
/*    */               public void update() {
/* 42 */                 Game.aiManager.update_ReorganizeArmiesAtPeace(this.id);
/*    */               }
/*    */             });
/*    */       }
/* 46 */       Game.getCiv(civID).updateMilitaryLevel(Math.max(GameValues.war.AI_AT_WAR_MIN_MILITARY_LEVEL, Game.getCiv(civID).getMilitaryLevel()));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Diplomacy\AI_VassalLiberty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */