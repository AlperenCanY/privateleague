/*     */ package aoc.kingdoms.lukasz.jakowski.AI;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Advisors.AI_ManageAdvisors;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_DisbandArmies;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_Generals;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_MoveAtPeace;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_MoveAtWar;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_MoveNoConnectionManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_RecruitArmy;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_ReorganizeArmies;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Build.AI_Build;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Build.AI_BuildResearch;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Colonization.AI_Colonization;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Colonization.AI_Colonization_NeighCiv;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_Alliances;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_DeclareWar;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_Pacts;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_PrepareForWar;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_RelationsDamage;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_RelationsImprove;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_Rivals;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_VassalLiberty;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Government.AI_Government;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Invest.AI_DevelopInfrastructure;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Invest.AI_GrowthRate;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Invest.AI_IncreaseManpower;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Invest.AI_IncreaseTaxEfficiency;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Invest.AI_InvestInEconomy;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Legacies.AI_Legacy;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Nukes.AI_BuildNukes;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Nukes.AI_Nuke;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Wonders.AI_Wonders;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ 
/*     */ 
/*     */ public class AI_Manager
/*     */ {
/*     */   public static final float SCORE_NOT_POSSIBLE = -999999.0F;
/*  44 */   public static AI_Budget aiBudget = new AI_Budget();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateAll() {
/*     */     try {
/*  51 */       AI_MoveNoConnectionManager.updateNoConnections();
/*     */       
/*  53 */       updateMoveArmies();
/*     */       
/*  55 */       AI_DisbandArmies.updateDisbandArmies();
/*     */       
/*  57 */       updateRecruitArmy();
/*  58 */       updateReorganizeArmiesAtPeace();
/*     */       
/*  60 */       AI_Government.updateGovernment();
/*     */       
/*  62 */       updateCoresReligion();
/*     */       
/*  64 */       updateBuildInvest();
/*     */       
/*  66 */       AI_ManageAdvisors.updateAdvisors();
/*  67 */       updateRecruitGenerals();
/*     */       
/*  69 */       AI_BuildNukes.updateBuildNukes();
/*     */       
/*  71 */       AI_VassalLiberty.update();
/*     */       
/*  73 */       AI_DeclareWar.declareWar();
/*  74 */       AI_PrepareForWar.prepareForWar();
/*     */       
/*  76 */       AI_Alliances.update();
/*     */       
/*  78 */       AI_RelationsDamage.updateRelations_Damage();
/*  79 */       AI_RelationsImprove.updateRelations_Improve();
/*     */       
/*  81 */       AI_Legacy.updateCiv_Legacies();
/*  82 */       AI_Rivals.updateAI_Rivals();
/*     */       
/*  84 */       AI_Pacts.update();
/*     */       
/*  86 */       AI_Wonders.buildWonders();
/*     */       
/*  88 */       AI_Colonization.updateColonize();
/*  89 */       AI_Colonization_NeighCiv.updateColonize();
/*     */       
/*  91 */       aiBudget.updateBudget();
/*     */       
/*  93 */       AI_Missions.updateMissions();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 102 */     catch (Exception ex) {
/* 103 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateBuildInvest() {
/* 138 */     int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_BUILD_INVEST;
/*     */     
/* 140 */     for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_BUILD_INVEST) {
/* 141 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*     */         try {
/* 143 */           update_BuildInvest(i);
/* 144 */         } catch (Exception ex) {
/* 145 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateCoresReligion() {
/* 152 */     int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_CORES_RELIGION;
/*     */     
/* 154 */     for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_CORES_RELIGION) {
/* 155 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*     */         try {
/* 157 */           update_CoresReligion(i);
/* 158 */         } catch (Exception ex) {
/* 159 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateRecruitArmy() {
/* 166 */     int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_RECRUIT_ARMY_AT_PEACE;
/*     */     
/* 168 */     for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_RECRUIT_ARMY_AT_PEACE) {
/* 169 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*     */         try {
/* 171 */           update_RecruitArmy(i);
/* 172 */         } catch (Exception ex) {
/* 173 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateRecruitGenerals() {
/* 180 */     int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_RECRUIT_GENERALS;
/*     */     
/* 182 */     for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_RECRUIT_GENERALS) {
/* 183 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*     */         try {
/* 185 */           update_RecruitGenerals(i);
/* 186 */         } catch (Exception ex) {
/* 187 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateReorganizeArmiesAtPeace() {
/* 194 */     int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_REORGANIZE_ARMIES_AT_PEACE;
/*     */     
/* 196 */     if (i == 1) {
/* 197 */       Game.player.playerData.reorganizeArmyStep++;
/*     */       
/* 199 */       if (Game.player.playerData.reorganizeArmyStep > 10) {
/* 200 */         Game.player.playerData.reorganizeArmyStep = 0;
/*     */       }
/*     */     } 
/*     */     
/* 204 */     for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_REORGANIZE_ARMIES_AT_PEACE) {
/* 205 */       if (!M_Players.isPlayer(i)) {
/* 206 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*     */           try {
/* 208 */             update_ReorganizeArmiesAtPeace_Regiments(i);
/* 209 */           } catch (Exception ex) {
/* 210 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } else {
/*     */           
/*     */           try {
/* 215 */             if ((Game.getCiv(i)).iArmyPositionSize > 0) {
/* 216 */               Game.getCiv(i).removeAllArmies();
/*     */             }
/* 218 */           } catch (Exception ex) {
/* 219 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMoveArmies() {
/* 227 */     int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_MOVE_ARMIES;
/*     */     
/* 229 */     for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_MOVE_ARMIES) {
/* 230 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*     */         try {
/* 232 */           update_MoveUnits(i);
/* 233 */         } catch (Exception ex) {
/* 234 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update_BuildInvest(int civID) {
/* 243 */     if ((Game.getCiv(civID)).fGold >= GameValues.gameUpdateAI.GAME_UPDATE_AI_BUILD_INVEST_IF_GOLD_OVER) {
/* 244 */       if (!Game.aiValuesBuild.BUILD_INVEST_AT_WAR && (Game.getCiv(civID)).diplomacy.isAtWar()) {
/*     */         return;
/*     */       }
/*     */       
/* 248 */       int rand = Game.oR.nextInt(100);
/*     */       
/* 250 */       if (Game.aiValuesBuild.BUILD_PRIORITIZE_RESEARCH && 
/* 251 */         (Game.getCiv(civID)).fResearchPerMonth < TechnologyTree.getMaxResearch(civID) * Game.aiValuesBuild.BUILD_PRIORITIZE_RESEARCH_PERC) {
/* 252 */         AI_BuildResearch.buildResearchBuilding(civID, Game.aiValuesBuild.BUILD_PRIORITIZE_RESEARCH_BUILD_LIMIT + ((Game.aiValuesBuild.BUILD_PRIORITIZE_RESEARCH_BUILD_LIMIT_RANDOM > 0) ? Game.oR.nextInt(Game.aiValuesBuild.BUILD_PRIORITIZE_RESEARCH_BUILD_LIMIT_RANDOM) : 0));
/*     */       }
/*     */ 
/*     */       
/* 256 */       if ((Game.getCiv(civID)).fTotalIncomePerMonth > Game.aiValuesBuild.UPGRADE_CAPITAL_BUILDINGS_IF_INCOME_OVER && (Game.getCiv(civID)).fGold > 0.0F) {
/* 257 */         for (int a = 0; a < Game.aiValuesBuild.UPGRADE_CAPITAL_BUILDINGS_LIMIT; a++) {
/* 258 */           switch (Game.oR.nextInt(3)) {
/*     */             case 0:
/* 260 */               if (Game.getCiv(civID).getMilitaryAcademyLevel() < Game.getMilitaryAcademy_MaxLvl(civID) && 
/* 261 */                 (Game.getCiv(civID)).fGold > 0.0F) {
/* 262 */                 (Game.getCiv(civID)).fGold += Game.getMilitaryAcademy_Cost(civID);
/*     */                 
/* 264 */                 Game.getCiv(civID).upgradeMilitaryAcademy();
/*     */                 
/* 266 */                 (Game.getCiv(civID)).fGold -= Game.getMilitaryAcademy_Cost(civID);
/*     */               } 
/*     */               break;
/*     */             
/*     */             case 1:
/* 271 */               if (Game.getCiv(civID).getMilitaryAcademyForGeneralsLevel() < Game.getMilitaryAcademyForGenerals_MaxLvl(civID) && 
/* 272 */                 (Game.getCiv(civID)).fGold > 0.0F) {
/* 273 */                 (Game.getCiv(civID)).fGold += Game.getMilitaryAcademyForGenerals_Cost(civID);
/*     */                 
/* 275 */                 Game.getCiv(civID).upgradeMilitaryAcademyForGenerals();
/*     */                 
/* 277 */                 (Game.getCiv(civID)).fGold -= Game.getMilitaryAcademyForGenerals_Cost(civID);
/*     */               } 
/*     */               break;
/*     */             
/*     */             default:
/* 282 */               if (Game.getCiv(civID).getCapitalLevel() < Game.getCapital_MaxLvl(civID) && 
/* 283 */                 (Game.getCiv(civID)).fGold > 0.0F) {
/* 284 */                 (Game.getCiv(civID)).fGold += Game.getCapital_Cost(civID);
/*     */                 
/* 286 */                 Game.getCiv(civID).upgradeCapitalCity();
/*     */                 
/* 288 */                 (Game.getCiv(civID)).fGold -= Game.getCapital_Cost(civID);
/*     */               } 
/*     */               break;
/*     */           } 
/*     */ 
/*     */         
/*     */         } 
/*     */       }
/* 296 */       if ((Game.getCiv(civID)).fTotalIncomePerMonth < Game.aiValuesBuild.BUILD_PRIORITIZE_ECONOMY_IF_INCOME_BELOW) {
/* 297 */         AI_InvestInEconomy.investInEconomy(civID, Game.aiValuesBuild.INVEST_IN_ECONOMY_MIN_LEFT_GOLD);
/*     */       }
/*     */       
/* 300 */       if (rand < (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).AI_BUILD_INVEST_IN_ECONOMY) {
/* 301 */         AI_InvestInEconomy.investInEconomy(civID, Game.aiValuesBuild.INVEST_IN_ECONOMY_MIN_LEFT_GOLD);
/*     */       }
/* 303 */       else if (rand < (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).AI_BUILD_INCREASE_TAX_EFFICIENCY) {
/* 304 */         AI_IncreaseTaxEfficiency.increaseTaxEfficiency(civID, Game.aiValuesBuild.INCREASE_TAX_EFFICIENCY_MIN_LEFT_GOLD);
/*     */       }
/* 306 */       else if (rand < (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).AI_BUILD_INCREASE_MANPOWER) {
/* 307 */         AI_IncreaseManpower.increaseManpower(civID, Game.aiValuesBuild.INCREASE_MANPOWER_MIN_LEFT_GOLD);
/*     */       }
/* 309 */       else if (rand < (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).AI_BUILD_INCREASE_GROWTH_RATE) {
/* 310 */         AI_GrowthRate.increaseGrowthRate(civID, Game.aiValuesBuild.INCREASE_GROWTH_RATE_MIN_LEFT_GOLD);
/*     */       }
/* 312 */       else if (rand < (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).AI_BUILD_DEVELOP_INFRASTRUCTURE) {
/* 313 */         AI_DevelopInfrastructure.developInfrastructure(civID, Game.aiValuesBuild.DEVELOP_INFRASTRUCTURE_MIN_LEFT_GOLD);
/*     */       }
/* 315 */       else if (rand < (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).AI_BUILD_BUILDING) {
/* 316 */         AI_Build.build(civID);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update_RecruitArmy(int civID) {
/* 324 */     if ((Game.getCiv(civID)).fGold >= GameValues.gameUpdateAI.GAME_UPDATE_AI_RECRUIT_ARMY_IF_GOLD_OVER) {
/* 325 */       (Game.getCiv(civID)).aiCivCreateNewArmy.runCreateNewArmy_Task(civID);
/* 326 */       AI_RecruitArmy.recruitArmy(civID);
/*     */     } else {
/*     */       
/* 329 */       (Game.getCiv(civID)).aiCivCreateNewArmy.runCreateNewArmy_Expired(civID);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void update_RecruitGenerals(int civID) {
/* 334 */     if ((Game.getCiv(civID)).fGold >= GameValues.gameUpdateAI.GAME_UPDATE_AI_RECRUIT_GENERALS_IF_GOLD_OVER) {
/* 335 */       AI_Generals.recruitGenerals(civID);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update_CoresReligion(int civID) {
/* 342 */     if ((Game.getCiv(civID)).fGold >= GameValues.gameUpdateAI.GAME_UPDATE_AI_CORES_RELIGION_IF_GOLD_OVER) {
/* 343 */       if (Game.oR.nextInt(100) < 50) {
/* 344 */         AI_ConvertReligion.convertReligion(civID);
/* 345 */         AI_Cores.createCore(civID);
/*     */       } else {
/*     */         
/* 348 */         AI_Cores.createCore(civID);
/* 349 */         AI_ConvertReligion.convertReligion(civID);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update_MoveUnits(int civID) {
/* 357 */     if ((Game.getCiv(civID)).diplomacy.isAtWar()) {
/* 358 */       AI_MoveAtWar.moveAtWar(civID);
/*     */       
/* 360 */       AI_Nuke.useNukes(civID);
/*     */       
/* 362 */       update_RecruitArmy(civID);
/* 363 */       update_RecruitGenerals(civID);
/*     */     } else {
/*     */       
/* 366 */       AI_MoveAtPeace.moveAtPeace(civID);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void update_ReorganizeArmiesAtPeace(int civID) {
/* 371 */     if (!(Game.getCiv(civID)).diplomacy.isAtWar()) {
/* 372 */       AI_ReorganizeArmies.reorganizeArmies_AtPeace(civID);
/*     */     }
/*     */   }
/*     */   
/*     */   public final void update_ReorganizeArmiesAtPeace_Regiments(int civID) {
/* 377 */     if (!(Game.getCiv(civID)).diplomacy.isAtWar()) {
/* 378 */       if ((Game.getCiv(civID)).iRegiments > 2500) {
/* 379 */         if (Game.player.playerData.reorganizeArmyStep == 0) {
/* 380 */           AI_ReorganizeArmies.reorganizeArmies_AtPeace(civID);
/*     */         }
/*     */       }
/* 383 */       else if ((Game.getCiv(civID)).iRegiments > 1000) {
/* 384 */         if (Game.player.playerData.reorganizeArmyStep % 5 == 0) {
/* 385 */           AI_ReorganizeArmies.reorganizeArmies_AtPeace(civID);
/*     */         }
/*     */       }
/* 388 */       else if ((Game.getCiv(civID)).iRegiments > 500) {
/* 389 */         if (Game.player.playerData.reorganizeArmyStep % 2 == 0) {
/* 390 */           AI_ReorganizeArmies.reorganizeArmies_AtPeace(civID);
/*     */         }
/*     */       } else {
/*     */         
/* 394 */         AI_ReorganizeArmies.reorganizeArmies_AtPeace(civID);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getRandomProvince(int iCivID) {
/* 402 */     return Game.getCiv(iCivID).getProvinceID(Game.oR.nextInt(Game.getCiv(iCivID).getNumOfProvinces()));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_Manager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */