/*     */ package aoc.kingdoms.lukasz.map.advisors;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
/*     */ 
/*     */ public class AdvisorSerializer
/*     */   implements Json.Serializer<Advisor>
/*     */ {
/*     */   public void write(Json json, Advisor advisor, Class knownType) {
/*  10 */     json.writeObjectStart();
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
/*  23 */     if (advisor.TaxEfficiency != 0.0F) json.writeValue("TaxEfficiency", Float.valueOf(advisor.TaxEfficiency)); 
/*  24 */     if (advisor.ProvinceMaintenance != 0.0F) json.writeValue("ProvinceMaintenance", Float.valueOf(advisor.ProvinceMaintenance)); 
/*  25 */     if (advisor.GrowthRate != 0.0F) json.writeValue("GrowthRate", Float.valueOf(advisor.GrowthRate));
/*     */     
/*  27 */     if (advisor.ProductionEfficiency != 0.0F) json.writeValue("ProductionEfficiency", Float.valueOf(advisor.ProductionEfficiency)); 
/*  28 */     if (advisor.IncomeProduction != 0.0F) json.writeValue("IncomeProduction", Float.valueOf(advisor.IncomeProduction));
/*     */     
/*  30 */     if (advisor.MonthlyLegacy != 0.0F) json.writeValue("MonthlyLegacy", Float.valueOf(advisor.MonthlyLegacy));
/*     */     
/*  32 */     if (advisor.MaxManpower != 0.0F) json.writeValue("MaxManpower", Float.valueOf(advisor.MaxManpower));
/*     */     
/*  34 */     if (advisor.ArmyMaintenance != 0.0F) json.writeValue("ArmyMaintenance", Float.valueOf(advisor.ArmyMaintenance)); 
/*  35 */     if (advisor.RecruitmentTime != 0.0F) json.writeValue("RecruitmentTime", Float.valueOf(advisor.RecruitmentTime));
/*     */     
/*  37 */     if (advisor.RecruitArmyCost != 0.0F) json.writeValue("RecruitArmyCost", Float.valueOf(advisor.RecruitArmyCost));
/*     */     
/*  39 */     if (advisor.Research != 0.0F) json.writeValue("Research", Float.valueOf(advisor.Research));
/*     */     
/*  41 */     if (advisor.ConstructionCost != 0.0F) json.writeValue("ConstructionCost", Float.valueOf(advisor.ConstructionCost)); 
/*  42 */     if (advisor.AdministrationBuildingsCost != 0.0F) json.writeValue("AdministrationBuildingsCost", Float.valueOf(advisor.AdministrationBuildingsCost)); 
/*  43 */     if (advisor.MilitaryBuildingsCost != 0.0F) json.writeValue("MilitaryBuildingsCost", Float.valueOf(advisor.MilitaryBuildingsCost)); 
/*  44 */     if (advisor.EconomyBuildingsCost != 0.0F) json.writeValue("EconomyBuildingsCost", Float.valueOf(advisor.EconomyBuildingsCost));
/*     */     
/*  46 */     if (advisor.ConstructionTime != 0.0F) json.writeValue("ConstructionTime", Float.valueOf(advisor.ConstructionTime));
/*     */     
/*  48 */     if (advisor.InvestInEconomyCost != 0.0F) json.writeValue("InvestInEconomyCost", Float.valueOf(advisor.InvestInEconomyCost)); 
/*  49 */     if (advisor.IncreaseManpowerCost != 0.0F) json.writeValue("IncreaseManpowerCost", Float.valueOf(advisor.IncreaseManpowerCost)); 
/*  50 */     if (advisor.IncreaseTaxEfficiencyCost != 0.0F) json.writeValue("IncreaseTaxEfficiencyCost", Float.valueOf(advisor.IncreaseTaxEfficiencyCost)); 
/*  51 */     if (advisor.IncreaseGrowthRateCost != 0.0F) json.writeValue("IncreaseGrowthRateCost", Float.valueOf(advisor.IncreaseGrowthRateCost)); 
/*  52 */     if (advisor.DevelopInfrastructureCost != 0.0F) json.writeValue("DevelopInfrastructureCost", Float.valueOf(advisor.DevelopInfrastructureCost));
/*     */     
/*  54 */     if (advisor.GeneralAttack != 0.0F) json.writeValue("GeneralAttack", Float.valueOf(advisor.GeneralAttack)); 
/*  55 */     if (advisor.GeneralDefense != 0.0F) json.writeValue("GeneralDefense", Float.valueOf(advisor.GeneralDefense));
/*     */     
/*  57 */     if (advisor.UnitsAttack != 0.0F) json.writeValue("UnitsAttack", Float.valueOf(advisor.UnitsAttack)); 
/*  58 */     if (advisor.UnitsDefense != 0.0F) json.writeValue("UnitsDefense", Float.valueOf(advisor.UnitsDefense));
/*     */     
/*  60 */     if (advisor.MaxMorale != 0.0F) json.writeValue("MaxMorale", Float.valueOf(advisor.MaxMorale)); 
/*  61 */     if (advisor.ArmyMovementSpeed != 0.0F) json.writeValue("ArmyMovementSpeed", Float.valueOf(advisor.ArmyMovementSpeed));
/*     */     
/*  63 */     if (advisor.SiegeEffectiveness != 0.0F) json.writeValue("SiegeEffectiveness", Float.valueOf(advisor.SiegeEffectiveness));
/*     */     
/*  65 */     if (advisor.ImproveRelationsModifier != 0.0F) json.writeValue("ImproveRelationsModifier", Float.valueOf(advisor.ImproveRelationsModifier)); 
/*  66 */     if (advisor.LoanInterest != 0.0F) json.writeValue("LoanInterest", Float.valueOf(advisor.LoanInterest));
/*     */     
/*  68 */     if (advisor.CoreCost != 0.0F) json.writeValue("CoreCost", Float.valueOf(advisor.CoreCost)); 
/*  69 */     if (advisor.ReligionCost != 0.0F) json.writeValue("ReligionCost", Float.valueOf(advisor.ReligionCost));
/*     */     
/*  71 */     if (advisor.RegimentsLimit != 0) json.writeValue("RegimentsLimit", Integer.valueOf(advisor.RegimentsLimit));
/*     */     
/*  73 */     json.writeObjectEnd();
/*     */   }
/*     */ 
/*     */   
/*     */   public Advisor read(Json json, JsonValue jsonData, Class type) {
/*  78 */     Advisor advisor = new Advisor();
/*  79 */     advisor.sName = jsonData.getString("sName", null);
/*     */     
/*  81 */     advisor.iYearOfBirth = jsonData.getInt("iYearOfBirth", 0);
/*  82 */     advisor.iMonthOfBirth = jsonData.getInt("iMonthOfBirth", 0);
/*  83 */     advisor.iDayOfBirth = jsonData.getInt("iDayOfBirth", 0);
/*     */     
/*  85 */     advisor.sIMG = jsonData.getString("sIMG", null);
/*  86 */     advisor.imageID = jsonData.getInt("imageID", 0);
/*  87 */     advisor.iLevel = jsonData.getInt("iLevel", 1);
/*     */     
/*  89 */     advisor.TaxEfficiency = jsonData.getFloat("TaxEfficiency", 0.0F);
/*  90 */     advisor.ProvinceMaintenance = jsonData.getFloat("ProvinceMaintenance", 0.0F);
/*  91 */     advisor.GrowthRate = jsonData.getFloat("GrowthRate", 0.0F);
/*     */     
/*  93 */     advisor.ProductionEfficiency = jsonData.getFloat("ProductionEfficiency", 0.0F);
/*  94 */     advisor.IncomeProduction = jsonData.getFloat("IncomeProduction", 0.0F);
/*     */     
/*  96 */     advisor.MonthlyLegacy = jsonData.getFloat("MonthlyLegacy", 0.0F);
/*     */     
/*  98 */     advisor.MaxManpower = jsonData.getFloat("MaxManpower", 0.0F);
/*     */     
/* 100 */     advisor.ArmyMaintenance = jsonData.getFloat("ArmyMaintenance", 0.0F);
/* 101 */     advisor.RecruitmentTime = jsonData.getFloat("RecruitmentTime", 0.0F);
/*     */     
/* 103 */     advisor.RecruitArmyCost = jsonData.getFloat("RecruitArmyCost", 0.0F);
/*     */     
/* 105 */     advisor.Research = jsonData.getFloat("Research", 0.0F);
/*     */     
/* 107 */     advisor.ConstructionCost = jsonData.getFloat("ConstructionCost", 0.0F);
/* 108 */     advisor.AdministrationBuildingsCost = jsonData.getFloat("AdministrationBuildingsCost", 0.0F);
/* 109 */     advisor.MilitaryBuildingsCost = jsonData.getFloat("MilitaryBuildingsCost", 0.0F);
/* 110 */     advisor.EconomyBuildingsCost = jsonData.getFloat("EconomyBuildingsCost", 0.0F);
/*     */     
/* 112 */     advisor.ConstructionTime = jsonData.getFloat("ConstructionTime", 0.0F);
/*     */     
/* 114 */     advisor.InvestInEconomyCost = jsonData.getFloat("InvestInEconomyCost", 0.0F);
/* 115 */     advisor.IncreaseManpowerCost = jsonData.getFloat("IncreaseManpowerCost", 0.0F);
/* 116 */     advisor.IncreaseTaxEfficiencyCost = jsonData.getFloat("IncreaseTaxEfficiencyCost", 0.0F);
/* 117 */     advisor.IncreaseGrowthRateCost = jsonData.getFloat("IncreaseGrowthRateCost", 0.0F);
/* 118 */     advisor.DevelopInfrastructureCost = jsonData.getFloat("DevelopInfrastructureCost", 0.0F);
/*     */     
/* 120 */     advisor.GeneralAttack = jsonData.getFloat("GeneralAttack", 0.0F);
/* 121 */     advisor.GeneralDefense = jsonData.getFloat("GeneralDefense", 0.0F);
/*     */     
/* 123 */     advisor.UnitsAttack = jsonData.getFloat("UnitsAttack", 0.0F);
/* 124 */     advisor.UnitsDefense = jsonData.getFloat("UnitsDefense", 0.0F);
/*     */     
/* 126 */     advisor.MaxMorale = jsonData.getFloat("MaxMorale", 0.0F);
/* 127 */     advisor.ArmyMovementSpeed = jsonData.getFloat("ArmyMovementSpeed", 0.0F);
/*     */     
/* 129 */     advisor.SiegeEffectiveness = jsonData.getFloat("SiegeEffectiveness", 0.0F);
/*     */     
/* 131 */     advisor.ImproveRelationsModifier = jsonData.getFloat("ImproveRelationsModifier", 0.0F);
/* 132 */     advisor.LoanInterest = jsonData.getFloat("LoanInterest", 0.0F);
/*     */     
/* 134 */     advisor.CoreCost = jsonData.getFloat("CoreCost", 0.0F);
/* 135 */     advisor.ReligionCost = jsonData.getFloat("ReligionCost", 0.0F);
/*     */     
/* 137 */     advisor.RegimentsLimit = jsonData.getInt("RegimentsLimit", 0);
/*     */     
/* 139 */     return advisor;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\advisors\AdvisorSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */