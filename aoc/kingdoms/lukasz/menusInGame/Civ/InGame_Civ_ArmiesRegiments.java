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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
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
/*     */ public class InGame_Civ_ArmiesRegiments
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  48 */   public static long lTime = 0L;
/*  49 */   public static long lTime2 = 0L;
/*     */   
/*  51 */   public static int iSortID = 6;
/*     */   
/*     */   public InGame_Civ_ArmiesRegiments() {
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
/* 128 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.pieChartData.getCivID(i)).getCivName() + ": ", "" + CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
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
/* 225 */             if (InGame_Civ_ArmiesRegiments.iSortID == 0) {
/* 226 */               InGame_Civ_ArmiesRegiments.iSortID = 1;
/*     */             } else {
/* 228 */               InGame_Civ_ArmiesRegiments.iSortID = 0;
/*     */             } 
/*     */             
/* 231 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/* 232 */             InGame_Civ_ArmiesRegiments.lTime = 0L;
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
/* 249 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Discipline"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 255 */             if (InGame_Civ_ArmiesRegiments.iSortID == 2) {
/* 256 */               InGame_Civ_ArmiesRegiments.iSortID = 3;
/*     */             } else {
/* 258 */               InGame_Civ_ArmiesRegiments.iSortID = 2;
/*     */             } 
/*     */             
/* 261 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/* 262 */             InGame_Civ_ArmiesRegiments.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 267 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 268 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 270 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 271 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Discipline"), Colors.HOVER_GOLD));
/* 272 */             nElements.add(new MenuElement_HoverElement(nData));
/* 273 */             nData.clear();
/*     */             
/* 275 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DisciplineSignifiesOrganizationAndCoordinationOfTheArmyInBattleIncreasingUnitsAttack"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 276 */             nElements.add(new MenuElement_HoverElement(nData));
/* 277 */             nData.clear();
/*     */             
/* 279 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 282 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 283 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("RegimentsLimit"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 289 */             if (InGame_Civ_ArmiesRegiments.iSortID == 4) {
/* 290 */               InGame_Civ_ArmiesRegiments.iSortID = 5;
/*     */             } else {
/* 292 */               InGame_Civ_ArmiesRegiments.iSortID = 4;
/*     */             } 
/*     */             
/* 295 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/* 296 */             InGame_Civ_ArmiesRegiments.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 301 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 302 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 304 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 305 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit"), Colors.HOVER_GOLD));
/* 306 */             nElements.add(new MenuElement_HoverElement(nData));
/* 307 */             nData.clear();
/*     */             
/* 309 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 312 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 313 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("MaximumManpower"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 319 */             if (InGame_Civ_ArmiesRegiments.iSortID == 6) {
/* 320 */               InGame_Civ_ArmiesRegiments.iSortID = 7;
/*     */             } else {
/* 322 */               InGame_Civ_ArmiesRegiments.iSortID = 6;
/*     */             } 
/*     */             
/* 325 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/* 326 */             InGame_Civ_ArmiesRegiments.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 331 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 332 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 334 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 335 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumManpower"), Colors.HOVER_GOLD));
/* 336 */             nElements.add(new MenuElement_HoverElement(nData));
/* 337 */             nData.clear();
/*     */             
/* 339 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 343 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 346 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 347 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */ 
/*     */     
/* 350 */     while (!tCivs.isEmpty()) {
/* 351 */       int toAddID = 0;
/*     */       
/* 353 */       if (iSortID == 0) {
/* 354 */         for (int o = 1; o < tCivs.size(); o++) {
/* 355 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 356 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 360 */       } else if (iSortID == 1) {
/* 361 */         for (int o = 1; o < tCivs.size(); o++) {
/* 362 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 363 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 367 */       } else if (iSortID == 2) {
/* 368 */         for (int o = 1; o < tCivs.size(); o++) {
/* 369 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).civBonuses.Discipline < (Game.getCiv(((Integer)tCivs.get(o)).intValue())).civBonuses.Discipline) {
/* 370 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 374 */       } else if (iSortID == 3) {
/* 375 */         for (int o = 1; o < tCivs.size(); o++) {
/* 376 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).civBonuses.Discipline > (Game.getCiv(((Integer)tCivs.get(o)).intValue())).civBonuses.Discipline) {
/* 377 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 381 */       } else if (iSortID == 4) {
/* 382 */         for (int o = 1; o < tCivs.size(); o++) {
/* 383 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iRegimentsLimit < (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iRegimentsLimit) {
/* 384 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 388 */       } else if (iSortID == 5) {
/* 389 */         for (int o = 1; o < tCivs.size(); o++) {
/* 390 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iRegimentsLimit > (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iRegimentsLimit) {
/* 391 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 395 */       } else if (iSortID == 6) {
/* 396 */         for (int o = 1; o < tCivs.size(); o++) {
/* 397 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fManpowerMax < (Game.getCiv(((Integer)tCivs.get(o)).intValue())).fManpowerMax) {
/* 398 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 402 */       } else if (iSortID == 7) {
/* 403 */         for (int o = 1; o < tCivs.size(); o++) {
/* 404 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fManpowerMax > (Game.getCiv(((Integer)tCivs.get(o)).intValue())).fManpowerMax) {
/* 405 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 410 */       buttonX = paddingLeft;
/*     */       
/* 412 */       menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 415 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 416 */                 if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 417 */                   Game.menuManager.rebuildInGame_Civ();
/*     */                 } else {
/*     */                   
/* 420 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                   
/* 422 */                   Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 423 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 430 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 433 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 435 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).civBonuses.Discipline * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 438 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 439 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 441 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 442 */               nElements.add(new MenuElement_HoverElement(nData));
/* 443 */               nData.clear();
/*     */               
/* 445 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Discipline") + ": ", getText(), Images.discipline, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 446 */               nElements.add(new MenuElement_HoverElement(nData));
/* 447 */               nData.clear();
/*     */               
/* 449 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 452 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 454 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getNumberWithSpaces("" + (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iRegimentsLimit), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 457 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 458 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 460 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 461 */               nElements.add(new MenuElement_HoverElement(nData));
/* 462 */               nData.clear();
/*     */               
/* 464 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RegimentsLimit") + ": ", getText(), Images.regimentsLimit, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 465 */               nElements.add(new MenuElement_HoverElement(nData));
/* 466 */               nData.clear();
/*     */               
/* 468 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 473 */               InGame_GraphPopulation.activeModeID = 7;
/* 474 */               Game.menuManager.rebuildInGame_GraphPopulation();
/*     */             }
/*     */           });
/* 477 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 479 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fManpowerMax), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 482 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 483 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 485 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 486 */               nElements.add(new MenuElement_HoverElement(nData));
/* 487 */               nData.clear();
/*     */               
/* 489 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", getText(), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 490 */               nElements.add(new MenuElement_HoverElement(nData));
/* 491 */               nData.clear();
/*     */               
/* 493 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 496 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 498 */       tCivs.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 502 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 504 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 506 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Armies"), false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 509 */             return InGame_Civ_ArmiesRegiments.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 516 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 517 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 520 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 521 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 522 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 524 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 529 */     super.setVisible(visible);
/* 530 */     lTime = CFG.currentTimeMillis;
/* 531 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 536 */     super.actionCloseMenu();
/* 537 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_ArmiesRegiments.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */