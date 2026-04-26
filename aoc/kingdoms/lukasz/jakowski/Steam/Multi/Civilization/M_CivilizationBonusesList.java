/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*     */ 
/*     */ public enum M_CivilizationBonusesList {
/*   4 */   TempTurnID(0),
/*     */   
/*   6 */   MonthlyIncome(1),
/*     */   
/*   8 */   TaxEfficiency(2),
/*   9 */   ProvinceMaintenance(3),
/*  10 */   BuildingsMaintenanceCost(4),
/*  11 */   GrowthRate(5),
/*     */   
/*  13 */   MaintenanceCost(6),
/*     */   
/*  15 */   ProductionEfficiency(7),
/*  16 */   IncomeProduction(8),
/*  17 */   IncomeTaxation(9),
/*  18 */   IncomeEconomy(10),
/*     */   
/*  20 */   MonthlyLegacy(11),
/*  21 */   MonthlyLegacy_Percentage(12),
/*     */   
/*  23 */   MaxManpower(13),
/*  24 */   MaxManpower_Percentage(14),
/*  25 */   ManpowerRecoverySpeed(15),
/*  26 */   ReinforcementSpeed(16),
/*  27 */   ArmyMoraleRecovery(17),
/*  28 */   WarScoreCost(18),
/*     */   
/*  30 */   ArmyMaintenance(19),
/*  31 */   RecruitmentTime(20),
/*     */   
/*  33 */   RecruitArmyCost(21),
/*  34 */   RecruitArmyFirstLineCost(22),
/*  35 */   RecruitArmySecondLineCost(23),
/*     */   
/*  37 */   Research(24),
/*  38 */   ResearchPoints(25),
/*  39 */   TechnologyCost(26),
/*     */   
/*  41 */   ConstructionCost(27),
/*  42 */   AdministrationBuildingsCost(28),
/*  43 */   MilitaryBuildingsCost(29),
/*  44 */   EconomyBuildingsCost(30),
/*  45 */   WonderConstructionCost(31),
/*     */   
/*  47 */   ConstructionTime(32),
/*     */   
/*  49 */   BuildingSlot(33),
/*  50 */   MaxInfrastructure(34),
/*     */   
/*  52 */   InvestInEconomyCost(35),
/*  53 */   IncreaseManpowerCost(36),
/*  54 */   IncreaseTaxEfficiencyCost(37),
/*  55 */   DevelopInfrastructureCost(38),
/*  56 */   IncreaseGrowthRateCost(39),
/*     */   
/*  58 */   GeneralAttack(40),
/*  59 */   GeneralDefense(41),
/*     */   
/*  61 */   UnitsAttack(42),
/*  62 */   UnitsDefense(43),
/*     */   
/*  64 */   MaxMorale(44),
/*  65 */   ArmyMovementSpeed(45),
/*     */   
/*  67 */   SiegeEffectiveness(46),
/*     */   
/*  69 */   ImproveRelationsModifier(47),
/*  70 */   IncomeFromVassals(48),
/*  71 */   LoanInterest(49),
/*     */   
/*  73 */   AggressiveExpansion(50),
/*  74 */   MaxNumOfAlliances(51),
/*     */   
/*  76 */   RevolutionaryRisk(52),
/*     */   
/*  78 */   CoreCost(53),
/*  79 */   ReligionCost(54),
/*     */   
/*  81 */   AdvisorCost(55),
/*  82 */   GeneralCost(56),
/*     */   
/*  84 */   AdvisorMaxLevel(57),
/*  85 */   AdvisorPoolSize(58),
/*     */   
/*  87 */   MaxNumberOfLoans(59),
/*     */   
/*  89 */   DiseaseDeathRate(60),
/*  90 */   DiplomacyPoints(61),
/*     */   
/*  92 */   Devastation(62),
/*     */   
/*  94 */   MaximumLevelOfCapitalCity(63),
/*  95 */   MaximumLevelOfTheMilitaryAcademyForGenerals(64),
/*  96 */   MaximumLevelOfTheMilitaryAcademy(65),
/*  97 */   MaximumLevelOfTheSupremeCourt(66),
/*  98 */   MaximumLevelOfNuclearReactor(67),
/*     */   
/* 100 */   BattleWidth(68),
/* 101 */   Discipline(69),
/*     */   
/* 103 */   ManpowerRecoveryFromADisbandedArmy(70),
/*     */   
/* 105 */   MaximumAmountOfGold(71),
/* 106 */   MaximumAmountOfGold_Percentage(72),
/* 107 */   Loot(73),
/*     */   
/* 109 */   AllCharactersLifeExpectancy(74),
/*     */   
/* 111 */   RegimentsLimit(75),
/*     */   
/* 113 */   Inflation(76),
/* 114 */   Corruption(77);
/*     */   
/*     */   private final int id;
/*     */   
/*     */   M_CivilizationBonusesList(int id) {
/* 119 */     this.id = id;
/*     */   }
/*     */   
/*     */   public int getId() {
/* 123 */     return this.id;
/*     */   }
/*     */   
/*     */   public static M_CivilizationBonusesList fromId(int id) {
/* 127 */     for (M_CivilizationBonusesList field : values()) {
/* 128 */       if (field.getId() == id) {
/* 129 */         return field;
/*     */       }
/*     */     } 
/*     */     
/* 133 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_CivilizationBonusesList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */