/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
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
/*     */ public class WondersManager
/*     */ {
/*  20 */   public static List<Wonders> wonders = new ArrayList<>();
/*  21 */   public static int wondersSize = 0;
/*     */   
/*  23 */   public static List<Image> wonderImages = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public static class ConfigWondersData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Wonders;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Wonders
/*     */   {
/*     */     public String Name;
/*     */     
/*     */     public int ImageID;
/*     */     
/*     */     public int ProvinceID;
/*     */     
/*     */     public int CostGold;
/*     */     
/*     */     public float MaintenanceCost;
/*     */     
/*     */     public int ConstructionTime;
/*     */     
/*     */     public float Legacy;
/*     */     
/*     */     public int AI;
/*     */     
/*     */     public String Wiki;
/*     */     
/*     */     public float MonthlyIncome;
/*     */     
/*     */     public float TaxEfficiency;
/*     */     
/*     */     public float ProvinceMaintenance;
/*     */     
/*     */     public float BuildingsMaintenanceCost;
/*     */     
/*     */     public float GrowthRate;
/*     */     
/*     */     public float ProductionEfficiency;
/*     */     
/*     */     public float MonthlyLegacy;
/*     */     
/*     */     public float MaxManpower;
/*     */     
/*     */     public float ManpowerRecoverySpeed;
/*     */     
/*     */     public float ArmyMaintenance;
/*     */     
/*     */     public float RecruitmentTime;
/*     */     
/*     */     public float RecruitArmyCost;
/*     */     
/*     */     public float RecruitArmyFirstLineCost;
/*     */     
/*     */     public float RecruitArmySecondLineCost;
/*     */     
/*     */     public float Research;
/*     */     
/*     */     public float ResearchPoints;
/*     */     
/*     */     public float TechnologyCost;
/*     */     
/*     */     public float ConstructionCost;
/*     */     
/*     */     public float AdministrationBuildingsCost;
/*     */     
/*     */     public float MilitaryBuildingsCost;
/*     */     
/*     */     public float EconomyBuildingsCost;
/*     */     public float ConstructionTimeBonus;
/*     */     public int BuildingSlot;
/*     */     public float InvestInEconomyCost;
/*     */     public float IncreaseTaxEfficiencyCost;
/*     */     public float IncreaseGrowthRateCost;
/*     */     public float IncreaseManpowerCost;
/*     */     public float DevelopInfrastructureCost;
/*     */     public int GeneralAttack;
/*     */     public int GeneralDefense;
/*     */     public int UnitsAttack;
/*     */     public int UnitsDefense;
/*     */     public int MaxInfrastructure;
/*     */     public int AdvisorMaxLevel;
/*     */     public int AdvisorPoolSize;
/*     */     public float MaxMorale;
/*     */     public float ArmyMovementSpeed;
/*     */     public float SiegeEffectiveness;
/*     */     public float ImproveRelationsModifier;
/*     */     public float IncomeFromVassals;
/*     */     public float DiplomacyPoints;
/*     */     public float LoanInterest;
/*     */     public int MaxNumberOfLoans;
/*     */     public float AggressiveExpansion;
/*     */     public float RevolutionaryRisk;
/*     */     public float CoreCost;
/*     */     public float DiseaseDeathRate;
/*     */     public int AllCharactersLifeExpectancy;
/*     */     public int RegimentsLimit;
/*     */     public int BattleWidth;
/*     */     public float Discipline;
/*     */     public float ManpowerRecoveryFromADisbandedArmy;
/*     */     public float MaximumAmountOfGold;
/*     */     public float LocalTaxEfficiency;
/*     */     public float Economy;
/*     */     public int DefenseBonus;
/*     */     public int FortLevel;
/*     */     public int FortDefense;
/*     */   }
/*     */   
/*     */   public static final void loadWonders() {
/*     */     try {
/* 136 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "Wonders.json").exists()) {
/* 137 */         FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "Wonders.json");
/*     */         
/* 139 */         String fileContent = fileList.readString();
/* 140 */         Json json = new Json();
/*     */         
/* 142 */         json.setElementType(ConfigWondersData.class, "Wonders", Wonders.class);
/* 143 */         ConfigWondersData data = (ConfigWondersData)json.fromJson(ConfigWondersData.class, fileContent);
/*     */         
/* 145 */         int id = 0;
/* 146 */         for (Object e : data.Wonders) {
/* 147 */           wonders.add((Wonders)e);
/*     */         }
/*     */       } 
/* 150 */     } catch (GdxRuntimeException ex) {
/* 151 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/* 154 */     wondersSize = wonders.size();
/*     */     
/* 156 */     for (int i = 0; i < wondersSize; i++) {
/* 157 */       ((Wonders)wonders.get(i)).Name = Game.lang.get(((Wonders)wonders.get(i)).Name);
/*     */     }
/*     */     
/* 160 */     loadWondersImages();
/*     */   }
/*     */   
/*     */   public static final void loadWondersImages() {
/* 164 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImages/" + "numOfImages.txt").exists()) {
/* 165 */       FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImages/" + "numOfImages.txt");
/* 166 */       int numOfImages = Integer.parseInt(tempFileT.readString());
/*     */       
/* 168 */       for (int i = 0; i < numOfImages; i++) {
/* 169 */         if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImages/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/* 170 */           wonderImages.add(new Image(ImageManager.loadTexture_RGB888("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImages/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         } else {
/*     */           
/* 173 */           wonderImages.add(new Image(ImageManager.loadTexture_RGB888("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImages/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void initProvinceWonders() {
/*     */     int i;
/* 182 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/* 183 */       (Game.getProvince(i)).wonderID = -1;
/* 184 */       Game.getProvince(i).setWonderBuilt(false);
/*     */     } 
/*     */     
/* 187 */     for (i = 0; i < wondersSize; i++) {
/* 188 */       (Game.getProvince(((Wonders)wonders.get(i)).ProvinceID)).wonderID = i;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateCivBonuses(int iCivID, int iWonderID, int mod) {
/* 195 */     (Game.getCiv(iCivID)).civBonuses.MonthlyIncome += ((Wonders)wonders.get(iWonderID)).MonthlyIncome * mod;
/*     */     
/* 197 */     (Game.getCiv(iCivID)).civBonuses.TaxEfficiency += ((Wonders)wonders.get(iWonderID)).ProductionEfficiency * mod;
/*     */     
/* 199 */     (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency += ((Wonders)wonders.get(iWonderID)).ProductionEfficiency * mod;
/*     */     
/* 201 */     (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance += ((Wonders)wonders.get(iWonderID)).ProvinceMaintenance * mod;
/* 202 */     (Game.getCiv(iCivID)).civBonuses.BuildingsMaintenanceCost += ((Wonders)wonders.get(iWonderID)).BuildingsMaintenanceCost * mod;
/*     */ 
/*     */ 
/*     */     
/* 206 */     if (((Wonders)wonders.get(iWonderID)).GrowthRate != 0.0F) {
/* 207 */       (Game.getCiv(iCivID)).civBonuses.GrowthRate += ((Wonders)wonders.get(iWonderID)).GrowthRate * mod;
/*     */       
/* 209 */       Game.getCiv(iCivID).updateResearchPerMonth();
/* 210 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 213 */     if (((Wonders)wonders.get(iWonderID)).MonthlyLegacy != 0.0F) {
/* 214 */       (Game.getCiv(iCivID)).civBonuses.MonthlyLegacy += ((Wonders)wonders.get(iWonderID)).MonthlyLegacy * mod;
/*     */       
/* 216 */       Game.gameThread.addCivUpdateLegacyPerMonth(iCivID);
/*     */     } 
/*     */     
/* 219 */     if (((Wonders)wonders.get(iWonderID)).MaxManpower != 0.0F) {
/* 220 */       (Game.getCiv(iCivID)).civBonuses.MaxManpower += ((Wonders)wonders.get(iWonderID)).MaxManpower * mod;
/*     */       
/* 222 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     } 
/* 224 */     if (((Wonders)wonders.get(iWonderID)).ManpowerRecoverySpeed != 0.0F) {
/* 225 */       (Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed += ((Wonders)wonders.get(iWonderID)).ManpowerRecoverySpeed * mod;
/*     */       
/* 227 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     } 
/*     */     
/* 230 */     if (((Wonders)wonders.get(iWonderID)).ArmyMaintenance != 0.0F) {
/* 231 */       (Game.getCiv(iCivID)).civBonuses.ArmyMaintenance += ((Wonders)wonders.get(iWonderID)).ArmyMaintenance * mod;
/*     */       
/* 233 */       Game.gameThread.addCivUpdateArmyMaintenance(iCivID);
/*     */     } 
/*     */     
/* 236 */     (Game.getCiv(iCivID)).civBonuses.RecruitmentTime += ((Wonders)wonders.get(iWonderID)).RecruitmentTime * mod;
/*     */     
/* 238 */     (Game.getCiv(iCivID)).civBonuses.RecruitArmyCost += ((Wonders)wonders.get(iWonderID)).RecruitArmyCost * mod;
/* 239 */     (Game.getCiv(iCivID)).civBonuses.RecruitArmyFirstLineCost += ((Wonders)wonders.get(iWonderID)).RecruitArmyFirstLineCost * mod;
/* 240 */     (Game.getCiv(iCivID)).civBonuses.RecruitArmySecondLineCost += ((Wonders)wonders.get(iWonderID)).RecruitArmySecondLineCost * mod;
/*     */     
/* 242 */     if (((Wonders)wonders.get(iWonderID)).ResearchPoints != 0.0F) {
/* 243 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/* 244 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/* 246 */     (Game.getCiv(iCivID)).civBonuses.ResearchPoints += ((Wonders)wonders.get(iWonderID)).ResearchPoints * mod;
/* 247 */     (Game.getCiv(iCivID)).civBonuses.TechnologyCost += ((Wonders)wonders.get(iWonderID)).TechnologyCost * mod;
/*     */     
/* 249 */     (Game.getCiv(iCivID)).civBonuses.ConstructionCost += ((Wonders)wonders.get(iWonderID)).ConstructionCost * mod;
/* 250 */     (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost += ((Wonders)wonders.get(iWonderID)).AdministrationBuildingsCost * mod;
/* 251 */     (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost += ((Wonders)wonders.get(iWonderID)).MilitaryBuildingsCost * mod;
/* 252 */     (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost += ((Wonders)wonders.get(iWonderID)).EconomyBuildingsCost * mod;
/*     */     
/* 254 */     (Game.getCiv(iCivID)).civBonuses.ConstructionTime += ((Wonders)wonders.get(iWonderID)).ConstructionTimeBonus * mod;
/*     */     
/* 256 */     (Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost += ((Wonders)wonders.get(iWonderID)).DevelopInfrastructureCost * mod;
/* 257 */     (Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost += ((Wonders)wonders.get(iWonderID)).IncreaseTaxEfficiencyCost * mod;
/* 258 */     (Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost += ((Wonders)wonders.get(iWonderID)).IncreaseGrowthRateCost * mod;
/* 259 */     (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost += ((Wonders)wonders.get(iWonderID)).InvestInEconomyCost * mod;
/* 260 */     (Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost += ((Wonders)wonders.get(iWonderID)).IncreaseManpowerCost * mod;
/*     */     
/* 262 */     (Game.getCiv(iCivID)).civBonuses.GeneralAttack += ((Wonders)wonders.get(iWonderID)).GeneralAttack * mod;
/* 263 */     (Game.getCiv(iCivID)).civBonuses.GeneralDefense += ((Wonders)wonders.get(iWonderID)).GeneralDefense * mod;
/*     */     
/* 265 */     (Game.getCiv(iCivID)).civBonuses.UnitsAttack += ((Wonders)wonders.get(iWonderID)).UnitsAttack * mod;
/* 266 */     (Game.getCiv(iCivID)).civBonuses.UnitsDefense += ((Wonders)wonders.get(iWonderID)).UnitsDefense * mod;
/*     */ 
/*     */     
/* 269 */     if (((Wonders)wonders.get(iWonderID)).MaxInfrastructure != 0) {
/* 270 */       (Game.getCiv(iCivID)).civBonuses.MaxInfrastructure += ((Wonders)wonders.get(iWonderID)).MaxInfrastructure * mod;
/*     */       
/* 272 */       Game.getCiv(iCivID).updateInfrastructureMax();
/*     */     } 
/*     */     
/* 275 */     (Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel += ((Wonders)wonders.get(iWonderID)).AdvisorMaxLevel * mod;
/* 276 */     (Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize += ((Wonders)wonders.get(iWonderID)).AdvisorPoolSize * mod;
/* 277 */     (Game.getCiv(iCivID)).civBonuses.MaxMorale += ((Wonders)wonders.get(iWonderID)).MaxMorale * mod;
/* 278 */     (Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed += ((Wonders)wonders.get(iWonderID)).ArmyMovementSpeed * mod;
/*     */     
/* 280 */     (Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness += ((Wonders)wonders.get(iWonderID)).SiegeEffectiveness * mod;
/*     */     
/* 282 */     (Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier += ((Wonders)wonders.get(iWonderID)).ImproveRelationsModifier * mod;
/*     */     
/* 284 */     (Game.getCiv(iCivID)).civBonuses.IncomeFromVassals += ((Wonders)wonders.get(iWonderID)).IncomeFromVassals * mod;
/*     */     
/* 286 */     if (((Wonders)wonders.get(iWonderID)).DiplomacyPoints != 0.0F) {
/* 287 */       (Game.getCiv(iCivID)).civBonuses.DiplomacyPoints += ((Wonders)wonders.get(iWonderID)).DiplomacyPoints * mod;
/*     */       
/* 289 */       Game.getCiv(iCivID).updateDiplomacyPerMonth();
/*     */     } 
/*     */     
/* 292 */     (Game.getCiv(iCivID)).civBonuses.LoanInterest += ((Wonders)wonders.get(iWonderID)).LoanInterest * mod;
/* 293 */     (Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans += ((Wonders)wonders.get(iWonderID)).MaxNumberOfLoans * mod;
/*     */     
/* 295 */     (Game.getCiv(iCivID)).civBonuses.AggressiveExpansion += ((Wonders)wonders.get(iWonderID)).AggressiveExpansion * mod;
/*     */     
/* 297 */     (Game.getCiv(iCivID)).civBonuses.RevolutionaryRisk += ((Wonders)wonders.get(iWonderID)).RevolutionaryRisk * mod;
/*     */     
/* 299 */     (Game.getCiv(iCivID)).civBonuses.CoreCost += ((Wonders)wonders.get(iWonderID)).CoreCost * mod;
/* 300 */     (Game.getCiv(iCivID)).civBonuses.DiseaseDeathRate += ((Wonders)wonders.get(iWonderID)).DiseaseDeathRate * mod;
/*     */     
/* 302 */     (Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy += ((Wonders)wonders.get(iWonderID)).AllCharactersLifeExpectancy * mod;
/*     */     
/* 304 */     (Game.getCiv(iCivID)).civBonuses.BattleWidth += ((Wonders)wonders.get(iWonderID)).BattleWidth * mod;
/* 305 */     (Game.getCiv(iCivID)).civBonuses.Discipline += ((Wonders)wonders.get(iWonderID)).Discipline * mod;
/* 306 */     (Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold += ((Wonders)wonders.get(iWonderID)).MaximumAmountOfGold * mod;
/*     */     
/* 308 */     if (((Wonders)wonders.get(iWonderID)).RegimentsLimit != 0) {
/* 309 */       (Game.getCiv(iCivID)).civBonuses.RegimentsLimit += ((Wonders)wonders.get(iWonderID)).RegimentsLimit * mod;
/* 310 */       Game.getCiv(iCivID).updateRegimentsLimit();
/*     */     } 
/*     */     
/* 313 */     (Game.getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy += ((Wonders)wonders.get(iWonderID)).ManpowerRecoveryFromADisbandedArmy * mod;
/*     */ 
/*     */     
/* 316 */     Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/*     */   }
/*     */   
/*     */   public static final void updateProvinceBonuses(int iProvinceID, int iWonderID, int mod) {
/* 320 */     (Game.getProvince(iProvinceID)).provBonuses.LocalTaxEfficiency += ((Wonders)wonders.get(iWonderID)).LocalTaxEfficiency * mod;
/* 321 */     (Game.getProvince(iProvinceID)).provBonuses.Economy += ((Wonders)wonders.get(iWonderID)).Economy * mod;
/* 322 */     (Game.getProvince(iProvinceID)).provBonuses.DefenseBonus += ((Wonders)wonders.get(iWonderID)).DefenseBonus * mod;
/* 323 */     (Game.getProvince(iProvinceID)).provBonuses.FortLevel += ((Wonders)wonders.get(iWonderID)).FortLevel * mod;
/* 324 */     (Game.getProvince(iProvinceID)).provBonuses.FortDefense += ((Wonders)wonders.get(iWonderID)).FortDefense * mod;
/*     */   }
/*     */   
/*     */   public static final float getWonderConstructionCost(int iProvinceID, int iWonderID) {
/* 328 */     return Math.max(1.0F, ((Wonders)wonders.get(iWonderID)).CostGold * (1.0F + Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_WONDER_CONSTRUCTION_COST_PER_LVL + (Game.getCiv(Game.getProvince(iProvinceID).getCivID())).civBonuses.WonderConstructionCost));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\WondersManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */