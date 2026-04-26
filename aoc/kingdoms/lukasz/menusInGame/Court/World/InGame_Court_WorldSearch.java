/*     */ package aoc.kingdoms.lukasz.menusInGame.Court.World;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Economy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_GrowthRate;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Infrastructure;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Manpower;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_ProvinceIncome;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Tax;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Resource_Small;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_WorldSearch
/*     */   extends Menu
/*     */ {
/*  54 */   public static String sSearch = "";
/*     */   
/*  56 */   public static int iSortID = 2;
/*     */   
/*     */   public InGame_Court_WorldSearch() {
/*  59 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  61 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  62 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  64 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  67 */     int menuX = CFG.PADDING * 2 + InGame_CourtOptions2.getMenuWidth();
/*  68 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  70 */     int buttonYPadding = CFG.PADDING * 2;
/*  71 */     int buttonX = paddingLeft;
/*  72 */     int buttonY = CFG.PADDING;
/*     */ 
/*     */     
/*  75 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  78 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  79 */             Game.menuManager.rebuildInGame_Court();
/*  80 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  82 */             InGame_Court.lTime = 0L;
/*     */             
/*  84 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  89 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  90 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  92 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  93 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  94 */             nElements.add(new MenuElement_HoverElement(nData));
/*  95 */             nData.clear();
/*     */             
/*  97 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 102 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/* 105 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 108 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Search") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/* 111 */             return InGame_Court_WorldSearch.sSearch + Keyboard.getKeyboardVerticalLine();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 116 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_COURT_ALL_PROVINCES, InGame_Court_WorldSearch.sSearch);
/*     */           }
/*     */         });
/* 119 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 121 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 123 */     int statsRightW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 6) / 7;
/* 124 */     int statsRightH = CFG.BUTTON_HEIGHT;
/*     */     
/* 126 */     int emptyBGH = buttonH + CFG.PADDING + statsRightH;
/*     */ 
/*     */     
/* 129 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) / 4.0F);
/* 130 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) / 5.0F);
/*     */ 
/*     */     
/* 133 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 135 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 141 */             if (InGame_Court_WorldSearch.iSortID == 0) {
/* 142 */               InGame_Court_WorldSearch.iSortID = 1;
/*     */             } else {
/* 144 */               InGame_Court_WorldSearch.iSortID = 0;
/*     */             } 
/*     */             
/* 147 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 148 */             Game.menuManager.setVisibleInGame_Court(true);
/* 149 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 154 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 155 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 157 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 158 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 159 */             nElements.add(new MenuElement_HoverElement(nData));
/* 160 */             nData.clear();
/*     */             
/* 162 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 165 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 166 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 172 */             if (InGame_Court_WorldSearch.iSortID == 2) {
/* 173 */               InGame_Court_WorldSearch.iSortID = 3;
/*     */             } else {
/* 175 */               InGame_Court_WorldSearch.iSortID = 2;
/*     */             } 
/*     */             
/* 178 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 179 */             Game.menuManager.setVisibleInGame_Court(true);
/* 180 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 185 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 186 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 188 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 189 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 190 */             nElements.add(new MenuElement_HoverElement(nData));
/* 191 */             nData.clear();
/*     */             
/* 193 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 196 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 197 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Income"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 203 */             if (InGame_Court_WorldSearch.iSortID == 4) {
/* 204 */               InGame_Court_WorldSearch.iSortID = 5;
/*     */             } else {
/* 206 */               InGame_Court_WorldSearch.iSortID = 4;
/*     */             } 
/*     */             
/* 209 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 210 */             Game.menuManager.setVisibleInGame_Court(true);
/* 211 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 216 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 217 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 219 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 220 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
/* 221 */             nElements.add(new MenuElement_HoverElement(nData));
/* 222 */             nData.clear();
/*     */             
/* 224 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 227 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 228 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("TaxEfficiency"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 234 */             if (InGame_Court_WorldSearch.iSortID == 6) {
/* 235 */               InGame_Court_WorldSearch.iSortID = 7;
/*     */             } else {
/* 237 */               InGame_Court_WorldSearch.iSortID = 6;
/*     */             } 
/*     */             
/* 240 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 241 */             Game.menuManager.setVisibleInGame_Court(true);
/* 242 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 247 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 248 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 250 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 251 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("TaxEfficiency"), Colors.HOVER_GOLD));
/* 252 */             nElements.add(new MenuElement_HoverElement(nData));
/* 253 */             nData.clear();
/*     */             
/* 255 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 258 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 260 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */ 
/*     */     
/* 263 */     menuElements.add(new Text_TitleBlueSort((iSortID == 8 || iSortID == 9), (iSortID == 9), Game.lang.get("GrowthRate"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 269 */             if (InGame_Court_WorldSearch.iSortID == 8) {
/* 270 */               InGame_Court_WorldSearch.iSortID = 9;
/*     */             } else {
/* 272 */               InGame_Court_WorldSearch.iSortID = 8;
/*     */             } 
/*     */             
/* 275 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 276 */             Game.menuManager.setVisibleInGame_Court(true);
/* 277 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 282 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 283 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 285 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 286 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GrowthRate"), Colors.HOVER_GOLD));
/* 287 */             nElements.add(new MenuElement_HoverElement(nData));
/* 288 */             nData.clear();
/*     */             
/* 290 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 293 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 295 */     menuElements.add(new Text_TitleBlueSort((iSortID == 10 || iSortID == 11), (iSortID == 11), Game.lang.get("Manpower"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 301 */             if (InGame_Court_WorldSearch.iSortID == 10) {
/* 302 */               InGame_Court_WorldSearch.iSortID = 11;
/*     */             } else {
/* 304 */               InGame_Court_WorldSearch.iSortID = 10;
/*     */             } 
/*     */             
/* 307 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 308 */             Game.menuManager.setVisibleInGame_Court(true);
/* 309 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 314 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 315 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 317 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 318 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Manpower"), Colors.HOVER_GOLD));
/* 319 */             nElements.add(new MenuElement_HoverElement(nData));
/* 320 */             nData.clear();
/*     */             
/* 322 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 325 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 326 */     menuElements.add(new Text_TitleBlueSort((iSortID == 12 || iSortID == 13), (iSortID == 13), Game.lang.get("Infrastructure"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 332 */             if (InGame_Court_WorldSearch.iSortID == 12) {
/* 333 */               InGame_Court_WorldSearch.iSortID = 13;
/*     */             } else {
/* 335 */               InGame_Court_WorldSearch.iSortID = 12;
/*     */             } 
/*     */             
/* 338 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 339 */             Game.menuManager.setVisibleInGame_Court(true);
/* 340 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 345 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 346 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 348 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 349 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Infrastructure"), Colors.HOVER_GOLD));
/* 350 */             nElements.add(new MenuElement_HoverElement(nData));
/* 351 */             nData.clear();
/*     */             
/* 353 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 356 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 357 */     menuElements.add(new Text_TitleBlueSort((iSortID == 14 || iSortID == 15), (iSortID == 15), Game.lang.get("Economy"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 363 */             if (InGame_Court_WorldSearch.iSortID == 14) {
/* 364 */               InGame_Court_WorldSearch.iSortID = 15;
/*     */             } else {
/* 366 */               InGame_Court_WorldSearch.iSortID = 14;
/*     */             } 
/*     */             
/* 369 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 370 */             Game.menuManager.setVisibleInGame_Court(true);
/* 371 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 376 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 377 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 379 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 380 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 381 */             nElements.add(new MenuElement_HoverElement(nData));
/* 382 */             nData.clear();
/*     */             
/* 384 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 387 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 388 */     menuElements.add(new Text_TitleBlueSort((iSortID == 16 || iSortID == 17), (iSortID == 17), Game.lang.get("Resource"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 394 */             if (InGame_Court_WorldSearch.iSortID == 16) {
/* 395 */               InGame_Court_WorldSearch.iSortID = 17;
/*     */             } else {
/* 397 */               InGame_Court_WorldSearch.iSortID = 16;
/*     */             } 
/*     */             
/* 400 */             Game.menuManager.rebuildInGame_CourtSearch();
/* 401 */             Game.menuManager.setVisibleInGame_Court(true);
/* 402 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 407 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 408 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 410 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 411 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource"), Colors.HOVER_GOLD));
/* 412 */             nElements.add(new MenuElement_HoverElement(nData));
/* 413 */             nData.clear();
/*     */             
/* 415 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 418 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */ 
/*     */     
/* 421 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 423 */     buttonX = paddingLeft;
/*     */ 
/*     */ 
/*     */     
/* 427 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 429 */     if (sSearch.length() > 0) {
/* 430 */       int num = -1;
/*     */       
/*     */       try {
/* 433 */         num = Integer.parseInt(sSearch);
/* 434 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/* 438 */       if (num >= 0 && num < Game.getProvincesSize()) {
/* 439 */         tProvinces.add(Integer.valueOf(num));
/*     */       } else {
/*     */         
/* 442 */         String tSearch = sSearch.toLowerCase();
/*     */         
/* 444 */         for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 445 */           if (Game.getProvince(i).getProvinceName().toLowerCase().indexOf(tSearch) >= 0) {
/* 446 */             tProvinces.add(Integer.valueOf(i));
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 452 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 453 */         tProvinces.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */     
/* 457 */     if (tProvinces.size() > 0) {
/* 458 */       int numOfAdded = 0;
/*     */       
/* 460 */       while (tProvinces.size() > 0 && numOfAdded++ < GameValues.inGame.COURT_PROVINCES_LIMIT) {
/* 461 */         int toAddID = 0;
/*     */         
/* 463 */         if (iSortID == 0) {
/* 464 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 465 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 466 */               toAddID = o;
/*     */             }
/*     */           } 
/* 469 */         } else if (iSortID == 1) {
/* 470 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 471 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 472 */               toAddID = o;
/*     */             }
/*     */           } 
/* 475 */         } else if (iSortID == 2) {
/* 476 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 477 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 478 */               toAddID = o;
/*     */             }
/*     */           } 
/* 481 */         } else if (iSortID == 3) {
/* 482 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 483 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 484 */               toAddID = o;
/*     */             }
/*     */           } 
/* 487 */         } else if (iSortID == 4) {
/* 488 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 489 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance) {
/* 490 */               toAddID = o;
/*     */             }
/*     */           } 
/* 493 */         } else if (iSortID == 5) {
/* 494 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 495 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance) {
/* 496 */               toAddID = o;
/*     */             }
/*     */           } 
/* 499 */         } else if (iSortID == 6) {
/* 500 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 501 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getTaxEfficiencyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses()) {
/* 502 */               toAddID = o;
/*     */             }
/*     */           } 
/* 505 */         } else if (iSortID == 7) {
/* 506 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 507 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getTaxEfficiencyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses()) {
/* 508 */               toAddID = o;
/*     */             }
/*     */           } 
/* 511 */         } else if (iSortID == 8) {
/* 512 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 513 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses()) {
/* 514 */               toAddID = o;
/*     */             }
/*     */           } 
/* 517 */         } else if (iSortID == 9) {
/* 518 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 519 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses()) {
/* 520 */               toAddID = o;
/*     */             }
/*     */           } 
/* 523 */         } else if (iSortID == 10) {
/* 524 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 525 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getManpower() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getManpower()) {
/* 526 */               toAddID = o;
/*     */             }
/*     */           } 
/* 529 */         } else if (iSortID == 11) {
/* 530 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 531 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getManpower() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getManpower()) {
/* 532 */               toAddID = o;
/*     */             }
/*     */           } 
/* 535 */         } else if (iSortID == 12) {
/* 536 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 537 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getInfrastructure() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure()) {
/* 538 */               toAddID = o;
/*     */             }
/*     */           } 
/* 541 */         } else if (iSortID == 13) {
/* 542 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 543 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getInfrastructure() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure()) {
/* 544 */               toAddID = o;
/*     */             }
/*     */           } 
/* 547 */         } else if (iSortID == 14) {
/* 548 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 549 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/* 550 */               toAddID = o;
/*     */             }
/*     */           } 
/* 553 */         } else if (iSortID == 15) {
/* 554 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 555 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/* 556 */               toAddID = o;
/*     */             }
/*     */           } 
/* 559 */         } else if (iSortID == 16) {
/* 560 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 561 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()))) {
/* 562 */               toAddID = o;
/*     */             }
/*     */           } 
/* 565 */         } else if (iSortID == 17) {
/* 566 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 567 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()))) {
/* 568 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 573 */         int nProvinceID = ((Integer)tProvinces.get(toAddID)).intValue();
/*     */ 
/*     */         
/* 576 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_Special(Game.getProvince(nProvinceID).getProvinceName(), CFG.FONT_REGULAR, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, nProvinceID, Images.population, CFG.getNumberWithSpaces("" + Game.getProvince(nProvinceID).getPopulationTotal()))
/*     */             {
/*     */               public void actionElement() {
/* 579 */                 if (Game.iActiveProvince == getCurrent()) {
/* 580 */                   Game.menuManager.hideCourtCiv();
/* 581 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                   
/* 583 */                   Game.setActiveProvinceID(getCurrent());
/* 584 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 585 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 588 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 590 */                   Game.setActiveProvinceID(getCurrent());
/* 591 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 597 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 598 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 600 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(this.id).getCivID(), Game.getProvince(this.id).getProvinceName()));
/* 601 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 602 */                 nData.clear();
/*     */                 
/* 604 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(this.id).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 605 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 606 */                 nData.clear();
/*     */                 
/* 608 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(this.id).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 609 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 610 */                 nData.clear();
/*     */                 
/* 612 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", CFG.getPrecision2(Game.getProvince(this.id).getProvinceIncome() - (Game.getProvince(this.id)).fProvinceMaintenance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 613 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 614 */                 nData.clear();
/*     */                 
/* 616 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Province") + " ID: ", "" + this.id, Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 617 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 618 */                 nData.clear();
/*     */                 
/* 620 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */ 
/*     */               
/*     */               public Color getColor2(boolean isActive) {
/* 625 */                 return Colors.getColorPopulation(isActive, getIsHovered());
/*     */               }
/*     */             });
/* 628 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */         
/* 630 */         buttonX = paddingLeft;
/* 631 */         menuElements.add(new TextIcon2_ProvinceIncome(nProvinceID, "" + CFG.getPrecision2(Game.getProvince(nProvinceID).getProvinceIncome() - (Game.getProvince(nProvinceID)).fProvinceMaintenance, 100), Images.gold, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public void buildElementHover() {
/* 634 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverProvinceIncome(this.iProvinceID, false);
/*     */               }
/*     */             });
/* 637 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 639 */         menuElements.add(new TextIcon2_Tax(nProvinceID, "" + CFG.getPrecision2(Game.getProvince(nProvinceID).getTaxEfficiencyWithBonuses(), 10) + "%", Images.tax, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public int getSFX() {
/* 642 */                 return Game.soundsManager.getCoin();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 647 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverTaxEfficiency(this.iProvinceID, false);
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 652 */                 if (InGame_ProvinceInfo.actionTax(this.iProvinceID)) {
/* 653 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_WorldSearch.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_WorldSearch.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 656 */                           return Colors.HOVER_YELLOW;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               }
/*     */             });
/* 662 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 664 */         menuElements.add(new TextIcon2_GrowthRate(nProvinceID, "" + CFG.getPrecision2(Game.getProvince(nProvinceID).getGrowthRateWithBonuses(), 10) + "%", Images.populationGrowth, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public int getSFX() {
/* 667 */                 return SoundsManager.getGrowthRate();
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 672 */                 if (InGame_ProvinceInfo.actionGrowthRate(this.iProvinceID)) {
/* 673 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_WorldSearch.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_WorldSearch.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 676 */                           return Colors.COLOR_POPULATION;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 684 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(this.iProvinceID, false, true);
/*     */               }
/*     */             });
/* 687 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 689 */         menuElements.add(new TextIcon2_Manpower(nProvinceID, "1", Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public int getSFX() {
/* 692 */                 return Game.soundsManager.getClickIncreaseManpower();
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 697 */                 if (InGame_ProvinceInfo.actionManpower(this.iProvinceID)) {
/* 698 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_WorldSearch.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_WorldSearch.this.getMenuPosY(), getWidth(), getHeight()));
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public int getImageID() {
/* 704 */                 return Game_Calendar.IMG_MANPOWER;
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 709 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(this.iProvinceID, false, true);
/*     */               }
/*     */             });
/* 712 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 714 */         menuElements.add(new TextIcon2_Infrastructure(nProvinceID, "", Images.infrastructure, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public int getSFX() {
/* 717 */                 return Game.soundsManager.getInfrastructure();
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 722 */                 if (InGame_ProvinceInfo.actionInfrastructure(this.iProvinceID)) {
/* 723 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_WorldSearch.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_WorldSearch.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 726 */                           return Colors.HOVER_LEFT;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 734 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverInfrastructure(this.iProvinceID, false);
/*     */               }
/*     */             });
/* 737 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 739 */         menuElements.add(new TextIcon2_Economy(nProvinceID, "" + CFG.getPrecision2(Game.getProvince(nProvinceID).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public int getSFX() {
/* 742 */                 return Game.soundsManager.getEconomy();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 747 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(this.iProvinceID, false);
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 752 */                 if (InGame_ProvinceInfo.actionEconomy(this.iProvinceID)) {
/* 753 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_WorldSearch.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_WorldSearch.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 756 */                           return Colors.COLOR_TEXT_ECONOMY;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               }
/*     */             });
/* 762 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 764 */         menuElements.add(new TextIcon_Resource_Small(nProvinceID, ResourcesManager.getResourceName(Game.getProvince(nProvinceID).getResourceID()), Game.getProvince(nProvinceID).getResourceID(), buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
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
/*     */               public void buildElementHover()
/*     */               {
/* 780 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverResource(this.iProvinceID, this.resourceID, false);
/*     */               }
/*     */             });
/* 783 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */         
/* 786 */         buttonX = paddingLeft;
/* 787 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 789 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonY - emptyBGH, menuWidth - paddingLeft2 * 2, emptyBGH));
/*     */         
/* 791 */         buttonY += CFG.PADDING;
/*     */         
/* 793 */         tProvinces.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 797 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 798 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 806 */     menuY += InGame_CourtOptions.menuH;
/* 807 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 809 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 811 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 813 */     this.drawScrollPositionAlways = false;
/*     */     
/* 815 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Search"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 820 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 821 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 824 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 825 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 826 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 828 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 833 */     super.setVisible(visible);
/* 834 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 835 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */     
/* 837 */     if (!visible) {
/* 838 */       Game.keyboard.hideKeyboard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 844 */     super.onHovered();
/* 845 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 850 */     super.actionCloseMenu();
/*     */     
/* 852 */     Game.keyboard.hideKeyboard();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\World\InGame_Court_WorldSearch.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */