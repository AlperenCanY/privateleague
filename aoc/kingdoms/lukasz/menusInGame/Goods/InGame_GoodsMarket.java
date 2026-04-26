/*     */ package aoc.kingdoms.lukasz.menusInGame.Goods;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsResources;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Resource2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_LargestProducer;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticGoods;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticGoods_ProgressBar;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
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
/*     */ public class InGame_GoodsMarket
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  61 */   public static long lTime = 0L;
/*  62 */   public static long lTime2 = 0L;
/*     */   
/*     */   public static int iActiveCivID;
/*     */   
/*  66 */   public static int iSortID = 4;
/*     */   
/*     */   public InGame_GoodsMarket() {
/*  69 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  71 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  73 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  75 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  76 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  78 */     int buttonX = paddingLeft;
/*  79 */     int buttonY = CFG.PADDING;
/*     */     
/*  81 */     int maxGoodsH = 0;
/*  82 */     int maxGoodsW = 0;
/*     */     
/*  84 */     for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/*  85 */       if (((Image)ResourcesManager.resourceImages.get(i)).getHeight() > maxGoodsH) {
/*  86 */         maxGoodsH = ((Image)ResourcesManager.resourceImages.get(i)).getHeight();
/*     */       }
/*     */       
/*  89 */       if (((Image)ResourcesManager.resourceImages.get(i)).getWidth() > maxGoodsW) {
/*  90 */         maxGoodsW = ((Image)ResourcesManager.resourceImages.get(i)).getWidth();
/*     */       }
/*     */     } 
/*     */     
/*  94 */     int maxIconW = ImageManager.getImage(Images.goods).getWidth();
/*  95 */     int statW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */ 
/*     */     
/*  98 */     List<Integer> lResources = new ArrayList<>();
/*  99 */     List<Float> lProduction = new ArrayList<>();
/* 100 */     List<Float> lIncome = new ArrayList<>();
/* 101 */     List<Float> lProductionEfficiency = new ArrayList<>();
/* 102 */     List<Integer> lProvinces = new ArrayList<>();
/*     */ 
/*     */     
/* 105 */     for (int j = 0; j < Game.getCiv(iActiveCivID).getNumOfProvinces(); j++) {
/* 106 */       if (Game.getProvince(Game.getCiv(iActiveCivID).getProvinceID(j)).getResourceID() >= 0) {
/* 107 */         boolean tAdded = false;
/*     */         
/* 109 */         for (int m = lResources.size() - 1; m >= 0; m--) {
/* 110 */           if (((Integer)lResources.get(m)).intValue() == Game.getProvince(Game.getCiv(iActiveCivID).getProvinceID(j)).getResourceID()) {
/* 111 */             tAdded = true;
/*     */             
/* 113 */             lProduction.set(m, Float.valueOf(((Float)lProduction.get(m)).floatValue() + ResourcesManager.getProducedGoods(Game.getCiv(iActiveCivID).getProvinceID(j))));
/* 114 */             lIncome.set(m, Float.valueOf(((Float)lIncome.get(m)).floatValue() + ResourcesManager.getMonthlyIncome(Game.getCiv(iActiveCivID).getProvinceID(j))));
/* 115 */             lProductionEfficiency.set(m, Float.valueOf(((Float)lProductionEfficiency.get(m)).floatValue() + ResourcesManager.getProductionEfficiency(Game.getCiv(iActiveCivID).getProvinceID(j))));
/* 116 */             lProvinces.set(m, Integer.valueOf(((Integer)lProvinces.get(m)).intValue() + 1));
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 121 */         if (!tAdded) {
/* 122 */           lResources.add(Integer.valueOf(Game.getProvince(Game.getCiv(iActiveCivID).getProvinceID(j)).getResourceID()));
/* 123 */           lProduction.add(Float.valueOf(ResourcesManager.getProducedGoods(Game.getCiv(iActiveCivID).getProvinceID(j))));
/* 124 */           lIncome.add(Float.valueOf(ResourcesManager.getMonthlyIncome(Game.getCiv(iActiveCivID).getProvinceID(j))));
/* 125 */           lProductionEfficiency.add(Float.valueOf(ResourcesManager.getProductionEfficiency(Game.getCiv(iActiveCivID).getProvinceID(j))));
/* 126 */           lProvinces.add(Integer.valueOf(1));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 132 */     PieChart_Data nPieChartData = new PieChart_Data() {
/*     */         public float getPieChartValue_ColorR(int i) {
/* 134 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[0];
/*     */         }
/*     */         
/*     */         public float getPieChartValue_ColorG(int i) {
/* 138 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[1];
/*     */         }
/*     */         
/*     */         public float getPieChartValue_ColorB(int i) {
/* 142 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[2];
/*     */         }
/*     */       };
/*     */     
/* 146 */     for (int k = lResources.size() - 1; k >= 0; k--) {
/* 147 */       if (((Float)lProduction.get(k)).floatValue() > 0.001F) {
/* 148 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)lResources.get(k)).intValue(), ((Float)lProduction.get(k)).floatValue()));
/*     */       }
/*     */     } 
/*     */     
/* 152 */     int pieDim = CFG.BUTTON_HEIGHT3 * 3 + CFG.PADDING * 2;
/* 153 */     menuElements.add(new PieChart_WithStatsResources(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 156 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 157 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 158 */             oSB.setColor(Color.WHITE);
/*     */             
/* 160 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 164 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 169 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 170 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 172 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_GoodsMarket.iActiveCivID).getCivName() + ": ", Colors.HOVER_LEFT));
/* 173 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("ProducedGoods"), Colors.HOVER_GOLD));
/* 174 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 175 */             nElements.add(new MenuElement_HoverElement(nData));
/* 176 */             nData.clear();
/*     */             
/* 178 */             for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 179 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(this.pieChartData.getCivID(i)) + ": ", CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 10) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 180 */               nElements.add(new MenuElement_HoverElement(nData));
/* 181 */               nData.clear();
/*     */             } 
/*     */             
/* 184 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 189 */             Game.menuManager.rebuildInGame_Goods();
/* 190 */             Game.menuManager.setVisibleInGame_Goods(true);
/* 191 */             InGame_Goods.lTime = 0L;
/*     */           }
/*     */         });
/*     */     
/* 195 */     int nY = buttonY;
/* 196 */     int nX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/* 197 */     int nW = menuWidth - paddingLeft - nX;
/*     */     
/* 199 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/*     */     
/* 201 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("LargestGoodsProducers"), Images.goods, nX, nY, nW, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.goods).getWidth(), 0, true)
/*     */         {
/*     */           public void actionElement() {
/* 204 */             Game.menuManager.rebuildInGame_Goods();
/* 205 */             Game.menuManager.setVisibleInGame_Goods(true);
/* 206 */             InGame_Goods.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 211 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 212 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 214 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), Colors.HOVER_GOLD));
/* 215 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 216 */             nElements.add(new MenuElement_HoverElement(nData));
/* 217 */             nData.clear();
/*     */             
/* 219 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production0"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 220 */             nElements.add(new MenuElement_HoverElement(nData));
/* 221 */             nData.clear();
/*     */             
/* 223 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 224 */             nElements.add(new MenuElement_HoverElement(nData));
/* 225 */             nData.clear();
/*     */             
/* 227 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 228 */             nElements.add(new MenuElement_HoverElement(nData));
/* 229 */             nData.clear();
/*     */             
/* 231 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 232 */             nElements.add(new MenuElement_HoverElement(nData));
/* 233 */             nData.clear();
/*     */             
/* 235 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 236 */             nElements.add(new MenuElement_HoverElement(nData));
/* 237 */             nData.clear();
/*     */             
/* 239 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 242 */     nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 244 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 245 */           .get("UniqueResources") + ": ", "" + 
/* 246 */           (Game.getCiv(iActiveCivID)).iUniqueResources, Images.goods, nX, nY, nW, CFG.BUTTON_HEIGHT3, maxIconW + CFG.PADDING * 2)
/*     */         {
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 251 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 256 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 257 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 259 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 260 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 261 */             nElements.add(new MenuElement_HoverElement(nData));
/* 262 */             nData.clear();
/*     */             
/* 264 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 267 */     nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 269 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 270 */           .get("Legacy") + ": ", (
/* 271 */           (Game.getLegacyPerUniqueResources(iActiveCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getLegacyPerUniqueResources(iActiveCivID), 100), Images.legacy, nX, nY, nW, CFG.BUTTON_HEIGHT3, maxIconW + CFG.PADDING * 2)
/*     */         {
/*     */ 
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 277 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 282 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 283 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 285 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 286 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 287 */             nElements.add(new MenuElement_HoverElement(nData));
/* 288 */             nData.clear();
/*     */             
/* 290 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Legacy") + ": "));
/* 291 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(Game.getLegacyPerUniqueResources(InGame_GoodsMarket.iActiveCivID), 100), Colors.HOVER_GOLD));
/* 292 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.legacy, CFG.PADDING, 0));
/* 293 */             nElements.add(new MenuElement_HoverElement(nData));
/* 294 */             nData.clear();
/*     */             
/* 296 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(" = " + CFG.getPrecision2(GameValues.legacy.LEGACY_PER_UNIQUE_RESOURCE, 100) + " * " + Game.lang.get("UniqueResources") + " * min(" + CFG.getPrecision2(GameValues.legacy.LEGACY_PER_UNIQUE_RESOURCE_PER_TECHS_MAX, 100) + ", " + Game.lang.get("UnlockedTechnologies") + " * " + CFG.getPrecision2(GameValues.legacy.LEGACY_PER_UNIQUE_RESOURCE_PER_TECHS, 100) + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 297 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 298 */             nData.clear();
/*     */             
/* 300 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 301 */             nElements.add(new MenuElement_HoverElement(nData));
/* 302 */             nData.clear();
/*     */             
/* 304 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UniqueResources") + ": ", CFG.FONT_REGULAR_SMALL));
/* 305 */             nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(InGame_GoodsMarket.iActiveCivID)).iUniqueResources, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 306 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 307 */             nElements.add(new MenuElement_HoverElement(nData));
/* 308 */             nData.clear();
/*     */             
/* 310 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnlockedTechnologies") + ": ", CFG.FONT_REGULAR_SMALL));
/* 311 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(InGame_GoodsMarket.iActiveCivID).getResearchedTechnologies(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 312 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 313 */             nElements.add(new MenuElement_HoverElement(nData));
/* 314 */             nData.clear();
/*     */ 
/*     */ 
/*     */             
/* 318 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 322 */     maxGoodsH += CFG.PADDING * 2;
/* 323 */     maxGoodsW += CFG.PADDING * 5;
/*     */     
/* 325 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 327 */     int r0W = maxGoodsW + CFG.PADDING * 2;
/* 328 */     int r1W = (menuWidth - Images.boxTitleBORDERWIDTH * 2 - r0W) / 4;
/*     */     
/* 330 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 336 */             if (InGame_GoodsMarket.iSortID == 0) {
/* 337 */               InGame_GoodsMarket.iSortID = 1;
/*     */             } else {
/* 339 */               InGame_GoodsMarket.iSortID = 0;
/*     */             } 
/*     */             
/* 342 */             Game.menuManager.rebuildInGame_GoodsMarket();
/* 343 */             InGame_GoodsMarket.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 348 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 349 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 351 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 352 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 353 */             nElements.add(new MenuElement_HoverElement(nData));
/* 354 */             nData.clear();
/*     */             
/* 356 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 359 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 360 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Provinces"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 366 */             if (InGame_GoodsMarket.iSortID == 2) {
/* 367 */               InGame_GoodsMarket.iSortID = 3;
/*     */             } else {
/* 369 */               InGame_GoodsMarket.iSortID = 2;
/*     */             } 
/*     */             
/* 372 */             Game.menuManager.rebuildInGame_GoodsMarket();
/* 373 */             InGame_GoodsMarket.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 378 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 379 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 381 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 382 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 383 */             nElements.add(new MenuElement_HoverElement(nData));
/* 384 */             nData.clear();
/*     */             
/* 386 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 389 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 390 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Production"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 396 */             if (InGame_GoodsMarket.iSortID == 4) {
/* 397 */               InGame_GoodsMarket.iSortID = 5;
/*     */             } else {
/* 399 */               InGame_GoodsMarket.iSortID = 4;
/*     */             } 
/*     */             
/* 402 */             Game.menuManager.rebuildInGame_GoodsMarket();
/* 403 */             InGame_GoodsMarket.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 408 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 409 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 411 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 412 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Production"), Colors.HOVER_GOLD));
/* 413 */             nElements.add(new MenuElement_HoverElement(nData));
/* 414 */             nData.clear();
/*     */             
/* 416 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 419 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 420 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Income"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 426 */             if (InGame_GoodsMarket.iSortID == 6) {
/* 427 */               InGame_GoodsMarket.iSortID = 7;
/*     */             } else {
/* 429 */               InGame_GoodsMarket.iSortID = 6;
/*     */             } 
/*     */             
/* 432 */             Game.menuManager.rebuildInGame_GoodsMarket();
/* 433 */             InGame_GoodsMarket.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 438 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 439 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 441 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 442 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncomeProduction"), Colors.HOVER_GOLD));
/* 443 */             nElements.add(new MenuElement_HoverElement(nData));
/* 444 */             nData.clear();
/*     */             
/* 446 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 449 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 450 */     menuElements.add(new Text_TitleBlueSort((iSortID == 8 || iSortID == 9), (iSortID == 9), Game.lang.get("ShareInWorldProduction"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 456 */             if (InGame_GoodsMarket.iSortID == 8) {
/* 457 */               InGame_GoodsMarket.iSortID = 9;
/*     */             } else {
/* 459 */               InGame_GoodsMarket.iSortID = 8;
/*     */             } 
/*     */             
/* 462 */             Game.menuManager.rebuildInGame_GoodsMarket();
/* 463 */             InGame_GoodsMarket.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 468 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 469 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 471 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 472 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ShareInWorldProduction"), Colors.HOVER_GOLD));
/* 473 */             nElements.add(new MenuElement_HoverElement(nData));
/* 474 */             nData.clear();
/*     */             
/* 476 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 479 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 482 */     if (lResources.size() == 0) {
/* 483 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */           {
/*     */             public void actionElement() {
/* 486 */               if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 487 */                 InGame_Goods.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */               } else {
/*     */                 
/* 490 */                 InGame_Goods.iCivID = Game.player.iCivID;
/*     */               } 
/*     */               
/* 493 */               InGame_Goods.sortBy = 0;
/* 494 */               Game.menuManager.rebuildInGame_Goods();
/* 495 */               Game.menuManager.setVisibleInGame_Goods(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 500 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 501 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 503 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers") + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 504 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 505 */               nElements.add(new MenuElement_HoverElement(nData));
/* 506 */               nData.clear();
/*     */               
/* 508 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 511 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 514 */       List<Integer> production = new ArrayList<>();
/*     */       
/* 516 */       for (int m = 0; m < Game.getCivsSize(); m++) {
/* 517 */         production.add(Integer.valueOf(0));
/*     */       }
/*     */       
/* 520 */       List<Float> lMarketShare = new ArrayList<>();
/*     */       
/* 522 */       for (int n = 0, iSize = lResources.size(); n < iSize; n++) {
/* 523 */         lMarketShare.add(Float.valueOf(((Float)lProduction.get(n)).floatValue() * 100.0F / ((Integer)ResourcesManager.worldResourcesProduced.get(((Integer)lResources.get(n)).intValue())).intValue() * 100.0F));
/*     */         
/* 525 */         if (!Game.getCiv(iActiveCivID).getTechResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(n)).RequiredTechID)) {
/* 526 */           lProductionEfficiency.set(n, Float.valueOf(0.0F));
/*     */         } else {
/*     */           
/* 529 */           lProductionEfficiency.set(n, Float.valueOf(((Float)lProductionEfficiency.get(n)).floatValue() / ((Integer)lProvinces.get(n)).intValue()));
/*     */         } 
/*     */       } 
/*     */       
/* 533 */       int textW = (menuWidth - paddingLeft * 2 - maxGoodsW - CFG.PADDING) / 4;
/*     */       
/* 535 */       while (lResources.size() > 0) {
/* 536 */         int toAddID = 0;
/*     */         
/* 538 */         if (iSortID == 0) {
/* 539 */           for (int o = 1; o < lResources.size(); o++) {
/* 540 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(((Integer)lResources.get(toAddID)).intValue()), ResourcesManager.getResourceName(((Integer)lResources.get(o)).intValue()))) {
/* 541 */               toAddID = o;
/*     */             }
/*     */           } 
/* 544 */         } else if (iSortID == 1) {
/* 545 */           for (int o = 1; o < lResources.size(); o++) {
/* 546 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(((Integer)lResources.get(o)).intValue()), ResourcesManager.getResourceName(((Integer)lResources.get(toAddID)).intValue()))) {
/* 547 */               toAddID = o;
/*     */             }
/*     */           } 
/* 550 */         } else if (iSortID == 2) {
/* 551 */           for (int o = 1; o < lResources.size(); o++) {
/* 552 */             if (((Integer)lProvinces.get(o)).intValue() > ((Integer)lProvinces.get(toAddID)).intValue()) {
/* 553 */               toAddID = o;
/*     */             }
/*     */           } 
/* 556 */         } else if (iSortID == 3) {
/* 557 */           for (int o = 1; o < lResources.size(); o++) {
/* 558 */             if (((Integer)lProvinces.get(o)).intValue() < ((Integer)lProvinces.get(toAddID)).intValue()) {
/* 559 */               toAddID = o;
/*     */             }
/*     */           } 
/* 562 */         } else if (iSortID == 4) {
/* 563 */           for (int o = 1; o < lResources.size(); o++) {
/* 564 */             if (((Float)lProduction.get(o)).floatValue() > ((Float)lProduction.get(toAddID)).floatValue()) {
/* 565 */               toAddID = o;
/*     */             }
/*     */           } 
/* 568 */         } else if (iSortID == 5) {
/* 569 */           for (int o = 1; o < lResources.size(); o++) {
/* 570 */             if (((Float)lProduction.get(o)).floatValue() < ((Float)lProduction.get(toAddID)).floatValue()) {
/* 571 */               toAddID = o;
/*     */             }
/*     */           } 
/* 574 */         } else if (iSortID == 6) {
/* 575 */           for (int o = 1; o < lResources.size(); o++) {
/* 576 */             if (((Float)lIncome.get(o)).floatValue() > ((Float)lIncome.get(toAddID)).floatValue()) {
/* 577 */               toAddID = o;
/*     */             }
/*     */           } 
/* 580 */         } else if (iSortID == 7) {
/* 581 */           for (int o = 1; o < lResources.size(); o++) {
/* 582 */             if (((Float)lIncome.get(o)).floatValue() < ((Float)lIncome.get(toAddID)).floatValue()) {
/* 583 */               toAddID = o;
/*     */             }
/*     */           } 
/* 586 */         } else if (iSortID == 8) {
/* 587 */           for (int o = 1; o < lResources.size(); o++) {
/* 588 */             if (((Float)lMarketShare.get(o)).floatValue() > ((Float)lMarketShare.get(toAddID)).floatValue()) {
/* 589 */               toAddID = o;
/*     */             }
/*     */           } 
/* 592 */         } else if (iSortID == 9) {
/* 593 */           for (int o = 1; o > lResources.size(); o++) {
/* 594 */             if (((Float)lMarketShare.get(o)).floatValue() < ((Float)lMarketShare.get(toAddID)).floatValue()) {
/* 595 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 600 */         buttonX = paddingLeft + maxGoodsW + CFG.PADDING;
/*     */         
/* 602 */         if (((Float)lProduction.get(toAddID)).floatValue() > 0.0F) {
/* 603 */           menuElements.add(new Text_StaticGoods("" + CFG.getNumberWithSpaces("" + lProvinces.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, textW, maxGoodsH, ((Integer)lResources.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 606 */                   InGame_GoodsMarket_Resource.iResourceID = getCurrent();
/* 607 */                   InGame_GoodsMarket_Resource.iActiveCivID = InGame_GoodsMarket.iActiveCivID;
/* 608 */                   Game.menuManager.rebuildInGame_GoodsMarketResource();
/* 609 */                   InGame_GoodsMarket_Resource.lTime = 0L;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 614 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 615 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */                   
/* 618 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Resource") + ": ", ResourcesManager.getResourceName(getCurrent()), getCurrent(), CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 619 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 620 */                   nData.clear();
/*     */                   
/* 622 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 623 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 624 */                   nData.clear();
/*     */                   
/* 626 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", getText(), Images.provinces, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 627 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 628 */                   nData.clear();
/*     */                   
/* 630 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 631 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 632 */                   nData.clear();
/*     */                   
/* 634 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_GoodsMarket.iActiveCivID).getCivName() + ": "));
/* 635 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(ResourcesManager.getResourceName(getCurrent()), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 636 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 637 */                   nData.clear();
/*     */                   
/* 639 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 642 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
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
/* 692 */           menuElements.add(new Text_StaticGoods("" + ((((Float)lProduction.get(toAddID)).floatValue() >= 1000.0F) ? CFG.getNumberWithSpaces("" + CFG.getPrecision2(((Float)lProduction.get(toAddID)).floatValue(), 1)) : CFG.getPrecision2(((Float)lProduction.get(toAddID)).floatValue(), 10)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, textW, maxGoodsH, ((Integer)lResources.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 695 */                   InGame_Goods_Provinces.RESOURCE_ID = getCurrent();
/* 696 */                   InGame_Goods_Provinces.lTime = 0L;
/* 697 */                   InGame_GoodsMarket.lTime = 0L;
/* 698 */                   Game.menuManager.rebuildInGame_Goods_Provinces();
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 703 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 704 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 706 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Resource") + ": ", ResourcesManager.getResourceName(getCurrent()), getCurrent(), CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 707 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 708 */                   nData.clear();
/*     */                   
/* 710 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 711 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 712 */                   nData.clear();
/*     */                   
/* 714 */                   int numOfProvinces = 0;
/*     */                   
/* 716 */                   for (int i = 0; i < Game.getCiv(InGame_GoodsMarket.iActiveCivID).getNumOfProvinces(); i++) {
/* 717 */                     if (Game.getProvince(Game.getCiv(InGame_GoodsMarket.iActiveCivID).getProvinceID(i)).getResourceID() == getCurrent()) {
/* 718 */                       numOfProvinces++;
/*     */                     }
/*     */                   } 
/*     */                   
/* 722 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 723 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + numOfProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 724 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 725 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 726 */                   nData.clear();
/*     */                   
/* 728 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 729 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 730 */                   nData.clear();
/*     */                   
/* 732 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces") + ": "));
/* 733 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(ResourcesManager.getResourceName(getCurrent()), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 734 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 735 */                   nData.clear();
/*     */                   
/* 737 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */                 }
/*     */               });
/* 740 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */           
/* 742 */           menuElements.add(new Text_StaticGoods("" + CFG.getPrecision2(((Float)lIncome.get(toAddID)).floatValue(), (((Float)lIncome.get(toAddID)).floatValue() < 1.0F) ? 100 : 10), CFG.FONT_BOLD_SMALL, -1, buttonX, buttonY, textW, maxGoodsH, ((Integer)lResources.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 745 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 746 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 748 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Resource") + ": ", ResourcesManager.getResourceName(getCurrent()), getCurrent(), CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 749 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 750 */                   nData.clear();
/*     */                   
/* 752 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 753 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 754 */                   nData.clear();
/*     */                   
/* 756 */                   int numOfProvinces = 0;
/*     */                   
/* 758 */                   for (int i = 0; i < Game.getCiv(InGame_GoodsMarket.iActiveCivID).getNumOfProvinces(); i++) {
/* 759 */                     if (Game.getProvince(Game.getCiv(InGame_GoodsMarket.iActiveCivID).getProvinceID(i)).getResourceID() == getCurrent()) {
/* 760 */                       numOfProvinces++;
/*     */                     }
/*     */                   } 
/*     */                   
/* 764 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 765 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + numOfProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 766 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 767 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 768 */                   nData.clear();
/*     */                   
/* 770 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 protected Color getColor(boolean isActive) {
/* 775 */                   if (isActive)
/* 776 */                     return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE; 
/* 777 */                   if (getIsHovered()) {
/* 778 */                     return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */                   }
/* 780 */                   return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */                 }
/*     */               });
/* 783 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 788 */           menuElements.add(new Text_StaticGoods_ProgressBar("" + CFG.getPrecision2(Math.min(100.0F, ((Float)lMarketShare.get(toAddID)).floatValue()), (((Float)lMarketShare.get(toAddID)).floatValue() < 1.0F) ? 100 : 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, textW, maxGoodsH, Math.min(1.0F, ((Float)lMarketShare.get(toAddID)).floatValue() / 100.0F), ((Integer)lResources.get(toAddID)).intValue(), true)
/*     */               {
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
/*     */                 public void actionElement()
/*     */                 {
/* 802 */                   InGame_Goods_LargestProducers.RESOURCE_ID = getCurrent();
/* 803 */                   InGame_Goods_LargestProducers.lTime = 0L;
/* 804 */                   InGame_GoodsMarket.lTime = 0L;
/* 805 */                   Game.menuManager.rebuildInGame_Goods_LargestProducers();
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void drawBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 813 */                   this.menuElementHover = Text_StaticBG_LargestProducer.getHoverLargestProducers(getCurrent(), false);
/*     */                 }
/*     */               });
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
/* 842 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */           int i1;
/* 844 */           for (i1 = 0; i1 < Game.getCivsSize(); i1++) {
/* 845 */             production.set(i1, Integer.valueOf(0));
/*     */           }
/*     */           
/* 848 */           for (i1 = 0; i1 < Game.getProvincesSize(); i1++) {
/* 849 */             if (Game.getProvince(i1).getResourceID() == ((Integer)lResources.get(toAddID)).intValue() && !Game.getProvince(i1).getSeaProvince() && Game.getProvince(i1).getCivID() > 0) {
/* 850 */               production.set(Game.getProvince(i1).getCivID(), Integer.valueOf(((Integer)production.get(Game.getProvince(i1).getCivID())).intValue() + (int)(ResourcesManager.getProducedGoods(i1) * 100.0F)));
/*     */             }
/*     */           } 
/*     */           
/* 854 */           int civProducerPosition = 1;
/*     */           
/* 856 */           for (int i2 = 0; i2 < Game.getCivsSize(); i2++) {
/* 857 */             if (((Integer)production.get(iActiveCivID)).intValue() < ((Integer)production.get(i2)).intValue()) {
/* 858 */               civProducerPosition++;
/*     */             }
/*     */           } 
/*     */           
/* 862 */           menuElements.add(new TextIcon_Resource2("#" + civProducerPosition, ((Integer)lResources.get(toAddID)).intValue(), paddingLeft, buttonY, maxGoodsW, maxGoodsH, menuWidth - paddingLeft * 2)
/*     */               {
/*     */                 boolean numberOne = false;
/*     */                 
/*     */                 public void actionElement() {
/* 867 */                   InGame_GoodsMarket_Resource.iResourceID = getCurrent();
/* 868 */                   InGame_GoodsMarket_Resource.iActiveCivID = InGame_GoodsMarket.iActiveCivID;
/* 869 */                   Game.menuManager.rebuildInGame_GoodsMarketResource();
/* 870 */                   InGame_GoodsMarket_Resource.lTime = 0L;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void setCurrent(int nCurrent) {
/* 875 */                   this.numberOne = true;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 protected Color getColor(boolean isActive) {
/* 880 */                   if (this.numberOne) {
/* 881 */                     return Colors.HOVER_GOLD;
/*     */                   }
/*     */                   
/* 884 */                   return super.getColor(isActive);
/*     */                 }
/*     */               });
/* 887 */           if (civProducerPosition == 1) {
/* 888 */             ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(1);
/*     */           }
/*     */           
/* 891 */           buttonY += maxGoodsH + CFG.PADDING;
/*     */         } 
/*     */         
/* 894 */         lResources.remove(toAddID);
/* 895 */         lIncome.remove(toAddID);
/* 896 */         lProduction.remove(toAddID);
/* 897 */         lMarketShare.remove(toAddID);
/* 898 */         lProductionEfficiency.remove(toAddID);
/* 899 */         lProvinces.remove(toAddID);
/*     */       } 
/*     */       
/* 902 */       production.clear();
/*     */     } 
/*     */     
/* 905 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 907 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 909 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("ProducedGoods"), Game.getCiv(iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 912 */             return InGame_GoodsMarket.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 917 */             return InGame_GoodsMarket.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 924 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 925 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 928 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 929 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 930 */     ImageManager.getImage(Images.goodsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.goodsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.goodsOver).getHeight()));
/*     */     
/* 932 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 937 */     super.setVisible(visible);
/* 938 */     lTime = CFG.currentTimeMillis;
/* 939 */     lTime2 = lTime;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Goods\InGame_GoodsMarket.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */