/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationAdvisorsPool;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonAdvisor;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonAdvisorGeneral;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Right;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Ruler;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_AdvisorRecruit
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  38 */   private long lTime = 0L;
/*     */   
/*  40 */   public static int iActiveAdvisorTypeID = 0;
/*     */   
/*     */   public InGame_AdvisorRecruit() {
/*  43 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  45 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  46 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  48 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  50 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  51 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  53 */     int buttonYPadding = CFG.PADDING * 2;
/*  54 */     int buttonY = buttonYPadding;
/*  55 */     int buttonX = paddingLeft;
/*     */     
/*  57 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*     */     
/*  59 */     if (iActiveAdvisorTypeID < 3 || iActiveAdvisorTypeID == 4) {
/*  60 */       getAdvisorPool().updatePoolOfAdvisors(Game.player.iCivID);
/*     */     } else {
/*     */       
/*  63 */       Game.player.civAdvisorsPool_Military.updatePoolOfAdvisors(Game.player.iCivID);
/*     */     } 
/*     */     
/*  66 */     for (int i = 0, iSize = (getAdvisorPool()).lAdvisors.size(); i < iSize; i++) {
/*  67 */       if (iActiveAdvisorTypeID < 3 || iActiveAdvisorTypeID == 4) {
/*  68 */         menuElements.add(new ButtonAdvisor(buttonX, buttonY, ((Advisor)(getAdvisorPool()).lAdvisors.get(i)).sName, ((Advisor)(getAdvisorPool()).lAdvisors.get(i)).imageID, Game.player.iCivID, i, iActiveAdvisorTypeID, ((Advisor)(getAdvisorPool()).lAdvisors.get(i)).sIMG)
/*     */             {
/*     */               public void actionElement() {
/*  71 */                 if ((Game.getCiv(Game.player.iCivID)).fGold < AdvisorManager.getRecruitGoldCost(Game.player.iCivID)) {
/*  72 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(AdvisorManager.getRecruitGoldCost(Game.player.iCivID), 100), Images.gold);
/*     */                 }
/*  74 */                 else if ((Game.getCiv(Game.player.iCivID)).fLegacy < AdvisorManager.getRecruitCostLegacy(Game.player.iCivID)) {
/*  75 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(AdvisorManager.getRecruitCostLegacy(Game.player.iCivID), 100), Images.legacy);
/*     */                 } else {
/*     */                   
/*  78 */                   String tName = ((Advisor)(InGame_AdvisorRecruit.this.getAdvisorPool()).lAdvisors.get(getCurrent())).sName;
/*     */                   
/*  80 */                   if (InGame_AdvisorRecruit.this.getAdvisorPool().recruitAdvisorID(Game.player.iCivID, getCurrent())) {
/*  81 */                     InGame_Info.iCivID = Game.player.iCivID;
/*  82 */                     InGame_Info.iCivID2 = 0;
/*     */                     
/*  84 */                     Game.menuManager.rebuildInGame_Info(AdvisorManager.getAdvisorGroupName((InGame_AdvisorRecruit.this.getAdvisorPool()).iAdvisorType), Game.lang.get("Hired") + ": " + tName);
/*  85 */                     InGame_Info.imgID = (InGame_AdvisorRecruit.iActiveAdvisorTypeID == 3) ? Images.infoGeneral : Images.infoCrown;
/*     */                     
/*  87 */                     Game.getCiv(Game.player.iCivID).updateResearchPerMonth();
/*  88 */                     Game.getCiv(Game.player.iCivID).updateLegacyPerMonth();
/*  89 */                     Game.getCiv(Game.player.iCivID).updateManpowerPerMonth();
/*     */                   } 
/*     */                   
/*  92 */                   Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*     */                   
/*  94 */                   if (Game.menuManager.getVisibleInGame_Court()) {
/*  95 */                     Game.menuManager.rebuildInGame_CourtSavePos();
/*  96 */                     Game.menuManager.setVisibleInGame_Court(true);
/*  97 */                     InGame_Court.lTime = 0L;
/*     */                   } 
/*     */                   
/* 100 */                   if (Game.menuManager.getVisibleInGame_CivBonuses()) {
/* 101 */                     Game.menuManager.rebuildInGame_CivBonuses();
/* 102 */                     Game.menuManager.setVisibleInGame_CivBonuses(true);
/* 103 */                     InGame_CivBonuses.lTime = 0L;
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */             });
/*     */       } else {
/*     */         
/* 110 */         menuElements.add(new ButtonAdvisorGeneral(buttonX, buttonY, ((Advisor)(getAdvisorPool()).lAdvisors.get(i)).sName, ((Advisor)(getAdvisorPool()).lAdvisors.get(i)).imageID, Game.player.iCivID, i, ((Advisor)(getAdvisorPool()).lAdvisors.get(i)).sIMG)
/*     */             {
/*     */               public void actionElement() {
/* 113 */                 if ((Game.getCiv(Game.player.iCivID)).fGold < AdvisorManager.getRecruitGoldCost(Game.player.iCivID)) {
/* 114 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(AdvisorManager.getRecruitGoldCost(Game.player.iCivID), 100), Images.gold);
/*     */                 }
/* 116 */                 else if ((Game.getCiv(Game.player.iCivID)).fLegacy < AdvisorManager.getRecruitCostLegacy(Game.player.iCivID)) {
/* 117 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(AdvisorManager.getRecruitCostLegacy(Game.player.iCivID), 100), Images.legacy);
/*     */                 } else {
/*     */                   
/* 120 */                   String tName = ((Advisor)(InGame_AdvisorRecruit.this.getAdvisorPool()).lAdvisors.get(getCurrent())).sName;
/*     */                   
/* 122 */                   if (InGame_AdvisorRecruit.this.getAdvisorPool().recruitAdvisorID(Game.player.iCivID, getCurrent())) {
/* 123 */                     InGame_Info.iCivID = Game.player.iCivID;
/* 124 */                     InGame_Info.iCivID2 = 0;
/*     */                     
/* 126 */                     Game.menuManager.rebuildInGame_Info(AdvisorManager.getAdvisorGroupName((InGame_AdvisorRecruit.this.getAdvisorPool()).iAdvisorType), Game.lang.get("Hired") + ": " + tName);
/* 127 */                     InGame_Info.imgID = (InGame_AdvisorRecruit.iActiveAdvisorTypeID == 3) ? Images.infoGeneral : Images.infoCrown;
/*     */                   } 
/*     */                   
/* 130 */                   Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*     */                   
/* 132 */                   if (Game.menuManager.getVisibleInGame_Court()) {
/* 133 */                     Game.menuManager.rebuildInGame_CourtSavePos();
/* 134 */                     Game.menuManager.setVisibleInGame_Court(true);
/* 135 */                     InGame_Court.lTime = 0L;
/*     */                   } 
/*     */                   
/* 138 */                   if (Game.menuManager.getVisibleInGame_CivBonuses()) {
/* 139 */                     Game.menuManager.rebuildInGame_CivBonuses();
/* 140 */                     Game.menuManager.setVisibleInGame_CivBonuses(true);
/* 141 */                     InGame_CivBonuses.lTime = 0L;
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/* 148 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 150 */       int statsY = 0;
/* 151 */       int statW = menuWidth - buttonX - paddingLeft;
/* 152 */       int statH = (ButtonAdvisor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */       
/* 154 */       menuElements.add(new Text_StaticBG_Ruler(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).sName, Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - ((Advisor)(getAdvisorPool()).lAdvisors.get(i)).iYearOfBirth)), buttonX, buttonY, statW, statH) {
/*     */             protected Color getColor(boolean isActive) {
/* 156 */               return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */             }
/*     */           });
/* 159 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/* 162 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).TaxEfficiency != 0.0F) {
/* 163 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 164 */               .get("TaxEfficiency") + "", "+" + 
/* 165 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).TaxEfficiency, 100) + "%", Images.tax, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 168 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 171 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ProvinceMaintenance != 0.0F) {
/* 172 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 173 */               .get("ProvinceMaintenance") + "", "" + 
/* 174 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ProvinceMaintenance, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 177 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 180 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).GrowthRate != 0.0F) {
/* 181 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 182 */               .get("GrowthRate") + "", "+" + 
/* 183 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).GrowthRate, 100), Images.populationGrowth, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 186 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 189 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ConstructionCost != 0.0F) {
/* 190 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 191 */               .get("ConstructionCost") + "", "" + 
/* 192 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ConstructionCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 195 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 198 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).AdministrationBuildingsCost != 0.0F) {
/* 199 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 200 */               .get("AdministrationBuildingsCost") + "", "" + 
/* 201 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 204 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 207 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).EconomyBuildingsCost != 0.0F) {
/* 208 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 209 */               .get("EconomyBuildingsCost") + "", "" + 
/* 210 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 213 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 216 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).MilitaryBuildingsCost != 0.0F) {
/* 217 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 218 */               .get("MilitaryBuildingsCost") + "", "" + 
/* 219 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 222 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */ 
/*     */       
/* 226 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).InvestInEconomyCost != 0.0F) {
/* 227 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 228 */               .get("InvestInEconomyCost") + "", "" + 
/* 229 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 232 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 235 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).IncreaseTaxEfficiencyCost != 0.0F) {
/* 236 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 237 */               .get("IncreaseTaxEfficiencyCost") + "", "" + 
/* 238 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 241 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 244 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).IncreaseGrowthRateCost != 0.0F) {
/* 245 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 246 */               .get("IncreaseGrowthRateCost") + "", "" + 
/* 247 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 250 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 253 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).DevelopInfrastructureCost != 0.0F) {
/* 254 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 255 */               .get("DevelopInfrastructureCost") + "", "" + 
/* 256 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 259 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 262 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ProductionEfficiency != 0.0F) {
/* 263 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 264 */               .get("ProductionEfficiency") + "", "+" + 
/* 265 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ProductionEfficiency, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 268 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 271 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).Research != 0.0F) {
/* 272 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 273 */               .get("ResearchPerMonth") + "", "+" + 
/* 274 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).Research, 100), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 277 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 280 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).MonthlyLegacy != 0.0F) {
/* 281 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 282 */               .get("MonthlyLegacy") + "", "+" + 
/* 283 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).MonthlyLegacy, 100), Images.legacy, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 286 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 289 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).GeneralAttack != 0.0F) {
/* 290 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 291 */               .get("GeneralsAttack") + "", "+" + 
/* 292 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).GeneralAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 295 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 298 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).GeneralDefense != 0.0F) {
/* 299 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 300 */               .get("GeneralsDefense") + "", "+" + 
/* 301 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).GeneralDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 304 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 307 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ArmyMaintenance != 0.0F) {
/* 308 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 309 */               .get("ArmyMaintenance") + "", "" + 
/* 310 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ArmyMaintenance, 100) + "%", Images.armyMaintenance, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 313 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 316 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).RecruitArmyCost != 0.0F) {
/* 317 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 318 */               .get("ArmyRecruitmentCost") + "", "" + 
/* 319 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).RecruitArmyCost, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 322 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 328 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ConstructionTime != 0.0F) {
/* 329 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 330 */               .get("ConstructionTime") + "", "" + 
/* 331 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ConstructionTime * 100.0F, 100) + "%", Images.buildTime, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 334 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 337 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).IncreaseManpowerCost != 0.0F) {
/* 338 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 339 */               .get("IncreaseManpowerCost") + "", "" + 
/* 340 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 343 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 346 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).RecruitmentTime != 0.0F) {
/* 347 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 348 */               .get("RecruitmentTime") + "", "" + 
/* 349 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 352 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 355 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).LoanInterest != 0.0F) {
/* 356 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 357 */               .get("LoanInterest") + "", "" + 
/* 358 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).LoanInterest, 100) + "%", Images.loan, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 361 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 364 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).CoreCost != 0.0F) {
/* 365 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 366 */               .get("CoreConstruction") + "", "" + 
/* 367 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).CoreCost, 100) + "%", Images.core, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 370 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 373 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ReligionCost != 0.0F) {
/* 374 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 375 */               .get("ReligionConversionCost") + "", "" + 
/* 376 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ReligionCost, 100) + "%", Images.religion, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 379 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 382 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).IncomeProduction != 0.0F) {
/* 383 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 384 */               .get("IncomeProduction") + "", "+" + 
/* 385 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).IncomeProduction, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 388 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 391 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).MaxManpower != 0.0F) {
/* 392 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 393 */               .get("MaximumManpower") + "", "+" + 
/* 394 */               (int)((Advisor)(getAdvisorPool()).lAdvisors.get(i)).MaxManpower, Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 397 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 400 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).UnitsAttack != 0.0F) {
/* 401 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 402 */               .get("UnitsAttack") + "", "+" + 
/* 403 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).UnitsAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 406 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 409 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).UnitsDefense != 0.0F) {
/* 410 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 411 */               .get("UnitsDefense") + "", "+" + 
/* 412 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).UnitsDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 415 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 418 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).RegimentsLimit != 0) {
/* 419 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 420 */               .get("RegimentsLimit") + "", "+" + 
/* 421 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).RegimentsLimit, 1), Images.regimentsLimit, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 424 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 427 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ImproveRelationsModifier != 0.0F) {
/* 428 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 429 */               .get("ImproveRelationsModifier") + "", "+" + 
/* 430 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ImproveRelationsModifier, 100) + "%", Images.relations, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 433 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 436 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ArmyMovementSpeed != 0.0F) {
/* 437 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 438 */               .get("ArmyMovementSpeed") + "", "+" + 
/* 439 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).ArmyMovementSpeed, 100) + "%", Images.movementSpeed, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 442 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 445 */       if (((Advisor)(getAdvisorPool()).lAdvisors.get(i)).SiegeEffectiveness != 0.0F) {
/* 446 */         menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 447 */               .get("SiegeEffectiveness") + "", "+" + 
/* 448 */               CFG.getPrecision2(((Advisor)(getAdvisorPool()).lAdvisors.get(i)).SiegeEffectiveness * 100.0F, 100) + "%", Images.siege, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*     */ 
/*     */         
/* 451 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 454 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonY - CFG.PADDING, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, ButtonAdvisor.getButtonHeight() + CFG.PADDING * 2));
/*     */       
/* 456 */       buttonY += ButtonAdvisor.getButtonHeight() + CFG.PADDING * 3;
/* 457 */       buttonX = paddingLeft;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 465 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/* 466 */     int costW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/* 468 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 469 */           AdvisorManager.getRecruitGoldCost(Game.player.iCivID), Images.gold, paddingLeft, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth));
/*     */ 
/*     */     
/* 472 */     menuElements.add(new TextBonus(Game.lang.get("LegacyPoints") + ": ", "" + 
/* 473 */           AdvisorManager.getRecruitCostLegacy(Game.player.iCivID), Images.legacy, paddingLeft + costW + CFG.PADDING, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth));
/*     */ 
/*     */ 
/*     */     
/* 477 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 479 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 481 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 483 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText("", AdvisorManager.getAdvisorGroupName(iActiveAdvisorTypeID), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 486 */             return InGame_AdvisorRecruit.this.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */   
/*     */   public CivilizationAdvisorsPool getAdvisorPool() {
/* 492 */     switch (iActiveAdvisorTypeID) {
/*     */       case 0:
/* 494 */         return Game.player.civAdvisorsPool_Administration;
/*     */       case 1:
/* 496 */         return Game.player.civAdvisorsPool_Economy;
/*     */       case 2:
/* 498 */         return Game.player.civAdvisorsPool_Technology;
/*     */     } 
/* 500 */     return Game.player.civAdvisorsPool_Military;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 508 */     if (this.lTime + 60L >= CFG.currentTimeMillis) {
/* 509 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 2 / 5 + (int)((CFG.BUTTON_HEIGHT * 2 / 5) * (float)(CFG.currentTimeMillis - this.lTime) / 60.0F);
/*     */     }
/*     */     
/* 512 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 513 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 514 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 520 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 525 */     super.updateLanguage();
/*     */     
/* 527 */     getTitle().setText(Game.lang.get("ChooseAnAdvisorToHire"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 532 */     super.setVisible(visible);
/* 533 */     this.lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_AdvisorRecruit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */