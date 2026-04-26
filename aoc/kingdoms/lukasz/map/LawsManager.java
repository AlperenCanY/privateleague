/*      */ package aoc.kingdoms.lukasz.map;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Laws;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import com.badlogic.gdx.utils.Json;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class LawsManager
/*      */ {
/*   39 */   public static List<Image> lawsImages = new ArrayList<>();
/*      */   
/*   41 */   public static List<Law> laws = new ArrayList<>();
/*   42 */   public static int iLawsSize = 0;
/*      */ 
/*      */   
/*      */   public static class ConfigLawData
/*      */   {
/*      */     public String Age_of_History;
/*      */     
/*      */     public ArrayList Law;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class Law
/*      */   {
/*      */     public int[] ImageID;
/*      */     
/*      */     public String Title;
/*      */     
/*      */     public String[] Law;
/*      */     
/*      */     public String[] LawDesc;
/*      */     
/*      */     public int[] RequiredTechID;
/*      */     
/*      */     public int[] RequiredGovernmentID;
/*      */     
/*      */     public float[] MonthlyIncome;
/*      */     
/*      */     public float[] MonthlyLegacy;
/*      */     
/*      */     public float[] MonthlyLegacy_Percentage;
/*      */     
/*      */     public float[] Gold;
/*      */     
/*      */     public float[] ConstructionCost;
/*      */     
/*      */     public float[] AdministrationBuildingsCost;
/*      */     
/*      */     public float[] MilitaryBuildingsCost;
/*      */     
/*      */     public float[] EconomyBuildingsCost;
/*      */     
/*      */     public float[] ConstructionTime;
/*      */     
/*      */     public float[] WonderConstructionCost;
/*      */     
/*      */     public float[] TaxEfficiency;
/*      */     
/*      */     public float[] ProvinceMaintenance;
/*      */     
/*      */     public float[] BuildingsMaintenanceCost;
/*      */     
/*      */     public float[] ArmyMaintenance;
/*      */     
/*      */     public int[] MaxManpower;
/*      */     
/*      */     public float[] MaxManpower_Percentage;
/*      */     
/*      */     public float[] ManpowerRecoverySpeed;
/*      */     
/*      */     public float[] ReinforcementSpeed;
/*      */     
/*      */     public float[] ArmyMovementSpeed;
/*      */     
/*      */     public float[] Research;
/*      */     
/*      */     public float[] ResearchPoints;
/*      */     
/*      */     public float[] MaxMorale;
/*      */     
/*      */     public float[] ArmyMoraleRecovery;
/*      */     
/*      */     public float[] WarScoreCost;
/*      */     
/*      */     public int[] BuildingSlot;
/*      */     
/*      */     public int[] MaxInfrastructure;
/*      */     
/*      */     public float[] Devastation;
/*      */     
/*      */     public float[] GrowthRate;
/*      */     
/*      */     public float[] IncomeProduction;
/*      */     public float[] ProductionEfficiency;
/*      */     public float[] IncomeTaxation;
/*      */     public float[] IncomeEconomy;
/*      */     public float[] InvestInEconomyCost;
/*      */     public float[] IncreaseManpowerCost;
/*      */     public float[] IncreaseTaxEfficiencyCost;
/*      */     public float[] IncreaseGrowthRateCost;
/*      */     public float[] DevelopInfrastructureCost;
/*      */     public int[] GeneralAttack;
/*      */     public int[] GeneralDefense;
/*      */     public int[] UnitsAttack;
/*      */     public int[] UnitsDefense;
/*      */     public float[] SiegeEffectiveness;
/*      */     public float[] ImproveRelationsModifier;
/*      */     public float[] IncomeFromVassals;
/*      */     public float[] LoanInterest;
/*      */     public float[] DiplomacyPoints;
/*      */     public float[] CoreCost;
/*      */     public float[] ReligionCost;
/*      */     public float[] RecruitmentTime;
/*      */     public float[] RecruitArmyCost;
/*      */     public float[] RecruitArmyFirstLineCost;
/*      */     public float[] RecruitArmySecondLineCost;
/*      */     public int[] MaxNumOfAlliances;
/*      */     public int[] AdvisorMaxLevel;
/*      */     public int[] AdvisorPoolSize;
/*      */     public int[] MaxNumberOfLoans;
/*      */     public int[] MaximumLevelOfTheMilitaryAcademyForGenerals;
/*      */     public int[] MaximumLevelOfTheMilitaryAcademy;
/*      */     public int[] MaximumLevelOfTheSupremeCourt;
/*      */     public int[] MaximumLevelOfCapitalCity;
/*      */     public float[] AggressiveExpansion;
/*      */     public float[] DiseaseDeathRate;
/*      */     public float[] AdvisorCost;
/*      */     public float[] GeneralCost;
/*      */     public int[] BattleWidth;
/*      */     public float[] Discipline;
/*      */     public float[] ManpowerRecoveryFromADisbandedArmy;
/*      */     public float[] MaximumAmountOfGold;
/*      */     public float[] MaximumAmountOfGold_Percentage;
/*      */     public float[] Loot;
/*      */     public int[] AllCharactersLifeExpectancy;
/*      */     public int[] RegimentsLimit;
/*      */     public boolean[] UnlocksColonization;
/*      */   }
/*      */   
/*      */   public static final void updateCivBonuses(int i, int j, int iCivID, float mod) {
/*  171 */     if (j >= ((Law)laws.get(i)).ImageID.length) {
/*      */       return;
/*      */     }
/*      */     
/*  175 */     if (((Law)laws.get(i)).TaxEfficiency != null) {
/*  176 */       (Game.getCiv(iCivID)).civBonuses.TaxEfficiency += ((Law)laws.get(i)).TaxEfficiency[j] * mod;
/*      */     }
/*  178 */     if (((Law)laws.get(i)).ProvinceMaintenance != null) {
/*  179 */       (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance += ((Law)laws.get(i)).ProvinceMaintenance[j] * mod;
/*      */     }
/*  181 */     if (((Law)laws.get(i)).BuildingsMaintenanceCost != null) {
/*  182 */       (Game.getCiv(iCivID)).civBonuses.BuildingsMaintenanceCost += ((Law)laws.get(i)).BuildingsMaintenanceCost[j] * mod;
/*      */     }
/*      */     
/*  185 */     if (((Law)laws.get(i)).ConstructionTime != null) {
/*  186 */       (Game.getCiv(iCivID)).civBonuses.ConstructionTime += ((Law)laws.get(i)).ConstructionTime[j] * mod;
/*      */     }
/*      */     
/*  189 */     if (((Law)laws.get(i)).ConstructionCost != null) {
/*  190 */       (Game.getCiv(iCivID)).civBonuses.ConstructionCost += ((Law)laws.get(i)).ConstructionCost[j] * mod;
/*      */     }
/*      */     
/*  193 */     if (((Law)laws.get(i)).AdministrationBuildingsCost != null) {
/*  194 */       (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost += ((Law)laws.get(i)).AdministrationBuildingsCost[j] * mod;
/*      */     }
/*      */     
/*  197 */     if (((Law)laws.get(i)).MilitaryBuildingsCost != null) {
/*  198 */       (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost += ((Law)laws.get(i)).MilitaryBuildingsCost[j] * mod;
/*      */     }
/*      */     
/*  201 */     if (((Law)laws.get(i)).EconomyBuildingsCost != null) {
/*  202 */       (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost += ((Law)laws.get(i)).EconomyBuildingsCost[j] * mod;
/*      */     }
/*      */     
/*  205 */     if (((Law)laws.get(i)).WonderConstructionCost != null) {
/*  206 */       (Game.getCiv(iCivID)).civBonuses.WonderConstructionCost += ((Law)laws.get(i)).WonderConstructionCost[j] * mod;
/*      */     }
/*      */     
/*  209 */     if (((Law)laws.get(i)).MaxManpower != null) {
/*  210 */       (Game.getCiv(iCivID)).civBonuses.MaxManpower += ((Law)laws.get(i)).MaxManpower[j] * mod;
/*      */       
/*  212 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*      */     } 
/*      */     
/*  215 */     if (((Law)laws.get(i)).MaxManpower_Percentage != null) {
/*  216 */       (Game.getCiv(iCivID)).civBonuses.MaxManpower_Percentage += ((Law)laws.get(i)).MaxManpower_Percentage[j] * mod;
/*      */       
/*  218 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*      */     } 
/*      */     
/*  221 */     if (((Law)laws.get(i)).ManpowerRecoverySpeed != null) {
/*  222 */       (Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed += ((Law)laws.get(i)).ManpowerRecoverySpeed[j] * mod;
/*      */       
/*  224 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*      */     } 
/*      */     
/*  227 */     if (((Law)laws.get(i)).ArmyMoraleRecovery != null) {
/*  228 */       (Game.getCiv(iCivID)).civBonuses.ArmyMoraleRecovery += ((Law)laws.get(i)).ArmyMoraleRecovery[j] * mod;
/*      */     }
/*      */     
/*  231 */     if (((Law)laws.get(i)).WarScoreCost != null) {
/*  232 */       (Game.getCiv(iCivID)).civBonuses.WarScoreCost += ((Law)laws.get(i)).WarScoreCost[j] * mod;
/*      */     }
/*      */     
/*  235 */     if (((Law)laws.get(i)).Research != null) {
/*  236 */       (Game.getCiv(iCivID)).civBonuses.Research += ((Law)laws.get(i)).Research[j] * mod;
/*      */       
/*  238 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/*  239 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*      */     } 
/*      */     
/*  242 */     if (((Law)laws.get(i)).ResearchPoints != null) {
/*  243 */       (Game.getCiv(iCivID)).civBonuses.ResearchPoints += ((Law)laws.get(i)).ResearchPoints[j] * mod;
/*      */       
/*  245 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/*      */     } 
/*      */     
/*  248 */     if (((Law)laws.get(i)).Devastation != null) {
/*  249 */       (Game.getCiv(iCivID)).civBonuses.Devastation += ((Law)laws.get(i)).Devastation[j] * mod;
/*      */     }
/*      */     
/*  252 */     if (((Law)laws.get(i)).BuildingSlot != null) {
/*  253 */       (Game.getCiv(iCivID)).civBonuses.BuildingSlot = (int)((Game.getCiv(iCivID)).civBonuses.BuildingSlot + ((Law)laws.get(i)).BuildingSlot[j] * mod);
/*      */       
/*  255 */       Game.getCiv(iCivID).updateBuildingLimit();
/*      */     } 
/*      */     
/*  258 */     if (((Law)laws.get(i)).MaxInfrastructure != null) {
/*  259 */       (Game.getCiv(iCivID)).civBonuses.MaxInfrastructure = (int)((Game.getCiv(iCivID)).civBonuses.MaxInfrastructure + ((Law)laws.get(i)).MaxInfrastructure[j] * mod);
/*      */       
/*  261 */       Game.getCiv(iCivID).updateInfrastructureMax();
/*      */     } 
/*      */     
/*  264 */     if (((Law)laws.get(i)).MonthlyIncome != null) {
/*  265 */       (Game.getCiv(iCivID)).civBonuses.MonthlyIncome += ((Law)laws.get(i)).MonthlyIncome[j] * mod;
/*      */     }
/*      */     
/*  268 */     if (((Law)laws.get(i)).Gold != null) {
/*  269 */       (Game.getCiv(iCivID)).fGold += ((Law)laws.get(i)).Gold[j] * mod;
/*      */     }
/*      */     
/*  272 */     if (((Law)laws.get(i)).MonthlyLegacy != null) {
/*  273 */       (Game.getCiv(iCivID)).civBonuses.MonthlyLegacy += ((Law)laws.get(i)).MonthlyLegacy[j] * mod;
/*  274 */       Game.gameThread.addCivUpdateLegacyPerMonth(iCivID);
/*      */     } 
/*      */     
/*  277 */     if (((Law)laws.get(i)).MonthlyLegacy_Percentage != null) {
/*  278 */       (Game.getCiv(iCivID)).civBonuses.MonthlyLegacy_Percentage += ((Law)laws.get(i)).MonthlyLegacy_Percentage[j] * mod;
/*  279 */       Game.gameThread.addCivUpdateLegacyPerMonth(iCivID);
/*      */     } 
/*      */     
/*  282 */     if (((Law)laws.get(i)).GrowthRate != null) {
/*  283 */       (Game.getCiv(iCivID)).civBonuses.GrowthRate += ((Law)laws.get(i)).GrowthRate[j] * mod;
/*      */       
/*  285 */       Game.getCiv(iCivID).updateResearchPerMonth();
/*  286 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*      */     } 
/*      */     
/*  289 */     if (((Law)laws.get(i)).IncomeProduction != null) {
/*  290 */       (Game.getCiv(iCivID)).civBonuses.IncomeProduction += ((Law)laws.get(i)).IncomeProduction[j] * mod;
/*      */     }
/*      */     
/*  293 */     if (((Law)laws.get(i)).IncomeEconomy != null) {
/*  294 */       (Game.getCiv(iCivID)).civBonuses.IncomeEconomy += ((Law)laws.get(i)).IncomeEconomy[j] * mod;
/*  295 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*      */     } 
/*      */     
/*  298 */     if (((Law)laws.get(i)).IncomeTaxation != null) {
/*  299 */       (Game.getCiv(iCivID)).civBonuses.IncomeTaxation += ((Law)laws.get(i)).IncomeTaxation[j] * mod;
/*  300 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*      */     } 
/*      */     
/*  303 */     if (((Law)laws.get(i)).ProductionEfficiency != null) {
/*  304 */       (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency += ((Law)laws.get(i)).ProductionEfficiency[j] * mod;
/*      */     }
/*      */     
/*  307 */     if (((Law)laws.get(i)).IncreaseManpowerCost != null) {
/*  308 */       (Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost += ((Law)laws.get(i)).IncreaseManpowerCost[j] * mod;
/*      */     }
/*      */     
/*  311 */     if (((Law)laws.get(i)).InvestInEconomyCost != null) {
/*  312 */       (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost += ((Law)laws.get(i)).InvestInEconomyCost[j] * mod;
/*      */     }
/*      */     
/*  315 */     if (((Law)laws.get(i)).IncreaseTaxEfficiencyCost != null) {
/*  316 */       (Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost += ((Law)laws.get(i)).IncreaseTaxEfficiencyCost[j] * mod;
/*      */     }
/*      */     
/*  319 */     if (((Law)laws.get(i)).IncreaseGrowthRateCost != null) {
/*  320 */       (Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost += ((Law)laws.get(i)).IncreaseGrowthRateCost[j] * mod;
/*      */     }
/*      */     
/*  323 */     if (((Law)laws.get(i)).DevelopInfrastructureCost != null) {
/*  324 */       (Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost += ((Law)laws.get(i)).DevelopInfrastructureCost[j] * mod;
/*      */     }
/*      */     
/*  327 */     if (((Law)laws.get(i)).GeneralAttack != null) {
/*  328 */       (Game.getCiv(iCivID)).civBonuses.GeneralAttack = (int)((Game.getCiv(iCivID)).civBonuses.GeneralAttack + ((Law)laws.get(i)).GeneralAttack[j] * mod);
/*      */     }
/*      */     
/*  331 */     if (((Law)laws.get(i)).GeneralDefense != null) {
/*  332 */       (Game.getCiv(iCivID)).civBonuses.GeneralDefense = (int)((Game.getCiv(iCivID)).civBonuses.GeneralDefense + ((Law)laws.get(i)).GeneralDefense[j] * mod);
/*      */     }
/*      */     
/*  335 */     if (((Law)laws.get(i)).UnitsAttack != null) {
/*  336 */       (Game.getCiv(iCivID)).civBonuses.UnitsAttack = (int)((Game.getCiv(iCivID)).civBonuses.UnitsAttack + ((Law)laws.get(i)).UnitsAttack[j] * mod);
/*      */     }
/*      */     
/*  339 */     if (((Law)laws.get(i)).UnitsDefense != null) {
/*  340 */       (Game.getCiv(iCivID)).civBonuses.UnitsDefense = (int)((Game.getCiv(iCivID)).civBonuses.UnitsDefense + ((Law)laws.get(i)).UnitsDefense[j] * mod);
/*      */     }
/*      */     
/*  343 */     if (((Law)laws.get(i)).MaxMorale != null) {
/*  344 */       (Game.getCiv(iCivID)).civBonuses.MaxMorale += ((Law)laws.get(i)).MaxMorale[j] * mod;
/*      */     }
/*      */     
/*  347 */     if (((Law)laws.get(i)).ArmyMovementSpeed != null) {
/*  348 */       (Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed += ((Law)laws.get(i)).ArmyMovementSpeed[j] * mod;
/*      */     }
/*      */     
/*  351 */     if (((Law)laws.get(i)).SiegeEffectiveness != null) {
/*  352 */       (Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness += ((Law)laws.get(i)).SiegeEffectiveness[j] * mod;
/*      */     }
/*      */     
/*  355 */     if (((Law)laws.get(i)).ImproveRelationsModifier != null) {
/*  356 */       (Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier += ((Law)laws.get(i)).ImproveRelationsModifier[j] * mod;
/*      */     }
/*      */     
/*  359 */     if (((Law)laws.get(i)).IncomeFromVassals != null) {
/*  360 */       (Game.getCiv(iCivID)).civBonuses.IncomeFromVassals += ((Law)laws.get(i)).IncomeFromVassals[j] * mod;
/*      */       
/*  362 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*      */     } 
/*      */     
/*  365 */     if (((Law)laws.get(i)).DiplomacyPoints != null) {
/*  366 */       (Game.getCiv(iCivID)).civBonuses.DiplomacyPoints += ((Law)laws.get(i)).DiplomacyPoints[j] * mod;
/*      */       
/*  368 */       Game.getCiv(iCivID).updateDiplomacyPerMonth();
/*      */     } 
/*      */     
/*  371 */     if (((Law)laws.get(i)).LoanInterest != null) {
/*  372 */       (Game.getCiv(iCivID)).civBonuses.LoanInterest += ((Law)laws.get(i)).LoanInterest[j] * mod;
/*      */     }
/*      */     
/*  375 */     if (((Law)laws.get(i)).MaxNumberOfLoans != null) {
/*  376 */       (Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans = (int)((Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans + ((Law)laws.get(i)).MaxNumberOfLoans[j] * mod);
/*      */     }
/*      */     
/*  379 */     if (((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals != null) {
/*  380 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals = (int)((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals + ((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j] * mod);
/*      */     }
/*      */     
/*  383 */     if (((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy != null) {
/*  384 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy = (int)((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy + ((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy[j] * mod);
/*      */     }
/*      */     
/*  387 */     if (((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt != null) {
/*  388 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt = (int)((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt + ((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt[j] * mod);
/*      */     }
/*      */     
/*  391 */     if (((Law)laws.get(i)).MaximumLevelOfCapitalCity != null) {
/*  392 */       (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity = (int)((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity + ((Law)laws.get(i)).MaximumLevelOfCapitalCity[j] * mod);
/*      */     }
/*      */     
/*  395 */     if (((Law)laws.get(i)).RecruitmentTime != null) {
/*  396 */       (Game.getCiv(iCivID)).civBonuses.RecruitmentTime += ((Law)laws.get(i)).RecruitmentTime[j] * mod;
/*      */     }
/*      */     
/*  399 */     if (((Law)laws.get(i)).CoreCost != null) {
/*  400 */       (Game.getCiv(iCivID)).civBonuses.CoreCost += ((Law)laws.get(i)).CoreCost[j] * mod;
/*      */     }
/*      */     
/*  403 */     if (((Law)laws.get(i)).ReligionCost != null) {
/*  404 */       (Game.getCiv(iCivID)).civBonuses.ReligionCost += ((Law)laws.get(i)).ReligionCost[j] * mod;
/*      */     }
/*      */     
/*  407 */     if (((Law)laws.get(i)).RecruitArmyCost != null) {
/*  408 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmyCost += ((Law)laws.get(i)).RecruitArmyCost[j] * mod;
/*      */     }
/*  410 */     if (((Law)laws.get(i)).RecruitArmyFirstLineCost != null) {
/*  411 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmyFirstLineCost += ((Law)laws.get(i)).RecruitArmyFirstLineCost[j] * mod;
/*      */     }
/*  413 */     if (((Law)laws.get(i)).RecruitArmySecondLineCost != null) {
/*  414 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmySecondLineCost += ((Law)laws.get(i)).RecruitArmySecondLineCost[j] * mod;
/*      */     }
/*      */     
/*  417 */     if (((Law)laws.get(i)).ArmyMaintenance != null) {
/*  418 */       (Game.getCiv(iCivID)).civBonuses.ArmyMaintenance += ((Law)laws.get(i)).ArmyMaintenance[j] * mod;
/*      */       
/*  420 */       Game.gameThread.addCivUpdateArmyMaintenance(iCivID);
/*      */     } 
/*      */     
/*  423 */     if (((Law)laws.get(i)).MaxNumOfAlliances != null) {
/*  424 */       (Game.getCiv(iCivID)).civBonuses.MaxNumOfAlliances = (int)((Game.getCiv(iCivID)).civBonuses.MaxNumOfAlliances + ((Law)laws.get(i)).MaxNumOfAlliances[j] * mod);
/*      */     }
/*      */     
/*  427 */     if (((Law)laws.get(i)).AdvisorMaxLevel != null) {
/*  428 */       (Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel = (int)((Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel + ((Law)laws.get(i)).AdvisorMaxLevel[j] * mod);
/*      */     }
/*      */     
/*  431 */     if (((Law)laws.get(i)).AdvisorPoolSize != null) {
/*  432 */       (Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize = (int)((Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize + ((Law)laws.get(i)).AdvisorPoolSize[j] * mod);
/*      */     }
/*      */     
/*  435 */     if (((Law)laws.get(i)).AdvisorCost != null) {
/*  436 */       (Game.getCiv(iCivID)).civBonuses.AdvisorCost += ((Law)laws.get(i)).AdvisorCost[j] * mod;
/*      */     }
/*      */     
/*  439 */     if (((Law)laws.get(i)).GeneralCost != null) {
/*  440 */       (Game.getCiv(iCivID)).civBonuses.GeneralCost += ((Law)laws.get(i)).GeneralCost[j] * mod;
/*      */     }
/*      */     
/*  443 */     if (((Law)laws.get(i)).AggressiveExpansion != null) {
/*  444 */       (Game.getCiv(iCivID)).civBonuses.AggressiveExpansion += ((Law)laws.get(i)).AggressiveExpansion[j] * mod;
/*      */     }
/*      */     
/*  447 */     if (((Law)laws.get(i)).DiseaseDeathRate != null) {
/*  448 */       (Game.getCiv(iCivID)).civBonuses.DiseaseDeathRate += ((Law)laws.get(i)).DiseaseDeathRate[j] * mod;
/*      */     }
/*      */     
/*  451 */     if (((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy != null) {
/*  452 */       (Game.getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy += ((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy[j] * mod;
/*      */     }
/*      */     
/*  455 */     if (((Law)laws.get(i)).BattleWidth != null) {
/*  456 */       (Game.getCiv(iCivID)).civBonuses.BattleWidth = (int)((Game.getCiv(iCivID)).civBonuses.BattleWidth + ((Law)laws.get(i)).BattleWidth[j] * mod);
/*      */     }
/*      */     
/*  459 */     if (((Law)laws.get(i)).AllCharactersLifeExpectancy != null) {
/*  460 */       (Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy = (int)((Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy + ((Law)laws.get(i)).AllCharactersLifeExpectancy[j] * mod);
/*      */     }
/*      */     
/*  463 */     if (((Law)laws.get(i)).UnlocksColonization != null) {
/*  464 */       (Game.getCiv(iCivID)).canColonize = ((Law)laws.get(i)).UnlocksColonization[j];
/*      */     }
/*      */     
/*  467 */     if (((Law)laws.get(i)).Discipline != null) {
/*  468 */       (Game.getCiv(iCivID)).civBonuses.Discipline += ((Law)laws.get(i)).Discipline[j] * mod;
/*      */     }
/*      */     
/*  471 */     if (((Law)laws.get(i)).MaximumAmountOfGold != null) {
/*  472 */       (Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold += ((Law)laws.get(i)).MaximumAmountOfGold[j] * mod;
/*      */     }
/*      */     
/*  475 */     if (((Law)laws.get(i)).MaximumAmountOfGold_Percentage != null) {
/*  476 */       (Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold_Percentage += ((Law)laws.get(i)).MaximumAmountOfGold_Percentage[j] * mod;
/*      */     }
/*      */     
/*  479 */     if (((Law)laws.get(i)).Loot != null) {
/*  480 */       (Game.getCiv(iCivID)).civBonuses.Loot += ((Law)laws.get(i)).Loot[j] * mod;
/*      */     }
/*      */     
/*  483 */     if (((Law)laws.get(i)).RegimentsLimit != null) {
/*  484 */       (Game.getCiv(iCivID)).civBonuses.RegimentsLimit = (int)((Game.getCiv(iCivID)).civBonuses.RegimentsLimit + ((Law)laws.get(i)).RegimentsLimit[j] * mod);
/*  485 */       Game.getCiv(iCivID).updateRegimentsLimit();
/*      */     } 
/*      */     
/*  488 */     Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadLaws() {
/*      */     try {
/*  495 */       FileHandle fileList = FileManager.loadFile("game/laws/Laws.json");
/*      */       
/*  497 */       String fileContent = fileList.readString();
/*  498 */       Json json = new Json();
/*      */       
/*  500 */       json.setElementType(ConfigLawData.class, "Law", Law.class);
/*  501 */       ConfigLawData data = (ConfigLawData)json.fromJson(ConfigLawData.class, fileContent);
/*      */       
/*  503 */       for (Object e : data.Law) {
/*  504 */         laws.add((Law)e);
/*      */       }
/*  506 */     } catch (GdxRuntimeException ex) {
/*  507 */       CFG.exceptionStack((Throwable)ex);
/*      */     } 
/*  509 */     iLawsSize = laws.size();
/*      */     
/*  511 */     loadLawsImages();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadLawsImages() {
/*  517 */     FileHandle tempFileT = FileManager.loadFile("game/laws/lawsImages/numOfImages.txt");
/*  518 */     int numOfImages = Integer.parseInt(tempFileT.readString());
/*      */     
/*  520 */     for (int i = 0; i < numOfImages; i++) {
/*  521 */       if (FileManager.loadFile("game/laws/lawsImages/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/*  522 */         lawsImages.add(new Image(ImageManager.loadTexture_RGB888("game/laws/lawsImages/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*      */       } else {
/*      */         
/*  525 */         lawsImages.add(new Image(ImageManager.loadTexture_RGB888("game/laws/lawsImages/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static MenuElement_Hover getHover(int i, int j) {
/*  534 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  535 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/*  537 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Law)laws.get(i)).Title), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  538 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.law, CFG.PADDING, 0));
/*  539 */     nElements.add(new MenuElement_HoverElement(nData));
/*  540 */     nData.clear();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  556 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get(((Law)laws.get(i)).Law[j]), "", Images.law, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/*  557 */     nElements.add(new MenuElement_HoverElement(nData));
/*  558 */     nData.clear();
/*      */     
/*  560 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/*  561 */     nElements.add(new MenuElement_HoverElement(nData));
/*  562 */     nData.clear();
/*      */     
/*  564 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get((((Law)laws.get(i)).LawDesc != null) ? ((Law)laws.get(i)).LawDesc[j] : (((Law)laws.get(i)).Law[j] + ".d")), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  565 */     nElements.add(new MenuElement_HoverElement(nData));
/*  566 */     nData.clear();
/*      */     
/*  568 */     nData.add(new MenuElement_HoverElement_Type_Line());
/*  569 */     nElements.add(new MenuElement_HoverElement(nData));
/*  570 */     nData.clear();
/*      */ 
/*      */     
/*  573 */     if (((Law)laws.get(i)).RequiredTechID[j] >= 0) {
/*  574 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/*  575 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Law)laws.get(i)).RequiredTechID[j])).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/*  576 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  577 */       nElements.add(new MenuElement_HoverElement(nData));
/*  578 */       nData.clear();
/*      */       
/*  580 */       nData.add(new MenuElement_HoverElement_Type_Line());
/*  581 */       nElements.add(new MenuElement_HoverElement(nData));
/*  582 */       nData.clear();
/*      */     } 
/*      */     
/*  585 */     if (((Law)laws.get(i)).RequiredGovernmentID != null) {
/*      */       try {
/*  587 */         if (((Law)laws.get(i)).RequiredGovernmentID[j] >= 0) {
/*  588 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Government") + ": ", CFG.FONT_REGULAR_SMALL));
/*  589 */           nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.ideologiesManager.getIdeology(((Law)laws.get(i)).RequiredGovernmentID[j])).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/*  590 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.government, CFG.PADDING, 0));
/*  591 */           nElements.add(new MenuElement_HoverElement(nData));
/*  592 */           nData.clear();
/*      */           
/*  594 */           nData.add(new MenuElement_HoverElement_Type_Line());
/*  595 */           nElements.add(new MenuElement_HoverElement(nData));
/*  596 */           nData.clear();
/*      */         } 
/*  598 */       } catch (Exception ex) {
/*  599 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */     
/*  603 */     if (((Law)laws.get(i)).ConstructionCost != null) {
/*  604 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", "" + CFG.getPrecision2(((Law)laws.get(i)).ConstructionCost[j] * 100.0F, 10) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  605 */       nElements.add(new MenuElement_HoverElement(nData));
/*  606 */       nData.clear();
/*      */     } 
/*  608 */     if (((Law)laws.get(i)).AdministrationBuildingsCost != null) {
/*  609 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdministrationBuildingsCost") + ": ", "" + CFG.getPrecision2(((Law)laws.get(i)).AdministrationBuildingsCost[j] * 100.0F, 10) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  610 */       nElements.add(new MenuElement_HoverElement(nData));
/*  611 */       nData.clear();
/*      */     } 
/*  613 */     if (((Law)laws.get(i)).MilitaryBuildingsCost != null) {
/*  614 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryBuildingsCost") + ": ", "" + CFG.getPrecision2(((Law)laws.get(i)).MilitaryBuildingsCost[j] * 100.0F, 10) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  615 */       nElements.add(new MenuElement_HoverElement(nData));
/*  616 */       nData.clear();
/*      */     } 
/*  618 */     if (((Law)laws.get(i)).EconomyBuildingsCost != null) {
/*  619 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("EconomyBuildingsCost") + ": ", "" + CFG.getPrecision2(((Law)laws.get(i)).EconomyBuildingsCost[j] * 100.0F, 10) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  620 */       nElements.add(new MenuElement_HoverElement(nData));
/*  621 */       nData.clear();
/*      */     } 
/*  623 */     if (((Law)laws.get(i)).ConstructionTime != null) {
/*  624 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionTime") + ": ", "" + CFG.getPrecision2(((Law)laws.get(i)).ConstructionTime[j] * 100.0F, 10) + "%", Images.buildTime, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  625 */       nElements.add(new MenuElement_HoverElement(nData));
/*  626 */       nData.clear();
/*      */     } 
/*  628 */     if (((Law)laws.get(i)).WonderConstructionCost != null) {
/*  629 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WonderConstructionCost") + ": ", "" + CFG.getPrecision2(((Law)laws.get(i)).WonderConstructionCost[j] * 100.0F, 10) + "%", Images.mapModesWonders, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  630 */       nElements.add(new MenuElement_HoverElement(nData));
/*  631 */       nData.clear();
/*      */     } 
/*  633 */     if (((Law)laws.get(i)).IncomeEconomy != null) {
/*  634 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncomeEconomy") + ": ", ((((Law)laws.get(i)).IncomeEconomy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncomeEconomy[j] * 100.0F, 10) + "%", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  635 */       nElements.add(new MenuElement_HoverElement(nData));
/*  636 */       nData.clear();
/*      */     } 
/*  638 */     if (((Law)laws.get(i)).IncomeTaxation != null) {
/*  639 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeTaxation") + ": ", ((((Law)laws.get(i)).IncomeTaxation[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncomeTaxation[j] * 100.0F, 10) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  640 */       nElements.add(new MenuElement_HoverElement(nData));
/*  641 */       nData.clear();
/*      */     } 
/*  643 */     if (((Law)laws.get(i)).TaxEfficiency != null) {
/*  644 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", ((((Law)laws.get(i)).TaxEfficiency[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).TaxEfficiency[j], 10) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  645 */       nElements.add(new MenuElement_HoverElement(nData));
/*  646 */       nData.clear();
/*      */     } 
/*  648 */     if (((Law)laws.get(i)).ProvinceMaintenance != null) {
/*  649 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenances") + ": ", ((((Law)laws.get(i)).ProvinceMaintenance[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ProvinceMaintenance[j], 10) + "%", Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  650 */       nElements.add(new MenuElement_HoverElement(nData));
/*  651 */       nData.clear();
/*      */     } 
/*  653 */     if (((Law)laws.get(i)).BuildingsMaintenanceCost != null) {
/*  654 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingsMaintenanceCost") + ": ", ((((Law)laws.get(i)).BuildingsMaintenanceCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).BuildingsMaintenanceCost[j] * 100.0F, 10) + "%", Images.buildings, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  655 */       nElements.add(new MenuElement_HoverElement(nData));
/*  656 */       nData.clear();
/*      */     } 
/*  658 */     if (((Law)laws.get(i)).ManpowerRecoverySpeed != null) {
/*  659 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ManpowerRecoverySpeed") + ": ", ((((Law)laws.get(i)).ManpowerRecoverySpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ManpowerRecoverySpeed[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  660 */       nElements.add(new MenuElement_HoverElement(nData));
/*  661 */       nData.clear();
/*      */     } 
/*  663 */     if (((Law)laws.get(i)).ArmyMoraleRecovery != null) {
/*  664 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMoraleRecovery") + ": ", ((((Law)laws.get(i)).ArmyMoraleRecovery[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ArmyMoraleRecovery[j] * 100.0F, 10) + "%", Images.morale, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  665 */       nElements.add(new MenuElement_HoverElement(nData));
/*  666 */       nData.clear();
/*      */     } 
/*  668 */     if (((Law)laws.get(i)).WarScoreCost != null) {
/*  669 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WarScoreCost") + ": ", ((((Law)laws.get(i)).WarScoreCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).WarScoreCost[j] * 100.0F, 10) + "%", Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  670 */       nElements.add(new MenuElement_HoverElement(nData));
/*  671 */       nData.clear();
/*      */     } 
/*  673 */     if (((Law)laws.get(i)).ReinforcementSpeed != null) {
/*  674 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReinforcementSpeed") + ": ", ((((Law)laws.get(i)).ReinforcementSpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ReinforcementSpeed[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  675 */       nElements.add(new MenuElement_HoverElement(nData));
/*  676 */       nData.clear();
/*      */     } 
/*  678 */     if (((Law)laws.get(i)).MaxManpower != null) {
/*  679 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", ((((Law)laws.get(i)).MaxManpower[j] > 0) ? "+" : "") + CFG.getNumberWithSpaces("" + ((Law)laws.get(i)).MaxManpower[j]), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  680 */       nElements.add(new MenuElement_HoverElement(nData));
/*  681 */       nData.clear();
/*      */     } 
/*  683 */     if (((Law)laws.get(i)).MaxManpower_Percentage != null) {
/*  684 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", ((((Law)laws.get(i)).MaxManpower_Percentage[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxManpower_Percentage[j] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  685 */       nElements.add(new MenuElement_HoverElement(nData));
/*  686 */       nData.clear();
/*      */     } 
/*  688 */     if (((Law)laws.get(i)).Research != null) {
/*  689 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", ((((Law)laws.get(i)).Research[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Research[j], 10) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  690 */       nElements.add(new MenuElement_HoverElement(nData));
/*  691 */       nData.clear();
/*      */     } 
/*  693 */     if (((Law)laws.get(i)).ResearchPoints != null) {
/*  694 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", ((((Law)laws.get(i)).ResearchPoints[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ResearchPoints[j], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  695 */       nElements.add(new MenuElement_HoverElement(nData));
/*  696 */       nData.clear();
/*      */     } 
/*  698 */     if (((Law)laws.get(i)).BuildingSlot != null) {
/*  699 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdditionalBuildingsInProvince") + ": ", ((((Law)laws.get(i)).BuildingSlot[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).BuildingSlot[j], 1), Images.build, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  700 */       nElements.add(new MenuElement_HoverElement(nData));
/*  701 */       nData.clear();
/*      */     } 
/*  703 */     if (((Law)laws.get(i)).MaxInfrastructure != null) {
/*  704 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumInfrastructureLevel") + ": ", ((((Law)laws.get(i)).MaxInfrastructure[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxInfrastructure[j], 1), Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  705 */       nElements.add(new MenuElement_HoverElement(nData));
/*  706 */       nData.clear();
/*      */     } 
/*  708 */     if (((Law)laws.get(i)).Devastation != null) {
/*  709 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Devastation") + ": ", ((((Law)laws.get(i)).Devastation[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Devastation[j] * 100.0F, 10) + "%", Images.devastation, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  710 */       nElements.add(new MenuElement_HoverElement(nData));
/*  711 */       nData.clear();
/*      */     } 
/*  713 */     if (((Law)laws.get(i)).GrowthRate != null) {
/*  714 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GrowthRate") + ": ", ((((Law)laws.get(i)).GrowthRate[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).GrowthRate[j], 10) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  715 */       nElements.add(new MenuElement_HoverElement(nData));
/*  716 */       nData.clear();
/*      */     } 
/*  718 */     if (((Law)laws.get(i)).MonthlyIncome != null) {
/*  719 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", ((((Law)laws.get(i)).MonthlyIncome[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MonthlyIncome[j], 100), Images.goldPositive, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  720 */       nElements.add(new MenuElement_HoverElement(nData));
/*  721 */       nData.clear();
/*      */     } 
/*  723 */     if (((Law)laws.get(i)).Gold != null) {
/*  724 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", ((((Law)laws.get(i)).Gold[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Gold[j], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  725 */       nElements.add(new MenuElement_HoverElement(nData));
/*  726 */       nData.clear();
/*      */     } 
/*  728 */     if (((Law)laws.get(i)).MonthlyLegacy != null) {
/*  729 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", ((((Law)laws.get(i)).MonthlyLegacy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MonthlyLegacy[j], 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  730 */       nElements.add(new MenuElement_HoverElement(nData));
/*  731 */       nData.clear();
/*      */     } 
/*  733 */     if (((Law)laws.get(i)).MonthlyLegacy_Percentage != null) {
/*  734 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", ((((Law)laws.get(i)).MonthlyLegacy_Percentage[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MonthlyLegacy_Percentage[j] * 100.0F, 100) + "%", Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  735 */       nElements.add(new MenuElement_HoverElement(nData));
/*  736 */       nData.clear();
/*      */     } 
/*  738 */     if (((Law)laws.get(i)).IncomeProduction != null) {
/*  739 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", ((((Law)laws.get(i)).IncomeProduction[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncomeProduction[j], 10) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  740 */       nElements.add(new MenuElement_HoverElement(nData));
/*  741 */       nData.clear();
/*      */     } 
/*  743 */     if (((Law)laws.get(i)).ProductionEfficiency != null) {
/*  744 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", ((((Law)laws.get(i)).ProductionEfficiency[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ProductionEfficiency[j], 10) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  745 */       nElements.add(new MenuElement_HoverElement(nData));
/*  746 */       nData.clear();
/*      */     } 
/*  748 */     if (((Law)laws.get(i)).InvestInEconomyCost != null) {
/*  749 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", ((((Law)laws.get(i)).InvestInEconomyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).InvestInEconomyCost[j] * 100.0F, 10) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  750 */       nElements.add(new MenuElement_HoverElement(nData));
/*  751 */       nData.clear();
/*      */     } 
/*  753 */     if (((Law)laws.get(i)).IncreaseManpowerCost != null) {
/*  754 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", ((((Law)laws.get(i)).IncreaseManpowerCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncreaseManpowerCost[j], 10) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  755 */       nElements.add(new MenuElement_HoverElement(nData));
/*  756 */       nData.clear();
/*      */     } 
/*  758 */     if (((Law)laws.get(i)).IncreaseTaxEfficiencyCost != null) {
/*  759 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", ((((Law)laws.get(i)).IncreaseTaxEfficiencyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncreaseTaxEfficiencyCost[j] * 100.0F, 10) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  760 */       nElements.add(new MenuElement_HoverElement(nData));
/*  761 */       nData.clear();
/*      */     } 
/*  763 */     if (((Law)laws.get(i)).IncreaseGrowthRateCost != null) {
/*  764 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", ((((Law)laws.get(i)).IncreaseGrowthRateCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncreaseGrowthRateCost[j] * 100.0F, 10) + "%", Images.populationUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  765 */       nElements.add(new MenuElement_HoverElement(nData));
/*  766 */       nData.clear();
/*      */     } 
/*  768 */     if (((Law)laws.get(i)).DevelopInfrastructureCost != null) {
/*  769 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", ((((Law)laws.get(i)).DevelopInfrastructureCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).DevelopInfrastructureCost[j] * 100.0F, 10) + "%", Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  770 */       nElements.add(new MenuElement_HoverElement(nData));
/*  771 */       nData.clear();
/*      */     } 
/*  773 */     if (((Law)laws.get(i)).GeneralAttack != null) {
/*  774 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", ((((Law)laws.get(i)).GeneralAttack[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).GeneralAttack[j], 1), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  775 */       nElements.add(new MenuElement_HoverElement(nData));
/*  776 */       nData.clear();
/*      */     } 
/*  778 */     if (((Law)laws.get(i)).GeneralDefense != null) {
/*  779 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", ((((Law)laws.get(i)).GeneralDefense[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).GeneralDefense[j], 1), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  780 */       nElements.add(new MenuElement_HoverElement(nData));
/*  781 */       nData.clear();
/*      */     } 
/*  783 */     if (((Law)laws.get(i)).UnitsAttack != null) {
/*  784 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", ((((Law)laws.get(i)).UnitsAttack[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).UnitsAttack[j], 1), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  785 */       nElements.add(new MenuElement_HoverElement(nData));
/*  786 */       nData.clear();
/*      */     } 
/*  788 */     if (((Law)laws.get(i)).UnitsDefense != null) {
/*  789 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", ((((Law)laws.get(i)).UnitsDefense[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).UnitsDefense[j], 1), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  790 */       nElements.add(new MenuElement_HoverElement(nData));
/*  791 */       nData.clear();
/*      */     } 
/*  793 */     if (((Law)laws.get(i)).MaxMorale != null) {
/*  794 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaxMorale") + ": ", ((((Law)laws.get(i)).MaxMorale[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxMorale[j] * 100.0F, 10) + "%", Images.morale, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  795 */       nElements.add(new MenuElement_HoverElement(nData));
/*  796 */       nData.clear();
/*      */     } 
/*  798 */     if (((Law)laws.get(i)).ArmyMovementSpeed != null) {
/*  799 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMovementSpeed") + ": ", ((((Law)laws.get(i)).ArmyMovementSpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ArmyMovementSpeed[j], 10) + "%", Images.movementSpeed, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  800 */       nElements.add(new MenuElement_HoverElement(nData));
/*  801 */       nData.clear();
/*      */     } 
/*  803 */     if (((Law)laws.get(i)).SiegeEffectiveness != null) {
/*  804 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeEffectiveness") + ": ", ((((Law)laws.get(i)).SiegeEffectiveness[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).SiegeEffectiveness[j] * 100.0F, 10) + "%", Images.siege, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  805 */       nElements.add(new MenuElement_HoverElement(nData));
/*  806 */       nData.clear();
/*      */     } 
/*  808 */     if (((Law)laws.get(i)).ImproveRelationsModifier != null) {
/*  809 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ImproveRelationsModifier") + ": ", ((((Law)laws.get(i)).ImproveRelationsModifier[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ImproveRelationsModifier[j], 10) + "%", Images.relations, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  810 */       nElements.add(new MenuElement_HoverElement(nData));
/*  811 */       nData.clear();
/*      */     } 
/*  813 */     if (((Law)laws.get(i)).IncomeFromVassals != null) {
/*  814 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeFromVassals") + ": ", ((((Law)laws.get(i)).IncomeFromVassals[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncomeFromVassals[j] * 100.0F, 10) + "%", Images.vassal, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  815 */       nElements.add(new MenuElement_HoverElement(nData));
/*  816 */       nData.clear();
/*      */     } 
/*  818 */     if (((Law)laws.get(i)).LoanInterest != null) {
/*  819 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LoanInterest") + ": ", ((((Law)laws.get(i)).LoanInterest[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).LoanInterest[j], 10) + "%", Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  820 */       nElements.add(new MenuElement_HoverElement(nData));
/*  821 */       nData.clear();
/*      */     } 
/*  823 */     if (((Law)laws.get(i)).DiplomacyPoints != null) {
/*  824 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiplomacyPoints") + ": ", ((((Law)laws.get(i)).DiplomacyPoints[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).DiplomacyPoints[j] * 100.0F, 10) + "%", Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  825 */       nElements.add(new MenuElement_HoverElement(nData));
/*  826 */       nData.clear();
/*      */     } 
/*  828 */     if (((Law)laws.get(i)).RecruitmentTime != null) {
/*  829 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", ((((Law)laws.get(i)).RecruitmentTime[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RecruitmentTime[j], 10) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  830 */       nElements.add(new MenuElement_HoverElement(nData));
/*  831 */       nData.clear();
/*      */     } 
/*  833 */     if (((Law)laws.get(i)).RecruitArmyCost != null) {
/*  834 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyRecruitmentCost") + ": ", ((((Law)laws.get(i)).RecruitArmyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RecruitArmyCost[j], 10) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  835 */       nElements.add(new MenuElement_HoverElement(nData));
/*  836 */       nData.clear();
/*      */     } 
/*  838 */     if (((Law)laws.get(i)).RecruitArmyFirstLineCost != null) {
/*  839 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("FirstLineArmyRecruitmentCost") + ": ", ((((Law)laws.get(i)).RecruitArmyFirstLineCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RecruitArmyFirstLineCost[j], 10) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  840 */       nElements.add(new MenuElement_HoverElement(nData));
/*  841 */       nData.clear();
/*      */     } 
/*  843 */     if (((Law)laws.get(i)).RecruitArmySecondLineCost != null) {
/*  844 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SecondLineArmyRecruitmentCost") + ": ", ((((Law)laws.get(i)).RecruitArmySecondLineCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RecruitArmySecondLineCost[j], 10) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  845 */       nElements.add(new MenuElement_HoverElement(nData));
/*  846 */       nData.clear();
/*      */     } 
/*  848 */     if (((Law)laws.get(i)).ArmyMaintenance != null) {
/*  849 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMaintenance") + ": ", ((((Law)laws.get(i)).ArmyMaintenance[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ArmyMaintenance[j], 10) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  850 */       nElements.add(new MenuElement_HoverElement(nData));
/*  851 */       nData.clear();
/*      */     } 
/*  853 */     if (((Law)laws.get(i)).CoreCost != null) {
/*  854 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CoreConstruction") + ": ", ((((Law)laws.get(i)).CoreCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).CoreCost[j], 10) + "%", Images.core, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  855 */       nElements.add(new MenuElement_HoverElement(nData));
/*  856 */       nData.clear();
/*      */     } 
/*  858 */     if (((Law)laws.get(i)).ReligionCost != null) {
/*  859 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReligionConversionCost") + ": ", ((((Law)laws.get(i)).ReligionCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ReligionCost[j], 10) + "%", Images.religion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  860 */       nElements.add(new MenuElement_HoverElement(nData));
/*  861 */       nData.clear();
/*      */     } 
/*  863 */     if (((Law)laws.get(i)).MaxNumOfAlliances != null) {
/*  864 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaxNumOfAlliances") + ": ", ((((Law)laws.get(i)).MaxNumOfAlliances[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxNumOfAlliances[j], 1), Images.alliance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  865 */       nElements.add(new MenuElement_HoverElement(nData));
/*  866 */       nData.clear();
/*      */     } 
/*  868 */     if (((Law)laws.get(i)).AdvisorMaxLevel != null) {
/*  869 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumAdvisorSkillLevel") + ": ", ((((Law)laws.get(i)).AdvisorMaxLevel[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).AdvisorMaxLevel[j], 1), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  870 */       nElements.add(new MenuElement_HoverElement(nData));
/*  871 */       nData.clear();
/*      */     } 
/*  873 */     if (((Law)laws.get(i)).AdvisorPoolSize != null) {
/*  874 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorPool") + ": ", ((((Law)laws.get(i)).AdvisorPoolSize[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).AdvisorPoolSize[j], 1), Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  875 */       nElements.add(new MenuElement_HoverElement(nData));
/*  876 */       nData.clear();
/*      */     } 
/*  878 */     if (((Law)laws.get(i)).MaxNumberOfLoans != null) {
/*  879 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumNumberOfLoans") + ": ", ((((Law)laws.get(i)).MaxNumberOfLoans[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxNumberOfLoans[j], 1), Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  880 */       nElements.add(new MenuElement_HoverElement(nData));
/*  881 */       nData.clear();
/*      */     } 
/*  883 */     if (((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals != null) {
/*  884 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumLevelOfTheMilitaryAcademyForGenerals") + ": ", ((((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j], 1), Images.general, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  885 */       nElements.add(new MenuElement_HoverElement(nData));
/*  886 */       nData.clear();
/*      */     } 
/*  888 */     if (((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy != null) {
/*  889 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumLevelOfTheMilitaryAcademy") + ": ", ((((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy[j], 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  890 */       nElements.add(new MenuElement_HoverElement(nData));
/*  891 */       nData.clear();
/*      */     } 
/*  893 */     if (((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt != null) {
/*  894 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumLevelOfTheSupremeCourt") + ": ", ((((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt[j], 1), Images.stability, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  895 */       nElements.add(new MenuElement_HoverElement(nData));
/*  896 */       nData.clear();
/*      */     } 
/*  898 */     if (((Law)laws.get(i)).MaximumLevelOfCapitalCity != null) {
/*  899 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumLevelOfCapitalCity") + ": ", ((((Law)laws.get(i)).MaximumLevelOfCapitalCity[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumLevelOfCapitalCity[j], 1), Images.capital, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  900 */       nElements.add(new MenuElement_HoverElement(nData));
/*  901 */       nData.clear();
/*      */     } 
/*  903 */     if (((Law)laws.get(i)).AggressiveExpansion != null) {
/*  904 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + ": ", ((((Law)laws.get(i)).AggressiveExpansion[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).AggressiveExpansion[j], 10) + "%", Images.aggressiveExpansion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  905 */       nElements.add(new MenuElement_HoverElement(nData));
/*  906 */       nData.clear();
/*      */     } 
/*  908 */     if (((Law)laws.get(i)).DiseaseDeathRate != null) {
/*  909 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiseasesDeathRate") + ": ", ((((Law)laws.get(i)).DiseaseDeathRate[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).DiseaseDeathRate[j] * 100.0F, 10) + "%", Images.disease, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  910 */       nElements.add(new MenuElement_HoverElement(nData));
/*  911 */       nData.clear();
/*      */     } 
/*  913 */     if (((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy != null) {
/*  914 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": ", ((((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_DISBAND, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  915 */       nElements.add(new MenuElement_HoverElement(nData));
/*  916 */       nData.clear();
/*      */     } 
/*  918 */     if (((Law)laws.get(i)).AdvisorCost != null) {
/*  919 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorCost") + ": ", ((((Law)laws.get(i)).AdvisorCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).AdvisorCost[j] * 100.0F, 10) + "%", Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  920 */       nElements.add(new MenuElement_HoverElement(nData));
/*  921 */       nData.clear();
/*      */     } 
/*  923 */     if (((Law)laws.get(i)).GeneralCost != null) {
/*  924 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralCost") + ": ", ((((Law)laws.get(i)).GeneralCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).GeneralCost[j] * 100.0F, 10) + "%", Images.general, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  925 */       nElements.add(new MenuElement_HoverElement(nData));
/*  926 */       nData.clear();
/*      */     } 
/*  928 */     if (((Law)laws.get(i)).Discipline != null) {
/*  929 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Discipline") + ": ", ((((Law)laws.get(i)).Discipline[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Discipline[j] * 100.0F, 10) + "%", Images.discipline, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  930 */       nElements.add(new MenuElement_HoverElement(nData));
/*  931 */       nData.clear();
/*      */     } 
/*  933 */     if (((Law)laws.get(i)).MaximumAmountOfGold != null) {
/*  934 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumAmountOfGold") + ": ", ((((Law)laws.get(i)).MaximumAmountOfGold[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumAmountOfGold[j], 10), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  935 */       nElements.add(new MenuElement_HoverElement(nData));
/*  936 */       nData.clear();
/*      */     } 
/*  938 */     if (((Law)laws.get(i)).MaximumAmountOfGold_Percentage != null) {
/*  939 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumAmountOfGold") + ": ", ((((Law)laws.get(i)).MaximumAmountOfGold_Percentage[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumAmountOfGold_Percentage[j] * 100.0F, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  940 */       nElements.add(new MenuElement_HoverElement(nData));
/*  941 */       nData.clear();
/*      */     } 
/*  943 */     if (((Law)laws.get(i)).Loot != null) {
/*  944 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Loot") + ": ", ((((Law)laws.get(i)).Loot[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Loot[j] * 100.0F, 10) + "%", Images.loot, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  945 */       nElements.add(new MenuElement_HoverElement(nData));
/*  946 */       nData.clear();
/*      */     } 
/*  948 */     if (((Law)laws.get(i)).BattleWidth != null) {
/*  949 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BattleWidth") + ": ", ((((Law)laws.get(i)).BattleWidth[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).BattleWidth[j], 1), Images.battleWidth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  950 */       nElements.add(new MenuElement_HoverElement(nData));
/*  951 */       nData.clear();
/*      */     } 
/*  953 */     if (((Law)laws.get(i)).RegimentsLimit != null) {
/*  954 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RegimentsLimit") + ": ", ((((Law)laws.get(i)).RegimentsLimit[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RegimentsLimit[j], 1), Images.regimentsLimit, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  955 */       nElements.add(new MenuElement_HoverElement(nData));
/*  956 */       nData.clear();
/*      */     } 
/*  958 */     if (((Law)laws.get(i)).AllCharactersLifeExpectancy != null) {
/*  959 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AllCharactersLifeExpectancy") + ": ", ((((Law)laws.get(i)).AllCharactersLifeExpectancy[j] > 0) ? "+" : "") + Game.lang.get("YearsX", ((Law)laws.get(i)).AllCharactersLifeExpectancy[j]), Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  960 */       nElements.add(new MenuElement_HoverElement(nData));
/*  961 */       nData.clear();
/*      */     } 
/*      */     
/*  964 */     if (((Law)laws.get(i)).UnlocksColonization != null) {
/*  965 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", ((Law)laws.get(i)).UnlocksColonization[j] ? Game.lang.get("ColonizationAllowed") : Game.lang.get("NoColonizationAllowed"), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  966 */       nElements.add(new MenuElement_HoverElement(nData));
/*  967 */       nData.clear();
/*      */     } 
/*      */     
/*  970 */     nData.add(new MenuElement_HoverElement_Type_Line());
/*  971 */     nElements.add(new MenuElement_HoverElement(nData));
/*  972 */     nData.clear();
/*      */     
/*  974 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/*  975 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.laws.LAW_ADAPT_REFORM_COST_GOLD, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  976 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/*  977 */     nElements.add(new MenuElement_HoverElement(nData));
/*  978 */     nData.clear();
/*      */     
/*  980 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/*  981 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.laws.LAW_ADAPT_REFORM_COST_LEGACY_POINTS, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  982 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/*  983 */     nElements.add(new MenuElement_HoverElement(nData));
/*  984 */     nData.clear();
/*      */     
/*  986 */     if (CFG.debugMode) {
/*  987 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("ID: ", "" + i, Images.law, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/*  988 */       nElements.add(new MenuElement_HoverElement(nData));
/*  989 */       nData.clear();
/*      */       
/*  991 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("ID2: ", "" + j, Images.law, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/*  992 */       nElements.add(new MenuElement_HoverElement(nData));
/*  993 */       nData.clear();
/*      */     } 
/*      */     
/*  996 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static List<MenuElement> getLawBonuses(int i, int j, int paddingLeft, int menuWidth) {
/* 1000 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/* 1002 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/* 1003 */     int statH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*      */     
/* 1005 */     if (((Law)laws.get(i)).ConstructionCost != null && ((Law)laws.get(i)).ConstructionCost[j] != 0.0F) {
/* 1006 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ConstructionCost") + ": ", "" + 
/* 1007 */             CFG.getPrecision2(((Law)laws.get(i)).ConstructionCost[j] * 100.0F, 10) + "%", Images.construction, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1011 */     if (((Law)laws.get(i)).AdministrationBuildingsCost != null && ((Law)laws.get(i)).AdministrationBuildingsCost[j] != 0.0F) {
/* 1012 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("AdministrationBuildingsCost") + ": ", "" + 
/* 1013 */             CFG.getPrecision2(((Law)laws.get(i)).AdministrationBuildingsCost[j] * 100.0F, 10) + "%", Images.construction, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1017 */     if (((Law)laws.get(i)).MilitaryBuildingsCost != null && ((Law)laws.get(i)).MilitaryBuildingsCost[j] != 0.0F) {
/* 1018 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MilitaryBuildingsCost") + ": ", "" + 
/* 1019 */             CFG.getPrecision2(((Law)laws.get(i)).MilitaryBuildingsCost[j] * 100.0F, 10) + "%", Images.construction, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1023 */     if (((Law)laws.get(i)).EconomyBuildingsCost != null && ((Law)laws.get(i)).EconomyBuildingsCost[j] != 0.0F) {
/* 1024 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("EconomyBuildingsCost") + ": ", "" + 
/* 1025 */             CFG.getPrecision2(((Law)laws.get(i)).EconomyBuildingsCost[j] * 100.0F, 10) + "%", Images.construction, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1029 */     if (((Law)laws.get(i)).ConstructionTime != null && ((Law)laws.get(i)).ConstructionTime[j] != 0.0F) {
/* 1030 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ConstructionTime") + ": ", "" + 
/* 1031 */             CFG.getPrecision2(((Law)laws.get(i)).ConstructionTime[j] * 100.0F, 10) + "%", Images.buildTime, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1035 */     if (((Law)laws.get(i)).WonderConstructionCost != null && ((Law)laws.get(i)).WonderConstructionCost[j] != 0.0F) {
/* 1036 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("WonderConstructionCost") + ": ", "" + 
/* 1037 */             CFG.getPrecision2(((Law)laws.get(i)).WonderConstructionCost[j] * 100.0F, 10) + "%", Images.mapModesWonders, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1041 */     if (((Law)laws.get(i)).IncomeEconomy != null && ((Law)laws.get(i)).IncomeEconomy[j] != 0.0F) {
/* 1042 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MonthlyIncomeEconomy") + ": ", (
/* 1043 */             (((Law)laws.get(i)).IncomeEconomy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncomeEconomy[j] * 100.0F, 10) + "%", Game_Calendar.IMG_ECONOMY, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1047 */     if (((Law)laws.get(i)).IncomeTaxation != null && ((Law)laws.get(i)).IncomeTaxation[j] != 0.0F) {
/* 1048 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncomeTaxation") + ": ", (
/* 1049 */             (((Law)laws.get(i)).IncomeTaxation[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncomeTaxation[j] * 100.0F, 10) + "%", Images.tax, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1053 */     if (((Law)laws.get(i)).TaxEfficiency != null && ((Law)laws.get(i)).TaxEfficiency[j] != 0.0F) {
/* 1054 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("TaxEfficiency") + ": ", (
/* 1055 */             (((Law)laws.get(i)).TaxEfficiency[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).TaxEfficiency[j], 10) + "%", Images.tax, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1059 */     if (((Law)laws.get(i)).ProvinceMaintenance != null && ((Law)laws.get(i)).ProvinceMaintenance[j] != 0.0F) {
/* 1060 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ProvinceMaintenances") + ": ", (
/* 1061 */             (((Law)laws.get(i)).ProvinceMaintenance[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ProvinceMaintenance[j], 10) + "%", Images.provinces, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1065 */     if (((Law)laws.get(i)).BuildingsMaintenanceCost != null && ((Law)laws.get(i)).BuildingsMaintenanceCost[j] != 0.0F) {
/* 1066 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("BuildingsMaintenanceCost") + ": ", (
/* 1067 */             (((Law)laws.get(i)).BuildingsMaintenanceCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).BuildingsMaintenanceCost[j] * 100.0F, 10) + "%", Images.buildings, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1071 */     if (((Law)laws.get(i)).ManpowerRecoverySpeed != null && ((Law)laws.get(i)).ManpowerRecoverySpeed[j] != 0.0F) {
/* 1072 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ManpowerRecoverySpeed") + ": ", (
/* 1073 */             (((Law)laws.get(i)).ManpowerRecoverySpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ManpowerRecoverySpeed[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1077 */     if (((Law)laws.get(i)).ArmyMoraleRecovery != null && ((Law)laws.get(i)).ArmyMoraleRecovery[j] != 0.0F) {
/* 1078 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ArmyMoraleRecovery") + ": ", (
/* 1079 */             (((Law)laws.get(i)).ArmyMoraleRecovery[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ArmyMoraleRecovery[j] * 100.0F, 10) + "%", Images.morale, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1083 */     if (((Law)laws.get(i)).WarScoreCost != null && ((Law)laws.get(i)).WarScoreCost[j] != 0.0F) {
/* 1084 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("WarScoreCost") + ": ", (
/* 1085 */             (((Law)laws.get(i)).WarScoreCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).WarScoreCost[j] * 100.0F, 10) + "%", Images.victoryPoints, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1089 */     if (((Law)laws.get(i)).ReinforcementSpeed != null && ((Law)laws.get(i)).ReinforcementSpeed[j] != 0.0F) {
/* 1090 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ReinforcementSpeed") + ": ", (
/* 1091 */             (((Law)laws.get(i)).ReinforcementSpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ReinforcementSpeed[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1095 */     if (((Law)laws.get(i)).MaxManpower != null && ((Law)laws.get(i)).MaxManpower[j] != 0) {
/* 1096 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumManpower") + ": ", (
/* 1097 */             (((Law)laws.get(i)).MaxManpower[j] > 0) ? "+" : "") + CFG.getNumberWithSpaces("" + ((Law)laws.get(i)).MaxManpower[j]), Game_Calendar.IMG_MANPOWER_UP, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1101 */     if (((Law)laws.get(i)).MaxManpower_Percentage != null && ((Law)laws.get(i)).MaxManpower_Percentage[j] != 0.0F) {
/* 1102 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumManpower") + ": ", (
/* 1103 */             (((Law)laws.get(i)).MaxManpower_Percentage[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxManpower_Percentage[j] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1107 */     if (((Law)laws.get(i)).Research != null && ((Law)laws.get(i)).Research[j] != 0.0F) {
/* 1108 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Research") + ": ", (
/* 1109 */             (((Law)laws.get(i)).Research[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Research[j], 10) + "%", Game_Calendar.IMG_TECHNOLOGY, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1113 */     if (((Law)laws.get(i)).ResearchPoints != null && ((Law)laws.get(i)).ResearchPoints[j] != 0.0F) {
/* 1114 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ResearchPerMonth") + ": ", (
/* 1115 */             (((Law)laws.get(i)).ResearchPoints[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ResearchPoints[j], 100), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1119 */     if (((Law)laws.get(i)).BuildingSlot != null && ((Law)laws.get(i)).BuildingSlot[j] != 0) {
/* 1120 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("AdditionalBuildingsInProvince") + ": ", (
/* 1121 */             (((Law)laws.get(i)).BuildingSlot[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).BuildingSlot[j], 1), Images.build, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1125 */     if (((Law)laws.get(i)).MaxInfrastructure != null && ((Law)laws.get(i)).MaxInfrastructure[j] != 0) {
/* 1126 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumInfrastructureLevel") + ": ", (
/* 1127 */             (((Law)laws.get(i)).MaxInfrastructure[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxInfrastructure[j], 1), Images.infrastructureUp, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1131 */     if (((Law)laws.get(i)).Devastation != null && ((Law)laws.get(i)).Devastation[j] != 0.0F) {
/* 1132 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Devastation") + ": ", (
/* 1133 */             (((Law)laws.get(i)).Devastation[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Devastation[j] * 100.0F, 10) + "%", Images.devastation, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1137 */     if (((Law)laws.get(i)).GrowthRate != null && ((Law)laws.get(i)).GrowthRate[j] != 0.0F) {
/* 1138 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("GrowthRate") + ": ", (
/* 1139 */             (((Law)laws.get(i)).GrowthRate[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).GrowthRate[j], 10) + "%", Images.populationGrowth, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1143 */     if (((Law)laws.get(i)).MonthlyIncome != null && ((Law)laws.get(i)).MonthlyIncome[j] != 0.0F) {
/* 1144 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MonthlyIncome") + ": ", (
/* 1145 */             (((Law)laws.get(i)).MonthlyIncome[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MonthlyIncome[j], 100), Images.goldPositive, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1149 */     if (((Law)laws.get(i)).Gold != null && ((Law)laws.get(i)).Gold[j] != 0.0F) {
/* 1150 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Gold") + ": ", (
/* 1151 */             (((Law)laws.get(i)).Gold[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Gold[j], 100), Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1155 */     if (((Law)laws.get(i)).MonthlyLegacy != null && ((Law)laws.get(i)).MonthlyLegacy[j] != 0.0F) {
/* 1156 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MonthlyLegacy") + ": ", (
/* 1157 */             (((Law)laws.get(i)).MonthlyLegacy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MonthlyLegacy[j], 100), Images.legacy, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1161 */     if (((Law)laws.get(i)).MonthlyLegacy_Percentage != null && ((Law)laws.get(i)).MonthlyLegacy_Percentage[j] != 0.0F) {
/* 1162 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MonthlyLegacy") + ": ", (
/* 1163 */             (((Law)laws.get(i)).MonthlyLegacy_Percentage[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MonthlyLegacy_Percentage[j] * 100.0F, 100) + "%", Images.legacy, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1167 */     if (((Law)laws.get(i)).IncomeProduction != null && ((Law)laws.get(i)).IncomeProduction[j] != 0.0F) {
/* 1168 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncomeProduction") + ": ", (
/* 1169 */             (((Law)laws.get(i)).IncomeProduction[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncomeProduction[j], 10) + "%", Images.goods, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1173 */     if (((Law)laws.get(i)).ProductionEfficiency != null && ((Law)laws.get(i)).ProductionEfficiency[j] != 0.0F) {
/* 1174 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ProductionEfficiency") + ": ", (
/* 1175 */             (((Law)laws.get(i)).ProductionEfficiency[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ProductionEfficiency[j], 10) + "%", Images.goods, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1179 */     if (((Law)laws.get(i)).InvestInEconomyCost != null && ((Law)laws.get(i)).InvestInEconomyCost[j] != 0.0F) {
/* 1180 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("InvestInEconomyCost") + ": ", (
/* 1181 */             (((Law)laws.get(i)).InvestInEconomyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).InvestInEconomyCost[j] * 100.0F, 10) + "%", Game_Calendar.IMG_ECONOMY_UP, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1185 */     if (((Law)laws.get(i)).IncreaseManpowerCost != null && ((Law)laws.get(i)).IncreaseManpowerCost[j] != 0.0F) {
/* 1186 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncreaseManpowerCost") + ": ", (
/* 1187 */             (((Law)laws.get(i)).IncreaseManpowerCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncreaseManpowerCost[j], 10) + "%", Game_Calendar.IMG_MANPOWER_UP, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1191 */     if (((Law)laws.get(i)).IncreaseTaxEfficiencyCost != null && ((Law)laws.get(i)).IncreaseTaxEfficiencyCost[j] != 0.0F) {
/* 1192 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", (
/* 1193 */             (((Law)laws.get(i)).IncreaseTaxEfficiencyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncreaseTaxEfficiencyCost[j] * 100.0F, 10) + "%", Images.taxUp, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1197 */     if (((Law)laws.get(i)).IncreaseGrowthRateCost != null && ((Law)laws.get(i)).IncreaseGrowthRateCost[j] != 0.0F) {
/* 1198 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncreaseGrowthRateCost") + ": ", (
/* 1199 */             (((Law)laws.get(i)).IncreaseGrowthRateCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncreaseGrowthRateCost[j] * 100.0F, 10) + "%", Images.populationUp, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1203 */     if (((Law)laws.get(i)).DevelopInfrastructureCost != null && ((Law)laws.get(i)).DevelopInfrastructureCost[j] != 0.0F) {
/* 1204 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("DevelopInfrastructureCost") + ": ", (
/* 1205 */             (((Law)laws.get(i)).DevelopInfrastructureCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).DevelopInfrastructureCost[j] * 100.0F, 10) + "%", Images.infrastructure, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1209 */     if (((Law)laws.get(i)).GeneralAttack != null && ((Law)laws.get(i)).GeneralAttack[j] != 0) {
/* 1210 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("GeneralsAttack") + ": ", (
/* 1211 */             (((Law)laws.get(i)).GeneralAttack[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).GeneralAttack[j], 1), Images.attack, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1215 */     if (((Law)laws.get(i)).GeneralDefense != null && ((Law)laws.get(i)).GeneralDefense[j] != 0) {
/* 1216 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("GeneralsDefense") + ": ", (
/* 1217 */             (((Law)laws.get(i)).GeneralDefense[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).GeneralDefense[j], 1), Images.defense, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1221 */     if (((Law)laws.get(i)).UnitsAttack != null && ((Law)laws.get(i)).UnitsAttack[j] != 0) {
/* 1222 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("UnitsAttack") + ": ", (
/* 1223 */             (((Law)laws.get(i)).UnitsAttack[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).UnitsAttack[j], 1), Images.attack, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1227 */     if (((Law)laws.get(i)).UnitsDefense != null && ((Law)laws.get(i)).UnitsDefense[j] != 0) {
/* 1228 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("UnitsDefense") + ": ", (
/* 1229 */             (((Law)laws.get(i)).UnitsDefense[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).UnitsDefense[j], 1), Images.defense, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1233 */     if (((Law)laws.get(i)).MaxMorale != null && ((Law)laws.get(i)).MaxMorale[j] != 0.0F) {
/* 1234 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaxMorale") + ": ", (
/* 1235 */             (((Law)laws.get(i)).MaxMorale[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxMorale[j] * 100.0F, 10) + "%", Images.morale, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1239 */     if (((Law)laws.get(i)).ArmyMovementSpeed != null && ((Law)laws.get(i)).ArmyMovementSpeed[j] != 0.0F) {
/* 1240 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ArmyMovementSpeed") + ": ", (
/* 1241 */             (((Law)laws.get(i)).ArmyMovementSpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ArmyMovementSpeed[j], 10) + "%", Images.movementSpeed, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1245 */     if (((Law)laws.get(i)).SiegeEffectiveness != null && ((Law)laws.get(i)).SiegeEffectiveness[j] != 0.0F) {
/* 1246 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("SiegeEffectiveness") + ": ", (
/* 1247 */             (((Law)laws.get(i)).SiegeEffectiveness[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).SiegeEffectiveness[j] * 100.0F, 10) + "%", Images.siege, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1251 */     if (((Law)laws.get(i)).ImproveRelationsModifier != null && ((Law)laws.get(i)).ImproveRelationsModifier[j] != 0.0F) {
/* 1252 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ImproveRelationsModifier") + ": ", (
/* 1253 */             (((Law)laws.get(i)).ImproveRelationsModifier[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ImproveRelationsModifier[j], 10) + "%", Images.relations, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1257 */     if (((Law)laws.get(i)).IncomeFromVassals != null && ((Law)laws.get(i)).IncomeFromVassals[j] != 0.0F) {
/* 1258 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncomeFromVassals") + ": ", (
/* 1259 */             (((Law)laws.get(i)).IncomeFromVassals[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).IncomeFromVassals[j] * 100.0F, 10) + "%", Images.vassal, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1263 */     if (((Law)laws.get(i)).LoanInterest != null && ((Law)laws.get(i)).LoanInterest[j] != 0.0F) {
/* 1264 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("LoanInterest") + ": ", (
/* 1265 */             (((Law)laws.get(i)).LoanInterest[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).LoanInterest[j], 10) + "%", Images.loan, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1269 */     if (((Law)laws.get(i)).DiplomacyPoints != null && ((Law)laws.get(i)).DiplomacyPoints[j] != 0.0F) {
/* 1270 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("DiplomacyPoints") + ": ", (
/* 1271 */             (((Law)laws.get(i)).DiplomacyPoints[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).DiplomacyPoints[j] * 100.0F, 10) + "%", Images.diplomacy, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1275 */     if (((Law)laws.get(i)).RecruitmentTime != null && ((Law)laws.get(i)).RecruitmentTime[j] != 0.0F) {
/* 1276 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("RecruitmentTime") + ": ", (
/* 1277 */             (((Law)laws.get(i)).RecruitmentTime[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RecruitmentTime[j], 10) + "%", Game_Calendar.IMG_MANPOWER_TIME, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1281 */     if (((Law)laws.get(i)).RecruitArmyCost != null && ((Law)laws.get(i)).RecruitArmyCost[j] != 0.0F) {
/* 1282 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ArmyRecruitmentCost") + ": ", (
/* 1283 */             (((Law)laws.get(i)).RecruitArmyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RecruitArmyCost[j], 10) + "%", Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1287 */     if (((Law)laws.get(i)).RecruitArmyFirstLineCost != null && ((Law)laws.get(i)).RecruitArmyFirstLineCost[j] != 0.0F) {
/* 1288 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("FirstLineArmyRecruitmentCost") + ": ", (
/* 1289 */             (((Law)laws.get(i)).RecruitArmyFirstLineCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RecruitArmyFirstLineCost[j], 10) + "%", Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1293 */     if (((Law)laws.get(i)).RecruitArmySecondLineCost != null && ((Law)laws.get(i)).RecruitArmySecondLineCost[j] != 0.0F) {
/* 1294 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("SecondLineArmyRecruitmentCost") + ": ", (
/* 1295 */             (((Law)laws.get(i)).RecruitArmySecondLineCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RecruitArmySecondLineCost[j], 10) + "%", Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1299 */     if (((Law)laws.get(i)).ArmyMaintenance != null && ((Law)laws.get(i)).ArmyMaintenance[j] != 0.0F) {
/* 1300 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ArmyMaintenance") + ": ", (
/* 1301 */             (((Law)laws.get(i)).ArmyMaintenance[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ArmyMaintenance[j], 10) + "%", Images.armyMaintenance, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1305 */     if (((Law)laws.get(i)).CoreCost != null && ((Law)laws.get(i)).CoreCost[j] != 0.0F) {
/* 1306 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("CoreConstruction") + ": ", (
/* 1307 */             (((Law)laws.get(i)).CoreCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).CoreCost[j], 10) + "%", Images.core, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1311 */     if (((Law)laws.get(i)).ReligionCost != null && ((Law)laws.get(i)).ReligionCost[j] != 0.0F) {
/* 1312 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ReligionConversionCost") + ": ", (
/* 1313 */             (((Law)laws.get(i)).ReligionCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ReligionCost[j], 10) + "%", Images.religion, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1317 */     if (((Law)laws.get(i)).MaxNumOfAlliances != null && ((Law)laws.get(i)).MaxNumOfAlliances[j] != 0) {
/* 1318 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaxNumOfAlliances") + ": ", (
/* 1319 */             (((Law)laws.get(i)).MaxNumOfAlliances[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxNumOfAlliances[j], 1), Images.alliance, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1323 */     if (((Law)laws.get(i)).AdvisorMaxLevel != null && ((Law)laws.get(i)).AdvisorMaxLevel[j] != 0) {
/* 1324 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumAdvisorSkillLevel") + ": ", (
/* 1325 */             (((Law)laws.get(i)).AdvisorMaxLevel[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).AdvisorMaxLevel[j], 1), Images.skill, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1329 */     if (((Law)laws.get(i)).AdvisorPoolSize != null && ((Law)laws.get(i)).AdvisorPoolSize[j] != 0) {
/* 1330 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("AdvisorPool") + ": ", (
/* 1331 */             (((Law)laws.get(i)).AdvisorPoolSize[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).AdvisorPoolSize[j], 1), Images.council, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1335 */     if (((Law)laws.get(i)).MaxNumberOfLoans != null && ((Law)laws.get(i)).MaxNumberOfLoans[j] != 0) {
/* 1336 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumNumberOfLoans") + ": ", (
/* 1337 */             (((Law)laws.get(i)).MaxNumberOfLoans[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaxNumberOfLoans[j], 1), Images.loan, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1341 */     if (((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals != null && ((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j] != 0) {
/* 1342 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumLevelOfTheMilitaryAcademyForGenerals") + ": ", (
/* 1343 */             (((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j], 1), Images.general, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1347 */     if (((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy != null && ((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy[j] != 0) {
/* 1348 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumLevelOfTheMilitaryAcademy") + ": ", (
/* 1349 */             (((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumLevelOfTheMilitaryAcademy[j], 1), Game_Calendar.IMG_MANPOWER, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1353 */     if (((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt != null && ((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt[j] != 0) {
/* 1354 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumLevelOfTheSupremeCourt") + ": ", (
/* 1355 */             (((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumLevelOfTheSupremeCourt[j], 1), Images.stability, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1359 */     if (((Law)laws.get(i)).MaximumLevelOfCapitalCity != null && ((Law)laws.get(i)).MaximumLevelOfCapitalCity[j] != 0) {
/* 1360 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumLevelOfCapitalCity") + ": ", (
/* 1361 */             (((Law)laws.get(i)).MaximumLevelOfCapitalCity[j] >= 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumLevelOfCapitalCity[j], 1), Images.capital, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1365 */     if (((Law)laws.get(i)).AggressiveExpansion != null && ((Law)laws.get(i)).AggressiveExpansion[j] != 0.0F) {
/* 1366 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("AggressiveExpansion") + ": ", (
/* 1367 */             (((Law)laws.get(i)).AggressiveExpansion[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).AggressiveExpansion[j], 10) + "%", Images.aggressiveExpansion, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1371 */     if (((Law)laws.get(i)).DiseaseDeathRate != null && ((Law)laws.get(i)).DiseaseDeathRate[j] != 0.0F) {
/* 1372 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("DiseasesDeathRate") + ": ", (
/* 1373 */             (((Law)laws.get(i)).DiseaseDeathRate[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).DiseaseDeathRate[j] * 100.0F, 10) + "%", Images.disease, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1377 */     if (((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy != null && ((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy[j] != 0.0F) {
/* 1378 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": ", (
/* 1379 */             (((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).ManpowerRecoveryFromADisbandedArmy[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_DISBAND, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1383 */     if (((Law)laws.get(i)).AdvisorCost != null && ((Law)laws.get(i)).AdvisorCost[j] != 0.0F) {
/* 1384 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("AdvisorCost") + ": ", (
/* 1385 */             (((Law)laws.get(i)).AdvisorCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).AdvisorCost[j] * 100.0F, 10) + "%", Images.council, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1389 */     if (((Law)laws.get(i)).GeneralCost != null && ((Law)laws.get(i)).GeneralCost[j] != 0.0F) {
/* 1390 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("GeneralCost") + ": ", (
/* 1391 */             (((Law)laws.get(i)).GeneralCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).GeneralCost[j] * 100.0F, 10) + "%", Images.general, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1395 */     if (((Law)laws.get(i)).Discipline != null && ((Law)laws.get(i)).Discipline[j] != 0.0F) {
/* 1396 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Discipline") + ": ", (
/* 1397 */             (((Law)laws.get(i)).Discipline[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Discipline[j] * 100.0F, 10) + "%", Images.discipline, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1401 */     if (((Law)laws.get(i)).MaximumAmountOfGold != null && ((Law)laws.get(i)).MaximumAmountOfGold[j] != 0.0F) {
/* 1402 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumAmountOfGold") + ": ", (
/* 1403 */             (((Law)laws.get(i)).MaximumAmountOfGold[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumAmountOfGold[j], 10), Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1407 */     if (((Law)laws.get(i)).MaximumAmountOfGold_Percentage != null && ((Law)laws.get(i)).MaximumAmountOfGold_Percentage[j] != 0.0F) {
/* 1408 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumAmountOfGold") + ": ", (
/* 1409 */             (((Law)laws.get(i)).MaximumAmountOfGold_Percentage[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).MaximumAmountOfGold_Percentage[j] * 100.0F, 100) + "%", Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1413 */     if (((Law)laws.get(i)).Loot != null && ((Law)laws.get(i)).Loot[j] != 0.0F) {
/* 1414 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Loot") + ": ", (
/* 1415 */             (((Law)laws.get(i)).Loot[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).Loot[j] * 100.0F, 10) + "%", Images.loot, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1419 */     if (((Law)laws.get(i)).BattleWidth != null && ((Law)laws.get(i)).BattleWidth[j] != 0) {
/* 1420 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("BattleWidth") + ": ", (
/* 1421 */             (((Law)laws.get(i)).BattleWidth[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).BattleWidth[j], 1), Images.battleWidth, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1425 */     if (((Law)laws.get(i)).RegimentsLimit != null && ((Law)laws.get(i)).RegimentsLimit[j] != 0) {
/* 1426 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("RegimentsLimit") + ": ", (
/* 1427 */             (((Law)laws.get(i)).RegimentsLimit[j] > 0) ? "+" : "") + CFG.getPrecision2(((Law)laws.get(i)).RegimentsLimit[j], 1), Images.regimentsLimit, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */     
/* 1431 */     if (((Law)laws.get(i)).AllCharactersLifeExpectancy != null && ((Law)laws.get(i)).AllCharactersLifeExpectancy[j] != 0) {
/* 1432 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("AllCharactersLifeExpectancy") + ": ", (
/* 1433 */             (((Law)laws.get(i)).AllCharactersLifeExpectancy[j] > 0) ? "+" : "") + Game.lang.get("YearsX", ((Law)laws.get(i)).AllCharactersLifeExpectancy[j]), Images.council, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1438 */     if (((Law)laws.get(i)).UnlocksColonization != null) {
/* 1439 */       menuElements.add(new ButtonStatsRectIMG_Bonuses("", 
/* 1440 */             ((Law)laws.get(i)).UnlocksColonization[j] ? Game.lang.get("ColonizationAllowed") : Game.lang.get("NoColonizationAllowed"), Images.population, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1445 */     return menuElements;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean adoptReform(int iCivID, int lawID, int lawID2) {
/* 1450 */     return adoptReform(iCivID, lawID, lawID2, false);
/*      */   }
/*      */   
/*      */   public static final boolean adoptReform(int iCivID, int lawID, int lawID2, boolean fromMulti) {
/* 1454 */     if (((Integer)(Game.getCiv(iCivID)).laws.get(lawID)).intValue() == lawID2) {
/* 1455 */       return false;
/*      */     }
/*      */     
/* 1458 */     if (!fromMulti) {
/* 1459 */       if ((Game.getCiv(iCivID)).fLegacy < GameValues.laws.LAW_ADAPT_REFORM_COST_LEGACY_POINTS) {
/* 1460 */         return false;
/*      */       }
/*      */       
/* 1463 */       if ((Game.getCiv(iCivID)).fGold < GameValues.laws.LAW_ADAPT_REFORM_COST_GOLD) {
/* 1464 */         return false;
/*      */       }
/*      */       
/* 1467 */       if (((Law)laws.get(lawID)).RequiredTechID[lawID2] >= 0 && !Game.getCiv(iCivID).getTechResearched(((Law)laws.get(lawID)).RequiredTechID[lawID2])) {
/* 1468 */         return false;
/*      */       }
/*      */       
/* 1471 */       if (((Law)laws.get(lawID)).RequiredGovernmentID != null && ((Law)laws.get(lawID)).RequiredGovernmentID[lawID2] >= 0 && ((Law)laws.get(lawID)).RequiredGovernmentID[lawID2] != Game.getCiv(iCivID).getIdeologyID()) {
/* 1472 */         return false;
/*      */       }
/*      */       
/* 1475 */       if (SteamMultiManager.isHost()) {
/* 1476 */         M_Laws.serializeCommand(iCivID, lawID, lawID2);
/*      */       } else {
/*      */         
/* 1479 */         M_Laws.requestCommand(iCivID, lawID, lawID2);
/* 1480 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 1484 */     (Game.getCiv(iCivID)).fGold -= GameValues.laws.LAW_ADAPT_REFORM_COST_GOLD;
/* 1485 */     (Game.getCiv(iCivID)).fLegacy -= GameValues.laws.LAW_ADAPT_REFORM_COST_LEGACY_POINTS;
/*      */     
/* 1487 */     updateCivBonuses(lawID, ((Integer)(Game.getCiv(iCivID)).laws.get(lawID)).intValue(), iCivID, -1.0F);
/*      */     try {
/* 1489 */       Game.getCiv(iCivID).adoptReform(lawID, lawID2);
/* 1490 */     } catch (Exception ex) {
/* 1491 */       CFG.exceptionStack(ex);
/*      */     } 
/* 1493 */     updateCivBonuses(lawID, ((Integer)(Game.getCiv(iCivID)).laws.get(lawID)).intValue(), iCivID, 1.0F);
/*      */     
/* 1495 */     return true;
/*      */   }
/*      */   
/*      */   public static final int getAvailableLaws(int iCivID, int lawID) {
/* 1499 */     int out = 0;
/*      */     
/* 1501 */     for (int i = 0, iSize = ((Law)laws.get(lawID)).RequiredTechID.length; i < iSize; i++) {
/* 1502 */       if (((Law)laws.get(lawID)).RequiredTechID[i] < 0 || Game.getCiv(iCivID).getTechResearched(((Law)laws.get(lawID)).RequiredTechID[i])) {
/* 1503 */         if (((Law)laws.get(lawID)).RequiredGovernmentID == null) {
/* 1504 */           out++;
/*      */         } else {
/*      */           
/*      */           try {
/* 1508 */             if (((Law)laws.get(lawID)).RequiredGovernmentID[i] < 0 || ((Law)laws.get(lawID)).RequiredGovernmentID[i] == Game.getCiv(iCivID).getIdeologyID()) {
/* 1509 */               out++;
/*      */             }
/* 1511 */           } catch (Exception ex) {
/* 1512 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/* 1518 */     return out;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\LawsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */