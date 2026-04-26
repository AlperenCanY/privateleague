/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AI_DisbandArmies
/*     */ {
/*     */   public static void updateDisbandArmies() {
/*  20 */     int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_DISBAND_ARMIES;
/*     */     
/*  22 */     for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_DISBAND_ARMIES) {
/*  23 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*     */         try {
/*  25 */           updateDisbandArmies(i);
/*  26 */         } catch (Exception ex) {
/*  27 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateDisbandArmies(int civID) {
/*  34 */     Civilization civ = Game.getCiv(civID);
/*     */     
/*  36 */     if (!civ.diplomacy.isAtWar() && civ.aiCivDiplomacy.w.isEmpty()) {
/*  37 */       if (civ.fTotalIncomePerMonth * Game.aiValuesArmies.MILITARY_SPENDINGS_PERC_OF_MAX_INCOME_DISBAND < civ.fArmyMaintenance) {
/*     */ 
/*     */         
/*  40 */         float maintenanceCostToDisband = civ.fArmyMaintenance - civ.fTotalIncomePerMonth * Game.aiValuesArmies.MILITARY_SPENDINGS_PERC_OF_MAX_INCOME_DISBAND;
/*     */ 
/*     */         
/*  43 */         civ.aiCivCreateNewArmy.cNA.clear();
/*     */ 
/*     */         
/*     */         try {
/*  47 */           civ.cancelRecruitArmy_All();
/*  48 */         } catch (Exception ex) {
/*  49 */           CFG.exceptionStack(ex);
/*     */         } 
/*  51 */         for (int i = civ.iArmyPositionSize - 1; i >= 0; i--) {
/*  52 */           ArmyDivision armyDivision = Game.getProvince(civ.getArmyPosition(i)).getArmy(civ.getArmyPositionKey(i));
/*     */           
/*  54 */           if (armyDivision != null) {
/*  55 */             List<ArmyRegiment> possibleToDisband = new ArrayList<>();
/*  56 */             possibleToDisband.addAll(armyDivision.lArmyRegiment);
/*     */             
/*  58 */             List<ArmyRegiment> toDisband = new ArrayList<>();
/*     */             
/*  60 */             while (!possibleToDisband.isEmpty()) {
/*  61 */               int disbandID = Game.oR.nextInt(possibleToDisband.size());
/*     */               
/*  63 */               toDisband.add(possibleToDisband.get(disbandID));
/*  64 */               maintenanceCostToDisband -= ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)possibleToDisband.get(disbandID)).uID)).get(((ArmyRegiment)possibleToDisband.get(disbandID)).aID)).MaintenanceCost;
/*     */               
/*  66 */               possibleToDisband.remove(disbandID);
/*     */               
/*  68 */               if (maintenanceCostToDisband < 0.0F) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */             
/*  73 */             Game.getProvince(civ.getArmyPosition(i)).disbandRegiment(armyDivision.key, toDisband);
/*  74 */             possibleToDisband.clear();
/*     */             
/*  76 */             if (maintenanceCostToDisband < 0.0F) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*  84 */       if (civ.getBalance() < Game.aiValuesArmies.DISBAND_ARMIES_IF_BALANCE_BELOW) {
/*     */ 
/*     */         
/*  87 */         float balance = Game.aiValuesArmies.DISBAND_ARMIES_IF_BALANCE_BELOW;
/*     */         
/*  89 */         if (civ.getMilitaryLevel() != 1) {
/*  90 */           civ.updateMilitaryLevel(1);
/*     */         }
/*     */         
/*  93 */         if (civ.getBalance() >= balance) {
/*     */           return;
/*     */         }
/*     */ 
/*     */         
/*  98 */         civ.aiCivCreateNewArmy.cNA.clear();
/*     */ 
/*     */         
/*     */         try {
/* 102 */           civ.cancelRecruitArmy_All();
/* 103 */         } catch (Exception ex) {
/* 104 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 109 */         float currentBalance = civ.getBalance();
/*     */         
/* 111 */         for (int i = civ.iArmyPositionSize - 1; i >= 0; i--) {
/* 112 */           ArmyDivision armyDivision = Game.getProvince(civ.getArmyPosition(i)).getArmy(civ.getArmyPositionKey(i));
/*     */           
/* 114 */           if (armyDivision != null) {
/* 115 */             List<ArmyRegiment> possibleToDisband = new ArrayList<>();
/* 116 */             possibleToDisband.addAll(armyDivision.lArmyRegiment);
/*     */             
/* 118 */             List<ArmyRegiment> toDisband = new ArrayList<>();
/*     */             
/* 120 */             while (!possibleToDisband.isEmpty()) {
/* 121 */               int disbandID = Game.oR.nextInt(possibleToDisband.size());
/*     */               
/* 123 */               toDisband.add(possibleToDisband.get(disbandID));
/* 124 */               currentBalance += ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)possibleToDisband.get(disbandID)).uID)).get(((ArmyRegiment)possibleToDisband.get(disbandID)).aID)).MaintenanceCost;
/*     */               
/* 126 */               possibleToDisband.remove(disbandID);
/*     */               
/* 128 */               if (currentBalance > balance) {
/*     */ 
/*     */                 
/* 131 */                 Game.getProvince(civ.getArmyPosition(i)).disbandRegiment(armyDivision.key, toDisband);
/* 132 */                 possibleToDisband.clear();
/*     */ 
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */             
/* 139 */             Game.getProvince(civ.getArmyPosition(i)).disbandRegiment(armyDivision.key, toDisband);
/* 140 */             possibleToDisband.clear();
/*     */             
/* 142 */             if (currentBalance > balance)
/*     */               return; 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_DisbandArmies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */