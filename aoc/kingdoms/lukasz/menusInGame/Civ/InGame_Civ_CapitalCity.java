/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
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
/*     */ 
/*     */ public class InGame_Civ_CapitalCity
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  48 */   public static long lTime = 0L;
/*  49 */   public static long lTime2 = 0L;
/*     */   
/*  51 */   public static int iSortID = 4;
/*     */   
/*     */   public InGame_Civ_CapitalCity() {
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
/*  76 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.4F);
/*  77 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/*     */     
/*  79 */     int maxLevel = 0;
/*     */     
/*  81 */     buttonX = paddingLeft + CFG.PADDING;
/*     */     
/*  83 */     List<Integer> tCivs = new ArrayList<>();
/*  84 */     List<Long> tCivsPopulation = new ArrayList<>();
/*     */     
/*  86 */     PieChart_Data nPieChartData = new PieChart_Data();
/*     */     
/*  88 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  89 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*  90 */         tCivs.add(Integer.valueOf(i));
/*  91 */         tCivsPopulation.add(Long.valueOf(Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getPopulationTotal()));
/*  92 */         nPieChartData.addPieChartValues(new PieChart_Value(i, Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getPopulationTotal()));
/*     */         
/*  94 */         if (Game.getCiv(i).getCapitalLevel() > maxLevel) {
/*  95 */           maxLevel = Game.getCiv(i).getCapitalLevel();
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 100 */     int pieDim = buttonH * 2 + CFG.PADDING;
/* 101 */     menuElements.add(new PieChart_WithStatsFlags(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 104 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 105 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 106 */             oSB.setColor(Color.WHITE);
/*     */             
/* 108 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 112 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 117 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 118 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 120 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Capital") + ": " + Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 121 */             nElements.add(new MenuElement_HoverElement(nData));
/* 122 */             nData.clear();
/*     */             
/* 124 */             for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 125 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.pieChartData.getCivID(i)).getCivName() + ": ", "" + CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 126 */               nElements.add(new MenuElement_HoverElement(nData));
/* 127 */               nData.clear();
/*     */             } 
/*     */             
/* 130 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 138 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/*     */     
/* 140 */     int c0W = menuWidth - paddingLeft - buttonX;
/*     */     
/* 142 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 143 */           .get("Civilizations") + ": ", "" + tCivs
/* 144 */           .size(), Images.council, buttonX, buttonY, c0W, buttonH, 
/*     */           
/* 146 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement() {
/* 149 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorBonus() {
/* 154 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 159 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 160 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 162 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 163 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 164 */             nElements.add(new MenuElement_HoverElement(nData));
/* 165 */             nData.clear();
/*     */             
/* 167 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Civilizations") + ": ", this.sText2, Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 168 */             nElements.add(new MenuElement_HoverElement(nData));
/* 169 */             nData.clear();
/*     */             
/* 171 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 174 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 176 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 177 */           .get("Max") + ": ", "" + maxLevel, Images.capital, buttonX, buttonY, c0W, buttonH, 
/*     */ 
/*     */           
/* 180 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement() {
/* 183 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorBonus() {
/* 188 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 193 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 194 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 196 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 197 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 198 */             nElements.add(new MenuElement_HoverElement(nData));
/* 199 */             nData.clear();
/*     */             
/* 201 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumLevelOfCapitalCity") + ": ", this.sText2, Images.capital, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 202 */             nElements.add(new MenuElement_HoverElement(nData));
/* 203 */             nData.clear();
/*     */             
/* 205 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 208 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 219 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 221 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 227 */             if (InGame_Civ_CapitalCity.iSortID == 0) {
/* 228 */               InGame_Civ_CapitalCity.iSortID = 1;
/*     */             } else {
/* 230 */               InGame_Civ_CapitalCity.iSortID = 0;
/*     */             } 
/*     */             
/* 233 */             Game.menuManager.rebuildInGame_Civ_CapitalCity();
/* 234 */             InGame_Civ_CapitalCity.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 239 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 240 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 242 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 243 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 244 */             nElements.add(new MenuElement_HoverElement(nData));
/* 245 */             nData.clear();
/*     */             
/* 247 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 250 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 251 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Capital") + ": " + Game.lang.get("Population"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 257 */             if (InGame_Civ_CapitalCity.iSortID == 2) {
/* 258 */               InGame_Civ_CapitalCity.iSortID = 3;
/*     */             } else {
/* 260 */               InGame_Civ_CapitalCity.iSortID = 2;
/*     */             } 
/*     */             
/* 263 */             Game.menuManager.rebuildInGame_Civ_CapitalCity();
/* 264 */             InGame_Civ_CapitalCity.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 269 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 270 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 272 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 273 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Capital") + ": " + Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 274 */             nElements.add(new MenuElement_HoverElement(nData));
/* 275 */             nData.clear();
/*     */             
/* 277 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 280 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 281 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("CapitalCity") + ": " + Game.lang.get("Level"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 287 */             if (InGame_Civ_CapitalCity.iSortID == 4) {
/* 288 */               InGame_Civ_CapitalCity.iSortID = 5;
/*     */             } else {
/* 290 */               InGame_Civ_CapitalCity.iSortID = 4;
/*     */             } 
/*     */             
/* 293 */             Game.menuManager.rebuildInGame_Civ_CapitalCity();
/* 294 */             InGame_Civ_CapitalCity.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 299 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 300 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 302 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 303 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("CapitalCity") + ": " + Game.lang.get("Level"), Colors.HOVER_GOLD));
/* 304 */             nElements.add(new MenuElement_HoverElement(nData));
/* 305 */             nData.clear();
/*     */             
/* 307 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 311 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 314 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.4F);
/* 315 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/*     */ 
/*     */     
/* 318 */     while (!tCivs.isEmpty()) {
/* 319 */       int toAddID = 0;
/*     */       
/* 321 */       if (iSortID == 0) {
/* 322 */         for (int o = 1; o < tCivs.size(); o++) {
/* 323 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 324 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 328 */       } else if (iSortID == 1) {
/* 329 */         for (int o = 1; o < tCivs.size(); o++) {
/* 330 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 331 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 335 */       } else if (iSortID == 2) {
/* 336 */         for (int o = 1; o < tCivs.size(); o++) {
/* 337 */           if (((Long)tCivsPopulation.get(toAddID)).longValue() < ((Long)tCivsPopulation.get(o)).longValue()) {
/* 338 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 342 */       } else if (iSortID == 3) {
/* 343 */         for (int o = 1; o < tCivs.size(); o++) {
/* 344 */           if (((Long)tCivsPopulation.get(toAddID)).longValue() > ((Long)tCivsPopulation.get(o)).longValue()) {
/* 345 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 349 */       } else if (iSortID == 4) {
/* 350 */         for (int o = 1; o < tCivs.size(); o++) {
/* 351 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCapitalLevel() < Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCapitalLevel()) {
/* 352 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 356 */       } else if (iSortID == 5) {
/* 357 */         for (int o = 1; o < tCivs.size(); o++) {
/* 358 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCapitalLevel() > Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCapitalLevel()) {
/* 359 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 364 */       buttonX = paddingLeft;
/*     */       
/* 366 */       menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 369 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 370 */                 if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 371 */                   Game.menuManager.rebuildInGame_Civ();
/*     */                 } else {
/*     */                   
/* 374 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                   
/* 376 */                   Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 377 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 384 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 387 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 389 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getNumberWithSpaces("" + tCivsPopulation.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 392 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 393 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 395 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 396 */               nElements.add(new MenuElement_HoverElement(nData));
/* 397 */               nData.clear();
/*     */               
/* 399 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Capital") + ", " + Game.lang.get("Population") + ": ", getText(), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 400 */               nElements.add(new MenuElement_HoverElement(nData));
/* 401 */               nData.clear();
/*     */               
/* 403 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 406 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 408 */       menuElements.add(new Text_StaticBG_ID("" + Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(((Integer)tCivs.get(toAddID)).intValue()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 411 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 412 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 414 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 415 */               nElements.add(new MenuElement_HoverElement(nData));
/* 416 */               nData.clear();
/*     */               
/* 418 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CapitalCity") + ": ", Game.lang.get("Level") + ": " + getText(), Images.capital, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 419 */               nElements.add(new MenuElement_HoverElement(nData));
/* 420 */               nData.clear();
/*     */               
/* 422 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 425 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 427 */       tCivs.remove(toAddID);
/* 428 */       tCivsPopulation.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 432 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 434 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 436 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("CapitalCity"), false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 439 */             return InGame_Civ_CapitalCity.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 446 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 447 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 450 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 451 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 452 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 454 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 459 */     super.setVisible(visible);
/* 460 */     lTime = CFG.currentTimeMillis;
/* 461 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 466 */     super.actionCloseMenu();
/* 467 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_CapitalCity.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */