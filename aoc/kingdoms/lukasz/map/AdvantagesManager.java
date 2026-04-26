/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_AdvantageUnlock;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AdvantagesManager
/*     */ {
/*  22 */   public static List<String> advantagesGroups = new ArrayList<>();
/*  23 */   public static int iAdvantagesGroupsSize = 0;
/*     */   
/*  25 */   public static List<Image> advantagesImages = new ArrayList<>();
/*     */   
/*  27 */   public static List<Advantage> advantages = new ArrayList<>();
/*  28 */   public static int iAdvantagesSize = 0;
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
/*     */   public static final boolean unlockAdvantage(int iCivID, int iAdvantageID, int iLevel) {
/*  42 */     return unlockAdvantage(iCivID, iAdvantageID, false);
/*     */   }
/*     */   
/*     */   public static final boolean unlockAdvantage(int iCivID, int iAdvantageID) {
/*  46 */     return unlockAdvantage(iCivID, iAdvantageID, false);
/*     */   }
/*     */   
/*     */   public static final boolean unlockAdvantage(int iCivID, int iAdvantageID, boolean fromMulti) {
/*  50 */     int iLevel = Game.getCiv(iCivID).getAdvantageLvl(iAdvantageID) + 1;
/*     */     
/*  52 */     if (!fromMulti) {
/*  53 */       if (Game.getCiv(iCivID).getAdvantagePoints() <= 0 || Game.getCiv(iCivID).haveAdvantage(iAdvantageID, iLevel) || !Game.getCiv(iCivID).canUnlockAdvantage(iAdvantageID, iLevel)) {
/*  54 */         return false;
/*     */       }
/*     */       
/*  57 */       if (SteamMultiManager.isHost()) {
/*  58 */         M_AdvantageUnlock.unlockData.add(new M_AdvantageUnlock.UnlockData(iCivID, iAdvantageID));
/*     */       } else {
/*     */         
/*  61 */         M_AdvantageUnlock.requestCommand(iCivID, iAdvantageID);
/*  62 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/*  66 */     Game.getCiv(iCivID).setAdvantagePoints(Math.max(0, Game.getCiv(iCivID).getAdvantagePoints() - 1));
/*  67 */     Game.getCiv(iCivID).addAdvantage(iAdvantageID, iLevel);
/*     */     
/*  69 */     updateCivBonuses(iAdvantageID, iLevel, iCivID);
/*     */     
/*  71 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ConfigAdvantageData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Advantage;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Advantage
/*     */   {
/*     */     public int[] ImageID;
/*     */     
/*     */     public int GroupID;
/*     */     
/*     */     public int RequiredTechID;
/*     */     
/*     */     public int AI;
/*     */     
/*     */     public float[] MonthlyIncome;
/*     */     
/*     */     public float[] MonthlyLegacy;
/*     */     
/*     */     public float[] Gold;
/*     */     
/*     */     public float[] ConstructionCost;
/*     */     
/*     */     public float[] AdministrationBuildingsCost;
/*     */     
/*     */     public float[] MilitaryBuildingsCost;
/*     */     
/*     */     public float[] EconomyBuildingsCost;
/*     */     
/*     */     public float[] ConstructionTime;
/*     */     
/*     */     public float[] WonderConstructionCost;
/*     */     
/*     */     public float[] TaxEfficiency;
/*     */     
/*     */     public float[] ProvinceMaintenance;
/*     */     
/*     */     public float[] BuildingsMaintenanceCost;
/*     */     
/*     */     public float[] ArmyMaintenance;
/*     */     
/*     */     public int[] MaxManpower;
/*     */     
/*     */     public float[] ManpowerRecoverySpeed;
/*     */     
/*     */     public float[] ReinforcementSpeed;
/*     */     
/*     */     public float[] ArmyMovementSpeed;
/*     */     
/*     */     public float[] Research;
/*     */     
/*     */     public float[] ResearchPoints;
/*     */     
/*     */     public float[] MaxMorale;
/*     */     
/*     */     public float[] ArmyMoraleRecovery;
/*     */     
/*     */     public float[] WarScoreCost;
/*     */     
/*     */     public int[] BuildingSlot;
/*     */     
/*     */     public int[] MaxInfrastructure;
/*     */     
/*     */     public float[] Devastation;
/*     */     
/*     */     public float[] GrowthRate;
/*     */     
/*     */     public float[] IncomeProduction;
/*     */     
/*     */     public float[] ProductionEfficiency;
/*     */     
/*     */     public float[] InvestInEconomyCost;
/*     */     
/*     */     public float[] IncreaseManpowerCost;
/*     */     
/*     */     public float[] IncreaseTaxEfficiencyCost;
/*     */     public float[] IncreaseGrowthRateCost;
/*     */     public float[] DevelopInfrastructureCost;
/*     */     public int[] GeneralAttack;
/*     */     public int[] GeneralDefense;
/*     */     public int[] UnitsAttack;
/*     */     public int[] UnitsDefense;
/*     */     public float[] SiegeEffectiveness;
/*     */     public float[] ImproveRelationsModifier;
/*     */     public float[] IncomeFromVassals;
/*     */     public float[] LoanInterest;
/*     */     public float[] DiplomacyPoints;
/*     */     public float[] CoreCost;
/*     */     public float[] ReligionCost;
/*     */     public float[] RecruitmentTime;
/*     */     public float[] RecruitArmyCost;
/*     */     public float[] RecruitArmyFirstLineCost;
/*     */     public float[] RecruitArmySecondLineCost;
/*     */     public int[] MaxNumOfAlliances;
/*     */     public int[] AdvisorMaxLevel;
/*     */     public int[] AdvisorPoolSize;
/*     */     public int[] MaxNumberOfLoans;
/*     */     public int[] MaximumLevelOfTheMilitaryAcademyForGenerals;
/*     */     public int[] MaximumLevelOfTheMilitaryAcademy;
/*     */     public int[] MaximumLevelOfTheSupremeCourt;
/*     */     public int[] MaximumLevelOfCapitalCity;
/*     */     public float[] AggressiveExpansion;
/*     */     public float[] DiseaseDeathRate;
/*     */     public float[] AdvisorCost;
/*     */     public float[] GeneralCost;
/*     */     public int[] BattleWidth;
/*     */     public float[] Discipline;
/*     */     public float[] ManpowerRecoveryFromADisbandedArmy;
/*     */     public float[] MaximumAmountOfGold;
/*     */     public float[] MaximumAmountOfGold_Percentage;
/*     */     public float[] Loot;
/*     */     public int[] AllCharactersLifeExpectancy;
/*     */     public int[] RegimentsLimit;
/*     */   }
/*     */   
/*     */   public static final void updateCivBonuses(int i, int j, int iCivID) {
/* 194 */     updateCivBonuses(i, j, iCivID, false);
/*     */   }
/*     */   
/*     */   public static final void updateCivBonuses(int i, int j, int iCivID, boolean isLoadingGame) {
/* 198 */     if (j >= ((Advantage)advantages.get(i)).ImageID.length) {
/*     */       return;
/*     */     }
/*     */     
/* 202 */     if (((Advantage)advantages.get(i)).TaxEfficiency != null) {
/* 203 */       (Game.getCiv(iCivID)).civBonuses.TaxEfficiency += ((Advantage)advantages.get(i)).TaxEfficiency[j];
/*     */     }
/* 205 */     if (((Advantage)advantages.get(i)).ProvinceMaintenance != null) {
/* 206 */       (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance += ((Advantage)advantages.get(i)).ProvinceMaintenance[j];
/*     */     }
/* 208 */     if (((Advantage)advantages.get(i)).BuildingsMaintenanceCost != null) {
/* 209 */       (Game.getCiv(iCivID)).civBonuses.BuildingsMaintenanceCost += ((Advantage)advantages.get(i)).BuildingsMaintenanceCost[j];
/*     */     }
/*     */     
/* 212 */     if (((Advantage)advantages.get(i)).ConstructionTime != null) {
/* 213 */       (Game.getCiv(iCivID)).civBonuses.ConstructionTime += ((Advantage)advantages.get(i)).ConstructionTime[j];
/*     */     }
/*     */     
/* 216 */     if (((Advantage)advantages.get(i)).ConstructionCost != null) {
/* 217 */       (Game.getCiv(iCivID)).civBonuses.ConstructionCost += ((Advantage)advantages.get(i)).ConstructionCost[j];
/*     */     }
/*     */     
/* 220 */     if (((Advantage)advantages.get(i)).AdministrationBuildingsCost != null) {
/* 221 */       (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost += ((Advantage)advantages.get(i)).AdministrationBuildingsCost[j];
/*     */     }
/*     */     
/* 224 */     if (((Advantage)advantages.get(i)).MilitaryBuildingsCost != null) {
/* 225 */       (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost += ((Advantage)advantages.get(i)).MilitaryBuildingsCost[j];
/*     */     }
/*     */     
/* 228 */     if (((Advantage)advantages.get(i)).EconomyBuildingsCost != null) {
/* 229 */       (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost += ((Advantage)advantages.get(i)).EconomyBuildingsCost[j];
/*     */     }
/*     */     
/* 232 */     if (((Advantage)advantages.get(i)).WonderConstructionCost != null) {
/* 233 */       (Game.getCiv(iCivID)).civBonuses.WonderConstructionCost += ((Advantage)advantages.get(i)).WonderConstructionCost[j];
/*     */     }
/*     */     
/* 236 */     if (((Advantage)advantages.get(i)).MaxManpower != null) {
/* 237 */       (Game.getCiv(iCivID)).civBonuses.MaxManpower += ((Advantage)advantages.get(i)).MaxManpower[j];
/*     */       
/* 239 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     } 
/*     */     
/* 242 */     if (((Advantage)advantages.get(i)).ManpowerRecoverySpeed != null) {
/* 243 */       (Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed += ((Advantage)advantages.get(i)).ManpowerRecoverySpeed[j];
/*     */       
/* 245 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     } 
/*     */     
/* 248 */     if (((Advantage)advantages.get(i)).ArmyMoraleRecovery != null) {
/* 249 */       (Game.getCiv(iCivID)).civBonuses.ArmyMoraleRecovery += ((Advantage)advantages.get(i)).ArmyMoraleRecovery[j];
/*     */     }
/*     */     
/* 252 */     if (((Advantage)advantages.get(i)).WarScoreCost != null) {
/* 253 */       (Game.getCiv(iCivID)).civBonuses.WarScoreCost += ((Advantage)advantages.get(i)).WarScoreCost[j];
/*     */     }
/*     */     
/* 256 */     if (((Advantage)advantages.get(i)).Research != null) {
/* 257 */       (Game.getCiv(iCivID)).civBonuses.Research += ((Advantage)advantages.get(i)).Research[j];
/*     */       
/* 259 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/* 260 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 263 */     if (((Advantage)advantages.get(i)).ResearchPoints != null) {
/* 264 */       (Game.getCiv(iCivID)).civBonuses.ResearchPoints += ((Advantage)advantages.get(i)).ResearchPoints[j];
/*     */       
/* 266 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/*     */     } 
/*     */     
/* 269 */     if (((Advantage)advantages.get(i)).Devastation != null) {
/* 270 */       (Game.getCiv(iCivID)).civBonuses.Devastation += ((Advantage)advantages.get(i)).Devastation[j];
/*     */     }
/*     */     
/* 273 */     if (((Advantage)advantages.get(i)).BuildingSlot != null) {
/* 274 */       (Game.getCiv(iCivID)).civBonuses.BuildingSlot += ((Advantage)advantages.get(i)).BuildingSlot[j];
/*     */       
/* 276 */       Game.getCiv(iCivID).updateBuildingLimit();
/*     */     } 
/*     */     
/* 279 */     if (((Advantage)advantages.get(i)).MaxInfrastructure != null) {
/* 280 */       (Game.getCiv(iCivID)).civBonuses.MaxInfrastructure += ((Advantage)advantages.get(i)).MaxInfrastructure[j];
/*     */       
/* 282 */       Game.getCiv(iCivID).updateInfrastructureMax();
/*     */     } 
/*     */     
/* 285 */     if (((Advantage)advantages.get(i)).MonthlyIncome != null) {
/* 286 */       (Game.getCiv(iCivID)).civBonuses.MonthlyIncome += ((Advantage)advantages.get(i)).MonthlyIncome[j];
/*     */     }
/*     */     
/* 289 */     if (((Advantage)advantages.get(i)).Gold != null && !isLoadingGame) {
/* 290 */       (Game.getCiv(iCivID)).fGold += ((Advantage)advantages.get(i)).Gold[j];
/*     */     }
/*     */     
/* 293 */     if (((Advantage)advantages.get(i)).MonthlyLegacy != null) {
/* 294 */       (Game.getCiv(iCivID)).civBonuses.MonthlyLegacy += ((Advantage)advantages.get(i)).MonthlyLegacy[j];
/* 295 */       Game.gameThread.addCivUpdateLegacyPerMonth(iCivID);
/*     */     } 
/*     */     
/* 298 */     if (((Advantage)advantages.get(i)).GrowthRate != null) {
/* 299 */       (Game.getCiv(iCivID)).civBonuses.GrowthRate += ((Advantage)advantages.get(i)).GrowthRate[j];
/*     */       
/* 301 */       Game.getCiv(iCivID).updateResearchPerMonth();
/* 302 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 305 */     if (((Advantage)advantages.get(i)).IncomeProduction != null) {
/* 306 */       (Game.getCiv(iCivID)).civBonuses.IncomeProduction += ((Advantage)advantages.get(i)).IncomeProduction[j];
/*     */     }
/*     */     
/* 309 */     if (((Advantage)advantages.get(i)).ProductionEfficiency != null) {
/* 310 */       (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency += ((Advantage)advantages.get(i)).ProductionEfficiency[j];
/*     */     }
/*     */     
/* 313 */     if (((Advantage)advantages.get(i)).IncreaseManpowerCost != null) {
/* 314 */       (Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost += ((Advantage)advantages.get(i)).IncreaseManpowerCost[j];
/*     */     }
/*     */     
/* 317 */     if (((Advantage)advantages.get(i)).InvestInEconomyCost != null) {
/* 318 */       (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost += ((Advantage)advantages.get(i)).InvestInEconomyCost[j];
/*     */     }
/*     */     
/* 321 */     if (((Advantage)advantages.get(i)).IncreaseTaxEfficiencyCost != null) {
/* 322 */       (Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost += ((Advantage)advantages.get(i)).IncreaseTaxEfficiencyCost[j];
/*     */     }
/*     */     
/* 325 */     if (((Advantage)advantages.get(i)).IncreaseGrowthRateCost != null) {
/* 326 */       (Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost += ((Advantage)advantages.get(i)).IncreaseGrowthRateCost[j];
/*     */     }
/*     */     
/* 329 */     if (((Advantage)advantages.get(i)).DevelopInfrastructureCost != null) {
/* 330 */       (Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost += ((Advantage)advantages.get(i)).DevelopInfrastructureCost[j];
/*     */     }
/*     */     
/* 333 */     if (((Advantage)advantages.get(i)).GeneralAttack != null) {
/* 334 */       (Game.getCiv(iCivID)).civBonuses.GeneralAttack += ((Advantage)advantages.get(i)).GeneralAttack[j];
/*     */     }
/*     */     
/* 337 */     if (((Advantage)advantages.get(i)).GeneralDefense != null) {
/* 338 */       (Game.getCiv(iCivID)).civBonuses.GeneralDefense += ((Advantage)advantages.get(i)).GeneralDefense[j];
/*     */     }
/*     */     
/* 341 */     if (((Advantage)advantages.get(i)).UnitsAttack != null) {
/* 342 */       (Game.getCiv(iCivID)).civBonuses.UnitsAttack += ((Advantage)advantages.get(i)).UnitsAttack[j];
/*     */     }
/*     */     
/* 345 */     if (((Advantage)advantages.get(i)).UnitsDefense != null) {
/* 346 */       (Game.getCiv(iCivID)).civBonuses.UnitsDefense += ((Advantage)advantages.get(i)).UnitsDefense[j];
/*     */     }
/*     */     
/* 349 */     if (((Advantage)advantages.get(i)).MaxMorale != null) {
/* 350 */       (Game.getCiv(iCivID)).civBonuses.MaxMorale += ((Advantage)advantages.get(i)).MaxMorale[j];
/*     */     }
/*     */     
/* 353 */     if (((Advantage)advantages.get(i)).ArmyMovementSpeed != null) {
/* 354 */       (Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed += ((Advantage)advantages.get(i)).ArmyMovementSpeed[j];
/*     */     }
/*     */     
/* 357 */     if (((Advantage)advantages.get(i)).SiegeEffectiveness != null) {
/* 358 */       (Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness += ((Advantage)advantages.get(i)).SiegeEffectiveness[j];
/*     */     }
/*     */     
/* 361 */     if (((Advantage)advantages.get(i)).ImproveRelationsModifier != null) {
/* 362 */       (Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier += ((Advantage)advantages.get(i)).ImproveRelationsModifier[j];
/*     */     }
/*     */     
/* 365 */     if (((Advantage)advantages.get(i)).IncomeFromVassals != null) {
/* 366 */       (Game.getCiv(iCivID)).civBonuses.IncomeFromVassals += ((Advantage)advantages.get(i)).IncomeFromVassals[j];
/*     */       
/* 368 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 371 */     if (((Advantage)advantages.get(i)).DiplomacyPoints != null) {
/* 372 */       (Game.getCiv(iCivID)).civBonuses.DiplomacyPoints += ((Advantage)advantages.get(i)).DiplomacyPoints[j];
/*     */       
/* 374 */       Game.getCiv(iCivID).updateDiplomacyPerMonth();
/*     */     } 
/*     */     
/* 377 */     if (((Advantage)advantages.get(i)).LoanInterest != null) {
/* 378 */       (Game.getCiv(iCivID)).civBonuses.LoanInterest += ((Advantage)advantages.get(i)).LoanInterest[j];
/*     */     }
/*     */     
/* 381 */     if (((Advantage)advantages.get(i)).MaxNumberOfLoans != null) {
/* 382 */       (Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans += ((Advantage)advantages.get(i)).MaxNumberOfLoans[j];
/*     */     }
/*     */     
/* 385 */     if (((Advantage)advantages.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals != null) {
/* 386 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals += ((Advantage)advantages.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j];
/*     */     }
/*     */     
/* 389 */     if (((Advantage)advantages.get(i)).MaximumLevelOfTheMilitaryAcademy != null) {
/* 390 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy += ((Advantage)advantages.get(i)).MaximumLevelOfTheMilitaryAcademy[j];
/*     */     }
/*     */     
/* 393 */     if (((Advantage)advantages.get(i)).MaximumLevelOfTheSupremeCourt != null) {
/* 394 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt += ((Advantage)advantages.get(i)).MaximumLevelOfTheSupremeCourt[j];
/*     */     }
/*     */     
/* 397 */     if (((Advantage)advantages.get(i)).MaximumLevelOfCapitalCity != null) {
/* 398 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity += ((Advantage)advantages.get(i)).MaximumLevelOfCapitalCity[j];
/*     */     }
/*     */     
/* 401 */     if (((Advantage)advantages.get(i)).RecruitmentTime != null) {
/* 402 */       (Game.getCiv(iCivID)).civBonuses.RecruitmentTime += ((Advantage)advantages.get(i)).RecruitmentTime[j];
/*     */     }
/*     */     
/* 405 */     if (((Advantage)advantages.get(i)).CoreCost != null) {
/* 406 */       (Game.getCiv(iCivID)).civBonuses.CoreCost += ((Advantage)advantages.get(i)).CoreCost[j];
/*     */     }
/*     */     
/* 409 */     if (((Advantage)advantages.get(i)).ReligionCost != null) {
/* 410 */       (Game.getCiv(iCivID)).civBonuses.ReligionCost += ((Advantage)advantages.get(i)).ReligionCost[j];
/*     */     }
/*     */     
/* 413 */     if (((Advantage)advantages.get(i)).RecruitArmyCost != null) {
/* 414 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmyCost += ((Advantage)advantages.get(i)).RecruitArmyCost[j];
/*     */     }
/* 416 */     if (((Advantage)advantages.get(i)).RecruitArmyFirstLineCost != null) {
/* 417 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmyFirstLineCost += ((Advantage)advantages.get(i)).RecruitArmyFirstLineCost[j];
/*     */     }
/* 419 */     if (((Advantage)advantages.get(i)).RecruitArmySecondLineCost != null) {
/* 420 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmySecondLineCost += ((Advantage)advantages.get(i)).RecruitArmySecondLineCost[j];
/*     */     }
/*     */     
/* 423 */     if (((Advantage)advantages.get(i)).ArmyMaintenance != null) {
/* 424 */       (Game.getCiv(iCivID)).civBonuses.ArmyMaintenance += ((Advantage)advantages.get(i)).ArmyMaintenance[j];
/*     */       
/* 426 */       Game.gameThread.addCivUpdateArmyMaintenance(iCivID);
/*     */     } 
/*     */     
/* 429 */     if (((Advantage)advantages.get(i)).MaxNumOfAlliances != null) {
/* 430 */       (Game.getCiv(iCivID)).civBonuses.MaxNumOfAlliances += ((Advantage)advantages.get(i)).MaxNumOfAlliances[j];
/*     */     }
/*     */     
/* 433 */     if (((Advantage)advantages.get(i)).AdvisorMaxLevel != null) {
/* 434 */       (Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel += ((Advantage)advantages.get(i)).AdvisorMaxLevel[j];
/*     */     }
/*     */     
/* 437 */     if (((Advantage)advantages.get(i)).AdvisorPoolSize != null) {
/* 438 */       (Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize += ((Advantage)advantages.get(i)).AdvisorPoolSize[j];
/*     */     }
/*     */     
/* 441 */     if (((Advantage)advantages.get(i)).AdvisorCost != null) {
/* 442 */       (Game.getCiv(iCivID)).civBonuses.AdvisorCost += ((Advantage)advantages.get(i)).AdvisorCost[j];
/*     */     }
/*     */     
/* 445 */     if (((Advantage)advantages.get(i)).GeneralCost != null) {
/* 446 */       (Game.getCiv(iCivID)).civBonuses.GeneralCost += ((Advantage)advantages.get(i)).GeneralCost[j];
/*     */     }
/*     */     
/* 449 */     if (((Advantage)advantages.get(i)).AggressiveExpansion != null) {
/* 450 */       (Game.getCiv(iCivID)).civBonuses.AggressiveExpansion += ((Advantage)advantages.get(i)).AggressiveExpansion[j];
/*     */     }
/*     */     
/* 453 */     if (((Advantage)advantages.get(i)).DiseaseDeathRate != null) {
/* 454 */       (Game.getCiv(iCivID)).civBonuses.DiseaseDeathRate += ((Advantage)advantages.get(i)).DiseaseDeathRate[j];
/*     */     }
/*     */     
/* 457 */     if (((Advantage)advantages.get(i)).ManpowerRecoveryFromADisbandedArmy != null) {
/* 458 */       (Game.getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy += ((Advantage)advantages.get(i)).ManpowerRecoveryFromADisbandedArmy[j];
/*     */     }
/*     */     
/* 461 */     if (((Advantage)advantages.get(i)).BattleWidth != null) {
/* 462 */       (Game.getCiv(iCivID)).civBonuses.BattleWidth += ((Advantage)advantages.get(i)).BattleWidth[j];
/*     */     }
/*     */     
/* 465 */     if (((Advantage)advantages.get(i)).AllCharactersLifeExpectancy != null) {
/* 466 */       (Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy += ((Advantage)advantages.get(i)).AllCharactersLifeExpectancy[j];
/*     */     }
/*     */     
/* 469 */     if (((Advantage)advantages.get(i)).Discipline != null) {
/* 470 */       (Game.getCiv(iCivID)).civBonuses.Discipline += ((Advantage)advantages.get(i)).Discipline[j];
/*     */     }
/*     */     
/* 473 */     if (((Advantage)advantages.get(i)).MaximumAmountOfGold != null) {
/* 474 */       (Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold += ((Advantage)advantages.get(i)).MaximumAmountOfGold[j];
/*     */     }
/*     */     
/* 477 */     if (((Advantage)advantages.get(i)).MaximumAmountOfGold_Percentage != null) {
/* 478 */       (Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold_Percentage += ((Advantage)advantages.get(i)).MaximumAmountOfGold_Percentage[j];
/*     */     }
/*     */     
/* 481 */     if (((Advantage)advantages.get(i)).Loot != null) {
/* 482 */       (Game.getCiv(iCivID)).civBonuses.Loot += ((Advantage)advantages.get(i)).Loot[j];
/*     */     }
/*     */     
/* 485 */     if (((Advantage)advantages.get(i)).RegimentsLimit != null) {
/* 486 */       (Game.getCiv(iCivID)).civBonuses.RegimentsLimit += ((Advantage)advantages.get(i)).RegimentsLimit[j];
/* 487 */       Game.getCiv(iCivID).updateRegimentsLimit();
/*     */     } 
/*     */     
/* 490 */     Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadAdvantages() {
/* 496 */     FileHandle tempFileT = FileManager.loadFile("game/advantages/AdvantagesGroups.txt");
/* 497 */     String[] tGroups = tempFileT.readString().split(";");
/*     */     
/* 499 */     for (int i = 0; i < tGroups.length; i++) {
/* 500 */       advantagesGroups.add(Game.lang.get(tGroups[i]));
/*     */     }
/* 502 */     iAdvantagesGroupsSize = advantagesGroups.size();
/*     */     
/*     */     try {
/* 505 */       FileHandle fileList = FileManager.loadFile("game/advantages/Advantages.json");
/*     */       
/* 507 */       String fileContent = fileList.readString();
/* 508 */       Json json = new Json();
/*     */       
/* 510 */       json.setElementType(ConfigAdvantageData.class, "Advantage", Advantage.class);
/* 511 */       ConfigAdvantageData data = (ConfigAdvantageData)json.fromJson(ConfigAdvantageData.class, fileContent);
/*     */       
/* 513 */       for (Object e : data.Advantage) {
/* 514 */         advantages.add((Advantage)e);
/*     */       }
/* 516 */     } catch (GdxRuntimeException ex) {
/* 517 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/* 519 */     iAdvantagesSize = advantages.size();
/*     */     
/* 521 */     loadAdvantagesImages();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadAdvantagesImages() {
/* 527 */     FileHandle tempFileT = FileManager.loadFile("game/advantages/advantagesImages/numOfImages.txt");
/* 528 */     int numOfImages = Integer.parseInt(tempFileT.readString());
/*     */     
/* 530 */     for (int i = 0; i < numOfImages; i++) {
/* 531 */       if (FileManager.loadFile("game/advantages/advantagesImages/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/* 532 */         advantagesImages.add(new Image(ImageManager.loadTexture_RGB888("game/advantages/advantagesImages/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } else {
/*     */         
/* 535 */         advantagesImages.add(new Image(ImageManager.loadTexture_RGB888("game/advantages/advantagesImages/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void initRandomAdvantages() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void initAdvantagePoints() {
/* 554 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 555 */       Game.getCiv(i).setAdvantagePoints(GameValues.advantages.ADVANTAGE_POINTS_START_GAME);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final List<Integer> getRandomAdvantages() {
/* 560 */     List<Integer> out = new ArrayList<>();
/*     */     
/* 562 */     int iStack = 0;
/* 563 */     int tNum = GameValues.advantages.ADVANTAGES_RANDOM_INIT;
/*     */     
/* 565 */     if (GameValues.advantages.ADVANTAGES_RANDOM_INIT_RANDOM > 1) {
/* 566 */       tNum += Game.oR.nextInt(GameValues.advantages.ADVANTAGES_RANDOM_INIT_RANDOM);
/*     */     }
/*     */     
/* 569 */     while (iStack++ < 49 && out.size() < tNum) {
/* 570 */       int iR = Game.oR.nextInt(iAdvantagesSize);
/*     */       
/* 572 */       if (!out.contains(Integer.valueOf(iR))) {
/* 573 */         out.add(Integer.valueOf(iR));
/*     */       }
/*     */     } 
/*     */     
/* 577 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getAdvantageName(int i) {
/* 583 */     if (((Advantage)advantages.get(i)).ConstructionCost != null) {
/* 584 */       return Game.lang.get("ConstructionCost");
/*     */     }
/* 586 */     if (((Advantage)advantages.get(i)).AdministrationBuildingsCost != null) {
/* 587 */       return Game.lang.get("AdministrationBuildingsCost");
/*     */     }
/* 589 */     if (((Advantage)advantages.get(i)).MilitaryBuildingsCost != null) {
/* 590 */       return Game.lang.get("MilitaryBuildingsCost");
/*     */     }
/* 592 */     if (((Advantage)advantages.get(i)).EconomyBuildingsCost != null) {
/* 593 */       return Game.lang.get("EconomyBuildingsCost");
/*     */     }
/* 595 */     if (((Advantage)advantages.get(i)).ConstructionTime != null) {
/* 596 */       return Game.lang.get("ConstructionTime");
/*     */     }
/* 598 */     if (((Advantage)advantages.get(i)).WonderConstructionCost != null) {
/* 599 */       return Game.lang.get("WonderConstructionCost");
/*     */     }
/* 601 */     if (((Advantage)advantages.get(i)).TaxEfficiency != null) {
/* 602 */       return Game.lang.get("TaxEfficiency");
/*     */     }
/* 604 */     if (((Advantage)advantages.get(i)).ProvinceMaintenance != null) {
/* 605 */       return Game.lang.get("ProvinceMaintenance");
/*     */     }
/* 607 */     if (((Advantage)advantages.get(i)).BuildingsMaintenanceCost != null) {
/* 608 */       return Game.lang.get("BuildingsMaintenanceCost");
/*     */     }
/* 610 */     if (((Advantage)advantages.get(i)).ManpowerRecoverySpeed != null) {
/* 611 */       return Game.lang.get("ManpowerRecoverySpeed");
/*     */     }
/* 613 */     if (((Advantage)advantages.get(i)).ArmyMoraleRecovery != null) {
/* 614 */       return Game.lang.get("ArmyMoraleRecovery");
/*     */     }
/* 616 */     if (((Advantage)advantages.get(i)).WarScoreCost != null) {
/* 617 */       return Game.lang.get("WarScoreCost");
/*     */     }
/* 619 */     if (((Advantage)advantages.get(i)).ReinforcementSpeed != null) {
/* 620 */       return Game.lang.get("ReinforcementSpeed");
/*     */     }
/* 622 */     if (((Advantage)advantages.get(i)).MaxManpower != null) {
/* 623 */       return Game.lang.get("MaximumManpower");
/*     */     }
/* 625 */     if (((Advantage)advantages.get(i)).Research != null) {
/* 626 */       return Game.lang.get("Research");
/*     */     }
/* 628 */     if (((Advantage)advantages.get(i)).ResearchPoints != null) {
/* 629 */       return Game.lang.get("ResearchPerMonth");
/*     */     }
/* 631 */     if (((Advantage)advantages.get(i)).BuildingSlot != null) {
/* 632 */       return Game.lang.get("AdditionalBuildingsInProvince");
/*     */     }
/* 634 */     if (((Advantage)advantages.get(i)).MaxInfrastructure != null) {
/* 635 */       return Game.lang.get("MaximumInfrastructureLevel");
/*     */     }
/* 637 */     if (((Advantage)advantages.get(i)).Devastation != null) {
/* 638 */       return Game.lang.get("Devastation");
/*     */     }
/* 640 */     if (((Advantage)advantages.get(i)).GrowthRate != null) {
/* 641 */       return Game.lang.get("GrowthRate");
/*     */     }
/* 643 */     if (((Advantage)advantages.get(i)).MonthlyIncome != null) {
/* 644 */       return Game.lang.get("MonthlyIncome");
/*     */     }
/* 646 */     if (((Advantage)advantages.get(i)).Gold != null) {
/* 647 */       return Game.lang.get("Gold");
/*     */     }
/* 649 */     if (((Advantage)advantages.get(i)).MonthlyLegacy != null) {
/* 650 */       return Game.lang.get("MonthlyLegacy");
/*     */     }
/* 652 */     if (((Advantage)advantages.get(i)).IncomeProduction != null) {
/* 653 */       return Game.lang.get("IncomeProduction");
/*     */     }
/* 655 */     if (((Advantage)advantages.get(i)).ProductionEfficiency != null) {
/* 656 */       return Game.lang.get("ProductionEfficiency");
/*     */     }
/* 658 */     if (((Advantage)advantages.get(i)).InvestInEconomyCost != null) {
/* 659 */       return Game.lang.get("InvestInEconomyCost");
/*     */     }
/* 661 */     if (((Advantage)advantages.get(i)).IncreaseManpowerCost != null) {
/* 662 */       return Game.lang.get("IncreaseManpowerCost");
/*     */     }
/* 664 */     if (((Advantage)advantages.get(i)).IncreaseTaxEfficiencyCost != null) {
/* 665 */       return Game.lang.get("IncreaseTaxEfficiencyCost");
/*     */     }
/* 667 */     if (((Advantage)advantages.get(i)).IncreaseGrowthRateCost != null) {
/* 668 */       return Game.lang.get("IncreaseGrowthRateCost");
/*     */     }
/* 670 */     if (((Advantage)advantages.get(i)).DevelopInfrastructureCost != null) {
/* 671 */       return Game.lang.get("DevelopInfrastructureCost");
/*     */     }
/* 673 */     if (((Advantage)advantages.get(i)).GeneralAttack != null) {
/* 674 */       return Game.lang.get("GeneralsAttack");
/*     */     }
/* 676 */     if (((Advantage)advantages.get(i)).GeneralDefense != null) {
/* 677 */       return Game.lang.get("GeneralsDefense");
/*     */     }
/* 679 */     if (((Advantage)advantages.get(i)).UnitsAttack != null) {
/* 680 */       return Game.lang.get("UnitsAttack");
/*     */     }
/* 682 */     if (((Advantage)advantages.get(i)).UnitsDefense != null) {
/* 683 */       return Game.lang.get("UnitsDefense");
/*     */     }
/* 685 */     if (((Advantage)advantages.get(i)).MaxMorale != null) {
/* 686 */       return Game.lang.get("MaxMorale");
/*     */     }
/* 688 */     if (((Advantage)advantages.get(i)).ArmyMovementSpeed != null) {
/* 689 */       return Game.lang.get("ArmyMovementSpeed");
/*     */     }
/* 691 */     if (((Advantage)advantages.get(i)).SiegeEffectiveness != null) {
/* 692 */       return Game.lang.get("SiegeEffectiveness");
/*     */     }
/* 694 */     if (((Advantage)advantages.get(i)).ImproveRelationsModifier != null) {
/* 695 */       return Game.lang.get("ImproveRelationsModifier");
/*     */     }
/* 697 */     if (((Advantage)advantages.get(i)).IncomeFromVassals != null) {
/* 698 */       return Game.lang.get("IncomeFromVassals");
/*     */     }
/* 700 */     if (((Advantage)advantages.get(i)).LoanInterest != null) {
/* 701 */       return Game.lang.get("LoanInterest");
/*     */     }
/* 703 */     if (((Advantage)advantages.get(i)).DiplomacyPoints != null) {
/* 704 */       return Game.lang.get("DiplomacyPoints");
/*     */     }
/* 706 */     if (((Advantage)advantages.get(i)).RecruitmentTime != null) {
/* 707 */       return Game.lang.get("RecruitmentTime");
/*     */     }
/* 709 */     if (((Advantage)advantages.get(i)).RecruitArmyCost != null) {
/* 710 */       return Game.lang.get("ArmyRecruitmentCost");
/*     */     }
/* 712 */     if (((Advantage)advantages.get(i)).RecruitArmyFirstLineCost != null) {
/* 713 */       return Game.lang.get("FirstLineArmyRecruitmentCost");
/*     */     }
/* 715 */     if (((Advantage)advantages.get(i)).RecruitArmySecondLineCost != null) {
/* 716 */       return Game.lang.get("SecondLineArmyRecruitmentCost");
/*     */     }
/* 718 */     if (((Advantage)advantages.get(i)).ArmyMaintenance != null) {
/* 719 */       return Game.lang.get("ArmyMaintenance");
/*     */     }
/* 721 */     if (((Advantage)advantages.get(i)).CoreCost != null) {
/* 722 */       return Game.lang.get("CoreConstruction");
/*     */     }
/* 724 */     if (((Advantage)advantages.get(i)).ReligionCost != null) {
/* 725 */       return Game.lang.get("ReligionConversionCost");
/*     */     }
/* 727 */     if (((Advantage)advantages.get(i)).MaxNumOfAlliances != null) {
/* 728 */       return Game.lang.get("MaxNumOfAlliances");
/*     */     }
/* 730 */     if (((Advantage)advantages.get(i)).AdvisorMaxLevel != null) {
/* 731 */       return Game.lang.get("MaximumAdvisorSkillLevel");
/*     */     }
/* 733 */     if (((Advantage)advantages.get(i)).AdvisorPoolSize != null) {
/* 734 */       return Game.lang.get("AdvisorPool");
/*     */     }
/* 736 */     if (((Advantage)advantages.get(i)).MaxNumberOfLoans != null) {
/* 737 */       return Game.lang.get("MaximumNumberOfLoans");
/*     */     }
/* 739 */     if (((Advantage)advantages.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals != null) {
/* 740 */       return Game.lang.get("MaximumLevelOfTheMilitaryAcademyForGenerals");
/*     */     }
/* 742 */     if (((Advantage)advantages.get(i)).MaximumLevelOfTheMilitaryAcademy != null) {
/* 743 */       return Game.lang.get("MaximumLevelOfTheMilitaryAcademy");
/*     */     }
/* 745 */     if (((Advantage)advantages.get(i)).MaximumLevelOfTheSupremeCourt != null) {
/* 746 */       return Game.lang.get("MaximumLevelOfTheSupremeCourt");
/*     */     }
/* 748 */     if (((Advantage)advantages.get(i)).MaximumLevelOfCapitalCity != null) {
/* 749 */       return Game.lang.get("MaximumLevelOfCapitalCity");
/*     */     }
/* 751 */     if (((Advantage)advantages.get(i)).AggressiveExpansion != null) {
/* 752 */       return Game.lang.get("AggressiveExpansion");
/*     */     }
/* 754 */     if (((Advantage)advantages.get(i)).DiseaseDeathRate != null) {
/* 755 */       return Game.lang.get("DiseasesDeathRate");
/*     */     }
/* 757 */     if (((Advantage)advantages.get(i)).ManpowerRecoveryFromADisbandedArmy != null) {
/* 758 */       return Game.lang.get("ManpowerRecoveryFromADisbandedArmy");
/*     */     }
/* 760 */     if (((Advantage)advantages.get(i)).AdvisorCost != null) {
/* 761 */       return Game.lang.get("AdvisorCost");
/*     */     }
/* 763 */     if (((Advantage)advantages.get(i)).GeneralCost != null) {
/* 764 */       return Game.lang.get("GeneralCost");
/*     */     }
/* 766 */     if (((Advantage)advantages.get(i)).Discipline != null) {
/* 767 */       return Game.lang.get("Discipline");
/*     */     }
/* 769 */     if (((Advantage)advantages.get(i)).MaximumAmountOfGold != null) {
/* 770 */       return Game.lang.get("MaximumAmountOfGold");
/*     */     }
/* 772 */     if (((Advantage)advantages.get(i)).MaximumAmountOfGold_Percentage != null) {
/* 773 */       return Game.lang.get("MaximumAmountOfGold");
/*     */     }
/* 775 */     if (((Advantage)advantages.get(i)).Loot != null) {
/* 776 */       return Game.lang.get("Loot");
/*     */     }
/* 778 */     if (((Advantage)advantages.get(i)).BattleWidth != null) {
/* 779 */       return Game.lang.get("BattleWidth");
/*     */     }
/* 781 */     if (((Advantage)advantages.get(i)).RegimentsLimit != null) {
/* 782 */       return Game.lang.get("RegimentsLimit");
/*     */     }
/* 784 */     if (((Advantage)advantages.get(i)).AllCharactersLifeExpectancy != null) {
/* 785 */       return Game.lang.get("AllCharactersLifeExpectancy");
/*     */     }
/*     */     
/* 788 */     return "--";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\AdvantagesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */