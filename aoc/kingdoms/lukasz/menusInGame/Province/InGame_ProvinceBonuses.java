/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ProvinceBonuses
/*     */   extends Menu
/*     */ {
/*  28 */   public static int iProvinceID = 0;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  31 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_ProvinceBonuses() {
/*  34 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  36 */     int paddingLeft = CFG.PADDING * 2;
/*  37 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  39 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  41 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  43 */     int menuY = InGame_ProvinceInfo.menuPosY;
/*     */     
/*  45 */     int buttonYPadding = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  46 */     int buttonY = buttonYPadding;
/*     */     
/*  48 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2;
/*  49 */     int buttonH = CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*     */ 
/*     */ 
/*     */     
/*  53 */     List<MenuElement> mElementsToSort = new ArrayList<>();
/*     */     
/*  55 */     if ((Game.getProvince(iProvinceID)).provBonuses.MonthlyLegacy != 0.0F) {
/*  56 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  57 */             .get("MonthlyLegacy") + ": ", "+" + 
/*  58 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.MonthlyLegacy, 100), Images.legacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  63 */     if ((Game.getProvince(iProvinceID)).provBonuses.DefenseBonus != 0) {
/*  64 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  65 */             .get("DefenseBonus") + ": ", "+" + 
/*  66 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.DefenseBonus, 100), Images.defense, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  71 */     if ((Game.getProvince(iProvinceID)).provBonuses.FortLevel != 0) {
/*  72 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  73 */             .get("DefenseLevel") + ": ", "+" + 
/*  74 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.FortLevel, 100), Images.fort, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  79 */     if ((Game.getProvince(iProvinceID)).provBonuses.FortDefense != 0) {
/*  80 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  81 */             .get("ProvinceDefense") + ": ", "+" + 
/*  82 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.FortDefense, 1), Game_Calendar.IMG_FORT_DEFENSE, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  87 */     if ((Game.getProvince(iProvinceID)).provBonuses.MaximumManpower != 0) {
/*  88 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  89 */             .get("MaximumManpower") + ": ", (
/*  90 */             ((Game.getProvince(iProvinceID)).provBonuses.MaximumManpower > 0) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.MaximumManpower, 1), Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  96 */     if ((Game.getProvince(iProvinceID)).provBonuses.LocalManpower != 0) {
/*  97 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  98 */             .get("LocalManpower") + ": ", (
/*  99 */             ((Game.getProvince(iProvinceID)).provBonuses.LocalManpower > 0) ? "+" : "") + CFG.getPrecision2(((Game.getProvince(iProvinceID)).provBonuses.LocalManpower * 100), 10), Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 104 */     if ((Game.getProvince(iProvinceID)).provBonuses.RecruitArmyCostInProvince != 0.0F) {
/* 105 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 106 */             .get("ArmyRecruitmentCostInProvince") + ": ", (
/* 107 */             ((Game.getProvince(iProvinceID)).provBonuses.RecruitArmyCostInProvince > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.RecruitArmyCostInProvince, 100) + "%", Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 112 */     if ((Game.getProvince(iProvinceID)).provBonuses.ConstructionCost != 0.0F) {
/* 113 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 114 */             .get("ConstructionCost") + ": ", (
/* 115 */             ((Game.getProvince(iProvinceID)).provBonuses.ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.ConstructionCost * 100.0F, 100) + "%", Images.construction, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 120 */     if ((Game.getProvince(iProvinceID)).provBonuses.ConstructionTimeBonus != 0.0F) {
/* 121 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 122 */             .get("ConstructionTime") + ": ", (
/* 123 */             ((Game.getProvince(iProvinceID)).provBonuses.ConstructionTimeBonus > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.ConstructionTimeBonus * 100.0F, 100) + "%", Images.buildTime, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 128 */     if ((Game.getProvince(iProvinceID)).provBonuses.LocalGrowthRate != 0.0F) {
/* 129 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 130 */             .get("LocalGrowthRate") + ": ", (
/* 131 */             ((Game.getProvince(iProvinceID)).provBonuses.LocalGrowthRate > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.LocalGrowthRate, 100) + "%", Images.populationGrowth, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW)
/*     */           {
/*     */ 
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 137 */               return ((Game.getProvince(InGame_ProvinceBonuses.iProvinceID)).provBonuses.LocalGrowthRate > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE;
/*     */             }
/*     */           });
/*     */     }
/*     */     
/* 142 */     if ((Game.getProvince(iProvinceID)).provBonuses.InvestInEconomyCost != 0.0F) {
/* 143 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 144 */             .get("InvestInEconomyCost") + ": ", (
/* 145 */             ((Game.getProvince(iProvinceID)).provBonuses.InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 150 */     if ((Game.getProvince(iProvinceID)).provBonuses.IncreaseGrowthRateCost != 0.0F) {
/* 151 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 152 */             .get("IncreaseGrowthRateCost") + ": ", (
/* 153 */             ((Game.getProvince(iProvinceID)).provBonuses.IncreaseGrowthRateCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 158 */     if ((Game.getProvince(iProvinceID)).provBonuses.DevelopInfrastructureCost != 0.0F) {
/* 159 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 160 */             .get("DevelopInfrastructureCost") + ": ", (
/* 161 */             ((Game.getProvince(iProvinceID)).provBonuses.DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 166 */     if ((Game.getProvince(iProvinceID)).provBonuses.IncreaseManpowerCost != 0.0F) {
/* 167 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 168 */             .get("IncreaseManpowerCost") + ": ", (
/* 169 */             ((Game.getProvince(iProvinceID)).provBonuses.IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.IncreaseManpowerCost * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 174 */     if ((Game.getProvince(iProvinceID)).provBonuses.IncreaseTaxEfficiencyCost != 0.0F) {
/* 175 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 176 */             .get("IncreaseTaxEfficiencyCost") + ": ", (
/* 177 */             ((Game.getProvince(iProvinceID)).provBonuses.IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 182 */     if ((Game.getProvince(iProvinceID)).provBonuses.MaintenanceCost != 0.0F) {
/* 183 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 184 */             .get("BuildingsMaintenance") + ": ", "" + 
/* 185 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.MaintenanceCost, 100), Images.buildings, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 190 */     if ((Game.getProvince(iProvinceID)).provBonuses.ProvinceMaintenance != 0.0F) {
/* 191 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 192 */             .get("ProvinceMaintenance") + ": ", "" + 
/* 193 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.ProvinceMaintenance, 100) + "%", Images.provinces, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 198 */     if ((Game.getProvince(iProvinceID)).provBonuses.MonthlyIncome != 0.0F) {
/* 199 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 200 */             .get("MonthlyIncome") + ": ", "+" + 
/* 201 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.MonthlyIncome, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 206 */     if ((Game.getProvince(iProvinceID)).provBonuses.MaxInfrastructure != 0) {
/* 207 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 208 */             .get("MaximumInfrastructureLevel") + ": ", "+" + 
/* 209 */             (Game.getProvince(iProvinceID)).provBonuses.MaxInfrastructure, Images.infrastructure, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 215 */     if ((Game.getProvince(iProvinceID)).provBonuses.BuildingSlots != 0) {
/* 216 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 217 */             .get("BuildingSlots") + ": ", "+" + 
/* 218 */             (Game.getProvince(iProvinceID)).provBonuses.BuildingSlots, Images.build, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 224 */     if ((Game.getProvince(iProvinceID)).provBonuses.LocalTaxEfficiency != 0.0F) {
/* 225 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 226 */             .get("LocalTaxEfficiency") + ": ", "+" + 
/* 227 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.LocalTaxEfficiency, 100), Images.tax, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 232 */     if ((Game.getProvince(iProvinceID)).provBonuses.ArmyMovementSpeed != 0.0F) {
/* 233 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 234 */             .get("ArmyMovementSpeed") + ": ", "+" + 
/* 235 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.ArmyMovementSpeed * 10.0F, 100) + "%", Images.movementSpeed, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     if ((Game.getProvince(iProvinceID)).provBonuses.DiseaseDeathRate != 0.0F) {
/* 242 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 243 */             .get("DiseasesDeathRate") + ": ", "" + 
/* 244 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.DiseaseDeathRate * 100.0F, 100) + "%", Images.disease, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 249 */     if ((Game.getProvince(iProvinceID)).provBonuses.CasualtiesNuclearAttacks != 0.0F) {
/* 250 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 251 */             .get("CasualtiesFromNuclearAttacks") + ": ", "" + 
/* 252 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.CasualtiesNuclearAttacks * 100.0F, 100) + "%", Images.nuke, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 257 */     if ((Game.getProvince(iProvinceID)).provBonuses.Economy != 0.0F) {
/* 258 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 259 */             .get("Economy") + ": ", "+" + 
/* 260 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.Economy, 100), Game_Calendar.IMG_ECONOMY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 265 */     if ((Game.getProvince(iProvinceID)).provBonuses.ResearchPoints != 0.0F) {
/* 266 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 267 */             .get("ResearchPerMonth") + ": ", "+" + 
/* 268 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.ResearchPoints, 100), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 273 */     if ((Game.getProvince(iProvinceID)).provBonuses.IncomeProduction != 0.0F) {
/* 274 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 275 */             .get("IncomeProduction") + ": ", "+" + 
/* 276 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.IncomeProduction, 100) + "%", Images.goods, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 281 */     if ((Game.getProvince(iProvinceID)).provBonuses.ProductionEfficiency != 0.0F) {
/* 282 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 283 */             .get("ProductionEfficiency") + ": ", "+" + 
/* 284 */             CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.ProductionEfficiency, 100) + "%", Images.goods, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 291 */     while (mElementsToSort.size() > 0) {
/* 292 */       int addID = 0;
/*     */       
/* 294 */       for (int o = 1, oSize = mElementsToSort.size(); o < oSize; o++) {
/* 295 */         if (CFG.compareAlphabetic_TwoString(((MenuElement)mElementsToSort.get(addID)).getText(), ((MenuElement)mElementsToSort.get(o)).getText())) {
/* 296 */           addID = o;
/*     */         }
/*     */       } 
/*     */       
/* 300 */       menuElements.add(mElementsToSort.get(addID));
/* 301 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setPosY(buttonY);
/* 302 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 304 */       mElementsToSort.remove(addID);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 309 */     if (menuElements.size() == 0) {
/* 310 */       menuElements.add(new Text_Static(Game.lang.get("None") + ".", CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT) {
/*     */             protected Color getColor(boolean isActive) {
/* 312 */               if (isActive) {
/* 313 */                 return Colors.BUTTON_TEXT_ACTIVE;
/*     */               }
/* 315 */               if (getIsHovered()) {
/* 316 */                 return Colors.BUTTON_TEXT_HOVERED;
/*     */               }
/*     */               
/* 319 */               return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */             }
/*     */           });
/*     */       
/* 323 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 326 */     if (Game.getProvince(iProvinceID).getInfrastructure() > 0) {
/* 327 */       menuElements.add(new Text_Title_v2(Game.lang.get("Infrastructure"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 328 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 330 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 331 */             .get("TaxEfficiency") + ": ", "+" + 
/* 332 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_TAX_EFFICIENCY_PER_LVL, 100) + "%", Images.tax, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 336 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 337 */             .get("ConstructionCost") + ": ", "" + 
/* 338 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_CONSTRUCTION_COST_PER_LVL * 100.0F, 100) + "%", Images.build, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 342 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 343 */             .get("ConstructionTime") + ": ", "" + 
/* 344 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_CONSTRUCTION_TIME_PER_LVL * 100.0F, 100) + "%", Images.buildTime, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 348 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 349 */             .get("BuildingSlots") + ": ", "+" + (
/* 350 */             Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_BUILDINGS_SLOT_PER_LVL), Images.build, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 354 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 355 */             .get("InvestInEconomyCost") + ": ", "" + 
/* 356 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_INVEST_COST_PER_LVL * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 360 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 361 */             .get("ProductionEfficiency") + ": ", "+" + 
/* 362 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_PRODUCTION_EFFICIENCY_PER_LVL * 100.0F, 100) + "%", Images.goods, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 366 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 367 */             .get("RecruitmentTime") + ": ", "" + 
/* 368 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_RECRUITMENT_TIME_PER_LVL * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 372 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 373 */             .get("LocalGrowthRate") + ": ", "+" + 
/* 374 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_GROWTH_RATE_PER_LVL, 100) + "%", Images.populationGrowth, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 378 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 379 */             .get("ArmyMovementSpeed") + ": ", "+" + 
/* 380 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_ARMY_MOVEMENT_PER_LVL * 100.0F, 100) + "%", Images.movementSpeed, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */       
/* 384 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 385 */             .get("ProvinceMaintenance") + ": ", "+" + 
/* 386 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_PROVINCE_MAINTENANCE_PER_LVL * 100.0F, 100) + "%", Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW)
/*     */           {
/*     */ 
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 392 */               return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*     */             }
/*     */           });
/*     */       
/* 396 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 397 */             .get("DiseasesDeathRate") + ": ", "" + 
/* 398 */             CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_DISEASE_DEATH_RATE_PER_LVL * 100.0F, 100) + "%", Images.disease, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW)
/*     */           {
/*     */ 
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 404 */               return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*     */             }
/*     */           });
/*     */       
/* 408 */       if ((Game.getProvince(iProvinceID)).wonderID >= 0) {
/* 409 */         mElementsToSort.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 410 */               .get("Wonder") + ", " + Game.lang.get("ConstructionCost") + ": ", "" + 
/* 411 */               CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_WONDER_CONSTRUCTION_COST_PER_LVL * 100.0F, 100) + "%", Images.mapModesWonders, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 418 */       while (mElementsToSort.size() > 0) {
/* 419 */         int addID = 0;
/*     */         
/* 421 */         for (int o = 1, oSize = mElementsToSort.size(); o < oSize; o++) {
/* 422 */           if (CFG.compareAlphabetic_TwoString(((MenuElement)mElementsToSort.get(addID)).getText(), ((MenuElement)mElementsToSort.get(o)).getText())) {
/* 423 */             addID = o;
/*     */           }
/*     */         } 
/*     */         
/* 427 */         menuElements.add(mElementsToSort.get(addID));
/* 428 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setPosY(buttonY);
/* 429 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 431 */         mElementsToSort.remove(addID);
/*     */       } 
/*     */     } 
/*     */     
/* 435 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 436 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 437 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 441 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 443 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, Math.max(buttonY, menuHeight))));
/*     */     
/* 445 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText("", Game.getProvince(iProvinceID).getProvinceName(), false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 448 */             return InGame_ProvinceBonuses.lTime;
/*     */           }
/*     */         }InGame_ProvinceInfo.menuW + CFG.PADDING * 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 455 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 456 */       iTranslateY = iTranslateY + CFG.BUTTON_HEIGHT * 2 / 5 - (int)((CFG.BUTTON_HEIGHT * 2 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 459 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 460 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 461 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 463 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 468 */     super.updateLanguage();
/*     */     
/* 470 */     getTitle().setText(Game.lang.get("ProvinceBonuses"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 475 */     super.setVisible(visible);
/* 476 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 481 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceBonuses.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */