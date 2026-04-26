/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Formable;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsFlags;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Court_Stats
/*     */   extends Menu
/*     */ {
/*     */   public InGame_Court_Stats() {
/*  53 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  55 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  56 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  58 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  61 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  62 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  64 */     int buttonYPadding = CFG.PADDING * 2;
/*  65 */     int buttonX = paddingLeft;
/*  66 */     int buttonY = CFG.PADDING;
/*     */ 
/*     */     
/*  69 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  72 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  73 */             Game.menuManager.rebuildInGame_Court();
/*  74 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */ 
/*     */ 
/*     */             
/*  78 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  83 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  84 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  86 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  87 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  88 */             nElements.add(new MenuElement_HoverElement(nData));
/*  89 */             nData.clear();
/*     */             
/*  91 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  96 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/*  99 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/* 107 */     int statW = menuWidth - paddingLeft * 2;
/* 108 */     int statH = CFG.BUTTON_HEIGHT3;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     buttonY += CFG.PADDING;
/*     */     
/* 115 */     buttonX = paddingLeft2;
/*     */     
/* 117 */     menuElements.add(new ButtonFlag(Game.player.iCivID, buttonX, buttonY, true)
/*     */         {
/*     */           public int getFlagCivID() {
/* 120 */             return Game.player.iCivID;
/*     */           }
/*     */         });
/*     */     
/* 124 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 126 */     int bHeight = (ButtonFlag_Formable.getButtonHeight() - CFG.PADDING) / 2;
/*     */ 
/*     */     
/* 129 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.getCiv(Game.player.iCivID).getCivName(), buttonX, buttonY, menuWidth - buttonX - paddingLeft2, bHeight)
/*     */         {
/*     */         
/*     */         });
/* 133 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 134 */           .get("Provinces") + ": ", 
/* 135 */           CFG.getNumberWithSpaces("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces()), Images.provinces, buttonX, buttonY + bHeight + CFG.PADDING, menuWidth - buttonX - paddingLeft2, bHeight, maxIconW)
/*     */         {
/*     */ 
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 141 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */         });
/*     */     
/* 145 */     buttonX = paddingLeft;
/* 146 */     buttonY += ButtonFlag_Formable.getButtonHeight() + CFG.PADDING;
/*     */     
/* 148 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2, menuWidth - paddingLeft * 2, ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2));
/*     */     
/* 150 */     buttonY += CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 154 */     float tValue = (Game.getCiv(Game.player.iCivID).getNumOfProvinces() / Math.max(1, Game.player.playerStats.startingProvinces) - 1.0F) * 100.0F;
/* 155 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 156 */           .get("Provinces") + ": ", (
/* 157 */           (tValue > 0.0F) ? "+" : "") + CFG.getPrecision2(tValue, 100) + "%", Images.provinces, buttonX, buttonY, statW, statH, maxIconW)
/*     */         {
/*     */ 
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 163 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 168 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 169 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 171 */             float tValue = (Game.getCiv(Game.player.iCivID).getNumOfProvinces() / Math.max(1, Game.player.playerStats.startingProvinces) - 1.0F) * 100.0F;
/*     */             
/* 173 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", ((tValue > 0.0F) ? "+" : "") + CFG.getPrecision2(tValue, 100) + "%", Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 174 */             nElements.add(new MenuElement_HoverElement(nData));
/* 175 */             nData.clear();
/*     */             
/* 177 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 178 */             nElements.add(new MenuElement_HoverElement(nData));
/* 179 */             nData.clear();
/*     */             
/* 181 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game_Calendar.getDate_ByTurnID(1), Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 182 */             nElements.add(new MenuElement_HoverElement(nData));
/* 183 */             nData.clear();
/*     */             
/* 185 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.player.playerStats.startingProvinces), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 186 */             nElements.add(new MenuElement_HoverElement(nData));
/* 187 */             nData.clear();
/*     */             
/* 189 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 190 */             nElements.add(new MenuElement_HoverElement(nData));
/* 191 */             nData.clear();
/*     */             
/* 193 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game_Calendar.getCurrentDate(), Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 194 */             nElements.add(new MenuElement_HoverElement(nData));
/* 195 */             nData.clear();
/*     */             
/* 197 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 198 */             nElements.add(new MenuElement_HoverElement(nData));
/* 199 */             nData.clear();
/*     */ 
/*     */             
/* 202 */             if (Game_Calendar.TURN_ID != 1) {
/* 203 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 204 */               nElements.add(new MenuElement_HoverElement(nData));
/* 205 */               nData.clear();
/*     */               
/* 207 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("PlayingTime") + ": ", Game_Calendar.getNumOfDates_ByTurnID(1), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_RIGHT));
/* 208 */               nElements.add(new MenuElement_HoverElement(nData));
/* 209 */               nData.clear();
/*     */             } 
/*     */             
/* 212 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 215 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 218 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 219 */           .get("PlayingTime") + ": ", 
/* 220 */           Game_Calendar.getNumOfDates_ByTurnID(1), Images.time, buttonX, buttonY, statW, statH, maxIconW)
/*     */         {
/*     */ 
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 226 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */         });
/* 229 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 233 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/* 234 */     buttonX = paddingLeft + CFG.PADDING;
/*     */     
/* 236 */     PieChart_Data nPieChartData = new PieChart_Data();
/*     */     
/* 238 */     List<Integer> pieCivs = new ArrayList<>();
/* 239 */     List<Integer> pieData = new ArrayList<>();
/*     */     
/* 241 */     Civilization civ = Game.getCiv(Game.player.iCivID);
/*     */     int i;
/* 243 */     for (i = 0; i < civ.getNumOfProvinces(); i++) {
/* 244 */       for (int j = 0; j < Game.getProvince(civ.getProvinceID(i)).getPopulationSize(); j++) {
/* 245 */         boolean added = false;
/*     */         
/* 247 */         for (int k = pieCivs.size() - 1; k >= 0; k--) {
/* 248 */           if (((Integer)pieCivs.get(k)).equals(Integer.valueOf(Game.getProvince(civ.getProvinceID(i)).getPopulationCivID(j)))) {
/* 249 */             pieData.set(k, Integer.valueOf(((Integer)pieData.get(k)).intValue() + Game.getProvince(civ.getProvinceID(i)).getPopulationID(j)));
/* 250 */             added = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 255 */         if (!added) {
/* 256 */           pieCivs.add(Integer.valueOf(Game.getProvince(civ.getProvinceID(i)).getPopulationCivID(j)));
/* 257 */           pieData.add(Integer.valueOf(Game.getProvince(civ.getProvinceID(i)).getPopulationID(j)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 262 */     for (i = pieCivs.size() - 1; i >= 0; i--) {
/* 263 */       nPieChartData.addPieChartValues(new PieChart_Value(((Integer)pieCivs.get(i)).intValue(), ((Integer)pieData.get(i)).intValue()));
/*     */     }
/*     */     
/* 266 */     int pieDim = buttonH * 3 + CFG.PADDING * 2;
/* 267 */     menuElements.add(new PieChart_WithStatsFlags(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 270 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 271 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 272 */             oSB.setColor(Color.WHITE);
/*     */             
/* 274 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 278 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - this.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 283 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 284 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 286 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 287 */             nElements.add(new MenuElement_HoverElement(nData));
/* 288 */             nData.clear();
/*     */             
/* 290 */             for (int i = 0; i < this.pieChartData.getPieChartValuesSize(); i++) {
/* 291 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.pieChartData.getCivID(i)).getCivName() + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getValue(), 1)), this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 292 */               nElements.add(new MenuElement_HoverElement(nData));
/* 293 */               nData.clear();
/*     */             } 
/*     */             
/* 296 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 304 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/*     */     
/* 306 */     int c0W = menuWidth - paddingLeft - buttonX;
/*     */ 
/*     */     
/* 309 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(CFG.getNumberWithSpaces("" + Game.getCiv(Game.player.iCivID).getPopulationTotal()), Images.population, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 312 */             return Colors.getColorPopulation(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 317 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 318 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 320 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(Game.player.iCivID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 321 */             nElements.add(new MenuElement_HoverElement(nData));
/* 322 */             nData.clear();
/*     */             
/* 324 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 327 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 329 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getAverageGrowthRate(), 100) + "%", Images.populationGrowth, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 332 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 333 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 335 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GrowthRate") + ": ", CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getAverageGrowthRate(), 100) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 336 */             nElements.add(new MenuElement_HoverElement(nData));
/* 337 */             nData.clear();
/*     */             
/* 339 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 342 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 344 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(CFG.getNumberWithSpaces("" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpowerMax, 1)), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 347 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 348 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 350 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpowerMax, 1)), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 351 */             nElements.add(new MenuElement_HoverElement(nData));
/* 352 */             nData.clear();
/*     */             
/* 354 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 357 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 359 */     buttonX = paddingLeft;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 365 */     double tValuePop = (((float)Game.getCiv(Game.player.iCivID).getPopulationTotal() / (float)Math.max(200L, Game.player.playerStats.startingPopulation) - 1.0F) * 100.0F);
/* 366 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 367 */           .get("Population") + ": ", (
/* 368 */           (tValuePop > 0.0D) ? "+" : "") + CFG.getPrecision2(tValuePop, 100) + "%", Images.population, buttonX, buttonY, statW, statH, maxIconW)
/*     */         {
/*     */ 
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 374 */             return Colors.HOVER_RIGHT;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 379 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 380 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 382 */             double tValue = (((float)Game.getCiv(Game.player.iCivID).getPopulationTotal() / (float)Math.max(200L, Game.player.playerStats.startingPopulation) - 1.0F) * 100.0F);
/*     */             
/* 384 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", ((tValue > 0.0D) ? "+" : "") + CFG.getPrecision2(tValue, 100) + "%", Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 385 */             nElements.add(new MenuElement_HoverElement(nData));
/* 386 */             nData.clear();
/*     */             
/* 388 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 389 */             nElements.add(new MenuElement_HoverElement(nData));
/* 390 */             nData.clear();
/*     */             
/* 392 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game_Calendar.getDate_ByTurnID(1), Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 393 */             nElements.add(new MenuElement_HoverElement(nData));
/* 394 */             nData.clear();
/*     */             
/* 396 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.player.playerStats.startingPopulation), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 397 */             nElements.add(new MenuElement_HoverElement(nData));
/* 398 */             nData.clear();
/*     */             
/* 400 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 401 */             nElements.add(new MenuElement_HoverElement(nData));
/* 402 */             nData.clear();
/*     */             
/* 404 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game_Calendar.getCurrentDate(), Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 405 */             nElements.add(new MenuElement_HoverElement(nData));
/* 406 */             nData.clear();
/*     */             
/* 408 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(Game.player.iCivID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 409 */             nElements.add(new MenuElement_HoverElement(nData));
/* 410 */             nData.clear();
/*     */ 
/*     */             
/* 413 */             if (Game_Calendar.TURN_ID != 1) {
/* 414 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 415 */               nElements.add(new MenuElement_HoverElement(nData));
/* 416 */               nData.clear();
/*     */               
/* 418 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("PlayingTime") + ": ", Game_Calendar.getNumOfDates_ByTurnID(1), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_RIGHT));
/* 419 */               nElements.add(new MenuElement_HoverElement(nData));
/* 420 */               nData.clear();
/*     */             } 
/*     */             
/* 423 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 426 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 428 */     buttonY += CFG.PADDING;
/*     */     
/* 430 */     menuElements.add(new Graph(Game.lang.get("Population"), Game.lang.get("Population"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, (menuWidth - paddingLeft * 2) * 4 / 10, true, 1, Graph.GraphType.PLAYER_POPULATION, false));
/* 431 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 436 */     tValue = (Game.getCiv(Game.player.iCivID).getEconomyTotal() / Math.max(1.0F, Game.player.playerStats.startingEconomy) - 1.0F) * 100.0F;
/* 437 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 438 */           .get("Economy") + ": ", (
/* 439 */           (tValue > 0.0F) ? "+" : "") + CFG.getPrecision2(tValue, 100) + "%", Game_Calendar.IMG_ECONOMY, buttonX, buttonY, statW, statH, maxIconW)
/*     */         {
/*     */ 
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 445 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 450 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 451 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 453 */             float tValue = (Game.getCiv(Game.player.iCivID).getEconomyTotal() / Math.max(1.0F, Game.player.playerStats.startingEconomy) - 1.0F) * 100.0F;
/*     */             
/* 455 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", ((tValue > 0.0F) ? "+" : "") + CFG.getPrecision2(tValue, 100) + "%", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 456 */             nElements.add(new MenuElement_HoverElement(nData));
/* 457 */             nData.clear();
/*     */             
/* 459 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 460 */             nElements.add(new MenuElement_HoverElement(nData));
/* 461 */             nData.clear();
/*     */             
/* 463 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game_Calendar.getDate_ByTurnID(1), Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 464 */             nElements.add(new MenuElement_HoverElement(nData));
/* 465 */             nData.clear();
/*     */             
/* 467 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.player.playerStats.startingEconomy, 10)), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 468 */             nElements.add(new MenuElement_HoverElement(nData));
/* 469 */             nData.clear();
/*     */             
/* 471 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 472 */             nElements.add(new MenuElement_HoverElement(nData));
/* 473 */             nData.clear();
/*     */             
/* 475 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game_Calendar.getCurrentDate(), Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 476 */             nElements.add(new MenuElement_HoverElement(nData));
/* 477 */             nData.clear();
/*     */             
/* 479 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getEconomyTotal(), 10)), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 480 */             nElements.add(new MenuElement_HoverElement(nData));
/* 481 */             nData.clear();
/*     */ 
/*     */             
/* 484 */             if (Game_Calendar.TURN_ID != 1) {
/* 485 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 486 */               nElements.add(new MenuElement_HoverElement(nData));
/* 487 */               nData.clear();
/*     */               
/* 489 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("PlayingTime") + ": ", Game_Calendar.getNumOfDates_ByTurnID(1), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_RIGHT));
/* 490 */               nElements.add(new MenuElement_HoverElement(nData));
/* 491 */               nData.clear();
/*     */             } 
/*     */             
/* 494 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 497 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 499 */     menuElements.add(new Graph(Game.lang.get("Income"), Game.lang.get("Income"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, (menuWidth - paddingLeft * 2) * 4 / 10, true, 1, Graph.GraphType.PLAYER_INCOME, false));
/* 500 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 502 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 503 */           .get("Wars") + ": ", "" + 
/* 504 */           CFG.getNumberWithSpaces("" + Game.player.playerStats.numOfWars), Images.war, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 507 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 509 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 510 */           .get("RecruitedArmy") + ", " + Game.lang.get("Regiments") + ": ", "" + 
/* 511 */           CFG.getNumberWithSpaces("" + Game.player.playerStats.recruitedRegiments), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 514 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 516 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 517 */           .get("Generals") + ": ", "" + 
/* 518 */           CFG.getPrecision2(Game.player.playerStats.recruitedGenerals, 1), Images.general, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 521 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 523 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 524 */           .get("Advisors") + ": ", "" + 
/* 525 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData3.getRecruitedAdvisors(), 1), Images.council, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 528 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 530 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Provinces"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 531 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 533 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 534 */           .get("ConqueredProvinces") + ": ", "" + 
/* 535 */           CFG.getNumberWithSpaces("" + (Game.getCiv(Game.player.iCivID)).eventsData3.getConqueredProvinces()), Images.provinces, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */ 
/*     */     
/* 539 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 541 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 542 */           .get("IncreasedTaxEfficiency") + ": ", "" + 
/* 543 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getIncreasedTaxEfficiency() / 100.0F, 10), Images.tax, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 546 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 548 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 549 */           .get("InvestedInEconomy") + ": ", "" + 
/* 550 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getInvestedInEconomy() / 100.0F, 10), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 553 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 555 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 556 */           .get("DevelopedInfrastructure") + ": ", "" + 
/* 557 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getDevelopedInfrastructure(), 10), Images.infrastructure, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 560 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 562 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 563 */           .get("IncreasedPopulationGrowthRate") + ": ", "" + 
/* 564 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getIncreasedGrowthRate() / 100.0F, 10), Images.populationGrowth, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 567 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 569 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 570 */           .get("IncreasedManpower") + ": ", "" + 
/* 571 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getIncreasedManpower() / 100.0F, 10), Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 574 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 576 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Buildings"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 577 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 579 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 580 */           .get("BuildingsConstructed") + ": ", "" + 
/* 581 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getBuildingsConstructed(), 1), Images.buildings, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 584 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 586 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 587 */           .get("AdministrativeBuildingsConstructed") + ": ", "" + 
/* 588 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getAdministrativeBuildingsConstructed(), 1), Images.build, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 591 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 593 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 594 */           .get("EconomyBuildingsConstructed") + ": ", "" + 
/* 595 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getEconomyBuildingsConstructed(), 1), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 598 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 600 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 601 */           .get("MilitaryBuildingsConstructed") + ": ", "" + 
/* 602 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getMilitaryBuildingsConstructed(), 1), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 605 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 607 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 608 */           .get("UniqueCapitalBuildingsConstructed") + ": ", "" + 
/* 609 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getCapitalBuildingsConstructed(), 1), Images.capital, buttonX, buttonY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 612 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 617 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("More"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 618 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 621 */     buttonY += CFG.PADDING;
/* 622 */     menuElements.add(new Graph(Game.lang.get("Prestige"), Game.lang.get("Prestige"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, (menuWidth - paddingLeft * 2) * 4 / 10, true, 1, Graph.GraphType.PLAYER_PRESTIGE, false));
/* 623 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 625 */     menuElements.add(new Graph(Game.lang.get("Balance"), Game.lang.get("Balance"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, (menuWidth - paddingLeft * 2) * 4 / 10, true, 1, Graph.GraphType.PLAYER_BALANCE, false));
/* 626 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 629 */     menuY += InGame_CourtOptions.menuH;
/* 630 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 632 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 634 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 636 */     this.drawScrollPositionAlways = false;
/*     */     
/* 638 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Statistics"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 643 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 644 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 647 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 648 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 649 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 651 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 656 */     super.setVisible(visible);
/* 657 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 658 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 663 */     super.onHovered();
/* 664 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Stats.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */