/*     */ package aoc.kingdoms.lukasz.menusInGame.Court.World;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_Court_WorldCivs
/*     */   extends Menu
/*     */ {
/*  47 */   public static String sSearch = "";
/*     */   
/*  49 */   public static int iSortID = 2;
/*     */   
/*     */   public InGame_Court_WorldCivs() {
/*  52 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  54 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  55 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  57 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  60 */     int menuX = CFG.PADDING * 2 + InGame_CourtOptions2.getMenuWidth();
/*  61 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  63 */     int buttonYPadding = CFG.PADDING * 2;
/*  64 */     int buttonX = paddingLeft;
/*  65 */     int buttonY = CFG.PADDING;
/*     */ 
/*     */     
/*  68 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  71 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  72 */             Game.menuManager.rebuildInGame_Court();
/*  73 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  75 */             InGame_Court.lTime = 0L;
/*     */             
/*  77 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  82 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  83 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  85 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  86 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  87 */             nElements.add(new MenuElement_HoverElement(nData));
/*  88 */             nData.clear();
/*     */             
/*  90 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  95 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/*  98 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 101 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Search") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/* 104 */             return InGame_Court_WorldCivs.sSearch + Keyboard.getKeyboardVerticalLine();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 109 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_COURT_ALL_CIVS, InGame_Court_WorldCivs.sSearch);
/*     */           }
/*     */         });
/* 112 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 114 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 116 */     int statsRightW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 6) / 7;
/* 117 */     int statsRightH = CFG.BUTTON_HEIGHT;
/*     */     
/* 119 */     int emptyBGH = buttonH + CFG.PADDING + statsRightH;
/*     */ 
/*     */     
/* 122 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) / 5.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 127 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 129 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 135 */             if (InGame_Court_WorldCivs.iSortID == 0) {
/* 136 */               InGame_Court_WorldCivs.iSortID = 1;
/*     */             } else {
/* 138 */               InGame_Court_WorldCivs.iSortID = 0;
/*     */             } 
/*     */             
/* 141 */             Game.menuManager.rebuildInGame_CourtSearchCivs();
/* 142 */             Game.menuManager.setVisibleInGame_Court(true);
/* 143 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 148 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 149 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 151 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 152 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 153 */             nElements.add(new MenuElement_HoverElement(nData));
/* 154 */             nData.clear();
/*     */             
/* 156 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 159 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 160 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 166 */             if (InGame_Court_WorldCivs.iSortID == 2) {
/* 167 */               InGame_Court_WorldCivs.iSortID = 3;
/*     */             } else {
/* 169 */               InGame_Court_WorldCivs.iSortID = 2;
/*     */             } 
/*     */             
/* 172 */             Game.menuManager.rebuildInGame_CourtSearchCivs();
/* 173 */             Game.menuManager.setVisibleInGame_Court(true);
/* 174 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 179 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 180 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 182 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 183 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 184 */             nElements.add(new MenuElement_HoverElement(nData));
/* 185 */             nData.clear();
/*     */             
/* 187 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 190 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 191 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Provinces"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 197 */             if (InGame_Court_WorldCivs.iSortID == 4) {
/* 198 */               InGame_Court_WorldCivs.iSortID = 5;
/*     */             } else {
/* 200 */               InGame_Court_WorldCivs.iSortID = 4;
/*     */             } 
/*     */             
/* 203 */             Game.menuManager.rebuildInGame_CourtSearchCivs();
/* 204 */             Game.menuManager.setVisibleInGame_Court(true);
/* 205 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 210 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 211 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 213 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 214 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 215 */             nElements.add(new MenuElement_HoverElement(nData));
/* 216 */             nData.clear();
/*     */             
/* 218 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 221 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 222 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Economy"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 228 */             if (InGame_Court_WorldCivs.iSortID == 6) {
/* 229 */               InGame_Court_WorldCivs.iSortID = 7;
/*     */             } else {
/* 231 */               InGame_Court_WorldCivs.iSortID = 6;
/*     */             } 
/*     */             
/* 234 */             Game.menuManager.rebuildInGame_CourtSearchCivs();
/* 235 */             Game.menuManager.setVisibleInGame_Court(true);
/* 236 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 241 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 242 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 244 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 245 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 246 */             nElements.add(new MenuElement_HoverElement(nData));
/* 247 */             nData.clear();
/*     */             
/* 249 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 252 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 253 */     menuElements.add(new Text_TitleBlueSort((iSortID == 8 || iSortID == 9), (iSortID == 9), Game.lang.get("Technologies"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 259 */             if (InGame_Court_WorldCivs.iSortID == 8) {
/* 260 */               InGame_Court_WorldCivs.iSortID = 9;
/*     */             } else {
/* 262 */               InGame_Court_WorldCivs.iSortID = 8;
/*     */             } 
/*     */             
/* 265 */             Game.menuManager.rebuildInGame_CourtSearchCivs();
/* 266 */             Game.menuManager.setVisibleInGame_Court(true);
/* 267 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 272 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 273 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 275 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 276 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Technologies"), Colors.HOVER_GOLD));
/* 277 */             nElements.add(new MenuElement_HoverElement(nData));
/* 278 */             nData.clear();
/*     */             
/* 280 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 284 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 286 */     buttonX = paddingLeft;
/*     */     
/* 288 */     List<Integer> tCivs = new ArrayList<>();
/* 289 */     List<Long> tPop = new ArrayList<>();
/* 290 */     List<Float> tEco = new ArrayList<>();
/* 291 */     List<Integer> tTech = new ArrayList<>();
/*     */     
/* 293 */     if (sSearch.length() > 0) {
/* 294 */       int num = -1;
/*     */       
/*     */       try {
/* 297 */         num = Integer.parseInt(sSearch);
/* 298 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/* 302 */       if (num >= 0 && num < Game.getCivsSize()) {
/* 303 */         tCivs.add(Integer.valueOf(num));
/* 304 */         tPop.add(Long.valueOf(Game.getCiv(num).getPopulationTotal()));
/* 305 */         tEco.add(Float.valueOf(Game.getCiv(num).getEconomyTotal()));
/* 306 */         tTech.add(Integer.valueOf(Game.getCiv(num).getResearchedTechnologies()));
/*     */       } else {
/*     */         
/* 309 */         String tSearch = sSearch.toLowerCase();
/*     */         
/* 311 */         for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 312 */           if (Game.getCiv(i).getCivName().toLowerCase().indexOf(tSearch) >= 0) {
/* 313 */             tCivs.add(Integer.valueOf(i));
/* 314 */             tPop.add(Long.valueOf(Game.getCiv(i).getPopulationTotal()));
/* 315 */             tEco.add(Float.valueOf(Game.getCiv(i).getEconomyTotal()));
/* 316 */             tTech.add(Integer.valueOf(Game.getCiv(i).getResearchedTechnologies()));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 322 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 323 */         tCivs.add(Integer.valueOf(i));
/* 324 */         tPop.add(Long.valueOf(Game.getCiv(i).getPopulationTotal()));
/* 325 */         tEco.add(Float.valueOf(Game.getCiv(i).getEconomyTotal()));
/* 326 */         tTech.add(Integer.valueOf(Game.getCiv(i).getResearchedTechnologies()));
/*     */       } 
/*     */     } 
/*     */     
/* 330 */     if (tCivs.size() > 0) {
/* 331 */       int numOfAdded = 0;
/* 332 */       int limit = GameValues.inGame.COURT_PROVINCES_LIMIT * 2;
/*     */       
/* 334 */       while (tCivs.size() > 0 && numOfAdded++ < limit) {
/* 335 */         int toAddID = 0;
/*     */         
/* 337 */         if (iSortID == 0) {
/* 338 */           for (int o = 1; o < tCivs.size(); o++) {
/* 339 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 340 */               toAddID = o;
/*     */             }
/*     */           } 
/* 343 */         } else if (iSortID == 1) {
/* 344 */           for (int o = 1; o < tCivs.size(); o++) {
/* 345 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 346 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 350 */         } else if (iSortID == 2) {
/* 351 */           for (int o = 1; o < tCivs.size(); o++) {
/* 352 */             if (((Long)tPop.get(o)).longValue() > ((Long)tPop.get(toAddID)).longValue()) {
/* 353 */               toAddID = o;
/*     */             }
/*     */           } 
/* 356 */         } else if (iSortID == 3) {
/* 357 */           for (int o = 1; o < tCivs.size(); o++) {
/* 358 */             if (((Long)tPop.get(o)).longValue() < ((Long)tPop.get(toAddID)).longValue()) {
/* 359 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 363 */         } else if (iSortID == 4) {
/* 364 */           for (int o = 1; o < tCivs.size(); o++) {
/* 365 */             if (Game.getCiv(((Integer)tCivs.get(o)).intValue()).getNumOfProvinces() > Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getNumOfProvinces()) {
/* 366 */               toAddID = o;
/*     */             }
/*     */           } 
/* 369 */         } else if (iSortID == 5) {
/* 370 */           for (int o = 1; o < tCivs.size(); o++) {
/* 371 */             if (Game.getCiv(((Integer)tCivs.get(o)).intValue()).getNumOfProvinces() < Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getNumOfProvinces()) {
/* 372 */               toAddID = o;
/*     */             }
/*     */           } 
/* 375 */         } else if (iSortID == 6) {
/* 376 */           for (int o = 1; o < tCivs.size(); o++) {
/* 377 */             if (((Float)tEco.get(o)).floatValue() > ((Float)tEco.get(toAddID)).floatValue()) {
/* 378 */               toAddID = o;
/*     */             }
/*     */           } 
/* 381 */         } else if (iSortID == 7) {
/* 382 */           for (int o = 1; o < tCivs.size(); o++) {
/* 383 */             if (((Float)tEco.get(o)).floatValue() < ((Float)tEco.get(toAddID)).floatValue()) {
/* 384 */               toAddID = o;
/*     */             }
/*     */           } 
/* 387 */         } else if (iSortID == 8) {
/* 388 */           for (int o = 1; o < tCivs.size(); o++) {
/* 389 */             if (((Integer)tTech.get(o)).intValue() > ((Integer)tTech.get(toAddID)).intValue()) {
/* 390 */               toAddID = o;
/*     */             }
/*     */           } 
/* 393 */         } else if (iSortID == 9) {
/* 394 */           for (int o = 1; o < tCivs.size(); o++) {
/* 395 */             if (((Integer)tTech.get(o)).intValue() < ((Integer)tTech.get(toAddID)).intValue()) {
/* 396 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 401 */         int nCivID = ((Integer)tCivs.get(toAddID)).intValue();
/*     */         
/* 403 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialCiv(Game.getCiv(nCivID).getCivName(), CFG.FONT_REGULAR, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, nCivID, Images.population, CFG.getNumberWithSpaces("" + tPop.get(toAddID)))
/*     */             {
/*     */               public void actionElement() {
/* 406 */                 if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 407 */                   if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 408 */                     Game.menuManager.hideCourtCiv();
/* 409 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*     */                     
/* 411 */                     Game.menuManager.rebuildInGame_Civ();
/*     */                   } else {
/*     */                     
/* 414 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                     
/* 416 */                     Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 417 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 424 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 425 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 427 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 428 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 429 */                 nData.clear();
/*     */                 
/* 431 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(this.id).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 432 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 433 */                 nData.clear();
/*     */                 
/* 435 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getCiv(this.id).getEconomyTotal(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 436 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 437 */                 nData.clear();
/*     */                 
/* 439 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Civilization") + " ID: ", "" + this.id, Images.world, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 440 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 441 */                 nData.clear();
/*     */                 
/* 443 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */ 
/*     */               
/*     */               public Color getColor2(boolean isActive) {
/* 448 */                 return Colors.getColorPopulation(isActive, getIsHovered());
/*     */               }
/*     */             });
/* 451 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */ 
/*     */         
/* 454 */         buttonX = paddingLeft;
/* 455 */         menuElements.add(new ButtonIdeology2(Game.getCiv(nCivID).getIdeologyID(), buttonX, buttonY, statsRightW * 2 + CFG.PADDING, statsRightH)
/*     */             {
/*     */             
/*     */             });
/* 459 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 461 */         menuElements.add(new ButtonReligion2(Game.getCiv(nCivID).getReligionID(), buttonX, buttonY, statsRightW * 2 + CFG.PADDING, statsRightH)
/*     */             {
/*     */             
/*     */             });
/* 465 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 467 */         menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + Game.getCiv(nCivID).getNumOfProvinces()), Images.provinces, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public void buildElementHover() {
/* 470 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 471 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 473 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", getText(), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 474 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 475 */                 nData.clear();
/*     */                 
/* 477 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 480 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 482 */         menuElements.add(new TextIcon2("" + CFG.getPrecision2(((Float)tEco.get(toAddID)).floatValue(), 1), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public void buildElementHover() {
/* 485 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 486 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 488 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", getText(), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 489 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 490 */                 nData.clear();
/*     */                 
/* 492 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 495 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 497 */         menuElements.add(new TextIcon2("" + tTech.get(toAddID), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, statsRightW, statsRightH)
/*     */             {
/*     */               public void buildElementHover() {
/* 500 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 501 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 503 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnlockedTechnologies") + ": ", getText(), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 504 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 505 */                 nData.clear();
/*     */                 
/* 507 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 510 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 515 */         buttonX = paddingLeft;
/* 516 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 518 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonY - emptyBGH, menuWidth - paddingLeft2 * 2, emptyBGH));
/*     */         
/* 520 */         buttonY += CFG.PADDING;
/*     */         
/* 522 */         tCivs.remove(toAddID);
/* 523 */         tPop.remove(toAddID);
/* 524 */         tEco.remove(toAddID);
/* 525 */         tTech.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 529 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 530 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 538 */     menuY += InGame_CourtOptions.menuH;
/* 539 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 541 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 543 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 545 */     this.drawScrollPositionAlways = false;
/*     */     
/* 547 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Civilizations"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 552 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 553 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 556 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 557 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 558 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 560 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 565 */     super.setVisible(visible);
/* 566 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 567 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */     
/* 569 */     if (!visible) {
/* 570 */       Game.keyboard.hideKeyboard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 576 */     super.onHovered();
/* 577 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 582 */     super.actionCloseMenu();
/*     */     
/* 584 */     Game.keyboard.hideKeyboard();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\World\InGame_Court_WorldCivs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */