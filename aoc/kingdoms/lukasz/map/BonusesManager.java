/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBonuses;
/*     */ 
/*     */ public class BonusesManager {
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
/*  30 */     if (building < 0 || building >= BuildingsManager.buildings.size() || buildingID < 0) return;
/*  31 */     BuildingsManager.Buildings buildingData = (BuildingsManager.Buildings)BuildingsManager.buildings.get(building);
/*  32 */     if (!hasBonusIndex(buildingData, buildingID)) return;
/*  33 */     Province province = Game.getProvince(iProvinceID);
/*     */     
/*  32 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).UniqueCapitalBuilding && Game.getCiv(province.getCivID()).getCapitalProvinceID() != iProvinceID) {
/*     */       return;
/*     */     }
/*     */     
/*  36 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy != null) {
/*  37 */       province.provBonuses.MonthlyLegacy += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID] * mod;
/*     */       
/*  39 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID] != 0.0F) {
/*  40 */         Game.gameThread.addCivUpdateLegacyPerMonth(province.getCivID());
/*     */       }
/*     */     } 
/*     */     
/*  44 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus != null) {
/*  45 */       province.provBonuses.DefenseBonus += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID] * mod;
/*     */     }
/*     */     
/*  48 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel != null) {
/*  49 */       province.provBonuses.FortLevel += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID] * mod;
/*     */     }
/*     */     
/*  52 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense != null) {
/*  53 */       province.provBonuses.FortDefense += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID] * mod;
/*     */     }
/*     */     
/*  56 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower != null) {
/*  57 */       province.provBonuses.MaximumManpower += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID] * mod;
/*     */       
/*  59 */       Game.gameThreadTurns.addCivUpdateMaxManpower(province.getCivID());
/*     */     } 
/*     */     
/*  62 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower != null) {
/*  63 */       province.provBonuses.LocalManpower = (int)(province.provBonuses.LocalManpower + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] * mod);
/*     */       
/*  65 */       Game.gameThreadTurns.addCivUpdateMaxManpower(province.getCivID());
/*     */     } 
/*     */     
/*  68 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince != null) {
/*  69 */       province.provBonuses.RecruitArmyCostInProvince += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID] * mod;
/*     */     }
/*     */     
/*  72 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate != null) {
/*  73 */       province.provBonuses.LocalGrowthRate += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID] * mod;
/*     */       
/*  75 */       province.updateInfrastructureMax();
/*     */       
/*  77 */       if (province.haveResearchBuilding()) {
/*  78 */         Game.getCiv(province.getCivID()).updateResearchPerMonth();
/*  79 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/*  83 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost != null) {
/*  84 */       province.provBonuses.InvestInEconomyCost += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] * mod;
/*     */     }
/*     */     
/*  87 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus != null) {
/*  88 */       province.provBonuses.ConstructionTimeBonus += (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] * mod);
/*     */     }
/*     */     
/*  91 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost != null) {
/*  92 */       province.provBonuses.ConstructionCost += (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] * mod);
/*     */     }
/*     */     
/*  95 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost != null) {
/*  96 */       province.provBonuses.IncreaseGrowthRateCost += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] * mod;
/*     */     }
/*     */     
/*  99 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost != null) {
/* 100 */       province.provBonuses.IncreaseManpowerCost += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] * mod;
/*     */     }
/*     */     
/* 103 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost != null) {
/* 104 */       province.provBonuses.IncreaseTaxEfficiencyCost += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] * mod;
/*     */     }
/*     */     
/* 107 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost != null) {
/* 108 */       province.provBonuses.DevelopInfrastructureCost += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] * mod;
/*     */     }
/*     */     
/* 111 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance != null) {
/* 112 */       province.provBonuses.ProvinceMaintenance += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID] * mod;
/*     */       
/* 114 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID] != 0.0F) {
/* 115 */         province.updateProvinceIncome();
/* 116 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 120 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost != null) {
/* 121 */       province.provBonuses.MaintenanceCost += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID] * mod;
/*     */       
/* 123 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID] != 0.0F) {
/* 124 */         province.updateProvinceIncome();
/* 125 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 129 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome != null) {
/* 130 */       province.provBonuses.MonthlyIncome += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID] * mod;
/*     */       
/* 132 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID] != 0.0F) {
/* 133 */         province.updateProvinceIncome();
/* 134 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 138 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure != null) {
/* 139 */       province.provBonuses.MaxInfrastructure += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID] * mod;
/* 140 */       province.updateInfrastructureMax();
/*     */     } 
/*     */     
/* 143 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots != null) {
/* 144 */       province.provBonuses.BuildingSlots += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID] * mod;
/* 145 */       province.updateBuildingLimit();
/*     */     } 
/*     */     
/* 148 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency != null) {
/* 149 */       province.provBonuses.LocalTaxEfficiency += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID] * mod;
/*     */       
/* 151 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID] != 0.0F) {
/* 152 */         province.updateProvinceIncome();
/* 153 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 158 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed != null) {
/* 159 */       province.provBonuses.ArmyMovementSpeed += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] * mod;
/*     */     }
/*     */     
/* 162 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate != null) {
/* 163 */       province.provBonuses.DiseaseDeathRate += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] * mod;
/*     */     }
/*     */     
/* 166 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks != null) {
/* 167 */       province.provBonuses.CasualtiesNuclearAttacks += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] * mod;
/*     */     }
/*     */     
/* 170 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy != null) {
/* 171 */       province.provBonuses.Economy += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID] * mod;
/*     */       
/* 173 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID] != 0.0F) {
/* 174 */         province.updateBuildingLimit();
/* 175 */         province.updateInfrastructureMax();
/*     */         
/* 177 */         province.updateProvinceIncome();
/* 178 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 182 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints != null) {
/* 183 */       province.provBonuses.ResearchPoints += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID] * mod;
/*     */       
/* 185 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID] != 0.0F) {
/* 186 */         Game.gameThread.addCivUpdateResearchPerMonth(province.getCivID());
/* 187 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */         
/* 189 */         province.updateProvinceIncome();
/* 190 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 194 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency != null) {
/* 195 */       province.provBonuses.ProductionEfficiency += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID] * mod;
/*     */       
/* 197 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID] != 0.0F) {
/* 198 */         province.updateProvinceIncome();
/* 199 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 203 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction != null) {
/* 204 */       province.provBonuses.IncomeProduction += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID] * mod;
/*     */       
/* 206 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID] != 0.0F) {
/* 207 */         province.updateProvinceIncome();
/* 208 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */     
/* 212 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency != null) {
/* 213 */       (Game.getCiv(province.getCivID())).civBonuses.TaxEfficiency += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID] * mod;
/*     */       
/* 215 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID] != 0.0F) {
/* 216 */         province.updateProvinceIncome();
/* 217 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(province.getCivID());
/*     */       } 
/*     */     } 
/*     */   }
/*     */   private static boolean hasBonusIndex(BuildingsManager.Buildings buildingData, int buildingID) {
/*     */     return hasIndex(buildingData.MonthlyLegacy, buildingID) && hasIndex(buildingData.DefenseBonus, buildingID) && hasIndex(buildingData.FortLevel, buildingID) && hasIndex(buildingData.FortDefense, buildingID) && hasIndex(buildingData.MaximumManpower, buildingID) && hasIndex(buildingData.LocalManpower, buildingID) && hasIndex(buildingData.RecruitArmyCostInProvince, buildingID) && hasIndex(buildingData.LocalGrowthRate, buildingID) && hasIndex(buildingData.InvestInEconomyCost, buildingID) && hasIndex(buildingData.ConstructionTimeBonus, buildingID) && hasIndex(buildingData.ConstructionCost, buildingID) && hasIndex(buildingData.IncreaseGrowthRateCost, buildingID) && hasIndex(buildingData.IncreaseManpowerCost, buildingID) && hasIndex(buildingData.IncreaseTaxEfficiencyCost, buildingID) && hasIndex(buildingData.DevelopInfrastructureCost, buildingID) && hasIndex(buildingData.ProvinceMaintenance, buildingID) && hasIndex(buildingData.MaintenanceCost, buildingID) && hasIndex(buildingData.MonthlyIncome, buildingID) && hasIndex(buildingData.MaxInfrastructure, buildingID) && hasIndex(buildingData.BuildingSlots, buildingID) && hasIndex(buildingData.LocalTaxEfficiency, buildingID) && hasIndex(buildingData.ArmyMovementSpeed, buildingID) && hasIndex(buildingData.DiseaseDeathRate, buildingID) && hasIndex(buildingData.CasualtiesNuclearAttacks, buildingID) && hasIndex(buildingData.Economy, buildingID) && hasIndex(buildingData.ResearchPoints, buildingID) && hasIndex(buildingData.ProductionEfficiency, buildingID) && hasIndex(buildingData.IncomeProduction, buildingID) && hasIndex(buildingData.TaxEfficiency, buildingID);
/*     */   }
/*     */   
/*     */   private static boolean hasIndex(float[] values, int buildingID) {
/*     */     return (values == null || (buildingID >= 0 && buildingID < values.length));
/*     */   }
/*     */   
/*     */   private static boolean hasIndex(int[] values, int buildingID) {
/*     */     return (values == null || (buildingID >= 0 && buildingID < values.length));
/*     */   }/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\BonusesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */