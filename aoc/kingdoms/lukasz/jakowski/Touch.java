/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*     */ import aoc.kingdoms.lukasz.map.map.Ship.Ship2;
/*     */ import aoc.kingdoms.lukasz.map.map.Ship.ShipManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceHover;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SellProvince;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.List;
/*     */ 
/*     */ public class Touch {
/*  13 */   public static int buttonTouch = 0;
/*     */   
/*  15 */   public static int mousePosX = 0;
/*  16 */   public static int mousePosY = 0; public static boolean selectArmiesMode = false;
/*     */   private static boolean sellProvinceMiddleSelectMode = false;
/*     */   public static final int CAPITAL_FLAG_L = 4;
/*     */   public static final int CAPITAL_FLAG_M = 1;
/*     */   
/*     */   protected static final void setMousePosXY(int nMousePosX, int nMousePosY) {
/*  21 */     mousePosX = nMousePosX;
/*  22 */     mousePosY = nMousePosY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int getMousePosX() {
/*  28 */     return mousePosX;
/*     */   }
/*     */   
/*     */   public static final int getMousePosY() {
/*  32 */     return mousePosY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void actionDown(int nPosX, int nPosY, int nPointer, int button) {
/*     */     if (nPointer == 0 && button == 2 && isSellProvinceMiddleSelectAllowed()) {
/*     */       if (!Game.menuManager.actionDown(nPosX, nPosY)) {
/*     */         sellProvinceMiddleSelectMode = true;
/*     */         Game.mapTouchManager.iSelectBoxX = nPosX;
/*     */         Game.mapTouchManager.iSelectBoxY = nPosY;
/*     */         Game.mapTouchManager.iSelectBoxWidth = 1;
/*     */         Game.mapTouchManager.iSelectBoxHeight = 1;
/*     */         Game.mapTouchManager.selectMode = true;
/*     */         actionMove_Hover(nPosX, nPosY);
/*     */       }
/*     */       return;
/*     */     }
/*  38 */     if (nPointer == 0 && 
/*  39 */       !Game.menuManager.actionDown(nPosX, nPosY)) {
/*  40 */       if (selectArmiesMode) {
/*  41 */         Game.mapTouchManager.iSelectBoxX = nPosX;
/*  42 */         Game.mapTouchManager.iSelectBoxY = nPosY;
/*     */         
/*  44 */         Game.mapTouchManager.iSelectBoxWidth = 1;
/*  45 */         Game.mapTouchManager.iSelectBoxHeight = 1;
/*     */         
/*  47 */         Game.mapTouchManager.selectMode = true;
/*     */         
/*  49 */         selectArmiesMode = false;
/*     */       } else {
/*     */         
/*  52 */         Game.mapTouchManager.actionDown(nPosX, nPosY, nPointer, button);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected final void actionMove(int nPosX, int nPosY, int nPosX2, int nPosY2) {
/*  59 */     Game.mapTouchManager.actionMove(nPosX, nPosY, nPosX2, nPosY2);
/*     */   }
/*     */   
/*     */   protected final void actionMove(int nPosX, int nPosY, int nPointer) {
/*     */     if (nPointer == 0 && (sellProvinceMiddleSelectMode || buttonTouch == 2) && isSellProvinceMiddleSelectAllowed()) {
/*     */       if (!sellProvinceMiddleSelectMode) {
/*     */         sellProvinceMiddleSelectMode = true;
/*     */         Game.mapTouchManager.iSelectBoxX = nPosX;
/*     */         Game.mapTouchManager.iSelectBoxY = nPosY;
/*     */         Game.mapTouchManager.iSelectBoxWidth = 1;
/*     */         Game.mapTouchManager.iSelectBoxHeight = 1;
/*     */         Game.mapTouchManager.selectMode = true;
/*     */       }
/*     */       if (!Game.menuManager.actionMove(nPosX, nPosY)) {
/*     */         Game.mapTouchManager.iSelectBoxWidth = nPosX - Game.mapTouchManager.iSelectBoxX;
/*     */         Game.mapTouchManager.iSelectBoxHeight = nPosY - Game.mapTouchManager.iSelectBoxY;
/*     */         actionMove_Hover(nPosX, nPosY);
/*     */       }
/*     */       return;
/*     */     }
/*  63 */     if (nPointer == 0 && 
/*  64 */       !Game.menuManager.actionMove(nPosX, nPosY)) {
/*  65 */       Game.mapTouchManager.actionMove(nPosX, nPosY, nPointer);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected final void actionUp(int nPosX, int nPosY, int nPointer, int button) {
/*     */     if (nPointer == 0 && sellProvinceMiddleSelectMode) {
/*     */       actionMove_Hover(nPosX, nPosY);
/*     */       sellProvincesInMiddleSelectBox();
/*     */       sellProvinceMiddleSelectMode = false;
/*     */       Game.mapTouchManager.selectMode = false;
/*     */       resetAllModes();
/*     */       if (!CFG.isDesktop()) {
/*     */         Game.hoverManager.resetHoverActive_Menu();
/*     */       }
/*     */       return;
/*     */     }
/*  71 */     if (nPointer == 0) {
/*  72 */       if (!Game.menuManager.actionUp(nPosX, nPosY, nPointer, button)) {
/*  73 */         Game.mapTouchManager.actionUp(nPosX, nPosY, nPointer, button);
/*     */       }
/*     */       
/*  76 */       resetAllModes();
/*     */     }
/*  78 */     else if (Game.mapScale.getScaleMode()) {
/*  79 */       resetAllModes();
/*     */     } 
/*     */     
/*  82 */     if (!CFG.isDesktop()) {
/*  83 */       Game.hoverManager.resetHoverActive_Menu();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void actionMove_Hover(int nPosX, int nPosY) {
/*  90 */     if (Game.menuManager.getFromViewID() < 0) {
/*  91 */       if (Game.hoverManager.actionMove_Hover(nPosX, nPosY, false));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  98 */       if (Game.hoverManager.hoverActiveMenuElementID < 0 && Game.hoverManager.hoverActiveSliderMenuID < 0 && Game.hoverManager.hoverActiveMenuTitleID < 0) {
/*  99 */         if (Renderer.drawArmyInProvince) {
/* 100 */           if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE) {
/* 101 */             if (Game.menuManager.getInGame()) {
/* 102 */               if (updateHoveredArmy(nPosX, nPosY)) {
/* 103 */                 Game.iHoveredProvinceID = -1;
/* 104 */                 Game.hoveredBattle.iProvinceID = -1;
/* 105 */                 Game.hoveredSiegeID = -1;
/* 106 */                 Game.hoveredShipID = -1;
/*     */               }
/* 108 */               else if (updateHoveredBattle(nPosX, nPosY)) {
/* 109 */                 Game.iHoveredProvinceID = -1;
/* 110 */                 Game.hoveredArmy.iProvinceID = -1;
/* 111 */                 Game.hoveredSiegeID = -1;
/* 112 */                 Game.hoveredShipID = -1;
/*     */               }
/* 114 */               else if (updateHoveredSiege(nPosX, nPosY)) {
/* 115 */                 Game.iHoveredProvinceID = -1;
/* 116 */                 Game.hoveredArmy.iProvinceID = -1;
/* 117 */                 Game.hoveredBattle.iProvinceID = -1;
/* 118 */                 Game.hoveredShipID = -1;
/*     */               }
/* 120 */               else if (updateHoveredCapitalProvince_Flag(nPosX, nPosY)) {
/* 121 */                 Game.iHoveredProvinceID = -1;
/* 122 */                 Game.hoveredBattle.iProvinceID = -1;
/* 123 */                 Game.hoveredSiegeID = -1;
/* 124 */                 Game.hoveredShipID = -1;
/*     */               }
/* 126 */               else if (updateHoveredShip(nPosX, nPosY)) {
/* 127 */                 Game.iHoveredProvinceID = -1;
/* 128 */                 Game.hoveredArmy.iProvinceID = -1;
/* 129 */                 Game.hoveredBattle.iProvinceID = -1;
/* 130 */                 Game.hoveredSiegeID = -1;
/*     */               } else {
/*     */                 
/* 133 */                 Game.updateHoveredProvince_Hover(nPosX, nPosY);
/*     */               }
/*     */             
/* 136 */             } else if ((Game.menuManager.getInNewGame() || Game.menuManager.getInGameLost()) && updateHoveredCapitalProvince_Flag(nPosX, nPosY)) {
/* 137 */               Game.iHoveredProvinceID = -1;
/* 138 */               Game.hoveredBattle.iProvinceID = -1;
/* 139 */               Game.hoveredSiegeID = -1;
/* 140 */               Game.hoveredShipID = -1;
/*     */             } else {
/*     */               
/* 143 */               Game.updateHoveredProvince_Hover(nPosX, nPosY);
/*     */             } 
/*     */           } else {
/*     */             
/* 147 */             Game.updateHoveredProvince_Hover(nPosX, nPosY);
/*     */           } 
/*     */         } else {
/*     */           
/* 151 */           Game.updateHoveredProvince_HoverInMapMode(nPosX, nPosY);
/*     */         } 
/*     */       } else {
/*     */         
/* 155 */         Game.hoveredArmy.iProvinceID = -1;
/* 156 */         Game.hoveredBattle.iProvinceID = -1;
/* 157 */         Game.hoveredSiegeID = -1;
/* 158 */         Game.hoveredShipID = -1;
/*     */         
/* 160 */         Game.provinceHover_Informations = null;
/* 161 */         Game.iHoveredProvinceID = -1;
/*     */       } 
/*     */       
/* 164 */       Game.hoverManager.updateHoveredMenuElement_Hover(nPosX, nPosY);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final boolean isSellProvinceMiddleSelectAllowed() {
/*     */     return (Game.menuManager.getInGame() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES);
/*     */   }
/*     */   
/*     */   private static final void sellProvincesInMiddleSelectBox() {
/*     */     try {
/*     */       int minX = Math.min(Game.mapTouchManager.iSelectBoxX, Game.mapTouchManager.iSelectBoxX + Game.mapTouchManager.iSelectBoxWidth);
/*     */       int maxX = Math.max(Game.mapTouchManager.iSelectBoxX, Game.mapTouchManager.iSelectBoxX + Game.mapTouchManager.iSelectBoxWidth);
/*     */       int minY = Math.min(Game.mapTouchManager.iSelectBoxY, Game.mapTouchManager.iSelectBoxY + Game.mapTouchManager.iSelectBoxHeight);
/*     */       int maxY = Math.max(Game.mapTouchManager.iSelectBoxY, Game.mapTouchManager.iSelectBoxY + Game.mapTouchManager.iSelectBoxHeight);
/*     */       int sold = 0;
/*     */       for (int i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*     */         if (sellProvinceIfInsideBox(Game.getProvinceInViewID(i), minX, maxX, minY, maxY)) {
/*     */           sold++;
/*     */         }
/*     */       }
/*     */       for (int i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*     */         if (sellProvinceIfInsideBox(Game.getExtraProvinceInViewID(i), minX, maxX, minY, maxY)) {
/*     */           sold++;
/*     */         }
/*     */       }
/*     */       sold += sellProvincesByHoverScan(minX, maxX, minY, maxY);
/*     */       if (sold == 0 && Game.iHoveredProvinceID >= 0) {
/*     */         sellProvinceFromMiddleSelect(Game.iHoveredProvinceID);
/*     */       }
/*     */       ProvinceHover.provinceHoverBuild.build();
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final int sellProvincesByHoverScan(int minX, int maxX, int minY, int maxY) {
/*     */     int sold = 0;
/*     */     try {
/*     */       int step = Math.max(18, CFG.PADDING * 4);
/*     */       for (int x = minX; x <= maxX; x += step) {
/*     */         for (int y = minY; y <= maxY; y += step) {
/*     */           Game.updateHoveredProvince_HoverInMapMode(x, y);
/*     */           if (Game.iHoveredProvinceID >= 0 && sellProvinceFromMiddleSelect(Game.iHoveredProvinceID)) {
/*     */             sold++;
/*     */           }
/*     */         }
/*     */       }
/*     */       Game.updateHoveredProvince_HoverInMapMode(maxX, maxY);
/*     */       if (Game.iHoveredProvinceID >= 0 && sellProvinceFromMiddleSelect(Game.iHoveredProvinceID)) {
/*     */         sold++;
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */     return sold;
/*     */   }
/*     */   
/*     */   private static final boolean sellProvinceIfInsideBox(int provinceID, int minX, int maxX, int minY, int maxY) {
/*     */     try {
/*     */       if (provinceID < 0 || Game.getProvince(provinceID).getCitiesSize() <= 0) {
/*     */         return false;
/*     */       }
/*     */       int x = Game.getProvince(provinceID).getCity(0).getDrawPosX(provinceID, Game.mapScale.getCurrentScale());
/*     */       int y = Game.getProvince(provinceID).getCity(0).getDrawPosY(provinceID, Game.mapScale.getCurrentScale());
/*     */       return (x >= minX && x <= maxX && y >= minY && y <= maxY && sellProvinceFromMiddleSelect(provinceID));
/*     */     } catch (Exception ex) {
/*     */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final boolean sellProvinceFromMiddleSelect(int provinceID) {
/*     */     try {
/*     */       if (provinceID >= 0 && Game.getProvince(provinceID).getCivID() == Game.player.iCivID && InGame_SellProvince.getSellProvince(provinceID)) {
/*     */         return true;
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */     return false;
/*     */   }
/*     */   
/*     */   public final boolean updateHoveredShip(int nPosX, int nPosY) {
/* 169 */     if (Game.hoveredShipID >= 0) {
/* 170 */       if (!isMouseOverShip(nPosX, nPosY, Game.hoveredShipID)) {
/* 171 */         Game.hoveredShipID = -1;
/*     */       } else {
/*     */         
/* 174 */         return true;
/*     */       } 
/*     */     }
/*     */     
/* 178 */     for (int i = 0; i < ShipManager.shipLinesSize; i++) {
/* 179 */       if (isMouseOverShip(nPosX, nPosY, i)) {
/* 180 */         Game.hoveredShipID = i;
/*     */         
/* 182 */         ProvinceHover.updateShipHovered();
/* 183 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 187 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean updateHoveredCapitalProvince_Flag(int nPosX, int nPosY) {
/* 191 */     if (Game.iHoveredCapitalProvinceID >= 0) {
/* 192 */       if (!isMouseOverCapitalProvince_Flag(nPosX, nPosY, Game.iHoveredCapitalProvinceID)) {
/* 193 */         Game.iHoveredCapitalProvinceID = -1;
/*     */       } else {
/*     */         
/* 196 */         return true;
/*     */       } 
/*     */     }
/*     */     int i;
/* 200 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 201 */       if ((Game.getProvince(Game.getProvinceInViewID(i))).isCapital && Game.getProvince(Game.getProvinceInViewID(i)).getCitiesSize() > 0 && 
/* 202 */         isMouseOverCapitalProvince_Flag(nPosX, nPosY, Game.getProvinceInViewID(i))) {
/* 203 */         Game.iHoveredCapitalProvinceID = Game.getProvinceInViewID(i);
/*     */         
/* 205 */         ProvinceHover.updateProvinceHoverCapitalFlag();
/* 206 */         return true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 211 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 212 */       if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).isCapital && Game.getProvince(Game.getExtraProvinceInViewID(i)).getCitiesSize() > 0 && 
/* 213 */         isMouseOverCapitalProvince_Flag(nPosX, nPosY, Game.getExtraProvinceInViewID(i))) {
/* 214 */         Game.iHoveredCapitalProvinceID = Game.getExtraProvinceInViewID(i);
/*     */         
/* 216 */         ProvinceHover.updateProvinceHoverCapitalFlag();
/* 217 */         return true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 222 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean updateHoveredBattle(int nPosX, int nPosY) {
/*     */     try {
/* 227 */       if (Game.hoveredBattle.iProvinceID >= 0) {
/* 228 */         for (int j = 0; j < Game.battleManager.getBattleSize(); j++) {
/* 229 */           if ((Game.battleManager.getBattle(j)).provinceID == Game.hoveredBattle.iProvinceID && (Game.battleManager.getBattle(j)).key.equals(Game.hoveredBattle.key)) {
/* 230 */             if (!isMouseOverBattle(nPosX, nPosY, j)) {
/* 231 */               Game.hoveredBattle.iProvinceID = -1;
/*     */               break;
/*     */             } 
/* 234 */             return true;
/*     */           } 
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 242 */       for (int i = 0; i < Game.battleManager.getBattleSize(); i++) {
/* 243 */         if (isMouseOverBattle(nPosX, nPosY, i)) {
/* 244 */           Game.hoveredBattle.iProvinceID = (Game.battleManager.getBattle(i)).provinceID;
/* 245 */           Game.hoveredBattle.key = (Game.battleManager.getBattle(i)).key;
/*     */           
/* 247 */           ProvinceHover.updateProvinceHoverBattle();
/* 248 */           Game.animationHover.resetAnimationData();
/* 249 */           return true;
/*     */         } 
/*     */       } 
/* 252 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 256 */     return false;
/*     */   }
/*     */   
/*     */   public static final boolean isMouseOverBattle(int nPosX, int nPosY, int nBattleID) {
/*     */     try {
/* 261 */       return (nPosX >= (Game.battleManager.getBattle(nBattleID)).posX && nPosX <= (Game.battleManager.getBattle(nBattleID)).posX + (Game.battleManager.getBattle(nBattleID)).battleWidth && nPosY >= (Game.battleManager.getBattle(nBattleID)).posY && nPosY <= (Game.battleManager.getBattle(nBattleID)).posY + ImageManager.getImage(Images.army).getHeight());
/* 262 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 266 */       return false;
/*     */     } 
/*     */   }
/*     */   public static final boolean isMouseOverSiege(int nPosX, int nPosY, int nProvinceID) {
/*     */     try {
/* 271 */       return (nPosX >= SiegeManager.getArmyPosX(nProvinceID) - SiegeManager.getWidth() / 2 && nPosX <= SiegeManager.getArmyPosX(nProvinceID) + SiegeManager.getWidth() / 2 && nPosY >= SiegeManager.getArmyPosY(nProvinceID) - SiegeManager.getHeight() && nPosY <= SiegeManager.getArmyPosY(nProvinceID));
/* 272 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 276 */       return false;
/*     */     } 
/*     */   }
/*     */   public final boolean updateHoveredSiege(int nPosX, int nPosY) {
/*     */     try {
/* 281 */       if (Game.hoveredSiegeID >= 0) {
/* 282 */         if (Game.getProvinceData4(Game.hoveredSiegeID).isUnderSiege() && isMouseOverSiege(nPosX, nPosY, Game.hoveredSiegeID)) {
/* 283 */           return true;
/*     */         }
/*     */         
/* 286 */         Game.hoveredSiegeID = -1;
/*     */       } 
/*     */ 
/*     */       
/* 290 */       for (int i = 0; i < SiegeManager.iProvincesSize; i++) {
/* 291 */         if (isMouseOverSiege(nPosX, nPosY, ((Integer)SiegeManager.lProvinces.get(i)).intValue())) {
/* 292 */           Game.hoveredSiegeID = ((Integer)SiegeManager.lProvinces.get(i)).intValue();
/*     */           
/* 294 */           ProvinceHover.updateProvinceHoverSiege();
/* 295 */           Game.animationHover.resetAnimationData();
/* 296 */           return true;
/*     */         } 
/*     */       } 
/* 299 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 303 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean updateHoveredArmy(int nPosX, int nPosY) {
/*     */     try {
/* 308 */       if (Game.hoveredArmy.iProvinceID >= 0) {
/* 309 */         if (Game.getProvince(Game.hoveredArmy.iProvinceID).getFogDrawArmy()) {
/* 310 */           if (Game.hoveredArmy.iArmyID < Game.getProvince(Game.hoveredArmy.iProvinceID).getArmySize()) {
/* 311 */             if ((Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).inBattle || !isMouseOverArmy(nPosX, nPosY, Game.hoveredArmy.iProvinceID, Game.hoveredArmy.iArmyID)) {
/* 312 */               Game.hoveredArmy.iProvinceID = -1;
/* 313 */               Game.hoveredArmy.iArmyID = 0;
/*     */             } else {
/*     */               
/* 316 */               return true;
/*     */             } 
/*     */           } else {
/*     */             
/* 320 */             Game.hoveredArmy.iProvinceID = -1;
/* 321 */             Game.hoveredArmy.iArmyID = 0;
/*     */           } 
/*     */         } else {
/*     */           
/* 325 */           Game.hoveredArmy.iProvinceID = -1;
/* 326 */           Game.hoveredArmy.iArmyID = 0;
/*     */         } 
/*     */       }
/*     */       int i;
/* 330 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 331 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getFogDrawArmy()) {
/* 332 */           for (int j = 0; j < Game.getProvince(Game.getProvinceInViewID(i)).getArmySize(); j++) {
/* 333 */             if (!(Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).inBattle && isMouseOverArmy(nPosX, nPosY, Game.getProvinceInViewID(i), j)) {
/* 334 */               Game.hoveredArmy.iProvinceID = Game.getProvinceInViewID(i);
/* 335 */               Game.hoveredArmy.iArmyID = j;
/* 336 */               Game.hoveredArmy.key = (Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).key;
/* 337 */               Game.hoveredArmy.iCivID = (Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).civID;
/*     */               
/* 339 */               ProvinceHover.updateProvinceHoverArmy();
/* 340 */               Game.animationHover.resetAnimationData();
/* 341 */               return true;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 347 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 348 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getFogDrawArmy()) {
/* 349 */           for (int j = 0; j < Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmySize(); j++) {
/* 350 */             if (!(Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).inBattle && isMouseOverArmy(nPosX, nPosY, Game.getExtraProvinceInViewID(i), j)) {
/* 351 */               Game.hoveredArmy.iProvinceID = Game.getExtraProvinceInViewID(i);
/* 352 */               Game.hoveredArmy.iArmyID = j;
/* 353 */               Game.hoveredArmy.key = (Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).key;
/* 354 */               Game.hoveredArmy.iCivID = (Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).civID;
/*     */               
/* 356 */               ProvinceHover.updateProvinceHoverArmy();
/* 357 */               Game.animationHover.resetAnimationData();
/* 358 */               return true;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 364 */       for (i = 0; i < Game.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/* 365 */         if (Game.getProvince(Game.getSeaProvinceInViewID(i)).getFogDrawArmy()) {
/* 366 */           for (int j = 0; j < Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmySize(); j++) {
/* 367 */             if (!(Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).inBattle && isMouseOverArmy(nPosX, nPosY, Game.getSeaProvinceInViewID(i), j)) {
/* 368 */               Game.hoveredArmy.iProvinceID = Game.getSeaProvinceInViewID(i);
/* 369 */               Game.hoveredArmy.iArmyID = j;
/* 370 */               Game.hoveredArmy.key = (Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).key;
/* 371 */               Game.hoveredArmy.iCivID = (Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).civID;
/*     */               
/* 373 */               ProvinceHover.updateProvinceHoverArmy();
/* 374 */               Game.animationHover.resetAnimationData();
/* 375 */               return true;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 381 */       for (i = 0; i < Game.NUM_OF_WASTELAND_PROVINCES_IN_VIEW; i++) {
/* 382 */         if (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getFogDrawArmy()) {
/* 383 */           for (int j = 0; j < Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmySize(); j++) {
/* 384 */             if (!(Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).inBattle && isMouseOverArmy(nPosX, nPosY, Game.getWastelandProvinceInViewID(i), j)) {
/* 385 */               Game.hoveredArmy.iProvinceID = Game.getWastelandProvinceInViewID(i);
/* 386 */               Game.hoveredArmy.iArmyID = j;
/* 387 */               Game.hoveredArmy.key = (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).key;
/* 388 */               Game.hoveredArmy.iCivID = (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).civID;
/*     */               
/* 390 */               ProvinceHover.updateProvinceHoverArmy();
/* 391 */               Game.animationHover.resetAnimationData();
/* 392 */               return true;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 397 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 401 */     return false;
/*     */   }
/*     */   
/*     */   public static final boolean isMouseOverArmy(int nPosX, int nPosY, int nProvinceID, int nArmyID) {
/*     */     try {
/* 406 */       int nX = ProvinceDrawArmy.getArmyPosX(nProvinceID, nArmyID);
/* 407 */       int nY = ProvinceDrawArmy.getArmyPosY(nProvinceID, nArmyID);
/* 408 */       int nWidth = ProvinceDrawArmy.getArmyWidth((Game.getProvince(nProvinceID).getArmy(nArmyID)).iArmyWidth);
/* 409 */       int nHeight = ProvinceDrawArmy.getArmyHeight();
/*     */       
/* 411 */       return (nPosX >= nX && nPosX <= nX + nWidth && nPosY >= nY && nPosY <= nY + nHeight);
/* 412 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 416 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean isMouseOverCapitalProvince_Flag(int nPosX, int nPosY, int nProvinceID) {
/*     */     try {
/* 424 */       if (Game.menuManager.getInGame() && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 425 */         if ((Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCivRankID == 4) {
/* 426 */           int n = Game.getProvince(nProvinceID).getCity(0).getDrawPosX(nProvinceID, Game.mapScale.getCurrentScale()) - ImageManager.getImage(Images.flagCapitalOver_l).getWidth() / 2;
/* 427 */           int i1 = Game.getProvince(nProvinceID).getCity(0).getDrawPosY(nProvinceID, Game.mapScale.getCurrentScale());
/* 428 */           int i2 = ImageManager.getImage(Images.flagCapitalOver_l).getWidth();
/* 429 */           int i3 = ImageManager.getImage(Images.flagCapitalOver_l).getHeight();
/*     */           
/* 431 */           return (nPosX >= n && nPosX <= n + i2 && nPosY >= i1 && nPosY <= i1 + i3);
/*     */         } 
/* 433 */         if ((Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCivRankID > 1) {
/* 434 */           int n = Game.getProvince(nProvinceID).getCity(0).getDrawPosX(nProvinceID, Game.mapScale.getCurrentScale()) - ImageManager.getImage(Images.flagCapitalOver).getWidth() / 2;
/* 435 */           int i1 = Game.getProvince(nProvinceID).getCity(0).getDrawPosY(nProvinceID, Game.mapScale.getCurrentScale());
/* 436 */           int i2 = ImageManager.getImage(Images.flagCapitalOver).getWidth();
/* 437 */           int i3 = ImageManager.getImage(Images.flagCapitalOver).getHeight();
/*     */           
/* 439 */           return (nPosX >= n && nPosX <= n + i2 && nPosY >= i1 && nPosY <= i1 + i3);
/*     */         } 
/*     */         
/* 442 */         int i = Game.getProvince(nProvinceID).getCity(0).getDrawPosX(nProvinceID, Game.mapScale.getCurrentScale()) - ImageManager.getImage(Images.flagCapitalOver_s).getWidth() / 2;
/* 443 */         int j = Game.getProvince(nProvinceID).getCity(0).getDrawPosY(nProvinceID, Game.mapScale.getCurrentScale());
/* 444 */         int k = ImageManager.getImage(Images.flagCapitalOver_s).getWidth();
/* 445 */         int m = ImageManager.getImage(Images.flagCapitalOver_s).getHeight();
/*     */         
/* 447 */         return (nPosX >= i && nPosX <= i + k && nPosY >= j && nPosY <= j + m);
/*     */       } 
/*     */       
/* 450 */       int nX = Game.getProvince(nProvinceID).getCity(0).getDrawPosX(nProvinceID, Game.mapScale.getCurrentScale()) - Game.getProvince(nProvinceID).getCity(0).getDrawWidth() / 2;
/* 451 */       int nY = Game.getProvince(nProvinceID).getCity(0).getDrawPosY(nProvinceID, Game.mapScale.getCurrentScale());
/* 452 */       int nWidth = ImageManager.getImage(Images.capitalLeft).getWidth();
/* 453 */       int nHeight = ImageManager.getImage(Images.capitalLeft).getHeight();
/*     */       
/* 455 */       return (nPosX >= nX && nPosX <= nX + nWidth && nPosY >= nY && nPosY <= nY + nHeight);
/*     */     }
/* 457 */     catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 461 */       return false;
/*     */     } 
/*     */   }
/*     */   public static final boolean isMouseOverShip(int nPosX, int nPosY, int shipID) {
/*     */     try {
/* 466 */       int nX = (int)((((Ship2)ShipManager.ships.get(shipID)).posX + Game.mapCoords.getPosX()) * Game.mapScale.getCurrentScale()) - ((Image)((List<Image>)ShipManager.shipImg.get(0)).get(0)).getWidth() / 2;
/* 467 */       int nY = (int)((((Ship2)ShipManager.ships.get(shipID)).posY + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale()) - ((Image)((List<Image>)ShipManager.shipImg.get(0)).get(0)).getHeight() / 2;
/* 468 */       int nWidth = ((Image)((List<Image>)ShipManager.shipImg.get(0)).get(0)).getWidth();
/* 469 */       int nHeight = ((Image)((List<Image>)ShipManager.shipImg.get(0)).get(0)).getHeight();
/*     */       
/* 471 */       return (nPosX >= nX && nPosX <= nX + nWidth && nPosY >= nY && nPosY <= nY + nHeight);
/* 472 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 476 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void resetAllModes() {
/* 482 */     Game.menuManager.setActiveSliderMenuID(-1);
/* 483 */     Game.menuManager.setActiveMenuElementID(-1);
/*     */     
/* 485 */     Game.menuManager.setCloseMenuMode(false);
/* 486 */     Game.menuManager.setMenu_MoveByTitleMode(false);
/* 487 */     Game.menuManager.setMenu_ResizeMode(false);
/* 488 */     Game.menuManager.setMenu_MoveInnerElements(false);
/* 489 */     Game.menuManager.setPieChartMode(false);
/* 490 */     Game.menuManager.setTextScrollableMode(false);
/* 491 */     Game.menuManager.setColorPickerMode(false);
/*     */     
/* 493 */     Game.menuManager.graphVertical_ScrollMode_X = false;
/* 494 */     Game.menuManager.graphVertical_ScrollMode_Y = false;
/*     */     
/* 496 */     Game.mapScale.resetScaleInfo();
/* 497 */     Game.mapScroll.resetScrollInfo();
/*     */     
/* 499 */     Game.mapTouchManager.selectMode = false;
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Touch.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
