/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusReligion;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsReligion;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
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
/*     */ public class InGame_Civ_Provinces
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  45 */   public static long lTime = 0L;
/*  46 */   public static long lTime2 = 0L;
/*     */   
/*  48 */   public static int iSortID = 2;
/*     */   
/*     */   public InGame_Civ_Provinces() {
/*  51 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  53 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  55 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  57 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  58 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  60 */     int buttonYPadding = CFG.PADDING * 2;
/*  61 */     int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  62 */     int buttonY = buttonYPadding;
/*     */     
/*  64 */     int buttonH = CFG.BUTTON_HEIGHT3;
/*     */     
/*  66 */     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  67 */       InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*  69 */     else if (InGame_Civ.iActiveCivID <= 0) {
/*  70 */       InGame_Civ.iActiveCivID = Game.player.iCivID;
/*     */     } 
/*     */     
/*  73 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.25F);
/*  74 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.25F);
/*     */     
/*  76 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) / 2.0F);
/*     */ 
/*     */ 
/*     */     
/*  80 */     List<Integer> tReligionID = new ArrayList<>();
/*  81 */     List<Long> tPopulation = new ArrayList<>();
/*     */     int i;
/*  83 */     for (i = 0; i < Game.religionManager.getReligionsSize(); i++) {
/*  84 */       tReligionID.add(Integer.valueOf(i));
/*  85 */       tPopulation.add(Long.valueOf(0L));
/*     */     } 
/*     */     
/*  88 */     for (i = 0; i < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); i++) {
/*  89 */       tPopulation.set(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getReligion(), Long.valueOf(((Long)tPopulation.get(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getReligion())).longValue() + Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getPopulationTotal()));
/*     */     }
/*     */     
/*  92 */     PieChart_Data nPieChartData = new PieChart_Data() {
/*     */         public float getPieChartValue_ColorR(int i) {
/*  94 */           return (Game.religionManager.getReligion(getPieChartValue(i).getDataID())).Color[0];
/*     */         }
/*     */         
/*     */         public float getPieChartValue_ColorG(int i) {
/*  98 */           return (Game.religionManager.getReligion(getPieChartValue(i).getDataID())).Color[1];
/*     */         }
/*     */         
/*     */         public float getPieChartValue_ColorB(int i) {
/* 102 */           return (Game.religionManager.getReligion(getPieChartValue(i).getDataID())).Color[2];
/*     */         }
/*     */       };
/*     */     
/* 106 */     for (int j = tReligionID.size() - 1; j >= 0; j--) {
/* 107 */       if ((float)((Long)tPopulation.get(j)).longValue() > 0.001F) {
/* 108 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)tReligionID.get(j)).intValue(), (float)((Long)tPopulation.get(j)).longValue()));
/*     */       }
/*     */     } 
/*     */     
/* 112 */     int pieDim = CFG.BUTTON_HEIGHT3 * 2 + CFG.PADDING;
/* 113 */     menuElements.add(new PieChart_WithStatsReligion(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 116 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 117 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 118 */             oSB.setColor(Color.WHITE);
/*     */             
/* 120 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 124 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 129 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 130 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 132 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": ", Colors.HOVER_LEFT));
/* 133 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 134 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 135 */             nElements.add(new MenuElement_HoverElement(nData));
/* 136 */             nData.clear();
/*     */             
/* 138 */             for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 139 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion((Game.religionManager.getReligion(this.pieChartData.getCivID(i))).Name + ": ", CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 10) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 140 */               nElements.add(new MenuElement_HoverElement(nData));
/* 141 */               nData.clear();
/*     */             } 
/*     */             
/* 144 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 152 */     int nY = buttonY;
/* 153 */     int nX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/* 154 */     int nW = menuWidth - paddingLeft - nX;
/*     */     
/* 156 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/*     */ 
/*     */     
/* 159 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 160 */           .get("Provinces") + ": ", 
/* 161 */           CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces()), Images.provinces, nX, nY, nW, buttonH, 
/*     */           
/* 163 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement() {
/* 166 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorBonus() {
/* 171 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 176 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 177 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 179 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 180 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 181 */             nElements.add(new MenuElement_HoverElement(nData));
/* 182 */             nData.clear();
/*     */             
/* 184 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 185 */             nElements.add(new MenuElement_HoverElement(nData));
/* 186 */             nData.clear();
/*     */             
/* 188 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 191 */     nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 227 */     float fGold = Game.getCiv(InGame_Civ.iActiveCivID).getTotalLoot();
/*     */     
/* 229 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 230 */           .get("TotalLoot") + ": ", "" + 
/* 231 */           CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), Images.loot, nX, nY, nW, buttonH, 
/*     */           
/* 233 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement() {
/* 236 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 241 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 242 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 244 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 245 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 246 */             nElements.add(new MenuElement_HoverElement(nData));
/* 247 */             nData.clear();
/*     */             
/* 249 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TotalLoot") + ": ", CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getTotalLoot(), 100), Images.loot, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 250 */             nElements.add(new MenuElement_HoverElement(nData));
/* 251 */             nData.clear();
/*     */             
/* 253 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 257 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 259 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 265 */             if (InGame_Civ_Provinces.iSortID == 0) {
/* 266 */               InGame_Civ_Provinces.iSortID = 1;
/*     */             } else {
/* 268 */               InGame_Civ_Provinces.iSortID = 0;
/*     */             } 
/*     */             
/* 271 */             Game.menuManager.rebuildInGame_Civ_Provinces();
/* 272 */             InGame_Civ_Provinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 277 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 278 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 280 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 281 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 282 */             nElements.add(new MenuElement_HoverElement(nData));
/* 283 */             nData.clear();
/*     */             
/* 285 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 288 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 289 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Income"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 295 */             if (InGame_Civ_Provinces.iSortID == 2) {
/* 296 */               InGame_Civ_Provinces.iSortID = 3;
/*     */             } else {
/* 298 */               InGame_Civ_Provinces.iSortID = 2;
/*     */             } 
/*     */             
/* 301 */             Game.menuManager.rebuildInGame_Civ_Provinces();
/* 302 */             InGame_Civ_Provinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 307 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 308 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 310 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 311 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
/* 312 */             nElements.add(new MenuElement_HoverElement(nData));
/* 313 */             nData.clear();
/*     */             
/* 315 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 318 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 319 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Loot"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 325 */             if (InGame_Civ_Provinces.iSortID == 4) {
/* 326 */               InGame_Civ_Provinces.iSortID = 5;
/*     */             } else {
/* 328 */               InGame_Civ_Provinces.iSortID = 4;
/*     */             } 
/*     */             
/* 331 */             Game.menuManager.rebuildInGame_Civ_Provinces();
/* 332 */             InGame_Civ_Provinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 337 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 338 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 340 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 341 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Loot"), Colors.HOVER_GOLD));
/* 342 */             nElements.add(new MenuElement_HoverElement(nData));
/* 343 */             nData.clear();
/*     */             
/* 345 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 348 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 349 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Religion"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 355 */             if (InGame_Civ_Provinces.iSortID == 6) {
/* 356 */               InGame_Civ_Provinces.iSortID = 7;
/*     */             } else {
/* 358 */               InGame_Civ_Provinces.iSortID = 6;
/*     */             } 
/*     */             
/* 361 */             Game.menuManager.rebuildInGame_Civ_Provinces();
/* 362 */             InGame_Civ_Provinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 367 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 368 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 370 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 371 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 372 */             nElements.add(new MenuElement_HoverElement(nData));
/* 373 */             nData.clear();
/*     */             
/* 375 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 379 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 382 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.25F);
/* 383 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.25F);
/*     */ 
/*     */     
/* 386 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 388 */     for (int k = 0; k < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); k++) {
/* 389 */       if (!Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(k)).isOccupied()) {
/* 390 */         tProvinces.add(Integer.valueOf(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(k)));
/*     */       }
/*     */     } 
/*     */     
/* 394 */     while (tProvinces.size() > 0) {
/* 395 */       int toAddID = 0;
/*     */       
/* 397 */       if (iSortID == 0) {
/* 398 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 399 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 400 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 404 */       } else if (iSortID == 1) {
/* 405 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 406 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 407 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 411 */       } else if (iSortID == 2) {
/* 412 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 413 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance) {
/* 414 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 418 */       } else if (iSortID == 3) {
/* 419 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 420 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance) {
/* 421 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 425 */       } else if (iSortID == 4) {
/* 426 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 427 */           if (Game.getLootValue(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getLootValue(((Integer)tProvinces.get(o)).intValue())) {
/* 428 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 432 */       } else if (iSortID == 5) {
/* 433 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 434 */           if (Game.getLootValue(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getLootValue(((Integer)tProvinces.get(o)).intValue())) {
/* 435 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 439 */       } else if (iSortID == 6) {
/* 440 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 441 */           if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getReligion())).Name, (Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getReligion())).Name)) {
/* 442 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 446 */       } else if (iSortID == 7) {
/* 447 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 448 */           if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getReligion())).Name, (Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getReligion())).Name)) {
/* 449 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 454 */       buttonX = paddingLeft;
/*     */       
/* 456 */       menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 459 */               if (Game.iActiveProvince == getCurrent()) {
/* 460 */                 Game.menuManager.hideCourtCiv();
/* 461 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 463 */                 Game.setActiveProvinceID(getCurrent());
/* 464 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 465 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 468 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 470 */                 Game.setActiveProvinceID(getCurrent());
/* 471 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 477 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 480 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 482 */       fGold = Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance;
/* 483 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 486 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvinceIncome(getCurrent(), false);
/*     */             }
/*     */           });
/* 489 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 491 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(Game.getLootValue(((Integer)tProvinces.get(toAddID)).intValue()), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 494 */               this.menuElementHover = InGame_ProvinceInfo.getHoverLoot(getCurrent(), false);
/*     */             }
/*     */           });
/* 497 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 499 */       menuElements.add(new Text_StaticBG_ID("" + (Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getReligion())).Name, CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 502 */               this.menuElementHover = InGame_ProvinceInfo.getHoverReligion(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 505 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 507 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 511 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 513 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 515 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Game.lang.get("Provinces"), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 518 */             return InGame_Civ.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 523 */             return InGame_Civ_Provinces.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 530 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 531 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 534 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 535 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 536 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 538 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 543 */     super.setVisible(visible);
/* 544 */     lTime = CFG.currentTimeMillis;
/* 545 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 550 */     super.actionCloseMenu();
/* 551 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_Provinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */