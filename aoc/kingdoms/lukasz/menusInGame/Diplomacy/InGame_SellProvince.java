/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Formable;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_SellProvince
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  48 */   public static long lTime = 0L;
/*     */   
/*  50 */   public static int sellToCivID = 0;
/*     */   
/*     */   public InGame_SellProvince(int nSellToCivID) {
/*  53 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  55 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  56 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  58 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  60 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  61 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  63 */     int buttonYPadding = CFG.PADDING * 2;
/*  64 */     int buttonY = CFG.PADDING;
/*  65 */     int buttonX = paddingLeft;
/*     */     
/*  67 */     sellToCivID = nSellToCivID;
/*     */     
/*  69 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*     */ 
/*     */     
/*  72 */     buttonY += CFG.PADDING;
/*  73 */     buttonX = paddingLeft2;
/*     */     
/*  75 */     menuElements.add(new ButtonFlag(sellToCivID, buttonX, buttonY, true)
/*     */         {
/*     */           public void actionElement() {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/*  83 */             return InGame_SellProvince.sellToCivID;
/*     */           }
/*     */         });
/*     */     
/*  87 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  89 */     int bHeight = (ButtonFlag_Formable.getButtonHeight() - CFG.PADDING) / 2;
/*     */ 
/*     */     
/*  92 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.getCiv(sellToCivID).getCivName(), buttonX, buttonY, menuWidth - buttonX - paddingLeft2, bHeight)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */ 
/*     */ 
/*     */     
/*  99 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 100 */           .get("Provinces") + ": ", "" + 
/* 101 */           Game.getCiv(sellToCivID).getNumOfProvinces(), Images.provinces, buttonX, buttonY + bHeight + CFG.PADDING, menuWidth - buttonX - paddingLeft2, bHeight, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 106 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public String getText2() {
/* 111 */             return "" + Game.getCiv(InGame_SellProvince.sellToCivID).getNumOfProvinces();
/*     */           }
/*     */         });
/*     */     
/* 115 */     buttonX = paddingLeft;
/* 116 */     buttonY += ButtonFlag_Formable.getButtonHeight() + CFG.PADDING;
/*     */     
/* 118 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2, menuWidth - paddingLeft * 2, ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2));
/*     */     
/* 120 */     buttonY += CFG.PADDING;
/*     */     
/* 122 */     menuElements.add(new ButtonGame(Game.lang.get("Close"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 125 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             
/* 127 */             Game.menuManager.rebuildInGame_Civ(true);
/*     */           }
/*     */         });
/* 130 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 132 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("SellProvinces") + ": " + Game.lang.get("ChooseAProvince"), Images.provinces, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, maxIconW, 0, true)
/*     */         {
/*     */           public void actionElement() {
/* 135 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
/* 136 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             } else {
/*     */               
/* 139 */               Game.gameActiveProvince.resetLastActiveProvince();
/* 140 */               Game.setActiveProvinceID(-1);
/* 141 */               Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */               
/* 143 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_SELL_PROVINCES);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 149 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
/* 150 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 153 */             return super.getColor(isActive);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 158 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 159 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 161 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SellProvinces") + ": " + Game.lang.get("ChooseAProvince"), Colors.HOVER_GOLD));
/* 162 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 163 */             nElements.add(new MenuElement_HoverElement(nData));
/* 164 */             nData.clear();
/*     */             
/* 166 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 169 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 171 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 173 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 174 */       if (Game.getCiv(Game.player.iCivID).getProvinceID(i) != Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) {
/* 175 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */     
/* 179 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/* 180 */     int r0W2 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.75F);
/*     */     
/* 182 */     int buttonHProvinces = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 184 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Provinces"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 185 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 187 */     if (!tProvinces.isEmpty()) {
/* 188 */       while (tProvinces.size() > 0) {
/* 189 */         int toAddID = 0;
/*     */         
/* 191 */         for (int o = 1, oSize = tProvinces.size(); o < oSize; o++) {
/* 192 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 193 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */         
/* 197 */         menuElements.add(new Text_StaticBG_ID_Flag(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonHProvinces, ((Integer)tProvinces.get(toAddID)).intValue(), false)
/*     */             {
/*     */               boolean confirm = false;
/*     */               
/*     */               public void actionElement() {
/* 202 */                 if (this.confirm) {
/* 203 */                   if (InGame_SellProvince.getSellProvince(getCurrent())) {
/* 204 */                     InGame_Info.iCivID = Game.player.iCivID;
/* 205 */                     InGame_Info.iCivID2 = InGame_SellProvince.sellToCivID;
/*     */                     
/* 207 */                     Game.menuManager.rebuildInGame_Info(Game.lang.get("ProvinceSold"), Game.getProvince(getCurrent()).getProvinceName());
/* 208 */                     InGame_Info.imgID = Images.infoCrown;
/*     */                     
/* 210 */                     Game.menuManager.rebuildInGame_SellProvince(InGame_SellProvince.sellToCivID);
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 215 */                   this.confirm = true;
/* 216 */                   setText(Game.lang.get("Confirm") + ": " + getText());
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElementPPM() {
/* 222 */                 this.confirm = false;
/* 223 */                 setText(Game.getProvince(getCurrent()).getProvinceName());
/* 224 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */               }
/*     */ 
/*     */               
/*     */               public int getFlagID() {
/* 229 */                 if ((Game.getProvince(getCurrent())).peaceTreatyIsTaken) {
/* 230 */                   return Game.player.iCivID;
/*     */                 }
/*     */                 
/* 233 */                 return super.getFlagID();
/*     */               }
/*     */ 
/*     */               
/*     */               protected Color getColor(boolean isActive) {
/* 238 */                 if (this.confirm && 
/* 239 */                   Game.getProvince(getCurrent()).getCivID() != InGame_SellProvince.sellToCivID) {
/* 240 */                   return Colors.getColorNegative(isActive, getIsHovered());
/*     */                 }
/*     */ 
/*     */                 
/* 244 */                 return super.getColor(isActive);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 249 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 250 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 252 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SellProvince") + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 253 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(getCurrent()).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 254 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 255 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 256 */                 nData.clear();
/*     */                 
/* 258 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 259 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 260 */                 nData.clear();
/*     */                 
/* 262 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 263 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 264 */                 nData.clear();
/*     */                 
/* 266 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 267 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 268 */                 nData.clear();
/*     */                 
/* 270 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", CFG.getPrecision2(InGame_SellProvince.getSellProvince_Gold(getCurrent()), 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 271 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 272 */                 nData.clear();
/*     */                 
/* 274 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 277 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 279 */         menuElements.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2(getSellProvince_Gold(((Integer)tProvinces.get(toAddID)).intValue()), 100), Images.gold, buttonX, buttonY, r1W, buttonHProvinces, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {}
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 287 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 288 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 290 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(getCurrent()).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 291 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 292 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 293 */                 nData.clear();
/*     */                 
/* 295 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 296 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 297 */                 nData.clear();
/*     */                 
/* 299 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 300 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 301 */                 nData.clear();
/*     */                 
/* 303 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 304 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 305 */                 nData.clear();
/*     */                 
/* 307 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", CFG.getPrecision2(InGame_SellProvince.getSellProvince_Gold(getCurrent()), 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 308 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 309 */                 nData.clear();
/*     */                 
/* 311 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */         
/* 315 */         buttonX = paddingLeft;
/* 316 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 318 */         tProvinces.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 322 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4));
/* 323 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 326 */     for (int j = menuElements.size() - 1; j >= 0; j--) {
/* 327 */       buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING);
/*     */     }
/*     */     
/* 330 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 332 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 334 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("SellProvince"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 337 */             return InGame_SellProvince.lTime;
/*     */           }
/*     */         }, menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 344 */     DiplomacyManager.updateInAnimation();
/* 345 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 346 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 349 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 350 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 351 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 357 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 362 */     super.setVisible(visible);
/* 363 */     lTime = CFG.currentTimeMillis;
/* 364 */     DiplomacyManager.updateAnimationTime();
/*     */     
/* 366 */     if (!visible && 
/* 367 */       Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
/* 368 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 375 */     super.actionCloseMenu();
/*     */     
/* 377 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
/* 378 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean getSellProvince(int provinceID) {
/* 383 */     if (sellToCivID <= 0 || sellToCivID == Game.player.iCivID) {
/* 384 */       return false;
/*     */     }
/*     */     
/* 387 */     if (Game.player.iCivID == Game.getProvince(provinceID).getCivID()) {
/* 388 */       if (provinceID == Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) {
/* 389 */         Game.menuManager.addToast_Error(Game.lang.get("CapitalCity"), Images.capital);
/* 390 */         return false;
/*     */       }
/*     */       
/* 393 */       float sellGold = getSellProvince_Gold(provinceID);
/* 394 */       if (Game.getCiv(sellToCivID).fGold < sellGold) {
/* 395 */         Game.menuManager.addToast_Error(Game.lang.get("InsufficientGold") + ": " + CFG.getPrecision2(sellGold, 100), Images.gold);
/* 396 */         return false;
/*     */       }
/*     */       
/* 399 */       boolean zeroProvinces = (Game.getCiv(sellToCivID).getNumOfProvinces() == 0);
/* 400 */       Game.getCiv(sellToCivID).fGold -= sellGold;
/*     */       
/* 402 */       Game.getProvince(provinceID).setCivID(sellToCivID);
/*     */       
/*     */       try {
/* 405 */         if (zeroProvinces || Game.getCiv(sellToCivID).getCapitalProvinceID() == provinceID || Game.getCiv(sellToCivID).getCapitalProvinceID() < 0 || Game.getProvince(Game.getCiv(sellToCivID).getCapitalProvinceID()).getCivID() != sellToCivID) {
/* 406 */           Game.getCiv(sellToCivID).moveCapital_ToLargestProvince();
/*     */         }
/* 408 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/* 412 */       (Game.getCiv(Game.player.iCivID)).fGold += sellGold;
/*     */       
/* 414 */       Game.player.fog.updateFogOfWar(provinceID);
/*     */       
/* 416 */       return true;
/*     */     }
/*     */     
/* 420 */     return false;
/*     */   }
/*     */   
/*     */   public static float getSellProvince_Gold(int provinceID) {
/* 407 */     return (Game.getProvince(provinceID)).fProvinceValue * GameValues.diplomacy.SELL_PROVINCE_GOLD_PER_PROVINCE_VALUE;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_SellProvince.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
