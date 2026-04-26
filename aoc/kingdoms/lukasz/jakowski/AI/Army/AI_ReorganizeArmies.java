/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_PrepareForWar_Data;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Remove;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyPosition;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_ReorganizeArmies {
/*     */   public static void reorganizeArmies_AtPeace(int civID) {
/*     */     try {
/*  21 */       Civilization civ = Game.getCiv(civID);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  28 */       civ.aiMerge.aiMergeTasks.clear();
/*     */       
/*  30 */       List<ArmyPosition> armiesInOwnProvinces = new ArrayList<>();
/*  31 */       List<ArmyPosition> armiesInAnotherTerritory = new ArrayList<>();
/*     */       
/*  33 */       for (int i = 0; i < civ.iArmyPositionSize; i++) {
/*  34 */         ArmyDivision armyDivision = Game.getProvince(civ.getArmyPosition(i)).getArmy(civ.getArmyPositionKey(i));
/*     */         
/*  36 */         if (armyDivision != null && 
/*  37 */           armyDivision.civID == civID && !armyDivision.inBattle && !armyDivision.inRetreat) {
/*  38 */           if (Game.getProvince(civ.getArmyPosition(i)).getCivID() == civID) {
/*  39 */             armiesInOwnProvinces.add(new ArmyPosition(civ.getArmyPosition(i), armyDivision.key));
/*     */           } else {
/*     */             
/*  42 */             armiesInAnotherTerritory.add(new ArmyPosition(civ.getArmyPosition(i), armyDivision.key));
/*     */           } 
/*     */           
/*  45 */           if (armyDivision.inMovement && 
/*  46 */             !civ.isInMoveUnits_ArmyKey(armyDivision.key)) {
/*  47 */             armyDivision.inMovement = false;
/*  48 */             armyDivision.inRetreat = false;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  55 */       if (civ.aiCivDiplomacy.w.isEmpty()) {
/*  56 */         buildProvincesScore(civID);
/*  57 */         (Game.getProvince(civ.getCapitalProvinceID())).aiArmyScore += Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_CAPITAL;
/*     */       } else {
/*     */         
/*  60 */         buildProvincesScore_PrepareForWar(civID);
/*  61 */         (Game.getProvince(civ.getCapitalProvinceID())).aiArmyScore += Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_PREPARE_FOR_WAR_CAPITAL;
/*     */       } 
/*     */       
/*  64 */       int battleWidth = BattleManager.getBattleWidth(civID);
/*     */       
/*  66 */       AI_Army_Composition armyFirst = new AI_Army_Composition(civID, (int)Math.max(4.0F, (battleWidth * 2) * civ.aiCiv.army_First));
/*  67 */       AI_Army_Composition armySecond = new AI_Army_Composition(civID, (int)Math.max(4.0F, (battleWidth * 2) * civ.aiCiv.army_Second));
/*  68 */       AI_Army_Composition armyThird = new AI_Army_Composition(civID, (int)Math.max(4.0F, (battleWidth * 2) * civ.aiCiv.army_Third));
/*  69 */       AI_Army_Composition armyFourth = new AI_Army_Composition(civID, (int)Math.max(4.0F, (battleWidth * 2) * civ.aiCiv.army_Fourth));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  75 */       List<Integer> civProvinces = new ArrayList<>(civ.getProvinces());
/*  76 */       List<Integer> sortedProvinces = new ArrayList<>();
/*     */       
/*  78 */       int limitOfProvinces = (int)(Math.ceil((civ.getArmyRegimentSize() / armyFirst.numOfRegiments)) + 1.0D);
/*     */       
/*  80 */       while (civProvinces.size() > 0 && limitOfProvinces-- > 0) {
/*  81 */         int bestID = 0;
/*     */         
/*  83 */         for (int j = civProvinces.size() - 1; j > 0; j--) {
/*  84 */           if ((Game.getProvince(((Integer)civProvinces.get(j)).intValue())).aiArmyScore > (Game.getProvince(((Integer)civProvinces.get(bestID)).intValue())).aiArmyScore) {
/*  85 */             bestID = j;
/*     */           }
/*     */         } 
/*     */         
/*  89 */         sortedProvinces.add(civProvinces.get(bestID));
/*  90 */         civProvinces.remove(bestID);
/*     */       } 
/*  92 */       civProvinces.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  98 */       int sortedID = 0;
/*  99 */       int limit = 100;
/*     */       
/* 101 */       while (!sortedProvinces.isEmpty() && (!armiesInOwnProvinces.isEmpty() || !armiesInAnotherTerritory.isEmpty()) && limit-- > 0) {
/*     */         AI_Army_Composition armyCompositionToCreate;
/* 103 */         int provinceID = ((Integer)sortedProvinces.get(sortedID)).intValue();
/*     */         
/* 105 */         String armyKey = null;
/*     */         
/* 107 */         switch (provinceID % 4) {
/*     */           case 0:
/* 109 */             armyCompositionToCreate = new AI_Army_Composition(armyFirst);
/*     */             break;
/*     */           
/*     */           case 1:
/* 113 */             armyCompositionToCreate = new AI_Army_Composition(armySecond);
/*     */             break;
/*     */           
/*     */           case 2:
/* 117 */             armyCompositionToCreate = new AI_Army_Composition(armyThird);
/*     */             break;
/*     */           
/*     */           default:
/* 121 */             armyCompositionToCreate = new AI_Army_Composition(armyFourth);
/*     */             break;
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         int j;
/* 132 */         for (j = armiesInOwnProvinces.size() - 1; j >= 0; j--) {
/* 133 */           if (((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID == provinceID) {
/* 134 */             ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/*     */             
/* 136 */             if (armyDivision != null) {
/* 137 */               if (armyKey == null) {
/* 138 */                 armyKey = armyDivision.key;
/* 139 */                 (Game.getCiv(civID)).aiMerge.addMerge(armyDivision.provinceID, armyDivision.key);
/*     */               } 
/*     */               
/* 142 */               AI_Army_Composition currentArmyComposition = armyDivision.getArmyComposition();
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 147 */               if (armyKey.equals(armyDivision.key)) {
/*     */ 
/*     */                 
/* 150 */                 int tempNum = Math.min(armyCompositionToCreate.numFirstLine, currentArmyComposition.numFirstLine);
/* 151 */                 armyCompositionToCreate.numFirstLine -= tempNum;
/* 152 */                 currentArmyComposition.numFirstLine -= tempNum;
/*     */                 
/* 154 */                 tempNum = Math.min(armyCompositionToCreate.numFlank, currentArmyComposition.numFlank);
/* 155 */                 armyCompositionToCreate.numFlank -= tempNum;
/* 156 */                 currentArmyComposition.numFlank -= tempNum;
/*     */                 
/* 158 */                 tempNum = Math.min(armyCompositionToCreate.numSupport, currentArmyComposition.numSupport);
/* 159 */                 armyCompositionToCreate.numSupport -= tempNum;
/* 160 */                 currentArmyComposition.numSupport -= tempNum;
/*     */                 
/* 162 */                 tempNum = Math.min(armyCompositionToCreate.numSiege, currentArmyComposition.numSiege);
/* 163 */                 armyCompositionToCreate.numSiege -= tempNum;
/* 164 */                 currentArmyComposition.numSiege -= tempNum;
/*     */                 
/* 166 */                 armyCompositionToCreate.updateNumOfRegiments();
/* 167 */                 currentArmyComposition.updateNumOfRegiments();
/*     */                 
/* 169 */                 AI_Army_Composition armyCompositionSplit = new AI_Army_Composition();
/*     */ 
/*     */                 
/* 172 */                 if (currentArmyComposition.numFirstLine > Game.aiValuesArmies.REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX) {
/* 173 */                   tempNum = currentArmyComposition.numFirstLine - Game.aiValuesArmies.REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX;
/*     */                   
/* 175 */                   currentArmyComposition.numFirstLine -= tempNum;
/* 176 */                   armyCompositionSplit.numFirstLine = tempNum;
/*     */                 } 
/* 178 */                 if (currentArmyComposition.numFlank > Game.aiValuesArmies.REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX) {
/* 179 */                   tempNum = currentArmyComposition.numFlank - Game.aiValuesArmies.REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX;
/*     */                   
/* 181 */                   currentArmyComposition.numFlank -= tempNum;
/* 182 */                   armyCompositionSplit.numFlank = tempNum;
/*     */                 } 
/* 184 */                 if (currentArmyComposition.numSupport > Game.aiValuesArmies.REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX) {
/* 185 */                   tempNum = currentArmyComposition.numSupport - Game.aiValuesArmies.REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX;
/*     */                   
/* 187 */                   currentArmyComposition.numSupport -= tempNum;
/* 188 */                   armyCompositionSplit.numSupport = tempNum;
/*     */                 } 
/* 190 */                 if (currentArmyComposition.numSiege > Game.aiValuesArmies.REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX) {
/* 191 */                   tempNum = currentArmyComposition.numSiege - Game.aiValuesArmies.REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX;
/*     */                   
/* 193 */                   currentArmyComposition.numSiege -= tempNum;
/* 194 */                   armyCompositionSplit.numSiege = tempNum;
/*     */                 } 
/*     */                 
/* 197 */                 currentArmyComposition.updateNumOfRegiments();
/* 198 */                 armyCompositionSplit.updateNumOfRegiments();
/*     */ 
/*     */ 
/*     */                 
/* 202 */                 if (armyCompositionSplit.numOfRegiments > 0) {
/* 203 */                   int splitProvinceID = armyDivision.provinceID;
/* 204 */                   String splitKey = AI_SplitArmy.splitArmy(armyCompositionSplit, armyDivision.provinceID, armyDivision.key);
/*     */                   
/* 206 */                   if (splitKey != null) {
/* 207 */                     armiesInOwnProvinces.add(new ArmyPosition(splitProvinceID, splitKey));
/*     */                   }
/*     */                   
/* 210 */                   Game.getProvince(provinceID).updateArmyPosY();
/*     */                 } 
/*     */                 
/* 213 */                 armiesInOwnProvinces.remove(j);
/*     */               } else {
/*     */                 
/* 216 */                 ArmyDivision armyDivision_ToCreate = Game.getProvince(provinceID).getArmy(armyKey);
/* 217 */                 boolean updateArmies = false;
/*     */ 
/*     */ 
/*     */                 
/* 221 */                 if (armyDivision_ToCreate != null) {
/* 222 */                   if (armyCompositionToCreate.numFirstLine > 0 && 
/* 223 */                     currentArmyComposition.numFirstLine > 0) {
/* 224 */                     for (int a = armyDivision.iArmyRegimentSize - 1; a >= 0; a--) {
/* 225 */                       if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).uID)).Line == 0) {
/* 226 */                         armyDivision_ToCreate.addRegiment(armyDivision.lArmyRegiment.get(a));
/* 227 */                         armyDivision.removeRegiment(a);
/*     */                         
/* 229 */                         armyCompositionToCreate.numFirstLine--;
/* 230 */                         updateArmies = true;
/*     */                         
/* 232 */                         if (armyCompositionToCreate.numFirstLine <= 0) {
/*     */                           break;
/*     */                         }
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */ 
/*     */                   
/* 240 */                   if (armyCompositionToCreate.numFlank > 0 && 
/* 241 */                     currentArmyComposition.numFlank > 0) {
/* 242 */                     for (int a = armyDivision.iArmyRegimentSize - 1; a >= 0; a--) {
/* 243 */                       if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).uID)).Line == 1) {
/* 244 */                         armyDivision_ToCreate.addRegiment(armyDivision.lArmyRegiment.get(a));
/* 245 */                         armyDivision.removeRegiment(a);
/*     */                         
/* 247 */                         armyCompositionToCreate.numFlank--;
/* 248 */                         updateArmies = true;
/*     */                         
/* 250 */                         if (armyCompositionToCreate.numFlank <= 0) {
/*     */                           break;
/*     */                         }
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */ 
/*     */                   
/* 258 */                   if (armyCompositionToCreate.numSupport > 0 && 
/* 259 */                     currentArmyComposition.numSupport > 0) {
/* 260 */                     for (int a = armyDivision.iArmyRegimentSize - 1; a >= 0; a--) {
/* 261 */                       if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).uID)).Line == 2 && 
/* 262 */                         !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).uID)).get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).aID)).SiegeUnit && !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).uID)).get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).aID)).isSettler) {
/* 263 */                         armyDivision_ToCreate.addRegiment(armyDivision.lArmyRegiment.get(a));
/* 264 */                         armyDivision.removeRegiment(a);
/*     */                         
/* 266 */                         armyCompositionToCreate.numSupport--;
/* 267 */                         updateArmies = true;
/*     */                         
/* 269 */                         if (armyCompositionToCreate.numSupport <= 0) {
/*     */                           break;
/*     */                         }
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */ 
/*     */ 
/*     */                   
/* 278 */                   if (armyCompositionToCreate.numSiege > 0 && 
/* 279 */                     currentArmyComposition.numSiege > 0) {
/* 280 */                     for (int a = armyDivision.iArmyRegimentSize - 1; a >= 0; a--) {
/* 281 */                       if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).uID)).Line == 2 && 
/* 282 */                         ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).uID)).get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).aID)).SiegeUnit && !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).uID)).get(((ArmyRegiment)armyDivision.lArmyRegiment.get(a)).aID)).isSettler) {
/* 283 */                         armyDivision_ToCreate.addRegiment(armyDivision.lArmyRegiment.get(a));
/* 284 */                         armyDivision.removeRegiment(a);
/*     */                         
/* 286 */                         armyCompositionToCreate.numSiege--;
/* 287 */                         updateArmies = true;
/*     */                         
/* 289 */                         if (armyCompositionToCreate.numSiege <= 0) {
/*     */                           break;
/*     */                         }
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */ 
/*     */ 
/*     */                   
/* 298 */                   if (updateArmies) {
/* 299 */                     int armyID = Game.getProvince(provinceID).getArmyKeyID(armyDivision.key);
/* 300 */                     int armyID_ToCreate = Game.getProvince(provinceID).getArmyKeyID(armyDivision_ToCreate.key);
/*     */                     
/* 302 */                     if (armyID >= 0 && armyID_ToCreate >= 0) {
/* 303 */                       if (armyDivision.iArmyRegimentSize <= 0) {
/* 304 */                         Game.getProvince(provinceID).updateRegiment(armyID_ToCreate, armyDivision_ToCreate.lArmyRegiment);
/* 305 */                         Game.getProvince(provinceID).removeArmy(armyDivision.key);
/*     */                         
/* 307 */                         armiesInOwnProvinces.remove(j);
/*     */                       } else {
/*     */                         
/* 310 */                         Game.getProvince(provinceID).updateRegiment(armyID, armyDivision.lArmyRegiment);
/* 311 */                         Game.getProvince(provinceID).updateRegiment(armyID_ToCreate, armyDivision_ToCreate.lArmyRegiment);
/*     */                       } 
/*     */                       
/* 314 */                       Game.getProvince(provinceID).updateArmyPosY();
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */             
/* 321 */             if (armyCompositionToCreate.numOfRegiments <= 0) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 328 */         if (armyCompositionToCreate.numOfRegiments > 0) {
/* 329 */           for (j = armiesInAnotherTerritory.size() - 1; j >= 0; j--) {
/* 330 */             ArmyDivision armyDivision = Game.getProvince(((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID).getArmy(((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/*     */             
/* 332 */             if (armyDivision != null) {
/* 333 */               AI_Army_Composition currentArmyComposition = armyDivision.getArmyComposition();
/*     */               
/* 335 */               AI_Army_Composition armyCompositionSplit = new AI_Army_Composition();
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 340 */               if (armyCompositionToCreate.numFirstLine > 0 && currentArmyComposition.numFirstLine > 0) {
/* 341 */                 int tempNum = Math.min(armyCompositionToCreate.numFirstLine, currentArmyComposition.numFirstLine);
/*     */                 
/* 343 */                 currentArmyComposition.numFirstLine -= tempNum;
/* 344 */                 armyCompositionToCreate.numFirstLine -= tempNum;
/* 345 */                 armyCompositionSplit.numFirstLine = tempNum;
/*     */               } 
/* 347 */               if (armyCompositionToCreate.numFlank > 0 && currentArmyComposition.numFlank > 0) {
/* 348 */                 int tempNum = Math.min(armyCompositionToCreate.numFlank, currentArmyComposition.numFlank);
/*     */                 
/* 350 */                 currentArmyComposition.numFlank -= tempNum;
/* 351 */                 armyCompositionToCreate.numFlank -= tempNum;
/* 352 */                 armyCompositionSplit.numFlank = tempNum;
/*     */               } 
/* 354 */               if (armyCompositionToCreate.numSupport > 0 && currentArmyComposition.numSupport > 0) {
/* 355 */                 int tempNum = Math.min(armyCompositionToCreate.numSupport, currentArmyComposition.numSupport);
/*     */                 
/* 357 */                 currentArmyComposition.numSupport -= tempNum;
/* 358 */                 armyCompositionToCreate.numSupport -= tempNum;
/* 359 */                 armyCompositionSplit.numSupport = tempNum;
/*     */               } 
/* 361 */               if (armyCompositionToCreate.numSiege > 0 && currentArmyComposition.numSiege > 0) {
/* 362 */                 int tempNum = Math.min(armyCompositionToCreate.numSiege, currentArmyComposition.numSiege);
/*     */                 
/* 364 */                 currentArmyComposition.numSiege -= tempNum;
/* 365 */                 armyCompositionToCreate.numSiege -= tempNum;
/* 366 */                 armyCompositionSplit.numSiege = tempNum;
/*     */               } 
/*     */               
/* 369 */               currentArmyComposition.updateNumOfRegiments();
/* 370 */               armyCompositionSplit.updateNumOfRegiments();
/* 371 */               armyCompositionToCreate.updateNumOfRegiments();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 377 */               if (armyCompositionSplit.numOfRegiments > 0) {
/* 378 */                 if (currentArmyComposition.numOfRegiments == 0) {
/* 379 */                   if (civ.newMove(((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID, provinceID, ((ArmyPosition)armiesInAnotherTerritory.get(j)).key, 0, false)) {
/* 380 */                     if (armyKey == null) {
/* 381 */                       armyKey = ((ArmyPosition)armiesInAnotherTerritory.get(j)).key;
/* 382 */                       civ.aiMerge.addMerge(provinceID, armyKey);
/*     */                     } else {
/*     */                       
/* 385 */                       civ.aiMerge.addMerge(provinceID, ((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/*     */                     }
/*     */                   
/*     */                   } else {
/*     */                     
/* 390 */                     ArmyDivision extraRegroup = Game.getProvince(((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID).getArmy(((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/*     */                     
/* 392 */                     if (extraRegroup != null) {
/* 393 */                       extraRegroup.inBattle = false;
/* 394 */                       extraRegroup.inRetreat = false;
/*     */                       
/* 396 */                       Game.getProvince(((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID).removeArmy(((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/* 397 */                       Game.getProvince(provinceID).addArmy(extraRegroup);
/*     */                       
/* 399 */                       M_Army_Remove.serializeData(civID, ((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID, ((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/* 400 */                       M_Army_Add.serializeArmy(extraRegroup);
/*     */                       
/* 402 */                       if (armyKey == null) {
/* 403 */                         armyKey = ((ArmyPosition)armiesInAnotherTerritory.get(j)).key;
/* 404 */                         civ.aiMerge.addMerge(provinceID, armyKey);
/*     */                       } else {
/*     */                         
/* 407 */                         civ.aiMerge.addMerge(provinceID, ((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/* 408 */                         civ.aiMerge.checkMerge(provinceID, armyKey);
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                   
/* 413 */                   armiesInAnotherTerritory.remove(j);
/*     */                 } else {
/*     */                   
/* 416 */                   int splitProvinceID = armyDivision.provinceID;
/* 417 */                   String splitKey = AI_SplitArmy.splitArmy(armyCompositionSplit, armyDivision.provinceID, armyDivision.key);
/*     */                   
/* 419 */                   Game.getProvince(splitProvinceID).updateArmyPosY();
/*     */                   
/* 421 */                   if (splitKey != null) {
/* 422 */                     if (civ.newMove(splitProvinceID, provinceID, splitKey, 0, false)) {
/* 423 */                       if (armyKey == null) {
/* 424 */                         armyKey = splitKey;
/* 425 */                         civ.aiMerge.addMerge(provinceID, armyKey);
/*     */                       } else {
/*     */                         
/* 428 */                         civ.aiMerge.addMerge(provinceID, splitKey);
/*     */                       }
/*     */                     
/*     */                     } else {
/*     */                       
/* 433 */                       ArmyDivision extraRegroup = Game.getProvince(((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID).getArmy(((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/*     */                       
/* 435 */                       if (extraRegroup != null) {
/* 436 */                         extraRegroup.inBattle = false;
/* 437 */                         extraRegroup.inRetreat = false;
/*     */                         
/* 439 */                         Game.getProvince(((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID).removeArmy(((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/* 440 */                         Game.getProvince(provinceID).addArmy(extraRegroup);
/*     */                         
/* 442 */                         M_Army_Remove.serializeData(civID, ((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID, ((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/* 443 */                         M_Army_Add.serializeArmy(extraRegroup);
/*     */                         
/* 445 */                         if (armyKey == null) {
/* 446 */                           armyKey = ((ArmyPosition)armiesInAnotherTerritory.get(j)).key;
/* 447 */                           civ.aiMerge.addMerge(provinceID, armyKey);
/*     */                         } else {
/*     */                           
/* 450 */                           civ.aiMerge.addMerge(provinceID, ((ArmyPosition)armiesInAnotherTerritory.get(j)).key);
/* 451 */                           civ.aiMerge.checkMerge(provinceID, armyKey);
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */                   
/* 457 */                   if (Game.getProvince(((ArmyPosition)armiesInAnotherTerritory.get(j)).provinceID).getArmy(((ArmyPosition)armiesInAnotherTerritory.get(j)).key) == null) {
/* 458 */                     armiesInAnotherTerritory.remove(j);
/*     */                   }
/*     */                 } 
/*     */               }
/*     */             } 
/*     */             
/* 464 */             if (armyCompositionToCreate.numOfRegiments <= 0) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/* 471 */         if (armyCompositionToCreate.numOfRegiments > 0) {
/* 472 */           for (j = armiesInOwnProvinces.size() - 1; j >= 0; j--) {
/* 473 */             ArmyDivision armyDivision = Game.getProvince(((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID).getArmy(((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/*     */             
/* 475 */             if (armyDivision != null) {
/* 476 */               AI_Army_Composition currentArmyComposition = armyDivision.getArmyComposition();
/*     */               
/* 478 */               AI_Army_Composition armyCompositionSplit = new AI_Army_Composition();
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 483 */               if (armyCompositionToCreate.numFirstLine > 0 && currentArmyComposition.numFirstLine > 0) {
/* 484 */                 int tempNum = Math.min(armyCompositionToCreate.numFirstLine, currentArmyComposition.numFirstLine);
/*     */                 
/* 486 */                 currentArmyComposition.numFirstLine -= tempNum;
/* 487 */                 armyCompositionToCreate.numFirstLine -= tempNum;
/* 488 */                 armyCompositionSplit.numFirstLine = tempNum;
/*     */               } 
/* 490 */               if (armyCompositionToCreate.numFlank > 0 && currentArmyComposition.numFlank > 0) {
/* 491 */                 int tempNum = Math.min(armyCompositionToCreate.numFlank, currentArmyComposition.numFlank);
/*     */                 
/* 493 */                 currentArmyComposition.numFlank -= tempNum;
/* 494 */                 armyCompositionToCreate.numFlank -= tempNum;
/* 495 */                 armyCompositionSplit.numFlank = tempNum;
/*     */               } 
/* 497 */               if (armyCompositionToCreate.numSupport > 0 && currentArmyComposition.numSupport > 0) {
/* 498 */                 int tempNum = Math.min(armyCompositionToCreate.numSupport, currentArmyComposition.numSupport);
/*     */                 
/* 500 */                 currentArmyComposition.numSupport -= tempNum;
/* 501 */                 armyCompositionToCreate.numSupport -= tempNum;
/* 502 */                 armyCompositionSplit.numSupport = tempNum;
/*     */               } 
/* 504 */               if (armyCompositionToCreate.numSiege > 0 && currentArmyComposition.numSiege > 0) {
/* 505 */                 int tempNum = Math.min(armyCompositionToCreate.numSiege, currentArmyComposition.numSiege);
/*     */                 
/* 507 */                 currentArmyComposition.numSiege -= tempNum;
/* 508 */                 armyCompositionToCreate.numSiege -= tempNum;
/* 509 */                 armyCompositionSplit.numSiege = tempNum;
/*     */               } 
/*     */               
/* 512 */               currentArmyComposition.updateNumOfRegiments();
/* 513 */               armyCompositionSplit.updateNumOfRegiments();
/* 514 */               armyCompositionToCreate.updateNumOfRegiments();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 520 */               if (armyCompositionSplit.numOfRegiments > 0) {
/* 521 */                 if (currentArmyComposition.numOfRegiments == 0) {
/* 522 */                   if (civ.newMove(((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID, provinceID, ((ArmyPosition)armiesInOwnProvinces.get(j)).key, 0, false)) {
/* 523 */                     if (armyKey == null) {
/* 524 */                       armyKey = ((ArmyPosition)armiesInOwnProvinces.get(j)).key;
/* 525 */                       civ.aiMerge.addMerge(provinceID, armyKey);
/*     */                     } else {
/*     */                       
/* 528 */                       civ.aiMerge.addMerge(provinceID, ((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/*     */                     }
/*     */                   
/*     */                   } else {
/*     */                     
/* 533 */                     ArmyDivision extraRegroup = Game.getProvince(((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID).getArmy(((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/*     */                     
/* 535 */                     if (extraRegroup != null) {
/* 536 */                       extraRegroup.inBattle = false;
/* 537 */                       extraRegroup.inRetreat = false;
/*     */                       
/* 539 */                       Game.getProvince(((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID).removeArmy(((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/* 540 */                       Game.getProvince(provinceID).addArmy(extraRegroup);
/*     */                       
/* 542 */                       M_Army_Remove.serializeData(civID, ((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID, ((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/* 543 */                       M_Army_Add.serializeArmy(extraRegroup);
/*     */                       
/* 545 */                       if (armyKey == null) {
/* 546 */                         armyKey = ((ArmyPosition)armiesInOwnProvinces.get(j)).key;
/* 547 */                         civ.aiMerge.addMerge(provinceID, armyKey);
/*     */                       } else {
/*     */                         
/* 550 */                         civ.aiMerge.addMerge(provinceID, ((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/* 551 */                         civ.aiMerge.checkMerge(provinceID, armyKey);
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                   
/* 556 */                   armiesInOwnProvinces.remove(j);
/*     */                 } else {
/*     */                   
/* 559 */                   int splitProvinceID = armyDivision.provinceID;
/* 560 */                   String splitKey = AI_SplitArmy.splitArmy(armyCompositionSplit, armyDivision.provinceID, armyDivision.key);
/*     */                   
/* 562 */                   if (splitKey != null) {
/* 563 */                     if (civ.newMove(splitProvinceID, provinceID, splitKey, 0, false)) {
/* 564 */                       if (armyKey == null) {
/* 565 */                         armyKey = splitKey;
/* 566 */                         civ.aiMerge.addMerge(provinceID, armyKey);
/*     */                       } else {
/*     */                         
/* 569 */                         civ.aiMerge.addMerge(provinceID, splitKey);
/*     */                       }
/*     */                     
/*     */                     } else {
/*     */                       
/* 574 */                       ArmyDivision extraRegroup = Game.getProvince(((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID).getArmy(((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/*     */                       
/* 576 */                       if (extraRegroup != null) {
/* 577 */                         extraRegroup.inBattle = false;
/* 578 */                         extraRegroup.inRetreat = false;
/*     */                         
/* 580 */                         Game.getProvince(((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID).removeArmy(((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/* 581 */                         Game.getProvince(provinceID).addArmy(extraRegroup);
/*     */                         
/* 583 */                         M_Army_Remove.serializeData(civID, ((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID, ((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/* 584 */                         M_Army_Add.serializeArmy(extraRegroup);
/*     */                         
/* 586 */                         if (armyKey == null) {
/* 587 */                           armyKey = ((ArmyPosition)armiesInOwnProvinces.get(j)).key;
/* 588 */                           civ.aiMerge.addMerge(provinceID, armyKey);
/*     */                         } else {
/*     */                           
/* 591 */                           civ.aiMerge.addMerge(provinceID, ((ArmyPosition)armiesInOwnProvinces.get(j)).key);
/* 592 */                           civ.aiMerge.checkMerge(provinceID, armyKey);
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */                   
/* 598 */                   if (Game.getProvince(((ArmyPosition)armiesInOwnProvinces.get(j)).provinceID).getArmy(((ArmyPosition)armiesInOwnProvinces.get(j)).key) == null) {
/* 599 */                     armiesInOwnProvinces.remove(j);
/*     */                   }
/*     */                 } 
/*     */               }
/*     */             } 
/*     */             
/* 605 */             if (armyCompositionToCreate.numOfRegiments <= 0) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         }
/*     */         
/* 611 */         sortedID++;
/* 612 */         if (sortedID >= sortedProvinces.size()) {
/* 613 */           sortedID = 0;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 619 */         for (int j = civ.iArmyPositionSize - 1; j >= 0; j--) {
/* 620 */           ArmyDivision armyDivision = Game.getProvince(civ.getArmyPosition(j)).getArmy(civ.getArmyPositionKey(j));
/*     */           
/* 622 */           if (armyDivision != null && 
/* 623 */             !armyDivision.inMovement && !armyDivision.inBattle && !armyDivision.inRetreat && 
/* 624 */             armyDivision.iArmyRegimentSize < Game.aiValuesArmies.REORGANIZE_MERGE_ALL_IN_PROVINCE_WITH_REGIMENTS_BELOW) {
/* 625 */             AI_MoveAtWar.mergeArmy_InProvince(civID, armyDivision.provinceID, armyDivision.key);
/*     */           }
/*     */         }
/*     */       
/*     */       }
/* 630 */       catch (Exception ex) {
/* 631 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 634 */       armiesInOwnProvinces.clear();
/* 635 */       armiesInAnotherTerritory.clear();
/* 636 */       sortedProvinces.clear();
/* 637 */       civProvinces.clear();
/* 638 */     } catch (Exception ex) {
/* 639 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildProvincesScore(int civID) {
/* 647 */     Civilization civ = Game.getCiv(civID);
/*     */     
/* 649 */     for (int i = 0; i < civ.getNumOfProvinces(); i++) {
/* 650 */       Province province = Game.getProvince(civ.getProvinceID(i));
/*     */       
/* 652 */       province
/*     */         
/* 654 */         .aiArmyScore = province.getGrowthRateWithBonuses() * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_GROWTH_RATE + province.getEconomyWithBonuses() * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_ECONOMY + province.fProvinceIncome * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_PROVINCE_INCOME + province.aiDistanceToCapital * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_DISTANCE;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildProvincesScore_PrepareForWar(int civID) {
/* 661 */     Civilization civ = Game.getCiv(civID);
/*     */     
/* 663 */     for (int i = 0; i < civ.getNumOfProvinces(); i++) {
/* 664 */       Province province = Game.getProvince(civ.getProvinceID(i));
/*     */       
/* 666 */       province.aiArmyScore = (borderWithPreparingForWar(civ, province) ? Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_PREPARE_FOR_WAR_BORDERS_WITH_CIV : 1.0F) * (province.fProvinceIncome * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_PREPARE_FOR_WAR_PROVINCE_INCOME + province.aiDistanceToCapital * Game.aiValuesArmies.SCORE_REORGANIZE_ARMY_PREPARE_FOR_WAR_DISTANCE);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean borderWithPreparingForWar(Civilization civ, Province province) {
/* 673 */     for (int j = 0; j < civ.aiCivDiplomacy.w.size(); j++) {
/* 674 */       for (int i = 0; i < province.getNeighboringProvincesSize(); i++) {
/* 675 */         if (province.getCivID() == ((AI_PrepareForWar_Data)civ.aiCivDiplomacy.w.get(j)).c) {
/* 676 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 681 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_ReorganizeArmies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */