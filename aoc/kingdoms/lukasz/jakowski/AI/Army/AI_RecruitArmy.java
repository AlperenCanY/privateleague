/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy_AI;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AI_RecruitArmy
/*     */ {
/*     */   public static final void recruitArmy(int civID) {
/*     */     try {
/*  25 */       Civilization civ = Game.getCiv(civID);
/*     */       
/*  27 */       if (civ.fManpower >= ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/*  28 */         float limitOfRegiments = civ.iRegimentsLimit * civ.aiCiv.regimentsLimit_UseMax_Perc;
/*     */ 
/*     */         
/*  31 */         if ((Game.getCiv(civID)).diplomacy.isAtWar()) {
/*  32 */           limitOfRegiments *= Game.aiValuesArmies.RECRUIT_ARMY_REGIMENTS_LIMIT_AT_WAR;
/*     */         }
/*  34 */         else if (!(Game.getCiv(civID)).aiCivDiplomacy.w.isEmpty()) {
/*  35 */           limitOfRegiments *= Game.aiValuesArmies.RECRUIT_ARMY_REGIMENTS_LIMIT_PREPARING_FOR_WAR;
/*     */         } 
/*     */         
/*  38 */         if ((civ.getArmyRegimentSize() + civ.iArmyRecruitSize_Total) < limitOfRegiments) {
/*     */ 
/*     */           
/*  41 */           int numOfRegiments = (int)(limitOfRegiments - (civ.getArmyRegimentSize() + civ.iArmyRecruitSize_Total + civ.aiCivCreateNewArmy.createNewArmy_RegimentsLeft()));
/*     */           
/*  43 */           if ((Game.getCiv(civID)).iRegiments > 2 && !(Game.getCiv(civID)).diplomacy.isAtWar() && (Game.getCiv(civID)).aiCivDiplomacy.w.isEmpty()) {
/*  44 */             if (civ.getMilitaryLevel() == 0) {
/*     */               return;
/*     */             }
/*     */             
/*  48 */             if (!civ.unitsBest_FirstLine.isEmpty()) {
/*  49 */               float unitMaintenance = ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)civ.unitsBest_FirstLine.get(0)).unitID)).get(((TechnologyTree.Unit)civ.unitsBest_FirstLine.get(0)).armyID)).MaintenanceCost * Game.aiValuesArmies.RECRUIT_ARMY_UNIT_MAINTENANCE_COST_MODIFIER;
/*  50 */               float inRecruitmentMaintenance = civ.iArmyRecruitSize_Total * unitMaintenance;
/*     */               
/*  52 */               float balanceResearch = civ.getBalance() - inRecruitmentMaintenance - Game.getResearchCost(civID, Math.max(0.0F, TechnologyTree.getMaxResearch(civID) - civ.fResearchPerMonth)) * Game.aiValuesArmies.RECRUIT_ARMY_MIN_BALANCE_LEFT_RESEARCH_COST_MODIFIER;
/*     */               
/*  54 */               if (balanceResearch - numOfRegiments * unitMaintenance < Game.aiValuesArmies.RECRUIT_ARMY_MIN_BALANCE_LEFT) {
/*  55 */                 if (balanceResearch < Game.aiValuesArmies.RECRUIT_ARMY_MIN_BALANCE_LEFT) {
/*     */                   return;
/*     */                 }
/*     */                 
/*  59 */                 numOfRegiments = (int)Math.min(numOfRegiments, (balanceResearch - Game.aiValuesArmies.RECRUIT_ARMY_MIN_BALANCE_LEFT) / unitMaintenance);
/*     */               } 
/*     */               
/*  62 */               if (civ.fTotalIncomePerMonth * Game.aiValuesArmies.MILITARY_SPENDINGS_PERC_OF_MAX_INCOME < civ.fArmyMaintenance + (numOfRegiments + civ.iArmyRecruitSize_Total) * unitMaintenance) {
/*  63 */                 numOfRegiments = (int)Math.min(numOfRegiments, (civ.fTotalIncomePerMonth * Game.aiValuesArmies.MILITARY_SPENDINGS_PERC_OF_MAX_INCOME - civ.fArmyMaintenance - inRecruitmentMaintenance) / unitMaintenance);
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/*  68 */           if (numOfRegiments > 0) {
/*  69 */             recruitArmy_ExistingArmy(civID, numOfRegiments);
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/*  74 */       if (civ.diplomacy.isAtWar() && civ.fManpower < (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * Game.aiValuesArmies.RECRUIT_MERCENARIES_IF_MANPOWER_BELOW_MODIFIER)) {
/*  75 */         AI_RecruitMercenaries.recruitMercenaries(civID);
/*     */       }
/*  77 */     } catch (Exception ex) {
/*  78 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class RecruitArmy_ExistingArmy
/*     */   {
/*     */     public int provinceID;
/*     */     
/*     */     public int armyID;
/*     */     public int regimentsSize;
/*     */     
/*     */     public RecruitArmy_ExistingArmy(int provinceID, int armyID, int regimentsSize) {
/*  91 */       this.provinceID = provinceID;
/*  92 */       this.armyID = armyID;
/*  93 */       this.regimentsSize = regimentsSize;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void recruitArmy_ExistingArmy(int civID, int numOfRegiments) {
/*  98 */     if (numOfRegiments <= 0) {
/*     */       return;
/*     */     }
/*     */     
/* 102 */     Civilization civ = Game.getCiv(civID);
/*     */     
/* 104 */     if (civ.iArmyPositionSize > 0) {
/* 105 */       List<RecruitArmy_ExistingArmy> possibleRecruit = new ArrayList<>();
/*     */       
/* 107 */       for (int i = 0; i < civ.iArmyPositionSize; i++) {
/* 108 */         Province province = Game.getProvince(civ.getArmyPosition(i));
/*     */         
/* 110 */         if (province.getCivID() == civID) {
/* 111 */           for (int j = 0; j < province.getArmySize(); j++) {
/* 112 */             ArmyDivision army = province.getArmy(j);
/*     */             
/* 114 */             if (army.civID == civID && 
/* 115 */               !army.inRetreat && !army.inBattle) {
/* 116 */               possibleRecruit.add(new RecruitArmy_ExistingArmy(civ.getArmyPosition(i), j, army.iArmyRegimentSize));
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 125 */       int battleWidth = BattleManager.getBattleWidth(civID);
/*     */       
/* 127 */       int armyFirst = (int)Math.max(4.0F, (battleWidth * 2) * civ.aiCiv.army_First);
/* 128 */       int armySecond = (int)Math.max(4.0F, (battleWidth * 2) * civ.aiCiv.army_Second);
/* 129 */       int armyThird = (int)Math.max(4.0F, (battleWidth * 2) * civ.aiCiv.army_Third);
/* 130 */       int armyFourth = (int)Math.max(4.0F, (battleWidth * 2) * civ.aiCiv.army_Fourth);
/*     */       
/* 132 */       while (numOfRegiments > 0 && possibleRecruit.size() > 0) {
/* 133 */         int bestID = 0;
/* 134 */         int bestNumOfUnitsToRecruit = 0;
/*     */         
/* 136 */         switch (((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID % 4) {
/*     */           case 0:
/* 138 */             bestNumOfUnitsToRecruit = Math.max(0, armyFirst - (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).iArmyRegimentSize);
/*     */             break;
/*     */           
/*     */           case 1:
/* 142 */             bestNumOfUnitsToRecruit = Math.max(0, armySecond - (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).iArmyRegimentSize);
/*     */             break;
/*     */           
/*     */           case 2:
/* 146 */             bestNumOfUnitsToRecruit = Math.max(0, armyThird - (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).iArmyRegimentSize);
/*     */             break;
/*     */           
/*     */           default:
/* 150 */             bestNumOfUnitsToRecruit = Math.max(0, armyFourth - (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).iArmyRegimentSize);
/*     */             break;
/*     */         } 
/*     */ 
/*     */         
/* 155 */         for (int j = 1, iSize = possibleRecruit.size(); j < iSize; j++) {
/* 156 */           int tNumOfUnitsToRecruit; switch (((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).provinceID % 4) {
/*     */             case 0:
/* 158 */               tNumOfUnitsToRecruit = Math.max(0, armyFirst - (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).armyID)).iArmyRegimentSize);
/*     */               break;
/*     */             
/*     */             case 1:
/* 162 */               tNumOfUnitsToRecruit = Math.max(0, armySecond - (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).armyID)).iArmyRegimentSize);
/*     */               break;
/*     */             
/*     */             case 2:
/* 166 */               tNumOfUnitsToRecruit = Math.max(0, armyThird - (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).armyID)).iArmyRegimentSize);
/*     */               break;
/*     */             
/*     */             default:
/* 170 */               tNumOfUnitsToRecruit = Math.max(0, armyFourth - (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(j)).armyID)).iArmyRegimentSize);
/*     */               break;
/*     */           } 
/*     */ 
/*     */           
/* 175 */           if (tNumOfUnitsToRecruit > 0 && (
/* 176 */             tNumOfUnitsToRecruit > bestNumOfUnitsToRecruit || (tNumOfUnitsToRecruit == bestNumOfUnitsToRecruit && Game.oR.nextInt(100) < 50))) {
/* 177 */             bestNumOfUnitsToRecruit = tNumOfUnitsToRecruit;
/* 178 */             bestID = j;
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 185 */         bestNumOfUnitsToRecruit = Math.min(numOfRegiments, bestNumOfUnitsToRecruit);
/*     */         
/* 187 */         if ((Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).civID == civID) {
/*     */ 
/*     */           
/* 190 */           bestNumOfUnitsToRecruit = bestNumOfUnitsToRecruit - civ.getRecruitArmyInProgress((Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).key) - civ.aiCivCreateNewArmy.getCreateNewArmy_RegimentsInQueue((Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).key);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 198 */           if (bestNumOfUnitsToRecruit > 0) {
/* 199 */             AI_Army_Composition armyComposition = new AI_Army_Composition(civID, (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).iArmyRegimentSize + bestNumOfUnitsToRecruit);
/*     */ 
/*     */ 
/*     */             
/* 203 */             AI_Army_Composition currentArmy = Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID).getArmyComposition();
/*     */             
/* 205 */             armyComposition.numFirstLine = Math.max(0, armyComposition.numFirstLine - currentArmy.numFirstLine);
/* 206 */             armyComposition.numFlank = Math.max(0, armyComposition.numFlank - currentArmy.numFlank);
/* 207 */             armyComposition.numSupport = Math.max(0, armyComposition.numSupport - currentArmy.numSupport);
/* 208 */             armyComposition.numSiege = Math.max(0, armyComposition.numSiege - currentArmy.numSiege);
/*     */             
/* 210 */             currentArmy = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 217 */             armyComposition.updateNumOfRegiments();
/*     */ 
/*     */             
/* 220 */             numOfRegiments -= armyComposition.numOfRegiments;
/*     */             
/* 222 */             List<AI_CreateNewArmy> newArmy = getArmyToRecruit(civID, armyComposition);
/* 223 */             List<AI_CreateNewArmy> newArmyCopy = new ArrayList<>(newArmy);
/*     */             
/* 225 */             String sKey = (Game.getProvince(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).provinceID).getArmy(((RecruitArmy_ExistingArmy)possibleRecruit.get(bestID)).armyID)).key;
/*     */             
/* 227 */             AI_CreateNewArmy_Task createNewArmyTask = new AI_CreateNewArmy_Task(sKey, newArmy, Game_Calendar.TURN_ID + Game.aiValuesArmies.RECRUIT_ARMY_EXPIRES_DAYS);
/* 228 */             AI_CreateNewArmy_Task createNewArmyTask2 = new AI_CreateNewArmy_Task(sKey, newArmyCopy, Game_Calendar.TURN_ID + Game.aiValuesArmies.RECRUIT_ARMY_EXPIRES_DAYS);
/*     */             
/* 230 */             civ.aiCivCreateNewArmy.cNA.add(createNewArmyTask);
/* 231 */             civ.aiCivCreateNewArmy.runCreateNewArmy_Task(civID, civ.aiCivCreateNewArmy.cNA.size() - 1);
/*     */             
/* 233 */             M_CreateNewArmy_AI.aiCreateNewArmyTasks.add(createNewArmyTask2);
/* 234 */             M_CreateNewArmy_AI.aiCreateNewArmyTasks_CivID.add(Integer.valueOf(civID));
/*     */           } 
/*     */         } 
/*     */         
/* 238 */         possibleRecruit.remove(bestID);
/*     */       } 
/*     */       
/* 241 */       possibleRecruit.clear();
/*     */     } 
/*     */     
/* 244 */     if (numOfRegiments > 0) {
/* 245 */       recruitArmy_New(civID, numOfRegiments);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<AI_CreateNewArmy> getArmyToRecruit(int civID, AI_Army_Composition armyComposition) {
/* 252 */     List<AI_CreateNewArmy> newArmy = new ArrayList<>();
/* 253 */     List<AI_CreateNewArmy> tempArmy = new ArrayList<>();
/*     */     
/* 255 */     Civilization civ = Game.getCiv(civID);
/*     */ 
/*     */     
/* 258 */     if (armyComposition.numFirstLine > 0) {
/* 259 */       if (civ.unitsBest_FirstLineSize > 1) {
/* 260 */         int i; for (i = 0; i < civ.unitsBest_FirstLineSize; i++) {
/* 261 */           tempArmy.add(new AI_CreateNewArmy(((TechnologyTree.Unit)civ.unitsBest_FirstLine.get(i)).unitID, ((TechnologyTree.Unit)civ.unitsBest_FirstLine.get(i)).armyID, 0));
/*     */         }
/*     */         
/* 264 */         for (i = 0; i < armyComposition.numFirstLine; i++) {
/* 265 */           ((AI_CreateNewArmy)tempArmy.get(Game.oR.nextInt(civ.unitsBest_FirstLineSize))).n++;
/*     */         }
/*     */         
/* 268 */         for (i = 0; i < civ.unitsBest_FirstLineSize; i++) {
/* 269 */           if (((AI_CreateNewArmy)tempArmy.get(i)).n > 0) {
/* 270 */             newArmy.add(tempArmy.get(i));
/*     */           }
/*     */         } 
/* 273 */         tempArmy.clear();
/*     */       } else {
/*     */         
/* 276 */         newArmy.add(new AI_CreateNewArmy(((TechnologyTree.Unit)civ.unitsBest_FirstLine.get(0)).unitID, ((TechnologyTree.Unit)civ.unitsBest_FirstLine.get(0)).armyID, armyComposition.numFirstLine));
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 281 */     if (armyComposition.numFlank > 0) {
/* 282 */       if (civ.unitsBest_FlankSize > 1) {
/* 283 */         int i; for (i = 0; i < civ.unitsBest_FlankSize; i++) {
/* 284 */           tempArmy.add(new AI_CreateNewArmy(((TechnologyTree.Unit)civ.unitsBest_Flank.get(i)).unitID, ((TechnologyTree.Unit)civ.unitsBest_Flank.get(i)).armyID, 0));
/*     */         }
/*     */         
/* 287 */         for (i = 0; i < armyComposition.numFlank; i++) {
/* 288 */           ((AI_CreateNewArmy)tempArmy.get(Game.oR.nextInt(civ.unitsBest_FlankSize))).n++;
/*     */         }
/*     */         
/* 291 */         for (i = 0; i < civ.unitsBest_FlankSize; i++) {
/* 292 */           if (((AI_CreateNewArmy)tempArmy.get(i)).n > 0) {
/* 293 */             newArmy.add(tempArmy.get(i));
/*     */           }
/*     */         } 
/* 296 */         tempArmy.clear();
/*     */       } else {
/*     */         
/* 299 */         newArmy.add(new AI_CreateNewArmy(((TechnologyTree.Unit)civ.unitsBest_Flank.get(0)).unitID, ((TechnologyTree.Unit)civ.unitsBest_Flank.get(0)).armyID, armyComposition.numFlank));
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 304 */     if (armyComposition.numSupport > 0) {
/* 305 */       if (civ.unitsBest_SupportSize > 1) {
/* 306 */         int i; for (i = 0; i < civ.unitsBest_SupportSize; i++) {
/* 307 */           tempArmy.add(new AI_CreateNewArmy(((TechnologyTree.Unit)civ.unitsBest_Support.get(i)).unitID, ((TechnologyTree.Unit)civ.unitsBest_Support.get(i)).armyID, 0));
/*     */         }
/*     */         
/* 310 */         for (i = 0; i < armyComposition.numSupport; i++) {
/* 311 */           ((AI_CreateNewArmy)tempArmy.get(Game.oR.nextInt(civ.unitsBest_SupportSize))).n++;
/*     */         }
/*     */         
/* 314 */         for (i = 0; i < civ.unitsBest_SupportSize; i++) {
/* 315 */           if (((AI_CreateNewArmy)tempArmy.get(i)).n > 0) {
/* 316 */             newArmy.add(tempArmy.get(i));
/*     */           }
/*     */         } 
/* 319 */         tempArmy.clear();
/*     */       } else {
/*     */         
/* 322 */         newArmy.add(new AI_CreateNewArmy(((TechnologyTree.Unit)civ.unitsBest_Support.get(0)).unitID, ((TechnologyTree.Unit)civ.unitsBest_Support.get(0)).armyID, armyComposition.numSupport));
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 327 */     if (armyComposition.numSiege > 0) {
/* 328 */       if (civ.unitsBest_SiegeSize > 1) {
/* 329 */         int i; for (i = 0; i < civ.unitsBest_SiegeSize; i++) {
/* 330 */           tempArmy.add(new AI_CreateNewArmy(((TechnologyTree.Unit)civ.unitsBest_Siege.get(i)).unitID, ((TechnologyTree.Unit)civ.unitsBest_Siege.get(i)).armyID, 0));
/*     */         }
/*     */         
/* 333 */         for (i = 0; i < armyComposition.numSiege; i++) {
/* 334 */           ((AI_CreateNewArmy)tempArmy.get(Game.oR.nextInt(civ.unitsBest_SiegeSize))).n++;
/*     */         }
/*     */         
/* 337 */         for (i = 0; i < civ.unitsBest_SiegeSize; i++) {
/* 338 */           if (((AI_CreateNewArmy)tempArmy.get(i)).n > 0) {
/* 339 */             newArmy.add(tempArmy.get(i));
/*     */           }
/*     */         } 
/* 342 */         tempArmy.clear();
/*     */       } else {
/*     */         
/* 345 */         newArmy.add(new AI_CreateNewArmy(((TechnologyTree.Unit)civ.unitsBest_Siege.get(0)).unitID, ((TechnologyTree.Unit)civ.unitsBest_Siege.get(0)).armyID, armyComposition.numSiege));
/*     */       } 
/*     */     }
/*     */     
/* 349 */     return newArmy;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final void recruitArmy_New(int civID, int numOfRegiments) {
/* 355 */     buildProvincesRecruitArmyScore(civID);
/*     */     
/* 357 */     recruitArmy_New_In(civID, numOfRegiments, 0);
/*     */   }
/*     */   
/*     */   private static final void recruitArmy_New_In(int civID, int numOfRegiments, int limit) {
/* 361 */     if (numOfRegiments < Game.aiValuesArmies.RECRUIT_ARMY_MIN_NUM_OF_REGIMENTS) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 368 */       int iProvinceID = Game.getCiv(civID).getProvinceID(0);
/*     */       
/* 370 */       for (int i = 1; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 371 */         if ((Game.getProvince(Game.getCiv(civID).getProvinceID(i))).aiRecruitArmyScore > (Game.getProvince(iProvinceID)).aiRecruitArmyScore && (!Game.getProvince(Game.getCiv(civID).getProvinceID(i)).isOccupied() || Game.getProvinceData(iProvinceID).getOccupiedByCivID() <= 0)) {
/* 372 */           iProvinceID = Game.getCiv(civID).getProvinceID(i);
/*     */         }
/*     */       } 
/*     */       
/* 376 */       if (Game.getProvince(iProvinceID).isOccupied() && Game.getProvinceData(iProvinceID).getOccupiedByCivID() > 0) {
/*     */         return;
/*     */       }
/*     */       
/* 380 */       int toRecruit = 0;
/* 381 */       switch (iProvinceID % 4) {
/*     */         case 0:
/* 383 */           toRecruit = (int)Math.max(2.0F, (BattleManager.getBattleWidth(civID) * 2) * (Game.getCiv(civID)).aiCiv.army_First);
/*     */           break;
/*     */         
/*     */         case 1:
/* 387 */           toRecruit = (int)Math.max(2.0F, (BattleManager.getBattleWidth(civID) * 2) * (Game.getCiv(civID)).aiCiv.army_Second);
/*     */           break;
/*     */         
/*     */         case 2:
/* 391 */           toRecruit = (int)Math.max(2.0F, (BattleManager.getBattleWidth(civID) * 2) * (Game.getCiv(civID)).aiCiv.army_Third);
/*     */           break;
/*     */         
/*     */         default:
/* 395 */           toRecruit = (int)Math.max(2.0F, (BattleManager.getBattleWidth(civID) * 2) * (Game.getCiv(civID)).aiCiv.army_Fourth);
/*     */           break;
/*     */       } 
/*     */ 
/*     */       
/* 400 */       toRecruit = Math.min(numOfRegiments, toRecruit);
/*     */       
/* 402 */       AI_Army_Composition armyComposition = new AI_Army_Composition(civID, toRecruit);
/*     */       
/* 404 */       List<AI_CreateNewArmy> newArmy = getArmyToRecruit(civID, armyComposition);
/* 405 */       List<AI_CreateNewArmy> newArmyCopy = new ArrayList<>(newArmy);
/*     */       
/* 407 */       numOfRegiments -= armyComposition.numOfRegiments;
/*     */       
/* 409 */       String sKey = CFG.extraRandomTag();
/*     */       
/* 411 */       (Game.getCiv(civID)).lCreateNewArmy.put(sKey, Integer.valueOf(iProvinceID));
/* 412 */       M_CreateNewArmy.serializeCommand(civID, iProvinceID, sKey);
/*     */ 
/*     */       
/* 415 */       AI_CreateNewArmy_Task aiCreateNewArmyTask = new AI_CreateNewArmy_Task(sKey, newArmy, Game_Calendar.TURN_ID + Game.aiValuesArmies.RECRUIT_ARMY_EXPIRES_DAYS);
/* 416 */       AI_CreateNewArmy_Task aiCreateNewArmyTask2 = new AI_CreateNewArmy_Task(sKey, newArmyCopy, Game_Calendar.TURN_ID + Game.aiValuesArmies.RECRUIT_ARMY_EXPIRES_DAYS);
/*     */       
/* 418 */       (Game.getCiv(civID)).aiCivCreateNewArmy.cNA.add(aiCreateNewArmyTask);
/* 419 */       (Game.getCiv(civID)).aiCivCreateNewArmy.runCreateNewArmy_Task(civID, (Game.getCiv(civID)).aiCivCreateNewArmy.cNA.size() - 1);
/*     */       
/* 421 */       M_CreateNewArmy_AI.aiCreateNewArmyTasks.add(aiCreateNewArmyTask2);
/* 422 */       M_CreateNewArmy_AI.aiCreateNewArmyTasks_CivID.add(Integer.valueOf(civID));
/*     */       
/* 424 */       (Game.getProvince(iProvinceID)).aiRecruitArmyScore /= 4;
/*     */       
/* 426 */       if (numOfRegiments >= Game.aiValuesArmies.RECRUIT_ARMY_MIN_NUM_OF_REGIMENTS) {
/* 427 */         recruitArmy_New_In(civID, numOfRegiments, ++limit);
/*     */       }
/* 429 */     } catch (Exception ex) {
/* 430 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void buildProvincesRecruitArmyScore(int civID) {
/* 437 */     for (int i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 438 */       int provinceID = Game.getCiv(civID).getProvinceID(i);
/*     */       
/* 440 */       (Game.getProvince(provinceID))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 445 */         .aiRecruitArmyScore = (int)(Game.getProvince(provinceID).getGrowthRateWithBonuses() * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_GROWTH_RATE + Game.getProvince(provinceID).getEconomyWithBonuses() * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_ECONOMY + (Game.getProvince(provinceID)).fProvinceIncome * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_PROVINCE_INCOME + (Game.getProvince(provinceID).getArmyRegimentSize_InProvince() * Game.aiValuesArmies.RECRUIT_ARMY_SCORE_PER_REGIMENT) + (Game.getProvince(provinceID)).aiDistanceToCapital * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_DISTANCE);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_RecruitArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */