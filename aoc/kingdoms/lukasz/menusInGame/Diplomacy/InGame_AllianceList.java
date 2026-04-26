/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_AllianceList
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  49 */   public static long lTime = 0L;
/*     */   
/*  51 */   public static int iSortID = 6;
/*     */   
/*     */   public static final List<Integer> buildList(int civID, int limit) {
/*  54 */     List<Integer> civs = new ArrayList<>();
/*  55 */     List<Float> distance = new ArrayList<>();
/*     */ 
/*     */ 
/*     */     
/*  59 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  60 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && i != civID && !(Game.getCiv(civID)).diplomacy.haveAlliance(i) && Game.getCiv(i).getPuppetOfCivID() != civID && Game.getCiv(civID).getPuppetOfCivID() != i) {
/*  61 */         int tScore = DiplomacyManager.getAlliance_Score(civID, i);
/*     */         
/*  63 */         if (tScore > 0) {
/*  64 */           civs.add(Integer.valueOf(i));
/*  65 */           distance.add(Float.valueOf(Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID())));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  70 */     if (civs.size() <= limit) {
/*  71 */       return civs;
/*     */     }
/*     */     
/*  74 */     List<Integer> out = new ArrayList<>();
/*     */     
/*  76 */     while (out.size() <= limit) {
/*  77 */       int bestID = 0;
/*     */       
/*  79 */       for (int j = 1, iSize = civs.size(); j < iSize; j++) {
/*  80 */         if (((Float)distance.get(j)).floatValue() < ((Float)distance.get(bestID)).floatValue()) {
/*  81 */           bestID = j;
/*     */         }
/*     */       } 
/*     */       
/*  85 */       out.add(civs.get(bestID));
/*  86 */       civs.remove(bestID);
/*  87 */       distance.remove(bestID);
/*     */     } 
/*     */     
/*  90 */     return out;
/*     */   }
/*     */   
/*     */   public InGame_AllianceList() {
/*  94 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  96 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  97 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  99 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/* 101 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/* 103 */     int buttonY = 0;
/* 104 */     int buttonX = paddingLeft;
/*     */     
/* 106 */     List<Integer> allianceCivs = buildList(Game.player.iCivID, GameValues.rivals.NUM_OF_RIVALS_TO_CHOOSE_FROM);
/* 107 */     int allianceCivsSize = allianceCivs.size();
/*     */     
/* 109 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.4F);
/* 110 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/* 112 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 114 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 6), Game.lang.get("Ranking"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 120 */             if (InGame_AllianceList.iSortID == 6) {
/* 121 */               InGame_AllianceList.iSortID = 7;
/*     */             } else {
/* 123 */               InGame_AllianceList.iSortID = 6;
/*     */             } 
/*     */             
/* 126 */             Game.menuManager.rebuildInGame_AllianceList_SavePos();
/* 127 */             InGame_RivalsList.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 132 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 133 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 135 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 136 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 137 */             nElements.add(new MenuElement_HoverElement(nData));
/* 138 */             nData.clear();
/*     */             
/* 140 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 143 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 145 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 151 */             if (InGame_AllianceList.iSortID == 0) {
/* 152 */               InGame_AllianceList.iSortID = 1;
/*     */             } else {
/* 154 */               InGame_AllianceList.iSortID = 0;
/*     */             } 
/*     */             
/* 157 */             Game.menuManager.rebuildInGame_AllianceList_SavePos();
/* 158 */             InGame_RivalsList.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 163 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 164 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 166 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 167 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 168 */             nElements.add(new MenuElement_HoverElement(nData));
/* 169 */             nData.clear();
/*     */             
/* 171 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 174 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 176 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Opinion"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 182 */             if (InGame_AllianceList.iSortID == 2) {
/* 183 */               InGame_AllianceList.iSortID = 3;
/*     */             } else {
/* 185 */               InGame_AllianceList.iSortID = 2;
/*     */             } 
/*     */             
/* 188 */             Game.menuManager.rebuildInGame_AllianceList_SavePos();
/* 189 */             InGame_RivalsList.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 194 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 195 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 197 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 198 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Opinion"), Colors.HOVER_GOLD));
/* 199 */             nElements.add(new MenuElement_HoverElement(nData));
/* 200 */             nData.clear();
/*     */             
/* 202 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 205 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 207 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("RegimentsLimit"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 213 */             if (InGame_AllianceList.iSortID == 4) {
/* 214 */               InGame_AllianceList.iSortID = 5;
/*     */             } else {
/* 216 */               InGame_AllianceList.iSortID = 4;
/*     */             } 
/*     */             
/* 219 */             Game.menuManager.rebuildInGame_AllianceList_SavePos();
/* 220 */             InGame_RivalsList.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 225 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 226 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 228 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 229 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit"), Colors.HOVER_GOLD));
/* 230 */             nElements.add(new MenuElement_HoverElement(nData));
/* 231 */             nData.clear();
/*     */             
/* 233 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 237 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 239 */     buttonX = paddingLeft;
/*     */     
/* 241 */     r0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 3) * 0.4F);
/* 242 */     r1W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 3) * 0.2F);
/*     */     
/* 244 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT4 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 246 */     if (allianceCivs.isEmpty()) {
/* 247 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 248 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 250 */       if ((Game.getCiv(Game.player.iCivID)).diplomacy.alliance.size() >= DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID)) {
/* 251 */         menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.getCiv(Game.player.iCivID).getCivName() + ", " + Game.lang.get("MaxNumOfAlliances") + ": ", "" + 
/* 252 */               (Game.getCiv(Game.player.iCivID)).diplomacy.alliance.size() + " / " + DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID), Images.alliance, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*     */               
/* 254 */               ImageManager.getImage(Images.alliance).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL)
/*     */             {
/*     */               public Color getColorBonus() {
/* 257 */                 return Colors.getColorNegative(false, getIsHovered());
/*     */               }
/*     */             });
/* 260 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } else {
/*     */         
/* 263 */         menuElements.add(new Text_StaticBG(Game.lang.get("Tip") + ": " + Game.lang.get("ImproveRelations"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */             {
/*     */               protected Color getColor(boolean isActive) {
/* 266 */                 return Colors.HOVER_POSITIVE;
/*     */               }
/*     */             });
/* 269 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 273 */     while (allianceCivs.size() > 0) {
/* 274 */       int toAddID = 0;
/*     */       
/* 276 */       if (iSortID == 6) {
/* 277 */         for (int o = 1; o < allianceCivs.size(); o++) {
/* 278 */           if ((Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).iCivRankPosition > (Game.getCiv(((Integer)allianceCivs.get(o)).intValue())).iCivRankPosition) {
/* 279 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 283 */       } else if (iSortID == 7) {
/* 284 */         for (int o = 1; o < allianceCivs.size(); o++) {
/* 285 */           if ((Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).iCivRankPosition < (Game.getCiv(((Integer)allianceCivs.get(o)).intValue())).iCivRankPosition) {
/* 286 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 290 */       } else if (iSortID == 0) {
/* 291 */         for (int o = 1; o < allianceCivs.size(); o++) {
/* 292 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)allianceCivs.get(o)).intValue()).getCivName())) {
/* 293 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 297 */       } else if (iSortID == 1) {
/* 298 */         for (int o = 1; o < allianceCivs.size(); o++) {
/* 299 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)allianceCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue()).getCivName())) {
/* 300 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 304 */       } else if (iSortID == 2) {
/* 305 */         for (int o = 1; o < allianceCivs.size(); o++) {
/* 306 */           if ((Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).diplomacy.getRelation(Game.player.iCivID) < (Game.getCiv(((Integer)allianceCivs.get(o)).intValue())).diplomacy.getRelation(Game.player.iCivID)) {
/* 307 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 311 */       } else if (iSortID == 3) {
/* 312 */         for (int o = 1; o < allianceCivs.size(); o++) {
/* 313 */           if ((Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).diplomacy.getRelation(Game.player.iCivID) > (Game.getCiv(((Integer)allianceCivs.get(o)).intValue())).diplomacy.getRelation(Game.player.iCivID)) {
/* 314 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 318 */       } else if (iSortID == 4) {
/* 319 */         for (int o = 1; o < allianceCivs.size(); o++) {
/* 320 */           if ((Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).iRegimentsLimit < (Game.getCiv(((Integer)allianceCivs.get(o)).intValue())).iRegimentsLimit) {
/* 321 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 325 */       } else if (iSortID == 5) {
/* 326 */         for (int o = 1; o < allianceCivs.size(); o++) {
/* 327 */           if ((Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).iRegimentsLimit > (Game.getCiv(((Integer)allianceCivs.get(o)).intValue())).iRegimentsLimit) {
/* 328 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 333 */       menuElements.add(new ButtonStatsRectIMG_Rank("" + (Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).iCivRankPosition, CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(((Integer)allianceCivs.get(toAddID)).intValue()), buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.rankGold).getWidth()) {
/* 334 */             int id = 0;
/*     */             public void setCurrent(int nCurrent) {
/* 336 */               this.id = nCurrent;
/*     */             }
/*     */             
/*     */             protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 340 */               super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */               
/* 342 */               if (this.id == InGame_Civ_Compare.civLeft_Rank) {
/* 343 */                 oSB.setColor(Colors.COLOR_NOTIFICATION_OVER_GREEN);
/* 344 */                 Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 345 */                 oSB.setColor(Color.WHITE);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 351 */               if (InGame_Civ_Compare.civLeft_Rank > 0) {
/* 352 */                 if (InGame_Civ_Compare.civLeft == this.id) {
/* 353 */                   Game.menuManager.addToast_Error(Game.lang.get("Compare") + ": " + Game.getCiv(InGame_Civ_Compare.civLeft).getCivName() + " == " + Game.getCiv(this.id).getCivName());
/*     */                 } else {
/*     */                   
/* 356 */                   InGame_Civ_Compare.civRight_Rank = this.id;
/*     */                   
/* 358 */                   InGame_Civ_Compare.civLeft = InGame_Civ_Compare.civLeft_Rank;
/* 359 */                   InGame_Civ_Compare.civRight = InGame_Civ_Compare.civRight_Rank;
/*     */                   
/* 361 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/* 362 */                   Game.menuManager.rebuildInGame_Civ_Compare();
/*     */                 } 
/*     */               } else {
/*     */                 
/* 366 */                 InGame_Civ_Compare.civLeft_Rank = this.id;
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 372 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 373 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 375 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CompareCivilizations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 376 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.compare, CFG.PADDING, 0));
/* 377 */               nElements.add(new MenuElement_HoverElement(nData));
/* 378 */               nData.clear();
/*     */               
/* 380 */               if (InGame_Civ_Compare.civLeft_Rank > 0) {
/* 381 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", Game.getCiv(InGame_Civ_Compare.civLeft_Rank).getCivName(), InGame_Civ_Compare.civLeft_Rank, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 382 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 383 */                 nData.clear();
/*     */                 
/* 385 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 386 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 387 */                 nData.clear();
/*     */               } else {
/*     */                 
/* 390 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 391 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 392 */                 nData.clear();
/*     */                 
/* 394 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("Compare") + ": ", "--", 0, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 395 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 396 */                 nData.clear();
/*     */               } 
/*     */               
/* 399 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 400 */               nElements.add(new MenuElement_HoverElement(nData));
/* 401 */               nData.clear();
/*     */               
/* 403 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationRank") + ": ", getText(), this.imageID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 404 */               nElements.add(new MenuElement_HoverElement(nData));
/* 405 */               nData.clear();
/*     */               
/* 407 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 410 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)allianceCivs.get(toAddID)).intValue());
/* 411 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */       
/* 414 */       menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)allianceCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 417 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 18 && InGame_Alliance.iCivID == getCurrent()) {
/* 418 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/* 420 */                 Game.menuManager.rebuildInGame_Alliance(getCurrent());
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 426 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 429 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 431 */       menuElements.add(new Text_StaticBG_ID_Special("" + CFG.getPrecision2((int)(Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).diplomacy.getRelation(Game.player.iCivID), 1), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)allianceCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 434 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 437 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */       
/* 440 */       float tDiff = ((Game.getCiv(((Integer)allianceCivs.get(toAddID)).intValue())).iRegimentsLimit / (Game.getCiv(Game.player.iCivID)).iRegimentsLimit - 1.0F) * 100.0F;
/* 441 */       menuElements.add(new Text_StaticBG_ID_Special(((tDiff > 0.0F) ? "+" : "") + CFG.getPrecision2(tDiff, 1) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)allianceCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 444 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/*     */       
/* 448 */       buttonX = paddingLeft;
/* 449 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 451 */       allianceCivs.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 455 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 457 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 459 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("OfferAlliance") + " [" + allianceCivsSize + "]", true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 462 */             return InGame_AllianceList.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 469 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 470 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 473 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 474 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 475 */     ImageManager.getImage(Images.outlinerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.outlinerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.outlinerOver).getHeight()));
/*     */     
/* 477 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 482 */     super.setVisible(visible);
/* 483 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_AllianceList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */