/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Rank_Ranking;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_EconomyRanking;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Compare;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Economy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Population;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Graph.InGame_GraphPopulation;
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
/*     */ public class InGame_Ranking
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  55 */   public static long lTime = 0L;
/*  56 */   public static long lTime2 = 0L;
/*     */   
/*  58 */   public static int iSortID = 0;
/*     */   
/*  60 */   public static String sSearch = "";
/*     */   
/*     */   public InGame_Ranking() {
/*  63 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  65 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  66 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  68 */     int menuWidth = ImageManager.getImage(Images.title600).getWidth();
/*     */     
/*  70 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  71 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  73 */     int buttonY = CFG.PADDING;
/*  74 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  76 */     int r0W0 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.15F);
/*  77 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.4F);
/*  78 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.15F);
/*     */     
/*  80 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) / 3.0F);
/*  81 */     int buttonH = CFG.BUTTON_HEIGHT3;
/*  82 */     int searchButtonW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/*  84 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Search") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, searchButtonW, buttonH)
/*     */         {
/*     */           public String getTextToDraw() {
/*  87 */             return InGame_Ranking.sSearch + Keyboard.getKeyboardVerticalLine();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  92 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_RANKING, InGame_Ranking.sSearch);
/*     */           }
/*     */         });
/*     */     
/*  96 */     int civsInGame = 0;
/*     */     
/*  98 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  99 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 100 */         civsInGame++;
/*     */       }
/*     */     } 
/*     */     
/* 104 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 105 */           .get("Civilizations") + ": ", "" + civsInGame, Images.council, paddingLeft + searchButtonW + CFG.PADDING, buttonY, searchButtonW, buttonH, 
/*     */ 
/*     */           
/* 108 */           ImageManager.getImage(Images.battleWidth).getWidth()));
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     buttonX = Images.boxTitleBORDERWIDTH;
/* 115 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Ranking"), -1, buttonX, buttonY, r0W0, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 121 */             if (InGame_Ranking.iSortID == 0) {
/* 122 */               InGame_Ranking.iSortID = 1;
/*     */             } else {
/* 124 */               InGame_Ranking.iSortID = 0;
/*     */             } 
/*     */             
/* 127 */             Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/* 128 */             InGame_Ranking.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 133 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 134 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 136 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 137 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 138 */             nElements.add(new MenuElement_HoverElement(nData));
/* 139 */             nData.clear();
/*     */             
/* 141 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 144 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 146 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 152 */             if (InGame_Ranking.iSortID == 2) {
/* 153 */               InGame_Ranking.iSortID = 3;
/*     */             } else {
/* 155 */               InGame_Ranking.iSortID = 2;
/*     */             } 
/*     */             
/* 158 */             Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/* 159 */             InGame_Ranking.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 164 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 165 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 167 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 168 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 169 */             nElements.add(new MenuElement_HoverElement(nData));
/* 170 */             nData.clear();
/*     */             
/* 172 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 175 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 176 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Prestige"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 182 */             if (InGame_Ranking.iSortID == 4) {
/* 183 */               InGame_Ranking.iSortID = 5;
/*     */             } else {
/* 185 */               InGame_Ranking.iSortID = 4;
/*     */             } 
/*     */             
/* 188 */             Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/* 189 */             InGame_Ranking.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 194 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 195 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 197 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 198 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Prestige"), Colors.HOVER_GOLD));
/* 199 */             nElements.add(new MenuElement_HoverElement(nData));
/* 200 */             nData.clear();
/*     */             
/* 202 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 205 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 206 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Economy"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 212 */             if (InGame_Ranking.iSortID == 6) {
/* 213 */               InGame_Ranking.iSortID = 7;
/*     */             } else {
/* 215 */               InGame_Ranking.iSortID = 6;
/*     */             } 
/*     */             
/* 218 */             Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/* 219 */             InGame_Ranking.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 224 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 225 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 227 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 228 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 229 */             nElements.add(new MenuElement_HoverElement(nData));
/* 230 */             nData.clear();
/*     */             
/* 232 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 235 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 236 */     menuElements.add(new Text_TitleBlueSort((iSortID == 8 || iSortID == 9), (iSortID == 9), Game.lang.get("Population"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 242 */             if (InGame_Ranking.iSortID == 8) {
/* 243 */               InGame_Ranking.iSortID = 9;
/*     */             } else {
/* 245 */               InGame_Ranking.iSortID = 8;
/*     */             } 
/*     */             
/* 248 */             Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/* 249 */             InGame_Ranking.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 254 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 255 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 257 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 258 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 259 */             nElements.add(new MenuElement_HoverElement(nData));
/* 260 */             nData.clear();
/*     */             
/* 262 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 266 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 268 */     r0W0 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.15F);
/* 269 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.4F);
/* 270 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.15F);
/*     */     
/* 272 */     buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 274 */     List<Integer> tCivs = new ArrayList<>();
/* 275 */     List<Float> tEconomy = new ArrayList<>();
/* 276 */     List<Long> tPopulationTotal = new ArrayList<>();
/*     */     
/* 278 */     if (sSearch.length() > 0) {
/* 279 */       String tempSearch = sSearch.toLowerCase();
/*     */       
/* 281 */       for (int k = 1; k < Game.getCivsSize(); k++) {
/* 282 */         if (Game.getCiv(k).getNumOfProvinces() > 0 && (Game.getCiv(k)).iCivRankPosition >= 0 && Game.getCiv(k).getCivName().toLowerCase().indexOf(tempSearch) != -1) {
/* 283 */           tCivs.add(Integer.valueOf(k));
/* 284 */           tEconomy.add(Float.valueOf(Game.getCiv(k).getEconomyTotal()));
/* 285 */           tPopulationTotal.add(Long.valueOf(Game.getCiv(k).getPopulationTotal()));
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 290 */       for (int k = 1; k < Game.getCivsSize(); k++) {
/* 291 */         if (Game.getCiv(k).getNumOfProvinces() > 0 && (Game.getCiv(k)).iCivRankPosition >= 0) {
/* 292 */           tCivs.add(Integer.valueOf(k));
/* 293 */           tEconomy.add(Float.valueOf(Game.getCiv(k).getEconomyTotal()));
/* 294 */           tPopulationTotal.add(Long.valueOf(Game.getCiv(k).getPopulationTotal()));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 299 */     while (tCivs.size() > 0) {
/* 300 */       int toAddID = 0;
/*     */       
/* 302 */       if (iSortID == 0) {
/* 303 */         for (int o = 1; o < tCivs.size(); o++) {
/* 304 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition > (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iCivRankPosition) {
/* 305 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 309 */       } else if (iSortID == 1) {
/* 310 */         for (int o = 1; o < tCivs.size(); o++) {
/* 311 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition < (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iCivRankPosition) {
/* 312 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 316 */       } else if (iSortID == 2) {
/* 317 */         for (int o = 1; o < tCivs.size(); o++) {
/* 318 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 319 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 323 */       } else if (iSortID == 3) {
/* 324 */         for (int o = 1; o < tCivs.size(); o++) {
/* 325 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 326 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 330 */       } else if (iSortID == 4) {
/* 331 */         for (int o = 1; o < tCivs.size(); o++) {
/* 332 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankScore < (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iCivRankScore) {
/* 333 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 337 */       } else if (iSortID == 5) {
/* 338 */         for (int o = 1; o < tCivs.size(); o++) {
/* 339 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankScore > (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iCivRankScore) {
/* 340 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 344 */       } else if (iSortID == 6) {
/* 345 */         for (int o = 1; o < tCivs.size(); o++) {
/* 346 */           if (((Float)tEconomy.get(toAddID)).floatValue() < ((Float)tEconomy.get(o)).floatValue()) {
/* 347 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 351 */       } else if (iSortID == 7) {
/* 352 */         for (int o = 1; o < tCivs.size(); o++) {
/* 353 */           if (((Float)tEconomy.get(toAddID)).floatValue() > ((Float)tEconomy.get(o)).floatValue()) {
/* 354 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 358 */       } else if (iSortID == 8) {
/* 359 */         for (int o = 1; o < tCivs.size(); o++) {
/* 360 */           if (((Long)tPopulationTotal.get(toAddID)).longValue() < ((Long)tPopulationTotal.get(o)).longValue()) {
/* 361 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 365 */       } else if (iSortID == 9) {
/* 366 */         for (int o = 1; o < tCivs.size(); o++) {
/* 367 */           if (((Long)tPopulationTotal.get(toAddID)).longValue() > ((Long)tPopulationTotal.get(o)).longValue()) {
/* 368 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 373 */       buttonX = paddingLeft;
/*     */       
/* 375 */       menuElements.add(new ButtonStatsRectIMG_Rank_Ranking("" + (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition, CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(((Integer)tCivs.get(toAddID)).intValue()), buttonX, buttonY, r0W0, buttonH, ImageManager.getImage(Images.rankGold).getWidth()) {
/* 376 */             int id = 0;
/*     */             public void setCurrent(int nCurrent) {
/* 378 */               this.id = nCurrent;
/*     */             }
/*     */             
/*     */             protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 382 */               super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */               
/* 384 */               if (this.id == InGame_Civ_Compare.civLeft_Rank) {
/* 385 */                 oSB.setColor(Colors.COLOR_NOTIFICATION_OVER_GREEN);
/* 386 */                 Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 387 */                 oSB.setColor(Color.WHITE);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 393 */               if (InGame_Civ_Compare.civLeft_Rank > 0) {
/* 394 */                 if (InGame_Civ_Compare.civLeft == this.id) {
/* 395 */                   Game.menuManager.addToast_Error(Game.lang.get("Compare") + ": " + Game.getCiv(InGame_Civ_Compare.civLeft).getCivName() + " == " + Game.getCiv(this.id).getCivName());
/*     */                 } else {
/*     */                   
/* 398 */                   InGame_Civ_Compare.civRight_Rank = this.id;
/*     */                   
/* 400 */                   InGame_Civ_Compare.civLeft = InGame_Civ_Compare.civLeft_Rank;
/* 401 */                   InGame_Civ_Compare.civRight = InGame_Civ_Compare.civRight_Rank;
/*     */                   
/* 403 */                   Game.menuManager.rebuildInGame_Civ_Compare();
/*     */                 } 
/*     */               } else {
/*     */                 
/* 407 */                 InGame_Civ_Compare.civLeft_Rank = this.id;
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 413 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 414 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 416 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CompareCivilizations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 417 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.compare, CFG.PADDING, 0));
/* 418 */               nElements.add(new MenuElement_HoverElement(nData));
/* 419 */               nData.clear();
/*     */               
/* 421 */               if (InGame_Civ_Compare.civLeft_Rank > 0) {
/* 422 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", Game.getCiv(InGame_Civ_Compare.civLeft_Rank).getCivName(), InGame_Civ_Compare.civLeft_Rank, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 423 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 424 */                 nData.clear();
/*     */                 
/* 426 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 427 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 428 */                 nData.clear();
/*     */               } else {
/*     */                 
/* 431 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 432 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 433 */                 nData.clear();
/*     */                 
/* 435 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 436 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 437 */                 nData.clear();
/*     */               } 
/*     */               
/* 440 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 441 */               nElements.add(new MenuElement_HoverElement(nData));
/* 442 */               nData.clear();
/*     */               
/* 444 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationRank") + ": ", getText(), this.imageID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 445 */               nElements.add(new MenuElement_HoverElement(nData));
/* 446 */               nData.clear();
/*     */               
/* 448 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 451 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)tCivs.get(toAddID)).intValue());
/* 452 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 454 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_Religion("" + Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 457 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 458 */                 if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 459 */                   Game.menuManager.rebuildInGame_Civ();
/*     */                 } else {
/*     */                   
/* 462 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                   
/* 464 */                   Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 465 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 472 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 475 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 477 */       menuElements.add(new Text_StaticBG_ID_Special("" + CFG.getPrecision2((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankScore, 1), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 480 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 485 */               InGame_GraphPopulation.activeModeID = 6;
/* 486 */               Game.menuManager.rebuildInGame_GraphPopulation();
/*     */             }
/*     */           });
/* 489 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 491 */       menuElements.add(new Text_StaticBG_EconomyRanking("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(((Float)tEconomy.get(toAddID)).floatValue(), 1)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 494 */               InGame_Civ.iActiveCivID = this.id;
/* 495 */               InGame_Civ_Economy.goBackToRank = true;
/*     */               
/* 497 */               Game.menuManager.rebuildInGame_Civ_Economy();
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElementPPM() {
/* 502 */               InGame_GraphPopulation.activeModeID = 1;
/* 503 */               Game.menuManager.rebuildInGame_GraphPopulation();
/*     */             }
/*     */           });
/* 506 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 508 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getShortNumber(((Long)tPopulationTotal.get(toAddID)).longValue()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 511 */               InGame_Civ.iActiveCivID = this.id;
/* 512 */               InGame_Civ_Population.goBackToRank = true;
/* 513 */               Game.menuManager.rebuildInGame_Civ_Population();
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElementPPM() {
/* 518 */               InGame_GraphPopulation.activeModeID = 0;
/* 519 */               Game.menuManager.rebuildInGame_GraphPopulation();
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 524 */               return Colors.COLOR_POPULATION;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 529 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 530 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 532 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(this.id).getCivName() + ": " + Game.lang.get("Population"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 533 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.population, CFG.PADDING, 0));
/* 534 */               nElements.add(new MenuElement_HoverElement(nData));
/* 535 */               nData.clear();
/*     */               
/* 537 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(this.id).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 538 */               nElements.add(new MenuElement_HoverElement(nData));
/* 539 */               nData.clear();
/*     */               
/* 541 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Ranking") + ": ", "#" + InGame_Civ.getRankPopulation(this.id) + " / " + InGame_Civ.getRankCivsWithProvinces(this.id), CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(this.id), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_RIGHT));
/* 542 */               nElements.add(new MenuElement_HoverElement(nData));
/* 543 */               nData.clear();
/*     */               
/* 545 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 546 */               nElements.add(new MenuElement_HoverElement(nData));
/* 547 */               nData.clear();
/*     */               
/* 549 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ", " + Game.lang.get("Average") + ": ", CFG.FONT_REGULAR_SMALL));
/* 550 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getCiv(this.id).getAverageGrowthRate(), 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 551 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 552 */               nElements.add(new MenuElement_HoverElement(nData));
/* 553 */               nData.clear();
/*     */               
/* 555 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 558 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 560 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 562 */       tCivs.remove(toAddID);
/* 563 */       tEconomy.remove(toAddID);
/* 564 */       tPopulationTotal.remove(toAddID);
/*     */     } 
/*     */     
/* 567 */     buttonY = 0;
/*     */     
/* 569 */     for (int j = 0, iSize = menuElements.size(); j < iSize; j++) {
/* 570 */       if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2) {
/* 571 */         buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 575 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 577 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 579 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("CivilizationRanking"), false, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 582 */             return InGame_Ranking.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 586 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 591 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 592 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 595 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 596 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 597 */     ImageManager.getImage(Images.goodsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.goodsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.goodsOver).getHeight()));
/*     */     
/* 599 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 604 */     super.setVisible(visible);
/* 605 */     lTime = CFG.currentTimeMillis;
/* 606 */     lTime2 = lTime;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Ranking.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */