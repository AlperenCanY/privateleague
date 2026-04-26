/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Right_Color;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_CivBonuses
/*     */   extends Menu
/*     */ {
/*     */   public static int iCivID;
/*     */   protected static final int ANIMATION_TIME = 60;
/*  39 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_CivBonuses() {
/*  42 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  44 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  45 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  47 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  49 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  50 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  52 */     int buttonYPadding = CFG.PADDING;
/*  53 */     int buttonY = buttonYPadding;
/*     */     
/*  55 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2;
/*  56 */     int buttonH = CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*     */ 
/*     */ 
/*     */     
/*  60 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("CivilizationAdvantages") + ": " + (Game.getCiv(iCivID)).iAdvantagesSize, Images.advantages, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW, 0)
/*     */         {
/*     */           public void actionElement() {
/*  63 */             Game.menuManager.setVisibleInGame_CivBonuses(false);
/*  64 */             Game.menuManager.rebuildInGame_Civ_UnlockedAdvantages();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  69 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  70 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  72 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_CivBonuses.iCivID).getCivName() + ": " + Game.lang.get("CivilizationAdvantages"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  73 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/*  74 */             nElements.add(new MenuElement_HoverElement(nData));
/*  75 */             nData.clear();
/*     */             
/*  77 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*  80 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/*  84 */     List<MenuElement> mElementsToSort = new ArrayList<>();
/*     */     
/*  86 */     if ((Game.getCiv(iCivID)).canAccessSea) {
/*  87 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/*  88 */             .get("ArmyCanGoToSea"), "", Images.ship, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  93 */     if ((Game.getCiv(iCivID)).canColonize) {
/*  94 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/*  95 */             .get("ColonizationAllowed"), "", Images.population, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 100 */     if ((Game.getCiv(iCivID)).canBuildNuke) {
/* 101 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 102 */             .get("NuclearWeapons"), "", Images.nuke, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 107 */     if ((Game.getCiv(iCivID)).civBonuses.MonthlyIncome != 0.0F) {
/* 108 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 109 */             .get("MonthlyIncome") + "", (
/* 110 */             ((Game.getCiv(iCivID)).civBonuses.MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MonthlyIncome, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 114 */     if ((Game.getCiv(iCivID)).civBonuses.TaxEfficiency != 0.0F) {
/* 115 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 116 */             .get("TaxEfficiency") + "", (
/* 117 */             ((Game.getCiv(iCivID)).civBonuses.TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.TaxEfficiency, 100) + "%", Images.tax, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW)
/*     */           {
/*     */ 
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 123 */               return ((Game.getCiv(InGame_CivBonuses.iCivID)).civBonuses.TaxEfficiency > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*     */             }
/*     */           });
/*     */     }
/* 127 */     if ((Game.getCiv(iCivID)).civBonuses.IncomeTaxation != 0.0F) {
/* 128 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 129 */             .get("IncomeTaxation") + "", (
/* 130 */             ((Game.getCiv(iCivID)).civBonuses.IncomeTaxation > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.IncomeTaxation * 100.0F, 100) + "%", Images.tax, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 134 */     if ((Game.getCiv(iCivID)).civBonuses.IncomeEconomy != 0.0F) {
/* 135 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 136 */             .get("MonthlyIncomeEconomy") + "", (
/* 137 */             ((Game.getCiv(iCivID)).civBonuses.IncomeEconomy > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.IncomeEconomy * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 142 */     if ((Game.getCiv(iCivID)).civBonuses.IncomeProduction != 0.0F) {
/* 143 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 144 */             .get("IncomeProduction") + "", (
/* 145 */             ((Game.getCiv(iCivID)).civBonuses.IncomeProduction > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.IncomeProduction, 100) + "%", Images.goods, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 149 */     if ((Game.getCiv(iCivID)).civBonuses.ProductionEfficiency != 0.0F) {
/* 150 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 151 */             .get("ProductionEfficiency") + "", (
/* 152 */             ((Game.getCiv(iCivID)).civBonuses.ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ProductionEfficiency, 100) + "%", Images.goods, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 156 */     if ((Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance != 0.0F) {
/* 157 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 158 */             .get("ProvinceMaintenance") + "", "" + 
/* 159 */             CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance, 100) + "%", Images.provinces, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 163 */     if ((Game.getCiv(iCivID)).civBonuses.BuildingsMaintenanceCost != 0.0F) {
/* 164 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 165 */             .get("BuildingsMaintenanceCost") + "", "" + 
/* 166 */             CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.BuildingsMaintenanceCost * 100.0F, 100) + "%", Images.buildings, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 170 */     if ((Game.getCiv(iCivID)).civBonuses.MaintenanceCost != 0.0F) {
/* 171 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 172 */             .get("MaintenanceCost") + "", "" + 
/* 173 */             CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MaintenanceCost, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 177 */     if (Game.getCiv(iCivID).getInflation_Just() > 0.0F) {
/* 178 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 179 */             .get("Inflation") + "", "" + 
/* 180 */             CFG.getPrecision2(Game.getCiv(iCivID).getInflation_Just() * 100.0F, 100) + "%", Images.inflation, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 184 */     if ((Game.getCiv(iCivID)).civBonuses.GrowthRate != 0.0F) {
/* 185 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 186 */             .get("GrowthRate") + "", (
/* 187 */             ((Game.getCiv(iCivID)).civBonuses.GrowthRate > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.GrowthRate, 100) + "%", Images.populationGrowth, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 191 */     if ((Game.getCiv(iCivID)).civBonuses.MonthlyLegacy != 0.0F) {
/* 192 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 193 */             .get("MonthlyLegacy") + "", (
/* 194 */             ((Game.getCiv(iCivID)).civBonuses.MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MonthlyLegacy, 100), Images.legacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 198 */     if ((Game.getCiv(iCivID)).civBonuses.MonthlyLegacy_Percentage != 0.0F) {
/* 199 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 200 */             .get("MonthlyLegacy") + "", (
/* 201 */             ((Game.getCiv(iCivID)).civBonuses.MonthlyLegacy_Percentage > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MonthlyLegacy_Percentage * 100.0F, 100) + "%", Images.legacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 205 */     if ((Game.getCiv(iCivID)).civBonuses.MaxManpower != 0.0F) {
/* 206 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 207 */             .get("MaximumManpower") + "", (
/* 208 */             ((Game.getCiv(iCivID)).civBonuses.MaxManpower > 0.0F) ? "+" : "") + (int)(Game.getCiv(iCivID)).civBonuses.MaxManpower, Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 212 */     if ((Game.getCiv(iCivID)).civBonuses.MaxManpower_Percentage != 0.0F) {
/* 213 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 214 */             .get("MaximumManpower") + "", (
/* 215 */             ((Game.getCiv(iCivID)).civBonuses.MaxManpower_Percentage > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MaxManpower_Percentage * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 219 */     if ((Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed != 0.0F) {
/* 220 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 221 */             .get("ManpowerRecoverySpeed") + "", (
/* 222 */             ((Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 226 */     if ((Game.getCiv(iCivID)).civBonuses.ReinforcementSpeed != 0.0F) {
/* 227 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 228 */             .get("ReinforcementSpeed") + "", (
/* 229 */             ((Game.getCiv(iCivID)).civBonuses.ReinforcementSpeed > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ReinforcementSpeed * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 233 */     if ((Game.getCiv(iCivID)).civBonuses.ArmyMoraleRecovery != 0.0F) {
/* 234 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 235 */             .get("ArmyMoraleRecovery") + "", (
/* 236 */             ((Game.getCiv(iCivID)).civBonuses.ArmyMoraleRecovery > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ArmyMoraleRecovery * 100.0F, 100) + "%", Images.morale, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 240 */     if ((Game.getCiv(iCivID)).civBonuses.WarScoreCost != 0.0F) {
/* 241 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 242 */             .get("WarScoreCost") + "", (
/* 243 */             ((Game.getCiv(iCivID)).civBonuses.WarScoreCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.WarScoreCost * 100.0F, 100) + "%", Images.victoryPoints, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 247 */     if ((Game.getCiv(iCivID)).civBonuses.ArmyMaintenance != 0.0F) {
/* 248 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 249 */             .get("ArmyMaintenance") + "", (
/* 250 */             ((Game.getCiv(iCivID)).civBonuses.ArmyMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ArmyMaintenance, 100) + "%", Images.armyMaintenance, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 254 */     if ((Game.getCiv(iCivID)).civBonuses.RecruitmentTime != 0.0F) {
/* 255 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 256 */             .get("RecruitmentTime") + "", (
/* 257 */             ((Game.getCiv(iCivID)).civBonuses.RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 261 */     if ((Game.getCiv(iCivID)).civBonuses.RecruitArmyCost != 0.0F) {
/* 262 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 263 */             .get("ArmyRecruitmentCost") + "", (
/* 264 */             ((Game.getCiv(iCivID)).civBonuses.RecruitArmyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.RecruitArmyCost, 100) + "%", Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 268 */     if ((Game.getCiv(iCivID)).civBonuses.RecruitArmyFirstLineCost != 0.0F) {
/* 269 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 270 */             .get("FirstLineArmyRecruitmentCost") + "", (
/* 271 */             ((Game.getCiv(iCivID)).civBonuses.RecruitArmyFirstLineCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.RecruitArmyFirstLineCost, 100) + "%", Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 275 */     if ((Game.getCiv(iCivID)).civBonuses.RecruitArmySecondLineCost != 0.0F) {
/* 276 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 277 */             .get("SecondLineArmyRecruitmentCost") + "", (
/* 278 */             ((Game.getCiv(iCivID)).civBonuses.RecruitArmySecondLineCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.RecruitArmySecondLineCost, 100) + "%", Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 282 */     if ((Game.getCiv(iCivID)).civBonuses.Research != 0.0F) {
/* 283 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 284 */             .get("Research") + "", (
/* 285 */             ((Game.getCiv(iCivID)).civBonuses.Research > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.Research, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 289 */     if ((Game.getCiv(iCivID)).civBonuses.ResearchPoints != 0.0F) {
/* 290 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 291 */             .get("ResearchPerMonth") + "", (
/* 292 */             ((Game.getCiv(iCivID)).civBonuses.ResearchPoints > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ResearchPoints, 100), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 296 */     if ((Game.getCiv(iCivID)).civBonuses.Devastation != 0.0F) {
/* 297 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 298 */             .get("Devastation") + "", (
/* 299 */             ((Game.getCiv(iCivID)).civBonuses.Devastation > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.Devastation * 100.0F, 100) + "%", Images.devastation, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 303 */     if ((Game.getCiv(iCivID)).civBonuses.TechnologyCost != 0.0F) {
/* 304 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 305 */             .get("TechnologyCost") + "", (
/* 306 */             ((Game.getCiv(iCivID)).civBonuses.TechnologyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.TechnologyCost, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 310 */     if ((Game.getCiv(iCivID)).civBonuses.ConstructionCost != 0.0F) {
/* 311 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 312 */             .get("ConstructionCost") + "", (
/* 313 */             ((Game.getCiv(iCivID)).civBonuses.ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ConstructionCost * 100.0F, 100) + "%", Images.construction, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 317 */     if ((Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost != 0.0F) {
/* 318 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 319 */             .get("AdministrationBuildingsCost") + "", (
/* 320 */             ((Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 324 */     if ((Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost != 0.0F) {
/* 325 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 326 */             .get("MilitaryBuildingsCost") + "", (
/* 327 */             ((Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 331 */     if ((Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost != 0.0F) {
/* 332 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 333 */             .get("EconomyBuildingsCost") + "", (
/* 334 */             ((Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 338 */     if ((Game.getCiv(iCivID)).civBonuses.ConstructionTime != 0.0F) {
/* 339 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 340 */             .get("ConstructionTime") + "", (
/* 341 */             ((Game.getCiv(iCivID)).civBonuses.ConstructionTime > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ConstructionTime * 100.0F, 100) + "%", Images.buildTime, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 345 */     if ((Game.getCiv(iCivID)).civBonuses.WonderConstructionCost != 0.0F) {
/* 346 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 347 */             .get("WonderConstructionCost") + "", (
/* 348 */             ((Game.getCiv(iCivID)).civBonuses.WonderConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.WonderConstructionCost * 100.0F, 100) + "%", Images.mapModesWonders, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 352 */     if ((Game.getCiv(iCivID)).civBonuses.BuildingSlot != 0) {
/* 353 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 354 */             .get("BuildingSlot") + "", (
/* 355 */             ((Game.getCiv(iCivID)).civBonuses.BuildingSlot > 0) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.BuildingSlot, 100), Images.build, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 359 */     if ((Game.getCiv(iCivID)).civBonuses.MaxInfrastructure != 0) {
/* 360 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 361 */             .get("MaximumInfrastructureLevel") + "", (
/* 362 */             ((Game.getCiv(iCivID)).civBonuses.MaxInfrastructure > 0) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MaxInfrastructure, 100), Images.infrastructure, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 366 */     if ((Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost != 0.0F) {
/* 367 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 368 */             .get("InvestInEconomyCost") + "", (
/* 369 */             ((Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 373 */     if ((Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost != 0.0F) {
/* 374 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 375 */             .get("IncreaseTaxEfficiencyCost") + "", (
/* 376 */             ((Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 380 */     if ((Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost != 0.0F) {
/* 381 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 382 */             .get("IncreaseGrowthRateCost") + "", (
/* 383 */             ((Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 387 */     if ((Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost != 0.0F) {
/* 388 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 389 */             .get("DevelopInfrastructureCost") + "", (
/* 390 */             ((Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 394 */     if ((Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost != 0.0F) {
/* 395 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 396 */             .get("IncreaseManpowerCost") + "", (
/* 397 */             ((Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 401 */     if ((Game.getCiv(iCivID)).civBonuses.GeneralAttack != 0) {
/* 402 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 403 */             .get("GeneralsAttack") + "", (
/* 404 */             ((Game.getCiv(iCivID)).civBonuses.GeneralAttack > 0) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.GeneralAttack, 100), Images.attack, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 408 */     if ((Game.getCiv(iCivID)).civBonuses.GeneralDefense != 0) {
/* 409 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 410 */             .get("GeneralsDefense") + "", (
/* 411 */             ((Game.getCiv(iCivID)).civBonuses.GeneralDefense > 0) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.GeneralDefense, 100), Images.defense, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 415 */     if ((Game.getCiv(iCivID)).civBonuses.RegimentsLimit != 0) {
/* 416 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 417 */             .get("RegimentsLimit") + "", (
/* 418 */             ((Game.getCiv(iCivID)).civBonuses.RegimentsLimit > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.RegimentsLimit, Images.regimentsLimit, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 422 */     if ((Game.getCiv(iCivID)).civBonuses.UnitsAttack != 0) {
/* 423 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 424 */             .get("UnitsAttack") + "", (
/* 425 */             ((Game.getCiv(iCivID)).civBonuses.UnitsAttack > 0) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.UnitsAttack, 100), Images.attack, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 429 */     if ((Game.getCiv(iCivID)).civBonuses.UnitsDefense != 0) {
/* 430 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 431 */             .get("UnitsDefense") + "", (
/* 432 */             ((Game.getCiv(iCivID)).civBonuses.UnitsDefense > 0) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.UnitsDefense, 100), Images.defense, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 436 */     if ((Game.getCiv(iCivID)).civBonuses.MaxMorale != 0.0F) {
/* 437 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 438 */             .get("MaxMorale") + "", (
/* 439 */             ((Game.getCiv(iCivID)).civBonuses.MaxMorale > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MaxMorale * 100.0F, 100) + "%", Images.morale, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 443 */     if ((Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel != 0) {
/* 444 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 445 */             .get("MaximumAdvisorSkillLevel") + "", (
/* 446 */             ((Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel, Images.skill, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 450 */     if ((Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize != 0) {
/* 451 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 452 */             .get("AdvisorPool") + "", (
/* 453 */             ((Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize, Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 457 */     if ((Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed != 0.0F) {
/* 458 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 459 */             .get("ArmyMovementSpeed") + "", (
/* 460 */             ((Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed, 100) + "%", Images.movementSpeed, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 464 */     if ((Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness != 0.0F) {
/* 465 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 466 */             .get("SiegeEffectiveness") + "", (
/* 467 */             ((Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness * 100.0F, 100) + "%", Images.siege, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 471 */     if ((Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier != 0.0F) {
/* 472 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 473 */             .get("ImproveRelationsModifier") + "", (
/* 474 */             ((Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier, 100) + "%", Images.relations, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 478 */     if ((Game.getCiv(iCivID)).civBonuses.IncomeFromVassals != 0.0F) {
/* 479 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 480 */             .get("IncomeFromVassals") + "", (
/* 481 */             ((Game.getCiv(iCivID)).civBonuses.IncomeFromVassals > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.IncomeFromVassals * 100.0F, 100) + "%", Images.vassal, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 485 */     if ((Game.getCiv(iCivID)).civBonuses.DiplomacyPoints != 0.0F) {
/* 486 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 487 */             .get("DiplomacyPoints") + "", (
/* 488 */             ((Game.getCiv(iCivID)).civBonuses.DiplomacyPoints > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.DiplomacyPoints * 100.0F, 100) + "%", Images.diplomacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 492 */     if ((Game.getCiv(iCivID)).civBonuses.Corruption != 0.0F) {
/* 493 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 494 */             .get("Corruption") + "", (
/* 495 */             ((Game.getCiv(iCivID)).civBonuses.Corruption > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.Corruption * 100.0F, 100), Images.corruption, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 499 */     if ((Game.getCiv(iCivID)).civBonuses.Inflation != 0.0F) {
/* 500 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 501 */             .get("Inflation") + "", (
/* 502 */             ((Game.getCiv(iCivID)).civBonuses.Inflation > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.Inflation * 100.0F, 100), Images.inflation, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 506 */     if ((Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans != 0) {
/* 507 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 508 */             .get("MaximumNumberOfLoans") + "", (
/* 509 */             ((Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans, Images.loan, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 513 */     if ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals != 0) {
/* 514 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 515 */             .get("MaximumLevelOfTheMilitaryAcademyForGenerals") + "", (
/* 516 */             ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals, Images.general, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 520 */     if ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy != 0) {
/* 521 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 522 */             .get("MaximumLevelOfTheMilitaryAcademy") + "", (
/* 523 */             ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy, Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 527 */     if ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt != 0) {
/* 528 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 529 */             .get("MaximumLevelOfTheSupremeCourt") + "", (
/* 530 */             ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt, Images.stability, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 534 */     if ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfNuclearReactor != 0) {
/* 535 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 536 */             .get("MaximumLevelOfTheNuclearReactor") + "", (
/* 537 */             ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfNuclearReactor > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfNuclearReactor, Images.nuke, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 541 */     if ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity != 0) {
/* 542 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 543 */             .get("MaximumLevelOfCapitalCity") + "", (
/* 544 */             ((Game.getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity, Images.capital, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 548 */     if ((Game.getCiv(iCivID)).civBonuses.Discipline != 0.0F) {
/* 549 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 550 */             .get("Discipline") + "", (
/* 551 */             ((Game.getCiv(iCivID)).civBonuses.Discipline > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.Discipline * 100.0F, 10) + "%", Images.discipline, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 555 */     if ((Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold != 0.0F) {
/* 556 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 557 */             .get("MaximumAmountOfGold") + "", (
/* 558 */             ((Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold, 10), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 562 */     if ((Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold_Percentage != 0.0F) {
/* 563 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 564 */             .get("MaximumAmountOfGold") + "", (
/* 565 */             ((Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold_Percentage > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MaximumAmountOfGold_Percentage * 100.0F, 100) + "%", Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 569 */     if ((Game.getCiv(iCivID)).civBonuses.Loot != 0.0F) {
/* 570 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 571 */             .get("Loot") + "", (
/* 572 */             ((Game.getCiv(iCivID)).civBonuses.Loot > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.Loot * 100.0F, 10) + "%", Images.loot, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 576 */     if ((Game.getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy != 0.0F) {
/* 577 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 578 */             .get("ManpowerRecoveryFromADisbandedArmy") + "", (
/* 579 */             ((Game.getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_DISBAND, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 583 */     if ((Game.getCiv(iCivID)).civBonuses.BattleWidth != 0) {
/* 584 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 585 */             .get("BattleWidth") + "", (
/* 586 */             ((Game.getCiv(iCivID)).civBonuses.BattleWidth > 0) ? "+" : "") + (Game.getCiv(iCivID)).civBonuses.BattleWidth, Images.battleWidth, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 590 */     if ((Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy != 0) {
/* 591 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 592 */             .get("AllCharactersLifeExpectancy") + "", (
/* 593 */             ((Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy > 0) ? "+" : "") + Game.lang.get("YearsX", (Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 597 */     if ((Game.getCiv(iCivID)).civBonuses.DiseaseDeathRate != 0.0F) {
/* 598 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 599 */             .get("DiseasesDeathRate") + "", (
/* 600 */             ((Game.getCiv(iCivID)).civBonuses.DiseaseDeathRate > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.DiseaseDeathRate * 100.0F, 100) + "%", Images.disease, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 604 */     if ((Game.getCiv(iCivID)).civBonuses.LoanInterest != 0.0F) {
/* 605 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 606 */             .get("LoanInterest") + "", (
/* 607 */             ((Game.getCiv(iCivID)).civBonuses.LoanInterest > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.LoanInterest, 100) + "%", Images.loan, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 611 */     if ((Game.getCiv(iCivID)).civBonuses.AggressiveExpansion != 0.0F) {
/* 612 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 613 */             .get("AggressiveExpansion") + "", (
/* 614 */             ((Game.getCiv(iCivID)).civBonuses.AggressiveExpansion > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.AggressiveExpansion, 100) + "%", Images.war, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 618 */     if ((Game.getCiv(iCivID)).civBonuses.MaxNumOfAlliances != 0) {
/* 619 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 620 */             .get("MaxNumOfAlliances") + "", (
/* 621 */             ((Game.getCiv(iCivID)).civBonuses.MaxNumOfAlliances > 0) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.MaxNumOfAlliances, 100), Images.alliance, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 625 */     if ((Game.getCiv(iCivID)).civBonuses.AdvisorCost != 0.0F) {
/* 626 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 627 */             .get("AdvisorCost") + "", (
/* 628 */             ((Game.getCiv(iCivID)).civBonuses.AdvisorCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.AdvisorCost * 100.0F, 100) + "%", Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 632 */     if ((Game.getCiv(iCivID)).civBonuses.GeneralCost != 0.0F) {
/* 633 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 634 */             .get("GeneralCost") + "", (
/* 635 */             ((Game.getCiv(iCivID)).civBonuses.GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.GeneralCost * 100.0F, 100) + "%", Images.general, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 639 */     if ((Game.getCiv(iCivID)).civBonuses.RevolutionaryRisk != 0.0F) {
/* 640 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 641 */             .get("RevolutionaryRisk") + "", (
/* 642 */             ((Game.getCiv(iCivID)).civBonuses.RevolutionaryRisk > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.RevolutionaryRisk, 100) + "%", Images.revolutionRisk, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 646 */     if ((Game.getCiv(iCivID)).civBonuses.CoreCost != 0.0F) {
/* 647 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 648 */             .get("CoreConstruction") + "", (
/* 649 */             ((Game.getCiv(iCivID)).civBonuses.CoreCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.CoreCost, 100) + "%", Images.core, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */     
/* 653 */     if ((Game.getCiv(iCivID)).civBonuses.ReligionCost != 0.0F) {
/* 654 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 655 */             .get("ReligionConversionCost") + "", (
/* 656 */             ((Game.getCiv(iCivID)).civBonuses.ReligionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.ReligionCost, 100) + "%", Images.religion, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 663 */     while (mElementsToSort.size() > 0) {
/* 664 */       int addID = 0;
/*     */       
/* 666 */       for (int o = 1, oSize = mElementsToSort.size(); o < oSize; o++) {
/* 667 */         if (CFG.compareAlphabetic_TwoString(((MenuElement)mElementsToSort.get(addID)).getText(), ((MenuElement)mElementsToSort.get(o)).getText())) {
/* 668 */           addID = o;
/*     */         }
/*     */       } 
/*     */       
/* 672 */       menuElements.add(mElementsToSort.get(addID));
/* 673 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setPosY(buttonY);
/* 674 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 676 */       mElementsToSort.remove(addID);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 681 */     if (menuElements.size() == 0) {
/* 682 */       menuElements.add(new Text_Static(Game.lang.get("None") + ".", CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT) {
/*     */             protected Color getColor(boolean isActive) {
/* 684 */               if (isActive) {
/* 685 */                 return Colors.BUTTON_TEXT_ACTIVE;
/*     */               }
/* 687 */               if (getIsHovered()) {
/* 688 */                 return Colors.BUTTON_TEXT_HOVERED;
/*     */               }
/*     */               
/* 691 */               return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */             }
/*     */           });
/*     */     }
/*     */     
/*     */     int i, iSize;
/*     */     
/* 698 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 699 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 700 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 704 */     menuElements.add(new Text_Title_v2(Game.lang.get("CivilizationRank") + ": " + CivilizationRanking.getCivilizationRank_Name((Game.getCiv(iCivID)).iCivRankID), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 705 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 707 */     if (GameValues.civRank.CIV_RANK_MANPOWER_MAX[(Game.getCiv(iCivID)).iCivRankID] != 0) {
/* 708 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 709 */             .get("MaximumManpower") + ": ", "+" + GameValues.civRank.CIV_RANK_MANPOWER_MAX[
/* 710 */               (Game.getCiv(iCivID)).iCivRankID], Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 715 */     if (GameValues.civRank.CIV_RANK_ARMY_MAINTENANCE[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 716 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 717 */             .get("ArmyMaintenance") + ": ", "" + 
/* 718 */             CFG.getPrecision2(GameValues.civRank.CIV_RANK_ARMY_MAINTENANCE[(Game.getCiv(iCivID)).iCivRankID] * 100.0F, 100) + "%", Images.armyMaintenance, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 723 */     if (GameValues.civRank.CIV_RANK_INVEST_ECONOMY_COST[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 724 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 725 */             .get("InvestInEconomyCost") + ": ", "" + 
/* 726 */             CFG.getPrecision2(GameValues.civRank.CIV_RANK_INVEST_ECONOMY_COST[(Game.getCiv(iCivID)).iCivRankID] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 731 */     if (GameValues.civRank.CIV_RANK_BUILDING_CONSTRUCTION_COST[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 732 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 733 */             .get("ConstructionCost") + ": ", "" + 
/* 734 */             CFG.getPrecision2(GameValues.civRank.CIV_RANK_BUILDING_CONSTRUCTION_COST[(Game.getCiv(iCivID)).iCivRankID] * 100.0F, 100) + "%", Images.construction, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 739 */     if (GameValues.civRank.CIV_RANK_ADVISOR_COST[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 740 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 741 */             .get("AdvisorCost") + ": ", "" + 
/* 742 */             CFG.getPrecision2(GameValues.civRank.CIV_RANK_ADVISOR_COST[(Game.getCiv(iCivID)).iCivRankID] * 100.0F, 100) + "%", Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 747 */     if (GameValues.civRank.CIV_RANK_GENERAL_COST[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 748 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 749 */             .get("GeneralCost") + ": ", "" + 
/* 750 */             CFG.getPrecision2(GameValues.civRank.CIV_RANK_GENERAL_COST[(Game.getCiv(iCivID)).iCivRankID] * 100.0F, 100) + "%", Images.general, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 755 */     if (GameValues.civRank.CIV_RANK_MONTHLY_LEGACY[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 756 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 757 */             .get("MonthlyLegacy") + ": ", "+" + 
/* 758 */             CFG.getPrecision2(GameValues.civRank.CIV_RANK_MONTHLY_LEGACY[(Game.getCiv(iCivID)).iCivRankID], 100), Images.legacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 763 */     if (GameValues.civRank.CIV_RANK_MONTHLY_RESEARCH[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 764 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 765 */             .get("ResearchPerMonth") + ": ", "+" + 
/* 766 */             CFG.getPrecision2(GameValues.civRank.CIV_RANK_MONTHLY_RESEARCH[(Game.getCiv(iCivID)).iCivRankID], 100), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 771 */     if (GameValues.civRank.CIV_RANK_PROVINCE_MAINTENANCE[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 772 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 773 */             .get("ProvinceMaintenance") + ": ", (
/* 774 */             (GameValues.civRank.CIV_RANK_PROVINCE_MAINTENANCE[(Game.getCiv(iCivID)).iCivRankID] > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.civRank.CIV_RANK_PROVINCE_MAINTENANCE[(Game.getCiv(iCivID)).iCivRankID] * 100.0F, 100) + "%", Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 779 */     if (GameValues.civRank.CIV_RANK_LOAN_INTEREST[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 780 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 781 */             .get("Interest") + ": ", "" + 
/* 782 */             CFG.getPrecision2(GameValues.civRank.CIV_RANK_LOAN_INTEREST[(Game.getCiv(iCivID)).iCivRankID], 100) + "%", Images.loan, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 787 */     if (GameValues.civRank.CIV_RANK_WAR_SCORE_COST[(Game.getCiv(iCivID)).iCivRankID] != 0.0F) {
/* 788 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses2(Game.lang
/* 789 */             .get("WarScoreCost") + ": ", (
/* 790 */             (GameValues.civRank.CIV_RANK_WAR_SCORE_COST[(Game.getCiv(iCivID)).iCivRankID] > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.civRank.CIV_RANK_WAR_SCORE_COST[(Game.getCiv(iCivID)).iCivRankID] * 100.0F, 100) + "%", Images.victoryPoints, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 797 */     while (mElementsToSort.size() > 0) {
/* 798 */       int addID = 0;
/*     */       
/* 800 */       for (int o = 1, oSize = mElementsToSort.size(); o < oSize; o++) {
/* 801 */         if (CFG.compareAlphabetic_TwoString(((MenuElement)mElementsToSort.get(addID)).getText(), ((MenuElement)mElementsToSort.get(o)).getText())) {
/* 802 */           addID = o;
/*     */         }
/*     */       } 
/*     */       
/* 806 */       menuElements.add(mElementsToSort.get(addID));
/* 807 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setPosY(buttonY);
/* 808 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 810 */       mElementsToSort.remove(addID);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 815 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 816 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 817 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 821 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 823 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 825 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter("", Game.getCiv(iCivID).getCivName(), false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 828 */             return InGame_CivBonuses.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 833 */             return InGame_CivBonuses.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 840 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 841 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 844 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 845 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 846 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 848 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 853 */     super.updateLanguage();
/*     */     
/* 855 */     getTitle().setText(Game.lang.get("CivilizationBonuses"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 860 */     super.setVisible(visible);
/* 861 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 866 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_CivBonuses.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */