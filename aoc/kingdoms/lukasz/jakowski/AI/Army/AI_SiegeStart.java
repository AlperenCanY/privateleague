/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_SiegeStart
/*     */ {
/*     */   public static void siegeStarted_Attacker(int provinceID) {
/*     */     try {
/*  17 */       if (Game.getProvince(provinceID).getFortLevel() > 0) {
/*     */         return;
/*     */       }
/*     */       
/*  21 */       if (Game.battleManager.isBattleInProvince(provinceID)) {
/*     */         return;
/*     */       }
/*     */       
/*  25 */       List<Integer> civs = new ArrayList<>();
/*  26 */       Province province = Game.getProvince(provinceID);
/*     */       
/*  28 */       for (int i = 0; i < province.getArmySize(); i++) {
/*  29 */         if ((province.getArmy(i)).civID > 0 && !M_Players.isPlayer((province.getArmy(i)).civID) && 
/*  30 */           !civs.contains(Integer.valueOf((province.getArmy(i)).civID))) {
/*  31 */           civs.add(Integer.valueOf((province.getArmy(i)).civID));
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*  36 */       if (civs.isEmpty()) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/*  41 */       List<Integer> possibleProvinces = new ArrayList<>();
/*     */       
/*  43 */       for (int j = 0; j < province.getNeighboringProvincesSize(); j++) {
/*  44 */         if (Game.getProvinceData4(province.getNeighboringProvinces(j)).isUnderSiege() && province.getCivID() == Game.getProvince(province.getNeighboringProvinces(j)).getCivID()) {
/*  45 */           boolean allyArmy = false;
/*     */           
/*  47 */           for (int m = 0; m < Game.getProvince(province.getNeighboringProvinces(j)).getArmySize(); m++) {
/*  48 */             for (int n = civs.size() - 1; n >= 0; n--) {
/*  49 */               if (DiplomacyManager.isAlly(((Integer)civs.get(n)).intValue(), (Game.getProvince(province.getNeighboringProvinces(j)).getArmy(m)).civID)) {
/*  50 */                 allyArmy = true;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*  55 */             if (allyArmy) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */           
/*  60 */           if (allyArmy) {
/*  61 */             possibleProvinces.add(Integer.valueOf(province.getNeighboringProvinces(j)));
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/*  66 */       boolean end = false;
/*  67 */       int armyY = 0;
/*     */       
/*  69 */       if (possibleProvinces.size() > 0) {
/*  70 */         for (int m = province.getArmySize() - 1; m >= 0; m--) {
/*  71 */           if (!M_Players.isPlayer((province.getArmy(m)).civID) && civs.contains(Integer.valueOf((province.getArmy(m)).civID)) && 
/*  72 */             !(province.getArmy(m)).inRetreat && !(province.getArmy(m)).inBattle) {
/*  73 */             int toProvinceID = ((Integer)possibleProvinces.get(Game.oR.nextInt(possibleProvinces.size()))).intValue();
/*     */             
/*  75 */             if (DiplomacyManager.isAtWar((province.getArmy(m)).civID, Game.getProvince(toProvinceID).getCivID())) {
/*  76 */               Game.getCiv((province.getArmy(m)).civID).newMove(provinceID, toProvinceID, (province.getArmy(m)).key, armyY++, false);
/*     */             }
/*     */             
/*  79 */             end = true;
/*     */           } 
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/*  85 */       possibleProvinces.clear();
/*  86 */       possibleProvinces = null;
/*     */       
/*  88 */       if (end) {
/*  89 */         civs.clear();
/*  90 */         civs = null;
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*  95 */       for (int k = 0; k < province.getNeighboringProvincesSize(); k++) {
/*  96 */         if (!Game.battleManager.isBattleInProvince(province.getNeighboringProvinces(k)) && !Game.getProvinceData4(province.getNeighboringProvinces(k)).isUnderSiege()) {
/*  97 */           for (int m = 0; m < Game.getProvince(province.getNeighboringProvinces(k)).getArmySize(); m++) {
/*  98 */             if ((Game.getProvince(province.getNeighboringProvinces(k)).getArmy(m)).civID > 0 && !M_Players.isPlayer((Game.getProvince(province.getNeighboringProvinces(k)).getArmy(m)).civID) && !(Game.getProvince(province.getNeighboringProvinces(k)).getArmy(m)).inRetreat) {
/*  99 */               for (int a = civs.size() - 1; a >= 0; a--) {
/* 100 */                 if (DiplomacyManager.isAlly(((Integer)civs.get(a)).intValue(), (Game.getProvince(province.getNeighboringProvinces(k)).getArmy(m)).civID)) {
/* 101 */                   if (DiplomacyManager.isAtWar(province.getCivID(), (Game.getProvince(province.getNeighboringProvinces(k)).getArmy(m)).civID)) {
/* 102 */                     Game.getCiv((Game.getProvince(province.getNeighboringProvinces(k)).getArmy(m)).civID).newMove(province.getNeighboringProvinces(k), provinceID, (Game.getProvince(province.getNeighboringProvinces(k)).getArmy(m)).key, armyY++, false);
/*     */                   }
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 113 */       civs.clear();
/* 114 */       civs = null;
/* 115 */     } catch (Exception ex) {
/* 116 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void siegeStarted_Defend(int provinceID) {
/*     */     try {
/* 122 */       Province province = Game.getProvince(provinceID);
/*     */       
/* 124 */       if (province.getCivID() > 0 && !M_Players.isPlayer(province.getCivID()) && 
/* 125 */         !province.isOccupied() && 
/* 126 */         province.isCapital && Game.getCiv(province.getCivID()).getCapitalProvinceID() == provinceID && (
/* 127 */         Game.oR.nextInt(100) < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_TO_DEFEND_CAPITAL_RANDOM || Game.getCiv(province.getCivID()).getNumOfProvinces() < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_TO_DEFEND_CAPITAL_IF_NUM_OF_PROVINCES_BELOW)) {
/* 128 */         int enemyArmies = countEnemyArmy(provinceID);
/* 129 */         int civID = province.getCivID();
/*     */         
/* 131 */         if ((Game.getCiv(civID).getArmyRegimentSize() * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) >= enemyArmies * 0.95F || Game.getCiv(province.getCivID()).getNumOfProvinces() < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_TO_DEFEND_CAPITAL_IF_NUM_OF_PROVINCES_BELOW) {
/* 132 */           List<Integer> armyPos = new ArrayList<>();
/* 133 */           List<Float> armyPosDistance = new ArrayList<>();
/*     */           
/* 135 */           for (int i = 0; i < (Game.getCiv(civID)).iArmyPositionSize; i++) {
/* 136 */             armyPos.add(Integer.valueOf(Game.getCiv(civID).getArmyPosition(i)));
/* 137 */             armyPosDistance.add(Float.valueOf(Game.getDistanceFromProvinceToProvince(provinceID, Game.getCiv(civID).getArmyPosition(i))));
/*     */           } 
/*     */           
/* 140 */           while (armyPos.size() > 0 && enemyArmies > 0) {
/* 141 */             int bestID = 0;
/*     */             
/* 143 */             for (int k = armyPosDistance.size() - 1; k > 0; k--) {
/* 144 */               if (((Float)armyPosDistance.get(k)).floatValue() < ((Float)armyPosDistance.get(bestID)).floatValue()) {
/* 145 */                 bestID = k;
/*     */               }
/*     */             } 
/*     */             
/* 149 */             for (int j = Game.getProvince(((Integer)armyPos.get(bestID)).intValue()).getArmySize() - 1; j >= 0; j--) {
/* 150 */               if ((Game.getProvince(((Integer)armyPos.get(bestID)).intValue()).getArmy(j)).civID == civID && 
/* 151 */                 Game.getCiv(civID).newMove(((Integer)armyPos.get(bestID)).intValue(), provinceID, (Game.getProvince(((Integer)armyPos.get(bestID)).intValue()).getArmy(j)).key, 0, false)) {
/* 152 */                 enemyArmies -= (Game.getProvince(((Integer)armyPos.get(bestID)).intValue()).getArmy(j)).iArmyRegimentSize;
/*     */               }
/*     */             } 
/*     */ 
/*     */             
/* 157 */             armyPos.remove(bestID);
/* 158 */             armyPosDistance.remove(bestID);
/*     */           } 
/*     */           
/* 161 */           armyPos.clear();
/* 162 */           armyPosDistance.clear();
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 176 */     catch (Exception ex) {
/* 177 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int countEnemyArmy(int provinceID) {
/* 182 */     Province province = Game.getProvince(provinceID);
/* 183 */     int enemyArmies = 0;
/*     */ 
/*     */     
/* 186 */     for (int i = 0; i < province.getArmySize(); i++) {
/* 187 */       if (DiplomacyManager.isAtWar(province.getCivID(), (province.getArmy(i)).civID)) {
/* 188 */         enemyArmies += (province.getArmy(i)).iArmy;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 193 */     for (int j = 0; j < province.getNeighboringProvincesSize(); j++) {
/* 194 */       for (int k = 0; k < Game.getProvince(province.getNeighboringProvinces(j)).getArmySize(); k++) {
/* 195 */         if (DiplomacyManager.isAtWar(province.getCivID(), (Game.getProvince(province.getNeighboringProvinces(j)).getArmy(k)).civID)) {
/* 196 */           enemyArmies += (Game.getProvince(province.getNeighboringProvinces(j)).getArmy(k)).iArmy;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 201 */     return enemyArmies;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_SiegeStart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */