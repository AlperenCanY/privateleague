/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Legacies;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class AI_Legacy
/*    */ {
/*    */   public static void updateCiv_Legacies() {
/*    */     try {
/* 17 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_UNLOCK_LEGACY;
/*    */       
/* 19 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_UNLOCK_LEGACY) {
/* 20 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/* 21 */           unlockLegacy(i);
/*    */         }
/*    */       } 
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void unlockLegacy(int civID) {
/*    */     try {
/* 31 */       if ((Game.getCiv(civID)).fLegacy > LegacyManager.minLegacyCost) {
/* 32 */         List<Integer> toUnlock = new ArrayList<>();
/* 33 */         List<Integer> toUnlockLevel = new ArrayList<>();
/*    */         
/* 35 */         int score = 0;
/*    */         
/* 37 */         for (int i = 0; i < LegacyManager.iLegaciesSize; i++) {
/* 38 */           int level = Game.getCiv(civID).getLegacyLevel(i);
/*    */           
/* 40 */           if (level < 0) {
/* 41 */             if (((LegacyManager.Legacy)LegacyManager.legacies.get(i)).CostLegacy[0] < (Game.getCiv(civID)).fLegacy) {
/* 42 */               toUnlock.add(Integer.valueOf(i));
/* 43 */               score += ((LegacyManager.Legacy)LegacyManager.legacies.get(i)).AI[0];
/* 44 */               toUnlockLevel.add(Integer.valueOf(0));
/*    */             }
/*    */           
/* 47 */           } else if (level + 1 < ((LegacyManager.Legacy)LegacyManager.legacies.get(i)).CostLegacy.length && 
/* 48 */             ((LegacyManager.Legacy)LegacyManager.legacies.get(i)).CostLegacy[level + 1] < (Game.getCiv(civID)).fLegacy) {
/* 49 */             toUnlock.add(Integer.valueOf(i));
/* 50 */             score += ((LegacyManager.Legacy)LegacyManager.legacies.get(i)).AI[level + 1];
/* 51 */             toUnlockLevel.add(Integer.valueOf(level + 1));
/*    */           } 
/*    */         } 
/*    */ 
/*    */         
/* 56 */         if (toUnlock.size() > 0) {
/* 57 */           int rand = 0;
/* 58 */           int bestID = 0;
/*    */           
/* 60 */           for (int a = 0; a < Game.aiValues.UNLOCK_LEGACIES; a++) {
/* 61 */             if (score > 0 && toUnlock.size() > 0) {
/* 62 */               rand = Game.oR.nextInt(score);
/* 63 */               bestID = 0;
/*    */               
/* 65 */               for (int j = 0, iSize = toUnlock.size(), currScore = 0; j < iSize; j++) {
/* 66 */                 currScore += ((LegacyManager.Legacy)LegacyManager.legacies.get(((Integer)toUnlock.get(j)).intValue())).AI[((Integer)toUnlockLevel.get(j)).intValue()];
/*    */                 
/* 68 */                 if (rand < currScore) {
/* 69 */                   bestID = j;
/*    */                   
/*    */                   break;
/*    */                 } 
/*    */               } 
/* 74 */               Game.getCiv(civID).unlockLegacy(((Integer)toUnlock.get(bestID)).intValue());
/*    */               
/* 76 */               score -= ((Integer)toUnlockLevel.get(bestID)).intValue();
/* 77 */               toUnlock.remove(bestID);
/* 78 */               toUnlockLevel.remove(bestID);
/*    */             } 
/*    */           } 
/*    */         } 
/*    */         
/* 83 */         toUnlock.clear();
/* 84 */         toUnlockLevel.clear();
/*    */       } 
/* 86 */     } catch (Exception ex) {
/* 87 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Legacies\AI_Legacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */