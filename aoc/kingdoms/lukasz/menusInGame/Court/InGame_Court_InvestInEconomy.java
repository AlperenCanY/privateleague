/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Economy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Economy2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_GrowthRate;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlue;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_InvestInEconomy
/*     */   extends Menu
/*     */ {
/*  53 */   public static int iSortID = 0;
/*     */   
/*  55 */   public static int CLICK_X_TIMES = 1;
/*     */   
/*     */   public InGame_Court_InvestInEconomy() {
/*  58 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  60 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  62 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  65 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  66 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  68 */     int buttonYPadding = CFG.PADDING * 2;
/*  69 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  70 */     int buttonY = CFG.PADDING;
/*     */     
/*  72 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  74 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*  75 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  77 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.6F);
/*  78 */     int c1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */     
/*  80 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get("ExploitEconomy"), Game_Calendar.IMG_ECONOMY_DOWN, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.encyclopedia).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  83 */             if (InGame_CourtOptions2.idExploitEconomy != InGame_CourtOptions.iActiveID) {
/*  84 */               InGame_CourtOptions.iActiveID = InGame_CourtOptions2.idExploitEconomy;
/*  85 */               InGame_CourtOptions2.disableAllViews();
/*     */               
/*  87 */               Game.menuManager.rebuildInGame_ExploitEconomy();
/*  88 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */               
/*  90 */               InGame_Court.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  96 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  97 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  99 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ExploitEconomy"), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 100 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 101 */             nElements.add(new MenuElement_HoverElement(nData));
/* 102 */             nData.clear();
/*     */             
/* 104 */             float fAverage = 0.0F;
/*     */             
/* 106 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 107 */               fAverage += Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getEconomyWithBonuses();
/*     */             }
/*     */             
/* 110 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": ", CFG.FONT_REGULAR));
/* 111 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(fAverage / Game.getCiv(Game.player.iCivID).getNumOfProvinces(), 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 112 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 113 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/* 114 */             nElements.add(new MenuElement_HoverElement(nData));
/* 115 */             nData.clear();
/*     */             
/* 117 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 122 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/* 125 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 127 */     if (Game.settingsManager.COUNCIL_TIPS) {
/* 128 */       menuElements.add(new Text_Desc2_Special(Game.lang.get("Economy0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2) {
/*     */             protected Color getColor(boolean isActive) {
/* 130 */               return Colors.getColorButton(isActive, getIsHovered());
/*     */             }
/*     */           });
/* 133 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 136 */     buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/* 137 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("", Game_Calendar.IMG_ECONOMY, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.gold).getWidth(), 0)
/*     */         {
/*     */           public String getTextToDraw() {
/* 140 */             if (this.lastValue != InGame_Court_InvestInEconomy.CLICK_X_TIMES) {
/* 141 */               setText("" + Game.lang.get("PerformTheActionXTimes", InGame_Court_InvestInEconomy.CLICK_X_TIMES));
/* 142 */               this.lastValue = InGame_Court_InvestInEconomy.CLICK_X_TIMES;
/*     */             } 
/*     */             
/* 145 */             return this.sText;
/*     */           }
/*     */         });
/* 148 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 150 */     menuElements.add(new ButtonStatsRect("-", buttonX, buttonY, c1W, buttonH)
/*     */         {
/*     */           public void actionElement() {
/* 153 */             InGame_Court_InvestInEconomy.CLICK_X_TIMES--;
/*     */             
/* 155 */             if (InGame_Court_InvestInEconomy.CLICK_X_TIMES < 1) {
/* 156 */               InGame_Court_InvestInEconomy.CLICK_X_TIMES = 1;
/*     */             }
/*     */           }
/*     */         });
/* 160 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 162 */     menuElements.add(new ButtonStatsRect("+", buttonX, buttonY, c1W, buttonH)
/*     */         {
/*     */           public void actionElement() {
/* 165 */             InGame_Court_InvestInEconomy.CLICK_X_TIMES++;
/*     */             
/* 167 */             if (InGame_Court_InvestInEconomy.CLICK_X_TIMES > 9) {
/* 168 */               InGame_Court_InvestInEconomy.CLICK_X_TIMES = 9;
/*     */             }
/*     */           }
/*     */         });
/* 172 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 174 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 176 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 182 */             if (InGame_Court_InvestInEconomy.iSortID == 0) {
/* 183 */               InGame_Court_InvestInEconomy.iSortID = 1;
/*     */             } else {
/* 185 */               InGame_Court_InvestInEconomy.iSortID = 0;
/*     */             } 
/*     */             
/* 188 */             Game.menuManager.rebuildInGame_InvestInEconomy();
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
/* 199 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 200 */             nElements.add(new MenuElement_HoverElement(nData));
/* 201 */             nData.clear();
/*     */             
/* 203 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 206 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 207 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Resource"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 213 */             if (InGame_Court_InvestInEconomy.iSortID == 2) {
/* 214 */               InGame_Court_InvestInEconomy.iSortID = 3;
/*     */             } else {
/* 216 */               InGame_Court_InvestInEconomy.iSortID = 2;
/*     */             } 
/*     */             
/* 219 */             Game.menuManager.rebuildInGame_InvestInEconomy();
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
/* 230 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource"), Colors.HOVER_GOLD));
/* 231 */             nElements.add(new MenuElement_HoverElement(nData));
/* 232 */             nData.clear();
/*     */             
/* 234 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 237 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 238 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Economy"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 244 */             if (InGame_Court_InvestInEconomy.iSortID == 4) {
/* 245 */               InGame_Court_InvestInEconomy.iSortID = 5;
/*     */             } else {
/* 247 */               InGame_Court_InvestInEconomy.iSortID = 4;
/*     */             } 
/*     */             
/* 250 */             Game.menuManager.rebuildInGame_InvestInEconomy();
/* 251 */             Game.menuManager.setVisibleInGame_Court(true);
/* 252 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 257 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 258 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 260 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 261 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 262 */             nElements.add(new MenuElement_HoverElement(nData));
/* 263 */             nData.clear();
/*     */             
/* 265 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 268 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 269 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Cost"), -1, buttonX, buttonY, r1W * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 275 */             if (InGame_Court_InvestInEconomy.iSortID == 6) {
/* 276 */               InGame_Court_InvestInEconomy.iSortID = 7;
/*     */             } else {
/* 278 */               InGame_Court_InvestInEconomy.iSortID = 6;
/*     */             } 
/*     */             
/* 281 */             Game.menuManager.rebuildInGame_InvestInEconomy();
/* 282 */             Game.menuManager.setVisibleInGame_Court(true);
/* 283 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 288 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 289 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 291 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 292 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost"), Colors.HOVER_GOLD));
/* 293 */             nElements.add(new MenuElement_HoverElement(nData));
/* 294 */             nData.clear();
/*     */             
/* 296 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 300 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 303 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.2F);
/* 304 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.2F);
/*     */ 
/*     */     
/* 307 */     List<Integer> tProvinces = new ArrayList<>();
/* 308 */     List<Integer> tProvincesMaxLvl = new ArrayList<>();
/*     */     
/* 310 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 311 */       if (Game.canInvestInEconomy(Game.getCiv(Game.player.iCivID).getProvinceID(i))) {
/* 312 */         tProvincesMaxLvl.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       } else {
/*     */         
/* 315 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 320 */     while (tProvinces.size() > 0) {
/* 321 */       int toAddID = 0;
/*     */       
/* 323 */       if (iSortID == 0) {
/* 324 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 325 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 326 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 330 */       } else if (iSortID == 1) {
/* 331 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 332 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 333 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 337 */       } else if (iSortID == 2) {
/* 338 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 339 */           if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()))) {
/* 340 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 344 */       } else if (iSortID == 3) {
/* 345 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 346 */           if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()))) {
/* 347 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 351 */       } else if (iSortID == 4) {
/* 352 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 353 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses()) {
/* 354 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 358 */       } else if (iSortID == 5) {
/* 359 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 360 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses()) {
/* 361 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 365 */       } else if (iSortID == 6) {
/* 366 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 367 */           if (Game.getInvestCost(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getInvestCost(((Integer)tProvinces.get(o)).intValue())) {
/* 368 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 372 */       } else if (iSortID == 7) {
/* 373 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 374 */           if (Game.getInvestCost(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getInvestCost(((Integer)tProvinces.get(o)).intValue())) {
/* 375 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 380 */       buttonX = paddingLeft;
/*     */       
/* 382 */       menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 385 */               if (Game.iActiveProvince == getCurrent()) {
/* 386 */                 Game.menuManager.hideCourtCiv();
/* 387 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 389 */                 Game.setActiveProvinceID(getCurrent());
/* 390 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 391 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 394 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 396 */                 Game.setActiveProvinceID(getCurrent());
/* 397 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 403 */               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */             }
/*     */           });
/* 406 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 408 */       if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID() >= 0) {
/* 409 */         menuElements.add(new ButtonStatsRectIMG_Resource(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID(), buttonX, buttonY, r0W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void buildElementHover() {
/* 412 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverResource(getCurrent(), getValue1(), false);
/*     */               }
/*     */             });
/*     */       } else {
/* 416 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH));
/*     */       } 
/* 418 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 420 */       menuElements.add(new Text_StaticBG_Economy2("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 423 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 424 */                 boolean out = false;
/*     */                 
/* 426 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 427 */                   for (int i = 0; i < 5; i++) {
/* 428 */                     if (Game.canInvestInEconomy(getCurrent())) {
/* 429 */                       Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 430 */                       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                       return;
/*     */                     } 
/* 433 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 434 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 436 */                       if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 437 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         return;
/*     */                       } 
/* 441 */                       ProvinceDraw.addProvinceDot_Economy(getCurrent());
/* 442 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 447 */                   for (int u = 0; u < InGame_Court_InvestInEconomy.CLICK_X_TIMES; u++) {
/* 448 */                     if (Game.canInvestInEconomy(getCurrent())) {
/* 449 */                       Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 450 */                       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                       return;
/*     */                     } 
/* 453 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 454 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 456 */                       if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 457 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         return;
/*     */                       } 
/* 461 */                       ProvinceDraw.addProvinceDot_Economy(getCurrent());
/* 462 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */                 
/* 467 */                 if (out) {
/* 468 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_InvestInEconomy.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_InvestInEconomy.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 471 */                           return Colors.COLOR_TEXT_ECONOMY;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 480 */               this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(getCurrent(), false);
/*     */             }
/*     */           });
/* 483 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 485 */       menuElements.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2(Game.getInvestCost_Legacy(((Integer)tProvinces.get(toAddID)).intValue()), 10), Images.legacy, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 488 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 489 */                 boolean out = false;
/*     */                 
/* 491 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 492 */                   for (int i = 0; i < 5; i++) {
/* 493 */                     if (Game.canInvestInEconomy(getCurrent())) {
/* 494 */                       Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 495 */                       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                       return;
/*     */                     } 
/* 498 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 499 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 501 */                       if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 502 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         return;
/*     */                       } 
/* 506 */                       ProvinceDraw.addProvinceDot_Economy(getCurrent());
/* 507 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 512 */                   for (int u = 0; u < InGame_Court_InvestInEconomy.CLICK_X_TIMES; u++) {
/* 513 */                     if (Game.canInvestInEconomy(getCurrent())) {
/* 514 */                       Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 515 */                       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                       return;
/*     */                     } 
/* 518 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 519 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 521 */                       if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 522 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         return;
/*     */                       } 
/* 526 */                       ProvinceDraw.addProvinceDot_Economy(getCurrent());
/* 527 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */                 
/* 532 */                 if (out) {
/* 533 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_InvestInEconomy.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_InvestInEconomy.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 536 */                           return Colors.COLOR_TEXT_ECONOMY;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 545 */               this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(getCurrent(), false);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 550 */               if (this.lastValue != Game.getInvestCost_Legacy(this.id) * InGame_Court_InvestInEconomy.CLICK_X_TIMES) {
/* 551 */                 setText("" + CFG.getPrecision2(Game.getInvestCost_Legacy(this.id) * InGame_Court_InvestInEconomy.CLICK_X_TIMES, 10));
/* 552 */                 this.lastValue = Game.getInvestCost_Legacy(this.id) * InGame_Court_InvestInEconomy.CLICK_X_TIMES;
/*     */               } 
/*     */               
/* 555 */               return this.sText;
/*     */             }
/*     */           });
/* 558 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 560 */       menuElements.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2(Game.getInvestCost(((Integer)tProvinces.get(toAddID)).intValue()), 10), Images.gold, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 563 */               if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 564 */                 boolean out = false;
/*     */                 
/* 566 */                 if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 567 */                   for (int i = 0; i < 5; i++) {
/* 568 */                     if (Game.canInvestInEconomy(getCurrent())) {
/* 569 */                       Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 570 */                       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                       return;
/*     */                     } 
/* 573 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 574 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 576 */                       if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 577 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         return;
/*     */                       } 
/* 581 */                       ProvinceDraw.addProvinceDot_Economy(getCurrent());
/* 582 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 587 */                   for (int u = 0; u < InGame_Court_InvestInEconomy.CLICK_X_TIMES; u++) {
/* 588 */                     if (Game.canInvestInEconomy(getCurrent())) {
/* 589 */                       Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 590 */                       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(getCurrent()), 10), Game_Calendar.IMG_ECONOMY);
/*     */                       return;
/*     */                     } 
/* 593 */                     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(getCurrent())) {
/* 594 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(getCurrent()), 100), Images.legacy);
/*     */                     } else {
/* 596 */                       if (!Game.getProvince(getCurrent()).addInvestInProvince()) {
/* 597 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         return;
/*     */                       } 
/* 601 */                       ProvinceDraw.addProvinceDot_Economy(getCurrent());
/* 602 */                       out = true;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */                 
/* 607 */                 if (out) {
/* 608 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_InvestInEconomy.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_InvestInEconomy.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 611 */                           return Colors.COLOR_TEXT_ECONOMY;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 620 */               this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(getCurrent(), false);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 625 */               if (this.lastValue != Game.getInvestCost(this.id) * InGame_Court_InvestInEconomy.CLICK_X_TIMES) {
/* 626 */                 setText("" + CFG.getPrecision2(Game.getInvestCost(this.id) * InGame_Court_InvestInEconomy.CLICK_X_TIMES, 10));
/* 627 */                 this.lastValue = Game.getInvestCost(this.id) * InGame_Court_InvestInEconomy.CLICK_X_TIMES;
/*     */               } 
/*     */               
/* 630 */               return this.sText;
/*     */             }
/*     */           });
/* 633 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 635 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 639 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("MaximumEconomy"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void buildElementHover() {
/* 642 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 643 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 645 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Economy1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 646 */             nElements.add(new MenuElement_HoverElement(nData));
/* 647 */             nData.clear();
/*     */             
/* 649 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 652 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 654 */     if (tProvincesMaxLvl.size() == 0) {
/* 655 */       buttonY += CFG.PADDING;
/* 656 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 657 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 660 */       buttonX = Images.boxTitleBORDERWIDTH;
/* 661 */       r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/* 662 */       r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */       
/* 664 */       menuElements.add(new Text_TitleBlue(Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 670 */               if (InGame_Court_InvestInEconomy.iSortID == 0) {
/* 671 */                 InGame_Court_InvestInEconomy.iSortID = 1;
/*     */               } else {
/* 673 */                 InGame_Court_InvestInEconomy.iSortID = 0;
/*     */               } 
/*     */               
/* 676 */               Game.menuManager.rebuildInGame_InvestInEconomy();
/* 677 */               Game.menuManager.setVisibleInGame_Court(true);
/* 678 */               InGame_Court.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 683 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 684 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 686 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 687 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 688 */               nElements.add(new MenuElement_HoverElement(nData));
/* 689 */               nData.clear();
/*     */               
/* 691 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 694 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 695 */       menuElements.add(new Text_TitleBlue(Game.lang.get("Resource"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 701 */               if (InGame_Court_InvestInEconomy.iSortID == 2) {
/* 702 */                 InGame_Court_InvestInEconomy.iSortID = 3;
/*     */               } else {
/* 704 */                 InGame_Court_InvestInEconomy.iSortID = 2;
/*     */               } 
/*     */               
/* 707 */               Game.menuManager.rebuildInGame_InvestInEconomy();
/* 708 */               Game.menuManager.setVisibleInGame_Court(true);
/* 709 */               InGame_Court.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 714 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 715 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 717 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 718 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource"), Colors.HOVER_GOLD));
/* 719 */               nElements.add(new MenuElement_HoverElement(nData));
/* 720 */               nData.clear();
/*     */               
/* 722 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 725 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 726 */       menuElements.add(new Text_TitleBlue(Game.lang.get("Economy"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 732 */               if (InGame_Court_InvestInEconomy.iSortID == 4) {
/* 733 */                 InGame_Court_InvestInEconomy.iSortID = 5;
/*     */               } else {
/* 735 */                 InGame_Court_InvestInEconomy.iSortID = 4;
/*     */               } 
/*     */               
/* 738 */               Game.menuManager.rebuildInGame_InvestInEconomy();
/* 739 */               Game.menuManager.setVisibleInGame_Court(true);
/* 740 */               InGame_Court.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 745 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 746 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 748 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 749 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 750 */               nElements.add(new MenuElement_HoverElement(nData));
/* 751 */               nData.clear();
/*     */               
/* 753 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 756 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 757 */       menuElements.add(new Text_TitleBlue(Game.lang.get("GrowthRate"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 763 */               if (InGame_Court_InvestInEconomy.iSortID == 6) {
/* 764 */                 InGame_Court_InvestInEconomy.iSortID = 7;
/*     */               } else {
/* 766 */                 InGame_Court_InvestInEconomy.iSortID = 6;
/*     */               } 
/*     */               
/* 769 */               Game.menuManager.rebuildInGame_InvestInEconomy();
/* 770 */               Game.menuManager.setVisibleInGame_Court(true);
/* 771 */               InGame_Court.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 776 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 777 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 779 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 780 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GrowthRate"), Colors.HOVER_GOLD));
/* 781 */               nElements.add(new MenuElement_HoverElement(nData));
/* 782 */               nData.clear();
/*     */               
/* 784 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 788 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 789 */       r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 790 */       r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */       
/* 792 */       while (tProvincesMaxLvl.size() > 0) {
/* 793 */         int toAddID = 0;
/*     */         
/* 795 */         if (iSortID == 0) {
/* 796 */           for (int o = 1; o < tProvincesMaxLvl.size(); o++) {
/* 797 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvincesMaxLvl.get(o)).intValue()).getProvinceName())) {
/* 798 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 802 */         } else if (iSortID == 1) {
/* 803 */           for (int o = 1; o < tProvincesMaxLvl.size(); o++) {
/* 804 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvincesMaxLvl.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getProvinceName())) {
/* 805 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 809 */         } else if (iSortID == 2) {
/* 810 */           for (int o = 1; o < tProvincesMaxLvl.size(); o++) {
/* 811 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvincesMaxLvl.get(o)).intValue()).getResourceID()))) {
/* 812 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 816 */         } else if (iSortID == 3) {
/* 817 */           for (int o = 1; o < tProvincesMaxLvl.size(); o++) {
/* 818 */             if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvincesMaxLvl.get(o)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getResourceID()))) {
/* 819 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 823 */         } else if (iSortID == 4) {
/* 824 */           for (int o = 1; o < tProvincesMaxLvl.size(); o++) {
/* 825 */             if (Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getEconomyWithBonuses() < Game.getProvince(((Integer)tProvincesMaxLvl.get(o)).intValue()).getEconomyWithBonuses()) {
/* 826 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 830 */         } else if (iSortID == 5) {
/* 831 */           for (int o = 1; o < tProvincesMaxLvl.size(); o++) {
/* 832 */             if (Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getEconomyWithBonuses() > Game.getProvince(((Integer)tProvincesMaxLvl.get(o)).intValue()).getEconomyWithBonuses()) {
/* 833 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 837 */         } else if (iSortID == 6) {
/* 838 */           for (int o = 1; o < tProvincesMaxLvl.size(); o++) {
/* 839 */             if (Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getGrowthRateWithBonuses() < Game.getProvince(((Integer)tProvincesMaxLvl.get(o)).intValue()).getGrowthRateWithBonuses()) {
/* 840 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 844 */         } else if (iSortID == 7) {
/* 845 */           for (int o = 1; o < tProvincesMaxLvl.size(); o++) {
/* 846 */             if (Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getGrowthRateWithBonuses() > Game.getProvince(((Integer)tProvincesMaxLvl.get(o)).intValue()).getGrowthRateWithBonuses()) {
/* 847 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 852 */         buttonX = paddingLeft;
/*     */         
/* 854 */         menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvincesMaxLvl.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 857 */                 if (Game.iActiveProvince == getCurrent()) {
/* 858 */                   Game.menuManager.hideCourtCiv();
/* 859 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                   
/* 861 */                   Game.setActiveProvinceID(getCurrent());
/* 862 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 863 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 866 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 868 */                   Game.setActiveProvinceID(getCurrent());
/* 869 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */             });
/* 873 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 875 */         if (Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getResourceID() >= 0) {
/* 876 */           menuElements.add(new ButtonStatsRectIMG_Resource(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getResourceID()), Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getResourceID(), buttonX, buttonY, r0W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvincesMaxLvl.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 879 */                   this.menuElementHover = InGame_ProvinceInfo.getHoverResource(getCurrent(), getValue1(), false);
/*     */                 }
/*     */               });
/*     */         } else {
/* 883 */           menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH));
/*     */         } 
/* 885 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 887 */         menuElements.add(new Text_StaticBG_Economy("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getEconomyWithBonuses(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvincesMaxLvl.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {}
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 893 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(getCurrent(), false);
/*     */               }
/*     */             });
/* 896 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 898 */         menuElements.add(new Text_StaticBG_GrowthRate("" + Game.getProvince(((Integer)tProvincesMaxLvl.get(toAddID)).intValue()).getGrowthRateWithBonuses() + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvincesMaxLvl.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 901 */                 if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 902 */                   boolean out = false;
/*     */                   
/* 904 */                   if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 905 */                     for (int i = 0; i < 5; i++) {
/* 906 */                       if (!Game.getProvince(getCurrent()).addIncreaseGrowthRateInProvince()) {
/* 907 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(getCurrent()), 100), Images.gold);
/*     */                         
/*     */                         break;
/*     */                       } 
/* 911 */                       ProvinceDraw.addProvinceDot_GrowthRate(getCurrent());
/* 912 */                       out = true;
/*     */                     
/*     */                     }
/*     */                   
/*     */                   }
/* 917 */                   else if (!Game.getProvince(getCurrent()).addIncreaseGrowthRateInProvince()) {
/* 918 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(getCurrent()), 100), Images.gold);
/*     */                   } else {
/*     */                     
/* 921 */                     ProvinceDraw.addProvinceDot_GrowthRate(getCurrent());
/* 922 */                     out = true;
/*     */                   } 
/*     */ 
/*     */                   
/* 926 */                   if (out) {
/* 927 */                     MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_InvestInEconomy.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_InvestInEconomy.this.getMenuPosY(), getWidth(), getHeight())
/*     */                         {
/*     */                           public Color getColor() {
/* 930 */                             return Colors.COLOR_POPULATION;
/*     */                           }
/*     */                         });
/*     */                   }
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 939 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(getCurrent(), false, true);
/*     */               }
/*     */             });
/* 942 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 944 */         tProvincesMaxLvl.remove(toAddID);
/*     */       } 
/*     */     } 
/*     */     
/* 948 */     menuY += InGame_CourtOptions.menuH;
/* 949 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 951 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 953 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 955 */     this.drawScrollPositionAlways = false;
/*     */     
/* 957 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("InvestInEconomy"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 962 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 963 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 966 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 967 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 968 */     ImageManager.getImage(Images.civOptionsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civOptionsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civOptionsOver).getHeight()));
/*     */     
/* 970 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 975 */     super.setVisible(visible);
/* 976 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 977 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 982 */     super.onHovered();
/* 983 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_InvestInEconomy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */