/*      */ package aoc.kingdoms.lukasz.jakowski.GameThreads;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_BattleEnd;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Laws.AI_Laws;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Technology.AI_SelectTechnology;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Merge;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy_AI;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleStart;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_AdvantageUnlock;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Research;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_Alliance;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Guarantee;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Rivals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SendInsult;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_AI;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Moved;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuilding;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_ConvertReligion;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_CreateCore;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_GrowthRate;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_IncreaseManpower;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Infrastructure;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Invest;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_TaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Wonder;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameStateTurn;
/*      */ import aoc.kingdoms.lukasz.map.CoalitionManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.LibertyDesireManager;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopDate;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.concurrent.ConcurrentLinkedDeque;
/*      */ 
/*      */ public class GameThread
/*      */   extends Thread {
/*      */   public boolean running = true;
/*   67 */   public ConcurrentLinkedDeque<Integer> civsUpdateLegacyPerMonth = new ConcurrentLinkedDeque<>();
/*   68 */   public ConcurrentLinkedDeque<Integer> civsUpdateResearchPerMonth = new ConcurrentLinkedDeque<>();
/*   69 */   public ConcurrentLinkedDeque<Integer> civsUpdateLoans = new ConcurrentLinkedDeque<>();
/*   70 */   public ConcurrentLinkedDeque<Integer> civsUpdateArmyMaintenance = new ConcurrentLinkedDeque<>();
/*   71 */   public ConcurrentLinkedDeque<Integer> civsUpdateTotalIncomePerMonth = new ConcurrentLinkedDeque<>();
/*      */ 
/*      */ 
/*      */   
/*   75 */   public ConcurrentLinkedDeque<Game.SimpleTask> aiTask = new ConcurrentLinkedDeque<>();
/*      */   
/*      */   public final void updateAI_SimpleTask() {
/*      */     try {
/*   79 */       for (int i = this.aiTask.size() - 1; i >= 0; i--) {
/*      */         try {
/*   81 */           ((Game.SimpleTask)this.aiTask.remove()).update();
/*   82 */         } catch (Exception ex) {
/*   83 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*   86 */     } catch (Exception ex) {
/*   87 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addAI_SimpleTask(Game.SimpleTask nSimpleTask) {
/*   92 */     if (this.aiTask.contains(nSimpleTask)) {
/*      */       return;
/*      */     }
/*      */     
/*   96 */     this.aiTask.add(nSimpleTask);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearData() {
/*  102 */     this.civsUpdateLegacyPerMonth.clear();
/*  103 */     this.civsUpdateResearchPerMonth.clear();
/*  104 */     this.civsUpdateLoans.clear();
/*  105 */     this.civsUpdateArmyMaintenance.clear();
/*  106 */     this.civsUpdateTotalIncomePerMonth.clear();
/*  107 */     this.aiTask.clear();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean play = false;
/*      */   
/*  113 */   public int playSpeed = 3;
/*  114 */   public int playMaxSpeed = 5;
/*      */   
/*  116 */   public int playSpeedTIME = 100;
/*      */   
/*      */   public final int getPlaySpeed() {
/*  119 */     switch (this.playSpeed)
/*      */     { case 1:
/*  121 */         this.playSpeedTIME = GameValues.gameSpeed.GAME_SPEED_1;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  142 */         return this.playSpeedTIME;case 2: this.playSpeedTIME = GameValues.gameSpeed.GAME_SPEED_2; return this.playSpeedTIME;case 3: this.playSpeedTIME = GameValues.gameSpeed.GAME_SPEED_3; return this.playSpeedTIME;case 4: this.playSpeedTIME = GameValues.gameSpeed.GAME_SPEED_4; return this.playSpeedTIME; }  if (Game.SPECTATOR_MODE) { this.playSpeedTIME = GameValues.gameSpeed.GAME_SPEED_SPECTATOR_MODE; } else { this.playSpeedTIME = GameValues.gameSpeed.GAME_SPEED_5; }  return this.playSpeedTIME;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateNewMonth() {
/*  148 */     if (Game_Calendar.TURN_ID % 31 == 0) {
/*      */       try {
/*  150 */         WarManager.updateWars_TickingWarScore();
/*  151 */       } catch (Exception ex) {
/*  152 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/*  155 */       Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("buildCivilizationRanking")
/*      */           {
/*      */             public void update() {
/*      */               try {
/*  159 */                 CivilizationRanking.buildCivilizationRanking();
/*  160 */               } catch (Exception ex) {
/*  161 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             }
/*      */           });
/*      */       
/*  166 */       Game.player.playerStats2.updateData();
/*  167 */       Game.player.playerStats3.updateData();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateNewYear() {
/*  172 */     if (Game_Calendar.TURN_ID % 365 == 0) {
/*  173 */       M_GameState.updateGameState();
/*      */       
/*  175 */       Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("buildProsperity_AverageEconomy")
/*      */           {
/*      */             public void update() {
/*  178 */               Game.buildProsperity_AverageEconomy();
/*      */             }
/*      */           });
/*      */       
/*  182 */       Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("updateWorldResourcesProduced_NewYear")
/*      */           {
/*      */             public void update() {
/*      */               try {
/*  186 */                 ResourcesManager.updateWorldResourcesProduced_NewYear();
/*  187 */                 ResourcesManager.updateUniqueCivsGoods();
/*  188 */               } catch (Exception ex) {
/*  189 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             }
/*      */           });
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void checkGameOver() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  204 */   public static long calculationsTime = 0L;
/*      */   
/*      */   public void updateMinimap() {
/*  207 */     if (Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_MINIMAP == 0) {
/*  208 */       Game.mapBG.requestToDisposeMinimap = true;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public final void autoSaveData() {
/*  214 */     if (Game_Calendar.TURN_ID % GameValues.value.AUTO_SAVE_STATS_DAYS == 2) {
/*  215 */       Game.addSimpleTask(new Game.SimpleTask("saveStats")
/*      */           {
/*      */             public void update() {
/*  218 */               Game.stats.saveStats();
/*      */             }
/*      */           });
/*      */     }
/*      */   }
/*      */   
/*      */   public void run() {
/*  225 */     while (this.running) {
/*      */       try {
/*  227 */         calculationsTime = System.currentTimeMillis();
/*      */         
/*  229 */         if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*      */           try {
/*  231 */             if (this.play || (Game_Calendar.TURN_ID_HOST > Game_Calendar.TURN_ID && !SteamMultiManager.isHost()))
/*      */             {
/*  233 */               if (Game_Calendar.TURN_ID_HOST <= Game_Calendar.TURN_ID && !SteamMultiManager.isHost() && (Game_Calendar.TURN_ID_HOST <= Game_Calendar.TURN_ID || !M_GameState.allChannelsRead())) {
/*      */ 
/*      */                 
/*      */                 try {
/*      */ 
/*      */ 
/*      */                   
/*  240 */                   Thread.sleep(10L);
/*  241 */                 } catch (InterruptedException interruptedException) {}
/*      */ 
/*      */ 
/*      */               
/*      */               }
/*  246 */               else if (M_GameStateTurn.allPlayersInSameTurn() || !SteamMultiManager.isHost()) {
/*      */                 try {
/*  248 */                   if (!SteamMultiManager.isHost()) {
/*  249 */                     M_MoveUnits_Command_2.readMoveUnitsCommands_All_List();
/*      */                     
/*  251 */                     M_BattleStart.readCommands_All_List();
/*      */                   } 
/*      */                   
/*  254 */                   updateMoveUnits();
/*  255 */                   updateMoveUnits_Rebels();
/*      */                   
/*  257 */                   updateArmyMorale_Reinforce();
/*      */                   
/*  259 */                   updateRecruitArmy();
/*  260 */                   updateSieges();
/*  261 */                   updateBattles();
/*      */                   
/*  263 */                   checkGameOver();
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  268 */                   Game_Calendar.TURN_ID_HOST = ++Game_Calendar.TURN_ID;
/*  269 */                   Game.stats.civStats.tr++;
/*      */ 
/*      */ 
/*      */                   
/*  273 */                   Game_Calendar.nextDays(Game.gameAges.getAge_TurnDays(Game_Calendar.CURRENT_AGEID));
/*      */                   
/*  275 */                   updateMinimap();
/*      */                   
/*  277 */                   updateNewMonth();
/*  278 */                   updateNewYear();
/*      */                   
/*  280 */                   updateAutoAssimilation();
/*  281 */                   updatePopulation();
/*      */                   
/*  283 */                   ResourcesManager.updatePriceChanges();
/*      */                   
/*  285 */                   updateLoans();
/*      */                   
/*  287 */                   updateResearchPerMonth();
/*  288 */                   updateLegacyPerMonth();
/*  289 */                   updateArmyMaintenance();
/*  290 */                   updateTotalIncomePerMonth();
/*      */                   
/*  292 */                   updateGold_Manpower_Legacy_Diplomacy();
/*      */                   
/*  294 */                   updateResearch();
/*      */                   
/*  296 */                   if (SteamMultiManager.isHost()) {
/*  297 */                     updateAI_SimpleTask();
/*      */                     
/*  299 */                     CoalitionManager.updateCreateCoalition();
/*      */                     
/*  301 */                     Game.aiManager.updateAll();
/*      */                     
/*  303 */                     Game.revolutionManager.update();
/*      */                   } 
/*      */                   
/*  306 */                   updateAggressiveExpansion();
/*  307 */                   updateWarWeariness();
/*      */                   
/*  309 */                   if (SteamMultiManager.isHost()) {
/*  310 */                     updateWars_Peace();
/*  311 */                     updateWars_WhitePeace();
/*      */                   } 
/*      */                   
/*  314 */                   LibertyDesireManager.updateLibertyDesire();
/*      */                   
/*  316 */                   updateCivilizationBonuses();
/*      */ 
/*      */                   
/*  319 */                   updateCivs_Laws();
/*      */                   
/*  321 */                   updateRelations();
/*      */                   
/*  323 */                   returnOccupiedProvinces_NotAtWar();
/*      */                 
/*      */                 }
/*  326 */                 catch (Exception ex) {
/*  327 */                   CFG.exceptionStack(ex);
/*      */                 } 
/*      */                 
/*      */                 try {
/*  331 */                   if (SteamMultiManager.isHost()) {
/*  332 */                     M_Invest.serializeCommand_All();
/*  333 */                     M_TaxEfficiency.serializeCommand_All();
/*  334 */                     M_IncreaseManpower.serializeCommand_All();
/*  335 */                     M_GrowthRate.serializeCommand_All();
/*  336 */                     M_Infrastructure.serializeCommand_All();
/*      */                     
/*  338 */                     M_ConvertReligion.serializeCommand_All();
/*  339 */                     M_CreateCore.serializeCommand_All();
/*      */                     
/*  341 */                     M_BuildBuilding.serializeCommand_All();
/*      */                     
/*  343 */                     M_Wonder.serializeCommand_All();
/*      */                     
/*  345 */                     M_Advisor.serializeAdvisors_All();
/*      */                     
/*  347 */                     M_MoveUnits_Moved.serializeMovedArmiesCommands_All();
/*      */                     
/*  349 */                     M_Army_Merge.serializeCommands_All();
/*      */                     
/*  351 */                     M_ArmyRecruit.serializeCommands_All();
/*      */                     
/*  353 */                     M_CreateNewArmy_AI.serializeCommands_All();
/*      */                     
/*  355 */                     M_Rivals.serializeCommand_All();
/*  356 */                     M_Alliance.serializeCommand_All();
/*  357 */                     M_DefensivePact.serializeCommand_All();
/*  358 */                     M_NonAggressionPact.serializeCommand_All();
/*  359 */                     M_Guarantee.serializeCommand_All();
/*  360 */                     M_OfferMilitaryAccess.serializeCommand_All();
/*      */                     
/*  362 */                     M_ImproveRelations.serializeCommand_All();
/*  363 */                     M_DamageRelations.serializeCommand_All();
/*      */                     
/*  365 */                     M_SendInsult.serializeCommand_All();
/*      */                     
/*  367 */                     M_Research.serializeCommand_All();
/*      */                     
/*  369 */                     M_AdvantageUnlock.serializeCommand_All();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*  371 */                     M_General_Recruit_AI.serializeCommands_All();
/*      */                     
/*  373 */                     M_MoveUnits_Command_2.serializeMoveUnitsCommands_All();
/*      */                     
/*  375 */                     M_BattleStart.serializeCommands_All();
/*      */ 
/*      */ 
/*      */                     
/*  379 */                     M_GameStateTurn.sendCommandToPlayers();
/*  380 */                     M_GameState.serializeChannelsTurnID();
/*      */                   
/*      */                   }
/*      */                   else {
/*      */                     
/*  385 */                     M_GameStateTurn.updateToHost_InTurnID();
/*      */                   } 
/*  387 */                 } catch (Exception ex) {
/*  388 */                   CFG.exceptionStack(ex);
/*      */                 }
/*      */               
/*      */               } 
/*      */             }
/*  393 */           } catch (Exception ex) {
/*  394 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         }
/*      */         
/*      */         try {
/*  399 */           Thread.sleep(Math.max(GameValues.gameSpeed.MIN_THREAD_SLEEP, getPlaySpeed() - (System.currentTimeMillis() - calculationsTime)));
/*  400 */         } catch (InterruptedException interruptedException) {}
/*      */       
/*      */       }
/*  403 */       catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateRecruitArmy() {
/*      */     try {
/*  413 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/*  414 */         for (int j = Game.getCiv(i).getArmyRecruitSize() - 1; j >= 0; j--) {
/*  415 */           Game.getCiv(i).updateRecruitArmy(j, 0);
/*      */         }
/*      */       } 
/*  418 */     } catch (Exception ex) {
/*  419 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateMoveUnits_Multi(M_MoveUnits_Moved.MovedArmy movedArmy) {
/*  426 */     int i = movedArmy.civID;
/*      */     
/*  428 */     ArmyDivision armyDivision = null;
/*      */     
/*      */     try {
/*  431 */       armyDivision = Game.getProvince(movedArmy.fromProvinceID).getArmy(movedArmy.key);
/*      */       
/*  433 */       if (armyDivision != null) {
/*  434 */         armyDivision.provinceID = movedArmy.toProvinceID;
/*      */         
/*  436 */         armyDivision.iShiftX_Scaled = 0;
/*  437 */         armyDivision.iShiftY_Scaled = 0;
/*      */         
/*  439 */         Game.getProvince(movedArmy.fromProvinceID).removeArmy(movedArmy.key);
/*  440 */         Game.getProvince(movedArmy.toProvinceID).addArmy(armyDivision);
/*      */         
/*  442 */         (Game.getCiv(armyDivision.civID)).aiMerge.checkMerge(movedArmy.toProvinceID, armyDivision.key);
/*      */         
/*  444 */         Game.updateActiveArmy_MoveUnits(movedArmy.key, movedArmy.fromProvinceID, movedArmy.toProvinceID);
/*      */       } else {
/*      */         
/*  447 */         CFG.LOG("GameThread, updateMoveUnits_Multi: ARMY NOT FOUND: " + Game.getCiv(movedArmy.civID).getCivName() + ", FromProvinceID: " + Game.getProvince(movedArmy.fromProvinceID).getProvinceName() + ", ToProvinceID: " + Game.getProvince(movedArmy.toProvinceID).getProvinceName() + ", KEY: " + movedArmy.key);
/*      */       } 
/*  449 */     } catch (Exception ex) {
/*  450 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  454 */       for (int j = 0; j < Game.getCiv(i).getMoveUnitsSize(); j++) {
/*  455 */         if ((Game.getCiv(i).getMoveUnits(j)).key.equals(movedArmy.key)) {
/*  456 */           MoveUnits moveUnits = Game.getCiv(i).getMoveUnits(j);
/*      */           
/*  458 */           if ((Game.getCiv(i)).isPlayerAlly) {
/*      */             
/*  460 */             Game.player.fog.updateFogOfWar_All(movedArmy.fromProvinceID);
/*  461 */             Game.player.fog.updateFogOfWar_All(movedArmy.toProvinceID);
/*      */           } 
/*      */           
/*  464 */           if (moveUnits.iRouteSize <= 2) {
/*      */             
/*  466 */             if (armyDivision != null) {
/*  467 */               armyDivision.setInMovement(false);
/*      */             }
/*      */             
/*  470 */             int inProvinceID = movedArmy.toProvinceID;
/*      */             
/*  472 */             if (M_Players.isPlayer(i)) {
/*  473 */               Game.getCiv(i).removeMove(j);
/*  474 */               j--;
/*      */               
/*      */               try {
/*  477 */                 if (armyDivision != null && Game.getProvince(armyDivision.provinceID).isOccupied()) {
/*  478 */                   Game.getProvince(armyDivision.provinceID).invasionMoveArmies();
/*      */                 }
/*  480 */               } catch (Exception ex) {
/*  481 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             } else {
/*      */               
/*  485 */               (Game.getCiv(i)).aiMerge.checkMerge(moveUnits.getToProvinceID(), moveUnits.key);
/*  486 */               Game.getCiv(i).removeMove(j);
/*  487 */               j--;
/*      */             } 
/*      */             
/*  490 */             SiegeManager.checkForSiege(inProvinceID);
/*      */           }
/*      */           else {
/*      */             
/*  494 */             if (armyDivision != null) {
/*  495 */               armyDivision.setInMovement(true);
/*      */             }
/*      */             
/*  498 */             moveUnits.updateToNextProvince(i);
/*  499 */             moveUnits.doneMovementProgressWidth = 0.0F;
/*  500 */             moveUnits.currentMovementProgressWidth = Math.max(0.0F, moveUnits.fSpeed * (((Terrain)Game.terrainManager.terrains.get(Game.getProvince(moveUnits.getToProvinceID()).getTerrainID())).MovementSpeed + (Game.getProvince(moveUnits.getFromProvinceID())).provBonuses.ArmyMovementSpeed + Game.getProvince(moveUnits.getFromProvinceID()).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_ARMY_MOVEMENT_PER_LVL) + moveUnits.movementProgressOverWidth);
/*  501 */             moveUnits.movementProgressOverWidth = 0.0F;
/*      */             
/*      */             try {
/*  504 */               if (moveUnits.currentMovementProgressWidth > ((Integer)moveUnits.iWidth.get(0)).intValue()) {
/*  505 */                 moveUnits.movementProgressOverWidth = Math.max(0.0F, moveUnits.currentMovementProgressWidth - ((Integer)moveUnits.iWidth.get(0)).intValue());
/*  506 */                 moveUnits.currentMovementProgressWidth = ((Integer)moveUnits.iWidth.get(0)).intValue();
/*      */               } 
/*  508 */             } catch (Exception exr) {
/*  509 */               CFG.exceptionStack(exr);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*  514 */     } catch (Exception ex) {
/*  515 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  518 */     Game.getProvince(movedArmy.toProvinceID).updateDrawArmy();
/*  519 */     Game.getProvince(movedArmy.toProvinceID).updateArmyPosY();
/*      */   }
/*      */   
/*      */   private final void updateMoveUnits() {
/*      */     try {
/*  524 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/*      */         try {
/*  526 */           for (int j = 0; j < Game.getCiv(i).getMoveUnitsSize(); j++) {
/*      */             try {
/*  528 */               MoveUnits moveUnits = Game.getCiv(i).getMoveUnits(j);
/*      */               
/*  530 */               if (!moveUnits.inBattle && moveUnits.turnID < Game_Calendar.TURN_ID) {
/*  531 */                 moveUnits.fCurrentMovingPercentage = 0.0F;
/*  532 */                 moveUnits.doneMovementProgressWidth = moveUnits.currentMovementProgressWidth;
/*  533 */                 moveUnits.currentMovementProgressWidth += moveUnits.fSpeed * (((Terrain)Game.terrainManager.terrains.get(Game.getProvince(moveUnits.getToProvinceID()).getTerrainID())).MovementSpeed + (Game.getProvince(moveUnits.getFromProvinceID())).provBonuses.ArmyMovementSpeed + Game.getProvince(moveUnits.getFromProvinceID()).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_ARMY_MOVEMENT_PER_LVL);
/*      */                 
/*  535 */                 if (moveUnits.currentMovementProgressWidth > ((Integer)moveUnits.iWidth.get(0)).intValue()) {
/*  536 */                   moveUnits.movementProgressOverWidth = moveUnits.currentMovementProgressWidth - ((Integer)moveUnits.iWidth.get(0)).intValue();
/*  537 */                   moveUnits.currentMovementProgressWidth = ((Integer)moveUnits.iWidth.get(0)).intValue();
/*      */                 } 
/*      */                 
/*  540 */                 moveUnits.updateLittleAnimationMovingArmy();
/*      */                 
/*  542 */                 if (moveUnits.currentMovementProgressWidth >= ((Integer)moveUnits.iWidth.get(0)).intValue()) {
/*  543 */                   ArmyDivision armyDivision = Game.getProvince(moveUnits.getFromProvinceID()).getArmy(moveUnits.key);
/*      */                   
/*  545 */                   if (armyDivision != null) {
/*  546 */                     armyDivision.iShiftX_Scaled = 0;
/*  547 */                     armyDivision.iShiftY_Scaled = 0;
/*      */                     
/*  549 */                     if (SteamMultiManager.isHost()) {
/*  550 */                       M_MoveUnits_Moved.movedArmies.add(new M_MoveUnits_Moved.MovedArmy(i, moveUnits.key, moveUnits.getFromProvinceID(), moveUnits.getToProvinceID()));
/*      */                       
/*  552 */                       armyDivision.provinceID = moveUnits.getToProvinceID();
/*  553 */                       armyDivision.setInMovement((moveUnits.iRouteSize > 2));
/*      */                       
/*  555 */                       Game.getProvince(moveUnits.getFromProvinceID()).removeArmy(moveUnits.key);
/*  556 */                       Game.getProvince(moveUnits.getToProvinceID()).addArmy(armyDivision);
/*      */                       
/*  558 */                       Game.updateActiveArmy_MoveUnits(moveUnits.key, moveUnits.getFromProvinceID(), moveUnits.getToProvinceID());
/*      */                       
/*  560 */                       if ((Game.getCiv(i)).isPlayerAlly) {
/*      */                         
/*  562 */                         Game.player.fog.updateFogOfWar_All(moveUnits.getFromProvinceID());
/*  563 */                         Game.player.fog.updateFogOfWar_All(moveUnits.getToProvinceID());
/*      */                       } 
/*      */                       
/*  566 */                       if (moveUnits.iRouteSize <= 2) {
/*      */                         
/*  568 */                         armyDivision.setInMovement(false);
/*      */                         
/*  570 */                         int inProvinceID = moveUnits.getToProvinceID();
/*      */                         
/*  572 */                         if (M_Players.isPlayer(i)) {
/*  573 */                           Game.getCiv(i).removeMove(j);
/*  574 */                           j--;
/*      */                           
/*      */                           try {
/*  577 */                             if (Game.getProvince(armyDivision.provinceID).isOccupied()) {
/*  578 */                               Game.getProvince(armyDivision.provinceID).invasionMoveArmies();
/*      */                             }
/*  580 */                           } catch (Exception ex) {
/*  581 */                             CFG.exceptionStack(ex);
/*      */                           } 
/*      */                         } else {
/*      */                           
/*  585 */                           (Game.getCiv(i)).aiMerge.checkMerge(moveUnits.getToProvinceID(), moveUnits.key);
/*  586 */                           Game.getCiv(i).removeMove(j);
/*  587 */                           j--;
/*      */                         } 
/*      */                         
/*  590 */                         SiegeManager.checkForSiege(inProvinceID);
/*      */                       }
/*      */                       else {
/*      */                         
/*  594 */                         armyDivision.setInMovement(true);
/*      */                         
/*  596 */                         moveUnits.updateToNextProvince(i);
/*  597 */                         moveUnits.doneMovementProgressWidth = 0.0F;
/*  598 */                         moveUnits.currentMovementProgressWidth = Math.max(0.0F, moveUnits.fSpeed * (((Terrain)Game.terrainManager.terrains.get(Game.getProvince(moveUnits.getToProvinceID()).getTerrainID())).MovementSpeed + (Game.getProvince(moveUnits.getFromProvinceID())).provBonuses.ArmyMovementSpeed + Game.getProvince(moveUnits.getFromProvinceID()).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_ARMY_MOVEMENT_PER_LVL) + moveUnits.movementProgressOverWidth);
/*  599 */                         moveUnits.movementProgressOverWidth = 0.0F;
/*      */                         
/*      */                         try {
/*  602 */                           if (moveUnits.currentMovementProgressWidth > ((Integer)moveUnits.iWidth.get(0)).intValue()) {
/*  603 */                             moveUnits.movementProgressOverWidth = Math.max(0.0F, moveUnits.currentMovementProgressWidth - ((Integer)moveUnits.iWidth.get(0)).intValue());
/*  604 */                             moveUnits.currentMovementProgressWidth = ((Integer)moveUnits.iWidth.get(0)).intValue();
/*      */                           } 
/*  606 */                         } catch (Exception exr) {
/*  607 */                           CFG.exceptionStack(exr);
/*      */                         } 
/*      */                       } 
/*      */                     } 
/*      */                   } else {
/*      */                     
/*  613 */                     (Game.getCiv(i)).aiMerge.checkMerge(moveUnits.getToProvinceID(), moveUnits.key);
/*  614 */                     Game.getCiv(i).removeMove(j);
/*  615 */                     j--;
/*      */                   } 
/*      */                 } 
/*      */               } 
/*  619 */             } catch (Exception ex) {
/*  620 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           } 
/*  623 */         } catch (Exception ex) {
/*  624 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*  627 */     } catch (Exception ex) {
/*  628 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   private final void updateMoveUnits_Rebels() {
/*      */     try {
/*  634 */       for (int j = 0; j < Game.revolutionMoveUnits.iMoveUnitsSize; j++) {
/*      */         try {
/*  636 */           MoveUnits moveUnits = Game.revolutionMoveUnits.lMoveUnits.get(j);
/*      */           
/*  638 */           if (!moveUnits.inBattle) {
/*  639 */             moveUnits.fCurrentMovingPercentage = 0.0F;
/*  640 */             moveUnits.doneMovementProgressWidth = moveUnits.currentMovementProgressWidth;
/*  641 */             moveUnits.currentMovementProgressWidth += moveUnits.fSpeed * (((Terrain)Game.terrainManager.terrains.get(Game.getProvince(moveUnits.getToProvinceID()).getTerrainID())).MovementSpeed + (Game.getProvince(moveUnits.getFromProvinceID())).provBonuses.ArmyMovementSpeed + Game.getProvince(moveUnits.getFromProvinceID()).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_ARMY_MOVEMENT_PER_LVL);
/*      */             
/*  643 */             if (moveUnits.currentMovementProgressWidth > ((Integer)moveUnits.iWidth.get(0)).intValue()) {
/*  644 */               moveUnits.movementProgressOverWidth = moveUnits.currentMovementProgressWidth - ((Integer)moveUnits.iWidth.get(0)).intValue();
/*  645 */               moveUnits.currentMovementProgressWidth = ((Integer)moveUnits.iWidth.get(0)).intValue();
/*      */             } 
/*      */             
/*  648 */             moveUnits.updateLittleAnimationMovingArmy();
/*      */             
/*  650 */             if (moveUnits.currentMovementProgressWidth >= ((Integer)moveUnits.iWidth.get(0)).intValue()) {
/*  651 */               ArmyDivision tArmyDivision = Game.getProvince(moveUnits.getFromProvinceID()).getArmy(moveUnits.key);
/*      */               
/*  653 */               if (tArmyDivision != null) {
/*  654 */                 tArmyDivision.iShiftX_Scaled = 0;
/*  655 */                 tArmyDivision.iShiftY_Scaled = 0;
/*  656 */                 tArmyDivision.provinceID = moveUnits.getToProvinceID();
/*      */                 
/*  658 */                 tArmyDivision.setInMovement((moveUnits.iRouteSize > 2));
/*      */                 
/*  660 */                 Game.getProvince(moveUnits.getFromProvinceID()).removeArmy_MoveUnits(moveUnits.key);
/*  661 */                 Game.getProvince(moveUnits.getToProvinceID()).addArmy_MoveUnits(tArmyDivision);
/*  662 */                 Game.revolutionManager.updateArmyPosition(moveUnits.key, moveUnits.getToProvinceID());
/*      */                 
/*  664 */                 Game.updateActiveArmy_MoveUnits(moveUnits.key, moveUnits.getFromProvinceID(), moveUnits.getToProvinceID());
/*      */                 
/*  666 */                 if (moveUnits.iRouteSize <= 2) {
/*      */                   
/*  668 */                   tArmyDivision.setInMovement(false);
/*  669 */                   tArmyDivision.inRetreat = false;
/*      */                   
/*  671 */                   SiegeManager.checkForSiege(moveUnits.getToProvinceID());
/*      */                   
/*  673 */                   Game.revolutionMoveUnits.removeMove(j);
/*  674 */                   j--;
/*      */                 
/*      */                 }
/*      */                 else {
/*      */                   
/*  679 */                   moveUnits.updateToNextProvince(tArmyDivision.civID);
/*  680 */                   moveUnits.doneMovementProgressWidth = 0.0F;
/*  681 */                   moveUnits.currentMovementProgressWidth = Math.max(0.0F, moveUnits.fSpeed * (((Terrain)Game.terrainManager.terrains.get(Game.getProvince(moveUnits.getToProvinceID()).getTerrainID())).MovementSpeed + (Game.getProvince(moveUnits.getFromProvinceID())).provBonuses.ArmyMovementSpeed + Game.getProvince(moveUnits.getFromProvinceID()).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_ARMY_MOVEMENT_PER_LVL) + moveUnits.movementProgressOverWidth);
/*  682 */                   moveUnits.movementProgressOverWidth = 0.0F;
/*      */                   
/*      */                   try {
/*  685 */                     if (moveUnits.currentMovementProgressWidth > ((Integer)moveUnits.iWidth.get(0)).intValue()) {
/*  686 */                       moveUnits.movementProgressOverWidth = Math.max(0.0F, moveUnits.currentMovementProgressWidth - ((Integer)moveUnits.iWidth.get(0)).intValue());
/*  687 */                       moveUnits.currentMovementProgressWidth = ((Integer)moveUnits.iWidth.get(0)).intValue();
/*      */                     } 
/*  689 */                   } catch (Exception exr) {
/*  690 */                     CFG.exceptionStack(exr);
/*      */                   } 
/*      */                 } 
/*      */               } else {
/*      */                 
/*  695 */                 Game.revolutionMoveUnits.removeMove(j);
/*  696 */                 j--;
/*      */               } 
/*      */             } 
/*      */           } 
/*  700 */         } catch (Exception ex) {
/*  701 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*  704 */     } catch (Exception ex) {
/*  705 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateSpeed(int speed) {
/*  712 */     if (SteamMultiManager.isHost()) {
/*  713 */       Game.gameThread.playSpeed = Math.max(1, Math.min(Game.gameThread.playMaxSpeed, speed));
/*      */       
/*  715 */       M_GameState.updateGameState();
/*      */       
/*  717 */       ButtonTopDate.ANIMATION_TIME = CFG.currentTimeMillis;
/*      */       
/*  719 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  720 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */       
/*  722 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Speed") + ": ", CFG.FONT_BOLD_SMALL));
/*  723 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.gameThread.playSpeed + "/" + Game.gameThread.playMaxSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  724 */       nElements.add(new MenuElement_HoverElement(nData));
/*  725 */       nData.clear();
/*      */       
/*  727 */       Game.menuManager.addToast(new Toast(nElements, 0, 1000, CFG.GAME_WIDTH, ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2));
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateSpeedMinus() {
/*  732 */     if (SteamMultiManager.isHost()) {
/*  733 */       Game.gameThread.playSpeed--;
/*      */       
/*  735 */       if (Game.gameThread.playSpeed < 1) {
/*  736 */         Game.gameThread.playSpeed = 1;
/*      */       }
/*      */       
/*  739 */       ButtonTopDate.ANIMATION_TIME = CFG.currentTimeMillis;
/*      */       
/*  741 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  742 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */       
/*  744 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Speed") + ": ", CFG.FONT_BOLD_SMALL));
/*  745 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.gameThread.playSpeed + "/" + Game.gameThread.playMaxSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  746 */       nElements.add(new MenuElement_HoverElement(nData));
/*  747 */       nData.clear();
/*      */       
/*  749 */       Game.menuManager.addToast(new Toast(nElements, 0, 1000, CFG.GAME_WIDTH, ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2));
/*      */       
/*  751 */       M_GameState.updateGameState();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateSpeedPlus() {
/*  756 */     if (SteamMultiManager.isHost()) {
/*  757 */       Game.gameThread.playSpeed++;
/*      */       
/*  759 */       if (Game.gameThread.playSpeed > Game.gameThread.playMaxSpeed) {
/*  760 */         Game.gameThread.playSpeed = Game.gameThread.playMaxSpeed;
/*      */       }
/*      */       
/*  763 */       ButtonTopDate.ANIMATION_TIME = CFG.currentTimeMillis;
/*      */       
/*  765 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  766 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */       
/*  768 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Speed") + ": ", CFG.FONT_BOLD_SMALL));
/*  769 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.gameThread.playSpeed + "/" + Game.gameThread.playMaxSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  770 */       nElements.add(new MenuElement_HoverElement(nData));
/*  771 */       nData.clear();
/*      */       
/*  773 */       Game.menuManager.addToast(new Toast(nElements, 0, 1000, CFG.GAME_WIDTH, ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2));
/*      */       
/*  775 */       M_GameState.updateGameState();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateSieges() {
/*      */     try {
/*  783 */       SiegeManager.updateSieges();
/*  784 */     } catch (Exception ex) {
/*  785 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateBattles() {
/*      */     try {
/*  793 */       if (SteamMultiManager.isHost()) {
/*  794 */         for (int i = Game.battleManager.getBattleSize() - 1; i >= 0; i--) {
/*      */           try {
/*  796 */             Game.battleManager.getBattle(i).updateBattle();
/*      */             
/*  798 */             if (Game.battleManager.getBattle(i).endOfBattle()) {
/*  799 */               Game.battleManager.getBattle(i).updateBattle_Summary(true);
/*      */               
/*      */               try {
/*  802 */                 Game.getProvince((Game.battleManager.getBattle(i)).provinceID).updateIsUnderSiege();
/*  803 */                 SiegeManager.checkForSiege((Game.battleManager.getBattle(i)).provinceID);
/*  804 */               } catch (Exception ex) {
/*  805 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */               
/*  808 */               int inProvinceID = (Game.battleManager.getBattle(i)).provinceID;
/*      */               
/*  810 */               Game.battleManager.removeBattle(i);
/*      */               
/*  812 */               if (SteamMultiManager.isHost()) {
/*  813 */                 AI_BattleEnd.battleEnded(inProvinceID);
/*      */               }
/*      */             }
/*  816 */             else if (Game.battleManager.getBattle(i).endOfBattle_NoAttacks()) {
/*  817 */               Game.battleManager.getBattle(i).updateBattle_Summary(true);
/*      */               
/*      */               try {
/*  820 */                 Game.getProvince((Game.battleManager.getBattle(i)).provinceID).updateIsUnderSiege();
/*  821 */                 SiegeManager.checkForSiege((Game.battleManager.getBattle(i)).provinceID);
/*  822 */               } catch (Exception ex) {
/*  823 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */               
/*  826 */               Game.battleManager.removeBattle(i);
/*      */             } 
/*  828 */           } catch (Exception ex) {
/*  829 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */       } else {
/*      */         
/*  834 */         for (int i = Game.battleManager.getBattleSize() - 1; i >= 0; i--) {
/*      */           try {
/*  836 */             if (!(Game.battleManager.getBattle(i)).battleEnded) {
/*  837 */               Game.battleManager.getBattle(i).updateBattle();
/*      */             }
/*      */             
/*  840 */             if (Game.battleManager.getBattle(i).endOfBattle() || Game.battleManager.getBattle(i).endOfBattle_NoAttacks()) {
/*  841 */               (Game.battleManager.getBattle(i)).battleEnded = true;
/*      */             }
/*  843 */           } catch (Exception ex) {
/*  844 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */       } 
/*  848 */     } catch (Exception ex) {
/*  849 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateWars_WhitePeace() {
/*      */     try {
/*  857 */       if (Game_Calendar.TURN_ID % GameValues.war.GAME_UPDATE_WAR_AUTO_WHITE_PEACE == 0) {
/*  858 */         WarManager.updateWars_WhitePeace();
/*      */       }
/*  860 */     } catch (Exception ex) {
/*  861 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateWars_Peace() {
/*      */     try {
/*  869 */       if (Game_Calendar.TURN_ID % GameValues.war.GAME_UPDATE_WAR_AI_PEACE == 0) {
/*  870 */         WarManager.updateWars_Peace();
/*      */       }
/*  872 */     } catch (Exception ex) {
/*  873 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addCivUpdateTotalIncomePerMonth(int iCivID) {
/*      */     try {
/*  881 */       if (this.civsUpdateTotalIncomePerMonth.contains(Integer.valueOf(iCivID))) {
/*      */         return;
/*      */       }
/*  884 */     } catch (Exception ex) {
/*      */       
/*  886 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  889 */     if (iCivID < 1) {
/*      */       return;
/*      */     }
/*      */     
/*      */     try {
/*  894 */       this.civsUpdateTotalIncomePerMonth.add(Integer.valueOf(iCivID));
/*  895 */     } catch (Exception ex) {
/*  896 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateTotalIncomePerMonth() {
/*      */     try {
/*  902 */       for (int i = this.civsUpdateTotalIncomePerMonth.size() - 1; i >= 0; i--) {
/*  903 */         int nCivID = ((Integer)this.civsUpdateTotalIncomePerMonth.remove()).intValue();
/*      */         
/*  905 */         Game.getCiv(nCivID).updateProvincesIncomeAndExpenses();
/*  906 */         Game.getCiv(nCivID).updateTotalIncomePerMonth();
/*      */       } 
/*  908 */     } catch (Exception ex) {
/*  909 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addCivUpdateArmyMaintenance(int iCivID) {
/*      */     try {
/*  917 */       if (this.civsUpdateArmyMaintenance.contains(Integer.valueOf(iCivID))) {
/*      */         return;
/*      */       }
/*      */       
/*  921 */       this.civsUpdateArmyMaintenance.add(Integer.valueOf(iCivID));
/*  922 */     } catch (Exception ex) {
/*  923 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateArmyMaintenance() {
/*      */     try {
/*  929 */       for (int i = this.civsUpdateArmyMaintenance.size() - 1; i >= 0; i--) {
/*  930 */         int nCivID = ((Integer)this.civsUpdateArmyMaintenance.remove()).intValue();
/*      */         
/*  932 */         Game.getCiv(nCivID).updateArmyMaintenance();
/*  933 */         Game.getCiv(nCivID).updateArmyRegimentSize();
/*      */         
/*  935 */         addCivUpdateTotalIncomePerMonth(nCivID);
/*      */       } 
/*  937 */     } catch (Exception ex) {
/*  938 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addCivUpdateLoans(int iCivID) {
/*      */     try {
/*  946 */       if (this.civsUpdateLoans.contains(Integer.valueOf(iCivID))) {
/*      */         return;
/*      */       }
/*      */       
/*  950 */       this.civsUpdateLoans.add(Integer.valueOf(iCivID));
/*  951 */     } catch (Exception ex) {
/*  952 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void removeCivUpdateLoans(int iCivID) {
/*      */     try {
/*  958 */       this.civsUpdateLoans.remove(Integer.valueOf(iCivID));
/*  959 */     } catch (Exception ex) {
/*  960 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateLoans() {
/*      */     try {
/*  966 */       for (Integer civID : this.civsUpdateLoans) {
/*  967 */         Game.getCiv(civID.intValue()).updateLoans();
/*      */       }
/*  969 */     } catch (Exception ex) {
/*  970 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateGold() {
/*      */     try {
/*  979 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/*      */         try {
/*  981 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*  982 */             Game.getCiv(i).addGold(((Game.getCiv(i)).fTotalIncomePerMonth + (Game.getCiv(i)).civBonuses.MonthlyIncome - (Game.getCiv(i)).fTotalExpensesPerMonth) / Game_Calendar.UPDATE_NUM_OF_DAYS);
/*      */           }
/*  984 */         } catch (Exception ex) {
/*  985 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*  988 */     } catch (Exception ex) {
/*  989 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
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
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateGold_Manpower_Legacy_Diplomacy() {
/*      */     try {
/* 1045 */       int i = 1 + Game_Calendar.TURN_ID % Game_Calendar.UPDATE_NUM_OF_DAYS_INT;
/*      */       
/* 1047 */       for (; i < Game.getCivsSize(); i += Game_Calendar.UPDATE_NUM_OF_DAYS_INT) {
/* 1048 */         Civilization civ = Game.getCiv(i);
/*      */         
/* 1050 */         if (civ.getNumOfProvinces() > 0) {
/* 1051 */           civ.addGold(civ.fTotalIncomePerMonth + civ.civBonuses.MonthlyIncome - civ.fTotalExpensesPerMonth);
/* 1052 */           civ.setManpower(civ.fManpower + civ.fManpowerPerMonth);
/* 1053 */           civ.addLegacy(civ.getLegacyPerMonth());
/*      */           
/* 1055 */           civ
/* 1056 */             .fDiplomacy = Math.max(GameValues.diplomacy.DIPLOMACY_POINTS_MIN, 
/* 1057 */               Math.min(civ.fDiplomacyMax, civ.fDiplomacy + civ.getDiplomacyPerMonth()));
/*      */         } 
/*      */       } 
/* 1060 */     } catch (Exception ex) {
/* 1061 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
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
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateCivs_Advantages() {}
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
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateCivs_Laws() {
/*      */     try {
/* 1097 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_LAWS;
/*      */       
/* 1099 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_LAWS) {
/* 1100 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/* 1101 */           AI_Laws.adoptNewLaws(i);
/*      */         }
/*      */       } 
/* 1104 */     } catch (Exception ex) {
/* 1105 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void updateRelations() {
/*      */     try {
/* 1113 */       for (int i = Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_RELATIONS_TO_NEUTRAL + 1; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_RELATIONS_TO_NEUTRAL) {
/* 1114 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1115 */           updateRelations(i);
/*      */         }
/*      */       } 
/* 1118 */     } catch (Exception ex) {
/* 1119 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void updateRelations(int civID) {
/* 1124 */     (Game.getCiv(civID)).diplomacy.updateRelations_ToNeutral(civID);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateCivs_UpgradeUnits() {
/*      */     try {
/* 1131 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_UPGRADE_UNITS;
/*      */       
/* 1133 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_UPGRADE_UNITS) {
/* 1134 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/* 1135 */           ArmyManager.upgradeAllArmies(i);
/*      */         }
/*      */       } 
/* 1138 */     } catch (Exception ex) {
/* 1139 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addCivUpdateResearchPerMonth(int iCivID) {
/*      */     try {
/* 1147 */       if (this.civsUpdateResearchPerMonth.contains(Integer.valueOf(iCivID))) {
/*      */         return;
/*      */       }
/*      */       
/* 1151 */       this.civsUpdateResearchPerMonth.add(Integer.valueOf(iCivID));
/* 1152 */     } catch (Exception ex) {
/* 1153 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateResearchPerMonth() {
/*      */     try {
/* 1159 */       for (int i = this.civsUpdateResearchPerMonth.size() - 1; i >= 0; i--) {
/* 1160 */         Game.getCiv(((Integer)this.civsUpdateResearchPerMonth.remove()).intValue()).updateResearchPerMonth();
/*      */       }
/* 1162 */     } catch (Exception ex) {
/* 1163 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateResearch() {
/*      */     try {
/* 1171 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1172 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1173 */           if (Game.getCiv(i).getActiveTechResearch() >= 0) {
/* 1174 */             Game.getCiv(i).addResearchProgress(Game.getCiv(i).getActiveTechResearch(), (Game.getCiv(i)).fResearchPerMonth / Game_Calendar.UPDATE_NUM_OF_DAYS);
/*      */           } else {
/*      */             
/* 1177 */             AI_SelectTechnology.selectTechnology(i);
/*      */             
/* 1179 */             if (Game.getCiv(i).getActiveTechResearch() >= 0) {
/* 1180 */               Game.getCiv(i).addResearchProgress(Game.getCiv(i).getActiveTechResearch(), (Game.getCiv(i)).fResearchPerMonth / Game_Calendar.UPDATE_NUM_OF_DAYS);
/*      */             } else {
/*      */               
/*      */               try {
/* 1184 */                 if (Game.getCiv(i).getAlternativeTechResearch() >= 0) {
/* 1185 */                   Game.getCiv(i).addResearchProgress(Game.getCiv(i).getAlternativeTechResearch(), (Game.getCiv(i)).fResearchPerMonth / Game_Calendar.UPDATE_NUM_OF_DAYS);
/*      */                 } else {
/*      */                   
/* 1188 */                   for (int j = 0; j < TechnologyTree.iTechnologySize; j++) {
/* 1189 */                     if (Game.getCiv(i).getAvailableToResearch(j)) {
/* 1190 */                       Game.getCiv(i).setAlternativeTechResearch(j);
/*      */                       
/* 1192 */                       Game.getCiv(i).addResearchProgress(Game.getCiv(i).getAlternativeTechResearch(), (Game.getCiv(i)).fResearchPerMonth / Game_Calendar.UPDATE_NUM_OF_DAYS);
/*      */                       break;
/*      */                     } 
/*      */                   } 
/*      */                 } 
/* 1197 */               } catch (Exception ex) {
/* 1198 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/* 1204 */     } catch (Exception ex) {
/* 1205 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addCivUpdateLegacyPerMonth(int iCivID) {
/*      */     try {
/* 1213 */       if (this.civsUpdateLegacyPerMonth.contains(Integer.valueOf(iCivID))) {
/*      */         return;
/*      */       }
/*      */       
/* 1217 */       this.civsUpdateLegacyPerMonth.add(Integer.valueOf(iCivID));
/* 1218 */     } catch (Exception ex) {
/* 1219 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateLegacyPerMonth() {
/*      */     try {
/* 1225 */       for (int i = this.civsUpdateLegacyPerMonth.size() - 1; i >= 0; i--) {
/* 1226 */         Game.getCiv(((Integer)this.civsUpdateLegacyPerMonth.remove()).intValue()).updateLegacyPerMonth();
/*      */       }
/* 1228 */     } catch (Exception ex) {
/* 1229 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateLegacy() {
/*      */     try {
/* 1237 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1238 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1239 */           Game.getCiv(i).addLegacy(Game.getCiv(i).getLegacyPerMonth() / Game_Calendar.UPDATE_NUM_OF_DAYS);
/*      */         }
/*      */       } 
/* 1242 */     } catch (Exception ex) {
/* 1243 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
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
/*      */   public final void updateManpower() {
/*      */     try {
/* 1283 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1284 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1285 */           Game.getCiv(i).setManpower((Game.getCiv(i)).fManpower + (Game.getCiv(i)).fManpowerPerMonth / Game_Calendar.UPDATE_NUM_OF_DAYS);
/*      */         }
/*      */       } 
/* 1288 */     } catch (Exception ex) {
/* 1289 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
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
/*      */   public final void updateDiplomacyPoints() {
/*      */     try {
/* 1329 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1330 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1331 */           (Game.getCiv(i))
/* 1332 */             .fDiplomacy = Math.max(GameValues.diplomacy.DIPLOMACY_POINTS_MIN, 
/* 1333 */               Math.min((Game.getCiv(i)).fDiplomacyMax, (Game.getCiv(i)).fDiplomacy + Game.getCiv(i).getDiplomacyPerMonth() / Game_Calendar.UPDATE_NUM_OF_DAYS));
/*      */         }
/*      */       } 
/* 1336 */     } catch (Exception ex) {
/* 1337 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateAggressiveExpansion() {
/*      */     try {
/* 1383 */       for (int i = Game_Calendar.TURN_ID % GameValues.aggressiveExpansion.GAME_UPDATE_AE_DECAY_TURNS; i < Game.getCivsSize(); i += GameValues.aggressiveExpansion.GAME_UPDATE_AE_DECAY_TURNS) {
/* 1384 */         if (Game.getCiv(i).getAggressiveExpansion() > 0.0F) {
/* 1385 */           Game.getCiv(i).decayAggressiveExpansion();
/*      */         }
/*      */       } 
/* 1388 */     } catch (Exception ex) {
/* 1389 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateWarWeariness() {
/*      */     try {
/* 1395 */       for (int i = Game_Calendar.TURN_ID % GameValues.warWeariness.GAME_UPDATE_WAR_WEARINESS_TICK_TURNS; i < Game.getCivsSize(); i += GameValues.warWeariness.GAME_UPDATE_WAR_WEARINESS_TICK_TURNS) {
/* 1396 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1397 */           if ((Game.getCiv(i)).diplomacy.isAtWar()) {
/* 1398 */             boolean isAttacker = false;
/* 1399 */             for (int a = (Game.getCiv(i)).diplomacy.iWarsSize - 1; a >= 0; a--) {
/* 1400 */               if (WarManager.lWars.containsKey((Game.getCiv(i)).diplomacy.lWars.get(a)) && ((War)WarManager.lWars.get((Game.getCiv(i)).diplomacy.lWars.get(a))).isAggressor(i)) {
/* 1401 */                 isAttacker = true;
/*      */                 
/*      */                 break;
/*      */               } 
/*      */             } 
/* 1406 */             if (isAttacker) {
/* 1407 */               Game.getCiv(i).updateWarWeariness(GameValues.warWeariness.WAR_WEARINESS_PER_TICK_AT_WAR);
/*      */             } else {
/*      */               
/* 1410 */               Game.getCiv(i).updateWarWeariness(GameValues.warWeariness.WAR_WEARINESS_PER_TICK_AT_WAR_DEFENDER);
/*      */             } 
/*      */           } else {
/*      */             
/* 1414 */             Game.getCiv(i).updateWarWeariness(GameValues.warWeariness.WAR_WEARINESS_PER_TICK_AT_PEACE);
/*      */           } 
/*      */         }
/*      */       } 
/* 1418 */     } catch (Exception ex) {
/* 1419 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateAutoAssimilation() {
/*      */     try {
/* 1427 */       for (int i = Game_Calendar.TURN_ID % GameValues.province.AUTO_ASSIMILATION_UPDATE_STEPS; i < Game.getProvincesSize(); i += GameValues.province.AUTO_ASSIMILATION_UPDATE_STEPS) {
/* 1428 */         if (Game.getProvince(i).getCivID() > 0) {
/* 1429 */           Game.getProvince(i).autoAssimilate();
/*      */         }
/*      */       } 
/* 1432 */     } catch (Exception ex) {
/* 1433 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updatePopulation() {
/*      */     try {
/* 1439 */       for (int i = Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS) {
/* 1440 */         if (Game.getProvince(i).getCivID() > 0) {
/* 1441 */           Game.getProvince(i).updatePopulationGrowth();
/*      */         }
/*      */       } 
/* 1444 */     } catch (Exception ex) {
/* 1445 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateArmyMorale_Reinforce() {
/*      */     try {
/* 1453 */       for (int i = Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_ARMIES_MORALE_REINFORCE_STEPS + 1; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_ARMIES_MORALE_REINFORCE_STEPS) {
/*      */         try {
/* 1455 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1456 */             Game.getCiv(i).updateMorale_Reinforce();
/*      */           }
/* 1458 */         } catch (Exception ex) {
/* 1459 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/* 1462 */     } catch (Exception ex) {
/* 1463 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateCivilizationBonuses() {
/*      */     try {
/* 1471 */       for (int i = Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_CIV_BONUSES + 1; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_CIV_BONUSES) {
/* 1472 */         Game.getCiv(i).updateCivilizationBonuses_Temporary();
/*      */       }
/* 1474 */     } catch (Exception ex) {
/* 1475 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void returnOccupiedProvinces_NotAtWar() {
/* 1482 */     if (Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_RETURN_OCCUPIED_PROVINCES_NOT_AT_WAR == 0)
/* 1483 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1484 */         if (Game.getProvince(i).isOccupied() && 
/* 1485 */           Game.getProvinceData(i).getOccupiedByCivID() >= 0 && 
/* 1486 */           !DiplomacyManager.isAtWar(Game.getProvince(i).getCivID(), Game.getProvinceData(i).getOccupiedByCivID()))
/* 1487 */           Game.getProvince(i).retakeOccupiedProvince_Peace(); 
/*      */       }  
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
