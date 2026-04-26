/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor;
/*    */ 
/*    */ public enum M_Advisor_List {
/*  4 */   TaxEfficiency(0),
/*  5 */   ProvinceMaintenance(1),
/*  6 */   GrowthRate(2),
/*    */   
/*  8 */   ProductionEfficiency(3),
/*  9 */   IncomeProduction(4),
/*    */   
/* 11 */   MonthlyLegacy(5),
/*    */   
/* 13 */   MaxManpower(6),
/*    */   
/* 15 */   ArmyMaintenance(7),
/* 16 */   RecruitmentTime(8),
/*    */   
/* 18 */   RecruitArmyCost(9),
/*    */   
/* 20 */   Research(10),
/*    */   
/* 22 */   ConstructionCost(11),
/* 23 */   AdministrationBuildingsCost(12),
/* 24 */   MilitaryBuildingsCost(13),
/* 25 */   EconomyBuildingsCost(14),
/*    */   
/* 27 */   ConstructionTime(15),
/*    */   
/* 29 */   InvestInEconomyCost(16),
/* 30 */   IncreaseManpowerCost(17),
/* 31 */   IncreaseTaxEfficiencyCost(18),
/* 32 */   IncreaseGrowthRateCost(19),
/* 33 */   DevelopInfrastructureCost(20),
/*    */   
/* 35 */   GeneralAttack(21),
/* 36 */   GeneralDefense(22),
/*    */   
/* 38 */   UnitsAttack(23),
/* 39 */   UnitsDefense(24),
/*    */   
/* 41 */   MaxMorale(25),
/* 42 */   ArmyMovementSpeed(26),
/*    */   
/* 44 */   SiegeEffectiveness(27),
/*    */   
/* 46 */   ImproveRelationsModifier(28),
/* 47 */   LoanInterest(29),
/*    */   
/* 49 */   CoreCost(30),
/* 50 */   ReligionCost(31),
/*    */   
/* 52 */   RegimentsLimit(32);
/*    */   
/*    */   private final int id;
/*    */   
/*    */   M_Advisor_List(int id) {
/* 57 */     this.id = id;
/*    */   }
/*    */   
/*    */   public int getId() {
/* 61 */     return this.id;
/*    */   }
/*    */   
/*    */   public static M_Advisor_List fromId(int id) {
/* 65 */     for (M_Advisor_List field : values()) {
/* 66 */       if (field.getId() == id) {
/* 67 */         return field;
/*    */       }
/*    */     } 
/*    */     
/* 71 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Advisor\M_Advisor_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */