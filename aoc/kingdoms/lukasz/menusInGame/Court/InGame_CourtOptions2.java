/*      */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu_element.IconCourt;
/*      */ import aoc.kingdoms.lukasz.menu_element.IconCourt_Notification;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.SpaceHorizontal;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class InGame_CourtOptions2
/*      */   extends Menu
/*      */ {
/*      */   protected static final int ANIMATION_TIME = 60;
/*   42 */   public static int menuH = 0;
/*   43 */   public static int buttonW_Draw = 0;
/*      */   
/*   45 */   public static int idProvinces = -77;
/*   46 */   public static int idCourt = -9;
/*   47 */   public static int idExploitEconomy = -94;
/*   48 */   public static int idCores = -21;
/*   49 */   public static int idReligion = -24;
/*      */   
/*      */   public static final int getMenuWidth() {
/*   52 */     return ImageManager.getImage(Images.leftSideBar).getWidth() - InGame.leftSideBarInnerWidth;
/*      */   }
/*      */   
/*      */   public static final int getOtherMenuPosX() {
/*   56 */     return CFG.PADDING * 2 + getMenuWidth() + Game.settingsManager.IN_GAME_LEFT_PADDING_EXTRA;
/*      */   }
/*      */   
/*      */   public static final int getOtherMenuPosX_2() {
/*   60 */     return (Game.settingsManager.enableHideSideMenu ? 0 : getMenuWidth()) + CFG.PADDING * 2 + Game.settingsManager.IN_GAME_LEFT_PADDING_EXTRA;
/*      */   }
/*      */   
/*      */   public static boolean isOptionHovered = false;
/*   64 */   public static int textMaxWidth = 0;
/*      */   
/*   66 */   public static long TEXT_TIME = 0L;
/*   67 */   public static int TEXT_ANIMATION_TIME = 165;
/*      */   
/*   69 */   public static int HEIGHT = 100;
/*      */ 
/*      */   
/*      */   public int getPosX() {
/*   73 */     return super.getPosX() + Game.settingsManager.IN_GAME_LEFT_PADDING_EXTRA;
/*      */   }
/*      */   
/*      */   public InGame_CourtOptions2() {
/*   77 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   79 */     int paddingLeft = CFG.PADDING;
/*      */     
/*   81 */     int menuX = 0;
/*   82 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY;
/*      */     
/*   84 */     int buttonYPadding = CFG.PADDING * 2;
/*   85 */     int buttonX = 0;
/*   86 */     int buttonY = 0;
/*      */     
/*   88 */     buttonW_Draw = getMenuWidth();
/*   89 */     int buttonW = buttonW_Draw + CFG.PADDING * 2;
/*   90 */     int menuWidth = buttonW;
/*      */     
/*   92 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT2 : CFG.BUTTON_HEIGHT;
/*      */     
/*   94 */     int tID = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  221 */     InGame_CourtOptions.iMultiID = tID;
/*  222 */     menuElements.add(new IconCourt(Game.lang.get("Multiplayer"), Images.world, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  225 */             InGame_CourtOptions2.actionMulti(InGame_CourtOptions.iMultiID);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  230 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  231 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  233 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Multiplayer"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  234 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.world, CFG.PADDING, 0));
/*  235 */             nElements.add(new MenuElement_HoverElement(nData));
/*  236 */             nData.clear();
/*      */             
/*  238 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  243 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  246 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  247 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  248 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */     
/*  251 */     InGame_CourtOptions.iGovernmentID = tID;
/*  252 */     menuElements.add(new IconCourt(Game.lang.get("Government"), Images.government, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  255 */             if (this.id != InGame_CourtOptions.iActiveID) {
/*  256 */               InGame_CourtOptions.iActiveID = this.id;
/*  257 */               InGame_CourtOptions2.disableAllViews();
/*      */               
/*  259 */               Game.menuManager.rebuildInGame_Government();
/*  260 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/*  262 */               InGame_Court.lTime = 0L;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  268 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  269 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  271 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Government"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  272 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/*  273 */             nElements.add(new MenuElement_HoverElement(nData));
/*  274 */             nData.clear();
/*      */             
/*  276 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Capital") + ": ", CFG.FONT_REGULAR));
/*  277 */             nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) ? Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName() : Game.lang.get("None"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  278 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.capital, CFG.PADDING, 0));
/*  279 */             nElements.add(new MenuElement_HoverElement(nData));
/*  280 */             nData.clear();
/*      */             
/*  282 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR));
/*  283 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  284 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.capital, CFG.PADDING, 0));
/*  285 */             nElements.add(new MenuElement_HoverElement(nData));
/*  286 */             nData.clear();
/*      */             
/*  288 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  293 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  296 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  297 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  298 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     
/*  300 */     if (GameValues.zoom.SIDEBAR_ZOOM_SCALE_BUTTONS) {
/*  301 */       menuElements.add(new IconCourt(Game.lang.get("Scale") + " +", Images.plus, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */           {
/*      */             public void actionElement() {
/*  304 */               Game.mapScale.scrollScale(-1);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  309 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  310 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  312 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Scale"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  313 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.plus, CFG.PADDING, 0));
/*  314 */               nElements.add(new MenuElement_HoverElement(nData));
/*  315 */               nData.clear();
/*      */               
/*  317 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/*  320 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  321 */       menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  322 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  324 */       menuElements.add(new IconCourt(Game.lang.get("Scale") + " -", Images.minus, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */           {
/*      */             public void actionElement() {
/*  327 */               Game.mapScale.scrollScale(1);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  332 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  333 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  335 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Scale"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  336 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.minus, CFG.PADDING, 0));
/*  337 */               nElements.add(new MenuElement_HoverElement(nData));
/*  338 */               nData.clear();
/*      */               
/*  340 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/*  343 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  344 */       menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  345 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     } 
/*      */     
/*  348 */     InGame_CourtOptions.iLawID = tID;
/*  349 */     menuElements.add(new IconCourt_Notification(Game.lang.get("Laws"), Images.law, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  352 */             InGame_CourtOptions2.actionLaws(InGame_CourtOptions.iLawID);
/*      */           }
/*      */ 
/*      */           
/*      */           public void updateValue() {
/*  357 */             super.updateValue();
/*      */             
/*  359 */             if (this.value != Game.player.currSituation.newLawAvailableNum) {
/*  360 */               setNumber(Game.player.currSituation.newLawAvailableNum);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  366 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  367 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  369 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Laws"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  370 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.law, CFG.PADDING, 0));
/*  371 */             nElements.add(new MenuElement_HoverElement(nData));
/*  372 */             nData.clear();
/*      */             
/*  374 */             if (CFG.isDesktop()) {
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  379 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  380 */               nData.add(new MenuElement_HoverElement_Type_Text("L", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  381 */               nElements.add(new MenuElement_HoverElement(nData));
/*  382 */               nData.clear();
/*      */             } 
/*      */             
/*  385 */             this.menuElementHover = new MenuElement_Hover(nElements, !CFG.isDesktop());
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  390 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  393 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  394 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  395 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  463 */     InGame_CourtOptions.buildID = tID;
/*  464 */     menuElements.add(new IconCourt(Game.lang.get("Buildings"), Images.build, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  467 */             InGame_CourtOptions2.actionBuildings(InGame_CourtOptions.buildID);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  472 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  473 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  475 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Buildings"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  476 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.build, CFG.PADDING, 0));
/*  477 */             nElements.add(new MenuElement_HoverElement(nData));
/*  478 */             nData.clear();
/*      */             
/*  480 */             float fAverage = 0.0F;
/*      */             
/*  482 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  483 */               fAverage += (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).iBuildingsSize;
/*      */             }
/*      */             
/*  486 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": ", CFG.FONT_REGULAR));
/*  487 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(fAverage / Game.getCiv(Game.player.iCivID).getNumOfProvinces(), 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  488 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.build, CFG.PADDING, 0));
/*  489 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/*  490 */             nElements.add(new MenuElement_HoverElement(nData));
/*  491 */             nData.clear();
/*      */             
/*  493 */             if (CFG.isDesktop()) {
/*  494 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  495 */               nElements.add(new MenuElement_HoverElement(nData));
/*  496 */               nData.clear();
/*      */               
/*  498 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  499 */               nData.add(new MenuElement_HoverElement_Type_Text("B", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  500 */               nElements.add(new MenuElement_HoverElement(nData));
/*  501 */               nData.clear();
/*      */             } 
/*      */             
/*  504 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  509 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  512 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  513 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  514 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     
/*  516 */     menuElements.add(new IconCourt(Game.lang.get("TaxEfficiency"), Images.taxUp, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  519 */             if (this.id != InGame_CourtOptions.iActiveID) {
/*  520 */               InGame_CourtOptions.iActiveID = this.id;
/*  521 */               InGame_CourtOptions2.disableAllViews();
/*      */               
/*  523 */               InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES = 1;
/*      */               
/*  525 */               Game.menuManager.rebuildInGame_IncreaseTaxEfficiency();
/*  526 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/*  528 */               InGame_Court.lTime = 0L;
/*      */               
/*  530 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY) {
/*  531 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY);
/*      */               }
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  538 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  539 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  541 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("IncreaseTaxEfficiency"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  542 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.taxUp, CFG.PADDING, 0));
/*  543 */             nElements.add(new MenuElement_HoverElement(nData));
/*  544 */             nData.clear();
/*      */             
/*  546 */             float fAverage = 0.0F;
/*      */             
/*  548 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  549 */               fAverage += Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getTaxEfficiencyWithBonuses();
/*      */             }
/*      */             
/*  552 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": ", CFG.FONT_REGULAR));
/*  553 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(fAverage / Game.getCiv(Game.player.iCivID).getNumOfProvinces(), 100) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  554 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.tax, CFG.PADDING, 0));
/*  555 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/*  556 */             nElements.add(new MenuElement_HoverElement(nData));
/*  557 */             nData.clear();
/*      */             
/*  559 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  564 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  567 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  568 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  569 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */     
/*  572 */     menuElements.add(new IconCourt(Game.lang.get("Economy"), Game_Calendar.IMG_ECONOMY_UP, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  575 */             if (this.id != InGame_CourtOptions.iActiveID) {
/*  576 */               InGame_CourtOptions.iActiveID = this.id;
/*  577 */               InGame_CourtOptions2.disableAllViews();
/*      */               
/*  579 */               InGame_Court_InvestInEconomy.CLICK_X_TIMES = 1;
/*      */               
/*  581 */               Game.menuManager.rebuildInGame_InvestInEconomy();
/*  582 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/*  584 */               InGame_Court.lTime = 0L;
/*      */               
/*  586 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INVEST_IN_ECONOMY) {
/*  587 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_INVEST_IN_ECONOMY);
/*      */               }
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  594 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  595 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  597 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("InvestInEconomy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  598 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY_UP, CFG.PADDING, 0));
/*  599 */             nElements.add(new MenuElement_HoverElement(nData));
/*  600 */             nData.clear();
/*      */             
/*  602 */             float fAverage = 0.0F;
/*      */             
/*  604 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  605 */               fAverage += Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getEconomyWithBonuses();
/*      */             }
/*      */             
/*  608 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": ", CFG.FONT_REGULAR));
/*  609 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(fAverage / Game.getCiv(Game.player.iCivID).getNumOfProvinces(), 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  610 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/*  611 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/*  612 */             nElements.add(new MenuElement_HoverElement(nData));
/*  613 */             nData.clear();
/*      */             
/*  615 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  620 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  623 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  624 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  625 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */     
/*  628 */     menuElements.add(new IconCourt(Game.lang.get("Infrastructure"), Images.infrastructureUp, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  631 */             if (this.id != InGame_CourtOptions.iActiveID) {
/*  632 */               InGame_CourtOptions.iActiveID = this.id;
/*  633 */               InGame_CourtOptions2.disableAllViews();
/*      */               
/*  635 */               Game.menuManager.rebuildInGame_DevelopInfrastructure();
/*  636 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/*  638 */               InGame_Court.lTime = 0L;
/*      */               
/*  640 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE) {
/*  641 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE);
/*      */               }
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  648 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  649 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  651 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DevelopInfrastructure"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  652 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.infrastructureUp, CFG.PADDING, 0));
/*  653 */             nElements.add(new MenuElement_HoverElement(nData));
/*  654 */             nData.clear();
/*      */             
/*  656 */             float fAverage = 0.0F;
/*      */             
/*  658 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  659 */               fAverage += Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getInfrastructure();
/*      */             }
/*      */             
/*  662 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": ", CFG.FONT_REGULAR));
/*  663 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(fAverage / Game.getCiv(Game.player.iCivID).getNumOfProvinces(), 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  664 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.infrastructure, CFG.PADDING, 0));
/*  665 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/*  666 */             nElements.add(new MenuElement_HoverElement(nData));
/*  667 */             nData.clear();
/*      */             
/*  669 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  674 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  677 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  678 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  679 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     
/*  681 */     menuElements.add(new IconCourt(Game.lang.get("GrowthRate"), Images.populationUp, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  684 */             if (this.id != InGame_CourtOptions.iActiveID) {
/*  685 */               InGame_CourtOptions.iActiveID = this.id;
/*  686 */               InGame_CourtOptions2.disableAllViews();
/*      */               
/*  688 */               InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES = 1;
/*      */               
/*  690 */               Game.menuManager.rebuildInGame_IncreaseGrowthRate();
/*  691 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/*  693 */               InGame_Court.lTime = 0L;
/*      */               
/*  695 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_GROWTH_RATE) {
/*  696 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_INCREASE_GROWTH_RATE);
/*      */               }
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  703 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  704 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  706 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("IncreasePopulationGrowthRate"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  707 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.populationUp, CFG.PADDING, 0));
/*  708 */             nElements.add(new MenuElement_HoverElement(nData));
/*  709 */             nData.clear();
/*      */             
/*  711 */             float fAverage = 0.0F;
/*      */             
/*  713 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  714 */               fAverage += Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getGrowthRateWithBonuses();
/*      */             }
/*      */             
/*  717 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": ", CFG.FONT_REGULAR));
/*  718 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(fAverage / Game.getCiv(Game.player.iCivID).getNumOfProvinces(), 100) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  719 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.populationGrowth, CFG.PADDING, 0));
/*  720 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/*  721 */             nElements.add(new MenuElement_HoverElement(nData));
/*  722 */             nData.clear();
/*      */             
/*  724 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getImageID() {
/*  729 */             return Images.populationGrowth;
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  734 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  737 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  738 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  739 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */     
/*  742 */     menuElements.add(new IconCourt(Game.lang.get("Manpower"), Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  745 */             if (this.id != InGame_CourtOptions.iActiveID) {
/*  746 */               InGame_CourtOptions.iActiveID = this.id;
/*  747 */               InGame_CourtOptions2.disableAllViews();
/*      */               
/*  749 */               InGame_Court_IncreaseManpower.CLICK_X_TIMES = 1;
/*      */               
/*  751 */               Game.menuManager.rebuildInGame_IncreaseManpower();
/*  752 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/*  754 */               InGame_Court.lTime = 0L;
/*      */               
/*  756 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_MANPOWER) {
/*  757 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_INCREASE_MANPOWER);
/*      */               }
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  764 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  765 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  767 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("IncreaseManpower"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  768 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  769 */             nElements.add(new MenuElement_HoverElement(nData));
/*  770 */             nData.clear();
/*      */             
/*  772 */             float fAverage = 0.0F;
/*      */             
/*  774 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  775 */               fAverage += Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getManpower();
/*      */             }
/*      */             
/*  778 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": ", CFG.FONT_REGULAR));
/*  779 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(fAverage / Game.getCiv(Game.player.iCivID).getNumOfProvinces(), 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  780 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  781 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/*  782 */             nElements.add(new MenuElement_HoverElement(nData));
/*  783 */             nData.clear();
/*      */             
/*  785 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getImageID() {
/*  790 */             return Game_Calendar.IMG_MANPOWER;
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  795 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  798 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  799 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  800 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     
/*  802 */     idCores = tID;
/*  803 */     menuElements.add(new IconCourt_Notification(Game.lang.get("Cores"), Images.core, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  806 */             InGame_CourtOptions2.actionCores(this.id);
/*      */           }
/*      */ 
/*      */           
/*      */           public void updateValue() {
/*  811 */             super.updateValue();
/*      */             
/*  813 */             if (this.value != Game.player.currSituation.nonCoreProvincesNum) {
/*  814 */               setNumber(Game.player.currSituation.nonCoreProvincesNum);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  820 */             super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*      */             
/*  822 */             if (Game.player.currSituation.nonCoreProvinces) {
/*  823 */               oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.65F));
/*  824 */               ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.widthDraw * 3 / 4, getHeight());
/*  825 */               oSB.setColor(Color.WHITE);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  831 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  832 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  834 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CoreConstruction"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  835 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.core, CFG.PADDING, 0));
/*  836 */             nElements.add(new MenuElement_HoverElement(nData));
/*  837 */             nData.clear();
/*      */             
/*  839 */             int tNum = 0;
/*  840 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  841 */               if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).haveACore(Game.player.iCivID)) {
/*  842 */                 tNum++;
/*      */               }
/*      */             } 
/*      */             
/*  846 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cores") + ": ", CFG.FONT_REGULAR));
/*  847 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + tNum + " / " + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  848 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.core, CFG.PADDING, 0));
/*  849 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/*  850 */             nElements.add(new MenuElement_HoverElement(nData));
/*  851 */             nData.clear();
/*      */             
/*  853 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  858 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  861 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  862 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  863 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     
/*  865 */     idReligion = tID;
/*  866 */     menuElements.add(new IconCourt_Notification(Game.lang.get("Religion"), Images.religion, buttonX, buttonY, buttonW, buttonH, tID++, buttonW_Draw)
/*      */         {
/*      */           public void actionElement() {
/*  869 */             InGame_CourtOptions2.actionReligion(this.id);
/*      */           }
/*      */ 
/*      */           
/*      */           public void updateValue() {
/*  874 */             super.updateValue();
/*      */             
/*  876 */             if (this.value != Game.player.currSituation.differentReligionProvincesNum) {
/*  877 */               setNumber(Game.player.currSituation.differentReligionProvincesNum);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  883 */             super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*      */             
/*  885 */             if (Game.player.currSituation.differentReligionProvinces) {
/*  886 */               oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.65F));
/*  887 */               ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.widthDraw * 3 / 4, getHeight());
/*  888 */               oSB.setColor(Color.WHITE);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  894 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  895 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  897 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  898 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/*  899 */             nElements.add(new MenuElement_HoverElement(nData));
/*  900 */             nData.clear();
/*      */             
/*  902 */             int tNum = 0;
/*  903 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  904 */               if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() == Game.getCiv(Game.player.iCivID).getReligionID()) {
/*  905 */                 tNum++;
/*      */               }
/*      */             } 
/*      */             
/*  909 */             nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).Name + ": ", CFG.FONT_REGULAR));
/*  910 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + tNum + " / " + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  911 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.religion, CFG.PADDING, 0));
/*  912 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/*  913 */             nElements.add(new MenuElement_HoverElement(nData));
/*  914 */             nData.clear();
/*      */             
/*  916 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  921 */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*  924 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  925 */     menuElements.add(new SpaceHorizontal(buttonX, buttonY, buttonW_Draw));
/*  926 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     
/*  928 */     textMaxWidth = 0;
/*  929 */     for (int i = menuElements.size() - 1; i >= 0; i--) {
/*  930 */       if (((MenuElement)menuElements.get(i)).getTextWidth() > textMaxWidth) {
/*  931 */         textMaxWidth = ((MenuElement)menuElements.get(i)).getTextWidth();
/*      */       }
/*      */     } 
/*  934 */     textMaxWidth += CFG.PADDING * 6;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  939 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/*  941 */     initMenu(null, menuX, menuY, menuWidth + textMaxWidth + CFG.PADDING * 2, menuHeight, menuElements, !Game.settingsManager.enableHideSideMenu, false);
/*      */     
/*  943 */     this.drawScrollPositionAlways = false;
/*  944 */     this.drawScrollPositionAlways2 = false;
/*      */     
/*  946 */     HEIGHT = 0;
/*      */     
/*  948 */     for (int j = 0; j < getMenuElementsSize(); j++) {
/*  949 */       if (getMenuElement(j).getVisible() && getMenuElement(j).getPosY() + getHeight() > HEIGHT) {
/*  950 */         HEIGHT = getMenuElement(j).getPosY() + getMenuElement(j).getHeight();
/*      */       }
/*      */     } 
/*      */     
/*  954 */     HEIGHT += getPosY() + InGame.leftSideBarPadding;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  961 */     isOptionHovered = false;
/*      */     
/*  963 */     for (int i = 0; i < getMenuElementsSize(); i++) {
/*  964 */       if (getMenuElement(i).getIsHovered()) {
/*  965 */         isOptionHovered = true;
/*      */         
/*  967 */         if (!MenuManager.orderOfMenuInGame && !Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  968 */           Game.addSimpleTask_First(new Game.SimpleTask("setOrderOfMenu_InGame")
/*      */               {
/*      */                 public void update() {
/*  971 */                   Game.menuManager.setOrderOfMenu_InGame();
/*      */                 }
/*      */               });
/*      */         }
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  979 */     if (!isOptionHovered) {
/*  980 */       TEXT_TIME = CFG.currentTimeMillis;
/*      */     }
/*      */ 
/*      */     
/*  984 */     if (Game.settingsManager.enableHideSideMenu && InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/*  985 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*      */     }
/*      */ 
/*      */     
/*  989 */     oSB.setColor(Color.WHITE);
/*      */ 
/*      */     
/*  992 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHovered() {
/*  997 */     super.onHovered();
/*      */     
/*  999 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*      */   }
/*      */ 
/*      */   
/*      */   public void actionCloseMenu() {
/* 1004 */     super.actionCloseMenu();
/*      */     
/* 1006 */     Game.menuManager.setVisibleInGame_Court(false);
/*      */   }
/*      */   
/*      */   public static void disableAllViews() {
/* 1010 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INVEST_IN_ECONOMY) {
/* 1011 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1013 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE) {
/* 1014 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1016 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY) {
/* 1017 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1019 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_MANPOWER) {
/* 1020 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1022 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MOVE_CAPITAL) {
/* 1023 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1025 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_GROWTH_RATE) {
/* 1026 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1028 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CONVERT_RELIGION) {
/* 1029 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1031 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CORE) {
/* 1032 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1034 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING) {
/* 1035 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     } 
/*      */     
/* 1038 */     InGame_Court_Buildings2.oBuildingID = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void actionElement(int nMenuElementID) {
/* 1043 */     if (InGame_Court.iActiveCivID != Game.player.iCivID) {
/* 1044 */       InGame_Court.iActiveCivID = Game.player.iCivID;
/*      */     }
/* 1046 */     else if (Game.menuManager.getVisibleInGame_Court() && getMenuElement(nMenuElementID).getCurrent() == InGame_CourtOptions.iActiveID) {
/* 1047 */       Game.menuManager.setVisibleInGame_Court(false);
/*      */       
/*      */       return;
/*      */     } 
/* 1051 */     super.actionElement(nMenuElementID);
/*      */   }
/*      */   
/*      */   public static final void actionCourt(int id) {
/* 1055 */     if (InGame_Court.iActiveCivID != Game.player.iCivID) {
/* 1056 */       InGame_Court.iActiveCivID = Game.player.iCivID;
/*      */       
/* 1058 */       InGame_CourtOptions.iActiveID = id;
/* 1059 */       disableAllViews();
/*      */       
/* 1061 */       Game.menuManager.rebuildInGame_Court();
/* 1062 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1064 */       InGame_Court.lTime = 0L;
/*      */     }
/* 1066 */     else if (id != InGame_CourtOptions.iActiveID || !InGame_Court.inCourt) {
/* 1067 */       InGame_CourtOptions.iActiveID = id;
/* 1068 */       disableAllViews();
/*      */       
/* 1070 */       Game.menuManager.rebuildInGame_Court();
/* 1071 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1073 */       InGame_Court.lTime = 0L;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void actionProvinces(int id) {
/* 1078 */     if (id != InGame_CourtOptions.iActiveID) {
/* 1079 */       InGame_CourtOptions.iActiveID = id;
/* 1080 */       disableAllViews();
/*      */       
/* 1082 */       InGame_Court_Provinces.sSearch = "";
/*      */       
/* 1084 */       Game.menuManager.rebuildInGame_CourtProvinces();
/* 1085 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1087 */       InGame_Court.lTime = 0L;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void actionBuildings(int id) {
/* 1092 */     if (id != InGame_CourtOptions.iActiveID) {
/* 1093 */       InGame_CourtOptions.iActiveID = id;
/* 1094 */       disableAllViews();
/*      */       
/* 1096 */       Game.menuManager.rebuildInGame_Buildings2();
/* 1097 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1099 */       InGame_Court.lTime = 0L;
/*      */     }
/* 1101 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING) {
/* 1102 */       InGame_CourtOptions.iActiveID = id;
/* 1103 */       disableAllViews();
/*      */       
/* 1105 */       Game.menuManager.rebuildInGame_Buildings2();
/* 1106 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1108 */       InGame_Court.lTime = 0L;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void actionLaws(int id) {
/* 1113 */     if (id != InGame_CourtOptions.iActiveID) {
/* 1114 */       InGame_CourtOptions.iActiveID = id;
/* 1115 */       disableAllViews();
/*      */       
/* 1117 */       Game.menuManager.rebuildInGame_LawsCourt();
/* 1118 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1120 */       InGame_Court.lTime = 0L;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void actionMulti(int id) {
/* 1125 */     if (id != InGame_CourtOptions.iActiveID) {
/* 1126 */       InGame_CourtOptions.iActiveID = id;
/* 1127 */       disableAllViews();
/*      */       
/* 1129 */       Game.menuManager.rebuildInGame_Court_Multi();
/* 1130 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1132 */       InGame_Court.lTime = 0L;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void actionCores(int id) {
/* 1137 */     if (id != InGame_CourtOptions.iActiveID) {
/* 1138 */       InGame_CourtOptions.iActiveID = id;
/* 1139 */       disableAllViews();
/*      */       
/* 1141 */       Game.menuManager.rebuildInGame_Core();
/* 1142 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1144 */       InGame_Court.lTime = 0L;
/*      */       
/* 1146 */       if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_CORE) {
/* 1147 */         Game.mapModes.setActiveViewID(Game.mapModes.MODE_CORE);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void actionReligion(int id) {
/* 1153 */     if (id != InGame_CourtOptions.iActiveID) {
/* 1154 */       InGame_CourtOptions.iActiveID = id;
/* 1155 */       disableAllViews();
/*      */       
/* 1157 */       Game.menuManager.rebuildInGame_Religion();
/* 1158 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1160 */       InGame_Court.lTime = 0L;
/*      */       
/* 1162 */       if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_CONVERT_RELIGION)
/* 1163 */         Game.mapModes.setActiveViewID(Game.mapModes.MODE_CONVERT_RELIGION); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void actionMissions() {}
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_CourtOptions2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */