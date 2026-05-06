/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.league.navy.LeagueNavalTransportManager;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilAssets;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyID;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyIcon;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Armies;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Disband;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_ReorganizeUnits;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_ProvinceArmyTopBar
/*     */   extends Menu
/*     */ {
/*  40 */   public static int mPosX = 0;
/*  41 */   public static int mPosY = 0;
/*  42 */   public static int mWidth = 0;
/*     */   
/*     */   private static boolean hasValidActiveArmySelection() {
/*  45 */     return (Game.activeArmy != null && Game.activeArmySize > 0 && InGame_ProvinceArmy.iActiveID >= 0 && InGame_ProvinceArmy.iActiveID < Game.activeArmy.size());
/*     */   }
/*     */   
/*     */   public InGame_ProvinceArmyTopBar() {
/*  45 */     List<MenuElement> menuElements = new ArrayList<>();
/*  46 */     if (!hasValidActiveArmySelection()) {
/*  47 */       initMenu(null, mPosX, mPosY, mWidth, CFG.PADDING, menuElements, false);
/*  48 */       this.drawScrollPositionAlways = false;
/*     */       return;
/*     */     }
/*     */     
/*  47 */     int buttonX = CFG.PADDING * 2;
/*  48 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  50 */     int generalPadding = CFG.PADDING * 2;
/*  51 */     int defaultXArmyPos = ImageManager.getImage(Images.generalFrame).getWidth() + generalPadding * 2;
/*     */ 
/*     */     
/*  54 */     int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key);
/*     */     
/*  56 */     if (ImageManager.getImage(LeagueOilAssets.getOilBarImage()).getWidth() > ButtonArmyIcon.maxWidth) {
/*  57 */       ButtonArmyIcon.maxWidth = ImageManager.getImage(LeagueOilAssets.getOilBarImage()).getWidth();
/*     */     }
/*  59 */     menuElements.add(new ButtonArmyIcon(LeagueOilAssets.getOilBarImage(), buttonX, buttonY)
/*     */         {
/*     */           public int getImageID() {
/*  62 */             return LeagueOilAssets.getOilBarImage();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  67 */             int provinceID = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID;
/*  68 */             String transportKey = null;
/*  69 */             if (LeagueNavalTransportManager.isTransportMerged(provinceID, InGame_ProvinceArmy.key)) {
/*  70 */               transportKey = LeagueNavalTransportManager.detachTransport(provinceID, InGame_ProvinceArmy.key);
/*     */             } else {
/*  72 */               String[] pair = LeagueNavalTransportManager.findSelectedTransportPair(provinceID, Game.player.iCivID);
/*  73 */               if (pair != null) {
/*  74 */                 transportKey = LeagueNavalTransportManager.attachTransport(provinceID, pair[0], pair[1]);
/*     */               }
/*     */             } 
/*  77 */             if (transportKey != null) {
/*  78 */               Game.setActiveArmy(provinceID, transportKey);
/*  79 */               InGame_ProvinceArmy.iActiveID = 0;
/*  80 */               InGame_ProvinceArmy.sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key;
/*  81 */               Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  87 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  88 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*  89 */             boolean merged = LeagueNavalTransportManager.isTransportMerged(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID, InGame_ProvinceArmy.key);
/*  90 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(merged ? "Gemiden İndir" : "Gemiye Bindir", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  91 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(LeagueOilAssets.getOilBarImage(), CFG.PADDING, 0));
/*  92 */             nElements.add(new MenuElement_HoverElement(nData));
/*  93 */             nData.clear();
/*  94 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(merged ? "Bagli kara ordusunu tekrar ayir." : "Secili kara ordusunu gemi ordusuna bagla.", CFG.FONT_REGULAR_SMALL));
/*  95 */             nElements.add(new MenuElement_HoverElement(nData));
/*  96 */             nData.clear();
/*  97 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 102 */             int provinceID = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID;
/* 103 */             return (LeagueNavalTransportManager.isTransportMerged(provinceID, InGame_ProvinceArmy.key) || LeagueNavalTransportManager.findSelectedTransportPair(provinceID, Game.player.iCivID) != null);
/*     */           }
/*     */         });
/* 106 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 108 */     menuElements.add(new ButtonArmyIcon(Images.center, buttonX, buttonY)
/*     */         {
/*     */           public int getImageID() {
/* 111 */             return Images.center;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  64 */             InGame_ProvinceArmy.centerToArmy();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  69 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  70 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  72 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CenterToProvince"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  73 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.center, CFG.PADDING, 0));
/*  74 */             nElements.add(new MenuElement_HoverElement(nData));
/*  75 */             nData.clear();
/*     */             
/*  77 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 132 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  82 */     if (tDivID >= 0) {
/*  83 */       if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID)).civID == Game.player.iCivID) {
/*  84 */         menuElements.add(new ButtonArmyIcon(Images.pin, buttonX, buttonY, Game.player.isPinned(InGame_ProvinceArmy.key))
/*     */             {
/*     */               public int getImageID() {
/*  87 */                 return Images.pin;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/*  92 */                 this.checkbox = !this.checkbox;
/*  93 */                 Game.player.actionPinArmy(InGame_ProvinceArmy.key);
/*     */                 
/*  95 */                 Game.menuManager.rebuildInGame_Right();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 100 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 101 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 103 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Pin"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 104 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.pin, CFG.PADDING, 0));
/* 105 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 106 */                 nData.clear();
/*     */                 
/* 108 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */ 
/*     */               
/*     */               protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 113 */                 if (!this.checkbox) {
/* 114 */                   if (getIsHovered()) {
/* 115 */                     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/*     */                   } else {
/* 117 */                     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/*     */                   } 
/*     */                 }
/*     */                 
/* 121 */                 super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/* 122 */                 oSB.setColor(Color.WHITE);
/*     */               }
/*     */             });
/* 125 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 127 */         menuElements.add(new ButtonArmyIcon(Images.frontLine, buttonX, buttonY)
/*     */             {
/*     */               public int getImageID() {
/* 130 */                 return Images.frontLine;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 135 */                 Game.setRegroupArmyMode();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 140 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 141 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 143 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MoveTheArmies"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 144 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.frontLine, CFG.PADDING, 0));
/* 145 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 146 */                 nData.clear();
/*     */                 
/* 148 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SelectProvincesToWhichYouWantToMoveArmies"), CFG.FONT_REGULAR_SMALL));
/* 149 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 150 */                 nData.clear();
/*     */                 
/* 152 */                 if (Game.activeArmySize <= 1) {
/* 153 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 154 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 155 */                   nData.clear();
/*     */                   
/* 157 */                   nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SelectMoreThanOneArmy"), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 158 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 159 */                   nData.clear();
/*     */                 } 
/*     */                 
/* 162 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean getClickable() {
/* 167 */                 return (Game.activeArmySize > 1);
/*     */               }
/*     */             });
/* 170 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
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
/* 215 */         menuElements.add(new ButtonArmyIcon(Images.movementCancel, buttonX, buttonY)
/*     */             {
/*     */               public int getImageID() {
/* 218 */                 return Images.movementCancel;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 223 */                 for (int i = Game.activeArmySize - 1; i >= 0; i--) {
/* 224 */                   Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID).cancelMove(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */                 }
/*     */                 
/* 227 */                 if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 228 */                   Game.menuManager.rebuildInGame_ProvinceArmy(true, true);
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 234 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 235 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 237 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("StopMovementOfTheArmy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 238 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.movementCancel, CFG.PADDING, 0));
/* 239 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 240 */                 nData.clear();
/*     */                 
/* 242 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 245 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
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
/* 295 */         menuElements.add(new ButtonArmyIcon(Images.reorganizeArmy, buttonX, buttonY)
/*     */             {
/*     */               public int getImageID() {
/* 298 */                 return Game_Calendar.IMG_MANPOWER_REORGANIZE;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 303 */                 int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmyKeyID(InGame_ProvinceArmy.key);
/*     */                 
/* 305 */                 if (tDivID >= 0) {
/* 306 */                   if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID)).civID == Game.player.iCivID) {
/* 307 */                     InGame_ReorganizeUnits.setArmyLeft(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID));
/* 308 */                     Game.menuManager.rebuildInGame_ReorganizeUnits();
/*     */                     
/* 310 */                     if (Game.menuManager.getVisibleInGame_DisbandArmy()) {
/* 311 */                       Game.menuManager.setVisibleInGame_DisbandUnits(false);
/*     */                     }
/*     */                   } 
/*     */                 } else {
/* 315 */                   Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 321 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 322 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 324 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ReorganizeUnits"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 325 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER_REORGANIZE, CFG.PADDING, 0));
/* 326 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 327 */                 nData.clear();
/*     */                 
/* 329 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 332 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setClickable(((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID)).iArmyRegimentSize > 1));
/* 333 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 335 */         menuElements.add(new ButtonArmyIcon(Images.splitArmy, buttonX, buttonY)
/*     */             {
/*     */               public int getImageID() {
/* 338 */                 return Game_Calendar.IMG_MANPOWER_SPLIT;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 343 */                 int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmyKeyID(InGame_ProvinceArmy.key);
/*     */                 
/* 345 */                 if (tDivID >= 0) {
/* 346 */                   if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID)).civID == Game.player.iCivID) {
/* 347 */                     Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).splitInHalf(tDivID);
/* 348 */                     Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */                     
/* 350 */                     if (Game.menuManager.getVisibleInGame_Armies()) {
/* 351 */                       Game.menuManager.rebuildInGame_Armies(false, false);
/* 352 */                       Game.menuManager.setVisibleInGame_Armies(true);
/* 353 */                       InGame_Armies.lTime = 0L;
/*     */                     } 
/*     */                     
/* 356 */                     if (Game.menuManager.getVisibleInGame_ReorganizeUnits()) {
/* 357 */                       Game.menuManager.setVisibleInGame_ReorganizeUnits(false);
/*     */                     }
/*     */                     
/* 360 */                     if (Game.menuManager.getVisibleInGame_DisbandArmy()) {
/* 361 */                       Game.menuManager.setVisibleInGame_DisbandUnits(false);
/*     */                     }
/*     */                   } 
/*     */                 } else {
/* 365 */                   Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 371 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 372 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 374 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SplitInHalf"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 375 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER_SPLIT, CFG.PADDING, 0));
/* 376 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 377 */                 nData.clear();
/*     */                 
/* 379 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 382 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setClickable(((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID)).iArmyRegimentSize > 1 && !LeagueNavalTransportManager.isTransportMerged(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID, InGame_ProvinceArmy.key)));
/* 383 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 385 */         menuElements.add(new ButtonArmyIcon(Images.mergeArmy, buttonX, buttonY)
/*     */             {
/*     */               public int getImageID() {
/* 388 */                 return Game_Calendar.IMG_MANPOWER_MERGE;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 393 */                 if (Game.activeArmySize > 1) {
/* 394 */                   List<String> toMerge = new ArrayList<>();
/*     */                   
/* 396 */                   for (int i = 0; i < Game.activeArmySize; i++) {
/* 397 */                     if (((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID == ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID && 
/* 398 */                       Game.player.iCivID == ((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID) {
/* 399 */                       toMerge.add(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */                     }
/*     */                   } 
/*     */ 
/*     */                   
/* 404 */                   String tID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).mergeUnits(toMerge);
/*     */                   
/* 406 */                   if (tID != null) {
/* 407 */                     Game.setActiveArmy(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID, tID);
/* 408 */                     InGame_ProvinceArmy.iActiveID = 0;
/* 409 */                     InGame_ProvinceArmy.sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key;
/* 410 */                     Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */                   } else {
/*     */                     
/* 413 */                     Game.clearActiveArmy();
/* 414 */                     Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*     */                   } 
/*     */                   
/* 417 */                   if (Game.menuManager.getVisibleInGame_Generals()) {
/* 418 */                     Game.menuManager.rebuildInGame_Generals();
/* 419 */                     Game.menuManager.setVisibleInGame_Generals(true);
/* 420 */                     InGame_Generals.lTime = 0L;
/*     */                   } 
/*     */                   
/* 423 */                   if (Game.menuManager.getVisibleInGame_Armies()) {
/* 424 */                     Game.menuManager.rebuildInGame_Armies(false, false);
/* 425 */                     Game.menuManager.setVisibleInGame_Armies(true);
/* 426 */                     InGame_Armies.lTime = 0L;
/*     */                   } 
/*     */                   
/* 429 */                   if (Game.menuManager.getVisibleInGame_ReorganizeUnits()) {
/* 430 */                     Game.menuManager.setVisibleInGame_ReorganizeUnits(false);
/*     */                   }
/*     */                   
/* 433 */                   if (Game.menuManager.getVisibleInGame_DisbandArmy()) {
/* 434 */                     Game.menuManager.setVisibleInGame_DisbandUnits(false);
/*     */                   }
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 441 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 442 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 444 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MergeUnits"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 445 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER_MERGE, CFG.PADDING, 0));
/* 446 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 447 */                 nData.clear();
/*     */                 
/* 449 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean getClickable() {
/* 454 */                 return (super.getClickable() && Game.activeArmySize > 1 && !LeagueNavalTransportManager.hasSelectedTransportArmy(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID) && LeagueNavalTransportManager.findSelectedTransportPair(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID, Game.player.iCivID) == null);
/*     */               }
/*     */             });
/* 457 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 511 */         menuElements.add(new ButtonArmyIcon(Images.disbandArmy, buttonX, buttonY)
/*     */             {
/*     */               public int getImageID() {
/* 462 */                 return Game_Calendar.IMG_MANPOWER_DISBAND;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 467 */                 int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmyKeyID(InGame_ProvinceArmy.key);
/*     */                 
/* 469 */                 if (tDivID >= 0) {
/* 470 */                   if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID)).civID == Game.player.iCivID) {
/* 471 */                     InGame_Disband.setArmyLeft(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID));
/* 472 */                     Game.menuManager.rebuildInGame_DisbandUnits();
/*     */                     
/* 474 */                     if (Game.menuManager.getVisibleInGame_ReorganizeUnits()) {
/* 475 */                       Game.menuManager.setVisibleInGame_ReorganizeUnits(false);
/*     */                     }
/*     */                   } 
/*     */                 } else {
/* 479 */                   Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 485 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 486 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 488 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DisbandUnits"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 489 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER_DISBAND, CFG.PADDING, 0));
/* 490 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 491 */                 nData.clear();
/*     */                 
/* 493 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 496 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       } 
/*     */       
/* 499 */       for (int z = 0; z < Game.activeArmySize; z++) {
/* 500 */         int tempDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(z)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(z)).key);
/*     */         
/* 502 */         if (tempDivID >= 0) {
/* 503 */           int checkCivID = (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(z)).iProvinceID).getArmy(tempDivID)).civID;
/* 504 */           String textUnits = "";
/* 505 */           if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_ARMIES || checkCivID == Game.player.iCivID || DiplomacyManager.isAlly(checkCivID, Game.player.iCivID)) {
/* 506 */             textUnits = CFG.getNumberWithSpaces("" + (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(z)).iProvinceID).getArmy(tempDivID)).iArmy);
/*     */           } else {
/*     */             
/* 509 */             textUnits = GameValues.fog.TEXT_UNKNOWN_ARMIES;
/*     */           } 
/*     */           
/* 512 */           menuElements.add(new ButtonArmyID((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(z)).iProvinceID).getArmy(tempDivID)).civID, (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(z)).iProvinceID).getArmy(tempDivID)).provinceID, textUnits, buttonX, buttonY, z)
/*     */               {
/*     */                 public void actionElement() {
/* 515 */                   if (InGame_ProvinceArmy.iActiveID == getCurrent()) {
/* 516 */                     if (Game.activeArmySize > 1) {
/*     */                       
/* 518 */                       Game.HoveredArmy tempActive = Game.activeArmy.get(InGame_ProvinceArmy.iActiveID);
/* 519 */                       Game.clearActiveArmy();
/*     */                       
/* 521 */                       Game.addActiveArmy(tempActive);
/*     */                       
/* 523 */                       InGame_ProvinceArmy.iActiveID = 0;
/* 524 */                       InGame_ProvinceArmy.sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key;
/* 525 */                       Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */                     } else {
/*     */                       
/* 528 */                       int nArmyID = Game.getProvince(this.iProvinceID).getArmyKeyID(InGame_ProvinceArmy.key);
/*     */                       
/* 530 */                       if (nArmyID < 0) {
/* 531 */                         for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 532 */                           int outID = Game.getProvince(i).getArmyKeyID(InGame_ProvinceArmy.key, this.iCivID);
/*     */                           
/* 534 */                           if (outID >= 0) {
/* 535 */                             this.iProvinceID = i;
/* 536 */                             nArmyID = outID;
/*     */                             
/*     */                             break;
/*     */                           } 
/*     */                         } 
/*     */                       }
/* 542 */                       if (nArmyID >= 0) {
/* 543 */                         if (Game.activeArmySize == 1 && ((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals((Game.getProvince(this.iProvinceID).getArmy(nArmyID)).key)) {
/* 544 */                           Game.mapCoords.centerToProvinceID(this.iProvinceID);
/*     */                         } else {
/*     */                           
/* 547 */                           Game.clearActiveArmy();
/*     */                           
/* 549 */                           Game.HoveredArmy nHA = new Game.HoveredArmy();
/*     */                           
/* 551 */                           nHA.key = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).key;
/* 552 */                           nHA.iCivID = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).civID;
/* 553 */                           nHA.iProvinceID = this.iProvinceID;
/* 554 */                           nHA.iArmyID = nArmyID;
/*     */                           
/* 556 */                           Game.addActiveArmy(nHA);
/* 557 */                           ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*     */                         } 
/*     */                       }
/*     */                     } 
/*     */                   } else {
/*     */                     
/* 563 */                     InGame_ProvinceArmy.iActiveID = getCurrent();
/* 564 */                     InGame_ProvinceArmy.sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key;
/* 565 */                     Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElementPPM() {
/* 571 */                   if (InGame_ProvinceArmy.iActiveID == getCurrent()) {
/* 572 */                     InGame_ProvinceArmy.iActiveID = 0;
/* 573 */                     InGame_ProvinceArmy.sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key;
/* 574 */                   } else if (getCurrent() < InGame_ProvinceArmy.iActiveID) {
/* 575 */                     InGame_ProvinceArmy.iActiveID = Math.max(0, InGame_ProvinceArmy.iActiveID - 1);
/* 576 */                     InGame_ProvinceArmy.sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key;
/*     */                   } 
/* 578 */                   Game.removeActiveArmy(getCurrent());
/*     */                   
/* 580 */                   if (Game.activeArmySize > 0) {
/* 581 */                     Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */                   } else {
/*     */                     
/* 584 */                     Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*     */                   } 
/*     */                 }
/*     */               });
/*     */           
/* 589 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 594 */     buttonY = 0;
/*     */     
/* 596 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 597 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 598 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 602 */     int menuHeight = Math.max(CFG.PADDING, buttonY);
/*     */     
/* 604 */     initMenu(null, mPosX, mPosY, mWidth, menuHeight, menuElements, false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 609 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 615 */     super.onHovered();
/*     */     
/* 617 */     Game.menuManager.setOrderOfMenu_InGameProvinceArmy();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 622 */     return super.getMenuPosY() + InGame_ProvinceArmy.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 627 */     return super.getPosY() + InGame_ProvinceArmy.nTranslateY + InGame_ProvinceArmy.chooseProvinceExtraY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 632 */     return super.getPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 637 */     return super.getMenuPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 641 */     if (!hasValidActiveArmySelection()) {
/* 642 */       Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*     */       return;
/*     */     } 
/* 645 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceArmyTopBar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
