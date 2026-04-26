/*     */ package aoc.kingdoms.lukasz.menusInGame.Budget;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Balance;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Right2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Economy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Population;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_BudgetExpensesMaintenance
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  42 */   public static long lTime = 0L;
/*  43 */   public static long lTime2 = 0L;
/*     */   
/*     */   public int iActiveCivID;
/*     */   
/*  47 */   public static int iSortID = 6;
/*     */   
/*     */   public InGame_BudgetExpensesMaintenance() {
/*  50 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  52 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  54 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  56 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  57 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  59 */     int buttonYPadding = CFG.PADDING * 2;
/*  60 */     int buttonX = paddingLeft;
/*  61 */     int buttonY = CFG.PADDING;
/*     */     
/*  63 */     this.iActiveCivID = Game.player.iCivID;
/*     */     
/*  65 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  66 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*  67 */     int tButtonH2 = CFG.BUTTON_HEIGHT * 4 / 5;
/*     */     
/*  69 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  70 */     int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  71 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */     
/*  73 */     int iRow = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  78 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalIncome"), Images.goldPositive, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/*  79 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/*  82 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetExpensesMaintenance.this.iActiveCivID)).civBonuses.MonthlyIncome) {
/*  83 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetExpensesMaintenance.this.iActiveCivID)).civBonuses.MonthlyIncome;
/*  84 */               setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*  85 */               this.lastValue = fVal;
/*     */               
/*  87 */               if (fVal == 0.0F) {
/*  88 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  89 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  90 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  91 */               } else if (fVal > 0.0F) {
/*  92 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  93 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  94 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } else {
/*  96 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  97 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  98 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 102 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 105 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 107 */     float fGold = (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 108 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalExpenses"), Images.goldNegative, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/* 109 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold >= 0.0F) ? "+" : "-") + CFG.getPrecision2((Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/* 112 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) {
/* 113 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth;
/* 114 */               setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/* 115 */               this.lastValue = fVal;
/*     */               
/* 117 */               if (fVal == 0.0F) {
/* 118 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 119 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 120 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 121 */               } else if (fVal > 0.0F) {
/* 122 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 123 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 124 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } else {
/* 126 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 127 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 128 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 132 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 135 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 137 */     fGold = (Game.getCiv(this.iActiveCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome - (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 138 */     menuElements.add(new ButtonStatsBudget_Balance(Game.lang.get("Balance") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*     */         {
/*     */           public void actionElement() {
/* 141 */             Game.menuManager.rebuildInGame_Budget();
/* 142 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/* 144 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 149 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 150 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 152 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 153 */             nElements.add(new MenuElement_HoverElement(nData));
/* 154 */             nData.clear();
/*     */             
/* 156 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 159 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 172 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 174 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/* 175 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/* 177 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 183 */             if (InGame_BudgetExpensesMaintenance.iSortID == 0) {
/* 184 */               InGame_BudgetExpensesMaintenance.iSortID = 1;
/*     */             } else {
/* 186 */               InGame_BudgetExpensesMaintenance.iSortID = 0;
/*     */             } 
/*     */             
/* 189 */             Game.menuManager.rebuildInGame_BudgetExpensesMaintenance();
/* 190 */             InGame_BudgetExpensesMaintenance.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 195 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 196 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 198 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 199 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 200 */             nElements.add(new MenuElement_HoverElement(nData));
/* 201 */             nData.clear();
/*     */             
/* 203 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 206 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 207 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 213 */             if (InGame_BudgetExpensesMaintenance.iSortID == 2) {
/* 214 */               InGame_BudgetExpensesMaintenance.iSortID = 3;
/*     */             } else {
/* 216 */               InGame_BudgetExpensesMaintenance.iSortID = 2;
/*     */             } 
/*     */             
/* 219 */             Game.menuManager.rebuildInGame_BudgetExpensesMaintenance();
/* 220 */             InGame_BudgetExpensesMaintenance.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 225 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 226 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 228 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 229 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 230 */             nElements.add(new MenuElement_HoverElement(nData));
/* 231 */             nData.clear();
/*     */             
/* 233 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 236 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 237 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Economy"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 243 */             if (InGame_BudgetExpensesMaintenance.iSortID == 4) {
/* 244 */               InGame_BudgetExpensesMaintenance.iSortID = 5;
/*     */             } else {
/* 246 */               InGame_BudgetExpensesMaintenance.iSortID = 4;
/*     */             } 
/*     */             
/* 249 */             Game.menuManager.rebuildInGame_BudgetExpensesMaintenance();
/* 250 */             InGame_BudgetExpensesMaintenance.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 255 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 256 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 258 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 259 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 260 */             nElements.add(new MenuElement_HoverElement(nData));
/* 261 */             nData.clear();
/*     */             
/* 263 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 266 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 267 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("MaintenanceCost"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 273 */             if (InGame_BudgetExpensesMaintenance.iSortID == 6) {
/* 274 */               InGame_BudgetExpensesMaintenance.iSortID = 7;
/*     */             } else {
/* 276 */               InGame_BudgetExpensesMaintenance.iSortID = 6;
/*     */             } 
/*     */             
/* 279 */             Game.menuManager.rebuildInGame_BudgetExpensesMaintenance();
/* 280 */             InGame_BudgetExpensesMaintenance.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 285 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 286 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 288 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 289 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaintenanceCost"), Colors.HOVER_GOLD));
/* 290 */             nElements.add(new MenuElement_HoverElement(nData));
/* 291 */             nData.clear();
/*     */             
/* 293 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 297 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 300 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/* 301 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 302 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */     
/* 304 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 306 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 307 */       tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */     }
/*     */     
/* 310 */     int tID = 1;
/*     */     
/* 312 */     while (tProvinces.size() > 0) {
/* 313 */       int toAddID = 0;
/*     */       
/* 315 */       if (iSortID == 0) {
/* 316 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 317 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 318 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 322 */       } else if (iSortID == 1) {
/* 323 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 324 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 325 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 329 */       } else if (iSortID == 2) {
/* 330 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 331 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 332 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 336 */       } else if (iSortID == 3) {
/* 337 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 338 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 339 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 343 */       } else if (iSortID == 4) {
/* 344 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 345 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/* 346 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 350 */       } else if (iSortID == 5) {
/* 351 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 352 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/* 353 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 357 */       } else if (iSortID == 6) {
/* 358 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 359 */           if ((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance < (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance) {
/* 360 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 364 */       } else if (iSortID == 7) {
/* 365 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 366 */           if ((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance > (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).fProvinceMaintenance) {
/* 367 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 372 */       buttonX = paddingLeft;
/*     */       
/* 374 */       menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 377 */               if (Game.iActiveProvince == getCurrent()) {
/* 378 */                 Game.menuManager.setVisibleInGame_Budget(false);
/*     */                 
/* 380 */                 Game.setActiveProvinceID(getCurrent());
/* 381 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 382 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 385 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 387 */                 Game.setActiveProvinceID(getCurrent());
/* 388 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 394 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 397 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 399 */       menuElements.add(new Text_StaticBG_Population(CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 402 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 405 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 407 */       menuElements.add(new Text_StaticBG_Economy("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 410 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 411 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 412 */                   for (int i = 0; i < 5; i++) {
/* 413 */                     if (Game.canInvestInEconomy(getCurrent())) {
/* 414 */                       Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 415 */                       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                       break;
/*     */                     } 
/* 418 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 419 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 421 */                       if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 422 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         break;
/*     */                       } 
/* 426 */                       ProvinceDraw.addProvinceDot_Economy(getCurrent());
/*     */                     }
/*     */                   
/*     */                   }
/*     */                 
/* 431 */                 } else if (Game.canInvestInEconomy(getCurrent())) {
/* 432 */                   Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 433 */                   Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                 }
/* 435 */                 else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 436 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                 }
/* 438 */                 else if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 439 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                 } else {
/*     */                   
/* 442 */                   ProvinceDraw.addProvinceDot_Economy(getCurrent());
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 450 */               this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(getCurrent(), false);
/*     */             }
/*     */           });
/* 453 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 455 */       fGold = (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceMaintenance;
/* 456 */       menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public String getTextToDraw() {
/* 459 */               if (this.lastValue != (Game.getProvince(this.id)).fProvinceMaintenance) {
/* 460 */                 float fVal = (Game.getProvince(this.id)).fProvinceMaintenance;
/* 461 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/* 462 */                 this.lastValue = fVal;
/*     */                 
/* 464 */                 if (fVal == 0.0F) {
/* 465 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 466 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 467 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*     */                 }
/* 469 */                 else if (fVal > 0.0F) {
/* 470 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 471 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 472 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */                 } else {
/* 474 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 475 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 476 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */                 } 
/*     */               } 
/*     */               
/* 480 */               return super.getTextToDraw();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 485 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 486 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 488 */               float fGold = (Game.getProvince(this.id)).fProvinceMaintenance;
/* 489 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ProvinceMaintenance") + ": ", CFG.FONT_BOLD));
/* 490 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 491 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 492 */               nElements.add(new MenuElement_HoverElement(nData));
/* 493 */               nData.clear();
/*     */               
/* 495 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 498 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 500 */       tProvinces.remove(toAddID);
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
/* 515 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 517 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 519 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("ProvinceMaintenance"), Game.getCiv(this.iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 522 */             return InGame_BudgetExpensesMaintenance.this.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 527 */             return InGame_BudgetExpensesMaintenance.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 531 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 536 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 537 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 540 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 541 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 542 */     ImageManager.getImage(Images.budgetOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.budgetOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.budgetOver).getHeight()));
/*     */     
/* 544 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 549 */     super.updateLanguage();
/*     */     
/* 551 */     getTitle().setText(Game.lang.get("ProvinceMaintenance"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 556 */     super.setVisible(visible);
/* 557 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Budget\InGame_BudgetExpensesMaintenance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */