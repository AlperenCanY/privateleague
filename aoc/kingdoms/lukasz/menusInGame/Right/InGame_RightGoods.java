/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Resource2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsResources;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods;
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
/*     */ public class InGame_RightGoods
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  51 */   public static long lTime = 0L;
/*  52 */   public static long lTime2 = 0L;
/*     */   
/*  54 */   public static int iActiveResID = -1;
/*  55 */   public static int iSortID = 0;
/*     */   
/*     */   public InGame_RightGoods() {
/*  58 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  60 */     int paddingLeft = CFG.PADDING;
/*  61 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  63 */     int extraX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  65 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  67 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  68 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  70 */     int buttonYPadding = CFG.PADDING;
/*  71 */     int buttonY = CFG.PADDING;
/*  72 */     int buttonX = paddingLeft + Images.boxTitleBORDERWIDTH;
/*     */     
/*  74 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  76 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.5F);
/*  77 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/*  78 */     int r2W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/*     */     
/*  80 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.5F);
/*  81 */     int r1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/*  82 */     int r2W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/*     */     
/*  84 */     List<Integer> tResources = new ArrayList<>();
/*  85 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/*  87 */     int tMaxWidthIcon = 0;
/*     */     int i, iSize;
/*  89 */     for (i = 0, iSize = ResourcesManager.resourceImages.size(); i < iSize; i++) {
/*  90 */       if (tMaxWidthIcon < ((Image)ResourcesManager.resourceImages.get(i)).getWidth()) {
/*  91 */         tMaxWidthIcon = ((Image)ResourcesManager.resourceImages.get(i)).getWidth();
/*     */       }
/*     */     } 
/*     */     
/*  95 */     for (i = 0; i < ResourcesManager.iResourcesSize; i++) {
/*  96 */       tResources.add(Integer.valueOf(i));
/*  97 */       tProvinces.add(Integer.valueOf(0));
/*     */     } 
/*     */     
/* 100 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/* 101 */       if (Game.getProvince(i).getWasteland() < 0 && Game.getProvince(i).getResourceID() >= 0) {
/* 102 */         tProvinces.set(Game.getProvince(i).getResourceID(), Integer.valueOf(((Integer)tProvinces.get(Game.getProvince(i).getResourceID())).intValue() + 1));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 107 */     for (i = tResources.size() - 1; i >= 0; i--) {
/* 108 */       if (((ResourcesManager.Resources)ResourcesManager.lResources.get(((Integer)tResources.get(i)).intValue())).RequiredTechID >= 0) {
/* 109 */         boolean tRemove = true;
/*     */         
/* 111 */         for (int a = 1; a < Game.getCivsSize(); a++) {
/* 112 */           if (Game.getCiv(a).getTechResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(((Integer)tResources.get(i)).intValue())).RequiredTechID)) {
/* 113 */             tRemove = false;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 118 */         if (tRemove) {
/* 119 */           tResources.remove(i);
/* 120 */           tProvinces.remove(i);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 126 */     PieChart_Data nPieChartData = new PieChart_Data() {
/*     */         public float getPieChartValue_ColorR(int i) {
/* 128 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[0];
/*     */         }
/*     */         
/*     */         public float getPieChartValue_ColorG(int i) {
/* 132 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[1];
/*     */         }
/*     */         
/*     */         public float getPieChartValue_ColorB(int i) {
/* 136 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[2];
/*     */         }
/*     */       };
/*     */     
/* 140 */     for (int j = tResources.size() - 1; j >= 0; j--) {
/* 141 */       if (((Integer)tResources.get(j)).intValue() > 0.001F) {
/* 142 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)tResources.get(j)).intValue(), ((Integer)tProvinces.get(j)).intValue()));
/*     */       }
/*     */     } 
/*     */     
/* 146 */     int pieDim = CFG.BUTTON_HEIGHT3 * 2 + CFG.PADDING;
/* 147 */     menuElements.add(new PieChart_WithStatsResources(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 150 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 151 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 152 */             oSB.setColor(Color.WHITE);
/*     */             
/* 154 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 158 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 163 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 164 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 166 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Resources") + ": ", Colors.HOVER_LEFT));
/* 167 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Provinces") + " %", Colors.HOVER_GOLD));
/* 168 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 169 */             nElements.add(new MenuElement_HoverElement(nData));
/* 170 */             nData.clear();
/*     */             
/* 172 */             for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 173 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(this.pieChartData.getCivID(i)) + ": ", CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 10) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 174 */               nElements.add(new MenuElement_HoverElement(nData));
/* 175 */               nData.clear();
/*     */             } 
/*     */             
/* 178 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 187 */     int nY = buttonY;
/* 188 */     int nX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/* 189 */     int nW = menuWidth - paddingLeft - nX;
/*     */     
/* 191 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/*     */     
/* 193 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("LargestGoodsProducers"), Images.goods, nX, nY, nW, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.goods).getWidth(), 0, true)
/*     */         {
/*     */           public void actionElement() {
/* 196 */             Game.menuManager.rebuildInGame_Goods();
/* 197 */             Game.menuManager.setVisibleInGame_Goods(true);
/* 198 */             InGame_Goods.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 203 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 204 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 206 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), Colors.HOVER_GOLD));
/* 207 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 208 */             nElements.add(new MenuElement_HoverElement(nData));
/* 209 */             nData.clear();
/*     */             
/* 211 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 212 */             nElements.add(new MenuElement_HoverElement(nData));
/* 213 */             nData.clear();
/*     */             
/* 215 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 218 */     nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 219 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 220 */           .get("Resources") + ": ", "" + ResourcesManager.iResourcesSize, Images.goods, nX, nY, nW, CFG.BUTTON_HEIGHT3, 
/*     */ 
/*     */           
/* 223 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement()
/*     */           {
/* 227 */             Game.menuManager.rebuildInGame_Goods();
/* 228 */             Game.menuManager.setVisibleInGame_Goods(true);
/* 229 */             InGame_Goods.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 234 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 235 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 237 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), Colors.HOVER_GOLD));
/* 238 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 239 */             nElements.add(new MenuElement_HoverElement(nData));
/* 240 */             nData.clear();
/*     */             
/* 242 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production0"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 243 */             nElements.add(new MenuElement_HoverElement(nData));
/* 244 */             nData.clear();
/*     */             
/* 246 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 247 */             nElements.add(new MenuElement_HoverElement(nData));
/* 248 */             nData.clear();
/*     */             
/* 250 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 251 */             nElements.add(new MenuElement_HoverElement(nData));
/* 252 */             nData.clear();
/*     */             
/* 254 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 255 */             nElements.add(new MenuElement_HoverElement(nData));
/* 256 */             nData.clear();
/*     */             
/* 258 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 259 */             nElements.add(new MenuElement_HoverElement(nData));
/* 260 */             nData.clear();
/*     */             
/* 262 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 267 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 269 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 275 */             if (InGame_RightGoods.iSortID == 0) {
/* 276 */               InGame_RightGoods.iSortID = 1;
/*     */             } else {
/* 278 */               InGame_RightGoods.iSortID = 0;
/*     */             } 
/*     */             
/* 281 */             Game.menuManager.rebuildInGame_RightGoods();
/* 282 */             InGame_RightGoods.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 287 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 288 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 290 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 291 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 292 */             nElements.add(new MenuElement_HoverElement(nData));
/* 293 */             nData.clear();
/*     */             
/* 295 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 298 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 299 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Provinces"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 305 */             if (InGame_RightGoods.iSortID == 2) {
/* 306 */               InGame_RightGoods.iSortID = 3;
/*     */             } else {
/* 308 */               InGame_RightGoods.iSortID = 2;
/*     */             } 
/*     */             
/* 311 */             Game.menuManager.rebuildInGame_RightGoods();
/* 312 */             InGame_RightGoods.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 317 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 318 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 320 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 321 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 322 */             nElements.add(new MenuElement_HoverElement(nData));
/* 323 */             nData.clear();
/*     */             
/* 325 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 328 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 329 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Price"), -1, buttonX, buttonY, r2W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 335 */             if (InGame_RightGoods.iSortID == 4) {
/* 336 */               InGame_RightGoods.iSortID = 5;
/*     */             } else {
/* 338 */               InGame_RightGoods.iSortID = 4;
/*     */             } 
/*     */             
/* 341 */             Game.menuManager.rebuildInGame_RightGoods();
/* 342 */             InGame_RightGoods.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 347 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 348 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 350 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 351 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Price"), Colors.HOVER_GOLD));
/* 352 */             nElements.add(new MenuElement_HoverElement(nData));
/* 353 */             nData.clear();
/*     */             
/* 355 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 358 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*     */     try {
/* 361 */       while (tResources.size() > 0) {
/* 362 */         int toAddID = 0;
/*     */         
/* 364 */         if (iSortID == 0) {
/* 365 */           for (int o = 1; o < tResources.size(); o++) {
/* 366 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(((Integer)tResources.get(toAddID)).intValue()), ResourcesManager.getResourceName(((Integer)tResources.get(o)).intValue()))) {
/* 367 */               toAddID = o;
/*     */             }
/*     */           } 
/* 370 */         } else if (iSortID == 1) {
/* 371 */           for (int o = 1; o < tResources.size(); o++) {
/* 372 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(((Integer)tResources.get(o)).intValue()), ResourcesManager.getResourceName(((Integer)tResources.get(toAddID)).intValue()))) {
/* 373 */               toAddID = o;
/*     */             }
/*     */           } 
/* 376 */         } else if (iSortID == 2) {
/* 377 */           for (int o = 1; o < tResources.size(); o++) {
/* 378 */             if (((Integer)tProvinces.get(toAddID)).intValue() < ((Integer)tProvinces.get(o)).intValue()) {
/* 379 */               toAddID = o;
/*     */             }
/*     */           } 
/* 382 */         } else if (iSortID == 3) {
/* 383 */           for (int o = 1; o < tResources.size(); o++) {
/* 384 */             if (((Integer)tProvinces.get(toAddID)).intValue() > ((Integer)tProvinces.get(o)).intValue()) {
/* 385 */               toAddID = o;
/*     */             }
/*     */           } 
/* 388 */         } else if (iSortID == 4) {
/* 389 */           for (int o = 1; o < tResources.size(); o++) {
/* 390 */             if (ResourcesManager.getPrice(((Integer)tResources.get(toAddID)).intValue()) < ResourcesManager.getPrice(((Integer)tResources.get(o)).intValue())) {
/* 391 */               toAddID = o;
/*     */             }
/*     */           } 
/* 394 */         } else if (iSortID == 5) {
/* 395 */           for (int o = 1; o < tResources.size(); o++) {
/* 396 */             if (ResourcesManager.getPrice(((Integer)tResources.get(toAddID)).intValue()) > ResourcesManager.getPrice(((Integer)tResources.get(o)).intValue())) {
/* 397 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 402 */         buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */         
/* 404 */         menuElements.add(new ButtonStatsRectIMG_Resource2(ResourcesManager.getResourceName(((Integer)tResources.get(toAddID)).intValue()), ((Integer)tResources.get(toAddID)).intValue(), buttonX, buttonY, r0W2, buttonH, tMaxWidthIcon, ((Integer)tResources.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 407 */                 InGame_RightGoods.iActiveResID = getCurrent();
/* 408 */                 Game.menuManager.rebuildInGame_RightGoodsProvinces();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 413 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 414 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 416 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces") + ": ", CFG.FONT_BOLD));
/* 417 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((ResourcesManager.Resources)ResourcesManager.lResources.get(getCurrent())).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 418 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 419 */                 nData.clear();
/*     */                 
/* 421 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 424 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 426 */         menuElements.add(new Text_StaticBG("" + CFG.getNumberWithSpaces("" + tProvinces.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH)
/*     */             {
/*     */               public void buildElementHover() {
/* 429 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 430 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 432 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", getText(), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 433 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 434 */                 nData.clear();
/*     */                 
/* 436 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 439 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 441 */         menuElements.add(new Text_StaticBG(CFG.getPrecision2(ResourcesManager.getPrice(((Integer)tResources.get(toAddID)).intValue()), 100), CFG.FONT_BOLD_SMALL, -1, buttonX, buttonY, r2W2, buttonH)
/*     */             {
/*     */               protected Color getColor(boolean isActive) {
/* 444 */                 if (isActive)
/* 445 */                   return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE; 
/* 446 */                 if (getIsHovered()) {
/* 447 */                   return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */                 }
/* 449 */                 return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */               }
/*     */             });
/* 452 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 454 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 456 */         tResources.remove(toAddID);
/* 457 */         tProvinces.remove(toAddID);
/*     */       } 
/* 459 */     } catch (Exception ex) {
/* 460 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 463 */     buttonY = 0;
/*     */     
/* 465 */     for (int k = 0, m = menuElements.size(); k < m; k++) {
/* 466 */       if (buttonY < ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING) {
/* 467 */         buttonY = ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 471 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 473 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 475 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Resources"), false, false, Images.title600)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 478 */             ImageManager.getImage(this.imageID).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */             
/* 480 */             drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 481 */             drawText(oSB, nPosX + Images.boxTitleBORDERWIDTH / 2, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 486 */             return InGame_RightGoods.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 490 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 495 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 496 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 499 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 500 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 502 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 503 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 504 */     oSB.setColor(Color.WHITE);
/*     */     
/* 506 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 511 */     super.setVisible(visible);
/* 512 */     lTime = CFG.currentTimeMillis;
/* 513 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 518 */     return (super.getVisible() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightGoods.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */