/*      */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.HoverManager;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Economy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_GrowthRate;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Infrastructure;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Manpower;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_ProvinceIncome;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Tax;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Resource_Small;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_Special;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class InGame_Court_Provinces
/*      */   extends Menu
/*      */ {
/*   50 */   public static int iSortID = 2;
/*      */   
/*   52 */   public static String sSearch = "";
/*      */   
/*      */   public InGame_Court_Provinces() {
/*   55 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   57 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*   58 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*      */     
/*   60 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*      */ 
/*      */     
/*   63 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*   64 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*      */     
/*   66 */     int buttonYPadding = CFG.PADDING * 2;
/*   67 */     int buttonX = paddingLeft;
/*   68 */     int buttonY = CFG.PADDING;
/*      */     
/*   70 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */     
/*   72 */     int statsRightW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 6) / 7;
/*   73 */     int statsRightH = CFG.BUTTON_HEIGHT;
/*      */     
/*   75 */     int emptyBGH = buttonH + CFG.PADDING + statsRightH;
/*      */ 
/*      */     
/*   78 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) / 4.0F);
/*   79 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) / 5.0F);
/*      */     
/*   81 */     buttonX = Images.boxTitleBORDERWIDTH;
/*      */     
/*   83 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*   86 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*   87 */             InGame_CourtOptions.iActiveID = InGame_CourtOptions2.idCourt;
/*      */             
/*   89 */             Game.menuManager.rebuildInGame_Court();
/*   90 */             Game.menuManager.setVisibleInGame_Court(true);
/*      */             
/*   92 */             InGame_Court.lTime = 0L;
/*      */             
/*   94 */             Game.setRegroupArmyMode(false);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*   99 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  100 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  102 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  103 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  104 */             nElements.add(new MenuElement_HoverElement(nData));
/*  105 */             nData.clear();
/*      */             
/*  107 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  112 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  115 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  117 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Search") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*      */         {
/*      */           public String getTextToDraw() {
/*  120 */             return InGame_Court_Provinces.sSearch + Keyboard.getKeyboardVerticalLine();
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  125 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_COURT_PROVINCES, InGame_Court_Provinces.sSearch);
/*      */           }
/*      */         });
/*  128 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  130 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  136 */             if (InGame_Court_Provinces.iSortID == 0) {
/*  137 */               InGame_Court_Provinces.iSortID = 1;
/*      */             } else {
/*  139 */               InGame_Court_Provinces.iSortID = 0;
/*      */             } 
/*      */             
/*  142 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  143 */             Game.menuManager.setVisibleInGame_Court(true);
/*  144 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  149 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  150 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  152 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  153 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/*  154 */             nElements.add(new MenuElement_HoverElement(nData));
/*  155 */             nData.clear();
/*      */             
/*  157 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  160 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*  161 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  167 */             if (InGame_Court_Provinces.iSortID == 2) {
/*  168 */               InGame_Court_Provinces.iSortID = 3;
/*      */             } else {
/*  170 */               InGame_Court_Provinces.iSortID = 2;
/*      */             } 
/*      */             
/*  173 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  174 */             Game.menuManager.setVisibleInGame_Court(true);
/*  175 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  180 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  181 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  183 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  184 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/*  185 */             nElements.add(new MenuElement_HoverElement(nData));
/*  186 */             nData.clear();
/*      */             
/*  188 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  191 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*  192 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Income"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  198 */             if (InGame_Court_Provinces.iSortID == 4) {
/*  199 */               InGame_Court_Provinces.iSortID = 5;
/*      */             } else {
/*  201 */               InGame_Court_Provinces.iSortID = 4;
/*      */             } 
/*      */             
/*  204 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  205 */             Game.menuManager.setVisibleInGame_Court(true);
/*  206 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  211 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  212 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  214 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  215 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
/*  216 */             nElements.add(new MenuElement_HoverElement(nData));
/*  217 */             nData.clear();
/*      */             
/*  219 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  222 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*  223 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("TaxEfficiency"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  229 */             if (InGame_Court_Provinces.iSortID == 6) {
/*  230 */               InGame_Court_Provinces.iSortID = 7;
/*      */             } else {
/*  232 */               InGame_Court_Provinces.iSortID = 6;
/*      */             } 
/*      */             
/*  235 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  236 */             Game.menuManager.setVisibleInGame_Court(true);
/*  237 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  242 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  243 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  245 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  246 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("TaxEfficiency"), Colors.HOVER_GOLD));
/*  247 */             nElements.add(new MenuElement_HoverElement(nData));
/*  248 */             nData.clear();
/*      */             
/*  250 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  253 */     buttonX = Images.boxTitleBORDERWIDTH;
/*      */     
/*  255 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */     
/*  258 */     menuElements.add(new Text_TitleBlueSort((iSortID == 8 || iSortID == 9), (iSortID == 9), Game.lang.get("GrowthRate"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  264 */             if (InGame_Court_Provinces.iSortID == 8) {
/*  265 */               InGame_Court_Provinces.iSortID = 9;
/*      */             } else {
/*  267 */               InGame_Court_Provinces.iSortID = 8;
/*      */             } 
/*      */             
/*  270 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  271 */             Game.menuManager.setVisibleInGame_Court(true);
/*  272 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  277 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  278 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  280 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  281 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GrowthRate"), Colors.HOVER_GOLD));
/*  282 */             nElements.add(new MenuElement_HoverElement(nData));
/*  283 */             nData.clear();
/*      */             
/*  285 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  288 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*      */     
/*  290 */     menuElements.add(new Text_TitleBlueSort((iSortID == 10 || iSortID == 11), (iSortID == 11), Game.lang.get("Manpower"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  296 */             if (InGame_Court_Provinces.iSortID == 10) {
/*  297 */               InGame_Court_Provinces.iSortID = 11;
/*      */             } else {
/*  299 */               InGame_Court_Provinces.iSortID = 10;
/*      */             } 
/*      */             
/*  302 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  303 */             Game.menuManager.setVisibleInGame_Court(true);
/*  304 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  309 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  310 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  312 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  313 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Manpower"), Colors.HOVER_GOLD));
/*  314 */             nElements.add(new MenuElement_HoverElement(nData));
/*  315 */             nData.clear();
/*      */             
/*  317 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  320 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*  321 */     menuElements.add(new Text_TitleBlueSort((iSortID == 12 || iSortID == 13), (iSortID == 13), Game.lang.get("Infrastructure"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  327 */             if (InGame_Court_Provinces.iSortID == 12) {
/*  328 */               InGame_Court_Provinces.iSortID = 13;
/*      */             } else {
/*  330 */               InGame_Court_Provinces.iSortID = 12;
/*      */             } 
/*      */             
/*  333 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  334 */             Game.menuManager.setVisibleInGame_Court(true);
/*  335 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  340 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  341 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  343 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  344 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Infrastructure"), Colors.HOVER_GOLD));
/*  345 */             nElements.add(new MenuElement_HoverElement(nData));
/*  346 */             nData.clear();
/*      */             
/*  348 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  351 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*  352 */     menuElements.add(new Text_TitleBlueSort((iSortID == 14 || iSortID == 15), (iSortID == 15), Game.lang.get("Economy"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  358 */             if (InGame_Court_Provinces.iSortID == 14) {
/*  359 */               InGame_Court_Provinces.iSortID = 15;
/*      */             } else {
/*  361 */               InGame_Court_Provinces.iSortID = 14;
/*      */             } 
/*      */             
/*  364 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  365 */             Game.menuManager.setVisibleInGame_Court(true);
/*  366 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  371 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  372 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  374 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  375 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/*  376 */             nElements.add(new MenuElement_HoverElement(nData));
/*  377 */             nData.clear();
/*      */             
/*  379 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  382 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*  383 */     menuElements.add(new Text_TitleBlueSort((iSortID == 16 || iSortID == 17), (iSortID == 17), Game.lang.get("Resource"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  389 */             if (InGame_Court_Provinces.iSortID == 16) {
/*  390 */               InGame_Court_Provinces.iSortID = 17;
/*      */             } else {
/*  392 */               InGame_Court_Provinces.iSortID = 16;
/*      */             } 
/*      */             
/*  395 */             Game.menuManager.rebuildInGame_CourtProvinces();
/*  396 */             Game.menuManager.setVisibleInGame_Court(true);
/*  397 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  402 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  403 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  405 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  406 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource"), Colors.HOVER_GOLD));
/*  407 */             nElements.add(new MenuElement_HoverElement(nData));
/*  408 */             nData.clear();
/*      */             
/*  410 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  413 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*      */ 
/*      */     
/*  416 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  418 */     buttonX = paddingLeft;
/*      */ 
/*      */ 
/*      */     
/*  422 */     List<Integer> tProvinces = new ArrayList<>();
/*      */     
/*  424 */     if (sSearch.length() > 0) {
/*  425 */       String tSearch = sSearch.toLowerCase();
/*      */       
/*  427 */       for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  428 */         if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getProvinceName().toLowerCase().indexOf(tSearch) >= 0) {
/*  429 */           tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*      */         }
/*      */       } 
/*      */     } else {
/*      */       
/*  434 */       for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  435 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  443 */     if (tProvinces.size() > 0) {
/*  444 */       int numOfAdded = 0;
/*      */       
/*  446 */       while (tProvinces.size() > 0 && numOfAdded++ < GameValues.inGame.COURT_PROVINCES_LIMIT) {
/*  447 */         int toAddID = 0;
/*      */         
/*  449 */         if (iSortID == 0) {
/*  450 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  451 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/*  452 */               toAddID = o;
/*      */             }
/*      */           } 
/*  455 */         } else if (iSortID == 1) {
/*  456 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  457 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/*  458 */               toAddID = o;
/*      */             }
/*      */           } 
/*  461 */         } else if (iSortID == 2) {
/*  462 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  463 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/*  464 */               toAddID = o;
/*      */             }
/*      */           } 
/*  467 */         } else if (iSortID == 3) {
/*  468 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  469 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/*  470 */               toAddID = o;
/*      */             }
/*      */           } 
/*  473 */         } else if (iSortID == 4) {
/*  474 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  475 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance) {
/*  476 */               toAddID = o;
/*      */             }
/*      */           } 
/*  479 */         } else if (iSortID == 5) {
/*  480 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  481 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance) {
/*  482 */               toAddID = o;
/*      */             }
/*      */           } 
/*  485 */         } else if (iSortID == 6) {
/*  486 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  487 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getTaxEfficiencyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses()) {
/*  488 */               toAddID = o;
/*      */             }
/*      */           } 
/*  491 */         } else if (iSortID == 7) {
/*  492 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  493 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getTaxEfficiencyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses()) {
/*  494 */               toAddID = o;
/*      */             }
/*      */           } 
/*  497 */         } else if (iSortID == 8) {
/*  498 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  499 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses()) {
/*  500 */               toAddID = o;
/*      */             }
/*      */           } 
/*  503 */         } else if (iSortID == 9) {
/*  504 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  505 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses()) {
/*  506 */               toAddID = o;
/*      */             }
/*      */           } 
/*  509 */         } else if (iSortID == 10) {
/*  510 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  511 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getManpower() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getManpower()) {
/*  512 */               toAddID = o;
/*      */             }
/*      */           } 
/*  515 */         } else if (iSortID == 11) {
/*  516 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  517 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getManpower() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getManpower()) {
/*  518 */               toAddID = o;
/*      */             }
/*      */           } 
/*  521 */         } else if (iSortID == 12) {
/*  522 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  523 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getInfrastructure() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure()) {
/*  524 */               toAddID = o;
/*      */             }
/*      */           } 
/*  527 */         } else if (iSortID == 13) {
/*  528 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  529 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getInfrastructure() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure()) {
/*  530 */               toAddID = o;
/*      */             }
/*      */           } 
/*  533 */         } else if (iSortID == 14) {
/*  534 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  535 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/*  536 */               toAddID = o;
/*      */             }
/*      */           } 
/*  539 */         } else if (iSortID == 15) {
/*  540 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  541 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/*  542 */               toAddID = o;
/*      */             }
/*      */           } 
/*  545 */         } else if (iSortID == 16) {
/*  546 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  547 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()))) {
/*  548 */               toAddID = o;
/*      */             }
/*      */           } 
/*  551 */         } else if (iSortID == 17) {
/*  552 */           for (int o = 1; o < tProvinces.size(); o++) {
/*  553 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()))) {
/*  554 */               toAddID = o;
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/*  559 */         int nProvinceID = ((Integer)tProvinces.get(toAddID)).intValue();
/*      */ 
/*      */         
/*  562 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_Special(Game.getProvince(nProvinceID).getProvinceName(), CFG.FONT_REGULAR, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, nProvinceID, Images.population, CFG.getNumberWithSpaces("" + Game.getProvince(nProvinceID).getPopulationTotal()))
/*      */             {
/*      */               public void actionElement() {
/*  565 */                 if (Game.iActiveProvince == getCurrent()) {
/*  566 */                   Game.menuManager.hideCourtCiv();
/*  567 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*      */                   
/*  569 */                   Game.setActiveProvinceID(getCurrent());
/*  570 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  571 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                 } else {
/*      */                   
/*  574 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*      */                   
/*  576 */                   Game.setActiveProvinceID(getCurrent());
/*  577 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  583 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColor2(boolean isActive) {
/*  588 */                 return Colors.getColorPopulation(isActive, getIsHovered());
/*      */               }
/*      */             });
/*  591 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */         
/*  593 */         buttonX = paddingLeft;
/*  594 */         menuElements.add(new TextIcon2_ProvinceIncome(nProvinceID, "" + CFG.getPrecision2(Game.getProvince(nProvinceID).getProvinceIncome() - (Game.getProvince(nProvinceID)).fProvinceMaintenance, 100), Images.gold, buttonX, buttonY, statsRightW, statsRightH)
/*      */             {
/*      */               public void buildElementHover() {
/*  597 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverProvinceIncome(this.iProvinceID, false);
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/*  602 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME) {
/*  603 */                   this.menuElementHover = null;
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void updateHovered() {
/*  609 */                 super.updateHovered();
/*      */                 
/*  611 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME && 
/*  612 */                   HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && 
/*  613 */                   getIsHovered() && 
/*  614 */                   Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  615 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_PROVINCE_INCOME_HOVER);
/*      */                 }
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void setIsHovered(boolean isHovered) {
/*  624 */                 super.setIsHovered(isHovered);
/*      */                 
/*  626 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME && 
/*  627 */                   !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_PROVINCE_INCOME_HOVER) {
/*  628 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 }
/*      */               }
/*      */             });
/*      */         
/*  633 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  635 */         menuElements.add(new TextIcon2_Tax(nProvinceID, "" + CFG.getPrecision2(Game.getProvince(nProvinceID).getTaxEfficiencyWithBonuses(), 10) + "%", Images.tax, buttonX, buttonY, statsRightW, statsRightH)
/*      */             {
/*      */               public int getSFX() {
/*  638 */                 return Game.soundsManager.getCoin();
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  643 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverTaxEfficiency(this.iProvinceID, false);
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/*  648 */                 if (InGame_ProvinceInfo.actionTax(this.iProvinceID)) {
/*  649 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Provinces.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Provinces.this.getMenuPosY(), getWidth(), getHeight())
/*      */                       {
/*      */                         public Color getColor() {
/*  652 */                           return Colors.HOVER_YELLOW;
/*      */                         }
/*      */                       });
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/*  660 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_TAX_EFFICIENCY) {
/*  661 */                   this.menuElementHover = null;
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void updateHovered() {
/*  667 */                 super.updateHovered();
/*      */                 
/*  669 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_TAX_EFFICIENCY && 
/*  670 */                   HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && 
/*  671 */                   getIsHovered() && 
/*  672 */                   Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  673 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_TAX_EFFICIENCY_HOVER);
/*      */                 }
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void setIsHovered(boolean isHovered) {
/*  682 */                 super.setIsHovered(isHovered);
/*      */                 
/*  684 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_TAX_EFFICIENCY && 
/*  685 */                   !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_TAX_EFFICIENCY_HOVER) {
/*  686 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 }
/*      */               }
/*      */             });
/*      */         
/*  691 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  693 */         menuElements.add(new TextIcon2_GrowthRate(nProvinceID, "" + CFG.getPrecision2(Game.getProvince(nProvinceID).getGrowthRateWithBonuses(), 10) + "%", Images.populationGrowth, buttonX, buttonY, statsRightW, statsRightH)
/*      */             {
/*      */               public int getSFX() {
/*  696 */                 return SoundsManager.getGrowthRate();
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/*  701 */                 if (InGame_ProvinceInfo.actionGrowthRate(this.iProvinceID)) {
/*  702 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Provinces.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Provinces.this.getMenuPosY(), getWidth(), getHeight())
/*      */                       {
/*      */                         public Color getColor() {
/*  705 */                           return Colors.COLOR_POPULATION;
/*      */                         }
/*      */                       });
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  713 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(this.iProvinceID, false, true);
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/*  718 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_GROWTH_RATE) {
/*  719 */                   this.menuElementHover = null;
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void updateHovered() {
/*  725 */                 super.updateHovered();
/*      */                 
/*  727 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_GROWTH_RATE && 
/*  728 */                   HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && 
/*  729 */                   getIsHovered() && 
/*  730 */                   Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  731 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_GROWTH_RATE_HOVER);
/*      */                 }
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void setIsHovered(boolean isHovered) {
/*  740 */                 super.setIsHovered(isHovered);
/*      */                 
/*  742 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_GROWTH_RATE && 
/*  743 */                   !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_GROWTH_RATE_HOVER) {
/*  744 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 }
/*      */               }
/*      */             });
/*      */         
/*  749 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  751 */         menuElements.add(new TextIcon2_Manpower(nProvinceID, "1", Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statsRightW, statsRightH)
/*      */             {
/*      */               public int getSFX() {
/*  754 */                 return Game.soundsManager.getClickIncreaseManpower();
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/*  759 */                 if (InGame_ProvinceInfo.actionManpower(this.iProvinceID)) {
/*  760 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Provinces.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Provinces.this.getMenuPosY(), getWidth(), getHeight()));
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public int getImageID() {
/*  766 */                 return Game_Calendar.IMG_MANPOWER;
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  771 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(this.iProvinceID, false, true);
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/*  776 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER) {
/*  777 */                   this.menuElementHover = null;
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void updateHovered() {
/*  783 */                 super.updateHovered();
/*      */                 
/*  785 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER && 
/*  786 */                   HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && 
/*  787 */                   getIsHovered() && 
/*  788 */                   Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  789 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_MANPOWER_HOVER);
/*      */                 }
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void setIsHovered(boolean isHovered) {
/*  798 */                 super.setIsHovered(isHovered);
/*      */                 
/*  800 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER && 
/*  801 */                   !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_MANPOWER_HOVER) {
/*  802 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 }
/*      */               }
/*      */             });
/*      */         
/*  807 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  809 */         menuElements.add(new TextIcon2_Infrastructure(nProvinceID, "", Images.infrastructure, buttonX, buttonY, statsRightW, statsRightH)
/*      */             {
/*      */               public int getSFX() {
/*  812 */                 return Game.soundsManager.getInfrastructure();
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/*  817 */                 if (InGame_ProvinceInfo.actionInfrastructure(this.iProvinceID)) {
/*  818 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Provinces.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Provinces.this.getMenuPosY(), getWidth(), getHeight())
/*      */                       {
/*      */                         public Color getColor() {
/*  821 */                           return Colors.HOVER_LEFT;
/*      */                         }
/*      */                       });
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  829 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverInfrastructure(this.iProvinceID, false);
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/*  834 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_INFRASTRUCTURE) {
/*  835 */                   this.menuElementHover = null;
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void updateHovered() {
/*  841 */                 super.updateHovered();
/*      */                 
/*  843 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_INFRASTRUCTURE && 
/*  844 */                   HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && 
/*  845 */                   getIsHovered() && 
/*  846 */                   Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  847 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_INFRASTRUCTURE_HOVER);
/*      */                 }
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void setIsHovered(boolean isHovered) {
/*  856 */                 super.setIsHovered(isHovered);
/*      */                 
/*  858 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_INFRASTRUCTURE && 
/*  859 */                   !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_INFRASTRUCTURE_HOVER) {
/*  860 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 }
/*      */               }
/*      */             });
/*      */         
/*  865 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  867 */         menuElements.add(new TextIcon2_Economy(nProvinceID, "" + CFG.getPrecision2(Game.getProvince(nProvinceID).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, statsRightW, statsRightH)
/*      */             {
/*      */               public int getSFX() {
/*  870 */                 return Game.soundsManager.getEconomy();
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  875 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(this.iProvinceID, false);
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/*  880 */                 if (InGame_ProvinceInfo.actionEconomy(this.iProvinceID)) {
/*  881 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Provinces.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Provinces.this.getMenuPosY(), getWidth(), getHeight())
/*      */                       {
/*      */                         public Color getColor() {
/*  884 */                           return Colors.COLOR_TEXT_ECONOMY;
/*      */                         }
/*      */                       });
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/*  892 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_ECONOMY) {
/*  893 */                   this.menuElementHover = null;
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void updateHovered() {
/*  899 */                 super.updateHovered();
/*      */                 
/*  901 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_ECONOMY && 
/*  902 */                   HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && 
/*  903 */                   getIsHovered() && 
/*  904 */                   Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  905 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_ECONOMY_HOVER);
/*      */                 }
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void setIsHovered(boolean isHovered) {
/*  914 */                 super.setIsHovered(isHovered);
/*      */                 
/*  916 */                 if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_ECONOMY && 
/*  917 */                   !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_ECONOMY_HOVER) {
/*  918 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 }
/*      */               }
/*      */             });
/*      */         
/*  923 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  925 */         menuElements.add(new TextIcon_Resource_Small(nProvinceID, ResourcesManager.getResourceName(Game.getProvince(nProvinceID).getResourceID()), Game.getProvince(nProvinceID).getResourceID(), buttonX, buttonY, statsRightW, statsRightH)
/*      */             {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void buildElementHover()
/*      */               {
/*  941 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverResource(this.iProvinceID, this.resourceID, false);
/*      */               }
/*      */             });
/*  944 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */         
/*  947 */         buttonX = paddingLeft;
/*  948 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/*  950 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonY - emptyBGH, menuWidth - paddingLeft2 * 2, emptyBGH));
/*      */         
/*  952 */         buttonY += CFG.PADDING;
/*      */         
/*  954 */         tProvinces.remove(toAddID);
/*      */       } 
/*      */     } else {
/*      */       
/*  958 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/*  959 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  962 */     menuY += InGame_CourtOptions.menuH;
/*  963 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/*  965 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/*  967 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*      */     
/*  969 */     this.drawScrollPositionAlways = false;
/*      */     
/*  971 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Provinces") + ": " + Game.getCiv(Game.player.iCivID).getNumOfProvinces());
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  976 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/*  977 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*      */     }
/*      */     
/*  980 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/*  981 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*  982 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*      */     
/*  984 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/*  989 */     super.setVisible(visible);
/*  990 */     InGame_Court.lTime = CFG.currentTimeMillis;
/*  991 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*      */     
/*  993 */     if (!visible) {
/*  994 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHovered() {
/* 1000 */     super.onHovered();
/* 1001 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*      */   }
/*      */ 
/*      */   
/*      */   public void actionCloseMenu() {
/* 1006 */     super.actionCloseMenu();
/*      */     
/* 1008 */     Game.keyboard.hideKeyboard();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Provinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */