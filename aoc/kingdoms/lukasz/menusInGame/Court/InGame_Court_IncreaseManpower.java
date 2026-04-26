/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_GrowthRate;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Manpower;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_IncreaseManpower
/*     */   extends Menu
/*     */ {
/*  40 */   public static int iSortID = 2;
/*     */   
/*  42 */   public static int CLICK_X_TIMES = 1;
/*     */   
/*     */   public InGame_Court_IncreaseManpower() {
/*  45 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  47 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  49 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  52 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  53 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  55 */     int buttonYPadding = CFG.PADDING * 2;
/*  56 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  57 */     int buttonY = CFG.PADDING;
/*     */     
/*  59 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  61 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*  62 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  64 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) * 0.6F);
/*  65 */     int c1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) * 0.2F);
/*     */     
/*  67 */     if (Game.settingsManager.COUNCIL_TIPS) {
/*  68 */       menuElements.add(new Text_Desc2_Special(Game.lang.get("TipForBestResultsIncreaseManpowerInProvincesWithHighestGrowthRateOfPopulation"), paddingLeft, buttonY, menuWidth - paddingLeft * 2) {
/*     */             protected Color getColor(boolean isActive) {
/*  70 */               return Colors.getColorButton(isActive, getIsHovered());
/*     */             }
/*     */           });
/*  73 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/*  76 */     buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  77 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("", Game_Calendar.IMG_MANPOWER, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.gold).getWidth(), 0)
/*     */         {
/*     */           public String getTextToDraw() {
/*  80 */             if (this.lastValue != InGame_Court_IncreaseManpower.CLICK_X_TIMES) {
/*  81 */               setText("" + Game.lang.get("PerformTheActionXTimes", InGame_Court_IncreaseManpower.CLICK_X_TIMES));
/*  82 */               this.lastValue = InGame_Court_IncreaseManpower.CLICK_X_TIMES;
/*     */             } 
/*     */             
/*  85 */             return this.sText;
/*     */           }
/*     */         });
/*  88 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  90 */     menuElements.add(new ButtonStatsRect("-", buttonX, buttonY, c1W, buttonH)
/*     */         {
/*     */           public void actionElement() {
/*  93 */             InGame_Court_IncreaseManpower.CLICK_X_TIMES--;
/*     */             
/*  95 */             if (InGame_Court_IncreaseManpower.CLICK_X_TIMES < 1) {
/*  96 */               InGame_Court_IncreaseManpower.CLICK_X_TIMES = 1;
/*     */             }
/*     */           }
/*     */         });
/* 100 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 102 */     menuElements.add(new ButtonStatsRect("+", buttonX, buttonY, c1W, buttonH)
/*     */         {
/*     */           public void actionElement() {
/* 105 */             InGame_Court_IncreaseManpower.CLICK_X_TIMES++;
/*     */             
/* 107 */             if (InGame_Court_IncreaseManpower.CLICK_X_TIMES > 9) {
/* 108 */               InGame_Court_IncreaseManpower.CLICK_X_TIMES = 9;
/*     */             }
/*     */           }
/*     */         });
/* 112 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 113 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 115 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 121 */             if (InGame_Court_IncreaseManpower.iSortID == 0) {
/* 122 */               InGame_Court_IncreaseManpower.iSortID = 1;
/*     */             } else {
/* 124 */               InGame_Court_IncreaseManpower.iSortID = 0;
/*     */             } 
/*     */             
/* 127 */             Game.menuManager.rebuildInGame_IncreaseManpower();
/* 128 */             Game.menuManager.setVisibleInGame_Court(true);
/* 129 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 134 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 135 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 137 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 138 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 139 */             nElements.add(new MenuElement_HoverElement(nData));
/* 140 */             nData.clear();
/*     */             
/* 142 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 145 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 146 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("GrowthRate"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 152 */             if (InGame_Court_IncreaseManpower.iSortID == 2) {
/* 153 */               InGame_Court_IncreaseManpower.iSortID = 3;
/*     */             } else {
/* 155 */               InGame_Court_IncreaseManpower.iSortID = 2;
/*     */             } 
/*     */             
/* 158 */             Game.menuManager.rebuildInGame_IncreaseManpower();
/* 159 */             Game.menuManager.setVisibleInGame_Court(true);
/* 160 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 165 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 166 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 168 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 169 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GrowthRate"), Colors.HOVER_GOLD));
/* 170 */             nElements.add(new MenuElement_HoverElement(nData));
/* 171 */             nData.clear();
/*     */             
/* 173 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 176 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 177 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Manpower"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 183 */             if (InGame_Court_IncreaseManpower.iSortID == 4) {
/* 184 */               InGame_Court_IncreaseManpower.iSortID = 5;
/*     */             } else {
/* 186 */               InGame_Court_IncreaseManpower.iSortID = 4;
/*     */             } 
/*     */             
/* 189 */             Game.menuManager.rebuildInGame_IncreaseManpower();
/* 190 */             Game.menuManager.setVisibleInGame_Court(true);
/* 191 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 196 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 197 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 199 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 200 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Manpower"), Colors.HOVER_GOLD));
/* 201 */             nElements.add(new MenuElement_HoverElement(nData));
/* 202 */             nData.clear();
/*     */             
/* 204 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 207 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 208 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Cost"), -1, buttonX, buttonY, r1W * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 214 */             if (InGame_Court_IncreaseManpower.iSortID == 6) {
/* 215 */               InGame_Court_IncreaseManpower.iSortID = 7;
/*     */             } else {
/* 217 */               InGame_Court_IncreaseManpower.iSortID = 6;
/*     */             } 
/*     */             
/* 220 */             Game.menuManager.rebuildInGame_IncreaseManpower();
/* 221 */             Game.menuManager.setVisibleInGame_Court(true);
/* 222 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 227 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 228 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 230 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 231 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost"), Colors.HOVER_GOLD));
/* 232 */             nElements.add(new MenuElement_HoverElement(nData));
/* 233 */             nData.clear();
/*     */             
/* 235 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 239 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 242 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.2F);
/* 243 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.2F);
/*     */ 
/*     */     
/* 246 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 248 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 249 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied()) {
/* 250 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 255 */     while (tProvinces.size() > 0) {
/* 256 */       int toAddID = 0;
/*     */       
/* 258 */       if (iSortID == 0) {
/* 259 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 260 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 261 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 265 */       } else if (iSortID == 1) {
/* 266 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 267 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 268 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 272 */       } else if (iSortID == 2) {
/* 273 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 274 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses()) {
/* 275 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 279 */       } else if (iSortID == 3) {
/* 280 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 281 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses()) {
/* 282 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 286 */       } else if (iSortID == 4) {
/* 287 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 288 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getManpower() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getManpower()) {
/* 289 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 293 */       } else if (iSortID == 5) {
/* 294 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 295 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getManpower() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getManpower()) {
/* 296 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 300 */       } else if (iSortID == 6) {
/* 301 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 302 */           if (Game.getIncreaseManpowerCost(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getIncreaseManpowerCost(((Integer)tProvinces.get(o)).intValue())) {
/* 303 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 307 */       } else if (iSortID == 7) {
/* 308 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 309 */           if (Game.getIncreaseManpowerCost(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getIncreaseManpowerCost(((Integer)tProvinces.get(o)).intValue())) {
/* 310 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 315 */       buttonX = paddingLeft;
/*     */       
/* 317 */       menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 320 */               if (Game.iActiveProvince == getCurrent()) {
/* 321 */                 Game.menuManager.hideCourtCiv();
/* 322 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 324 */                 Game.setActiveProvinceID(getCurrent());
/* 325 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 326 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 329 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 331 */                 Game.setActiveProvinceID(getCurrent());
/* 332 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 338 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 341 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 343 */       menuElements.add(new Text_StaticBG_GrowthRate("" + CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 344 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 346 */       menuElements.add(new Text_StaticBG_Manpower("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getManpower(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 349 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 350 */                 boolean out = false;
/*     */                 
/* 352 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 353 */                   for (int i = 0; i < 5; i++) {
/* 354 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(getCurrent())) {
/* 355 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                       break;
/*     */                     } 
/* 358 */                     if (!Game.getProvince(getCurrent()).addIncreaseManpowerInProvince()) {
/* 359 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 363 */                     ProvinceDraw.addProvinceDot_Manpower(getCurrent());
/* 364 */                     out = true;
/*     */                   }
/*     */                 
/*     */                 } else {
/*     */                   
/* 369 */                   for (int u = 0; u < InGame_Court_IncreaseManpower.CLICK_X_TIMES; u++) {
/* 370 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(getCurrent())) {
/* 371 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                       break;
/*     */                     } 
/* 374 */                     if (!Game.getProvince(getCurrent()).addIncreaseManpowerInProvince()) {
/* 375 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 379 */                     ProvinceDraw.addProvinceDot_Manpower(getCurrent());
/* 380 */                     out = true;
/*     */                   } 
/*     */                 } 
/*     */ 
/*     */                 
/* 385 */                 if (out) {
/* 386 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_IncreaseManpower.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_IncreaseManpower.this.getMenuPosY(), getWidth(), getHeight()));
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 393 */               this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(getCurrent(), false, true);
/*     */             }
/*     */           });
/* 396 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 398 */       menuElements.add(new ButtonStatsRectIMG_Active_Value("" + Game.getIncreaseManpowerCostLegacy(((Integer)tProvinces.get(toAddID)).intValue()), Images.legacy, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 401 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 402 */                 boolean out = false;
/*     */                 
/* 404 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 405 */                   for (int i = 0; i < 5; i++) {
/* 406 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(getCurrent())) {
/* 407 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                       break;
/*     */                     } 
/* 410 */                     if (!Game.getProvince(getCurrent()).addIncreaseManpowerInProvince()) {
/* 411 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 415 */                     ProvinceDraw.addProvinceDot_Manpower(getCurrent());
/* 416 */                     out = true;
/*     */                   }
/*     */                 
/*     */                 } else {
/*     */                   
/* 421 */                   for (int u = 0; u < InGame_Court_IncreaseManpower.CLICK_X_TIMES; u++) {
/* 422 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(getCurrent())) {
/* 423 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                       break;
/*     */                     } 
/* 426 */                     if (!Game.getProvince(getCurrent()).addIncreaseManpowerInProvince()) {
/* 427 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 431 */                     ProvinceDraw.addProvinceDot_Manpower(getCurrent());
/* 432 */                     out = true;
/*     */                   } 
/*     */                 } 
/*     */ 
/*     */                 
/* 437 */                 if (out) {
/* 438 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_IncreaseManpower.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_IncreaseManpower.this.getMenuPosY(), getWidth(), getHeight()));
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 445 */               this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(getCurrent(), false, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 450 */               if (this.lastValue != Game.getIncreaseManpowerCostLegacy(this.id) * InGame_Court_IncreaseManpower.CLICK_X_TIMES) {
/* 451 */                 setText("" + CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(this.id) * InGame_Court_IncreaseManpower.CLICK_X_TIMES, 10));
/* 452 */                 this.lastValue = Game.getIncreaseManpowerCostLegacy(this.id) * InGame_Court_IncreaseManpower.CLICK_X_TIMES;
/*     */               } 
/*     */               
/* 455 */               return this.sText;
/*     */             }
/*     */           });
/* 458 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 460 */       menuElements.add(new ButtonStatsRectIMG_Active_Value("" + Game.getIncreaseManpowerCost(((Integer)tProvinces.get(toAddID)).intValue()), Images.gold, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 463 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 464 */                 boolean out = false;
/*     */                 
/* 466 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 467 */                   for (int i = 0; i < 5; i++) {
/* 468 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(getCurrent())) {
/* 469 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                       break;
/*     */                     } 
/* 472 */                     if (!Game.getProvince(getCurrent()).addIncreaseManpowerInProvince()) {
/* 473 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 477 */                     ProvinceDraw.addProvinceDot_Manpower(getCurrent());
/* 478 */                     out = true;
/*     */                   }
/*     */                 
/*     */                 } else {
/*     */                   
/* 483 */                   for (int u = 0; u < InGame_Court_IncreaseManpower.CLICK_X_TIMES; u++) {
/* 484 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(getCurrent())) {
/* 485 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                       break;
/*     */                     } 
/* 488 */                     if (!Game.getProvince(getCurrent()).addIncreaseManpowerInProvince()) {
/* 489 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 493 */                     ProvinceDraw.addProvinceDot_Manpower(getCurrent());
/* 494 */                     out = true;
/*     */                   } 
/*     */                 } 
/*     */ 
/*     */                 
/* 499 */                 if (out) {
/* 500 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_IncreaseManpower.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_IncreaseManpower.this.getMenuPosY(), getWidth(), getHeight()));
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 507 */               this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(getCurrent(), false, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 512 */               if (this.lastValue != Game.getIncreaseManpowerCost(this.id) * InGame_Court_IncreaseManpower.CLICK_X_TIMES) {
/* 513 */                 setText("" + CFG.getPrecision2(Game.getIncreaseManpowerCost(this.id) * InGame_Court_IncreaseManpower.CLICK_X_TIMES, 10));
/* 514 */                 this.lastValue = Game.getIncreaseManpowerCost(this.id) * InGame_Court_IncreaseManpower.CLICK_X_TIMES;
/*     */               } 
/*     */               
/* 517 */               return this.sText;
/*     */             }
/*     */           });
/* 520 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 522 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */     
/* 525 */     menuY += InGame_CourtOptions.menuH;
/* 526 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 528 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 530 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 532 */     this.drawScrollPositionAlways = false;
/*     */     
/* 534 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("IncreaseManpower"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 539 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 540 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 543 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 544 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 545 */     ImageManager.getImage(Images.civOptionsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civOptionsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civOptionsOver).getHeight()));
/*     */     
/* 547 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 552 */     super.setVisible(visible);
/* 553 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 554 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 559 */     super.onHovered();
/* 560 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_IncreaseManpower.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */