/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods;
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
/*     */ public class ResourcesManager
/*     */ {
/*  24 */   public static List<Resources> lResources = new ArrayList<>();
/*  25 */   public static int iResourcesSize = 0;
/*     */   
/*  27 */   public static List<Image> resourceImages = new ArrayList<>();
/*     */ 
/*     */   
/*  30 */   public static List<Float> priceChangePerc = new ArrayList<>();
/*  31 */   public static List<PriceChange> priceChanges = new ArrayList<>();
/*     */   
/*  33 */   public static float maxPrice = 0.01F;
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getPrice(int iResourceID) {
/*  38 */     return ((Resources)lResources.get(iResourceID)).Price * ((Float)priceChangePerc.get(iResourceID)).floatValue();
/*     */   }
/*     */   
/*     */   public static float getPrice_Default(int iResourceID) {
/*  42 */     return ((Resources)lResources.get(iResourceID)).Price;
/*     */   }
/*     */   
/*     */   public static float getMonthlyIncome(int iProvinceID) {
/*  46 */     return getMonthlyIncome(iProvinceID, Game.getProvince(iProvinceID).getResourceID());
/*     */   }
/*     */   
/*     */   public static float getMonthlyIncome(int iProvinceID, int iResourceID) {
/*  50 */     return getMonthlyIncome(iProvinceID, iResourceID, getProductionEfficiency(iProvinceID));
/*     */   }
/*     */   
/*     */   public static float getMonthlyIncome(int iProvinceID, int iResourceID, float productionEfficiency) {
/*  54 */     if (iResourceID < 0) {
/*  55 */       return 0.0F;
/*     */     }
/*     */     
/*  58 */     if (((Resources)lResources.get(iResourceID)).RequiredTechID >= 0 && 
/*  59 */       !Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getTechResearched(((Resources)lResources.get(iResourceID)).RequiredTechID)) {
/*  60 */       return 0.0F;
/*     */     }
/*     */ 
/*     */     
/*  64 */     return getPrice(iResourceID) * productionEfficiency * 
/*  65 */       Math.max(0.01F, 1.0F - Game.getProvince(iProvinceID).getDevastation() + (
/*  66 */         (Game.getProvince(iProvinceID).getReligion() == Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID()) ? 0.0F : GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION) + (
/*  67 */         (Game.getProvince(iProvinceID)).haveACore ? 0.0F : GameValues.core.BASE_INCOME_NON_CORE) - 
/*  68 */         Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() + (
/*  69 */         (Game.getCiv(Game.getProvince(iProvinceID).getCivID())).civBonuses.IncomeProduction + (Game.getProvince(iProvinceID)).provBonuses.IncomeProduction) / 100.0F);
/*     */   }
/*     */   
/*     */   public static float getProductionEfficiency(int iProvinceID) {
/*  73 */     return (GameValues.production.BASE_PRODUCTION_EFFICIENCY + 
/*  74 */       getProductionEfficiency_FromEconomy(iProvinceID)) * 
/*     */       
/*  76 */       Math.max(0.01F, 1.0F + (
/*  77 */         (Game.getProvince(iProvinceID)).provBonuses.ProductionEfficiency + (Game.getCiv(Game.getProvince(iProvinceID).getCivID())).civBonuses.ProductionEfficiency) / 100.0F + GameValues.infrastructure.INFRASTRUCTURE_PRODUCTION_EFFICIENCY_PER_LVL * 
/*  78 */         Game.getProvince(iProvinceID).getInfrastructure());
/*     */   }
/*     */   
/*     */   public static float getProductionEfficiency_FromEconomy(int iProvinceID) {
/*  82 */     return Game.getProvince(iProvinceID).getEconomyWithBonuses() * GameValues.production.PRODUCTION_EFFICIENCY_PER_ECONOMY;
/*     */   }
/*     */   
/*     */   public static float getProductionEfficiency_FromEconomy(float fEconomy) {
/*  86 */     return fEconomy * GameValues.production.PRODUCTION_EFFICIENCY_PER_ECONOMY;
/*     */   }
/*     */   
/*     */   public static float getProducedGoods(int iProvinceID) {
/*  90 */     if (Game.getProvince(iProvinceID).getResourceID() < 0) {
/*  91 */       return 0.0F;
/*     */     }
/*     */     
/*  94 */     if (((Resources)lResources.get(Game.getProvince(iProvinceID).getResourceID())).RequiredTechID >= 0 && 
/*  95 */       !Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getTechResearched(((Resources)lResources.get(Game.getProvince(iProvinceID).getResourceID())).RequiredTechID)) {
/*  96 */       return 0.0F;
/*     */     }
/*     */ 
/*     */     
/* 100 */     return Math.max(0.0F, (GameValues.production.BASE_PRODUCTION + GameValues.production.GOODS_PRODUCED_PER_ECONOMY * 
/*     */         
/* 102 */         Game.getProvince(iProvinceID).getEconomyWithBonuses() * getProductionEfficiency(iProvinceID)) * (1.0F + 
/*     */         
/* 104 */         Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getWarWeariness() * GameValues.warWeariness.WW_GOODS_PRODUCTION_PER_POINT));
/*     */   }
/*     */   
/*     */   public static float getProducedGoods_ResourceCiv(int civID, int resourceID) {
/* 108 */     float out = 0.0F;
/*     */     
/* 110 */     Civilization civ = Game.getCiv(civID);
/*     */     
/* 112 */     for (int i = 0; i < civ.getNumOfProvinces(); i++) {
/* 113 */       if (Game.getProvince(civ.getProvinceID(i)).getResourceID() == resourceID) {
/* 114 */         out += getProducedGoods(civ.getProvinceID(i));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 119 */     return (int)out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getLargestGoodsProducedByCiv(int civID) {
/* 125 */     List<Float> goodsProduced = new ArrayList<>();
/*     */     
/* 127 */     for (int i = 0; i < iResourcesSize; i++) {
/* 128 */       goodsProduced.add(Float.valueOf(0.0F));
/*     */     }
/*     */     
/* 131 */     int bestResourceID = -1;
/*     */     int j;
/* 133 */     for (j = 0; j < Game.getCiv(civID).getNumOfProvinces(); j++) {
/* 134 */       if (Game.getProvince(Game.getCiv(civID).getProvinceID(j)).getResourceID() >= 0) {
/* 135 */         goodsProduced.set(Game.getProvince(Game.getCiv(civID).getProvinceID(j)).getResourceID(), Float.valueOf(((Float)goodsProduced.get(Game.getProvince(Game.getCiv(civID).getProvinceID(j)).getResourceID())).floatValue() + getProducedGoods(Game.getCiv(civID).getProvinceID(j))));
/* 136 */         bestResourceID = Game.getProvince(Game.getCiv(civID).getProvinceID(j)).getResourceID();
/*     */       } 
/*     */     } 
/*     */     
/* 140 */     if (bestResourceID >= 0) {
/* 141 */       for (j = 0; j < iResourcesSize; j++) {
/* 142 */         if (((Float)goodsProduced.get(bestResourceID)).floatValue() < ((Float)goodsProduced.get(j)).floatValue()) {
/* 143 */           bestResourceID = j;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 148 */     goodsProduced.clear();
/*     */     
/* 150 */     return bestResourceID;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class PriceChange
/*     */   {
/*     */     public int resourceID;
/*     */     
/*     */     public float priceChange;
/*     */     public int expiresTurnID;
/*     */     
/*     */     public PriceChange(int resourceID, float priceChange, int expiresTurnID) {
/* 162 */       this.resourceID = resourceID;
/* 163 */       this.priceChange = priceChange;
/* 164 */       this.expiresTurnID = expiresTurnID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void resetPriceChangePerc() {
/* 169 */     for (int i = 0; i < lResources.size(); i++) {
/* 170 */       priceChangePerc.set(i, Float.valueOf(1.0F));
/*     */     }
/*     */     
/* 173 */     priceChanges.clear();
/*     */   }
/*     */   
/*     */   public static final void updatePriceChanges() {
/*     */     try {
/* 178 */       if (Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_CHANGE_PRICE_EXPIRED == 0) {
/* 179 */         for (int i = priceChanges.size() - 1; i >= 0; i--) {
/* 180 */           if (((PriceChange)priceChanges.get(i)).expiresTurnID <= Game_Calendar.TURN_ID) {
/* 181 */             if (updatePriceChanges_NumOfPriceChanges(((PriceChange)priceChanges.get(i)).resourceID) == 1) {
/* 182 */               priceChangePerc.set(((PriceChange)priceChanges.get(i)).resourceID, Float.valueOf(1.0F));
/*     */             } else {
/*     */               
/* 185 */               priceChangePerc.set(((PriceChange)priceChanges.get(i)).resourceID, Float.valueOf(Math.max(0.01F, ((Float)priceChangePerc.get(((PriceChange)priceChanges.get(i)).resourceID)).floatValue() - ((PriceChange)priceChanges.get(i)).priceChange)));
/*     */             } 
/*     */             
/* 188 */             priceChanges.remove(i);
/*     */           } 
/*     */         } 
/*     */       }
/* 192 */     } catch (Exception ex) {
/* 193 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int updatePriceChanges_NumOfPriceChanges(int resourceID) {
/* 198 */     int out = 0;
/*     */     
/* 200 */     for (int i = priceChanges.size() - 1; i >= 0; i--) {
/* 201 */       if (((PriceChange)priceChanges.get(i)).resourceID == resourceID) {
/* 202 */         out++;
/*     */       }
/*     */     } 
/*     */     
/* 206 */     return out;
/*     */   }
/*     */   
/*     */   public static final void setPriceChangePerc(int resourceID, float newPriceChangePerc, int expiresTurnID) {
/* 210 */     float newPricePerc = Math.max(0.01F, ((Float)priceChangePerc.get(resourceID)).floatValue() + newPriceChangePerc);
/* 211 */     float changeInPrice = newPricePerc - ((Float)priceChangePerc.get(resourceID)).floatValue();
/*     */     
/* 213 */     if (Math.abs(changeInPrice) >= 0.01F) {
/* 214 */       priceChangePerc.set(resourceID, Float.valueOf(newPricePerc));
/*     */       
/* 216 */       priceChanges.add(new PriceChange(resourceID, changeInPrice, expiresTurnID));
/*     */       
/* 218 */       updateIncomeOfCivsWithResource(resourceID);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateIncomeOfCivsWithResource(int iResourceID) {
/* 223 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 224 */       for (int j = 0; j < Game.getCiv(i).getNumOfProvinces(); j++) {
/* 225 */         if (Game.getProvince(Game.getCiv(i).getProvinceID(j)).getResourceID() == iResourceID) {
/* 226 */           Game.gameThread.addCivUpdateTotalIncomePerMonth(i);
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 235 */   public static List<Boolean> uniqueGoods = new ArrayList<>();
/*     */   
/*     */   public static final void initUniqueCivsGoods() {
/* 238 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 239 */       (Game.getCiv(i)).iUniqueResources = 0;
/*     */     }
/*     */     
/* 242 */     updateUniqueCivsGoods();
/*     */   }
/*     */   
/*     */   public static final void updateUniqueCivsGoods() {
/* 246 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 247 */       if (Game.getCiv(i).getNumOfProvinces() > 0)
/* 248 */         updateUniqueCivGoods(i); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void updateUniqueCivGoods(int iCivID) {
/*     */     try {
/*     */       int i;
/* 255 */       for (i = 0; i < iResourcesSize; i++) {
/* 256 */         uniqueGoods.set(i, Boolean.valueOf(false));
/*     */       }
/*     */       
/* 259 */       for (i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 260 */         if (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getResourceID() >= 0) {
/* 261 */           uniqueGoods.set(Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getResourceID(), Boolean.valueOf(true));
/*     */         }
/*     */       } 
/*     */       
/* 265 */       (Game.getCiv(iCivID)).iUniqueResources = 0;
/*     */       
/* 267 */       for (i = 0; i < iResourcesSize; i++) {
/* 268 */         if (((Boolean)uniqueGoods.get(i)).booleanValue()) {
/* 269 */           (Game.getCiv(iCivID)).iUniqueResources++;
/*     */         }
/*     */       } 
/* 272 */     } catch (Exception ex) {
/* 273 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 279 */   public static List<Integer> worldResourcesProduced = new ArrayList<>();
/* 280 */   public static List<Integer> worldResources_LargestProducer = new ArrayList<>();
/* 281 */   public static List<Integer> worldResources_LargestProducer_Amount = new ArrayList<>();
/*     */   
/* 283 */   public static int lastUpdateYear = 0;
/*     */   
/*     */   public static void updateWorldResourcesProduced_NewYear() {
/* 286 */     if (Game_Calendar.currentYear != lastUpdateYear) {
/* 287 */       updateWorldResourcesProduced(false);
/*     */       
/* 289 */       if (Game.menuManager.getVisibleInGame_Goods() && InGame_Goods.inGoodsView) {
/* 290 */         Game.addSimpleTask(new Game.SimpleTask("rebuildGoods")
/*     */             {
/*     */               public void update() {
/* 293 */                 if (Game.menuManager.getVisibleInGame_Goods() && InGame_Goods.inGoods) {
/* 294 */                   Game.menuManager.rebuildInGame_Goods(true);
/* 295 */                   Game.menuManager.setVisibleInGame_Goods(true);
/* 296 */                   InGame_Goods.lTime = 0L;
/*     */                 } 
/*     */               }
/*     */             });
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void updateCivBonuses(int i, int iCivID, int mod) {
/* 305 */     if (((Resources)lResources.get(i)).MonthlyIncome != 0.0F) {
/* 306 */       (Game.getCiv(iCivID)).civBonuses.MonthlyIncome += ((Resources)lResources.get(i)).MonthlyIncome * mod;
/*     */     }
/*     */     
/* 309 */     if (((Resources)lResources.get(i)).TaxEfficiency != 0.0F) {
/* 310 */       (Game.getCiv(iCivID)).civBonuses.TaxEfficiency += ((Resources)lResources.get(i)).TaxEfficiency * mod;
/*     */     }
/*     */     
/* 313 */     if (((Resources)lResources.get(i)).IncomeProduction != 0.0F) {
/* 314 */       (Game.getCiv(iCivID)).civBonuses.IncomeProduction += ((Resources)lResources.get(i)).IncomeProduction * mod;
/*     */     }
/*     */ 
/*     */     
/* 318 */     if (((Resources)lResources.get(i)).ProductionEfficiency != 0.0F) {
/* 319 */       (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency += ((Resources)lResources.get(i)).ProductionEfficiency * mod;
/*     */     }
/*     */ 
/*     */     
/* 323 */     if (((Resources)lResources.get(i)).ProvinceMaintenance != 0.0F) {
/* 324 */       (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance += ((Resources)lResources.get(i)).ProvinceMaintenance * mod;
/*     */     }
/*     */ 
/*     */     
/* 328 */     if (((Resources)lResources.get(i)).GrowthRate != 0.0F) {
/* 329 */       (Game.getCiv(iCivID)).civBonuses.GrowthRate += ((Resources)lResources.get(i)).GrowthRate * mod;
/*     */       
/* 331 */       Game.getCiv(iCivID).updateResearchPerMonth();
/* 332 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 335 */     if (((Resources)lResources.get(i)).MonthlyLegacy != 0.0F) {
/* 336 */       Game.gameThread.addCivUpdateLegacyPerMonth(iCivID);
/*     */     }
/* 338 */     (Game.getCiv(iCivID)).civBonuses.MonthlyLegacy += ((Resources)lResources.get(i)).MonthlyLegacy * mod;
/*     */     
/* 340 */     if (((Resources)lResources.get(i)).MaxManpower != 0.0F) {
/* 341 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     }
/*     */     
/* 344 */     if (((Resources)lResources.get(i)).MaxManpower != 0.0F) {
/* 345 */       (Game.getCiv(iCivID)).civBonuses.MaxManpower += ((Resources)lResources.get(i)).MaxManpower * mod;
/*     */       
/* 347 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     } 
/*     */     
/* 350 */     if (((Resources)lResources.get(i)).ManpowerRecoverySpeed != 0.0F) {
/* 351 */       (Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed += ((Resources)lResources.get(i)).ManpowerRecoverySpeed * mod;
/*     */       
/* 353 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     } 
/*     */     
/* 356 */     if (((Resources)lResources.get(i)).ArmyMaintenance != 0.0F) {
/* 357 */       (Game.getCiv(iCivID)).civBonuses.ArmyMaintenance += ((Resources)lResources.get(i)).ArmyMaintenance * mod;
/* 358 */       Game.gameThread.addCivUpdateArmyMaintenance(iCivID);
/*     */     } 
/*     */     
/* 361 */     if (((Resources)lResources.get(i)).RecruitmentTime != 0.0F) {
/* 362 */       (Game.getCiv(iCivID)).civBonuses.RecruitmentTime += ((Resources)lResources.get(i)).RecruitmentTime * mod;
/*     */     }
/*     */     
/* 365 */     if (((Resources)lResources.get(i)).RecruitArmyCost != 0.0F) {
/* 366 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmyCost += ((Resources)lResources.get(i)).RecruitArmyCost * mod;
/*     */     }
/*     */     
/* 369 */     if (((Resources)lResources.get(i)).RecruitArmyFirstLineCost != 0.0F) {
/* 370 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmyFirstLineCost += ((Resources)lResources.get(i)).RecruitArmyFirstLineCost * mod;
/*     */     }
/*     */     
/* 373 */     if (((Resources)lResources.get(i)).RecruitArmySecondLineCost != 0.0F) {
/* 374 */       (Game.getCiv(iCivID)).civBonuses.RecruitArmySecondLineCost += ((Resources)lResources.get(i)).RecruitArmySecondLineCost * mod;
/*     */     }
/*     */     
/* 377 */     if (((Resources)lResources.get(i)).ResearchPoints != 0.0F) {
/* 378 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/* 379 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 382 */     if (((Resources)lResources.get(i)).ResearchPoints != 0.0F) {
/* 383 */       (Game.getCiv(iCivID)).civBonuses.ResearchPoints += ((Resources)lResources.get(i)).ResearchPoints * mod;
/*     */     }
/*     */     
/* 386 */     if (((Resources)lResources.get(i)).TechnologyCost != 0.0F) {
/* 387 */       (Game.getCiv(iCivID)).civBonuses.TechnologyCost += ((Resources)lResources.get(i)).TechnologyCost * mod;
/*     */     }
/*     */     
/* 390 */     if (((Resources)lResources.get(i)).ConstructionCost != 0.0F) {
/* 391 */       (Game.getCiv(iCivID)).civBonuses.ConstructionCost += ((Resources)lResources.get(i)).ConstructionCost * mod;
/*     */     }
/*     */     
/* 394 */     if (((Resources)lResources.get(i)).AdministrationBuildingsCost != 0.0F) {
/* 395 */       (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost += ((Resources)lResources.get(i)).AdministrationBuildingsCost * mod;
/*     */     }
/*     */     
/* 398 */     if (((Resources)lResources.get(i)).MilitaryBuildingsCost != 0.0F) {
/* 399 */       (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost += ((Resources)lResources.get(i)).MilitaryBuildingsCost * mod;
/*     */     }
/*     */     
/* 402 */     if (((Resources)lResources.get(i)).EconomyBuildingsCost != 0.0F) {
/* 403 */       (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost += ((Resources)lResources.get(i)).EconomyBuildingsCost * mod;
/*     */     }
/*     */     
/* 406 */     if (((Resources)lResources.get(i)).ConstructionTime != 0.0F) {
/* 407 */       (Game.getCiv(iCivID)).civBonuses.ConstructionTime += ((Resources)lResources.get(i)).ConstructionTime * mod;
/*     */     }
/*     */     
/* 410 */     if (((Resources)lResources.get(i)).InvestInEconomyCost != 0.0F) {
/* 411 */       (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost += ((Resources)lResources.get(i)).InvestInEconomyCost * mod;
/*     */     }
/*     */     
/* 414 */     if (((Resources)lResources.get(i)).IncreaseManpowerCost != 0.0F) {
/* 415 */       (Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost += ((Resources)lResources.get(i)).IncreaseManpowerCost * mod;
/*     */     }
/*     */     
/* 418 */     if (((Resources)lResources.get(i)).GeneralAttack != 0) {
/* 419 */       (Game.getCiv(iCivID)).civBonuses.GeneralAttack += ((Resources)lResources.get(i)).GeneralAttack * mod;
/*     */     }
/*     */     
/* 422 */     if (((Resources)lResources.get(i)).GeneralDefense != 0) {
/* 423 */       (Game.getCiv(iCivID)).civBonuses.GeneralDefense += ((Resources)lResources.get(i)).GeneralDefense * mod;
/*     */     }
/*     */     
/* 426 */     if (((Resources)lResources.get(i)).UnitsAttack != 0) {
/* 427 */       (Game.getCiv(iCivID)).civBonuses.UnitsAttack += ((Resources)lResources.get(i)).UnitsAttack * mod;
/*     */     }
/*     */     
/* 430 */     if (((Resources)lResources.get(i)).UnitsDefense != 0) {
/* 431 */       (Game.getCiv(iCivID)).civBonuses.UnitsDefense += ((Resources)lResources.get(i)).UnitsDefense * mod;
/*     */     }
/*     */     
/* 434 */     if (((Resources)lResources.get(i)).GeneralDefense != 0) {
/* 435 */       (Game.getCiv(iCivID)).civBonuses.MaxMorale += (((Resources)lResources.get(i)).GeneralDefense * mod);
/*     */     }
/*     */     
/* 438 */     if (((Resources)lResources.get(i)).ArmyMovementSpeed != 0.0F) {
/* 439 */       (Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed += ((Resources)lResources.get(i)).ArmyMovementSpeed * mod;
/*     */     }
/*     */     
/* 442 */     if (((Resources)lResources.get(i)).SiegeEffectiveness != 0.0F) {
/* 443 */       (Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness += ((Resources)lResources.get(i)).SiegeEffectiveness * mod;
/*     */     }
/*     */     
/* 446 */     if (((Resources)lResources.get(i)).ImproveRelationsModifier != 0.0F) {
/* 447 */       (Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier += ((Resources)lResources.get(i)).ImproveRelationsModifier * mod;
/*     */     }
/*     */     
/* 450 */     if (((Resources)lResources.get(i)).IncomeFromVassals != 0.0F) {
/* 451 */       (Game.getCiv(iCivID)).civBonuses.IncomeFromVassals += ((Resources)lResources.get(i)).IncomeFromVassals * mod;
/*     */     }
/*     */     
/* 454 */     if (((Resources)lResources.get(i)).LoanInterest != 0.0F) {
/* 455 */       (Game.getCiv(iCivID)).civBonuses.LoanInterest += ((Resources)lResources.get(i)).LoanInterest * mod;
/*     */     }
/*     */     
/* 458 */     if (((Resources)lResources.get(i)).AggressiveExpansion != 0.0F) {
/* 459 */       (Game.getCiv(iCivID)).civBonuses.AggressiveExpansion += ((Resources)lResources.get(i)).AggressiveExpansion * mod;
/*     */     }
/*     */     
/* 462 */     if (((Resources)lResources.get(i)).RevolutionaryRisk != 0.0F) {
/* 463 */       (Game.getCiv(iCivID)).civBonuses.RevolutionaryRisk += ((Resources)lResources.get(i)).RevolutionaryRisk * mod;
/*     */     }
/*     */     
/* 466 */     if (((Resources)lResources.get(i)).CoreCost != 0.0F) {
/* 467 */       (Game.getCiv(iCivID)).civBonuses.CoreCost += ((Resources)lResources.get(i)).CoreCost * mod;
/*     */     }
/*     */     
/* 470 */     if (((Resources)lResources.get(i)).BattleWidth != 0) {
/* 471 */       (Game.getCiv(iCivID)).civBonuses.BattleWidth += ((Resources)lResources.get(i)).BattleWidth * mod;
/*     */     }
/*     */     
/* 474 */     if (((Resources)lResources.get(i)).RegimentsLimit != 0) {
/* 475 */       (Game.getCiv(iCivID)).civBonuses.RegimentsLimit += ((Resources)lResources.get(i)).RegimentsLimit * mod;
/*     */     }
/*     */     
/* 478 */     Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/*     */   }
/*     */   
/*     */   public static void updateWorldResourcesProduced(boolean init) {
/*     */     try {
/* 483 */       List<Boolean> playerLargest = new ArrayList<>();
/*     */       
/* 485 */       if (worldResources_LargestProducer.size() > 0) {
/* 486 */         for (int j = 0; j < iResourcesSize; j++) {
/* 487 */           playerLargest.add(Boolean.valueOf((((Integer)worldResources_LargestProducer.get(j)).intValue() == Game.player.iCivID)));
/*     */         }
/*     */       } else {
/*     */         
/* 491 */         for (int j = 0; j < iResourcesSize; j++) {
/* 492 */           playerLargest.add(Boolean.valueOf(false));
/*     */         }
/*     */       } 
/*     */       
/* 496 */       if (!init) {
/*     */         try {
/* 498 */           for (int k = 0, iSize = Math.max(iResourcesSize, worldResources_LargestProducer.size()); k < iSize; k++) {
/* 499 */             if (((Integer)worldResources_LargestProducer.get(k)).intValue() > 0 && 
/* 500 */               Game.getCiv(((Integer)worldResources_LargestProducer.get(k)).intValue()).getTechResearched(((Resources)lResources.get(k)).RequiredTechID)) {
/* 501 */               updateCivBonuses(k, ((Integer)worldResources_LargestProducer.get(k)).intValue(), -1);
/*     */             }
/*     */           }
/*     */         
/* 505 */         } catch (Exception ex) {
/* 506 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */         
/* 509 */         for (int j = 0; j < Game.getCivsSize(); j++) {
/* 510 */           Game.getCiv(j).resetGoodsProduced();
/* 511 */           (Game.getCiv(j)).largestProducerNum = 0;
/*     */         } 
/*     */       } else {
/*     */         
/* 515 */         for (int j = 0; j < Game.getCivsSize(); j++) {
/* 516 */           Game.getCiv(j).initGoodsProduced();
/* 517 */           (Game.getCiv(j)).largestProducerNum = 0;
/*     */         } 
/*     */       } 
/*     */       
/*     */       int i;
/* 522 */       for (i = 0; i < iResourcesSize; i++) {
/* 523 */         worldResourcesProduced.set(i, Integer.valueOf(0));
/*     */       }
/* 525 */       worldResources_LargestProducer.clear();
/* 526 */       worldResources_LargestProducer_Amount.clear();
/*     */       
/* 528 */       lastUpdateYear = Game_Calendar.currentYear;
/*     */       
/* 530 */       for (i = 0; i < Game.getCivsSize(); i++) {
/* 531 */         List<Integer> tList = new ArrayList<>();
/*     */         
/* 533 */         for (int j = 0; j < iResourcesSize; j++) {
/* 534 */           tList.add(Integer.valueOf(0));
/*     */         }
/*     */       } 
/*     */       
/* 538 */       for (i = 0; i < Game.getProvincesSize(); i++) {
/* 539 */         if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getCivID() > 0 && 
/* 540 */           Game.getProvince(i).getResourceID() >= 0) {
/* 541 */           int goodsProduced = (int)(getProducedGoods(i) * 100.0F);
/* 542 */           worldResourcesProduced.set(Game.getProvince(i).getResourceID(), Integer.valueOf(((Integer)worldResourcesProduced.get(Game.getProvince(i).getResourceID())).intValue() + goodsProduced));
/*     */           
/* 544 */           Game.getCiv(Game.getProvince(i).getCivID()).addGoodsProduced(Game.getProvince(i).getResourceID(), goodsProduced);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 549 */       for (i = 0; i < iResourcesSize; i++) {
/* 550 */         worldResourcesProduced.set(i, worldResourcesProduced.get(i));
/*     */       }
/*     */       
/* 553 */       for (i = 0; i < iResourcesSize; i++) {
/* 554 */         int largestProducer = 0;
/*     */         
/* 556 */         for (int j = 1; j < Game.getCivsSize(); j++) {
/* 557 */           if (Game.getCiv(largestProducer).getGoodsProduced(i) < Game.getCiv(j).getGoodsProduced(i)) {
/* 558 */             largestProducer = j;
/*     */           }
/*     */         } 
/*     */         
/* 562 */         if (Game.getCiv(largestProducer).getTechResearched(((Resources)lResources.get(i)).RequiredTechID)) {
/* 563 */           worldResources_LargestProducer.add(Integer.valueOf(largestProducer));
/* 564 */           worldResources_LargestProducer_Amount.add(Integer.valueOf(Game.getCiv(largestProducer).getGoodsProduced(i)));
/*     */         } else {
/*     */           
/* 567 */           worldResources_LargestProducer.add(Integer.valueOf(0));
/* 568 */           worldResources_LargestProducer_Amount.add(Integer.valueOf(Game.getCiv(largestProducer).getGoodsProduced(i)));
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 574 */       if (!init) {
/* 575 */         for (int j = 0; j < iResourcesSize; j++) {
/* 576 */           if (((Boolean)playerLargest.get(j)).booleanValue()) {
/* 577 */             if (((Integer)worldResources_LargestProducer.get(j)).intValue() != Game.player.iCivID) {
/* 578 */               Game.player.addNotification(new Notification(Notification.Notification_Type.NO_LONGER_LARGEST_PRODUCER, Game.lang.get("WeAreNoLongerTheLargestProducerOf") + ": " + ((Resources)lResources.get(j)).Name, j, Game_Calendar.TURN_ID, Notification.Notification_BG.RED));
/*     */             
/*     */             }
/*     */           
/*     */           }
/* 583 */           else if (((Integer)worldResources_LargestProducer.get(j)).intValue() == Game.player.iCivID) {
/* 584 */             Game.player.addNotification(new Notification(Notification.Notification_Type.LARGEST_PRODUCER, Game.lang.get("WeAreTheLargestProducerOf") + ": " + ((Resources)lResources.get(j)).Name, j, Game_Calendar.TURN_ID, Notification.Notification_BG.GREEN));
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 590 */     } catch (Exception ex) {
/* 591 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 595 */       for (int i = 0, iSize = Math.max(iResourcesSize, worldResources_LargestProducer.size()); i < iSize; i++) {
/* 596 */         if (((Integer)worldResources_LargestProducer.get(i)).intValue() > 0 && 
/* 597 */           Game.getCiv(((Integer)worldResources_LargestProducer.get(i)).intValue()).getTechResearched(((Resources)lResources.get(i)).RequiredTechID)) {
/* 598 */           updateCivBonuses(i, ((Integer)worldResources_LargestProducer.get(i)).intValue(), 1);
/* 599 */           (Game.getCiv(((Integer)worldResources_LargestProducer.get(i)).intValue())).largestProducerNum++;
/*     */         }
/*     */       
/*     */       } 
/* 603 */     } catch (Exception ex) {
/* 604 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ConfigResourcesData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Resources;
/*     */   }
/*     */   
/*     */   public static class Resources
/*     */   {
/*     */     public String Name;
/*     */     public int ID;
/*     */     public int ImageID;
/*     */     public int GroupID;
/* 622 */     public int uniqueBuildingID = -1;
/*     */     
/*     */     public float[] Color;
/*     */     
/*     */     public float Price;
/*     */     
/*     */     public int RequiredTechID;
/*     */     
/*     */     public float MonthlyIncome;
/*     */     
/*     */     public float IncomeProduction;
/*     */     
/*     */     public float ProductionEfficiency;
/*     */     
/*     */     public float TaxEfficiency;
/*     */     
/*     */     public float ProvinceMaintenance;
/*     */     
/*     */     public float GrowthRate;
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
/*     */     
/*     */     public float ConstructionTime;
/*     */     
/*     */     public float InvestInEconomyCost;
/*     */     
/*     */     public float IncreaseManpowerCost;
/*     */     
/*     */     public int GeneralAttack;
/*     */     public int GeneralDefense;
/*     */     public int UnitsAttack;
/*     */     public int UnitsDefense;
/*     */     public float MaxMorale;
/*     */     public float ArmyMovementSpeed;
/*     */     public float SiegeEffectiveness;
/*     */     public float ImproveRelationsModifier;
/*     */     public float IncomeFromVassals;
/*     */     public float LoanInterest;
/*     */     public float AggressiveExpansion;
/*     */     public float RevolutionaryRisk;
/*     */     public float CoreCost;
/*     */     public int BattleWidth;
/*     */     public int RegimentsLimit;
/*     */   }
/*     */   
/*     */   public static final void loadResources() {
/*     */     try {
/* 695 */       FileHandle fileList = FileManager.loadFile("game/resources/Resources.json");
/*     */       
/* 697 */       String fileContent = fileList.readString();
/* 698 */       Json json = new Json();
/*     */       
/* 700 */       json.setElementType(ConfigResourcesData.class, "Resources", Resources.class);
/* 701 */       ConfigResourcesData data = (ConfigResourcesData)json.fromJson(ConfigResourcesData.class, fileContent);
/*     */       
/* 703 */       int id = 0;
/*     */       
/* 705 */       for (Object e : data.Resources) {
/* 706 */         lResources.add((Resources)e);
/*     */         
/* 708 */         ((Resources)lResources.get(id)).Name = Game.lang.get(((Resources)lResources.get(id)).Name);
/*     */         
/* 710 */         ((Resources)lResources.get(id)).Color[0] = ((Resources)lResources.get(id)).Color[0] / 255.0F;
/* 711 */         ((Resources)lResources.get(id)).Color[1] = ((Resources)lResources.get(id)).Color[1] / 255.0F;
/* 712 */         ((Resources)lResources.get(id)).Color[2] = ((Resources)lResources.get(id)).Color[2] / 255.0F;
/*     */         
/* 714 */         worldResourcesProduced.add(Integer.valueOf(0));
/*     */         
/* 716 */         priceChangePerc.add(Float.valueOf(1.0F));
/*     */         
/* 718 */         maxPrice = Math.max(maxPrice, ((Resources)lResources.get(id)).Price);
/*     */         
/* 720 */         id++;
/*     */       } 
/*     */       
/* 723 */       data = null;
/* 724 */     } catch (GdxRuntimeException ex) {
/* 725 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/* 728 */     iResourcesSize = lResources.size();
/*     */     
/* 730 */     for (int i = 0; i < iResourcesSize; i++) {
/* 731 */       uniqueGoods.add(Boolean.valueOf(false));
/*     */     }
/*     */     
/* 734 */     loadResourcesImages();
/*     */     
/* 736 */     for (int r = 0; r < iResourcesSize; r++) {
/* 737 */       for (int j = BuildingsManager.buildingsResourceStartID; j < BuildingsManager.buildingsResourceSize; j++) {
/* 738 */         if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredResource == r) {
/* 739 */           ((Resources)lResources.get(r)).uniqueBuildingID = j;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadResourcesImages() {
/* 747 */     FileHandle tempFileT = FileManager.loadFile("game/resources/resourcesImages/numOfImages.txt");
/* 748 */     int numOfImages = Integer.parseInt(tempFileT.readString());
/*     */     
/* 750 */     for (int i = 0; i < numOfImages; i++) {
/* 751 */       if (FileManager.loadFile("game/resources/resourcesImages/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/* 752 */         resourceImages.add(new Image(ImageManager.loadTexture("game/resources/resourcesImages/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } else {
/*     */         
/* 755 */         resourceImages.add(new Image(ImageManager.loadTexture("game/resources/resourcesImages/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String getResourceName(int iID) {
/* 761 */     if (iID >= 0) {
/* 762 */       return ((Resources)lResources.get(iID)).Name;
/*     */     }
/*     */     
/* 765 */     return Game.lang.get("None");
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getResourceGroupName(int i) {
/* 770 */     switch (i) {
/*     */       case 0:
/* 772 */         return Game.lang.get("Food");
/*     */       case 1:
/* 774 */         return Game.lang.get("Commodities");
/*     */       case 2:
/* 776 */         return Game.lang.get("LuxuryCommodities");
/*     */       case 3:
/* 778 */         return Game.lang.get("Luxury");
/*     */       case 4:
/* 780 */         return Game.lang.get("ProductionResources");
/*     */     } 
/*     */     
/* 783 */     return Game.lang.get("Commodities");
/*     */   }
/*     */   
/*     */   public static boolean hasResource(int civID, int resourceID) {
/* 787 */     for (int i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 788 */       if (Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getResourceID() == resourceID) {
/* 789 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 793 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\ResourcesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */