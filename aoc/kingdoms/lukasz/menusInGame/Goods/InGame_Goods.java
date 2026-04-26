/*     */ package aoc.kingdoms.lukasz.menusInGame.Goods;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon3;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_LargestProducer;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_Goods
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*  41 */   public static long lTime2 = 0L;
/*     */   
/*  43 */   public static int iCivID = 0;
/*     */   
/*  45 */   public static int sortBy = 0;
/*     */   public static boolean inGoods = true;
/*     */   
/*     */   public static class BonusText {
/*     */     public String bonusText;
/*     */     public String bonusText2;
/*     */     public int bonusIMGID;
/*     */     
/*     */     public BonusText(String bonusText, String bonusText2, int bonusIMGID) {
/*  54 */       this.bonusText = bonusText;
/*  55 */       this.bonusText2 = bonusText2;
/*  56 */       this.bonusIMGID = bonusIMGID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean inGoodsView = false;
/*     */   
/*     */   public static BonusText getBonusText(int iResID) {
/*  63 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MonthlyIncome != 0.0F) {
/*  64 */       return new BonusText(Game.lang
/*  65 */           .get("MonthlyIncome") + ": ", "+" + 
/*  66 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MonthlyIncome, 100), Images.gold);
/*     */     }
/*     */     
/*  69 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).TaxEfficiency != 0.0F) {
/*  70 */       return new BonusText(Game.lang
/*  71 */           .get("TaxEfficiency") + ": ", "+" + 
/*  72 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).TaxEfficiency, 100) + "%", Images.tax);
/*     */     }
/*     */     
/*  75 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).IncomeProduction != 0.0F) {
/*  76 */       return new BonusText(Game.lang
/*  77 */           .get("IncomeProduction") + ": ", "+" + 
/*  78 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).IncomeProduction, 100) + "%", Images.gold);
/*     */     }
/*     */     
/*  81 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ProductionEfficiency != 0.0F) {
/*  82 */       return new BonusText(Game.lang
/*  83 */           .get("ProductionEfficiency") + ": ", "+" + 
/*  84 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ProductionEfficiency, 100) + "%", Images.goods);
/*     */     }
/*     */     
/*  87 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ProvinceMaintenance != 0.0F) {
/*  88 */       return new BonusText(Game.lang
/*  89 */           .get("ProvinceMaintenance") + ": ", "" + 
/*  90 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ProvinceMaintenance, 100) + "%", Images.gold);
/*     */     }
/*     */     
/*  93 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).GrowthRate != 0.0F) {
/*  94 */       return new BonusText(Game.lang
/*  95 */           .get("GrowthRate") + ": ", "+" + 
/*  96 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).GrowthRate, 100) + "%", Images.populationGrowth);
/*     */     }
/*     */     
/*  99 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MonthlyLegacy != 0.0F) {
/* 100 */       return new BonusText(Game.lang
/* 101 */           .get("MonthlyLegacy") + ": ", "+" + 
/* 102 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MonthlyLegacy, 100), Images.legacy);
/*     */     }
/*     */     
/* 105 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MaxManpower != 0.0F) {
/* 106 */       return new BonusText(Game.lang
/* 107 */           .get("MaximumManpower") + ": ", "+" + 
/* 108 */           (int)((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MaxManpower, Game_Calendar.IMG_MANPOWER_UP);
/*     */     }
/*     */     
/* 111 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ManpowerRecoverySpeed != 0.0F) {
/* 112 */       return new BonusText(Game.lang
/* 113 */           .get("ManpowerRecoverySpeed") + ": ", (
/* 114 */           (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ManpowerRecoverySpeed > 0.0F) ? "+" : "") + CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ManpowerRecoverySpeed * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME);
/*     */     }
/*     */     
/* 117 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ArmyMaintenance != 0.0F) {
/* 118 */       return new BonusText(Game.lang
/* 119 */           .get("ArmyMaintenance") + ": ", "" + 
/* 120 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ArmyMaintenance, 100) + "%", Images.armyMaintenance);
/*     */     }
/*     */     
/* 123 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RecruitmentTime != 0.0F) {
/* 124 */       return new BonusText(Game.lang
/* 125 */           .get("RecruitmentTime") + ": ", "" + 
/* 126 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME);
/*     */     }
/*     */     
/* 129 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RecruitArmyCost != 0.0F) {
/* 130 */       return new BonusText(Game.lang
/* 131 */           .get("ArmyRecruitmentCost") + ": ", "" + 
/* 132 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RecruitArmyCost, 100) + "%", Images.gold);
/*     */     }
/*     */     
/* 135 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RecruitArmyFirstLineCost != 0.0F) {
/* 136 */       return new BonusText(Game.lang
/* 137 */           .get("FirstLineArmyRecruitmentCost") + ": ", "" + 
/* 138 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RecruitArmyFirstLineCost, 100) + "%", Images.gold);
/*     */     }
/*     */     
/* 141 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RecruitArmySecondLineCost != 0.0F) {
/* 142 */       return new BonusText(Game.lang
/* 143 */           .get("SecondLineArmyRecruitmentCost") + ": ", "" + 
/* 144 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RecruitArmySecondLineCost, 100) + "%", Images.gold);
/*     */     }
/*     */     
/* 147 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ResearchPoints != 0.0F) {
/* 148 */       return new BonusText(Game.lang
/* 149 */           .get("ResearchPerMonth") + ": ", "+" + 
/* 150 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ResearchPoints, 100), Game_Calendar.IMG_TECHNOLOGY);
/*     */     }
/*     */     
/* 153 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).TechnologyCost != 0.0F) {
/* 154 */       return new BonusText(Game.lang
/* 155 */           .get("TechnologyCost") + ": ", "" + 
/* 156 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).TechnologyCost, 100) + "%", Game_Calendar.IMG_TECHNOLOGY);
/*     */     }
/*     */     
/* 159 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ConstructionCost != 0.0F) {
/* 160 */       return new BonusText(Game.lang
/* 161 */           .get("ConstructionCost") + ": ", "" + 
/* 162 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ConstructionCost * 100.0F, 100) + "%", Images.construction);
/*     */     }
/*     */     
/* 165 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).AdministrationBuildingsCost != 0.0F) {
/* 166 */       return new BonusText(Game.lang
/* 167 */           .get("AdministrationBuildingsCost") + ": ", "" + 
/* 168 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction);
/*     */     }
/*     */     
/* 171 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MilitaryBuildingsCost != 0.0F) {
/* 172 */       return new BonusText(Game.lang
/* 173 */           .get("MilitaryBuildingsCost") + ": ", "" + 
/* 174 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction);
/*     */     }
/*     */     
/* 177 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).EconomyBuildingsCost != 0.0F) {
/* 178 */       return new BonusText(Game.lang
/* 179 */           .get("EconomyBuildingsCost") + ": ", "" + 
/* 180 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction);
/*     */     }
/*     */     
/* 183 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ConstructionTime != 0.0F) {
/* 184 */       return new BonusText(Game.lang
/* 185 */           .get("ConstructionTime") + ": ", "" + 
/* 186 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ConstructionTime * 100.0F, 100) + "%", Images.buildTime);
/*     */     }
/*     */     
/* 189 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).InvestInEconomyCost != 0.0F) {
/* 190 */       return new BonusText(Game.lang
/* 191 */           .get("InvestInEconomyCost") + ": ", "" + 
/* 192 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP);
/*     */     }
/*     */     
/* 195 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).IncreaseManpowerCost != 0.0F) {
/* 196 */       return new BonusText(Game.lang
/* 197 */           .get("IncreaseManpowerCost") + ": ", "" + 
/* 198 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP);
/*     */     }
/*     */     
/* 201 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).GeneralAttack != 0) {
/* 202 */       return new BonusText(Game.lang
/* 203 */           .get("GeneralsAttack") + ": ", "+" + ((ResourcesManager.Resources)ResourcesManager.lResources
/* 204 */           .get(iResID)).GeneralAttack, Images.attack);
/*     */     }
/*     */     
/* 207 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).GeneralDefense != 0) {
/* 208 */       return new BonusText(Game.lang
/* 209 */           .get("GeneralsDefense") + ": ", "+" + ((ResourcesManager.Resources)ResourcesManager.lResources
/* 210 */           .get(iResID)).GeneralDefense, Images.defense);
/*     */     }
/*     */     
/* 213 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).UnitsAttack != 0) {
/* 214 */       return new BonusText(Game.lang
/* 215 */           .get("UnitsAttack") + ": ", "+" + ((ResourcesManager.Resources)ResourcesManager.lResources
/* 216 */           .get(iResID)).UnitsAttack, Images.attack);
/*     */     }
/*     */     
/* 219 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).UnitsDefense != 0) {
/* 220 */       return new BonusText(Game.lang
/* 221 */           .get("UnitsDefense") + ": ", "+" + ((ResourcesManager.Resources)ResourcesManager.lResources
/* 222 */           .get(iResID)).UnitsDefense, Images.defense);
/*     */     }
/*     */     
/* 225 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MaxMorale != 0.0F) {
/* 226 */       return new BonusText(Game.lang
/* 227 */           .get("Morale") + ": ", "+" + 
/* 228 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).MaxMorale * 100.0F, 100) + "%", Images.morale);
/*     */     }
/*     */     
/* 231 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ArmyMovementSpeed != 0.0F) {
/* 232 */       return new BonusText(Game.lang
/* 233 */           .get("ArmyMovementSpeed") + ": ", "+" + 
/* 234 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ArmyMovementSpeed, 100) + "%", Images.movementSpeed);
/*     */     }
/*     */     
/* 237 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).SiegeEffectiveness != 0.0F) {
/* 238 */       return new BonusText(Game.lang
/* 239 */           .get("SiegeEffectiveness") + ": ", "+" + 
/* 240 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).SiegeEffectiveness * 100.0F, 100) + "%", Images.siege);
/*     */     }
/*     */     
/* 243 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ImproveRelationsModifier != 0.0F) {
/* 244 */       return new BonusText(Game.lang
/* 245 */           .get("ImproveRelationsModifier") + ": ", "+" + 
/* 246 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).ImproveRelationsModifier, 100) + "%", Images.relations);
/*     */     }
/*     */     
/* 249 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).IncomeFromVassals != 0.0F) {
/* 250 */       return new BonusText(Game.lang
/* 251 */           .get("IncomeFromVassals") + ": ", "+" + 
/* 252 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).IncomeFromVassals * 100.0F, 100) + "%", Images.vassal);
/*     */     }
/*     */     
/* 255 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).LoanInterest != 0.0F) {
/* 256 */       return new BonusText(Game.lang
/* 257 */           .get("LoanInterest") + ": ", "" + 
/* 258 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).LoanInterest, 100) + "%", Images.loan);
/*     */     }
/*     */     
/* 261 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).AggressiveExpansion != 0.0F) {
/* 262 */       return new BonusText(Game.lang
/* 263 */           .get("AggressiveExpansion") + ": ", "" + 
/* 264 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).AggressiveExpansion, 100) + "%", Images.war);
/*     */     }
/*     */     
/* 267 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RevolutionaryRisk != 0.0F) {
/* 268 */       return new BonusText(Game.lang
/* 269 */           .get("RevolutionaryRisk") + ": ", "" + 
/* 270 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RevolutionaryRisk, 100) + "%", Images.revolutionRisk);
/*     */     }
/*     */     
/* 273 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).CoreCost != 0.0F) {
/* 274 */       return new BonusText(Game.lang
/* 275 */           .get("CoreConstruction") + ": ", "" + 
/* 276 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).CoreCost, 100) + "%", Images.core);
/*     */     }
/*     */     
/* 279 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RegimentsLimit != 0) {
/* 280 */       return new BonusText(Game.lang
/* 281 */           .get("RegimentsLimit") + ": ", "+" + 
/* 282 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).RegimentsLimit, 1), Images.regimentsLimit);
/*     */     }
/*     */     
/* 285 */     if (((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).BattleWidth != 0) {
/* 286 */       return new BonusText(Game.lang
/* 287 */           .get("BattleWidth") + ": ", "+" + 
/* 288 */           CFG.getPrecision2(((ResourcesManager.Resources)ResourcesManager.lResources.get(iResID)).BattleWidth, 1), Images.battleWidth);
/*     */     }
/*     */ 
/*     */     
/* 292 */     return new BonusText(Game.lang.get("None"), "", Images.x);
/*     */   }
/*     */   
/*     */   public InGame_Goods() {
/* 296 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/* 298 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/* 300 */     int menuWidth = ImageManager.getImage(Images.title928).getWidth();
/*     */     
/* 302 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*     */     
/* 304 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/* 306 */     int buttonYPadding = CFG.PADDING * 2;
/* 307 */     int buttonY = 0;
/*     */     
/* 309 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 311 */     int buttonResW = (int)(CFG.BUTTON_WIDTH * 1.25F);
/* 312 */     int buttonResH = ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */     
/* 314 */     int elementWidth = menuWidth - paddingLeft * 2 - buttonResW - ImageManager.getImage(Images.flagOverDefault).getWidth() - CFG.PADDING * 4;
/*     */     
/* 316 */     inGoods = true;
/* 317 */     inGoodsView = true;
/*     */     
/* 319 */     menuElements.add(new Text_TitleBlueSort((sortBy == 0), false, Game.lang.get("Name"), -1, buttonX, buttonY, buttonResW + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 325 */             if (InGame_Goods.sortBy != 0) {
/* 326 */               InGame_Goods.sortBy = 0;
/* 327 */               Game.menuManager.rebuildInGame_Goods();
/* 328 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 329 */               InGame_Goods.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 335 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 336 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 338 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 339 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 340 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.goods, CFG.PADDING, 0));
/* 341 */             nElements.add(new MenuElement_HoverElement(nData));
/* 342 */             nData.clear();
/*     */             
/* 344 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 347 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 349 */     menuElements.add(new Text_TitleBlueSort((sortBy == 1), false, Game.lang.get("Bonus"), -1, buttonX, buttonY, (int)(elementWidth * 0.65F), CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 355 */             if (InGame_Goods.sortBy != 1) {
/* 356 */               InGame_Goods.sortBy = 1;
/* 357 */               Game.menuManager.rebuildInGame_Goods();
/* 358 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 359 */               InGame_Goods.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 365 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 366 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 368 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 369 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Bonus"), Colors.HOVER_GOLD));
/* 370 */             nElements.add(new MenuElement_HoverElement(nData));
/* 371 */             nData.clear();
/*     */             
/* 373 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 376 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 378 */     menuElements.add(new Text_TitleBlueSort((sortBy == 2), false, Game.lang.get("LargestProducer"), -1, buttonX, buttonY, menuWidth - buttonX - Images.boxTitleBORDERWIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 384 */             if (InGame_Goods.sortBy != 2) {
/* 385 */               InGame_Goods.sortBy = 2;
/* 386 */               Game.menuManager.rebuildInGame_Goods();
/* 387 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 388 */               InGame_Goods.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 394 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 395 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 397 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 398 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Civilization"), Colors.HOVER_GOLD));
/* 399 */             nElements.add(new MenuElement_HoverElement(nData));
/* 400 */             nData.clear();
/*     */             
/* 402 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 407 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 408 */     buttonX = paddingLeft;
/*     */     
/* 410 */     List<Integer> listRes = new ArrayList<>();
/* 411 */     List<String> tBonus = new ArrayList<>();
/*     */     int i;
/* 413 */     for (i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 414 */       if (((Integer)ResourcesManager.worldResourcesProduced.get(i)).intValue() > 0) {
/* 415 */         listRes.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */     
/* 419 */     if (sortBy == 1) {
/* 420 */       int j; for (i = 0, j = listRes.size(); i < j; i++) {
/* 421 */         tBonus.add((getBonusText(((Integer)listRes.get(i)).intValue())).bonusText);
/*     */       }
/*     */     } 
/*     */     
/* 425 */     while (listRes.size() > 0) {
/* 426 */       int toAddID = 0;
/*     */       
/* 428 */       if (sortBy == 0) {
/* 429 */         for (int o = 1; o < listRes.size(); o++) {
/* 430 */           if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(((Integer)listRes.get(toAddID)).intValue()), ResourcesManager.getResourceName(((Integer)listRes.get(o)).intValue()))) {
/* 431 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 435 */       } else if (sortBy == 1) {
/* 436 */         for (int o = 1; o < listRes.size(); o++) {
/* 437 */           if (CFG.compareAlphabetic_TwoString(tBonus.get(toAddID), tBonus.get(o))) {
/* 438 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 443 */         for (int o = 1; o < listRes.size(); o++) {
/* 444 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)ResourcesManager.worldResources_LargestProducer.get(((Integer)listRes.get(toAddID)).intValue())).intValue()).getCivName(), Game.getCiv(((Integer)ResourcesManager.worldResources_LargestProducer.get(((Integer)listRes.get(o)).intValue())).intValue()).getCivName())) {
/* 445 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 450 */       menuElements.add(new TextIcon_Resource(ResourcesManager.getResourceName(((Integer)listRes.get(toAddID)).intValue()), ((Integer)listRes.get(toAddID)).intValue(), buttonX, buttonY, buttonResW, buttonResH)
/*     */           {
/*     */             public void actionElement() {
/* 453 */               InGame_Goods_Provinces.RESOURCE_ID = getCurrent();
/* 454 */               InGame_Goods_Provinces.lTime = 0L;
/* 455 */               InGame_Goods.lTime = 0L;
/* 456 */               Game.menuManager.rebuildInGame_Goods_Provinces();
/*     */             }
/*     */           });
/* 459 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */       
/* 462 */       BonusText nBonus = getBonusText(((Integer)listRes.get(toAddID)).intValue());
/*     */       
/* 464 */       menuElements.add(new TextIcon3(nBonus.bonusText, nBonus.bonusText2, nBonus.bonusIMGID, buttonX, buttonY, (int)(elementWidth * 0.65F), buttonResH));
/* 465 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 467 */       menuElements.add(new Text_StaticBG_LargestProducer("" + CFG.getPrecision2(((Integer)ResourcesManager.worldResources_LargestProducer_Amount.get(((Integer)listRes.get(toAddID)).intValue())).intValue() / 100.0F, 10) + " / " + CFG.getPrecision2(((Integer)ResourcesManager.worldResourcesProduced.get(((Integer)listRes.get(toAddID)).intValue())).intValue() / 100.0F, 10), ((Integer)listRes
/* 468 */             .get(toAddID)).intValue(), CFG.FONT_REGULAR, -1, buttonX, buttonY, (int)(elementWidth * 0.25F), buttonResH)
/*     */           {
/*     */             
/*     */             public void actionElement()
/*     */             {
/* 473 */               InGame_Goods_LargestProducers.RESOURCE_ID = getCurrent();
/* 474 */               InGame_Goods_LargestProducers.lTime = 0L;
/* 475 */               InGame_Goods.lTime = 0L;
/* 476 */               Game.menuManager.rebuildInGame_Goods_LargestProducers();
/*     */             }
/*     */           });
/* 479 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 481 */       menuElements.add(new Text_StaticBG_LargestProducer("" + CFG.getPrecision2((float)Math.min(100.0D, Math.floor((((Integer)ResourcesManager.worldResources_LargestProducer_Amount.get(((Integer)listRes.get(toAddID)).intValue())).intValue() / ((Integer)ResourcesManager.worldResourcesProduced.get(((Integer)listRes.get(toAddID)).intValue())).intValue() * 100.0F))), 10) + "%", ((Integer)listRes
/* 482 */             .get(toAddID)).intValue(), CFG.FONT_BOLD, -1, buttonX, buttonY, (int)(elementWidth * 0.1F), buttonResH)
/*     */           {
/*     */             
/*     */             public void actionElement()
/*     */             {
/* 487 */               InGame_Goods_LargestProducers.RESOURCE_ID = getCurrent();
/* 488 */               InGame_Goods_LargestProducers.lTime = 0L;
/* 489 */               InGame_Goods.lTime = 0L;
/* 490 */               Game.menuManager.rebuildInGame_Goods_LargestProducers();
/*     */             }
/*     */           });
/* 493 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 495 */       menuElements.add(new ButtonFlag2(((Integer)ResourcesManager.worldResources_LargestProducer.get(((Integer)listRes.get(toAddID)).intValue())).intValue(), buttonX, buttonY, true)
/*     */           {
/*     */             public void actionElement() {
/* 498 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/* 499 */                 if (!Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getDrawProvince()) {
/* 500 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                 }
/*     */                 
/* 503 */                 Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 504 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 
/* 506 */                 Game.menuManager.setVisibleInGame_Goods(false);
/*     */                 
/* 508 */                 Game.menuManager.rebuildInGame_Civ();
/*     */               } 
/*     */             }
/*     */           });
/* 512 */       menuElements.add(new Text_StaticBG(Game.getCiv(((Integer)ResourcesManager.worldResources_LargestProducer.get(((Integer)listRes.get(toAddID)).intValue())).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY + ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.PADDING, ImageManager.getImage(Images.flagOverDefault).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/*     */       
/* 514 */       buttonY += buttonResH + buttonYPadding;
/* 515 */       buttonX = paddingLeft;
/*     */ 
/*     */       
/* 518 */       listRes.remove(toAddID);
/*     */       
/* 520 */       if (sortBy == 1) {
/* 521 */         tBonus.remove(toAddID);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 527 */     buttonY = 0;
/*     */     int iSize;
/* 529 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 530 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 531 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 535 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 537 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY + CFG.PADDING, menuHeight)));
/*     */     
/* 539 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText("", Game.lang.get("Year") + ": " + Game_Calendar.currentYear, false, false, Images.title928)
/*     */         {
/*     */           public long getTime() {
/* 542 */             return InGame_Goods.lTime2;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 546 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 551 */     float fA = 1.0F;
/* 552 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 553 */       fA = (float)(CFG.currentTimeMillis - lTime) / 60.0F;
/*     */     }
/*     */     
/* 556 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.2F * fA));
/*     */     
/* 558 */     Images.pix.draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 562 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.65F * fA));
/*     */     
/* 564 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 568 */     oSB.setColor(Color.WHITE);
/*     */     
/* 570 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 571 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)((CFG.BUTTON_HEIGHT * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 574 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 575 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop928, Images.insideBot928);
/*     */     
/* 577 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 578 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 579 */     oSB.setColor(Color.WHITE);
/*     */     
/* 581 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 586 */     super.updateLanguage();
/*     */     
/* 588 */     getTitle().setText(Game.lang.get("LargestGoodsProducers"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 593 */     super.setVisible(visible);
/* 594 */     lTime = CFG.currentTimeMillis;
/* 595 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 600 */     super.onHovered();
/* 601 */     Game.menuManager.setOrderOfMenu_InGameGoods();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 606 */     super.actionCloseMenu();
/* 607 */     Game.menuManager.setVisibleInGame_Goods(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Goods\InGame_Goods.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */