/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.RivalsManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Rank;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_HorizontalSplit;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Compare;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_RivalsList
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  46 */   public static long lTime = 0L;
/*     */   
/*  48 */   public static int iSortID = 6;
/*     */   
/*     */   public InGame_RivalsList() {
/*  51 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  53 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  54 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  56 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  58 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  60 */     int buttonY = 0;
/*  61 */     int buttonX = paddingLeft;
/*     */     
/*  63 */     List<Integer> rivals = RivalsManager.buildRivals(Game.player.iCivID, GameValues.rivals.NUM_OF_RIVALS_TO_CHOOSE_FROM);
/*  64 */     int rivalsSize = rivals.size();
/*     */ 
/*     */     
/*  67 */     int iActiveCivID = Game.player.iCivID;
/*  68 */     int leftW = menuWidth - paddingLeft * 2 - ButtonFlag_Diplomacy.getButtonWidth() * 4 - CFG.PADDING * 4;
/*  69 */     int lineH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + CFG.PADDING * 2;
/*  70 */     int maxIconW = ImageManager.getImage(Images.relations).getWidth() + CFG.PADDING * 2;
/*  71 */     int linesAdded = 0;
/*     */     
/*     */     try {
/*  74 */       if ((Game.getCiv(iActiveCivID)).diplomacy.rivals.size() > 0) {
/*  75 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/*  77 */         for (Diplomacy.DiplomacyData data : (Game.getCiv(iActiveCivID)).diplomacy.rivals.values()) {
/*     */           
/*  79 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/*  80 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*  81 */             buttonY += lineH;
/*  82 */             linesAdded++;
/*     */           } 
/*     */           
/*  85 */           menuElements.add(new ButtonFlag_Diplomacy(data.iCivID, buttonX, buttonY + CFG.PADDING, true));
/*  86 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */ 
/*     */         
/*  90 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("Rivals"), Images.rivals, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/*  92 */         linesAdded = 0;
/*  93 */         buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       }
/*     */     
/*  96 */     } catch (Exception ex) {
/*  97 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 100 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.4F);
/* 101 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */ 
/*     */     
/* 104 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 106 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 6), Game.lang.get("Ranking"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 112 */             if (InGame_RivalsList.iSortID == 6) {
/* 113 */               InGame_RivalsList.iSortID = 7;
/*     */             } else {
/* 115 */               InGame_RivalsList.iSortID = 6;
/*     */             } 
/*     */             
/* 118 */             Game.menuManager.rebuildInGame_RivalsList_SavePos();
/* 119 */             InGame_RivalsList.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 124 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 125 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 127 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 128 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 129 */             nElements.add(new MenuElement_HoverElement(nData));
/* 130 */             nData.clear();
/*     */             
/* 132 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 135 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 137 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 143 */             if (InGame_RivalsList.iSortID == 0) {
/* 144 */               InGame_RivalsList.iSortID = 1;
/*     */             } else {
/* 146 */               InGame_RivalsList.iSortID = 0;
/*     */             } 
/*     */             
/* 149 */             Game.menuManager.rebuildInGame_RivalsList_SavePos();
/* 150 */             InGame_RivalsList.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 155 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 156 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 158 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 159 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 160 */             nElements.add(new MenuElement_HoverElement(nData));
/* 161 */             nData.clear();
/*     */             
/* 163 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 166 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 168 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Opinion"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 174 */             if (InGame_RivalsList.iSortID == 2) {
/* 175 */               InGame_RivalsList.iSortID = 3;
/*     */             } else {
/* 177 */               InGame_RivalsList.iSortID = 2;
/*     */             } 
/*     */             
/* 180 */             Game.menuManager.rebuildInGame_RivalsList_SavePos();
/* 181 */             InGame_RivalsList.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 186 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 187 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 189 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 190 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Opinion"), Colors.HOVER_GOLD));
/* 191 */             nElements.add(new MenuElement_HoverElement(nData));
/* 192 */             nData.clear();
/*     */             
/* 194 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 197 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 199 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("RegimentsLimit"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 205 */             if (InGame_RivalsList.iSortID == 4) {
/* 206 */               InGame_RivalsList.iSortID = 5;
/*     */             } else {
/* 208 */               InGame_RivalsList.iSortID = 4;
/*     */             } 
/*     */             
/* 211 */             Game.menuManager.rebuildInGame_RivalsList_SavePos();
/* 212 */             InGame_RivalsList.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 217 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 218 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 220 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 221 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit"), Colors.HOVER_GOLD));
/* 222 */             nElements.add(new MenuElement_HoverElement(nData));
/* 223 */             nData.clear();
/*     */             
/* 225 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 229 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 231 */     buttonX = paddingLeft;
/*     */     
/* 233 */     r0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 3) * 0.4F);
/* 234 */     r1W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 3) * 0.2F);
/*     */     
/* 236 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT4 : CFG.BUTTON_HEIGHT2;
/*     */ 
/*     */     
/* 239 */     if (rivals.isEmpty()) {
/* 240 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 241 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 244 */     while (rivals.size() > 0) {
/* 245 */       int toAddID = 0;
/*     */       
/* 247 */       if (iSortID == 6) {
/* 248 */         for (int o = 1; o < rivals.size(); o++) {
/* 249 */           if ((Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).iCivRankPosition > (Game.getCiv(((Integer)rivals.get(o)).intValue())).iCivRankPosition) {
/* 250 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 254 */       } else if (iSortID == 7) {
/* 255 */         for (int o = 1; o < rivals.size(); o++) {
/* 256 */           if ((Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).iCivRankPosition < (Game.getCiv(((Integer)rivals.get(o)).intValue())).iCivRankPosition) {
/* 257 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 261 */       } else if (iSortID == 0) {
/* 262 */         for (int o = 1; o < rivals.size(); o++) {
/* 263 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)rivals.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)rivals.get(o)).intValue()).getCivName())) {
/* 264 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 268 */       } else if (iSortID == 1) {
/* 269 */         for (int o = 1; o < rivals.size(); o++) {
/* 270 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)rivals.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)rivals.get(toAddID)).intValue()).getCivName())) {
/* 271 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 275 */       } else if (iSortID == 2) {
/* 276 */         for (int o = 1; o < rivals.size(); o++) {
/* 277 */           if ((Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).diplomacy.getRelation(Game.player.iCivID) < (Game.getCiv(((Integer)rivals.get(o)).intValue())).diplomacy.getRelation(Game.player.iCivID)) {
/* 278 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 282 */       } else if (iSortID == 3) {
/* 283 */         for (int o = 1; o < rivals.size(); o++) {
/* 284 */           if ((Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).diplomacy.getRelation(Game.player.iCivID) > (Game.getCiv(((Integer)rivals.get(o)).intValue())).diplomacy.getRelation(Game.player.iCivID)) {
/* 285 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 289 */       } else if (iSortID == 4) {
/* 290 */         for (int o = 1; o < rivals.size(); o++) {
/* 291 */           if ((Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).iRegimentsLimit < (Game.getCiv(((Integer)rivals.get(o)).intValue())).iRegimentsLimit) {
/* 292 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 296 */       } else if (iSortID == 5) {
/* 297 */         for (int o = 1; o < rivals.size(); o++) {
/* 298 */           if ((Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).iRegimentsLimit > (Game.getCiv(((Integer)rivals.get(o)).intValue())).iRegimentsLimit) {
/* 299 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 304 */       menuElements.add(new ButtonStatsRectIMG_Rank("" + (Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).iCivRankPosition, CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(((Integer)rivals.get(toAddID)).intValue()), buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.rankGold).getWidth()) {
/* 305 */             int id = 0;
/*     */             public void setCurrent(int nCurrent) {
/* 307 */               this.id = nCurrent;
/*     */             }
/*     */             
/*     */             protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 311 */               super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */               
/* 313 */               if (this.id == InGame_Civ_Compare.civLeft_Rank) {
/* 314 */                 oSB.setColor(Colors.COLOR_NOTIFICATION_OVER_GREEN);
/* 315 */                 Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 316 */                 oSB.setColor(Color.WHITE);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 322 */               if (InGame_Civ_Compare.civLeft_Rank > 0) {
/* 323 */                 if (InGame_Civ_Compare.civLeft == this.id) {
/* 324 */                   Game.menuManager.addToast_Error(Game.lang.get("Compare") + ": " + Game.getCiv(InGame_Civ_Compare.civLeft).getCivName() + " == " + Game.getCiv(this.id).getCivName());
/*     */                 } else {
/*     */                   
/* 327 */                   InGame_Civ_Compare.civRight_Rank = this.id;
/*     */                   
/* 329 */                   InGame_Civ_Compare.civLeft = InGame_Civ_Compare.civLeft_Rank;
/* 330 */                   InGame_Civ_Compare.civRight = InGame_Civ_Compare.civRight_Rank;
/*     */                   
/* 332 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/* 333 */                   Game.menuManager.rebuildInGame_Civ_Compare();
/*     */                 } 
/*     */               } else {
/*     */                 
/* 337 */                 InGame_Civ_Compare.civLeft_Rank = this.id;
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 343 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 344 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 346 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CompareCivilizations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 347 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.compare, CFG.PADDING, 0));
/* 348 */               nElements.add(new MenuElement_HoverElement(nData));
/* 349 */               nData.clear();
/*     */               
/* 351 */               if (InGame_Civ_Compare.civLeft_Rank > 0) {
/* 352 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", Game.getCiv(InGame_Civ_Compare.civLeft_Rank).getCivName(), InGame_Civ_Compare.civLeft_Rank, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 353 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 354 */                 nData.clear();
/*     */                 
/* 356 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 357 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 358 */                 nData.clear();
/*     */               } else {
/*     */                 
/* 361 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 362 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 363 */                 nData.clear();
/*     */                 
/* 365 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 366 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 367 */                 nData.clear();
/*     */               } 
/*     */               
/* 370 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 371 */               nElements.add(new MenuElement_HoverElement(nData));
/* 372 */               nData.clear();
/*     */               
/* 374 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationRank") + ": ", getText(), this.imageID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 375 */               nElements.add(new MenuElement_HoverElement(nData));
/* 376 */               nData.clear();
/*     */               
/* 378 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 381 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)rivals.get(toAddID)).intValue());
/* 382 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */       
/* 385 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_Religion("" + Game.getCiv(((Integer)rivals.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)rivals.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 388 */               InGame_Rivals.rivalCivID = getCurrent();
/* 389 */               InGame_Rivals.backToRivalsList = true;
/* 390 */               Game.menuManager.rebuildInGame_Rivals();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 395 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */ 
/*     */             
/*     */             public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 400 */               drawTextCiv(oSB, iTranslateX, iTranslateY, isActive);
/*     */             }
/*     */           });
/* 403 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 405 */       menuElements.add(new Text_StaticBG_ID_Special("" + CFG.getPrecision2((int)(Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).diplomacy.getRelation(Game.player.iCivID), 1), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)rivals.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 408 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 411 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */       
/* 414 */       float tDiff = ((Game.getCiv(((Integer)rivals.get(toAddID)).intValue())).iRegimentsLimit / (Game.getCiv(Game.player.iCivID)).iRegimentsLimit - 1.0F) * 100.0F;
/* 415 */       menuElements.add(new Text_StaticBG_ID_Special(((tDiff > 0.0F) ? "+" : "") + CFG.getPrecision2(tDiff, 1) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)rivals.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 418 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/*     */       
/* 422 */       buttonX = paddingLeft;
/* 423 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 425 */       rivals.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 429 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 431 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 433 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("ChooseYourRivals") + ": " + (Game.getCiv(Game.player.iCivID)).diplomacy.rivals.size() + " / " + GameValues.rivals.RIVALS_LIMIT + " [" + rivalsSize + "]", true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 436 */             return InGame_RivalsList.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 443 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 444 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 447 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 448 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 449 */     ImageManager.getImage(Images.outlinerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.outlinerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.outlinerOver).getHeight()));
/*     */     
/* 451 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 456 */     super.setVisible(visible);
/* 457 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_RivalsList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */