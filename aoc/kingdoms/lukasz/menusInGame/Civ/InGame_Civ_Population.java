/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsFlags;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Ranking;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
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
/*     */ public class InGame_Civ_Population
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  48 */   public static long lTime = 0L;
/*  49 */   public static long lTime2 = 0L;
/*     */   
/*  51 */   public static int iSortID = 2;
/*     */   
/*     */   public static boolean goBackToRank = false;
/*     */   
/*     */   public InGame_Civ_Population() {
/*  56 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  58 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  60 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  62 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  63 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  65 */     int buttonYPadding = CFG.PADDING * 2;
/*  66 */     int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  67 */     int buttonY = buttonYPadding;
/*     */     
/*  69 */     int buttonH = CFG.BUTTON_HEIGHT3;
/*     */     
/*  71 */     if (goBackToRank) {
/*  72 */       if (InGame_Civ.iActiveCivID <= 0) {
/*  73 */         InGame_Civ.iActiveCivID = Game.player.iCivID;
/*     */       
/*     */       }
/*     */     }
/*  77 */     else if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  78 */       InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*  80 */     else if (InGame_Civ.iActiveCivID <= 0) {
/*  81 */       InGame_Civ.iActiveCivID = Game.player.iCivID;
/*     */     } 
/*     */ 
/*     */     
/*  85 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/*  86 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  88 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) / 3.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 174 */     buttonX = paddingLeft + CFG.PADDING;
/*     */     
/* 176 */     PieChart_Data nPieChartData = new PieChart_Data();
/*     */     
/* 178 */     List<Integer> pieCivs = new ArrayList<>();
/* 179 */     List<Integer> pieData = new ArrayList<>();
/*     */     
/* 181 */     Civilization civ = Game.getCiv(InGame_Civ.iActiveCivID);
/*     */     int i;
/* 183 */     for (i = 0; i < civ.getNumOfProvinces(); i++) {
/* 184 */       for (int k = 0; k < Game.getProvince(civ.getProvinceID(i)).getPopulationSize(); k++) {
/* 185 */         boolean added = false;
/*     */         
/* 187 */         for (int m = pieCivs.size() - 1; m >= 0; m--) {
/* 188 */           if (((Integer)pieCivs.get(m)).equals(Integer.valueOf(Game.getProvince(civ.getProvinceID(i)).getPopulationCivID(k)))) {
/* 189 */             pieData.set(m, Integer.valueOf(((Integer)pieData.get(m)).intValue() + Game.getProvince(civ.getProvinceID(i)).getPopulationID(k)));
/* 190 */             added = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 195 */         if (!added) {
/* 196 */           pieCivs.add(Integer.valueOf(Game.getProvince(civ.getProvinceID(i)).getPopulationCivID(k)));
/* 197 */           pieData.add(Integer.valueOf(Game.getProvince(civ.getProvinceID(i)).getPopulationID(k)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 202 */     for (i = pieCivs.size() - 1; i >= 0; i--) {
/* 203 */       nPieChartData.addPieChartValues(new PieChart_Value(((Integer)pieCivs.get(i)).intValue(), ((Integer)pieData.get(i)).intValue()));
/*     */     }
/*     */     
/* 206 */     int pieDim = buttonH * 3 + CFG.PADDING * 2;
/* 207 */     menuElements.add(new PieChart_WithStatsFlags(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 210 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 211 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 212 */             oSB.setColor(Color.WHITE);
/*     */             
/* 214 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 218 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 223 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 224 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 226 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 227 */             nElements.add(new MenuElement_HoverElement(nData));
/* 228 */             nData.clear();
/*     */             
/* 230 */             for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 231 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.pieChartData.getCivID(i)).getCivName() + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getValue(), 1)), this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 232 */               nElements.add(new MenuElement_HoverElement(nData));
/* 233 */               nData.clear();
/*     */             } 
/*     */             
/* 236 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 244 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/*     */     
/* 246 */     c0W = menuWidth - paddingLeft - buttonX;
/*     */ 
/*     */     
/* 249 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getPopulationTotal()), Images.population, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 252 */             if (InGame_Civ_Population.goBackToRank) {
/* 253 */               InGame_Ranking.sSearch = "";
/* 254 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*     */             } else {
/* 256 */               Game.menuManager.rebuildInGame_Civ();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 262 */             return Colors.getColorPopulation(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 267 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 268 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 270 */             if (InGame_Civ_Population.goBackToRank) {
/* 271 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 272 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
/* 273 */               nElements.add(new MenuElement_HoverElement(nData));
/* 274 */               nData.clear();
/*     */             } else {
/* 276 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 277 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 278 */               nElements.add(new MenuElement_HoverElement(nData));
/* 279 */               nData.clear();
/*     */             } 
/*     */             
/* 282 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 283 */             nElements.add(new MenuElement_HoverElement(nData));
/* 284 */             nData.clear();
/*     */             
/* 286 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 289 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 291 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getAverageGrowthRate(), 100) + "%", Images.populationGrowth, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/* 294 */             if (InGame_Civ_Population.goBackToRank) {
/* 295 */               InGame_Ranking.sSearch = "";
/* 296 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*     */             } else {
/* 298 */               Game.menuManager.rebuildInGame_Civ();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 304 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 305 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 307 */             if (InGame_Civ_Population.goBackToRank) {
/* 308 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 309 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
/* 310 */               nElements.add(new MenuElement_HoverElement(nData));
/* 311 */               nData.clear();
/*     */             } else {
/* 313 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 314 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 315 */               nElements.add(new MenuElement_HoverElement(nData));
/* 316 */               nData.clear();
/*     */             } 
/*     */             
/* 319 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GrowthRate") + ": ", CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getAverageGrowthRate(), 100) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 320 */             nElements.add(new MenuElement_HoverElement(nData));
/* 321 */             nData.clear();
/*     */             
/* 323 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 326 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 328 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(CFG.getNumberWithSpaces("" + CFG.getPrecision2((Game.getCiv(InGame_Civ.iActiveCivID)).fManpowerMax, 1)), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/* 331 */             if (InGame_Civ_Population.goBackToRank) {
/* 332 */               InGame_Ranking.sSearch = "";
/* 333 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*     */             } else {
/* 335 */               Game.menuManager.rebuildInGame_Civ();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 341 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 342 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 344 */             if (InGame_Civ_Population.goBackToRank) {
/* 345 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 346 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
/* 347 */               nElements.add(new MenuElement_HoverElement(nData));
/* 348 */               nData.clear();
/*     */             } else {
/* 350 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 351 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 352 */               nElements.add(new MenuElement_HoverElement(nData));
/* 353 */               nData.clear();
/*     */             } 
/*     */             
/* 356 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2((Game.getCiv(InGame_Civ.iActiveCivID)).fManpowerMax, 1)), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 357 */             nElements.add(new MenuElement_HoverElement(nData));
/* 358 */             nData.clear();
/*     */             
/* 360 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 363 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 386 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 388 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 394 */             if (InGame_Civ_Population.iSortID == 0) {
/* 395 */               InGame_Civ_Population.iSortID = 1;
/*     */             } else {
/* 397 */               InGame_Civ_Population.iSortID = 0;
/*     */             } 
/*     */             
/* 400 */             Game.menuManager.rebuildInGame_Civ_Population();
/* 401 */             InGame_Civ_Population.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 406 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 407 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 409 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 410 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 411 */             nElements.add(new MenuElement_HoverElement(nData));
/* 412 */             nData.clear();
/*     */             
/* 414 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 417 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 418 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 424 */             if (InGame_Civ_Population.iSortID == 2) {
/* 425 */               InGame_Civ_Population.iSortID = 3;
/*     */             } else {
/* 427 */               InGame_Civ_Population.iSortID = 2;
/*     */             } 
/*     */             
/* 430 */             Game.menuManager.rebuildInGame_Civ_Population();
/* 431 */             InGame_Civ_Population.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 436 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 437 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 439 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 440 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 441 */             nElements.add(new MenuElement_HoverElement(nData));
/* 442 */             nData.clear();
/*     */             
/* 444 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 447 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 448 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("GrowthRate"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 454 */             if (InGame_Civ_Population.iSortID == 4) {
/* 455 */               InGame_Civ_Population.iSortID = 5;
/*     */             } else {
/* 457 */               InGame_Civ_Population.iSortID = 4;
/*     */             } 
/*     */             
/* 460 */             Game.menuManager.rebuildInGame_Civ_Population();
/* 461 */             InGame_Civ_Population.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 466 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 467 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 469 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 470 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GrowthRate"), Colors.HOVER_GOLD));
/* 471 */             nElements.add(new MenuElement_HoverElement(nData));
/* 472 */             nData.clear();
/*     */             
/* 474 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 477 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 478 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Manpower"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 484 */             if (InGame_Civ_Population.iSortID == 6) {
/* 485 */               InGame_Civ_Population.iSortID = 7;
/*     */             } else {
/* 487 */               InGame_Civ_Population.iSortID = 6;
/*     */             } 
/*     */             
/* 490 */             Game.menuManager.rebuildInGame_Civ_Population();
/* 491 */             InGame_Civ_Population.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 496 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 497 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 499 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 500 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumManpower"), Colors.HOVER_GOLD));
/* 501 */             nElements.add(new MenuElement_HoverElement(nData));
/* 502 */             nData.clear();
/*     */             
/* 504 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 508 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 511 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 512 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */ 
/*     */     
/* 515 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 517 */     for (int j = 0; j < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); j++) {
/* 518 */       if (!Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(j)).isOccupied()) {
/* 519 */         tProvinces.add(Integer.valueOf(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(j)));
/*     */       }
/*     */     } 
/*     */     
/* 523 */     while (tProvinces.size() > 0) {
/* 524 */       int toAddID = 0;
/*     */       
/* 526 */       if (iSortID == 0) {
/* 527 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 528 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 529 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 533 */       } else if (iSortID == 1) {
/* 534 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 535 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 536 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 540 */       } else if (iSortID == 2) {
/* 541 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 542 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal()) {
/* 543 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 547 */       } else if (iSortID == 3) {
/* 548 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 549 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal()) {
/* 550 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 554 */       } else if (iSortID == 4) {
/* 555 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 556 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses()) {
/* 557 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 561 */       } else if (iSortID == 5) {
/* 562 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 563 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses()) {
/* 564 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 568 */       } else if (iSortID == 6) {
/* 569 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 570 */           if (Game.getManpowerMaxFromProvinceManpowerLvl(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getManpowerMaxFromProvinceManpowerLvl(((Integer)tProvinces.get(o)).intValue())) {
/* 571 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 575 */       } else if (iSortID == 7) {
/* 576 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 577 */           if (Game.getManpowerMaxFromProvinceManpowerLvl(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getManpowerMaxFromProvinceManpowerLvl(((Integer)tProvinces.get(o)).intValue())) {
/* 578 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 583 */       buttonX = paddingLeft;
/*     */       
/* 585 */       menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 588 */               if (Game.iActiveProvince == getCurrent()) {
/* 589 */                 Game.menuManager.hideCourtCiv();
/* 590 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 592 */                 Game.setActiveProvinceID(getCurrent());
/* 593 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 594 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 597 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 599 */                 Game.setActiveProvinceID(getCurrent());
/* 600 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 606 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 609 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 611 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 614 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 617 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 619 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses(), 100) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 622 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 625 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 627 */       menuElements.add(new Text_StaticBG_ID("" + Game.getManpowerMaxFromProvinceManpowerLvl(((Integer)tProvinces.get(toAddID)).intValue()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 630 */               this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 633 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 635 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 639 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 641 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 643 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Game.lang.get("Population"), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 646 */             return InGame_Civ.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 651 */             return InGame_Civ_Population.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 658 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 659 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 662 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 663 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 664 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 666 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 671 */     super.setVisible(visible);
/* 672 */     lTime = CFG.currentTimeMillis;
/* 673 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 678 */     super.actionCloseMenu();
/* 679 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_Population.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */