/*     */ package aoc.kingdoms.lukasz.menusInGame.Budget;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_BudgetIncomeProvinces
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
/*     */   public InGame_BudgetIncomeProvinces() {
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
/*  57 */     int buttonY = CFG.PADDING;
/*     */     
/*  59 */     this.iActiveCivID = Game.player.iCivID;
/*     */     
/*  61 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  62 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*  63 */     int tButtonH2 = CFG.BUTTON_HEIGHT * 4 / 5;
/*     */     
/*  65 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  66 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  67 */     int tButtonRightW = (int)glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  68 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */     
/*  70 */     int iRow = 0;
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
/*     */     
/* 134 */     float fGold = (Game.getCiv(this.iActiveCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome - (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 135 */     menuElements.add(new ButtonStatsBudget_Balance(Game.lang.get("Balance") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*     */         {
/*     */           public void actionElement() {
/* 138 */             Game.menuManager.rebuildInGame_Budget();
/* 139 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/* 141 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 146 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 147 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 149 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 150 */             nElements.add(new MenuElement_HoverElement(nData));
/* 151 */             nData.clear();
/*     */             
/* 153 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 156 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 168 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 170 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/* 171 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/* 173 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 179 */             if (InGame_BudgetIncomeProvinces.iSortID == 0) {
/* 180 */               InGame_BudgetIncomeProvinces.iSortID = 1;
/*     */             } else {
/* 182 */               InGame_BudgetIncomeProvinces.iSortID = 0;
/*     */             } 
/*     */             
/* 185 */             Game.menuManager.rebuildInGame_BudgetIncomeProvinces();
/* 186 */             InGame_BudgetIncomeProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 191 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 192 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 194 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 195 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 196 */             nElements.add(new MenuElement_HoverElement(nData));
/* 197 */             nData.clear();
/*     */             
/* 199 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 202 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 203 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Income"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 209 */             if (InGame_BudgetIncomeProvinces.iSortID == 2) {
/* 210 */               InGame_BudgetIncomeProvinces.iSortID = 3;
/*     */             } else {
/* 212 */               InGame_BudgetIncomeProvinces.iSortID = 2;
/*     */             } 
/*     */             
/* 215 */             Game.menuManager.rebuildInGame_BudgetIncomeProvinces();
/* 216 */             InGame_BudgetIncomeProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 221 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 222 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 224 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 225 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
/* 226 */             nElements.add(new MenuElement_HoverElement(nData));
/* 227 */             nData.clear();
/*     */             
/* 229 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 232 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 233 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Expenses"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 239 */             if (InGame_BudgetIncomeProvinces.iSortID == 4) {
/* 240 */               InGame_BudgetIncomeProvinces.iSortID = 5;
/*     */             } else {
/* 242 */               InGame_BudgetIncomeProvinces.iSortID = 4;
/*     */             } 
/*     */             
/* 245 */             Game.menuManager.rebuildInGame_BudgetIncomeProvinces();
/* 246 */             InGame_BudgetIncomeProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 251 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 252 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 254 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 255 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Expenses"), Colors.HOVER_GOLD));
/* 256 */             nElements.add(new MenuElement_HoverElement(nData));
/* 257 */             nData.clear();
/*     */             
/* 259 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 262 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 263 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("MonthlyIncome"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 269 */             if (InGame_BudgetIncomeProvinces.iSortID == 6) {
/* 270 */               InGame_BudgetIncomeProvinces.iSortID = 7;
/*     */             } else {
/* 272 */               InGame_BudgetIncomeProvinces.iSortID = 6;
/*     */             } 
/*     */             
/* 275 */             Game.menuManager.rebuildInGame_BudgetIncomeProvinces();
/* 276 */             InGame_BudgetIncomeProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 281 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 282 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 284 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 285 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyIncome"), Colors.HOVER_GOLD));
/* 286 */             nElements.add(new MenuElement_HoverElement(nData));
/* 287 */             nData.clear();
/*     */             
/* 289 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 293 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 296 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/* 297 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 298 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */     
/* 300 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 302 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 303 */       tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */     }
/*     */ 
/*     */     
/* 307 */     int tID = 1;
/*     */     
/* 309 */     while (tProvinces.size() > 0) {
/* 310 */       int toAddID = 0;
/*     */       
/* 312 */       if (iSortID == 0) {
/* 313 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 314 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 315 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 319 */       } else if (iSortID == 1) {
/* 320 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 321 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 322 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 326 */       } else if (iSortID == 2) {
/* 327 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 328 */           if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceIncome > (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceIncome) {
/* 329 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 333 */       } else if (iSortID == 3) {
/* 334 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 335 */           if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceIncome < (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceIncome) {
/* 336 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 340 */       } else if (iSortID == 4) {
/* 341 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 342 */           if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance > (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance) {
/* 343 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 347 */       } else if (iSortID == 5) {
/* 348 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 349 */           if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance < (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance) {
/* 350 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 354 */       } else if (iSortID == 6) {
/* 355 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 356 */           if ((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceIncome - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance < (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceIncome - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance) {
/* 357 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 361 */       } else if (iSortID == 7) {
/* 362 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 363 */           if ((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceIncome - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance > (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceIncome - (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance) {
/* 364 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 369 */       buttonX = paddingLeft;
/*     */       
/* 371 */       menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 374 */               if (Game.iActiveProvince == getCurrent()) {
/* 375 */                 Game.menuManager.setVisibleInGame_Budget(false);
/*     */                 
/* 377 */                 Game.setActiveProvinceID(getCurrent());
/* 378 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 379 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 382 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 384 */                 Game.setActiveProvinceID(getCurrent());
/* 385 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 391 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 394 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 396 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceIncome, 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 397 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 399 */       menuElements.add(new Text_StaticBG_ID("-" + CFG.getPrecision2((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance, 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 400 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 402 */       fGold = (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceIncome - (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance;
/* 403 */       menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public String getTextToDraw() {
/* 406 */               if (this.lastValue != (Game.getProvince(this.id)).fProvinceIncome - (Game.getProvince(this.id)).fProvinceMaintenance) {
/* 407 */                 float fVal = (Game.getProvince(this.id)).fProvinceIncome - (Game.getProvince(this.id)).fProvinceMaintenance;
/* 408 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/* 409 */                 this.lastValue = fVal;
/*     */                 
/* 411 */                 if (fVal == 0.0F) {
/* 412 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 413 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 414 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*     */                 }
/* 416 */                 else if (fVal > 0.0F) {
/* 417 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 418 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 419 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */                 } else {
/* 421 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 422 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 423 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */                 } 
/*     */               } 
/*     */               
/* 427 */               return super.getTextToDraw();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 432 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 433 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 435 */               float fGold = (Game.getProvince(this.id)).fProvinceIncome - (Game.getProvince(this.id)).fProvinceMaintenance;
/* 436 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyIncome") + ": ", CFG.FONT_BOLD));
/* 437 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 438 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 439 */               nElements.add(new MenuElement_HoverElement(nData));
/* 440 */               nData.clear();
/*     */               
/* 442 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 445 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 447 */       tProvinces.remove(toAddID);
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
/* 462 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 464 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 466 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("ProvinceMonthlyIncome"), Game.getCiv(this.iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 469 */             return InGame_BudgetIncomeProvinces.this.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 474 */             return InGame_BudgetIncomeProvinces.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 478 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 483 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 484 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 487 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 488 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 489 */     ImageManager.getImage(Images.budgetOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.budgetOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.budgetOver).getHeight()));
/*     */     
/* 491 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 496 */     super.updateLanguage();
/*     */     
/* 498 */     getTitle().setText(Game.lang.get("ProvinceMonthlyIncome"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 503 */     super.setVisible(visible);
/* 504 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Budget\InGame_BudgetIncomeProvinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */