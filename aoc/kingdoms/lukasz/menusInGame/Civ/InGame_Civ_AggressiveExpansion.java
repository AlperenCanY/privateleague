/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Graph.InGame_GraphPopulation;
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
/*     */ public class InGame_Civ_AggressiveExpansion
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  48 */   public static long lTime = 0L;
/*  49 */   public static long lTime2 = 0L;
/*     */   
/*  51 */   public static int iSortID = 6;
/*     */   
/*     */   public InGame_Civ_AggressiveExpansion() {
/*  54 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  56 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  58 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  60 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  61 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  63 */     int buttonYPadding = CFG.PADDING * 2;
/*  64 */     int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  65 */     int buttonY = buttonYPadding;
/*     */     
/*  67 */     int buttonH = CFG.BUTTON_HEIGHT3;
/*     */     
/*  69 */     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  70 */       InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*  72 */     else if (InGame_Civ.iActiveCivID <= 0) {
/*  73 */       InGame_Civ.iActiveCivID = Game.player.iCivID;
/*     */     } 
/*     */     
/*  76 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/*  77 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  79 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) / 3.0F);
/*     */ 
/*     */     
/*  82 */     buttonX = paddingLeft + CFG.PADDING;
/*     */     
/*  84 */     List<Integer> tCivs = new ArrayList<>();
/*     */ 
/*     */ 
/*     */     
/*  88 */     PieChart_Data nPieChartData = new PieChart_Data();
/*     */     
/*  90 */     double maxManpower = 0.0D;
/*     */     
/*  92 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  93 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*  94 */         tCivs.add(Integer.valueOf(i));
/*  95 */         nPieChartData.addPieChartValues(new PieChart_Value(i, (int)(Game.getCiv(i)).fManpowerMax));
/*     */         
/*  97 */         if ((Game.getCiv(i)).fManpowerMax > maxManpower) {
/*  98 */           maxManpower = (Game.getCiv(i)).fManpowerMax;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 103 */     int pieDim = buttonH * 2 + CFG.PADDING;
/* 104 */     menuElements.add(new PieChart_WithStatsFlags(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 107 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 108 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 109 */             oSB.setColor(Color.WHITE);
/*     */             
/* 111 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 115 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 120 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 121 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 123 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("MaximumManpower"), Colors.HOVER_GOLD));
/* 124 */             nElements.add(new MenuElement_HoverElement(nData));
/* 125 */             nData.clear();
/*     */             
/* 127 */             for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 128 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.pieChartData.getCivID(i)).getCivName() + ": ", "" + CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 1), this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 129 */               nElements.add(new MenuElement_HoverElement(nData));
/* 130 */               nData.clear();
/*     */             } 
/*     */             
/* 133 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 141 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/*     */     
/* 143 */     c0W = menuWidth - paddingLeft - buttonX;
/*     */     
/* 145 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 146 */           .get("Civilizations") + ": ", "" + tCivs
/* 147 */           .size(), Images.council, buttonX, buttonY, c0W, buttonH, 
/*     */           
/* 149 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement() {
/* 152 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorBonus() {
/* 157 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 162 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 163 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 165 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 166 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 167 */             nElements.add(new MenuElement_HoverElement(nData));
/* 168 */             nData.clear();
/*     */             
/* 170 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Civilizations") + ": ", this.sText2, Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 171 */             nElements.add(new MenuElement_HoverElement(nData));
/* 172 */             nData.clear();
/*     */             
/* 174 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 177 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 179 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 180 */           .get("MaximumManpower") + ": ", "" + 
/* 181 */           CFG.getNumberWithSpaces("" + (int)maxManpower), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, c0W, buttonH, 
/*     */           
/* 183 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement() {
/* 186 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 191 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 192 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 194 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 195 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 196 */             nElements.add(new MenuElement_HoverElement(nData));
/* 197 */             nData.clear();
/*     */             
/* 199 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", this.sText2, Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 200 */             nElements.add(new MenuElement_HoverElement(nData));
/* 201 */             nData.clear();
/*     */             
/* 203 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 206 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 217 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 219 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 225 */             if (InGame_Civ_AggressiveExpansion.iSortID == 0) {
/* 226 */               InGame_Civ_AggressiveExpansion.iSortID = 1;
/*     */             } else {
/* 228 */               InGame_Civ_AggressiveExpansion.iSortID = 0;
/*     */             } 
/*     */             
/* 231 */             Game.menuManager.rebuildInGame_Civ_AggressiveExpansion();
/* 232 */             InGame_Civ_AggressiveExpansion.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 237 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 238 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 240 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 241 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 242 */             nElements.add(new MenuElement_HoverElement(nData));
/* 243 */             nData.clear();
/*     */             
/* 245 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 248 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 249 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("MaximumManpower"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 255 */             if (InGame_Civ_AggressiveExpansion.iSortID == 2) {
/* 256 */               InGame_Civ_AggressiveExpansion.iSortID = 3;
/*     */             } else {
/* 258 */               InGame_Civ_AggressiveExpansion.iSortID = 2;
/*     */             } 
/*     */             
/* 261 */             Game.menuManager.rebuildInGame_Civ_AggressiveExpansion();
/* 262 */             InGame_Civ_AggressiveExpansion.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 267 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 268 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 270 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 271 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumManpower"), Colors.HOVER_GOLD));
/* 272 */             nElements.add(new MenuElement_HoverElement(nData));
/* 273 */             nData.clear();
/*     */             
/* 275 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 278 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 279 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("WarWeariness"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 285 */             if (InGame_Civ_AggressiveExpansion.iSortID == 4) {
/* 286 */               InGame_Civ_AggressiveExpansion.iSortID = 5;
/*     */             } else {
/* 288 */               InGame_Civ_AggressiveExpansion.iSortID = 4;
/*     */             } 
/*     */             
/* 291 */             Game.menuManager.rebuildInGame_Civ_AggressiveExpansion();
/* 292 */             InGame_Civ_AggressiveExpansion.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 297 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 298 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 300 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 301 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("WarWeariness"), Colors.HOVER_GOLD));
/* 302 */             nElements.add(new MenuElement_HoverElement(nData));
/* 303 */             nData.clear();
/*     */             
/* 305 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 308 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 309 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("AggressiveExpansion"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 315 */             if (InGame_Civ_AggressiveExpansion.iSortID == 6) {
/* 316 */               InGame_Civ_AggressiveExpansion.iSortID = 7;
/*     */             } else {
/* 318 */               InGame_Civ_AggressiveExpansion.iSortID = 6;
/*     */             } 
/*     */             
/* 321 */             Game.menuManager.rebuildInGame_Civ_AggressiveExpansion();
/* 322 */             InGame_Civ_AggressiveExpansion.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 327 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 328 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 330 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 331 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AggressiveExpansion"), Colors.HOVER_GOLD));
/* 332 */             nElements.add(new MenuElement_HoverElement(nData));
/* 333 */             nData.clear();
/*     */             
/* 335 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 339 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 342 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 343 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */ 
/*     */     
/* 346 */     while (!tCivs.isEmpty()) {
/* 347 */       int toAddID = 0;
/*     */       
/* 349 */       if (iSortID == 0) {
/* 350 */         for (int o = 1; o < tCivs.size(); o++) {
/* 351 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 352 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 356 */       } else if (iSortID == 1) {
/* 357 */         for (int o = 1; o < tCivs.size(); o++) {
/* 358 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 359 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 363 */       } else if (iSortID == 2) {
/* 364 */         for (int o = 1; o < tCivs.size(); o++) {
/* 365 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fManpowerMax < (Game.getCiv(((Integer)tCivs.get(o)).intValue())).fManpowerMax) {
/* 366 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 370 */       } else if (iSortID == 3) {
/* 371 */         for (int o = 1; o < tCivs.size(); o++) {
/* 372 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fManpowerMax > (Game.getCiv(((Integer)tCivs.get(o)).intValue())).fManpowerMax) {
/* 373 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 377 */       } else if (iSortID == 4) {
/* 378 */         for (int o = 1; o < tCivs.size(); o++) {
/* 379 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getWarWeariness() < Game.getCiv(((Integer)tCivs.get(o)).intValue()).getWarWeariness()) {
/* 380 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 384 */       } else if (iSortID == 5) {
/* 385 */         for (int o = 1; o < tCivs.size(); o++) {
/* 386 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getWarWeariness() > Game.getCiv(((Integer)tCivs.get(o)).intValue()).getWarWeariness()) {
/* 387 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 391 */       } else if (iSortID == 6) {
/* 392 */         for (int o = 1; o < tCivs.size(); o++) {
/* 393 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getAggressiveExpansion() < Game.getCiv(((Integer)tCivs.get(o)).intValue()).getAggressiveExpansion()) {
/* 394 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 398 */       } else if (iSortID == 7) {
/* 399 */         for (int o = 1; o < tCivs.size(); o++) {
/* 400 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getAggressiveExpansion() > Game.getCiv(((Integer)tCivs.get(o)).intValue()).getAggressiveExpansion()) {
/* 401 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 406 */       buttonX = paddingLeft;
/*     */       
/* 408 */       menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 411 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 412 */                 if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 413 */                   Game.menuManager.rebuildInGame_Civ();
/*     */                 } else {
/*     */                   
/* 416 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                   
/* 418 */                   Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 419 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 426 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 429 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 431 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fManpowerMax), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 434 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 435 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 437 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 438 */               nElements.add(new MenuElement_HoverElement(nData));
/* 439 */               nData.clear();
/*     */               
/* 441 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", getText(), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 442 */               nElements.add(new MenuElement_HoverElement(nData));
/* 443 */               nData.clear();
/*     */               
/* 445 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 448 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 450 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getWarWeariness(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 453 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 454 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 456 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 457 */               nElements.add(new MenuElement_HoverElement(nData));
/* 458 */               nData.clear();
/*     */               
/* 460 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WarWeariness") + ": ", getText(), Images.weariness, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 461 */               nElements.add(new MenuElement_HoverElement(nData));
/* 462 */               nData.clear();
/*     */               
/* 464 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 469 */               InGame_GraphPopulation.activeModeID = 7;
/* 470 */               Game.menuManager.rebuildInGame_GraphPopulation();
/*     */             }
/*     */           });
/* 473 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 475 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getAggressiveExpansion(), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 478 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 479 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 481 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 482 */               nElements.add(new MenuElement_HoverElement(nData));
/* 483 */               nData.clear();
/*     */               
/* 485 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + ": ", getText(), Images.aggressiveExpansion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 486 */               nElements.add(new MenuElement_HoverElement(nData));
/* 487 */               nData.clear();
/*     */               
/* 489 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 492 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 494 */       tCivs.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 498 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 500 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 502 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Civilizations"), false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 505 */             return InGame_Civ_AggressiveExpansion.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 512 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 513 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 516 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 517 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 518 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 520 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 525 */     super.setVisible(visible);
/* 526 */     lTime = CFG.currentTimeMillis;
/* 527 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 532 */     super.actionCloseMenu();
/* 533 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_AggressiveExpansion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */