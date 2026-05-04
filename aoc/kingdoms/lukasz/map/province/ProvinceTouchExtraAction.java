/*      */ package aoc.kingdoms.lukasz.map.province;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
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
/*      */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.menu.ColorPicker;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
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
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MoveCapital_PopUp;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ReleaseAVassal;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonder;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Peace.InGame_Peace;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy_NewArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitMercenaries;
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
/*   86 */     updateActionDown_ExtraAction();
/*   87 */     updateActionMove_ExtraAction();
/*   88 */     updateActionUp_ExtraAction();
/*   89 */     updateActionUp_SetActiveProvinceID_ExtraAction();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final void updateActionDown_ExtraAction() {
/*   98 */     actionDown_ExtraAction = new ExtraAction()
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
/*  112 */     actionMove_ExtraAction = new ExtraAction()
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
/*  125 */     if (Game.armyRecruit != null && NavalArmyManager.isMappedNavalUnitType(Game.armyRecruit.unitID)) {
/*  126 */       return true;
/*      */     }
/*      */     try {
/*  129 */       return (Game.menuManager.getVisibleInGame_RecruitArmy() && !Game.menuManager.inCreateNewArmy && Game.menuManager.getActiveMenu().get(Game.menuManager.IN_GAME_RECRUIT_ARMY) instanceof InGame_RecruitNavy && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY);
/*      */     }
/*  131 */     catch (Exception ex) {
/*  132 */       CFG.exceptionStack(ex);
/*  133 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   private static boolean canRecruitSelectedUnitInProvince(int provinceID) {
/*  137 */     return (!isNavalRecruitSelection() || NavalArmyManager.isCoastalOrSeaProvince(provinceID));
/*      */   }
/*      */ 
/*      */   private static boolean rejectInvalidNavalRecruitProvince(int provinceID) {
/*  133 */     if (canRecruitSelectedUnitInProvince(provinceID)) {
/*  134 */       return false;
/*      */     }
/*  136 */     Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
/*  137 */     Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*  138 */     return true;
/*      */   }
/*      */   
/*      */   private static boolean isNavalNewArmySelection() {
/*  141 */     try {
/*  142 */       return (Game.menuManager.inCreateNewArmy && Game.menuManager.getVisibleInGame_RecruitArmy() && Game.menuManager.getActiveMenu().get(Game.menuManager.IN_GAME_RECRUIT_ARMY) instanceof InGame_RecruitNavy_NewArmy);
/*      */     }
/*  144 */     catch (Exception ex) {
/*  145 */       CFG.exceptionStack(ex);
/*  146 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static final void updateActionUp_ExtraAction() {
/*  126 */     actionUp_ExtraAction = new ExtraAction()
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
/*  138 */     if (Game.menuManager.getInGame()) {
/*  139 */       if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY) {
/*  140 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  143 */               if (Game.iActiveProvince >= 0 && (
/*  144 */                 Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getPuppetOfCivID() == Game.player.iCivID)) {
/*  145 */                 if (param1Int4 == 0) {
/*  146 */                   if (ProvinceTouchExtraAction.rejectInvalidNavalRecruitProvince(Game.iActiveProvince)) {
/*      */                     return;
/*      */                   }
/*  149 */                   if (AA_KeyManager.CTRL_HOLD) {
/*  150 */                     if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/*  151 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/*  152 */                       Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                     }
/*  154 */                     else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/*  155 */                       Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/*  156 */                       Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                     } else {
/*      */                       
/*  159 */                       for (byte b = 0; b < 5; b++) {
/*  160 */                         Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*      */                       }
/*  162 */                       Game.soundsManager.playRecruitArmy();
/*      */                     }
/*      */                   
/*  165 */                   } else if (AA_KeyManager.SHIFT_HOLD) {
/*  166 */                     if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/*  167 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/*  168 */                       Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                     }
/*  170 */                     else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/*  171 */                       Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/*  172 */                       Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                     } else {
/*      */                       
/*  175 */                       byte b1 = 1;
/*      */                       
/*  177 */                       Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*      */                       byte b2;
/*  179 */                       for (b2 = 0; b2 < Game.getProvince(Game.iActiveProvince).getNeighboringProvincesSize() && b1 < 5; b2++) {
/*  180 */                         int neighboringProvinceID = Game.getProvince(Game.iActiveProvince).getNeighboringProvinces(b2);
/*  181 */                         if ((Game.getProvince(neighboringProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(neighboringProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) && ProvinceTouchExtraAction.canRecruitSelectedUnitInProvince(neighboringProvinceID)) {
/*  182 */                           Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(neighboringProvinceID, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*  183 */                           b1++;
/*      */                         } 
/*      */                       } 
/*      */                       
/*  187 */                       for (b2 = b1; b2 < 5; b2++) {
/*  188 */                         Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*      */                       }
/*      */                       
/*  191 */                       Game.soundsManager.playRecruitArmy();
/*      */                     }
/*      */                   
/*      */                   }
/*  195 */                   else if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/*  196 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/*  197 */                     Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                   }
/*  199 */                   else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/*  200 */                     Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/*  201 */                     Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*      */                   
/*      */                   }
/*  204 */                   else if (Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey))) {
/*  205 */                     Game.soundsManager.playRecruitArmy();
/*      */                   }
/*      */                 
/*      */                 }
/*      */                 else {
/*      */                   
/*  207 */                   Game.soundsManager.playRecruitArmyCancel();
/*      */                   
/*  209 */                   if (param1Int4 == 1 && !Game.getCiv(Game.player.iCivID).cancelRecruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey))) {
/*  210 */                     Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */                     
/*  212 */                     if (Game.menuManager.getVisibleInGame_Armies()) {
/*  213 */                       Game.menuManager.setVisibleInGame_Armies(false);
/*      */                     }
/*      */                     
/*  216 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  217 */                     aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup.maybeOpenForProvince(InGame_ProvinceInfo.iProvinceID);
/*      */                   } 
/*      */                 } 
/*      */                 
/*  220 */                 ProvinceHover.provinceHoverBuild.build();
/*  221 */                 Game.menuManager.getInGame_RecruitSameType_UpdateLanguage();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*      */       }
/*  227 */       else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE) {
/*  228 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  231 */               if (Game.iActiveProvince >= 0) {
/*  232 */                 if (param1Int4 == 0) {
/*  233 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/*  234 */                     if (ProvinceTouchExtraAction.isNavalNewArmySelection()) {
/*  235 */                       if (NavalArmyManager.isCoastalOrSeaProvince(Game.iActiveProvince)) {
/*  236 */                         InGame_RecruitNavy_NewArmy.iProvinceID = Game.iActiveProvince;
/*  237 */                         Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                       } else {
/*  239 */                         Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
/*      */                       } 
/*      */                     } else {
/*  242 */                       InGame_RecruitArmy_NewArmy.iProvinceID = Game.iActiveProvince;
/*  243 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                     } 
/*      */                   }
/*      */                 
/*  238 */                 } else if (param1Int4 == 1) {
/*  239 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  242 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  247 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE) {
/*  248 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  251 */               if (Game.iActiveProvince >= 0) {
/*  252 */                 if (param1Int4 == 0) {
/*  253 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  254 */                     Game.menuManager.addToastInsufficient(Game.getProvince(Game.iActiveProvince).getProvinceName() + ": ", Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName(), Images.nuke);
/*      */                   }
/*  256 */                   else if (!DiplomacyManager.isAtWar(Game.player.iCivID, Game.getProvince(Game.iActiveProvince).getCivID())) {
/*  257 */                     Game.menuManager.addToast_Error(Game.lang.get("AtPeace"), Images.peace);
/*      */                   } else {
/*      */                     
/*  260 */                     if (aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager.lobbyData.gameStarted) {
/*  261 */                       aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_DropAtomicBomb.requestCommand(Game.player.iCivID, Game.iActiveProvince);
/*      */                     } else {
/*  263 */                       Game.dropAtomicBomb(Game.player.iCivID, Game.iActiveProvince);
/*      */                     }
/*      */                     
/*  262 */                     if (Game.getCiv(Game.player.iCivID).getNukes() <= 0) {
/*  263 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                     }
/*      */                   }
/*      */                 
/*  267 */                 } else if (param1Int4 == 1) {
/*  268 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  271 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  276 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
/*  277 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  280 */               if (Game.iActiveProvince >= 0) {
/*  281 */                 if (param1Int4 == 0) {
/*  282 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  283 */                     if (InGame_SellProvince.getSellProvince(Game.iActiveProvince)) {
/*  284 */                       Game.menuManager.addToastGold(Game.getProvince(Game.iActiveProvince).getProvinceName() + " -> " + Game.getProvince(Game.iActiveProvince).getProvinceName(), Images.provinces);
/*      */                     }
/*      */                   }
/*  287 */                   else if (Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  288 */                     Game.menuManager.addToast_Error(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName(), Images.council);
/*      */                   }
/*      */                 
/*  291 */                 } else if (param1Int4 == 1) {
/*  292 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  295 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  300 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE) {
/*  301 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  304 */               if (Game.iActiveProvince >= 0) {
/*  305 */                 if (param1Int4 == 0) {
/*  306 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  307 */                     Game.menuManager.addToast_Error(Game.lang.get("ThisProvinceCanNotBeColonized"), Images.populationGrowth);
/*      */                   }
/*  309 */                   else if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST) {
/*  310 */                     Game.menuManager.addToast_Error(Game.lang.get("InsufficientGold") + ": " + Game.lang.get("InsufficientGold"), Images.gold);
/*      */                   } else {
/*      */                     
/*  313 */                     ColonizationManager.establishSettlement_Gold(Game.player.iCivID, Game.iActiveProvince);
/*  314 */                     Game.menuManager.addToastGold(Game.lang.get("SettlementEstablished"), Images.populationGrowth);
/*      */                     
/*  316 */                     if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST) {
/*  317 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                     }
/*      */                   }
/*      */                 
/*  321 */                 } else if (param1Int4 == 1) {
/*  322 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  325 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  330 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WARS) {
/*  331 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  334 */               if (Game.iActiveProvince >= 0) {
/*  335 */                 if (param1Int4 == 0) {
/*  336 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  337 */                     if ((Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).diplomacy.isAtWar()) {
/*  338 */                       Game.menuManager.addToastBonus(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName() + ": ", CFG.getNumberWithSpaces("" + (Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).diplomacy.iWarsSize), Images.war, Game.getProvince(Game.iActiveProvince).getCivID());
/*      */                       
/*  340 */                       Game.clearActiveArmy();
/*  341 */                       Game.menuManager.showInGame_Battle_HideMenus();
/*      */                       
/*  343 */                       String str = (Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).diplomacy.lWars.get(Game.oR.nextInt((Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).diplomacy.lWars.size()));
/*      */                       
/*  345 */                       if (Game.menuManager.getVisibleInGame_War() && InGame_War.key == str) {
/*  346 */                         Game.menuManager.setVisibleInGame_War(false);
/*      */                       } else {
/*      */                         
/*  349 */                         InGame_War.key = str;
/*  350 */                         Game.menuManager.rebuildInGame_War();
/*      */                       } 
/*      */                     } else {
/*      */                       
/*  354 */                       Game.menuManager.addToastBonus(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName() + ": ", Game.lang.get("AtPeace"), Images.peace, Game.getProvince(Game.iActiveProvince).getCivID());
/*      */                     }
/*      */                   
/*      */                   }
/*  358 */                 } else if (param1Int4 == 1) {
/*  359 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */                 
/*  362 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  367 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE) {
/*  368 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  371 */               if (Game.iActiveProvince >= 0) {
/*  372 */                 if (param1Int4 == 0) {
/*  373 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  374 */                     InGame_RecruitMercenaries.confirm(Game.iActiveProvince);
/*  375 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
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
/*  387 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PEACE_VIEW) {
/*  388 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  391 */               if (Game.iActiveProvince >= 0) {
/*  392 */                 ProvinceTouchExtraAction.actionPeaceView(Game.iActiveProvince, false);
/*      */               }
/*      */             }
/*      */           };
/*      */       }
/*  397 */       else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RELEASE_VASSAL) {
/*  398 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  401 */               if (Game.iActiveProvince >= 0) {
/*  402 */                 ProvinceTouchExtraAction.actionReleaseVassal(Game.iActiveProvince, false);
/*      */                 
/*  404 */                 Game.menuManager.rebuildInGame_ReleaseAVassal_SavePos();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  409 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING) {
/*  410 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  413 */               if (Game.iActiveProvince >= 0) {
/*  414 */                 if (param1Int4 == 0) {
/*  415 */                   ProvinceTouchExtraAction.actionBuilding(Game.iActiveProvince);
/*      */                 }
/*  417 */                 else if (param1Int4 == 1) {
/*  418 */                   Game.getProvince(Game.iActiveProvince).cancelBuildingConstruction(Game.getProvince(Game.iActiveProvince).getCivID(), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY());
/*      */                 } 
/*      */                 
/*  421 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  426 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CONVERT_RELIGION) {
/*  427 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  430 */               if (Game.iActiveProvince >= 0) {
/*  431 */                 if (param1Int4 == 0 && 
/*  432 */                   Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID && 
/*  433 */                   Game.getProvince(Game.iActiveProvince).getReligion() != Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getReligionID())
/*      */                 {
/*      */                   
/*  436 */                   if (!Game.getProvince(Game.iActiveProvince).addReligionConversion()) {
/*  437 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.religionManager.getReligionConversionCost(Game.iActiveProvince), 100), Images.gold);
/*      */                   }
/*      */                 }
/*      */ 
/*      */                 
/*  442 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  447 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CORE) {
/*  448 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  451 */               if (Game.iActiveProvince >= 0) {
/*  452 */                 if (param1Int4 == 0 && 
/*  453 */                   Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID && 
/*  454 */                   !Game.getProvince(Game.iActiveProvince).haveACore(Game.player.iCivID) && (Game.getProvince(Game.iActiveProvince)).coreCreation == null)
/*      */                 {
/*      */                   
/*  457 */                   if (!Game.getProvince(Game.iActiveProvince).addCoreCreation()) {
/*  458 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getCoreCreationCost(Game.iActiveProvince), 100), Images.gold);
/*      */                   }
/*      */                 }
/*      */ 
/*      */                 
/*  463 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  468 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INVEST_IN_ECONOMY) {
/*  469 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  472 */               if (Game.iActiveProvince >= 0) {
/*  473 */                 if (param1Int4 == 0) {
/*  474 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/*  475 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  476 */                       for (byte b = 0; b < 5; b++) {
/*  477 */                         if (Game.canInvestInEconomy(Game.iActiveProvince)) {
/*  478 */                           Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/*  479 */                           Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(Game.iActiveProvince).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getProvince(Game.iActiveProvince).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY);
/*      */                           break;
/*      */                         } 
/*  482 */                         if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.iActiveProvince)) {
/*  483 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                         } else {
/*  485 */                           if (!Game.getProvince(Game.iActiveProvince).addInvestInProvince()) {
/*  486 */                             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(Game.iActiveProvince), 100), Images.gold);
/*      */                             
/*      */                             break;
/*      */                           } 
/*  490 */                           ProvinceDraw.addProvinceDot_Economy(Game.iActiveProvince);
/*      */                         }
/*      */                       
/*      */                       }
/*      */                     
/*      */                     }
/*  496 */                   } else if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  497 */                     for (byte b = 0; b < InGame_Court_InvestInEconomy.CLICK_X_TIMES; b++) {
/*  498 */                       if (Game.canInvestInEconomy(Game.iActiveProvince)) {
/*  499 */                         Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/*  500 */                         Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(Game.iActiveProvince).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getProvince(Game.iActiveProvince).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY);
/*      */                         break;
/*      */                       } 
/*  503 */                       if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.iActiveProvince)) {
/*  504 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                       } else {
/*  506 */                         if (!Game.getProvince(Game.iActiveProvince).addInvestInProvince()) {
/*  507 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(Game.iActiveProvince), 100), Images.gold);
/*      */                           
/*      */                           break;
/*      */                         } 
/*  511 */                         ProvinceDraw.addProvinceDot_Economy(Game.iActiveProvince);
/*      */                       }
/*      */                     
/*      */                     }
/*      */                   
/*      */                   } 
/*  517 */                 } else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  521 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  526 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE) {
/*  527 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  530 */               if (Game.iActiveProvince >= 0) {
/*  531 */                 if (param1Int4 == 0) {
/*  532 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID && 
/*  533 */                     InGame_ProvinceInfo.addDevelopInfrastructureCost(Game.iActiveProvince)) {
/*  534 */                     ProvinceDraw.addProvinceDot_Infrastructure(Game.iActiveProvince);
/*      */                   
/*      */                   }
/*      */                 }
/*  538 */                 else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  542 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  547 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY) {
/*  548 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  551 */               if (Game.iActiveProvince >= 0) {
/*  552 */                 if (param1Int4 == 0) {
/*  553 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/*  554 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  555 */                       for (byte b = 0; b < 5; b++) {
/*  556 */                         if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.iActiveProvince)) {
/*  557 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                           break;
/*      */                         } 
/*  560 */                         if (!Game.getProvince(Game.iActiveProvince).addIncreaseTaxEfficiencyInProvince()) {
/*  561 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(Game.iActiveProvince), 100), Images.gold);
/*      */                           
/*      */                           break;
/*      */                         } 
/*  565 */                         ProvinceDraw.addProvinceDot_TaxEfficiency(Game.iActiveProvince);
/*      */                       
/*      */                       }
/*      */                     
/*      */                     }
/*      */                   }
/*  571 */                   else if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  572 */                     for (byte b = 0; b < InGame_Court_IncreaseTaxEfficiency.CLICK_X_TIMES; b++) {
/*  573 */                       if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.iActiveProvince)) {
/*  574 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                         break;
/*      */                       } 
/*  577 */                       if (!Game.getProvince(Game.iActiveProvince).addIncreaseTaxEfficiencyInProvince()) {
/*  578 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(Game.iActiveProvince), 100), Images.gold);
/*      */                         
/*      */                         break;
/*      */                       } 
/*  582 */                       ProvinceDraw.addProvinceDot_TaxEfficiency(Game.iActiveProvince);
/*      */                     }
/*      */                   
/*      */                   }
/*      */                 
/*      */                 }
/*  588 */                 else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  592 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  597 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MOVE_CAPITAL) {
/*  598 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  601 */               if (Game.iActiveProvince >= 0) {
/*  602 */                 if (param1Int4 == 0) {
/*  603 */                   if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  604 */                     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 7 && Game.iActiveProvince == InGame_MoveCapital_PopUp.toProvinceID) {
/*  605 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     } else {
/*  607 */                       InGame_MoveCapital_PopUp.toProvinceID = Game.iActiveProvince;
/*  608 */                       Game.menuManager.rebuildInGame_MoveCapital_PopUp();
/*      */                     }
/*      */                   
/*      */                   }
/*  612 */                 } else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  616 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  621 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_MANPOWER) {
/*  622 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  625 */               if (Game.iActiveProvince >= 0) {
/*  626 */                 if (param1Int4 == 0) {
/*  627 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/*  628 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  629 */                       for (byte b = 0; b < 5; b++) {
/*  630 */                         if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.iActiveProvince)) {
/*  631 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                           break;
/*      */                         } 
/*  634 */                         if (!Game.getProvince(Game.iActiveProvince).addIncreaseManpowerInProvince()) {
/*  635 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(Game.iActiveProvince), 100), Images.gold);
/*      */                           
/*      */                           break;
/*      */                         } 
/*  639 */                         ProvinceDraw.addProvinceDot_Manpower(Game.iActiveProvince);
/*      */                       
/*      */                       }
/*      */                     
/*      */                     }
/*      */                   }
/*  645 */                   else if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  646 */                     for (byte b = 0; b < InGame_Court_IncreaseManpower.CLICK_X_TIMES; b++) {
/*  647 */                       if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.iActiveProvince)) {
/*  648 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(Game.iActiveProvince), 100), Images.legacy);
/*      */                         break;
/*      */                       } 
/*  651 */                       if (!Game.getProvince(Game.iActiveProvince).addIncreaseManpowerInProvince()) {
/*  652 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(Game.iActiveProvince), 100), Images.gold);
/*      */                         
/*      */                         break;
/*      */                       } 
/*  656 */                       ProvinceDraw.addProvinceDot_Manpower(Game.iActiveProvince);
/*      */                     }
/*      */                   
/*      */                   }
/*      */                 
/*      */                 }
/*  662 */                 else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  666 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  671 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_GROWTH_RATE) {
/*  672 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  675 */               if (Game.iActiveProvince >= 0) {
/*  676 */                 if (param1Int4 == 0) {
/*  677 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/*  678 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  679 */                       for (byte b = 0; b < 5; b++) {
/*  680 */                         if (!Game.getProvince(Game.iActiveProvince).addIncreaseGrowthRateInProvince()) {
/*  681 */                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(Game.iActiveProvince), 100), Images.gold);
/*      */                           
/*      */                           break;
/*      */                         } 
/*  685 */                         ProvinceDraw.addProvinceDot_GrowthRate(Game.iActiveProvince);
/*      */                       
/*      */                       }
/*      */                     
/*      */                     }
/*      */                   }
/*  691 */                   else if (Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  692 */                     for (byte b = 0; b < InGame_Court_IncreaseGrowthRate.CLICK_X_TIMES; b++) {
/*  693 */                       if (!Game.getProvince(Game.iActiveProvince).addIncreaseGrowthRateInProvince()) {
/*  694 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(Game.iActiveProvince), 100), Images.gold);
/*      */                         
/*      */                         break;
/*      */                       } 
/*  698 */                       ProvinceDraw.addProvinceDot_GrowthRate(Game.iActiveProvince);
/*      */                     
/*      */                     }
/*      */                   
/*      */                   }
/*      */                 
/*      */                 }
/*  705 */                 else if (param1Int4 == 1) {
/*      */                 
/*      */                 } 
/*      */                 
/*  709 */                 ProvinceHover.provinceHoverBuild.build();
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*  714 */       } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WONDERS) {
/*  715 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  718 */               if (Game.iActiveProvince >= 0 && 
/*  719 */                 (Game.getProvince(Game.iActiveProvince)).wonderID >= 0) {
/*  720 */                 if (Game.menuManager.getVisibleInGame_Wonder()) {
/*  721 */                   if (InGame_Wonder.iProvinceID != Game.iActiveProvince) {
/*  722 */                     InGame_Wonder.iProvinceID = Game.iActiveProvince;
/*  723 */                     Game.menuManager.rebuildInGame_Wonder();
/*  724 */                     InGame_Wonder.lTime = 0L;
/*      */                   } 
/*      */                 } else {
/*      */                   
/*  728 */                   InGame_Wonder.iProvinceID = Game.iActiveProvince;
/*  729 */                   Game.menuManager.rebuildInGame_Wonder();
/*      */                 } 
/*      */                 
/*  732 */                 if (Game.menuManager.getVisibleInGame_Court() || Game.menuManager.getVisibleInGame_Civ()) {
/*  733 */                   Game.menuManager.hideCourtCiv();
/*      */                 }
/*      */               }
/*      */             
/*      */             }
/*      */           };
/*      */       } else {
/*      */         
/*  741 */         actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */           {
/*      */             public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  744 */               if (Game.iActiveProvince >= 0) {
/*  745 */                 if (Game.menuManager.getColorPicker().getVisible() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  746 */                   ColorPicker.ACTIVE_CIV_ID = Game.getProvince(Game.iActiveProvince).getCivID();
/*  747 */                   Game.menuManager.getColorPicker().setActiveRGBColor(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getB());
/*      */                 } 
/*      */                 
/*  750 */                 if (Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/*  751 */                   Game.menuManager.hideInGameMenus();
/*      */                 }
/*  753 */                 else if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/*  754 */                   if (Game.iActiveProvince != Game.iOldActiveProvinceID) {
/*  755 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0 && Game.getProvince(Game.iActiveProvince).getCivID() != InGame_GoodsMarket.iActiveCivID) {
/*  756 */                       InGame_GoodsMarket.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*  757 */                       Game.menuManager.rebuildInGame_GoodsMarket();
/*  758 */                       InGame_GoodsMarket.lTime = 0L;
/*      */                     } 
/*      */                   } else {
/*      */                     
/*  762 */                     Game.menuManager.hideCourtCiv();
/*      */                     
/*  764 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  765 */                     aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup.maybeOpenForProvince(InGame_ProvinceInfo.iProvinceID);
/*  765 */                     Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */                     
/*  767 */                     if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/*  768 */                       Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */                     }
/*  770 */                     if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  771 */                       Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */                     }
/*  773 */                     if (Game.menuManager.getVisibleDeclareWar()) {
/*  774 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     }
/*  776 */                     if (Game.menuManager.getVisible_SpecialAlliance()) {
/*  777 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     }
/*  779 */                     if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/*  780 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     }
/*      */                     
/*  783 */                     if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/*  784 */                       Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */                     }
/*      */                     
/*  787 */                     if (Game.menuManager.getVisibleInGame_Nukes()) {
/*  788 */                       Game.menuManager.setVisibleInGame_Nukes(false);
/*      */                     }
/*      */                     
/*  791 */                     if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/*  792 */                       Game.menuManager.setVisibleInGame_GoodsMarket(false);
/*      */                     }
/*      */                   }
/*      */                 
/*  796 */                 } else if (Game.menuManager.getVisibleInGame_Civ() && !InGame_Civ.enabledByScaleOut) {
/*  797 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY) {
/*  798 */                     if (Game.iActiveProvince != Game.iOldActiveProvinceID) {
/*  799 */                       if (Game.getProvince(Game.iActiveProvince).getCivID() > 0 && InGame_Civ.iActiveCivID != 
/*  800 */                         Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  801 */                         Game.menuManager.rebuildInGame_Civ();
/*  802 */                         InGame_Civ.lTime = 0L;
/*      */                         
/*  804 */                         Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                       }
/*      */                     
/*      */                     } else {
/*      */                       
/*  809 */                       ProvinceTouchExtraAction.actionSetActiveProvinceID();
/*      */                     }
/*      */                   
/*  812 */                   } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS) {
/*  813 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() != Game.player.iCivID) {
/*  814 */                       int i = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */                       
/*  816 */                       if (DiplomacyManager.isAtWar(Game.player.iCivID, i)) {
/*  817 */                         Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */                       }
/*  819 */                       else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(i) || (Game.getCiv(i)).diplomacy.isRival(Game.player.iCivID)) {
/*  820 */                         Game.menuManager.addToastNegative("", Game.lang.get("WeAreRivals"), Images.rivals);
/*      */                       }
/*  822 */                       else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(i)) {
/*  823 */                         (Game.getCiv(Game.player.iCivID)).diplomacy.removeImproveRelations(i);
/*  824 */                         Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*  825 */                         ProvinceDraw.addDiplomacyLines(Game.getCiv(i).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                         
/*  827 */                         M_ImproveRelationsRemove.serializeCommand(Game.player.iCivID, i);
/*      */                       }
/*  829 */                       else if ((Game.getCiv(i)).diplomacy.getRelation(Game.player.iCivID) >= GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX) {
/*  830 */                         Game.menuManager.addToastNegative(Game.lang.get("MaximumOpinion") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX, 1), Images.relations);
/*      */                       } else {
/*  832 */                         (Game.getCiv(Game.player.iCivID)).diplomacy.addImproveRelations(Game.player.iCivID, i);
/*  833 */                         Game.menuManager.addToastPositive(Game.lang.get("ImprovingRelations") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*      */                         
/*  835 */                         ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                       } 
/*      */ 
/*      */                       
/*  839 */                       Game.menuManager.rebuildInGame_Right();
/*      */                       
/*  841 */                       Game.soundsManager.playSound(SoundsManager.DIPLOMACY_CLICK);
/*      */                     } else {
/*      */                       
/*  844 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */                       
/*  846 */                       InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/*  847 */                       Game.menuManager.rebuildInGame_Civ(true);
/*  848 */                       InGame_Civ.lTime = 0L;
/*      */                     }
/*      */                   
/*  851 */                   } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/*  852 */                     if (Game.getProvince(Game.iActiveProvince).getCivID() != Game.player.iCivID) {
/*  853 */                       int i = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */                       
/*  855 */                       if (DiplomacyManager.isAtWar(Game.player.iCivID, i)) {
/*  856 */                         Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */                       }
/*  858 */                       else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(i)) {
/*  859 */                         (Game.getCiv(Game.player.iCivID)).diplomacy.removeDamageRelations(i);
/*  860 */                         Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*  861 */                         ProvinceDraw.addDiplomacyLines(Game.getCiv(i).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                         
/*  863 */                         M_DamageRelationsRemove.serializeCommand(Game.player.iCivID, i);
/*      */                       }
/*  865 */                       else if ((Game.getCiv(i)).diplomacy.getRelation(Game.player.iCivID) <= GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/*  866 */                         Game.menuManager.addToastInsufficient(Game.lang.get("MaximumOpinion") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX, 1), Images.relations);
/*      */                       } else {
/*      */                         
/*  869 */                         (Game.getCiv(Game.player.iCivID)).diplomacy.addDamageRelations(Game.player.iCivID, i);
/*      */                         
/*  871 */                         ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/*  872 */                         Game.menuManager.addToastNegative(Game.lang.get("DamagingRelations") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*      */                       } 
/*      */ 
/*      */                       
/*  876 */                       Game.menuManager.rebuildInGame_Right();
/*      */                       
/*  878 */                       Game.soundsManager.playSound(SoundsManager.DIPLOMACY_CLICK);
/*      */                     } else {
/*      */                       
/*  881 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */                       
/*  883 */                       InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/*  884 */                       Game.menuManager.rebuildInGame_Civ(true);
/*  885 */                       InGame_Civ.lTime = 0L;
/*      */                     }
/*      */                   
/*      */                   } 
/*  889 */                 } else if (Game.menuManager.getVisibleInGame_Court() && InGame_Court.iActiveCivID != Game.player.iCivID && Game.getProvince(Game.iActiveProvince).getCivID() > 0 && InGame_Court.iActiveCivID != Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  890 */                   Game.menuManager.setVisibleInGame_Court(false);
/*      */                   
/*  892 */                   Game.menuManager.rebuildInGame_Civ();
/*      */                   
/*  894 */                   Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                 }
/*  896 */                 else if (!Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/*  897 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  898 */                   aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup.maybeOpenForProvince(InGame_ProvinceInfo.iProvinceID);
/*  899 */                   Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */                   
/*  900 */                   Game.menuManager.hideCourtCiv();
/*      */                   
/*  902 */                   if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/*  903 */                     Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */                   }
/*      */                   
/*  906 */                   if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  907 */                     Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */                   }
/*  909 */                   if (Game.menuManager.getVisibleDeclareWar()) {
/*  910 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   }
/*  912 */                   if (Game.menuManager.getVisible_SpecialAlliance()) {
/*  913 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   }
/*  915 */                   if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/*  916 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   }
/*      */                   
/*  919 */                   if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/*  920 */                     Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */                   }
/*      */                   
/*  923 */                   if (Game.menuManager.getVisibleInGame_Nukes()) {
/*  924 */                     Game.menuManager.setVisibleInGame_Nukes(false);
/*      */                   
/*      */                   }
/*      */                 }
/*  928 */                 else if (InGame_ProvinceInfo.iProvinceID != Game.iActiveProvince) {
/*  929 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  930 */                   aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup.maybeOpenForProvince(InGame_ProvinceInfo.iProvinceID);
/*      */                   
/*  931 */                   if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
/*  932 */                     InGame_ProvinceBonuses.iProvinceID = InGame_ProvinceInfo.iProvinceID;
/*  933 */                     Game.menuManager.rebuildInGame_ProvinceBonuses();
/*  934 */                     Game.menuManager.setVisibleInGame_ProvinceBonuses(true, true);
/*  935 */                     InGame_ProvinceBonuses.lTime = 0L;
/*      */                   } 
/*      */                   
/*  938 */                   if (Game.menuManager.getVisibleInGame_Buildings()) {
/*  939 */                     if (CFG.isDesktop() && Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  940 */                       InGame_BuildingsGroup.iProvinceID = Game.iActiveProvince;
/*  941 */                       Game.menuManager.rebuildInGame_Buildings(true);
/*      */                     } else {
/*      */                       
/*  944 */                       Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */                     } 
/*      */                   }
/*      */                   
/*  948 */                   Game.menuManager.hideCourtCiv();
/*      */                 } 
/*      */ 
/*      */                 
/*  952 */                 if (Game.menuManager.getVisibleInGame_Generals()) {
/*  953 */                   Game.menuManager.setVisibleInGame_Generals(false);
/*      */                 }
/*      */                 
/*  956 */                 if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/*  957 */                   Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*      */                 }
/*      */                 
/*  960 */                 if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  961 */                   Game.getProvince(Game.iActiveProvince).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  962 */                   InGame_CivBonuses.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */                   
/*  964 */                   Game.menuManager.rebuildInGame_CivBonuses();
/*  965 */                   Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                   
/*  967 */                   InGame_CivBonuses.lTime = 0L;
/*      */                 } 
/*      */ 
/*      */                 
/*  971 */                 if (Game.menuManager.getVisibleInGame_Wonder() && Game.iActiveProvince != InGame_Wonder.iProvinceID) {
/*  972 */                   if ((Game.getProvince(Game.iActiveProvince)).wonderID >= 0) {
/*  973 */                     InGame_Wonder.iProvinceID = Game.iActiveProvince;
/*  974 */                     Game.menuManager.rebuildInGame_Wonder();
/*  975 */                     InGame_Wonder.lTime = 0L;
/*      */                   } else {
/*      */                     
/*  978 */                     Game.menuManager.setVisibleInGame_Wonder(false);
/*      */                   } 
/*      */                 }
/*      */                 
/*  982 */                 if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/*  983 */                   Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*      */                 }
/*  985 */                 if (Game.menuManager.getVisibleInGame_ReorganizeUnits()) {
/*  986 */                   Game.menuManager.setVisibleInGame_ReorganizeUnits(false);
/*      */                 }
/*  988 */                 if (Game.menuManager.getVisibleInGame_DisbandArmy()) {
/*  989 */                   Game.menuManager.setVisibleInGame_DisbandUnits(false);
/*      */                 }
/*  991 */                 if (Game.menuManager.getVisibleInGame_Battle()) {
/*  992 */                   Game.menuManager.setVisibleInGame_Battle(false);
/*      */                 }
/*  994 */                 if (Game.menuManager.getVisibleInGame_Siege()) {
/*  995 */                   Game.menuManager.setVisibleInGame_Siege(false);
/*      */                 }
/*  997 */                 if (Game.menuManager.getVisibleInGame_War()) {
/*  998 */                   Game.menuManager.setVisibleInGame_War(false);
/*      */                 }
/* 1000 */                 if (Game.menuManager.getVisibleInGame_RecruitArmy()) {
/* 1001 */                   Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */                 }
/* 1003 */                 if (Game.menuManager.getVisibleInGame_Armies()) {
/* 1004 */                   Game.menuManager.setVisibleInGame_Armies(false);
/*      */                 }
/* 1006 */                 if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/* 1007 */                   Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */                 }
/* 1009 */                 if (Game.menuManager.getVisibleDeclareWar()) {
/* 1010 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 }
/* 1012 */                 if (Game.menuManager.getVisible_SpecialAlliance()) {
/* 1013 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 }
/* 1015 */                 if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/* 1016 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 }
/* 1018 */                 if (Game.menuManager.getVisibleInGame_Nukes()) {
/* 1019 */                   Game.menuManager.setVisibleInGame_Nukes(false);
/*      */                 }
/* 1021 */                 if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 1022 */                   Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */                 }
/* 1024 */                 if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/* 1025 */                   Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */                 }
/*      */                 
/* 1028 */                 Game.clearActiveArmy();
/*      */               } 
/*      */             }
/*      */           };
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/* 1036 */     if (Game.menuManager.getInNewGame()) {
/* 1037 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1040 */             if (Game.iActiveProvince >= 0 && 
/* 1041 */               Game.getProvince(Game.iActiveProvince).getCivID() > 0 && Game.player.iCivID != 
/* 1042 */               Game.getProvince(Game.iActiveProvince).getCivID()) {
/* 1043 */               Game.player.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */               
/* 1045 */               Game.menuManager.rebuildNewGameCiv();
/*      */             } 
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1053 */     if (Game.menuManager.getInMultiLobby()) {
/* 1054 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1057 */             if (Game.iActiveProvince >= 0 && 
/* 1058 */               Game.getProvince(Game.iActiveProvince).getCivID() > 0 && Game.player.iCivID != 
/* 1059 */               Game.getProvince(Game.iActiveProvince).getCivID()) {
/* 1060 */               int i = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */               
/* 1062 */               for (byte b = 0; b < M_Players.players.size(); b++) {
/* 1063 */                 if (((M_Players.PlayerCiv)M_Players.players.get(b)).civID == i) {
/*      */                   return;
/*      */                 }
/*      */               } 
/*      */               
/* 1068 */               Game.player.iCivID = i;
/*      */               
/* 1070 */               if (SteamMultiManager.isHost()) {
/* 1071 */                 M_Players.updateHostCiv();
/*      */               } else {
/*      */                 
/* 1074 */                 M_Players.updateCivToHost();
/*      */               } 
/*      */               
/* 1077 */               Game.menuManager.rebuildMultiLobby();
/* 1078 */               Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */             } 
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1086 */     if (Game.menuManager.getInMapEditorGrowthRate()) {
/* 1087 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1090 */             if (Game.iActiveProvince >= 0 && 
/* 1091 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1092 */               EditorMapGrowthRate.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1099 */     if (Game.menuManager.getInMapEditorEconomy()) {
/* 1100 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1103 */             if (Game.iActiveProvince >= 0 && 
/* 1104 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1105 */               EditorMapEconomy.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1112 */     if (Game.menuManager.getInMapEditorTerrain()) {
/* 1113 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1116 */             if (Game.iActiveProvince >= 0 && 
/* 1117 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1118 */               EditorMapTerrainType.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1125 */     if (Game.menuManager.getInScenarioEditorTechnologiesCivs()) {
/* 1126 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1129 */             if (Game.iActiveProvince >= 0 && 
/* 1130 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1131 */               (Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID())).scenarioEditorData.TechnologyID = ScenarioTechnologyCivs.iActiveTechnology;
/* 1132 */               ProvinceDrawDetails.updateDrawProvinceDetails_Technology();
/*      */             } 
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1139 */     if (Game.menuManager.getInScenarioEditorArmies()) {
/* 1140 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1143 */             if (Game.iActiveProvince >= 0 && 
/* 1144 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1145 */               Game.menuManager.rebuildInGame_ScenarioEditorArmies();
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1152 */     if (Game.menuManager.getInScenarioEditorGovernment()) {
/* 1153 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1156 */             if (Game.iActiveProvince >= 0 && 
/* 1157 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1158 */               Game.menuManager.rebuildInGame_ScenarioEditorGovernment();
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1165 */     if (Game.menuManager.getInScenarioEditorRelations()) {
/* 1166 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1169 */             if (Game.iActiveProvince >= 0 && 
/* 1170 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1171 */               ScenarioRelationsList.activeCivID2 = Game.getProvince(Game.iActiveProvince).getCivID();
/* 1172 */               Game.menuManager.rebuildInGame_ScenarioEditorRelations();
/*      */             } 
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1179 */     if (Game.menuManager.getInMapEditorResource()) {
/* 1180 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1183 */             if (Game.iActiveProvince >= 0 && 
/* 1184 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1185 */               EditorMapResources.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1192 */     if (Game.menuManager.getInMapEditorContinents()) {
/* 1193 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1196 */             if (Game.iActiveProvince >= 0 && 
/* 1197 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1198 */               EditorMapContinents.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1205 */     if (Game.menuManager.getInEditorSelectProvinces()) {
/* 1206 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1209 */             if (Game.iActiveProvince >= 0 && 
/* 1210 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1211 */               if (CFG.selectMode) {
/* 1212 */                 EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */               } else {
/* 1214 */                 EditorSelectProvinces.removeSelectedProvince(Game.iActiveProvince);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1222 */     if (Game.menuManager.getInScenarioCores()) {
/* 1223 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1226 */             if (Game.iActiveProvince >= 0) {
/* 1227 */               if (!Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1228 */                 if (CFG.brushTool) {
/* 1229 */                   if (CFG.selectMode) {
/* 1230 */                     EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                   } else {
/* 1232 */                     EditorSelectProvinces.removeSelectedProvince(Game.iActiveProvince);
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 1236 */                   EditorSelectProvinces.selectedProvinces.clear();
/* 1237 */                   EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                 } 
/*      */               }
/*      */               
/* 1241 */               Game.menuManager.rebuildScenarioCoresList_InProvince();
/*      */             } 
/*      */           }
/*      */         };
/*      */       return;
/*      */     } 
/* 1247 */     if (Game.menuManager.getInScenarioReligion()) {
/* 1248 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1251 */             if (Game.iActiveProvince >= 0 && 
/* 1252 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1253 */               if (CFG.brushTool) {
/* 1254 */                 if (CFG.selectMode) {
/* 1255 */                   EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                 } else {
/* 1257 */                   EditorSelectProvinces.removeSelectedProvince(Game.iActiveProvince);
/*      */                 } 
/*      */               } else {
/*      */                 
/* 1261 */                 EditorSelectProvinces.selectedProvinces.clear();
/* 1262 */                 EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1272 */     if (Game.menuManager.getInScenarioEditorBuildings()) {
/* 1273 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1276 */             if (Game.iActiveProvince >= 0) {
/* 1277 */               if (!Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 1278 */                 Game.menuManager.rebuildInGame_ScenarioEditorBuildings();
/*      */               }
/*      */               
/* 1281 */               if (!Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1282 */                 if (CFG.brushTool) {
/* 1283 */                   if (CFG.selectMode) {
/* 1284 */                     EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                   } else {
/* 1286 */                     EditorSelectProvinces.removeSelectedProvince(Game.iActiveProvince);
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 1290 */                   EditorSelectProvinces.selectedProvinces.clear();
/* 1291 */                   EditorSelectProvinces.addSelectedProvince(Game.iActiveProvince);
/*      */                 } 
/*      */               }
/*      */             } 
/*      */           }
/*      */         };
/*      */       return;
/*      */     } 
/* 1299 */     if (Game.menuManager.getInEditorFormableCiv()) {
/* 1300 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1303 */             if (Game.iActiveProvince >= 0 && 
/* 1304 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1305 */               if (CFG.selectMode) {
/* 1306 */                 FormableCivManager.activeFormableCiv.addProvince(Game.iActiveProvince);
/*      */               } else {
/* 1308 */                 FormableCivManager.activeFormableCiv.removeProvince(Game.iActiveProvince);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1316 */     if (Game.menuManager.getInMapEditorGeoRegions()) {
/* 1317 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1320 */             if (Game.iActiveProvince >= 0 && 
/* 1321 */               !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 1322 */               EditorMapGeoRegions.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1329 */     if (Game.menuManager.getInMapEditorOptimizationRegions()) {
/* 1330 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1333 */             if (Game.iActiveProvince >= 0) {
/* 1334 */               EditorMapOptimizationRegions.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1341 */     if (Game.menuManager.getInScenarioWasteland()) {
/* 1342 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1345 */             if (Game.iActiveProvince >= 0) {
/* 1346 */               ScenarioWasteland.actionUpdateData(true);
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1353 */     if (Game.menuManager.getInScenarioAssign()) {
/* 1354 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1357 */             if (Game.iActiveProvince >= 0) {
/* 1358 */               if (AA_KeyManager.CTRL_HOLD) {
/* 1359 */                 CFG.iCreateScenario_AssignProvinces_Civ = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */               } else {
/*      */                 
/* 1362 */                 ScenarioAssign.actionUpdateData(true);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */       return;
/*      */     } 
/* 1369 */     if (Game.menuManager.getInScenarioAssignInGame()) {
/* 1370 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1373 */             if (Game.iActiveProvince >= 0) {
/* 1374 */               if (AA_KeyManager.CTRL_HOLD) {
/* 1375 */                 CFG.iCreateScenario_AssignProvinces_Civ = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */               } else {
/*      */                 
/* 1378 */                 ScenarioAssign_InGame.actionUpdateData();
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/* 1386 */     if (Game.menuManager.getInScenarioCivilizations()) {
/* 1387 */       actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
/*      */         {
/*      */           public void extraAction(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/* 1390 */             ScenarioCivilizations.actionUpdateData();
/*      */           }
/*      */         };
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1397 */     actionUp_SetActiveProvinceID_ExtraAction = new ExtraAction()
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
/* 1410 */     InGame_ProvinceArmy.iActiveID = 0;
/* 1411 */     InGame_ProvinceArmy.iCivFlagID = 0;
/* 1412 */     InGame_ProvinceArmy.iProvinceID = 0;
/*      */     
/* 1414 */     if (Game.menuManager.getInGame()) {
/* 1415 */       if (Game.activeArmySize > 0) {
/* 1416 */         InGame_ProvinceArmy.sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(0)).key;
/*      */         
/* 1418 */         Game.menuManager.rebuildInGame_ProvinceArmy();
/* 1419 */         Game.soundsManager.playSelectedArmy();
/*      */         
/* 1421 */         Game.menuManager.rebuildInGame_ProvinceArmy_HideMenus();
/*      */       } else {
/*      */         
/* 1424 */         Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void actionBuilding(int paramInt) {
/*      */     try {
/* 1431 */       if (Game.getProvince(paramInt).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(paramInt).getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 1432 */         if (Game.getProvince(paramInt).getUsedBuildingsSlots() >= (Game.getProvince(paramInt)).iBuildingsLimit) {
/* 1433 */           ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 1434 */           ArrayList<MenuElement_HoverElement_Type> arrayList1 = new ArrayList();
/*      */           
/* 1436 */           arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": "));
/* 1437 */           arrayList1.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(paramInt).getUsedBuildingsSlots() + " / " + Game.getProvince(paramInt).getUsedBuildingsSlots(), Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1438 */           arrayList1.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 1439 */           arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 1440 */           arrayList1.clear();
/*      */           
/* 1442 */           arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD));
/* 1443 */           arrayList1.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 1444 */           arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 1445 */           arrayList1.clear();
/*      */           
/* 1447 */           Game.menuManager.addToast(new Toast(arrayList, 0, 6000));
/*      */         }
/* 1449 */         else if (Game.getProvince(paramInt).isOccupied()) {
/* 1450 */           Game.menuManager.addToast_Error(Game.lang.get("OccupiedProvince"), Images.war);
/*      */         }
/* 1452 */         else if (Game.getProvince(paramInt).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 1453 */           Game.menuManager.addToastGold(Game.lang.get("BuildingConstructed"), Images.build);
/*      */         }
/* 1455 */         else if (Game.getProvince(paramInt).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 1456 */           Game.menuManager.addToastGold(Game.lang.get("UnderConstruction"), Images.build);
/*      */         }
/* 1458 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired && Game.getProvince(paramInt).getLevelOfPort() < 0) {
/* 1459 */           Game.menuManager.addToastGold(Game.lang.get("NoAccessToTheSea"), Images.ship);
/*      */         }
/* 1461 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredGovernmentID != Game.getCiv(Game.getProvince(paramInt).getCivID()).getIdeologyID()) {
/* 1462 */           Game.menuManager.addToastGold(Game.lang.get("Government") + ": " + Game.lang.get("Government"), Images.government);
/*      */         }
/* 1464 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredReligionID != Game.getCiv(Game.getProvince(paramInt).getCivID()).getReligionID()) {
/* 1465 */           Game.menuManager.addToastGold(Game.lang.get("Religion") + ": " + Game.lang.get("Religion"), Images.religion);
/*      */         }
/* 1467 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(paramInt).getResourceID()) {
/* 1468 */           ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 1469 */           ArrayList<MenuElement_HoverElement_Type> arrayList1 = new ArrayList();
/*      */           
/* 1471 */           arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredResource") + ": "));
/* 1472 */           arrayList1.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceName(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource), Colors.HOVER_GOLD));
/* 1473 */           arrayList1.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 1474 */           arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 1475 */           arrayList1.clear();
/*      */           
/* 1477 */           Game.menuManager.addToast(new Toast(arrayList, 0, 6000));
/*      */         
/*      */         }
/* 1480 */         else if (!Game.getProvince(paramInt).addBuildingConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 1481 */           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getBuildingConstructionCost(Game.player.iCivID, paramInt, InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY()), 100), Images.gold);
/*      */         }
/*      */       
/*      */       }
/* 1485 */     } catch (Exception exception) {
/* 1486 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void actionPeaceView(int paramInt, boolean paramBoolean) {
/* 1491 */     if ((Game.getProvince(paramInt)).peaceTreatyIsToTake) {
/* 1492 */       if (paramBoolean) {
/* 1493 */         if (!Game.player.peaceTreaty.isProvinceTaken(paramInt)) {
/* 1494 */           Game.player.peaceTreaty.takeProvince(paramInt);
/*      */         
/*      */         }
/*      */       }
/* 1498 */       else if (CFG.brushTool) {
/* 1499 */         if (InGame_Peace.brushModeDemand) {
/* 1500 */           if (!Game.player.peaceTreaty.isProvinceTaken(paramInt)) {
/* 1501 */             Game.player.peaceTreaty.takeProvince(paramInt);
/*      */           
/*      */           }
/*      */         }
/* 1505 */         else if (Game.player.peaceTreaty.isProvinceTaken(paramInt)) {
/* 1506 */           Game.player.peaceTreaty.takeProvince(paramInt);
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/* 1511 */         Game.player.peaceTreaty.takeProvince(paramInt);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static void actionReleaseVassal(int paramInt, boolean paramBoolean) {
/* 1518 */     if (Game.getProvince(paramInt).getCivID() == Game.player.iCivID) {
/* 1519 */       if (!paramBoolean && InGame_ReleaseAVassal.releaseVassalData.lProvinces.contains(Integer.valueOf(paramInt))) {
/* 1520 */         InGame_ReleaseAVassal.removeProvince(paramInt);
/* 1521 */         (Game.getProvince(paramInt)).peaceTreatyIsTaken = false;
/*      */       } else {
/*      */         
/* 1524 */         InGame_ReleaseAVassal.addProvince(paramInt);
/* 1525 */         (Game.getProvince(paramInt)).peaceTreatyIsTaken = true;
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static void actionSetActiveProvinceID() {
/* 1531 */     int i = Game.iActiveProvince;
/*      */     
/* 1533 */     Game.menuManager.hideCourtCiv();
/*      */     
/* 1535 */     Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */     
/* 1537 */     if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/* 1538 */       Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */     }
/*      */     
/* 1541 */     if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 1542 */       Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */     }
/* 1544 */     if (Game.menuManager.getVisibleDeclareWar()) {
/* 1545 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */     }
/* 1547 */     if (Game.menuManager.getVisible_SpecialAlliance()) {
/* 1548 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */     }
/* 1550 */     if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/* 1551 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */     }
/*      */     
/* 1554 */     if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/* 1555 */       Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */     }
/*      */     
/* 1558 */     if (Game.menuManager.getVisibleInGame_Nukes()) {
/* 1559 */       Game.menuManager.setVisibleInGame_Nukes(false);
/*      */     }
/*      */     
/* 1562 */     if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/* 1563 */       Game.menuManager.setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 1566 */     Game.setActiveProvinceID(i);
/*      */     
/* 1568 */     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/* 1569 */     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 1570 */     aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup.maybeOpenForProvince(InGame_ProvinceInfo.iProvinceID);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceTouchExtraAction.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */
