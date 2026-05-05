/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.map.map.MapMode;
/*     */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*     */ 
/*     */ public class GameActiveProvince {
/*     */   public final void actionUp_setActiveProvinceID(int nPosX, int nPosY, int nPointer, int button) {
/*  10 */     if (!Game.mapScale.getScaleMode() && Game.mapTouchManager.actionDownPosX + CFG.PADDING * CFG.DENSITY > nPosX && Game.mapTouchManager.actionDownPosX - CFG.PADDING * CFG.DENSITY < nPosX && Game.mapTouchManager.actionDownPosY + CFG.PADDING * CFG.DENSITY > nPosY && Game.mapTouchManager.actionDownPosY - CFG.PADDING * CFG.DENSITY < nPosY) {
/*  11 */       actionUp_setActiveProvinceID2(nPosX, nPosY, nPointer, button);
/*     */       
/*  13 */       if (!CFG.brushTool) {
/*  14 */         ((MapMode)Game.mapModes.lMapModes.get(Game.mapModes.iActiveMapModeID)).playSFX_ProvinceClick();
/*     */       }
/*     */       
/*     */       try {
/*  18 */         ProvinceTouchExtraAction.actionUp_SetActiveProvinceID_ExtraAction.extraAction(nPosX, nPosY, nPointer, button);
/*  19 */       } catch (Exception ex) {
/*  20 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void actionUp_setActiveProvinceID2(int nPosX, int nPosY, int nPointer, int button) {
/*  26 */     nPosX = (int)(nPosX / Game.mapScale.getCurrentScale());
/*  27 */     nPosY = (int)(nPosY / Game.mapScale.getCurrentScale());
/*     */ 
/*     */     
/*  30 */     if (Game.regroupArmyMode) {
/*  31 */       int i; int tPosX; for (i = 0, tPosX = 0; i < Game.getProvincesSize(); i++) {
/*  32 */         tPosX = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */         
/*  34 */         if (Game.getProvince(i).getMinX() <= tPosX && Game.getProvince(i).getMaxX() >= tPosX && Game.getProvince(i).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(i).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/*  35 */           Game.pathContains(i, tPosX, -Game.mapCoords.getPosY() + nPosY)) {
/*  36 */           Game.regroupArmy_AddProvince(i);
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/*  43 */       if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/*  44 */         for (i = 0, tPosX = 0; i < Game.getProvincesSize(); i++) {
/*  45 */           if (Game.getProvince(i).getBelowZero()) {
/*  46 */             tPosX = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */             
/*  48 */             if (Game.getProvince(i).getMinX() <= tPosX - Game.mapBG.getWidth() && Game.getProvince(i).getMaxX() >= tPosX - Game.mapBG.getWidth() && Game.getProvince(i).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(i).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/*  49 */               Game.pathContains(i, tPosX - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + nPosY)) {
/*  50 */               Game.regroupArmy_AddProvince(i);
/*     */ 
/*     */ 
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*  59 */     } else if (Game.invasionArmyMode) {
/*  60 */       int i; int tPosX; for (i = 0, tPosX = 0; i < Game.getProvincesSize(); i++) {
/*  61 */         tPosX = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */         
/*  63 */         if (Game.getProvince(i).getMinX() <= tPosX && Game.getProvince(i).getMaxX() >= tPosX && Game.getProvince(i).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(i).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/*  64 */           Game.pathContains(i, tPosX, -Game.mapCoords.getPosY() + nPosY)) {
/*  65 */           Game.invasionArmy_AddProvince(i);
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/*  72 */       if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/*  73 */         for (i = 0, tPosX = 0; i < Game.getProvincesSize(); i++) {
/*  74 */           if (Game.getProvince(i).getBelowZero()) {
/*  75 */             tPosX = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */             
/*  77 */             if (Game.getProvince(i).getMinX() <= tPosX - Game.mapBG.getWidth() && Game.getProvince(i).getMaxX() >= tPosX - Game.mapBG.getWidth() && Game.getProvince(i).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(i).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/*  78 */               Game.pathContains(i, tPosX - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + nPosY)) {
/*  79 */               Game.invasionArmy_AddProvince(i);
/*     */ 
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } else {
/*  88 */       if (Game.chooseProvinceMode) {
/*  89 */         Game.chooseProvinceMode = false;
/*  90 */         InGame_ProvinceArmy.chooseProvinceExtraY = 0;
/*     */         int j, k;
/*  92 */         for (j = 0, k = 0; j < Game.getProvincesSize(); j++) {
/*  93 */           k = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */           
/*  95 */           if (Game.getProvince(j).getMinX() <= k && Game.getProvince(j).getMaxX() >= k && Game.getProvince(j).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(j).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/*  96 */             Game.pathContains(j, k, -Game.mapCoords.getPosY() + nPosY)) {
/*  97 */             moveActiveArmiesToProvinceID(j);
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/*     */         
/* 103 */         if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/* 104 */           for (j = 0, k = 0; j < Game.getProvincesSize(); j++) {
/* 105 */             if (Game.getProvince(j).getBelowZero()) {
/* 106 */               k = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */               
/* 108 */               if (Game.getProvince(j).getMinX() <= k - Game.mapBG.getWidth() && Game.getProvince(j).getMaxX() >= k - Game.mapBG.getWidth() && Game.getProvince(j).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(j).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/* 109 */                 Game.pathContains(j, k - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + nPosY)) {
/* 110 */                 moveActiveArmiesToProvinceID(j);
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */         return;
/*     */       } 
/*     */       int i;
/*     */       int tPosX;
/* 121 */       for (i = 0, tPosX = 0; i < Game.getProvincesSize(); i++) {
/* 122 */         tPosX = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */         
/* 124 */         if (Game.getProvince(i).getMinX() <= tPosX && Game.getProvince(i).getMaxX() >= tPosX && Game.getProvince(i).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(i).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/* 125 */           Game.pathContains(i, tPosX, -Game.mapCoords.getPosY() + nPosY)) {
/* 126 */           if (i != Game.iActiveProvince) {
/* 127 */             resetLastActiveProvince();
/* 128 */             setActiveProvinceID(i);
/*     */           } else {
/* 130 */             Game.iOldActiveProvinceID = Game.iActiveProvince;
/*     */           } 
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/* 138 */       if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/* 139 */         for (i = 0, tPosX = 0; i < Game.getProvincesSize(); i++) {
/* 140 */           if (Game.getProvince(i).getBelowZero()) {
/* 141 */             tPosX = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */             
/* 143 */             if (Game.getProvince(i).getMinX() <= tPosX - Game.mapBG.getWidth() && Game.getProvince(i).getMaxX() >= tPosX - Game.mapBG.getWidth() && Game.getProvince(i).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(i).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/* 144 */               Game.pathContains(i, tPosX - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + nPosY)) {
/* 145 */               if (i != Game.iActiveProvince) {
/* 146 */                 resetLastActiveProvince();
/* 147 */                 setActiveProvinceID(i);
/*     */               } else {
/* 149 */                 Game.iOldActiveProvinceID = Game.iActiveProvince;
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
/*     */   public final void moveActiveArmiesToProvinceID(int toProvinceID) {
/* 162 */     for (int i = 0, extraArmyY = 0; i < Game.activeArmySize; i++) {
/* 163 */       if (toProvinceID != ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID) {
/* 164 */         if (NavalArmyManager.isNavalArmyDivision(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID, ((Game.HoveredArmy)Game.activeArmy.get(i)).key) && !NavalArmyManager.isCoastalOrSeaProvince(toProvinceID)) {
/* 165 */           if (((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID == Game.player.iCivID) {
/* 166 */             Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), aoc.kingdoms.lukasz.textures.Images.provinces);
/*     */           }
/*     */           continue;
/*     */         } 
/* 164 */         extraArmyY = 0;
/*     */         
/* 166 */         for (int j = 0; j < i; j++) {
/* 167 */           if (((Game.HoveredArmy)Game.activeArmy.get(j)).iProvinceID == ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID) {
/* 168 */             extraArmyY++;
/*     */           }
/*     */         } 
/*     */         
/* 172 */         Game.player.playerData.invasion.removeInvasion(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */         
/* 174 */         if (((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID == Game.player.iCivID) {
/* 175 */           Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID).newMove(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID, toProvinceID, ((Game.HoveredArmy)Game.activeArmy.get(i)).key, extraArmyY, false);
/*     */         }
/*     */         
/* 178 */         Game.soundsManager.playMove();
/*     */         
/* 180 */         if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 181 */           Game.menuManager.rebuildInGame_ProvinceArmy(true, true);
/*     */         }
/*     */       } else {
/*     */         
/* 185 */         Game.player.playerData.invasion.removeInvasion(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */         
/* 187 */         Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID).cancelMove(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */         
/* 189 */         if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 190 */           Game.menuManager.rebuildInGame_ProvinceArmy(true, true);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final int mouseOverProvinceID(int nPosX, int nPosY) {
/* 197 */     nPosX = (int)(nPosX / Game.mapScale.getCurrentScale());
/* 198 */     nPosY = (int)(nPosY / Game.mapScale.getCurrentScale());
/*     */     
/*     */     int i, tPosX;
/* 201 */     for (i = 0, tPosX = 0; i < Game.getProvincesSize(); i++) {
/* 202 */       tPosX = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */       
/* 204 */       if (Game.getProvince(i).getMinX() <= tPosX && Game.getProvince(i).getMaxX() >= tPosX && Game.getProvince(i).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(i).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/* 205 */         Game.pathContains(i, tPosX, -Game.mapCoords.getPosY() + nPosY)) {
/* 206 */         return i;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 211 */     if (Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX))) + (-Game.MAX_BELOW_ZERO_POINT_X * Game.mapBG.iMapScale) / Game.mapScale.getCurrentScale() > Game.mapBG.getWidth()) {
/* 212 */       for (i = 0, tPosX = 0; i < Game.getProvincesSize(); i++) {
/* 213 */         if (Game.getProvince(i).getBelowZero()) {
/* 214 */           tPosX = (int)Math.abs(Game.checkPosOfClickX((Game.mapCoords.getPosX() - nPosX)));
/*     */           
/* 216 */           if (Game.getProvince(i).getMinX() <= tPosX - Game.mapBG.getWidth() && Game.getProvince(i).getMaxX() >= tPosX - Game.mapBG.getWidth() && Game.getProvince(i).getMinY() <= -Game.mapCoords.getPosY() + nPosY && Game.getProvince(i).getMaxY() >= -Game.mapCoords.getPosY() + nPosY && 
/* 217 */             Game.pathContains(i, tPosX - Game.mapBG.getWidth(), -Game.mapCoords.getPosY() + nPosY)) {
/* 218 */             return i;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 225 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setActiveProvinceID(int nActiveProvinceID) {
/*     */     try {
/* 233 */       Game.iOldActiveProvinceID = Game.iActiveProvince;
/*     */       
/* 235 */       Game.setActiveProvinceID(nActiveProvinceID);
/* 236 */       if (nActiveProvinceID >= 0) {
/* 237 */         aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup.maybeOpenForProvince(nActiveProvinceID);
/*      */       }
/* 239 */       Game.activeProvince_Animation_Data.resetAnimationData();
/*     */       
/* 241 */       Game.clearActiveArmy();
/*     */ 
/*     */       
/* 244 */       if (nActiveProvinceID >= 0 && 
/* 245 */         Game.getProvince(nActiveProvinceID).getSeaProvince()) {
/*     */ 
/*     */         
/* 248 */         for (int i = 0; i < Game.getProvince(nActiveProvinceID).getArmySize(); i++) {
/* 249 */           if ((Game.getProvince(nActiveProvinceID).getArmy(i)).civID == Game.player.iCivID) {
/* 247 */             Game.HoveredArmy nHA = new Game.HoveredArmy();
/*     */             
/* 252 */             nHA.iProvinceID = nActiveProvinceID;
/* 253 */             nHA.key = (Game.getProvince(nActiveProvinceID).getArmy(i)).key;
/* 254 */             nHA.iArmyID = i;
/* 255 */             nHA.iCivID = (Game.getProvince(nActiveProvinceID).getArmy(i)).civID;
/*     */             
/* 257 */             Game.addActiveArmy(nHA);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 262 */         if (Game.activeArmySize > 0) {
/* 263 */           Game.setActiveProvinceID(-1);
/*     */           
/* 265 */           Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/* 271 */       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */     }
/* 270 */     catch (NullPointerException ex) {
/* 271 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void resetLastActiveProvince() {
/* 278 */     ProvinceBorderManager.action.resetProvinceID();
/*     */   }
/*     */   
/*     */   public final void setProvinceID_PPM(int nPosX, int nPosY) {
/* 282 */     Game.animationManager.clickAnimation(nPosX, nPosY);
/*     */     
/* 284 */     int nNewChosenProvinceID = Game.setProvinceID_HoverAProvince((int)(nPosX / Game.mapScale.getCurrentScale()), (int)(nPosY / Game.mapScale.getCurrentScale()));
/*     */     
/* 286 */     if (nNewChosenProvinceID >= 0)
/* 287 */       if (Game.regroupArmyMode) {
/* 288 */         Game.regroupArmy_RemoveProvince(nNewChosenProvinceID);
/*     */       }
/* 290 */       else if (Game.invasionArmyMode) {
/* 291 */         Game.invasionArmy_RemoveProvince(nNewChosenProvinceID);
/*     */       } else {
/*     */         
/* 294 */         for (int i = 0, extraArmyY = 0; i < Game.activeArmySize; i++) {
/* 295 */           if (nNewChosenProvinceID != ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID) {
/* 296 */             extraArmyY = 0;
/*     */             
/* 298 */             for (int j = 0; j < i; j++) {
/* 299 */               if (((Game.HoveredArmy)Game.activeArmy.get(j)).iProvinceID == ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID) {
/* 300 */                 extraArmyY++;
/*     */               }
/*     */             } 
/*     */             
/* 304 */             Game.player.playerData.invasion.removeInvasion(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */             
/* 306 */             if (((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID == Game.player.iCivID) {
/* 307 */               Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID).newMove(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID, nNewChosenProvinceID, ((Game.HoveredArmy)Game.activeArmy.get(i)).key, extraArmyY, false);
/*     */             }
/*     */             
/* 310 */             Game.soundsManager.playMove();
/*     */             
/* 312 */             if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 313 */               Game.menuManager.rebuildInGame_ProvinceArmy(true, true);
/*     */             }
/*     */           } else {
/*     */             
/* 317 */             Game.player.playerData.invasion.removeInvasion(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */             
/* 319 */             Game.getCiv(((Game.HoveredArmy)Game.activeArmy.get(i)).iCivID).cancelMove(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */             
/* 321 */             if (Game.menuManager.getVisibleInGame_ProvinceArmy())
/* 322 */               Game.menuManager.rebuildInGame_ProvinceArmy(true, true); 
/*     */           } 
/*     */         } 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\GameActiveProvince.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
