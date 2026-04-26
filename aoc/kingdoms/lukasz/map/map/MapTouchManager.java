/*      */ package aoc.kingdoms.lukasz.map.map;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Touch;
/*      */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceSiege;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapContinents;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssign;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland.ScenarioWasteland;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class MapTouchManager
/*      */ {
/*      */   public int iStartMovePosX;
/*      */   public int iStartMovePosY;
/*      */   protected static boolean reverseDirectionX = true;
/*      */   protected static boolean reverseDirectionY = true;
/*   38 */   public int actionDownPosX = 0;
/*   39 */   public int actionDownPosY = 0;
/*      */   
/*      */   public boolean updateStartMovePosX;
/*      */   
/*      */   public boolean updateStartMovePosY;
/*   44 */   private long lActionDownTime = 0L;
/*      */   public boolean disableMovingMap = false;
/*      */   public boolean enableSelectMode;
/*      */   public boolean selectMode;
/*      */   public int iSelectBoxX;
/*      */   public int iSelectBoxY;
/*      */   
/*      */   public MapTouchManager() {
/*   52 */     this.enableSelectMode = true;
/*      */     
/*   54 */     this.selectMode = false;
/*      */     buildReversePos();
/*      */   }
/*      */   public int iSelectBoxWidth;
/*      */   public int iSelectBoxHeight;
/*      */   public ReverseDirection mapMoveDirectionX;
/*      */   public ReverseDirection mapMoveDirectionY;
/*      */   public ReverseDirection2 mapMoveDirectionX2;
/*      */   public ReverseDirection2 mapMoveDirectionY2;
/*      */   
/*      */   public final void drawSelectMode(SpriteBatch oSB) {
/*   65 */     if (this.selectMode) {
/*      */       try {
/*   67 */         int nX = this.iSelectBoxX;
/*      */         
/*   69 */         if (this.iSelectBoxWidth == 0) {
/*   70 */           this.iSelectBoxWidth = 1;
/*   71 */         } else if (this.iSelectBoxWidth < 0) {
/*   72 */           nX += this.iSelectBoxWidth;
/*      */         } 
/*      */         
/*   75 */         int nY = this.iSelectBoxY;
/*      */         
/*   77 */         if (this.iSelectBoxHeight == 0) {
/*   78 */           this.iSelectBoxHeight = 1;
/*   79 */         } else if (this.iSelectBoxHeight < 0) {
/*   80 */           nY += this.iSelectBoxHeight;
/*      */         } 
/*      */         
/*   83 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.075F));
/*   84 */         Images.pix.draw(oSB, nX, nY, Math.abs(this.iSelectBoxWidth), Math.abs(this.iSelectBoxHeight));
/*      */         
/*   86 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.275F));
/*   87 */         Renderer.drawBox2(oSB, nX, nY, Math.abs(this.iSelectBoxWidth), Math.abs(this.iSelectBoxHeight), 1.0F);
/*   88 */         oSB.setColor(Color.WHITE);
/*   89 */       } catch (Exception ex) {
/*   90 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void actionDown(int nPosX, int nPosY, int nPointer, int button) {
/*      */     try {
/*   99 */       setActionDownPosXY(nPosX, nPosY);
/*      */       
/*  101 */       if (this.enableSelectMode && button == Game.settingsManager.MAP_SELECT_ARMY_BUTTON) {
/*  102 */         this.iSelectBoxX = nPosX;
/*  103 */         this.iSelectBoxY = nPosY;
/*      */         
/*  105 */         this.iSelectBoxWidth = 1;
/*  106 */         this.iSelectBoxHeight = 1;
/*      */         
/*  108 */         this.selectMode = true;
/*  109 */         Game.setCursorDrag();
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  114 */       this.selectMode = false;
/*      */ 
/*      */       
/*  117 */       if (Game.mapScroll.getScrollingTheMap()) {
/*  118 */         Game.mapScroll.stopScrollingTheMap();
/*      */       }
/*      */       
/*      */       try {
/*  122 */         ProvinceTouchExtraAction.actionDown_ExtraAction.extraAction(nPosX, nPosY, nPointer, button);
/*  123 */       } catch (Exception ex) {
/*  124 */         CFG.exceptionStack(ex);
/*      */       } 
/*  126 */     } catch (Exception ex) {
/*  127 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void actionMove(int nPosX, int nPosY, int nPointer) {
/*      */     try {
/*  135 */       if (CFG.brushTool && Touch.buttonTouch == 0) {
/*  136 */         this.actionDownPosX = nPosX;
/*  137 */         this.actionDownPosY = nPosY;
/*  138 */         Game.gameActiveProvince.actionUp_setActiveProvinceID(nPosX, nPosY, nPointer, 0);
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  143 */       if (this.selectMode) {
/*  144 */         this.iSelectBoxWidth = nPosX - this.iSelectBoxX;
/*  145 */         this.iSelectBoxHeight = nPosY - this.iSelectBoxY;
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  150 */       actionMoveMap(nPosX, nPosY, nPointer);
/*      */     }
/*  152 */     catch (Exception ex) {
/*  153 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected final void actionMoveMap(int nPosX, int nPosY, int nPointer) {
/*      */     try {
/*  159 */       if (!Game.mapTouchManager.disableMovingMap) {
/*  160 */         if (this.updateStartMovePosX || this.updateStartMovePosY) {
/*  161 */           updateStartMovePosXY(nPosX, nPosY);
/*  162 */           this.updateStartMovePosX = false;
/*  163 */           this.updateStartMovePosY = false;
/*      */         } 
/*      */         
/*  166 */         Game.mapCoords.setNewPosX(this.mapMoveDirectionX2.getNewPos(this.iStartMovePosX, (int)(nPosX / Game.mapScale.getCurrentScale())));
/*  167 */         Game.mapCoords.setNewPosY(this.mapMoveDirectionY2.getNewPos(this.iStartMovePosY, (int)(nPosY / Game.mapScale.getCurrentScale())));
/*      */       } else {
/*      */         
/*      */         try {
/*  171 */           ProvinceTouchExtraAction.actionMove_ExtraAction.extraAction(nPosX, nPosY, nPointer, 0);
/*  172 */         } catch (Exception ex) {
/*  173 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*  176 */     } catch (Exception ex) {
/*  177 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void actionMove(int nPosX, int nPosY, int nPosX2, int nPosY2) {
/*      */     try {
/*  185 */       if (!Game.mapCoords.disableMovingMap && Game.mapScale.getEnableScaling()) {
/*  186 */         if (Game.mapScale.getStartScalePosY() <= 0) {
/*  187 */           Game.mapScale.startScaleTheMap(nPosX, nPosX2, nPosY, nPosY2);
/*      */         } else {
/*  189 */           Game.mapScale.scaleTheMap(nPosX, nPosX2, nPosY, nPosY2);
/*      */         } 
/*      */       }
/*  192 */     } catch (Exception ex) {
/*  193 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void actionUp(int nPosX, int nPosY, int nPointer, int button) {
/*      */     try {
/*  201 */       if (Game.mapScale.getEnableScaling() && (button == Game.settingsManager.MAP_MOVE || button == 1)) {
/*  202 */         Game.mapScale.resetScaleOfMap(CFG.currentTimeMillis);
/*      */       }
/*      */       
/*  205 */       if (this.selectMode && (button == Game.settingsManager.MAP_SELECT_ARMY_BUTTON || !CFG.isDesktop())) {
/*      */         
/*  207 */         this.selectMode = false;
/*  208 */         Game.setCursorDefault();
/*      */ 
/*      */         
/*  211 */         actionUpSelectMode(nPosX, nPosY);
/*      */ 
/*      */ 
/*      */         
/*      */         return;
/*      */       } 
/*      */ 
/*      */       
/*  219 */       if (Game.menuManager.getInGame() && !Game.chooseProvinceMode)
/*      */       {
/*  221 */         if (Math.abs(nPosX - this.actionDownPosX) < CFG.PADDING / 2) {
/*  222 */           if (button == 1) {
/*  223 */             if (Game.activeArmySize > 0) {
/*      */               
/*  225 */               Game.gameActiveProvince.setProvinceID_PPM(nPosX, nPosY);
/*      */               return;
/*      */             } 
/*  228 */             if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_RECRUIT_ARMY && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_BUILDING && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_SELL_PROVINCES && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_WARS && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_PEACE_VIEW) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  238 */               if (Game.iHoveredProvinceID >= 0) {
/*  239 */                 Game.setActiveProvinceID(Game.iHoveredProvinceID);
/*  240 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */               } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  250 */               if (Game.menuManager.getVisibleInGame_Civ()) {
/*  251 */                 if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == InGame_Civ.iActiveCivID) {
/*  252 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*      */                   
/*  254 */                   Game.gameActiveProvince.resetLastActiveProvince();
/*  255 */                   Game.setActiveProvinceID(-1);
/*      */                 } else {
/*      */                   
/*  258 */                   Game.menuManager.rebuildInGame_Civ();
/*  259 */                   InGame_Civ.lTime = 0L;
/*      */                   
/*  261 */                   Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                   
/*  263 */                   if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  264 */                     InGame_Civ.iActiveCivID != 0 && InGame_CivBonuses.iCivID != InGame_Civ.iActiveCivID) {
/*  265 */                     InGame_CivBonuses.iCivID = InGame_Civ.iActiveCivID;
/*      */                     
/*  267 */                     Game.menuManager.rebuildInGame_CivBonuses();
/*  268 */                     Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                     
/*  270 */                     InGame_CivBonuses.lTime = 0L;
/*      */                   }
/*      */                 
/*      */                 } 
/*      */               } else {
/*      */                 
/*  276 */                 Game.menuManager.rebuildInGame_Civ();
/*      */                 
/*  278 */                 Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                 
/*  280 */                 if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  281 */                   InGame_Civ.iActiveCivID != 0 && InGame_CivBonuses.iCivID != InGame_Civ.iActiveCivID) {
/*  282 */                   InGame_CivBonuses.iCivID = InGame_Civ.iActiveCivID;
/*      */                   
/*  284 */                   Game.menuManager.rebuildInGame_CivBonuses();
/*  285 */                   Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                   
/*  287 */                   InGame_CivBonuses.lTime = 0L;
/*      */                 } 
/*      */               } 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               return;
/*      */             } 
/*  296 */           } else if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_RECRUIT_ARMY && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_SELL_PROVINCES && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INVEST_IN_ECONOMY && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_MANPOWER && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_MOVE_CAPITAL && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_GROWTH_RATE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_BUILDING && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_CONVERT_RELIGION && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_CORE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_PEACE_VIEW) {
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
/*  313 */             if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE && Renderer.drawArmyInProvince) {
/*  314 */               if (CFG.isDesktop()) {
/*  315 */                 if (Game.hoveredBattle.iProvinceID >= 0) {
/*  316 */                   int tBattleID = Game.battleManager.getBattleID(Game.hoveredBattle.iProvinceID, Game.hoveredBattle.key);
/*      */                   
/*  318 */                   if (Touch.isMouseOverBattle(nPosX, nPosY, tBattleID)) {
/*  319 */                     InGame_Battle.iProvinceID = Game.hoveredBattle.iProvinceID;
/*  320 */                     InGame_Battle.key = Game.hoveredBattle.key;
/*      */                     
/*  322 */                     if (Game.menuManager.getVisibleInGame_Siege()) {
/*  323 */                       Game.menuManager.setVisibleInGame_Siege(false);
/*      */                     }
/*  325 */                     if (Game.menuManager.getVisibleInGame_War()) {
/*  326 */                       Game.menuManager.setVisibleInGame_War(false);
/*      */                     }
/*      */                     
/*  329 */                     Game.menuManager.showInGame_Battle_HideMenus();
/*  330 */                     Game.menuManager.rebuildInGame_Battle();
/*      */                     
/*  332 */                     Game.gameActiveProvince.resetLastActiveProvince();
/*  333 */                     Game.setActiveProvinceID(-1);
/*      */                     
/*  335 */                     Game.clearActiveArmy();
/*      */                     
/*      */                     return;
/*      */                   } 
/*  339 */                 } else if (Game.hoveredSiegeID >= 0) {
/*  340 */                   if (Touch.isMouseOverSiege(nPosX, nPosY, Game.hoveredSiegeID)) {
/*  341 */                     if (Game.menuManager.getVisibleInGame_Siege() && InGame_ProvinceSiege.iProvinceID == Game.hoveredSiegeID) {
/*  342 */                       Game.menuManager.setVisibleInGame_Siege(false);
/*      */                     } else {
/*      */                       
/*  345 */                       InGame_ProvinceSiege.iProvinceID = Game.hoveredSiegeID;
/*      */                       
/*  347 */                       if (Game.menuManager.getVisibleInGame_Battle()) {
/*  348 */                         Game.menuManager.setVisibleInGame_Battle(false);
/*      */                       }
/*  350 */                       if (Game.menuManager.getVisibleInGame_War()) {
/*  351 */                         Game.menuManager.setVisibleInGame_War(false);
/*      */                       }
/*      */                       
/*  354 */                       Game.menuManager.showInGame_Battle_HideMenus();
/*  355 */                       Game.menuManager.rebuildInGame_Siege();
/*      */                       
/*  357 */                       Game.soundsManager.playSound(SoundsManager.SIEGE);
/*      */                       
/*  359 */                       Game.gameActiveProvince.resetLastActiveProvince();
/*  360 */                       Game.setActiveProvinceID(-1);
/*      */                       
/*  362 */                       Game.clearActiveArmy();
/*      */                     } 
/*      */ 
/*      */                     
/*      */                     return;
/*      */                   } 
/*  368 */                 } else if (Game.hoveredArmy.iProvinceID >= 0) {
/*  369 */                   if (Touch.isMouseOverArmy(nPosX, nPosY, Game.hoveredArmy.iProvinceID, Game.hoveredArmy.iArmyID)) {
/*  370 */                     boolean selectAllArmiesOfCivInProvince = false;
/*      */                     
/*  372 */                     if (Game.activeArmy.size() == 1 && Game.getProvince(Game.hoveredArmy.iProvinceID).getArmySize() > 1)
/*      */                     {
/*  374 */                       if (((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals((Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).key)) {
/*  375 */                         selectAllArmiesOfCivInProvince = true;
/*      */                       }
/*      */                     }
/*      */                     
/*  379 */                     if (AA_KeyManager.CTRL_HOLD) {
/*  380 */                       Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                       
/*  382 */                       nHA.key = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).key;
/*  383 */                       nHA.iCivID = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).civID;
/*  384 */                       nHA.iProvinceID = Game.hoveredArmy.iProvinceID;
/*  385 */                       nHA.iArmyID = Game.hoveredArmy.iArmyID;
/*      */                       
/*  387 */                       if (Game.isAlreadyActiveArmy(nHA.key)) {
/*  388 */                         Game.removeActiveArmy(nHA.key);
/*      */                       } else {
/*      */                         
/*  391 */                         Game.addActiveArmy(nHA);
/*      */                       } 
/*      */                       
/*  394 */                       ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*      */                     } else {
/*      */                       
/*  397 */                       Game.clearActiveArmy();
/*      */                       
/*  399 */                       if (selectAllArmiesOfCivInProvince) {
/*  400 */                         for (int i = 0; i < Game.getProvince(Game.hoveredArmy.iProvinceID).getArmySize(); i++) {
/*  401 */                           if ((Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(i)).civID == (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).civID) {
/*  402 */                             Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                             
/*  404 */                             nHA.key = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(i)).key;
/*  405 */                             nHA.iCivID = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(i)).civID;
/*  406 */                             nHA.iProvinceID = Game.hoveredArmy.iProvinceID;
/*  407 */                             nHA.iArmyID = i;
/*      */                             
/*  409 */                             Game.addActiveArmy(nHA);
/*  410 */                             ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*      */                           } 
/*      */                         } 
/*      */                       } else {
/*      */                         
/*  415 */                         Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                         
/*  417 */                         nHA.key = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).key;
/*  418 */                         nHA.iCivID = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).civID;
/*  419 */                         nHA.iProvinceID = Game.hoveredArmy.iProvinceID;
/*  420 */                         nHA.iArmyID = Game.hoveredArmy.iArmyID;
/*      */                         
/*  422 */                         Game.addActiveArmy(nHA);
/*      */                         
/*  424 */                         ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*      */                       } 
/*      */                     } 
/*      */                     
/*  428 */                     Game.gameActiveProvince.resetLastActiveProvince();
/*  429 */                     Game.setActiveProvinceID(-1);
/*      */                     
/*  431 */                     Game.animationHover.resetAnimationData();
/*      */ 
/*      */ 
/*      */                     
/*      */                     return;
/*      */                   } 
/*  437 */                 } else if (Game.iHoveredCapitalProvinceID >= 0 && 
/*  438 */                   Touch.isMouseOverCapitalProvince_Flag(nPosX, nPosY, Game.iHoveredCapitalProvinceID)) {
/*  439 */                   Game.gameActiveProvince.resetLastActiveProvince();
/*      */                   
/*  441 */                   Game.setActiveProvinceID(Game.iHoveredCapitalProvinceID);
/*  442 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                   
/*  444 */                   Game.animationHover.resetAnimationData();
/*      */                   
/*  446 */                   if (Game.menuManager.getVisibleInGame_Civ()) {
/*  447 */                     if (InGame_Civ.iActiveCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  448 */                       Game.menuManager.rebuildInGame_Civ();
/*  449 */                       InGame_Civ.lTime = 0L;
/*      */                       
/*  451 */                       if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  452 */                         Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  453 */                         InGame_CivBonuses.iCivID = Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID();
/*      */                         
/*  455 */                         Game.menuManager.rebuildInGame_CivBonuses();
/*  456 */                         Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                         
/*  458 */                         InGame_CivBonuses.lTime = 0L;
/*      */                       } 
/*      */ 
/*      */                       
/*  462 */                       Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                     } else {
/*      */                       
/*  465 */                       Game.menuManager.setVisibleInGame_Civ(false);
/*  466 */                       Game.soundsManager.playSound(SoundsManager.SOUND_CLICK_TOP);
/*      */                     } 
/*      */                   } else {
/*      */                     
/*  470 */                     Game.menuManager.rebuildInGame_Civ();
/*      */                     
/*  472 */                     if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  473 */                       Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  474 */                       InGame_CivBonuses.iCivID = Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID();
/*      */                       
/*  476 */                       Game.menuManager.rebuildInGame_CivBonuses();
/*  477 */                       Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                       
/*  479 */                       InGame_CivBonuses.lTime = 0L;
/*      */                     } 
/*      */ 
/*      */                     
/*  483 */                     Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                   } 
/*      */                   
/*  486 */                   Game.gameActiveProvince.resetLastActiveProvince();
/*  487 */                   Game.setActiveProvinceID(-1);
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*      */                   return;
/*      */                 } 
/*      */               } else {
/*      */                 int i;
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  500 */                 for (i = 0; i < Game.battleManager.getBattleSize(); i++) {
/*  501 */                   if (Touch.isMouseOverBattle(nPosX, nPosY, i)) {
/*  502 */                     InGame_Battle.iProvinceID = (Game.battleManager.getBattle(i)).provinceID;
/*  503 */                     InGame_Battle.key = (Game.battleManager.getBattle(i)).key;
/*      */                     
/*  505 */                     if (Game.menuManager.getVisibleInGame_Siege()) {
/*  506 */                       Game.menuManager.setVisibleInGame_Siege(false);
/*      */                     }
/*  508 */                     if (Game.menuManager.getVisibleInGame_War()) {
/*  509 */                       Game.menuManager.setVisibleInGame_War(false);
/*      */                     }
/*      */                     
/*  512 */                     Game.menuManager.showInGame_Battle_HideMenus();
/*  513 */                     Game.menuManager.rebuildInGame_Battle();
/*      */                     
/*  515 */                     Game.gameActiveProvince.resetLastActiveProvince();
/*  516 */                     Game.setActiveProvinceID(-1);
/*      */                     
/*  518 */                     Game.clearActiveArmy();
/*      */ 
/*      */ 
/*      */                     
/*      */                     return;
/*      */                   } 
/*      */                 } 
/*      */ 
/*      */ 
/*      */                 
/*  528 */                 for (i = 0; i < SiegeManager.iProvincesSize; i++) {
/*  529 */                   if (Touch.isMouseOverSiege(nPosX, nPosY, ((Integer)SiegeManager.lProvinces.get(i)).intValue())) {
/*  530 */                     if (Game.menuManager.getVisibleInGame_Siege() && InGame_ProvinceSiege.iProvinceID == ((Integer)SiegeManager.lProvinces.get(i)).intValue()) {
/*  531 */                       Game.menuManager.setVisibleInGame_Siege(false);
/*      */                     } else {
/*      */                       
/*  534 */                       InGame_ProvinceSiege.iProvinceID = ((Integer)SiegeManager.lProvinces.get(i)).intValue();
/*      */                       
/*  536 */                       if (Game.menuManager.getVisibleInGame_Battle()) {
/*  537 */                         Game.menuManager.setVisibleInGame_Battle(false);
/*      */                       }
/*  539 */                       if (Game.menuManager.getVisibleInGame_War()) {
/*  540 */                         Game.menuManager.setVisibleInGame_War(false);
/*      */                       }
/*      */                       
/*  543 */                       Game.menuManager.showInGame_Battle_HideMenus();
/*  544 */                       Game.menuManager.rebuildInGame_Siege();
/*      */                       
/*  546 */                       Game.soundsManager.playSound(SoundsManager.SIEGE);
/*      */                       
/*  548 */                       Game.gameActiveProvince.resetLastActiveProvince();
/*  549 */                       Game.setActiveProvinceID(-1);
/*      */                       
/*  551 */                       Game.clearActiveArmy();
/*      */                     } 
/*      */ 
/*      */ 
/*      */                     
/*      */                     return;
/*      */                   } 
/*      */                 } 
/*      */ 
/*      */                 
/*  561 */                 for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  562 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).getFogDrawArmy()) {
/*  563 */                     for (int j = 0; j < Game.getProvince(Game.getProvinceInViewID(i)).getArmySize(); j++) {
/*  564 */                       if (!(Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).inBattle && Touch.isMouseOverArmy(nPosX, nPosY, Game.getProvinceInViewID(i), j)) {
/*  565 */                         Game.clearActiveArmy();
/*  566 */                         Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                         
/*  568 */                         nHA.key = (Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).key;
/*  569 */                         nHA.iCivID = (Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).civID;
/*  570 */                         nHA.iProvinceID = Game.getProvinceInViewID(i);
/*  571 */                         nHA.iArmyID = j;
/*      */                         
/*  573 */                         Game.addActiveArmy(nHA);
/*      */                         
/*  575 */                         ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*      */                         
/*      */                         return;
/*      */                       } 
/*      */                     } 
/*      */                   }
/*      */                 } 
/*  582 */                 for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  583 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getFogDrawArmy()) {
/*  584 */                     for (int j = 0; j < Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmySize(); j++) {
/*  585 */                       if (!(Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).inBattle && Touch.isMouseOverArmy(nPosX, nPosY, Game.getExtraProvinceInViewID(i), j)) {
/*  586 */                         Game.clearActiveArmy();
/*  587 */                         Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                         
/*  589 */                         nHA.key = (Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).key;
/*  590 */                         nHA.iCivID = (Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).civID;
/*  591 */                         nHA.iProvinceID = Game.getExtraProvinceInViewID(i);
/*  592 */                         nHA.iArmyID = j;
/*      */                         
/*  594 */                         Game.addActiveArmy(nHA);
/*      */                         
/*  596 */                         ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*      */                         
/*      */                         return;
/*      */                       } 
/*      */                     } 
/*      */                   }
/*      */                 } 
/*  603 */                 for (i = 0; i < Game.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/*  604 */                   if (Game.getProvince(Game.getSeaProvinceInViewID(i)).getFogDrawArmy()) {
/*  605 */                     for (int j = 0; j < Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmySize(); j++) {
/*  606 */                       if (!(Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).inBattle && Touch.isMouseOverArmy(nPosX, nPosY, Game.getSeaProvinceInViewID(i), j)) {
/*  607 */                         Game.clearActiveArmy();
/*  608 */                         Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                         
/*  610 */                         nHA.key = (Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).key;
/*  611 */                         nHA.iCivID = (Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).civID;
/*  612 */                         nHA.iProvinceID = Game.getSeaProvinceInViewID(i);
/*  613 */                         nHA.iArmyID = j;
/*      */                         
/*  615 */                         Game.addActiveArmy(nHA);
/*      */                         
/*  617 */                         ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*      */                         
/*      */                         return;
/*      */                       } 
/*      */                     } 
/*      */                   }
/*      */                 } 
/*  624 */                 for (i = 0; i < Game.NUM_OF_WASTELAND_PROVINCES_IN_VIEW; i++) {
/*  625 */                   if (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getFogDrawArmy()) {
/*  626 */                     for (int j = 0; j < Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmySize(); j++) {
/*  627 */                       if (!(Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).inBattle && Touch.isMouseOverArmy(nPosX, nPosY, Game.getWastelandProvinceInViewID(i), j)) {
/*  628 */                         Game.clearActiveArmy();
/*  629 */                         Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                         
/*  631 */                         nHA.key = (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).key;
/*  632 */                         nHA.iCivID = (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).civID;
/*  633 */                         nHA.iProvinceID = Game.getWastelandProvinceInViewID(i);
/*  634 */                         nHA.iArmyID = j;
/*      */                         
/*  636 */                         Game.addActiveArmy(nHA);
/*      */                         
/*  638 */                         ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*      */ 
/*      */                         
/*      */                         return;
/*      */                       } 
/*      */                     } 
/*      */                   }
/*      */                 } 
/*      */                 
/*  647 */                 for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  648 */                   if ((Game.getProvince(Game.getProvinceInViewID(i))).isCapital && Game.getProvince(Game.getProvinceInViewID(i)).getCitiesSize() > 0 && 
/*  649 */                     Touch.isMouseOverCapitalProvince_Flag(nPosX, nPosY, Game.getProvinceInViewID(i))) {
/*  650 */                     Game.gameActiveProvince.resetLastActiveProvince();
/*      */                     
/*  652 */                     Game.iHoveredCapitalProvinceID = Game.getProvinceInViewID(i);
/*      */                     
/*  654 */                     Game.setActiveProvinceID(Game.iHoveredCapitalProvinceID);
/*  655 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                     
/*  657 */                     Game.animationHover.resetAnimationData();
/*      */                     
/*  659 */                     if (Game.menuManager.getVisibleInGame_Civ()) {
/*  660 */                       if (InGame_Civ.iActiveCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  661 */                         Game.menuManager.rebuildInGame_Civ();
/*  662 */                         InGame_Civ.lTime = 0L;
/*      */                         
/*  664 */                         if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  665 */                           Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  666 */                           InGame_CivBonuses.iCivID = Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID();
/*      */                           
/*  668 */                           Game.menuManager.rebuildInGame_CivBonuses();
/*  669 */                           Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                           
/*  671 */                           InGame_CivBonuses.lTime = 0L;
/*      */                         } 
/*      */ 
/*      */                         
/*  675 */                         Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                       } else {
/*      */                         
/*  678 */                         Game.menuManager.setVisibleInGame_Civ(false);
/*  679 */                         Game.soundsManager.playSound(SoundsManager.SOUND_CLICK_TOP);
/*      */                       } 
/*      */                     } else {
/*      */                       
/*  683 */                       Game.menuManager.rebuildInGame_Civ();
/*      */                       
/*  685 */                       if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  686 */                         Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  687 */                         InGame_CivBonuses.iCivID = Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID();
/*      */                         
/*  689 */                         Game.menuManager.rebuildInGame_CivBonuses();
/*  690 */                         Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                         
/*  692 */                         InGame_CivBonuses.lTime = 0L;
/*      */                       } 
/*      */ 
/*      */                       
/*  696 */                       Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                     } 
/*      */                     
/*  699 */                     Game.gameActiveProvince.resetLastActiveProvince();
/*  700 */                     Game.setActiveProvinceID(-1);
/*      */                     
/*      */                     return;
/*      */                   } 
/*      */                 } 
/*      */                 
/*  706 */                 for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  707 */                   if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).isCapital && Game.getProvince(Game.getExtraProvinceInViewID(i)).getCitiesSize() > 0 && 
/*  708 */                     Touch.isMouseOverCapitalProvince_Flag(nPosX, nPosY, Game.getExtraProvinceInViewID(i))) {
/*  709 */                     Game.gameActiveProvince.resetLastActiveProvince();
/*      */                     
/*  711 */                     Game.iHoveredCapitalProvinceID = Game.getExtraProvinceInViewID(i);
/*      */                     
/*  713 */                     Game.setActiveProvinceID(Game.iHoveredCapitalProvinceID);
/*  714 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                     
/*  716 */                     Game.animationHover.resetAnimationData();
/*      */                     
/*  718 */                     if (Game.menuManager.getVisibleInGame_Civ()) {
/*  719 */                       if (InGame_Civ.iActiveCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  720 */                         Game.menuManager.rebuildInGame_Civ();
/*  721 */                         InGame_Civ.lTime = 0L;
/*      */                         
/*  723 */                         if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  724 */                           Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  725 */                           InGame_CivBonuses.iCivID = Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID();
/*      */                           
/*  727 */                           Game.menuManager.rebuildInGame_CivBonuses();
/*  728 */                           Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                           
/*  730 */                           InGame_CivBonuses.lTime = 0L;
/*      */                         } 
/*      */ 
/*      */                         
/*  734 */                         Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                       } else {
/*      */                         
/*  737 */                         Game.menuManager.setVisibleInGame_Civ(false);
/*  738 */                         Game.soundsManager.playSound(SoundsManager.SOUND_CLICK_TOP);
/*      */                       } 
/*      */                     } else {
/*      */                       
/*  742 */                       Game.menuManager.rebuildInGame_Civ();
/*      */                       
/*  744 */                       if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  745 */                         Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()) {
/*  746 */                         InGame_CivBonuses.iCivID = Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID();
/*      */                         
/*  748 */                         Game.menuManager.rebuildInGame_CivBonuses();
/*  749 */                         Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                         
/*  751 */                         InGame_CivBonuses.lTime = 0L;
/*      */                       } 
/*      */ 
/*      */                       
/*  755 */                       Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                     } 
/*      */                     
/*  758 */                     Game.gameActiveProvince.resetLastActiveProvince();
/*  759 */                     Game.setActiveProvinceID(-1);
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*      */                     return;
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             }
/*      */           } 
/*      */         }
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  775 */       if (button == Game.settingsManager.MAP_MOVE || (button == 1 && enableRightClick())) {
/*  776 */         if (Game.menuManager.getInGame()) {
/*  777 */           if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE || Game.iHoveredProvinceID < 0 || (Game.iHoveredProvinceID >= 0 && 
/*      */             
/*  779 */             Game.getProvince(Game.iHoveredProvinceID).getCivID() == 0)) {
/*      */             
/*  781 */             Game.gameActiveProvince.actionUp_setActiveProvinceID(nPosX, nPosY, nPointer, button);
/*      */           }
/*  783 */           else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  784 */             if (Math.abs(nPosX - this.actionDownPosX) < CFG.PADDING / 2) {
/*  785 */               if (Game.regroupArmyMode || Game.chooseProvinceMode) {
/*  786 */                 Game.gameActiveProvince.actionUp_setActiveProvinceID(nPosX, nPosY, nPointer, button);
/*      */               }
/*  788 */               else if (Game.invasionArmyMode) {
/*  789 */                 Game.gameActiveProvince.actionUp_setActiveProvinceID(nPosX, nPosY, nPointer, button);
/*      */               } else {
/*      */                 
/*  792 */                 Game.setActiveProvinceID(Game.iHoveredProvinceID);
/*  793 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                 
/*  795 */                 if (Game.menuManager.getVisibleInGame_Civ()) {
/*  796 */                   boolean tEnabledByScaleOut = InGame_Civ.enabledByScaleOut;
/*      */                   
/*  798 */                   Game.menuManager.rebuildInGame_Civ();
/*  799 */                   InGame_Civ.lTime = 0L;
/*      */                   
/*  801 */                   Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                   
/*  803 */                   InGame_Civ.enabledByScaleOut = tEnabledByScaleOut;
/*      */                 } else {
/*      */                   
/*  806 */                   Game.menuManager.rebuildInGame_Civ();
/*  807 */                   InGame_Civ.enabledByScaleOut = true;
/*      */                   
/*  809 */                   Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */                 } 
/*      */                 
/*  812 */                 if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  813 */                   Game.getProvince(Game.iActiveProvince).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  814 */                   InGame_CivBonuses.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */                   
/*  816 */                   Game.menuManager.rebuildInGame_CivBonuses();
/*  817 */                   Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */                   
/*  819 */                   InGame_CivBonuses.lTime = 0L;
/*      */                 }
/*      */               
/*      */               } 
/*      */             }
/*      */           } else {
/*      */             
/*  826 */             Game.gameActiveProvince.actionUp_setActiveProvinceID(nPosX, nPosY, nPointer, button);
/*      */           } 
/*      */         } else {
/*      */           
/*  830 */           Game.gameActiveProvince.actionUp_setActiveProvinceID(nPosX, nPosY, nPointer, button);
/*      */         } 
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  836 */       if (!Game.mapScale.getScaleMode() && !Game.mapCoords.disableMovingMap) {
/*  837 */         Game.mapScroll.startScrollingTheMap();
/*      */       }
/*      */       
/*      */       try {
/*  841 */         ProvinceTouchExtraAction.actionUp_ExtraAction.extraAction(nPosX, nPosY, nPointer, button);
/*  842 */       } catch (Exception ex) {
/*  843 */         CFG.exceptionStack(ex);
/*      */       } 
/*  845 */     } catch (Exception ex) {
/*  846 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean enableRightClick() {
/*  851 */     return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING);
/*      */   }
/*      */   
/*      */   public final void actionUpSelectMode(int nMaxX, int nMaxY) {
/*      */     try {
/*  856 */       if (this.iSelectBoxX == nMaxX || this.iSelectBoxY == nMaxY) {
/*      */         return;
/*      */       }
/*      */       
/*  860 */       if (this.iSelectBoxX > nMaxX) {
/*  861 */         int tX = this.iSelectBoxX;
/*  862 */         this.iSelectBoxX = nMaxX;
/*  863 */         nMaxX = tX;
/*      */       } 
/*      */       
/*  866 */       if (this.iSelectBoxY > nMaxY) {
/*  867 */         int tY = this.iSelectBoxY;
/*  868 */         this.iSelectBoxY = nMaxY;
/*  869 */         nMaxY = tY;
/*      */       } 
/*      */       
/*  872 */       if (Game.menuManager.getInGame()) {
/*  873 */         if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INVEST_IN_ECONOMY) {
/*  874 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  875 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  876 */               if (Game.canInvestInEconomy(Game.getProvinceInViewID(i))) {
/*  877 */                 Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/*  878 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(Game.getProvinceInViewID(i)).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(Game.getProvinceInViewID(i)), 10), Game_Calendar.IMG_ECONOMY);
/*      */               }
/*  880 */               else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.getProvinceInViewID(i))) {
/*  881 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(Game.getProvinceInViewID(i)), 100), Images.legacy);
/*      */               }
/*  883 */               else if (!Game.getProvince(Game.getProvinceInViewID(i)).addInvestInProvince()) {
/*  884 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(Game.getProvinceInViewID(i)), 100), Images.gold);
/*      */               } else {
/*      */                 
/*  887 */                 ProvinceDraw.addProvinceDot_Economy(Game.getProvinceInViewID(i));
/*      */               } 
/*      */             }
/*      */           } 
/*      */           
/*  892 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  893 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  894 */               if (Game.canInvestInEconomy(Game.getExtraProvinceInViewID(i))) {
/*  895 */                 Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/*  896 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(Game.getExtraProvinceInViewID(i)).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(Game.getExtraProvinceInViewID(i)), 10), Game_Calendar.IMG_ECONOMY);
/*      */               }
/*  898 */               else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.getExtraProvinceInViewID(i))) {
/*  899 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(Game.getExtraProvinceInViewID(i)), 100), Images.legacy);
/*      */               }
/*  901 */               else if (!Game.getProvince(Game.getExtraProvinceInViewID(i)).addInvestInProvince()) {
/*  902 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(Game.getExtraProvinceInViewID(i)), 100), Images.gold);
/*      */               } else {
/*      */                 
/*  905 */                 ProvinceDraw.addProvinceDot_Economy(Game.getExtraProvinceInViewID(i));
/*      */               }
/*      */             
/*      */             }
/*      */           } 
/*  910 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PEACE_VIEW) {
/*  911 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  912 */             if (actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  913 */               ProvinceTouchExtraAction.actionPeaceView(Game.getProvinceInViewID(i), true);
/*      */             }
/*      */           } 
/*      */           
/*  917 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  918 */             if (actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  919 */               ProvinceTouchExtraAction.actionPeaceView(Game.getExtraProvinceInViewID(i), true);
/*      */             }
/*      */           }
/*      */         
/*  923 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RELEASE_VASSAL) {
/*  924 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  925 */             if (actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  926 */               ProvinceTouchExtraAction.actionReleaseVassal(Game.getProvinceInViewID(i), true);
/*      */             }
/*      */           } 
/*      */           
/*  930 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  931 */             if (actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  932 */               ProvinceTouchExtraAction.actionReleaseVassal(Game.getExtraProvinceInViewID(i), true);
/*      */             }
/*      */           } 
/*      */           
/*  936 */           Game.menuManager.rebuildInGame_ReleaseAVassal_SavePos();
/*      */         }
/*  938 */         else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING) {
/*  939 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  940 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  941 */               ProvinceTouchExtraAction.actionBuilding(Game.getProvinceInViewID(i));
/*      */             }
/*      */           } 
/*      */           
/*  945 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  946 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  947 */               ProvinceTouchExtraAction.actionBuilding(Game.getExtraProvinceInViewID(i));
/*      */             }
/*      */           }
/*      */         
/*  951 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_MANPOWER) {
/*  952 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  953 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  954 */               if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.getProvinceInViewID(i))) {
/*  955 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(Game.getProvinceInViewID(i)), 100), Images.legacy);
/*      */               }
/*  957 */               else if (!Game.getProvince(Game.getProvinceInViewID(i)).addIncreaseManpowerInProvince()) {
/*  958 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(Game.getProvinceInViewID(i)), 100), Images.gold);
/*      */               } else {
/*      */                 
/*  961 */                 ProvinceDraw.addProvinceDot_Manpower(Game.getProvinceInViewID(i));
/*      */               } 
/*      */             }
/*      */           } 
/*      */           
/*  966 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  967 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  968 */               if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.getExtraProvinceInViewID(i))) {
/*  969 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(Game.getExtraProvinceInViewID(i)), 100), Images.legacy);
/*      */               }
/*  971 */               else if (!Game.getProvince(Game.getExtraProvinceInViewID(i)).addIncreaseManpowerInProvince()) {
/*  972 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(Game.getExtraProvinceInViewID(i)), 100), Images.gold);
/*      */               } else {
/*      */                 
/*  975 */                 ProvinceDraw.addProvinceDot_Manpower(Game.getExtraProvinceInViewID(i));
/*      */               }
/*      */             
/*      */             }
/*      */           } 
/*  980 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_GROWTH_RATE) {
/*  981 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  982 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  983 */               if (!Game.getProvince(Game.getProvinceInViewID(i)).addIncreaseGrowthRateInProvince()) {
/*  984 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(Game.getProvinceInViewID(i)), 100), Images.gold);
/*      */               } else {
/*      */                 
/*  987 */                 ProvinceDraw.addProvinceDot_GrowthRate(Game.getProvinceInViewID(i));
/*      */               } 
/*      */             }
/*      */           } 
/*      */           
/*  992 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  993 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/*  994 */               if (!Game.getProvince(Game.getExtraProvinceInViewID(i)).addIncreaseGrowthRateInProvince()) {
/*  995 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(Game.getExtraProvinceInViewID(i)), 100), Images.gold);
/*      */               } else {
/*      */                 
/*  998 */                 ProvinceDraw.addProvinceDot_GrowthRate(Game.getExtraProvinceInViewID(i));
/*      */               }
/*      */             
/*      */             }
/*      */           } 
/* 1003 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE) {
/* 1004 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1005 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY) && 
/* 1006 */               InGame_ProvinceInfo.addDevelopInfrastructureCost(Game.getProvinceInViewID(i))) {
/* 1007 */               ProvinceDraw.addProvinceDot_Infrastructure(Game.getProvinceInViewID(i));
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/* 1012 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1013 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY) && 
/* 1014 */               InGame_ProvinceInfo.addDevelopInfrastructureCost(Game.getExtraProvinceInViewID(i))) {
/* 1015 */               ProvinceDraw.addProvinceDot_Infrastructure(Game.getExtraProvinceInViewID(i));
/*      */             }
/*      */           }
/*      */         
/*      */         }
/* 1020 */         else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY) {
/* 1021 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1022 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1023 */               if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.getProvinceInViewID(i))) {
/* 1024 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(Game.getProvinceInViewID(i)), 100), Images.legacy);
/*      */               }
/* 1026 */               else if (!Game.getProvince(Game.getProvinceInViewID(i)).addIncreaseTaxEfficiencyInProvince()) {
/* 1027 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(Game.getProvinceInViewID(i)), 100), Images.gold);
/*      */               } else {
/*      */                 
/* 1030 */                 ProvinceDraw.addProvinceDot_TaxEfficiency(Game.getProvinceInViewID(i));
/*      */               } 
/*      */             }
/*      */           } 
/*      */           
/* 1035 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1036 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1037 */               if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.getExtraProvinceInViewID(i))) {
/* 1038 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(Game.getExtraProvinceInViewID(i)), 100), Images.legacy);
/*      */               }
/* 1040 */               else if (!Game.getProvince(Game.getExtraProvinceInViewID(i)).addIncreaseTaxEfficiencyInProvince()) {
/* 1041 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(Game.getExtraProvinceInViewID(i)), 100), Images.gold);
/*      */               } else {
/*      */                 
/* 1044 */                 ProvinceDraw.addProvinceDot_TaxEfficiency(Game.getExtraProvinceInViewID(i));
/*      */               }
/*      */             
/*      */             }
/*      */           } 
/* 1049 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CONVERT_RELIGION) {
/* 1050 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1051 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY) && 
/* 1052 */               Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID())
/*      */             {
/*      */               
/* 1055 */               if (!Game.getProvince(Game.getProvinceInViewID(i)).addReligionConversion()) {
/* 1056 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.religionManager.getReligionConversionCost(Game.getProvinceInViewID(i)), 100), Images.gold);
/*      */               }
/*      */             }
/*      */           } 
/*      */           
/* 1061 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1062 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY) && 
/* 1063 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID())
/*      */             {
/*      */               
/* 1066 */               if (!Game.getProvince(Game.getExtraProvinceInViewID(i)).addReligionConversion()) {
/* 1067 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.religionManager.getReligionConversionCost(Game.getExtraProvinceInViewID(i)), 100), Images.gold);
/*      */               }
/*      */             }
/*      */           }
/*      */         
/* 1072 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CORE) {
/* 1073 */           int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1074 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY) && 
/* 1075 */               !Game.getProvince(Game.getProvinceInViewID(i)).haveACore(Game.player.iCivID) && (Game.getProvince(Game.getProvinceInViewID(i))).coreCreation == null)
/*      */             {
/*      */               
/* 1078 */               if (!Game.getProvince(Game.getProvinceInViewID(i)).addCoreCreation()) {
/* 1079 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getCoreCreationCost(Game.getProvinceInViewID(i)), 100), Images.gold);
/*      */               }
/*      */             }
/*      */           } 
/*      */           
/* 1084 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1085 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY) && 
/* 1086 */               !Game.getProvince(Game.getExtraProvinceInViewID(i)).haveACore(Game.player.iCivID) && (Game.getProvince(Game.getExtraProvinceInViewID(i))).coreCreation == null)
/*      */             {
/*      */               
/* 1089 */               if (!Game.getProvince(Game.getExtraProvinceInViewID(i)).addCoreCreation()) {
/* 1090 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getCoreCreationCost(Game.getExtraProvinceInViewID(i)), 100), Images.gold);
/*      */               }
/*      */             }
/*      */           }
/*      */         
/* 1095 */         } else if (Game.invasionArmyMode) {
/* 1096 */           if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 1097 */             int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1098 */               if (actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1099 */                 Game.invasionArmy_RemoveProvince(Game.getProvinceInViewID(i));
/*      */               }
/*      */             } 
/*      */             
/* 1103 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1104 */               if (actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1105 */                 Game.invasionArmy_RemoveProvince(Game.getExtraProvinceInViewID(i));
/*      */               }
/*      */             } 
/*      */           } else {
/*      */             int i;
/* 1110 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1111 */               if (actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1112 */                 Game.invasionArmy_AddProvince(Game.getProvinceInViewID(i));
/*      */               }
/*      */             } 
/*      */             
/* 1116 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1117 */               if (actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1118 */                 Game.invasionArmy_AddProvince(Game.getExtraProvinceInViewID(i));
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } else {
/*      */           
/* 1124 */           if (nMaxX - this.iSelectBoxX > CFG.BUTTON_HEIGHT2) {
/* 1125 */             Game.menuManager.hideInGameMenus();
/*      */           }
/*      */           
/* 1128 */           if (!AA_KeyManager.SHIFT_HOLD) {
/* 1129 */             Game.clearActiveArmy();
/*      */           }
/*      */           int i;
/* 1132 */           for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1133 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getFogDrawArmy()) {
/* 1134 */               for (int j = 0; j < Game.getProvince(Game.getProvinceInViewID(i)).getArmySize(); j++) {
/* 1135 */                 if ((Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).civID == Game.player.iCivID)
/*      */                 {
/*      */ 
/*      */                   
/* 1139 */                   if (actionUpSelectModeIsInBox(Game.getProvinceInViewID(i), j, this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1140 */                     Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                     
/* 1142 */                     nHA.key = (Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).key;
/* 1143 */                     nHA.iCivID = (Game.getProvince(Game.getProvinceInViewID(i)).getArmy(j)).civID;
/* 1144 */                     nHA.iProvinceID = Game.getProvinceInViewID(i);
/* 1145 */                     nHA.iArmyID = j;
/*      */                     
/* 1147 */                     Game.addActiveArmy(nHA);
/* 1148 */                     Game.animationHover.resetAnimationData();
/*      */                   } 
/*      */                 }
/*      */               } 
/*      */             }
/*      */           } 
/* 1154 */           for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1155 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getFogDrawArmy()) {
/* 1156 */               for (int j = 0; j < Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmySize(); j++) {
/* 1157 */                 if ((Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).civID == Game.player.iCivID)
/*      */                 {
/*      */ 
/*      */                   
/* 1161 */                   if (actionUpSelectModeIsInBox(Game.getExtraProvinceInViewID(i), j, this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1162 */                     Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                     
/* 1164 */                     nHA.key = (Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).key;
/* 1165 */                     nHA.iCivID = (Game.getProvince(Game.getExtraProvinceInViewID(i)).getArmy(j)).civID;
/* 1166 */                     nHA.iProvinceID = Game.getExtraProvinceInViewID(i);
/* 1167 */                     nHA.iArmyID = j;
/*      */                     
/* 1169 */                     Game.addActiveArmy(nHA);
/* 1170 */                     Game.animationHover.resetAnimationData();
/*      */                   } 
/*      */                 }
/*      */               } 
/*      */             }
/*      */           } 
/* 1176 */           for (i = 0; i < Game.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/* 1177 */             if (Game.getProvince(Game.getSeaProvinceInViewID(i)).getFogDrawArmy()) {
/* 1178 */               for (int j = 0; j < Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmySize(); j++) {
/* 1179 */                 if ((Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).civID == Game.player.iCivID)
/*      */                 {
/*      */ 
/*      */                   
/* 1183 */                   if (actionUpSelectModeIsInBox(Game.getSeaProvinceInViewID(i), j, this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1184 */                     Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                     
/* 1186 */                     nHA.key = (Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).key;
/* 1187 */                     nHA.iCivID = (Game.getProvince(Game.getSeaProvinceInViewID(i)).getArmy(j)).civID;
/* 1188 */                     nHA.iProvinceID = Game.getSeaProvinceInViewID(i);
/* 1189 */                     nHA.iArmyID = j;
/*      */                     
/* 1191 */                     Game.addActiveArmy(nHA);
/* 1192 */                     Game.animationHover.resetAnimationData();
/*      */                   } 
/*      */                 }
/*      */               } 
/*      */             }
/*      */           } 
/* 1198 */           for (i = 0; i < Game.NUM_OF_WASTELAND_PROVINCES_IN_VIEW; i++) {
/* 1199 */             if (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getFogDrawArmy()) {
/* 1200 */               for (int j = 0; j < Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmySize(); j++) {
/* 1201 */                 if ((Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).civID == Game.player.iCivID)
/*      */                 {
/*      */ 
/*      */                   
/* 1205 */                   if (actionUpSelectModeIsInBox(Game.getWastelandProvinceInViewID(i), j, this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1206 */                     Game.HoveredArmy nHA = new Game.HoveredArmy();
/*      */                     
/* 1208 */                     nHA.key = (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).key;
/* 1209 */                     nHA.iCivID = (Game.getProvince(Game.getWastelandProvinceInViewID(i)).getArmy(j)).civID;
/* 1210 */                     nHA.iProvinceID = Game.getWastelandProvinceInViewID(i);
/* 1211 */                     nHA.iArmyID = j;
/*      */                     
/* 1213 */                     Game.addActiveArmy(nHA);
/* 1214 */                     Game.animationHover.resetAnimationData();
/*      */                   } 
/*      */                 }
/*      */               } 
/*      */             }
/*      */           } 
/* 1220 */           ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*      */           
/* 1222 */           if (Game.activeArmySize > 0) {
/* 1223 */             Game.gameActiveProvince.resetLastActiveProvince();
/* 1224 */             Game.setActiveProvinceID(-1);
/*      */           }
/*      */         
/*      */         }
/*      */       
/*      */       }
/* 1230 */       else if (Game.menuManager.getInScenarioAssign()) {
/* 1231 */         int tActive = Game.iActiveProvince;
/*      */         int i;
/* 1233 */         for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1234 */           if (actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1235 */             Game.iActiveProvince = Game.getProvinceInViewID(i);
/* 1236 */             ScenarioAssign.actionUpdateData(true);
/*      */           } 
/*      */         } 
/*      */         
/* 1240 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1241 */           if (actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1242 */             Game.iActiveProvince = Game.getExtraProvinceInViewID(i);
/* 1243 */             ScenarioAssign.actionUpdateData(true);
/*      */           } 
/*      */         } 
/*      */         
/* 1247 */         Game.iActiveProvince = tActive;
/*      */       }
/* 1249 */       else if (Game.menuManager.getInScenarioWasteland()) {
/* 1250 */         int tActive = Game.iActiveProvince;
/*      */         int i;
/* 1252 */         for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1253 */           if (actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1254 */             Game.iActiveProvince = Game.getProvinceInViewID(i);
/* 1255 */             ScenarioWasteland.actionUpdateData(true);
/*      */           } 
/*      */         } 
/*      */         
/* 1259 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1260 */           if (actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1261 */             Game.iActiveProvince = Game.getExtraProvinceInViewID(i);
/* 1262 */             ScenarioWasteland.actionUpdateData(true);
/*      */           } 
/*      */         } 
/*      */         
/* 1266 */         Game.iActiveProvince = tActive;
/*      */       }
/* 1268 */       else if (Game.menuManager.getInMapEditorContinents()) {
/* 1269 */         int tActive = Game.iActiveProvince;
/*      */         
/*      */         int i;
/* 1272 */         for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1273 */           if (actionUpSelectModeIsInBox_Center(Game.getProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1274 */             Game.getProvince(Game.getProvinceInViewID(i)).setContinent(EditorMapContinents.currentContinentID);
/*      */           }
/*      */         } 
/*      */         
/* 1278 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1279 */           if (actionUpSelectModeIsInBox_Center(Game.getExtraProvinceInViewID(i), this.iSelectBoxX, this.iSelectBoxY, nMaxX, nMaxY)) {
/* 1280 */             Game.getProvince(Game.getExtraProvinceInViewID(i)).setContinent(EditorMapContinents.currentContinentID);
/*      */           }
/*      */         } 
/*      */         
/* 1284 */         Game.iActiveProvince = tActive;
/*      */       } 
/* 1286 */     } catch (Exception ex) {
/* 1287 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final boolean actionUpSelectModeIsInBox(int nProvinceID, int nArmyID, int nMinX, int nMinY, int nMaxX, int nMaxY) {
/*      */     try {
/* 1293 */       int nX = ProvinceDrawArmy.getArmyPosX(nProvinceID, nArmyID);
/* 1294 */       int nY = ProvinceDrawArmy.getArmyPosY(nProvinceID, nArmyID);
/* 1295 */       int nWidth = ProvinceDrawArmy.getArmyWidth((Game.getProvince(nProvinceID).getArmy(nArmyID)).iArmyWidth);
/* 1296 */       int nHeight = ProvinceDrawArmy.getArmyHeight();
/*      */ 
/*      */       
/* 1299 */       if (((nX < nMaxX && nX > nMinX) || (nX + nWidth < nMaxX && nX + nWidth > nMinX)) && ((
/* 1300 */         nY > nMinY && nY < nMaxY) || (nY + nHeight > nMinY && nY + nHeight < nMaxY))) {
/* 1301 */         return true;
/*      */       }
/*      */     }
/* 1304 */     catch (Exception ex) {
/* 1305 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1308 */     return false;
/*      */   }
/*      */   
/*      */   public static final boolean actionUpSelectModeIsInBox_Center(int nProvinceID, int nMinX, int nMinY, int nMaxX, int nMaxY) {
/*      */     try {
/* 1313 */       int nX = ProvinceDrawArmy.getDetailsPosX_2(nProvinceID);
/* 1314 */       int nY = ProvinceDrawArmy.getDetailsPosY_2(nProvinceID);
/* 1315 */       int nWidth = 1;
/* 1316 */       int nHeight = 1;
/*      */ 
/*      */       
/* 1319 */       if (((nX < nMaxX && nX > nMinX) || (nX + nWidth < nMaxX && nX + nWidth > nMinX)) && ((
/* 1320 */         nY > nMinY && nY < nMaxY) || (nY + nHeight > nMinY && nY + nHeight < nMaxY))) {
/* 1321 */         return true;
/*      */       }
/*      */     }
/* 1324 */     catch (Exception ex) {
/* 1325 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1328 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void Scroll(int amount) {
/* 1334 */     Game.mapScale.scrollScale(amount);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setActionDownPosXY(int actionDownPosX, int actionDownPosY) {
/*      */     try {
/* 1341 */       updateStartMovePosXY(actionDownPosX, actionDownPosY);
/*      */       
/* 1343 */       this.actionDownPosX = actionDownPosX;
/* 1344 */       this.actionDownPosY = actionDownPosY;
/* 1345 */     } catch (Exception ex) {
/* 1346 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected final void updateStartMovePosXY(int nPosX, int nPosY) {
/* 1351 */     this.iStartMovePosX = this.mapMoveDirectionX.getStartMovePos((int)(nPosX / Game.mapScale.getCurrentScale()));
/* 1352 */     this.iStartMovePosY = this.mapMoveDirectionY.getStartMovePos((int)(nPosY / Game.mapScale.getCurrentScale()));
/*      */   }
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
/*      */   public final void buildReversePos() {
/* 1367 */     buildReversePosX();
/* 1368 */     buildReversePosY();
/* 1369 */     buildReversePosX2();
/* 1370 */     buildReversePosY2();
/*      */   }
/*      */   
/*      */   protected final void buildReversePosX() {
/* 1374 */     if (reverseDirectionX) {
/* 1375 */       this.mapMoveDirectionX = new ReverseDirection()
/*      */         {
/*      */           public int getStartMovePos(int nPos) {
/* 1378 */             return Game.mapCoords.getPosX() - nPos;
/*      */           }
/*      */         };
/*      */     } else {
/* 1382 */       this.mapMoveDirectionX = new ReverseDirection()
/*      */         {
/*      */           public int getStartMovePos(int nPos) {
/* 1385 */             return Game.mapCoords.getPosX() + nPos;
/*      */           }
/*      */         };
/*      */     } 
/*      */   } public static interface ReverseDirection2 {
/*      */     int getNewPos(int param1Int1, int param1Int2); }
/*      */   protected final void buildReversePosY() {
/* 1392 */     if (reverseDirectionY) {
/* 1393 */       this.mapMoveDirectionY = new ReverseDirection()
/*      */         {
/*      */           public int getStartMovePos(int nPos) {
/* 1396 */             return Game.mapCoords.getPosY() - nPos;
/*      */           }
/*      */         };
/*      */     } else {
/* 1400 */       this.mapMoveDirectionY = new ReverseDirection()
/*      */         {
/*      */           public int getStartMovePos(int nPos) {
/* 1403 */             return Game.mapCoords.getPosY() + nPos;
/*      */           }
/*      */         };
/*      */     } 
/*      */   } public static interface ReverseDirection {
/*      */     int getStartMovePos(int param1Int); }
/*      */   protected final void buildReversePosX2() {
/* 1410 */     if (reverseDirectionX) {
/* 1411 */       this.mapMoveDirectionX2 = new ReverseDirection2()
/*      */         {
/*      */           public int getNewPos(int iStartMovePos, int nPos) {
/* 1414 */             return iStartMovePos + nPos;
/*      */           }
/*      */         };
/*      */     } else {
/* 1418 */       this.mapMoveDirectionX2 = new ReverseDirection2()
/*      */         {
/*      */           public int getNewPos(int iStartMovePos, int nPos) {
/* 1421 */             return iStartMovePos - nPos;
/*      */           }
/*      */         };
/*      */     } 
/*      */   }
/*      */   
/*      */   protected final void buildReversePosY2() {
/* 1428 */     if (reverseDirectionY) {
/* 1429 */       this.mapMoveDirectionY2 = new ReverseDirection2()
/*      */         {
/*      */           public int getNewPos(int iStartMovePos, int nPos) {
/* 1432 */             return iStartMovePos + nPos;
/*      */           }
/*      */         };
/*      */     } else {
/* 1436 */       this.mapMoveDirectionY2 = new ReverseDirection2()
/*      */         {
/*      */           public int getNewPos(int iStartMovePos, int nPos) {
/* 1439 */             return iStartMovePos - nPos;
/*      */           }
/*      */         };
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final long getActionDownTime() {
/* 1448 */     return this.lActionDownTime;
/*      */   }
/*      */   
/*      */   public final void setActionDownTime(long lActionDownTime) {
/* 1452 */     this.lActionDownTime = lActionDownTime;
/*      */   }
/*      */   
/*      */   public final void setUpdateStartMovePosX(boolean updateStartMovePosX) {
/* 1456 */     this.updateStartMovePosX = updateStartMovePosX;
/*      */   }
/*      */   
/*      */   public final void setUpdateStartMovePosY(boolean updateStartMovePosY) {
/* 1460 */     this.updateStartMovePosY = updateStartMovePosY;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapTouchManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */