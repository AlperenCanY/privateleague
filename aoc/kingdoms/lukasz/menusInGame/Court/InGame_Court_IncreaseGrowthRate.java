/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Population;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_IncreaseGrowthRate
/*     */   extends Menu
/*     */ {
/*  39 */   public static int iSortID = 0;
/*     */   
/*  41 */   public static int CLICK_X_TIMES = 1;
/*     */   
/*     */   public InGame_Court_IncreaseGrowthRate() {
/*  44 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  46 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  48 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  51 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  52 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  54 */     int buttonYPadding = CFG.PADDING * 2;
/*  55 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  56 */     int buttonY = CFG.PADDING;
/*     */     
/*  58 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  60 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/*  61 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  63 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) * 0.6F);
/*  64 */     int c1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) * 0.2F);
/*     */     
/*  66 */     if (Game.settingsManager.COUNCIL_TIPS) {
/*  67 */       menuElements.add(new Text_Desc2_Special(Game.lang.get("GrowthRate0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2) {
/*     */             protected Color getColor(boolean isActive) {
/*  69 */               return Colors.getColorButton(isActive, getIsHovered());
/*     */             }
/*     */           });
/*  72 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/*  75 */     buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  76 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("", Images.populationGrowth, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.gold).getWidth(), 0)
/*     */         {
/*     */           public String getTextToDraw() {
/*  79 */             if (this.lastValue != InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES) {
/*  80 */               setText("" + Game.lang.get("PerformTheActionXTimes", InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES));
/*  81 */               this.lastValue = InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES;
/*     */             } 
/*     */             
/*  84 */             return this.sText;
/*     */           }
/*     */         });
/*  87 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  89 */     menuElements.add(new ButtonStatsRect("-", buttonX, buttonY, c1W, buttonH)
/*     */         {
/*     */           public void actionElement() {
/*  92 */             InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES--;
/*     */             
/*  94 */             if (InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES < 1) {
/*  95 */               InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES = 1;
/*     */             }
/*     */           }
/*     */         });
/*  99 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 101 */     menuElements.add(new ButtonStatsRect("+", buttonX, buttonY, c1W, buttonH)
/*     */         {
/*     */           public void actionElement() {
/* 104 */             InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES++;
/*     */             
/* 106 */             if (InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES > 9) {
/* 107 */               InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES = 9;
/*     */             }
/*     */           }
/*     */         });
/* 111 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 112 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 114 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 120 */             if (InGame_Court_IncreaseGrowthRate.iSortID == 0) {
/* 121 */               InGame_Court_IncreaseGrowthRate.iSortID = 1;
/*     */             } else {
/* 123 */               InGame_Court_IncreaseGrowthRate.iSortID = 0;
/*     */             } 
/*     */             
/* 126 */             Game.menuManager.rebuildInGame_IncreaseGrowthRate();
/* 127 */             Game.menuManager.setVisibleInGame_Court(true);
/* 128 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 133 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 134 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 136 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 137 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 138 */             nElements.add(new MenuElement_HoverElement(nData));
/* 139 */             nData.clear();
/*     */             
/* 141 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 144 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 145 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 151 */             if (InGame_Court_IncreaseGrowthRate.iSortID == 2) {
/* 152 */               InGame_Court_IncreaseGrowthRate.iSortID = 3;
/*     */             } else {
/* 154 */               InGame_Court_IncreaseGrowthRate.iSortID = 2;
/*     */             } 
/*     */             
/* 157 */             Game.menuManager.rebuildInGame_IncreaseGrowthRate();
/* 158 */             Game.menuManager.setVisibleInGame_Court(true);
/* 159 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 164 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 165 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 167 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 168 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 169 */             nElements.add(new MenuElement_HoverElement(nData));
/* 170 */             nData.clear();
/*     */             
/* 172 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 175 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 176 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("GrowthRate"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 182 */             if (InGame_Court_IncreaseGrowthRate.iSortID == 4) {
/* 183 */               InGame_Court_IncreaseGrowthRate.iSortID = 5;
/*     */             } else {
/* 185 */               InGame_Court_IncreaseGrowthRate.iSortID = 4;
/*     */             } 
/*     */             
/* 188 */             Game.menuManager.rebuildInGame_IncreaseGrowthRate();
/* 189 */             Game.menuManager.setVisibleInGame_Court(true);
/* 190 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 195 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 196 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 198 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 199 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GrowthRate"), Colors.HOVER_GOLD));
/* 200 */             nElements.add(new MenuElement_HoverElement(nData));
/* 201 */             nData.clear();
/*     */             
/* 203 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 206 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 207 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Cost"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 213 */             if (InGame_Court_IncreaseGrowthRate.iSortID == 6) {
/* 214 */               InGame_Court_IncreaseGrowthRate.iSortID = 7;
/*     */             } else {
/* 216 */               InGame_Court_IncreaseGrowthRate.iSortID = 6;
/*     */             } 
/*     */             
/* 219 */             Game.menuManager.rebuildInGame_IncreaseGrowthRate();
/* 220 */             Game.menuManager.setVisibleInGame_Court(true);
/* 221 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 226 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 227 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 229 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 230 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost"), Colors.HOVER_GOLD));
/* 231 */             nElements.add(new MenuElement_HoverElement(nData));
/* 232 */             nData.clear();
/*     */             
/* 234 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 238 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 241 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 242 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */ 
/*     */     
/* 245 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 247 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 248 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied()) {
/* 249 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 254 */     while (tProvinces.size() > 0) {
/* 255 */       int toAddID = 0;
/*     */       
/* 257 */       if (iSortID == 0) {
/* 258 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 259 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 260 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 264 */       } else if (iSortID == 1) {
/* 265 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 266 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 267 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 271 */       } else if (iSortID == 2) {
/* 272 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 273 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal()) {
/* 274 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 278 */       } else if (iSortID == 3) {
/* 279 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 280 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal()) {
/* 281 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 285 */       } else if (iSortID == 4) {
/* 286 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 287 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses()) {
/* 288 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 292 */       } else if (iSortID == 5) {
/* 293 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 294 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getGrowthRateWithBonuses()) {
/* 295 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 299 */       } else if (iSortID == 6) {
/* 300 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 301 */           if (Game.getIncreaseGrowthRateCost(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getIncreaseGrowthRateCost(((Integer)tProvinces.get(o)).intValue())) {
/* 302 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 306 */       } else if (iSortID == 7) {
/* 307 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 308 */           if (Game.getIncreaseGrowthRateCost(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getIncreaseGrowthRateCost(((Integer)tProvinces.get(o)).intValue())) {
/* 309 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 314 */       buttonX = paddingLeft;
/*     */       
/* 316 */       menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 319 */               if (Game.iActiveProvince == getCurrent()) {
/* 320 */                 Game.menuManager.hideCourtCiv();
/* 321 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 323 */                 Game.setActiveProvinceID(getCurrent());
/* 324 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 325 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 328 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 330 */                 Game.setActiveProvinceID(getCurrent());
/* 331 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 337 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 340 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 342 */       menuElements.add(new Text_StaticBG_Population("" + CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 345 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 348 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 350 */       menuElements.add(new Text_StaticBG_GrowthRate("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getGrowthRateWithBonuses(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 353 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 354 */                 boolean out = false;
/*     */                 
/* 356 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 357 */                   for (int i = 0; i < 5; i++) {
/* 358 */                     if (!Game.getProvince(getCurrent()).addIncreaseGrowthRateInProvince()) {
/* 359 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 363 */                     ProvinceDraw.addProvinceDot_GrowthRate(getCurrent());
/* 364 */                     out = true;
/*     */                   }
/*     */                 
/*     */                 } else {
/*     */                   
/* 369 */                   for (int u = 0; u < InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES; u++) {
/* 370 */                     if (!Game.getProvince(getCurrent()).addIncreaseGrowthRateInProvince()) {
/* 371 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 375 */                     ProvinceDraw.addProvinceDot_GrowthRate(getCurrent());
/* 376 */                     out = true;
/*     */                   } 
/*     */                 } 
/*     */ 
/*     */                 
/* 381 */                 if (out) {
/* 382 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_IncreaseGrowthRate.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_IncreaseGrowthRate.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 385 */                           return Colors.COLOR_POPULATION;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 394 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(getCurrent(), false, true);
/*     */             }
/*     */           });
/* 397 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 399 */       menuElements.add(new ButtonStatsRectIMG_Active_Value("" + Game.getIncreaseGrowthRateCost(((Integer)tProvinces.get(toAddID)).intValue()), Images.gold, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 402 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 403 */                 boolean out = false;
/*     */                 
/* 405 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 406 */                   for (int i = 0; i < 5; i++) {
/* 407 */                     if (!Game.getProvince(getCurrent()).addIncreaseGrowthRateInProvince()) {
/* 408 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 412 */                     ProvinceDraw.addProvinceDot_GrowthRate(getCurrent());
/* 413 */                     out = true;
/*     */                   }
/*     */                 
/*     */                 } else {
/*     */                   
/* 418 */                   for (int u = 0; u < InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES; u++) {
/* 419 */                     if (!Game.getProvince(getCurrent()).addIncreaseGrowthRateInProvince()) {
/* 420 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 424 */                     ProvinceDraw.addProvinceDot_GrowthRate(getCurrent());
/* 425 */                     out = true;
/*     */                   } 
/*     */                 } 
/*     */ 
/*     */                 
/* 430 */                 if (out) {
/* 431 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_IncreaseGrowthRate.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_IncreaseGrowthRate.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 434 */                           return Colors.COLOR_POPULATION;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 443 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(getCurrent(), false, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 448 */               if (this.lastValue != Game.getIncreaseGrowthRateCost(this.id) * InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES) {
/* 449 */                 setText("" + (Game.getIncreaseGrowthRateCost(this.id) * InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES));
/* 450 */                 this.lastValue = Game.getIncreaseGrowthRateCost(this.id) * InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES;
/*     */               } 
/*     */               
/* 453 */               return this.sText;
/*     */             }
/*     */           });
/* 456 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 458 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */     
/* 461 */     menuY += InGame_CourtOptions.menuH;
/* 462 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 464 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 466 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 468 */     this.drawScrollPositionAlways = false;
/*     */     
/* 470 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("IncreasePopulationGrowthRate"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 475 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 476 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 479 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 480 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 481 */     ImageManager.getImage(Images.civOptionsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civOptionsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civOptionsOver).getHeight()));
/*     */     
/* 483 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 488 */     super.setVisible(visible);
/* 489 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 490 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 495 */     super.onHovered();
/* 496 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_IncreaseGrowthRate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */