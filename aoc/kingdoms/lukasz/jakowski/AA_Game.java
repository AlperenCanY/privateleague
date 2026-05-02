/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.map.Map;
/*     */ import aoc.kingdoms.lukasz.map.map.MapBG;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.HoverManager;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Renderer;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.ApplicationAdapter;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.InputAdapter;
/*     */ import com.badlogic.gdx.InputProcessor;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.codedisaster.steamworks.SteamAPI;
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
/*     */ public class AA_Game
/*     */   extends ApplicationAdapter
/*     */ {
/*  48 */   private Touch touch = new Touch();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Renderer renderer;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void create() {
/*  59 */     FileManager.initLoadInterface();
/*  60 */     CFG.currentTimeMillis = System.currentTimeMillis();
/*     */     
/*  62 */     this.renderer = new Renderer(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
/*     */     
/*     */     try {
/*  65 */       Game.loadLowSettings();
/*  66 */     } catch (Exception ex) {
/*  67 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/*  71 */       Game.loadSettings();
/*  72 */     } catch (Exception ex) {
/*  73 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  76 */     initUIScale();
/*     */     
/*  78 */     if (CFG.isDesktop()) {
/*  79 */       SteamManager.init();
/*  80 */       SteamManager.loadSubscribedItems();
/*  81 */       if (SteamManager.userStats != null && false) {
/*  82 */         SteamManager.userStats.requestCurrentStats();
/*     */       }
/*     */     } 
/*     */     
/*  84 */     Game.loadLanguage();
/*     */     
/*  86 */     Renderer.loadFont(Game.lang.get("font"), "A", Game.settingsManager.FONT_MAIN_SIZE);
/*  87 */     CFG.FONT_BOLD = Renderer.fontMain.size() - 1;
/*     */     
/*  89 */     initGame();
/*     */     
/*  91 */     initInput();
/*     */     
/*  93 */     CFG.isDesktop = (Gdx.app.getType() == Application.ApplicationType.Desktop);
/*  94 */     CFG.isAndroid = (Gdx.app.getType() == Application.ApplicationType.Android || Gdx.app.getType() == Application.ApplicationType.iOS);
/*  95 */     CFG.isiOS = (Gdx.app.getType() == Application.ApplicationType.iOS);
/*     */     
/*  97 */     ProvinceDraw.updateDrawProvinces();
/*     */     
/*  99 */     CFG.UIScale = CFG.getUIScale();
/*     */     
/* 101 */     Game.mapScale.initDefinedScales();
/*     */   }
/*     */   
/*     */   public void initUIScale() {
/* 105 */     if (Game.settingsManager.UI_SCALE < 0) {
/* 106 */       if (CFG.isAndroid()) {
/* 107 */         CFG.XHDPI = (Gdx.graphics.getPpiX() >= 300.0F || CFG.GAME_WIDTH >= 1200 || CFG.GAME_HEIGHT >= 1200);
/* 108 */         CFG.XXHDPI = (Gdx.graphics.getPpiX() >= 380.0F || CFG.GAME_WIDTH >= 1800 || CFG.GAME_HEIGHT >= 1800);
/*     */       }
/* 110 */       else if (CFG.isDesktop()) {
/* 111 */         CFG.XHDPI = (CFG.GAME_WIDTH >= 2400);
/*     */       }
/*     */     
/*     */     }
/* 115 */     else if (Game.settingsManager.UI_SCALE == 1) {
/* 116 */       CFG.XHDPI = true;
/* 117 */       CFG.XXHDPI = false;
/*     */     }
/* 119 */     else if (Game.settingsManager.UI_SCALE == 2) {
/* 120 */       CFG.XHDPI = false;
/* 121 */       CFG.XXHDPI = true;
/*     */     } else {
/*     */       
/* 124 */       CFG.XHDPI = false;
/* 125 */       CFG.XXHDPI = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void initGame() {
/* 132 */     Game.map = new Map();
/* 133 */     Game.mapBG = new MapBG();
/*     */     
/* 135 */     Game.mapBG.iMapExtraScale = ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.ExtraMapScale;
/* 136 */     Game.mapBG.iMapScale = (int)(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.DefaultMapScale * Game.mapBG.iMapExtraScale);
/*     */     
/* 138 */     Images.imageNotFound = ImageManager.addImage("gfx/imageNotFound.png");
/*     */     
/* 140 */     Images.buttonMenu = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "buttonMenu.png");
/* 141 */     Images.buttonMenuH = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "buttonMenuH.png");
/* 142 */     Images.btn_close = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "buttons/" + "close.png");
/*     */     
/* 144 */     CFG.BUTTON_HEIGHT = ImageManager.getImage(Images.buttonMenu).getHeight();
/* 145 */     CFG.BUTTON_WIDTH = CFG.XXHDPI ? 160 : (CFG.XHDPI ? 120 : 90);
/*     */     
/* 147 */     GameValues.initGameValue();
/*     */     
/* 149 */     CFG.GUI_SCALE = 100.0F * CFG.BUTTON_HEIGHT / 68.0F / 100.0F;
/* 150 */     CFG.PADDING = (int)(GameValues.value.PADDING * (1.0F + ((CFG.GUI_SCALE > 1.0F) ? ((CFG.GUI_SCALE - 1.0F) / 2.0F) : 0.0F)));
/*     */     
/* 152 */     CFG.BUTTON_HEIGHT2 = (int)(CFG.BUTTON_HEIGHT2 * CFG.GUI_SCALE);
/* 153 */     CFG.BUTTON_HEIGHT3 = (int)(CFG.BUTTON_HEIGHT3 * CFG.GUI_SCALE);
/* 154 */     CFG.BUTTON_HEIGHT4 = (int)(CFG.BUTTON_HEIGHT4 * CFG.GUI_SCALE);
/*     */     
/* 156 */     CFG.LEFT_MENU_WIDTH = Math.max(CFG.LEFT_MENU_WIDTH, Math.min(CFG.LEFT_MENU_WIDTH, CFG.GAME_WIDTH / 4));
/* 157 */     CFG.LEFT_MENU_WIDTH = (int)(CFG.LEFT_MENU_WIDTH * CFG.GUI_SCALE);
/*     */     
/* 159 */     CFG.LEFT_MENU_WIDTH2 = Math.max(CFG.LEFT_MENU_WIDTH2, Math.min(CFG.LEFT_MENU_WIDTH2, CFG.GAME_WIDTH / 3));
/* 160 */     CFG.LEFT_MENU_WIDTH2 = (int)(CFG.LEFT_MENU_WIDTH2 * CFG.GUI_SCALE);
/*     */     
/* 162 */     initGame_LoadImages();
/*     */     
/* 164 */     Renderer.pieChartRenderer = new PieChart_Renderer();
/*     */     
/* 166 */     Game.soundsManager = new SoundsManager();
/* 167 */     Game.ambienceManager = new AmbienceManager();
/*     */     
/* 169 */     Game.hoverManager = new HoverManager();
/* 170 */     Game.menuManager = new MenuManager();
/*     */ 
/*     */     
/* 173 */     Game.menuManager.setViewIDWithoutAnimation(View.INIT_GAME_MENU);
/* 174 */     Game.menuManager.initColorPicker();
/*     */     
/* 176 */     Game.animationManager = new AnimationManager();
/* 177 */     Game.animationManager.loadAnimations();
/*     */     
/* 179 */     Game.map.updateWorldMap();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final void initGame_LoadImages() {
/* 185 */     Images.pickerSV = ImageManager.addImage("ui/picker/sv.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 186 */     Images.pickerHUE = ImageManager.addImage("ui/picker/hue.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 187 */     Images.pickerSVPos = ImageManager.addImage("ui/picker/pos.png");
/* 188 */     Images.pickerEdge = ImageManager.addImage("ui/picker/edge.png");
/*     */     
/* 190 */     Images.scroll_position = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "scroll/" + "position.png");
/* 191 */     Images.scroll_position_active = ImageManager.addImage("ui/" + CFG.getRescouresPath() + "scroll/" + "position_active.png");
/*     */     
/* 193 */     Images.patt = ImageManager.addImage("ui/patterns/0.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.Repeat);
/* 194 */     Images.patt2 = ImageManager.addImage("ui/patterns/1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.Repeat);
/* 195 */     Images.patt3 = ImageManager.addImage("ui/patterns/2.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.Repeat);
/* 196 */     Images.patt4 = ImageManager.addImage("ui/patterns/3.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.Repeat);
/* 197 */     Images.pattOccupied = ImageManager.addImage("ui/patterns/4.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Nearest, Texture.TextureWrap.Repeat);
/*     */     
/* 199 */     Images.gradientVertical = ImageManager.addImage("ui/gradients/gradientVertical.png");
/* 200 */     Images.gradientHorizontal = ImageManager.addImage("ui/gradients/gradientHorizontal.png");
/* 201 */     Images.gradientHorizontal2 = ImageManager.addImage("ui/gradients/gradientHorizontal2.png");
/* 202 */     Images.gradientHorizontal3 = ImageManager.addImage("ui/gradients/gradientHorizontal3.png");
/*     */     
/* 204 */     Images.gradientFull = ImageManager.loadImage("ui/gradients/gradientFull.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear);
/*     */     
/* 206 */     Images.gradientFull2 = ImageManager.addImage("ui/gradients/gradientFull2.png");
/* 207 */     Images.gradientXY = ImageManager.loadImage("ui/gradients/gradientXY.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 213 */     Images.gradientXYVertical = ImageManager.addImage("ui/gradients/gradientXYVertical.png");
/*     */ 
/*     */     
/* 216 */     Images.line_32_off1 = ImageManager.loadImage("ui/lines/line_32_off1.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear);
/*     */     
/* 218 */     Images.line_131 = ImageManager.addImage("ui/patterns/line_131.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/* 219 */     Images.line_131_vertical = ImageManager.addImage("ui/patterns/line_131_vertical.png", Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat);
/*     */     
/* 221 */     if (CFG.XXHDPI) {
/* 222 */       Images.logo = ImageManager.addImage("gfx/logo/gameLogo_XXH.png");
/* 223 */     } else if (CFG.XHDPI) {
/* 224 */       Images.logo = ImageManager.addImage("gfx/logo/gameLogo_XH.png");
/*     */     } else {
/*     */       
/* 227 */       Images.logo = ImageManager.addImage("gfx/logo/gameLogo.png");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render() {
/* 236 */     this.renderer.render();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resize(int width, int height) {
/* 243 */     this.renderer.resize(width, height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initInput() {
/* 250 */     Gdx.input.setInputProcessor((InputProcessor)new InputAdapter()
/*     */         {
/*     */           public boolean keyDown(int keycode) {
/* 253 */             return AA_KeyManager.keyDown(keycode);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean keyUp(int keycode) {
/* 258 */             return AA_KeyManager.keyUp(keycode);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean keyTyped(char character) {
/* 263 */             if (Keyboard.keyboardMode && 
/* 264 */               character > '\000') {
/* 265 */               if (character == '\022' || character == '\b') {
/* 266 */                 Keyboard.keyboardAction.delete();
/* 267 */                 Game.hoverManager.resetHoverActive_Menu();
/*     */               }
/* 269 */               else if (character != '\r' && character != '\n' && character != '\t') {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 276 */                 Keyboard.keyboardAction.actionType("" + character);
/*     */                 
/* 278 */                 Game.hoverManager.resetHoverActive_Menu();
/*     */               } 
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 286 */             return false;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean touchDown(int screenX, int screenY, int pointer, int button) {
/* 291 */             Touch.buttonTouch = button;
/*     */             
/* 293 */             Touch.setMousePosXY(screenX, screenY);
/* 294 */             AA_Game.this.touch.actionDown(screenX, screenY, pointer, button);
/* 295 */             return true;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean touchDragged(int screenX, int screenY, int pointer) {
/*     */             try {
/* 301 */               if (!Game.menuManager.getInInitGameMenu() && !Game.menuManager.getInLoadScenario()) {
/* 302 */                 Game.mapScroll.setScrollPos(screenX, screenY);
/*     */                 
/* 304 */                 Touch.setMousePosXY(screenX, screenY);
/* 305 */                 if (Gdx.input.isTouched(1) && pointer == 0) {
/* 306 */                   AA_Game.this.touch.actionMove(Gdx.input.getX(0), Gdx.input.getY(0), Gdx.input.getX(1), Gdx.input.getY(1));
/*     */                 } else {
/* 308 */                   AA_Game.this.touch.actionMove(screenX, screenY, pointer);
/*     */                 } 
/*     */                 
/* 311 */                 if (CFG.brushTool) {
/* 312 */                   AA_Game.this.touch.actionMove_Hover(screenX, screenY);
/*     */                 }
/*     */               } 
/* 315 */             } catch (Exception ex) {
/* 316 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */             
/* 319 */             return true;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean mouseMoved(int screenX, int screenY) {
/* 324 */             Touch.setMousePosXY(screenX, screenY);
/*     */             
/* 326 */             Game.mapEdgeMove.MouseMoved_EdgeMove(screenX, screenY);
/*     */             
/* 328 */             AA_Game.this.touch.actionMove_Hover(screenX, screenY);
/* 329 */             return true;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean touchUp(int screenX, int screenY, int pointer, int button) {
/* 334 */             Touch.setMousePosXY(screenX, screenY);
/*     */             
/* 336 */             AA_Game.this.touch.actionUp(screenX, screenY, pointer, button);
/* 337 */             return true;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean scrolled(float amountX, float amountY) {
/*     */             try {
/* 343 */               if (!Game.menuManager.getInInitGameMenu() && !Game.menuManager.getInLoadScenario()) {
/* 344 */                 return ScrollManager.scrolled((int)(amountX + amountY));
/*     */               }
/* 346 */             } catch (Exception ex) {
/* 347 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */             
/* 350 */             return true;
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/*     */     try {
/* 360 */       if (SteamManager.initSteam || CFG.isDesktop()) {
/* 361 */         SteamManager.steamUGC.dispose();
/* 362 */         SteamManager.steamUtils.dispose();
/* 363 */         SteamManager.userStats.dispose();
/*     */         
/* 365 */         SteamAPI.shutdown();
/*     */       } 
/* 367 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 372 */       this.renderer.dispose();
/* 373 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 378 */       Game.map.dispose();
/* 379 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 384 */       for (int i = 0; i < Game.cloudsAnimation.imageCloud.size(); i++) {
/* 385 */         ((Image)Game.cloudsAnimation.imageCloud.get(i)).dispose();
/*     */       }
/* 387 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 392 */       Game.soundsManager.dispose();
/* 393 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 398 */       InitGame.background.dispose();
/* 399 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 404 */       for (int i = 0; i < ImageManager.images.size(); i++) {
/* 405 */         ImageManager.getImage(i).dispose();
/*     */       }
/* 407 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 412 */       Game.gameThread.running = false;
/* 413 */       Game.gameThread.interrupt();
/* 414 */       Game.gameThread.join();
/* 415 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 420 */       Game.gameThreadUpdate.running = false;
/* 421 */       Game.gameThreadUpdate.interrupt();
/* 422 */       Game.gameThreadUpdate.join();
/* 423 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 428 */       Game.gameThreadTurns.running = false;
/* 429 */       Game.gameThreadTurns.interrupt();
/* 430 */       Game.gameThreadTurns.join();
/* 431 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 436 */       Game.gameThreadEvents.running = false;
/* 437 */       Game.gameThreadEvents.interrupt();
/* 438 */       Game.gameThreadEvents.join();
/* 439 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 444 */       Game.gameThreadMultiDefault.interrupt();
/* 445 */       Game.gameThreadMultiDefault.join();
/* 446 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 451 */       Game.gameThreadMultiLarge.interrupt();
/* 452 */       Game.gameThreadMultiLarge.join();
/* 453 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 458 */       Game.gameThreadMultiCommands.interrupt();
/* 459 */       Game.gameThreadMultiCommands.join();
/* 460 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 465 */       Game.gameThreadMultiCommandsLarge.interrupt();
/* 466 */       Game.gameThreadMultiCommandsLarge.join();
/* 467 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 472 */       Game.lProvinces.clear();
/* 473 */       Game.lProvincesData.clear();
/*     */       
/* 475 */       Game.lProvincesData2.clear();
/* 476 */       Game.lProvincesData3.clear();
/* 477 */       Game.lProvincesData4.clear();
/* 478 */       Game.lProvincesData5.clear();
/* 479 */       Game.lProvincesData6.clear();
/* 480 */       Game.lProvincesData7.clear();
/* 481 */       Game.lProvincesData8.clear();
/* 482 */       Game.lProvincesData9.clear();
/* 483 */       Game.lProvincesData10.clear();
/* 484 */       Game.lProvincesPopulation.clear();
/* 485 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 490 */       for (int i = 0; i < Game.getCivsSize(); i++) {
/* 491 */         ((Civilization)Game.lCivs.get(i)).getFlag().dispose();
/*     */       }
/* 493 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 498 */       Game.lCivs.clear();
/* 499 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 504 */       for (int i = 0; i < BuildingsManager.buildingImages.size(); i++) {
/* 505 */         ((Image)BuildingsManager.buildingImages.get(i)).dispose();
/*     */       }
/* 507 */       BuildingsManager.buildingImages.clear();
/* 508 */       BuildingsManager.buildings.clear();
/* 509 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 514 */       for (int i = 0; i < Game.ideologiesManager.ideologiesImages.size(); i++) {
/* 515 */         ((Image)Game.ideologiesManager.ideologiesImages.get(i)).dispose();
/*     */       }
/* 517 */       Game.ideologiesManager.lIdeologies.clear();
/* 518 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 523 */       for (int i = 0; i < Game.religionManager.religionImages.size(); i++) {
/* 524 */         ((Image)Game.religionManager.religionImages.get(i)).dispose();
/*     */       }
/* 526 */       Game.religionManager.lReligions.clear();
/* 527 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 532 */       for (int i = 0; i < ArmyManager.armyImages.size(); i++) {
/* 533 */         ((Image)ArmyManager.armyImages.get(i)).dispose();
/*     */       }
/*     */       
/* 536 */       ArmyManager.armyImages.clear();
/* 537 */       ArmyManager.lUnitsTypes.clear();
/* 538 */       ArmyManager.lArmy.clear();
/* 539 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 544 */       for (int i = 0; i < LegacyManager.legacyImages.size(); i++) {
/* 545 */         ((Image)LegacyManager.legacyImages.get(i)).dispose();
/*     */       }
/*     */       
/* 548 */       LegacyManager.legacyImages.clear();
/* 549 */       LegacyManager.legacies.clear();
/* 550 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 555 */       for (int i = 0; i < AdvantagesManager.advantagesImages.size(); i++) {
/* 556 */         ((Image)AdvantagesManager.advantagesImages.get(i)).dispose();
/*     */       }
/*     */       
/* 559 */       AdvantagesManager.advantagesImages.clear();
/* 560 */       AdvantagesManager.advantages.clear();
/* 561 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 565 */     super.dispose();
/*     */     
/* 567 */     Gdx.app.exit();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AA_Game.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
