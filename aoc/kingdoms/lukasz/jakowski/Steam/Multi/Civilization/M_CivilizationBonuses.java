/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_CivilizationBonuses
/*     */ {
/*     */   public static ByteBuffer serializeBonuses(CivilizationBonuses bonuses) {
/*     */     try {
/*  13 */       ByteBuffer buffer = ByteBuffer.allocate(672);
/*     */ 
/*     */       
/*  16 */       buffer.putInt(0);
/*     */       
/*  18 */       int fieldCount = 0;
/*     */       
/*  20 */       if (bonuses.TempTurnID != 0.0F) {
/*  21 */         buffer.putInt(M_CivilizationBonusesList.TempTurnID.getId());
/*  22 */         buffer.putInt(bonuses.TempTurnID);
/*  23 */         fieldCount++;
/*     */       } 
/*     */       
/*  26 */       if (bonuses.MonthlyIncome != 0.0F) {
/*  27 */         buffer.putInt(M_CivilizationBonusesList.MonthlyIncome.getId());
/*  28 */         buffer.putFloat(bonuses.MonthlyIncome);
/*  29 */         fieldCount++;
/*     */       } 
/*     */       
/*  32 */       if (bonuses.TaxEfficiency != 0.0F) {
/*  33 */         buffer.putInt(M_CivilizationBonusesList.TaxEfficiency.getId());
/*  34 */         buffer.putFloat(bonuses.TaxEfficiency);
/*  35 */         fieldCount++;
/*     */       } 
/*     */       
/*  38 */       if (bonuses.ProvinceMaintenance != 0.0F) {
/*  39 */         buffer.putInt(M_CivilizationBonusesList.ProvinceMaintenance.getId());
/*  40 */         buffer.putFloat(bonuses.ProvinceMaintenance);
/*  41 */         fieldCount++;
/*     */       } 
/*     */       
/*  44 */       if (bonuses.BuildingsMaintenanceCost != 0.0F) {
/*  45 */         buffer.putInt(M_CivilizationBonusesList.BuildingsMaintenanceCost.getId());
/*  46 */         buffer.putFloat(bonuses.BuildingsMaintenanceCost);
/*  47 */         fieldCount++;
/*     */       } 
/*     */       
/*  50 */       if (bonuses.GrowthRate != 0.0F) {
/*  51 */         buffer.putInt(M_CivilizationBonusesList.GrowthRate.getId());
/*  52 */         buffer.putFloat(bonuses.GrowthRate);
/*  53 */         fieldCount++;
/*     */       } 
/*     */       
/*  56 */       if (bonuses.MaintenanceCost != 0.0F) {
/*  57 */         buffer.putInt(M_CivilizationBonusesList.MaintenanceCost.getId());
/*  58 */         buffer.putFloat(bonuses.MaintenanceCost);
/*  59 */         fieldCount++;
/*     */       } 
/*     */       
/*  62 */       if (bonuses.ProductionEfficiency != 0.0F) {
/*  63 */         buffer.putInt(M_CivilizationBonusesList.ProductionEfficiency.getId());
/*  64 */         buffer.putFloat(bonuses.ProductionEfficiency);
/*  65 */         fieldCount++;
/*     */       } 
/*     */       
/*  68 */       if (bonuses.IncomeProduction != 0.0F) {
/*  69 */         buffer.putInt(M_CivilizationBonusesList.IncomeProduction.getId());
/*  70 */         buffer.putFloat(bonuses.IncomeProduction);
/*  71 */         fieldCount++;
/*     */       } 
/*     */       
/*  74 */       if (bonuses.IncomeTaxation != 0.0F) {
/*  75 */         buffer.putInt(M_CivilizationBonusesList.IncomeTaxation.getId());
/*  76 */         buffer.putFloat(bonuses.IncomeTaxation);
/*  77 */         fieldCount++;
/*     */       } 
/*     */       
/*  80 */       if (bonuses.IncomeEconomy != 0.0F) {
/*  81 */         buffer.putInt(M_CivilizationBonusesList.IncomeEconomy.getId());
/*  82 */         buffer.putFloat(bonuses.IncomeEconomy);
/*  83 */         fieldCount++;
/*     */       } 
/*     */       
/*  86 */       if (bonuses.MonthlyLegacy != 0.0F) {
/*  87 */         buffer.putInt(M_CivilizationBonusesList.MonthlyLegacy.getId());
/*  88 */         buffer.putFloat(bonuses.MonthlyLegacy);
/*  89 */         fieldCount++;
/*     */       } 
/*     */       
/*  92 */       if (bonuses.MonthlyLegacy_Percentage != 0.0F) {
/*  93 */         buffer.putInt(M_CivilizationBonusesList.MonthlyLegacy_Percentage.getId());
/*  94 */         buffer.putFloat(bonuses.MonthlyLegacy_Percentage);
/*  95 */         fieldCount++;
/*     */       } 
/*     */       
/*  98 */       if (bonuses.MaxManpower != 0.0F) {
/*  99 */         buffer.putInt(M_CivilizationBonusesList.MaxManpower.getId());
/* 100 */         buffer.putFloat(bonuses.MaxManpower);
/* 101 */         fieldCount++;
/*     */       } 
/*     */       
/* 104 */       if (bonuses.MaxManpower_Percentage != 0.0F) {
/* 105 */         buffer.putInt(M_CivilizationBonusesList.MaxManpower_Percentage.getId());
/* 106 */         buffer.putFloat(bonuses.MaxManpower_Percentage);
/* 107 */         fieldCount++;
/*     */       } 
/*     */       
/* 110 */       if (bonuses.ManpowerRecoverySpeed != 0.0F) {
/* 111 */         buffer.putInt(M_CivilizationBonusesList.ManpowerRecoverySpeed.getId());
/* 112 */         buffer.putFloat(bonuses.ManpowerRecoverySpeed);
/* 113 */         fieldCount++;
/*     */       } 
/*     */       
/* 116 */       if (bonuses.ReinforcementSpeed != 0.0F) {
/* 117 */         buffer.putInt(M_CivilizationBonusesList.ReinforcementSpeed.getId());
/* 118 */         buffer.putFloat(bonuses.ReinforcementSpeed);
/* 119 */         fieldCount++;
/*     */       } 
/*     */       
/* 122 */       if (bonuses.ArmyMoraleRecovery != 0.0F) {
/* 123 */         buffer.putInt(M_CivilizationBonusesList.ArmyMoraleRecovery.getId());
/* 124 */         buffer.putFloat(bonuses.ArmyMoraleRecovery);
/* 125 */         fieldCount++;
/*     */       } 
/*     */       
/* 128 */       if (bonuses.WarScoreCost != 0.0F) {
/* 129 */         buffer.putInt(M_CivilizationBonusesList.WarScoreCost.getId());
/* 130 */         buffer.putFloat(bonuses.WarScoreCost);
/* 131 */         fieldCount++;
/*     */       } 
/*     */       
/* 134 */       if (bonuses.ArmyMaintenance != 0.0F) {
/* 135 */         buffer.putInt(M_CivilizationBonusesList.ArmyMaintenance.getId());
/* 136 */         buffer.putFloat(bonuses.ArmyMaintenance);
/* 137 */         fieldCount++;
/*     */       } 
/*     */       
/* 140 */       if (bonuses.RecruitmentTime != 0.0F) {
/* 141 */         buffer.putInt(M_CivilizationBonusesList.RecruitmentTime.getId());
/* 142 */         buffer.putFloat(bonuses.RecruitmentTime);
/* 143 */         fieldCount++;
/*     */       } 
/*     */       
/* 146 */       if (bonuses.RecruitArmyCost != 0.0F) {
/* 147 */         buffer.putInt(M_CivilizationBonusesList.RecruitArmyCost.getId());
/* 148 */         buffer.putFloat(bonuses.RecruitArmyCost);
/* 149 */         fieldCount++;
/*     */       } 
/*     */       
/* 152 */       if (bonuses.RecruitArmyFirstLineCost != 0.0F) {
/* 153 */         buffer.putInt(M_CivilizationBonusesList.RecruitArmyFirstLineCost.getId());
/* 154 */         buffer.putFloat(bonuses.RecruitArmyFirstLineCost);
/* 155 */         fieldCount++;
/*     */       } 
/*     */       
/* 158 */       if (bonuses.RecruitArmySecondLineCost != 0.0F) {
/* 159 */         buffer.putInt(M_CivilizationBonusesList.RecruitArmySecondLineCost.getId());
/* 160 */         buffer.putFloat(bonuses.RecruitArmySecondLineCost);
/* 161 */         fieldCount++;
/*     */       } 
/*     */       
/* 164 */       if (bonuses.Research != 0.0F) {
/* 165 */         buffer.putInt(M_CivilizationBonusesList.Research.getId());
/* 166 */         buffer.putFloat(bonuses.Research);
/* 167 */         fieldCount++;
/*     */       } 
/*     */       
/* 170 */       if (bonuses.ResearchPoints != 0.0F) {
/* 171 */         buffer.putInt(M_CivilizationBonusesList.ResearchPoints.getId());
/* 172 */         buffer.putFloat(bonuses.ResearchPoints);
/* 173 */         fieldCount++;
/*     */       } 
/*     */       
/* 176 */       if (bonuses.TechnologyCost != 0.0F) {
/* 177 */         buffer.putInt(M_CivilizationBonusesList.TechnologyCost.getId());
/* 178 */         buffer.putFloat(bonuses.TechnologyCost);
/* 179 */         fieldCount++;
/*     */       } 
/*     */       
/* 182 */       if (bonuses.ConstructionCost != 0.0F) {
/* 183 */         buffer.putInt(M_CivilizationBonusesList.ConstructionCost.getId());
/* 184 */         buffer.putFloat(bonuses.ConstructionCost);
/* 185 */         fieldCount++;
/*     */       } 
/*     */       
/* 188 */       if (bonuses.AdministrationBuildingsCost != 0.0F) {
/* 189 */         buffer.putInt(M_CivilizationBonusesList.AdministrationBuildingsCost.getId());
/* 190 */         buffer.putFloat(bonuses.AdministrationBuildingsCost);
/* 191 */         fieldCount++;
/*     */       } 
/*     */       
/* 194 */       if (bonuses.MilitaryBuildingsCost != 0.0F) {
/* 195 */         buffer.putInt(M_CivilizationBonusesList.MilitaryBuildingsCost.getId());
/* 196 */         buffer.putFloat(bonuses.MilitaryBuildingsCost);
/* 197 */         fieldCount++;
/*     */       } 
/*     */       
/* 200 */       if (bonuses.EconomyBuildingsCost != 0.0F) {
/* 201 */         buffer.putInt(M_CivilizationBonusesList.EconomyBuildingsCost.getId());
/* 202 */         buffer.putFloat(bonuses.EconomyBuildingsCost);
/* 203 */         fieldCount++;
/*     */       } 
/*     */       
/* 206 */       if (bonuses.WonderConstructionCost != 0.0F) {
/* 207 */         buffer.putInt(M_CivilizationBonusesList.WonderConstructionCost.getId());
/* 208 */         buffer.putFloat(bonuses.WonderConstructionCost);
/* 209 */         fieldCount++;
/*     */       } 
/*     */       
/* 212 */       if (bonuses.ConstructionTime != 0.0F) {
/* 213 */         buffer.putInt(M_CivilizationBonusesList.ConstructionTime.getId());
/* 214 */         buffer.putFloat(bonuses.ConstructionTime);
/* 215 */         fieldCount++;
/*     */       } 
/*     */       
/* 218 */       if (bonuses.BuildingSlot != 0.0F) {
/* 219 */         buffer.putInt(M_CivilizationBonusesList.BuildingSlot.getId());
/* 220 */         buffer.putInt(bonuses.BuildingSlot);
/* 221 */         fieldCount++;
/*     */       } 
/*     */       
/* 224 */       if (bonuses.MaxInfrastructure != 0.0F) {
/* 225 */         buffer.putInt(M_CivilizationBonusesList.MaxInfrastructure.getId());
/* 226 */         buffer.putInt(bonuses.MaxInfrastructure);
/* 227 */         fieldCount++;
/*     */       } 
/*     */       
/* 230 */       if (bonuses.InvestInEconomyCost != 0.0F) {
/* 231 */         buffer.putInt(M_CivilizationBonusesList.InvestInEconomyCost.getId());
/* 232 */         buffer.putFloat(bonuses.InvestInEconomyCost);
/* 233 */         fieldCount++;
/*     */       } 
/*     */       
/* 236 */       if (bonuses.IncreaseManpowerCost != 0.0F) {
/* 237 */         buffer.putInt(M_CivilizationBonusesList.IncreaseManpowerCost.getId());
/* 238 */         buffer.putFloat(bonuses.IncreaseManpowerCost);
/* 239 */         fieldCount++;
/*     */       } 
/*     */       
/* 242 */       if (bonuses.IncreaseTaxEfficiencyCost != 0.0F) {
/* 243 */         buffer.putInt(M_CivilizationBonusesList.IncreaseTaxEfficiencyCost.getId());
/* 244 */         buffer.putFloat(bonuses.IncreaseTaxEfficiencyCost);
/* 245 */         fieldCount++;
/*     */       } 
/*     */       
/* 248 */       if (bonuses.DevelopInfrastructureCost != 0.0F) {
/* 249 */         buffer.putInt(M_CivilizationBonusesList.DevelopInfrastructureCost.getId());
/* 250 */         buffer.putFloat(bonuses.DevelopInfrastructureCost);
/* 251 */         fieldCount++;
/*     */       } 
/*     */       
/* 254 */       if (bonuses.IncreaseGrowthRateCost != 0.0F) {
/* 255 */         buffer.putInt(M_CivilizationBonusesList.IncreaseGrowthRateCost.getId());
/* 256 */         buffer.putFloat(bonuses.IncreaseGrowthRateCost);
/* 257 */         fieldCount++;
/*     */       } 
/*     */       
/* 260 */       if (bonuses.GeneralAttack != 0.0F) {
/* 261 */         buffer.putInt(M_CivilizationBonusesList.GeneralAttack.getId());
/* 262 */         buffer.putInt(bonuses.GeneralAttack);
/* 263 */         fieldCount++;
/*     */       } 
/*     */       
/* 266 */       if (bonuses.GeneralDefense != 0.0F) {
/* 267 */         buffer.putInt(M_CivilizationBonusesList.GeneralDefense.getId());
/* 268 */         buffer.putInt(bonuses.GeneralDefense);
/* 269 */         fieldCount++;
/*     */       } 
/*     */       
/* 272 */       if (bonuses.UnitsAttack != 0.0F) {
/* 273 */         buffer.putInt(M_CivilizationBonusesList.UnitsAttack.getId());
/* 274 */         buffer.putInt(bonuses.UnitsAttack);
/* 275 */         fieldCount++;
/*     */       } 
/*     */       
/* 278 */       if (bonuses.UnitsDefense != 0.0F) {
/* 279 */         buffer.putInt(M_CivilizationBonusesList.UnitsDefense.getId());
/* 280 */         buffer.putInt(bonuses.UnitsDefense);
/* 281 */         fieldCount++;
/*     */       } 
/*     */       
/* 284 */       if (bonuses.MaxMorale != 0.0F) {
/* 285 */         buffer.putInt(M_CivilizationBonusesList.MaxMorale.getId());
/* 286 */         buffer.putFloat(bonuses.MaxMorale);
/* 287 */         fieldCount++;
/*     */       } 
/*     */       
/* 290 */       if (bonuses.ArmyMovementSpeed != 0.0F) {
/* 291 */         buffer.putInt(M_CivilizationBonusesList.ArmyMovementSpeed.getId());
/* 292 */         buffer.putFloat(bonuses.ArmyMovementSpeed);
/* 293 */         fieldCount++;
/*     */       } 
/*     */       
/* 296 */       if (bonuses.SiegeEffectiveness != 0.0F) {
/* 297 */         buffer.putInt(M_CivilizationBonusesList.SiegeEffectiveness.getId());
/* 298 */         buffer.putFloat(bonuses.SiegeEffectiveness);
/* 299 */         fieldCount++;
/*     */       } 
/*     */       
/* 302 */       if (bonuses.ImproveRelationsModifier != 0.0F) {
/* 303 */         buffer.putInt(M_CivilizationBonusesList.ImproveRelationsModifier.getId());
/* 304 */         buffer.putFloat(bonuses.ImproveRelationsModifier);
/* 305 */         fieldCount++;
/*     */       } 
/*     */       
/* 308 */       if (bonuses.IncomeFromVassals != 0.0F) {
/* 309 */         buffer.putInt(M_CivilizationBonusesList.IncomeFromVassals.getId());
/* 310 */         buffer.putFloat(bonuses.IncomeFromVassals);
/* 311 */         fieldCount++;
/*     */       } 
/*     */       
/* 314 */       if (bonuses.LoanInterest != 0.0F) {
/* 315 */         buffer.putInt(M_CivilizationBonusesList.LoanInterest.getId());
/* 316 */         buffer.putFloat(bonuses.LoanInterest);
/* 317 */         fieldCount++;
/*     */       } 
/*     */       
/* 320 */       if (bonuses.AggressiveExpansion != 0.0F) {
/* 321 */         buffer.putInt(M_CivilizationBonusesList.AggressiveExpansion.getId());
/* 322 */         buffer.putFloat(bonuses.AggressiveExpansion);
/* 323 */         fieldCount++;
/*     */       } 
/*     */       
/* 326 */       if (bonuses.MaxNumOfAlliances != 0.0F) {
/* 327 */         buffer.putInt(M_CivilizationBonusesList.MaxNumOfAlliances.getId());
/* 328 */         buffer.putInt(bonuses.MaxNumOfAlliances);
/* 329 */         fieldCount++;
/*     */       } 
/*     */       
/* 332 */       if (bonuses.RevolutionaryRisk != 0.0F) {
/* 333 */         buffer.putInt(M_CivilizationBonusesList.RevolutionaryRisk.getId());
/* 334 */         buffer.putFloat(bonuses.RevolutionaryRisk);
/* 335 */         fieldCount++;
/*     */       } 
/*     */       
/* 338 */       if (bonuses.CoreCost != 0.0F) {
/* 339 */         buffer.putInt(M_CivilizationBonusesList.CoreCost.getId());
/* 340 */         buffer.putFloat(bonuses.CoreCost);
/* 341 */         fieldCount++;
/*     */       } 
/*     */       
/* 344 */       if (bonuses.ReligionCost != 0.0F) {
/* 345 */         buffer.putInt(M_CivilizationBonusesList.ReligionCost.getId());
/* 346 */         buffer.putFloat(bonuses.ReligionCost);
/* 347 */         fieldCount++;
/*     */       } 
/*     */       
/* 350 */       if (bonuses.AdvisorCost != 0.0F) {
/* 351 */         buffer.putInt(M_CivilizationBonusesList.AdvisorCost.getId());
/* 352 */         buffer.putFloat(bonuses.AdvisorCost);
/* 353 */         fieldCount++;
/*     */       } 
/*     */       
/* 356 */       if (bonuses.GeneralCost != 0.0F) {
/* 357 */         buffer.putInt(M_CivilizationBonusesList.GeneralCost.getId());
/* 358 */         buffer.putFloat(bonuses.GeneralCost);
/* 359 */         fieldCount++;
/*     */       } 
/*     */       
/* 362 */       if (bonuses.AdvisorMaxLevel != 0.0F) {
/* 363 */         buffer.putInt(M_CivilizationBonusesList.AdvisorMaxLevel.getId());
/* 364 */         buffer.putInt(bonuses.AdvisorMaxLevel);
/* 365 */         fieldCount++;
/*     */       } 
/*     */       
/* 368 */       if (bonuses.AdvisorPoolSize != 0.0F) {
/* 369 */         buffer.putInt(M_CivilizationBonusesList.AdvisorPoolSize.getId());
/* 370 */         buffer.putInt(bonuses.AdvisorPoolSize);
/* 371 */         fieldCount++;
/*     */       } 
/*     */       
/* 374 */       if (bonuses.MaxNumberOfLoans != 0.0F) {
/* 375 */         buffer.putInt(M_CivilizationBonusesList.MaxNumberOfLoans.getId());
/* 376 */         buffer.putInt(bonuses.MaxNumberOfLoans);
/* 377 */         fieldCount++;
/*     */       } 
/*     */       
/* 380 */       if (bonuses.DiseaseDeathRate != 0.0F) {
/* 381 */         buffer.putInt(M_CivilizationBonusesList.DiseaseDeathRate.getId());
/* 382 */         buffer.putFloat(bonuses.DiseaseDeathRate);
/* 383 */         fieldCount++;
/*     */       } 
/*     */       
/* 386 */       if (bonuses.DiplomacyPoints != 0.0F) {
/* 387 */         buffer.putInt(M_CivilizationBonusesList.DiplomacyPoints.getId());
/* 388 */         buffer.putFloat(bonuses.DiplomacyPoints);
/* 389 */         fieldCount++;
/*     */       } 
/*     */       
/* 392 */       if (bonuses.Devastation != 0.0F) {
/* 393 */         buffer.putInt(M_CivilizationBonusesList.Devastation.getId());
/* 394 */         buffer.putFloat(bonuses.Devastation);
/* 395 */         fieldCount++;
/*     */       } 
/*     */       
/* 398 */       if (bonuses.MaximumLevelOfCapitalCity != 0.0F) {
/* 399 */         buffer.putInt(M_CivilizationBonusesList.MaximumLevelOfCapitalCity.getId());
/* 400 */         buffer.putInt(bonuses.MaximumLevelOfCapitalCity);
/* 401 */         fieldCount++;
/*     */       } 
/*     */       
/* 404 */       if (bonuses.MaximumLevelOfTheMilitaryAcademyForGenerals != 0.0F) {
/* 405 */         buffer.putInt(M_CivilizationBonusesList.MaximumLevelOfTheMilitaryAcademyForGenerals.getId());
/* 406 */         buffer.putInt(bonuses.MaximumLevelOfTheMilitaryAcademyForGenerals);
/* 407 */         fieldCount++;
/*     */       } 
/*     */       
/* 410 */       if (bonuses.MaximumLevelOfTheMilitaryAcademy != 0.0F) {
/* 411 */         buffer.putInt(M_CivilizationBonusesList.MaximumLevelOfTheMilitaryAcademy.getId());
/* 412 */         buffer.putInt(bonuses.MaximumLevelOfTheMilitaryAcademy);
/* 413 */         fieldCount++;
/*     */       } 
/*     */       
/* 416 */       if (bonuses.MaximumLevelOfTheSupremeCourt != 0.0F) {
/* 417 */         buffer.putInt(M_CivilizationBonusesList.MaximumLevelOfTheSupremeCourt.getId());
/* 418 */         buffer.putInt(bonuses.MaximumLevelOfTheSupremeCourt);
/* 419 */         fieldCount++;
/*     */       } 
/*     */       
/* 422 */       if (bonuses.MaximumLevelOfNuclearReactor != 0.0F) {
/* 423 */         buffer.putInt(M_CivilizationBonusesList.MaximumLevelOfNuclearReactor.getId());
/* 424 */         buffer.putInt(bonuses.MaximumLevelOfNuclearReactor);
/* 425 */         fieldCount++;
/*     */       } 
/*     */       
/* 428 */       if (bonuses.BattleWidth != 0.0F) {
/* 429 */         buffer.putInt(M_CivilizationBonusesList.BattleWidth.getId());
/* 430 */         buffer.putInt(bonuses.BattleWidth);
/* 431 */         fieldCount++;
/*     */       } 
/*     */       
/* 434 */       if (bonuses.Discipline != 0.0F) {
/* 435 */         buffer.putInt(M_CivilizationBonusesList.Discipline.getId());
/* 436 */         buffer.putFloat(bonuses.Discipline);
/* 437 */         fieldCount++;
/*     */       } 
/*     */       
/* 440 */       if (bonuses.ManpowerRecoveryFromADisbandedArmy != 0.0F) {
/* 441 */         buffer.putInt(M_CivilizationBonusesList.ManpowerRecoveryFromADisbandedArmy.getId());
/* 442 */         buffer.putFloat(bonuses.ManpowerRecoveryFromADisbandedArmy);
/* 443 */         fieldCount++;
/*     */       } 
/*     */       
/* 446 */       if (bonuses.MaximumAmountOfGold != 0.0F) {
/* 447 */         buffer.putInt(M_CivilizationBonusesList.MaximumAmountOfGold.getId());
/* 448 */         buffer.putFloat(bonuses.MaximumAmountOfGold);
/* 449 */         fieldCount++;
/*     */       } 
/*     */       
/* 452 */       if (bonuses.MaximumAmountOfGold_Percentage != 0.0F) {
/* 453 */         buffer.putInt(M_CivilizationBonusesList.MaximumAmountOfGold_Percentage.getId());
/* 454 */         buffer.putFloat(bonuses.MaximumAmountOfGold_Percentage);
/* 455 */         fieldCount++;
/*     */       } 
/*     */       
/* 458 */       if (bonuses.Loot != 0.0F) {
/* 459 */         buffer.putInt(M_CivilizationBonusesList.Loot.getId());
/* 460 */         buffer.putFloat(bonuses.Loot);
/* 461 */         fieldCount++;
/*     */       } 
/*     */       
/* 464 */       if (bonuses.RegimentsLimit != 0) {
/* 465 */         buffer.putInt(M_CivilizationBonusesList.RegimentsLimit.getId());
/* 466 */         buffer.putInt(bonuses.RegimentsLimit);
/* 467 */         fieldCount++;
/*     */       } 
/*     */       
/* 470 */       if (bonuses.AllCharactersLifeExpectancy != 0) {
/* 471 */         buffer.putInt(M_CivilizationBonusesList.AllCharactersLifeExpectancy.getId());
/* 472 */         buffer.putInt(bonuses.AllCharactersLifeExpectancy);
/* 473 */         fieldCount++;
/*     */       } 
/*     */       
/* 476 */       if (bonuses.Inflation != 0.0F) {
/* 477 */         buffer.putInt(M_CivilizationBonusesList.Inflation.getId());
/* 478 */         buffer.putFloat(bonuses.Inflation);
/* 479 */         fieldCount++;
/*     */       } 
/*     */       
/* 482 */       if (bonuses.Corruption != 0.0F) {
/* 483 */         buffer.putInt(M_CivilizationBonusesList.Corruption.getId());
/* 484 */         buffer.putFloat(bonuses.Corruption);
/* 485 */         fieldCount++;
/*     */       } 
/*     */       
/* 488 */       buffer.limit(buffer.position());
/*     */       
/* 490 */       buffer.position(0);
/* 491 */       buffer.putInt(fieldCount);
/*     */       
/* 493 */       buffer.position(0);
/*     */       
/* 495 */       return buffer;
/* 496 */     } catch (Exception ex) {
/* 497 */       CFG.exceptionStack(ex);
/*     */ 
/*     */       
/* 500 */       return null;
/*     */     } 
/*     */   }
/*     */   public static CivilizationBonuses deserializeBonuses(ByteBuffer buffer) {
/* 504 */     CivilizationBonuses bonuses = new CivilizationBonuses();
/*     */     
/* 506 */     int fieldCount = buffer.getInt();
/*     */     
/* 508 */     for (int i = 0; i < fieldCount; i++) {
/* 509 */       int fieldId = buffer.getInt();
/* 510 */       M_CivilizationBonusesList field = M_CivilizationBonusesList.fromId(fieldId);
/*     */       
/* 512 */       switch (field) {
/*     */         case TempTurnID:
/* 514 */           bonuses.TempTurnID = buffer.getInt();
/*     */           break;
/*     */         case MonthlyIncome:
/* 517 */           bonuses.MonthlyIncome = buffer.getFloat();
/*     */           break;
/*     */         case TaxEfficiency:
/* 520 */           bonuses.TaxEfficiency = buffer.getFloat();
/*     */           break;
/*     */         case ProvinceMaintenance:
/* 523 */           bonuses.ProvinceMaintenance = buffer.getFloat();
/*     */           break;
/*     */         case BuildingsMaintenanceCost:
/* 526 */           bonuses.BuildingsMaintenanceCost = buffer.getFloat();
/*     */           break;
/*     */         case GrowthRate:
/* 529 */           bonuses.GrowthRate = buffer.getFloat();
/*     */           break;
/*     */         case MaintenanceCost:
/* 532 */           bonuses.MaintenanceCost = buffer.getFloat();
/*     */           break;
/*     */         case ProductionEfficiency:
/* 535 */           bonuses.ProductionEfficiency = buffer.getFloat();
/*     */           break;
/*     */         case IncomeProduction:
/* 538 */           bonuses.IncomeProduction = buffer.getFloat();
/*     */           break;
/*     */         case IncomeTaxation:
/* 541 */           bonuses.IncomeTaxation = buffer.getFloat();
/*     */           break;
/*     */         case IncomeEconomy:
/* 544 */           bonuses.IncomeEconomy = buffer.getFloat();
/*     */           break;
/*     */         case MonthlyLegacy:
/* 547 */           bonuses.MonthlyLegacy = buffer.getFloat();
/*     */           break;
/*     */         case MonthlyLegacy_Percentage:
/* 550 */           bonuses.MonthlyLegacy_Percentage = buffer.getFloat();
/*     */           break;
/*     */         case MaxManpower:
/* 553 */           bonuses.MaxManpower = buffer.getFloat();
/*     */           break;
/*     */         case MaxManpower_Percentage:
/* 556 */           bonuses.MaxManpower_Percentage = buffer.getFloat();
/*     */           break;
/*     */         case ManpowerRecoverySpeed:
/* 559 */           bonuses.ManpowerRecoverySpeed = buffer.getFloat();
/*     */           break;
/*     */         case ReinforcementSpeed:
/* 562 */           bonuses.ReinforcementSpeed = buffer.getFloat();
/*     */           break;
/*     */         case ArmyMoraleRecovery:
/* 565 */           bonuses.ArmyMoraleRecovery = buffer.getFloat();
/*     */           break;
/*     */         case WarScoreCost:
/* 568 */           bonuses.WarScoreCost = buffer.getFloat();
/*     */           break;
/*     */         case ArmyMaintenance:
/* 571 */           bonuses.ArmyMaintenance = buffer.getFloat();
/*     */           break;
/*     */         case RecruitmentTime:
/* 574 */           bonuses.RecruitmentTime = buffer.getFloat();
/*     */           break;
/*     */         
/*     */         case RecruitArmyCost:
/* 578 */           bonuses.RecruitArmyCost = buffer.getFloat();
/*     */           break;
/*     */         case RecruitArmyFirstLineCost:
/* 581 */           bonuses.RecruitArmyFirstLineCost = buffer.getFloat();
/*     */           break;
/*     */         case RecruitArmySecondLineCost:
/* 584 */           bonuses.RecruitArmySecondLineCost = buffer.getFloat();
/*     */           break;
/*     */         case Research:
/* 587 */           bonuses.Research = buffer.getFloat();
/*     */           break;
/*     */         case ResearchPoints:
/* 590 */           bonuses.ResearchPoints = buffer.getFloat();
/*     */           break;
/*     */         case TechnologyCost:
/* 593 */           bonuses.TechnologyCost = buffer.getFloat();
/*     */           break;
/*     */         case ConstructionCost:
/* 596 */           bonuses.ConstructionCost = buffer.getFloat();
/*     */           break;
/*     */         case AdministrationBuildingsCost:
/* 599 */           bonuses.AdministrationBuildingsCost = buffer.getFloat();
/*     */           break;
/*     */         case MilitaryBuildingsCost:
/* 602 */           bonuses.MilitaryBuildingsCost = buffer.getFloat();
/*     */           break;
/*     */         case EconomyBuildingsCost:
/* 605 */           bonuses.EconomyBuildingsCost = buffer.getFloat();
/*     */           break;
/*     */         case WonderConstructionCost:
/* 608 */           bonuses.WonderConstructionCost = buffer.getFloat();
/*     */           break;
/*     */         case ConstructionTime:
/* 611 */           bonuses.ConstructionTime = buffer.getFloat();
/*     */           break;
/*     */         case BuildingSlot:
/* 614 */           bonuses.BuildingSlot = buffer.getInt();
/*     */           break;
/*     */         case MaxInfrastructure:
/* 617 */           bonuses.MaxInfrastructure = buffer.getInt();
/*     */           break;
/*     */         case InvestInEconomyCost:
/* 620 */           bonuses.InvestInEconomyCost = buffer.getFloat();
/*     */           break;
/*     */         case IncreaseManpowerCost:
/* 623 */           bonuses.IncreaseManpowerCost = buffer.getFloat();
/*     */           break;
/*     */         case IncreaseTaxEfficiencyCost:
/* 626 */           bonuses.IncreaseTaxEfficiencyCost = buffer.getFloat();
/*     */           break;
/*     */         case DevelopInfrastructureCost:
/* 629 */           bonuses.DevelopInfrastructureCost = buffer.getFloat();
/*     */           break;
/*     */         case IncreaseGrowthRateCost:
/* 632 */           bonuses.IncreaseGrowthRateCost = buffer.getFloat();
/*     */           break;
/*     */         case GeneralAttack:
/* 635 */           bonuses.GeneralAttack = buffer.getInt();
/*     */           break;
/*     */         case GeneralDefense:
/* 638 */           bonuses.GeneralDefense = buffer.getInt();
/*     */           break;
/*     */         case UnitsAttack:
/* 641 */           bonuses.UnitsAttack = buffer.getInt();
/*     */           break;
/*     */         case UnitsDefense:
/* 644 */           bonuses.UnitsDefense = buffer.getInt();
/*     */           break;
/*     */         case MaxMorale:
/* 647 */           bonuses.MaxMorale = buffer.getFloat();
/*     */           break;
/*     */         case ArmyMovementSpeed:
/* 650 */           bonuses.ArmyMovementSpeed = buffer.getFloat();
/*     */           break;
/*     */         case SiegeEffectiveness:
/* 653 */           bonuses.SiegeEffectiveness = buffer.getFloat();
/*     */           break;
/*     */         case ImproveRelationsModifier:
/* 656 */           bonuses.ImproveRelationsModifier = buffer.getFloat();
/*     */           break;
/*     */         case IncomeFromVassals:
/* 659 */           bonuses.IncomeFromVassals = buffer.getFloat();
/*     */           break;
/*     */         case LoanInterest:
/* 662 */           bonuses.LoanInterest = buffer.getFloat();
/*     */           break;
/*     */         case AggressiveExpansion:
/* 665 */           bonuses.AggressiveExpansion = buffer.getFloat();
/*     */           break;
/*     */         case MaxNumOfAlliances:
/* 668 */           bonuses.MaxNumOfAlliances = buffer.getInt();
/*     */           break;
/*     */         case RevolutionaryRisk:
/* 671 */           bonuses.RevolutionaryRisk = buffer.getFloat();
/*     */           break;
/*     */         case CoreCost:
/* 674 */           bonuses.CoreCost = buffer.getFloat();
/*     */           break;
/*     */         case ReligionCost:
/* 677 */           bonuses.ReligionCost = buffer.getFloat();
/*     */           break;
/*     */         
/*     */         case AdvisorCost:
/* 681 */           bonuses.AdvisorCost = buffer.getFloat();
/*     */           break;
/*     */         case GeneralCost:
/* 684 */           bonuses.GeneralCost = buffer.getFloat();
/*     */           break;
/*     */         case AdvisorMaxLevel:
/* 687 */           bonuses.AdvisorMaxLevel = buffer.getInt();
/*     */           break;
/*     */         case AdvisorPoolSize:
/* 690 */           bonuses.AdvisorPoolSize = buffer.getInt();
/*     */           break;
/*     */         case MaxNumberOfLoans:
/* 693 */           bonuses.MaxNumberOfLoans = buffer.getInt();
/*     */           break;
/*     */         case DiseaseDeathRate:
/* 696 */           bonuses.DiseaseDeathRate = buffer.getFloat();
/*     */           break;
/*     */         case DiplomacyPoints:
/* 699 */           bonuses.DiplomacyPoints = buffer.getFloat();
/*     */           break;
/*     */         case Devastation:
/* 702 */           bonuses.Devastation = buffer.getFloat();
/*     */           break;
/*     */         case MaximumLevelOfCapitalCity:
/* 705 */           bonuses.MaximumLevelOfCapitalCity = buffer.getInt();
/*     */           break;
/*     */         case MaximumLevelOfTheMilitaryAcademyForGenerals:
/* 708 */           bonuses.MaximumLevelOfTheMilitaryAcademyForGenerals = buffer.getInt();
/*     */           break;
/*     */         case MaximumLevelOfTheMilitaryAcademy:
/* 711 */           bonuses.MaximumLevelOfTheMilitaryAcademy = buffer.getInt();
/*     */           break;
/*     */         case MaximumLevelOfTheSupremeCourt:
/* 714 */           bonuses.MaximumLevelOfTheSupremeCourt = buffer.getInt();
/*     */           break;
/*     */         case MaximumLevelOfNuclearReactor:
/* 717 */           bonuses.MaximumLevelOfNuclearReactor = buffer.getInt();
/*     */           break;
/*     */         case BattleWidth:
/* 720 */           bonuses.BattleWidth = buffer.getInt();
/*     */           break;
/*     */         case Discipline:
/* 723 */           bonuses.Discipline = buffer.getFloat();
/*     */           break;
/*     */         case ManpowerRecoveryFromADisbandedArmy:
/* 726 */           bonuses.ManpowerRecoveryFromADisbandedArmy = buffer.getFloat();
/*     */           break;
/*     */         case MaximumAmountOfGold:
/* 729 */           bonuses.MaximumAmountOfGold = buffer.getFloat();
/*     */           break;
/*     */         case MaximumAmountOfGold_Percentage:
/* 732 */           bonuses.MaximumAmountOfGold_Percentage = buffer.getFloat();
/*     */           break;
/*     */         case Loot:
/* 735 */           bonuses.Loot = buffer.getFloat();
/*     */           break;
/*     */         case AllCharactersLifeExpectancy:
/* 738 */           bonuses.AllCharactersLifeExpectancy = buffer.getInt();
/*     */           break;
/*     */         case RegimentsLimit:
/* 741 */           bonuses.RegimentsLimit = buffer.getInt();
/*     */           break;
/*     */         case Inflation:
/* 744 */           bonuses.Inflation = buffer.getFloat();
/*     */           break;
/*     */         case Corruption:
/* 747 */           bonuses.Corruption = buffer.getFloat();
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     } 
/* 755 */     return bonuses;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_CivilizationBonuses.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */