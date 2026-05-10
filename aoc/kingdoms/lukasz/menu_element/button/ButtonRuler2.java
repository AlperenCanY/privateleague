/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.LeaderPortraitSafe;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonRuler2
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonRuler2(int iCivID, int iPosX, int iPosY) {
/*  34 */     this.iCivID = iCivID;
/*     */     
/*  36 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  41 */     if (getIsHovered() || isActive) {
/*  42 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */     }
/*     */     
/*     */     try {
/*  46 */       if (RulersManager.rulerIMG != null) {
/*  47 */         RulersManager.rulerIMG.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */       }
/*  49 */     } catch (Exception ex) {
/*  50 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  53 */     ImageManager.getImage(Images.rulerFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  54 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */   
/*     */   public static int getButtonWidth() {
/*  63 */     return ImageManager.getImage(Images.rulerFrame).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  67 */     return ImageManager.getImage(Images.rulerFrame).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  72 */     this.menuElementHover = getHoverRuler(this.iCivID, true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  77 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*  82 */     if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0) {
/*  83 */       Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */     }
/*     */   }
/*     */   
/*     */   public static final MenuElement_Hover getHoverRuler(int iCivID, boolean openDiplomacyView) {
/*  88 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  89 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*  90 */     if (!LeaderPortraitSafe.ensureRuler(iCivID)) {
/*  91 */       return new MenuElement_Hover(nElements, openDiplomacyView);
/*     */     }
/*     */     
/*  91 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(iCivID, (Game.ideologiesManager.getIdeology(Game.getCiv(iCivID).getIdeologyID())).RulerTitle + ": " + (Game.getCiv(iCivID)).ruler.Name));
/*  92 */     nElements.add(new MenuElement_HoverElement(nData));
/*  93 */     nData.clear();
/*     */     
/*  95 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Born") + ": ", CFG.FONT_REGULAR_SMALL));
/*  96 */     nData.add(new MenuElement_HoverElement_Type_Text((Game.getCiv(iCivID)).ruler.BornDay + " " + Game_Calendar.getMonthName((Game.getCiv(iCivID)).ruler.BornMonth) + " " + (Game.getCiv(iCivID)).ruler.BornYear, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  97 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/*  98 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(iCivID)).ruler.BornYear)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  99 */     nElements.add(new MenuElement_HoverElement(nData));
/* 100 */     nData.clear();
/*     */     
/* 102 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 103 */     nElements.add(new MenuElement_HoverElement(nData));
/* 104 */     nData.clear();
/*     */     
/* 106 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.MonthlyIncome != 0.0F) {
/* 107 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.MonthlyIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 108 */       nElements.add(new MenuElement_HoverElement(nData));
/* 109 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.TaxEfficiency != 0.0F) {
/* 119 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.TaxEfficiency, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 120 */       nElements.add(new MenuElement_HoverElement(nData));
/* 121 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.ProductionEfficiency != 0.0F) {
/* 131 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.ProductionEfficiency, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 132 */       nElements.add(new MenuElement_HoverElement(nData));
/* 133 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.ProvinceMaintenance != 0.0F) {
/* 143 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.ProvinceMaintenance, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 144 */       nElements.add(new MenuElement_HoverElement(nData));
/* 145 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 154 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.MaxManpower != 0.0F) {
/* 155 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.MaxManpower > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.MaxManpower, 1), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 156 */       nElements.add(new MenuElement_HoverElement(nData));
/* 157 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 166 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseManpowerCost != 0.0F) {
/* 167 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 168 */       nElements.add(new MenuElement_HoverElement(nData));
/* 169 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 178 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.RecruitmentTime != 0.0F) {
/* 179 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 180 */       nElements.add(new MenuElement_HoverElement(nData));
/* 181 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 190 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.Research != 0.0F) {
/* 191 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.Research > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.Research, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 192 */       nElements.add(new MenuElement_HoverElement(nData));
/* 193 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 202 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.ResearchPoints != 0.0F) {
/* 203 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.ResearchPoints > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.ResearchPoints, 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 204 */       nElements.add(new MenuElement_HoverElement(nData));
/* 205 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.Devastation != 0.0F) {
/* 215 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Devastation") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.Devastation > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.Devastation * 100.0F, 100) + "%", Images.devastation, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 216 */       nElements.add(new MenuElement_HoverElement(nData));
/* 217 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 226 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralCost != 0.0F) {
/* 227 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralCost * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 228 */       nElements.add(new MenuElement_HoverElement(nData));
/* 229 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 238 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.ConstructionCost != 0.0F) {
/* 239 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.ConstructionCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 240 */       nElements.add(new MenuElement_HoverElement(nData));
/* 241 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 250 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost != 0.0F) {
/* 251 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdministrationBuildingsCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 252 */       nElements.add(new MenuElement_HoverElement(nData));
/* 253 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 262 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost != 0.0F) {
/* 263 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryBuildingsCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 264 */       nElements.add(new MenuElement_HoverElement(nData));
/* 265 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 274 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.EconomyBuildingsCost != 0.0F) {
/* 275 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("EconomyBuildingsCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.EconomyBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 276 */       nElements.add(new MenuElement_HoverElement(nData));
/* 277 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 286 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.InvestInEconomyCost != 0.0F) {
/* 287 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 288 */       nElements.add(new MenuElement_HoverElement(nData));
/* 289 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 298 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost != 0.0F) {
/* 299 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 300 */       nElements.add(new MenuElement_HoverElement(nData));
/* 301 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 310 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost != 0.0F) {
/* 311 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 312 */       nElements.add(new MenuElement_HoverElement(nData));
/* 313 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 322 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost != 0.0F) {
/* 323 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 324 */       nElements.add(new MenuElement_HoverElement(nData));
/* 325 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 334 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.ImproveRelationsModifier != 0.0F) {
/* 335 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ImproveRelationsModifier") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.ImproveRelationsModifier > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.ImproveRelationsModifier, 100) + "%", Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 336 */       nElements.add(new MenuElement_HoverElement(nData));
/* 337 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 346 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.LoanInterest != 0.0F) {
/* 347 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LoanInterest") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.LoanInterest > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.LoanInterest, 100) + "%", Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 348 */       nElements.add(new MenuElement_HoverElement(nData));
/* 349 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 358 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.MonthlyLegacy != 0.0F) {
/* 359 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).ruler.rulerBonuses.MonthlyLegacy, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 360 */       nElements.add(new MenuElement_HoverElement(nData));
/* 361 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 370 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.UnitsAttack != 0) {
/* 371 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.UnitsAttack > 0) ? "+" : "") + (Game.getCiv(iCivID)).ruler.rulerBonuses.UnitsAttack, Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 372 */       nElements.add(new MenuElement_HoverElement(nData));
/* 373 */       nData.clear();
/*     */     } 
/* 375 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.UnitsDefense != 0) {
/* 376 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.UnitsDefense > 0) ? "+" : "") + (Game.getCiv(iCivID)).ruler.rulerBonuses.UnitsDefense, Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 377 */       nElements.add(new MenuElement_HoverElement(nData));
/* 378 */       nData.clear();
/*     */     } 
/* 380 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralAttack != 0) {
/* 381 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralAttack > 0) ? "+" : "") + (Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralAttack, Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 382 */       nElements.add(new MenuElement_HoverElement(nData));
/* 383 */       nData.clear();
/*     */     } 
/* 385 */     if ((Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralDefense != 0) {
/* 386 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", (((Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralDefense > 0) ? "+" : "") + (Game.getCiv(iCivID)).ruler.rulerBonuses.GeneralDefense, Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 387 */       nElements.add(new MenuElement_HoverElement(nData));
/* 388 */       nData.clear();
/*     */     } 
/*     */     
/* 391 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 392 */     nElements.add(new MenuElement_HoverElement(nData));
/* 393 */     nData.clear();
/*     */     
/* 395 */     if (openDiplomacyView) {
/* 396 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 397 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 398 */       nElements.add(new MenuElement_HoverElement(nData));
/* 399 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 408 */     return new MenuElement_Hover(nElements, openDiplomacyView);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonRuler2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
