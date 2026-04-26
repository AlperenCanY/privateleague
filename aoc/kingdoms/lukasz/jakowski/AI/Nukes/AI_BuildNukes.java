/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Nukes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ 
/*    */ public class AI_BuildNukes
/*    */ {
/*    */   public static void updateBuildNukes() {
/*    */     try {
/* 13 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_BUILD_NUKES;
/*    */       
/* 15 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_BUILD_NUKES) {
/* 16 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/* 17 */           buildNukes(i);
/*    */         }
/*    */       } 
/* 20 */     } catch (Exception ex) {
/* 21 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void buildNukes(int civID) {
/* 26 */     if ((Game.getCiv(civID)).canBuildNuke && Game.getCiv(civID).getNukes() + (Game.getCiv(civID)).iNukesSize < GameValues.atomic.AI_NUKES_LIMIT)
/*    */       try {
/* 28 */         if ((Game.getCiv(civID)).fGold > GameValues.atomic.ATOMIC_BOMB_COST) {
/* 29 */           if (Game.getCiv(civID).getNuclearReactorLevel() < GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE) {
/* 30 */             while (Game.getCiv(civID).getNuclearReactorLevel() < GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE) {
/* 31 */               if (!Game.getCiv(civID).upgradeNuclearReactor()) {
/*    */                 return;
/*    */               }
/*    */             } 
/*    */           }
/*    */           
/* 37 */           if (Game.getCiv(civID).getNuclearReactorLevel() >= GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE) {
/* 38 */             for (int a = 0; a < GameValues.atomic.AI_NUKE_PRODUCTION_LIMIT_PER_ACTION; a++) {
/* 39 */               if (!Game.getCiv(civID).addNukeProduction()) {
/*    */                 return;
/*    */               }
/*    */             } 
/*    */           }
/*    */           
/* 45 */           if (Game.getCiv(civID).getNuclearReactorLevel() < Game.getNuclearReactor_MaxLvl(civID)) {
/* 46 */             Game.getCiv(civID).upgradeNuclearReactor();
/*    */           }
/*    */         } 
/* 49 */       } catch (Exception ex) {
/* 50 */         CFG.exceptionStack(ex);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Nukes\AI_BuildNukes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */