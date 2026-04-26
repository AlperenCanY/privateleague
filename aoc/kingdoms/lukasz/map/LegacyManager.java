/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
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
/*     */ 
/*     */ 
/*     */ public class LegacyManager
/*     */ {
/*  21 */   public static List<String> legacyGroups = new ArrayList<>();
/*  22 */   public static int iLegacyGroupsSize = 0;
/*     */   
/*  24 */   public static List<Image> legacyImages = new ArrayList<>();
/*     */   
/*  26 */   public static List<Legacy> legacies = new ArrayList<>();
/*  27 */   public static int iLegaciesSize = 0;
/*     */   
/*  29 */   public static int minLegacyCost = 999666;
/*     */   
/*  31 */   public static List<Integer> numOfLegaciesInGroup = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateCivBonuses(int i, int level, int iCivID) {
/*  36 */     updateCivBonuses(i, level, iCivID, false);
/*     */   }
/*     */   
/*     */   public static final void updateCivBonuses(int i, int level, int iCivID, boolean load) {
/*  40 */     if (((Legacy)legacies.get(i)).TaxEfficiency != null) {
/*  41 */       (Game.getCiv(iCivID)).civBonuses.TaxEfficiency += ((Legacy)legacies.get(i)).TaxEfficiency[level];
/*     */       
/*  43 */       if (level > 0 && !load) {
/*  44 */         (Game.getCiv(iCivID)).civBonuses.TaxEfficiency -= ((Legacy)legacies.get(i)).TaxEfficiency[level - 1];
/*     */       }
/*     */     } 
/*  47 */     if (((Legacy)legacies.get(i)).ProvinceMaintenance != null) {
/*  48 */       (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance += ((Legacy)legacies.get(i)).ProvinceMaintenance[level];
/*     */       
/*  50 */       if (level > 0 && !load) {
/*  51 */         (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance -= ((Legacy)legacies.get(i)).ProvinceMaintenance[level - 1];
/*     */       }
/*     */     } 
/*  54 */     if (((Legacy)legacies.get(i)).BuildingsMaintenanceCost != null) {
/*  55 */       (Game.getCiv(iCivID)).civBonuses.BuildingsMaintenanceCost += ((Legacy)legacies.get(i)).BuildingsMaintenanceCost[level];
/*     */       
/*  57 */       if (level > 0 && !load) {
/*  58 */         (Game.getCiv(iCivID)).civBonuses.BuildingsMaintenanceCost -= ((Legacy)legacies.get(i)).BuildingsMaintenanceCost[level - 1];
/*     */       }
/*     */     } 
/*  61 */     if (((Legacy)legacies.get(i)).ConstructionTime != null) {
/*  62 */       (Game.getCiv(iCivID)).civBonuses.ConstructionTime += ((Legacy)legacies.get(i)).ConstructionTime[level];
/*     */       
/*  64 */       if (level > 0 && !load) {
/*  65 */         (Game.getCiv(iCivID)).civBonuses.ConstructionTime -= ((Legacy)legacies.get(i)).ConstructionTime[level - 1];
/*     */       }
/*     */     } 
/*     */     
/*  69 */     if (((Legacy)legacies.get(i)).ConstructionCost != null) {
/*  70 */       (Game.getCiv(iCivID)).civBonuses.ConstructionCost += ((Legacy)legacies.get(i)).ConstructionCost[level];
/*     */       
/*  72 */       if (level > 0 && !load) {
/*  73 */         (Game.getCiv(iCivID)).civBonuses.ConstructionCost -= ((Legacy)legacies.get(i)).ConstructionCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/*  77 */     if (((Legacy)legacies.get(i)).AdministrationBuildingsCost != null) {
/*  78 */       (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost += ((Legacy)legacies.get(i)).AdministrationBuildingsCost[level];
/*     */       
/*  80 */       if (level > 0 && !load) {
/*  81 */         (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost -= ((Legacy)legacies.get(i)).AdministrationBuildingsCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/*  85 */     if (((Legacy)legacies.get(i)).MilitaryBuildingsCost != null) {
/*  86 */       (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost += ((Legacy)legacies.get(i)).MilitaryBuildingsCost[level];
/*     */       
/*  88 */       if (level > 0 && !load) {
/*  89 */         (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost -= ((Legacy)legacies.get(i)).MilitaryBuildingsCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/*  93 */     if (((Legacy)legacies.get(i)).EconomyBuildingsCost != null) {
/*  94 */       (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost += ((Legacy)legacies.get(i)).EconomyBuildingsCost[level];
/*     */       
/*  96 */       if (level > 0 && !load) {
/*  97 */         (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost -= ((Legacy)legacies.get(i)).EconomyBuildingsCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 101 */     if (((Legacy)legacies.get(i)).WonderConstructionCost != null) {
/* 102 */       (Game.getCiv(iCivID)).civBonuses.WonderConstructionCost += ((Legacy)legacies.get(i)).WonderConstructionCost[level];
/*     */       
/* 104 */       if (level > 0 && !load) {
/* 105 */         (Game.getCiv(iCivID)).civBonuses.WonderConstructionCost -= ((Legacy)legacies.get(i)).WonderConstructionCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 109 */     if (((Legacy)legacies.get(i)).MaxManpower != null) {
/* 110 */       (Game.getCiv(iCivID)).civBonuses.MaxManpower += ((Legacy)legacies.get(i)).MaxManpower[level];
/*     */       
/* 112 */       if (level > 0 && !load) {
/* 113 */         (Game.getCiv(iCivID)).civBonuses.MaxManpower -= ((Legacy)legacies.get(i)).MaxManpower[level - 1];
/*     */       }
/*     */       
/* 116 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     } 
/*     */     
/* 119 */     if (((Legacy)legacies.get(i)).ManpowerRecoverySpeed != null) {
/* 120 */       (Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed += ((Legacy)legacies.get(i)).ManpowerRecoverySpeed[level];
/*     */       
/* 122 */       if (level > 0 && !load) {
/* 123 */         (Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed -= ((Legacy)legacies.get(i)).ManpowerRecoverySpeed[level - 1];
/*     */       }
/*     */       
/* 126 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     } 
/*     */     
/* 129 */     if (((Legacy)legacies.get(i)).Research != null) {
/* 130 */       (Game.getCiv(iCivID)).civBonuses.Research += ((Legacy)legacies.get(i)).Research[level];
/*     */       
/* 132 */       if (level > 0 && !load) {
/* 133 */         (Game.getCiv(iCivID)).civBonuses.Research -= ((Legacy)legacies.get(i)).Research[level - 1];
/*     */       }
/*     */       
/* 136 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/* 137 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 140 */     if (((Legacy)legacies.get(i)).ResearchPoints != null) {
/* 141 */       (Game.getCiv(iCivID)).civBonuses.ResearchPoints += ((Legacy)legacies.get(i)).ResearchPoints[level];
/*     */       
/* 143 */       if (level > 0 && !load) {
/* 144 */         (Game.getCiv(iCivID)).civBonuses.ResearchPoints -= ((Legacy)legacies.get(i)).ResearchPoints[level - 1];
/*     */       }
/*     */       
/* 147 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/*     */     } 
/*     */     
/* 150 */     if (((Legacy)legacies.get(i)).Devastation != null) {
/* 151 */       (Game.getCiv(iCivID)).civBonuses.Devastation += ((Legacy)legacies.get(i)).Devastation[level];
/*     */       
/* 153 */       if (level > 0 && !load) {
/* 154 */         (Game.getCiv(iCivID)).civBonuses.Devastation -= ((Legacy)legacies.get(i)).Devastation[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 158 */     if (((Legacy)legacies.get(i)).BuildingSlot != null) {
/* 159 */       (Game.getCiv(iCivID)).civBonuses.BuildingSlot += ((Legacy)legacies.get(i)).BuildingSlot[level];
/*     */       
/* 161 */       if (level > 0 && !load) {
/* 162 */         (Game.getCiv(iCivID)).civBonuses.BuildingSlot -= ((Legacy)legacies.get(i)).BuildingSlot[level - 1];
/*     */       }
/*     */       
/* 165 */       Game.getCiv(iCivID).updateBuildingLimit();
/*     */     } 
/*     */     
/* 168 */     if (((Legacy)legacies.get(i)).MaxInfrastructure != null) {
/* 169 */       (Game.getCiv(iCivID)).civBonuses.MaxInfrastructure += ((Legacy)legacies.get(i)).MaxInfrastructure[level];
/*     */       
/* 171 */       if (level > 0 && !load) {
/* 172 */         (Game.getCiv(iCivID)).civBonuses.MaxInfrastructure -= ((Legacy)legacies.get(i)).MaxInfrastructure[level - 1];
/*     */       }
/*     */       
/* 175 */       Game.getCiv(iCivID).updateInfrastructureMax();
/*     */     } 
/*     */ 
/*     */     
/* 179 */     if (((Legacy)legacies.get(i)).GrowthRate != null) {
/* 180 */       (Game.getCiv(iCivID)).civBonuses.GrowthRate += ((Legacy)legacies.get(i)).GrowthRate[level];
/*     */       
/* 182 */       if (level > 0 && !load) {
/* 183 */         (Game.getCiv(iCivID)).civBonuses.GrowthRate -= ((Legacy)legacies.get(i)).GrowthRate[level - 1];
/*     */       }
/*     */       
/* 186 */       Game.getCiv(iCivID).updateResearchPerMonth();
/* 187 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 190 */     if (((Legacy)legacies.get(i)).IncomeProduction != null) {
/* 191 */       (Game.getCiv(iCivID)).civBonuses.IncomeProduction += ((Legacy)legacies.get(i)).IncomeProduction[level];
/*     */       
/* 193 */       if (level > 0 && !load) {
/* 194 */         (Game.getCiv(iCivID)).civBonuses.IncomeProduction -= ((Legacy)legacies.get(i)).IncomeProduction[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 198 */     if (((Legacy)legacies.get(i)).ProductionEfficiency != null) {
/* 199 */       (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency += ((Legacy)legacies.get(i)).ProductionEfficiency[level];
/*     */       
/* 201 */       if (level > 0 && !load) {
/* 202 */         (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency -= ((Legacy)legacies.get(i)).ProductionEfficiency[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 206 */     if (((Legacy)legacies.get(i)).InvestInEconomyCost != null) {
/* 207 */       (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost += ((Legacy)legacies.get(i)).InvestInEconomyCost[level];
/*     */       
/* 209 */       if (level > 0 && !load) {
/* 210 */         (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost -= ((Legacy)legacies.get(i)).InvestInEconomyCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 214 */     if (((Legacy)legacies.get(i)).IncreaseTaxEfficiencyCost != null) {
/* 215 */       (Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost += ((Legacy)legacies.get(i)).IncreaseTaxEfficiencyCost[level];
/*     */       
/* 217 */       if (level > 0 && !load) {
/* 218 */         (Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost -= ((Legacy)legacies.get(i)).IncreaseTaxEfficiencyCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 222 */     if (((Legacy)legacies.get(i)).IncreaseGrowthRateCost != null) {
/* 223 */       (Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost += ((Legacy)legacies.get(i)).IncreaseGrowthRateCost[level];
/*     */       
/* 225 */       if (level > 0 && !load) {
/* 226 */         (Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost -= ((Legacy)legacies.get(i)).IncreaseGrowthRateCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 230 */     if (((Legacy)legacies.get(i)).DevelopInfrastructureCost != null) {
/* 231 */       (Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost += ((Legacy)legacies.get(i)).DevelopInfrastructureCost[level];
/*     */       
/* 233 */       if (level > 0 && !load) {
/* 234 */         (Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost -= ((Legacy)legacies.get(i)).DevelopInfrastructureCost[level - 1];
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 240 */     if (((Legacy)legacies.get(i)).GeneralAttack != null) {
/* 241 */       (Game.getCiv(iCivID)).civBonuses.GeneralAttack += ((Legacy)legacies.get(i)).GeneralAttack[level];
/*     */       
/* 243 */       if (level > 0 && !load) {
/* 244 */         (Game.getCiv(iCivID)).civBonuses.GeneralAttack -= ((Legacy)legacies.get(i)).GeneralAttack[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 248 */     if (((Legacy)legacies.get(i)).GeneralDefense != null) {
/* 249 */       (Game.getCiv(iCivID)).civBonuses.GeneralDefense += ((Legacy)legacies.get(i)).GeneralDefense[level];
/*     */       
/* 251 */       if (level > 0 && !load) {
/* 252 */         (Game.getCiv(iCivID)).civBonuses.GeneralDefense -= ((Legacy)legacies.get(i)).GeneralDefense[level - 1];
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 257 */     if (((Legacy)legacies.get(i)).UnitsAttack != null) {
/* 258 */       (Game.getCiv(iCivID)).civBonuses.UnitsAttack += ((Legacy)legacies.get(i)).UnitsAttack[level];
/*     */       
/* 260 */       if (level > 0 && !load) {
/* 261 */         (Game.getCiv(iCivID)).civBonuses.UnitsAttack -= ((Legacy)legacies.get(i)).UnitsAttack[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 265 */     if (((Legacy)legacies.get(i)).UnitsDefense != null) {
/* 266 */       (Game.getCiv(iCivID)).civBonuses.UnitsDefense += ((Legacy)legacies.get(i)).UnitsDefense[level];
/*     */       
/* 268 */       if (level > 0 && !load) {
/* 269 */         (Game.getCiv(iCivID)).civBonuses.UnitsDefense -= ((Legacy)legacies.get(i)).UnitsDefense[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 273 */     if (((Legacy)legacies.get(i)).MaxMorale != null) {
/* 274 */       (Game.getCiv(iCivID)).civBonuses.MaxMorale += ((Legacy)legacies.get(i)).MaxMorale[level];
/*     */       
/* 276 */       if (level > 0 && !load) {
/* 277 */         (Game.getCiv(iCivID)).civBonuses.MaxMorale -= ((Legacy)legacies.get(i)).MaxMorale[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 281 */     if (((Legacy)legacies.get(i)).ArmyMovementSpeed != null) {
/* 282 */       (Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed += ((Legacy)legacies.get(i)).ArmyMovementSpeed[level];
/*     */       
/* 284 */       if (level > 0 && !load) {
/* 285 */         (Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed -= ((Legacy)legacies.get(i)).ArmyMovementSpeed[level - 1];
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 290 */     if (((Legacy)legacies.get(i)).SiegeEffectiveness != null) {
/* 291 */       (Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness += ((Legacy)legacies.get(i)).SiegeEffectiveness[level];
/*     */       
/* 293 */       if (level > 0 && !load) {
/* 294 */         (Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness -= ((Legacy)legacies.get(i)).SiegeEffectiveness[level - 1];
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 299 */     if (((Legacy)legacies.get(i)).ImproveRelationsModifier != null) {
/* 300 */       (Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier += ((Legacy)legacies.get(i)).ImproveRelationsModifier[level];
/*     */       
/* 302 */       if (level > 0 && !load) {
/* 303 */         (Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier -= ((Legacy)legacies.get(i)).ImproveRelationsModifier[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 307 */     if (((Legacy)legacies.get(i)).IncomeFromVassals != null) {
/* 308 */       (Game.getCiv(iCivID)).civBonuses.IncomeFromVassals += ((Legacy)legacies.get(i)).IncomeFromVassals[level];
/*     */       
/* 310 */       if (level > 0 && !load) {
/* 311 */         (Game.getCiv(iCivID)).civBonuses.IncomeFromVassals -= ((Legacy)legacies.get(i)).IncomeFromVassals[level - 1];
/*     */       }
/*     */       
/* 314 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 317 */     if (((Legacy)legacies.get(i)).DiplomacyPoints != null) {
/* 318 */       (Game.getCiv(iCivID)).civBonuses.DiplomacyPoints += ((Legacy)legacies.get(i)).DiplomacyPoints[level];
/*     */       
/* 320 */       if (level > 0 && !load) {
/* 321 */         (Game.getCiv(iCivID)).civBonuses.DiplomacyPoints -= ((Legacy)legacies.get(i)).DiplomacyPoints[level - 1];
/*     */       }
/*     */       
/* 324 */       Game.getCiv(iCivID).updateDiplomacyPerMonth();
/*     */     } 
/*     */ 
/*     */     
/* 328 */     if (((Legacy)legacies.get(i)).LoanInterest != null) {
/* 329 */       (Game.getCiv(iCivID)).civBonuses.LoanInterest += ((Legacy)legacies.get(i)).LoanInterest[level];
/*     */       
/* 331 */       if (level > 0 && !load) {
/* 332 */         (Game.getCiv(iCivID)).civBonuses.LoanInterest -= ((Legacy)legacies.get(i)).LoanInterest[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 336 */     if (((Legacy)legacies.get(i)).MaxNumberOfLoans != null) {
/* 337 */       (Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans += ((Legacy)legacies.get(i)).MaxNumberOfLoans[level];
/*     */       
/* 339 */       if (level > 0 && !load) {
/* 340 */         (Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans -= ((Legacy)legacies.get(i)).MaxNumberOfLoans[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 344 */     if (((Legacy)legacies.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals != null) {
/* 345 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals += ((Legacy)legacies.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[level];
/*     */       
/* 347 */       if (level > 0 && !load) {
/* 348 */         (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals -= ((Legacy)legacies.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 352 */     if (((Legacy)legacies.get(i)).MaximumLevelOfTheMilitaryAcademy != null) {
/* 353 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy += ((Legacy)legacies.get(i)).MaximumLevelOfTheMilitaryAcademy[level];
/*     */       
/* 355 */       if (level > 0 && !load) {
/* 356 */         (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy -= ((Legacy)legacies.get(i)).MaximumLevelOfTheMilitaryAcademy[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 360 */     if (((Legacy)legacies.get(i)).MaximumLevelOfTheSupremeCourt != null) {
/* 361 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt += ((Legacy)legacies.get(i)).MaximumLevelOfTheSupremeCourt[level];
/*     */       
/* 363 */       if (level > 0 && !load) {
/* 364 */         (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt -= ((Legacy)legacies.get(i)).MaximumLevelOfTheSupremeCourt[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 368 */     if (((Legacy)legacies.get(i)).MaximumLevelOfCapitalCity != null) {
/* 369 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity += ((Legacy)legacies.get(i)).MaximumLevelOfCapitalCity[level];
/*     */       
/* 371 */       if (level > 0 && !load) {
/* 372 */         (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity -= ((Legacy)legacies.get(i)).MaximumLevelOfCapitalCity[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 376 */     if (((Legacy)legacies.get(i)).RecruitmentTime != null) {
/* 377 */       (Game.getCiv(iCivID)).civBonuses.RecruitmentTime += ((Legacy)legacies.get(i)).RecruitmentTime[level];
/*     */       
/* 379 */       if (level > 0 && !load) {
/* 380 */         (Game.getCiv(iCivID)).civBonuses.RecruitmentTime -= ((Legacy)legacies.get(i)).RecruitmentTime[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 384 */     if (((Legacy)legacies.get(i)).MaxNumOfAlliances != null) {
/* 385 */       (Game.getCiv(iCivID)).civBonuses.MaxNumOfAlliances += ((Legacy)legacies.get(i)).MaxNumOfAlliances[level];
/*     */       
/* 387 */       if (level > 0 && !load) {
/* 388 */         (Game.getCiv(iCivID)).civBonuses.MaxNumOfAlliances -= ((Legacy)legacies.get(i)).MaxNumOfAlliances[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 392 */     if (((Legacy)legacies.get(i)).AdvisorMaxLevel != null) {
/* 393 */       (Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel += ((Legacy)legacies.get(i)).AdvisorMaxLevel[level];
/*     */       
/* 395 */       if (level > 0 && !load) {
/* 396 */         (Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel -= ((Legacy)legacies.get(i)).AdvisorMaxLevel[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 400 */     if (((Legacy)legacies.get(i)).AdvisorPoolSize != null) {
/* 401 */       (Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize += ((Legacy)legacies.get(i)).AdvisorPoolSize[level];
/*     */       
/* 403 */       if (level > 0 && !load) {
/* 404 */         (Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize -= ((Legacy)legacies.get(i)).AdvisorPoolSize[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 408 */     if (((Legacy)legacies.get(i)).AdvisorCost != null) {
/* 409 */       (Game.getCiv(iCivID)).civBonuses.AdvisorCost += ((Legacy)legacies.get(i)).AdvisorCost[level];
/*     */       
/* 411 */       if (level > 0 && !load) {
/* 412 */         (Game.getCiv(iCivID)).civBonuses.AdvisorCost -= ((Legacy)legacies.get(i)).AdvisorCost[level - 1];
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 417 */     if (((Legacy)legacies.get(i)).GeneralCost != null) {
/* 418 */       (Game.getCiv(iCivID)).civBonuses.GeneralCost += ((Legacy)legacies.get(i)).GeneralCost[level];
/*     */       
/* 420 */       if (level > 0 && !load) {
/* 421 */         (Game.getCiv(iCivID)).civBonuses.GeneralCost -= ((Legacy)legacies.get(i)).GeneralCost[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 425 */     if (((Legacy)legacies.get(i)).AggressiveExpansion != null) {
/* 426 */       (Game.getCiv(iCivID)).civBonuses.AggressiveExpansion += ((Legacy)legacies.get(i)).AggressiveExpansion[level];
/*     */       
/* 428 */       if (level > 0 && !load) {
/* 429 */         (Game.getCiv(iCivID)).civBonuses.AggressiveExpansion -= ((Legacy)legacies.get(i)).AggressiveExpansion[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 433 */     if (((Legacy)legacies.get(i)).DiseaseDeathRate != null) {
/* 434 */       (Game.getCiv(iCivID)).civBonuses.DiseaseDeathRate += ((Legacy)legacies.get(i)).DiseaseDeathRate[level];
/*     */       
/* 436 */       if (level > 0 && !load) {
/* 437 */         (Game.getCiv(iCivID)).civBonuses.DiseaseDeathRate -= ((Legacy)legacies.get(i)).DiseaseDeathRate[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 441 */     if (((Legacy)legacies.get(i)).Discipline != null) {
/* 442 */       (Game.getCiv(iCivID)).civBonuses.Discipline += ((Legacy)legacies.get(i)).Discipline[level];
/*     */       
/* 444 */       if (level > 0 && !load) {
/* 445 */         (Game.getCiv(iCivID)).civBonuses.Discipline -= ((Legacy)legacies.get(i)).Discipline[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 449 */     if (((Legacy)legacies.get(i)).MaximumAmountOfGold != null) {
/* 450 */       (Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold += ((Legacy)legacies.get(i)).MaximumAmountOfGold[level];
/*     */       
/* 452 */       if (level > 0 && !load) {
/* 453 */         (Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold -= ((Legacy)legacies.get(i)).MaximumAmountOfGold[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 457 */     if (((Legacy)legacies.get(i)).Loot != null) {
/* 458 */       (Game.getCiv(iCivID)).civBonuses.Loot += ((Legacy)legacies.get(i)).Loot[level];
/*     */       
/* 460 */       if (level > 0 && !load) {
/* 461 */         (Game.getCiv(iCivID)).civBonuses.Loot -= ((Legacy)legacies.get(i)).Loot[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 465 */     if (((Legacy)legacies.get(i)).ManpowerRecoveryFromADisbandedArmy != null) {
/* 466 */       (Game.getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy += ((Legacy)legacies.get(i)).ManpowerRecoveryFromADisbandedArmy[level];
/*     */       
/* 468 */       if (level > 0 && !load) {
/* 469 */         (Game.getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy -= ((Legacy)legacies.get(i)).ManpowerRecoveryFromADisbandedArmy[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 473 */     if (((Legacy)legacies.get(i)).BattleWidth != null) {
/* 474 */       (Game.getCiv(iCivID)).civBonuses.BattleWidth += ((Legacy)legacies.get(i)).BattleWidth[level];
/*     */       
/* 476 */       if (level > 0 && !load) {
/* 477 */         (Game.getCiv(iCivID)).civBonuses.BattleWidth -= ((Legacy)legacies.get(i)).BattleWidth[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 481 */     if (((Legacy)legacies.get(i)).RegimentsLimit != null) {
/* 482 */       (Game.getCiv(iCivID)).civBonuses.RegimentsLimit += ((Legacy)legacies.get(i)).RegimentsLimit[level];
/*     */       
/* 484 */       if (level > 0 && !load) {
/* 485 */         (Game.getCiv(iCivID)).civBonuses.RegimentsLimit -= ((Legacy)legacies.get(i)).RegimentsLimit[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 489 */     if (((Legacy)legacies.get(i)).AllCharactersLifeExpectancy != null) {
/* 490 */       (Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy += ((Legacy)legacies.get(i)).AllCharactersLifeExpectancy[level];
/*     */       
/* 492 */       if (level > 0 && !load) {
/* 493 */         (Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy -= ((Legacy)legacies.get(i)).AllCharactersLifeExpectancy[level - 1];
/*     */       }
/*     */     } 
/*     */     
/* 497 */     Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ConfigLegacyData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Legacy;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Legacy
/*     */   {
/*     */     public String Name;
/*     */     
/*     */     public int ImageID;
/*     */     
/*     */     public int GroupID;
/*     */     
/*     */     public int[] CostLegacy;
/*     */     
/*     */     public int[] AI;
/*     */     
/*     */     public float[] ConstructionCost;
/*     */     
/*     */     public float[] AdministrationBuildingsCost;
/*     */     
/*     */     public float[] MilitaryBuildingsCost;
/*     */     
/*     */     public float[] EconomyBuildingsCost;
/*     */     
/*     */     public float[] WonderConstructionCost;
/*     */     
/*     */     public float[] ConstructionTime;
/*     */     
/*     */     public float[] TaxEfficiency;
/*     */     
/*     */     public float[] ProvinceMaintenance;
/*     */     
/*     */     public float[] BuildingsMaintenanceCost;
/*     */     
/*     */     public float[] ManpowerRecoverySpeed;
/*     */     
/*     */     public int[] MaxManpower;
/*     */     
/*     */     public float[] Research;
/*     */     
/*     */     public float[] ResearchPoints;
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
/*     */     public float[] IncreaseTaxEfficiencyCost;
/*     */     public float[] IncreaseGrowthRateCost;
/*     */     public float[] DevelopInfrastructureCost;
/*     */     public int[] GeneralAttack;
/*     */     public int[] GeneralDefense;
/*     */     public int[] UnitsAttack;
/*     */     public int[] UnitsDefense;
/*     */     public float[] MaxMorale;
/*     */     public float[] ArmyMovementSpeed;
/*     */     public float[] SiegeEffectiveness;
/*     */     public float[] ImproveRelationsModifier;
/*     */     public float[] IncomeFromVassals;
/*     */     public float[] LoanInterest;
/*     */     public float[] DiplomacyPoints;
/*     */     public float[] RecruitmentTime;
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
/*     */     public float[] Loot;
/*     */     public int[] AllCharactersLifeExpectancy;
/*     */     public int[] RegimentsLimit;
/*     */   }
/*     */   
/*     */   public static final void loadLegacies() {
/* 597 */     FileHandle tempFileT = FileManager.loadFile("game/legacies/LegaciesGroups.txt");
/* 598 */     String[] tGroups = tempFileT.readString().split(";");
/*     */     int i;
/* 600 */     for (i = 0; i < tGroups.length; i++) {
/* 601 */       legacyGroups.add(Game.lang.get(tGroups[i]));
/*     */     }
/* 603 */     iLegacyGroupsSize = legacyGroups.size();
/*     */     
/*     */     try {
/* 606 */       FileHandle fileList = FileManager.loadFile("game/legacies/Legacies.json");
/*     */       
/* 608 */       String fileContent = fileList.readString();
/* 609 */       Json json = new Json();
/*     */       
/* 611 */       json.setElementType(ConfigLegacyData.class, "Legacy", Legacy.class);
/* 612 */       ConfigLegacyData data = (ConfigLegacyData)json.fromJson(ConfigLegacyData.class, fileContent);
/*     */       
/* 614 */       for (Object e : data.Legacy) {
/* 615 */         legacies.add((Legacy)e);
/*     */       }
/* 617 */     } catch (GdxRuntimeException ex) {
/* 618 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/* 620 */     iLegaciesSize = legacies.size();
/*     */ 
/*     */     
/* 623 */     for (i = 0; i < iLegacyGroupsSize; i++) {
/* 624 */       numOfLegaciesInGroup.add(Integer.valueOf(0));
/*     */     }
/*     */     
/* 627 */     for (i = 0; i < iLegaciesSize; i++) {
/* 628 */       numOfLegaciesInGroup.set(((Legacy)legacies.get(i)).GroupID, Integer.valueOf(((Integer)numOfLegaciesInGroup.get(((Legacy)legacies.get(i)).GroupID)).intValue() + 1));
/*     */     }
/*     */     
/* 631 */     for (i = 0; i < iLegaciesSize; i++) {
/* 632 */       for (int j = ((Legacy)legacies.get(i)).CostLegacy.length - 1; j >= 0; j--) {
/* 633 */         if (((Legacy)legacies.get(i)).CostLegacy[j] < minLegacyCost) {
/* 634 */           minLegacyCost = ((Legacy)legacies.get(i)).CostLegacy[j];
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 639 */     loadLegacyImages();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadLegacyImages() {
/* 645 */     FileHandle tempFileT = FileManager.loadFile("game/legacies/legaciesImages/numOfImages.txt");
/* 646 */     int numOfImages = Integer.parseInt(tempFileT.readString());
/*     */     
/* 648 */     for (int i = 0; i < numOfImages; i++) {
/* 649 */       if (FileManager.loadFile("game/legacies/legaciesImages/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/* 650 */         legacyImages.add(new Image(ImageManager.loadTexture_RGB888("game/legacies/legaciesImages/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } else {
/*     */         
/* 653 */         legacyImages.add(new Image(ImageManager.loadTexture_RGB888("game/legacies/legaciesImages/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\LegacyManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */