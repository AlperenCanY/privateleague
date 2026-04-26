/*     */ package aoc.kingdoms.lukasz.jakowski.Renderer;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvincesBG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*     */ import aoc.kingdoms.lukasz.map.map.Ship.ShipManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNamesManager;
/*     */ import aoc.kingdoms.lukasz.menus.Settings.Settings_Menu;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RendererGame
/*     */ {
/*  27 */   public static List<RendererAnimationNuke> animationNukes = new ArrayList<>();
/*  28 */   public static int iAnimationNukesSize = 0;
/*     */ 
/*     */ 
/*     */   
/*  32 */   public static RendererGameINT rendererGame = new RendererGameINT()
/*     */     {
/*     */       public void drawCurrentScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void drawWithoutScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void drawCurrentScale(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void drawWithoutScale(SpriteBatch oSB) {}
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateRenderer() {
/*  55 */     if (Game.menuManager.getInInitGameMenu() || Game.menuManager.getInLoadScenario() || Game.menuManager.getInInitGame_Menus()) {
/*     */       
/*  57 */       rendererGame = new RendererGameINT()
/*     */         {
/*     */           public void drawCurrentScale(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawCurrentScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale_Provinces(SpriteBatch oSB) {}
/*     */         };
/*  80 */     } else if (Game.menuManager.getInGame()) {
/*  81 */       rendererGame = new RendererGameINT()
/*     */         {
/*     */           
/*     */           public void drawCurrentScale_Provinces(SpriteBatch oSB)
/*     */           {
/*  86 */             ProvinceDraw.drawProvinces(oSB);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale_Provinces(SpriteBatch oSB) {
/*  93 */             if (Game.settingsManager.FBO_PROVINCES && 
/*  94 */               FBOProvincesBG.textureProvince_PBG != null && Game.menuManager.getInGame() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  95 */               FBOProvincesBG.drawPBG(oSB, ProvinceDraw.getLandProvinces_Alpha());
/*     */             }
/*     */ 
/*     */             
/*  99 */             ProvinceDraw.drawDiplomacyLines_Just(oSB, Game.mapScale.getCurrentScale());
/* 100 */             ProvinceDraw.drawProvinceDots_Just(oSB, Game.mapScale.getCurrentScale());
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawCurrentScale(SpriteBatch oSB) {
/*     */             try {
/* 107 */               if (Game.settingsManager.FBO_PROVINCES && 
/* 108 */                 Game.menuManager.getInGame() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/* 109 */                 ProvinceDraw.drawOccupiedProvinces(oSB);
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 115 */               Game.drawActiveProvince(oSB);
/*     */ 
/*     */ 
/*     */               
/* 119 */               if (Game.mapScale.getCurrentScale() < 1.0F && 
/* 120 */                 Game.mapScale.getCurrentScale() > Game.cloudsAnimation.cloudsSettings.drawCloudsMinScale) {
/* 121 */                 ShipManager.drawCurrentScale(oSB);
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 127 */               ProvinceDraw.drawProvincesBorder(oSB);
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 132 */               CivilizationRegionsManager.drawCivNames(oSB);
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 137 */               Game.cloudsAnimation.cloudsInterface.drawCloudsInterface(oSB);
/*     */ 
/*     */ 
/*     */               
/* 141 */               Game.map.drawMapBorder(oSB);
/*     */               
/* 143 */               Game.animationManager.draw(oSB);
/*     */             }
/* 145 */             catch (Exception ex) {
/* 146 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawWithoutScale(SpriteBatch oSB) {
/*     */             try {
/* 153 */               if (Game.mapScale.getCurrentScale() >= 1.0F) {
/* 154 */                 ShipManager.draw(oSB);
/*     */               }
/*     */               
/* 157 */               ProvinceDrawArmy.updateDrawArmyAlpha();
/*     */ 
/*     */ 
/*     */               
/* 161 */               ProvinceNamesManager.drawProvNames(oSB);
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 166 */               ProvinceDraw.drawSiegeLines_Just(oSB, Game.mapScale.getCurrentScale());
/* 167 */               ProvinceDraw.drawBiggestCitiesLines_Just(oSB, Game.mapScale.getCurrentScale());
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 172 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_ECONOMY_HOVER) {
/*     */ 
/*     */ 
/*     */                 
/* 176 */                 Game.mapCities.drawCities(oSB, Game.mapScale.getCurrentScale());
/*     */               }
/* 178 */               else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/* 179 */                 Game.mapCities.drawCities(oSB, Game.mapScale.getCurrentScale());
/*     */               } else {
/*     */                 
/* 182 */                 Game.mapCities.citiesInGame.draw(oSB, Game.mapScale.getCurrentScale());
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 188 */               ProvinceDraw.oDrawMoveUnits.drawMoveUnits(oSB);
/*     */               
/* 190 */               Game.animationManager.drawScaled(oSB);
/*     */               
/*     */               try {
/* 193 */                 ProvinceDraw.drawExtraDetails.draw(oSB);
/* 194 */               } catch (Exception ex) {
/* 195 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */               
/* 198 */               if (Renderer.drawArmyInProvince) {
/* 199 */                 ProvinceDrawArmy.drawProvincesArmy(oSB);
/* 200 */                 SiegeManager.draw(oSB);
/* 201 */                 Game.battleManager.draw(oSB);
/*     */               }
/*     */               else {
/*     */                 
/* 205 */                 ProvinceDrawArmy.drawMapModeDetails(oSB);
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 211 */               Game.mapTouchManager.drawSelectMode(oSB);
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 216 */               RendererGame.drawNukeAnimation(oSB);
/* 217 */             } catch (Exception ex) {
/* 218 */               CFG.exceptionStack(ex);
/*     */             }
/*     */           
/*     */           }
/*     */         };
/* 223 */     } else if (Game.menuManager.getInSettingsMenu()) {
/* 224 */       rendererGame = new RendererGameINT()
/*     */         {
/*     */           public void drawCurrentScale_Provinces(SpriteBatch oSB) {
/* 227 */             if (CFG.currentTimeMillis - Settings_Menu.lastUpdateTime > GameValues.value.SETTINGS_MENU_UPDATE_TIME) {
/* 228 */               Settings_Menu.lastUpdateTime = CFG.currentTimeMillis;
/* 229 */               Settings_Menu.updateTimes = true;
/*     */             } 
/*     */             
/* 232 */             ProvinceDraw.drawProvinces_Settings(oSB);
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawWithoutScale_Provinces(SpriteBatch oSB) {
/* 237 */             long time = System.nanoTime();
/*     */             
/* 239 */             if (Game.settingsManager.FBO_PROVINCES && 
/* 240 */               FBOProvincesBG.textureProvince_PBG != null && Game.menuManager.getInGame() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/* 241 */               FBOProvincesBG.drawPBG(oSB, ProvinceDraw.getLandProvinces_Alpha());
/*     */             }
/*     */ 
/*     */             
/* 245 */             if (Settings_Menu.updateTimes) {
/* 246 */               Settings_Menu.drawProvincesFBO_Time = System.nanoTime() - time;
/*     */             }
/*     */             
/* 249 */             ProvinceDraw.drawDiplomacyLines_Just(oSB, Game.mapScale.getCurrentScale());
/* 250 */             ProvinceDraw.drawProvinceDots_Just(oSB, Game.mapScale.getCurrentScale());
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawCurrentScale(SpriteBatch oSB) {
/*     */             try {
/* 256 */               if (Game.settingsManager.FBO_PROVINCES && 
/* 257 */                 Game.menuManager.getInGame() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/* 258 */                 ProvinceDraw.drawOccupiedProvinces(oSB);
/*     */               }
/*     */ 
/*     */               
/* 262 */               Game.drawActiveProvince(oSB);
/*     */               
/* 264 */               long time = System.nanoTime();
/*     */               
/* 266 */               if (Game.mapScale.getCurrentScale() < 1.0F && 
/* 267 */                 Game.mapScale.getCurrentScale() > Game.cloudsAnimation.cloudsSettings.drawCloudsMinScale) {
/* 268 */                 ShipManager.drawCurrentScale(oSB);
/*     */               }
/*     */ 
/*     */               
/* 272 */               if (Settings_Menu.updateTimes) {
/* 273 */                 Settings_Menu.drawShips_Time = System.nanoTime() - time;
/* 274 */                 time = System.nanoTime();
/*     */               } 
/*     */               
/* 277 */               ProvinceDraw.drawProvincesBorder(oSB);
/*     */               
/* 279 */               if (Settings_Menu.updateTimes) {
/* 280 */                 Settings_Menu.drawProvincesBorder_Time = System.nanoTime() - time;
/* 281 */                 time = System.nanoTime();
/*     */               } 
/*     */               
/* 284 */               CivilizationRegionsManager.drawCivNames(oSB);
/*     */               
/* 286 */               if (Settings_Menu.updateTimes) {
/* 287 */                 Settings_Menu.drawCivsNames_Time = System.nanoTime() - time;
/* 288 */                 time = System.nanoTime();
/*     */               } 
/*     */               
/* 291 */               Game.cloudsAnimation.cloudsInterface.drawCloudsInterface(oSB);
/*     */               
/* 293 */               if (Settings_Menu.updateTimes) {
/* 294 */                 Settings_Menu.drawClouds_Time = System.nanoTime() - time;
/* 295 */                 time = System.nanoTime();
/*     */               } 
/*     */               
/* 298 */               Game.map.drawMapBorder(oSB);
/*     */               
/* 300 */               if (Settings_Menu.updateTimes) {
/* 301 */                 Settings_Menu.drawMapBorder_Time = System.nanoTime() - time;
/* 302 */                 time = System.nanoTime();
/*     */               } 
/*     */               
/* 305 */               Game.animationManager.draw(oSB);
/* 306 */             } catch (Exception ex) {
/* 307 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawWithoutScale(SpriteBatch oSB) {
/*     */             try {
/* 314 */               long time = System.nanoTime();
/*     */               
/* 316 */               if (Game.mapScale.getCurrentScale() >= 1.0F) {
/* 317 */                 ShipManager.draw(oSB);
/*     */               }
/*     */               
/* 320 */               if (Settings_Menu.updateTimes) {
/* 321 */                 Settings_Menu.drawShips2_Time = System.nanoTime() - time;
/*     */               }
/*     */               
/* 324 */               ProvinceDrawArmy.updateDrawArmyAlpha();
/*     */               
/* 326 */               time = System.nanoTime();
/*     */               
/* 328 */               ProvinceNamesManager.drawProvNames(oSB);
/*     */               
/* 330 */               if (Settings_Menu.updateTimes) {
/* 331 */                 Settings_Menu.drawProvincesNames_Time = System.nanoTime() - time;
/*     */               }
/*     */               
/* 334 */               ProvinceDraw.drawSiegeLines_Just(oSB, Game.mapScale.getCurrentScale());
/* 335 */               ProvinceDraw.drawBiggestCitiesLines_Just(oSB, Game.mapScale.getCurrentScale());
/*     */               
/* 337 */               time = System.nanoTime();
/*     */               
/* 339 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_ECONOMY_HOVER) {
/*     */ 
/*     */ 
/*     */                 
/* 343 */                 Game.mapCities.drawCities(oSB, Game.mapScale.getCurrentScale());
/*     */               }
/* 345 */               else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/* 346 */                 Game.mapCities.drawCities(oSB, Game.mapScale.getCurrentScale());
/*     */               } else {
/*     */                 
/* 349 */                 Game.mapCities.citiesInGame.draw(oSB, Game.mapScale.getCurrentScale());
/*     */               } 
/*     */               
/* 352 */               if (Settings_Menu.updateTimes) {
/* 353 */                 Settings_Menu.drawCities_Time = System.nanoTime() - time;
/* 354 */                 time = System.nanoTime();
/*     */               } 
/*     */               
/* 357 */               ProvinceDraw.oDrawMoveUnits.drawMoveUnits(oSB);
/*     */               
/* 359 */               if (Settings_Menu.updateTimes) {
/* 360 */                 Settings_Menu.drawMoveUnits_Time = System.nanoTime() - time;
/* 361 */                 Game.animationManager.drawScaled(oSB);
/*     */               } 
/*     */               
/*     */               try {
/* 365 */                 ProvinceDraw.drawExtraDetails.draw(oSB);
/* 366 */               } catch (Exception ex) {
/* 367 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */               
/* 370 */               time = System.nanoTime();
/*     */               
/* 372 */               if (Renderer.drawArmyInProvince) {
/* 373 */                 ProvinceDrawArmy.drawProvincesArmy(oSB);
/* 374 */                 SiegeManager.draw(oSB);
/* 375 */                 Game.battleManager.draw(oSB);
/*     */               }
/*     */               else {
/*     */                 
/* 379 */                 ProvinceDrawArmy.drawMapModeDetails(oSB);
/*     */               } 
/*     */               
/* 382 */               if (Settings_Menu.updateTimes) {
/* 383 */                 Settings_Menu.drawArmies_Time = System.nanoTime() - time;
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 390 */               Game.mapTouchManager.drawSelectMode(oSB);
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 395 */               RendererGame.drawNukeAnimation(oSB);
/*     */               
/* 397 */               Settings_Menu.updateTimes = false;
/* 398 */             } catch (Exception ex) {
/* 399 */               CFG.exceptionStack(ex);
/*     */             }
/*     */           
/*     */           }
/*     */         };
/* 404 */     } else if (Game.menuManager.getInMainMenu() || Game.menuManager.getInScenarios_NewGame() || Game.menuManager
/* 405 */       .getInLoadGamesList() || Game.menuManager.getInGameLegacies() || Game.menuManager
/* 406 */       .getInNewGame_Scenarios() || Game.menuManager.getInNewGame_ScenariosCampaign()) {
/* 407 */       rendererGame = new RendererGameINT()
/*     */         {
/*     */           public void drawCurrentScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawCurrentScale(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale(SpriteBatch oSB) {}
/*     */         };
/* 429 */     } else if (Game.menuManager.getInMapEditorProvinceNamePoints()) {
/* 430 */       rendererGame = new RendererGameINT()
/*     */         {
/*     */           public void drawCurrentScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawCurrentScale(SpriteBatch oSB) {
/* 443 */             ProvinceDraw.drawProvinces(oSB);
/*     */             
/* 445 */             Game.drawActiveProvince(oSB);
/*     */             
/* 447 */             ProvinceDraw.drawProvincesBorder(oSB);
/*     */             
/* 449 */             if (Game.iActiveProvince >= 0) {
/* 450 */               ProvinceNamesManager.drawProvNamePoints(oSB, Game.iActiveProvince);
/*     */             }
/*     */             
/* 453 */             Game.map.drawMapBorder(oSB);
/* 454 */             Game.animationManager.draw(oSB);
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawWithoutScale(SpriteBatch oSB) {
/* 459 */             RendererGame.defaultDrawWithoutScale(oSB);
/*     */           }
/*     */         };
/*     */     }
/* 463 */     else if (Game.menuManager.getInNewGame() || Game.menuManager.getInMultiLobby() || Game.menuManager.getInCloudsMenu() || Game.menuManager.getInGameLost()) {
/* 464 */       rendererGame = new RendererGameINT()
/*     */         {
/*     */           public void drawCurrentScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawCurrentScale(SpriteBatch oSB) {
/* 477 */             ProvinceDraw.drawProvinces(oSB);
/*     */             
/* 479 */             Game.drawActiveProvince(oSB);
/*     */             
/* 481 */             ProvinceDraw.drawProvincesBorder(oSB);
/*     */             
/* 483 */             CivilizationRegionsManager.drawCivNames(oSB);
/*     */             
/* 485 */             Game.cloudsAnimation.cloudsInterface.drawCloudsInterface(oSB);
/*     */             
/* 487 */             Game.map.drawMapBorder(oSB);
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale(SpriteBatch oSB) {
/* 493 */             ProvinceDrawArmy.updateDrawArmyAlpha();
/* 494 */             ProvinceNamesManager.drawProvNames(oSB);
/*     */             
/* 496 */             Game.mapCities.drawCities_HighAllTheTime(oSB, Game.mapScale.getCurrentScale());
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
/* 508 */             Game.mapTouchManager.drawSelectMode(oSB);
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 513 */       rendererGame = new RendererGameINT()
/*     */         {
/*     */           public void drawCurrentScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale_Provinces(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawCurrentScale(SpriteBatch oSB) {
/* 526 */             ProvinceDraw.drawProvinces(oSB);
/*     */             
/* 528 */             Game.drawActiveProvince(oSB);
/*     */             
/* 530 */             ProvinceDraw.drawProvincesBorder(oSB);
/*     */             
/* 532 */             CivilizationRegionsManager.drawCivNames(oSB);
/*     */             
/* 534 */             Game.cloudsAnimation.cloudsInterface.drawCloudsInterface(oSB);
/*     */             
/* 536 */             Game.map.drawMapBorder(oSB);
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawWithoutScale(SpriteBatch oSB) {
/* 542 */             RendererGame.defaultDrawWithoutScale(oSB);
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void addNuke(int iProvinceID) {
/* 549 */     animationNukes.add(new RendererAnimationNuke(iProvinceID));
/* 550 */     iAnimationNukesSize = animationNukes.size();
/*     */   }
/*     */   
/*     */   public static final void drawNukeAnimation(SpriteBatch oSB) {
/*     */     try {
/* 555 */       for (int i = iAnimationNukesSize - 1; i >= 0; i--) {
/* 556 */         ((RendererAnimationNuke)animationNukes.get(i)).draw(oSB);
/*     */         
/* 558 */         if (((RendererAnimationNuke)animationNukes.get(i)).remove) {
/* 559 */           animationNukes.remove(i);
/* 560 */           iAnimationNukesSize = animationNukes.size();
/*     */         } 
/*     */       } 
/* 563 */     } catch (Exception ex) {
/* 564 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void defaultDrawWithoutScale(SpriteBatch oSB) {
/* 569 */     ProvinceDrawArmy.updateDrawArmyAlpha();
/* 570 */     ProvinceNamesManager.drawProvNames(oSB);
/*     */     
/* 572 */     Game.mapCities.drawCities(oSB, Game.mapScale.getCurrentScale());
/*     */     
/* 574 */     ProvinceDraw.oDrawMoveUnits.drawMoveUnits(oSB);
/*     */     
/* 576 */     if (Renderer.drawArmyInProvince) {
/* 577 */       ProvinceDrawArmy.drawProvincesArmy(oSB);
/*     */     }
/*     */     else {
/*     */       
/* 581 */       ProvinceDrawArmy.drawMapModeDetails(oSB);
/*     */     } 
/*     */     
/* 584 */     Game.mapTouchManager.drawSelectMode(oSB);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawCapitalFlags(SpriteBatch oSB, float nScale) {
/* 590 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 591 */       if (Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
/* 592 */         drawCapitalFlag(oSB, Game.getCiv(i).getCapitalProvinceID(), nScale, 1.0F);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void drawCapitalFlag(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha) {
/* 598 */     int nPosX = getDrawPosX(nProvinceID, nScale);
/* 599 */     int nPosY = getDrawPosY(nProvinceID, nScale);
/*     */     
/* 601 */     oSB.setColor(Color.WHITE);
/*     */     
/* 603 */     int flagImgID = 0;
/*     */     
/* 605 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
/*     */     
/* 607 */     ImageManager.getImage(((Integer)Images.flagMask.get(flagImgID)).intValue()).draw(oSB, nPosX - 1, nPosY - 1, 70, 46);
/*     */ 
/*     */ 
/*     */     
/* 611 */     oSB.setColor(Color.WHITE);
/*     */     
/* 613 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 615 */     Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getFlag().getTexture().bind(1);
/* 616 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 618 */     ImageManager.getImage(((Integer)Images.flagMask.get(flagImgID)).intValue()).draw(oSB, nPosX, nPosY, 68, 44);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 623 */     oSB.flush();
/* 624 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 626 */     ImageManager.getImage(((Integer)Images.flagOver.get(flagImgID)).intValue()).draw(oSB, nPosX - 1, nPosY - 1, 70, 46);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int getDrawPosX(int nProvinceID, float nScale) {
/* 632 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftX + Game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
/*     */   }
/*     */   
/*     */   public static final int getDrawPosY(int nProvinceID, float nScale) {
/* 636 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftY + Game.mapCoords.getPosY()) * nScale);
/*     */   }
/*     */   
/*     */   static interface RendererGameINT {
/*     */     void drawCurrentScale(SpriteBatch param1SpriteBatch);
/*     */     
/*     */     void drawWithoutScale(SpriteBatch param1SpriteBatch);
/*     */     
/*     */     void drawCurrentScale_Provinces(SpriteBatch param1SpriteBatch);
/*     */     
/*     */     void drawWithoutScale_Provinces(SpriteBatch param1SpriteBatch);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Renderer\RendererGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */