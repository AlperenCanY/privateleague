/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral_Assign;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageFull;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle_General;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Generals
/*     */   extends Menu
/*     */ {
/*  53 */   public static int assignProvinceID = 0;
/*  54 */   public static String assignArmyKey = "";
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  57 */   public static long lTime = 0L;
/*     */   
/*     */   public static boolean backButton = false;
/*     */   
/*     */   public InGame_Generals() {
/*  62 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  64 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  65 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  67 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  69 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  70 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  72 */     int buttonYPadding = CFG.PADDING * 2;
/*  73 */     int buttonY = 0;
/*  74 */     int buttonX = paddingLeft;
/*     */     
/*  76 */     int leftW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 3 / 5;
/*  77 */     int rightW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 2 / 5;
/*  78 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  80 */     int maxIconWidth = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth();
/*     */     
/*  82 */     buttonY += CFG.PADDING;
/*     */     
/*  84 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(backButton ? Game.lang.get("Back") : Game.lang.get("Close"), backButton ? Game_Calendar.IMG_MANPOWER : Images.x, buttonX, buttonY, leftW, buttonH, maxIconWidth, 0, true)
/*     */         {
/*     */           public void actionElement() {
/*  87 */             if (InGame_Generals.backButton) {
/*  88 */               InGame.action3();
/*     */             } else {
/*     */               
/*  91 */               Game.menuManager.setVisibleInGame_Generals(false);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  97 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  98 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 100 */             if (InGame_Generals.backButton) {
/* 101 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 102 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*     */             } else {
/* 104 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Close"), Colors.HOVER_GOLD));
/* 105 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.x, CFG.PADDING, 0));
/*     */             } 
/* 107 */             nElements.add(new MenuElement_HoverElement(nData));
/* 108 */             nData.clear();
/*     */             
/* 110 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */     
/* 114 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + Game.getCiv(Game.player.iCivID).getTotalGenerals(), Images.general, buttonX + leftW + CFG.PADDING, buttonY, rightW, buttonH, maxIconWidth, 0)
/*     */         {
/*     */           public void actionElement() {
/* 117 */             if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 118 */               Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*     */             } else {
/*     */               
/* 121 */               Game.menuManager.rebuildInGame_GeneralRecruit();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 127 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 128 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 130 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RecruitGeneral"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 131 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.general, CFG.PADDING, 0));
/* 132 */             nElements.add(new MenuElement_HoverElement(nData));
/* 133 */             nData.clear();
/*     */             
/* 135 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Generals") + ": ", CFG.FONT_REGULAR_SMALL));
/* 136 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getTotalGenerals(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 137 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 138 */             nElements.add(new MenuElement_HoverElement(nData));
/* 139 */             nData.clear();
/*     */             
/* 141 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnassignedGenerals") + ": ", CFG.FONT_REGULAR_SMALL));
/* 142 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getGeneralsNotAssignedSize(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 143 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 144 */             nElements.add(new MenuElement_HoverElement(nData));
/* 145 */             nData.clear();
/*     */             
/* 147 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 148 */             nElements.add(new MenuElement_HoverElement(nData));
/* 149 */             nData.clear();
/*     */             
/* 151 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryAcademyForGenerals"), CFG.FONT_BOLD_SMALL));
/* 152 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 153 */             nElements.add(new MenuElement_HoverElement(nData));
/* 154 */             nData.clear();
/*     */             
/* 156 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR_SMALL));
/* 157 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 158 */             nElements.add(new MenuElement_HoverElement(nData));
/* 159 */             nData.clear();
/*     */             
/* 161 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 164 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 166 */     int statsY = buttonY;
/* 167 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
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
/* 231 */     buttonX = paddingLeft;
/* 232 */     int buttonGeneralWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 2;
/*     */     
/* 234 */     menuElements.add(new ButtonGame(Game.lang.get("RecruitGeneral"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 237 */             if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 238 */               Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*     */             } else {
/*     */               
/* 241 */               Game.menuManager.rebuildInGame_GeneralRecruit();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 247 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 248 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 250 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RecruitGeneral"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 251 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.general, CFG.PADDING, 0));
/* 252 */             nElements.add(new MenuElement_HoverElement(nData));
/* 253 */             nData.clear();
/*     */             
/* 255 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 258 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 260 */     boolean assignedGenerals = false;
/*     */     int i;
/* 262 */     for (i = 0; i < (Game.getCiv(Game.player.iCivID)).iArmyPositionSize; i++) {
/* 263 */       for (int j = 0; j < Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmySize(); j++) {
/* 264 */         if (Game.player.iCivID == (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).civID && (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral != null) {
/* 265 */           assignedGenerals = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 270 */       if (assignedGenerals) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 275 */     if ((Game.getCiv(Game.player.iCivID)).iGeneralsSize == 0 && !assignedGenerals) {
/* 276 */       menuElements.add(new Text_StaticBG(Game.lang.get("NoGenerals") + ".", CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, ImageManager.getImage(Images.generalFrameBattle).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 277 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/* 280 */     menuElements.add(new Text_Title_v2(Game.lang.get("UnassignedGenerals"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 281 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 283 */     if ((Game.getCiv(Game.player.iCivID)).iGeneralsSize > 0) {
/* 284 */       for (i = 0; i < (Game.getCiv(Game.player.iCivID)).iGeneralsSize; i++) {
/* 285 */         menuElements.add(new ButtonArmyGeneral_Assign(buttonX, buttonY, buttonGeneralWidth, 
/*     */               
/* 287 */               (Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i)).n, Game.player.iCivID, 
/*     */               
/* 289 */               Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i).getAttack(), 
/* 290 */               Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i).getDefense(), 
/* 291 */               (Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i)).g, 
/* 292 */               (Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i)).d, 
/* 293 */               (Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i)).m, 
/* 294 */               (Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i)).y, false, 
/* 295 */               (Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i)).key, 
/* 296 */               (Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i)).sI, 
/* 297 */               Game.getCiv(Game.player.iCivID).getGeneralNotAssigned(i).getCombatExperience()));
/*     */         
/* 299 */         if (i % 2 == 1) {
/* 300 */           buttonX = paddingLeft;
/* 301 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } else {
/*     */           
/* 304 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 309 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 310 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 313 */     buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 315 */     if (assignedGenerals) {
/* 316 */       menuElements.add(new Text_Title_v2(Game.lang.get("GeneralsCommandingArmies"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 317 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/* 320 */     buttonX = paddingLeft;
/*     */     int addedGenerals;
/* 322 */     for (i = 0, addedGenerals = 0; i < (Game.getCiv(Game.player.iCivID)).iArmyPositionSize; i++) {
/* 323 */       for (int j = 0; j < Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmySize(); j++) {
/* 324 */         if (Game.player.iCivID == (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).civID && 
/* 325 */           Game.getCiv(Game.player.iCivID).getArmyPositionKey(i).equals((Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).key) && 
/* 326 */           (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral != null) {
/*     */           
/* 328 */           menuElements.add(new ButtonArmyGeneral_Assign(buttonX, buttonY, buttonGeneralWidth, 
/*     */                 
/* 330 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.n, Game.player.iCivID, 
/*     */                 
/* 332 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.getAttack(), 
/* 333 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.getDefense(), 
/* 334 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.g, 
/* 335 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.d, 
/* 336 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.m, 
/* 337 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.y, false, 
/* 338 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.key, 
/* 339 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.sI, 
/* 340 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.getCombatExperience()));
/*     */           
/* 342 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */           
/* 346 */           int statW2 = menuWidth - buttonX - paddingLeft;
/* 347 */           int statH2 = (ButtonArmyGeneral_Assign.getButtonHeight() - CFG.PADDING * 2) / 3;
/* 348 */           statsY = buttonY;
/*     */           
/* 350 */           menuElements.add(new Text_StaticBG_RulerTitle_General("" + Game.getProvince((Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).provinceID).getProvinceName(), buttonX, statsY, statW2, statH2, (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).key, (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).provinceID, (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).civID)
/*     */               {
/*     */                 public void buildElementHover() {
/* 353 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 354 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 356 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Army") + ": ", CFG.FONT_BOLD));
/* 357 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear("" + getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 358 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 359 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 360 */                   nData.clear();
/*     */                   
/* 362 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 367 */                   int nArmyID = Game.getProvince(this.iProvinceID).getArmyKeyID(this.key);
/*     */                   
/* 369 */                   if (nArmyID < 0) {
/* 370 */                     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 371 */                       int outID = Game.getProvince(i).getArmyKeyID(this.key, this.iCivID);
/*     */                       
/* 373 */                       if (outID >= 0) {
/* 374 */                         this.iProvinceID = i;
/* 375 */                         nArmyID = outID;
/*     */                         
/*     */                         break;
/*     */                       } 
/*     */                     } 
/*     */                   }
/* 381 */                   if (nArmyID >= 0) {
/* 382 */                     if (Game.activeArmySize == 1 && ((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals((Game.getProvince(this.iProvinceID).getArmy(nArmyID)).key)) {
/* 383 */                       Game.mapCoords.centerToProvinceID(this.iProvinceID);
/*     */                     } else {
/*     */                       
/* 386 */                       Game.clearActiveArmy();
/*     */                       
/* 388 */                       Game.HoveredArmy nHA = new Game.HoveredArmy();
/*     */                       
/* 390 */                       nHA.key = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).key;
/* 391 */                       nHA.iCivID = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).civID;
/* 392 */                       nHA.iProvinceID = this.iProvinceID;
/* 393 */                       nHA.iArmyID = nArmyID;
/*     */                       
/* 395 */                       Game.addActiveArmy(nHA);
/* 396 */                       ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*     */                       
/* 398 */                       if (!Game.getProvince(this.iProvinceID).getDrawProvince()) {
/* 399 */                         Game.mapCoords.centerToProvinceID(this.iProvinceID);
/*     */                       }
/*     */                     } 
/*     */                     
/* 403 */                     if (Game.menuManager.getVisibleInGame_Generals()) {
/* 404 */                       Game.menuManager.setVisibleInGame_Generals(false);
/*     */                     }
/*     */                     
/* 407 */                     if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 408 */                       Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */               });
/* 413 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 415 */           menuElements.add(new ButtonStatsRectIMG(
/* 416 */                 CFG.getNumberWithSpaces("" + (Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).iArmy), Game_Calendar.IMG_MANPOWER, buttonX, statsY, statW2, statH2, maxIconW)
/*     */               {
/*     */ 
/*     */                 
/*     */                 public void buildElementHover()
/*     */                 {
/* 422 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 423 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 425 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmySize") + ": ", CFG.FONT_REGULAR_SMALL));
/* 426 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 427 */                   nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 428 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 429 */                   nData.clear();
/*     */                   
/* 431 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 434 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 436 */           menuElements.add(new ButtonStatsRectIMG(
/* 437 */                 CFG.getPrecision2((Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(j)).fMaintenanceCost, 100), Images.gold, buttonX, statsY, statW2, statH2, maxIconW)
/*     */               {
/*     */ 
/*     */                 
/*     */                 public void buildElementHover()
/*     */                 {
/* 443 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 444 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 446 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyMaintenance") + ": ", CFG.FONT_REGULAR_SMALL));
/* 447 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 448 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.armyMaintenance, CFG.PADDING, 0));
/* 449 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 450 */                   nData.clear();
/*     */                   
/* 452 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 455 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */           
/* 458 */           buttonX = paddingLeft;
/* 459 */           buttonY += ButtonArmyGeneral_Assign.getButtonHeight() + CFG.PADDING;
/*     */           
/* 461 */           addedGenerals++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 468 */     if (menuElements.size() > 0) {
/* 469 */       buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     }
/*     */ 
/*     */     
/* 473 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 475 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 477 */     initMenu((MenuTitle)new MenuTitleIMG("", false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 480 */             return InGame_Generals.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 484 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 489 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 490 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 493 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 494 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 495 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.recruitArmyOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */     
/* 497 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 502 */     super.updateLanguage();
/*     */     
/* 504 */     getTitle().setText(Game.lang.get("Generals"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 509 */     super.setVisible(visible);
/* 510 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverMilitaryAcademyForGenerals() {
/* 514 */     return getHoverMilitaryAcademyForGenerals(true, Game.player.iCivID);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverMilitaryAcademyForGenerals(boolean showUpgrade, int iCivID) {
/* 518 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 519 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 521 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("MilitaryAcademyForGenerals"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */     
/* 523 */     nElements.add(new MenuElement_HoverElement(nData));
/* 524 */     nData.clear();
/*     */     
/* 526 */     nData.add(new MenuElement_HoverElement_Type_ImageFull(Images.armyGeneralAcademyBig, 0, 0));
/* 527 */     nElements.add(new MenuElement_HoverElement(nData));
/* 528 */     nData.clear();
/*     */     
/* 530 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 531 */     nElements.add(new MenuElement_HoverElement(nData));
/* 532 */     nData.clear();
/*     */     
/* 534 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR_SMALL));
/* 535 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 536 */     nElements.add(new MenuElement_HoverElement(nData));
/* 537 */     nData.clear();
/*     */     
/* 539 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 540 */     nElements.add(new MenuElement_HoverElement(nData));
/* 541 */     nData.clear();
/*     */ 
/*     */     
/* 544 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", ((Game.getMilitaryAcademyForGenerals_GeneralAttack(iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_GeneralAttack(iCivID), 100), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getMilitaryAcademyForGenerals_GeneralAttack(iCivID) > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 545 */     nElements.add(new MenuElement_HoverElement(nData));
/* 546 */     nData.clear();
/*     */     
/* 548 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", ((Game.getMilitaryAcademyForGenerals_GeneralDefense(iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_GeneralDefense(iCivID), 100), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getMilitaryAcademyForGenerals_GeneralDefense(iCivID) > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 549 */     nElements.add(new MenuElement_HoverElement(nData));
/* 550 */     nData.clear();
/*     */     
/* 552 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaintenanceCost") + ": ", "" + CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_MaintenanceCost(iCivID), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getMilitaryAcademyForGenerals_MaintenanceCost(iCivID) > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.HOVER_RIGHT));
/* 553 */     nElements.add(new MenuElement_HoverElement(nData));
/* 554 */     nData.clear();
/*     */     
/* 556 */     if (showUpgrade) {
/* 557 */       if (Game.getCiv(iCivID).getMilitaryAcademyForGeneralsLevel() >= Game.getMilitaryAcademyForGenerals_MaxLvl(iCivID)) {
/* 558 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 559 */         nElements.add(new MenuElement_HoverElement(nData));
/* 560 */         nData.clear();
/*     */         
/* 562 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevel"), CFG.FONT_BOLD_SMALL));
/* 563 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 564 */         nElements.add(new MenuElement_HoverElement(nData));
/* 565 */         nData.clear();
/*     */       } else {
/*     */         
/* 568 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 569 */         nElements.add(new MenuElement_HoverElement(nData));
/* 570 */         nData.clear();
/*     */         
/* 572 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeMilitaryAcademyForGenerals"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 573 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.general, CFG.PADDING, 0));
/* 574 */         nElements.add(new MenuElement_HoverElement(nData));
/* 575 */         nData.clear();
/*     */         
/* 577 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 578 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_Cost(iCivID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 579 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 580 */         nElements.add(new MenuElement_HoverElement(nData));
/* 581 */         nData.clear();
/*     */         
/* 583 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GeneralsAttackPerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 584 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_ATTACK_PER_LVL, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 585 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.attack, CFG.PADDING, 0));
/* 586 */         nElements.add(new MenuElement_HoverElement(nData));
/* 587 */         nData.clear();
/*     */         
/* 589 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GeneralsDefensePerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 590 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_DEFENSE_PER_LVL, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 591 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/* 592 */         nElements.add(new MenuElement_HoverElement(nData));
/* 593 */         nData.clear();
/*     */         
/* 595 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 596 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_MAINTENANCE_COST_PER_LVL, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 597 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 598 */         nElements.add(new MenuElement_HoverElement(nData));
/* 599 */         nData.clear();
/*     */       } 
/*     */     }
/*     */     
/* 603 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static final void upgradeMilitaryAcademyForGenerals() {
/* 607 */     if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() >= Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID)) {
/* 608 */       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID), Images.general);
/*     */     }
/* 610 */     else if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getMilitaryAcademyForGenerals_Cost(Game.player.iCivID)) {
/* 611 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_Cost(Game.player.iCivID), 100), Images.gold);
/*     */     } else {
/*     */       
/* 614 */       Game.getCiv(Game.player.iCivID).upgradeMilitaryAcademyForGenerals();
/*     */       
/* 616 */       if (Game.menuManager.getVisibleInGame_Generals()) {
/* 617 */         Game.menuManager.rebuildInGame_Generals();
/* 618 */         Game.menuManager.setVisibleInGame_Generals(true);
/*     */         
/* 620 */         lTime = 0L;
/*     */       } 
/*     */       
/* 623 */       InGame_Info.iCivID = Game.player.iCivID;
/* 624 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 626 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("MilitaryAcademyForGenerals"), Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID));
/* 627 */       InGame_Info.imgID = Images.infoGeneral;
/*     */       
/* 629 */       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Generals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */