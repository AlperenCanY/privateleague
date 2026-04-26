/*     */ package aoc.kingdoms.lukasz.menusInGame.Budget;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Economy;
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
/*     */ public class InGame_BudgetIncomeProduction
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  45 */   public static long lTime = 0L;
/*  46 */   public static long lTime2 = 0L;
/*     */   
/*     */   public int iActiveCivID;
/*     */   
/*  50 */   public static int iSortID = 6;
/*     */   
/*     */   public InGame_BudgetIncomeProduction() {
/*  53 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  55 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  57 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  59 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  60 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  62 */     int buttonYPadding = CFG.PADDING * 2;
/*  63 */     int buttonX = paddingLeft;
/*  64 */     int buttonY = CFG.PADDING;
/*     */     
/*  66 */     this.iActiveCivID = Game.player.iCivID;
/*     */     
/*  68 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  69 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*  70 */     int tButtonH2 = CFG.BUTTON_HEIGHT * 4 / 5;
/*     */     
/*  72 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  73 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  74 */     int tButtonRightW = (int)glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  75 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */     
/*  77 */     int iRow = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalIncome"), Images.goldPositive, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/*  83 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/*  86 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetIncomeProduction.this.iActiveCivID)).civBonuses.MonthlyIncome) {
/*  87 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetIncomeProduction.this.iActiveCivID)).civBonuses.MonthlyIncome;
/*  88 */               setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*  89 */               this.lastValue = fVal;
/*     */               
/*  91 */               if (fVal == 0.0F) {
/*  92 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  93 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  94 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  95 */               } else if (fVal > 0.0F) {
/*  96 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  97 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  98 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } else {
/* 100 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 101 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 102 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 106 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 111 */     float fGold = (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 112 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalExpenses"), Images.goldNegative, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/* 113 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold >= 0.0F) ? "+" : "-") + CFG.getPrecision2((Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/* 116 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) {
/* 117 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth;
/* 118 */               setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/* 119 */               this.lastValue = fVal;
/*     */               
/* 121 */               if (fVal == 0.0F) {
/* 122 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 123 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 124 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 125 */               } else if (fVal > 0.0F) {
/* 126 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 127 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 128 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } else {
/* 130 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 131 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 132 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 136 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 139 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 141 */     fGold = (Game.getCiv(this.iActiveCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome - (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 142 */     menuElements.add(new ButtonStatsBudget_Balance(Game.lang.get("Balance") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*     */         {
/*     */           public void actionElement() {
/* 145 */             Game.menuManager.rebuildInGame_Budget();
/* 146 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/* 148 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 153 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 154 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 156 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 157 */             nElements.add(new MenuElement_HoverElement(nData));
/* 158 */             nData.clear();
/*     */             
/* 160 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 163 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 177 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 179 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/* 180 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/* 182 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 188 */             if (InGame_BudgetIncomeProduction.iSortID == 0) {
/* 189 */               InGame_BudgetIncomeProduction.iSortID = 1;
/*     */             } else {
/* 191 */               InGame_BudgetIncomeProduction.iSortID = 0;
/*     */             } 
/*     */             
/* 194 */             Game.menuManager.rebuildInGame_BudgetIncomeProduction();
/* 195 */             InGame_BudgetIncomeProduction.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 200 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 201 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 203 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 204 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 205 */             nElements.add(new MenuElement_HoverElement(nData));
/* 206 */             nData.clear();
/*     */             
/* 208 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 211 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 212 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Resource"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 218 */             if (InGame_BudgetIncomeProduction.iSortID == 2) {
/* 219 */               InGame_BudgetIncomeProduction.iSortID = 3;
/*     */             } else {
/* 221 */               InGame_BudgetIncomeProduction.iSortID = 2;
/*     */             } 
/*     */             
/* 224 */             Game.menuManager.rebuildInGame_BudgetIncomeProduction();
/* 225 */             InGame_BudgetIncomeProduction.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 230 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 231 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 233 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 234 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource"), Colors.HOVER_GOLD));
/* 235 */             nElements.add(new MenuElement_HoverElement(nData));
/* 236 */             nData.clear();
/*     */             
/* 238 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 241 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 242 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Economy"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 248 */             if (InGame_BudgetIncomeProduction.iSortID == 4) {
/* 249 */               InGame_BudgetIncomeProduction.iSortID = 5;
/*     */             } else {
/* 251 */               InGame_BudgetIncomeProduction.iSortID = 4;
/*     */             } 
/*     */             
/* 254 */             Game.menuManager.rebuildInGame_BudgetIncomeProduction();
/* 255 */             InGame_BudgetIncomeProduction.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 260 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 261 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 263 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 264 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 265 */             nElements.add(new MenuElement_HoverElement(nData));
/* 266 */             nData.clear();
/*     */             
/* 268 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 271 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 272 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Income"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 278 */             if (InGame_BudgetIncomeProduction.iSortID == 6) {
/* 279 */               InGame_BudgetIncomeProduction.iSortID = 7;
/*     */             } else {
/* 281 */               InGame_BudgetIncomeProduction.iSortID = 6;
/*     */             } 
/*     */             
/* 284 */             Game.menuManager.rebuildInGame_BudgetIncomeProduction();
/* 285 */             InGame_BudgetIncomeProduction.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 290 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 291 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 293 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 294 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
/* 295 */             nElements.add(new MenuElement_HoverElement(nData));
/* 296 */             nData.clear();
/*     */             
/* 298 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 302 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 305 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/* 306 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 307 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */     
/* 309 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 311 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 312 */       if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getResourceID() >= 0) {
/* 313 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */     
/* 317 */     if (tProvinces.size() > 0) {
/* 318 */       int tID = 1;
/*     */       
/* 320 */       while (tProvinces.size() > 0) {
/* 321 */         int toAddID = 0;
/*     */         
/* 323 */         if (iSortID == 0) {
/* 324 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 325 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 326 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 330 */         } else if (iSortID == 1) {
/* 331 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 332 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 333 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 337 */         } else if (iSortID == 2) {
/* 338 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 339 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()))) {
/* 340 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 344 */         } else if (iSortID == 3) {
/* 345 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 346 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()))) {
/* 347 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 351 */         } else if (iSortID == 4) {
/* 352 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 353 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/* 354 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 358 */         } else if (iSortID == 5) {
/* 359 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 360 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/* 361 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 365 */         } else if (iSortID == 6) {
/* 366 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 367 */             if (ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue()) < ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(o)).intValue())) {
/* 368 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 372 */         } else if (iSortID == 7) {
/* 373 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 374 */             if (ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue()) > ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(o)).intValue())) {
/* 375 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 380 */         buttonX = paddingLeft;
/*     */         
/* 382 */         menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 385 */                 if (Game.iActiveProvince == getCurrent()) {
/* 386 */                   Game.menuManager.setVisibleInGame_Budget(false);
/*     */                   
/* 388 */                   Game.setActiveProvinceID(getCurrent());
/* 389 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 390 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 393 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 395 */                   Game.setActiveProvinceID(getCurrent());
/* 396 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 402 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */               }
/*     */             });
/* 405 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */         
/* 408 */         if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID() >= 0) {
/* 409 */           menuElements.add(new ButtonStatsRectIMG_Resource(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID(), buttonX, buttonY, r0W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 412 */                   this.menuElementHover = InGame_ProvinceInfo.getHoverResource(getCurrent(), getValue1(), false);
/*     */                 }
/*     */               });
/*     */         } else {
/* 416 */           menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH));
/*     */         } 
/* 418 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 420 */         menuElements.add(new Text_StaticBG_Economy("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 423 */                 if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 424 */                   if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 425 */                     for (int i = 0; i < 5; i++) {
/* 426 */                       if (Game.canInvestInEconomy(getCurrent())) {
/* 427 */                         Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 428 */                         Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                         break;
/*     */                       } 
/* 431 */                       if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 432 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                       } else {
/* 434 */                         if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 435 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                           
/*     */                           break;
/*     */                         } 
/* 439 */                         ProvinceDraw.addProvinceDot_Economy(getCurrent());
/*     */                       }
/*     */                     
/*     */                     }
/*     */                   
/* 444 */                   } else if (Game.canInvestInEconomy(getCurrent())) {
/* 445 */                     Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 446 */                     Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                   }
/* 448 */                   else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 449 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                   }
/* 451 */                   else if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 452 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                   } else {
/*     */                     
/* 455 */                     ProvinceDraw.addProvinceDot_Economy(getCurrent());
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 463 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(getCurrent(), false);
/*     */               }
/*     */             });
/* 466 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */         
/* 470 */         fGold = ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID());
/* 471 */         menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public String getTextToDraw() {
/* 474 */                 if (this.lastValue != ResourcesManager.getMonthlyIncome(this.id, Game.getProvince(this.id).getResourceID())) {
/* 475 */                   float fVal = ResourcesManager.getMonthlyIncome(this.id, Game.getProvince(this.id).getResourceID());
/* 476 */                   setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/* 477 */                   this.lastValue = fVal;
/*     */                   
/* 479 */                   if (fVal == 0.0F) {
/* 480 */                     this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 481 */                     this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 482 */                     this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*     */                   }
/* 484 */                   else if (fVal > 0.0F) {
/* 485 */                     this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 486 */                     this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 487 */                     this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */                   } else {
/* 489 */                     this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 490 */                     this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 491 */                     this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */                   } 
/*     */                 } 
/*     */                 
/* 495 */                 return super.getTextToDraw();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 500 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 501 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 503 */                 float fGold = Game.getIncomeFromEconomy(this.id);
/* 504 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncomeProduction") + ": ", CFG.FONT_BOLD));
/* 505 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 506 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 507 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 508 */                 nData.clear();
/*     */                 
/* 510 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 513 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 515 */         tProvinces.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 519 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 520 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 535 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 537 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 539 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("IncomeProduction"), Game.getCiv(this.iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 542 */             return InGame_BudgetIncomeProduction.this.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 547 */             return InGame_BudgetIncomeProduction.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 551 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 556 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 557 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 560 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 561 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 562 */     ImageManager.getImage(Images.budgetOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.budgetOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.budgetOver).getHeight()));
/*     */     
/* 564 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 569 */     super.updateLanguage();
/*     */     
/* 571 */     getTitle().setText(Game.lang.get("IncomeProduction"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 576 */     super.setVisible(visible);
/* 577 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Budget\InGame_BudgetIncomeProduction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */