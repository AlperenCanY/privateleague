/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ import aoc.kingdoms.lukasz.map.map.MapMode;
/*     */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ 
/*     */ public class GameActiveProvince {
/*     */   public final void actionUp_setActiveProvinceID(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/*  11 */     if (!Game.mapScale.getScaleMode() && Game.mapTouchManager.actionDownPosX + CFG.PADDING * CFG.DENSITY > paramInt1 && Game.mapTouchManager.actionDownPosX - CFG.PADDING * CFG.DENSITY < paramInt1 && Game.mapTouchManager.actionDownPosY + CFG.PADDING * CFG.DENSITY > paramInt2 && Game.mapTouchManager.actionDownPosY - CFG.PADDING * CFG.DENSITY < paramInt2) {
/*  12 */       actionUp_setActiveProvinceID2(paramInt1, paramInt2, paramInt3, paramInt4);
/*     */       
/*  14 */       if (!CFG.brushTool) {
/*  15 */         ((MapMode)Game.mapModes.lMapModes.get(Game.mapModes.iActiveMapModeID)).playSFX_ProvinceClick();
/*     */       }
/*     */       
/*     */       try {
/*  19 */         ProvinceTouchExtraAction.actionUp_SetActiveProvinceID_ExtraAction.extraAction(paramInt1, paramInt2, paramInt3, paramInt4);
/*  20 */       } catch (Exception exception) {
/*  21 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void actionUp_setActiveProvinceID2(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/*  27 */     paramInt1 = (int)(paramInt1 / Game.mapScale.getCurrentScale());
/*  28 */     paramInt2 = (int)(paramInt2 / Game.mapScale.getCurrentScale());
/*     */ 
/*     */     
/*  31 */     if (Game.regroupArmyMode) {
/*  32 */       byte b; int i; for (b = 0, i = 0; b < Game.getProvincesSize(); b++) {
/*  33 */         i = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */         
/*  35 */         if (Game.getProvince(b).getMinX() <= i && Game.getProvince(b).getMaxX() >= i && Game.getProvince(b).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/*  36 */           Game.pathContains(b, i, -Game.mapCoords.getPosY() + paramInt2)) {
/*  37 */           Game.regroupArmy_AddProvince(b);
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/*  44 */       if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/*  45 */         for (b = 0, i = 0; b < Game.getProvincesSize(); b++) {
/*  46 */           if (Game.getProvince(b).getBelowZero()) {
/*  47 */             i = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */             
/*  49 */             if (Game.getProvince(b).getMinX() <= i - Game.mapBG.getWidth() && Game.getProvince(b).getMaxX() >= i - Game.mapBG.getWidth() && Game.getProvince(b).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/*  50 */               Game.pathContains(b, i - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + paramInt2)) {
/*  51 */               Game.regroupArmy_AddProvince(b);
/*     */ 
/*     */ 
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*  60 */     } else if (Game.invasionArmyMode) {
/*  61 */       byte b; int i; for (b = 0, i = 0; b < Game.getProvincesSize(); b++) {
/*  62 */         i = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */         
/*  64 */         if (Game.getProvince(b).getMinX() <= i && Game.getProvince(b).getMaxX() >= i && Game.getProvince(b).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/*  65 */           Game.pathContains(b, i, -Game.mapCoords.getPosY() + paramInt2)) {
/*  66 */           Game.invasionArmy_AddProvince(b);
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/*  73 */       if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/*  74 */         for (b = 0, i = 0; b < Game.getProvincesSize(); b++) {
/*  75 */           if (Game.getProvince(b).getBelowZero()) {
/*  76 */             i = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */             
/*  78 */             if (Game.getProvince(b).getMinX() <= i - Game.mapBG.getWidth() && Game.getProvince(b).getMaxX() >= i - Game.mapBG.getWidth() && Game.getProvince(b).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/*  79 */               Game.pathContains(b, i - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + paramInt2)) {
/*  80 */               Game.invasionArmy_AddProvince(b);
/*     */ 
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } else {
/*  89 */       if (Game.chooseProvinceMode) {
/*  90 */         Game.chooseProvinceMode = false;
/*  91 */         InGame_ProvinceArmy.chooseProvinceExtraY = 0; byte b1;
/*     */         int j;
/*  93 */         for (b1 = 0, j = 0; b1 < Game.getProvincesSize(); b1++) {
/*  94 */           j = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */           
/*  96 */           if (Game.getProvince(b1).getMinX() <= j && Game.getProvince(b1).getMaxX() >= j && Game.getProvince(b1).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b1).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/*  97 */             Game.pathContains(b1, j, -Game.mapCoords.getPosY() + paramInt2)) {
/*  98 */             moveActiveArmiesToProvinceID(b1);
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/*     */         
/* 104 */         if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/* 105 */           for (b1 = 0, j = 0; b1 < Game.getProvincesSize(); b1++) {
/* 106 */             if (Game.getProvince(b1).getBelowZero()) {
/* 107 */               j = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */               
/* 109 */               if (Game.getProvince(b1).getMinX() <= j - Game.mapBG.getWidth() && Game.getProvince(b1).getMaxX() >= j - Game.mapBG.getWidth() && Game.getProvince(b1).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b1).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/* 110 */                 Game.pathContains(b1, j - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + paramInt2)) {
/* 111 */                 moveActiveArmiesToProvinceID(b1);
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */         return;
/*     */       } 
/*     */       byte b;
/*     */       int i;
/* 122 */       for (b = 0, i = 0; b < Game.getProvincesSize(); b++) {
/* 123 */         i = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */         
/* 125 */         if (Game.getProvince(b).getMinX() <= i && Game.getProvince(b).getMaxX() >= i && Game.getProvince(b).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/* 126 */           Game.pathContains(b, i, -Game.mapCoords.getPosY() + paramInt2)) {
/* 127 */           if (b != Game.iActiveProvince) {
/* 128 */             resetLastActiveProvince();
/* 129 */             setActiveProvinceID(b);
/*     */           } else {
/* 131 */             Game.iOldActiveProvinceID = Game.iActiveProvince;
/*     */           } 
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/* 139 */       if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/* 140 */         for (b = 0, i = 0; b < Game.getProvincesSize(); b++) {
/* 141 */           if (Game.getProvince(b).getBelowZero()) {
/* 142 */             i = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */             
/* 144 */             if (Game.getProvince(b).getMinX() <= i - Game.mapBG.getWidth() && Game.getProvince(b).getMaxX() >= i - Game.mapBG.getWidth() && Game.getProvince(b).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/* 145 */               Game.pathContains(b, i - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + paramInt2)) {
/* 146 */               if (b != Game.iActiveProvince) {
/* 147 */                 resetLastActiveProvince();
/* 148 */                 setActiveProvinceID(b);
/*     */               } else {
/* 150 */                 Game.iOldActiveProvinceID = Game.iActiveProvince;
/*     */               } 
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void moveActiveArmiesToProvinceID(int paramInt) {
/* 163 */     for (byte b1 = 0, b2 = 0; b1 < Game.activeArmySize; b1++) {
/* 164 */       if (paramInt != ((Game.HoveredArmy)Game.activeArmy.get(b1)).iProvinceID) {
/* 165 */         if (NavalArmyManager.isNavalArmyDivision(((Game.HoveredArmy)Game.activeArmy.get(b1)).iProvinceID, ((Game.HoveredArmy)Game.activeArmy.get(b1)).key) && !NavalArmyManager.isCoastalOrSeaProvince(paramInt)) {
/* 166 */           if (((Game.HoveredArmy)Game.activeArmy.get(b1)).iCivID == Game.player.iCivID) {
/* 167 */             Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("ChooseAProvince"), Images.provinces);
/*     */           }
/*     */         } else {
/*     */           
/* 171 */           b2 = 0;
/*     */           
/* 173 */           for (byte b = 0; b < b1; b++) {
/* 174 */             if (((Game.HoveredArmy)Game.activeArmy.get(b)).iProvinceID == ((Game.HoveredArmy)Game.activeArmy.get(b1)).iProvinceID) {
/* 175 */               b2++;
/*     */             }
/*     */           } 
/*     */           
/* 179 */           Game.player.playerData.invasion.removeInvasion(((Game.HoveredArmy)Game.activeArmy.get(b1)).key);
/*     */           
/* 181 */           if (((Game.HoveredArmy)Game.activeArmy.get(b1)).iCivID == Game.player.iCivID) {
/* 182 */             Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(b1)).iCivID).newMove(((Game.HoveredArmy)Game.activeArmy.get(b1)).iProvinceID, paramInt, ((Game.HoveredArmy)Game.activeArmy.get(b1)).key, b2, false);
/*     */           }
/*     */           
/* 185 */           Game.soundsManager.playMove();
/*     */           
/* 187 */           if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 188 */             Game.menuManager.rebuildInGame_ProvinceArmy(true, true);
/*     */           }
/*     */         } 
/*     */       } else {
/* 192 */         Game.player.playerData.invasion.removeInvasion(((Game.HoveredArmy)Game.activeArmy.get(b1)).key);
/*     */         
/* 194 */         Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(b1)).iCivID).cancelMove(((Game.HoveredArmy)Game.activeArmy.get(b1)).key);
/*     */         
/* 196 */         if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 197 */           Game.menuManager.rebuildInGame_ProvinceArmy(true, true);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final int mouseOverProvinceID(int paramInt1, int paramInt2) {
/* 204 */     paramInt1 = (int)(paramInt1 / Game.mapScale.getCurrentScale());
/* 205 */     paramInt2 = (int)(paramInt2 / Game.mapScale.getCurrentScale());
/*     */     byte b;
/*     */     int i;
/* 208 */     for (b = 0, i = 0; b < Game.getProvincesSize(); b++) {
/* 209 */       i = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */       
/* 211 */       if (Game.getProvince(b).getMinX() <= i && Game.getProvince(b).getMaxX() >= i && Game.getProvince(b).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/* 212 */         Game.pathContains(b, i, -Game.mapCoords.getPosY() + paramInt2)) {
/* 213 */         return b;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 218 */     if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/* 219 */       for (b = 0, i = 0; b < Game.getProvincesSize(); b++) {
/* 220 */         if (Game.getProvince(b).getBelowZero()) {
/* 221 */           i = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - paramInt1)));
/*     */           
/* 223 */           if (Game.getProvince(b).getMinX() <= i - Game.mapBG.getWidth() && Game.getProvince(b).getMaxX() >= i - Game.mapBG.getWidth() && Game.getProvince(b).getMinY() <= -Game.mapCoords.getPosY() + paramInt2 && Game.getProvince(b).getMaxY() >= -Game.mapCoords.getPosY() + paramInt2 && 
/* 224 */             Game.pathContains(b, i - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + paramInt2)) {
/* 225 */             return b;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 232 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setActiveProvinceID(int paramInt) {
/*     */     try {
/* 240 */       Game.iOldActiveProvinceID = Game.iActiveProvince;
/*     */       
/* 242 */       Game.setActiveProvinceID(paramInt);
/* 243 */       Game.activeProvince_Animation_Data.resetAnimationData();
/*     */       
/* 245 */       Game.clearActiveArmy();
/*     */ 
/*     */       
/* 248 */       if (paramInt >= 0 && 
/* 249 */         Game.getProvince(paramInt).getSeaProvince()) {
/*     */ 
/*     */         
/* 252 */         for (byte b = 0; b < Game.getProvince(paramInt).getArmySize(); b++) {
/* 253 */           if ((Game.getProvince(paramInt).getArmy(b)).civID == Game.player.iCivID) {
/* 254 */             Game.HoveredArmy hoveredArmy = new Game.HoveredArmy();
/*     */             
/* 256 */             hoveredArmy.iProvinceID = paramInt;
/* 257 */             hoveredArmy.key = (Game.getProvince(paramInt).getArmy(b)).key;
/* 258 */             hoveredArmy.iArmyID = b;
/* 259 */             hoveredArmy.iCivID = (Game.getProvince(paramInt).getArmy(b)).civID;
/*     */             
/* 261 */             Game.addActiveArmy(hoveredArmy);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 266 */         if (Game.activeArmySize > 0) {
/* 267 */           Game.setActiveProvinceID(-1);
/*     */           
/* 269 */           Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/* 275 */       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */     }
/* 277 */     catch (NullPointerException nullPointerException) {
/* 278 */       CFG.exceptionStack(nullPointerException);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void resetLastActiveProvince() {
/* 285 */     ProvinceBorderManager.action.resetProvinceID();
/*     */   }
/*     */   
/*     */   public final void setProvinceID_PPM(int paramInt1, int paramInt2) {
/* 289 */     Game.animationManager.clickAnimation(paramInt1, paramInt2);
/*     */     
/* 291 */     int i = Game.setProvinceID_HoverAProvince((int)(paramInt1 / Game.mapScale.getCurrentScale()), (int)(paramInt2 / Game.mapScale.getCurrentScale()));
/*     */     
/* 293 */     if (i >= 0)
/* 294 */       if (Game.regroupArmyMode) {
/* 295 */         Game.regroupArmy_RemoveProvince(i);
/*     */       }
/* 297 */       else if (Game.invasionArmyMode) {
/* 298 */         Game.invasionArmy_RemoveProvince(i);
/*     */       } else {
/*     */         
/* 301 */         for (byte b1 = 0, b2 = 0; b1 < Game.activeArmySize; b1++) {
/* 302 */           if (i != ((Game.HoveredArmy)Game.activeArmy.get(b1)).iProvinceID) {
/* 303 */             b2 = 0;
/*     */             
/* 305 */             for (byte b = 0; b < b1; b++) {
/* 306 */               if (((Game.HoveredArmy)Game.activeArmy.get(b)).iProvinceID == ((Game.HoveredArmy)Game.activeArmy.get(b1)).iProvinceID) {
/* 307 */                 b2++;
/*     */               }
/*     */             } 
/*     */             
/* 311 */             Game.player.playerData.invasion.removeInvasion(((Game.HoveredArmy)Game.activeArmy.get(b1)).key);
/*     */             
/* 313 */             if (((Game.HoveredArmy)Game.activeArmy.get(b1)).iCivID == Game.player.iCivID) {
/* 314 */               Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(b1)).iCivID).newMove(((Game.HoveredArmy)Game.activeArmy.get(b1)).iProvinceID, i, ((Game.HoveredArmy)Game.activeArmy.get(b1)).key, b2, false);
/*     */             }
/*     */             
/* 317 */             Game.soundsManager.playMove();
/*     */             
/* 319 */             if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 320 */               Game.menuManager.rebuildInGame_ProvinceArmy(true, true);
/*     */             }
/*     */           } else {
/*     */             
/* 324 */             Game.player.playerData.invasion.removeInvasion(((Game.HoveredArmy)Game.activeArmy.get(b1)).key);
/*     */             
/* 326 */             Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(b1)).iCivID).cancelMove(((Game.HoveredArmy)Game.activeArmy.get(b1)).key);
/*     */             
/* 328 */             if (Game.menuManager.getVisibleInGame_ProvinceArmy())
/* 329 */               Game.menuManager.rebuildInGame_ProvinceArmy(true, true); 
/*     */           } 
/*     */         } 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\GameActiveProvince.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */