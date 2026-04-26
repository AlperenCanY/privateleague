/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menusInGame.AtomicNukes.InGame_Nukes;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_Budget;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_InvestInEconomy;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_CurrentSituation
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  43 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_CurrentSituation() {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  49 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  51 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  53 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  54 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  56 */     int buttonYPadding = CFG.PADDING * 2;
/*  57 */     int buttonY = buttonYPadding;
/*     */     
/*  59 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT2 : CFG.BUTTON_HEIGHT3;
/*  60 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4;
/*  61 */     int iRow = 0;
/*     */     
/*  63 */     if (Game.player.currSituation.noActiveResearch) {
/*  64 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("NoActiveResearch"), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/*  67 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*  68 */               Game.menuManager.rebuildInGame_TechnologyChoose(false, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/*  73 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  74 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  76 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ChooseResearch"), Colors.HOVER_GOLD));
/*  77 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  78 */               nElements.add(new MenuElement_HoverElement(nData));
/*  79 */               nData.clear();
/*     */               
/*  81 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/*  84 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/*  87 */     if (Game.player.currSituation.maxAmountOfGold) {
/*  88 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("MaximumAmountOfGold"), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/*  91 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */               
/*  93 */               InGame_Court_InvestInEconomy.CLICK_X_TIMES = 1;
/*     */               
/*  95 */               InGame_Court.iActiveCivID = Game.player.iCivID;
/*     */               
/*  97 */               Game.menuManager.rebuildInGame_InvestInEconomy();
/*  98 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 103 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 104 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 106 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("InvestInEconomy"), Colors.HOVER_GOLD));
/* 107 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 108 */               nElements.add(new MenuElement_HoverElement(nData));
/* 109 */               nData.clear();
/*     */               
/* 111 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumAmountOfGold") + ": ", CFG.FONT_REGULAR_SMALL));
/* 112 */               nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fGold, 1) + " / " + CFG.getPrecision2(Game.getMaxAmountOfGold(Game.player.iCivID), 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 113 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 114 */               nElements.add(new MenuElement_HoverElement(nData));
/* 115 */               nData.clear();
/*     */ 
/*     */               
/* 118 */               nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.budget.MAX_AMOUNT_OF_GOLD_MIN, 1) + " + " + Game.lang.get("TotalIncome") + " * " + CFG.getPrecision2(GameValues.budget.MAX_AMOUNT_OF_GOLD_PER_INCOME, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 119 */               nElements.add(new MenuElement_HoverElement(nData));
/* 120 */               nData.clear();
/*     */ 
/*     */               
/* 123 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 126 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 153 */     if (Game.player.currSituation.chooseRivals) {
/* 154 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("ChooseYourRivals") + ": " + (Game.getCiv(Game.player.iCivID)).diplomacy.rivals.size() + "/" + GameValues.rivals.RIVALS_LIMIT, Images.rivals, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 157 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */               
/* 159 */               InGame_Civ.actionRivals();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 164 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 165 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 167 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ChooseYourRivals"), Colors.HOVER_GOLD));
/* 168 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rivals, CFG.PADDING, 0));
/* 169 */               nElements.add(new MenuElement_HoverElement(nData));
/* 170 */               nData.clear();
/*     */               
/* 172 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 175 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 178 */     if (Game.player.currSituation.newLawAvailable) {
/* 179 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Law") + ": " + Game.lang.get("Unlocked"), Images.law, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 182 */               InGame_Court.iActiveCivID = Game.player.iCivID;
/*     */               
/* 184 */               Game.menuManager.rebuildInGame_LawsCourt();
/* 185 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 190 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 191 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 193 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Law") + ": ", CFG.FONT_REGULAR_SMALL));
/* 194 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear("" + Game.lang.get("Unlocked"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 195 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.law, CFG.PADDING, 0));
/* 196 */               nElements.add(new MenuElement_HoverElement(nData));
/* 197 */               nData.clear();
/*     */               
/* 199 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 202 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 205 */     if (Game.player.currSituation.availableAdvantage) {
/* 206 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("AdvantagePoints") + ": " + Game.getCiv(Game.player.iCivID).getAdvantagePoints(), Images.advantages, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 209 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/* 210 */               Game.menuManager.rebuildInGame_CivilizationAdvantages(Game.player.iCivID);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 215 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 216 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 218 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivilizationAdvantages"), Colors.HOVER_GOLD));
/* 219 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/* 220 */               nElements.add(new MenuElement_HoverElement(nData));
/* 221 */               nData.clear();
/*     */               
/* 223 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 226 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 229 */     if (Game.player.currSituation.highInflation) {
/* 230 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("HighInflation"), Images.inflation, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 233 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/* 234 */               Game.menuManager.rebuildInGame_Budget();
/* 235 */               Game.menuManager.setVisibleInGame_Budget(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 240 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 241 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 243 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Budget"), Colors.HOVER_GOLD));
/* 244 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 245 */               nElements.add(new MenuElement_HoverElement(nData));
/* 246 */               nData.clear();
/*     */               
/* 248 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Inflation") + ": ", CFG.FONT_REGULAR_SMALL));
/* 249 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getInflation() * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 250 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.inflation, CFG.PADDING, 0));
/* 251 */               nElements.add(new MenuElement_HoverElement(nData));
/* 252 */               nData.clear();
/*     */               
/* 254 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 257 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 260 */     if (Game.player.currSituation.nonCoreProvinces) {
/* 261 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("NonCoreProvince"), Images.core, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 264 */               InGame_Court.iActiveCivID = Game.player.iCivID;
/*     */               
/* 266 */               Game.menuManager.rebuildInGame_Core();
/* 267 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 272 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 273 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 275 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CoreConstruction"), Colors.HOVER_GOLD));
/* 276 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.core, CFG.PADDING, 0));
/* 277 */               nElements.add(new MenuElement_HoverElement(nData));
/* 278 */               nData.clear();
/*     */               
/* 280 */               int numProvinces = 0;
/*     */               
/* 282 */               for (int i = Game.getCiv(Game.player.iCivID).getNumOfProvinces() - 1; i >= 0; i--) {
/* 283 */                 if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && !Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).haveACore(Game.player.iCivID) && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).coreCreation == null) {
/* 284 */                   numProvinces++;
/*     */                 }
/*     */               } 
/*     */               
/* 288 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 289 */               nData.add(new MenuElement_HoverElement_Type_Text("" + numProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 290 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.core, CFG.PADDING, 0));
/* 291 */               nElements.add(new MenuElement_HoverElement(nData));
/* 292 */               nData.clear();
/*     */               
/* 294 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 297 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 300 */     if (Game.player.currSituation.differentReligionProvinces) {
/* 301 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("DifferentReligion"), Images.religion, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 304 */               InGame_Court.iActiveCivID = Game.player.iCivID;
/*     */               
/* 306 */               Game.menuManager.rebuildInGame_Religion();
/* 307 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 312 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 313 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 315 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DifferentReligion"), Colors.HOVER_GOLD));
/* 316 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 317 */               nElements.add(new MenuElement_HoverElement(nData));
/* 318 */               nData.clear();
/*     */               
/* 320 */               int numProvinces = 0;
/*     */               
/* 322 */               for (int i = Game.getCiv(Game.player.iCivID).getNumOfProvinces() - 1; i >= 0; i--) {
/* 323 */                 if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).religionConversion == null) {
/* 324 */                   numProvinces++;
/*     */                 }
/*     */               } 
/*     */               
/* 328 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 329 */               nData.add(new MenuElement_HoverElement_Type_Text("" + numProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 330 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 331 */               nElements.add(new MenuElement_HoverElement(nData));
/* 332 */               nData.clear();
/*     */               
/* 334 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 337 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 340 */     if (Game.player.currSituation.availableCivilizationLegacy) {
/* 341 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("AvailableCivilizationLegacy"), Images.legacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 344 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */               
/* 346 */               InGame_Legacies.iActiveCivID = Game.player.iCivID;
/*     */               
/* 348 */               Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME_LEGACIES);
/* 349 */               Game.menuManager.setOrderOfMenu_InGameLegacies();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 354 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 355 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 357 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivilizationLegacy"), Colors.HOVER_GOLD));
/* 358 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.legacy, CFG.PADDING, 0));
/* 359 */               nElements.add(new MenuElement_HoverElement(nData));
/* 360 */               nData.clear();
/*     */               
/* 362 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 365 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 368 */     if (Game.player.currSituation.noAdvisor > 0) {
/* 369 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("NoAdvisor"), Images.skill, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 372 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */               
/* 374 */               InGame.action1();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 379 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 380 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 382 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/* 383 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/* 384 */               nElements.add(new MenuElement_HoverElement(nData));
/* 385 */               nData.clear();
/*     */               
/* 387 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 390 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 393 */     if (Game.player.currSituation.promoteAdvisor > 0) {
/* 394 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("PromoteAdvisor"), Images.skill, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 397 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */               
/* 399 */               InGame.action1();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 404 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 405 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 407 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/* 408 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/* 409 */               nElements.add(new MenuElement_HoverElement(nData));
/* 410 */               nData.clear();
/*     */               
/* 412 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 415 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 418 */     if (Game.player.currSituation.lackOfGeneral) {
/* 419 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("LackOfGeneral"), Images.general, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 422 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/* 423 */               Game.menuManager.rebuildInGame_Armies(true, false);
/* 424 */               Game.menuManager.setVisibleInGame_Armies(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 429 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 430 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 432 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Armies"), Colors.HOVER_GOLD));
/* 433 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 434 */               nElements.add(new MenuElement_HoverElement(nData));
/* 435 */               nData.clear();
/*     */               
/* 437 */               for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).iArmyPositionSize; i++) {
/* 438 */                 for (int j = 0; j < Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmySize(); j++) {
/* 439 */                   if ((Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).civID == Game.player.iCivID && 
/* 440 */                     (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral == null) {
/* 441 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Army") + ": ", CFG.FONT_REGULAR_SMALL));
/* 442 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince((Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).provinceID).getProvinceName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 443 */                     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 444 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 445 */                     nData.clear();
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */ 
/*     */               
/* 451 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 454 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 457 */     if (Game.player.currSituation.upgradeCapitalCity) {
/* 458 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("UpgradeCapitalCity"), Images.capital, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 461 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/* 462 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*     */               
/*     */               }
/* 465 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/* 466 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/* 468 */                 Game.menuManager.rebuildInGame_UpgradeCapital();
/*     */               } 
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 475 */               this.menuElementHover = InGame_Court_Government.getHoverCapitalCity();
/*     */             }
/*     */           });
/* 478 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 481 */     if (Game.player.currSituation.upgradeSupremeCourt) {
/* 482 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("UpgradeSupremeCourt"), Images.stability, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 485 */               if (Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(Game.player.iCivID)) {
/* 486 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), Images.stability);
/*     */               
/*     */               }
/* 489 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 4) {
/* 490 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/* 492 */                 Game.menuManager.rebuildInGame_UpgradeSupremeCourt();
/*     */               } 
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 499 */               this.menuElementHover = InGame_Budget.getHoverCorruption();
/*     */             }
/*     */           });
/* 502 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 505 */     if (Game.player.currSituation.militaryAcademyCanBeUpgraded) {
/* 506 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("UpgradeMilitaryAcademy"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */ 
/*     */             
/*     */             public void actionElement()
/*     */             {
/* 512 */               InGame_Court.iActiveCivID = Game.player.iCivID;
/*     */               
/* 514 */               Game.menuManager.rebuildInGame_Government();
/* 515 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 520 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 521 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 523 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LandUnits"), Colors.HOVER_GOLD));
/* 524 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 525 */               nElements.add(new MenuElement_HoverElement(nData));
/* 526 */               nData.clear();
/*     */               
/* 528 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 531 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 534 */     if (Game.player.currSituation.militaryAcademyForGeneralsCanBeUpgraded) {
/* 535 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("UpgradeMilitaryAcademyForGenerals"), Images.general, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 538 */               InGame_Generals.backButton = false;
/* 539 */               Game.menuManager.rebuildInGame_Generals();
/* 540 */               Game.menuManager.setVisibleInGame_Generals(true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 545 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 546 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 548 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MilitaryAcademyForGenerals"), Colors.HOVER_GOLD));
/* 549 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.general, CFG.PADDING, 0));
/* 550 */               nElements.add(new MenuElement_HoverElement(nData));
/* 551 */               nData.clear();
/*     */               
/* 553 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 556 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 559 */     if (Game.player.currSituation.upgradeNuclearReactor) {
/* 560 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("UpgradeNuclearReactor"), Images.nuke, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 563 */               if (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() >= Game.getNuclearReactor_MaxLvl(Game.player.iCivID)) {
/* 564 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID), Images.nuke);
/*     */               
/*     */               }
/* 567 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 5) {
/* 568 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/* 570 */                 Game.menuManager.rebuildInGame_UpgradeNuclearReactor();
/*     */               } 
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 577 */               this.menuElementHover = InGame_Nukes.getHoverNuclearReactor();
/*     */             }
/*     */           });
/* 580 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 583 */     if (Game.player.currSituation.wonderCanBeBuilt) {
/* 584 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("AWonderCanBeBuilt"), Images.mapModesWonders, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, tIconMaxW, (iRow++ % 2 == 0))
/*     */           {
/*     */             public void actionElement() {
/* 587 */               Game.menuManager.rebuildInGame_CurrentSituation_Wonders();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 592 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 593 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 595 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Wonders"), Colors.HOVER_GOLD));
/* 596 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mapModesWonders, CFG.PADDING, 0));
/* 597 */               nElements.add(new MenuElement_HoverElement(nData));
/* 598 */               nData.clear();
/*     */               
/* 600 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 603 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 606 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 608 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 610 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter2("", false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 613 */             return InGame_CurrentSituation.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 618 */             return Game.player.iCivID;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 625 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 626 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 629 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 630 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 631 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 633 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 638 */     super.updateLanguage();
/*     */     
/* 640 */     getTitle().setText(Game.lang.get("CurrentSituation"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 645 */     super.setVisible(visible);
/* 646 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_CurrentSituation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */