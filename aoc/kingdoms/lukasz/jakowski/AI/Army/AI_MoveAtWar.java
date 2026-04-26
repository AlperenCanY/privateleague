/*      */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageDemandMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*      */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.other.MoveUnits_AI;
/*      */ import aoc.kingdoms.lukasz.map.province.Province;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collections;
/*      */ import java.util.Comparator;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ 
/*      */ public class AI_MoveAtWar {
/*   27 */   public static List<ArmyDivision> armies = new ArrayList<>();
/*   28 */   public static List<ArmyDivision> armiesInMove = new ArrayList<>();
/*   29 */   public static List<ArmyDivision> armiesSiege = new ArrayList<>();
/*   30 */   public static List<ArmyDivision> armiesLowMoraleManpower = new ArrayList<>();
/*   31 */   public static List<ArmyDivision> armiesToMerge = new ArrayList<>();
/*      */   
/*   33 */   public static List<EnemyArmy> enemyArmies = new ArrayList<>();
/*      */   
/*      */   public static float warScore;
/*      */   
/*      */   public static class EnemyArmy
/*      */   {
/*      */     public int provinceID;
/*      */     public int army;
/*      */     public float distance;
/*      */     
/*      */     public EnemyArmy(int provinceID, int army) {
/*   44 */       this.provinceID = provinceID;
/*   45 */       this.army = army;
/*      */     }
/*      */   }
/*      */   
/*   49 */   public static List<Integer> possibleProvinces = new ArrayList<>();
/*   50 */   public static List<Integer> possibleProvincesDefend = new ArrayList<>();
/*      */   
/*      */   public static void moveAtWar(int civID) {
/*      */     try {
/*   54 */       armies.clear();
/*   55 */       armiesInMove.clear();
/*   56 */       armiesLowMoraleManpower.clear();
/*   57 */       armiesToMerge.clear();
/*   58 */       armiesSiege.clear();
/*      */       
/*   60 */       enemyArmies.clear();
/*      */       
/*   62 */       possibleProvinces.clear();
/*   63 */       possibleProvincesDefend.clear();
/*      */       
/*   65 */       warScore = 1000.0F;
/*      */       
/*   67 */       Civilization civ = Game.getCiv(civID);
/*      */       
/*   69 */       if (civ.aiUpdateID++ > 14) {
/*   70 */         civ.aiUpdateID = 0;
/*   71 */         AI_Generals.recruitGenerals(civID);
/*   72 */         processArmyPositions(civ);
/*      */       } else {
/*      */         
/*   75 */         processArmyPositions_Just(civ);
/*      */       } 
/*      */       
/*   78 */       boolean buildEnemyArmy = (percentageOfCivProvincesThatAreOccupied(civ) < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_TO_ENEMY_ARMIES_IF_PERC_OF_PROVINCES_THAT_ARE_OCCUPIED);
/*   79 */       buildEnemyArmy = updateMinWarscore(civ, civID, buildEnemyArmy);
/*      */ 
/*      */       
/*   82 */       if ((buildEnemyArmy || warScore < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_TO_ENEMY_ARMIES_IF_WARSCORE_BELOW || warScore < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_TO_ENEMY_ARMIES_AT_ANY_COST_IF_WARSCORE_BELOW) && (
/*   83 */         !armies.isEmpty() || !armiesInMove.isEmpty() || !armiesSiege.isEmpty())) {
/*   84 */         buildEnemyArmy(civ, civID);
/*      */         
/*   86 */         if (!enemyArmies.isEmpty()) {
/*   87 */           moveToEnemyArmies(civID);
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*   92 */       mergeArmies(civID);
/*      */       
/*   94 */       if (!armiesLowMoraleManpower.isEmpty()) {
/*   95 */         moveArmiesLowMoraleManpower(civID);
/*      */       }
/*      */       
/*   98 */       if (!armies.isEmpty()) {
/*   99 */         if (civ.getWarPlayDefensiveUntilTurnID() > Game_Calendar.TURN_ID) {
/*  100 */           determinePossibleProvinces_Defensive(civ, civID);
/*      */           
/*  102 */           if (!possibleProvinces.isEmpty()) {
/*  103 */             moveArmiesToProvinces(civID);
/*      */           }
/*      */         } else {
/*      */           
/*  107 */           determinePossibleProvinces(civ, civID);
/*      */           
/*  109 */           if (!possibleProvinces.isEmpty()) {
/*  110 */             moveArmiesToProvinces(civID);
/*      */           }
/*      */         } 
/*      */       }
/*  114 */     } catch (Exception ex) {
/*  115 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void moveToEnemyArmies(int civID) {
/*  122 */     moveToEnemyArmies_SortEnemyArmies(civID);
/*      */     
/*  124 */     List<ArmyDivision> civArmies = moveToEnemyArmies_GetOwnArmies();
/*      */ 
/*      */     
/*  127 */     for (int i = 0; i < enemyArmies.size(); i++) {
/*      */ 
/*      */       
/*  130 */       List<Float> civArmiesDistance = moveToEnemyArmies_MoveDistance(((EnemyArmy)enemyArmies.get(i)).provinceID, civArmies);
/*      */       
/*  132 */       List<ArmyDivision> moveArmies = new ArrayList<>();
/*  133 */       int moveArmies_Army = 0;
/*      */       
/*  135 */       while (!civArmies.isEmpty()) {
/*  136 */         int bestID = 0;
/*      */         int a;
/*  138 */         for (a = civArmiesDistance.size() - 1; a > 0; a--) {
/*  139 */           if (((Float)civArmiesDistance.get(bestID)).floatValue() > ((Float)civArmiesDistance.get(a)).floatValue()) {
/*  140 */             bestID = a;
/*      */           }
/*      */         } 
/*      */         
/*  144 */         moveArmies.add(civArmies.get(bestID));
/*      */         
/*  146 */         moveArmies_Army += ((ArmyDivision)civArmies.get(bestID)).iArmy;
/*      */         
/*  148 */         civArmies.remove(bestID);
/*  149 */         civArmiesDistance.remove(bestID);
/*      */ 
/*      */ 
/*      */         
/*  153 */         if (moveArmies_Army > ((EnemyArmy)enemyArmies.get(i)).army) {
/*      */ 
/*      */           
/*  156 */           for (a = 0; a < moveArmies.size(); a++) {
/*  157 */             Game.getCiv(civID).newMove(((ArmyDivision)moveArmies.get(a)).provinceID, ((EnemyArmy)enemyArmies.get(i)).provinceID, ((ArmyDivision)moveArmies.get(a)).key, 0, false);
/*      */           }
/*      */           
/*  160 */           moveArmies.clear();
/*      */           
/*      */           break;
/*      */         } 
/*  164 */         if (civArmies.isEmpty()) {
/*      */           
/*  166 */           if (warScore < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_TO_ENEMY_ARMIES_AT_ANY_COST_IF_WARSCORE_BELOW)
/*      */           {
/*      */             
/*  169 */             for (a = 0; a < moveArmies.size(); a++) {
/*  170 */               Game.getCiv(civID).newMove(((ArmyDivision)moveArmies.get(a)).provinceID, ((EnemyArmy)enemyArmies.get(i)).provinceID, ((ArmyDivision)moveArmies.get(a)).key, 0, false);
/*      */             }
/*      */           }
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static List<Float> moveToEnemyArmies_MoveDistance(int provinceID, List<ArmyDivision> civArmies) {
/*  181 */     List<Float> out = new ArrayList<>();
/*      */     
/*  183 */     for (int i = 0, iSize = civArmies.size(); i < iSize; i++) {
/*  184 */       out.add(Float.valueOf(Game.getManhattanDistance(provinceID, ((ArmyDivision)civArmies.get(i)).provinceID)));
/*      */     }
/*      */     
/*  187 */     return out;
/*      */   }
/*      */   
/*      */   public static void moveToEnemyArmies_SortEnemyArmies(int civID) {
/*  191 */     for (int i = enemyArmies.size() - 1; i >= 0; i--) {
/*  192 */       ((EnemyArmy)enemyArmies.get(i)).distance = Game.getManhattanDistance(Game.getCiv(civID).getCapitalProvinceID(), ((EnemyArmy)enemyArmies.get(i)).provinceID);
/*      */     }
/*      */     
/*  195 */     Collections.sort(enemyArmies, new Comparator<EnemyArmy>()
/*      */         {
/*      */           public int compare(AI_MoveAtWar.EnemyArmy army1, AI_MoveAtWar.EnemyArmy army2) {
/*  198 */             return Float.compare(army1.distance, army2.distance);
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   public static List<ArmyDivision> moveToEnemyArmies_GetOwnArmies() {
/*  204 */     List<ArmyDivision> civArmies = new ArrayList<>();
/*      */     int i;
/*  206 */     for (i = armies.size() - 1; i >= 0; i--) {
/*  207 */       civArmies.add(armies.get(i));
/*      */     }
/*      */     
/*  210 */     for (i = armiesInMove.size() - 1; i >= 0; i--) {
/*  211 */       civArmies.add(armiesInMove.get(i));
/*      */     }
/*      */     
/*  214 */     for (i = armiesSiege.size() - 1; i >= 0; i--) {
/*  215 */       civArmies.add(armiesSiege.get(i));
/*      */     }
/*      */     
/*  218 */     return civArmies;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean updateMinWarscore(Civilization civ, int civID, boolean buildEnemyArmy) {
/*      */     try {
/*  225 */       for (int a = 0; a < civ.diplomacy.iWarsSize; a++) {
/*  226 */         War war = (War)WarManager.lWars.get(civ.diplomacy.lWars.get(a));
/*  227 */         if (war != null) {
/*  228 */           warScore = Math.min(warScore, (-((int)war.warScore) * war.getWarScore_Side(civID)));
/*      */           
/*  230 */           if (!buildEnemyArmy) {
/*  231 */             if (war.isAggressor(civID)) {
/*  232 */               if ((Game.getCiv(((WarCivilization)war.lAggressors.get(0)).iCivID)).iRegiments > (Game.getCiv(((WarCivilization)war.lDefenders.get(0)).iCivID)).iRegiments) {
/*  233 */                 buildEnemyArmy = true;
/*      */               
/*      */               }
/*      */             }
/*  237 */             else if ((Game.getCiv(((WarCivilization)war.lDefenders.get(0)).iCivID)).iRegiments > (Game.getCiv(((WarCivilization)war.lAggressors.get(0)).iCivID)).iRegiments) {
/*  238 */               buildEnemyArmy = true;
/*      */             }
/*      */           
/*      */           }
/*      */         } 
/*      */       } 
/*  244 */     } catch (Exception ex) {
/*  245 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  248 */     return buildEnemyArmy;
/*      */   }
/*      */   
/*      */   public static void processArmyPositions(Civilization civ) {
/*  252 */     for (int i = 0; i < civ.iArmyPositionSize; i++) {
/*  253 */       ArmyDivision armyDivision = Game.getProvince(civ.getArmyPosition(i)).getArmy(civ.getArmyPositionKey(i));
/*      */       
/*  255 */       if (armyDivision != null)
/*      */       {
/*      */ 
/*      */         
/*  259 */         if (!armyDivision.inBattle)
/*      */         {
/*      */ 
/*      */           
/*  263 */           if (Game.getProvinceData4(armyDivision.provinceID).isUnderSiege()) {
/*  264 */             if (SiegeManager.isProvinceUnderSiege(armyDivision.provinceID)) {
/*  265 */               armiesSiege.add(armyDivision);
/*      */             }
/*      */             else {
/*      */               
/*  269 */               Game.getProvinceData4(armyDivision.provinceID).setIsUnderSiege_Just(false);
/*      */             
/*      */             }
/*      */           
/*      */           }
/*  274 */           else if (armyDivision.iArmyRegimentSize < Game.aiValuesArmies.AT_WAR_WAIT_IF_IN_RECRUITMENT_AND_REGIMENTS_BELOW && !M_Players.isPlayer(civ.getCivID())) {
/*  275 */             armiesLowMoraleManpower.add(armyDivision);
/*      */ 
/*      */           
/*      */           }
/*  279 */           else if (armyDivision.inMovement || armyDivision.inRetreat) {
/*  280 */             if (!armyDivision.inRetreat) {
/*  281 */               armiesInMove.add(armyDivision);
/*      */             }
/*      */             
/*  284 */             if (!civ.isInMoveUnits_ArmyKey(armyDivision.key)) {
/*  285 */               armyDivision.inMovement = false;
/*  286 */               armyDivision.inRetreat = false;
/*      */             }
/*      */           
/*  289 */           } else if (armyDivision.iArmyRegimentSize > 0) {
/*  290 */             if (shouldMergeArmy(civ, armyDivision)) {
/*  291 */               armiesToMerge.add(armyDivision);
/*      */             
/*      */             }
/*  294 */             else if (armyDivision.fMorale < Game.aiValuesArmies.AT_WAR_DEFEND_IF_ARMY_MORALE_BELOW) {
/*  295 */               armiesLowMoraleManpower.add(armyDivision);
/*      */             }
/*  297 */             else if (civ.fManpower > Game.aiValuesArmies.AT_WAR_DEFEND_IF_CIV_MANPOWER_OVER && armyDivision.iArmy / (armyDivision.iArmyRegimentSize * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) < Game.aiValuesArmies.AT_WAR_DEFEND_IF_ARMY_MANPOWER_BELOW) {
/*  298 */               armiesLowMoraleManpower.add(armyDivision);
/*      */             }
/*  300 */             else if (armyDivision.iArmyRegimentSize < Game.aiValuesArmies.AT_WAR_DEFEND_IF_NUM_OF_REGIMENTS_BELOW) {
/*  301 */               armiesLowMoraleManpower.add(armyDivision);
/*      */             } else {
/*      */               
/*  304 */               armies.add(armyDivision);
/*      */             } 
/*      */           } 
/*      */         }
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void processArmyPositions_Just(Civilization civ) {
/*  313 */     for (int i = 0; i < civ.iArmyPositionSize; i++) {
/*  314 */       ArmyDivision armyDivision = Game.getProvince(civ.getArmyPosition(i)).getArmy(civ.getArmyPositionKey(i));
/*      */       
/*  316 */       if (armyDivision != null)
/*      */       {
/*      */ 
/*      */         
/*  320 */         if (!armyDivision.inBattle)
/*      */         {
/*      */ 
/*      */           
/*  324 */           if (Game.getProvinceData4(armyDivision.provinceID).isUnderSiege()) {
/*  325 */             if (SiegeManager.isProvinceUnderSiege(armyDivision.provinceID)) {
/*  326 */               armiesSiege.add(armyDivision);
/*      */             }
/*      */             else {
/*      */               
/*  330 */               Game.getProvinceData4(armyDivision.provinceID).setIsUnderSiege_Just(false);
/*      */             
/*      */             }
/*      */           
/*      */           }
/*  335 */           else if (armyDivision.iArmyRegimentSize < Game.aiValuesArmies.AT_WAR_WAIT_IF_IN_RECRUITMENT_AND_REGIMENTS_BELOW && !M_Players.isPlayer(civ.getCivID())) {
/*  336 */             armiesLowMoraleManpower.add(armyDivision);
/*      */ 
/*      */           
/*      */           }
/*  340 */           else if (armyDivision.inMovement || armyDivision.inRetreat) {
/*  341 */             if (!armyDivision.inRetreat) {
/*  342 */               armiesInMove.add(armyDivision);
/*      */             
/*      */             }
/*      */           
/*      */           }
/*  347 */           else if (armyDivision.iArmyRegimentSize > 0) {
/*  348 */             if (shouldMergeArmy(civ, armyDivision)) {
/*  349 */               if (!civ.aiMerge.isArmyMerging(civ.getCivID(), civ.getArmyPositionKey(i))) {
/*  350 */                 armiesToMerge.add(armyDivision);
/*      */               
/*      */               }
/*      */             }
/*  354 */             else if (armyDivision.fMorale < Game.aiValuesArmies.AT_WAR_DEFEND_IF_ARMY_MORALE_BELOW) {
/*  355 */               armiesLowMoraleManpower.add(armyDivision);
/*      */             }
/*  357 */             else if (civ.fManpower > Game.aiValuesArmies.AT_WAR_DEFEND_IF_CIV_MANPOWER_OVER && armyDivision.iArmy / (armyDivision.iArmyRegimentSize * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) < Game.aiValuesArmies.AT_WAR_DEFEND_IF_ARMY_MANPOWER_BELOW) {
/*  358 */               armiesLowMoraleManpower.add(armyDivision);
/*      */             }
/*  360 */             else if (armyDivision.iArmyRegimentSize < Game.aiValuesArmies.AT_WAR_DEFEND_IF_NUM_OF_REGIMENTS_BELOW) {
/*  361 */               armiesLowMoraleManpower.add(armyDivision);
/*      */             } else {
/*      */               
/*  364 */               armies.add(armyDivision);
/*      */             } 
/*      */           } 
/*      */         }
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static float percentageOfCivProvincesThatAreOccupied(Civilization civ) {
/*  374 */     float out = 0.0F;
/*      */     
/*  376 */     for (int i = 0; i < civ.getNumOfProvinces(); i++) {
/*  377 */       Province province = Game.getProvince(civ.getProvinceID(i));
/*      */       
/*  379 */       if (province.isOccupied()) {
/*  380 */         out++;
/*      */       }
/*      */     } 
/*      */     
/*  384 */     return out / civ.getNumOfProvinces();
/*      */   }
/*      */   
/*      */   public static void buildEnemyArmy(Civilization civ, int civID) {
/*  388 */     List<Integer> addedCivs = new ArrayList<>();
/*      */     
/*      */     try {
/*  391 */       for (int a = 0; a < civ.diplomacy.iWarsSize; a++) {
/*  392 */         War war = (War)WarManager.lWars.get(civ.diplomacy.lWars.get(a));
/*      */         
/*  394 */         if (war != null) {
/*  395 */           List<WarCivilization> warSides = war.isAggressor(civID) ? war.lAggressors : war.lDefenders;
/*  396 */           List<WarCivilization> warSides2 = war.isAggressor(civID) ? war.lDefenders : war.lAggressors;
/*      */           
/*  398 */           if (((Game.getCiv(((WarCivilization)warSides.get(0)).iCivID)).iRegiments > (Game.getCiv(((WarCivilization)warSides2.get(0)).iCivID)).iRegiments || -((int)war.warScore) * war.getWarScore_Side(civID) < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_TO_ENEMY_ARMIES_AT_ANY_COST_IF_WARSCORE_BELOW) && 
/*  399 */             !addedCivs.contains(Integer.valueOf(((WarCivilization)warSides.get(0)).iCivID))) {
/*  400 */             addedCivs.add(Integer.valueOf(((WarCivilization)warSides.get(0)).iCivID));
/*      */ 
/*      */             
/*  403 */             for (int j = 0, warSideCivID = ((WarCivilization)warSides.get(0)).iCivID; j < Game.getCiv(warSideCivID).getNumOfProvinces(); j++) {
/*  404 */               Province province = Game.getProvince(Game.getCiv(warSideCivID).getProvinceID(j));
/*      */               
/*  406 */               if (province.getArmySize() > 0) {
/*  407 */                 for (int k = 0; k < province.getArmySize(); k++) {
/*  408 */                   if (!(province.getArmy(k)).inRetreat && civID != (province.getArmy(k)).civID && DiplomacyManager.isAtWar(civID, (province.getArmy(k)).civID)) {
/*  409 */                     boolean addArmy = true;
/*  410 */                     for (int z = enemyArmies.size() - 1; z >= 0; z--) {
/*  411 */                       if (((EnemyArmy)enemyArmies.get(z)).provinceID == province.getProvinceID()) {
/*  412 */                         ((EnemyArmy)enemyArmies.get(z)).army += (province.getArmy(k)).iArmy;
/*  413 */                         addArmy = false;
/*      */                         break;
/*      */                       } 
/*      */                     } 
/*  417 */                     if (addArmy) {
/*  418 */                       enemyArmies.add(new EnemyArmy(province.getProvinceID(), (province.getArmy(k)).iArmy));
/*      */                     }
/*      */                   }
/*      */                 
/*      */                 } 
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*  428 */     } catch (Exception ex) {
/*  429 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  432 */     if (!addedCivs.contains(Integer.valueOf(civID))) {
/*  433 */       for (int i = 0; i < civ.getNumOfProvinces(); i++) {
/*  434 */         Province province = Game.getProvince(civ.getProvinceID(i));
/*      */         
/*  436 */         if (province.getArmySize() > 0) {
/*  437 */           for (int j = 0; j < province.getArmySize(); j++) {
/*  438 */             if (!(province.getArmy(j)).inRetreat && civID != (province.getArmy(j)).civID && DiplomacyManager.isAtWar(civID, (province.getArmy(j)).civID)) {
/*  439 */               boolean addArmy = true;
/*  440 */               for (int z = enemyArmies.size() - 1; z >= 0; z--) {
/*  441 */                 if (((EnemyArmy)enemyArmies.get(z)).provinceID == province.getProvinceID()) {
/*  442 */                   ((EnemyArmy)enemyArmies.get(z)).army += (province.getArmy(j)).iArmy;
/*  443 */                   addArmy = false;
/*      */                   break;
/*      */                 } 
/*      */               } 
/*  447 */               if (addArmy) {
/*  448 */                 enemyArmies.add(new EnemyArmy(province.getProvinceID(), (province.getArmy(j)).iArmy));
/*      */               }
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  467 */     addedCivs.clear();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean shouldMergeArmy(Civilization civ, ArmyDivision armyDivision) {
/*  473 */     return (civ.getArmyRegimentSize() >= Game.aiValuesArmies.AT_WAR_MERGE_ALL_ARMIES_WITH_REGIMENTS_BELOW * 2 && armyDivision.iArmyRegimentSize < Game.aiValuesArmies.AT_WAR_MERGE_ALL_ARMIES_WITH_REGIMENTS_BELOW);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void mergeArmies(int civID) {
/*  478 */     for (int i = armiesToMerge.size() - 1; i >= 0; i--) {
/*  479 */       mergeArmy(civID, ((ArmyDivision)armiesToMerge.get(i)).provinceID, ((ArmyDivision)armiesToMerge.get(i)).key);
/*  480 */       armiesToMerge.remove(i);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void determinePossibleProvinces(Civilization civ, int civID) {
/*  485 */     addOccupiedProvinces(civ);
/*      */     
/*  487 */     addAlliedProvincesFromWars(civ, civID);
/*      */   }
/*      */   
/*      */   public static void determinePossibleProvinces_Defensive(Civilization civ, int civID) {
/*  491 */     addOccupiedProvinces(civ);
/*      */     
/*  493 */     addAlliedProvincesFromWars_Defensive(civ, civID);
/*      */   }
/*      */   
/*      */   public static void addOccupiedProvinces(Civilization civ) {
/*  497 */     for (int i = 0; i < civ.getNumOfProvinces(); i++) {
/*  498 */       Province province = Game.getProvince(civ.getProvinceID(i));
/*      */       
/*  500 */       if (province.isOccupied()) {
/*  501 */         possibleProvinces.add(Integer.valueOf(civ.getProvinceID(i)));
/*      */ 
/*      */         
/*  504 */         if (Game.getProvinceData(civ.getProvinceID(i)).getOccupiedByCivID() < 0) {
/*  505 */           province.aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_SCORE_OCCUPIED_BY_REBELS;
/*      */         } else {
/*      */           
/*  508 */           province.aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_SCORE_OCCUPIED_BY_ENEMY_CIV;
/*      */         }
/*      */       
/*  511 */       } else if (Game.getProvinceData4(civ.getProvinceID(i)).isUnderSiege()) {
/*  512 */         boolean byRebels = false;
/*      */         
/*  514 */         for (int a = 0; a < Game.getProvince(civ.getProvinceID(i)).getArmySize(); a++) {
/*  515 */           if ((Game.getProvince(civ.getProvinceID(i)).getArmy(a)).civID < 0) {
/*  516 */             byRebels = true;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  521 */         possibleProvinces.add(Integer.valueOf(civ.getProvinceID(i)));
/*      */         
/*  523 */         if (byRebels) {
/*  524 */           province.aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_SCORE_UNDER_SIEGE_BY_REBELS;
/*      */         } else {
/*  526 */           province.aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_SCORE_UNDER_SIEGE_BY_ENEMY_CIV;
/*      */         } 
/*      */       } else {
/*      */         
/*  530 */         possibleProvincesDefend.add(Integer.valueOf(civ.getProvinceID(i)));
/*  531 */         province.aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_SCORE_DEFAULT;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void addAlliedProvincesFromWars(Civilization civ, int civID) {
/*  537 */     for (int i = 0; i < civ.diplomacy.iWarsSize; i++) {
/*  538 */       War war = (War)WarManager.lWars.get(civ.diplomacy.lWars.get(i));
/*      */       
/*  540 */       if (war != null) {
/*      */ 
/*      */ 
/*      */         
/*  544 */         float warLeaderScore = war.isWarLeader(civID) ? Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_ALLIES_WAR_LEADER : Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_ALLIES_NOT_WAR_LEADER;
/*      */         
/*  546 */         List<WarCivilization> warSides = war.isAggressor(civID) ? war.lAggressors : war.lDefenders;
/*  547 */         List<WarCivilization> warSides2 = war.isAggressor(civID) ? war.lDefenders : war.lAggressors;
/*      */         
/*  549 */         for (WarCivilization side : warSides) {
/*  550 */           if (civID != side.iCivID) {
/*      */             int b;
/*      */             int bSize;
/*  553 */             for (b = 0, bSize = (Game.getCiv(side.iCivID)).occupiedProvinces.size(); b < bSize; b++) {
/*  554 */               int occupiedProvinceID = ((Integer)(Game.getCiv(side.iCivID)).occupiedProvinces.get(b)).intValue();
/*  555 */               ProvinceData provinceData = Game.getProvinceData(occupiedProvinceID);
/*      */ 
/*      */               
/*  558 */               if (provinceData.getOccupiedByCivID() < 0) {
/*  559 */                 possibleProvinces.add(Integer.valueOf(occupiedProvinceID));
/*  560 */                 (Game.getProvince(occupiedProvinceID)).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_ALLIES_OCCUPIED_BY_REBELS;
/*      */               }
/*  562 */               else if (DiplomacyManager.isAtWar(civID, provinceData.getOccupiedByCivID())) {
/*  563 */                 possibleProvinces.add(Integer.valueOf(occupiedProvinceID));
/*  564 */                 (Game.getProvince(occupiedProvinceID)).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_ALLIES_OCCUPIED_BY_ENEMY_CIV;
/*      */               } 
/*      */             } 
/*      */             
/*  568 */             for (b = 0, bSize = (Game.getCiv(side.iCivID)).underSiege.size(); b < bSize; b++) {
/*  569 */               int underSiegeProvinceID = ((Integer)(Game.getCiv(side.iCivID)).underSiege.get(b)).intValue();
/*      */               
/*  571 */               for (int c = 0; c < Game.getProvince(underSiegeProvinceID).getArmySize(); c++) {
/*  572 */                 if (DiplomacyManager.isAtWar(civID, (Game.getProvince(underSiegeProvinceID).getArmy(c)).civID)) {
/*  573 */                   possibleProvinces.add(Integer.valueOf(underSiegeProvinceID));
/*  574 */                   (Game.getProvince(underSiegeProvinceID)).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_ALLIES_UNDER_SIEGE;
/*      */                   
/*      */                   break;
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         int warSideCivID;
/*  583 */         for (int j = 0; j < Game.getCiv(warSideCivID).getNumOfProvinces(); j++) {
/*  584 */           int provinceID = Game.getCiv(warSideCivID).getProvinceID(j);
/*      */           
/*  586 */           if (Game.getProvince(provinceID).isOccupied()) {
/*  587 */             if (Game.getProvinceData4(provinceID).isUnderSiege()) {
/*  588 */               possibleProvinces.add(Integer.valueOf(provinceID));
/*  589 */               (Game.getProvince(provinceID)).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_ENEMY_WAR_LEADER_OCCUPIED_UNDER_SIEGE;
/*      */             } else {
/*      */               
/*  592 */               possibleProvincesDefend.add(Integer.valueOf(provinceID));
/*  593 */               (Game.getProvince(provinceID)).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_ENEMY_WAR_LEADER_OCCUPIED;
/*      */             }
/*      */           
/*      */           } else {
/*      */             
/*  598 */             possibleProvinces.add(Integer.valueOf(provinceID));
/*  599 */             (Game.getProvince(provinceID)).aiMoveArmyAtWarScore = warLeaderScore;
/*      */           } 
/*      */         } 
/*      */         
/*  603 */         for (int a = warSides2.size() - 1; a > 0; a--) {
/*  604 */           warSideCivID = ((WarCivilization)warSides2.get(a)).iCivID;
/*      */           
/*  606 */           for (int k = 0; k < Game.getCiv(warSideCivID).getNumOfProvinces(); k++) {
/*  607 */             if (!Game.getProvince(Game.getCiv(warSideCivID).getProvinceID(k)).isOccupied()) {
/*  608 */               possibleProvinces.add(Integer.valueOf(Game.getCiv(warSideCivID).getProvinceID(k)));
/*  609 */               (Game.getProvince(Game.getCiv(warSideCivID).getProvinceID(k))).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_ENEMY_ALLIES_PROVINCES;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public static void addAlliedProvincesFromWars_Defensive(Civilization civ, int civID) {
/*  617 */     for (int i = 0; i < civ.diplomacy.iWarsSize; i++) {
/*  618 */       War war = (War)WarManager.lWars.get(civ.diplomacy.lWars.get(i));
/*      */       
/*  620 */       if (war != null) {
/*      */ 
/*      */ 
/*      */         
/*  624 */         List<WarCivilization> warSides = war.isAggressor(civID) ? war.lAggressors : war.lDefenders;
/*      */         
/*  626 */         for (WarCivilization side : warSides) {
/*  627 */           if (civID != side.iCivID) {
/*      */             int b; int bSize;
/*  629 */             for (b = 0, bSize = (Game.getCiv(side.iCivID)).occupiedProvinces.size(); b < bSize; b++) {
/*  630 */               int occupiedProvinceID = ((Integer)(Game.getCiv(side.iCivID)).occupiedProvinces.get(b)).intValue();
/*  631 */               ProvinceData provinceData = Game.getProvinceData(occupiedProvinceID);
/*      */               
/*  633 */               if (provinceData.getOccupiedByCivID() < 0) {
/*  634 */                 possibleProvinces.add(Integer.valueOf(occupiedProvinceID));
/*  635 */                 (Game.getProvince(occupiedProvinceID)).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_DEFEND_OCCUPIED_BY_REBELS;
/*      */               }
/*  637 */               else if (DiplomacyManager.isAtWar(civID, provinceData.getOccupiedByCivID())) {
/*  638 */                 possibleProvinces.add(Integer.valueOf(occupiedProvinceID));
/*  639 */                 (Game.getProvince(occupiedProvinceID)).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_DEFEND_OCCUPIED_BY_ENEMY_CIV;
/*      */               } 
/*      */             } 
/*      */             
/*  643 */             for (b = 0, bSize = (Game.getCiv(side.iCivID)).underSiege.size(); b < bSize; b++) {
/*  644 */               int underSiegeProvinceID = ((Integer)(Game.getCiv(side.iCivID)).underSiege.get(b)).intValue();
/*      */               
/*  646 */               for (int c = 0; c < Game.getProvince(underSiegeProvinceID).getArmySize(); c++) {
/*  647 */                 if (DiplomacyManager.isAtWar(civID, (Game.getProvince(underSiegeProvinceID).getArmy(c)).civID)) {
/*  648 */                   possibleProvinces.add(Integer.valueOf(underSiegeProvinceID));
/*  649 */                   (Game.getProvince(underSiegeProvinceID)).aiMoveArmyAtWarScore = Game.aiValuesArmies.AT_WAR_MOVE_PROVINCE_DEFEND_ENEMY_ARMY_IN_PROVINCE;
/*      */                   break;
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public static void calculateProvinceScores() {
/*  660 */     for (Iterator<Integer> iterator = possibleProvinces.iterator(); iterator.hasNext(); ) { int provinceID = ((Integer)iterator.next()).intValue();
/*  661 */       Province province = Game.getProvince(provinceID);
/*  662 */       province.aiMoveArmyAtWarScore *= province.fProvinceValue; }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void moveArmiesToProvinces(int civID) {
/*  671 */     for (ArmyDivision army : armies) {
/*  672 */       int toProvinceID = selectBestProvince(civID, selectBestProvince(army.provinceID));
/*      */       
/*  674 */       if (army.provinceID == toProvinceID) {
/*  675 */         SiegeManager.checkForSiege(toProvinceID);
/*      */         
/*      */         continue;
/*      */       } 
/*  679 */       if ((Game.getCiv(civID)).noConnectionMoveUnits.contains(army.provinceID, toProvinceID)) {
/*  680 */         moveArmiesToProvinces_Defend(civID, army);
/*      */         
/*      */         continue;
/*      */       } 
/*  684 */       if (Game.getCiv(civID).newMove(army.provinceID, toProvinceID, army.key, 0, false)) {
/*  685 */         (Game.getProvince(toProvinceID)).aiMoveArmyAtWarScore *= Game.aiValuesArmies.AT_WAR_AFTER_MOVE_SCORE;
/*      */         continue;
/*      */       } 
/*  688 */       MoveUnits_AI moveUnitsAI = new MoveUnits_AI(civID, army.provinceID, toProvinceID);
/*      */       
/*  690 */       if (moveUnitsAI.iRouteSize > 0) {
/*  691 */         List<Integer> accessCivs = new ArrayList<>();
/*      */         
/*  693 */         for (int i = 0; i < moveUnitsAI.iRouteSize; i++) {
/*  694 */           if (!accessCivs.contains(Integer.valueOf(Game.getProvince(((Integer)moveUnitsAI.lRoute.get(i)).intValue()).getCivID()))) {
/*  695 */             accessCivs.add(Integer.valueOf(Game.getProvince(((Integer)moveUnitsAI.lRoute.get(i)).intValue()).getCivID()));
/*      */           }
/*      */         } 
/*      */         
/*  699 */         boolean isPlayerInList = false;
/*      */         int j;
/*  701 */         for (j = accessCivs.size() - 1; j >= 0; j--) {
/*  702 */           if (((Integer)accessCivs.get(j)).intValue() == 0 || ((Integer)accessCivs.get(j)).intValue() == civID || DiplomacyManager.isAtWar(civID, ((Integer)accessCivs.get(j)).intValue()) || DiplomacyManager.isAlly(civID, ((Integer)accessCivs.get(j)).intValue())) {
/*  703 */             accessCivs.remove(j);
/*      */           }
/*  705 */           else if (M_Players.isPlayer(((Integer)accessCivs.get(j)).intValue())) {
/*  706 */             accessCivs.remove(j);
/*  707 */             isPlayerInList = true;
/*      */           } 
/*      */         } 
/*      */         
/*  711 */         if (isPlayerInList) {
/*  712 */           Game.player.addMessage((PMessage)new PMessageDemandMilitaryAccess(civID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*  713 */           (Game.getCiv(civID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST * Game.aiValuesDiplomacy.AI_DEMAND_MILITARY_ACCESS_COST_MODIFIER;
/*      */         } 
/*      */         
/*  716 */         for (j = accessCivs.size() - 1; j >= 0; j--) {
/*  717 */           if (DiplomacyManager.addMilitaryAccess(civID, ((Integer)accessCivs.get(j)).intValue())) {
/*  718 */             (Game.getCiv(civID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST * Game.aiValuesDiplomacy.AI_DEMAND_MILITARY_ACCESS_COST_MODIFIER;
/*      */           }
/*      */         } 
/*      */         
/*  722 */         accessCivs.clear();
/*      */       } 
/*      */       
/*  725 */       (Game.getCiv(civID)).noConnectionMoveUnits.addProvince(army.provinceID, toProvinceID);
/*      */       
/*  727 */       boolean defend = true;
/*      */       
/*  729 */       for (int a = Math.min(Game.aiValuesArmies.AT_WAR_MOVE_ARMY_CANT_REACH_RANDOM_PROVINCES_LIMIT, possibleProvinces.size()) - 1; a >= 0; a--) {
/*  730 */         toProvinceID = selectBestProvince(civID, selectBestProvince_Random(army.provinceID));
/*      */         
/*  732 */         if (army.provinceID == toProvinceID) {
/*  733 */           SiegeManager.checkForSiege(toProvinceID);
/*      */ 
/*      */         
/*      */         }
/*  737 */         else if (!(Game.getCiv(civID)).noConnectionMoveUnits.contains(army.provinceID, toProvinceID)) {
/*      */ 
/*      */ 
/*      */           
/*  741 */           if (Game.getCiv(civID).newMove(army.provinceID, toProvinceID, army.key, 0, false)) {
/*  742 */             (Game.getProvince(toProvinceID)).aiMoveArmyAtWarScore *= Game.aiValuesArmies.AT_WAR_AFTER_MOVE_SCORE;
/*  743 */             defend = false;
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*  748 */       if (defend) {
/*  749 */         moveArmiesToProvinces_Defend(civID, army);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void moveArmiesToProvinces_Defend(int civID, ArmyDivision army) {
/*  756 */     if (!possibleProvincesDefend.isEmpty() && Game.oR.nextInt(100) < Game.aiValuesArmies.AT_WAR_NO_CONNECTIONS_DEFEND_CHANCE) {
/*  757 */       int toProvinceID = selectBestProvince_Defend(army.provinceID);
/*      */       
/*  759 */       if (army.provinceID == toProvinceID) {
/*  760 */         SiegeManager.checkForSiege(toProvinceID);
/*      */       }
/*      */       
/*  763 */       if (Game.getCiv(civID).newMove(army.provinceID, toProvinceID, army.key, 0, false)) {
/*  764 */         (Game.getProvince(toProvinceID)).aiMoveArmyAtWarScore *= Game.aiValuesArmies.AT_WAR_AFTER_MOVE_DEFEND_SCORE;
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static int selectBestProvince(int civID, int provinceID) {
/*  770 */     Province province = Game.getProvince(provinceID);
/*  771 */     ProvinceData provinceData = Game.getProvinceData(provinceID);
/*      */     
/*  773 */     if (province.getFortLevel() > 0 || Game.getProvinceData4(provinceID).isUnderSiege()) {
/*  774 */       return provinceID;
/*      */     }
/*      */     
/*  777 */     int scoreProvinceID = 0;
/*  778 */     int bestProvinceID = provinceID;
/*  779 */     int bestScore = 0;
/*      */     
/*  781 */     boolean isOccupied = province.isOccupied();
/*  782 */     int currentCivID = provinceData.getOccupiedByCivID();
/*      */     
/*  784 */     for (int i = 0; i < province.getNeighboringProvincesSize(); i++) {
/*  785 */       int neighborID = province.getNeighboringProvinces(i);
/*  786 */       Province neighProvince = Game.getProvince(neighborID);
/*  787 */       ProvinceData neighProvinceData = Game.getProvinceData(neighborID);
/*      */ 
/*      */ 
/*      */       
/*  791 */       boolean isValidNeighbor = isOccupied ? ((neighProvinceData.getOccupiedByCivID() == currentCivID)) : ((!neighProvince.isOccupied() && neighProvince.getCivID() == province.getCivID()));
/*      */       
/*  793 */       if (isValidNeighbor) {
/*  794 */         scoreProvinceID++;
/*  795 */         int nScore = 0;
/*      */         
/*  797 */         for (int j = 0; j < neighProvince.getNeighboringProvincesSize(); j++) {
/*  798 */           int neighOfNeighID = neighProvince.getNeighboringProvinces(j);
/*  799 */           Province neighOfNeighProvince = Game.getProvince(neighOfNeighID);
/*      */ 
/*      */           
/*  802 */           boolean isValidNeighOfNeigh = isOccupied ? ((Game.getProvinceData(neighOfNeighID).getOccupiedByCivID() == currentCivID)) : ((!neighOfNeighProvince.isOccupied() && neighOfNeighProvince.getCivID() == province.getCivID()));
/*      */           
/*  804 */           if (isValidNeighOfNeigh) {
/*  805 */             nScore++;
/*      */           }
/*      */         } 
/*      */         
/*  809 */         if (nScore > bestScore) {
/*  810 */           bestScore = nScore;
/*  811 */           bestProvinceID = neighborID;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  816 */     if (scoreProvinceID >= bestScore) {
/*  817 */       return provinceID;
/*      */     }
/*      */     
/*  820 */     return bestProvinceID;
/*      */   }
/*      */   
/*      */   public static int selectBestProvince(int fromProvinceID) {
/*  824 */     for (int i = possibleProvinces.size() - 1; i >= 0; i--) {
/*  825 */       (Game.getProvince(((Integer)possibleProvinces.get(i)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy = (Game.getProvince(((Integer)possibleProvinces.get(i)).intValue())).aiMoveArmyAtWarScore * (1.0F - Game.getManhattanDistance_PercOfMax(fromProvinceID, ((Integer)possibleProvinces.get(i)).intValue()));
/*      */     }
/*  827 */     (Game.getProvince(fromProvinceID)).aiMoveArmyAtWarScore_DistanceFromArmy = -999999.0F;
/*      */     
/*  829 */     if (Game.oR.nextInt(100) < Game.aiValuesArmies.AT_WAR_MOVE_ARMY_CHOOSE_BEST_PROVINCE_CHANCE) {
/*  830 */       int bestID = 0;
/*      */       
/*  832 */       for (int j = possibleProvinces.size() - 1; j > 0; j--) {
/*  833 */         if ((Game.getProvince(((Integer)possibleProvinces.get(j)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy > (Game.getProvince(((Integer)possibleProvinces.get(bestID)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy) {
/*  834 */           bestID = j;
/*      */         }
/*      */       } 
/*      */       
/*  838 */       return ((Integer)possibleProvinces.get(bestID)).intValue();
/*      */     } 
/*      */     
/*  841 */     List<Integer> bestToChooseFrom = new ArrayList<>();
/*      */     
/*  843 */     for (int b = 0, bLimit = Math.min(possibleProvinces.size(), Game.aiValuesArmies.AT_WAR_MOVE_ARMY_BEST_PROVINCES_LIMIT + Game.getProvince(fromProvinceID).getArmySize()); b < bLimit; b++) {
/*  844 */       int bestID = 0;
/*      */       
/*  846 */       for (int j = possibleProvinces.size() - 1; j > 0; j--) {
/*  847 */         if ((Game.getProvince(((Integer)possibleProvinces.get(j)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy > (Game.getProvince(((Integer)possibleProvinces.get(bestID)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy) {
/*  848 */           bestID = j;
/*      */         }
/*      */       } 
/*      */       
/*  852 */       if ((Game.getProvince(((Integer)possibleProvinces.get(bestID)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy == -999999.0F) {
/*      */         break;
/*      */       }
/*      */       
/*  856 */       bestToChooseFrom.add(possibleProvinces.get(bestID));
/*  857 */       (Game.getProvince(((Integer)possibleProvinces.get(bestID)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy = -999999.0F;
/*      */     } 
/*      */ 
/*      */     
/*  861 */     if (bestToChooseFrom.isEmpty()) {
/*  862 */       return fromProvinceID;
/*      */     }
/*      */     
/*  865 */     return ((Integer)bestToChooseFrom.get(Game.oR.nextInt(bestToChooseFrom.size()))).intValue();
/*      */   }
/*      */   
/*      */   public static int selectBestProvince_Random(int fromProvinceID) {
/*  869 */     return ((Integer)possibleProvinces.get(Game.oR.nextInt(possibleProvinces.size()))).intValue();
/*      */   }
/*      */   
/*      */   public static int selectBestProvince_Defend(int fromProvinceID) {
/*  873 */     for (int i = possibleProvincesDefend.size() - 1; i >= 0; i--) {
/*  874 */       Province province = Game.getProvince(((Integer)possibleProvincesDefend.get(i)).intValue());
/*  875 */       province.aiMoveArmyAtWarScore_DistanceFromArmy = province.fProvinceValue * province.aiMoveArmyAtWarScore * (1.0F - Game.getManhattanDistance_PercOfMax(fromProvinceID, ((Integer)possibleProvincesDefend.get(i)).intValue()));
/*      */     } 
/*  877 */     (Game.getProvince(fromProvinceID)).aiMoveArmyAtWarScore_DistanceFromArmy = -999999.0F;
/*      */     
/*  879 */     int bestID = 0;
/*      */     
/*  881 */     for (int j = possibleProvincesDefend.size() - 1; j > 0; j--) {
/*  882 */       if ((Game.getProvince(((Integer)possibleProvincesDefend.get(j)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy > (Game.getProvince(((Integer)possibleProvincesDefend.get(bestID)).intValue())).aiMoveArmyAtWarScore_DistanceFromArmy) {
/*  883 */         bestID = j;
/*      */       }
/*      */     } 
/*      */     
/*  887 */     return ((Integer)possibleProvincesDefend.get(bestID)).intValue();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void moveArmiesLowMoraleManpower(int civID) {
/*      */     try {
/*  894 */       for (int i = armiesLowMoraleManpower.size() - 1; i >= 0; i--) {
/*  895 */         if (Game.getProvince(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID).getCivID() != civID) {
/*  896 */           int rand = Game.oR.nextInt(100);
/*      */           
/*  898 */           if (rand >= Game.aiValuesArmies.AT_WAR_DEFEND_IN_ENEMY_TERRITORY_DO_NOTHING)
/*      */           {
/*      */             
/*  901 */             if (rand < Game.aiValuesArmies.AT_WAR_DEFEND_IN_ENEMY_TERRITORY_MOVE_TO_CLOSEST_PROVINCE) {
/*  902 */               int bestProvinceID = Game.getCiv(civID).getCapitalProvinceID();
/*  903 */               float bestDistance = Game.getDistanceFromProvinceToProvince(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID, bestProvinceID);
/*      */ 
/*      */               
/*  906 */               for (int a = 0; a < Game.getCiv(civID).getNumOfProvinces(); a++) {
/*  907 */                 float tDistance = Game.getDistanceFromProvinceToProvince(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID, Game.getCiv(civID).getProvinceID(a));
/*      */                 
/*  909 */                 if (tDistance < bestDistance) {
/*  910 */                   bestProvinceID = Game.getCiv(civID).getProvinceID(a);
/*  911 */                   bestDistance = tDistance;
/*      */                 } 
/*      */               } 
/*      */               
/*  915 */               Game.getCiv(civID).newMove(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID, bestProvinceID, ((ArmyDivision)armiesLowMoraleManpower.get(i)).key, 0, false);
/*      */             }
/*  917 */             else if (rand < Game.aiValuesArmies.AT_WAR_DEFEND_IN_ENEMY_TERRITORY_MOVE_TO_CAPITAL) {
/*  918 */               Game.getCiv(civID).newMove(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID, Game.getCiv(civID).getCapitalProvinceID(), ((ArmyDivision)armiesLowMoraleManpower.get(i)).key, 0, false);
/*      */             } else {
/*      */               
/*  921 */               Game.getCiv(civID).newMove(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID, Game.getCiv(civID).getProvinceID(Game.oR.nextInt(Game.getCiv(civID).getNumOfProvinces())), ((ArmyDivision)armiesLowMoraleManpower.get(i)).key, 0, false);
/*      */             } 
/*      */           }
/*      */         } else {
/*  925 */           int rand = Game.oR.nextInt(100);
/*      */           
/*  927 */           if (rand < Game.aiValuesArmies.AT_WAR_DEFEND_IN_OWN_TERRITORY_MOVE_TO_NEIGHBORING_PROVINCE) {
/*  928 */             Province province = Game.getProvince(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID);
/*  929 */             List<Integer> possibleToMove = new ArrayList<>();
/*      */             
/*  931 */             for (int a = 0; a < province.getNeighboringProvincesSize(); a++) {
/*  932 */               if (Game.getProvince(province.getNeighboringProvinces(a)).getCivID() == civID && 
/*  933 */                 !Game.getProvince(province.getNeighboringProvinces(a)).isEnemyArmyInProvince(civID)) {
/*  934 */                 possibleToMove.add(Integer.valueOf(province.getNeighboringProvinces(a)));
/*      */               }
/*      */             } 
/*      */ 
/*      */             
/*  939 */             if (!possibleToMove.isEmpty()) {
/*  940 */               Game.getCiv(civID).newMove(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID, ((Integer)possibleToMove.get(Game.oR.nextInt(possibleToMove.size()))).intValue(), ((ArmyDivision)armiesLowMoraleManpower.get(i)).key, 0, false);
/*      */             }
/*      */             
/*  943 */             possibleToMove.clear();
/*      */           }
/*  945 */           else if (rand < Game.aiValuesArmies.AT_WAR_DEFEND_IN_OWN_TERRITORY_MOVE_TO_CAPITAL) {
/*  946 */             Game.getCiv(civID).newMove(((ArmyDivision)armiesLowMoraleManpower.get(i)).provinceID, Game.getCiv(civID).getCapitalProvinceID(), ((ArmyDivision)armiesLowMoraleManpower.get(i)).key, 0, false);
/*      */           } 
/*      */         } 
/*      */       } 
/*  950 */     } catch (Exception ex) {
/*  951 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void mergeArmy(int civID, int provinceID, String armyKey) {
/*      */     try {
/*  959 */       if ((Game.getCiv(civID)).aiMerge.isArmyMerging_Just(civID, armyKey)) {
/*      */         return;
/*      */       }
/*      */       
/*  963 */       for (int i = 0; i < Game.getProvince(provinceID).getArmySize(); i++) {
/*  964 */         if ((Game.getProvince(provinceID).getArmy(i)).civID == civID && 
/*  965 */           !(Game.getProvince(provinceID).getArmy(i)).key.equals(armyKey)) {
/*  966 */           List<String> toMerge = new ArrayList<>();
/*      */           
/*  968 */           toMerge.add((Game.getProvince(provinceID).getArmy(i)).key);
/*  969 */           toMerge.add(armyKey);
/*      */           
/*  971 */           Game.getProvince(provinceID).mergeUnits(toMerge);
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*      */       
/*  977 */       int bestID = -1;
/*  978 */       float bestDistance = 999999.0F;
/*      */ 
/*      */       
/*  981 */       for (int j = 0; j < (Game.getCiv(civID)).iArmyPositionSize; j++) {
/*  982 */         if (Game.getCiv(civID).getArmyPosition(j) != provinceID) {
/*  983 */           float tDistance = Game.getDistanceFromProvinceToProvince(provinceID, Game.getCiv(civID).getArmyPosition(j));
/*      */           
/*  985 */           if (tDistance < bestDistance) {
/*  986 */             ArmyDivision armyDivision = Game.getProvince(Game.getCiv(civID).getArmyPosition(j)).getArmy(Game.getCiv(civID).getArmyPositionKey(j));
/*      */             
/*  988 */             if (armyDivision != null && !armyDivision.inMovement) {
/*  989 */               bestID = j;
/*  990 */               bestDistance = tDistance;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  996 */       if (bestID >= 0) {
/*  997 */         if (Game.getCiv(civID).newMove(provinceID, Game.getCiv(civID).getArmyPosition(bestID), armyKey, 0, false)) {
/*  998 */           (Game.getCiv(civID)).aiMerge.addMerge(Game.getCiv(civID).getArmyPosition(bestID), Game.getCiv(civID).getArmyPositionKey(bestID));
/*  999 */           (Game.getCiv(civID)).aiMerge.addMerge(Game.getCiv(civID).getArmyPosition(bestID), armyKey);
/*      */         } 
/*      */       } else {
/*      */         
/* 1003 */         Game.getCiv(civID).newMove(provinceID, Game.getCiv(civID).getCapitalProvinceID(), armyKey, 0, false);
/*      */       } 
/* 1005 */     } catch (Exception ex) {
/* 1006 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void mergeArmy_InProvince(int civID, int provinceID, String armyKey) {
/*      */     try {
/* 1016 */       int largestArmyID = -1;
/*      */ 
/*      */       
/* 1019 */       for (int i = 0; i < Game.getProvince(provinceID).getArmySize(); i++) {
/* 1020 */         if ((Game.getProvince(provinceID).getArmy(i)).civID == civID && 
/* 1021 */           !(Game.getProvince(provinceID).getArmy(i)).key.equals(armyKey)) {
/* 1022 */           if (largestArmyID < 0) {
/* 1023 */             largestArmyID = i;
/*      */           }
/* 1025 */           else if ((Game.getProvince(provinceID).getArmy(i)).iArmyRegimentSize > (Game.getProvince(provinceID).getArmy(largestArmyID)).iArmyRegimentSize) {
/* 1026 */             largestArmyID = i;
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1033 */       if (largestArmyID >= 0) {
/* 1034 */         List<String> toMerge = new ArrayList<>();
/*      */         
/* 1036 */         toMerge.add((Game.getProvince(provinceID).getArmy(largestArmyID)).key);
/* 1037 */         toMerge.add(armyKey);
/*      */         
/* 1039 */         Game.getProvince(provinceID).mergeUnits(toMerge);
/*      */       } 
/* 1041 */     } catch (Exception ex) {
/* 1042 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_MoveAtWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */