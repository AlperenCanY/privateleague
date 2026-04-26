/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.Continents;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ReligionTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Graph.InGame_GraphPopulation;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_RightPopulation
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  46 */   public static long lTime = 0L;
/*  47 */   public static long lTime2 = 0L;
/*     */   
/*  49 */   public static int iModeID = 0;
/*  50 */   public static int iSortID = 2;
/*     */   
/*  52 */   public static long totalPopulation = 0L;
/*     */   
/*     */   public InGame_RightPopulation() {
/*  55 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  57 */     int paddingLeft = CFG.PADDING;
/*  58 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  60 */     int extraX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  62 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  64 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  65 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  67 */     int buttonYPadding = CFG.PADDING;
/*  68 */     int buttonY = buttonYPadding;
/*  69 */     int buttonX = paddingLeft + Images.boxTitleBORDERWIDTH;
/*     */     
/*  71 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*  72 */     int c0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING - Images.boxTitleBORDERWIDTH) / 2.0F);
/*     */     
/*  74 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Civilizations"), buttonX, buttonY, c0W, buttonH, (iModeID == 0) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/*  77 */             if (InGame_RightPopulation.iModeID != 0) {
/*  78 */               InGame_RightPopulation.iModeID = 0;
/*  79 */               Game.menuManager.rebuildInGame_RightPopulation();
/*  80 */               InGame_RightPopulation.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  86 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  87 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  89 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations"), Colors.HOVER_GOLD));
/*  90 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  91 */             nElements.add(new MenuElement_HoverElement(nData));
/*  92 */             nData.clear();
/*     */             
/*  94 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/*  99 */             if (InGame_RightPopulation.iModeID == 0) {
/* 100 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 103 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 106 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Provinces"), buttonX + CFG.PADDING + c0W, buttonY, c0W, buttonH, (iModeID == 1) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 109 */             if (InGame_RightPopulation.iModeID != 1) {
/* 110 */               InGame_RightPopulation.iModeID = 1;
/* 111 */               Game.menuManager.rebuildInGame_RightPopulation();
/* 112 */               InGame_RightPopulation.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 118 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 119 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 121 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 122 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 123 */             nElements.add(new MenuElement_HoverElement(nData));
/* 124 */             nData.clear();
/*     */             
/* 126 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 131 */             if (InGame_RightPopulation.iModeID == 1) {
/* 132 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 135 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 138 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 141 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Continents"), buttonX, buttonY, c0W, buttonH, (iModeID == 2) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 144 */             if (InGame_RightPopulation.iModeID != 2) {
/* 145 */               InGame_RightPopulation.iModeID = 2;
/* 146 */               Game.menuManager.rebuildInGame_RightPopulation();
/* 147 */               InGame_RightPopulation.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 153 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 154 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 156 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Continents"), Colors.HOVER_GOLD));
/* 157 */             nElements.add(new MenuElement_HoverElement(nData));
/* 158 */             nData.clear();
/*     */             
/* 160 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 165 */             if (InGame_RightPopulation.iModeID == 2) {
/* 166 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 169 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 172 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Religion"), buttonX + CFG.PADDING + c0W, buttonY, c0W, buttonH, (iModeID == 3) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 175 */             if (InGame_RightPopulation.iModeID != 3) {
/* 176 */               InGame_RightPopulation.iModeID = 3;
/* 177 */               Game.menuManager.rebuildInGame_RightPopulation();
/* 178 */               InGame_RightPopulation.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 184 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 185 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 187 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 188 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 189 */             nElements.add(new MenuElement_HoverElement(nData));
/* 190 */             nData.clear();
/*     */             
/* 192 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 197 */             if (InGame_RightPopulation.iModeID == 3) {
/* 198 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 201 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 204 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 206 */     if (iModeID == 0) {
/*     */ 
/*     */       
/* 209 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_POPULATION, Game.lang.get("Civilizations"), Game.lang.get("Population"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuWidth / 2, true)
/*     */         {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 217 */             InGame_GraphPopulation.activeModeID = 0;
/* 218 */             Game.menuManager.rebuildInGame_GraphPopulation();
/*     */           }
/*     */         };
/*     */       
/* 222 */       graphVertical.allowStatisticsMode = false;
/*     */       
/* 224 */       menuElements.add(graphVertical);
/*     */       
/* 226 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 229 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.45F);
/* 230 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.35F);
/* 231 */     int r2W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.2F);
/*     */     
/* 233 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.45F);
/* 234 */     int r1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.35F);
/* 235 */     int r2W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.2F);
/*     */     
/* 237 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 239 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 245 */             if (InGame_RightPopulation.iSortID == 0) {
/* 246 */               InGame_RightPopulation.iSortID = 1;
/*     */             } else {
/* 248 */               InGame_RightPopulation.iSortID = 0;
/*     */             } 
/*     */             
/* 251 */             Game.menuManager.rebuildInGame_RightPopulation();
/* 252 */             InGame_RightPopulation.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 257 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 258 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 260 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 261 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 262 */             nElements.add(new MenuElement_HoverElement(nData));
/* 263 */             nData.clear();
/*     */             
/* 265 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 268 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 269 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 275 */             if (InGame_RightPopulation.iSortID == 2) {
/* 276 */               InGame_RightPopulation.iSortID = 3;
/*     */             } else {
/* 278 */               InGame_RightPopulation.iSortID = 2;
/*     */             } 
/*     */             
/* 281 */             Game.menuManager.rebuildInGame_RightPopulation();
/* 282 */             InGame_RightPopulation.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 287 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 288 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 290 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 291 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 292 */             nElements.add(new MenuElement_HoverElement(nData));
/* 293 */             nData.clear();
/*     */             
/* 295 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 298 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 299 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("GrowthRate"), -1, buttonX, buttonY, r2W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 305 */             if (InGame_RightPopulation.iSortID == 4) {
/* 306 */               InGame_RightPopulation.iSortID = 5;
/*     */             } else {
/* 308 */               InGame_RightPopulation.iSortID = 4;
/*     */             } 
/*     */             
/* 311 */             Game.menuManager.rebuildInGame_RightPopulation();
/* 312 */             InGame_RightPopulation.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 317 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 318 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 320 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 321 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": " + Game.lang.get("GrowthRate"), Colors.HOVER_GOLD));
/* 322 */             nElements.add(new MenuElement_HoverElement(nData));
/* 323 */             nData.clear();
/*     */             
/* 325 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 328 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*     */     try {
/* 331 */       if (iModeID == 0) {
/* 332 */         List<Integer> tCivs = new ArrayList<>();
/* 333 */         List<Long> tPopulation = new ArrayList<>();
/* 334 */         List<Float> tGrowthRate = new ArrayList<>();
/*     */         
/* 336 */         for (int k = 1; k < Game.getCivsSize(); k++) {
/* 337 */           if (Game.getCiv(k).getNumOfProvinces() > 0) {
/* 338 */             tCivs.add(Integer.valueOf(k));
/* 339 */             tPopulation.add(Long.valueOf(Game.getCiv(k).getPopulationTotal()));
/* 340 */             tGrowthRate.add(Float.valueOf(Game.getCiv(k).getAverageGrowthRate()));
/*     */           } 
/*     */         } 
/*     */         
/* 344 */         while (tCivs.size() > 0) {
/* 345 */           int toAddID = 0;
/*     */           
/* 347 */           if (iSortID == 0) {
/* 348 */             for (int o = 1; o < tCivs.size(); o++) {
/* 349 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 350 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 353 */           } else if (iSortID == 1) {
/* 354 */             for (int o = 1; o < tCivs.size(); o++) {
/* 355 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 356 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 359 */           } else if (iSortID == 2) {
/* 360 */             for (int o = 1; o < tCivs.size(); o++) {
/* 361 */               if (((Long)tPopulation.get(toAddID)).longValue() < ((Long)tPopulation.get(o)).longValue()) {
/* 362 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 365 */           } else if (iSortID == 3) {
/* 366 */             for (int o = 1; o < tCivs.size(); o++) {
/* 367 */               if (((Long)tPopulation.get(toAddID)).longValue() > ((Long)tPopulation.get(o)).longValue()) {
/* 368 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 371 */           } else if (iSortID == 4) {
/* 372 */             for (int o = 1; o < tCivs.size(); o++) {
/* 373 */               if (((Float)tGrowthRate.get(toAddID)).floatValue() < ((Float)tGrowthRate.get(o)).floatValue()) {
/* 374 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 377 */           } else if (iSortID == 5) {
/* 378 */             for (int o = 1; o < tCivs.size(); o++) {
/* 379 */               if (((Float)tGrowthRate.get(toAddID)).floatValue() > ((Float)tGrowthRate.get(o)).floatValue()) {
/* 380 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 385 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */ 
/*     */           
/* 389 */           menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 392 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 393 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 394 */                       Game.menuManager.rebuildInGame_Civ();
/*     */                     } else {
/*     */                       
/* 397 */                       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                       
/* 399 */                       Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 400 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                       
/* 402 */                       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 403 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                       }
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 411 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 412 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 414 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), Game.lang.get("Provinces") + ": " + CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getNumOfProvinces())));
/* 415 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 416 */                   nData.clear();
/*     */                   
/* 418 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 419 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 420 */                   nData.clear();
/*     */                   
/* 422 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WorldsPopulation") + ": ", CFG.getPrecision2((float)Game.getCiv(getCurrent()).getPopulationTotal() / (float)InGame_RightPopulation.totalPopulation * 100.0F, 100) + "%", Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 423 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 424 */                   nData.clear();
/*     */                   
/* 426 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 429 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 431 */           menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPopulation.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 432 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 434 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tGrowthRate.get(toAddID)).floatValue(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 435 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 437 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 439 */           tCivs.remove(toAddID);
/* 440 */           tPopulation.remove(toAddID);
/* 441 */           tGrowthRate.remove(toAddID);
/*     */         }
/*     */       
/* 444 */       } else if (iModeID == 1) {
/* 445 */         List<Integer> tProvinces = new ArrayList<>();
/* 446 */         List<Integer> tPopulation = new ArrayList<>();
/* 447 */         List<Float> tGrowthRate = new ArrayList<>();
/*     */         
/* 449 */         for (int k = 0; k < Game.getProvincesSize(); k++) {
/* 450 */           if (Game.getProvince(k).getCivID() > 0) {
/* 451 */             tProvinces.add(Integer.valueOf(k));
/* 452 */             tPopulation.add(Integer.valueOf(Game.getProvince(k).getPopulationTotal()));
/* 453 */             tGrowthRate.add(Float.valueOf(Game.getProvince(k).getGrowthRateWithBonuses()));
/*     */           } 
/*     */         } 
/*     */         
/* 457 */         int maxProvinces = 250;
/*     */         
/* 459 */         while (tProvinces.size() > 0 && maxProvinces-- > 0) {
/* 460 */           int toAddID = 0;
/*     */           
/* 462 */           if (iSortID == 0) {
/* 463 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 464 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 465 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 468 */           } else if (iSortID == 1) {
/* 469 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 470 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 471 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 474 */           } else if (iSortID == 2) {
/* 475 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 476 */               if (((Integer)tPopulation.get(toAddID)).intValue() < ((Integer)tPopulation.get(o)).intValue()) {
/* 477 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 480 */           } else if (iSortID == 3) {
/* 481 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 482 */               if (((Integer)tPopulation.get(toAddID)).intValue() > ((Integer)tPopulation.get(o)).intValue()) {
/* 483 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 486 */           } else if (iSortID == 4) {
/* 487 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 488 */               if (((Float)tGrowthRate.get(toAddID)).floatValue() < ((Float)tGrowthRate.get(o)).floatValue()) {
/* 489 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 492 */           } else if (iSortID == 5) {
/* 493 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 494 */               if (((Float)tGrowthRate.get(toAddID)).floatValue() > ((Float)tGrowthRate.get(o)).floatValue()) {
/* 495 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 500 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 503 */           menuElements.add(new Text_StaticBG_ID_Flag(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 506 */                   if (Game.iActiveProvince == getCurrent()) {
/* 507 */                     Game.menuManager.hideCourtCiv();
/* 508 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*     */                     
/* 510 */                     Game.setActiveProvinceID(getCurrent());
/* 511 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 512 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } else {
/*     */                     
/* 515 */                     Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                     
/* 517 */                     Game.setActiveProvinceID(getCurrent());
/* 518 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                     
/* 520 */                     if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 521 */                       Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 528 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 529 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 531 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(getCurrent()).getCivID(), Game.getProvince(getCurrent()).getProvinceName()));
/* 532 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 533 */                   nData.clear();
/*     */                   
/* 535 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 536 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 537 */                   nData.clear();
/*     */                   
/* 539 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WorldsPopulation") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getPopulationTotal() / (float)InGame_RightPopulation.totalPopulation * 100.0F, 1000) + "%", Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 540 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 541 */                   nData.clear();
/*     */                   
/* 543 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 546 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 548 */           menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPopulation.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 549 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 551 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tGrowthRate.get(toAddID)).floatValue(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 552 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 554 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 556 */           tProvinces.remove(toAddID);
/* 557 */           tPopulation.remove(toAddID);
/* 558 */           tGrowthRate.remove(toAddID);
/*     */         }
/*     */       
/* 561 */       } else if (iModeID == 2) {
/* 562 */         List<Integer> tContinents = new ArrayList<>();
/* 563 */         List<Integer> tPopulation = new ArrayList<>();
/* 564 */         List<Float> tGrowthRate = new ArrayList<>();
/* 565 */         List<Integer> tProvinces = new ArrayList<>();
/*     */         int k;
/* 567 */         for (k = 0; k < Game.continents.iContinentsSize; k++) {
/* 568 */           tContinents.add(Integer.valueOf(k));
/* 569 */           tPopulation.add(Integer.valueOf(0));
/* 570 */           tGrowthRate.add(Float.valueOf(0.0F));
/* 571 */           tProvinces.add(Integer.valueOf(0));
/*     */         } 
/*     */         
/* 574 */         for (k = 0; k < Game.getProvincesSize(); k++) {
/* 575 */           if (Game.getProvince(k).getCivID() > 0) {
/* 576 */             tPopulation.set(Game.getProvince(k).getContinent(), Integer.valueOf(((Integer)tPopulation.get(Game.getProvince(k).getContinent())).intValue() + Game.getProvince(k).getPopulationTotal()));
/* 577 */             tGrowthRate.set(Game.getProvince(k).getContinent(), Float.valueOf(((Float)tGrowthRate.get(Game.getProvince(k).getContinent())).floatValue() + Game.getProvince(k).getGrowthRateWithBonuses()));
/* 578 */             tProvinces.set(Game.getProvince(k).getContinent(), Integer.valueOf(((Integer)tProvinces.get(Game.getProvince(k).getContinent())).intValue() + 1));
/*     */           } 
/*     */         } 
/*     */         
/* 582 */         tContinents.remove(0);
/* 583 */         tPopulation.remove(0);
/* 584 */         tGrowthRate.remove(0);
/* 585 */         tProvinces.remove(0);
/*     */         
/* 587 */         for (int o = 0; o < tContinents.size(); o++) {
/* 588 */           tGrowthRate.set(o, Float.valueOf(((Float)tGrowthRate.get(o)).floatValue() / ((Integer)tProvinces.get(o)).intValue()));
/*     */         }
/*     */         
/* 591 */         while (tContinents.size() > 0) {
/* 592 */           int toAddID = 0;
/*     */           
/* 594 */           if (iSortID == 0) {
/* 595 */             for (int m = 1; m < tContinents.size(); m++) {
/* 596 */               if (CFG.compareAlphabetic_TwoString(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName, ((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(m)).intValue())).sName)) {
/* 597 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 600 */           } else if (iSortID == 1) {
/* 601 */             for (int m = 1; m < tContinents.size(); m++) {
/* 602 */               if (CFG.compareAlphabetic_TwoString(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(m)).intValue())).sName, ((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName)) {
/* 603 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 606 */           } else if (iSortID == 2) {
/* 607 */             for (int m = 1; m < tContinents.size(); m++) {
/* 608 */               if (((Integer)tPopulation.get(toAddID)).intValue() < ((Integer)tPopulation.get(m)).intValue()) {
/* 609 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 612 */           } else if (iSortID == 3) {
/* 613 */             for (int m = 1; m < tContinents.size(); m++) {
/* 614 */               if (((Integer)tPopulation.get(toAddID)).intValue() > ((Integer)tPopulation.get(m)).intValue()) {
/* 615 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 618 */           } else if (iSortID == 4) {
/* 619 */             for (int m = 1; m < tContinents.size(); m++) {
/* 620 */               if (((Float)tGrowthRate.get(toAddID)).floatValue() < ((Float)tGrowthRate.get(m)).floatValue()) {
/* 621 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 624 */           } else if (iSortID == 5) {
/* 625 */             for (int m = 1; m < tContinents.size(); m++) {
/* 626 */               if (((Float)tGrowthRate.get(toAddID)).floatValue() > ((Float)tGrowthRate.get(m)).floatValue()) {
/* 627 */                 toAddID = m;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 632 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 635 */           menuElements.add(new Text_StaticBG_ID(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName, CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tContinents.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 638 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 639 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 641 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(((Continents.Continent)Game.continents.lContinents.get(getCurrent())).sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 642 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 643 */                   nData.clear();
/*     */                   
/* 645 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 646 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 647 */                   nData.clear();
/*     */                   
/* 649 */                   int tPop = 0;
/*     */                   
/* 651 */                   for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 652 */                     if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getContinent() == getCurrent()) {
/* 653 */                       tPop += Game.getProvince(i).getPopulationTotal();
/*     */                     }
/*     */                   } 
/*     */                   
/* 657 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + tPop), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 658 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 659 */                   nData.clear();
/*     */                   
/* 661 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WorldsPopulation") + ": ", CFG.getPrecision2(tPop / (float)InGame_RightPopulation.totalPopulation * 100.0F, 1000) + "%", Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 662 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 663 */                   nData.clear();
/*     */                   
/* 665 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 668 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 670 */           menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPopulation.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 671 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 673 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tGrowthRate.get(toAddID)).floatValue(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 674 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 676 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 678 */           tContinents.remove(toAddID);
/* 679 */           tPopulation.remove(toAddID);
/* 680 */           tGrowthRate.remove(toAddID);
/*     */         }
/*     */       
/* 683 */       } else if (iModeID == 3) {
/* 684 */         List<Integer> tReligion = new ArrayList<>();
/* 685 */         List<Integer> tPopulation = new ArrayList<>();
/* 686 */         List<Float> tGrowthRate = new ArrayList<>();
/* 687 */         List<Integer> tProvinces = new ArrayList<>();
/*     */         int k;
/* 689 */         for (k = 0; k < Game.religionManager.getReligionsSize(); k++) {
/* 690 */           tReligion.add(Integer.valueOf(k));
/* 691 */           tPopulation.add(Integer.valueOf(0));
/* 692 */           tGrowthRate.add(Float.valueOf(0.0F));
/* 693 */           tProvinces.add(Integer.valueOf(0));
/*     */         } 
/*     */         
/* 696 */         for (k = 0; k < Game.getProvincesSize(); k++) {
/* 697 */           if (Game.getProvince(k).getCivID() > 0) {
/* 698 */             tPopulation.set(Game.getProvince(k).getReligion(), Integer.valueOf(((Integer)tPopulation.get(Game.getProvince(k).getReligion())).intValue() + Game.getProvince(k).getPopulationTotal()));
/* 699 */             tGrowthRate.set(Game.getProvince(k).getReligion(), Float.valueOf(((Float)tGrowthRate.get(Game.getProvince(k).getReligion())).floatValue() + Game.getProvince(k).getGrowthRateWithBonuses()));
/* 700 */             tProvinces.set(Game.getProvince(k).getReligion(), Integer.valueOf(((Integer)tProvinces.get(Game.getProvince(k).getReligion())).intValue() + 1));
/*     */           } 
/*     */         } 
/*     */         
/* 704 */         for (int o = 0; o < tReligion.size(); o++) {
/* 705 */           tGrowthRate.set(o, Float.valueOf(((Float)tGrowthRate.get(o)).floatValue() / ((Integer)tProvinces.get(o)).intValue()));
/*     */         }
/*     */         
/* 708 */         while (tReligion.size() > 0) {
/* 709 */           int toAddID = 0;
/*     */           
/* 711 */           if (iSortID == 0) {
/* 712 */             for (int m = 1; m < tReligion.size(); m++) {
/* 713 */               if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligion.get(m)).intValue())).Name)) {
/* 714 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 717 */           } else if (iSortID == 1) {
/* 718 */             for (int m = 1; m < tReligion.size(); m++) {
/* 719 */               if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligion.get(m)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name)) {
/* 720 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 723 */           } else if (iSortID == 2) {
/* 724 */             for (int m = 1; m < tReligion.size(); m++) {
/* 725 */               if (((Integer)tPopulation.get(toAddID)).intValue() < ((Integer)tPopulation.get(m)).intValue()) {
/* 726 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 729 */           } else if (iSortID == 3) {
/* 730 */             for (int m = 1; m < tReligion.size(); m++) {
/* 731 */               if (((Integer)tPopulation.get(toAddID)).intValue() > ((Integer)tPopulation.get(m)).intValue()) {
/* 732 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 735 */           } else if (iSortID == 4) {
/* 736 */             for (int m = 1; m < tReligion.size(); m++) {
/* 737 */               if (((Float)tGrowthRate.get(toAddID)).floatValue() < ((Float)tGrowthRate.get(m)).floatValue()) {
/* 738 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 741 */           } else if (iSortID == 5) {
/* 742 */             for (int m = 1; m < tReligion.size(); m++) {
/* 743 */               if (((Float)tGrowthRate.get(toAddID)).floatValue() > ((Float)tGrowthRate.get(m)).floatValue()) {
/* 744 */                 toAddID = m;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 749 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */           
/* 751 */           menuElements.add(new ButtonStatsRectIMG_Religion((Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name, ((Integer)tReligion.get(toAddID)).intValue(), buttonX, buttonY, r0W2, buttonH, ImageManager.getImage(Images.religion).getWidth(), 0)
/*     */               {
/*     */                 public void buildElementHover() {
/* 754 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 755 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 757 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.religionManager.getReligion(this.imageID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 758 */                   nData.add(new MenuElement_HoverElement_Type_ReligionTitle(this.imageID, CFG.PADDING, 0));
/* 759 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 760 */                   nData.clear();
/*     */                   
/* 762 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 763 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 764 */                   nData.clear();
/*     */                   
/* 766 */                   int tPop = 0;
/*     */                   
/* 768 */                   for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 769 */                     if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getReligion() == this.imageID) {
/* 770 */                       tPop += Game.getProvince(i).getPopulationTotal();
/*     */                     }
/*     */                   } 
/*     */                   
/* 774 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + tPop), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 775 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 776 */                   nData.clear();
/*     */                   
/* 778 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WorldsPopulation") + ": ", CFG.getPrecision2(tPop / (float)InGame_RightPopulation.totalPopulation * 100.0F, 1000) + "%", Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 779 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 780 */                   nData.clear();
/*     */                   
/* 782 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 785 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 787 */           menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPopulation.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 788 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 790 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tGrowthRate.get(toAddID)).floatValue(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 791 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 793 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 795 */           tReligion.remove(toAddID);
/* 796 */           tPopulation.remove(toAddID);
/* 797 */           tGrowthRate.remove(toAddID);
/*     */         } 
/*     */       } 
/* 800 */     } catch (Exception ex) {
/* 801 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 804 */     buttonY = 0;
/*     */     
/* 806 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 807 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 808 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 812 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 814 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 816 */     totalPopulation = 0L;
/*     */     
/* 818 */     for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 819 */       if (Game.getProvince(j).getCivID() > 0) {
/* 820 */         totalPopulation += Game.getProvince(j).getPopulationTotal();
/*     */       }
/*     */     } 
/*     */     
/* 824 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("Population"), Game.lang.get("Total") + ": " + CFG.getNumberWithSpaces("" + totalPopulation), false, false, Images.title600)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 827 */             ImageManager.getImage(this.imageID).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */             
/* 829 */             drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 830 */             drawText(oSB, nPosX + Images.boxTitleBORDERWIDTH / 2, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 835 */             return InGame_RightPopulation.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 839 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 844 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 845 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 848 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 849 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 851 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 852 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 853 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/* 857 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 862 */     super.setVisible(visible);
/* 863 */     lTime = CFG.currentTimeMillis;
/* 864 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 869 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightPopulation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */