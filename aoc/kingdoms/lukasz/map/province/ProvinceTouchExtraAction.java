/*      */ package aoc.kingdoms.lukasz.map.province;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_DropAtomicBomb;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelationsRemove;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelationsRemove;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*      */ import aoc.kingdoms.lukasz.map.ColonizationManager;
/*      */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*      */ import aoc.kingdoms.lukasz.menu.ColorPicker;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_BuildingsGroup;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Buildings2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_IncreaseGrowthRate;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_IncreaseManpower;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_IncreaseTaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_InvestInEconomy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SellProvince;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsMarket;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MoveCapital_PopUp;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ReleaseAVassal;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonder;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Peace.InGame_Peace;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy_NewArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitMercenaries;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapContinents;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapEconomy;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapGeoRegions;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapGrowthRate;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapOptimizationRegions;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapResources;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapTerrainType;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioRelationsList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssign;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssign_InGame;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCivilizations;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Technology.ScenarioTechnologyCivs;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland.ScenarioWasteland;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import java.util.ArrayList;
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
/*      */ public class ProvinceTouchExtraAction
/*      */ {
/*      */   public static ExtraAction actionDown_ExtraAction;
/*      */   public static ExtraAction actionMove_ExtraAction;
/*      */   public static ExtraAction actionUp_ExtraAction;
/*      */   public static ExtraAction actionUp_SetActiveProvinceID_ExtraAction;
/*      */   
/*      */   public static final void updateExtraAction() {
/*   90 */     updateActionDown_ExtraAction();
/*   91 */     updateActionMove_ExtraAction();
/*   92 */     updateActionUp_ExtraAction();
/*   93 */     updateActionUp_SetActiveProvinceID_ExtraAction();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final void updateActionDown_ExtraAction() {
/*  102 */     actionDown_ExtraAction = new ExtraAction()
/*      */       {
/*      */         public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {}
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final void updateActionMove_ExtraAction() {
/*  116 */     actionMove_ExtraAction = new ExtraAction()
/*      */       {
/*      */         public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {}
/*      */       };
/*      */   }
/*      */ 
/*      */   
/*      */   public static interface ExtraAction
/*      */   {
/*      */     void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4);
/*      */   }
/*      */   
/*      */   private static boolean isNavalRecruitSelection() {
/*  129 */     if (Game.armyRecruit != null && NavalArmyManager.isMappedNavalUnitType(Game.armyRecruit.unitID)) {
/*  130 */       return true;
/*      */     }
/*      */     try {
/*  133 */       return (Game.menuManager.getVisibleInGame_RecruitArmy() && !Game.menuManager.inCreateNewArmy && Game.menuManager.getActiveMenu().get(Game.menuManager.IN_GAME_RECRUIT_ARMY) instanceof aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY);
/*      */     }
/*  135 */     catch (Exception exception) {
/*  136 */       CFG.exceptionStack(exception);
/*  137 */       return false;
/*      */     } 
/*      */   }
/*      */   
/*      */   private static boolean canRecruitSelectedUnitInProvince(int paramInt) {
/*  142 */     return (!isNavalRecruitSelection() || NavalArmyManager.isCoastalOrSeaProvince(paramInt));
/*      */   }
/*      */   
/*      */   private static boolean rejectInvalidNavalRecruitProvince(int paramInt) {
/*  146 */     if (canRecruitSelectedUnitInProvince(paramInt)) {
/*  147 */       return false;
/*      */     }
/*  149 */     Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
/*  150 */     Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*  151 */     return true;
/*      */   }
/*      */   
/*      */   private static boolean isNavalNewArmySelection() {
/*      */     try {
/*  156 */       return (Game.menuManager.inCreateNewArmy && Game.menuManager.getVisibleInGame_RecruitArmy() && Game.menuManager.getActiveMenu().get(Game.menuManager.IN_GAME_RECRUIT_ARMY) instanceof InGame_RecruitNavy_NewArmy);
/*      */     }
/*  158 */     catch (Exception exception) {
/*  159 */       CFG.exceptionStack(exception);
/*  160 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static final void updateActionUp_ExtraAction() {
/*  166 */     actionUp_ExtraAction = new ExtraAction()
/*      */       {
/*      */         public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {}
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final void updateActionUp_SetActiveProvinceID_ExtraAction() {
/*  178 */     if (Game.menuManager.getInGame()) {
/*  179 */       if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY) {
/*  180 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  183 */               if (Game.iActiveProvince >= 0 && (
/*  184 */                 Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getPuppetOfCivID() == Game.player.iCivID)) {
/*  185 */                 if (param1Int4 == 0) {
/*  186 */                   if (ProvinceTouchExtraAction.rejectInvalidNavalRecruitProvince(Game.iActiveProvince)) {
/*      */                     return;
/*      */                   }
/*  189 */                   if (AA_KeyManager.CTRL_HOLD) {
/*  190 */                     if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/*  191 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/*  192 */                       Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                     }
/*  194 */                     else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/*  195 */                       Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/*  196 */                       Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                     } else {
/*      */                       byte b;
/*  199 */                       for (b = 0; b < 5; b = (byte)(b + 1)) {
/*  200 */                         Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*      */                       }
/*  202 */                       Game.soundsManager.playRecruitArmy();
/*      */                     }
/*      */                   
/*  205 */                   } else if (AA_KeyManager.SHIFT_HOLD) {
/*  206 */                     if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/*  207 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/*  208 */                       Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                     }
/*  210 */                     else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/*  211 */                       Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/*  212 */                       Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                     } else {
/*      */                       
/*  215 */                       byte b1 = 1;
/*      */                       
/*  217 */                       Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*      */                       byte b2;
/*  219 */                       for (b2 = 0; b2 < Game.getProvince(Game.iActiveProvince).getNeighboringProvincesSize() && b1 < 5; b2 = (byte)(b2 + 1)) {
/*  220 */                         int i = Game.getProvince(Game.iActiveProvince).getNeighboringProvinces(b2);
/*  221 */                         if ((Game.getProvince(i).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(i).getCivID()).getPuppetOfCivID() == Game.player.iCivID) && ProvinceTouchExtraAction.canRecruitSelectedUnitInProvince(i)) {
/*  222 */                           Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(i, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*  223 */                           b1 = (byte)(b1 + 1);
/*      */                         } 
/*      */                       } 
/*      */                       
/*  227 */                       for (b2 = b1; b2 < 5; b2 = (byte)(b2 + 1)) {
/*  228 */                         Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*      */                       }
/*      */                       
/*  231 */                       Game.soundsManager.playRecruitArmy();
/*      */                     }
/*      */                   
/*      */                   }
/*  235 */                   else if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/*  236 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/*  237 */                     Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                   }
/*  239 */                   else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/*  240 */                     Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/*  241 */                     Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                   
/*      */                   }
/*  244 */                   else if (Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey))) {
/*  245 */                     Game.soundsManager.playRecruitArmy();
/*      */                   }
/*      */                 
/*      */                 }
/*      */                 else {
/*      */                   
/*  251 */                   Game.soundsManager.playRecruitArmyCancel();
/*      */                   
/*  253 */                   if (param1Int4 == 1 && !Game.getCiv(Game.player.iCivID).cancelRecruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey))) {
/*  254 */                     Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */                     
/*  256 */                     if (Game.menuManager.getVisibleInGame_Armies()) {
/*  257 */                       Game.menuManager.setVisibleInGame_Armies(false);
/*      */                     }
/*      */                     
/*  260 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*      */                   } 
/*      */                 } 
/*      */                 
/*  264 */                 ProvinceHover.provinceHoverBuild.build();
/*  265 */                 Game.menuManager.getInGame_RecruitSameType_UpdateLanguage();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*      */       }
/*  271 */       else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE) {
/*  272 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  275 */               if (Game.iActiveProvince >= 0) {
/*  276 */                 if (param1Int4 == 0) {
/*  277 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/*  278 */                     if (ProvinceTouchExtraAction.isNavalNewArmySelection()) {
/*  279 */                       if (NavalArmyManager.isCoastalOrSeaProvince(Game.iActiveProvince)) {
/*  280 */                         InGame_RecruitNavy_NewArmy.iProvinceID = Game.iActiveProvince;
/*  281 */                         Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                       } else {
/*  283 */                         Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
/*      */                       } 
/*      */                     } else {
/*  286 */                       InGame_RecruitArmy_NewArmy.iProvinceID = Game.iActiveProvince;
/*  287 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                     }
/*      */                   
/*      */                   }
/*  291 */                 } else if (param1Int4 == 1) {
/*  292 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  295 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  300 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE) {
/*  301 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  304 */               if (Game.iActiveProvince >= 0) {
/*  305 */                 if (param1Int4 == 0) {
/*  306 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  307 */                     Game.menuManager.addToastInsufficient(Game.getProvince(Game.iActiveProvince).getProvinceName() + ": ", Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName(), Images.nuke);
/*      */                   }
/*  309 */                   else if (!DiplomacyManager.isAtWar(Game.player.iCivID, Game.getProvince(Game.iActiveProvince).getCivID())) {
/*  310 */                     Game.menuManager.addToast_Error(Game.lang.get("AtPeace"), Images.peace);
/*      */                   } else {
/*      */                     
/*  313 */                     if (SteamMultiManager.lobbyData.gameStarted) {
/*  314 */                       M_DropAtomicBomb.requestCommand(Game.player.iCivID, Game.iActiveProvince);
/*      */                     } else {
/*  316 */                       Game.dropAtomicBomb(Game.player.iCivID, Game.iActiveProvince);
/*      */                     } 
/*      */                     
/*  319 */                     if (Game.getCiv(Game.player.iCivID).getNukes() <= 0) {
/*  320 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                     }
/*      */                   }
/*      */                 
/*  324 */                 } else if (param1Int4 == 1) {
/*  325 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  328 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  333 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
/*  334 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  337 */               if (Game.iActiveProvince >= 0) {
/*  338 */                 if (param1Int4 == 0) {
/*  339 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  340 */                     if (InGame_SellProvince.getSellProvince(Game.iActiveProvince)) {
/*  341 */                       Game.menuManager.addToastGold(Game.getProvince(Game.iActiveProvince).getProvinceName() + " -> " + Game.getProvince(Game.iActiveProvince).getProvinceName(), Images.provinces);
/*      */                     }
/*      */                   }
/*  344 */                   else if (Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  345 */                     Game.menuManager.addToast_Error(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName(), Images.council);
/*      */                   }
/*      */                 
/*  348 */                 } else if (param1Int4 == 1) {
/*  349 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  352 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  357 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE) {
/*  358 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  361 */               if (Game.iActiveProvince >= 0) {
/*  362 */                 if (param1Int4 == 0) {
/*  363 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  364 */                     Game.menuManager.addToast_Error(Game.lang.get("ThisProvinceCanNotBeColonized"), Images.populationGrowth);
/*      */                   }
/*  366 */                   else if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST) {
/*  367 */                     Game.menuManager.addToast_Error(Game.lang.get("InsufficientGold") + ": " + Game.lang.get("InsufficientGold"), Images.gold);
/*      */                   } else {
/*      */                     
/*  370 */                     ColonizationManager.establishSettlement_Gold(Game.player.iCivID, Game.iActiveProvince);
/*  371 */                     Game.menuManager.addToastGold(Game.lang.get("SettlementEstablished"), Images.populationGrowth);
/*      */                     
/*  373 */                     if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST) {
/*  374 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                     }
/*      */                   }
/*      */                 
/*  378 */                 } else if (param1Int4 == 1) {
/*  379 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  382 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  387 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WARS) {
/*  388 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  391 */               if (Game.iActiveProvince >= 0) {
/*  392 */                 if (param1Int4 == 0) {
/*  393 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  394 */                     if ((Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).diplomacy.isAtWar()) {
/*  395 */                       Game.menuManager.addToastBonus(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName() + ": ", CFG.getNumberWithSpaces("" + (Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).diplomacy.iWarsSize), Images.war, Game.getProvince(Game.iActiveProvince).getCivID());
/*      */                       
/*  397 */                       Game.clearActiveArmy();
/*  398 */                       Game.menuManager.showInGame_Battle_HideMenus();
/*      */                       
/*  400 */                       String str = (Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).diplomacy.lWars.get(Game.oR.nextInt((Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).diplomacy.lWars.size()));
/*      */                       
/*  402 */                       if (Game.menuManager.getVisibleInGame_War() && InGame_War.key == str) {
/*  403 */                         Game.menuManager.setVisibleInGame_War(false);
/*      */                       } else {
/*      */                         
/*  406 */                         InGame_War.key = str;
/*  407 */                         Game.menuManager.rebuildInGame_War();
/*      */                       } 
/*      */                     } else {
/*      */                       
/*  411 */                       Game.menuManager.addToastBonus(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName() + ": ", Game.lang.get("AtPeace"), Images.peace, Game.getProvince(Game.iActiveProvince).getCivID());
/*      */                     }
/*      */                   
/*      */                   }
/*  415 */                 } else if (param1Int4 == 1) {
/*  416 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  419 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  424 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE) {
/*  425 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  428 */               if (Game.iActiveProvince >= 0) {
/*  429 */                 if (param1Int4 == 0) {
/*  430 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  431 */                     InGame_RecruitMercenaries.confirm(Game.iActiveProvince);
/*  432 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                   }
/*      */                 
/*  435 */                 } else if (param1Int4 == 1) {
/*  436 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  439 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  444 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PEACE_VIEW) {
/*  445 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  448 */               if (Game.iActiveProvince >= 0) {
/*  449 */                 ProvinceTouchExtraAction.actionPeaceView(Game.iActiveProvince, false);
/*      */               }
/*      */             }
/*      */           };
/*      */       }
/*  454 */       else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RELEASE_VASSAL) {
/*  455 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  458 */               if (Game.iActiveProvince >= 0) {
/*  459 */                 ProvinceTouchExtraAction.actionReleaseVassal(Game.iActiveProvince, false);
/*      */                 
/*  461 */                 Game.menuManager.rebuildInGame_ReleaseAVassal_SavePos();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  466 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING) {
/*  467 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  470 */               if (Game.iActiveProvince >= 0) {
/*  471 */                 if (param1Int4 == 0) {
/*  472 */                   ProvinceTouchExtraAction.actionBuilding(Game.iActiveProvince);
/*      */                 }
/*  474 */                 else if (param1Int4 == 1) {
/*  475 */                   Game.getProvince(Game.iActiveProvince).cancelBuildingConstruction(Game.getProvince(Game.iActiveProvince).getCivID(), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY());
/*      */                 } 
/*      */                 
/*  478 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  483 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CONVERT_RELIGION) {
/*  484 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  487 */               if (Game.iActiveProvince >= 0) {
/*  488 */                 if (param1Int4 == 0 && 
/*  489 */                   Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID && 
/*  490 */                   Game.getProvince(Game.iActiveProvince).getReligion() != Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getReligionID())
/*      */                 {
/*      */                   
/*  493 */                   if (!Game.getProvince(Game.iActiveProvince).addReligionConversion()) {
/*  494 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.religionManager.getReligionConversionCost(Game.iActiveProvince), 100), Images.gold);
/*      */                   }
/*      */                 }
/*      */ 
/*      */                 
/*  499 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  504 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CORE) {
/*  505 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  508 */               if (Game.iActiveProvince >= 0) {
/*  509 */                 if (param1Int4 == 0 && 
/*  510 */                   Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID && 
/*  511 */                   !Game.getProvince(Game.iActiveProvince).haveACore(Game.player.iCivID) && (Game.getProvince(Game.iActiveProvince)).coreCreation == null)
/*      */                 {
/*      */                   
/*  514 */                   if (!Game.getProvince(Game.iActiveProvince).addCoreCreation()) {
/*  515 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getCoreCreationCost(Game.iActiveProvince), 100), Images.gold);
/*      */                   }
/*      */                 }
/*      */ 
/*      */                 
/*  520 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  525 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INVEST_IN_ECONOMY) {
/*  526 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  529 */               if (Game.iActiveProvince >= 0) {
/*  530 */                 if (param1Int4 == 0) {
/*  531 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/*  532 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  533 */                       byte b; for (b = 0; b < 5; b = (byte)(b + 1)) {
/*  534 */                         if (Game.canInvestInEconomy(Game.iActiveProvince)) {
/*  535 */                           Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/*  536 */                           Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(Game.iActiveProvince).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getProvince(Game.iActiveProvince).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY);
/*      */                           break;
/*      */                         } 
/*  539 */                         if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.iActiveProvince)) {
/*  540 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                         } else {
/*  542 */                           if (!Game.getProvince(Game.iActiveProvince).addInvestInProvince()) {
/*  543 */                             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(Game.iActiveProvince), 100), Images.gold);
/*      */                             
/*      */                             break;
/*      */                           } 
/*  547 */                           ProvinceDraw.addProvinceDot_Economy(Game.iActiveProvince);
/*      */                         }
/*      */                       
/*      */                       }
/*      */                     
/*      */                     } 
/*  553 */                   } else if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  554 */                     byte b; for (b = 0; b < InGame_Court_InvestInEconomy.CLICK_X_TIMES; b = (byte)(b + 1)) {
/*  555 */                       if (Game.canInvestInEconomy(Game.iActiveProvince)) {
/*  556 */                         Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/*  557 */                         Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(Game.iActiveProvince).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getProvince(Game.iActiveProvince).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY);
/*      */                         break;
/*      */                       } 
/*  560 */                       if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.iActiveProvince)) {
/*  561 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                       } else {
/*  563 */                         if (!Game.getProvince(Game.iActiveProvince).addInvestInProvince()) {
/*  564 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(Game.iActiveProvince), 100), Images.gold);
/*      */                           
/*      */                           break;
/*      */                         } 
/*  568 */                         ProvinceDraw.addProvinceDot_Economy(Game.iActiveProvince);
/*      */                       }
/*      */                     
/*      */                     }
/*      */                   
/*      */                   } 
/*  574 */                 } else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  578 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  583 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE) {
/*  584 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  587 */               if (Game.iActiveProvince >= 0) {
/*  588 */                 if (param1Int4 == 0) {
/*  589 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID && 
/*  590 */                     InGame_ProvinceInfo.addDevelopInfrastructureCost(Game.iActiveProvince)) {
/*  591 */                     ProvinceDraw.addProvinceDot_Infrastructure(Game.iActiveProvince);
/*      */                   
/*      */                   }
/*      */                 }
/*  595 */                 else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  599 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  604 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY) {
/*  605 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  608 */               if (Game.iActiveProvince >= 0) {
/*  609 */                 if (param1Int4 == 0) {
/*  610 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/*  611 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  612 */                       byte b; for (b = 0; b < 5; b = (byte)(b + 1)) {
/*  613 */                         if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.iActiveProvince)) {
/*  614 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                           break;
/*      */                         } 
/*  617 */                         if (!Game.getProvince(Game.iActiveProvince).addIncreaseTaxEfficiencyInProvince()) {
/*  618 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(Game.iActiveProvince), 100), Images.gold);
/*      */                           
/*      */                           break;
/*      */                         } 
/*  622 */                         ProvinceDraw.addProvinceDot_TaxEfficiency(Game.iActiveProvince);
/*      */                       }
/*      */                     
/*      */                     }
/*      */                   
/*      */                   }
/*  628 */                   else if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  629 */                     byte b; for (b = 0; b < InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES; b = (byte)(b + 1)) {
/*  630 */                       if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.iActiveProvince)) {
/*  631 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                         break;
/*      */                       } 
/*  634 */                       if (!Game.getProvince(Game.iActiveProvince).addIncreaseTaxEfficiencyInProvince()) {
/*  635 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(Game.iActiveProvince), 100), Images.gold);
/*      */                         
/*      */                         break;
/*      */                       } 
/*  639 */                       ProvinceDraw.addProvinceDot_TaxEfficiency(Game.iActiveProvince);
/*      */                     }
/*      */                   
/*      */                   }
/*      */                 
/*      */                 }
/*  645 */                 else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  649 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  654 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MOVE_CAPITAL) {
/*  655 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  658 */               if (Game.iActiveProvince >= 0) {
/*  659 */                 if (param1Int4 == 0) {
/*  660 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  661 */                     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 7 && Game.iActiveProvince == InGame_MoveCapital_PopUp.toProvinceID) {
/*  662 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     } else {
/*  664 */                       InGame_MoveCapital_PopUp.toProvinceID = Game.iActiveProvince;
/*  665 */                       Game.menuManager.rebuildInGame_MoveCapital_PopUp();
/*      */                     }
/*      */                   
/*      */                   }
/*  669 */                 } else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  673 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  678 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_MANPOWER) {
/*  679 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  682 */               if (Game.iActiveProvince >= 0) {
/*  683 */                 if (param1Int4 == 0) {
/*  684 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/*  685 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  686 */                       byte b; for (b = 0; b < 5; b = (byte)(b + 1)) {
/*  687 */                         if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.iActiveProvince)) {
/*  688 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                           break;
/*      */                         } 
/*  691 */                         if (!Game.getProvince(Game.iActiveProvince).addIncreaseManpowerInProvince()) {
/*  692 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(Game.iActiveProvince), 100), Images.gold);
/*      */                           
/*      */                           break;
/*      */                         } 
/*  696 */                         ProvinceDraw.addProvinceDot_Manpower(Game.iActiveProvince);
/*      */                       }
/*      */                     
/*      */                     }
/*      */                   
/*      */                   }
/*  702 */                   else if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  703 */                     byte b; for (b = 0; b < InGame_Court_IncreaseManpower.CLICK_X_TIMES; b = (byte)(b + 1)) {
/*  704 */                       if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.iActiveProvince)) {
/*  705 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                         break;
/*      */                       } 
/*  708 */                       if (!Game.getProvince(Game.iActiveProvince).addIncreaseManpowerInProvince()) {
/*  709 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(Game.iActiveProvince), 100), Images.gold);
/*      */                         
/*      */                         break;
/*      */                       } 
/*  713 */                       ProvinceDraw.addProvinceDot_Manpower(Game.iActiveProvince);
/*      */                     }
/*      */                   
/*      */                   }
/*      */                 
/*      */                 }
/*  719 */                 else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  723 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  728 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_GROWTH_RATE) {
/*  729 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  732 */               if (Game.iActiveProvince >= 0) {
/*  733 */                 if (param1Int4 == 0) {
/*  734 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/*  735 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  736 */                       byte b; for (b = 0; b < 5; b = (byte)(b + 1)) {
/*  737 */                         if (!Game.getProvince(Game.iActiveProvince).addIncreaseGrowthRateInProvince()) {
/*  738 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(Game.iActiveProvince), 100), Images.gold);
/*      */                           
/*      */                           break;
/*      */                         } 
/*  742 */                         ProvinceDraw.addProvinceDot_GrowthRate(Game.iActiveProvince);
/*      */                       }
/*      */                     
/*      */                     }
/*      */                   
/*      */                   }
/*  748 */                   else if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  749 */                     byte b; for (b = 0; b < InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES; b = (byte)(b + 1)) {
/*  750 */                       if (!Game.getProvince(Game.iActiveProvince).addIncreaseGrowthRateInProvince()) {
/*  751 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(Game.iActiveProvince), 100), Images.gold);
/*      */                         
/*      */                         break;
/*      */                       } 
/*  755 */                       ProvinceDraw.addProvinceDot_GrowthRate(Game.iActiveProvince);
/*      */                     
/*      */                     }
/*      */                   
/*      */                   }
/*      */                 
/*      */                 }
/*  762 */                 else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  766 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  771 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WONDERS) {
/*  772 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  775 */               if (Game.iActiveProvince >= 0 && 
/*  776 */                 (Game.getProvince(Game.iActiveProvince)).wonderID >= 0) {
/*  777 */                 if (Game.menuManager.getVisibleInGame_Wonder()) {
/*  778 */                   if (InGame_Wonder.iProvinceID != Game.iActiveProvince) {
/*  779 */                     InGame_Wonder.iProvinceID = Game.iActiveProvince;
/*  780 */                     Game.menuManager.rebuildInGame_Wonder();
/*  781 */                     InGame_Wonder.lTime = 0L;
/*      */                   } 
/*      */                 } else {
/*      */                   
/*  785 */                   InGame_Wonder.iProvinceID = Game.iActiveProvince;
/*  786 */                   Game.menuManager.rebuildInGame_Wonder();
/*      */                 } 
/*      */                 
/*  789 */                 if (Game.menuManager.getVisibleInGame_Court() || Game.menuManager.getVisibleInGame_Civ()) {
/*  790 */                   Game.menuManager.hideCourtCiv();
/*      */                 }
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*      */       } else {
/*      */         
/*  798 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  801 */               if (Game.iActiveProvince >= 0) {
/*  802 */                 if (Game.menuManager.getColorPicker().getVisible() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  803 */                   ColorPicker.ACTIVE_CIV_ID = Game.getProvince(Game.iActiveProvince).getCivID();
/*  804 */                   Game.menuManager.getColorPicker().setActiveRGBColor(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getB());
/*      */                 } 
/*      */                 
/*  807 */                 if (Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/*  808 */                   Game.menuManager.hideInGameMenus();
/*      */                 }
/*  810 */                 else if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/*  811 */                   if (Game.iActiveProvince != Game.iOldActiveProvinceID) {
/*  812 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0 && Game.getProvince(Game.iActiveProvince).getCivID() != InGame_GoodsMarket.iActiveCivID) {
/*  813 */                       InGame_GoodsMarket.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*  814 */                       Game.menuManager.rebuildInGame_GoodsMarket();
/*  815 */                       InGame_GoodsMarket.lTime = 0L;
/*      */                     } 
/*      */                   } else {
/*      */                     
/*  819 */                     Game.menuManager.hideCourtCiv();
/*      */                     
/*  821 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  822 */                     Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */                     
/*  824 */                     if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/*  825 */                       Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */                     }
/*  827 */                     if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  828 */                       Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */                     }
/*  830 */                     if (Game.menuManager.getVisibleDeclareWar()) {
/*  831 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     }
/*  833 */                     if (Game.menuManager.getVisible_SpecialAlliance()) {
/*  834 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     }
/*  836 */                     if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/*  837 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     }
/*      */                     
/*  840 */                     if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/*  841 */                       Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */                     }
/*      */                     
/*  844 */                     if (Game.menuManager.getVisibleInGame_Nukes()) {
/*  845 */                       Game.menuManager.setVisibleInGame_Nukes(false);
/*      */                     }
/*      */                     
/*  848 */                     if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/*  849 */                       Game.menuManager.setVisibleInGame_GoodsMarket(false);
/*      */                     }
/*      */                   }
/*      */                 
/*  853 */                 } else if (Game.menuManager.getVisibleInGame_Civ() && !InGame_Civ.enabledByScaleOut) {
/*  854 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY) {
/*  855 */                     if (Game.iActiveProvince != Game.iOldActiveProvinceID) {
/*  856 */                       if (Game.getProvince(Game.iActiveProvince).getCivID() > 0 && InGame_Civ.iActiveCivID != 
/*  857 */                         Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  858 */                         Game.menuManager.rebuildInGame_Civ();
/*  859 */                         InGame_Civ.lTime = 0L;
/*      */                         
/*  861 */                         Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                       }
/*      */                     
/*      */                     } else {
/*      */                       
/*  866 */                       ProvinceTouchExtraAction.actionSetActiveProvinceID();
/*      */                     }
/*      */                   
/*  869 */                   } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS) {
/*  870 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() != Game.player.iCivID) {
/*  871 */                       int i = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */                       
/*  873 */                       if (DiplomacyManager.isAtWar(Game.player.iCivID, i)) {
/*  874 */                         Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */                       }
/*  876 */                       else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(i) || (Game.getCiv(i)).diplomacy.isRival(Game.player.iCivID)) {
/*  877 */                         Game.menuManager.addToastNegative("", Game.lang.get("WeAreRivals"), Images.rivals);
/*      */                       }
/*  879 */                       else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(i)) {
/*  880 */                         (Game.getCiv(Game.player.iCivID)).diplomacy.removeImproveRelations(i);
/*  881 */                         Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*  882 */                         ProvinceDraw.addDiplomacyLines(Game.getCiv(i).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                         
/*  884 */                         M_ImproveRelationsRemove.serializeCommand(Game.player.iCivID, i);
/*      */                       }
/*  886 */                       else if ((Game.getCiv(i)).diplomacy.getRelation(Game.player.iCivID) >= GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX) {
/*  887 */                         Game.menuManager.addToastNegative(Game.lang.get("MaximumOpinion") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX, 1), Images.relations);
/*      */                       } else {
/*  889 */                         (Game.getCiv(Game.player.iCivID)).diplomacy.addImproveRelations(Game.player.iCivID, i);
/*  890 */                         Game.menuManager.addToastPositive(Game.lang.get("ImprovingRelations") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*      */                         
/*  892 */                         ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                       } 
/*      */ 
/*      */                       
/*  896 */                       Game.menuManager.rebuildInGame_Right();
/*      */                       
/*  898 */                       Game.soundsManager.playSound(SoundsManager.DIPLOMACY_CLICK);
/*      */                     } else {
/*      */                       
/*  901 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */                       
/*  903 */                       InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/*  904 */                       Game.menuManager.rebuildInGame_Civ(true);
/*  905 */                       InGame_Civ.lTime = 0L;
/*      */                     }
/*      */                   
/*  908 */                   } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/*  909 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() != Game.player.iCivID) {
/*  910 */                       int i = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */                       
/*  912 */                       if (DiplomacyManager.isAtWar(Game.player.iCivID, i)) {
/*  913 */                         Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */                       }
/*  915 */                       else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(i)) {
/*  916 */                         (Game.getCiv(Game.player.iCivID)).diplomacy.removeDamageRelations(i);
/*  917 */                         Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*  918 */                         ProvinceDraw.addDiplomacyLines(Game.getCiv(i).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                         
/*  920 */                         M_DamageRelationsRemove.serializeCommand(Game.player.iCivID, i);
/*      */                       }
/*  922 */                       else if ((Game.getCiv(i)).diplomacy.getRelation(Game.player.iCivID) <= GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/*  923 */                         Game.menuManager.addToastInsufficient(Game.lang.get("MaximumOpinion") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX, 1), Images.relations);
/*      */                       } else {
/*      */                         
/*  926 */                         (Game.getCiv(Game.player.iCivID)).diplomacy.addDamageRelations(Game.player.iCivID, i);
/*      */                         
/*  928 */                         ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/*  929 */                         Game.menuManager.addToastNegative(Game.lang.get("DamagingRelations") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*      */                       } 
/*      */ 
/*      */                       
/*  933 */                       Game.menuManager.rebuildInGame_Right();
/*      */                       
/*  935 */                       Game.soundsManager.playSound(SoundsManager.DIPLOMACY_CLICK);
/*      */                     } else {
/*      */                       
/*  938 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */                       
/*  940 */                       InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/*  941 */                       Game.menuManager.rebuildInGame_Civ(true);
/*  942 */                       InGame_Civ.lTime = 0L;
/*      */                     }
/*      */                   
/*      */                   } 
/*  946 */                 } else if (Game.menuManager.getVisibleInGame_Court() && InGame_Court.iActiveCivID != Game.player.iCivID && Game.getProvince(Game.iActiveProvince).getCivID() > 0 && InGame_Court.iActiveCivID != Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  947 */                   Game.menuManager.setVisibleInGame_Court(false);
/*      */                   
/*  949 */                   Game.menuManager.rebuildInGame_Civ();
/*      */                   
/*  951 */                   Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                 }
/*  953 */                 else if (!Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/*  954 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  955 */                   Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */                   
/*  957 */                   Game.menuManager.hideCourtCiv();
/*      */                   
/*  959 */                   if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/*  960 */                     Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */                   }
/*      */                   
/*  963 */                   if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  964 */                     Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */                   }
/*  966 */                   if (Game.menuManager.getVisibleDeclareWar()) {
/*  967 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   }
/*  969 */                   if (Game.menuManager.getVisible_SpecialAlliance()) {
/*  970 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   }
/*  972 */                   if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/*  973 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   }
/*      */                   
/*  976 */                   if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/*  977 */                     Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */                   }
/*      */                   
/*  980 */                   if (Game.menuManager.getVisibleInGame_Nukes()) {
/*  981 */                     Game.menuManager.setVisibleInGame_Nukes(false);
/*      */                   
/*      */                   }
/*      */                 }
/*  985 */                 else if (InGame_ProvinceInfo.iProvinceID != Game.iActiveProvince) {
/*  986 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*      */                   
/*  988 */                   if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
/*  989 */                     InGame_ProvinceBonuses.iProvinceID = InGame_ProvinceInfo.iProvinceID;
/*  990 */                     Game.menuManager.rebuildInGame_ProvinceBonuses();
/*  991 */                     Game.menuManager.setVisibleInGame_ProvinceBonuses(true, true);
/*  992 */                     InGame_ProvinceBonuses.lTime = 0L;
/*      */                   } 
/*      */                   
/*  995 */                   if (Game.menuManager.getVisibleInGame_Buildings()) {
/*  996 */                     if (CFG.isDesktop() && Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  997 */                       InGame_BuildingsGroup.iProvinceID = Game.iActiveProvince;
/*  998 */                       Game.menuManager.rebuildInGame_Buildings(true);
/*      */                     } else {
/*      */                       
/* 1001 */                       Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */                     } 
/*      */                   }
/*      */                   
/* 1005 */                   Game.menuManager.hideCourtCiv();
/*      */                 } 
/*      */ 
/*      */                 
/* 1009 */                 if (Game.menuManager.getVisibleInGame_Generals()) {
/* 1010 */                   Game.menuManager.setVisibleInGame_Generals(false);
/*      */                 }
/*      */                 
/* 1013 */                 if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 1014 */                   Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*      */                 }
/*      */                 
/* 1017 */                 if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/* 1018 */                   Game.getProvince(Game.iActiveProvince).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iActiveProvince).getCivID()) {
/* 1019 */                   InGame_CivBonuses.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */                   
/* 1021 */                   Game.menuManager.rebuildInGame_CivBonuses();
/* 1022 */                   Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                   
/* 1024 */                   InGame_CivBonuses.lTime = 0L;
/*      */                 } 
/*      */ 
/*      */                 
/* 1028 */                 if (Game.menuManager.getVisibleInGame_Wonder() && Game.iActiveProvince != InGame_Wonder.iProvinceID) {
/* 1029 */                   if ((Game.getProvince(Game.iActiveProvince)).wonderID >= 0) {
/* 1030 */                     InGame_Wonder.iProvinceID = Game.iActiveProvince;
/* 1031 */                     Game.menuManager.rebuildInGame_Wonder();
/* 1032 */                     InGame_Wonder.lTime = 0L;
/*      */                   } else {
/*      */                     
/* 1035 */                     Game.menuManager.setVisibleInGame_Wonder(false);
/*      */                   } 
/*      */                 }
/*      */                 
/* 1039 */                 if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 1040 */                   Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*      */                 }
/* 1042 */                 if (Game.menuManager.getVisibleInGame_ReorganizeUnits()) {
/* 1043 */                   Game.menuManager.setVisibleInGame_ReorganizeUnits(false);
/*      */                 }
/* 1045 */                 if (Game.menuManager.getVisibleInGame_DisbandArmy()) {
/* 1046 */                   Game.menuManager.setVisibleInGame_DisbandUnits(false);
/*      */                 }
/* 1048 */                 if (Game.menuManager.getVisibleInGame_Battle()) {
/* 1049 */                   Game.menuManager.setVisibleInGame_Battle(false);
/*      */                 }
/* 1051 */                 if (Game.menuManager.getVisibleInGame_Siege()) {
/* 1052 */                   Game.menuManager.setVisibleInGame_Siege(false);
/*      */                 }
/* 1054 */                 if (Game.menuManager.getVisibleInGame_War()) {
/* 1055 */                   Game.menuManager.setVisibleInGame_War(false);
/*      */                 }
/* 1057 */                 if (Game.menuManager.getVisibleInGame_RecruitArmy()) {
/* 1058 */                   Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */                 }
/* 1060 */                 if (Game.menuManager.getVisibleInGame_Armies()) {
/* 1061 */                   Game.menuManager.setVisibleInGame_Armies(false);
/*      */                 }
/* 1063 */                 if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/* 1064 */                   Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */                 }
/* 1066 */                 if (Game.menuManager.getVisibleDeclareWar()) {
/* 1067 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 }
/* 1069 */                 if (Game.menuManager.getVisible_SpecialAlliance()) {
/* 1070 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 }
/* 1072 */                 if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/* 1073 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 }
/* 1075 */                 if (Game.menuManager.getVisibleInGame_Nukes()) {
/* 1076 */                   Game.menuManager.setVisibleInGame_Nukes(false);
/*      */                 }
/* 1078 */                 if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 1079 */                   Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */                 }
/* 1081 */                 if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/* 1082 */                   Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */                 }
/*      */                 
/* 1085 */                 Game.clearActiveArmy();
/*      */               } 
/*      */             }
/*      */           };
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/* 1093 */     if (Game.menuManager.getInNewGame()) {
/* 1094 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1097 */             if (Game.iActiveProvince >= 0 && 
/* 1098 */               Game.getProvince(Game.iActiveProvince).getCivID() > 0 && Game.player.iCivID != 
/* 1099 */               Game.getProvince(Game.iActiveProvince).getCivID()) {
/* 1100 */               Game.player.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */               
/* 1102 */               Game.menuManager.rebuildNewGameCiv();
/*      */             } 
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1110 */     if (Game.menuManager.getInMultiLobby()) {
/* 1111 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1114 */             if (Game.iActiveProvince >= 0 && 
/* 1115 */               Game.getProvince(Game.iActiveProvince).getCivID() > 0 && Game.player.iCivID != 
/* 1116 */               Game.getProvince(Game.iActiveProvince).getCivID()) {
/* 1117 */               int i = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */               
/* 1119 */               if (!SteamMultiManager.isCoopEnabled()) {
/* 1120 */                 byte b; for (b = 0; b < M_Players.players.size(); b = (byte)(b + 1)) {
/* 1121 */                   if (((M_Players.PlayerCiv)M_Players.players.get(b)).civID == i) {
/*      */                     return;
/*      */                   }
/*      */                 } 
/*      */               } 
/*      */               
/* 1127 */               Game.player.iCivID = i;
/*      */               
/* 1129 */               if (SteamMultiManager.isHost()) {
/* 1130 */                 M_Players.updateHostCiv();
/*      */               } else {
/*      */                 
/* 1133 */                 M_Players.updateCivToHost();
/*      */               } 
/*      */               
/* 1136 */               Game.menuManager.rebuildMultiLobby();
/* 1137 */               Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */             } 
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1145 */     if (Game.menuManager.getInMapEditorGrowthRate()) {
/* 1146 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1149 */             if (Game.iActiveProvince >= 0 && 
/* 1150 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1151 */               EditorMapGrowthRate.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1158 */     if (Game.menuManager.getInMapEditorEconomy()) {
/* 1159 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1162 */             if (Game.iActiveProvince >= 0 && 
/* 1163 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1164 */               EditorMapEconomy.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1171 */     if (Game.menuManager.getInMapEditorTerrain()) {
/* 1172 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1175 */             if (Game.iActiveProvince >= 0 && 
/* 1176 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1177 */               EditorMapTerrainType.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1184 */     if (Game.menuManager.getInScenarioEditorTechnologiesCivs()) {
/* 1185 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1188 */             if (Game.iActiveProvince >= 0 && 
/* 1189 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1190 */               (Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).scenarioEditorData.TechnologyID = ScenarioTechnologyCivs.iActiveTechnology;
/* 1191 */               ProvinceDrawDetails.updateDrawProvinceDetails_Technology();
/*      */             } 
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1198 */     if (Game.menuManager.getInScenarioEditorArmies()) {
/* 1199 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1202 */             if (Game.iActiveProvince >= 0 && 
/* 1203 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1204 */               Game.menuManager.rebuildInGame_ScenarioEditorArmies();
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1211 */     if (Game.menuManager.getInScenarioEditorGovernment()) {
/* 1212 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1215 */             if (Game.iActiveProvince >= 0 && 
/* 1216 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1217 */               Game.menuManager.rebuildInGame_ScenarioEditorGovernment();
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1224 */     if (Game.menuManager.getInScenarioEditorRelations()) {
/* 1225 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1228 */             if (Game.iActiveProvince >= 0 && 
/* 1229 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1230 */               ScenarioRelationsList.activeCivID2 = Game.getProvince(Game.iActiveProvince).getCivID();
/* 1231 */               Game.menuManager.rebuildInGame_ScenarioEditorRelations();
/*      */             } 
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1238 */     if (Game.menuManager.getInMapEditorResource()) {
/* 1239 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1242 */             if (Game.iActiveProvince >= 0 && 
/* 1243 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1244 */               EditorMapResources.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1251 */     if (Game.menuManager.getInMapEditorContinents()) {
/* 1252 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1255 */             if (Game.iActiveProvince >= 0 && 
/* 1256 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1257 */               EditorMapContinents.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1264 */     if (Game.menuManager.getInEditorSelectProvinces()) {
/* 1265 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1268 */             if (Game.iActiveProvince >= 0 && 
/* 1269 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1270 */               if (CFG.selectMode) {
/* 1271 */                 EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */               } else {
/* 1273 */                 EditorSelectProvinces.removeSelectedProvince(Game.iActiveProvince);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1281 */     if (Game.menuManager.getInScenarioCores()) {
/* 1282 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1285 */             if (Game.iActiveProvince >= 0) {
/* 1286 */               if (!Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1287 */                 if (CFG.brushTool) {
/* 1288 */                   if (CFG.selectMode) {
/* 1289 */                     EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                   } else {
/* 1291 */                     EditorSelectProvinces.removeSelectedProvince(Game.iActiveProvince);
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 1295 */                   EditorSelectProvinces.selectedProvinces.clear();
/* 1296 */                   EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                 } 
/*      */               }
/*      */               
/* 1300 */               Game.menuManager.rebuildScenarioCoresList_InProvince();
/*      */             } 
/*      */           }
/*      */         };
/*      */       return;
/*      */     } 
/* 1306 */     if (Game.menuManager.getInScenarioReligion()) {
/* 1307 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1310 */             if (Game.iActiveProvince >= 0 && 
/* 1311 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1312 */               if (CFG.brushTool) {
/* 1313 */                 if (CFG.selectMode) {
/* 1314 */                   EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                 } else {
/* 1316 */                   EditorSelectProvinces.removeSelectedProvince(Game.iActiveProvince);
/*      */                 } 
/*      */               } else {
/*      */                 
/* 1320 */                 EditorSelectProvinces.selectedProvinces.clear();
/* 1321 */                 EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1331 */     if (Game.menuManager.getInScenarioEditorBuildings()) {
/* 1332 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1335 */             if (Game.iActiveProvince >= 0) {
/* 1336 */               if (!Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1337 */                 Game.menuManager.rebuildInGame_ScenarioEditorBuildings();
/*      */               }
/*      */               
/* 1340 */               if (!Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1341 */                 if (CFG.brushTool) {
/* 1342 */                   if (CFG.selectMode) {
/* 1343 */                     EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                   } else {
/* 1345 */                     EditorSelectProvinces.removeSelectedProvince(Game.iActiveProvince);
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 1349 */                   EditorSelectProvinces.selectedProvinces.clear();
/* 1350 */                   EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                 } 
/*      */               }
/*      */             } 
/*      */           }
/*      */         };
/*      */       return;
/*      */     } 
/* 1358 */     if (Game.menuManager.getInEditorFormableCiv()) {
/* 1359 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1362 */             if (Game.iActiveProvince >= 0 && 
/* 1363 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1364 */               if (CFG.selectMode) {
/* 1365 */                 FormableCivManager.activeFormableCiv.addProvince(Game.iActiveProvince);
/*      */               } else {
/* 1367 */                 FormableCivManager.activeFormableCiv.removeProvince(Game.iActiveProvince);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1375 */     if (Game.menuManager.getInMapEditorGeoRegions()) {
/* 1376 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1379 */             if (Game.iActiveProvince >= 0 && 
/* 1380 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1381 */               EditorMapGeoRegions.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1388 */     if (Game.menuManager.getInMapEditorOptimizationRegions()) {
/* 1389 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1392 */             if (Game.iActiveProvince >= 0) {
/* 1393 */               EditorMapOptimizationRegions.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1400 */     if (Game.menuManager.getInScenarioWasteland()) {
/* 1401 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1404 */             if (Game.iActiveProvince >= 0) {
/* 1405 */               ScenarioWasteland.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1412 */     if (Game.menuManager.getInScenarioAssign()) {
/* 1413 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1416 */             if (Game.iActiveProvince >= 0) {
/* 1417 */               if (AA_KeyManager.CTRL_HOLD) {
/* 1418 */                 CFG.iCreateScenario_AssignProvinces_Civ = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */               } else {
/*      */                 
/* 1421 */                 ScenarioAssign.actionUpdateData(true);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */       return;
/*      */     } 
/* 1428 */     if (Game.menuManager.getInScenarioAssignInGame()) {
/* 1429 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1432 */             if (Game.iActiveProvince >= 0) {
/* 1433 */               if (AA_KeyManager.CTRL_HOLD) {
/* 1434 */                 CFG.iCreateScenario_AssignProvinces_Civ = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */               } else {
/*      */                 
/* 1437 */                 ScenarioAssign_InGame.actionUpdateData();
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1445 */     if (Game.menuManager.getInScenarioCivilizations()) {
/* 1446 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1449 */             ScenarioCivilizations.actionUpdateData();
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1456 */     actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */       {
/*      */         public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {}
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void actionUp_SetActiveArmy() {
/* 1469 */     InGame_ProvinceArmy.iActiveID = 0;
/* 1470 */     InGame_ProvinceArmy.iCivFlagID = 0;
/* 1471 */     InGame_ProvinceArmy.iProvinceID = 0;
/*      */     
/* 1473 */     if (Game.menuManager.getInGame()) {
/* 1474 */       if (Game.activeArmySize > 0) {
/* 1475 */         InGame_ProvinceArmy.sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(0)).key;
/*      */         
/* 1477 */         Game.menuManager.rebuildInGame_ProvinceArmy();
/* 1478 */         Game.soundsManager.playSelectedArmy();
/*      */         
/* 1480 */         Game.menuManager.rebuildInGame_ProvinceArmy_HideMenus();
/*      */       } else {
/*      */         
/* 1483 */         Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void actionBuilding(int paramInt) {
/*      */     try {
/* 1490 */       if (Game.getProvince(paramInt).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(paramInt).getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 1491 */         if (Game.getProvince(paramInt).getUsedBuildingsSlots() >= (Game.getProvince(paramInt)).iBuildingsLimit) {
/* 1492 */           ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 1493 */           ArrayList<MenuElement_HoverElement_Type_Text> arrayList1 = new ArrayList();
/*      */           
/* 1495 */           arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": "));
/* 1496 */           arrayList1.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(paramInt).getUsedBuildingsSlots() + " / " + Game.getProvince(paramInt).getUsedBuildingsSlots(), Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1497 */           arrayList1.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 1498 */           arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 1499 */           arrayList1.clear();
/*      */           
/* 1501 */           arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD));
/* 1502 */           arrayList1.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 1503 */           arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 1504 */           arrayList1.clear();
/*      */           
/* 1506 */           Game.menuManager.addToast(new Toast(arrayList, 0, 6000));
/*      */         }
/* 1508 */         else if (Game.getProvince(paramInt).isOccupied()) {
/* 1509 */           Game.menuManager.addToast_Error(Game.lang.get("OccupiedProvince"), Images.war);
/*      */         }
/* 1511 */         else if (Game.getProvince(paramInt).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 1512 */           Game.menuManager.addToastGold(Game.lang.get("BuildingConstructed"), Images.build);
/*      */         }
/* 1514 */         else if (Game.getProvince(paramInt).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 1515 */           Game.menuManager.addToastGold(Game.lang.get("UnderConstruction"), Images.build);
/*      */         }
/* 1517 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired && Game.getProvince(paramInt).getLevelOfPort() < 0) {
/* 1518 */           Game.menuManager.addToastGold(Game.lang.get("NoAccessToTheSea"), Images.ship);
/*      */         }
/* 1520 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredGovernmentID != Game.getCiv(Game.getProvince(paramInt).getCivID()).getIdeologyID()) {
/* 1521 */           Game.menuManager.addToastGold(Game.lang.get("Government") + ": " + Game.lang.get("Government"), Images.government);
/*      */         }
/* 1523 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredReligionID != Game.getCiv(Game.getProvince(paramInt).getCivID()).getReligionID()) {
/* 1524 */           Game.menuManager.addToastGold(Game.lang.get("Religion") + ": " + Game.lang.get("Religion"), Images.religion);
/*      */         }
/* 1526 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(paramInt).getResourceID()) {
/* 1527 */           ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 1528 */           ArrayList<MenuElement_HoverElement_Type_Text> arrayList1 = new ArrayList();
/*      */           
/* 1530 */           arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredResource") + ": "));
/* 1531 */           arrayList1.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceName(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource), Colors.HOVER_GOLD));
/* 1532 */           arrayList1.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 1533 */           arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 1534 */           arrayList1.clear();
/*      */           
/* 1536 */           Game.menuManager.addToast(new Toast(arrayList, 0, 6000));
/*      */         
/*      */         }
/* 1539 */         else if (!Game.getProvince(paramInt).addBuildingConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 1540 */           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getBuildingConstructionCost(Game.player.iCivID, paramInt, InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY()), 100), Images.gold);
/*      */         }
/*      */       
/*      */       }
/* 1544 */     } catch (Exception exception) {
/* 1545 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void actionPeaceView(int paramInt, boolean paramBoolean) {
/* 1550 */     if ((Game.getProvince(paramInt)).peaceTreatyIsToTake) {
/* 1551 */       if (paramBoolean) {
/* 1552 */         if (!Game.player.peaceTreaty.isProvinceTaken(paramInt)) {
/* 1553 */           Game.player.peaceTreaty.takeProvince(paramInt);
/*      */         
/*      */         }
/*      */       }
/* 1557 */       else if (CFG.brushTool) {
/* 1558 */         if (InGame_Peace.brushModeDemand) {
/* 1559 */           if (!Game.player.peaceTreaty.isProvinceTaken(paramInt)) {
/* 1560 */             Game.player.peaceTreaty.takeProvince(paramInt);
/*      */           
/*      */           }
/*      */         }
/* 1564 */         else if (Game.player.peaceTreaty.isProvinceTaken(paramInt)) {
/* 1565 */           Game.player.peaceTreaty.takeProvince(paramInt);
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/* 1570 */         Game.player.peaceTreaty.takeProvince(paramInt);
/*      */       } 
/*      */     }
/* 1573 */     if (Game.player != null && Game.player.peaceTreaty != null) Game.player.peaceTreaty.refreshSelectableProvinces();  if (Game.player != null && Game.player.peaceTreaty != null) Game.mapModes.updatePeaceView(Game.player.peaceTreaty.warKey);  ProvinceDraw.updateDrawProvinces(); ProvinceDraw.updateDrawExtraDetails(); InGame.updateDrawOver(); updateExtraAction(); if (Game.mapBG != null) { Game.mapBG.requestToDisposeMinimap = true; Game.mapBG.updateActiveMapBGShader(); }  if (Game.player != null && Game.player.peaceTreaty != null) { Game.mapModes.updatePeaceView(Game.player.peaceTreaty.warKey); Game.player.peaceTreaty.refreshSelectableProvinces(); ProvinceDraw.updateDrawProvinces(); ProvinceDraw.updateDrawExtraDetails(); }
/*      */   
/*      */   }
/*      */   public static void actionReleaseVassal(int paramInt, boolean paramBoolean) {
/* 1577 */     if (Game.getProvince(paramInt).getCivID() == Game.player.iCivID) {
/* 1578 */       if (!paramBoolean && InGame_ReleaseAVassal.releaseVassalData.lProvinces.contains(Integer.valueOf(paramInt))) {
/* 1579 */         InGame_ReleaseAVassal.removeProvince(paramInt);
/* 1580 */         (Game.getProvince(paramInt)).peaceTreatyIsTaken = false;
/*      */       } else {
/*      */         
/* 1583 */         InGame_ReleaseAVassal.addProvince(paramInt);
/* 1584 */         (Game.getProvince(paramInt)).peaceTreatyIsTaken = true;
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static void actionSetActiveProvinceID() {
/* 1590 */     int i = Game.iActiveProvince;
/*      */     
/* 1592 */     Game.menuManager.hideCourtCiv();
/*      */     
/* 1594 */     Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */     
/* 1596 */     if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/* 1597 */       Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */     }
/*      */     
/* 1600 */     if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 1601 */       Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */     }
/* 1603 */     if (Game.menuManager.getVisibleDeclareWar()) {
/* 1604 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */     }
/* 1606 */     if (Game.menuManager.getVisible_SpecialAlliance()) {
/* 1607 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */     }
/* 1609 */     if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/* 1610 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */     }
/*      */     
/* 1613 */     if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/* 1614 */       Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */     }
/*      */     
/* 1617 */     if (Game.menuManager.getVisibleInGame_Nukes()) {
/* 1618 */       Game.menuManager.setVisibleInGame_Nukes(false);
/*      */     }
/*      */     
/* 1621 */     if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/* 1622 */       Game.menuManager.setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 1625 */     Game.setActiveProvinceID(i);
/*      */     
/* 1627 */     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/* 1628 */     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*      */   }
/*      */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\province\ProvinceTouchExtraAction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */