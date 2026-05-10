/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonRuler
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonRuler(int iCivID, int iPosX, int iPosY) {
/*  36 */     this.iCivID = iCivID;
/*     */     
/*  38 */     init(LeaderPortraitSafe.getRulerName(iCivID), CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  40 */     int tWMax = 0;
/*  41 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/*  42 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  48 */     if (getIsHovered() || isActive) {
/*  49 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */     }
/*     */     
/*  52 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  53 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  54 */     oSB.setColor(Color.WHITE);
/*     */     
/*  56 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/*  57 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), getTextHeightBG());
/*     */     
/*  59 */     oSB.setColor(TextIcon2.getColor_gradientFull());
/*  60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), 1);
/*  61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  62 */     oSB.setColor(Color.WHITE);
/*     */     
/*     */     try {
/*  65 */       if (RulersManager.rulerIMG != null) {
/*  66 */         RulersManager.rulerIMG.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */       }
/*  68 */     } catch (Exception ex) {
/*  69 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  72 */     ImageManager.getImage(Images.rulerFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  73 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  78 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.rulerFrame).getHeight() + getTextHeightBG() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/*  82 */     return ImageManager.getImage(Images.rulerFrame).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  86 */     return ImageManager.getImage(Images.rulerFrame).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public static int getTextHeightBG() {
/*  90 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*  95 */     if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0) {
/*  96 */       Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 102 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 103 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/* 104 */     if (!LeaderPortraitSafe.ensureRuler(this.iCivID)) {
/* 105 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */       return;
/*     */     }
/*     */     
/* 105 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, (Game.ideologiesManager.getIdeology(Game.getCiv(this.iCivID).getIdeologyID())).RulerTitle + ": " + (Game.getCiv(this.iCivID)).ruler.Name));
/* 106 */     nElements.add(new MenuElement_HoverElement(nData));
/* 107 */     nData.clear();
/*     */     
/* 109 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Born") + ": ", CFG.FONT_REGULAR_SMALL));
/* 110 */     nData.add(new MenuElement_HoverElement_Type_Text((Game.getCiv(this.iCivID)).ruler.BornDay + " " + Game_Calendar.getMonthName((Game.getCiv(this.iCivID)).ruler.BornMonth) + " " + (Game.getCiv(this.iCivID)).ruler.BornYear, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 111 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 112 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(this.iCivID)).ruler.BornYear)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 113 */     nElements.add(new MenuElement_HoverElement(nData));
/* 114 */     nData.clear();
/*     */     
/* 116 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 117 */     nElements.add(new MenuElement_HoverElement(nData));
/* 118 */     nData.clear();
/*     */     
/* 120 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyIncome != 0.0F) {
/* 121 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 122 */       nElements.add(new MenuElement_HoverElement(nData));
/* 123 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.TaxEfficiency != 0.0F) {
/* 133 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.TaxEfficiency, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 134 */       nElements.add(new MenuElement_HoverElement(nData));
/* 135 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 144 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProductionEfficiency != 0.0F) {
/* 145 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProductionEfficiency, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 146 */       nElements.add(new MenuElement_HoverElement(nData));
/* 147 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 156 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProvinceMaintenance != 0.0F) {
/* 157 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProvinceMaintenance, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 158 */       nElements.add(new MenuElement_HoverElement(nData));
/* 159 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 168 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MaxManpower != 0.0F) {
/* 169 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MaxManpower > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MaxManpower, 1), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 170 */       nElements.add(new MenuElement_HoverElement(nData));
/* 171 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 180 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseManpowerCost != 0.0F) {
/* 181 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 182 */       nElements.add(new MenuElement_HoverElement(nData));
/* 183 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 192 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.RecruitmentTime != 0.0F) {
/* 193 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 194 */       nElements.add(new MenuElement_HoverElement(nData));
/* 195 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Research != 0.0F) {
/* 205 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Research > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Research, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 206 */       nElements.add(new MenuElement_HoverElement(nData));
/* 207 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 216 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ResearchPoints != 0.0F) {
/* 217 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ResearchPoints > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ResearchPoints, 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 218 */       nElements.add(new MenuElement_HoverElement(nData));
/* 219 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 228 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Devastation != 0.0F) {
/* 229 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Devastation") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Devastation > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Devastation * 100.0F, 100) + "%", Images.devastation, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 230 */       nElements.add(new MenuElement_HoverElement(nData));
/* 231 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 240 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralCost != 0.0F) {
/* 241 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralCost * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 242 */       nElements.add(new MenuElement_HoverElement(nData));
/* 243 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 252 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ConstructionCost != 0.0F) {
/* 253 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ConstructionCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 254 */       nElements.add(new MenuElement_HoverElement(nData));
/* 255 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 264 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost != 0.0F) {
/* 265 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdministrationBuildingsCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 266 */       nElements.add(new MenuElement_HoverElement(nData));
/* 267 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 276 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost != 0.0F) {
/* 277 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryBuildingsCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 278 */       nElements.add(new MenuElement_HoverElement(nData));
/* 279 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 288 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.EconomyBuildingsCost != 0.0F) {
/* 289 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("EconomyBuildingsCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.EconomyBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 290 */       nElements.add(new MenuElement_HoverElement(nData));
/* 291 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 300 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.InvestInEconomyCost != 0.0F) {
/* 301 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 302 */       nElements.add(new MenuElement_HoverElement(nData));
/* 303 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 312 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost != 0.0F) {
/* 313 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 314 */       nElements.add(new MenuElement_HoverElement(nData));
/* 315 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 324 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost != 0.0F) {
/* 325 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 326 */       nElements.add(new MenuElement_HoverElement(nData));
/* 327 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost != 0.0F) {
/* 337 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 338 */       nElements.add(new MenuElement_HoverElement(nData));
/* 339 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 348 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ImproveRelationsModifier != 0.0F) {
/* 349 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ImproveRelationsModifier") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ImproveRelationsModifier > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ImproveRelationsModifier, 100) + "%", Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 350 */       nElements.add(new MenuElement_HoverElement(nData));
/* 351 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 360 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.LoanInterest != 0.0F) {
/* 361 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LoanInterest") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.LoanInterest > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.LoanInterest, 100) + "%", Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 362 */       nElements.add(new MenuElement_HoverElement(nData));
/* 363 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 372 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyLegacy != 0.0F) {
/* 373 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyLegacy, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 374 */       nElements.add(new MenuElement_HoverElement(nData));
/* 375 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 384 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsAttack != 0) {
/* 385 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsAttack > 0) ? "+" : "") + (Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsAttack, Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 386 */       nElements.add(new MenuElement_HoverElement(nData));
/* 387 */       nData.clear();
/*     */     } 
/* 389 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsDefense != 0) {
/* 390 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsDefense > 0) ? "+" : "") + (Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsDefense, Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 391 */       nElements.add(new MenuElement_HoverElement(nData));
/* 392 */       nData.clear();
/*     */     } 
/* 394 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralAttack != 0) {
/* 395 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralAttack > 0) ? "+" : "") + (Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralAttack, Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 396 */       nElements.add(new MenuElement_HoverElement(nData));
/* 397 */       nData.clear();
/*     */     } 
/* 399 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralDefense != 0) {
/* 400 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralDefense > 0) ? "+" : "") + (Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralDefense, Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 401 */       nElements.add(new MenuElement_HoverElement(nData));
/* 402 */       nData.clear();
/*     */     } 
/*     */     
/* 405 */     if (Game.menuManager.getInGame()) {
/* 406 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 407 */       nElements.add(new MenuElement_HoverElement(nData));
/* 408 */       nData.clear();
/*     */       
/* 410 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 411 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/* 412 */       nElements.add(new MenuElement_HoverElement(nData));
/* 413 */       nData.clear();
/*     */       
/* 415 */       this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */     } else {
/*     */       
/* 418 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 424 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonRuler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
