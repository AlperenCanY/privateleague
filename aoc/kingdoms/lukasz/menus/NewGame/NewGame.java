/*     */ package aoc.kingdoms.lukasz.menus.NewGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Advantages.AI_Advantages;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Colonization.AI_Colonization;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Events;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage_ChooseRivals;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_AdvantageUnlock;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonPlay;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopDate;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopOutliner;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NewGame
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 500;
/*  54 */   public static long lTime = 0L;
/*     */   
/*     */   public NewGame() {
/*  57 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  59 */     menuElements.add(new ButtonPlay(Game.lang.get("Multiplayer"), 1, -1, CFG.GAME_WIDTH - ImageManager.getImage(Images.buttonPlay).getWidth(), CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight(), false)
/*     */         {
/*     */           public void actionElement()
/*     */           {
/*  63 */             MainMenu.actionMultiplayer();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  68 */             return SoundsManager.SOUND_PLAY_NEW_GAME;
/*     */           }
/*     */         });
/*     */     
/*  72 */     menuElements.add(new ButtonPlay(Game.lang.get("Back"), 1, -1, 0, CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight(), true)
/*     */         {
/*     */           public void actionElement() {
/*  75 */             if (Game.menuManager.getColorPicker().getVisible()) {
/*  76 */               Game.menuManager.getColorPicker().hideColorPicker();
/*     */             }
/*     */             
/*  79 */             Game.setActiveProvinceID(-1);
/*  80 */             ProvinceBorderManager.clearProvinceBorder();
/*     */             
/*  82 */             Game.menuManager.setViewID(View.MAINMENU);
/*     */           }
/*     */         });
/*     */     
/*  86 */     menuElements.add(new ButtonTopOutliner(CFG.BUTTON_WIDTH + InGame.topRightPadding, 0, CFG.BUTTON_WIDTH, InGame.topStatsHeight, Images.encyclopedia)
/*     */         {
/*     */           public int getSFX() {
/*  89 */             return SoundsManager.SOUND_CLICK_TOP;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  94 */             if (!NewGame.settingsMenu && Game.menuManager.getVisible_NewGame_Settings()) {
/*  95 */               Game.menuManager.setVisible_NewGame_Settings(false);
/*     */             } else {
/*     */               
/*  98 */               NewGame.settingsMenu = false;
/*  99 */               Game.menuManager.rebuild_NewGame_Encyclopedia();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 105 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 106 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 108 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Encyclopedia"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 109 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.encyclopedia, CFG.PADDING, 0));
/* 110 */             nElements.add(new MenuElement_HoverElement(nData));
/* 111 */             nData.clear();
/*     */             
/* 113 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 118 */             oSB.setColor(getColor(isActive));
/* 119 */             ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 + InGame.outlinerExtraClassic - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY);
/* 120 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */         });
/*     */     
/* 124 */     menuElements.add(new ButtonTopOutliner(0, 0, CFG.BUTTON_WIDTH, InGame.topStatsHeight, Images.settings)
/*     */         {
/*     */           public int getSFX() {
/* 127 */             return SoundsManager.SOUND_CLICK_TOP;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 132 */             if (NewGame.settingsMenu && Game.menuManager.getVisible_NewGame_Settings()) {
/* 133 */               Game.menuManager.setVisible_NewGame_Settings(false);
/*     */             } else {
/*     */               
/* 136 */               NewGame.settingsMenu = true;
/* 137 */               Game.menuManager.rebuild_NewGame_Settings();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 143 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 144 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 146 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Settings"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 147 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.settings, CFG.PADDING, 0));
/* 148 */             nElements.add(new MenuElement_HoverElement(nData));
/* 149 */             nData.clear();
/*     */             
/* 151 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 156 */             oSB.setColor(getColor(isActive));
/* 157 */             ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 + InGame.outlinerExtraClassic - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY);
/* 158 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */         });
/*     */     
/* 162 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 164 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean settingsMenu = false;
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 171 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 172 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.BUTTON_HEIGHT / 2);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 177 */     oSB.setColor(Color.WHITE);
/*     */     
/* 179 */     ImageManager.getImage(Images.topStatsClassic).draw2(oSB, iTranslateX, iTranslateY, 
/*     */         
/* 181 */         getMenuElement(getMenuElementsSize() - 2).getPosX() + getMenuElement(getMenuElementsSize() - 2).getWidth() + InGame.topStatsPadding, 
/* 182 */         ImageManager.getImage(Images.topStatsClassic).getHeight(), true, false);
/*     */     
/* 184 */     ImageManager.getImage(Images.topStatsClassic).draw2(oSB, iTranslateX, iTranslateY, 
/*     */         
/* 186 */         getMenuElement(getMenuElementsSize() - 1).getPosX() + getMenuElement(getMenuElementsSize() - 1).getWidth() + InGame.topStatsPadding, 
/* 187 */         ImageManager.getImage(Images.topStatsClassic).getHeight(), true, false);
/*     */     
/* 189 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public static final void setRandomCiv() {
/* 193 */     List<Integer> tCivs = new ArrayList<>();
/*     */     
/* 195 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 196 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 197 */         tCivs.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */     
/* 201 */     if (tCivs.size() > 0) {
/* 202 */       Game.player.iCivID = ((Integer)tCivs.get(Game.oR.nextInt(tCivs.size()))).intValue();
/*     */       
/*     */       try {
/* 205 */         if (Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/* 206 */           Game.mapCoords.centerToProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/* 207 */           ProvinceBorderManager.updateDrawProvinceBorder_SelectCiv_ByProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*     */         } 
/* 209 */       } catch (Exception ex) {
/* 210 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   private static boolean isValidPlayableCiv(int civID) {
/*     */     try {
/*     */       return civID > 0 && civID < Game.getCivsSize() && Game.getCiv(civID).getNumOfProvinces() > 0 && Game.getCiv(civID).getCapitalProvinceID() >= 0;
/*     */     } catch (Throwable ex) {}
/*     */     return false;
/*     */   }
/*     */   
/*     */   private static void ensurePlayableCivForStart() {
/*     */     if (isValidPlayableCiv(Game.player.iCivID)) {
/*     */       return;
/*     */     }
/*     */     for (int i = 0; i < M_Players.players.size(); i++) {
/*     */       try {
/*     */         M_Players.PlayerCiv player = M_Players.players.get(i);
/*     */         if (player != null && player.playerID != null && player.playerID.equals(SteamMultiManager.playerID) && isValidPlayableCiv(player.civID)) {
/*     */           Game.player.iCivID = player.civID;
/*     */           CFG.LOG("[NewGame.play] Civ restored from multiplayer player list: " + Game.player.iCivID);
/*     */           return;
/*     */         }
/*     */       } catch (Throwable ex) {
/*     */         CFG.exceptionStack(ex);
/*     */       }
/*     */     }
/*     */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*     */       if (isValidPlayableCiv(i) && !M_Players.isPlayer(i)) {
/*     */         Game.player.iCivID = i;
/*     */         CFG.LOG("[NewGame.play] Civ fallback selected: " + Game.player.iCivID);
/*     */         return;
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   private static void logStartStep(String step) {
/*     */     CFG.LOG("[NewGame.play] " + step + " | civ=" + Game.player.iCivID + ", spectator=" + Game.SPECTATOR_MODE);
/*     */   }
/*     */   
/*     */   private static void safeClearProvinceBorderForStart() {
/*     */     try {
/*     */       ProvinceBorderManager.lProvinces.clear();
/*     */       ProvinceBorderManager.lProvincesLandBySea.clear();
/*     */       ProvinceBorderManager.lProvincesSeaBySea.clear();
/*     */       CFG.LOG("[NewGame.play] province border lists cleared safely.");
/*     */     } catch (Throwable ex) {
/*     */       CFG.LOG("[NewGame.play] province border safe clear failed.");
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void initNewGame() {
/* 218 */     logStartStep("initNewGame begin");
/*     */     try { CFG.LOG("[NewGame.play] setActiveProvinceID begin"); Game.setActiveProvinceID(-1); CFG.LOG("[NewGame.play] setActiveProvinceID ok"); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try { CFG.LOG("[NewGame.play] pause game thread begin"); Game.gameThread.play = false; CFG.LOG("[NewGame.play] pause game thread ok"); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     CFG.LOG("[NewGame.play] safe province border clear begin");
/*     */     safeClearProvinceBorderForStart();
/*     */     CFG.LOG("[NewGame.play] safe province border clear ok");
/*     */     try { CFG.LOG("[NewGame.play] initDifficulty begin"); Game.initDifficulty(); CFG.LOG("[NewGame.play] initDifficulty ok"); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try { CFG.LOG("[NewGame.play] buildPlayerLegaciesLVL begin"); Game.player.currSituation.buildPlayerLegaciesLVL(); CFG.LOG("[NewGame.play] buildPlayerLegaciesLVL ok"); } catch (Throwable ex) { CFG.LOG("[NewGame.play] buildPlayerLegaciesLVL failed, continuing."); CFG.exceptionStack(ex); }
/*     */     try { CFG.LOG("[NewGame.play] updateCurrentSituation skipped during multiplayer start"); Game.player.currSituation.currentSituationNum = 0; } catch (Throwable ex) { CFG.LOG("[NewGame.play] updateCurrentSituation reset failed, continuing."); CFG.exceptionStack(ex); }
/*     */     try { CFG.LOG("[NewGame.play] updateArmyImgID begin"); ProvinceDrawArmy.updateArmyImgID(); CFG.LOG("[NewGame.play] updateArmyImgID ok"); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try { CFG.LOG("[NewGame.play] rebuildInGame begin"); Game.menuManager.rebuildInGame(); CFG.LOG("[NewGame.play] rebuildInGame ok"); } catch (Throwable ex) { CFG.LOG("[NewGame.play] rebuildInGame failed, continuing to View.IN_GAME."); CFG.exceptionStack(ex); }
/*     */     try { hideMenus(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*     */       try { Game.getCiv(i).updateArmyRegimentSize(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     }
/*     */     try { Game.player.loadFormableCivs(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/* 239 */     InGame_Court_Government.reloadFlags = true;
/*     */     if (Game.SPECTATOR_MODE) {
/*     */       Game.FOG_OF_WAR = false;
/*     */     }
/*     */     try { AI_Colonization.initData(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try { Game.player.fog.buildFogOfWar(Game.player.iCivID); } catch (Throwable ex) { CFG.LOG("[NewGame.play] buildFogOfWar failed, continuing."); CFG.exceptionStack(ex); }
/*     */     InGame_Court_Government.reloadFlags = true;
/*     */     try {
/*     */       int capitalProvinceID = isValidPlayableCiv(Game.player.iCivID) ? Game.getCiv(Game.player.iCivID).getCapitalProvinceID() : -1;
/*     */       if (capitalProvinceID >= 0) {
/*     */         Game.mapCoords.centerToProvinceID(capitalProvinceID);
/*     */       } else {
/*     */         CFG.LOG("[NewGame.play] center skipped, invalid player civ/capital: " + Game.player.iCivID);
/*     */       }
/*     */     } catch (Throwable ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */     try { Game.soundsManager.updateSoundsRandomTime(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     
/* 255 */     if (SteamMultiManager.isHost()) {
/* 256 */       Game.addSimpleTask(new Game.SimpleTask("takeAdvantages_AI")
/*     */           {
/*     */             public void update() {
/* 259 */               NewGame.takeAdvantages_AI();
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 271 */     if (GameValues.fog.HIDE_ARMIES) {
/* 272 */       updateArmiesText();
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void updateArmiesText() {
/* 277 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 278 */       for (int j = 0; j < Game.getProvince(i).getArmySize(); j++) {
/* 279 */         Game.getProvince(i).getArmy(j).updateArmyWidth_Just(false);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void takeAdvantages_AI() {
/* 285 */     if (SteamMultiManager.isHost()) {
/* 286 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 287 */         if (!M_Players.isPlayer(i)) {
/* 288 */           AI_Advantages.takeAdvantages(i);
/*     */         }
/*     */       } 
/*     */       
/* 292 */       M_AdvantageUnlock.serializeCommand_All();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void clearPlayerData() {
/* 297 */     Game.player.civilizationGeneralsPool.clearData();
/*     */     
/* 299 */     Game.player.civAdvisorsPool_Administration.clearData();
/* 300 */     Game.player.civAdvisorsPool_Economy.clearData();
/* 301 */     Game.player.civAdvisorsPool_Technology.clearData();
/* 302 */     Game.player.civAdvisorsPool_Military.clearData();
/*     */     
/* 304 */     Game.player.clearEvents();
/* 305 */     Game.player.playerData.invasion.clearInvasions();
/* 306 */     Game.player.clearMessages();
/* 307 */     Game.player.clearNotifications();
/* 308 */     Game.player.clearBattleReport();
/* 309 */     Game.player.playerData.espionage.clearEspionageMissions();
/* 310 */     Game.player.clearPinnedArmy();
/* 311 */     Game.player.clearFormableCivs();
/* 312 */     Game.player.playerData.techQueue.clearTechQueue();
/*     */     
/* 314 */     Game.player.allowAIMove = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void hideMenus() {
/*     */     try {
/* 321 */       if (Game.menuManager.getVisibleInGame_Console()) {
/* 322 */         Game.menuManager.setVisibleInGame_Console(false);
/*     */       }
/*     */       
/* 325 */       if (Game.menuManager.getVisibleInGame_SaveGame()) {
/* 326 */         Game.menuManager.setVisibleInGame_SaveGame(false);
/*     */       }
/*     */       
/* 329 */       if (Game.menuManager.getVisibleInGame_Escape()) {
/* 330 */         Game.menuManager.setVisibleInGame_Escape(false);
/*     */       }
/*     */       
/* 333 */       if (Game.menuManager.getVisibleInGame_PopUp()) {
/* 334 */         Game.menuManager.setVisibleInGame_PopUp(false);
/*     */       }
/*     */       
/* 337 */       if (Game.menuManager.getVisibleInGame_Right()) {
/* 338 */         Game.menuManager.rebuildInGame_Right();
/*     */       }
/*     */       
/* 341 */       if (Game.menuManager.getVisibleInGame_Notifications()) {
/* 342 */         Game.menuManager.rebuildInGame_Notifications();
/*     */       }
/* 344 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 349 */       ButtonTopDate.updateMaxWidth();
/* 350 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 355 */       if (Game.menuManager.getVisibleInGame_Civ()) {
/* 356 */         Game.menuManager.setVisibleInGame_Civ(false);
/*     */       }
/* 358 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 363 */       if (Game.menuManager.getVisibleInGame_Court()) {
/* 364 */         Game.menuManager.setVisibleInGame_Court(false);
/*     */       }
/* 366 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void play() {
/* 372 */     logStartStep("begin");
/*     */     if (SteamMultiManager.lobbyData != null) {
/*     */       Game.FOG_OF_WAR = SteamMultiManager.lobbyData.FOG_OF_WAR;
/*     */       Game.difficultyID = SteamMultiManager.lobbyData.difficulty;
/*     */     }
/*     */     try {
/*     */       if (Game.menuManager.getColorPicker().getVisible()) {
/*     */         Game.menuManager.getColorPicker().hideColorPicker();
/*     */       }
/*     */     } catch (Throwable ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */     logStartStep("clear player data");
/*     */     try { clearPlayerData(); } catch (Throwable ex) { CFG.LOG("[NewGame.play] clearPlayerData failed, continuing."); CFG.exceptionStack(ex); }
/*     */     GameThread_Events.THREAD_TURN_ID = Game_Calendar.TURN_ID;
/*     */     ensurePlayableCivForStart();
/*     */     if (Game.SPECTATOR_MODE && isValidPlayableCiv(Game.player.iCivID)) {
/*     */       Game.SPECTATOR_MODE = false;
/*     */       CFG.LOG("[NewGame.play] Spectator mode disabled for selected multiplayer civ: " + Game.player.iCivID);
/*     */     }
/*     */     if (Game.SPECTATOR_MODE) {
/*     */       Game.player.iCivID = 0;
/*     */     } else {
/*     */       ensurePlayableCivForStart();
/*     */     }
/*     */     if (!Game.SPECTATOR_MODE && !isValidPlayableCiv(Game.player.iCivID)) {
/*     */       throw new IllegalStateException("Invalid player civilization for game start: " + Game.player.iCivID);
/*     */     }
/*     */     logStartStep("stats init");
/*     */     try { Game.player.playerStats.initStartingData(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try { Game.stats.loadStats(Game.getCiv(Game.player.iCivID).getCivTag(), true); } catch (Throwable ex) { CFG.LOG("[NewGame.play] stats load failed, continuing."); CFG.exceptionStack(ex); }
/*     */     initNewGame();
/*     */     try { Game.player.addMessage((PMessage)new PMessage_ChooseRivals(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS)); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try {
/*     */       CFG.LOG("[NewGame.play] setViewID IN_GAME begin");
/*     */       Game.menuManager.setViewID(View.IN_GAME);
/*     */       CFG.LOG("[NewGame.play] setViewID IN_GAME ok");
/*     */     } catch (Throwable ex) {
/*     */       CFG.LOG("[NewGame.play] setViewID failed, trying setViewIDWithoutAnimation.");
/*     */       CFG.exceptionStack(ex);
/*     */       Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/*     */     }
/*     */     try { Game.menuManager.rebuildInGame_Messages(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try { Game.menuManager.rebuildInGame_Wars(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try { Game.menuManager.setOrderOfMenu_InGame(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     try {
/*     */       if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DEFAULT) {
/*     */         Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */       }
/*     */     } catch (Throwable ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */     try { ProvinceDraw.updateDrawExtraDetails(); } catch (Throwable ex) { CFG.exceptionStack(ex); }
/*     */     logStartStep("completed");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\NewGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
