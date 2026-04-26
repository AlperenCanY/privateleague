/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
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
/*     */ public class InGame_RightInfrastructure
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  47 */   public static long lTime = 0L;
/*  48 */   public static long lTime2 = 0L;
/*     */   
/*  50 */   public static int iModeID = 0;
/*  51 */   public static int iSortID = 2;
/*     */   
/*  53 */   public static float totalInfrastructure = 0.0F;
/*     */   
/*     */   public InGame_RightInfrastructure() {
/*  56 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  58 */     int paddingLeft = CFG.PADDING;
/*  59 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  61 */     int extraX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  63 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  65 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  66 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  68 */     int buttonYPadding = CFG.PADDING;
/*  69 */     int buttonY = buttonYPadding;
/*  70 */     int buttonX = paddingLeft + Images.boxTitleBORDERWIDTH;
/*     */     
/*  72 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*  73 */     int c0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING - Images.boxTitleBORDERWIDTH) / 2.0F);
/*     */     
/*  75 */     totalInfrastructure = 0.0F;
/*     */     
/*  77 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  78 */       if (Game.getProvince(i).getCivID() > 0) {
/*  79 */         totalInfrastructure += Game.getProvince(i).getInfrastructure();
/*     */       }
/*     */     } 
/*     */     
/*  83 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Civilizations"), buttonX, buttonY, c0W, buttonH, (iModeID == 0) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/*  86 */             if (InGame_RightInfrastructure.iModeID != 0) {
/*  87 */               InGame_RightInfrastructure.iModeID = 0;
/*  88 */               Game.menuManager.rebuildInGame_RightInfrastructure();
/*  89 */               InGame_RightInfrastructure.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  95 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  96 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  98 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations"), Colors.HOVER_GOLD));
/*  99 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/* 100 */             nElements.add(new MenuElement_HoverElement(nData));
/* 101 */             nData.clear();
/*     */             
/* 103 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 108 */             if (InGame_RightInfrastructure.iModeID == 0) {
/* 109 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 112 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 115 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Provinces"), buttonX + CFG.PADDING + c0W, buttonY, c0W, buttonH, (iModeID == 1) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 118 */             if (InGame_RightInfrastructure.iModeID != 1) {
/* 119 */               InGame_RightInfrastructure.iModeID = 1;
/* 120 */               Game.menuManager.rebuildInGame_RightInfrastructure();
/* 121 */               InGame_RightInfrastructure.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 127 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 128 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 130 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 131 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 132 */             nElements.add(new MenuElement_HoverElement(nData));
/* 133 */             nData.clear();
/*     */             
/* 135 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 140 */             if (InGame_RightInfrastructure.iModeID == 1) {
/* 141 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 144 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 147 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 150 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Continents"), buttonX, buttonY, c0W, buttonH, (iModeID == 2) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 153 */             if (InGame_RightInfrastructure.iModeID != 2) {
/* 154 */               InGame_RightInfrastructure.iModeID = 2;
/* 155 */               Game.menuManager.rebuildInGame_RightInfrastructure();
/* 156 */               InGame_RightInfrastructure.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 162 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 163 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 165 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Continents"), Colors.HOVER_GOLD));
/* 166 */             nElements.add(new MenuElement_HoverElement(nData));
/* 167 */             nData.clear();
/*     */             
/* 169 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 174 */             if (InGame_RightInfrastructure.iModeID == 2) {
/* 175 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 178 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 181 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Religion"), buttonX + CFG.PADDING + c0W, buttonY, c0W, buttonH, (iModeID == 3) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 184 */             if (InGame_RightInfrastructure.iModeID != 3) {
/* 185 */               InGame_RightInfrastructure.iModeID = 3;
/* 186 */               Game.menuManager.rebuildInGame_RightInfrastructure();
/* 187 */               InGame_RightInfrastructure.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 193 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 194 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 196 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 197 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 198 */             nElements.add(new MenuElement_HoverElement(nData));
/* 199 */             nData.clear();
/*     */             
/* 201 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 206 */             if (InGame_RightInfrastructure.iModeID == 3) {
/* 207 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 210 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 213 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 215 */     if (iModeID == 0 && totalInfrastructure > 0.0F) {
/*     */ 
/*     */       
/* 218 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_INFRASTRUCTURE, Game.lang.get("Civilizations"), Game.lang.get("Infrastructure"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuWidth / 2, true)
/*     */         {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 226 */             InGame_GraphPopulation.activeModeID = 3;
/* 227 */             Game.menuManager.rebuildInGame_GraphPopulation();
/*     */           }
/*     */         };
/*     */       
/* 231 */       graphVertical.allowStatisticsMode = false;
/*     */       
/* 233 */       menuElements.add(graphVertical);
/*     */       
/* 235 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 239 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.5F);
/* 240 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/* 241 */     int r2W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/*     */     
/* 243 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.5F);
/* 244 */     int r1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/* 245 */     int r2W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/*     */     
/* 247 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 249 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 255 */             if (InGame_RightInfrastructure.iSortID == 0) {
/* 256 */               InGame_RightInfrastructure.iSortID = 1;
/*     */             } else {
/* 258 */               InGame_RightInfrastructure.iSortID = 0;
/*     */             } 
/*     */             
/* 261 */             Game.menuManager.rebuildInGame_RightInfrastructure();
/* 262 */             InGame_RightInfrastructure.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 267 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 268 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 270 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 271 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 272 */             nElements.add(new MenuElement_HoverElement(nData));
/* 273 */             nData.clear();
/*     */             
/* 275 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 278 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 279 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), (iModeID == 1) ? Game.lang.get("Economy") : Game.lang.get("Infrastructure"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 285 */             if (InGame_RightInfrastructure.iSortID == 2) {
/* 286 */               InGame_RightInfrastructure.iSortID = 3;
/*     */             } else {
/* 288 */               InGame_RightInfrastructure.iSortID = 2;
/*     */             } 
/*     */             
/* 291 */             Game.menuManager.rebuildInGame_RightInfrastructure();
/* 292 */             InGame_RightInfrastructure.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 297 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 298 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 300 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 301 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Infrastructure"), Colors.HOVER_GOLD));
/* 302 */             nElements.add(new MenuElement_HoverElement(nData));
/* 303 */             nData.clear();
/*     */             
/* 305 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 308 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 309 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), (iModeID == 1) ? Game.lang.get("Infrastructure") : Game.lang.get("World"), -1, buttonX, buttonY, r2W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 315 */             if (InGame_RightInfrastructure.iSortID == 4) {
/* 316 */               InGame_RightInfrastructure.iSortID = 5;
/*     */             } else {
/* 318 */               InGame_RightInfrastructure.iSortID = 4;
/*     */             } 
/*     */             
/* 321 */             Game.menuManager.rebuildInGame_RightInfrastructure();
/* 322 */             InGame_RightInfrastructure.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 327 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 328 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 330 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 331 */             nData.add(new MenuElement_HoverElement_Type_TextTitle((InGame_RightInfrastructure.iModeID == 1) ? Game.lang.get("Infrastructure") : Game.lang.get("World"), Colors.HOVER_GOLD));
/* 332 */             nElements.add(new MenuElement_HoverElement(nData));
/* 333 */             nData.clear();
/*     */             
/* 335 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 338 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*     */     try {
/* 341 */       if (iModeID == 0) {
/* 342 */         List<Integer> tCivs = new ArrayList<>();
/* 343 */         List<Integer> tInfrastructure = new ArrayList<>();
/* 344 */         List<Float> tPercOfWorld = new ArrayList<>();
/*     */         
/* 346 */         for (int k = 1; k < Game.getCivsSize(); k++) {
/* 347 */           if (Game.getCiv(k).getNumOfProvinces() > 0) {
/* 348 */             tCivs.add(Integer.valueOf(k));
/* 349 */             tInfrastructure.add(Integer.valueOf(Game.getCiv(k).getInfrastructure()));
/* 350 */             tPercOfWorld.add(Float.valueOf(Game.getCiv(k).getInfrastructure() / totalInfrastructure * 100.0F));
/*     */           } 
/*     */         } 
/*     */         
/* 354 */         while (tCivs.size() > 0) {
/* 355 */           int toAddID = 0;
/*     */           
/* 357 */           if (iSortID == 0) {
/* 358 */             for (int o = 1; o < tCivs.size(); o++) {
/* 359 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 360 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 363 */           } else if (iSortID == 1) {
/* 364 */             for (int o = 1; o < tCivs.size(); o++) {
/* 365 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 366 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 369 */           } else if (iSortID == 2) {
/* 370 */             for (int o = 1; o < tCivs.size(); o++) {
/* 371 */               if (((Integer)tInfrastructure.get(toAddID)).intValue() < ((Integer)tInfrastructure.get(o)).intValue()) {
/* 372 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 375 */           } else if (iSortID == 3) {
/* 376 */             for (int o = 1; o < tCivs.size(); o++) {
/* 377 */               if (((Integer)tInfrastructure.get(toAddID)).intValue() > ((Integer)tInfrastructure.get(o)).intValue()) {
/* 378 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 381 */           } else if (iSortID == 4) {
/* 382 */             for (int o = 1; o < tCivs.size(); o++) {
/* 383 */               if (((Float)tPercOfWorld.get(toAddID)).floatValue() < ((Float)tPercOfWorld.get(o)).floatValue()) {
/* 384 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 387 */           } else if (iSortID == 5) {
/* 388 */             for (int o = 1; o < tCivs.size(); o++) {
/* 389 */               if (((Float)tPercOfWorld.get(toAddID)).floatValue() > ((Float)tPercOfWorld.get(o)).floatValue()) {
/* 390 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 395 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */ 
/*     */           
/* 399 */           menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 402 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 403 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 404 */                       Game.menuManager.rebuildInGame_Civ();
/*     */                     } else {
/*     */                       
/* 407 */                       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                       
/* 409 */                       Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 410 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                       
/* 412 */                       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 413 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                       }
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 421 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 422 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 424 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), Game.lang.get("Provinces") + ": " + CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getNumOfProvinces())));
/* 425 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 426 */                   nData.clear();
/*     */                   
/* 428 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Infrastructure") + ": ", CFG.getPrecision2(Game.getCiv(getCurrent()).getInfrastructure(), 10), Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 429 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 430 */                   nData.clear();
/*     */                   
/* 432 */                   float fEco = 0.0F;
/*     */                   
/* 434 */                   for (int i = 0; i < Game.getCiv(getCurrent()).getNumOfProvinces(); i++) {
/* 435 */                     fEco += Game.getProvince(Game.getCiv(getCurrent()).getProvinceID(i)).getInfrastructure();
/*     */                   }
/*     */                   
/* 438 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Average") + ": ", CFG.getPrecision2(fEco / Game.getCiv(getCurrent()).getNumOfProvinces(), 100), Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 439 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 440 */                   nData.clear();
/*     */                   
/* 442 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 443 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 444 */                   nData.clear();
/*     */                   
/* 446 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("World") + ": ", "" + CFG.getPrecision2(Game.getCiv(getCurrent()).getInfrastructure() / InGame_RightInfrastructure.totalInfrastructure * 100.0F, 100) + "%", Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 447 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 448 */                   nData.clear();
/*     */                   
/* 450 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 453 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 455 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Integer)tInfrastructure.get(toAddID)).intValue(), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 456 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 458 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tPercOfWorld.get(toAddID)).floatValue(), 100) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 459 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 461 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 463 */           tCivs.remove(toAddID);
/* 464 */           tInfrastructure.remove(toAddID);
/* 465 */           tPercOfWorld.remove(toAddID);
/*     */         }
/*     */       
/* 468 */       } else if (iModeID == 1) {
/* 469 */         List<Integer> tProvinces = new ArrayList<>();
/* 470 */         List<Float> tEconomy = new ArrayList<>();
/* 471 */         List<Integer> tInfrastructure = new ArrayList<>();
/*     */         
/* 473 */         for (int k = 0; k < Game.getProvincesSize(); k++) {
/* 474 */           if (Game.getProvince(k).getCivID() > 0) {
/* 475 */             tProvinces.add(Integer.valueOf(k));
/* 476 */             tEconomy.add(Float.valueOf(Game.getProvince(k).getEconomyWithBonuses()));
/* 477 */             tInfrastructure.add(Integer.valueOf(Game.getProvince(k).getInfrastructure()));
/*     */           } 
/*     */         } 
/*     */         
/* 481 */         int maxProvinces = 250;
/*     */         
/* 483 */         while (tProvinces.size() > 0 && maxProvinces-- > 0) {
/* 484 */           int toAddID = 0;
/*     */           
/* 486 */           if (iSortID == 0) {
/* 487 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 488 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 489 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 492 */           } else if (iSortID == 1) {
/* 493 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 494 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 495 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 498 */           } else if (iSortID == 2) {
/* 499 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 500 */               if (((Float)tEconomy.get(toAddID)).floatValue() < ((Float)tEconomy.get(o)).floatValue()) {
/* 501 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 504 */           } else if (iSortID == 3) {
/* 505 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 506 */               if (((Float)tEconomy.get(toAddID)).floatValue() > ((Float)tEconomy.get(o)).floatValue()) {
/* 507 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 510 */           } else if (iSortID == 4) {
/* 511 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 512 */               if (((Integer)tInfrastructure.get(toAddID)).intValue() < ((Integer)tInfrastructure.get(o)).intValue()) {
/* 513 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 516 */           } else if (iSortID == 5) {
/* 517 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 518 */               if (((Integer)tInfrastructure.get(toAddID)).intValue() > ((Integer)tInfrastructure.get(o)).intValue()) {
/* 519 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 524 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 527 */           menuElements.add(new Text_StaticBG_ID_Flag(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 530 */                   if (Game.iActiveProvince == getCurrent()) {
/* 531 */                     Game.menuManager.hideCourtCiv();
/* 532 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*     */                     
/* 534 */                     Game.setActiveProvinceID(getCurrent());
/* 535 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 536 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } else {
/*     */                     
/* 539 */                     Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                     
/* 541 */                     Game.setActiveProvinceID(getCurrent());
/* 542 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                     
/* 544 */                     if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 545 */                       Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 552 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 553 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 555 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(getCurrent()).getCivID(), Game.getProvince(getCurrent()).getProvinceName()));
/* 556 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 557 */                   nData.clear();
/*     */                   
/* 559 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Infrastructure") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(getCurrent()).getInfrastructure()), Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 560 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 561 */                   nData.clear();
/*     */                   
/* 563 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 564 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 565 */                   nData.clear();
/*     */                   
/* 567 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 570 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 572 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tEconomy.get(toAddID)).floatValue(), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 573 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 575 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Integer)tInfrastructure.get(toAddID)).intValue(), 1) + " / " + (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iInfrastructureMax, CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 576 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 578 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 580 */           tProvinces.remove(toAddID);
/* 581 */           tEconomy.remove(toAddID);
/* 582 */           tInfrastructure.remove(toAddID);
/*     */         }
/*     */       
/* 585 */       } else if (iModeID == 2) {
/* 586 */         List<Integer> tContinents = new ArrayList<>();
/* 587 */         List<Integer> tInfrastructure = new ArrayList<>();
/* 588 */         List<Float> tPerc = new ArrayList<>();
/*     */         int k;
/* 590 */         for (k = 0; k < Game.continents.iContinentsSize; k++) {
/* 591 */           tContinents.add(Integer.valueOf(k));
/* 592 */           tInfrastructure.add(Integer.valueOf(0));
/* 593 */           tPerc.add(Float.valueOf(0.0F));
/*     */         } 
/*     */         
/* 596 */         for (k = 0; k < Game.getProvincesSize(); k++) {
/* 597 */           if (Game.getProvince(k).getCivID() > 0) {
/* 598 */             tInfrastructure.set(Game.getProvince(k).getContinent(), Integer.valueOf(((Integer)tInfrastructure.get(Game.getProvince(k).getContinent())).intValue() + Game.getProvince(k).getInfrastructure()));
/*     */           }
/*     */         } 
/*     */         
/* 602 */         tContinents.remove(0);
/* 603 */         tInfrastructure.remove(0);
/* 604 */         tPerc.remove(0);
/*     */         
/* 606 */         for (int o = 0; o < tContinents.size(); o++) {
/* 607 */           tPerc.set(o, Float.valueOf(((Integer)tInfrastructure.get(o)).intValue() / totalInfrastructure * 100.0F));
/*     */         }
/*     */         
/* 610 */         while (tContinents.size() > 0) {
/* 611 */           int toAddID = 0;
/*     */           
/* 613 */           if (iSortID == 0) {
/* 614 */             for (int m = 1; m < tContinents.size(); m++) {
/* 615 */               if (CFG.compareAlphabetic_TwoString(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName, ((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(m)).intValue())).sName)) {
/* 616 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 619 */           } else if (iSortID == 1) {
/* 620 */             for (int m = 1; m < tContinents.size(); m++) {
/* 621 */               if (CFG.compareAlphabetic_TwoString(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(m)).intValue())).sName, ((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName)) {
/* 622 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 625 */           } else if (iSortID == 2) {
/* 626 */             for (int m = 1; m < tContinents.size(); m++) {
/* 627 */               if (((Integer)tInfrastructure.get(toAddID)).intValue() < ((Integer)tInfrastructure.get(m)).intValue()) {
/* 628 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 631 */           } else if (iSortID == 3) {
/* 632 */             for (int m = 1; m < tContinents.size(); m++) {
/* 633 */               if (((Integer)tInfrastructure.get(toAddID)).intValue() > ((Integer)tInfrastructure.get(m)).intValue()) {
/* 634 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 637 */           } else if (iSortID == 4) {
/* 638 */             for (int m = 1; m < tContinents.size(); m++) {
/* 639 */               if (((Float)tPerc.get(toAddID)).floatValue() < ((Float)tPerc.get(m)).floatValue()) {
/* 640 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 643 */           } else if (iSortID == 5) {
/* 644 */             for (int m = 1; m < tContinents.size(); m++) {
/* 645 */               if (((Float)tPerc.get(toAddID)).floatValue() > ((Float)tPerc.get(m)).floatValue()) {
/* 646 */                 toAddID = m;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 651 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 654 */           menuElements.add(new Text_StaticBG_ID(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName, CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tContinents.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 657 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 658 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 660 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(((Continents.Continent)Game.continents.lContinents.get(getCurrent())).sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 661 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 662 */                   nData.clear();
/*     */                   
/* 664 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 665 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 666 */                   nData.clear();
/*     */                   
/* 668 */                   float tPop = 0.0F;
/*     */                   
/* 670 */                   for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 671 */                     if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getContinent() == getCurrent()) {
/* 672 */                       tPop += Game.getProvince(i).getInfrastructure();
/*     */                     }
/*     */                   } 
/*     */                   
/* 676 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Infrastructure") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(tPop, 1)), Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 677 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 678 */                   nData.clear();
/*     */                   
/* 680 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 683 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 685 */           menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + CFG.getPrecision2(((Integer)tInfrastructure.get(toAddID)).intValue(), 1)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 686 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 688 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tPerc.get(toAddID)).floatValue(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 689 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 691 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 693 */           tContinents.remove(toAddID);
/* 694 */           tInfrastructure.remove(toAddID);
/* 695 */           tPerc.remove(toAddID);
/*     */         }
/*     */       
/* 698 */       } else if (iModeID == 3) {
/* 699 */         List<Integer> tReligion = new ArrayList<>();
/* 700 */         List<Integer> tInfrastructure = new ArrayList<>();
/* 701 */         List<Float> tPerc = new ArrayList<>();
/*     */         int k;
/* 703 */         for (k = 0; k < Game.religionManager.getReligionsSize(); k++) {
/* 704 */           tReligion.add(Integer.valueOf(k));
/* 705 */           tInfrastructure.add(Integer.valueOf(0));
/* 706 */           tPerc.add(Float.valueOf(0.0F));
/*     */         } 
/*     */         
/* 709 */         for (k = 0; k < Game.getProvincesSize(); k++) {
/* 710 */           if (Game.getProvince(k).getCivID() > 0) {
/* 711 */             tInfrastructure.set(Game.getProvince(k).getReligion(), Integer.valueOf(((Integer)tInfrastructure.get(Game.getProvince(k).getReligion())).intValue() + Game.getProvince(k).getInfrastructure()));
/*     */           }
/*     */         } 
/*     */         
/* 715 */         for (int o = 0; o < tReligion.size(); o++) {
/* 716 */           tPerc.set(o, Float.valueOf(((Integer)tInfrastructure.get(o)).intValue() / totalInfrastructure * 100.0F));
/*     */         }
/*     */         
/* 719 */         while (tReligion.size() > 0) {
/* 720 */           int toAddID = 0;
/*     */           
/* 722 */           if (iSortID == 0) {
/* 723 */             for (int m = 1; m < tReligion.size(); m++) {
/* 724 */               if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligion.get(m)).intValue())).Name)) {
/* 725 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 728 */           } else if (iSortID == 1) {
/* 729 */             for (int m = 1; m < tReligion.size(); m++) {
/* 730 */               if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligion.get(m)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name)) {
/* 731 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 734 */           } else if (iSortID == 2) {
/* 735 */             for (int m = 1; m < tReligion.size(); m++) {
/* 736 */               if (((Integer)tInfrastructure.get(toAddID)).intValue() < ((Integer)tInfrastructure.get(m)).intValue()) {
/* 737 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 740 */           } else if (iSortID == 3) {
/* 741 */             for (int m = 1; m < tReligion.size(); m++) {
/* 742 */               if (((Integer)tInfrastructure.get(toAddID)).intValue() > ((Integer)tInfrastructure.get(m)).intValue()) {
/* 743 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 746 */           } else if (iSortID == 4) {
/* 747 */             for (int m = 1; m < tReligion.size(); m++) {
/* 748 */               if (((Float)tPerc.get(toAddID)).floatValue() < ((Float)tPerc.get(m)).floatValue()) {
/* 749 */                 toAddID = m;
/*     */               }
/*     */             } 
/* 752 */           } else if (iSortID == 5) {
/* 753 */             for (int m = 1; m < tReligion.size(); m++) {
/* 754 */               if (((Float)tPerc.get(toAddID)).floatValue() > ((Float)tPerc.get(m)).floatValue()) {
/* 755 */                 toAddID = m;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 760 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 763 */           menuElements.add(new ButtonStatsRectIMG_Religion((Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name, ((Integer)tReligion.get(toAddID)).intValue(), buttonX, buttonY, r0W2, buttonH, ImageManager.getImage(Images.religion).getWidth(), 0)
/*     */               {
/*     */                 public void buildElementHover() {
/* 766 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 767 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 769 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.religionManager.getReligion(this.imageID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 770 */                   nData.add(new MenuElement_HoverElement_Type_ReligionTitle(this.imageID, CFG.PADDING, 0));
/* 771 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 772 */                   nData.clear();
/*     */                   
/* 774 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 775 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 776 */                   nData.clear();
/*     */                   
/* 778 */                   float tPop = 0.0F;
/*     */                   
/* 780 */                   for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 781 */                     if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getReligion() == this.imageID) {
/* 782 */                       tPop += Game.getProvince(i).getInfrastructure();
/*     */                     }
/*     */                   } 
/*     */                   
/* 786 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Infrastructure") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(tPop, 1)), Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 787 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 788 */                   nData.clear();
/*     */                   
/* 790 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 793 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 795 */           menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + CFG.getPrecision2(((Integer)tInfrastructure.get(toAddID)).intValue(), 1)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 796 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 798 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tPerc.get(toAddID)).floatValue(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 799 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 801 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 803 */           tReligion.remove(toAddID);
/* 804 */           tInfrastructure.remove(toAddID);
/* 805 */           tPerc.remove(toAddID);
/*     */         } 
/*     */       } 
/* 808 */     } catch (Exception ex) {
/* 809 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 812 */     buttonY = 0;
/*     */     
/* 814 */     for (int j = 0, iSize = menuElements.size(); j < iSize; j++) {
/* 815 */       if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING) {
/* 816 */         buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 820 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 822 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 824 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("Infrastructure"), Game.lang.get("Total") + ": " + CFG.getNumberWithSpaces("" + CFG.getPrecision2(totalInfrastructure, 1)), false, false, Images.title600)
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
/* 835 */             return InGame_RightInfrastructure.lTime2;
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
/* 855 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 860 */     super.setVisible(visible);
/* 861 */     lTime = CFG.currentTimeMillis;
/* 862 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 867 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightInfrastructure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */