/*    */ package aoc.kingdoms.lukasz.map.advisors;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Advisor
/*    */ {
/* 10 */   public String sName = null;
/*    */   
/* 12 */   public int iYearOfBirth = 0;
/* 13 */   public int iMonthOfBirth = 0;
/* 14 */   public int iDayOfBirth = 0;
/*    */   
/* 16 */   public String sIMG = null;
/*    */   
/* 18 */   public int imageID = 0;
/*    */   
/* 20 */   public int iLevel = 1;
/*    */   public float TaxEfficiency;
/*    */   public float ProvinceMaintenance;
/*    */   
/*    */   public Advisor(String sName, int imageID, int iYearOfBirth, String sIMG) {
/* 25 */     this.sName = sName;
/* 26 */     this.imageID = imageID;
/* 27 */     this.iYearOfBirth = iYearOfBirth;
/*    */     
/* 29 */     this.sIMG = sIMG;
/*    */     
/* 31 */     this.iMonthOfBirth = 1 + Game.oR.nextInt(12);
/* 32 */     this.iDayOfBirth = 1 + Game.oR.nextInt(Game_Calendar.getNumOfDaysInMonth(this.iMonthOfBirth));
/*    */   }
/*    */   
/*    */   public float GrowthRate;
/*    */   public float ProductionEfficiency;
/*    */   public float IncomeProduction;
/*    */   public float MonthlyLegacy;
/*    */   public float MaxManpower;
/*    */   public float ArmyMaintenance;
/*    */   public float RecruitmentTime;
/*    */   public float RecruitArmyCost;
/*    */   public float Research;
/*    */   public float ConstructionCost;
/*    */   public float AdministrationBuildingsCost;
/*    */   public float MilitaryBuildingsCost;
/*    */   public float EconomyBuildingsCost;
/*    */   public float ConstructionTime;
/*    */   public float InvestInEconomyCost;
/*    */   public float IncreaseManpowerCost;
/*    */   public float IncreaseTaxEfficiencyCost;
/*    */   public float IncreaseGrowthRateCost;
/*    */   public float DevelopInfrastructureCost;
/*    */   public float GeneralAttack;
/*    */   public float GeneralDefense;
/*    */   public float UnitsAttack;
/*    */   public float UnitsDefense;
/*    */   public float MaxMorale;
/*    */   public float ArmyMovementSpeed;
/*    */   public float SiegeEffectiveness;
/*    */   public float ImproveRelationsModifier;
/*    */   public float LoanInterest;
/*    */   public float CoreCost;
/*    */   public float ReligionCost;
/*    */   public int RegimentsLimit;
/*    */   
/*    */   public Advisor() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\advisors\Advisor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */