/*     */ package aoc.kingdoms.lukasz.menusInGame.Budget;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlue;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_BudgetIncomeBuildings
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*  41 */   public static long lTime2 = 0L;
/*     */   
/*     */   public int iActiveCivID;
/*     */   
/*  45 */   public static int iSortID = 4;
/*     */   
/*     */   public InGame_BudgetIncomeBuildings() {
/*  48 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  50 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  52 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  54 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  55 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  57 */     int buttonYPadding = CFG.PADDING * 2;
/*  58 */     int buttonX = paddingLeft;
/*  59 */     int buttonY = CFG.PADDING;
/*     */     
/*  61 */     this.iActiveCivID = Game.player.iCivID;
/*     */     
/*  63 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  64 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*  65 */     int tButtonH2 = CFG.BUTTON_HEIGHT * 4 / 5;
/*     */     
/*  67 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  68 */     int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  69 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */     
/*  71 */     int iRow = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  76 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalIncome"), Images.goldPositive, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/*  77 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/*  80 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetIncomeBuildings.this.iActiveCivID)).civBonuses.MonthlyIncome) {
/*  81 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_BudgetIncomeBuildings.this.iActiveCivID)).civBonuses.MonthlyIncome;
/*  82 */               setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*  83 */               this.lastValue = fVal;
/*     */               
/*  85 */               if (fVal == 0.0F) {
/*  86 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  87 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  88 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  89 */               } else if (fVal > 0.0F) {
/*  90 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  91 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  92 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } else {
/*  94 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  95 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  96 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 100 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 103 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 105 */     float fGold = (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 106 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TotalExpenses"), Images.goldNegative, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/* 107 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold >= 0.0F) ? "+" : "-") + CFG.getPrecision2((Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public String getTextToDraw() {
/* 110 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) {
/* 111 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth;
/* 112 */               setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/* 113 */               this.lastValue = fVal;
/*     */               
/* 115 */               if (fVal == 0.0F) {
/* 116 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 117 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 118 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 119 */               } else if (fVal > 0.0F) {
/* 120 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 121 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 122 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */               } else {
/* 124 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 125 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 126 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */               } 
/*     */             } 
/*     */             
/* 130 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 133 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 135 */     fGold = (Game.getCiv(this.iActiveCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome - (Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth;
/* 136 */     menuElements.add(new ButtonStatsBudget_Balance(Game.lang.get("Balance") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*     */         {
/*     */           public void actionElement() {
/* 139 */             Game.menuManager.rebuildInGame_Budget();
/* 140 */             Game.menuManager.setVisibleInGame_Budget(true);
/*     */             
/* 142 */             InGame_Budget.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 147 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 148 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 150 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 151 */             nElements.add(new MenuElement_HoverElement(nData));
/* 152 */             nData.clear();
/*     */             
/* 154 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 157 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 171 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 173 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.35F);
/* 174 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.45F);
/* 175 */     int r0W3 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/* 177 */     int r1W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.35F);
/* 178 */     int r1W2 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.45F);
/* 179 */     int r1W3 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.2F);
/*     */     
/* 181 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 187 */             if (InGame_BudgetIncomeBuildings.iSortID == 0) {
/* 188 */               InGame_BudgetIncomeBuildings.iSortID = 1;
/*     */             } else {
/* 190 */               InGame_BudgetIncomeBuildings.iSortID = 0;
/*     */             } 
/*     */             
/* 193 */             Game.menuManager.rebuildInGame_BudgetIncomeBuildings();
/* 194 */             InGame_BudgetIncomeBuildings.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 199 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 200 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 202 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 203 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 204 */             nElements.add(new MenuElement_HoverElement(nData));
/* 205 */             nData.clear();
/*     */             
/* 207 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 210 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 211 */     menuElements.add(new Text_TitleBlue(Game.lang.get("Building"), -1, buttonX, buttonY, r0W2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/* 215 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 216 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Income"), -1, buttonX, buttonY, r0W3, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 222 */             if (InGame_BudgetIncomeBuildings.iSortID == 4) {
/* 223 */               InGame_BudgetIncomeBuildings.iSortID = 5;
/*     */             } else {
/* 225 */               InGame_BudgetIncomeBuildings.iSortID = 4;
/*     */             } 
/*     */             
/* 228 */             Game.menuManager.rebuildInGame_BudgetIncomeBuildings();
/* 229 */             InGame_BudgetIncomeBuildings.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 234 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 235 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 237 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 238 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
/* 239 */             nElements.add(new MenuElement_HoverElement(nData));
/* 240 */             nData.clear();
/*     */             
/* 242 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 246 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 249 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 251 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 253 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 254 */       if ((Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provBonuses.MonthlyIncome > 0.0F) {
/* 255 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */     
/* 259 */     if (tProvinces.size() > 0) {
/* 260 */       int tID = 1;
/*     */       
/* 262 */       while (tProvinces.size() > 0) {
/* 263 */         int toAddID = 0;
/*     */         
/* 265 */         if (iSortID == 0) {
/* 266 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 267 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 268 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 272 */         } else if (iSortID == 1) {
/* 273 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 274 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 275 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 279 */         } else if (iSortID == 4) {
/* 280 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 281 */             if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).provBonuses.MonthlyIncome > (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).provBonuses.MonthlyIncome) {
/* 282 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 286 */         } else if (iSortID == 5) {
/* 287 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 288 */             if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).provBonuses.MonthlyIncome < (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).provBonuses.MonthlyIncome) {
/* 289 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 295 */         if ((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital) {
/* 296 */           buttonX = paddingLeft;
/*     */           
/* 298 */           menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_BOLD_SMALL, CFG.PADDING * 2, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 301 */                   if (Game.iActiveProvince == getCurrent()) {
/* 302 */                     Game.menuManager.setVisibleInGame_Budget(false);
/*     */                     
/* 304 */                     Game.setActiveProvinceID(getCurrent());
/* 305 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 306 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } else {
/*     */                     
/* 309 */                     Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                     
/* 311 */                     Game.setActiveProvinceID(getCurrent());
/* 312 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 318 */                   this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */                 }
/*     */               });
/* 321 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 323 */           menuElements.add(new Text_StaticBG_ID(Game.lang.get("Capital"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 324 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */           
/* 327 */           fGold = GameValues.capital.CAPITAL_MONTHLY_INCOME;
/* 328 */           menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), buttonX, buttonY, r1W3, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 329 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } 
/*     */         
/* 332 */         for (int j = 0; j < (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iBuildingsSize; j++) {
/* 333 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getBuildings(j).getBuilding())).MonthlyIncome != null && 
/* 334 */             ((BuildingsManager.Buildings)BuildingsManager.buildings.get(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getBuildings(j).getBuilding())).MonthlyIncome[Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getBuildings(j).getBuildingID()] != 0.0F) {
/*     */             
/* 336 */             buttonX = paddingLeft;
/*     */             
/* 338 */             menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */                 {
/*     */                   public void actionElement() {
/* 341 */                     if (Game.iActiveProvince == getCurrent()) {
/* 342 */                       Game.menuManager.setVisibleInGame_Budget(false);
/*     */                       
/* 344 */                       Game.setActiveProvinceID(getCurrent());
/* 345 */                       Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 346 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                     } else {
/*     */                       
/* 349 */                       Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                       
/* 351 */                       Game.setActiveProvinceID(getCurrent());
/* 352 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                     } 
/*     */                   }
/*     */                 });
/* 356 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */             
/* 358 */             menuElements.add(new Text_StaticBG_ID(((BuildingsManager.Buildings)BuildingsManager.buildings.get(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getBuildings(j).getBuilding())).Name[Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getBuildings(j).getBuildingID()], CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 359 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */             
/* 362 */             fGold = ((BuildingsManager.Buildings)BuildingsManager.buildings.get(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getBuildings(j).getBuilding())).MonthlyIncome[Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getBuildings(j).getBuildingID()];
/* 363 */             menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), buttonX, buttonY, r1W3, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 364 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */         } 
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
/* 395 */         tProvinces.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 399 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 400 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 415 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 417 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 419 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("Buildings"), Game.getCiv(this.iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 422 */             return InGame_BudgetIncomeBuildings.this.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 427 */             return InGame_BudgetIncomeBuildings.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 431 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 436 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 437 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 440 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 441 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 442 */     ImageManager.getImage(Images.budgetOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.budgetOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.budgetOver).getHeight()));
/*     */     
/* 444 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 449 */     super.updateLanguage();
/*     */     
/* 451 */     getTitle().setText(Game.lang.get("Buildings"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 456 */     super.setVisible(visible);
/* 457 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Budget\InGame_BudgetIncomeBuildings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */