/*     */ package aoc.kingdoms.lukasz.menusInGame.Budget;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Balance;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Right2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_BudgetBalanceProvinces
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  38 */   public static long lTime = 0L;
/*  39 */   public static long lTime2 = 0L;
/*     */   
/*     */   public int iActiveCivID;
/*     */   
/*  43 */   public static int iSortID = 6;
/*     */   
/*     */   public InGame_BudgetBalanceProvinces() {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  50 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  52 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  53 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  55 */     int buttonYPadding = CFG.PADDING * 2;
/*  56 */     int buttonX = paddingLeft;
/*  57 */     int buttonY = 0;
/*     */     
/*  59 */     this.iActiveCivID = Game.player.iCivID;
/*     */     
/*  61 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  62 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*  63 */     int tButtonH2 = CFG.BUTTON_HEIGHT * 4 / 5;
/*     */     
/*  65 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  66 */     int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  67 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */     
/*  69 */     int iRow = 0;
/*     */ 
/*     */     
/*  72 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Budget"), Images.boxTitleBORDERWIDTH, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, false)
/*     */         {
/*     */           public void actionElement() {
/*  75 */             Game.menuManager.rebuildInGame_Budget();
/*  76 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/*  78 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  83 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  84 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  86 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  87 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/*  88 */             nElements.add(new MenuElement_HoverElement(nData));
/*  89 */             nData.clear();
/*     */             
/*  91 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  96 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/*  99 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Provinces"), Images.boxTitleBORDERWIDTH + (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, true)
/*     */         {
/*     */           public void actionElement() {
/* 102 */             Game.menuManager.rebuildInGame_Budget();
/* 103 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/* 105 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 110 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 111 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 113 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 114 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 115 */             nElements.add(new MenuElement_HoverElement(nData));
/* 116 */             nData.clear();
/*     */             
/* 118 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 123 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 126 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 189 */     float fGold = (Game.getCiv(this.iActiveCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome - (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 190 */     menuElements.add(new ButtonStatsBudget_Balance(Game.lang.get("Balance") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*     */         {
/*     */           public void actionElement() {
/* 193 */             Game.menuManager.rebuildInGame_Budget();
/* 194 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/* 196 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 201 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 202 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 204 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 205 */             nElements.add(new MenuElement_HoverElement(nData));
/* 206 */             nData.clear();
/*     */             
/* 208 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 211 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 224 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 226 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/* 227 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/* 229 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 235 */             if (InGame_BudgetBalanceProvinces.iSortID == 0) {
/* 236 */               InGame_BudgetBalanceProvinces.iSortID = 1;
/*     */             } else {
/* 238 */               InGame_BudgetBalanceProvinces.iSortID = 0;
/*     */             } 
/*     */             
/* 241 */             Game.menuManager.rebuildInGame_BudgetBalanceProvinces();
/* 242 */             InGame_BudgetBalanceProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 247 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 248 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 250 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 251 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 252 */             nElements.add(new MenuElement_HoverElement(nData));
/* 253 */             nData.clear();
/*     */             
/* 255 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 258 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 259 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Income"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 265 */             if (InGame_BudgetBalanceProvinces.iSortID == 2) {
/* 266 */               InGame_BudgetBalanceProvinces.iSortID = 3;
/*     */             } else {
/* 268 */               InGame_BudgetBalanceProvinces.iSortID = 2;
/*     */             } 
/*     */             
/* 271 */             Game.menuManager.rebuildInGame_BudgetBalanceProvinces();
/* 272 */             InGame_BudgetBalanceProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 277 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 278 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 280 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 281 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
/* 282 */             nElements.add(new MenuElement_HoverElement(nData));
/* 283 */             nData.clear();
/*     */             
/* 285 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 288 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 289 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Expenses"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 295 */             if (InGame_BudgetBalanceProvinces.iSortID == 4) {
/* 296 */               InGame_BudgetBalanceProvinces.iSortID = 5;
/*     */             } else {
/* 298 */               InGame_BudgetBalanceProvinces.iSortID = 4;
/*     */             } 
/*     */             
/* 301 */             Game.menuManager.rebuildInGame_BudgetBalanceProvinces();
/* 302 */             InGame_BudgetBalanceProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 307 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 308 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 310 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 311 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Expenses"), Colors.HOVER_GOLD));
/* 312 */             nElements.add(new MenuElement_HoverElement(nData));
/* 313 */             nData.clear();
/*     */             
/* 315 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 318 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 319 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Balance"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 325 */             if (InGame_BudgetBalanceProvinces.iSortID == 6) {
/* 326 */               InGame_BudgetBalanceProvinces.iSortID = 7;
/*     */             } else {
/* 328 */               InGame_BudgetBalanceProvinces.iSortID = 6;
/*     */             } 
/*     */             
/* 331 */             Game.menuManager.rebuildInGame_BudgetBalanceProvinces();
/* 332 */             InGame_BudgetBalanceProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 337 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 338 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 340 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 341 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Balance"), Colors.HOVER_GOLD));
/* 342 */             nElements.add(new MenuElement_HoverElement(nData));
/* 343 */             nData.clear();
/*     */             
/* 345 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 349 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 352 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/* 353 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 354 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */     
/* 356 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 358 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 359 */       tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */     }
/*     */     
/* 362 */     int tID = 1;
/*     */     
/* 364 */     while (tProvinces.size() > 0) {
/* 365 */       int toAddID = 0;
/*     */       
/* 367 */       if (iSortID == 0) {
/* 368 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 369 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 370 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 374 */       } else if (iSortID == 1) {
/* 375 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 376 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 377 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 381 */       } else if (iSortID == 2) {
/* 382 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 383 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome()) {
/* 384 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 388 */       } else if (iSortID == 3) {
/* 389 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 390 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome()) {
/* 391 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 395 */       } else if (iSortID == 4) {
/* 396 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 397 */           if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance > (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance) {
/* 398 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 402 */       } else if (iSortID == 5) {
/* 403 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 404 */           if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance < (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance) {
/* 405 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 409 */       } else if (iSortID == 6) {
/* 410 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 411 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance) {
/* 412 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 416 */       } else if (iSortID == 7) {
/* 417 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 418 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance) {
/* 419 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 424 */       buttonX = paddingLeft;
/*     */       
/* 426 */       menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 429 */               if (Game.iActiveProvince == getCurrent()) {
/* 430 */                 Game.menuManager.setVisibleInGame_Budget(false);
/*     */                 
/* 432 */                 Game.setActiveProvinceID(getCurrent());
/* 433 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 434 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 437 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 439 */                 Game.setActiveProvinceID(getCurrent());
/* 440 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 446 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 449 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 451 */       menuElements.add(new Text_StaticBG_ID(CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()) {
/*     */           
/*     */           });
/* 454 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 456 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance, 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()) {
/*     */           
/*     */           });
/* 459 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 461 */       fGold = Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceIncome() - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance;
/* 462 */       menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public String getTextToDraw() {
/* 465 */               if (this.lastValue != Game.getProvince(this.id).getProvinceIncome() - (Game.getProvince(this.id)).fProvinceMaintenance) {
/* 466 */                 float fVal = Game.getProvince(this.id).getProvinceIncome() - (Game.getProvince(this.id)).fProvinceMaintenance;
/* 467 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/* 468 */                 this.lastValue = fVal;
/*     */                 
/* 470 */                 if (fVal == 0.0F) {
/* 471 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 472 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 473 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*     */                 }
/* 475 */                 else if (fVal > 0.0F) {
/* 476 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 477 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 478 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */                 } else {
/* 480 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 481 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 482 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */                 } 
/*     */               } 
/*     */               
/* 486 */               return super.getTextToDraw();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 491 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvinceIncome(this.id, false);
/*     */             }
/*     */           });
/* 494 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 496 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 511 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 513 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 515 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("MonthlyIncomeEconomy"), Game.getCiv(this.iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 518 */             return InGame_BudgetBalanceProvinces.this.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 523 */             return InGame_BudgetBalanceProvinces.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 527 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 532 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 533 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 536 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 537 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 538 */     ImageManager.getImage(Images.budgetOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.budgetOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.budgetOver).getHeight()));
/*     */     
/* 540 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 545 */     super.updateLanguage();
/*     */     
/* 547 */     getTitle().setText(Game.lang.get("Provinces"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 552 */     super.setVisible(visible);
/* 553 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Budget\InGame_BudgetBalanceProvinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */