/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonResource2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Rank_Ranking;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsFlags;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsMarket;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Civ_List
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  62 */   public static long lTime = 0L;
/*  63 */   public static long lTime2 = 0L;
/*     */   
/*  65 */   public static List<Integer> civsList = new ArrayList<>();
/*     */   
/*  67 */   public static String civsListTitle = "";
/*  68 */   public static String civsListTitle2 = "";
/*     */   
/*  70 */   public static int iSortID = 0;
/*     */   
/*  72 */   public static int modeID = 0;
/*     */   
/*     */   public static final void addCiv(int civID) {
/*  75 */     for (int i = civsList.size() - 1; i >= 0; i--) {
/*  76 */       if (((Integer)civsList.get(i)).intValue() == civID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/*  81 */     civsList.add(Integer.valueOf(civID));
/*     */   }
/*     */   
/*     */   public InGame_Civ_List() {
/*  85 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  87 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  89 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  91 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  92 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  94 */     int buttonX = paddingLeft;
/*  95 */     int buttonY = CFG.PADDING;
/*     */     
/*  97 */     int buttonH = CFG.BUTTON_HEIGHT3 + CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */     
/*  99 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.4F);
/* 100 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.15F);
/*     */     
/* 102 */     InGame_Civ_Compare.civLeft_Rank = -1;
/* 103 */     InGame_Civ_Compare.civRight_Rank = -1;
/*     */     
/* 105 */     buttonY += buttonH + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 109 */     buttonX = paddingLeft + CFG.PADDING;
/*     */     
/* 111 */     PieChart_Data nPieChartData = new PieChart_Data();
/*     */     
/* 113 */     if (modeID == 0) {
/* 114 */       for (int j = civsList.size() - 1; j >= 0; j--) {
/* 115 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)civsList.get(j)).intValue(), (int)Game.getCiv(((Integer)civsList.get(j)).intValue()).getPopulationTotal()));
/*     */       }
/* 117 */     } else if (modeID == 1) {
/* 118 */       for (int j = civsList.size() - 1; j >= 0; j--) {
/* 119 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)civsList.get(j)).intValue(), (int)Game.getCiv(((Integer)civsList.get(j)).intValue()).getEconomyTotal()));
/*     */       }
/* 121 */     } else if (modeID == 2) {
/* 122 */       for (int j = civsList.size() - 1; j >= 0; j--) {
/* 123 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)civsList.get(j)).intValue(), Game.getCiv(((Integer)civsList.get(j)).intValue()).getNumOfProvinces()));
/*     */       }
/* 125 */     } else if (modeID == 3) {
/* 126 */       for (int j = civsList.size() - 1; j >= 0; j--) {
/* 127 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)civsList.get(j)).intValue(), (int)(Game.getCiv(((Integer)civsList.get(j)).intValue())).fManpowerMax));
/*     */       }
/* 129 */     } else if (modeID == 4) {
/* 130 */       for (int j = civsList.size() - 1; j >= 0; j--) {
/* 131 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)civsList.get(j)).intValue(), (Game.getCiv(((Integer)civsList.get(j)).intValue())).iRegimentsLimit));
/*     */       }
/* 133 */     } else if (modeID == 5) {
/* 134 */       for (int j = civsList.size() - 1; j >= 0; j--) {
/* 135 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)civsList.get(j)).intValue(), (int)(Game.getCiv(((Integer)civsList.get(j)).intValue())).iCivRankScore));
/*     */       }
/*     */     } 
/*     */     
/* 139 */     int pieDim = CFG.BUTTON_HEIGHT3 * 3 + CFG.PADDING * 2;
/* 140 */     menuElements.add(new PieChart_WithStatsFlags(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 143 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 144 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 145 */             oSB.setColor(Color.WHITE);
/*     */             
/* 147 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 151 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 156 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 157 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 159 */             if (InGame_Civ_List.modeID == 0) {
/* 160 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 161 */               nElements.add(new MenuElement_HoverElement(nData));
/* 162 */               nData.clear();
/*     */               
/* 164 */               for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 165 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.pieChartData.getCivID(i)).getCivName() + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getValue(), 1)), this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 166 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 167 */                 nData.clear();
/*     */               } 
/*     */             } else {
/* 170 */               if (InGame_Civ_List.modeID == 1) {
/* 171 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 172 */               } else if (InGame_Civ_List.modeID == 2) {
/* 173 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 174 */               } else if (InGame_Civ_List.modeID == 3) {
/* 175 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("MaximumManpower"), Colors.HOVER_GOLD));
/* 176 */               } else if (InGame_Civ_List.modeID == 4) {
/* 177 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("RegimentsLimit"), Colors.HOVER_GOLD));
/* 178 */               } else if (InGame_Civ_List.modeID == 5) {
/* 179 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Prestige"), Colors.HOVER_GOLD));
/*     */               } 
/*     */               
/* 182 */               nElements.add(new MenuElement_HoverElement(nData));
/* 183 */               nData.clear();
/*     */ 
/*     */               
/* 186 */               for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 187 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.pieChartData.getCivID(i)).getCivName() + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getValue(), 1)), this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 188 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 189 */                 nData.clear();
/*     */               } 
/*     */             } 
/*     */             
/* 193 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 198 */             InGame_Civ_List.modeID++;
/* 199 */             if (InGame_Civ_List.modeID > 5) {
/* 200 */               InGame_Civ_List.modeID = 0;
/*     */             }
/*     */             
/* 203 */             Game.menuManager.rebuildInGame_Civ_List();
/* 204 */             InGame_Civ_List.lTime = 0L;
/*     */           }
/*     */         });
/* 207 */     int tButtonW = ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/*     */     
/* 209 */     menuElements.add(new ButtonStatsRectIMG(
/* 210 */           (modeID == 0) ? Game.lang.get("Population") : ((modeID == 1) ? Game.lang.get("Economy") : ((modeID == 2) ? Game.lang.get("Provinces") : ((modeID == 3) ? Game.lang.get("MaximumManpower") : ((modeID == 4) ? Game.lang.get("RegimentsLimit") : Game.lang.get("Prestige"))))), 
/* 211 */           (modeID == 0) ? Images.population : ((modeID == 1) ? Game_Calendar.IMG_ECONOMY : ((modeID == 2) ? Images.provinces : ((modeID == 3) ? Game_Calendar.IMG_MANPOWER : ((modeID == 4) ? Images.regimentsLimit : Images.rankGold)))), buttonX - CFG.PADDING, buttonY - CFG.PADDING - buttonH + CFG.BUTTON_HEIGHT3 + CFG.PADDING, tButtonW, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 
/* 212 */           ImageManager.getImage(Images.battleWidth).getWidth()));
/*     */     
/* 214 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 215 */           .get("Civilizations") + ": ", "" + civsList
/* 216 */           .size(), Images.council, buttonX - CFG.PADDING, buttonY - CFG.PADDING - buttonH, tButtonW, CFG.BUTTON_HEIGHT3, 
/*     */           
/* 218 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement() {
/* 221 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorBonus() {
/* 226 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 231 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 232 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 234 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 235 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 236 */             nElements.add(new MenuElement_HoverElement(nData));
/* 237 */             nData.clear();
/*     */             
/* 239 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Civilizations") + ": ", this.sText2, Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 240 */             nElements.add(new MenuElement_HoverElement(nData));
/* 241 */             nData.clear();
/*     */             
/* 243 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 247 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/*     */     
/* 249 */     Graph_Vertical.graphCivs.clear();
/* 250 */     for (int a = 0; a < civsList.size(); a++) {
/* 251 */       Graph_Vertical.graphCivs.add(civsList.get(a));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 256 */     Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_LIST_PROVINCES, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), buttonX - CFG.PADDING * 2, buttonY - CFG.PADDING - buttonH, menuWidth - paddingLeft - buttonX - CFG.PADDING * 2, pieDim + CFG.PADDING * 3 + buttonH, true)
/*     */       {
/*     */       
/*     */       };
/*     */ 
/*     */     
/* 262 */     menuElements.add(graphVertical);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 267 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() - buttonH;
/* 268 */     buttonH = CFG.BUTTON_HEIGHT3;
/*     */     
/* 270 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 272 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Ranking"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 278 */             if (InGame_Civ_List.iSortID == 0) {
/* 279 */               InGame_Civ_List.iSortID = 1;
/*     */             } else {
/* 281 */               InGame_Civ_List.iSortID = 0;
/*     */             } 
/*     */             
/* 284 */             Game.menuManager.rebuildInGame_Civ_List();
/* 285 */             InGame_Civ_List.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 290 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 291 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 293 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 294 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 295 */             nElements.add(new MenuElement_HoverElement(nData));
/* 296 */             nData.clear();
/*     */             
/* 298 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 301 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 302 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 308 */             if (InGame_Civ_List.iSortID == 2) {
/* 309 */               InGame_Civ_List.iSortID = 3;
/*     */             } else {
/* 311 */               InGame_Civ_List.iSortID = 2;
/*     */             } 
/*     */             
/* 314 */             Game.menuManager.rebuildInGame_Civ_List();
/* 315 */             InGame_Civ_List.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 320 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 321 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 323 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 324 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 325 */             nElements.add(new MenuElement_HoverElement(nData));
/* 326 */             nData.clear();
/*     */             
/* 328 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 331 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 332 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Population"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 338 */             if (InGame_Civ_List.iSortID == 4) {
/* 339 */               InGame_Civ_List.iSortID = 5;
/*     */             } else {
/* 341 */               InGame_Civ_List.iSortID = 4;
/*     */             } 
/*     */             
/* 344 */             Game.menuManager.rebuildInGame_Civ_List();
/* 345 */             InGame_Civ_List.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 350 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 351 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 353 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 354 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 355 */             nElements.add(new MenuElement_HoverElement(nData));
/* 356 */             nData.clear();
/*     */             
/* 358 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 361 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 362 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Provinces"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 368 */             if (InGame_Civ_List.iSortID == 6) {
/* 369 */               InGame_Civ_List.iSortID = 7;
/*     */             } else {
/* 371 */               InGame_Civ_List.iSortID = 6;
/*     */             } 
/*     */             
/* 374 */             Game.menuManager.rebuildInGame_Civ_List();
/* 375 */             InGame_Civ_List.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 380 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 381 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 383 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 384 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 385 */             nElements.add(new MenuElement_HoverElement(nData));
/* 386 */             nData.clear();
/*     */             
/* 388 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 391 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 392 */     menuElements.add(new Text_TitleBlueSort((iSortID == 8 || iSortID == 9), (iSortID == 9), Game.lang.get("Goods"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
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
/*     */           public void actionElement() {}
/*     */         });
/* 421 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 424 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.4F);
/* 425 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.15F);
/*     */ 
/*     */     
/* 428 */     List<Integer> tCivs = new ArrayList<>();
/* 429 */     List<Integer> tPopulation = new ArrayList<>();
/*     */     
/* 431 */     for (int i = 0, iSize = civsList.size(); i < iSize; i++) {
/* 432 */       tCivs.add(civsList.get(i));
/* 433 */       tPopulation.add(Integer.valueOf((int)Game.getCiv(((Integer)civsList.get(i)).intValue()).getPopulationTotal()));
/*     */     } 
/*     */     
/* 436 */     while (tCivs.size() > 0) {
/* 437 */       int toAddID = 0;
/*     */       
/* 439 */       if (iSortID == 0) {
/* 440 */         for (int o = 1; o < tCivs.size(); o++) {
/* 441 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition > (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iCivRankPosition) {
/* 442 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 446 */       } else if (iSortID == 1) {
/* 447 */         for (int o = 1; o < tCivs.size(); o++) {
/* 448 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition < (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iCivRankPosition) {
/* 449 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/* 453 */       if (iSortID == 2) {
/* 454 */         for (int o = 1; o < tCivs.size(); o++) {
/* 455 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 456 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 460 */       } else if (iSortID == 3) {
/* 461 */         for (int o = 1; o < tCivs.size(); o++) {
/* 462 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 463 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 467 */       } else if (iSortID == 4) {
/* 468 */         for (int o = 1; o < tCivs.size(); o++) {
/* 469 */           if (((Integer)tPopulation.get(toAddID)).intValue() < ((Integer)tPopulation.get(o)).intValue()) {
/* 470 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 474 */       } else if (iSortID == 5) {
/* 475 */         for (int o = 1; o < tCivs.size(); o++) {
/* 476 */           if (((Integer)tPopulation.get(o)).intValue() < ((Integer)tPopulation.get(toAddID)).intValue()) {
/* 477 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 481 */       } else if (iSortID == 6) {
/* 482 */         for (int o = 1; o < tCivs.size(); o++) {
/* 483 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getNumOfProvinces() < Game.getCiv(((Integer)tCivs.get(o)).intValue()).getNumOfProvinces()) {
/* 484 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 488 */       } else if (iSortID == 7) {
/* 489 */         for (int o = 1; o < tCivs.size(); o++) {
/* 490 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getNumOfProvinces() > Game.getCiv(((Integer)tCivs.get(o)).intValue()).getNumOfProvinces()) {
/* 491 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 496 */       buttonX = paddingLeft;
/*     */ 
/*     */ 
/*     */       
/* 500 */       menuElements.add(new ButtonStatsRectIMG_Rank_Ranking("" + (((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition < 0) ? Game.getCivsSize() : (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition), CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(((Integer)tCivs.get(toAddID)).intValue()), buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.rankGold).getWidth()) {
/* 501 */             int id = 0;
/*     */             public void setCurrent(int nCurrent) {
/* 503 */               this.id = nCurrent;
/*     */             }
/*     */             
/*     */             protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 507 */               super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */               
/* 509 */               if (this.id == InGame_Civ_Compare.civLeft_Rank) {
/* 510 */                 oSB.setColor(Colors.COLOR_NOTIFICATION_OVER_GREEN);
/* 511 */                 Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 512 */                 oSB.setColor(Color.WHITE);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 518 */               if (InGame_Civ_Compare.civLeft_Rank > 0) {
/* 519 */                 if (InGame_Civ_Compare.civLeft == this.id) {
/* 520 */                   Game.menuManager.addToast_Error(Game.lang.get("Compare") + ": " + Game.getCiv(InGame_Civ_Compare.civLeft).getCivName() + " == " + Game.getCiv(this.id).getCivName());
/*     */                 } else {
/*     */                   
/* 523 */                   InGame_Civ_Compare.civRight_Rank = this.id;
/*     */                   
/* 525 */                   InGame_Civ_Compare.civLeft = InGame_Civ_Compare.civLeft_Rank;
/* 526 */                   InGame_Civ_Compare.civRight = InGame_Civ_Compare.civRight_Rank;
/*     */                   
/* 528 */                   Game.menuManager.rebuildInGame_Civ_Compare();
/*     */                 } 
/*     */               } else {
/*     */                 
/* 532 */                 InGame_Civ_Compare.civLeft_Rank = this.id;
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 538 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 539 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 541 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CompareCivilizations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 542 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.compare, CFG.PADDING, 0));
/* 543 */               nElements.add(new MenuElement_HoverElement(nData));
/* 544 */               nData.clear();
/*     */               
/* 546 */               if (InGame_Civ_Compare.civLeft_Rank > 0) {
/* 547 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", Game.getCiv(InGame_Civ_Compare.civLeft_Rank).getCivName(), InGame_Civ_Compare.civLeft_Rank, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 548 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 549 */                 nData.clear();
/*     */                 
/* 551 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 552 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 553 */                 nData.clear();
/*     */               } else {
/*     */                 
/* 556 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 557 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 558 */                 nData.clear();
/*     */                 
/* 560 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 561 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 562 */                 nData.clear();
/*     */               } 
/*     */               
/* 565 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 566 */               nElements.add(new MenuElement_HoverElement(nData));
/* 567 */               nData.clear();
/*     */               
/* 569 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationRank") + ": ", getText(), this.imageID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 570 */               nElements.add(new MenuElement_HoverElement(nData));
/* 571 */               nData.clear();
/*     */               
/* 573 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 576 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)tCivs.get(toAddID)).intValue());
/* 577 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */       
/* 580 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_Religion("" + Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 583 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 584 */                 if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 585 */                   Game.menuManager.rebuildInGame_Civ();
/*     */                 } else {
/*     */                   
/* 588 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                   
/* 590 */                   Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 591 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 598 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 601 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 603 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getShortNumber(((Integer)tPopulation.get(toAddID)).intValue()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue()));
/* 604 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 606 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getNumberWithSpaces("" + Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getNumOfProvinces()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue()));
/* 607 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 609 */       menuElements.add(new ButtonResource2(ResourcesManager.getLargestGoodsProducedByCiv(((Integer)tCivs.get(toAddID)).intValue()), buttonX, buttonY, r1W, buttonH)
/*     */           {
/*     */             int id;
/*     */ 
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/* 615 */               this.id = nCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 620 */               Game.menuManager.setVisibleInGame_Civ(false);
/*     */               
/* 622 */               InGame_GoodsMarket.iActiveCivID = this.id;
/* 623 */               Game.menuManager.rebuildInGame_GoodsMarket();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 628 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 629 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 631 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.lang.get("ProducedGoods")));
/* 632 */               nElements.add(new MenuElement_HoverElement(nData));
/* 633 */               nData.clear();
/*     */               
/* 635 */               List<Float> goodsProduced = new ArrayList<>();
/*     */               
/* 637 */               for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 638 */                 goodsProduced.add(Float.valueOf(0.0F));
/*     */               }
/*     */               
/* 641 */               int bestResourceID = -1;
/*     */               
/* 643 */               for (int j = 0; j < Game.getCiv(this.id).getNumOfProvinces(); j++) {
/* 644 */                 if (Game.getProvince(Game.getCiv(this.id).getProvinceID(j)).getResourceID() >= 0) {
/* 645 */                   goodsProduced.set(Game.getProvince(Game.getCiv(this.id).getProvinceID(j)).getResourceID(), Float.valueOf(((Float)goodsProduced.get(Game.getProvince(Game.getCiv(this.id).getProvinceID(j)).getResourceID())).floatValue() + ResourcesManager.getProducedGoods(Game.getCiv(this.id).getProvinceID(j))));
/* 646 */                   bestResourceID = Game.getProvince(Game.getCiv(this.id).getProvinceID(j)).getResourceID();
/*     */                 } 
/*     */               } 
/*     */               
/* 650 */               if (bestResourceID >= 0) {
/* 651 */                 int numAdded = 0;
/*     */                 
/* 653 */                 while (numAdded++ < 6) {
/* 654 */                   for (int k = 0; k < ResourcesManager.iResourcesSize; k++) {
/* 655 */                     if (((Float)goodsProduced.get(bestResourceID)).floatValue() < ((Float)goodsProduced.get(k)).floatValue()) {
/* 656 */                       bestResourceID = k;
/*     */                     }
/*     */                   } 
/*     */                   
/* 660 */                   if (((Float)goodsProduced.get(bestResourceID)).floatValue() > 0.0F) {
/* 661 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(bestResourceID) + ": ", CFG.getPrecision2(((Float)goodsProduced.get(bestResourceID)).floatValue(), 10), bestResourceID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 662 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 663 */                     nData.clear();
/*     */                     
/* 665 */                     goodsProduced.set(bestResourceID, Float.valueOf(0.0F));
/*     */                   
/*     */                   }
/*     */ 
/*     */                 
/*     */                 }
/*     */               
/*     */               }
/*     */               else {
/*     */                 
/* 675 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("None"), "", Images.resourceNone, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 676 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 677 */                 nData.clear();
/*     */               } 
/*     */               
/* 680 */               goodsProduced.clear();
/*     */               
/* 682 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 685 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)tCivs.get(toAddID)).intValue());
/*     */       
/* 687 */       buttonX = paddingLeft;
/* 688 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/* 691 */       tCivs.remove(toAddID);
/* 692 */       tPopulation.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 696 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 698 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 700 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(civsListTitle, civsListTitle2, false, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 703 */             return InGame_Civ_List.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 710 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 711 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 714 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 715 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 716 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 718 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 723 */     super.setVisible(visible);
/* 724 */     lTime = CFG.currentTimeMillis;
/* 725 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 730 */     super.actionCloseMenu();
/* 731 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */