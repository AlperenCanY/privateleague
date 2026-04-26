/*      */ package aoc.kingdoms.lukasz.menus;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.events.EventsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Build.AI_Build;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Missions.MissionTree;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsDesktop;
/*      */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsProvince;
/*      */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*      */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*      */ import aoc.kingdoms.lukasz.map.LawsManager;
/*      */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.RulersManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.HREManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*      */ import aoc.kingdoms.lukasz.map.map.MapBG;
/*      */ import aoc.kingdoms.lukasz.map.map.Ship.ShipManager;
/*      */ import aoc.kingdoms.lukasz.map.plague.PlagueManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorder;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceNamesManager;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.MessageButton;
/*      */ import aoc.kingdoms.lukasz.menu_element.MessageWar;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyIcon;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.Pixmap;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import com.badlogic.gdx.utils.Json;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class InitGame
/*      */   extends Menu
/*      */ {
/*   62 */   public String loadingName = "";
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
/*   76 */   public static Image background = null;
/*   77 */   public static int backgroundID = -1;
/*   78 */   public static int backgroundSize = 1; public static int backgroundWidth;
/*   79 */   public static int backgroundHeight = -1;
/*      */   
/*   81 */   public static int iStepID = 0;
/*   82 */   public static int iNumOfSteps = 153;
/*   83 */   public static int numOfProvincesBGToLoad = 60; private boolean justOnce; public int takeABreak; public boolean reloadBoldFont;
/*      */   
/*   85 */   public InitGame() { this.justOnce = true;
/*      */     
/*   87 */     this.takeABreak = 0;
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
/*  165 */     this.reloadBoldFont = false; List<MenuElement> menuElements = new ArrayList<>(); initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true); numOfProvincesBGToLoad = CFG.isDesktop() ? GameValues.value.LOADING_NUM_OF_PROVINCES_PC : GameValues.value.LOADING_NUM_OF_PROVINCES_MOBILE; }
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) { initGame(); if (background != null) { oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F)); Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT); oSB.setColor(new Color(1.0F, 1.0F, 1.0F, iStepID / (iNumOfSteps + (Game.map.getActiveMap_MapData()).mapData.NumOfProvinces) * 0.25F)); background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - backgroundHeight) / 2, backgroundWidth, backgroundHeight); oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.95F + iStepID / (iNumOfSteps + (Game.map.getActiveMap_MapData()).mapData.NumOfProvinces) * 0.05F)); oSB.setShader(Renderer.shaderAlpha); background.getTexture().bind(1); Gdx.gl.glActiveTexture(33984); Images.gradientXY.draw(oSB, getPosX() + (CFG.GAME_WIDTH - backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - backgroundHeight) / 2 + iTranslateY, backgroundWidth, backgroundHeight); oSB.flush(); oSB.setShader(Renderer.shaderDefault); oSB.setColor(Color.WHITE); }  oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F)); ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3); ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true); oSB.setColor(Color.WHITE); super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus); if (iStepID > 8) { Renderer.drawLoading(oSB, iTranslateX, iTranslateY, 0.12F + 0.88F * iStepID / (iNumOfSteps + (Game.map.getActiveMap_MapData()).mapData.NumOfProvinces)); Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.loadingName, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, new Color(1.0F, 1.0F, 1.0F, 0.15F)); }  }
/*      */   public static final void loadBackground() { if (background != null) { background.dispose(); background = null; }
/*      */      for (int i = 0; i < 5; i++) { int newID = Game.oR.nextInt(backgroundSize); if (newID != backgroundID) { backgroundID = newID; break; }
/*      */        }
/*  170 */      background = new Image(ImageManager.loadTexture_RGB888("ui/loading/" + backgroundID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge); float fScale = Math.max(CFG.GAME_WIDTH / background.getWidth(), CFG.GAME_HEIGHT / background.getHeight()); backgroundWidth = (int)(background.getWidth() * fScale); backgroundHeight = (int)(background.getHeight() * fScale); } public void initGame() { if (this.takeABreak > 0) {
/*  171 */       this.takeABreak--;
/*      */       
/*      */       return;
/*      */     } 
/*      */     try {
/*  176 */       if (iStepID == 0) {
/*  177 */         Game.gameThreadUpdate.start();
/*      */         
/*      */         try {
/*  180 */           FileHandle tempFileT = FileManager.loadFile("ui/loading/numberOfImages.txt");
/*  181 */           backgroundSize = Integer.parseInt(tempFileT.readString());
/*  182 */         } catch (GdxRuntimeException ex) {
/*  183 */           CFG.exceptionStack((Throwable)ex);
/*      */         } 
/*      */         
/*  186 */         loadBackground();
/*      */         
/*  188 */         setLoadText("Loading");
/*      */       }
/*  190 */       else if (iStepID == 1) {
/*  191 */         Renderer.clearFonts();
/*      */         
/*  193 */         Renderer.charset = Game.lang.get("charset");
/*      */         
/*  195 */         Renderer.loadFont(Game.lang.get("font"), Game.lang.get("charset"), Game.settingsManager.FONT_MAIN_SIZE);
/*  196 */         CFG.FONT_BOLD = Renderer.fontMain.size() - 1;
/*      */       }
/*  198 */       else if (iStepID == 2) {
/*  199 */         loadImagesInit();
/*      */         
/*  201 */         if (Game.settingsManager.LANGUAGE_TAG == null) {
/*  202 */           iStepID++;
/*      */           
/*  204 */           this.reloadBoldFont = true;
/*      */           
/*  206 */           Game.menuManager.setViewIDWithoutAnimation(View.INIT_GAME_MENU_LANGUAGE);
/*      */           
/*      */           return;
/*      */         } 
/*  210 */       } else if (iStepID == 3) {
/*  211 */         if (Game.map.lMaps.size() > 1) {
/*  212 */           iStepID++;
/*      */           
/*  214 */           Game.menuManager.setViewIDWithoutAnimation(View.INIT_GAME_MENU_SELECT_MAP);
/*      */ 
/*      */           
/*      */           return;
/*      */         } 
/*  219 */       } else if (iStepID == 4) {
/*  220 */         if (this.reloadBoldFont && Game.settingsManager.LANGUAGE_TAG.length() > 0) {
/*  221 */           Renderer.clearFonts();
/*      */           
/*  223 */           Renderer.charset = Game.lang.get("charset");
/*      */           
/*  225 */           Renderer.loadFont(Game.lang.get("font"), Game.lang.get("charset"), Game.settingsManager.FONT_MAIN_SIZE);
/*  226 */           CFG.FONT_BOLD = Renderer.fontMain.size() - 1;
/*      */         } 
/*      */         
/*  229 */         GameValues.init();
/*      */       }
/*  231 */       else if (iStepID == 5) {
/*  232 */         Renderer.loadFont(Game.lang.get("font2"), Game.lang.get("charset"), Game.settingsManager.FONT_MAIN_SIZE);
/*  233 */         CFG.FONT_REGULAR = Renderer.fontMain.size() - 1;
/*      */         
/*  235 */         this.takeABreak = 2;
/*      */       }
/*  237 */       else if (iStepID == 6) {
/*  238 */         Renderer.loadFont(Game.lang.get("font"), Game.lang.get("charset"), (int)Math.floor((Game.settingsManager.FONT_MAIN_SIZE * 0.9F)));
/*  239 */         CFG.FONT_BOLD_SMALL = Renderer.fontMain.size() - 1;
/*      */         
/*  241 */         this.takeABreak = 2;
/*      */       }
/*  243 */       else if (iStepID == 7) {
/*  244 */         Renderer.loadFont(Game.lang.get("fontArmy"), "0123456789.,+-/*?" + GameValues.fog.TEXT_UNKNOWN_ARMIES, (Game.settingsManager.FONT_ARMY_SIZE < 0) ? (loadArmy_Default() ? GameValues.value.DEFAULT_FONT_ARMY_SIZE : GameValues.value.DEFAULT_FONT_ARMY_SIZE_2) : Game.settingsManager.FONT_ARMY_SIZE);
/*  245 */         CFG.FONT_ARMY = Renderer.fontMain.size() - 1;
/*      */         
/*  247 */         Renderer.loadFontArmy_GlyphLayout(Game.lang.get("fontArmy"), "0123456789.,+-/*?" + GameValues.fog.TEXT_UNKNOWN_ARMIES, (Game.settingsManager.FONT_ARMY_SIZE < 0) ? (loadArmy_Default() ? GameValues.value.DEFAULT_FONT_ARMY_SIZE : GameValues.value.DEFAULT_FONT_ARMY_SIZE_2) : Game.settingsManager.FONT_ARMY_SIZE);
/*      */         
/*  249 */         this.takeABreak = 1;
/*      */       }
/*  251 */       else if (iStepID == 8) {
/*  252 */         Renderer.loadFont(Game.lang.get("font4"), Game.lang.get("charset"), 15);
/*  253 */         CFG.FONT_CITIES = Renderer.fontMain.size() - 1;
/*      */         
/*  255 */         this.takeABreak = 2;
/*      */       }
/*  257 */       else if (iStepID == 9) {
/*  258 */         Renderer.loadFont(Game.lang.get("font2"), Game.lang.get("charset"), (int)Math.floor((Game.settingsManager.FONT_MAIN_SIZE * 0.9F)));
/*  259 */         CFG.FONT_REGULAR_SMALL = Renderer.fontMain.size() - 1;
/*      */         
/*  261 */         Renderer.loadFont_UpdateTextHeight();
/*  262 */         Renderer.loadFont_UpdateTextHeightSmall();
/*      */         
/*  264 */         this.takeABreak = 2;
/*      */         
/*  266 */         setLoadText("Loading");
/*      */       }
/*  268 */       else if (iStepID == 10) {
/*  269 */         Game.menuManager.initColorPicker();
/*      */         
/*  271 */         Game.lang.loadModsLanguages((Game.settingsManager.LANGUAGE_TAG == null) ? "" : Game.settingsManager.LANGUAGE_TAG);
/*      */       }
/*  273 */       else if (iStepID == 11) {
/*  274 */         Game.loadAiValues();
/*      */         
/*  276 */         setLoadText("Loading Fonts");
/*      */       }
/*  278 */       else if (iStepID == 12) {
/*  279 */         Renderer.loadFontBorder(Game.lang.get("fontCivNames"), Game.lang.get("charset2"));
/*      */         
/*  281 */         this.takeABreak = 2;
/*      */         
/*  283 */         setLoadText("Loading Fonts");
/*      */       }
/*  285 */       else if (iStepID == 13) {
/*  286 */         Game.menuManager.dialogMenu = new Dialog();
/*      */         
/*  288 */         setLoadText("Loading");
/*      */       }
/*  290 */       else if (iStepID == 14) {
/*  291 */         ProvinceBorder.updateDrawCivBorder();
/*  292 */         ProvinceNamesManager.updateDrawProvinceNames();
/*  293 */         setLoadText("Loading");
/*      */       }
/*  295 */       else if (iStepID == 15) {
/*  296 */         SettingsProvince.init(Game.settingsManager.SETTINGS_PROVINCE_BORDER);
/*  297 */         Game.mapCities.updateCitiesInGame();
/*  298 */         Game.mapCities.updateCapitalCityName();
/*      */         
/*  300 */         Game.loadCursor(false);
/*      */         
/*  302 */         setLoadText("Loading Game Values");
/*      */       
/*      */       }
/*  305 */       else if (iStepID == 16) {
/*      */         
/*  307 */         setLoadText("Loading Map BG");
/*      */       }
/*  309 */       else if (iStepID == 17) {
/*  310 */         Game.mapBG.loadMapBG_Begin();
/*      */         
/*  312 */         setLoadText("Loading Map BG #1");
/*      */       }
/*  314 */       else if (iStepID == 18) {
/*  315 */         if (Game.mapBG.loadMapBG()) {
/*  316 */           setLoadText("Loading Map BG #" + (MapBG.loadMapBG_FileID + 1));
/*      */           
/*      */           return;
/*      */         } 
/*  320 */       } else if (iStepID == 19) {
/*  321 */         Game.mapBG.loadMapBG_End();
/*      */       }
/*  323 */       else if (iStepID == 20) {
/*      */         
/*  325 */         setLoadText("Loading");
/*      */       }
/*  327 */       else if (iStepID == 21) {
/*  328 */         if (CFG.isDesktop()) {
/*  329 */           SettingsDesktop.readConfig();
/*      */         }
/*      */         
/*  332 */         setLoadText("Loading");
/*      */       }
/*  334 */       else if (iStepID == 22) {
/*  335 */         MapBG.loadMapBG_FileID = 0;
/*      */         
/*  337 */         setLoadText("Loading Map BG2");
/*      */       }
/*  339 */       else if (iStepID == 23) {
/*  340 */         if (Game.mapBG.loadMapBG_ZoomOut()) {
/*  341 */           setLoadText("Loading Map BG2 #" + (MapBG.loadMapBG_FileID + 1));
/*      */           
/*      */           return;
/*      */         } 
/*  345 */         setLoadText("Loading Map");
/*      */       }
/*  347 */       else if (iStepID == 24) {
/*  348 */         Game.mapBG.loadMapBG_ZoomOut_End();
/*      */         
/*  350 */         setLoadText("Loading Map");
/*      */       }
/*  352 */       else if (iStepID == 25) {
/*  353 */         Game.mapBG.loadMapBorder();
/*      */         
/*  355 */         setLoadText("Loading Map");
/*      */       }
/*  357 */       else if (iStepID == 26) {
/*  358 */         Game.mapBG.loadMinimap();
/*      */         
/*  360 */         setLoadText("Loading");
/*      */       }
/*  362 */       else if (iStepID == 27) {
/*      */         
/*  364 */         setLoadText("Loading");
/*      */       }
/*  366 */       else if (iStepID == 28) {
/*      */         
/*  368 */         setLoadText("Loading");
/*      */       }
/*  370 */       else if (iStepID == 29) {
/*      */         
/*  372 */         setLoadText("Loading Audio");
/*      */       }
/*  374 */       else if (iStepID == 30) {
/*  375 */         Game.soundsManager.loadSounds();
/*      */         
/*  377 */         setLoadText("Loading Audio");
/*      */       }
/*  379 */       else if (iStepID == 31) {
/*  380 */         Game.soundsManager.loadMusic_List();
/*      */         
/*  382 */         setLoadText("Loading Audio");
/*      */       }
/*  384 */       else if (iStepID == 32) {
/*  385 */         Game.ambienceManager.loadSounds();
/*      */         
/*  387 */         setLoadText("Loading Map");
/*      */       }
/*  389 */       else if (iStepID == 33) {
/*  390 */         Game.mapBG.updateWorldMap();
/*      */         
/*  392 */         setLoadText("Loading Continents");
/*      */       }
/*  394 */       else if (iStepID == 34) {
/*  395 */         Game.continents.loadMapContinents();
/*  396 */         Game.geographicalRegions.loadMapGeographicalRegions();
/*      */         
/*  398 */         setLoadText("Loading Province Points");
/*      */       }
/*  400 */       else if (iStepID == 35) {
/*  401 */         if (LoadManager.loadProvincePoints()) {
/*  402 */           setLoadText("Loading Province Points #" + (LoadManager.loadProvincePointsFileID + 1));
/*      */           
/*      */           return;
/*      */         } 
/*  406 */         setLoadText("Loading Overlays #1");
/*      */       }
/*  408 */       else if (iStepID == 36) {
/*  409 */         if (loadMapOverlays()) {
/*  410 */           MapBG.loadMapBG_FileID = 0;
/*  411 */           Game.mapOver.loadOverlay("Overlays.json");
/*      */         } 
/*      */         
/*  414 */         setLoadText("Loading Overlays #1");
/*      */       }
/*  416 */       else if (iStepID == 37) {
/*  417 */         if (loadMapOverlays()) {
/*  418 */           if (Game.mapOver.loadOverlayImages()) {
/*      */             return;
/*      */           }
/*  421 */           MapBG.loadMapBG_FileID = 0;
/*      */         } 
/*      */ 
/*      */         
/*  425 */         setLoadText("Loading Overlays #2");
/*      */       }
/*  427 */       else if (iStepID == 38) {
/*  428 */         if (loadMapOverlays()) {
/*  429 */           if (Game.mapOver.loadOverlayImages_2()) {
/*      */             return;
/*      */           }
/*  432 */           MapBG.loadMapBG_FileID = 0;
/*      */         } 
/*      */ 
/*      */         
/*  436 */         setLoadText("Loading Overlays #2");
/*      */       }
/*  438 */       else if (iStepID == 39) {
/*  439 */         if (loadMapOverlays()) {
/*  440 */           MapBG.loadMapBG_FileID = 0;
/*  441 */           Game.mapOverSea.loadOverlay("OverlaysSea.json");
/*      */         } 
/*      */         
/*  444 */         setLoadText("Loading Overlays #2");
/*      */       }
/*  446 */       else if (iStepID == 40) {
/*  447 */         if (loadMapOverlays()) {
/*  448 */           if (Game.mapOverSea.loadOverlayImages()) {
/*      */             return;
/*      */           }
/*  451 */           MapBG.loadMapBG_FileID = 0;
/*      */         } 
/*      */ 
/*      */         
/*  455 */         setLoadText("Loading Overlays #2");
/*      */       }
/*  457 */       else if (iStepID == 41) {
/*  458 */         if (loadMapOverlays()) {
/*  459 */           if (Game.mapOverSea.loadOverlayImages_2()) {
/*      */             return;
/*      */           }
/*  462 */           MapBG.loadMapBG_FileID = 0;
/*      */         } 
/*      */ 
/*      */         
/*  466 */         setLoadText("Loading Images #1");
/*      */       }
/*  468 */       else if (iStepID == 42) {
/*  469 */         loadImages_1();
/*      */         
/*  471 */         setLoadText("Loading Images #2");
/*      */       }
/*  473 */       else if (iStepID == 43) {
/*  474 */         loadImages_2();
/*      */         
/*  476 */         setLoadText("Loading Images #3");
/*      */       }
/*  478 */       else if (iStepID == 44) {
/*  479 */         loadImages_3();
/*      */         
/*  481 */         setLoadText("Loading Images #4");
/*      */       }
/*  483 */       else if (iStepID == 45) {
/*  484 */         loadImages_4();
/*      */         
/*  486 */         setLoadText("Loading Images #5");
/*      */       }
/*  488 */       else if (iStepID == 46) {
/*  489 */         loadImages_5();
/*      */         
/*  491 */         setLoadText("Loading Images #6");
/*      */       }
/*  493 */       else if (iStepID == 47) {
/*  494 */         loadImages_6();
/*      */         
/*  496 */         setLoadText("Loading Images #7");
/*      */       }
/*  498 */       else if (iStepID == 48) {
/*  499 */         loadImages_7();
/*      */         
/*  501 */         setLoadText("Loading Images #8");
/*      */       }
/*  503 */       else if (iStepID == 49) {
/*  504 */         loadImages_8();
/*  505 */         loadSparks();
/*      */         
/*  507 */         setLoadText("Loading Province Map Data");
/*      */       }
/*  509 */       else if (iStepID == 50) {
/*  510 */         LoadManager.loadProvinceMapData();
/*      */         
/*  512 */         setLoadText("Loading Ages");
/*      */       }
/*  514 */       else if (iStepID == 51) {
/*  515 */         Game.player.fog.initFogOfWar();
/*  516 */         Game.battleManager = new BattleManager();
/*  517 */         Game.gameAges.loadAges();
/*      */         
/*  519 */         setLoadText("Loading Regions");
/*      */       }
/*  521 */       else if (iStepID == 52) {
/*  522 */         Game.regions.loadRegions();
/*      */         
/*  524 */         setLoadText("Loading Terrains");
/*      */       }
/*  526 */       else if (iStepID == 53) {
/*  527 */         Game.terrainManager.loadTerrains();
/*      */         
/*  529 */         setLoadText("Loading Province Border");
/*      */       }
/*  531 */       else if (iStepID == 54) {
/*  532 */         if (LoadManager.loadProvinceBorder()) {
/*  533 */           setLoadText("Loading Province Border #" + (LoadManager.loadProvinceBorderFileID + 1));
/*      */           
/*      */           return;
/*      */         } 
/*  537 */         setLoadText("Loading Neighboring Provinces");
/*      */       }
/*  539 */       else if (iStepID == 55) {
/*  540 */         LoadManager.buildNeighboringProvinces();
/*      */         
/*  542 */         setLoadText("Loading Random Rulers");
/*      */       }
/*  544 */       else if (iStepID == 56) {
/*  545 */         RulersManager.initRandomRulers();
/*      */         
/*  547 */         setLoadText("Loading Religions");
/*      */       }
/*  549 */       else if (iStepID == 57) {
/*  550 */         Game.ideologiesManager.loadIdeologies();
/*      */         
/*  552 */         setLoadText("Loading Religions");
/*      */       }
/*  554 */       else if (iStepID == 58) {
/*  555 */         Game.religionManager.loadReligions();
/*      */         
/*  557 */         setLoadText("Loading Legacies");
/*      */       }
/*  559 */       else if (iStepID == 59) {
/*  560 */         LegacyManager.loadLegacies();
/*      */         
/*  562 */         setLoadText("Loading Laws");
/*      */       }
/*  564 */       else if (iStepID == 60) {
/*  565 */         LawsManager.loadLaws();
/*      */         
/*  567 */         setLoadText("Loading Advantages");
/*      */       }
/*  569 */       else if (iStepID == 61) {
/*  570 */         AdvantagesManager.loadAdvantages();
/*      */         
/*  572 */         setLoadText("Loading Units");
/*      */       }
/*  574 */       else if (iStepID == 62) {
/*  575 */         ArmyManager.loadUnits();
/*      */         
/*  577 */         setLoadText("Loading Buildings");
/*      */       }
/*  579 */       else if (iStepID == 63) {
/*  580 */         BuildingsManager.loadBuildings();
/*  581 */         AI_Build.initBuildings();
/*      */         
/*  583 */         setLoadText("Loading Resources");
/*      */       }
/*  585 */       else if (iStepID == 64) {
/*  586 */         ResourcesManager.loadResources();
/*      */         
/*  588 */         setLoadText("Loading Clouds");
/*      */       }
/*  590 */       else if (iStepID == 65) {
/*  591 */         Game.cloudsAnimation.updateCloudsInterface();
/*  592 */         Game.cloudsAnimation.loadCloudsImages();
/*      */         
/*  594 */         setLoadText("Loading Wonders");
/*      */       }
/*  596 */       else if (iStepID == 66) {
/*  597 */         InGame.initInGame();
/*  598 */         WondersManager.loadWonders();
/*      */         
/*  600 */         setLoadText("Loading Cities Images");
/*      */       }
/*  602 */       else if (iStepID == 67) {
/*  603 */         Game.mapCities.loadCitiesImages();
/*      */         
/*  605 */         setLoadText("Loading Cities");
/*      */       }
/*  607 */       else if (iStepID == 68) {
/*  608 */         Game.mapCities.loadCities();
/*      */         
/*  610 */         setLoadText("Loading Cities");
/*      */       }
/*  612 */       else if (iStepID == 69) {
/*  613 */         Game.mapCities.buildProvinceNames();
/*      */         
/*  615 */         setLoadText("Loading Generals");
/*      */       }
/*  617 */       else if (iStepID == 70) {
/*  618 */         Game.generalManager.loadGenerals();
/*      */         
/*  620 */         setLoadText("Loading Advisors");
/*      */       }
/*  622 */       else if (iStepID == 71) {
/*  623 */         Game.advisorManager.loadAdvisors();
/*      */         
/*  625 */         setLoadText("Loading Scenarios");
/*      */       }
/*  627 */       else if (iStepID == 72) {
/*  628 */         Game.mapScenarios.loadScenarios(true);
/*      */         
/*  630 */         setLoadText("Loading Technology Tree");
/*      */       }
/*  632 */       else if (iStepID == 73) {
/*  633 */         TechnologyTree.loadTechnology();
/*      */         
/*  635 */         setLoadText("Build Data");
/*      */       }
/*  637 */       else if (iStepID == 74) {
/*  638 */         LoadManager.loadProvinceNamesPoints();
/*      */         
/*  640 */         Game.addSimpleTask(new Game.SimpleTask("buildProvNameData")
/*      */             {
/*      */               public void update() {
/*  643 */                 ProvinceNamesManager.buildProvNameData();
/*      */               }
/*      */             });
/*      */         
/*  647 */         setLoadText("Build Data");
/*      */       }
/*  649 */       else if (iStepID == 75) {
/*  650 */         TechnologyTree.buildTechUnlocks();
/*      */         
/*  652 */         setLoadText("Build Data");
/*      */       }
/*  654 */       else if (iStepID == 76) {
/*  655 */         TechnologyTree.buildTechUnlocks_Units();
/*      */         
/*  657 */         setLoadText("Build Data");
/*      */       }
/*  659 */       else if (iStepID == 77) {
/*  660 */         TechnologyTree.buildTechUnlocks_Laws();
/*  661 */         TechnologyTree.buildTechnologiesNames();
/*      */         
/*  663 */         setLoadText("Loading Diseases");
/*      */       }
/*  665 */       else if (iStepID == 78) {
/*  666 */         WondersManager.initProvinceWonders();
/*  667 */         PlagueManager.loadDiseases();
/*      */         
/*  669 */         setLoadText("Build Data");
/*      */       }
/*  671 */       else if (iStepID == 79) {
/*  672 */         EventsManager.loadScenarioEventsTag = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/*  673 */         MissionTree.loadMissions();
/*      */         
/*  675 */         Game.mapBG.updateMinimapResolution();
/*  676 */         Game.mapBG.updatePreviewResolution();
/*      */         
/*  678 */         ButtonFlag.EXTRA_RANDOM = Game.oR.nextInt(10);
/*      */         
/*  680 */         setLoadText("Loading Scenario #1");
/*      */       }
/*  682 */       else if (iStepID == 80) {
/*  683 */         Game.mapScenarios.loadScenario_1();
/*      */         
/*  685 */         setLoadText("Loading Scenario #2 Wasteland");
/*      */       }
/*  687 */       else if (iStepID == 81) {
/*  688 */         Game.mapScenarios.loadScenario_2();
/*      */         
/*  690 */         setLoadText("Loading Scenario #3 Civilizations");
/*      */       }
/*  692 */       else if (iStepID == 82) {
/*  693 */         Game.mapScenarios.loadScenario_3(false);
/*      */         
/*  695 */         setLoadText("Loading Scenario #3A Civilizations Names");
/*      */       }
/*  697 */       else if (iStepID == 83) {
/*  698 */         Game.mapScenarios.loadScenario_3_A();
/*      */         
/*  700 */         setLoadText("Loading Scenario #3B Flags");
/*      */       }
/*  702 */       else if (iStepID == 84) {
/*  703 */         Game.mapScenarios.loadScenario_3_B();
/*      */         
/*  705 */         setLoadText("Loading Scenario #3C Civilization's Provinces");
/*      */       }
/*  707 */       else if (iStepID == 85) {
/*  708 */         Game.mapScenarios.loadScenario_3_C();
/*      */         
/*  710 */         setLoadText("Loading Scenario #4");
/*      */       }
/*  712 */       else if (iStepID == 86) {
/*  713 */         Game.mapScenarios.loadScenario_4();
/*      */         
/*  715 */         setLoadText("Loading Scenario #5");
/*      */       }
/*  717 */       else if (iStepID == 87) {
/*  718 */         Game.mapScenarios.loadScenario_5();
/*      */         
/*  720 */         setLoadText("Loading Scenario #6");
/*      */       }
/*  722 */       else if (iStepID == 88) {
/*  723 */         Game.mapScenarios.loadScenario_6();
/*      */         
/*  725 */         setLoadText("Loading Scenario #7");
/*      */       }
/*  727 */       else if (iStepID == 89) {
/*  728 */         Game.mapScenarios.loadScenario_7();
/*      */         
/*  730 */         setLoadText("Loading Scenario #8");
/*      */       }
/*  732 */       else if (iStepID == 90) {
/*  733 */         Game.mapScenarios.loadScenario_8();
/*      */         
/*  735 */         setLoadText("Loading Scenario #9");
/*      */       }
/*  737 */       else if (iStepID == 91) {
/*  738 */         Game.mapScenarios.loadScenario_9();
/*      */         
/*  740 */         setLoadText("Loading Scenario #10");
/*      */       }
/*  742 */       else if (iStepID == 92) {
/*  743 */         Game.mapScenarios.loadScenario_10();
/*      */         
/*  745 */         setLoadText("Loading Scenario #11");
/*      */       }
/*  747 */       else if (iStepID == 93) {
/*  748 */         Game.mapScenarios.loadScenario_11();
/*      */         
/*  750 */         setLoadText("Loading Scenario #12");
/*      */       }
/*  752 */       else if (iStepID == 94) {
/*  753 */         Game.mapScenarios.loadScenario_12();
/*      */         
/*  755 */         setLoadText("Loading Scenario #13");
/*      */       }
/*  757 */       else if (iStepID == 95) {
/*  758 */         Game.mapScenarios.loadScenario_13();
/*      */         
/*  760 */         setLoadText("Loading Scenario #14");
/*      */       }
/*  762 */       else if (iStepID == 96) {
/*  763 */         Game.mapScenarios.loadScenario_14();
/*      */         
/*  765 */         setLoadText("Loading Scenario #15");
/*      */       }
/*  767 */       else if (iStepID == 97) {
/*  768 */         Game.mapScenarios.loadScenario_15();
/*      */         
/*  770 */         setLoadText("Loading Scenario #16");
/*      */       }
/*  772 */       else if (iStepID == 98) {
/*  773 */         Game.mapScenarios.loadScenario_16();
/*      */         
/*  775 */         setLoadText("Loading Scenario #17");
/*      */       }
/*  777 */       else if (iStepID == 99) {
/*  778 */         Game.mapScenarios.loadScenario_17();
/*      */         
/*  780 */         setLoadText("Loading Scenario #18");
/*      */       }
/*  782 */       else if (iStepID == 100) {
/*  783 */         Game.mapScenarios.loadScenario_18();
/*      */         
/*  785 */         setLoadText("Loading Scenario #19");
/*      */       }
/*  787 */       else if (iStepID == 101) {
/*  788 */         Game.mapScenarios.loadScenario_19();
/*      */         
/*  790 */         setLoadText("Loading Scenario #20");
/*      */       }
/*  792 */       else if (iStepID == 102) {
/*  793 */         Game.mapScenarios.loadScenario_20();
/*      */         
/*  795 */         setLoadText("Loading Scenario #21");
/*      */       }
/*  797 */       else if (iStepID == 103) {
/*  798 */         Game.mapScenarios.loadScenario_21();
/*      */         
/*  800 */         setLoadText("Loading Scenario #22");
/*      */       }
/*  802 */       else if (iStepID == 104) {
/*  803 */         Game.mapScenarios.loadScenario_22();
/*      */         
/*  805 */         setLoadText("Loading Scenario #23");
/*      */       }
/*  807 */       else if (iStepID == 105) {
/*  808 */         Game.mapScenarios.loadScenario_23();
/*      */         
/*  810 */         setLoadText("Loading Scenario #24");
/*      */       }
/*  812 */       else if (iStepID == 106) {
/*  813 */         Game.mapScenarios.loadScenario_24();
/*      */         
/*  815 */         setLoadText("Loading Scenario #25");
/*      */       }
/*  817 */       else if (iStepID == 107) {
/*  818 */         Game.mapScenarios.loadScenario_25(false);
/*      */         
/*  820 */         setLoadText("Loading Scenario #26");
/*      */       }
/*  822 */       else if (iStepID == 108) {
/*  823 */         Game.mapScenarios.loadScenario_26();
/*      */         
/*  825 */         setLoadText("Loading Scenario #27");
/*      */       }
/*  827 */       else if (iStepID == 109) {
/*  828 */         Game.mapScenarios.loadScenario_27();
/*      */         
/*  830 */         setLoadText("Loading Scenario #28");
/*      */       }
/*  832 */       else if (iStepID == 110) {
/*  833 */         Game.mapScenarios.loadScenario_28();
/*      */         
/*  835 */         setLoadText("Loading Scenario #29");
/*      */       }
/*  837 */       else if (iStepID == 111) {
/*  838 */         Game.mapScenarios.loadScenario_29();
/*      */         
/*  840 */         setLoadText("Loading Scenario #30");
/*      */       }
/*  842 */       else if (iStepID == 112) {
/*  843 */         Game.mapScenarios.loadScenario_30();
/*      */         
/*  845 */         setLoadText("Loading Scenario #31");
/*      */       }
/*  847 */       else if (iStepID == 113) {
/*  848 */         Game.mapScenarios.loadScenario_31();
/*      */         
/*  850 */         setLoadText("Loading Scenario #32");
/*      */       }
/*  852 */       else if (iStepID == 114) {
/*  853 */         Game.mapScenarios.loadScenario_32();
/*      */         
/*  855 */         setLoadText("Loading Scenario #33");
/*      */       }
/*  857 */       else if (iStepID == 115) {
/*  858 */         Game.mapScenarios.loadScenario_33();
/*      */         
/*  860 */         setLoadText("Loading Scenario #34");
/*      */       }
/*  862 */       else if (iStepID == 116) {
/*  863 */         Game.mapScenarios.loadScenario_34();
/*      */         
/*  865 */         setLoadText("Loading Scenario #35");
/*      */       }
/*  867 */       else if (iStepID == 117) {
/*  868 */         Game.mapScenarios.loadScenario_35();
/*      */         
/*  870 */         setLoadText("Loading Scenario #36");
/*      */       }
/*  872 */       else if (iStepID == 118) {
/*  873 */         Game.mapScenarios.loadScenario_36(false);
/*      */         
/*  875 */         setLoadText("Loading Scenario #37");
/*      */       }
/*  877 */       else if (iStepID == 119) {
/*  878 */         Game.mapScenarios.loadScenario_37();
/*      */         
/*  880 */         setLoadText("Loading Scenario #38");
/*      */       }
/*  882 */       else if (iStepID == 120) {
/*  883 */         Game.mapScenarios.loadScenario_38(false);
/*      */         
/*  885 */         setLoadText("Loading Scenario #38_2");
/*      */       }
/*  887 */       else if (iStepID == 121) {
/*      */         
/*  889 */         setLoadText("Loading Scenario #39");
/*      */       }
/*  891 */       else if (iStepID == 122) {
/*  892 */         Game.mapScenarios.loadScenario_39(false);
/*      */         
/*  894 */         setLoadText("Loading Scenario #40");
/*      */       }
/*  896 */       else if (iStepID == 123) {
/*  897 */         Game.mapScenarios.loadScenario_40(false);
/*      */         
/*  899 */         setLoadText("Loading Scenario #41");
/*      */       }
/*  901 */       else if (iStepID == 124) {
/*  902 */         Game.mapScenarios.loadScenario_41(false);
/*      */         
/*  904 */         setLoadText("Loading Scenario #42");
/*      */       }
/*  906 */       else if (iStepID == 125) {
/*  907 */         Game.mapScenarios.loadScenario_42();
/*      */         
/*  909 */         setLoadText("Loading Scenario #43");
/*      */       }
/*  911 */       else if (iStepID == 126) {
/*  912 */         Game.mapScenarios.loadScenario_43();
/*      */         
/*  914 */         setLoadText("Loading Scenario #44");
/*      */       }
/*  916 */       else if (iStepID == 127) {
/*  917 */         Game.mapScenarios.loadScenario_44();
/*      */         
/*  919 */         setLoadText("Loading Scenario #45");
/*      */       }
/*  921 */       else if (iStepID == 128) {
/*  922 */         Game.mapScenarios.loadScenario_45();
/*      */         
/*  924 */         setLoadText("Loading Scenario #46");
/*      */       }
/*  926 */       else if (iStepID == 129) {
/*  927 */         Game.mapScenarios.loadScenario_46();
/*      */         
/*  929 */         setLoadText("Loading Scenario #47");
/*      */       }
/*  931 */       else if (iStepID == 130) {
/*  932 */         Game.mapScenarios.loadScenario_47();
/*      */         
/*  934 */         setLoadText("Loading Scenario #48");
/*      */       }
/*  936 */       else if (iStepID == 131) {
/*  937 */         Game.mapScenarios.loadScenario_48();
/*      */         
/*  939 */         setLoadText("Loading Scenario #49");
/*      */       }
/*  941 */       else if (iStepID == 132) {
/*  942 */         Game.mapScenarios.loadScenario_49(false);
/*      */         
/*  944 */         setLoadText("Loading Scenario #50");
/*      */       }
/*  946 */       else if (iStepID == 133) {
/*  947 */         Game.mapScenarios.loadScenario_50(false);
/*      */         
/*  949 */         setLoadText("Loading Scenario #51");
/*      */       }
/*  951 */       else if (iStepID == 134) {
/*  952 */         Game.mapScenarios.loadScenario_51(false);
/*      */         
/*  954 */         setLoadText("Loading Scenario #52");
/*      */       }
/*  956 */       else if (iStepID == 135) {
/*  957 */         Game.mapScenarios.loadScenario_52();
/*      */         
/*  959 */         setLoadText("Loading Scenario #53");
/*      */       }
/*  961 */       else if (iStepID == 136) {
/*  962 */         Game.mapScenarios.loadScenario_53();
/*      */         
/*  964 */         setLoadText("Loading Scenario #54");
/*      */       }
/*  966 */       else if (iStepID == 137) {
/*  967 */         Game.mapScenarios.loadScenario_54();
/*      */         
/*  969 */         setLoadText("Loading Scenario #55");
/*      */       }
/*  971 */       else if (iStepID == 138) {
/*  972 */         Game.mapScenarios.loadScenario_55();
/*      */         
/*  974 */         setLoadText("Loading Scenario #56");
/*      */       }
/*  976 */       else if (iStepID == 139) {
/*  977 */         Game.mapScenarios.loadScenario_56();
/*      */         
/*  979 */         setLoadText("Loading Scenario #57");
/*      */       }
/*  981 */       else if (iStepID == 140) {
/*  982 */         Game.mapScenarios.loadScenario_57();
/*      */         
/*  984 */         setLoadText("Loading Scenario #58");
/*      */       }
/*  986 */       else if (iStepID == 141) {
/*  987 */         Game.mapScenarios.loadScenario_58();
/*      */         
/*  989 */         setLoadText("Loading Scenario #59");
/*      */       }
/*  991 */       else if (iStepID == 142) {
/*      */ 
/*      */ 
/*      */         
/*  995 */         setLoadText("Loading Scenario #60");
/*      */       }
/*  997 */       else if (iStepID == 143) {
/*  998 */         Game.mapScenarios.loadScenario_60();
/*      */         
/* 1000 */         setLoadText("Loading Scenario #61");
/*      */       }
/* 1002 */       else if (iStepID == 144) {
/* 1003 */         Game.mapScenarios.loadScenario_61();
/*      */         
/* 1005 */         setLoadText("Loading Scenario #62 Formable Civilizations");
/*      */       }
/* 1007 */       else if (iStepID == 145) {
/* 1008 */         Game.mapScenarios.loadScenario_62(false);
/*      */         
/* 1010 */         setLoadText("Loading Scenario #63");
/*      */       }
/* 1012 */       else if (iStepID == 146) {
/* 1013 */         Game.mapScenarios.loadScenario_63();
/*      */         
/* 1015 */         setLoadText("Loading Scenario #64");
/*      */       }
/* 1017 */       else if (iStepID == 147) {
/* 1018 */         Game.mapScenarios.loadScenario_64();
/*      */         
/* 1020 */         setLoadText("Loading");
/*      */       }
/* 1022 */       else if (iStepID == 148) {
/* 1023 */         ShipManager.loadShipLines();
/*      */         
/* 1025 */         setLoadText("Loading");
/*      */       }
/* 1027 */       else if (iStepID == 149) {
/* 1028 */         ShipManager.loadShipLines_Provinces();
/*      */         
/* 1030 */         setLoadText("Loading Flags");
/*      */       
/*      */       }
/* 1033 */       else if (iStepID == 150) {
/* 1034 */         Game.flagManager.loadData();
/* 1035 */         Game.flagManager.initFlagEdit();
/*      */         
/* 1037 */         setLoadText("Loading");
/*      */       }
/* 1039 */       else if (iStepID == 151) {
/*      */         
/* 1041 */         setLoadText("Loading Events");
/*      */       }
/* 1043 */       else if (iStepID == 152) {
/* 1044 */         EventsManager.loadScenarioEventsTag = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/*      */         
/* 1046 */         EventsManager.loadEvents();
/* 1047 */         EventsManager.loadEvents_Scenario();
/*      */         
/* 1049 */         setLoadText("Loading HRE");
/*      */       }
/* 1051 */       else if (iStepID == 153) {
/* 1052 */         HREManager.loadReformsImages();
/*      */         
/* 1054 */         setLoadText("Loading Province BG #0");
/*      */       } else {
/* 1056 */         if (iStepID >= 154 && iStepID < 154 + Game.getProvincesSize()) {
/* 1057 */           for (int i = 0; i < numOfProvincesBGToLoad && iStepID < 154 + Game.getProvincesSize(); i++) {
/* 1058 */             Game.loadProvinceBG(iStepID++ - 154);
/*      */           }
/*      */           
/* 1061 */           setLoadText("Loading Province BG #" + (iStepID - 154));
/*      */           
/*      */           return;
/*      */         } 
/*      */         
/* 1066 */         if (this.justOnce) {
/* 1067 */           Game.mapScale.setEnableScaling(true);
/*      */           
/* 1069 */           Game.setUpdateProvincesInView(true);
/* 1070 */           CivilizationRegionsManager.updateRegionsInView = true;
/* 1071 */           Game.menuManager.setViewID(View.MAINMENU);
/* 1072 */           this.justOnce = false;
/*      */           
/* 1074 */           Game.gameThread.start();
/* 1075 */           Game.gameThreadTurns.start();
/* 1076 */           Game.gameThreadEvents.start();
/*      */           
/* 1078 */           Game.gameThreadMultiDefault.start();
/* 1079 */           Game.gameThreadMultiLarge.start();
/* 1080 */           Game.gameThreadMultiCommands.start();
/* 1081 */           Game.gameThreadMultiCommandsLarge.start();
/*      */           
/* 1083 */           Game.soundsManager.playStartMusic();
/*      */           
/* 1085 */           NewGame.setRandomCiv();
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/* 1090 */     } catch (Exception ex) {
/* 1091 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1096 */     iStepID++; }
/*      */   public void setLoadText(String sText) { this.loadingName = sText; }
/*      */   public boolean loadMapOverlays() { return (CFG.isDesktop() || !GameValues.value.MOBILE_DISABLE_MAP_OVERLAYS); }
/*      */   public static boolean loadArmy_Default() { return CFG.isDesktop(); } private final void loadImages_1() {
/* 1100 */     Images.randomCivilizationFlag = ImageManager.addImage("gfx/flagsXH/ran.png");
/*      */     
/* 1102 */     Images.map_border = ImageManager.addImage("gfx/map/mapBorder.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.Repeat);
/* 1103 */     Images.outsideMap = ImageManager.addImage("gfx/map/outsideMap.png", Pixmap.Format.RGB888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/*      */     
/* 1105 */     Images.waves = ImageManager.addImage("gfx/map/waves.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1106 */     Images.click = ImageManager.addImage("gfx/map/click.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/*      */ 
/*      */ 
/*      */     
/* 1110 */     Images.noise = ImageManager.addImage("ui/other/noise.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1111 */     Images.activeSort = ImageManager.addImage("ui/other/activeSort.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/*      */     
/* 1113 */     Images.line_11 = ImageManager.addImage("ui/lines/line_11.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1114 */     Images.line_22 = ImageManager.addImage("ui/lines/line_22.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1115 */     Images.imgLine_32 = ImageManager.loadImage("ui/lines/line_32.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1116 */     Images.line_32 = ImageManager.addImage("ui/lines/line_32.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1117 */     Images.line_33 = ImageManager.addImage("ui/lines/line_33.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1118 */     Images.line_44 = ImageManager.addImage("ui/lines/line_44.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1119 */     Images.line_26 = ImageManager.addImage("ui/lines/line_26.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1120 */     Images.line_62 = ImageManager.addImage("ui/lines/line_62.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/*      */     
/* 1122 */     Images.line_32_vertical = ImageManager.addImage("ui/lines/line_32_vertical.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/*      */     
/* 1124 */     Images.circle_55 = ImageManager.addImage("ui/graph/circle_55.png");
/*      */     
/* 1126 */     Images.mainTitle = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "mainMenu/" + "mainTitle.png");
/* 1127 */     Images.mainBox2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "mainMenu/" + "mainBox2.png");
/*      */     
/* 1129 */     Images.android = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "mainMenu/" + "android.png");
/* 1130 */     Images.app = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "mainMenu/" + "app.png");
/* 1131 */     Images.pc = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "mainMenu/" + "pc.png");
/* 1132 */     Images.yt = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "mainMenu/" + "yt.png");
/*      */     
/* 1134 */     Images.title1Red = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title1Red.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1135 */     Images.title2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1136 */     Images.insideTop = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1137 */     Images.insideBot = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1138 */     Images.newGameOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "newGameOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1139 */     Images.recruitArmyOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "recruitArmyOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1141 */     Images.provinceInfoOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "provinceInfoOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1142 */     Images.provinceInfoOver1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "provinceInfoOver1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1143 */     Images.provinceInfoOver2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "provinceInfoOver2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1144 */     Images.provinceInfoOverCapital = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "provinceInfoOverCapital.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1145 */     Images.provinceInfoNeutralOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "provinceInfoNeutralOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1147 */     Images.civInfoOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "civInfoOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1148 */     Images.rulerOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "rulerOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1149 */     Images.civOptionsOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "civOptionsOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1150 */     Images.budgetOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "budgetOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1151 */     Images.goodsOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "goodsOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1152 */     Images.outlinerOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "outlinerOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1153 */     Images.warViewOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "warViewOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1155 */     Images.title500 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title500.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1156 */     Images.insideTop500 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop500.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1157 */     Images.insideBot500 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot500.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1159 */     Images.title530 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title530.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1160 */     Images.insideTop530 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop530.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1161 */     Images.insideBot530 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot530.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */ 
/*      */     
/* 1164 */     Images.title630 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title630.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1165 */     Images.insideTop630 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop630.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1166 */     Images.insideBot630 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot630.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */   }
/*      */   
/*      */   private final void loadImages_2() {
/* 1170 */     Images.infoBox2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoBox2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1172 */     Images.infoBox = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoBox.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1173 */     Images.infoTop = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoTop.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1174 */     Images.infoBot = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoBot.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1175 */     Images.infoLeft = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoLeft.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1176 */     Images.infoRight = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoRight.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1178 */     Images.infoLegacy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoLegacy.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1179 */     Images.infoCrown = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoCrown.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1180 */     Images.infoTechnology = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoTechnology.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1181 */     Images.infoGeneral = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoGeneral.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1182 */     Images.infoAtomic = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoAtomic.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1183 */     Images.infoAdvantage = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoAdvantage.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1184 */     Images.infoDiplomacy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoDiplomacy.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1185 */     Images.infoWar = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoWar.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1186 */     Images.infoUnrest = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoUnrest.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1188 */     Images.infoTechnology2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoTechnology2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1190 */     Images.messageBG = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "message/" + "messageBG.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1191 */     Images.messageMask = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "message/" + "messageMask.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1192 */     Images.messageOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "message/" + "messageOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1194 */     Images.warBG = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "message/" + "warBG.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1195 */     Images.warMask = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "message/" + "warMask.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1196 */     Images.warOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "message/" + "warOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1198 */     Images.currentSituationBG = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "message/" + "currentSituationBG.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1200 */     Images.infoMaskLeft = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoMaskLeft.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1201 */     Images.infoMaskRight = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "infoBox/" + "infoMaskRight.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1203 */     Images.battleOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "battleOver0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1204 */     Images.battleOver1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "battleOver1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1205 */     Images.battleOver2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "battleOver2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1206 */     Images.battleOver3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "battleOver3.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */ 
/*      */     
/* 1209 */     Images.siegeOver0 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "siegeOver0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1210 */     Images.siegeOver1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "siegeOver1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1211 */     Images.siegeOver2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "siegeOver2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1212 */     Images.siegeOverFort0 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "siegeOverFort0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1213 */     Images.siegeOverFort1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "siegeOverFort1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1214 */     Images.siegeOverFort2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "siegeOverFort2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1216 */     Images.armyCampOver0 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyCampOver0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1217 */     Images.armyCampOver1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyCampOver1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1218 */     Images.armyCampOver2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyCampOver2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1219 */     Images.armyCampOver3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyCampOver3.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1221 */     Images.armyMove0 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyMove0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1222 */     Images.armyMove1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyMove1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1223 */     Images.armyMove2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyMove2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1224 */     Images.armyMove3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyMove3.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1226 */     Images.armyAtSea0 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyAtSea0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1227 */     Images.armyAtSea1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyAtSea1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1228 */     Images.armyAtSea2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyAtSea2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1229 */     Images.armyAtSea3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "armyAtSea3.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */ 
/*      */     
/* 1232 */     Images.title400 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title400.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1233 */     Images.insideTop400 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop400.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1234 */     Images.insideBot400 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot400.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1236 */     Images.title600 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title600.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1237 */     Images.insideTop600 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop600.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1238 */     Images.insideBot600 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot600.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1239 */     Images.insideBot600_2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot600_2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1241 */     Images.title580 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title580.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1242 */     Images.insideTop580 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop580.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1243 */     Images.insideBot580 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot580.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1245 */     Images.title698 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title698.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1246 */     Images.insideTop698 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop698.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1247 */     Images.insideBot698 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot698.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1249 */     Images.title928 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "title928.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1250 */     Images.insideTop928 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTop928.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1251 */     Images.insideBot928 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideBot928.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1253 */     Images.insideTechTree = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "insideTechTree.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1254 */     Images.titleTechTree = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "titleTechTree.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 1255 */     Images.titleTechTreeOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "titleTechTreeOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.Repeat);
/*      */   }
/*      */   
/*      */   public String getArmies_Path() {
/* 1259 */     return loadArmy_Default() ? "army26/" : "army32/";
/*      */   }
/*      */   
/*      */   private final void loadImages_3() {
/* 1263 */     Images.graphBG = ImageManager.addImage("ui/graph/graphBG.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.Repeat);
/*      */     
/* 1265 */     Images.army = ImageManager.addImage("ui/army/" + getArmies_Path() + "army.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1266 */     Images.armyAlly = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyAlly.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1267 */     Images.armyEnemy = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyEnemy.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1269 */     Images.armyPlayer0 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1270 */     Images.armyPlayer1 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1271 */     Images.armyPlayer2 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1272 */     Images.armyPlayer3 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer3.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1273 */     Images.armyPlayer4 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer4.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1274 */     Images.armyPlayer5 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer5.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1275 */     Images.armyPlayer6 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer6.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1276 */     Images.armyPlayer7 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer7.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1277 */     Images.armyPlayer8 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer8.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1278 */     Images.armyPlayer9 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer9.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1279 */     Images.armyPlayer10 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer10.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1280 */     Images.armyPlayer11 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer11.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1281 */     Images.armyPlayer12 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer12.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1282 */     Images.armyPlayer13 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer13.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1283 */     Images.armyPlayer14 = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyPlayer14.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1285 */     Images.terrainSmall = ImageManager.addImage("ui/army/terrainSmall.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1286 */     Images.armyRetreat = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyRetreat.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1288 */     Images.flagCapitalMask = ImageManager.addImage("ui/army/flagCapitalMask.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1289 */     Images.flagCapitalOver = ImageManager.addImage("ui/army/flagCapitalOver.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1290 */     Images.flagCapitalWar = ImageManager.addImage("ui/army/flagCapitalWar_m.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1292 */     Images.flagCapitalMask_s = ImageManager.addImage("ui/army/flagCapitalMask_s.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1293 */     Images.flagCapitalOver_s = ImageManager.addImage("ui/army/flagCapitalOver_s.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1294 */     Images.flagCapitalWar_s = ImageManager.addImage("ui/army/flagCapitalWar_s.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1296 */     Images.flagCapitalMask_l = ImageManager.addImage("ui/army/flagCapitalMask_l.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1297 */     Images.flagCapitalOver_l = ImageManager.addImage("ui/army/flagCapitalOver_l.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1298 */     Images.flagCapitalWar_l = ImageManager.addImage("ui/army/flagCapitalWar_l.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1300 */     Images.flagCapitalOver_Low = ImageManager.addImage("ui/army/flagCapitalOver_Low.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1301 */     Images.flagCapitalOver_s_Low = ImageManager.addImage("ui/army/flagCapitalOver_s_Low.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1302 */     Images.flagCapitalOver_l_Low = ImageManager.addImage("ui/army/flagCapitalOver_l_Low.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1304 */     Images.armyUnitsFrame = ImageManager.addImage("ui/army/armyUnitsFrame.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1306 */     Images.battleIcon0 = ImageManager.addImage("ui/army/" + getArmies_Path() + "battleIcon0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1307 */     Images.battleIcon1 = ImageManager.addImage("ui/army/" + getArmies_Path() + "battleIcon1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1308 */     Images.battleIcon2 = ImageManager.addImage("ui/army/" + getArmies_Path() + "battleIcon2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1309 */     Images.battleIcon3 = ImageManager.addImage("ui/army/" + getArmies_Path() + "battleIcon3.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1310 */     Images.battleIcon4 = ImageManager.addImage("ui/army/" + getArmies_Path() + "battleIcon4.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1311 */     Images.battleIcon5 = ImageManager.addImage("ui/army/" + getArmies_Path() + "battleIcon5.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1313 */     Images.armyLeft = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyLeft.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     int i;
/* 1315 */     for (i = 0; i < GameValues.inGame.ARMY_LEFT_IMAGES + 1; i++) {
/* 1316 */       Images.armyLeft3.add(ImageManager.loadImage("ui/army/" + getArmies_Path() + i + ".png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge));
/*      */     }
/* 1318 */     Images.armyLeft3_Width = ((Image)Images.armyLeft3.get(0)).getWidth();
/*      */     
/* 1320 */     Images.terrainFrame = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "menus/" + "terrainFrame.png");
/*      */     
/* 1322 */     Images.unitsFrame = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "units/" + "unitsFrame.png");
/* 1323 */     Images.unitsFrameSmall = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "units/" + "unitsFrameSmall.png");
/* 1324 */     Images.unitsFrameBattle = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "units/" + "unitsFrameBattle.png");
/* 1325 */     Images.unitsPlus = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "units/" + "unitsPlus.png");
/*      */     
/* 1327 */     Images.battleArmy0 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "units/" + "battleArmy0.png");
/* 1328 */     Images.battleArmy1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "units/" + "battleArmy1.png");
/* 1329 */     Images.battleArmy2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "units/" + "battleArmy2.png");
/*      */     
/* 1331 */     Images.generalFrame = ImageManager.addImage("game/generals/generals/" + CFG.getRescouresPath_Short() + "generalFrame.png");
/* 1332 */     Images.generalFrameBattle = ImageManager.addImage("game/generals/generals/" + CFG.getRescouresPath_Short() + "generalFrameBattle.png");
/*      */     
/* 1334 */     Images.pinnedGeneralMask = ImageManager.addImage("game/generals/generals/" + CFG.getRescouresPath_Short() + "pinnedGeneralMask.png");
/* 1335 */     Images.pinnedGeneralFrame = ImageManager.addImage("game/generals/generals/" + CFG.getRescouresPath_Short() + "pinnedGeneralFrame.png");
/*      */     
/* 1337 */     Images.buildingsFrame = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "buildingsFrame.png");
/* 1338 */     Images.buildingsFrameSmall = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "buildingsFrameSmall.png");
/* 1339 */     Images.buildButton = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "buildButton.png");
/* 1340 */     Images.wonderFrame = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "wonderFrame.png");
/*      */     
/* 1342 */     Images.armyGeneralAcademy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "armyGeneralAcademy.png");
/* 1343 */     Images.armyMilitaryAcademy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "armyMilitaryAcademy.png");
/*      */     
/* 1345 */     Images.buildingMoveCapital = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "buildingMoveCapital.png");
/* 1346 */     Images.nuclearReactor = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "nuclearReactor.png");
/* 1347 */     Images.atomicBomb = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "atomicBomb.png");
/* 1348 */     Images.supremeCourt = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "supremeCourt.png");
/*      */     
/* 1350 */     Images.armyGeneralAcademyBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "armyGeneralAcademyBig.png");
/* 1351 */     Images.armyMilitaryAcademyBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "armyMilitaryAcademyBig.png");
/* 1352 */     Images.supremeCourtBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "supremeCourtBig.png");
/* 1353 */     Images.nuclearReactorBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "nuclearReactorBig.png");
/* 1354 */     Images.atomicBombBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "atomicBombBig.png");
/*      */     
/* 1356 */     for (i = 0; i < GameValues.capital.CAPITAL_IMAGES; i++) {
/* 1357 */       Images.buildingCapital.add(Integer.valueOf(ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "buildingCapital" + i + ".png")));
/* 1358 */       Images.buildingCapitalBig.add(Integer.valueOf(ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buildings/" + "buildingCapitalBig" + i + ".png")));
/*      */     } 
/*      */     
/* 1361 */     loadArmiesFlagData();
/*      */   }
/*      */   
/*      */   private final void loadArmiesFlagData() {
/*      */     try {
/* 1366 */       FileHandle tempFileT = FileManager.loadFile("ui/army/" + getArmies_Path() + "flag.txt");
/* 1367 */       String[] tempSplit = tempFileT.readString().split(";");
/*      */       
/* 1369 */       ProvinceDrawArmy.armyFlagPosX = Integer.parseInt(tempSplit[0]);
/* 1370 */       ProvinceDrawArmy.armyFlagPosY = Integer.parseInt(tempSplit[1]);
/* 1371 */       ProvinceDrawArmy.armyFlagPosWidth = Integer.parseInt(tempSplit[2]);
/* 1372 */       ProvinceDrawArmy.armyFlagPosHeight = Integer.parseInt(tempSplit[3]);
/* 1373 */     } catch (GdxRuntimeException ex) {
/* 1374 */       CFG.exceptionStack((Throwable)ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   private final void loadImages_4() {
/* 1379 */     Images.rulerFrame = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "ruler/" + "rulerFrame.png");
/*      */     
/* 1381 */     Images.capitalLeft = ImageManager.addImage("ui/army/capitalLeft.png");
/* 1382 */     Images.capitalLeftOver = ImageManager.addImage("ui/army/capitalLeftOver.png");
/* 1383 */     Images.capitalRight = ImageManager.addImage("ui/army/capitalRight.png");
/*      */     
/* 1385 */     Images.armyFlag = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyFlag.png");
/* 1386 */     Images.armyMorale = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyMorale.png");
/*      */     
/* 1388 */     Images.unitsFrameMapMask = ImageManager.addImage("ui/army/unitsFrameMapMask.png");
/* 1389 */     Images.unitsFrameMap = ImageManager.addImage("ui/army/unitsFrameMap.png");
/*      */     
/* 1391 */     Images.progressBarFrame = ImageManager.addImage("ui/army/progressBarFrame.png");
/* 1392 */     Images.progressBarFrameMask = ImageManager.addImage("ui/army/progressBarFrameMask.png");
/* 1393 */     Images.progressBarFrame2 = ImageManager.addImage("ui/army/progressBarFrame2.png");
/* 1394 */     Images.progressBarFrame2Mask = ImageManager.addImage("ui/army/progressBarFrame2Mask.png");
/*      */     
/* 1396 */     Images.armyHover = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyHover.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1397 */     Images.armyHoverRight = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyHoverRight.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1398 */     Images.armyActive = ImageManager.addImage("ui/army/" + getArmies_Path() + "armyActive.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1400 */     Images.flag_rect = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "flags/" + "flagRect.png");
/* 1401 */     Images.flagRect2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "flags/" + "flagRect2.png");
/* 1402 */     Images.flagRect2Mask = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "flags/" + "flagRect2Mask.png");
/*      */     
/* 1404 */     Images.titleFlagOver = ImageManager.addImage("ui/other/titleFlagOver.png");
/*      */     
/* 1406 */     CFG.CIV_FLAG_WIDTH = ImageManager.getImage(Images.flag_rect).getWidth();
/* 1407 */     CFG.CIV_FLAG_HEIGHT = ImageManager.getImage(Images.flag_rect).getHeight();
/*      */     
/* 1409 */     Images.flagMaskDefault = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "flags/" + "flagMask.png");
/* 1410 */     Images.flagOverDefault = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "flags/" + "flagOver.png");
/*      */     
/* 1412 */     Images.flagDiplomacyMask = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "flags/" + "flagDiplomacyMask.png");
/* 1413 */     Images.flagDiplomacyOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "flags/" + "flagDiplomacyOver.png");
/* 1414 */     Images.flagDiplomacyArrow = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "flags/" + "flagDiplomacyArrow.png");
/*      */     
/* 1416 */     Images.noAdvisor = ImageManager.addImage("game/advisors/advisors/" + CFG.getRescouresPath_Short() + "noAdvisor.png");
/*      */     
/* 1418 */     Images.moveLine = ImageManager.addImage("gfx/move/moveLine_32px.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */ 
/*      */     
/* 1421 */     Images.wiki = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "wiki.png");
/* 1422 */     Images.defense = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "defense.png");
/* 1423 */     Images.movementSpeed = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "movementSpeed.png");
/* 1424 */     Images.movementCancel = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "movementCancel.png");
/* 1425 */     Images.pin = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "pin.png");
/* 1426 */     Images.attack = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "attack.png");
/* 1427 */     Images.gold = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "gold.png");
/* 1428 */     Images.goldPositive = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "goldPositive.png");
/* 1429 */     Images.goldNegative = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "goldNegative.png");
/* 1430 */     Images.inflation = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "inflation.png");
/* 1431 */     Images.time = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "time.png");
/* 1432 */     Images.nuke = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "nuke.png");
/* 1433 */     Images.ship = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "ship.png");
/* 1434 */     Images.government = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "government.png");
/* 1435 */     Images.law = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "law.png");
/* 1436 */     Images.advantages = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "advantages.png");
/* 1437 */     Images.siege = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "siege.png");
/* 1438 */     Images.fort = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "fort.png");
/* 1439 */     Images.battle = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "battle.png");
/* 1440 */     Images.missions = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "missions.png");
/* 1441 */     Images.encyclopedia = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "encyclopedia.png");
/* 1442 */     Images.upgrade = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "upgrade.png");
/* 1443 */     Images.fortDefense = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "fortDefense.png");
/* 1444 */     Images.fortDefense_2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "fortDefense_2.png");
/* 1445 */     Images.technology = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "technology.png");
/* 1446 */     Images.technology2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "technology2.png");
/* 1447 */     Images.world = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "world.png");
/* 1448 */     Images.message = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "message.png");
/* 1449 */     Images.hre = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "hre.png");
/* 1450 */     Images.hreBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "hreBig.png");
/* 1451 */     Images.invasion = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "invasion.png");
/*      */   }
/*      */   
/*      */   private final void loadImages_5() {
/* 1455 */     Images.heart = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "heart.png");
/* 1456 */     Images.war = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "war.png");
/* 1457 */     Images.warBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "warBig.png");
/* 1458 */     Images.defensivePactBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "defensivePactBig.png");
/* 1459 */     Images.insultBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "insultBig.png");
/* 1460 */     Images.weariness = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "weariness.png");
/* 1461 */     Images.relations = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "relations.png");
/* 1462 */     Images.relationsDown = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "relationsDown.png");
/* 1463 */     Images.relationsUp = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "relationsUp.png");
/* 1464 */     Images.insult = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "insult.png");
/* 1465 */     Images.battleBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "battleBig.png");
/* 1466 */     Images.interveneBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "interveneBig.png");
/*      */     
/* 1468 */     Images.compare = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "compare.png");
/* 1469 */     Images.compareBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "compareBig.png");
/*      */ 
/*      */     
/* 1472 */     Images.intervene = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "intervene.png");
/*      */     
/* 1474 */     Images.nonAggressionBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "nonAggressionBig.png");
/* 1475 */     Images.militaryAccessBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "militaryAccessBig.png");
/* 1476 */     Images.allianceBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "allianceBig.png");
/* 1477 */     Images.rivalsBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "rivalsBig.png");
/* 1478 */     Images.guaranteeIndependenceBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "guaranteeIndependenceBig.png");
/* 1479 */     Images.giftBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "giftBig.png");
/*      */     
/* 1481 */     Images.economyUp = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "economyUp.png");
/* 1482 */     Images.economyDown = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "economyDown.png");
/* 1483 */     Images.economyUp2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "economyUp2.png");
/* 1484 */     Images.economyDown2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "economyDown2.png");
/*      */     
/* 1486 */     Images.tax = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "tax.png");
/* 1487 */     Images.taxUp = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "taxUp.png");
/* 1488 */     Images.council = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "council.png");
/*      */     
/* 1490 */     Images.brush = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "brush.png");
/*      */     
/* 1492 */     Images.victoryPoints = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "victoryPoints.png");
/* 1493 */     Images.rank = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "rank.png");
/* 1494 */     Images.x = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "x.png");
/* 1495 */     Images.v = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "v.png");
/* 1496 */     Images.religion = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "religion.png");
/* 1497 */     Images.swords = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "swords.png");
/* 1498 */     Images.core = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "core.png");
/* 1499 */     Images.warPeace = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "warPeace.png");
/* 1500 */     Images.warPeaceBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "warPeaceBig.png");
/* 1501 */     Images.warDemands = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "warDemands.png");
/* 1502 */     Images.warDemandsBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "warDemandsBig.png");
/* 1503 */     Images.warSurrender = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "warSurrender.png");
/* 1504 */     Images.truce = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "truce.png");
/* 1505 */     Images.spy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "spy.png");
/* 1506 */     Images.spyBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "spyBig.png");
/* 1507 */     Images.frontLine = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "frontLine.png");
/* 1508 */     Images.aggressiveExpansion = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "aggressiveExpansion.png");
/* 1509 */     Images.mercenaries = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "mercenaries.png");
/*      */     
/* 1511 */     Images.sandbox = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "sandbox.png");
/*      */     
/* 1513 */     Images.goldenGold = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "goldenGold.png");
/* 1514 */     Images.goldenGreen = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "goldenGreen.png");
/* 1515 */     Images.goldenBlue = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "goldenBlue.png");
/* 1516 */     Images.stats = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "stats.png");
/*      */     
/* 1518 */     Images.development = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "development.png");
/*      */     
/* 1520 */     Images.rankBronze = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "rankBronze.png");
/* 1521 */     Images.rankSilver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "rankSilver.png");
/* 1522 */     Images.rankGold = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "rankGold.png");
/* 1523 */     Images.rankBlack = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "rankBlack.png");
/*      */     
/* 1525 */     Images.diplomacy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "diplomacy.png");
/* 1526 */     Images.legacy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "legacy.png");
/* 1527 */     Images.corruption = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "corruption.png");
/*      */     
/* 1529 */     Images.disbandArmy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "disbandArmy.png");
/* 1530 */     Images.splitArmy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "splitArmy.png");
/* 1531 */     Images.mergeArmy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "mergeArmy.png");
/* 1532 */     Images.reorganizeArmy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "reorganizeArmy.png");
/*      */     
/* 1534 */     Images.disbandArmy2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "disbandArmy2.png");
/* 1535 */     Images.splitArmy2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "splitArmy2.png");
/* 1536 */     Images.mergeArmy2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "mergeArmy2.png");
/* 1537 */     Images.reorganizeArmy2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "reorganizeArmy2.png");
/*      */     
/* 1539 */     Images.disbandArmy3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "disbandArmy3.png");
/* 1540 */     Images.splitArmy3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "splitArmy3.png");
/* 1541 */     Images.mergeArmy3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "mergeArmy3.png");
/* 1542 */     Images.reorganizeArmy3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "reorganizeArmy3.png");
/*      */     
/* 1544 */     Images.gift = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "gift.png");
/* 1545 */     Images.loan = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "loan.png");
/* 1546 */     Images.nonAggression = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "nonAggression.png");
/* 1547 */     Images.nonAggressionExpired = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "nonAggressionExpired.png");
/* 1548 */     Images.defensivePactExpired = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "defensivePactExpired.png");
/* 1549 */     Images.allianceExpired = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "allianceExpired.png");
/* 1550 */     Images.truceExpired = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "truceExpired.png");
/* 1551 */     Images.militaryAccessExpired = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "militaryAccessExpired.png");
/* 1552 */     Images.guaranteeIndependenceExpired = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "guaranteeIndependenceExpired.png");
/* 1553 */     Images.rivals = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "rivals.png");
/* 1554 */     Images.alliance = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "alliance.png");
/* 1555 */     Images.militaryAccess = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "militaryAccess.png");
/* 1556 */     Images.militaryAccess2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "militaryAccess2.png");
/* 1557 */     Images.guaranteeIndependence = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "guaranteeIndependence.png");
/* 1558 */     Images.buildings = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "buildings.png");
/* 1559 */     Images.construction = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "construction.png");
/* 1560 */     Images.currentSituation = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "currentSituation.png");
/* 1561 */     Images.plunder = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "plunder.png");
/* 1562 */     Images.peace = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "peace.png");
/* 1563 */     Images.disease = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "disease.png");
/* 1564 */     Images.vassal = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "vassal.png");
/* 1565 */     Images.vassalBig = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "vassalBig.png");
/* 1566 */     Images.resourceNone = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "resourceNone.png");
/* 1567 */     Images.skill = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "skill.png");
/*      */     
/* 1569 */     Images.civRank_0 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "civRank_0.png");
/* 1570 */     Images.civRank_1 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "civRank_1.png");
/* 1571 */     Images.civRank_2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "civRank_2.png");
/* 1572 */     Images.civRank_3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "civRank_3.png");
/* 1573 */     Images.civRank_4 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "civRank_4.png");
/* 1574 */     Images.civRank_5 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "civRank_5.png");
/*      */     
/* 1576 */     Images.capital = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "capital.png");
/*      */     
/* 1578 */     Images.stability = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "stability.png");
/* 1579 */     Images.civStability = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "civStability.png");
/*      */     
/* 1581 */     if (ImageManager.getImage(Images.disbandArmy).getWidth() > ButtonArmyIcon.maxWidth) {
/* 1582 */       ButtonArmyIcon.maxWidth = ImageManager.getImage(Images.disbandArmy).getWidth();
/*      */     }
/* 1584 */     if (ImageManager.getImage(Images.splitArmy).getWidth() > ButtonArmyIcon.maxWidth) {
/* 1585 */       ButtonArmyIcon.maxWidth = ImageManager.getImage(Images.splitArmy).getWidth();
/*      */     }
/* 1587 */     if (ImageManager.getImage(Images.mergeArmy).getWidth() > ButtonArmyIcon.maxWidth) {
/* 1588 */       ButtonArmyIcon.maxWidth = ImageManager.getImage(Images.mergeArmy).getWidth();
/*      */     }
/* 1590 */     if (ImageManager.getImage(Images.reorganizeArmy).getWidth() > ButtonArmyIcon.maxWidth) {
/* 1591 */       ButtonArmyIcon.maxWidth = ImageManager.getImage(Images.reorganizeArmy).getWidth();
/*      */     }
/*      */   }
/*      */   
/*      */   private final void loadImages_6() {
/* 1596 */     Images.information = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "information.png");
/*      */ 
/*      */     
/* 1599 */     Images.arrowUpDown = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "minimap/" + "arrowUpDown.png");
/* 1600 */     Images.mapModesTerrain = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "minimap/" + "mapModesTerrain.png");
/* 1601 */     Images.mapModesCivs = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "minimap/" + "mapModesCivs.png");
/* 1602 */     Images.mapModesGoods = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "minimap/" + "mapModesGoods.png");
/* 1603 */     Images.mapModesWonders = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "minimap/" + "mapModesWonders.png");
/* 1604 */     Images.mapModesReligion = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "minimap/" + "mapModesReligion.png");
/* 1605 */     Images.mapModesInfrastructure = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "minimap/" + "mapModesInfrastructure.png");
/*      */ 
/*      */ 
/*      */     
/* 1609 */     Images.buttonPlay = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "buttonPlay.png");
/* 1610 */     Images.buttonPlay2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "buttonPlay2.png");
/*      */     
/* 1612 */     Images.missionMask = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "missionMask.png");
/* 1613 */     Images.missionOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "missionOver.png");
/*      */     
/* 1615 */     Images.techGray = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techGray.png");
/* 1616 */     Images.techBlue = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techBlue.png");
/* 1617 */     Images.techResearched = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techResearched.png");
/* 1618 */     Images.techAvailable = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techAvailable.png");
/* 1619 */     Images.techCorner = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techCorner.png");
/*      */     
/* 1621 */     Images.techOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techOver.png");
/* 1622 */     Images.techMask = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techMask.png");
/* 1623 */     Images.techMaskSquare = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techMaskSquare.png");
/*      */     
/* 1625 */     Images.techBattleWidth = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techBattleWidth.png");
/* 1626 */     Images.techEmpty = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techEmpty.png");
/* 1627 */     Images.techLegacy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techLegacy.png");
/* 1628 */     Images.techGeneral = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techGeneral.png");
/* 1629 */     Images.techDiscipline = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techDiscipline.png");
/* 1630 */     Images.techMorale = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techMorale.png");
/* 1631 */     Images.techDefense = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techDefense.png");
/* 1632 */     Images.techSea = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techSea.png");
/* 1633 */     Images.techNuke = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techNuke.png");
/* 1634 */     Images.techAttack = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "techAttack.png");
/*      */     
/* 1636 */     Images.lawOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "lawOver.png");
/* 1637 */     Images.lawMask = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "lawMask.png");
/*      */     
/* 1639 */     Images.advantagesOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "advantagesOver.png");
/* 1640 */     Images.advantagesSmallOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "advantagesSmallOver.png");
/* 1641 */     Images.advantagesSmallMask = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "advantagesSmallMask.png");
/*      */     
/* 1643 */     Images.progressBar = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "progressBar.png");
/* 1644 */     Images.progressBarOver = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "progressBarOver.png");
/*      */     
/* 1646 */     Images.btnh_close = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "close_h.png");
/*      */ 
/*      */     
/* 1649 */     Images.boxEdge = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "boxEdge.png");
/* 1650 */     Images.boxDetails = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "boxDetails.png");
/*      */     
/* 1652 */     Images.boxBIG = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "bigBox.png");
/* 1653 */     Images.boxBIG_Red = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "bigBoxRed.png");
/*      */     
/* 1655 */     Images.bigBoxCorner = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "bigBoxCorner.png");
/* 1656 */     Images.bigBoxCorner2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "bigBoxCorner2.png");
/*      */     
/* 1658 */     Images.boxSimple = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "boxSimple.png");
/*      */   }
/*      */ 
/*      */   
/*      */   private final void loadImagesInit() {
/* 1663 */     Images.boxTitle = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "boxTitle.png");
/* 1664 */     Images.mainBox = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "mainMenu/" + "mainBox.png");
/*      */     
/* 1666 */     Images.boxBGCorner = ImageManager.addImage("ui/other/boxBGCorner.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1667 */     Images.boxBGLine = ImageManager.addImage("ui/other/boxBGLine.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1668 */     Images.boxBGLineH = ImageManager.addImage("ui/other/boxBGLineH.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 1669 */     Images.boxBGLinePix = ImageManager.addImage("ui/other/boxBGLinePix.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1671 */     Images.buttonGame = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "buttonGame.png");
/* 1672 */     Images.buttonGameH = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "buttonGameH.png");
/*      */     
/* 1674 */     Images.statsBG = ImageManager.loadImage("ui/other/statsBG.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1675 */     Images.statsBG2 = ImageManager.loadImage("ui/other/statsBG2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1676 */     Images.statsRectBG = ImageManager.loadImage("ui/" + CFG.getRescouresPath() + "boxes/" + "statsRectBG.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1677 */     Images.statsRectBGBorder = ImageManager.loadImage("ui/" + CFG.getRescouresPath() + "boxes/" + "statsRectBGBorder.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */   }
/*      */   
/*      */   private final void loadImages_7() {
/* 1681 */     Renderer.boxBGExtraY = ImageManager.getImage(Images.boxBGLine).getWidth();
/*      */     
/* 1683 */     Images.sliderEdge = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "boxes/" + "sliderEdge.png");
/*      */     
/* 1685 */     Images.flagBGClassic = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "flagBG.png");
/* 1686 */     Images.topStatsClassic = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "topStats.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1687 */     Images.topStats2Classic = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "topStats2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1688 */     Images.leftSideBarClassic = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "leftSideBar.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1690 */     Images.flagBGUQ = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "flagBGUQ.png");
/* 1691 */     Images.topStatsUQ = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "topStatsUQ.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1692 */     Images.topStats2UQ = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "topStats2UQ.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1693 */     Images.leftSideBarUQ = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "leftSideBarUQ.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1695 */     Images.flagBG = Images.flagBGClassic;
/* 1696 */     Images.topStats = Images.topStatsClassic;
/* 1697 */     Images.topStats2 = Images.topStats2Classic;
/* 1698 */     Images.leftSideBar = Images.leftSideBarClassic;
/*      */     
/* 1700 */     Images.levelFrame = ImageManager.addImage("ui/level/levelFrame.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/* 1701 */     Images.levelMask = ImageManager.addImage("ui/level/levelMask.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */     
/* 1703 */     Images.play = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "play.png");
/* 1704 */     Images.pause = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "pause.png");
/* 1705 */     Images.plus = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "plus.png");
/* 1706 */     Images.minus = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "minus.png");
/* 1707 */     Images.outliner = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "top/" + "outliner.png");
/*      */     
/* 1709 */     Images.flagBelow = ImageManager.addImage("ui/flag/" + CFG.getRescouresPath_Short() + "flagBelow.png");
/*      */     
/* 1711 */     Images.eventCorner = ImageManager.addImage("game/events/images/" + CFG.getRescouresPath_Short() + "corner.png");
/*      */     
/* 1713 */     FileHandle tempFileT2 = FileManager.loadFile("gfx/map/nuke/numOfImages.txt");
/* 1714 */     int tNukeImages = Integer.parseInt(tempFileT2.readString());
/*      */     
/* 1716 */     for (int i = 0; i < tNukeImages; i++) {
/* 1717 */       Images.nukeImg.add(Integer.valueOf(ImageManager.addImage("gfx/map/nuke/" + i + ".png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat)));
/*      */     }
/*      */     
/* 1720 */     Images.nukeIMGSize = tNukeImages;
/*      */     
/* 1722 */     Json json = new Json();
/* 1723 */     FileHandle file = FileManager.loadFile("ui/flag/Config.json");
/* 1724 */     Game.flagData = (Game.FlagData)json.fromJson(Game.FlagData.class, file);
/*      */     
/* 1726 */     for (int j = 0; j < Game.flagData.NumOfFlags; j++) {
/* 1727 */       Images.flagMask.add(Integer.valueOf(ImageManager.addImage("ui/flag/" + CFG.getRescouresPath_Short() + j + "/flagMask.png")));
/* 1728 */       Images.flagMaskLord.add(Integer.valueOf(ImageManager.addImage("ui/flag/" + CFG.getRescouresPath_Short() + j + "/flagMaskLord.png")));
/* 1729 */       Images.flagOver.add(Integer.valueOf(ImageManager.addImage("ui/flag/" + CFG.getRescouresPath_Short() + j + "/flagOver.png")));
/*      */     } 
/*      */     
/*      */     try {
/* 1733 */       FileHandle tempFileT = FileManager.loadFile("ui/" + CFG.getRescouresPath() + "boxes/" + "boxTitleBorder.txt");
/* 1734 */       Images.boxTitleBORDERWIDTH = Integer.parseInt(tempFileT.readString());
/* 1735 */     } catch (GdxRuntimeException ex) {
/* 1736 */       CFG.exceptionStack((Throwable)ex);
/*      */     } 
/*      */     
/*      */     try {
/* 1740 */       FileHandle tempFileT = FileManager.loadFile("ui/" + CFG.getRescouresPath() + "buttons/" + "buttonPlayPadding.txt");
/* 1741 */       Images.buttonPlayPADDING = Integer.parseInt(tempFileT.readString());
/* 1742 */     } catch (GdxRuntimeException ex) {
/* 1743 */       CFG.exceptionStack((Throwable)ex);
/*      */     } 
/*      */     
/*      */     try {
/* 1747 */       FileHandle tempFileT = FileManager.loadFile("ui/" + CFG.getRescouresPath() + "message/" + "messageMaskY.txt");
/* 1748 */       MessageButton.messageMaskY = Integer.parseInt(tempFileT.readString());
/* 1749 */     } catch (GdxRuntimeException ex) {
/* 1750 */       CFG.exceptionStack((Throwable)ex);
/*      */     } 
/*      */     
/*      */     try {
/* 1754 */       FileHandle tempFileT = FileManager.loadFile("ui/" + CFG.getRescouresPath() + "message/" + "warMaskY.txt");
/* 1755 */       MessageWar.warMaskY = Integer.parseInt(tempFileT.readString());
/* 1756 */     } catch (GdxRuntimeException ex) {
/* 1757 */       CFG.exceptionStack((Throwable)ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   private final void loadImages_8() {
/* 1762 */     Images.build = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "build.png");
/* 1763 */     Images.dice = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "dice.png");
/* 1764 */     Images.manpower = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpower.png");
/* 1765 */     Images.manpower2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpower2.png");
/* 1766 */     Images.manpower3 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpower3.png");
/* 1767 */     Images.manpowerUp = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpowerUp.png");
/* 1768 */     Images.manpower2Up = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpower2Up.png");
/* 1769 */     Images.manpower3Up = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpower3Up.png");
/* 1770 */     Images.manpowerTime = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpowerTime.png");
/* 1771 */     Images.manpower2Time = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpower2Time.png");
/* 1772 */     Images.manpower3Time = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "manpower3Time.png");
/* 1773 */     Images.morale = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "morale.png");
/* 1774 */     Images.population = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "population.png");
/* 1775 */     Images.buildTime = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "builtTime.png");
/* 1776 */     Images.skull = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "skull.png");
/* 1777 */     Images.devastation = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "devastation.png");
/* 1778 */     Images.loot = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "loot.png");
/* 1779 */     Images.general = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "general.png");
/* 1780 */     Images.defensivePact = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "defensivePact.png");
/* 1781 */     Images.armyMaintenance = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "armyMaintenance.png");
/* 1782 */     Images.regimentsLimit = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "regimentsLimit.png");
/* 1783 */     Images.populationGrowth = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "populationGrowth.png");
/* 1784 */     Images.populationUp = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "populationUp.png");
/* 1785 */     Images.economy = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "economy.png");
/* 1786 */     Images.economy2 = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "economy2.png");
/*      */     
/* 1788 */     Images.ai = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "ai.png");
/* 1789 */     Images.revolutionRisk = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "revolutionRisk.png");
/* 1790 */     Images.infrastructure = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "infrastructure.png");
/* 1791 */     Images.infrastructureUp = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "infrastructureUp.png");
/* 1792 */     Images.goods = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "goods.png");
/* 1793 */     Images.provinces = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "provinces.png");
/* 1794 */     Images.console = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "console.png");
/* 1795 */     Images.settings = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "settings.png");
/* 1796 */     Images.save = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "save.png");
/* 1797 */     Images.discipline = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "discipline.png");
/* 1798 */     Images.battleWidth = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "battleWidth.png");
/* 1799 */     Images.retreat = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "retreat.png");
/* 1800 */     Images.center = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "center.png");
/* 1801 */     Images.conqueredCivs = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "icons/" + "conqueredCivs.png");
/*      */     
/* 1803 */     Images.rebelsFlag = ImageManager.addImage("gfx/rebels/flag.png");
/*      */   }
/*      */   
/*      */   private final void loadSparks() {
/*      */     try {
/* 1808 */       FileHandle tempFileT = FileManager.loadFile("gfx/sparks/numberOfImages.txt");
/* 1809 */       Images.SPARKS_SIZE = Integer.parseInt(tempFileT.readString());
/*      */       
/* 1811 */       for (int i = 0; i < Images.SPARKS_SIZE; i++) {
/* 1812 */         Images.sparks.add(ImageManager.loadImage("gfx/sparks/" + i + ".png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat));
/*      */       }
/*      */       
/* 1815 */       Images.sparkWidth = ((Image)Images.sparks.get(0)).getWidth();
/* 1816 */       Images.sparkHeight = ((Image)Images.sparks.get(0)).getHeight();
/* 1817 */     } catch (GdxRuntimeException ex) {
/* 1818 */       CFG.exceptionStack((Throwable)ex);
/*      */     } 
/*      */     
/* 1821 */     Images.SPARKS_SIZE = Images.sparks.size();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\InitGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */