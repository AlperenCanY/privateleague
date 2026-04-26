/*     */ package aoc.kingdoms.lukasz.map.civilization;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
/*     */ 
/*     */ 
/*     */ public class CivilizationBonusesSerializer
/*     */   implements Json.Serializer<CivilizationBonuses>
/*     */ {
/*     */   public void write(Json json, CivilizationBonuses bonuses, Class knownType) {
/*  11 */     json.writeObjectStart();
/*  12 */     if (bonuses.TempTurnID != 0 && bonuses.TempTurnID != 1000000) json.writeValue("TempTurnID", Integer.valueOf(bonuses.TempTurnID)); 
/*  13 */     if (bonuses.MonthlyIncome != 0.0F) json.writeValue("MonthlyIncome", Float.valueOf(bonuses.MonthlyIncome)); 
/*  14 */     if (bonuses.TaxEfficiency != 0.0F) json.writeValue("TaxEfficiency", Float.valueOf(bonuses.TaxEfficiency)); 
/*  15 */     if (bonuses.ProvinceMaintenance != 0.0F) json.writeValue("ProvinceMaintenance", Float.valueOf(bonuses.ProvinceMaintenance)); 
/*  16 */     if (bonuses.BuildingsMaintenanceCost != 0.0F) json.writeValue("BuildingsMaintenanceCost", Float.valueOf(bonuses.BuildingsMaintenanceCost)); 
/*  17 */     if (bonuses.GrowthRate != 0.0F) json.writeValue("GrowthRate", Float.valueOf(bonuses.GrowthRate)); 
/*  18 */     if (bonuses.MaintenanceCost != 0.0F) json.writeValue("MaintenanceCost", Float.valueOf(bonuses.MaintenanceCost)); 
/*  19 */     if (bonuses.ProductionEfficiency != 0.0F) json.writeValue("ProductionEfficiency", Float.valueOf(bonuses.ProductionEfficiency)); 
/*  20 */     if (bonuses.IncomeProduction != 0.0F) json.writeValue("IncomeProduction", Float.valueOf(bonuses.IncomeProduction)); 
/*  21 */     if (bonuses.IncomeTaxation != 0.0F) json.writeValue("IncomeTaxation", Float.valueOf(bonuses.IncomeTaxation)); 
/*  22 */     if (bonuses.IncomeEconomy != 0.0F) json.writeValue("IncomeEconomy", Float.valueOf(bonuses.IncomeEconomy)); 
/*  23 */     if (bonuses.MonthlyLegacy != 0.0F) json.writeValue("MonthlyLegacy", Float.valueOf(bonuses.MonthlyLegacy)); 
/*  24 */     if (bonuses.MonthlyLegacy_Percentage != 0.0F) json.writeValue("MonthlyLegacy_Percentage", Float.valueOf(bonuses.MonthlyLegacy_Percentage)); 
/*  25 */     if (bonuses.MaxManpower != 0.0F) json.writeValue("MaxManpower", Float.valueOf(bonuses.MaxManpower)); 
/*  26 */     if (bonuses.MaxManpower_Percentage != 0.0F) json.writeValue("MaxManpower_Percentage", Float.valueOf(bonuses.MaxManpower_Percentage)); 
/*  27 */     if (bonuses.ManpowerRecoverySpeed != 0.0F) json.writeValue("ManpowerRecoverySpeed", Float.valueOf(bonuses.ManpowerRecoverySpeed)); 
/*  28 */     if (bonuses.ReinforcementSpeed != 0.0F) json.writeValue("ReinforcementSpeed", Float.valueOf(bonuses.ReinforcementSpeed)); 
/*  29 */     if (bonuses.ArmyMoraleRecovery != 0.0F) json.writeValue("ArmyMoraleRecovery", Float.valueOf(bonuses.ArmyMoraleRecovery)); 
/*  30 */     if (bonuses.WarScoreCost != 0.0F) json.writeValue("WarScoreCost", Float.valueOf(bonuses.WarScoreCost)); 
/*  31 */     if (bonuses.ArmyMaintenance != 0.0F) json.writeValue("ArmyMaintenance", Float.valueOf(bonuses.ArmyMaintenance)); 
/*  32 */     if (bonuses.RecruitmentTime != 0.0F) json.writeValue("RecruitmentTime", Float.valueOf(bonuses.RecruitmentTime)); 
/*  33 */     if (bonuses.RecruitArmyCost != 0.0F) json.writeValue("RecruitArmyCost", Float.valueOf(bonuses.RecruitArmyCost)); 
/*  34 */     if (bonuses.RecruitArmyFirstLineCost != 0.0F) json.writeValue("RecruitArmyFirstLineCost", Float.valueOf(bonuses.RecruitArmyFirstLineCost)); 
/*  35 */     if (bonuses.RecruitArmySecondLineCost != 0.0F) json.writeValue("RecruitArmySecondLineCost", Float.valueOf(bonuses.RecruitArmySecondLineCost)); 
/*  36 */     if (bonuses.Research != 0.0F) json.writeValue("Research", Float.valueOf(bonuses.Research)); 
/*  37 */     if (bonuses.ResearchPoints != 0.0F) json.writeValue("ResearchPoints", Float.valueOf(bonuses.ResearchPoints)); 
/*  38 */     if (bonuses.TechnologyCost != 0.0F) json.writeValue("TechnologyCost", Float.valueOf(bonuses.TechnologyCost)); 
/*  39 */     if (bonuses.ConstructionCost != 0.0F) json.writeValue("ConstructionCost", Float.valueOf(bonuses.ConstructionCost)); 
/*  40 */     if (bonuses.AdministrationBuildingsCost != 0.0F) json.writeValue("AdministrationBuildingsCost", Float.valueOf(bonuses.AdministrationBuildingsCost)); 
/*  41 */     if (bonuses.MilitaryBuildingsCost != 0.0F) json.writeValue("MilitaryBuildingsCost", Float.valueOf(bonuses.MilitaryBuildingsCost)); 
/*  42 */     if (bonuses.EconomyBuildingsCost != 0.0F) json.writeValue("EconomyBuildingsCost", Float.valueOf(bonuses.EconomyBuildingsCost)); 
/*  43 */     if (bonuses.WonderConstructionCost != 0.0F) json.writeValue("WonderConstructionCost", Float.valueOf(bonuses.WonderConstructionCost)); 
/*  44 */     if (bonuses.ConstructionTime != 0.0F) json.writeValue("ConstructionTime", Float.valueOf(bonuses.ConstructionTime)); 
/*  45 */     if (bonuses.BuildingSlot != 0) json.writeValue("BuildingSlot", Integer.valueOf(bonuses.BuildingSlot)); 
/*  46 */     if (bonuses.MaxInfrastructure != 0) json.writeValue("MaxInfrastructure", Integer.valueOf(bonuses.MaxInfrastructure)); 
/*  47 */     if (bonuses.InvestInEconomyCost != 0.0F) json.writeValue("InvestInEconomyCost", Float.valueOf(bonuses.InvestInEconomyCost)); 
/*  48 */     if (bonuses.IncreaseManpowerCost != 0.0F) json.writeValue("IncreaseManpowerCost", Float.valueOf(bonuses.IncreaseManpowerCost)); 
/*  49 */     if (bonuses.IncreaseTaxEfficiencyCost != 0.0F) json.writeValue("IncreaseTaxEfficiencyCost", Float.valueOf(bonuses.IncreaseTaxEfficiencyCost)); 
/*  50 */     if (bonuses.DevelopInfrastructureCost != 0.0F) json.writeValue("DevelopInfrastructureCost", Float.valueOf(bonuses.DevelopInfrastructureCost)); 
/*  51 */     if (bonuses.IncreaseGrowthRateCost != 0.0F) json.writeValue("IncreaseGrowthRateCost", Float.valueOf(bonuses.IncreaseGrowthRateCost)); 
/*  52 */     if (bonuses.GeneralAttack != 0) json.writeValue("GeneralAttack", Integer.valueOf(bonuses.GeneralAttack)); 
/*  53 */     if (bonuses.GeneralDefense != 0) json.writeValue("GeneralDefense", Integer.valueOf(bonuses.GeneralDefense)); 
/*  54 */     if (bonuses.UnitsAttack != 0) json.writeValue("UnitsAttack", Integer.valueOf(bonuses.UnitsAttack)); 
/*  55 */     if (bonuses.UnitsDefense != 0) json.writeValue("UnitsDefense", Integer.valueOf(bonuses.UnitsDefense)); 
/*  56 */     if (bonuses.MaxMorale != 0.0F) json.writeValue("MaxMorale", Float.valueOf(bonuses.MaxMorale)); 
/*  57 */     if (bonuses.ArmyMovementSpeed != 0.0F) json.writeValue("ArmyMovementSpeed", Float.valueOf(bonuses.ArmyMovementSpeed)); 
/*  58 */     if (bonuses.SiegeEffectiveness != 0.0F) json.writeValue("SiegeEffectiveness", Float.valueOf(bonuses.SiegeEffectiveness)); 
/*  59 */     if (bonuses.ImproveRelationsModifier != 0.0F) json.writeValue("ImproveRelationsModifier", Float.valueOf(bonuses.ImproveRelationsModifier)); 
/*  60 */     if (bonuses.IncomeFromVassals != 0.0F) json.writeValue("IncomeFromVassals", Float.valueOf(bonuses.IncomeFromVassals)); 
/*  61 */     if (bonuses.LoanInterest != 0.0F) json.writeValue("LoanInterest", Float.valueOf(bonuses.LoanInterest)); 
/*  62 */     if (bonuses.AggressiveExpansion != 0.0F) json.writeValue("AggressiveExpansion", Float.valueOf(bonuses.AggressiveExpansion)); 
/*  63 */     if (bonuses.MaxNumOfAlliances != 0) json.writeValue("MaxNumOfAlliances", Integer.valueOf(bonuses.MaxNumOfAlliances)); 
/*  64 */     if (bonuses.RevolutionaryRisk != 0.0F) json.writeValue("RevolutionaryRisk", Float.valueOf(bonuses.RevolutionaryRisk)); 
/*  65 */     if (bonuses.CoreCost != 0.0F) json.writeValue("CoreCost", Float.valueOf(bonuses.CoreCost)); 
/*  66 */     if (bonuses.ReligionCost != 0.0F) json.writeValue("ReligionCost", Float.valueOf(bonuses.ReligionCost)); 
/*  67 */     if (bonuses.AdvisorCost != 0.0F) json.writeValue("AdvisorCost", Float.valueOf(bonuses.AdvisorCost)); 
/*  68 */     if (bonuses.GeneralCost != 0.0F) json.writeValue("GeneralCost", Float.valueOf(bonuses.GeneralCost)); 
/*  69 */     if (bonuses.AdvisorMaxLevel != 0) json.writeValue("AdvisorMaxLevel", Integer.valueOf(bonuses.AdvisorMaxLevel)); 
/*  70 */     if (bonuses.AdvisorPoolSize != 0) json.writeValue("AdvisorPoolSize", Integer.valueOf(bonuses.AdvisorPoolSize)); 
/*  71 */     if (bonuses.MaxNumberOfLoans != 0) json.writeValue("MaxNumberOfLoans", Integer.valueOf(bonuses.MaxNumberOfLoans)); 
/*  72 */     if (bonuses.DiseaseDeathRate != 0.0F) json.writeValue("DiseaseDeathRate", Float.valueOf(bonuses.DiseaseDeathRate)); 
/*  73 */     if (bonuses.DiplomacyPoints != 0.0F) json.writeValue("DiplomacyPoints", Float.valueOf(bonuses.DiplomacyPoints)); 
/*  74 */     if (bonuses.Devastation != 0.0F) json.writeValue("Devastation", Float.valueOf(bonuses.Devastation)); 
/*  75 */     if (bonuses.MaximumLevelOfTheMilitaryAcademyForGenerals != 0) json.writeValue("MaximumLevelOfTheMilitaryAcademyForGenerals", Integer.valueOf(bonuses.MaximumLevelOfTheMilitaryAcademyForGenerals)); 
/*  76 */     if (bonuses.MaximumLevelOfTheMilitaryAcademy != 0) json.writeValue("MaximumLevelOfTheMilitaryAcademy", Integer.valueOf(bonuses.MaximumLevelOfTheMilitaryAcademy)); 
/*  77 */     if (bonuses.MaximumLevelOfTheSupremeCourt != 0) json.writeValue("MaximumLevelOfTheSupremeCourt", Integer.valueOf(bonuses.MaximumLevelOfTheSupremeCourt)); 
/*  78 */     if (bonuses.MaximumLevelOfNuclearReactor != 0) json.writeValue("MaximumLevelOfNuclearReactor", Integer.valueOf(bonuses.MaximumLevelOfNuclearReactor)); 
/*  79 */     if (bonuses.MaximumLevelOfCapitalCity != 0) json.writeValue("MaximumLevelOfCapitalCity", Integer.valueOf(bonuses.MaximumLevelOfCapitalCity)); 
/*  80 */     if (bonuses.BattleWidth != 0) json.writeValue("BattleWidth", Integer.valueOf(bonuses.BattleWidth)); 
/*  81 */     if (bonuses.Discipline != 0.0F) json.writeValue("Discipline", Float.valueOf(bonuses.Discipline)); 
/*  82 */     if (bonuses.ManpowerRecoveryFromADisbandedArmy != 0.0F) json.writeValue("ManpowerRecoveryFromADisbandedArmy", Float.valueOf(bonuses.ManpowerRecoveryFromADisbandedArmy)); 
/*  83 */     if (bonuses.MaximumAmountOfGold != 0.0F) json.writeValue("MaximumAmountOfGold", Float.valueOf(bonuses.MaximumAmountOfGold)); 
/*  84 */     if (bonuses.MaximumAmountOfGold_Percentage != 0.0F) json.writeValue("MaximumAmountOfGold_Percentage", Float.valueOf(bonuses.MaximumAmountOfGold_Percentage)); 
/*  85 */     if (bonuses.Loot != 0.0F) json.writeValue("Loot", Float.valueOf(bonuses.Loot)); 
/*  86 */     if (bonuses.AllCharactersLifeExpectancy != 0) json.writeValue("AllCharactersLifeExpectancy", Integer.valueOf(bonuses.AllCharactersLifeExpectancy)); 
/*  87 */     if (bonuses.RegimentsLimit != 0) json.writeValue("RegimentsLimit", Integer.valueOf(bonuses.RegimentsLimit)); 
/*  88 */     if (bonuses.Inflation != 0.0F) json.writeValue("Inflation", Float.valueOf(bonuses.Inflation)); 
/*  89 */     if (bonuses.Corruption != 0.0F) json.writeValue("Corruption", Float.valueOf(bonuses.Corruption)); 
/*  90 */     json.writeObjectEnd();
/*     */   }
/*     */ 
/*     */   
/*     */   public CivilizationBonuses read(Json json, JsonValue jsonData, Class type) {
/*  95 */     CivilizationBonuses bonuses = new CivilizationBonuses();
/*  96 */     bonuses.TempTurnID = jsonData.getInt("TempTurnID", 0);
/*  97 */     bonuses.MonthlyIncome = jsonData.getFloat("MonthlyIncome", 0.0F);
/*  98 */     bonuses.TaxEfficiency = jsonData.getFloat("TaxEfficiency", 0.0F);
/*  99 */     bonuses.ProvinceMaintenance = jsonData.getFloat("ProvinceMaintenance", 0.0F);
/* 100 */     bonuses.BuildingsMaintenanceCost = jsonData.getFloat("BuildingsMaintenanceCost", 0.0F);
/* 101 */     bonuses.GrowthRate = jsonData.getFloat("GrowthRate", 0.0F);
/* 102 */     bonuses.MaintenanceCost = jsonData.getFloat("MaintenanceCost", 0.0F);
/* 103 */     bonuses.ProductionEfficiency = jsonData.getFloat("ProductionEfficiency", 0.0F);
/* 104 */     bonuses.IncomeProduction = jsonData.getFloat("IncomeProduction", 0.0F);
/* 105 */     bonuses.IncomeTaxation = jsonData.getFloat("IncomeTaxation", 0.0F);
/* 106 */     bonuses.IncomeEconomy = jsonData.getFloat("IncomeEconomy", 0.0F);
/* 107 */     bonuses.MonthlyLegacy = jsonData.getFloat("MonthlyLegacy", 0.0F);
/* 108 */     bonuses.MonthlyLegacy_Percentage = jsonData.getFloat("MonthlyLegacy_Percentage", 0.0F);
/* 109 */     bonuses.MaxManpower = jsonData.getFloat("MaxManpower", 0.0F);
/* 110 */     bonuses.MaxManpower_Percentage = jsonData.getFloat("MaxManpower_Percentage", 0.0F);
/* 111 */     bonuses.ManpowerRecoverySpeed = jsonData.getFloat("ManpowerRecoverySpeed", 0.0F);
/* 112 */     bonuses.ReinforcementSpeed = jsonData.getFloat("ReinforcementSpeed", 0.0F);
/* 113 */     bonuses.ArmyMoraleRecovery = jsonData.getFloat("ArmyMoraleRecovery", 0.0F);
/* 114 */     bonuses.WarScoreCost = jsonData.getFloat("WarScoreCost", 0.0F);
/* 115 */     bonuses.ArmyMaintenance = jsonData.getFloat("ArmyMaintenance", 0.0F);
/* 116 */     bonuses.RecruitmentTime = jsonData.getFloat("RecruitmentTime", 0.0F);
/* 117 */     bonuses.RecruitArmyCost = jsonData.getFloat("RecruitArmyCost", 0.0F);
/* 118 */     bonuses.RecruitArmyFirstLineCost = jsonData.getFloat("RecruitArmyFirstLineCost", 0.0F);
/* 119 */     bonuses.RecruitArmySecondLineCost = jsonData.getFloat("RecruitArmySecondLineCost", 0.0F);
/* 120 */     bonuses.Research = jsonData.getFloat("Research", 0.0F);
/* 121 */     bonuses.ResearchPoints = jsonData.getFloat("ResearchPoints", 0.0F);
/* 122 */     bonuses.TechnologyCost = jsonData.getFloat("TechnologyCost", 0.0F);
/* 123 */     bonuses.ConstructionCost = jsonData.getFloat("ConstructionCost", 0.0F);
/* 124 */     bonuses.AdministrationBuildingsCost = jsonData.getFloat("AdministrationBuildingsCost", 0.0F);
/* 125 */     bonuses.MilitaryBuildingsCost = jsonData.getFloat("MilitaryBuildingsCost", 0.0F);
/* 126 */     bonuses.EconomyBuildingsCost = jsonData.getFloat("EconomyBuildingsCost", 0.0F);
/* 127 */     bonuses.WonderConstructionCost = jsonData.getFloat("WonderConstructionCost", 0.0F);
/* 128 */     bonuses.ConstructionTime = jsonData.getFloat("ConstructionTime", 0.0F);
/* 129 */     bonuses.BuildingSlot = jsonData.getInt("BuildingSlot", 0);
/* 130 */     bonuses.MaxInfrastructure = jsonData.getInt("MaxInfrastructure", 0);
/* 131 */     bonuses.InvestInEconomyCost = jsonData.getFloat("InvestInEconomyCost", 0.0F);
/* 132 */     bonuses.IncreaseManpowerCost = jsonData.getFloat("IncreaseManpowerCost", 0.0F);
/* 133 */     bonuses.IncreaseTaxEfficiencyCost = jsonData.getFloat("IncreaseTaxEfficiencyCost", 0.0F);
/* 134 */     bonuses.DevelopInfrastructureCost = jsonData.getFloat("DevelopInfrastructureCost", 0.0F);
/* 135 */     bonuses.IncreaseGrowthRateCost = jsonData.getFloat("IncreaseGrowthRateCost", 0.0F);
/* 136 */     bonuses.GeneralAttack = jsonData.getInt("GeneralAttack", 0);
/* 137 */     bonuses.GeneralDefense = jsonData.getInt("GeneralDefense", 0);
/* 138 */     bonuses.UnitsAttack = jsonData.getInt("UnitsAttack", 0);
/* 139 */     bonuses.UnitsDefense = jsonData.getInt("UnitsDefense", 0);
/* 140 */     bonuses.MaxMorale = jsonData.getFloat("MaxMorale", 0.0F);
/* 141 */     bonuses.ArmyMovementSpeed = jsonData.getFloat("ArmyMovementSpeed", 0.0F);
/* 142 */     bonuses.SiegeEffectiveness = jsonData.getFloat("SiegeEffectiveness", 0.0F);
/* 143 */     bonuses.ImproveRelationsModifier = jsonData.getFloat("ImproveRelationsModifier", 0.0F);
/* 144 */     bonuses.IncomeFromVassals = jsonData.getFloat("IncomeFromVassals", 0.0F);
/* 145 */     bonuses.LoanInterest = jsonData.getFloat("LoanInterest", 0.0F);
/* 146 */     bonuses.AggressiveExpansion = jsonData.getFloat("AggressiveExpansion", 0.0F);
/* 147 */     bonuses.MaxNumOfAlliances = jsonData.getInt("MaxNumOfAlliances", 0);
/* 148 */     bonuses.RevolutionaryRisk = jsonData.getFloat("RevolutionaryRisk", 0.0F);
/* 149 */     bonuses.CoreCost = jsonData.getFloat("CoreCost", 0.0F);
/* 150 */     bonuses.ReligionCost = jsonData.getFloat("ReligionCost", 0.0F);
/* 151 */     bonuses.AdvisorCost = jsonData.getFloat("AdvisorCost", 0.0F);
/* 152 */     bonuses.GeneralCost = jsonData.getFloat("GeneralCost", 0.0F);
/* 153 */     bonuses.AdvisorMaxLevel = jsonData.getInt("AdvisorMaxLevel", 0);
/* 154 */     bonuses.AdvisorPoolSize = jsonData.getInt("AdvisorPoolSize", 0);
/* 155 */     bonuses.MaxNumberOfLoans = jsonData.getInt("MaxNumberOfLoans", 0);
/* 156 */     bonuses.DiseaseDeathRate = jsonData.getFloat("DiseaseDeathRate", 0.0F);
/* 157 */     bonuses.DiplomacyPoints = jsonData.getFloat("DiplomacyPoints", 0.0F);
/* 158 */     bonuses.Devastation = jsonData.getFloat("Devastation", 0.0F);
/* 159 */     bonuses.MaximumLevelOfTheMilitaryAcademyForGenerals = jsonData.getInt("MaximumLevelOfTheMilitaryAcademyForGenerals", 0);
/* 160 */     bonuses.MaximumLevelOfTheMilitaryAcademy = jsonData.getInt("MaximumLevelOfTheMilitaryAcademy", 0);
/* 161 */     bonuses.MaximumLevelOfTheSupremeCourt = jsonData.getInt("MaximumLevelOfTheSupremeCourt", 0);
/* 162 */     bonuses.MaximumLevelOfNuclearReactor = jsonData.getInt("MaximumLevelOfNuclearReactor", 0);
/* 163 */     bonuses.MaximumLevelOfCapitalCity = jsonData.getInt("MaximumLevelOfCapitalCity", 0);
/* 164 */     bonuses.BattleWidth = jsonData.getInt("BattleWidth", 0);
/* 165 */     bonuses.Discipline = jsonData.getFloat("Discipline", 0.0F);
/* 166 */     bonuses.ManpowerRecoveryFromADisbandedArmy = jsonData.getFloat("ManpowerRecoveryFromADisbandedArmy", 0.0F);
/* 167 */     bonuses.MaximumAmountOfGold = jsonData.getFloat("MaximumAmountOfGold", 0.0F);
/* 168 */     bonuses.MaximumAmountOfGold_Percentage = jsonData.getFloat("MaximumAmountOfGold_Percentage", 0.0F);
/* 169 */     bonuses.Loot = jsonData.getFloat("Loot", 0.0F);
/* 170 */     bonuses.AllCharactersLifeExpectancy = jsonData.getInt("AllCharactersLifeExpectancy", 0);
/* 171 */     bonuses.RegimentsLimit = jsonData.getInt("RegimentsLimit", 0);
/* 172 */     bonuses.Inflation = jsonData.getFloat("Inflation", 0.0F);
/* 173 */     bonuses.Corruption = jsonData.getFloat("Corruption", 0.0F);
/* 174 */     return bonuses;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\CivilizationBonusesSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */