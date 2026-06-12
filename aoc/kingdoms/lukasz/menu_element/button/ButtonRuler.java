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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonRuler
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonRuler(int paramInt1, int paramInt2, int paramInt3) {
/*  37 */     this.iCivID = paramInt1;
/*     */     
/*  39 */     init(LeaderPortraitSafe.getRulerName(paramInt1), CFG.FONT_REGULAR_SMALL, this.iTextPositionX, paramInt2, paramInt3, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  41 */     byte b = 0;
/*  42 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++b < 100) {
/*  43 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean) {
/*  49 */     if (getIsHovered() || paramBoolean) {
/*  50 */       Renderer.drawBoxCorner(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */     }
/*     */     
/*  53 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  54 */     Renderer.drawBox(paramSpriteBatch, Images.statsRectBG, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight(), 1.0F);
/*  55 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */     
/*  57 */     paramSpriteBatch.setColor(TextIcon2.getColor_gradientXY());
/*  58 */     Images.gradientXY.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - getTextHeightBG() + paramInt2, getWidth(), getTextHeightBG());
/*     */     
/*  60 */     paramSpriteBatch.setColor(TextIcon2.getColor_gradientFull());
/*  61 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - getTextHeightBG() + paramInt2, getWidth(), 1);
/*  62 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - 1 + paramInt2, getWidth(), 1);
/*  63 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */     
/*     */     try {
/*  66 */       if (RulersManager.rulerIMG != null) {
/*  67 */         RulersManager.rulerIMG.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */       }
/*  69 */     } catch (Exception exception) {
/*  70 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/*  73 */     ImageManager.getImage(Images.rulerFrame).draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2);
/*  74 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean) {
/*  79 */     Renderer.drawText(paramSpriteBatch, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + paramInt1, getPosY() + ImageManager.getImage(Images.rulerFrame).getHeight() + getTextHeightBG() / 2 - this.iTextHeight / 2 + paramInt2, getColor(paramBoolean));
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/*  83 */     return ImageManager.getImage(Images.rulerFrame).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  87 */     return ImageManager.getImage(Images.rulerFrame).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public static int getTextHeightBG() {
/*  91 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*  96 */     if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0) {
/*  97 */       Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 103 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 104 */     ArrayList<MenuElement_HoverElement_Type_FlagCiv_Title> arrayList1 = new ArrayList();
/* 105 */     if (!LeaderPortraitSafe.ensureRuler(this.iCivID)) {
/* 106 */       this.menuElementHover = new MenuElement_Hover(arrayList);
/*     */       
/*     */       return;
/*     */     } 
/* 110 */     arrayList1.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, (Game.ideologiesManager.getIdeology(Game.getCiv(this.iCivID).getIdeologyID())).RulerTitle + ": " + (Game.getCiv(this.iCivID)).ruler.Name));
/* 111 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 112 */     arrayList1.clear();
/*     */     
/* 114 */     arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Born") + ": ", CFG.FONT_REGULAR_SMALL));
/* 115 */     arrayList1.add(new MenuElement_HoverElement_Type_Text((Game.getCiv(this.iCivID)).ruler.BornDay + " " + Game_Calendar.getMonthName((Game.getCiv(this.iCivID)).ruler.BornMonth) + " " + (Game.getCiv(this.iCivID)).ruler.BornYear, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 116 */     arrayList1.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 117 */     arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(this.iCivID)).ruler.BornYear)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 118 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 119 */     arrayList1.clear();
/*     */     
/* 121 */     arrayList1.add(new MenuElement_HoverElement_Type_Line());
/* 122 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 123 */     arrayList1.clear();
/*     */     
/* 125 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyIncome != 0.0F) {
/* 126 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 127 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 128 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 137 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.TaxEfficiency != 0.0F) {
/* 138 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.TaxEfficiency, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 139 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 140 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProductionEfficiency != 0.0F) {
/* 150 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProductionEfficiency, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 151 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 152 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProvinceMaintenance != 0.0F) {
/* 162 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ProvinceMaintenance, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 163 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 164 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 173 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MaxManpower != 0.0F) {
/* 174 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MaxManpower > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MaxManpower, 1), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 175 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 176 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 185 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseManpowerCost != 0.0F) {
/* 186 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 187 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 188 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 197 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.RecruitmentTime != 0.0F) {
/* 198 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 199 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 200 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 209 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Research != 0.0F) {
/* 210 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Research > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Research, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 211 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 212 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 221 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ResearchPoints != 0.0F) {
/* 222 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ResearchPoints > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ResearchPoints, 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 223 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 224 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Devastation != 0.0F) {
/* 234 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Devastation") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Devastation > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.Devastation * 100.0F, 100) + "%", Images.devastation, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 235 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 236 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 245 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralCost != 0.0F) {
/* 246 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralCost * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 247 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 248 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 257 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ConstructionCost != 0.0F) {
/* 258 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ConstructionCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 259 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 260 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 269 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost != 0.0F) {
/* 270 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdministrationBuildingsCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 271 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 272 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 281 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost != 0.0F) {
/* 282 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryBuildingsCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 283 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 284 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 293 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.EconomyBuildingsCost != 0.0F) {
/* 294 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("EconomyBuildingsCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.EconomyBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 295 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 296 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 305 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.InvestInEconomyCost != 0.0F) {
/* 306 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 307 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 308 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 317 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost != 0.0F) {
/* 318 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 319 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 320 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 329 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost != 0.0F) {
/* 330 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 331 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 332 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 341 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost != 0.0F) {
/* 342 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 343 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 344 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 353 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ImproveRelationsModifier != 0.0F) {
/* 354 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ImproveRelationsModifier") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ImproveRelationsModifier > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.ImproveRelationsModifier, 100) + "%", Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 355 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 356 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 365 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.LoanInterest != 0.0F) {
/* 366 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LoanInterest") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.LoanInterest > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.LoanInterest, 100) + "%", Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 367 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 368 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 377 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyLegacy != 0.0F) {
/* 378 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(this.iCivID)).ruler.rulerBonuses.MonthlyLegacy, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 379 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 380 */       arrayList1.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 389 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsAttack != 0) {
/* 390 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsAttack > 0) ? "+" : "") + (Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsAttack, Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 391 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 392 */       arrayList1.clear();
/*     */     } 
/* 394 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsDefense != 0) {
/* 395 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsDefense > 0) ? "+" : "") + (Game.getCiv(this.iCivID)).ruler.rulerBonuses.UnitsDefense, Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 396 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 397 */       arrayList1.clear();
/*     */     } 
/* 399 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralAttack != 0) {
/* 400 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralAttack > 0) ? "+" : "") + (Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralAttack, Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 401 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 402 */       arrayList1.clear();
/*     */     } 
/* 404 */     if ((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralDefense != 0) {
/* 405 */       arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", (((Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralDefense > 0) ? "+" : "") + (Game.getCiv(this.iCivID)).ruler.rulerBonuses.GeneralDefense, Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 406 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 407 */       arrayList1.clear();
/*     */     } 
/*     */     
/* 410 */     if (Game.menuManager.getInGame()) {
/* 411 */       arrayList1.add(new MenuElement_HoverElement_Type_Empty());
/* 412 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 413 */       arrayList1.clear();
/*     */       
/* 415 */       arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 416 */       arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/* 417 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 418 */       arrayList1.clear();
/*     */       
/* 420 */       this.menuElementHover = new MenuElement_Hover(arrayList, true);
/*     */     } else {
/*     */       
/* 423 */       this.menuElementHover = new MenuElement_Hover(arrayList);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean paramBoolean) {
/* 429 */     return Colors.getColorButtonHover(paramBoolean, getIsHovered());
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonRuler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */