/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyPosition;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_MoveAtPeace
/*     */ {
/*     */   public static class ArmyDivision_TempData
/*     */   {
/*     */     public ArmyPosition armyPosition;
/*     */     public int iRegiments;
/*     */     public float distance;
/*     */     
/*     */     public ArmyDivision_TempData(ArmyPosition armyPosition, int iRegiments) {
/*  22 */       this.armyPosition = armyPosition;
/*  23 */       this.iRegiments = iRegiments;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void moveAtPeace(int civID) {
/*     */     try {
/*  29 */       if ((Game.getCiv(civID)).underSiegeSize > 0 || (Game.getCiv(civID)).occupiedProvincesSize > 0) {
/*  30 */         List<ArmyDivision_TempData> possibleToMove = new ArrayList<>();
/*     */         
/*  32 */         for (int j = 0; j < (Game.getCiv(civID)).iArmyPositionSize; j++) {
/*  33 */           if (Game.getProvince(Game.getCiv(civID).getArmyPosition(j)).isOccupied() && !Game.getProvinceData4(Game.getCiv(civID).getArmyPosition(j)).isUnderSiege()) {
/*  34 */             SiegeManager.checkForSiege(Game.getCiv(civID).getArmyPosition(j));
/*     */           }
/*     */           
/*  37 */           if (!Game.getProvinceData4(Game.getCiv(civID).getArmyPosition(j)).isUnderSiege()) {
/*  38 */             ArmyDivision armyDivision = Game.getProvince(Game.getCiv(civID).getArmyPosition(j)).getArmy(Game.getCiv(civID).getArmyPositionKey(j));
/*     */             
/*  40 */             if (armyDivision != null) {
/*  41 */               if (armyDivision.inMovement) {
/*  42 */                 if (!Game.getCiv(civID).isInMoveUnits_ArmyKey(armyDivision.key)) {
/*  43 */                   armyDivision.inMovement = false;
/*  44 */                   armyDivision.inRetreat = false;
/*     */                 }
/*     */               
/*  47 */               } else if (!armyDivision.inBattle) {
/*  48 */                 possibleToMove.add(new ArmyDivision_TempData((Game.getCiv(civID)).armyPosition.get(j), armyDivision.iArmyRegimentSize));
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/*  56 */         if (possibleToMove.isEmpty()) {
/*  57 */           if (Game.getCiv(civID).getArmyRegimentSize() < 6) {
/*  58 */             AI_RecruitMercenaries.recruitMercenaries(civID);
/*     */           }
/*     */           
/*     */           return;
/*     */         } 
/*  63 */         List<Integer> provinces = new ArrayList<>();
/*     */         int i;
/*  65 */         for (i = (Game.getCiv(civID)).underSiegeSize - 1; i >= 0; i--) {
/*  66 */           if (Game.getProvinceData4(((Integer)(Game.getCiv(civID)).underSiege.get(i)).intValue()).isUnderSiege()) {
/*  67 */             provinces.add((Game.getCiv(civID)).underSiege.get(i));
/*     */           } else {
/*     */             
/*  70 */             (Game.getCiv(civID)).underSiege.remove(i);
/*  71 */             (Game.getCiv(civID)).underSiegeSize = (Game.getCiv(civID)).underSiege.size();
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/*  76 */         while (provinces.size() > 0) {
/*  77 */           int id = Game.oR.nextInt(provinces.size());
/*     */           
/*  79 */           int enemyArmy = 0;
/*     */           
/*  81 */           for (int k = 0; k < Game.getProvince(((Integer)provinces.get(id)).intValue()).getArmySize(); k++) {
/*  82 */             if (DiplomacyManager.isAtWar(civID, (Game.getProvince(((Integer)provinces.get(id)).intValue()).getArmy(k)).civID)) {
/*  83 */               enemyArmy += (Game.getProvince(((Integer)provinces.get(id)).intValue()).getArmy(k)).iArmyRegimentSize;
/*     */             }
/*     */           } 
/*     */           
/*  87 */           enemyArmy -= Game.getCiv(civID).armyMovingToProvince_MoveUnits(((Integer)provinces.get(id)).intValue());
/*     */           
/*  89 */           if (enemyArmy > 0 && Game.getCiv(civID).getArmyRegimentSize() >= enemyArmy) {
/*  90 */             for (int a = possibleToMove.size() - 1; a >= 0; a--) {
/*  91 */               ((ArmyDivision_TempData)possibleToMove.get(a)).distance = Game.getDistanceFromProvinceToProvince(((Integer)provinces.get(id)).intValue(), ((ArmyDivision_TempData)possibleToMove.get(a)).armyPosition.provinceID);
/*     */             }
/*     */             
/*  94 */             while (enemyArmy > 0 && possibleToMove.size() > 0) {
/*  95 */               int bestID = 0;
/*     */               
/*  97 */               for (int m = possibleToMove.size() - 1; m > 0; m--) {
/*  98 */                 if (((ArmyDivision_TempData)possibleToMove.get(bestID)).distance > ((ArmyDivision_TempData)possibleToMove.get(m)).distance) {
/*  99 */                   bestID = m;
/*     */                 }
/*     */               } 
/*     */               
/* 103 */               if (((ArmyDivision_TempData)possibleToMove.get(bestID)).distance == 100000.0F) {
/*     */                 break;
/*     */               }
/*     */               
/* 107 */               if (Game.getCiv(civID).newMove(((ArmyDivision_TempData)possibleToMove.get(bestID)).armyPosition.provinceID, ((Integer)provinces.get(id)).intValue(), ((ArmyDivision_TempData)possibleToMove.get(bestID)).armyPosition.key, 0, false)) {
/* 108 */                 enemyArmy -= ((ArmyDivision_TempData)possibleToMove.get(bestID)).iRegiments;
/* 109 */                 possibleToMove.remove(bestID);
/*     */                 continue;
/*     */               } 
/* 112 */               ((ArmyDivision_TempData)possibleToMove.get(bestID)).distance = 100000.0F;
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 117 */           provinces.remove(id);
/*     */         } 
/*     */         
/* 120 */         provinces.clear();
/*     */         
/* 122 */         if (possibleToMove.size() == 0) {
/*     */           return;
/*     */         }
/*     */         
/* 126 */         for (i = (Game.getCiv(civID)).occupiedProvincesSize - 1; i >= 0; i--) {
/* 127 */           if (Game.getProvinceData(((Integer)(Game.getCiv(civID)).occupiedProvinces.get(i)).intValue()).getOccupiedByCivID() != 0) {
/* 128 */             provinces.add((Game.getCiv(civID)).occupiedProvinces.get(i));
/*     */           } else {
/*     */             
/* 131 */             (Game.getCiv(civID)).occupiedProvinces.remove(i);
/* 132 */             (Game.getCiv(civID)).occupiedProvincesSize = (Game.getCiv(civID)).occupiedProvinces.size();
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 137 */         while (!provinces.isEmpty()) {
/* 138 */           int id = Game.oR.nextInt(provinces.size());
/*     */           
/* 140 */           if (Game.getProvince(((Integer)provinces.get(id)).intValue()).getFortLevel() <= 0) {
/* 141 */             int iNeigh = 0;
/*     */             int m;
/* 143 */             for (m = 0; m < Game.getProvince(((Integer)provinces.get(id)).intValue()).getNeighboringProvincesSize(); m++) {
/* 144 */               if (Game.getProvince(Game.getProvince(((Integer)provinces.get(id)).intValue()).getNeighboringProvinces(m)).getCivID() == civID && Game.getProvinceData(Game.getProvince(((Integer)provinces.get(id)).intValue()).getNeighboringProvinces(m)).getOccupiedByCivID() != 0) {
/* 145 */                 iNeigh++;
/*     */               }
/*     */             } 
/*     */             
/* 149 */             for (m = 0; m < Game.getProvince(((Integer)provinces.get(id)).intValue()).getNeighboringProvincesSize(); m++) {
/* 150 */               int pNeigh = 0;
/*     */               
/* 152 */               for (int n = 0; n < Game.getProvince(Game.getProvince(((Integer)provinces.get(id)).intValue()).getNeighboringProvinces(m)).getNeighboringProvincesSize(); n++) {
/* 153 */                 if (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)provinces.get(id)).intValue()).getNeighboringProvinces(m)).getNeighboringProvinces(n)).getCivID() == civID && Game.getProvinceData(Game.getProvince(Game.getProvince(((Integer)provinces.get(id)).intValue()).getNeighboringProvinces(m)).getNeighboringProvinces(n)).getOccupiedByCivID() != 0) {
/* 154 */                   pNeigh++;
/*     */                 }
/*     */               } 
/*     */               
/* 158 */               if (iNeigh < pNeigh) {
/* 159 */                 for (int i1 = provinces.size() - 1; i1 >= 0; i1--) {
/* 160 */                   if (((Integer)provinces.get(i1)).intValue() == Game.getProvince(((Integer)provinces.get(id)).intValue()).getNeighboringProvinces(m)) {
/* 161 */                     id = i1;
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           } 
/* 169 */           int enemyArmy = GameValues.siege.SIEGE_REGIMENTS_MIN + 1;
/*     */           
/* 171 */           for (int k = 0; k < Game.getProvince(((Integer)provinces.get(id)).intValue()).getArmySize(); k++) {
/* 172 */             if (DiplomacyManager.isAtWar(civID, (Game.getProvince(((Integer)provinces.get(id)).intValue()).getArmy(k)).civID)) {
/* 173 */               enemyArmy += (Game.getProvince(((Integer)provinces.get(id)).intValue()).getArmy(k)).iArmyRegimentSize;
/*     */             }
/*     */           } 
/*     */           
/* 177 */           enemyArmy -= Game.getCiv(civID).armyMovingToProvince_MoveUnits(((Integer)provinces.get(id)).intValue());
/*     */           
/* 179 */           if (enemyArmy > 0) {
/* 180 */             for (int a = possibleToMove.size() - 1; a >= 0; a--) {
/* 181 */               ((ArmyDivision_TempData)possibleToMove.get(a)).distance = Game.getDistanceFromProvinceToProvince(((Integer)provinces.get(id)).intValue(), ((ArmyDivision_TempData)possibleToMove.get(a)).armyPosition.provinceID);
/*     */             }
/*     */             
/* 184 */             while (enemyArmy > 0 && possibleToMove.size() > 0) {
/* 185 */               int bestID = 0;
/*     */               
/* 187 */               for (int m = possibleToMove.size() - 1; m > 0; m--) {
/* 188 */                 if (((ArmyDivision_TempData)possibleToMove.get(bestID)).distance > ((ArmyDivision_TempData)possibleToMove.get(m)).distance) {
/* 189 */                   bestID = m;
/*     */                 }
/*     */               } 
/*     */               
/* 193 */               if (((ArmyDivision_TempData)possibleToMove.get(bestID)).distance == 100000.0F) {
/*     */                 break;
/*     */               }
/*     */               
/* 197 */               if (Game.getCiv(civID).newMove(((ArmyDivision_TempData)possibleToMove.get(bestID)).armyPosition.provinceID, ((Integer)provinces.get(id)).intValue(), ((ArmyDivision_TempData)possibleToMove.get(bestID)).armyPosition.key, 0, false)) {
/* 198 */                 enemyArmy -= ((ArmyDivision_TempData)possibleToMove.get(bestID)).iRegiments;
/* 199 */                 possibleToMove.remove(bestID);
/*     */                 continue;
/*     */               } 
/* 202 */               ((ArmyDivision_TempData)possibleToMove.get(bestID)).distance = 100000.0F;
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 207 */           provinces.remove(id);
/*     */         } 
/*     */         
/* 210 */         possibleToMove.clear();
/* 211 */         provinces.clear();
/*     */       } 
/* 213 */     } catch (Exception ex) {
/* 214 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_MoveAtPeace.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */