/*     */ package aoc.kingdoms.lukasz.menusInGame.Budget;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Population;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_TaxEfficiency;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_BudgetIncomeTaxation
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
/*     */   public InGame_BudgetIncomeTaxation() {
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
/*  69 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  70 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  71 */     int tButtonRightW = (int)glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  72 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */     
/*  74 */     int iRow = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalIncome"), Images.goldPositive, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/*  80 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/*  83 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetIncomeTaxation.this.iActiveCivID)).civBonuses.MonthlyIncome) {
/*  84 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetIncomeTaxation.this.iActiveCivID)).civBonuses.MonthlyIncome;
/*  85 */               setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*  86 */               this.lastValue = fVal;
/*     */               
/*  88 */               if (fVal == 0.0F) {
/*  89 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  90 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  91 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  92 */               } else if (fVal > 0.0F) {
/*  93 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  94 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  95 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } else {
/*  97 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  98 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  99 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 103 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 106 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 108 */     float fGold = (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 109 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalExpenses"), Images.goldNegative, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/* 110 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold >= 0.0F) ? "+" : "-") + CFG.getPrecision2((Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/* 113 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) {
/* 114 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth;
/* 115 */               setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/* 116 */               this.lastValue = fVal;
/*     */               
/* 118 */               if (fVal == 0.0F) {
/* 119 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 120 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 121 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 122 */               } else if (fVal > 0.0F) {
/* 123 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 124 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 125 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } else {
/* 127 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 128 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 129 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 133 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 136 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 138 */     fGold = (Game.getCiv(this.iActiveCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome - (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 139 */     menuElements.add(new ButtonStatsBudget_Balance(Game.lang.get("Balance") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*     */         {
/*     */           public void actionElement() {
/* 142 */             Game.menuManager.rebuildInGame_Budget();
/* 143 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/* 145 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 150 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 151 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 153 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 154 */             nElements.add(new MenuElement_HoverElement(nData));
/* 155 */             nData.clear();
/*     */             
/* 157 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 160 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 183 */             if (InGame_BudgetIncomeTaxation.iSortID == 0) {
/* 184 */               InGame_BudgetIncomeTaxation.iSortID = 1;
/*     */             } else {
/* 186 */               InGame_BudgetIncomeTaxation.iSortID = 0;
/*     */             } 
/*     */             
/* 189 */             Game.menuManager.rebuildInGame_BudgetIncomeTaxation();
/* 190 */             InGame_BudgetIncomeTaxation.lTime = 0L;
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
/* 213 */             if (InGame_BudgetIncomeTaxation.iSortID == 2) {
/* 214 */               InGame_BudgetIncomeTaxation.iSortID = 3;
/*     */             } else {
/* 216 */               InGame_BudgetIncomeTaxation.iSortID = 2;
/*     */             } 
/*     */             
/* 219 */             Game.menuManager.rebuildInGame_BudgetIncomeTaxation();
/* 220 */             InGame_BudgetIncomeTaxation.lTime = 0L;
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
/* 237 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("TaxEfficiency"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 243 */             if (InGame_BudgetIncomeTaxation.iSortID == 4) {
/* 244 */               InGame_BudgetIncomeTaxation.iSortID = 5;
/*     */             } else {
/* 246 */               InGame_BudgetIncomeTaxation.iSortID = 4;
/*     */             } 
/*     */             
/* 249 */             Game.menuManager.rebuildInGame_BudgetIncomeTaxation();
/* 250 */             InGame_BudgetIncomeTaxation.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 255 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 256 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 258 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 259 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("TaxEfficiency"), Colors.HOVER_GOLD));
/* 260 */             nElements.add(new MenuElement_HoverElement(nData));
/* 261 */             nData.clear();
/*     */             
/* 263 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 266 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 267 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("IncomeTaxation"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 273 */             if (InGame_BudgetIncomeTaxation.iSortID == 6) {
/* 274 */               InGame_BudgetIncomeTaxation.iSortID = 7;
/*     */             } else {
/* 276 */               InGame_BudgetIncomeTaxation.iSortID = 6;
/*     */             } 
/*     */             
/* 279 */             Game.menuManager.rebuildInGame_BudgetIncomeTaxation();
/* 280 */             InGame_BudgetIncomeTaxation.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 285 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 286 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 288 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 289 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncomeTaxation"), Colors.HOVER_GOLD));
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
/*     */     
/* 311 */     int tID = 1;
/*     */     
/* 313 */     while (tProvinces.size() > 0) {
/* 314 */       int toAddID = 0;
/*     */       
/* 316 */       if (iSortID == 0) {
/* 317 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 318 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 319 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 323 */       } else if (iSortID == 1) {
/* 324 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 325 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 326 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 330 */       } else if (iSortID == 2) {
/* 331 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 332 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 333 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 337 */       } else if (iSortID == 3) {
/* 338 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 339 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 340 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 344 */       } else if (iSortID == 4) {
/* 345 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 346 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getTaxEfficiencyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses()) {
/* 347 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 351 */       } else if (iSortID == 5) {
/* 352 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 353 */           if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getTaxEfficiencyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses()) {
/* 354 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 358 */       } else if (iSortID == 6) {
/* 359 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 360 */           if (Game.getIncomePopulationTaxation(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getIncomePopulationTaxation(((Integer)tProvinces.get(o)).intValue())) {
/* 361 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 365 */       } else if (iSortID == 7) {
/* 366 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 367 */           if (Game.getIncomePopulationTaxation(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getIncomePopulationTaxation(((Integer)tProvinces.get(o)).intValue())) {
/* 368 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 373 */       buttonX = paddingLeft;
/*     */       
/* 375 */       menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 378 */               if (Game.iActiveProvince == getCurrent()) {
/* 379 */                 Game.menuManager.setVisibleInGame_Budget(false);
/*     */                 
/* 381 */                 Game.setActiveProvinceID(getCurrent());
/* 382 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 383 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 386 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 388 */                 Game.setActiveProvinceID(getCurrent());
/* 389 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 395 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 398 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 400 */       menuElements.add(new Text_StaticBG_Population(CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 403 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 406 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 408 */       menuElements.add(new Text_StaticBG_TaxEfficiency("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getTaxEfficiencyWithBonuses(), 100) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 411 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 412 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 413 */                   for (int i = 0; i < 5; i++) {
/* 414 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent())) {
/* 415 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                       break;
/*     */                     } 
/* 418 */                     if (!Game.getProvince(getCurrent()).addIncreaseTaxEfficiencyInProvince()) {
/* 419 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(getCurrent()), 100), Images.gold);
/*     */                       
/*     */                       break;
/*     */                     } 
/* 423 */                     ProvinceDraw.addProvinceDot_TaxEfficiency(getCurrent());
/*     */                   
/*     */                   }
/*     */                 
/*     */                 }
/* 428 */                 else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent())) {
/* 429 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(getCurrent()), 100), Images.legacy);
/*     */                 }
/* 431 */                 else if (!Game.getProvince(getCurrent()).addIncreaseTaxEfficiencyInProvince()) {
/* 432 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(getCurrent()), 100), Images.gold);
/*     */                 } else {
/*     */                   
/* 435 */                   ProvinceDraw.addProvinceDot_TaxEfficiency(getCurrent());
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 443 */               this.menuElementHover = InGame_ProvinceInfo.getHoverTaxEfficiency(getCurrent(), false);
/*     */             }
/*     */           });
/* 446 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 448 */       fGold = Game.getIncomePopulationTaxation(((Integer)tProvinces.get(toAddID)).intValue());
/* 449 */       menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public String getTextToDraw() {
/* 452 */               if (this.lastValue != Game.getIncomePopulationTaxation(this.id)) {
/* 453 */                 float fVal = Game.getIncomePopulationTaxation(this.id);
/* 454 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/* 455 */                 this.lastValue = fVal;
/*     */                 
/* 457 */                 if (fVal == 0.0F) {
/* 458 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 459 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 460 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*     */                 }
/* 462 */                 else if (fVal > 0.0F) {
/* 463 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 464 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 465 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */                 } else {
/* 467 */                   this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 468 */                   this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 469 */                   this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */                 } 
/*     */               } 
/*     */               
/* 473 */               return super.getTextToDraw();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 478 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 479 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 481 */               float fGold = Game.getIncomePopulationTaxation(this.id);
/* 482 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyIncomeTaxation") + ": ", CFG.FONT_BOLD));
/* 483 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 484 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 485 */               nElements.add(new MenuElement_HoverElement(nData));
/* 486 */               nData.clear();
/*     */               
/* 488 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 491 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 493 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */     
/* 496 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 498 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 500 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("IncomeTaxation"), Game.getCiv(this.iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 503 */             return InGame_BudgetIncomeTaxation.this.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 508 */             return InGame_BudgetIncomeTaxation.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 512 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 517 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 518 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 521 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 522 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 523 */     ImageManager.getImage(Images.budgetOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.budgetOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.budgetOver).getHeight()));
/*     */     
/* 525 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 530 */     super.updateLanguage();
/*     */     
/* 532 */     getTitle().setText(Game.lang.get("MonthlyIncomeTaxation"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 537 */     super.setVisible(visible);
/* 538 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Budget\InGame_BudgetIncomeTaxation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */