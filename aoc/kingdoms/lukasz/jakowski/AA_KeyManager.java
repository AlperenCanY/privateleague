/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.map.MapEdgeMove;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.menus.Settings.Settings_Menu;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivsEdit;
/*     */ import aoc.kingdoms.lukasz.menusInGame.AllianceSpecial.InGame_AllianceSpecialReformHRE;
/*     */ import aoc.kingdoms.lukasz.menusInGame.AtomicNukes.InGame_BuildAtomicBomb;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_Destroy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion.InGame_ChangeIdeology2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Alliance;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_CallAllies;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DeclareWar;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DefensivePact;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DemandMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Guarantee;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Intervene;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_LiberateCivilization;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_NonAggression;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_OfferMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Rivals;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Rivals_End;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendGift;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendInsult;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendSpy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_ShareTechnology;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageAlliance;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageDefensivePact;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageDemandsMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageGift;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageGuarantee;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageInsult;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageNonAggressionPact;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_ConvertReligion;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_MoveCapital_PopUp;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Laws.InGame_LawReform;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy_Invasion;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy_Regroup;
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy_NewArmy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeCapital;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeMilitaryAcademy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeMilitaryAcademyForGenerals;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeNuclearReactor;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeSupremeCourt;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapArmyPosition;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapLines;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapLinesWaves;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapPortPosition;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapProvinceConnections;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapProvinceNamePoints;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapSeaProvinces;
/*     */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssign;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ 
/*     */ public class AA_KeyManager
/*     */ {
/*     */   public static boolean SHIFT_HOLD = false;
/*     */   public static boolean CTRL_HOLD = false;
/*     */   public static boolean ALT_HOLD = false;
/*     */   
/*     */   public static boolean keyDown(int keycode) {
/*  76 */     if (Keyboard.keyboardMode) {
/*     */       if (CFG.isDesktop()) {
/*     */         if (keycode == 129 || keycode == 130) {
/*     */           CTRL_HOLD = true;
/*     */           return true;
/*     */         }
/*     */         if (CTRL_HOLD) {
/*     */           if (keycode == 29) {
/*     */             Keyboard.selectAll();
/*     */             return true;
/*     */           }
/*     */           if (keycode == 31) {
/*     */             Keyboard.copySelection();
/*     */             return true;
/*     */           }
/*     */           if (keycode == 50) {
/*     */             Keyboard.pasteClipboard();
/*     */             Game.hoverManager.resetHoverActive_Menu();
/*     */             return true;
/*     */           }
/*     */           return true;
/*     */         }
/*     */         if (keycode != 59 && keycode != 60 && keycode != 57 && keycode != 58 && keycode != 66 && keycode != 160 && keycode != 111 && keycode != 67 && keycode != 112) {
/*     */           Keyboard.clearSelectedTextForTyping();
/*     */         }
/*     */       }
/*  77 */       return true;
/*     */     }
/*     */     
/*  80 */     if (CFG.isDesktop()) {
/*  81 */       if (keycode == 59 || keycode == 60) {
/*  82 */         SHIFT_HOLD = true;
/*     */       }
/*     */       
/*  85 */       if (keycode == 129 || keycode == 130) {
/*  86 */         CTRL_HOLD = true;
/*     */       }
/*     */       
/*  89 */       if (keycode == 57 || keycode == 58) {
/*  90 */         ALT_HOLD = true;
/*     */       }
/*     */     } 
/*     */     
/*  94 */     Game.soundsManager.playSound(SoundsManager.SOUND_CLICK_MAIN2);
/*     */     
/*  96 */     if (keyExtraAction.extraAction(keycode)) {
/*  97 */       return true;
/*     */     }
/*     */     
/* 100 */     if (!CTRL_HOLD) {
/* 101 */       if (keycode == 21 || keycode == 29) {
/* 102 */         Game.mapEdgeMove.MAP_MOVE_LEFT = true;
/* 103 */         Game.mapEdgeMove.MAP_MOVE_RIGHT = false;
/*     */         
/* 105 */         Game.mapEdgeMove.lScrollTime_MAP = CFG.currentTimeMillis;
/* 106 */         Game.mapEdgeMove.iScroll_MAP = MapEdgeMove.DEFAULT_SCROLL;
/* 107 */         Game.mapEdgeMove.MAP_MOVE_KEYBOARD++;
/*     */       } 
/* 109 */       if (keycode == 22 || keycode == 32) {
/* 110 */         Game.mapEdgeMove.MAP_MOVE_RIGHT = true;
/* 111 */         Game.mapEdgeMove.MAP_MOVE_LEFT = false;
/*     */         
/* 113 */         Game.mapEdgeMove.lScrollTime_MAP = CFG.currentTimeMillis;
/* 114 */         Game.mapEdgeMove.iScroll_MAP = MapEdgeMove.DEFAULT_SCROLL;
/* 115 */         Game.mapEdgeMove.MAP_MOVE_KEYBOARD++;
/*     */       } 
/*     */       
/* 118 */       if (keycode == 19 || keycode == 51) {
/* 119 */         Game.mapEdgeMove.MAP_MOVE_TOP = true;
/* 120 */         Game.mapEdgeMove.MAP_MOVE_BOT = false;
/*     */         
/* 122 */         Game.mapEdgeMove.lScrollTime_MAP = CFG.currentTimeMillis;
/* 123 */         Game.mapEdgeMove.iScroll_MAP = MapEdgeMove.DEFAULT_SCROLL;
/* 124 */         Game.mapEdgeMove.MAP_MOVE_KEYBOARD++;
/*     */       } 
/* 126 */       if (keycode == 20 || keycode == 47) {
/* 127 */         Game.mapEdgeMove.MAP_MOVE_BOT = true;
/* 128 */         Game.mapEdgeMove.MAP_MOVE_TOP = false;
/*     */         
/* 130 */         Game.mapEdgeMove.lScrollTime_MAP = CFG.currentTimeMillis;
/* 131 */         Game.mapEdgeMove.iScroll_MAP = MapEdgeMove.DEFAULT_SCROLL;
/* 132 */         Game.mapEdgeMove.MAP_MOVE_KEYBOARD++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 137 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void actionPinnedArmy(int id) {
/*     */     try {
/* 144 */       if (Game.player.playerData.pinnedArmies.size() > id) {
/* 145 */         Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(Game.player.iCivID, Game.player.playerData.pinnedArmies.get(id));
/*     */         
/* 147 */         if (nArmyPos != null) {
/* 148 */           Game.setActiveArmy(nArmyPos.iProvinceID, Game.player.playerData.pinnedArmies.get(id));
/*     */           
/* 150 */           InGame_ProvinceArmy.iActiveID = 0;
/* 151 */           InGame_ProvinceArmy.sActiveKEY = Game.player.playerData.pinnedArmies.get(id);
/* 152 */           Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */           
/* 154 */           Game.menuManager.rebuildInGame_ProvinceArmy_HideMenus();
/*     */           
/* 156 */           Game.gameActiveProvince.resetLastActiveProvince();
/* 157 */           Game.setActiveProvinceID(-1);
/*     */           
/* 159 */           Game.animationHover.resetAnimationData();
/*     */         } 
/*     */       } 
/* 162 */     } catch (Exception ex) {
/* 163 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean keyUp(int keycode) {
/* 168 */     if (Keyboard.keyboardMode) {
/* 169 */       if (keycode == 66 || keycode == 160) {
/* 170 */         Keyboard.keyboardAction.save();
/* 171 */         return true;
/*     */       } 
/* 173 */       if (keycode == 111) {
/* 174 */         Game.keyboard.hideKeyboard();
/* 175 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 179 */     if (CFG.isDesktop()) {
/* 180 */       if (keycode == 59 || keycode == 60) {
/* 181 */         SHIFT_HOLD = false;
/*     */       }
/*     */       
/* 184 */       if (keycode == 129 || keycode == 130) {
/* 185 */         CTRL_HOLD = false;
/*     */       }
/*     */       
/* 188 */       if (keycode == 57 || keycode == 58) {
/* 189 */         ALT_HOLD = false;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 194 */     if (!Game.menuManager.getInMapEditorArmyPosition()) {
/*     */ 
/*     */ 
/*     */       
/* 198 */       if (keycode == 21 || keycode == 29) {
/* 199 */         Game.mapEdgeMove.MAP_MOVE_LEFT = false;
/*     */       }
/* 201 */       if (keycode == 22 || keycode == 32) {
/* 202 */         Game.mapEdgeMove.MAP_MOVE_RIGHT = false;
/*     */       }
/* 204 */       if (keycode == 19 || keycode == 51) {
/* 205 */         Game.mapEdgeMove.MAP_MOVE_TOP = false;
/*     */       }
/* 207 */       if (keycode == 20 || keycode == 47) {
/* 208 */         Game.mapEdgeMove.MAP_MOVE_BOT = false;
/*     */       }
/*     */     } 
/*     */     
/* 212 */     Game.mapEdgeMove.MAP_MOVE_KEYBOARD--;
/* 213 */     Game.mapEdgeMove.MAP_MOVE_KEYBOARD = Math.max(0, Game.mapEdgeMove.MAP_MOVE_KEYBOARD);
/*     */     
/* 215 */     if (CFG.isDesktop()) {
/* 216 */       if (Game.menuManager.dialogMenu.getVisible()) {
/* 217 */         if (keycode == 66 || keycode == 160 || keycode == 62) {
/* 218 */           Game.menuManager.dialogMenu.disableButtons();
/* 219 */           Dialog.dialogTrue();
/* 220 */           Game.menuManager.dialogMenu.closeMenu();
/*     */         }
/* 222 */         else if (keycode == 111 || keycode == 67) {
/* 223 */           Game.menuManager.dialogMenu.disableButtons();
/* 224 */           Dialog.dialogFalse();
/* 225 */           Game.menuManager.dialogMenu.closeMenu();
/*     */         } 
/*     */         
/* 228 */         return true;
/*     */       } 
/*     */       
/* 231 */       if (keycode == 141) {
/* 232 */         Game.soundsManager.loadNextMusic();
/* 233 */         return true;
/*     */       } 
/*     */       
/* 236 */       if (!Keyboard.keyboardMode) {
/* 237 */         if (keycode == 44) {
/* 238 */           Game.mapScale.scrollScale(-1);
/*     */         }
/* 240 */         else if (keycode == 43) {
/* 241 */           Game.mapScale.scrollScale(1);
/*     */         } 
/*     */       }
/*     */       
/* 245 */       if (Game.menuManager.getInGameHideUI() && 
/* 246 */         keycode == 111) {
/* 247 */         Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/* 248 */         return true;
/*     */       } 
/*     */ 
/*     */       
/* 252 */       if (Game.menuManager.getInGame()) {
/* 253 */         if (InGame.ONLY_MAP_MODE) {
/* 254 */           InGame.ONLY_MAP_MODE = false;
/* 255 */           return true;
/*     */         } 
/*     */         
/* 258 */         if (Keyboard.keyboardMode) {
/* 259 */           return true;
/*     */         }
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
/* 278 */         if (!Game.menuManager.getVisibleInGame_Escape()) {
/* 279 */           if (keycode == 131) {
/* 280 */             InGame.action1();
/*     */           }
/* 282 */           else if (keycode == 132) {
/* 283 */             InGame.action2();
/*     */           }
/* 285 */           else if (keycode == 133) {
/* 286 */             InGame.action3();
/*     */           }
/* 288 */           else if (keycode == 134) {
/* 289 */             InGame.action4();
/*     */           }
/* 291 */           else if (keycode == 135) {
/* 292 */             InGame.action5();
/*     */           }
/* 294 */           else if (keycode == 136) {
/* 295 */             InGame.action6();
/*     */           } 
/*     */         }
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
/* 323 */         if (CTRL_HOLD && keycode == 29) {
/* 324 */           Game.clearActiveArmy();
/*     */           
/* 326 */           for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).iArmyPositionSize; i++) {
/* 327 */             int tID = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmyKeyID(Game.getCiv(Game.player.iCivID).getArmyPositionKey(i));
/*     */             
/* 329 */             if (tID >= 0) {
/* 330 */               Game.HoveredArmy nHA = new Game.HoveredArmy();
/* 331 */               nHA.iCivID = Game.player.iCivID;
/* 332 */               nHA.iProvinceID = Game.getCiv(Game.player.iCivID).getArmyPosition(i);
/* 333 */               nHA.key = Game.getCiv(Game.player.iCivID).getArmyPositionKey(i);
/* 334 */               nHA.iArmyID = tID;
/*     */               
/* 336 */               Game.addActiveArmy(nHA);
/*     */             } 
/*     */           } 
/*     */           
/* 340 */           if (Game.activeArmySize > 0) {
/* 341 */             Game.setActiveProvinceID(-1);
/* 342 */             Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */           } else {
/*     */             
/* 345 */             Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*     */           } 
/*     */           
/* 348 */           return true;
/*     */         } 
/*     */         
/* 351 */         if (keycode == 145 || keycode == 8) {
/* 352 */           if (SteamMultiManager.isHost()) {
/* 353 */             Game.gameThread.updateSpeed(1);
/* 354 */             Game.menuManager.TOAST_TIME = 0L;
/*     */           }
/*     */         
/* 357 */         } else if (keycode == 146 || keycode == 9) {
/* 358 */           if (SteamMultiManager.isHost()) {
/* 359 */             Game.gameThread.updateSpeed(2);
/* 360 */             Game.menuManager.TOAST_TIME = 0L;
/*     */           }
/*     */         
/* 363 */         } else if (keycode == 147 || keycode == 10) {
/* 364 */           if (SteamMultiManager.isHost()) {
/* 365 */             Game.gameThread.updateSpeed(3);
/* 366 */             Game.menuManager.TOAST_TIME = 0L;
/*     */           }
/*     */         
/* 369 */         } else if (keycode == 148 || keycode == 11) {
/* 370 */           if (SteamMultiManager.isHost()) {
/* 371 */             Game.gameThread.updateSpeed(4);
/* 372 */             Game.menuManager.TOAST_TIME = 0L;
/*     */           }
/*     */         
/* 375 */         } else if (keycode == 149 || keycode == 12) {
/* 376 */           if (SteamMultiManager.isHost()) {
/* 377 */             Game.gameThread.updateSpeed(5);
/* 378 */             Game.menuManager.TOAST_TIME = 0L;
/*     */           
/*     */           }
/*     */         
/*     */         }
/* 383 */         else if (keycode == 34) {
/* 384 */           if (!Game.menuManager.getVisibleInGame_Court() || !InGame_Court.inSearchProvinces) {
/* 385 */             InGame_CourtOptions2.actionCourt(InGame_CourtOptions2.idCourt);
/*     */             
/* 387 */             InGame_Court.actionSearchProvinces();
/*     */           } else {
/*     */             
/* 390 */             Game.menuManager.setVisibleInGame_Court(false);
/*     */           }
/*     */         
/* 393 */         } else if (keycode == 50) {
/* 394 */           if (!Game.menuManager.getVisibleInGame_RecruitArmy() || !Game.menuManager.inCreateNewArmy) {
/* 395 */             Game.menuManager.hideMenus_RecruitArmy(false);
/*     */             
/* 397 */             if (Game.menuManager.getVisibleInGame_Armies()) {
/* 398 */               Game.menuManager.setVisibleInGame_Armies(false);
/*     */             }
/*     */             
/* 401 */             InGame_RecruitArmy.actionCreateNewArmy();
/*     */             
/* 403 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/* 404 */               InGame_RecruitArmy_NewArmy.iProvinceID = Game.iActiveProvince;
/*     */             }
/*     */           } else {
/*     */             
/* 408 */             Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*     */           }
/*     */         
/* 411 */         } else if (keycode == 30) {
/* 412 */           if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.buildID != InGame_CourtOptions.iActiveID) {
/* 413 */             InGame_CourtOptions2.actionBuildings(InGame_CourtOptions.buildID);
/*     */           }
/* 415 */           else if (!Game.menuManager.getVisibleInGame_Court()) {
/* 416 */             InGame.action1();
/*     */             
/* 418 */             InGame_CourtOptions2.actionBuildings(InGame_CourtOptions.buildID);
/*     */           } else {
/*     */             
/* 421 */             Game.menuManager.setVisibleInGame_Court(false);
/*     */           }
/*     */         
/* 424 */         } else if (keycode == 40) {
/* 425 */           if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iLawID != InGame_CourtOptions.iActiveID) {
/* 426 */             InGame_CourtOptions2.actionLaws(InGame_CourtOptions.iLawID);
/*     */           }
/* 428 */           else if (!Game.menuManager.getVisibleInGame_Court()) {
/* 429 */             InGame.action1();
/*     */             
/* 431 */             InGame_CourtOptions2.actionLaws(InGame_CourtOptions.iLawID);
/*     */           } else {
/*     */             
/* 434 */             Game.menuManager.setVisibleInGame_Court(false);
/*     */           }
/*     */         
/*     */         }
/* 438 */         else if (keycode == 35) {
/* 439 */           if (!Game.menuManager.getVisibleInGame_Generals()) {
/* 440 */             InGame_RecruitArmy.actionGenerals();
/*     */           } else {
/*     */             
/* 443 */             Game.menuManager.setVisibleInGame_Generals(false);
/*     */           }
/*     */         
/* 446 */         } else if (keycode == 41) {
/* 447 */           if (!Game.menuManager.getVisibleInGame_Armies()) {
/* 448 */             Game.menuManager.hideMenus_RecruitArmy(false);
/*     */           }
/*     */           
/* 451 */           InGame_RecruitArmy.actionArmies();
/*     */         }
/* 453 */         else if (keycode == 31) {
/* 454 */           if (!Game.menuManager.getVisibleInGame_Armies()) {
/* 455 */             Game.menuManager.hideMenus_RecruitArmy(false);
/*     */           }
/*     */           
/* 458 */           InGame_RecruitArmy.actionMercenaries();
/*     */         }
/* 460 */         else if (keycode == 46) {
/* 461 */           InGame.actionRanking();
/*     */         }
/* 463 */         else if (keycode == 48) {
/* 464 */           InGame.actionCurrent();
/*     */         
/*     */         }
/* 467 */         else if (keycode == 66 || keycode == 160) {
/* 468 */           if (Game.menuManager.getVisibleInGame_RecruitArmy() && Game.menuManager.inCreateNewArmy) {
/* 469 */             InGame_RecruitArmy_NewArmy.actionCreateNewArmy();
/*     */           }
/* 471 */           else if (Game.regroupArmyMode) {
/* 472 */             if (Game.iRegroupArmyProvincesSize > 0) {
/* 473 */               InGame_ProvinceArmy_Regroup.confirm();
/*     */             }
/*     */           }
/* 476 */           else if (Game.invasionArmyMode) {
/* 477 */             if (Game.invasionArmyProvincesSize > 0) {
/* 478 */               InGame_ProvinceArmy_Invasion.confirm();
/*     */             }
/*     */           }
/* 481 */           else if (Game.menuManager.getVisibleInGame_PopUp()) {
/* 482 */             if (MenuManager.IN_GAME_POP_UP_MENU_ID == 0) {
/* 483 */               InGame_ConvertReligion.confirm();
/*     */             }
/* 485 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 1) {
/* 486 */               InGame_Destroy.confirm();
/*     */             }
/* 488 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 2) {
/* 489 */               InGame_UpgradeMilitaryAcademy.confirm();
/*     */             }
/* 491 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 3) {
/* 492 */               InGame_UpgradeMilitaryAcademyForGenerals.confirm();
/*     */             }
/* 494 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 4) {
/* 495 */               InGame_UpgradeSupremeCourt.confirm();
/*     */             }
/* 497 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 5) {
/* 498 */               InGame_UpgradeNuclearReactor.confirm();
/*     */             }
/* 500 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 6) {
/* 501 */               InGame_BuildAtomicBomb.confirm();
/*     */             }
/* 503 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 7) {
/* 504 */               InGame_MoveCapital_PopUp.confirm();
/*     */             }
/* 506 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/* 507 */               InGame_UpgradeCapital.confirm();
/*     */             }
/* 509 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 11) {
/* 510 */               InGame_ChangeIdeology2.confirm();
/*     */             }
/* 512 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 12) {
/* 513 */               InGame_DeclareWar.confirm();
/*     */             }
/* 515 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 13) {
/* 516 */               InGame_SendInsult.confirm();
/*     */             }
/* 518 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 16) {
/* 519 */               InGame_DefensivePact.confirm();
/*     */             }
/* 521 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 17) {
/* 522 */               InGame_NonAggression.confirm();
/*     */             }
/* 524 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 18) {
/* 525 */               InGame_Alliance.confirm();
/*     */             }
/* 527 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 19) {
/* 528 */               InGame_DemandMilitaryAccess.confirm();
/*     */             }
/* 530 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 20) {
/* 531 */               InGame_OfferMilitaryAccess.confirm();
/*     */             }
/* 533 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 21) {
/* 534 */               InGame_Guarantee.confirm();
/*     */             }
/* 536 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 22) {
/* 537 */               InGame_SendGift.confirm();
/*     */             }
/* 539 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 24) {
/* 540 */               InGame_LawReform.confirm();
/*     */             }
/* 542 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 25) {
/* 543 */               InGame_Rivals.confirm();
/*     */             }
/* 545 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 27) {
/* 546 */               InGame_SendSpy.confirm();
/*     */             }
/* 548 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 28) {
/* 549 */               InGame_MessageGift.confirm();
/*     */             }
/* 551 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 29) {
/* 552 */               InGame_MessageAlliance.confirm();
/*     */             }
/* 554 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 30) {
/* 555 */               InGame_MessageDefensivePact.confirm();
/*     */             }
/* 557 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 31) {
/* 558 */               InGame_MessageNonAggressionPact.confirm();
/*     */             }
/* 560 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 32) {
/* 561 */               InGame_MessageDemandsMilitaryAccess.confirm();
/*     */             }
/* 563 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 33) {
/* 564 */               InGame_MessageGuarantee.confirm();
/*     */             }
/* 566 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 34) {
/* 567 */               InGame_MessageInsult.confirm();
/*     */             }
/* 569 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 36) {
/* 570 */               InGame_AllianceSpecialReformHRE.confirm();
/*     */             }
/* 572 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 37) {
/* 573 */               InGame_CallAllies.confirm();
/*     */             }
/* 575 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 40) {
/* 576 */               InGame_Rivals_End.confirm();
/*     */             }
/* 578 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 43) {
/* 579 */               InGame_LiberateCivilization.confirm();
/*     */             }
/* 581 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 44) {
/* 582 */               InGame_ShareTechnology.confirm();
/*     */             }
/* 584 */             else if (MenuManager.IN_GAME_POP_UP_MENU_ID == 48) {
/* 585 */               InGame_Intervene.confirm();
/*     */             }
/*     */           
/*     */           }
/*     */         
/* 590 */         } else if (keycode == 61) {
/* 591 */           if (Game.menuManager.getVisibleInGame_Civ()) {
/* 592 */             InGame_Civ.diplomacyMode = !InGame_Civ.diplomacyMode;
/* 593 */             InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 594 */             Game.menuManager.rebuildInGame_Civ(true);
/* 595 */             InGame_Civ.lTime = 0L;
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/* 602 */         else if (keycode == 137) {
/* 603 */           InGame.ONLY_MAP_MODE = !InGame.ONLY_MAP_MODE;
/*     */         
/*     */         }
/* 606 */         else if (keycode == 142) {
/* 607 */           if (Game.menuManager.getVisibleInGame_Console()) {
/* 608 */             Game.menuManager.setVisibleInGame_Console(false);
/*     */           } else {
/*     */             
/* 611 */             Game.menuManager.setVisibleInGame_Console(false);
/*     */           }
/*     */         
/*     */         }
/* 615 */         else if (keycode == 3) {
/* 616 */           if (Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/* 617 */             Game.mapCoords.centerToProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*     */           }
/*     */         } else {
/*     */           
/* 621 */           if (keycode == 111) {
/* 622 */             if (Game.regroupArmyMode) {
/* 623 */               Game.setRegroupArmyMode(false);
/*     */             }
/* 625 */             else if (Game.invasionArmyMode) {
/* 626 */               Game.setInvasionArmyMode(false);
/*     */             }
/* 628 */             else if (Game.menuManager.getVisibleInGame_SaveGame()) {
/* 629 */               Game.menuManager.setVisibleInGame_SaveGame(false);
/*     */             }
/* 631 */             else if (Game.menuManager.getVisibleInGame_Escape()) {
/* 632 */               Game.menuManager.setVisibleInGame_Escape(!Game.menuManager.getVisibleInGame_Escape());
/*     */             }
/* 634 */             else if (Game.menuManager.getVisibleInGame_Console()) {
/* 635 */               Game.menuManager.setVisibleInGame_Console(false);
/*     */             }
/* 637 */             else if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 638 */               Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */             }
/* 640 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY) {
/* 641 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 643 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE) {
/* 644 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 646 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE) {
/* 647 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 649 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
/* 650 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 652 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE) {
/* 653 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 655 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WARS) {
/* 656 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 658 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING) {
/* 659 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 661 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CONVERT_RELIGION) {
/* 662 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 664 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CORE) {
/* 665 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 667 */             else if (Game.menuManager.getVisibleInGame_PopUp()) {
/* 668 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             }
/* 670 */             else if (Game.menuManager.getVisibleInGame_TakeLoanRepay()) {
/* 671 */               Game.menuManager.setVisibleInGame_TakeLoanRepay(false);
/*     */             }
/* 673 */             else if (Game.menuManager.getVisibleInGame_TakeLoan()) {
/* 674 */               Game.menuManager.setVisibleInGame_TakeLoan(false);
/*     */             }
/* 676 */             else if (Game.menuManager.getVisibleInGame_Wonder()) {
/* 677 */               Game.menuManager.setVisibleInGame_Wonder(false);
/*     */               
/* 679 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WONDERS) {
/* 680 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */               }
/*     */             }
/* 683 */             else if (Game.menuManager.getVisibleInGame_Nukes()) {
/* 684 */               Game.menuManager.setVisibleInGame_Nukes(false);
/*     */             }
/* 686 */             else if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/* 687 */               Game.menuManager.setVisibleInGame_GoodsMarket(false);
/*     */             }
/* 689 */             else if (Game.menuManager.getVisibleInGame_Goods()) {
/* 690 */               Game.menuManager.setVisibleInGame_Goods(false);
/*     */             }
/* 692 */             else if (Game.menuManager.getVisibleInGame_DisbandArmy()) {
/* 693 */               Game.menuManager.setVisibleInGame_DisbandUnits(false);
/*     */             }
/* 695 */             else if (Game.menuManager.getVisibleInGame_ReorganizeUnits()) {
/* 696 */               Game.menuManager.setVisibleInGame_ReorganizeUnits(false);
/*     */             }
/* 698 */             else if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 699 */               Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*     */             }
/* 701 */             else if (Game.menuManager.getVisibleInGame_RecruitArmy()) {
/* 702 */               Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*     */             }
/* 704 */             else if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/* 705 */               Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*     */             }
/* 707 */             else if (Game.menuManager.getVisibleInGame_Budget()) {
/* 708 */               Game.menuManager.setVisibleInGame_Budget(false);
/*     */             }
/* 710 */             else if (Game.menuManager.getVisibleInGame_Civ()) {
/* 711 */               Game.menuManager.setVisibleInGame_Civ(false);
/*     */             }
/* 713 */             else if (Game.menuManager.getVisibleInGame_Court()) {
/* 714 */               Game.menuManager.setVisibleInGame_Court(false);
/*     */             }
/* 716 */             else if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
/* 717 */               Game.menuManager.setVisibleInGame_ProvinceBonuses(false, false);
/*     */             }
/* 719 */             else if (Game.menuManager.getVisibleInGame_CivBonuses()) {
/* 720 */               Game.menuManager.setVisibleInGame_CivBonuses(false);
/*     */             }
/* 722 */             else if (Game.menuManager.getVisibleInGame_Armies()) {
/* 723 */               Game.menuManager.setVisibleInGame_Armies(false);
/*     */             }
/* 725 */             else if (Game.menuManager.getVisibleInGame_Generals()) {
/* 726 */               Game.menuManager.setVisibleInGame_Generals(false);
/*     */             }
/* 728 */             else if (Game.menuManager.getVisibleInGame_Buildings()) {
/* 729 */               Game.menuManager.setVisibleInGame_Buildings(false, false);
/*     */             }
/* 731 */             else if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/* 732 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */             }
/* 734 */             else if (Game.menuManager.getVisibleInGame_Battle()) {
/* 735 */               Game.menuManager.setVisibleInGame_Battle(false);
/*     */             }
/* 737 */             else if (Game.menuManager.getVisibleInGame_Siege()) {
/* 738 */               Game.menuManager.setVisibleInGame_Siege(false);
/*     */             }
/* 740 */             else if (Game.menuManager.getVisibleInGame_War()) {
/* 741 */               Game.menuManager.setVisibleInGame_War(false);
/*     */             }
/* 743 */             else if (Game.menuManager.getVisibleInGame_Peace()) {
/* 744 */               Game.menuManager.setVisibleInGame_Peace(false);
/*     */             }
/* 746 */             else if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 747 */               Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/* 748 */               Game.clearActiveArmy();
/*     */             }
/* 750 */             else if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 751 */               Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/* 752 */               Game.gameActiveProvince.resetLastActiveProvince();
/* 753 */               Game.setActiveProvinceID(-1);
/*     */             }
/* 755 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INVEST_IN_ECONOMY) {
/* 756 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 758 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE) {
/* 759 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 761 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY) {
/* 762 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 764 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_MANPOWER) {
/* 765 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 767 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MOVE_CAPITAL) {
/* 768 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/* 770 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_GROWTH_RATE) {
/* 771 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             } else {
/*     */               
/* 774 */               Game.menuManager.setVisibleInGame_Escape(!Game.menuManager.getVisibleInGame_Escape());
/*     */             } 
/*     */             
/* 777 */             return true;
/*     */           } 
/* 779 */           if (keycode == 62) {
/* 780 */             if (SteamMultiManager.isHost()) {
/* 781 */               Game.gameThread.play = !Game.gameThread.play;
/* 782 */               M_GameState.updateGameState();
/*     */             } else {
/*     */               
/* 785 */               M_GameState.nonHostPlayPauseAction();
/*     */             }
/*     */           
/* 788 */           } else if (keycode == 69 || keycode == 156) {
/* 789 */             if (SteamMultiManager.isHost()) {
/* 790 */               Game.gameThread.updateSpeedMinus();
/* 791 */               Game.menuManager.TOAST_TIME = 0L;
/*     */             }
/*     */           
/* 794 */           } else if ((keycode == 81 || keycode == 157) && 
/* 795 */             SteamMultiManager.isHost()) {
/* 796 */             Game.gameThread.updateSpeedPlus();
/* 797 */             Game.menuManager.TOAST_TIME = 0L;
/*     */           }
/*     */         
/*     */         }
/*     */       
/* 802 */       } else if (Game.menuManager.getInGameLegacies()) {
/* 803 */         if (keycode == 111 || keycode == 131 || keycode == 132 || keycode == 133 || keycode == 134 || keycode == 135 || keycode == 136)
/*     */         {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 810 */           Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/*     */         }
/*     */       }
/* 813 */       else if (Game.menuManager.getInSettingsMenu()) {
/* 814 */         if (keycode == 111) {
/* 815 */           Game.menuManager.setViewID(Settings_Menu.goBackToMenu);
/*     */         }
/*     */       }
/* 818 */       else if (Game.menuManager.getInScenarioAssign()) {
/* 819 */         if (keycode == 59 || keycode == 60) {
/* 820 */           CFG.brushTool = !CFG.brushTool;
/*     */         }
/* 822 */         else if (keycode == 67) {
/* 823 */           ScenarioAssign.popUndo();
/*     */         }
/* 825 */         else if (keycode == 45) {
/* 826 */           CFG.iCreateScenario_AssignProvinces_Civ = 0;
/*     */         }
/*     */       
/* 829 */       } else if (Game.menuManager.getInScenarioAssignInGame()) {
/* 830 */         if (keycode == 59 || keycode == 60) {
/* 831 */           CFG.brushTool = !CFG.brushTool;
/*     */         }
/* 833 */         else if (keycode == 45) {
/* 834 */           CFG.iCreateScenario_AssignProvinces_Civ = 0;
/*     */         }
/*     */       
/* 837 */       } else if (Game.menuManager.getInScenarioCores()) {
/* 838 */         if (keycode == 59 || keycode == 60) {
/* 839 */           CFG.brushTool = !CFG.brushTool;
/*     */         }
/*     */       }
/* 842 */       else if (Game.menuManager.getInScenarioReligion() || Game.menuManager.getInScenarioEditorBuildings()) {
/* 843 */         if (keycode == 59 || keycode == 60) {
/* 844 */           CFG.brushTool = !CFG.brushTool;
/*     */         }
/*     */       }
/* 847 */       else if (Game.menuManager.getInNewGame()) {
/* 848 */         if (keycode == 33) {
/* 849 */           GameCivsEdit.nCiv = Game.loadCivilization(Game.ideologiesManager.getRealTag(Game.getCiv(Game.player.iCivID).getCivTag()));
/*     */           
/* 851 */           GameCivsEdit.goBackTo = View.NEW_GAME;
/* 852 */           Game.menuManager.setViewID(View.EDITOR_GAMECIVS_EDIT);
/*     */         }
/* 854 */         else if (keycode == 46) {
/* 855 */           GameCivsEdit.nCiv = Game.loadCivilization(Game.getCiv(Game.player.iCivID).getCivTag());
/*     */           
/* 857 */           GameCivsEdit.goBackTo = View.NEW_GAME;
/* 858 */           Game.menuManager.setViewID(View.EDITOR_GAMECIVS_EDIT);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 863 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 874 */   public static keyExtraAction keyExtraAction = new keyExtraAction()
/*     */     {
/*     */       public boolean extraAction(int keycode) {
/* 877 */         return false;
/*     */       }
/*     */     };
/*     */   
/*     */   public static final void updateKeyExtraAction() {
/* 882 */     if (Game.menuManager.getInMapEditorProvinceConnections()) {
/* 883 */       keyExtraAction = new keyExtraAction()
/*     */         {
/*     */           public boolean extraAction(int keycode) {
/* 886 */             return EditorMapProvinceConnections.keyUp(keycode);
/*     */           }
/*     */         };
/*     */     }
/* 890 */     else if (Game.menuManager.getInMapEditorLines()) {
/* 891 */       keyExtraAction = new keyExtraAction()
/*     */         {
/*     */           public boolean extraAction(int keycode) {
/* 894 */             return EditorMapLines.keyUp(keycode);
/*     */           }
/*     */         };
/*     */     }
/* 898 */     else if (Game.menuManager.getInMapEditorWaves()) {
/* 899 */       keyExtraAction = new keyExtraAction()
/*     */         {
/*     */           public boolean extraAction(int keycode) {
/* 902 */             return EditorMapLinesWaves.keyUp(keycode);
/*     */           }
/*     */         };
/*     */     }
/* 906 */     else if (Game.menuManager.getInMapEditorSeaProvinces()) {
/* 907 */       keyExtraAction = new keyExtraAction()
/*     */         {
/*     */           public boolean extraAction(int keycode) {
/* 910 */             return EditorMapSeaProvinces.keyUp(keycode);
/*     */           }
/*     */         };
/*     */     }
/* 914 */     else if (Game.menuManager.getInMapEditorArmyPosition()) {
/* 915 */       keyExtraAction = new keyExtraAction()
/*     */         {
/*     */           public boolean extraAction(int keycode) {
/* 918 */             return EditorMapArmyPosition.keyUp(keycode);
/*     */           }
/*     */         };
/*     */     }
/* 922 */     else if (Game.menuManager.getInMapEditorProvinceNamePoints()) {
/* 923 */       keyExtraAction = new keyExtraAction()
/*     */         {
/*     */           public boolean extraAction(int keycode) {
/* 926 */             return EditorMapProvinceNamePoints.keyUp(keycode);
/*     */           }
/*     */         };
/*     */     }
/* 930 */     else if (Game.menuManager.getInMapEditorPortPosition()) {
/* 931 */       keyExtraAction = new keyExtraAction()
/*     */         {
/*     */           public boolean extraAction(int keycode) {
/* 934 */             return EditorMapPortPosition.keyUp(keycode);
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 939 */       keyExtraAction = new keyExtraAction()
/*     */         {
/*     */           public boolean extraAction(int keycode) {
/* 942 */             return false;
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setPlayerCiv(int civID) {
/* 950 */     Game.player.iCivID = civID;
/*     */     
/* 952 */     ProvinceDrawArmy.updateArmyImgID();
/* 953 */     if (Game.FOG_OF_WAR) {
/* 954 */       Game.player.fog.buildFogOfWar(Game.player.iCivID);
/*     */     }
/*     */     
/* 957 */     Game.player.clearPinnedArmy();
/*     */     
/* 959 */     Game.player.loadFormableCivs();
/* 960 */     InGame_Court_Government.reloadFlags = true;
/*     */     
/* 962 */     if (Game.FOG_OF_WAR) {
/*     */       try {
/* 964 */         for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).iArmyPositionSize; i++) {
/* 965 */           ArmyDivision armyDivision = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(i)).getArmy(Game.getCiv(Game.player.iCivID).getArmyPositionKey(i));
/*     */           
/* 967 */           if (armyDivision != null) {
/* 968 */             armyDivision.updateArmy(false);
/*     */           }
/*     */         } 
/* 971 */       } catch (Exception exception) {}
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 976 */     Game.addSimpleTask(new Game.SimpleTask("rebuildSelectCivilization")
/*     */         {
/*     */           public void update() {
/* 979 */             Game.menuManager.rebuildInGame_Right();
/* 980 */             Game.menuManager.rebuildInGame_Messages();
/* 981 */             Game.menuManager.rebuildInGame_Wars();
/*     */           }
/*     */         });
/*     */     
/* 985 */     Game.menuManager.addToastPositive(Game.lang.get("Civilization") + ": ", Game.getCiv(Game.player.iCivID).getCivName(), Images.v);
/*     */   }
/*     */   
/*     */   public static interface keyExtraAction {
/*     */     boolean extraAction(int param1Int);
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\AA_KeyManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
