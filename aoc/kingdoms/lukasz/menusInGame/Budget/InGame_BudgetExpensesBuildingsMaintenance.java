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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Balance;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Right2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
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
/*     */ public class InGame_BudgetExpensesBuildingsMaintenance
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
/*     */   public InGame_BudgetExpensesBuildingsMaintenance() {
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
/*  65 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  66 */     int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  67 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */     
/*  69 */     int iRow = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  74 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalIncome"), Images.goldPositive, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/*  75 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/*  78 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetExpensesBuildingsMaintenance.this.iActiveCivID)).civBonuses.MonthlyIncome) {
/*  79 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetExpensesBuildingsMaintenance.this.iActiveCivID)).civBonuses.MonthlyIncome;
/*  80 */               setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*  81 */               this.lastValue = fVal;
/*     */               
/*  83 */               if (fVal == 0.0F) {
/*  84 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  85 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  86 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  87 */               } else if (fVal > 0.0F) {
/*  88 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  89 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  90 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } else {
/*  92 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  93 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  94 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/*  98 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 101 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 103 */     float fGold = (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 104 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalExpenses"), Images.goldNegative, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/* 105 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold >= 0.0F) ? "+" : "-") + CFG.getPrecision2((Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/* 108 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) {
/* 109 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth;
/* 110 */               setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/* 111 */               this.lastValue = fVal;
/*     */               
/* 113 */               if (fVal == 0.0F) {
/* 114 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 115 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 116 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 117 */               } else if (fVal > 0.0F) {
/* 118 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 119 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 120 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } else {
/* 122 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 123 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 124 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 128 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 131 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 133 */     fGold = (Game.getCiv(this.iActiveCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome - (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 134 */     menuElements.add(new ButtonStatsBudget_Balance(Game.lang.get("Balance") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*     */         {
/*     */           public void actionElement() {
/* 137 */             Game.menuManager.rebuildInGame_Budget();
/* 138 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/* 140 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 145 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 146 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 148 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 149 */             nElements.add(new MenuElement_HoverElement(nData));
/* 150 */             nData.clear();
/*     */             
/* 152 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 155 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 179 */             if (InGame_BudgetExpensesBuildingsMaintenance.iSortID == 0) {
/* 180 */               InGame_BudgetExpensesBuildingsMaintenance.iSortID = 1;
/*     */             } else {
/* 182 */               InGame_BudgetExpensesBuildingsMaintenance.iSortID = 0;
/*     */             } 
/*     */             
/* 185 */             Game.menuManager.rebuildInGame_BudgetExpensesBuildingsMaintenance();
/* 186 */             InGame_BudgetExpensesBuildingsMaintenance.lTime = 0L;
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
/* 203 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 209 */             if (InGame_BudgetExpensesBuildingsMaintenance.iSortID == 2) {
/* 210 */               InGame_BudgetExpensesBuildingsMaintenance.iSortID = 3;
/*     */             } else {
/* 212 */               InGame_BudgetExpensesBuildingsMaintenance.iSortID = 2;
/*     */             } 
/*     */             
/* 215 */             Game.menuManager.rebuildInGame_BudgetExpensesBuildingsMaintenance();
/* 216 */             InGame_BudgetExpensesBuildingsMaintenance.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 221 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 222 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 224 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 225 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 226 */             nElements.add(new MenuElement_HoverElement(nData));
/* 227 */             nData.clear();
/*     */             
/* 229 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 232 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 233 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Buildings"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 239 */             if (InGame_BudgetExpensesBuildingsMaintenance.iSortID == 4) {
/* 240 */               InGame_BudgetExpensesBuildingsMaintenance.iSortID = 5;
/*     */             } else {
/* 242 */               InGame_BudgetExpensesBuildingsMaintenance.iSortID = 4;
/*     */             } 
/*     */             
/* 245 */             Game.menuManager.rebuildInGame_BudgetExpensesBuildingsMaintenance();
/* 246 */             InGame_BudgetExpensesBuildingsMaintenance.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 251 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 252 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 254 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 255 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Buildings"), Colors.HOVER_GOLD));
/* 256 */             nElements.add(new MenuElement_HoverElement(nData));
/* 257 */             nData.clear();
/*     */             
/* 259 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 262 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 263 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("BuildingsMaintenance"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 269 */             if (InGame_BudgetExpensesBuildingsMaintenance.iSortID == 6) {
/* 270 */               InGame_BudgetExpensesBuildingsMaintenance.iSortID = 7;
/*     */             } else {
/* 272 */               InGame_BudgetExpensesBuildingsMaintenance.iSortID = 6;
/*     */             } 
/*     */             
/* 275 */             Game.menuManager.rebuildInGame_BudgetExpensesBuildingsMaintenance();
/* 276 */             InGame_BudgetExpensesBuildingsMaintenance.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 281 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 282 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 284 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 285 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BuildingsMaintenance"), Colors.HOVER_GOLD));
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
/* 306 */     int tID = 1;
/*     */     
/* 308 */     while (tProvinces.size() > 0) {
/* 309 */       int toAddID = 0;
/*     */       
/* 311 */       if (iSortID == 0) {
/* 312 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 313 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 314 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 318 */       } else if (iSortID == 1) {
/* 319 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 320 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 321 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 325 */       } else if (iSortID == 2) {
/* 326 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 327 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 328 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 332 */       } else if (iSortID == 3) {
/* 333 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 334 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 335 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 339 */       } else if (iSortID == 4) {
/* 340 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 341 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getUsedBuildingsSlots() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getUsedBuildingsSlots()) {
/* 342 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 346 */       } else if (iSortID == 5) {
/* 347 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 348 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getUsedBuildingsSlots() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getUsedBuildingsSlots()) {
/* 349 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 353 */       } else if (iSortID == 6) {
/* 354 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 355 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceBuildingsMaintenance() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceBuildingsMaintenance()) {
/* 356 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 360 */       } else if (iSortID == 7) {
/* 361 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 362 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceBuildingsMaintenance() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceBuildingsMaintenance()) {
/* 363 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 368 */       buttonX = paddingLeft;
/*     */       
/* 370 */       menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 373 */               if (Game.iActiveProvince == getCurrent()) {
/* 374 */                 Game.menuManager.setVisibleInGame_Budget(false);
/*     */                 
/* 376 */                 Game.setActiveProvinceID(getCurrent());
/* 377 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 378 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 381 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 383 */                 Game.setActiveProvinceID(getCurrent());
/* 384 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 390 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 393 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 395 */       menuElements.add(new Text_StaticBG_Population(CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 398 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 401 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 403 */       menuElements.add(new Text_StaticBG_ID("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getUsedBuildingsSlots(), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 404 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 406 */       fGold = Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceBuildingsMaintenance();
/* 407 */       menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 1000), buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public String getTextToDraw() {
/* 410 */               if (this.lastValue != Game.getProvince(this.id).getProvinceBuildingsMaintenance()) {
/* 411 */                 float fVal = Game.getProvince(this.id).getProvinceBuildingsMaintenance();
/* 412 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 1000));
/* 413 */                 this.lastValue = fVal;
/*     */                 
/* 415 */                 if (fVal == 0.0F) {
/* 416 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 417 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 418 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*     */                 }
/* 420 */                 else if (fVal > 0.0F) {
/* 421 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 422 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 423 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */                 } else {
/* 425 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 426 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 427 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */                 } 
/*     */               } 
/*     */               
/* 431 */               return super.getTextToDraw();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 436 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 437 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 439 */               float fGold = Game.getProvince(this.id).getProvinceBuildingsMaintenance();
/* 440 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BuildingsMaintenance") + ": ", CFG.FONT_BOLD));
/* 441 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 1000), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 442 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 443 */               nElements.add(new MenuElement_HoverElement(nData));
/* 444 */               nData.clear();
/*     */               
/* 446 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 449 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 451 */       tProvinces.remove(toAddID);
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
/* 466 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 468 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 470 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("BuildingsMaintenance"), Game.getCiv(this.iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 473 */             return InGame_BudgetExpensesBuildingsMaintenance.this.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 478 */             return InGame_BudgetExpensesBuildingsMaintenance.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 482 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 487 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 488 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 491 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 492 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 493 */     ImageManager.getImage(Images.budgetOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.budgetOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.budgetOver).getHeight()));
/*     */     
/* 495 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 500 */     super.updateLanguage();
/*     */     
/* 502 */     getTitle().setText(Game.lang.get("BuildingsMaintenance"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 507 */     super.setVisible(visible);
/* 508 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Budget\InGame_BudgetExpensesBuildingsMaintenance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */