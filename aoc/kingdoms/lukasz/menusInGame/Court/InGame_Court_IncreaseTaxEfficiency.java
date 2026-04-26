/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageFull;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Population;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_TaxEfficiency;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_IncreaseTaxEfficiency
/*     */   extends Menu
/*     */ {
/*  50 */   public static int iSortID = 0;
/*     */   
/*  52 */   public static int CLICK_X_TIMES = 1;
/*     */   
/*     */   public InGame_Court_IncreaseTaxEfficiency() {
/*  55 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  57 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  59 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  62 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  63 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  65 */     int buttonYPadding = CFG.PADDING * 2;
/*  66 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  67 */     int buttonY = CFG.PADDING;
/*     */     
/*  69 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  71 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*  72 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  74 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) * 0.6F);
/*  75 */     int c1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) * 0.2F);
/*     */     
/*  77 */     buttonX = paddingLeft;
/*     */     
/*  79 */     if (Game.settingsManager.COUNCIL_TIPS) {
/*  80 */       menuElements.add(new Text_Desc2_Special(Game.lang.get("TaxEfficiency0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2) {
/*     */             protected Color getColor(boolean isActive) {
/*  82 */               return Colors.getColorButton(isActive, getIsHovered());
/*     */             }
/*     */           });
/*  85 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/*  88 */     buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  89 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("", Images.tax, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.gold).getWidth(), 0)
/*     */         {
/*     */           public String getTextToDraw() {
/*  92 */             if (this.lastValue != InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES) {
/*  93 */               setText("" + Game.lang.get("PerformTheActionXTimes", InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES));
/*  94 */               this.lastValue = InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES;
/*     */             } 
/*     */             
/*  97 */             return this.sText;
/*     */           }
/*     */         });
/* 100 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 102 */     menuElements.add(new ButtonStatsRect("-", buttonX, buttonY, c1W, buttonH)
/*     */         {
/*     */           public void actionElement() {
/* 105 */             InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES--;
/*     */             
/* 107 */             if (InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES < 1) {
/* 108 */               InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES = 1;
/*     */             }
/*     */           }
/*     */         });
/* 112 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 114 */     menuElements.add(new ButtonStatsRect("+", buttonX, buttonY, c1W, buttonH)
/*     */         {
/*     */           public void actionElement() {
/* 117 */             InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES++;
/*     */             
/* 119 */             if (InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES > 9) {
/* 120 */               InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES = 9;
/*     */             }
/*     */           }
/*     */         });
/* 124 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 125 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 127 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 133 */             if (InGame_Court_IncreaseTaxEfficiency.iSortID == 0) {
/* 134 */               InGame_Court_IncreaseTaxEfficiency.iSortID = 1;
/*     */             } else {
/* 136 */               InGame_Court_IncreaseTaxEfficiency.iSortID = 0;
/*     */             } 
/*     */             
/* 139 */             Game.menuManager.rebuildInGame_IncreaseTaxEfficiency();
/* 140 */             Game.menuManager.setVisibleInGame_Court(true);
/* 141 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 146 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 147 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 149 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 150 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 151 */             nElements.add(new MenuElement_HoverElement(nData));
/* 152 */             nData.clear();
/*     */             
/* 154 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 157 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 158 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 164 */             if (InGame_Court_IncreaseTaxEfficiency.iSortID == 2) {
/* 165 */               InGame_Court_IncreaseTaxEfficiency.iSortID = 3;
/*     */             } else {
/* 167 */               InGame_Court_IncreaseTaxEfficiency.iSortID = 2;
/*     */             } 
/*     */             
/* 170 */             Game.menuManager.rebuildInGame_IncreaseTaxEfficiency();
/* 171 */             Game.menuManager.setVisibleInGame_Court(true);
/* 172 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 177 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 178 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 180 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 181 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 182 */             nElements.add(new MenuElement_HoverElement(nData));
/* 183 */             nData.clear();
/*     */             
/* 185 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 188 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 189 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("TaxEfficiency"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 195 */             if (InGame_Court_IncreaseTaxEfficiency.iSortID == 4) {
/* 196 */               InGame_Court_IncreaseTaxEfficiency.iSortID = 5;
/*     */             } else {
/* 198 */               InGame_Court_IncreaseTaxEfficiency.iSortID = 4;
/*     */             } 
/*     */             
/* 201 */             Game.menuManager.rebuildInGame_IncreaseTaxEfficiency();
/* 202 */             Game.menuManager.setVisibleInGame_Court(true);
/* 203 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 208 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 209 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 211 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 212 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("TaxEfficiency"), Colors.HOVER_GOLD));
/* 213 */             nElements.add(new MenuElement_HoverElement(nData));
/* 214 */             nData.clear();
/*     */             
/* 216 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 220 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 221 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Cost"), -1, buttonX, buttonY, r1W * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 227 */             if (InGame_Court_IncreaseTaxEfficiency.iSortID == 6) {
/* 228 */               InGame_Court_IncreaseTaxEfficiency.iSortID = 7;
/*     */             } else {
/* 230 */               InGame_Court_IncreaseTaxEfficiency.iSortID = 6;
/*     */             } 
/*     */             
/* 233 */             Game.menuManager.rebuildInGame_IncreaseTaxEfficiency();
/* 234 */             Game.menuManager.setVisibleInGame_Court(true);
/* 235 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 240 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 241 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 243 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 244 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost"), Colors.HOVER_GOLD));
/* 245 */             nElements.add(new MenuElement_HoverElement(nData));
/* 246 */             nData.clear();
/*     */             
/* 248 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 252 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 255 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.2F);
/* 256 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.2F);
/*     */ 
/*     */     
/* 259 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 261 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 262 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied()) {
/* 263 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 268 */     while (tProvinces.size() > 0) {
/* 269 */       int toAddID = 0;
/*     */       
/* 271 */       if (iSortID == 0) {
/* 272 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 273 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 274 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 278 */       } else if (iSortID == 1) {
/* 279 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 280 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 281 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 285 */       } else if (iSortID == 2) {
/* 286 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 287 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 288 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 292 */       } else if (iSortID == 3) {
/* 293 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 294 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 295 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 299 */       } else if (iSortID == 4) {
/* 300 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 301 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getTaxEfficiencyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses()) {
/* 302 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 306 */       } else if (iSortID == 5) {
/* 307 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 308 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getTaxEfficiencyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses()) {
/* 309 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 313 */       } else if (iSortID == 6) {
/* 314 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 315 */           if (Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(o)).intValue())) {
/* 316 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 320 */       } else if (iSortID == 7) {
/* 321 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 322 */           if (Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(o)).intValue())) {
/* 323 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 328 */       buttonX = paddingLeft;
/*     */       
/* 330 */       menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 333 */               if (Game.iActiveProvince == getCurrent()) {
/* 334 */                 Game.menuManager.hideCourtCiv();
/* 335 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 337 */                 Game.setActiveProvinceID(getCurrent());
/* 338 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 339 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 342 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 344 */                 Game.setActiveProvinceID(getCurrent());
/* 345 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 351 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 354 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 356 */       menuElements.add(new Text_StaticBG_Population(CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 359 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 362 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 364 */       menuElements.add(new Text_StaticBG_TaxEfficiency("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses(), 100) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 367 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 368 */                 boolean out = false;
/*     */                 
/* 370 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 371 */                   for (int i = 0; i < 5; i++) {
/* 372 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent())) {
/* 373 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 375 */                       if (!Game.getProvince(getCurrent()).addIncreaseTaxEfficiencyInProvince()) {
/* 376 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         break;
/*     */                       } 
/* 380 */                       ProvinceDraw.addProvinceDot_TaxEfficiency(getCurrent());
/* 381 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 386 */                   for (int u = 0; u < InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES; u++) {
/* 387 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent())) {
/* 388 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 390 */                       if (!Game.getProvince(getCurrent()).addIncreaseTaxEfficiencyInProvince()) {
/* 391 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         break;
/*     */                       } 
/* 395 */                       ProvinceDraw.addProvinceDot_TaxEfficiency(getCurrent());
/* 396 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */                 
/* 401 */                 if (out) {
/* 402 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_IncreaseTaxEfficiency.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_IncreaseTaxEfficiency.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 405 */                           return Colors.HOVER_YELLOW;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 414 */               this.menuElementHover = InGame_ProvinceInfo.getHoverTaxEfficiency(getCurrent(), false);
/*     */             }
/*     */           });
/* 417 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 419 */       menuElements.add(new ButtonStatsRectIMG_Active_Value("" + Game.getIncreaseTaxEfficiencyCostLegacy(((Integer)tProvinces.get(toAddID)).intValue()), Images.legacy, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 422 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 423 */                 boolean out = false;
/*     */                 
/* 425 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 426 */                   for (int i = 0; i < 5; i++) {
/* 427 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent())) {
/* 428 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 430 */                       if (!Game.getProvince(getCurrent()).addIncreaseTaxEfficiencyInProvince()) {
/* 431 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         break;
/*     */                       } 
/* 435 */                       ProvinceDraw.addProvinceDot_TaxEfficiency(getCurrent());
/* 436 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 441 */                   for (int u = 0; u < InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES; u++) {
/* 442 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent())) {
/* 443 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 445 */                       if (!Game.getProvince(getCurrent()).addIncreaseTaxEfficiencyInProvince()) {
/* 446 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         break;
/*     */                       } 
/* 450 */                       ProvinceDraw.addProvinceDot_TaxEfficiency(getCurrent());
/* 451 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */                 
/* 456 */                 if (out) {
/* 457 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_IncreaseTaxEfficiency.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_IncreaseTaxEfficiency.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 460 */                           return Colors.HOVER_YELLOW;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 469 */               this.menuElementHover = InGame_ProvinceInfo.getHoverTaxEfficiency(getCurrent(), false);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 474 */               if (this.lastValue != Game.getIncreaseTaxEfficiencyCostLegacy(this.id) * InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES) {
/* 475 */                 setText("" + CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(this.id) * InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES, 100));
/* 476 */                 this.lastValue = Game.getIncreaseTaxEfficiencyCostLegacy(this.id) * InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES;
/*     */               } 
/*     */               
/* 479 */               return this.sText;
/*     */             }
/*     */           });
/* 482 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 484 */       menuElements.add(new ButtonStatsRectIMG_Active_Value("" + Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(toAddID)).intValue()), Images.gold, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 487 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 488 */                 boolean out = false;
/*     */                 
/* 490 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 491 */                   for (int i = 0; i < 5; i++) {
/* 492 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent())) {
/* 493 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 495 */                       if (!Game.getProvince(getCurrent()).addIncreaseTaxEfficiencyInProvince()) {
/* 496 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         break;
/*     */                       } 
/* 500 */                       ProvinceDraw.addProvinceDot_TaxEfficiency(getCurrent());
/* 501 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 506 */                   for (int u = 0; u < InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES; u++) {
/* 507 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent())) {
/* 508 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 510 */                       if (!Game.getProvince(getCurrent()).addIncreaseTaxEfficiencyInProvince()) {
/* 511 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         break;
/*     */                       } 
/* 515 */                       ProvinceDraw.addProvinceDot_TaxEfficiency(getCurrent());
/* 516 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */                 
/* 521 */                 if (out) {
/* 522 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_IncreaseTaxEfficiency.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_IncreaseTaxEfficiency.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 525 */                           return Colors.HOVER_YELLOW;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 534 */               this.menuElementHover = InGame_ProvinceInfo.getHoverTaxEfficiency(getCurrent(), false);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 539 */               if (this.lastValue != Game.getIncreaseTaxEfficiencyCost(this.id) * InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES) {
/* 540 */                 setText("" + CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(this.id) * InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES, 10));
/* 541 */                 this.lastValue = Game.getIncreaseTaxEfficiencyCost(this.id) * InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES;
/*     */               } 
/*     */               
/* 544 */               return this.sText;
/*     */             }
/*     */           });
/*     */ 
/*     */ 
/*     */       
/* 550 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 552 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */     
/* 555 */     menuY += InGame_CourtOptions.menuH;
/* 556 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 558 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 560 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 562 */     this.drawScrollPositionAlways = false;
/*     */     
/* 564 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("IncreaseTaxEfficiency"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 569 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 570 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 573 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 574 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 575 */     ImageManager.getImage(Images.civOptionsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civOptionsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civOptionsOver).getHeight()));
/*     */     
/* 577 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 582 */     super.setVisible(visible);
/* 583 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 584 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 589 */     super.onHovered();
/* 590 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverSupremeCourt() {
/* 594 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 595 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 597 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("SupremeCourt"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 598 */     nElements.add(new MenuElement_HoverElement(nData));
/* 599 */     nData.clear();
/*     */     
/* 601 */     nData.add(new MenuElement_HoverElement_Type_ImageFull(Images.supremeCourtBig, 0, 0));
/* 602 */     nElements.add(new MenuElement_HoverElement(nData));
/* 603 */     nData.clear();
/*     */     
/* 605 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 606 */     nElements.add(new MenuElement_HoverElement(nData));
/* 607 */     nData.clear();
/*     */     
/* 609 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR_SMALL));
/* 610 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 611 */     nElements.add(new MenuElement_HoverElement(nData));
/* 612 */     nData.clear();
/*     */     
/* 614 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 615 */     nElements.add(new MenuElement_HoverElement(nData));
/* 616 */     nData.clear();
/*     */     
/* 618 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Corruption") + ": ", CFG.FONT_REGULAR_SMALL));
/* 619 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getCorruption() * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getCiv(Game.player.iCivID).getCorruption() > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 620 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.corruption, CFG.PADDING, 0));
/* 621 */     nElements.add(new MenuElement_HoverElement(nData));
/* 622 */     nData.clear();
/*     */     
/* 624 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CorruptionPerLevel") + ": ", CFG.getPrecision2(GameValues.supremeCourt.SUPREME_COURT_CORRUPTION_REDUCTION_PER_LVL * 100.0F, 100) + "%", Images.corruption, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 625 */     nElements.add(new MenuElement_HoverElement(nData));
/* 626 */     nData.clear();
/*     */ 
/*     */     
/* 629 */     if (Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(Game.player.iCivID)) {
/* 630 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 631 */       nElements.add(new MenuElement_HoverElement(nData));
/* 632 */       nData.clear();
/*     */       
/* 634 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevel"), CFG.FONT_BOLD_SMALL));
/* 635 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.stability, CFG.PADDING, 0));
/* 636 */       nElements.add(new MenuElement_HoverElement(nData));
/* 637 */       nData.clear();
/*     */     } else {
/*     */       
/* 640 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 641 */       nElements.add(new MenuElement_HoverElement(nData));
/* 642 */       nData.clear();
/*     */       
/* 644 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeSupremeCourt"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 645 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.stability, CFG.PADDING, 0));
/* 646 */       nElements.add(new MenuElement_HoverElement(nData));
/* 647 */       nData.clear();
/*     */       
/* 649 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 650 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getSupremeCourt_Cost(Game.player.iCivID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 651 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 652 */       nElements.add(new MenuElement_HoverElement(nData));
/* 653 */       nData.clear();
/*     */       
/* 655 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CorruptionPerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 656 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.supremeCourt.SUPREME_COURT_CORRUPTION_REDUCTION_PER_LVL * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 657 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.corruption, CFG.PADDING, 0));
/* 658 */       nElements.add(new MenuElement_HoverElement(nData));
/* 659 */       nData.clear();
/*     */     } 
/*     */     
/* 662 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void upgradeSupremeCourt() {
/* 667 */     if (Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(Game.player.iCivID)) {
/* 668 */       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), Images.stability);
/*     */     }
/* 670 */     else if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getSupremeCourt_Cost(Game.player.iCivID)) {
/* 671 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getSupremeCourt_Cost(Game.player.iCivID), 100), Images.gold);
/*     */     } else {
/*     */       
/* 674 */       Game.getCiv(Game.player.iCivID).upgradeSupremeCourt();
/*     */       
/* 676 */       InGame_Info.iCivID = Game.player.iCivID;
/* 677 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 679 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("SupremeCourt"), Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID));
/* 680 */       InGame_Info.imgID = Images.infoCrown;
/*     */       
/* 682 */       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_IncreaseTaxEfficiency.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */