/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.Continents;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ReligionTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_RightTaxEfficiency
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  43 */   public static long lTime = 0L;
/*  44 */   public static long lTime2 = 0L;
/*     */   
/*  46 */   public static int iModeID = 0;
/*  47 */   public static int iSortID = 2;
/*     */   
/*     */   public InGame_RightTaxEfficiency() {
/*  50 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  52 */     int paddingLeft = CFG.PADDING;
/*  53 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  55 */     int extraX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  57 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  59 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  60 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  62 */     int buttonYPadding = CFG.PADDING;
/*  63 */     int buttonY = buttonYPadding;
/*  64 */     int buttonX = paddingLeft + Images.boxTitleBORDERWIDTH;
/*     */     
/*  66 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*  67 */     int c0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING - Images.boxTitleBORDERWIDTH) / 2.0F);
/*     */     
/*  69 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Civilizations"), buttonX, buttonY, c0W, buttonH, (iModeID == 0) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/*  72 */             if (InGame_RightTaxEfficiency.iModeID != 0) {
/*  73 */               InGame_RightTaxEfficiency.iModeID = 0;
/*  74 */               Game.menuManager.rebuildInGame_RightTaxEfficiency();
/*  75 */               InGame_RightTaxEfficiency.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  81 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  82 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  84 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations"), Colors.HOVER_GOLD));
/*  85 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  86 */             nElements.add(new MenuElement_HoverElement(nData));
/*  87 */             nData.clear();
/*     */             
/*  89 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/*  94 */             if (InGame_RightTaxEfficiency.iModeID == 0) {
/*  95 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/*  98 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 101 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Provinces"), buttonX + CFG.PADDING + c0W, buttonY, c0W, buttonH, (iModeID == 1) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 104 */             if (InGame_RightTaxEfficiency.iModeID != 1) {
/* 105 */               InGame_RightTaxEfficiency.iModeID = 1;
/* 106 */               Game.menuManager.rebuildInGame_RightTaxEfficiency();
/* 107 */               InGame_RightTaxEfficiency.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 113 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 114 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 116 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 117 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 118 */             nElements.add(new MenuElement_HoverElement(nData));
/* 119 */             nData.clear();
/*     */             
/* 121 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 126 */             if (InGame_RightTaxEfficiency.iModeID == 1) {
/* 127 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 130 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 133 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 136 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Continents"), buttonX, buttonY, c0W, buttonH, (iModeID == 2) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 139 */             if (InGame_RightTaxEfficiency.iModeID != 2) {
/* 140 */               InGame_RightTaxEfficiency.iModeID = 2;
/* 141 */               Game.menuManager.rebuildInGame_RightTaxEfficiency();
/* 142 */               InGame_RightTaxEfficiency.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 148 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 149 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 151 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Continents"), Colors.HOVER_GOLD));
/* 152 */             nElements.add(new MenuElement_HoverElement(nData));
/* 153 */             nData.clear();
/*     */             
/* 155 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 160 */             if (InGame_RightTaxEfficiency.iModeID == 2) {
/* 161 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 164 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 167 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Religion"), buttonX + CFG.PADDING + c0W, buttonY, c0W, buttonH, (iModeID == 3) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 170 */             if (InGame_RightTaxEfficiency.iModeID != 3) {
/* 171 */               InGame_RightTaxEfficiency.iModeID = 3;
/* 172 */               Game.menuManager.rebuildInGame_RightTaxEfficiency();
/* 173 */               InGame_RightTaxEfficiency.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 179 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 180 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 182 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 183 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 184 */             nElements.add(new MenuElement_HoverElement(nData));
/* 185 */             nData.clear();
/*     */             
/* 187 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 192 */             if (InGame_RightTaxEfficiency.iModeID == 3) {
/* 193 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 196 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 199 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 202 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.5F);
/* 203 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/* 204 */     int r2W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/*     */     
/* 206 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.5F);
/* 207 */     int r1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/* 208 */     int r2W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/*     */     
/* 210 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 212 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 218 */             if (InGame_RightTaxEfficiency.iSortID == 0) {
/* 219 */               InGame_RightTaxEfficiency.iSortID = 1;
/*     */             } else {
/* 221 */               InGame_RightTaxEfficiency.iSortID = 0;
/*     */             } 
/*     */             
/* 224 */             Game.menuManager.rebuildInGame_RightTaxEfficiency();
/* 225 */             InGame_RightTaxEfficiency.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 230 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 231 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 233 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 234 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 235 */             nElements.add(new MenuElement_HoverElement(nData));
/* 236 */             nData.clear();
/*     */             
/* 238 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 241 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 242 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("TaxEfficiency"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 248 */             if (InGame_RightTaxEfficiency.iSortID == 2) {
/* 249 */               InGame_RightTaxEfficiency.iSortID = 3;
/*     */             } else {
/* 251 */               InGame_RightTaxEfficiency.iSortID = 2;
/*     */             } 
/*     */             
/* 254 */             Game.menuManager.rebuildInGame_RightTaxEfficiency();
/* 255 */             InGame_RightTaxEfficiency.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 260 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 261 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 263 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 264 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("TaxEfficiency"), Colors.HOVER_GOLD));
/* 265 */             nElements.add(new MenuElement_HoverElement(nData));
/* 266 */             nData.clear();
/*     */             
/* 268 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 271 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 272 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("IncomeTaxation"), -1, buttonX, buttonY, r2W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 278 */             if (InGame_RightTaxEfficiency.iSortID == 4) {
/* 279 */               InGame_RightTaxEfficiency.iSortID = 5;
/*     */             } else {
/* 281 */               InGame_RightTaxEfficiency.iSortID = 4;
/*     */             } 
/*     */             
/* 284 */             Game.menuManager.rebuildInGame_RightTaxEfficiency();
/* 285 */             InGame_RightTaxEfficiency.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 290 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 291 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 293 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 294 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncomeTaxation"), Colors.HOVER_GOLD));
/* 295 */             nElements.add(new MenuElement_HoverElement(nData));
/* 296 */             nData.clear();
/*     */             
/* 298 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 301 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*     */     try {
/* 304 */       if (iModeID == 0) {
/* 305 */         List<Integer> tCivs = new ArrayList<>();
/* 306 */         List<Float> tTax = new ArrayList<>();
/* 307 */         List<Float> tIncomeTaxation = new ArrayList<>();
/*     */         
/* 309 */         for (int j = 1; j < Game.getCivsSize(); j++) {
/* 310 */           if (Game.getCiv(j).getNumOfProvinces() > 0) {
/* 311 */             tCivs.add(Integer.valueOf(j));
/* 312 */             tTax.add(Float.valueOf(Game.getCiv(j).getAverageTaxEfficiency()));
/* 313 */             tIncomeTaxation.add(Float.valueOf(Game.getCiv(j).getTotalProvinceIncomeTax()));
/*     */           } 
/*     */         } 
/*     */         
/* 317 */         while (tCivs.size() > 0) {
/* 318 */           int toAddID = 0;
/*     */           
/* 320 */           if (iSortID == 0) {
/* 321 */             for (int o = 1; o < tCivs.size(); o++) {
/* 322 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 323 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 326 */           } else if (iSortID == 1) {
/* 327 */             for (int o = 1; o < tCivs.size(); o++) {
/* 328 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 329 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 332 */           } else if (iSortID == 2) {
/* 333 */             for (int o = 1; o < tCivs.size(); o++) {
/* 334 */               if (((Float)tTax.get(toAddID)).floatValue() < ((Float)tTax.get(o)).floatValue()) {
/* 335 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 338 */           } else if (iSortID == 3) {
/* 339 */             for (int o = 1; o < tCivs.size(); o++) {
/* 340 */               if (((Float)tTax.get(toAddID)).floatValue() > ((Float)tTax.get(o)).floatValue()) {
/* 341 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 344 */           } else if (iSortID == 4) {
/* 345 */             for (int o = 1; o < tCivs.size(); o++) {
/* 346 */               if (((Float)tIncomeTaxation.get(toAddID)).floatValue() < ((Float)tIncomeTaxation.get(o)).floatValue()) {
/* 347 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 350 */           } else if (iSortID == 5) {
/* 351 */             for (int o = 1; o < tCivs.size(); o++) {
/* 352 */               if (((Float)tIncomeTaxation.get(toAddID)).floatValue() > ((Float)tIncomeTaxation.get(o)).floatValue()) {
/* 353 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 358 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */ 
/*     */           
/* 362 */           menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 365 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 366 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 367 */                       Game.menuManager.rebuildInGame_Civ();
/*     */                     } else {
/*     */                       
/* 370 */                       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                       
/* 372 */                       Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 373 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                       
/* 375 */                       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 376 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                       }
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 384 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 385 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 387 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), Game.lang.get("Provinces") + ": " + CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getNumOfProvinces())));
/* 388 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 389 */                   nData.clear();
/*     */                   
/* 391 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Average") + ", " + Game.lang.get("TaxEfficiency") + ": ", CFG.getPrecision2(Game.getCiv(getCurrent()).getAverageTaxEfficiency(), 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 392 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 393 */                   nData.clear();
/*     */                   
/* 395 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeTaxation") + ": ", CFG.getPrecision2(Game.getCiv(getCurrent()).getTotalProvinceIncomeTax(), 10), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 396 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 397 */                   nData.clear();
/*     */                   
/* 399 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 402 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 404 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tTax.get(toAddID)).floatValue(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 405 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 407 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tIncomeTaxation.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 408 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 410 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 412 */           tCivs.remove(toAddID);
/* 413 */           tTax.remove(toAddID);
/* 414 */           tIncomeTaxation.remove(toAddID);
/*     */         }
/*     */       
/* 417 */       } else if (iModeID == 1) {
/* 418 */         List<Integer> tProvinces = new ArrayList<>();
/* 419 */         List<Float> tTax = new ArrayList<>();
/* 420 */         List<Float> tIncomeTaxation = new ArrayList<>();
/*     */         
/* 422 */         for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 423 */           if (Game.getProvince(j).getCivID() > 0) {
/* 424 */             tProvinces.add(Integer.valueOf(j));
/* 425 */             tTax.add(Float.valueOf(Game.getProvince(j).getTaxEfficiencyWithBonuses()));
/* 426 */             tIncomeTaxation.add(Float.valueOf((Game.getProvince(j)).fProvinceIncomeTaxation));
/*     */           } 
/*     */         } 
/*     */         
/* 430 */         int maxProvinces = 250;
/*     */         
/* 432 */         while (tProvinces.size() > 0 && maxProvinces-- > 0) {
/* 433 */           int toAddID = 0;
/*     */           
/* 435 */           if (iSortID == 0) {
/* 436 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 437 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 438 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 441 */           } else if (iSortID == 1) {
/* 442 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 443 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 444 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 447 */           } else if (iSortID == 2) {
/* 448 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 449 */               if (((Float)tTax.get(toAddID)).floatValue() < ((Float)tTax.get(o)).floatValue()) {
/* 450 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 453 */           } else if (iSortID == 3) {
/* 454 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 455 */               if (((Float)tTax.get(toAddID)).floatValue() > ((Float)tTax.get(o)).floatValue()) {
/* 456 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 459 */           } else if (iSortID == 4) {
/* 460 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 461 */               if (((Float)tIncomeTaxation.get(toAddID)).floatValue() < ((Float)tIncomeTaxation.get(o)).floatValue()) {
/* 462 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 465 */           } else if (iSortID == 5) {
/* 466 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 467 */               if (((Float)tIncomeTaxation.get(toAddID)).floatValue() > ((Float)tIncomeTaxation.get(o)).floatValue()) {
/* 468 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 473 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 476 */           menuElements.add(new Text_StaticBG_ID_Flag(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 479 */                   if (Game.iActiveProvince == getCurrent()) {
/* 480 */                     Game.menuManager.hideCourtCiv();
/* 481 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*     */                     
/* 483 */                     Game.setActiveProvinceID(getCurrent());
/* 484 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 485 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } else {
/*     */                     
/* 488 */                     Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                     
/* 490 */                     Game.setActiveProvinceID(getCurrent());
/* 491 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                     
/* 493 */                     if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 494 */                       Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 501 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 502 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 504 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(getCurrent()).getCivID(), Game.getProvince(getCurrent()).getProvinceName()));
/* 505 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 506 */                   nData.clear();
/*     */                   
/* 508 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getTaxEfficiency(), 10) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 509 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 510 */                   nData.clear();
/*     */                   
/* 512 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeTaxation") + ": ", CFG.getPrecision2((Game.getProvince(getCurrent())).fProvinceIncomeTaxation, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 513 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 514 */                   nData.clear();
/*     */                   
/* 516 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 519 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 521 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tTax.get(toAddID)).floatValue(), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 522 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 524 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tIncomeTaxation.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 525 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 527 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 529 */           tProvinces.remove(toAddID);
/* 530 */           tTax.remove(toAddID);
/* 531 */           tIncomeTaxation.remove(toAddID);
/*     */         }
/*     */       
/* 534 */       } else if (iModeID == 2) {
/* 535 */         List<Integer> tContinents = new ArrayList<>();
/* 536 */         List<Float> tTax = new ArrayList<>();
/* 537 */         List<Float> tIncomeTaxation = new ArrayList<>();
/* 538 */         List<Integer> tProvinces = new ArrayList<>();
/*     */         int j;
/* 540 */         for (j = 0; j < Game.continents.iContinentsSize; j++) {
/* 541 */           tContinents.add(Integer.valueOf(j));
/* 542 */           tTax.add(Float.valueOf(0.0F));
/* 543 */           tIncomeTaxation.add(Float.valueOf(0.0F));
/* 544 */           tProvinces.add(Integer.valueOf(0));
/*     */         } 
/*     */         
/* 547 */         for (j = 0; j < Game.getProvincesSize(); j++) {
/* 548 */           if (Game.getProvince(j).getCivID() > 0) {
/* 549 */             tTax.set(Game.getProvince(j).getContinent(), Float.valueOf(((Float)tTax.get(Game.getProvince(j).getContinent())).floatValue() + Game.getProvince(j).getTaxEfficiencyWithBonuses()));
/* 550 */             tIncomeTaxation.set(Game.getProvince(j).getContinent(), Float.valueOf(((Float)tIncomeTaxation.get(Game.getProvince(j).getContinent())).floatValue() + (Game.getProvince(j)).fProvinceIncomeTaxation));
/* 551 */             tProvinces.set(Game.getProvince(j).getContinent(), Integer.valueOf(((Integer)tProvinces.get(Game.getProvince(j).getContinent())).intValue() + 1));
/*     */           } 
/*     */         } 
/*     */         
/* 555 */         tContinents.remove(0);
/* 556 */         tTax.remove(0);
/* 557 */         tIncomeTaxation.remove(0);
/* 558 */         tProvinces.remove(0);
/*     */         
/* 560 */         for (j = 0; j < tTax.size(); j++) {
/* 561 */           tTax.set(j, Float.valueOf(((Float)tTax.get(j)).floatValue() / ((Integer)tProvinces.get(j)).intValue()));
/*     */         }
/*     */         
/* 564 */         while (tContinents.size() > 0) {
/* 565 */           int toAddID = 0;
/*     */           
/* 567 */           if (iSortID == 0) {
/* 568 */             for (int o = 1; o < tContinents.size(); o++) {
/* 569 */               if (CFG.compareAlphabetic_TwoString(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName, ((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(o)).intValue())).sName)) {
/* 570 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 573 */           } else if (iSortID == 1) {
/* 574 */             for (int o = 1; o < tContinents.size(); o++) {
/* 575 */               if (CFG.compareAlphabetic_TwoString(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(o)).intValue())).sName, ((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName)) {
/* 576 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 579 */           } else if (iSortID == 2) {
/* 580 */             for (int o = 1; o < tContinents.size(); o++) {
/* 581 */               if (((Float)tTax.get(toAddID)).floatValue() < ((Float)tTax.get(o)).floatValue()) {
/* 582 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 585 */           } else if (iSortID == 3) {
/* 586 */             for (int o = 1; o < tContinents.size(); o++) {
/* 587 */               if (((Float)tTax.get(toAddID)).floatValue() > ((Float)tTax.get(o)).floatValue()) {
/* 588 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 591 */           } else if (iSortID == 4) {
/* 592 */             for (int o = 1; o < tContinents.size(); o++) {
/* 593 */               if (((Float)tIncomeTaxation.get(toAddID)).floatValue() < ((Float)tIncomeTaxation.get(o)).floatValue()) {
/* 594 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 597 */           } else if (iSortID == 5) {
/* 598 */             for (int o = 1; o < tContinents.size(); o++) {
/* 599 */               if (((Float)tIncomeTaxation.get(toAddID)).floatValue() > ((Float)tIncomeTaxation.get(o)).floatValue()) {
/* 600 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 605 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 608 */           menuElements.add(new Text_StaticBG_ID(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName, CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tContinents.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 611 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 612 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 614 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(((Continents.Continent)Game.continents.lContinents.get(getCurrent())).sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 615 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 616 */                   nData.clear();
/*     */                   
/* 618 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 619 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 620 */                   nData.clear();
/*     */                   
/* 622 */                   float tTax = 0.0F;
/* 623 */                   float tIncome = 0.0F;
/* 624 */                   int tNum = 0;
/*     */                   
/* 626 */                   for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 627 */                     if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getContinent() == getCurrent()) {
/* 628 */                       tTax += Game.getProvince(i).getTaxEfficiencyWithBonuses();
/* 629 */                       tIncome += (Game.getProvince(i)).fProvinceIncomeTaxation;
/*     */                       
/* 631 */                       tNum++;
/*     */                     } 
/*     */                   } 
/*     */                   
/* 635 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Average") + ", " + Game.lang.get("TaxEfficiency") + ": ", CFG.getPrecision2(tTax / tNum, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 636 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 637 */                   nData.clear();
/*     */                   
/* 639 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeTaxation") + ": ", CFG.getPrecision2(tIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 640 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 641 */                   nData.clear();
/*     */                   
/* 643 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 646 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */           
/* 649 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tTax.get(toAddID)).floatValue(), 100) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 650 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 652 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tIncomeTaxation.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 653 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 655 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 657 */           tContinents.remove(toAddID);
/* 658 */           tTax.remove(toAddID);
/* 659 */           tIncomeTaxation.remove(toAddID);
/* 660 */           tProvinces.remove(toAddID);
/*     */         }
/*     */       
/* 663 */       } else if (iModeID == 3) {
/* 664 */         List<Integer> tReligion = new ArrayList<>();
/* 665 */         List<Float> tTax = new ArrayList<>();
/* 666 */         List<Float> tIncomeTaxation = new ArrayList<>();
/* 667 */         List<Integer> tProvinces = new ArrayList<>();
/*     */         int j;
/* 669 */         for (j = 0; j < Game.religionManager.getReligionsSize(); j++) {
/* 670 */           tReligion.add(Integer.valueOf(j));
/* 671 */           tTax.add(Float.valueOf(0.0F));
/* 672 */           tIncomeTaxation.add(Float.valueOf(0.0F));
/* 673 */           tProvinces.add(Integer.valueOf(0));
/*     */         } 
/*     */         
/* 676 */         for (j = 0; j < Game.getProvincesSize(); j++) {
/* 677 */           if (Game.getProvince(j).getCivID() > 0) {
/* 678 */             tTax.set(Game.getProvince(j).getReligion(), Float.valueOf(((Float)tTax.get(Game.getProvince(j).getReligion())).floatValue() + Game.getProvince(j).getTaxEfficiencyWithBonuses()));
/* 679 */             tIncomeTaxation.set(Game.getProvince(j).getReligion(), Float.valueOf(((Float)tIncomeTaxation.get(Game.getProvince(j).getReligion())).floatValue() + (Game.getProvince(j)).fProvinceIncomeTaxation));
/* 680 */             tProvinces.set(Game.getProvince(j).getReligion(), Integer.valueOf(((Integer)tProvinces.get(Game.getProvince(j).getReligion())).intValue() + 1));
/*     */           } 
/*     */         } 
/*     */         
/* 684 */         for (j = 0; j < tTax.size(); j++) {
/* 685 */           tTax.set(j, Float.valueOf(((Float)tTax.get(j)).floatValue() / ((Integer)tProvinces.get(j)).intValue()));
/*     */         }
/*     */         
/* 688 */         while (tReligion.size() > 0) {
/* 689 */           int toAddID = 0;
/*     */           
/* 691 */           if (iSortID == 0) {
/* 692 */             for (int o = 1; o < tReligion.size(); o++) {
/* 693 */               if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligion.get(o)).intValue())).Name)) {
/* 694 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 697 */           } else if (iSortID == 1) {
/* 698 */             for (int o = 1; o < tReligion.size(); o++) {
/* 699 */               if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligion.get(o)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name)) {
/* 700 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 703 */           } else if (iSortID == 2) {
/* 704 */             for (int o = 1; o < tReligion.size(); o++) {
/* 705 */               if (((Float)tTax.get(toAddID)).floatValue() < ((Float)tTax.get(o)).floatValue()) {
/* 706 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 709 */           } else if (iSortID == 3) {
/* 710 */             for (int o = 1; o < tReligion.size(); o++) {
/* 711 */               if (((Float)tTax.get(toAddID)).floatValue() > ((Float)tTax.get(o)).floatValue()) {
/* 712 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 715 */           } else if (iSortID == 4) {
/* 716 */             for (int o = 1; o < tReligion.size(); o++) {
/* 717 */               if (((Float)tIncomeTaxation.get(toAddID)).floatValue() < ((Float)tIncomeTaxation.get(o)).floatValue()) {
/* 718 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 721 */           } else if (iSortID == 5) {
/* 722 */             for (int o = 1; o < tReligion.size(); o++) {
/* 723 */               if (((Float)tIncomeTaxation.get(toAddID)).floatValue() > ((Float)tIncomeTaxation.get(o)).floatValue()) {
/* 724 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 729 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 732 */           menuElements.add(new ButtonStatsRectIMG_Religion((Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name, ((Integer)tReligion.get(toAddID)).intValue(), buttonX, buttonY, r0W2, buttonH, ImageManager.getImage(Images.religion).getWidth(), 0)
/*     */               {
/*     */                 public void buildElementHover() {
/* 735 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 736 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 738 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.religionManager.getReligion(this.imageID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 739 */                   nData.add(new MenuElement_HoverElement_Type_ReligionTitle(this.imageID, CFG.PADDING, 0));
/* 740 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 741 */                   nData.clear();
/*     */                   
/* 743 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 744 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 745 */                   nData.clear();
/*     */                   
/* 747 */                   float tTax = 0.0F;
/* 748 */                   float tIncome = 0.0F;
/* 749 */                   int tNum = 0;
/*     */                   
/* 751 */                   for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 752 */                     if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getReligion() == this.imageID) {
/* 753 */                       tTax += Game.getProvince(i).getTaxEfficiencyWithBonuses();
/* 754 */                       tIncome += (Game.getProvince(i)).fProvinceIncomeTaxation;
/*     */                       
/* 756 */                       tNum++;
/*     */                     } 
/*     */                   } 
/*     */                   
/* 760 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Average") + ", " + Game.lang.get("TaxEfficiency") + ": ", CFG.getPrecision2(tTax / tNum, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 761 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 762 */                   nData.clear();
/*     */                   
/* 764 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeTaxation") + ": ", CFG.getPrecision2(tIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 765 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 766 */                   nData.clear();
/*     */                   
/* 768 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 771 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 773 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tTax.get(toAddID)).floatValue(), 100) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 774 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 776 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tIncomeTaxation.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 777 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 779 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 781 */           tReligion.remove(toAddID);
/* 782 */           tTax.remove(toAddID);
/* 783 */           tIncomeTaxation.remove(toAddID);
/* 784 */           tProvinces.remove(toAddID);
/*     */         } 
/*     */       } 
/* 787 */     } catch (Exception ex) {
/* 788 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 791 */     buttonY = 0;
/*     */     
/* 793 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 794 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 795 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 799 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 801 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 803 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("TaxEfficiency"), false, false, Images.title600)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 806 */             ImageManager.getImage(this.imageID).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */             
/* 808 */             drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 809 */             drawText(oSB, nPosX + Images.boxTitleBORDERWIDTH / 2, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 814 */             return InGame_RightTaxEfficiency.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 818 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 823 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 824 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 827 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 828 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 830 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 831 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 832 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/* 836 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 841 */     super.setVisible(visible);
/* 842 */     lTime = CFG.currentTimeMillis;
/* 843 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 848 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightTaxEfficiency.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */