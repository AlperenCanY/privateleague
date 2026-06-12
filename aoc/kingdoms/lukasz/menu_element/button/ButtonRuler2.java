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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonRuler2
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonRuler2(int paramInt1, int paramInt2, int paramInt3) {
/*  35 */     this.iCivID = paramInt1;
/*     */     
/*  37 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, paramInt2, paramInt3, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean) {
/*  42 */     if (getIsHovered() || paramBoolean) {
/*  43 */       Renderer.drawBoxCorner(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */     }
/*     */     
/*     */     try {
/*  47 */       if (RulersManager.rulerIMG != null) {
/*  48 */         RulersManager.rulerIMG.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */       }
/*  50 */     } catch (Exception exception) {
/*  51 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/*  54 */     ImageManager.getImage(Images.rulerFrame).draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2);
/*  55 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean) {}
/*     */ 
/*     */   
/*     */   public static int getButtonWidth() {
/*  64 */     return ImageManager.getImage(Images.rulerFrame).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  68 */     return ImageManager.getImage(Images.rulerFrame).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  73 */     this.menuElementHover = getHoverRuler(this.iCivID, true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean paramBoolean) {
/*  78 */     return Colors.getColorTopStatsHover(paramBoolean, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*  83 */     if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0) {
/*  84 */       Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */     }
/*     */   }
/*     */   
/*     */   public static final MenuElement_Hover getHoverRuler(int paramInt, boolean paramBoolean) {
/*  89 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/*  90 */     ArrayList<MenuElement_HoverElement_Type_FlagCiv_Title> arrayList1 = new ArrayList();
/*  91 */     if (!LeaderPortraitSafe.ensureRuler(paramInt)) {
/*  92 */       return new MenuElement_Hover(arrayList, paramBoolean);
/*     */     }
/*     */     
/*  95 */     arrayList1.add(new MenuElement_HoverElement_Type_FlagCiv_Title(paramInt, (Game.ideologiesManager.getIdeology(Game.getCiv(paramInt).getIdeologyID())).RulerTitle + ": " + (Game.getCiv(paramInt)).ruler.Name));
/*  96 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/*  97 */     arrayList1.clear();
/*     */     
/*  99 */     arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Born") + ": ", CFG.FONT_REGULAR_SMALL));
/* 100 */     arrayList1.add(new MenuElement_HoverElement_Type_Text((Game.getCiv(paramInt)).ruler.BornDay + " " + Game_Calendar.getMonthName((Game.getCiv(paramInt)).ruler.BornMonth) + " " + (Game.getCiv(paramInt)).ruler.BornYear, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 101 */     arrayList1.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 102 */     arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(paramInt)).ruler.BornYear)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 103 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 104 */     arrayList1.clear();
/*     */     
/* 106 */     arrayList1.add(new MenuElement_HoverElement_Type_Line());
/* 107 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 108 */     arrayList1.clear();
/*     */     
/* 110 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.MonthlyIncome != 0.0F) {
/* 111 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.MonthlyIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 112 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 113 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 122 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.TaxEfficiency != 0.0F) {
/* 123 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.TaxEfficiency, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 124 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 125 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 134 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.ProductionEfficiency != 0.0F) {
/* 135 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.ProductionEfficiency, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 136 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 137 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.ProvinceMaintenance != 0.0F) {
/* 147 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.ProvinceMaintenance, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 148 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 149 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 158 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.MaxManpower != 0.0F) {
/* 159 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.MaxManpower > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.MaxManpower, 1), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 160 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 161 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 170 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseManpowerCost != 0.0F) {
/* 171 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 172 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 173 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 182 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.RecruitmentTime != 0.0F) {
/* 183 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 184 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 185 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 194 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.Research != 0.0F) {
/* 195 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.Research > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.Research, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 196 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 197 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 206 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.ResearchPoints != 0.0F) {
/* 207 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.ResearchPoints > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.ResearchPoints, 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 208 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 209 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 218 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.Devastation != 0.0F) {
/* 219 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Devastation") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.Devastation > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.Devastation * 100.0F, 100) + "%", Images.devastation, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 220 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 221 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 230 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralCost != 0.0F) {
/* 231 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralCost * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 232 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 233 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 242 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.ConstructionCost != 0.0F) {
/* 243 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.ConstructionCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 244 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 245 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 254 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.AdministrationBuildingsCost != 0.0F) {
/* 255 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdministrationBuildingsCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.AdministrationBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 256 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 257 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 266 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.MilitaryBuildingsCost != 0.0F) {
/* 267 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryBuildingsCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.MilitaryBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 268 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 269 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 278 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.EconomyBuildingsCost != 0.0F) {
/* 279 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("EconomyBuildingsCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.EconomyBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 280 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 281 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 290 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.InvestInEconomyCost != 0.0F) {
/* 291 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 292 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 293 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 302 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost != 0.0F) {
/* 303 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 304 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 305 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 314 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseGrowthRateCost != 0.0F) {
/* 315 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseGrowthRateCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 316 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 317 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 326 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.DevelopInfrastructureCost != 0.0F) {
/* 327 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 328 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 329 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 338 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.ImproveRelationsModifier != 0.0F) {
/* 339 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ImproveRelationsModifier") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.ImproveRelationsModifier > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.ImproveRelationsModifier, 100) + "%", Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 340 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 341 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 350 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.LoanInterest != 0.0F) {
/* 351 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LoanInterest") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.LoanInterest > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.LoanInterest, 100) + "%", Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 352 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 353 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 362 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.MonthlyLegacy != 0.0F) {
/* 363 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(paramInt)).ruler.rulerBonuses.MonthlyLegacy, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 364 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 365 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 374 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.UnitsAttack != 0) {
/* 375 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.UnitsAttack > 0) ? "+" : "") + (Game.getCiv(paramInt)).ruler.rulerBonuses.UnitsAttack, Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 376 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 377 */       arrayList1.clear();
/*     */     } 
/* 379 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.UnitsDefense != 0) {
/* 380 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.UnitsDefense > 0) ? "+" : "") + (Game.getCiv(paramInt)).ruler.rulerBonuses.UnitsDefense, Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 381 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 382 */       arrayList1.clear();
/*     */     } 
/* 384 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralAttack != 0) {
/* 385 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralAttack > 0) ? "+" : "") + (Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralAttack, Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 386 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 387 */       arrayList1.clear();
/*     */     } 
/* 389 */     if ((Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralDefense != 0) {
/* 390 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", (((Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralDefense > 0) ? "+" : "") + (Game.getCiv(paramInt)).ruler.rulerBonuses.GeneralDefense, Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 391 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 392 */       arrayList1.clear();
/*     */     } 
/*     */     
/* 395 */     arrayList1.add(new MenuElement_HoverElement_Type_Empty());
/* 396 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 397 */     arrayList1.clear();
/*     */     
/* 399 */     if (paramBoolean) {
/* 400 */       arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 401 */       arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 402 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 403 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 412 */     return new MenuElement_Hover(arrayList, paramBoolean);
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonRuler2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */