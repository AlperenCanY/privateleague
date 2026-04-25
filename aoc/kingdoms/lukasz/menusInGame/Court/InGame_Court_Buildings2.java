/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_Court_Buildings2
/*     */   extends Menu
/*     */ {
/*  43 */   public static Point_XY oBuildingID = null;
/*     */   
/*  45 */   public static int savePos_X = 0;
/*  46 */   public static int savePos_Y = 0;
/*     */   
/*  48 */   public static int saveMenuPos_X = 0;
/*  49 */   public static int saveMenuPos_Y = 0;
/*     */   
/*     */   public static boolean SHOW_BONUSES = true;
/*     */   
/*  53 */   public static int modeID = -1;
/*     */   
/*     */   public InGame_Court_Buildings2() {
/*  56 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  58 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  60 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  63 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  64 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  66 */     int buttonYPadding = CFG.PADDING;
/*  67 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  68 */     int buttonY = 0;
/*     */ 
/*     */     
/*  71 */     int tW0 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.8F);
/*  72 */     int tW1 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.2F);
/*     */     
/*  74 */     oBuildingID = null;
/*     */     
/*  76 */     int tempAdded = 0;
/*     */     
/*  78 */     int topButtonW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/*  80 */     Civilization civPlayer = Game.getCiv(Game.player.iCivID);
/*     */     
/*  82 */     int buildingsConstructedAll = 0;
/*     */     
/*  84 */     for (int i = 0; i < civPlayer.getNumOfProvinces(); i++) {
/*  85 */       buildingsConstructedAll += (Game.getProvince(civPlayer.getProvinceID(i))).iBuildingsSize;
/*     */     }
/*     */     
/*  88 */     int titleW = (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 4;
/*     */     
/*  90 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("All"), Images.boxTitleBORDERWIDTH, buttonY, titleW, CFG.BUTTON_HEIGHT4, (modeID == -1))
/*     */         {
/*     */           public void actionElement() {
/*  93 */             if (InGame_Court_Buildings2.modeID != -1) {
/*  94 */               InGame_Court_Buildings2.modeID = -1;
/*     */               
/*  96 */               Game.menuManager.rebuildInGame_Buildings2SavePos();
/*  97 */               Game.menuManager.setVisibleInGame_Court(true);
/*  98 */               InGame_Court.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 104 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 105 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 107 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 108 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.buildings, CFG.PADDING, 0));
/* 109 */             nElements.add(new MenuElement_HoverElement(nData));
/* 110 */             nData.clear();
/*     */             
/* 112 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 117 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 120 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Administration"), Images.boxTitleBORDERWIDTH + titleW, buttonY, titleW, CFG.BUTTON_HEIGHT4, (modeID == 0))
/*     */         {
/*     */           public void actionElement() {
/* 123 */             if (InGame_Court_Buildings2.modeID != 0) {
/* 124 */               InGame_Court_Buildings2.modeID = 0;
/*     */               
/* 126 */               Game.menuManager.rebuildInGame_Buildings2SavePos();
/* 127 */               Game.menuManager.setVisibleInGame_Court(true);
/* 128 */               InGame_Court.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 134 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 135 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 137 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 138 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
/* 139 */             nElements.add(new MenuElement_HoverElement(nData));
/* 140 */             nData.clear();
/*     */             
/* 142 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 147 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 150 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Military"), Images.boxTitleBORDERWIDTH + titleW * 2, buttonY, titleW, CFG.BUTTON_HEIGHT4, (modeID == 1))
/*     */         {
/*     */           public void actionElement() {
/* 153 */             if (InGame_Court_Buildings2.modeID != 1) {
/* 154 */               InGame_Court_Buildings2.modeID = 1;
/*     */               
/* 156 */               Game.menuManager.rebuildInGame_Buildings2SavePos();
/* 157 */               Game.menuManager.setVisibleInGame_Court(true);
/* 158 */               InGame_Court.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 164 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 165 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 167 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 168 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 169 */             nElements.add(new MenuElement_HoverElement(nData));
/* 170 */             nData.clear();
/*     */             
/* 172 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 177 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 180 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Economy"), Images.boxTitleBORDERWIDTH + titleW * 3, buttonY, titleW, CFG.BUTTON_HEIGHT4, (modeID == 2))
/*     */         {
/*     */           public void actionElement() {
/* 183 */             if (InGame_Court_Buildings2.modeID != 2) {
/* 184 */               InGame_Court_Buildings2.modeID = 2;
/*     */               
/* 186 */               Game.menuManager.rebuildInGame_Buildings2SavePos();
/* 187 */               Game.menuManager.setVisibleInGame_Court(true);
/* 188 */               InGame_Court.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 194 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 195 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 197 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 198 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 199 */             nElements.add(new MenuElement_HoverElement(nData));
/* 200 */             nData.clear();
/*     */             
/* 202 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 207 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 210 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 212 */     menuElements.add(new ButtonCurrentSituation("" + CFG.getNumberWithSpaces("" + buildingsConstructedAll), Images.buildings, paddingLeft, buttonY, topButtonW, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void buildElementHover() {
/* 215 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 216 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 218 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingsConstructed") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 219 */             nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 220 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.buildings, CFG.PADDING, 0));
/* 221 */             nElements.add(new MenuElement_HoverElement(nData));
/* 222 */             nData.clear();
/*     */             
/* 224 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 228 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get("Bonuses"), SHOW_BONUSES ? Images.v : Images.x, paddingLeft + CFG.PADDING + topButtonW, buttonY, topButtonW, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/* 231 */             InGame_Court_Buildings2.SHOW_BONUSES = !InGame_Court_Buildings2.SHOW_BONUSES;
/* 232 */             Game.menuManager.rebuildInGame_Buildings2SavePos();
/* 233 */             Game.menuManager.setVisibleInGame_Court(true);
/* 234 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 239 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 240 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 242 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Bonuses"), Colors.HOVER_GOLD));
/* 243 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.information, CFG.PADDING, 0));
/* 244 */             nElements.add(new MenuElement_HoverElement(nData));
/* 245 */             nData.clear();
/*     */             
/* 247 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 252 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/* 255 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     int x;
/* 257 */     for (x = (modeID == -1) ? 0 : modeID; x < ((modeID == -1) ? 3 : (modeID + 1)); x++) {
/* 258 */       menuElements.add(new Text_Title_v2Center(
/* 259 */             (x == 0) ? Game.lang.get("Administration") : ((x == 1) ? Game.lang.get("Military") : Game.lang.get("Economy")), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*     */       
/* 261 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 263 */       tempAdded = 0;
/*     */       
/* 265 */       for (int j = 0; j < BuildingsManager.buildingsSize; j++) {
/* 266 */         for (int k = 0; k < ((Integer)BuildingsManager.buildingSize.get(j)).intValue(); k++) {
/* 267 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).GroupID == x && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).UniqueCapitalBuilding && 
/* 268 */             civPlayer.isBuildingResearched(j, k) && (((BuildingsManager.Buildings)BuildingsManager.buildings
/* 269 */             .get(j)).RequiredGovernmentID < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredGovernmentID == civPlayer.getIdeologyID()) && (((BuildingsManager.Buildings)BuildingsManager.buildings
/* 270 */             .get(j)).RequiredReligionID < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredReligionID == civPlayer.getReligionID())) {
/*     */             
/* 272 */             tempAdded++;
/*     */             
/* 274 */             int tNum = 0;
/* 275 */             int tPossible = 0;
/*     */             
/* 277 */             for (int m = 0; m < civPlayer.getNumOfProvinces(); m++) {
/* 278 */               if (!((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).SeaAccessRequired || 
/* 279 */                 Game.getProvince(civPlayer.getProvinceID(m)).getLevelOfPort() >= 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 284 */                 if (Game.getProvince(civPlayer.getProvinceID(m)).buildingBuilt(j, k) || Game.getProvince(civPlayer.getProvinceID(m)).isUnderConstruction(j, k)) {
/* 285 */                   tNum++;
/*     */                 }
/*     */                 
/* 288 */                 tPossible++;
/*     */               } 
/*     */             } 
/* 291 */             int tempY = buttonY;
/*     */             
/* 293 */             menuElements.add(new ButtonBuilding_Special(true, j, k, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true, "" + tNum + " / " + tPossible, (tNum > 0 && tNum == tPossible))
/*     */                 {
/*     */                   public void actionElement() {
/* 296 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 297 */                     Game.setActiveProvinceID(-1);
/* 298 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */                     
/* 300 */                     InGame_Court_Buildings2.oBuildingID = new Point_XY(getValue1(), getValue2());
/* 301 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_BUILDING);
/*     */                     
/* 303 */                     Game.menuManager.savePosInGame_Buildings2();
/* 304 */                     Game.menuManager.rebuildInGame_Build();
/* 305 */                     Game.menuManager.setVisibleInGame_Court(true);
/*     */                     
/* 307 */                     InGame_Court.lTime = 0L;
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void actionElementPPM() {
/*     */                     try {
/* 313 */                       int startedConstruction = 0;
/*     */                       
/* 315 */                       for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 316 */                         if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).addBuildingConstruction(getValue1(), getValue2())) {
/* 317 */                           startedConstruction++;
/*     */                         }
/*     */                       } 
/*     */                       
/* 321 */                       if (startedConstruction > 0) {
/* 322 */                         Game.menuManager.addToastGold(Game.lang.get("UnderConstruction") + ": " + startedConstruction, Images.build);
/*     */                       } else {
/* 324 */                         Game.menuManager.addToast_Error(Game.lang.get("UnderConstruction") + ": " + startedConstruction, Images.build);
/*     */                       } 
/* 326 */                     } catch (Exception ex) {
/* 327 */                       CFG.exceptionStack(ex);
/*     */                     } 
/*     */                   }
/*     */                 });
/* 331 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */             
/* 333 */             if (SHOW_BONUSES) {
/* 334 */               List<MenuElement> bonuses = ButtonBuilding.getBuildingBonuses(j, k, paddingLeft + CFG.PADDING, menuWidth);
/*     */               
/* 336 */               if (!bonuses.isEmpty()) {
/* 337 */                 for (int a = 0; a < bonuses.size(); a++) {
/* 338 */                   ((MenuElement)bonuses.get(a)).setPosY(buttonY);
/* 339 */                   menuElements.add(bonuses.get(a));
/*     */                   
/* 341 */                   buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */                 } 
/*     */                 
/* 344 */                 tempY = buttonY - tempY;
/* 345 */                 menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - tempY, menuWidth - paddingLeft * 2, tempY));
/* 346 */                 buttonY += CFG.PADDING;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 354 */       if (tempAdded == 0) {
/* 355 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 356 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       } 
/*     */     } 
/*     */     
/* 360 */     if (modeID == -1 || modeID == 2) {
/* 361 */       menuElements.add(new Text_Title_v2Center(Game.lang.get("Resources"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*     */       
/* 363 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 365 */       tempAdded = 0;
/*     */       
/* 367 */       for (int j = BuildingsManager.buildingsResourceStartID; j < BuildingsManager.buildingsResourceSize; j++) {
/* 368 */         for (int k = 0; k < ((Integer)BuildingsManager.buildingSize.get(j)).intValue(); k++) {
/* 369 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredResource >= 0 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).UniqueCapitalBuilding && 
/* 370 */             civPlayer.isBuildingResearched(j, k) && (((BuildingsManager.Buildings)BuildingsManager.buildings
/* 371 */             .get(j)).RequiredGovernmentID < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredGovernmentID == civPlayer.getIdeologyID()) && (((BuildingsManager.Buildings)BuildingsManager.buildings
/* 372 */             .get(j)).RequiredReligionID < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredReligionID == civPlayer.getReligionID())) {
/*     */             
/* 374 */             int tNum = 0;
/* 375 */             int tPossible = 0;
/*     */             
/* 377 */             for (int m = 0; m < civPlayer.getNumOfProvinces(); m++) {
/* 378 */               if (Game.getProvince(civPlayer.getProvinceID(m)).buildingBuilt(j, k) || Game.getProvince(civPlayer.getProvinceID(m)).isUnderConstruction(j, k)) {
/* 379 */                 tNum++;
/*     */               }
/*     */               
/* 382 */               if (Game.getProvince(civPlayer.getProvinceID(m)).getResourceID() == ((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredResource) {
/* 383 */                 tPossible++;
/*     */               }
/*     */             } 
/*     */             
/* 387 */             if (tPossible > 0) {
/* 388 */               tempAdded++;
/*     */               
/* 390 */               int tempY = buttonY;
/*     */               
/* 392 */               menuElements.add(new ButtonBuilding_Special(true, j, k, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true, "" + tNum + " / " + tPossible, (tNum > 0 && tNum == tPossible))
/*     */                   {
/*     */                     public void actionElement() {
/* 395 */                       Game.gameActiveProvince.resetLastActiveProvince();
/* 396 */                       Game.setActiveProvinceID(-1);
/* 397 */                       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */                       
/* 399 */                       InGame_Court_Buildings2.oBuildingID = new Point_XY(getValue1(), getValue2());
/* 400 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_BUILDING);
/*     */                       
/* 402 */                       Game.menuManager.savePosInGame_Buildings2();
/* 403 */                       Game.menuManager.rebuildInGame_Build();
/* 404 */                       Game.menuManager.setVisibleInGame_Court(true);
/*     */                       
/* 406 */                       InGame_Court.lTime = 0L;
/*     */                     }
/*     */ 
/*     */                     
/*     */                     public void actionElementPPM() {
/*     */                       try {
/* 412 */                         int startedConstruction = 0;
/*     */                         
/* 414 */                         for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 415 */                           if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).addBuildingConstruction(getValue1(), getValue2())) {
/* 416 */                             startedConstruction++;
/*     */                           }
/*     */                         } 
/*     */                         
/* 420 */                         if (startedConstruction > 0) {
/* 421 */                           Game.menuManager.addToastGold(Game.lang.get("UnderConstruction") + ": " + startedConstruction, Images.build);
/*     */                         } else {
/* 423 */                           Game.menuManager.addToast_Error(Game.lang.get("UnderConstruction") + ": " + startedConstruction, Images.build);
/*     */                         } 
/* 425 */                       } catch (Exception ex) {
/* 426 */                         CFG.exceptionStack(ex);
/*     */                       } 
/*     */                     }
/*     */                   });
/* 430 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */               
/* 432 */               if (SHOW_BONUSES) {
/* 433 */                 List<MenuElement> bonuses = ButtonBuilding.getBuildingBonuses(j, k, paddingLeft + CFG.PADDING, menuWidth);
/*     */                 
/* 435 */                 if (!bonuses.isEmpty()) {
/* 436 */                   for (int a = 0; a < bonuses.size(); a++) {
/* 437 */                     ((MenuElement)bonuses.get(a)).setPosY(buttonY);
/* 438 */                     menuElements.add(bonuses.get(a));
/*     */                     
/* 440 */                     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */                   } 
/*     */                   
/* 443 */                   tempY = buttonY - tempY;
/* 444 */                   menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - tempY, menuWidth - paddingLeft * 2, tempY));
/* 445 */                   buttonY += CFG.PADDING;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 454 */       if (GameValues.inGame.SHOW_BUILDINGS_NO_PROVINCES_SIDEBAR) {
/* 455 */         if (modeID == -1) {
/* 456 */           boolean addedTitleNoProvinces = false;
/*     */           
/* 458 */           for (int k = BuildingsManager.buildingsResourceStartID; k < BuildingsManager.buildingsResourceSize; k++) {
/* 459 */             for (int m = 0; m < ((Integer)BuildingsManager.buildingSize.get(k)).intValue(); m++) {
/* 460 */               if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(k)).RequiredResource >= 0 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(k)).UniqueCapitalBuilding && 
/* 461 */                 civPlayer.isBuildingResearched(k, m)) {
/* 462 */                 int tNum = 0;
/* 463 */                 int tPossible = 0;
/*     */                 
/* 465 */                 for (int n = 0; n < civPlayer.getNumOfProvinces(); n++) {
/* 466 */                   if (Game.getProvince(civPlayer.getProvinceID(n)).buildingBuilt(k, m) || Game.getProvince(civPlayer.getProvinceID(n)).isUnderConstruction(k, m)) {
/* 467 */                     tNum++;
/*     */                   }
/*     */                   
/* 470 */                   if (Game.getProvince(civPlayer.getProvinceID(n)).getResourceID() == ((BuildingsManager.Buildings)BuildingsManager.buildings.get(k)).RequiredResource) {
/* 471 */                     tPossible++;
/*     */                   }
/*     */                 } 
/*     */                 
/* 475 */                 if (tPossible == 0) {
/* 476 */                   if (!addedTitleNoProvinces) {
/* 477 */                     menuElements.add(new Text_Title(Game.lang.get("Provinces") + ": 0", -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */                         {
/*     */                           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */                         });
/* 481 */                     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */                     
/* 483 */                     addedTitleNoProvinces = true;
/*     */                   } 
/*     */                   
/* 486 */                   tempAdded++;
/*     */                   
/* 488 */                   int tempY = buttonY;
/*     */                   
/* 490 */                   menuElements.add(new ButtonBuilding_Special(true, k, m, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true, "" + tNum + " / " + tPossible, (tNum > 0 && tNum == tPossible))
/*     */                       {
/*     */                         public void actionElement() {
/* 493 */                           Game.gameActiveProvince.resetLastActiveProvince();
/* 494 */                           Game.setActiveProvinceID(-1);
/* 495 */                           Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */                           
/* 497 */                           InGame_Court_Buildings2.oBuildingID = new Point_XY(getValue1(), getValue2());
/* 498 */                           Game.mapModes.setActiveViewID(Game.mapModes.MODE_BUILDING);
/*     */                           
/* 500 */                           Game.menuManager.savePosInGame_Buildings2();
/* 501 */                           Game.menuManager.rebuildInGame_Build();
/* 502 */                           Game.menuManager.setVisibleInGame_Court(true);
/*     */                           
/* 504 */                           InGame_Court.lTime = 0L;
/*     */                         }
/*     */ 
/*     */                         
/*     */                         public void actionElementPPM() {
/*     */                           try {
/* 510 */                             int startedConstruction = 0;
/*     */                             
/* 512 */                             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 513 */                               if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).addBuildingConstruction(getValue1(), getValue2())) {
/* 514 */                                 startedConstruction++;
/*     */                               }
/*     */                             } 
/*     */                             
/* 518 */                             if (startedConstruction > 0) {
/* 519 */                               Game.menuManager.addToastGold(Game.lang.get("UnderConstruction") + ": " + startedConstruction, Images.build);
/*     */                             } else {
/* 521 */                               Game.menuManager.addToast_Error(Game.lang.get("UnderConstruction") + ": " + startedConstruction, Images.build);
/*     */                             } 
/* 523 */                           } catch (Exception ex) {
/* 524 */                             CFG.exceptionStack(ex);
/*     */                           } 
/*     */                         }
/*     */                       });
/* 528 */                   buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */                   
/* 530 */                   if (SHOW_BONUSES) {
/* 531 */                     List<MenuElement> bonuses = ButtonBuilding.getBuildingBonuses(k, m, paddingLeft + CFG.PADDING, menuWidth);
/*     */                     
/* 533 */                     if (!bonuses.isEmpty()) {
/* 534 */                       for (int a = 0; a < bonuses.size(); a++) {
/* 535 */                         ((MenuElement)bonuses.get(a)).setPosY(buttonY);
/* 536 */                         menuElements.add(bonuses.get(a));
/*     */                         
/* 538 */                         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */                       } 
/*     */                       
/* 541 */                       tempY = buttonY - tempY;
/* 542 */                       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - tempY, menuWidth - paddingLeft * 2, tempY));
/* 543 */                       buttonY += CFG.PADDING;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 553 */         if (tempAdded == 0) {
/* 554 */           menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 555 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 560 */     if (GameValues.inGame.SHOW_TO_BE_RESEARCHED_BUILDINGS_SIDEBAR && modeID == -1) {
/* 561 */       menuElements.add(new Text_Title(Game.lang
/* 562 */             .get("ToBeResearched"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */           });
/*     */       
/* 567 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 569 */       tempAdded = 0;
/*     */       
/* 571 */       for (x = 0; x < 3; x++) {
/* 572 */         for (int k = 0; k < BuildingsManager.buildingsSize; k++) {
/* 573 */           for (int m = 0; m < ((Integer)BuildingsManager.buildingSize.get(k)).intValue(); m++) {
/* 574 */             if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(k)).GroupID == x && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(k)).UniqueCapitalBuilding && 
/* 575 */               !civPlayer.isBuildingResearched(k, m)) {
/* 576 */               tempAdded++;
/*     */               
/* 578 */               int tNum = 0;
/* 579 */               int tPossible = 0;
/*     */               
/* 581 */               for (int n = 0; n < civPlayer.getNumOfProvinces(); n++) {
/* 582 */                 if (Game.getProvince(civPlayer.getProvinceID(n)).buildingBuilt(k, m) || Game.getProvince(civPlayer.getProvinceID(n)).isUnderConstruction(k, m)) {
/* 583 */                   tNum++;
/*     */                 }
/*     */                 
/* 586 */                 tPossible++;
/*     */               } 
/*     */               
/* 589 */               menuElements.add(new ButtonBuilding_Special(true, k, m, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, false, "" + tNum + " / " + tPossible, (tNum > 0 && tNum == tPossible))
/*     */                   {
/*     */                     public void actionElement() {
/* 592 */                       if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 593 */                         Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */                       } else {
/*     */                         
/* 596 */                         Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/* 597 */                         InGame_TechnologyTree.centerToTechID = ((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredTechID[getValue2()];
/* 598 */                         Game.menuManager.rebuildInGame_TechnologyTree(false, true);
/*     */                       } 
/*     */                     }
/*     */                   });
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
/* 613 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 620 */       if (tempAdded == 0) {
/* 621 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 622 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       } 
/*     */       
/* 625 */       tempAdded = 0;
/*     */       
/* 627 */       menuElements.add(new Text_Title(Game.lang
/* 628 */             .get("ToBeResearched") + ": " + Game.lang.get("Resources"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */           });
/*     */       
/* 633 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 635 */       for (int j = BuildingsManager.buildingsResourceStartID; j < BuildingsManager.buildingsResourceSize; j++) {
/* 636 */         for (int k = 0; k < ((Integer)BuildingsManager.buildingSize.get(j)).intValue(); k++) {
/* 637 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredResource >= 0 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).UniqueCapitalBuilding && 
/* 638 */             !civPlayer.isBuildingResearched(j, k)) {
/* 639 */             tempAdded++;
/*     */             
/* 641 */             int tNum = 0;
/* 642 */             int tPossible = 0;
/*     */             
/* 644 */             for (int m = 0; m < civPlayer.getNumOfProvinces(); m++) {
/* 645 */               if (Game.getProvince(civPlayer.getProvinceID(m)).buildingBuilt(j, k) || Game.getProvince(civPlayer.getProvinceID(m)).isUnderConstruction(j, k)) {
/* 646 */                 tNum++;
/*     */               }
/*     */               
/* 649 */               if (Game.getProvince(civPlayer.getProvinceID(m)).getResourceID() == ((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredResource) {
/* 650 */                 tPossible++;
/*     */               }
/*     */             } 
/*     */             
/* 654 */             menuElements.add(new ButtonBuilding_Special(true, j, k, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, false, "" + tNum + " / " + tPossible, (tNum > 0 && tNum == tPossible))
/*     */                 {
/*     */                   public void actionElement() {
/* 657 */                     if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 658 */                       Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */                     } else {
/*     */                       
/* 661 */                       Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/* 662 */                       InGame_TechnologyTree.centerToTechID = ((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredTechID[getValue2()];
/* 663 */                       Game.menuManager.rebuildInGame_TechnologyTree(false, true);
/*     */                     } 
/*     */                   }
/*     */                 });
/*     */             
/* 668 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 674 */       if (tempAdded == 0) {
/* 675 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 676 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       } 
/*     */     } 
/*     */     
/* 680 */     menuY += InGame_CourtOptions.menuH;
/* 681 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 683 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 685 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 687 */     this.drawScrollPositionAlways = false;
/*     */     
/* 689 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Buildings"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 694 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 695 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 698 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 699 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 700 */     ImageManager.getImage(Images.civOptionsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civOptionsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civOptionsOver).getHeight()));
/*     */     
/* 702 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 707 */     super.setVisible(visible);
/* 708 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 709 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 714 */     super.onHovered();
/* 715 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Buildings2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */