/*     */ package aoc.kingdoms.lukasz.menus;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorFire;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.league.LeagueGifLeaders;
/*     */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Legacies;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapProvinceConnections;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Dialog
/*     */   extends Menu
/*     */ {
/*     */   public static final void setDialogType(DialogType nDialogType) {
/*  38 */     dialogType = nDialogType;
/*     */     
/*  40 */     Game.menuManager.dialogMenu.getMenuElement(0).setClickable(true);
/*  41 */     Game.menuManager.dialogMenu.getMenuElement(1).setClickable(true);
/*     */     
/*     */     try {
/*  44 */       switch (dialogType) {
/*     */         case EXIT_GAME:
/*  46 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("ExitTheGame"));
/*     */           break;
/*     */         
/*     */         case GENERATE_PROVINCE_CONNECTIONS:
/*  50 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("Generate"));
/*     */           break;
/*     */         
/*     */         case GENERATE_SUGGESTED_CIVILIZATIONS:
/*  54 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("GenerateSuggestedCivilizations") + "?");
/*     */           break;
/*     */         
/*     */         case CORE_ALL_PROVINCES:
/*  58 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("AddCore") + ": " + Game.lang.get("AllProvinces") + "?");
/*     */           break;
/*     */         
/*     */         case DELETE_SAVE:
/*  62 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("DeleteSavedGame") + " " + SaveGameManager.deleteSavedGameKey);
/*     */           break;
/*     */         
/*     */         case CONVERT_RELIGION_ALL_PROVINCES:
/*  66 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("ConvertReligion") + ": " + Game.lang.get("AllProvinces") + "?");
/*     */           break;
/*     */         
/*     */         case UNLOCK_LEGACY:
/*  70 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("Unlock") + ": " + Game.lang.get(((LegacyManager.Legacy)LegacyManager.legacies.get(InGame_Legacies.UNLOCK_LEGACY_ID)).Name));
/*     */           break;
/*     */         
/*     */         case REVERSE_WASTELAND:
/*  74 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("Reverse") + "?");
/*     */           break;
/*     */         
/*     */         case EXIT_SCENARIO_EDITOR:
/*  78 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("ExitScenarioEditor") + "?");
/*     */           break;
/*     */         
/*     */         case ESCAPE_TO_MAIN_MENU:
/*  82 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("AreYouSure") + " " + Game.lang.get("ExitToMainMenu") + "?");
/*     */           break;
/*     */         
/*     */         case CREATE_SCENARIO_ASSIGN_CIVILIZATION:
/*  86 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("Select") + " " + Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName() + "?");
/*     */           break;
/*     */         
/*     */         case CREATE_SCENARIO_REMOVE_CIVILIZATION:
/*  90 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("Remove") + " " + Game.getCiv(Game.getProvince(CFG.iCreateScenario_ActiveProvinceID).getCivID()).getCivName() + "?");
/*     */           break;
/*     */         
/*     */         case FIRE_ADVISOR:
/*  94 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("FireAdvisor") + ": " + AdvisorManager.getAdvisorGroupName(InGame_Court.FIRE_ID));
/*     */           break;
/*     */         
/*     */         case GO_TO_LINK:
/*  98 */           Game.menuManager.dialogMenu.getTitle().setText(Game.lang.get("Open") + " " + GO_TO_LINK.substring(0, Math.min(GO_TO_LINK.length(), 30)) + "?");
/*     */           break;
/*     */         case LEAGUE_GIF_LEADERS:
/*     */           Game.menuManager.dialogMenu.getTitle().setText(LeagueGifLeaders.getDialogTitle());
/*     */           break;
/*     */       } 
/* 101 */     } catch (IndexOutOfBoundsException ex) {
/* 102 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 105 */     Game.menuManager.dialogMenu.setVisible(true);
/*     */   }
/*     */   
/*     */   public static final void dialogTrue() {
/* 109 */     MenuElement_Hover.resetAnimation();
/*     */     try {
/*     */       int i;
/* 112 */       switch (dialogType) {
/*     */         case EXIT_GAME:
/* 114 */           System.exit(0);
/*     */           return;
/*     */ 
/*     */         
/*     */         case DELETE_SAVE:
/* 119 */           SaveGameManager.deleteSavedGame(SaveGameManager.deleteSavedGameKey, true);
/*     */           
/* 121 */           if (Game.menuManager.getInLoadGamesList()) {
/* 122 */             Game.menuManager.setViewID(View.LOAD_GAMES_LIST);
/*     */           }
/*     */           return;
/*     */ 
/*     */         
/*     */         case CORE_ALL_PROVINCES:
/* 128 */           for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 129 */             if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).coreCreation == null && !Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).haveACore(Game.player.iCivID)) {
/* 130 */               Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).addCoreCreation();
/*     */             }
/*     */           } 
/*     */           
/* 134 */           Game.menuManager.rebuildInGame_CoreSavePos();
/* 135 */           Game.menuManager.setVisibleInGame_Court(true);
/*     */           
/* 137 */           InGame_Court.lTime = 0L;
/*     */           
/* 139 */           Game.menuManager.addToast(Game.lang.get("Done"));
/*     */           
/* 141 */           Game.player.currSituation.updateCurrentSituation();
/*     */           return;
/*     */         
/*     */         case CONVERT_RELIGION_ALL_PROVINCES:
/* 145 */           for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 146 */             if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).religionConversion == null && Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID()) {
/* 147 */               Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).addReligionConversion();
/*     */             }
/*     */           } 
/*     */           
/* 151 */           Game.menuManager.rebuildInGame_ReligionSavePos();
/* 152 */           Game.menuManager.setVisibleInGame_Court(true);
/*     */           
/* 154 */           InGame_Court.lTime = 0L;
/*     */           
/* 156 */           Game.menuManager.addToast(Game.lang.get("Done"));
/*     */           
/* 158 */           Game.player.currSituation.updateCurrentSituation();
/*     */           return;
/*     */ 
/*     */         
/*     */         case GENERATE_PROVINCE_CONNECTIONS:
/* 163 */           EditorMapProvinceConnections.generateConnections();
/* 164 */           Game.menuManager.addToast(Game.lang.get("Done"));
/*     */           return;
/*     */ 
/*     */         
/*     */         case REVERSE_WASTELAND:
/* 169 */           for (i = 0; i < Game.getProvincesSize(); i++) {
/* 170 */             if (!Game.getProvince(i).getSeaProvince()) {
/* 171 */               if (Game.getProvince(i).getWasteland() < 0) {
/* 172 */                 Game.getProvince(i).setWasteland(0);
/*     */               } else {
/*     */                 
/* 175 */                 Game.getProvince(i).setWasteland(-1);
/*     */               } 
/*     */             }
/*     */           } 
/*     */           
/* 180 */           Game.updateProvincesInView = true;
/*     */           
/* 182 */           Game.menuManager.addToast(Game.lang.get("Done"));
/*     */           return;
/*     */ 
/*     */ 
/*     */         
/*     */         case EXIT_SCENARIO_EDITOR:
/* 188 */           Game.menuManager.setViewID(View.EDITOR_SCENARIOS_LIST);
/*     */           return;
/*     */ 
/*     */         
/*     */         case ESCAPE_TO_MAIN_MENU:
/* 193 */           MainMenu.canContinue = true;
/*     */           
/* 195 */           Game.menuManager.setVisibleInGame_Escape(false);
/* 196 */           Game.menuManager.setViewID(View.MAINMENU);
/*     */           
/*     */           try {
/* 199 */             SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
/* 200 */           } catch (Exception ex) {
/* 201 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */           return;
/*     */ 
/*     */         
/*     */         case CREATE_SCENARIO_ASSIGN_CIVILIZATION:
/* 207 */           CFG.iCreateScenario_AssignProvinces_Civ = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */           return;
/*     */ 
/*     */         
/*     */         case CREATE_SCENARIO_REMOVE_CIVILIZATION:
/* 212 */           Game.menuManager.addToast(new Toast(Game.getCiv(Game.getProvince(CFG.iCreateScenario_ActiveProvinceID).getCivID()).getCivName() + " - " + Game.lang.get("Removed"), CFG.FONT_BOLD, 3500, Colors.HOVER_IMPORTANT));
/*     */           
/* 214 */           Game.removeCivilization(Game.getProvince(CFG.iCreateScenario_ActiveProvinceID).getCivID());
/*     */           
/* 216 */           Game.menuManager.rebuildScenarioCivilizationsList();
/*     */           return;
/*     */         
/*     */         case GO_TO_LINK:
/*     */           try {
/* 221 */             Gdx.net.openURI(GO_TO_LINK);
/*     */           
/*     */           }
/* 224 */           catch (GdxRuntimeException ex) {
/* 225 */             Game.menuManager.addToast(Game.lang.get("Error"));
/*     */           } 
/*     */           return;
/*     */ 
/*     */         
/*     */         case FIRE_ADVISOR:
/* 231 */           if (InGame_Court.FIRE_ID == 0) {
/* 232 */             M_AdvisorFire.requestCommand(Game.player.iCivID, 0);
/*     */           }
/* 234 */           else if (InGame_Court.FIRE_ID == 1) {
/* 235 */             M_AdvisorFire.requestCommand(Game.player.iCivID, 1);
/*     */           }
/* 237 */           else if (InGame_Court.FIRE_ID == 2) {
/* 238 */             M_AdvisorFire.requestCommand(Game.player.iCivID, 2);
/*     */           }
/* 240 */           else if (InGame_Court.FIRE_ID == 3) {
/* 241 */             M_AdvisorFire.requestCommand(Game.player.iCivID, 3);
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 250 */           Game.getCiv(Game.player.iCivID).updateResearchPerMonth();
/* 251 */           Game.getCiv(Game.player.iCivID).updateLegacyPerMonth();
/*     */           
/* 253 */           if (Game.menuManager.getVisibleInGame_Court()) {
/* 254 */             Game.menuManager.rebuildInGame_CourtSavePos();
/* 255 */             Game.menuManager.setVisibleInGame_Court(true);
/* 256 */             InGame_Court.lTime = 0L;
/*     */           } 
/*     */           
/* 259 */           if (Game.menuManager.getVisibleInGame_CivBonuses()) {
/* 260 */             Game.menuManager.rebuildInGame_CivBonuses();
/* 261 */             Game.menuManager.setVisibleInGame_CivBonuses(true);
/* 262 */             InGame_CivBonuses.lTime = 0L;
/*     */           } 
/*     */           return;
/*     */ 
/*     */ 
/*     */         
/*     */         case GENERATE_SUGGESTED_CIVILIZATIONS:
/*     */           return;
/*     */ 
/*     */ 
/*     */         
/*     */         case UNLOCK_LEGACY:
/* 274 */           InGame_Legacies.unlockLegacy();
/*     */           return;
/*     */         case LEAGUE_GIF_LEADERS:
/*     */           LeagueGifLeaders.confirmPendingToggle();
/*     */           return;
/*     */       } 
/*     */ 
/*     */     
/* 279 */     } catch (IndexOutOfBoundsException ex) {
/* 280 */       CFG.exceptionStack(ex);
/* 281 */     } catch (NullPointerException ex) {
/* 282 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void dialogFalse() {
/* 287 */     MenuElement_Hover.resetAnimation();
/*     */     
/* 289 */     switch (dialogType) {
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum DialogType
/*     */   {
/* 299 */     EXIT_GAME,
/* 300 */     PAUSE_GAME,
/*     */     
/* 302 */     FIRE_ADVISOR,
/*     */     
/* 304 */     UNLOCK_LEGACY,
/*     */     
/* 306 */     REVERSE_WASTELAND,
/* 307 */     EXIT_SCENARIO_EDITOR,
/*     */     
/* 309 */     DELETE_SAVE,
/*     */     
/* 311 */     CREATE_SCENARIO_REMOVE_CIVILIZATION,
/* 312 */     GENERATE_PROVINCE_CONNECTIONS,
/*     */     
/* 314 */     GENERATE_SUGGESTED_CIVILIZATIONS,
/*     */     
/* 316 */     CREATE_SCENARIO_ASSIGN_CIVILIZATION,
/*     */     
/* 318 */     ESCAPE_TO_MAIN_MENU,
/*     */     
/* 320 */     CORE_ALL_PROVINCES,
/* 321 */     CONVERT_RELIGION_ALL_PROVINCES,
/*     */     
/* 323 */     GO_TO_LINK,
/*     */     LEAGUE_GIF_LEADERS;
/*     */   }
/*     */   
/* 326 */   public static String GO_TO_LINK = "";
/* 327 */   public static DialogType dialogType = DialogType.EXIT_GAME;
/*     */   
/* 329 */   private int iBackgroundAlpha = 5;
/* 330 */   private int animationStepID = 0;
/*     */   
/*     */   private int animationChangePosY;
/*     */   
/*     */   private boolean closeMenu = false;
/*     */ 
/*     */   
/*     */   public Dialog() {
/* 338 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/* 340 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 4;
/* 341 */     int tWidth = CFG.LEFT_MENU_WIDTH + CFG.LEFT_MENU_WIDTH / 2;
/*     */     
/* 343 */     if (CFG.GAME_WIDTH <= tWidth - CFG.PADDING * 8) {
/* 344 */       tWidth = CFG.GAME_WIDTH - CFG.PADDING * 8;
/*     */     }
/*     */     
/* 347 */     menuElements.add(new Button(Game.lang.get("No"), 0, -1, 0, 0, tWidth / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 350 */             Dialog.this.disableButtons();
/* 351 */             Dialog.dialogFalse();
/* 352 */             Dialog.this.closeMenu();
/*     */           }
/*     */ 
/*     */           
/*     */           protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 357 */             ImageManager.getImage(isActive ? Images.boxBIG_Red : Images.boxBIG).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*     */             
/* 359 */             oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 360 */             Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*     */             
/* 362 */             oSB.setColor(Colors.COLOR_BOX_FRAME);
/* 363 */             ImageManager.getImage(Images.line_32_vertical).draw(oSB, getPosX() + getWidth() - 1 + iTranslateX, getPosY() + iTranslateY, 1, getHeight());
/* 364 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 369 */             return Colors.getColorTopStats(isActive, getIsHovered());
/*     */           }
/*     */         });
/* 372 */     menuElements.add(new Button(Game.lang.get("Yes"), 0, -1, tWidth / 2, 0, tWidth - tWidth / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 375 */             Dialog.this.disableButtons();
/* 376 */             Dialog.dialogTrue();
/* 377 */             Dialog.this.closeMenu();
/*     */           }
/*     */ 
/*     */           
/*     */           protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 382 */             ImageManager.getImage(isActive ? Images.boxBIG_Red : Images.boxBIG).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), true, true);
/*     */             
/* 384 */             oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 385 */             Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 386 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 391 */             return Colors.getColorTopStats(isActive, getIsHovered());
/*     */           }
/*     */         });
/*     */     
/* 395 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), CFG.GAME_WIDTH / 2 - tWidth / 2, CFG.GAME_HEIGHT / 2 - CFG.BUTTON_HEIGHT / 2 - titleHeight / 2, tWidth, CFG.BUTTON_HEIGHT * 2, menuElements, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 400 */     if (this.closeMenu) {
/* 401 */       this.iBackgroundAlpha -= 8;
/*     */       
/* 403 */       if (this.iBackgroundAlpha <= 0) {
/* 404 */         this.iBackgroundAlpha = 0;
/*     */       }
/*     */       
/* 407 */       updateChangePosY();
/*     */     }
/* 409 */     else if (this.iBackgroundAlpha < 75) {
/* 410 */       this.iBackgroundAlpha += 4;
/* 411 */       updateChangePosY();
/*     */     } 
/*     */ 
/*     */     
/* 415 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, this.iBackgroundAlpha / 2.0F / 255.0F));
/* 416 */     Images.pix.draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 420 */     oSB.setColor(Color.WHITE);
/* 421 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, this.animationChangePosY + getPosY() - getTitle().getHeight(), getWidth(), getTitle().getHeight() + CFG.BUTTON_HEIGHT);
/*     */     
/* 423 */     oSB.setColor(new Color(0.0125F, 0.0125F, 0.0125F, this.iBackgroundAlpha * 1.45F / 255.0F));
/* 424 */     ImageManager.getImage(Images.patt).draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 428 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/* 429 */     Images.gradientXY.draw(oSB, 
/* 430 */         getPosX() + iTranslateX, getPosY() - getTitle().getHeight() - Images.gradientXY.getHeight() + this.animationChangePosY, 
/* 431 */         getWidth(), Images.gradientXY.getHeight());
/*     */     
/* 433 */     Images.gradientXY.draw(oSB, 
/* 434 */         getPosX() + iTranslateX, getPosY() + CFG.BUTTON_HEIGHT + this.animationChangePosY, 
/* 435 */         getWidth(), Images.gradientXY.getHeight(), false, true);
/*     */     
/* 437 */     oSB.setColor(Color.WHITE);
/*     */     
/* 439 */     super.draw(oSB, iTranslateX, this.animationChangePosY + iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void updateChangePosY() {
/* 445 */     switch (this.animationStepID) { case 0: case 1:
/*     */       case 12:
/* 447 */         this.animationChangePosY = (int)(this.animationChangePosY - (CFG.GAME_HEIGHT / 2 + getTitle().getHeight()) * 2.5F / 100.0F * (this.closeMenu ? -1 : 1)); break;
/*     */       case 2: case 3: case 10:
/*     */       case 11:
/* 450 */         this.animationChangePosY = (int)(this.animationChangePosY - (CFG.GAME_HEIGHT / 2 + getTitle().getHeight()) * 5.0F / 100.0F * (this.closeMenu ? -1 : 1)); break;
/*     */       case 4: case 5: case 8:
/*     */       case 9:
/* 453 */         this.animationChangePosY = (int)(this.animationChangePosY - (CFG.GAME_HEIGHT / 2 + getTitle().getHeight()) * 10.0F / 100.0F * (this.closeMenu ? -1 : 1)); break;
/*     */       case 6:
/*     */       case 7:
/* 456 */         this.animationChangePosY = (int)(this.animationChangePosY - (CFG.GAME_HEIGHT / 2 + getTitle().getHeight()) * 15.0F / 100.0F * (this.closeMenu ? -1 : 1));
/*     */         break;
/*     */       case 13:
/* 459 */         this.animationChangePosY = 0;
/*     */         break; }
/*     */ 
/*     */     
/* 463 */     if (Renderer.uFPS.iNumOfFPS < 22) {
/* 464 */       this.animationStepID = 13;
/* 465 */       this.animationChangePosY = 0;
/*     */     } 
/*     */     
/* 468 */     if (this.closeMenu && this.animationStepID == 13) {
/* 469 */       this.animationChangePosY = CFG.GAME_HEIGHT;
/* 470 */       setVisible(false);
/*     */     } 
/*     */     
/* 473 */     this.animationStepID++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void disableButtons() {
/* 480 */     getMenuElement(0).setClickable(false);
/* 481 */     getMenuElement(1).setClickable(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void closeMenu() {
/* 486 */     this.closeMenu = true;
/* 487 */     resetAnimation();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setVisible(boolean visible) {
/* 492 */     super.setVisible(visible);
/* 493 */     this.closeMenu = !visible;
/*     */     
/* 495 */     this.iBackgroundAlpha = 5;
/*     */     
/* 497 */     resetAnimation();
/*     */   }
/*     */   
/*     */   private final void resetAnimation() {
/* 501 */     this.animationStepID = 0;
/*     */     
/* 503 */     if (!this.closeMenu)
/* 504 */       this.animationChangePosY = CFG.GAME_HEIGHT / 2 + getTitle().getHeight(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\menus\Dialog.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
