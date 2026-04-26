/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Loan;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*    */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class AI_Generals
/*    */ {
/*    */   public static void recruitGenerals(int civID) {
/*    */     try {
/* 18 */       if (!M_Players.isPlayer(civID)) {
/* 19 */         Civilization civ = Game.getCiv(civID);
/*    */ 
/*    */ 
/*    */         
/* 23 */         if (civ.armiesWithoutGenerals.keysSize > 0) {
/*    */           try {
/* 25 */             if (Game.getCiv(civID).getGeneralsNotAssignedSize() <= 0 && (Game.getCiv(civID)).diplomacy.isAtWar() && civ.fGold < GameValues.generals.RECRUIT_GENERAL_GOLD_COST && civ.fLegacy >= GameValues.generals.RECRUIT_GENERAL_LEGACY_COST) {
/* 26 */               AI_Loan.takeLoan(civID);
/*    */             }
/*    */             
/* 29 */             if (civ.fGold >= GameValues.generals.RECRUIT_GENERAL_GOLD_COST && civ.fLegacy >= GameValues.generals.RECRUIT_GENERAL_LEGACY_COST) {
/* 30 */               List<Game.ArmyPos> armyPosList = new ArrayList<>();
/*    */               
/* 32 */               for (int i = 0; i < civ.armiesWithoutGenerals.keysSize; i++) {
/* 33 */                 Game.ArmyPos armyPos = Game.findArmy_FullCheck(civID, civ.armiesWithoutGenerals.keys.get(i));
/*    */                 
/* 35 */                 if (armyPos == null) {
/* 36 */                   civ.armiesWithoutGenerals.removeArmyKey(civ.armiesWithoutGenerals.keys.get(i));
/* 37 */                   i--;
/*    */                 
/*    */                 }
/* 40 */                 else if ((Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID)).armyGeneral == null) {
/* 41 */                   armyPosList.add(armyPos);
/*    */                 } else {
/*    */                   
/* 44 */                   civ.armiesWithoutGenerals.removeArmyKey(civ.armiesWithoutGenerals.keys.get(i));
/* 45 */                   i--;
/*    */                 } 
/*    */               } 
/*    */ 
/*    */               
/* 50 */               int limit = 0;
/*    */               
/* 52 */               while (civ.fGold >= GameValues.generals.RECRUIT_GENERAL_GOLD_COST && !civ.armiesWithoutGenerals.keys.isEmpty() && civ.fLegacy >= GameValues.generals.RECRUIT_GENERAL_LEGACY_COST && armyPosList.size() > 0 && limit++ < 50) {
/* 53 */                 int bestID = 0;
/*    */                 
/* 55 */                 for (int j = 1; j < armyPosList.size(); j++) {
/* 56 */                   if ((Game.getProvince(((Game.ArmyPos)armyPosList.get(bestID)).iProvinceID).getArmy(((Game.ArmyPos)armyPosList.get(bestID)).iID)).iArmyRegimentSize < (Game.getProvince(((Game.ArmyPos)armyPosList.get(j)).iProvinceID).getArmy(((Game.ArmyPos)armyPosList.get(j)).iID)).iArmyRegimentSize) {
/* 57 */                     bestID = j;
/*    */                   }
/*    */                 } 
/*    */                 
/* 61 */                 if (Game.getCiv(civID).getGeneralsNotAssignedSize() > 0 && 
/* 62 */                   Game.getCiv(civID).assignGeneralToArmy(((Game.ArmyPos)armyPosList.get(bestID)).iProvinceID, ((Game.ArmyPos)armyPosList.get(bestID)).iID)) {
/*    */                   continue;
/*    */                 }
/*    */ 
/*    */                 
/* 67 */                 if (GeneralManager.recruitGeneral_AI(civID, ((Game.ArmyPos)armyPosList.get(bestID)).iProvinceID, ((Game.ArmyPos)armyPosList.get(bestID)).iID)) {
/* 68 */                   armyPosList.remove(bestID);
/*    */                   
/*    */                   continue;
/*    */                 } 
/*    */                 return;
/*    */               } 
/*    */             } 
/* 75 */           } catch (Exception ex) {
/* 76 */             CFG.exceptionStack(ex);
/*    */           } 
/*    */         }
/*    */       } 
/* 80 */     } catch (Exception ex) {
/* 81 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_Generals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */