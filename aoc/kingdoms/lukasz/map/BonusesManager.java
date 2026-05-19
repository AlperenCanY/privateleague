/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBonuses;
/*     */ 
/*     */ public class BonusesManager {
/*     */   private static boolean hasBonus(float[] values, int buildingID) {
/*     */     return values != null && buildingID >= 0 && buildingID < values.length;
/*     */   }
/*     */   
/*     */   private static boolean hasBonus(int[] values, int buildingID) {
/*     */     return values != null && buildingID >= 0 && buildingID < values.length;
/*     */   }
/*     */   
/*     */   public static void initAndBuildProvinceBonuses() {
/*     */     int i;
/*  10 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/*  11 */       (Game.getProvince(i)).provBonuses = new ProvinceBonuses();
/*     */     }
/*     */     
/*  14 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/*  15 */       if (!Game.getProvince(i).getSeaProvince()) {
/*  16 */         for (int j = 0; j < (Game.getProvince(i)).iBuildingsSize; j++) {
/*  17 */           updateBuildingBonuses(i, Game.getProvince(i).getBuildings(j).getBuilding(), Game.getProvince(i).getBuildings(j).getBuildingID(), 1);
/*     */         }
/*     */       }
/*     */     } 
/*     */     
/*  22 */     for (i = 1; i < Game.getCivsSize(); i++) {
/*  23 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && Game.getCiv(i).getCapitalProvinceID() >= 0) {
/*  24 */         Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).setIsCapital(true, true);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateBuildingBonuses(int iProvinceID, int building, int buildingID, int mod) {
/*  30 */     Province province = Game.getProvince(iProvinceID);
/*     */     if (building < 0 || building >= BuildingsManager.buildings.size() || buildingID < 0) {
/*     */       return;
/*     */     }
/*     */     BuildingsManager.Buildings buildingData = (BuildingsManager.Buildings)BuildingsManager.buildings.get(building);
/*     */     if (buildingData == null) {
/*     */       return;
/*     */     }
/*     */     
/*  32 */     if (buildingData.UniqueCapitalBuilding && Game.getCiv(province.getCivID()).getCapitalProvinceID() != iProvinceID) {
/*     */       return;
/*     */     }
/*     */     
/*  36 */     if (hasBonus(buildingData.MonthlyLegacy, buildingID)) {
/*  37 */       province.provBonuses.MonthlyLegacy += buildingData.MonthlyLegacy[buildingID] * mod;
/*     */       
/*  39 */       if (buildingData.MonthlyLegacy[buildingID] != 0.0F) {
/*  40 */         Game.gameThread.addCivUpdateLegacyPerMonth(province.getCivID());
/*     */       }
/*     */     } 
/*     */     
/*  44 */     if (hasBonus(buildingData.DefenseBonus, buildingID)) {
/*  45 */       province.provBonuses.DefenseBonus += buildingData.DefenseBonus[buildingID] * mod;
/*     */     }
/*     */     
/*  48 */     if (hasBonus(buildingData.FortLevel, buildingID)) {
/*  49 */       province.provBonuses.FortLevel += buildingData.FortLevel[buildingID] * mod;
/*     */     }
/*     */     
/*  52 */     if (hasBonus(buildingData.FortDefense, buildingID)) {
/*  53 */       province.provBonuses.FortDefense += buildingData.FortDefense[buildingID] * mod;
/*     */     }
/*     */     
/*  56 */     if (hasBonus(buildingData.MaximumManpower, buildingID)) {
/*  57 */       province.provBonuses.MaximumManpower += buildingData.MaximumManpower[buildingID] * mod;
/*     */       
/*  59 */       Game.gameThreadTurns.addCivUpdateMaxManpower(province.getCivID());
/*     */     } 
/*     */     
/*  62 */     if (hasBonus(buildingData.LocalManpower, buildingID)) {
/*  63 */       province.provBonuses.LocalManpower = (int)(province.provBonuses.LocalManpower + buildingData.LocalManpower[buildingID] * mod);
/*     */       
/*  65 */       Game.gameThreadTurns.addCivUpdateMaxManpower(province.getCivID());
/*     */     } 
/*     */     
/*  68 */     if (hasBonus(buildingData.RecruitArmyCostInProvince, buildingID)) {
/*  69 */       province.provBonuses.RecruitArmyCostInProvince += buildingData.RecruitArmyCostInProvince[buildingID] * mod;
/*     */     }
/*     */     
/*  72 */     if (hasBonus(buildingData.LocalGrowthRate, buildingID)) {
/*  73 */       province.provBonuses.LocalGrowthRate += buildingData.LocalGrowthRate[buildingID] * mod;
/*     */       
/*  75 */       province.updateInfrastructureMax();
/*     */       
/*  77 */       if (province.haveResearchBuilding()) {
/*  78 */         Game.getCiv(province.getCivID()).updateResearchPerMonth();
/*  79 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/*  83 */     if (hasBonus(buildingData.InvestInEconomyCost, buildingID)) {
/*  84 */       province.provBonuses.InvestInEconomyCost += buildingData.InvestInEconomyCost[buildingID] * mod;
/*     */     }
/*     */     
/*  87 */     if (hasBonus(buildingData.ConstructionTimeBonus, buildingID)) {
/*  88 */       province.provBonuses.ConstructionTimeBonus += (buildingData.ConstructionTimeBonus[buildingID] * mod);
/*     */     }
/*     */     
/*  91 */     if (hasBonus(buildingData.ConstructionCost, buildingID)) {
/*  92 */       province.provBonuses.ConstructionCost += (buildingData.ConstructionCost[buildingID] * mod);
/*     */     }
/*     */     
/*  95 */     if (hasBonus(buildingData.IncreaseGrowthRateCost, buildingID)) {
/*  96 */       province.provBonuses.IncreaseGrowthRateCost += buildingData.IncreaseGrowthRateCost[buildingID] * mod;
/*     */     }
/*     */     
/*  99 */     if (hasBonus(buildingData.IncreaseManpowerCost, buildingID)) {
/* 100 */       province.provBonuses.IncreaseManpowerCost += buildingData.IncreaseManpowerCost[buildingID] * mod;
/*     */     }
/*     */     
/* 103 */     if (hasBonus(buildingData.IncreaseTaxEfficiencyCost, buildingID)) {
/* 104 */       province.provBonuses.IncreaseTaxEfficiencyCost += buildingData.IncreaseTaxEfficiencyCost[buildingID] * mod;
/*     */     }
/*     */     
/* 107 */     if (hasBonus(buildingData.DevelopInfrastructureCost, buildingID)) {
/* 108 */       province.provBonuses.DevelopInfrastructureCost += buildingData.DevelopInfrastructureCost[buildingID] * mod;
/*     */     }
/*     */     
/* 111 */     if (hasBonus(buildingData.ProvinceMaintenance, buildingID)) {
/* 112 */       province.provBonuses.ProvinceMaintenance += buildingData.ProvinceMaintenance[buildingID] * mod;
/*     */       
/* 114 */       if (buildingData.ProvinceMaintenance[buildingID] != 0.0F) {
/* 115 */         province.updateProvinceIncome();
/* 116 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 120 */     if (hasBonus(buildingData.MaintenanceCost, buildingID)) {
/* 121 */       province.provBonuses.MaintenanceCost += buildingData.MaintenanceCost[buildingID] * mod;
/*     */       
/* 123 */       if (buildingData.MaintenanceCost[buildingID] != 0.0F) {
/* 124 */         province.updateProvinceIncome();
/* 125 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 129 */     if (hasBonus(buildingData.MonthlyIncome, buildingID)) {
/* 130 */       province.provBonuses.MonthlyIncome += buildingData.MonthlyIncome[buildingID] * mod;
/*     */       
/* 132 */       if (buildingData.MonthlyIncome[buildingID] != 0.0F) {
/* 133 */         province.updateProvinceIncome();
/* 134 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 138 */     if (hasBonus(buildingData.MaxInfrastructure, buildingID)) {
/* 139 */       province.provBonuses.MaxInfrastructure += buildingData.MaxInfrastructure[buildingID] * mod;
/* 140 */       province.updateInfrastructureMax();
/*     */     } 
/*     */     
/* 143 */     if (hasBonus(buildingData.BuildingSlots, buildingID)) {
/* 144 */       province.provBonuses.BuildingSlots += buildingData.BuildingSlots[buildingID] * mod;
/* 145 */       province.updateBuildingLimit();
/*     */     } 
/*     */     
/* 148 */     if (hasBonus(buildingData.LocalTaxEfficiency, buildingID)) {
/* 149 */       province.provBonuses.LocalTaxEfficiency += buildingData.LocalTaxEfficiency[buildingID] * mod;
/*     */       
/* 151 */       if (buildingData.LocalTaxEfficiency[buildingID] != 0.0F) {
/* 152 */         province.updateProvinceIncome();
/* 153 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 158 */     if (hasBonus(buildingData.ArmyMovementSpeed, buildingID)) {
/* 159 */       province.provBonuses.ArmyMovementSpeed += buildingData.ArmyMovementSpeed[buildingID] * mod;
/*     */     }
/*     */     
/* 162 */     if (hasBonus(buildingData.DiseaseDeathRate, buildingID)) {
/* 163 */       province.provBonuses.DiseaseDeathRate += buildingData.DiseaseDeathRate[buildingID] * mod;
/*     */     }
/*     */     
/* 166 */     if (hasBonus(buildingData.CasualtiesNuclearAttacks, buildingID)) {
/* 167 */       province.provBonuses.CasualtiesNuclearAttacks += buildingData.CasualtiesNuclearAttacks[buildingID] * mod;
/*     */     }
/*     */     
/* 170 */     if (hasBonus(buildingData.Economy, buildingID)) {
/* 171 */       province.provBonuses.Economy += buildingData.Economy[buildingID] * mod;
/*     */       
/* 173 */       if (buildingData.Economy[buildingID] != 0.0F) {
/* 174 */         province.updateBuildingLimit();
/* 175 */         province.updateInfrastructureMax();
/*     */         
/* 177 */         province.updateProvinceIncome();
/* 178 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 182 */     if (hasBonus(buildingData.ResearchPoints, buildingID)) {
/* 183 */       province.provBonuses.ResearchPoints += buildingData.ResearchPoints[buildingID] * mod;
/*     */       
/* 185 */       if (buildingData.ResearchPoints[buildingID] != 0.0F) {
/* 186 */         Game.gameThread.addCivUpdateResearchPerMonth(province.getCivID());
/* 187 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */         
/* 189 */         province.updateProvinceIncome();
/* 190 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 194 */     if (hasBonus(buildingData.ProductionEfficiency, buildingID)) {
/* 195 */       province.provBonuses.ProductionEfficiency += buildingData.ProductionEfficiency[buildingID] * mod;
/*     */       
/* 197 */       if (buildingData.ProductionEfficiency[buildingID] != 0.0F) {
/* 198 */         province.updateProvinceIncome();
/* 199 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 203 */     if (hasBonus(buildingData.IncomeProduction, buildingID)) {
/* 204 */       province.provBonuses.IncomeProduction += buildingData.IncomeProduction[buildingID] * mod;
/*     */       
/* 206 */       if (buildingData.IncomeProduction[buildingID] != 0.0F) {
/* 207 */         province.updateProvinceIncome();
/* 208 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 212 */     if (hasBonus(buildingData.TaxEfficiency, buildingID)) {
/* 213 */       (Game.getCiv(province.getCivID())).civBonuses.TaxEfficiency += buildingData.TaxEfficiency[buildingID] * mod;
/*     */       
/* 215 */       if (buildingData.TaxEfficiency[buildingID] != 0.0F) {
/* 216 */         province.updateProvinceIncome();
/* 217 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\map\BonusesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
