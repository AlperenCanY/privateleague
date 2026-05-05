/*     */ package aoc.kingdoms.lukasz.menus.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSavedGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_PreviewSmall_Multi;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadScenario;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MultiGames
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  43 */   public static long lTime = 0L;
/*     */   
/*  45 */   public static String sSearch = "";
/*     */   
/*     */   public MultiGames() {
/*  48 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  50 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  51 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  53 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  55 */     int menuX = CFG.PADDING * 2;
/*  56 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  58 */     int buttonY = CFG.PADDING * 2;
/*  59 */     int maxIconW = ImageManager.getImage(Images.settings).getWidth() + CFG.PADDING * 2;
/*     */     
/*  61 */     int topButtonW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/*  63 */     menuElements.add(new ButtonGame(Game.lang.get("Back"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, topButtonW, true)
/*     */         {
/*     */           public void actionElement() {
/*  66 */             Game.menuManager.setViewID(View.MAINMENU);
/*     */           }
/*     */         });
/*  69 */     menuElements.add(new ButtonGame(Game.lang.get("Refresh"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + topButtonW, buttonY, topButtonW, true)
/*     */         {
/*     */           public void actionElement() {
/*  72 */             SteamMultiManager.steamMatchmaking.requestLobbyList();
/*     */           }
/*     */         });
/*  75 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  77 */     menuElements.add(new ButtonGame(Game.lang.get("CreateLobby"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  80 */             if (LoadSaveFlow.hasLoadedMultiplayerState()) {
/*  81 */               Game.menuManager.setViewID(View.MULTIPLAYER_CREATE_LOBBY);
/*  82 */             } else if (Game_Calendar.TURN_ID != 1 || Game.reloadScenario || MainMenu.canContinue) {
/*  81 */               Game.reloadScenario = false;
/*     */               
/*  83 */               Menu_LoadScenario.editorMode = false;
/*  84 */               Menu_LoadScenario.goToMenu = View.MULTIPLAYER_CREATE_LOBBY;
/*     */               
/*  86 */               Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */             } else {
/*     */               
/*  89 */               Game.menuManager.setViewID(View.MULTIPLAYER_CREATE_LOBBY);
/*     */             } 
/*     */           }
/*     */         });
/*  93 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  95 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Games"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, CFG.getNumberWithSpaces("" + SteamMultiManager.lobbiesList.size())));
/*  96 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*     */     try {
/*  99 */       menuElements.add(new Text_StaticBG_Write(Game.lang.get("Search") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */           {
/*     */             public String getTextToDraw() {
/* 102 */               return MultiGames.sSearch + Keyboard.getKeyboardVerticalLine();
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 107 */               Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_MULTI_GAMES, MultiGames.sSearch);
/*     */             }
/*     */           });
/* 110 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/* 113 */       if (SteamMultiManager.lobbiesList.isEmpty()) {
/* 114 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 115 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } else {
/*     */         
/* 118 */         for (int j = 0; j < SteamMultiManager.lobbiesList.size(); j++) {
/* 119 */           if (!((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(j)).gameStarted) {
/* 120 */             int scenarioID = -1;
/*     */             
/* 122 */             if (sSearch.length() <= 0 || 
/* 123 */               ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(j)).lobbyName.toLowerCase().indexOf(sSearch.toLowerCase()) >= 0 || ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(j)).lobbyID.toString().toLowerCase().indexOf(sSearch.toLowerCase()) >= 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 128 */               for (int a = 0; a < Game.mapScenarios.SCENARIOS_SIZE; a++) {
/* 129 */                 if (((String)Game.mapScenarios.lScenarios_TagsList.get(a)).equals(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(j)).lobbyScenarioID)) {
/* 130 */                   scenarioID = a;
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/* 135 */               if (scenarioID >= 0) {
/* 136 */                 menuElements.add(new Button_PreviewSmall_Multi(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList
/* 137 */                       .get(j)).lobbyName + " - " + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(j)).lobbyID, ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList
/* 138 */                       .get(j)).lobbyMapID + ": " + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(j)).lobbyScenarioID, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT, scenarioID, ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList
/*     */                       
/* 140 */                       .get(j)).lobbyPlayers + " / " + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(j)).lobbyPlayersMax, j, ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList
/* 141 */                       .get(j)).gameStarted)
/*     */                     {
/*     */                       public void actionElement() {
/* 144 */                         SteamMultiManager.lobbyChat.clear();
/*     */                         
/* 146 */                         int scenarioID = -1;
/* 147 */                         String scenarioTag = ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(getCurrent())).lobbyScenarioID;
/*     */                         
/* 148 */                         for (int i = 0; i < Game.mapScenarios.lScenarios_TagsList.size(); i++) {
/* 149 */                           if (((String)Game.mapScenarios.lScenarios_TagsList.get(i)).equals(scenarioTag)) {
/* 150 */                             scenarioID = i;
/*     */                             
/*     */                             break;
/*     */                           } 
/*     */                         } 
/* 155 */                         if (scenarioID >= 0) {
/* 156 */                           if (((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(getCurrent())).password.length() > 0) {
/* 157 */                             MultiPassword.lobbyID = getCurrent();
/*     */                             
/* 159 */                             Game.menuManager.setViewID(View.MULTIPLAYER_PASSWORD);
/*     */                             
/*     */                             return;
/*     */                           } 
/* 163 */                           if (LoadSaveFlow.needsScenarioReload(scenarioID, scenarioTag)) {
/* 164 */                             Game.scenarioID = scenarioID;
/* 165 */                             Game.reloadScenario = false;
/*     */                             
/* 167 */                             Menu_LoadScenario.editorMode = false;
/* 168 */                             Menu_LoadScenario.goToMenu = View.MULTIPLAYER_LOBBY;
/*     */                             
/* 170 */                             if (SteamMultiManager.steamMatchmaking.getLobbyData(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(getCurrent())).lobbyID, "game_started").equals("0")) {
/* 171 */                               SteamMultiManager.steamMatchmaking.joinLobby(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(getCurrent())).lobbyID);
/* 172 */                               SteamMultiManager.updateIsHost();
/*     */                               
/* 174 */                               Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */                             } else {
/*     */                               
/* 177 */                               Game.menuManager.addToast_Error(Game.lang.get("GamesStarted"), Images.x);
/* 178 */                               SteamMultiManager.steamMatchmaking.requestLobbyList();
/*     */                             
/*     */                             }
/*     */                           
/*     */                           }
/* 183 */                           else if (SteamMultiManager.steamMatchmaking.getLobbyData(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(getCurrent())).lobbyID, "game_started").equals("0")) {
/* 184 */                             SteamMultiManager.steamMatchmaking.joinLobby(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(getCurrent())).lobbyID);
/* 185 */                             Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
/*     */                             
/* 187 */                             SteamMultiManager.updateIsHost();
/*     */                           } else {
/*     */                             
/* 190 */                             Game.menuManager.addToast_Error(Game.lang.get("GamesStarted"), Images.x);
/* 191 */                             SteamMultiManager.steamMatchmaking.requestLobbyList();
/*     */                           }
/*     */                         
/*     */                         } else {
/*     */                           
/* 196 */                           Game.menuManager.addToast_Error(Game.lang.get("Scenario") + ": " + Game.lang.get("NotFound"), Images.x);
/*     */                         } 
/*     */                       }
/*     */                     });
/* 200 */                 buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 206 */         menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("GamesStarted"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 207 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */         
/* 211 */         int startedAdded = 0;
/* 212 */         for (int k = 0; k < SteamMultiManager.lobbiesList.size(); k++) {
/* 213 */           if (((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(k)).gameStarted) {
/* 214 */             int scenarioID = -1;
/*     */             
/* 216 */             if (sSearch.length() <= 0 || 
/* 217 */               ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(k)).lobbyName.toLowerCase().indexOf(sSearch.toLowerCase()) >= 0 || ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(k)).lobbyID.toString().toLowerCase().indexOf(sSearch.toLowerCase()) >= 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 222 */               for (int a = 0; a < Game.mapScenarios.SCENARIOS_SIZE; a++) {
/* 223 */                 if (((String)Game.mapScenarios.lScenarios_TagsList.get(a)).equals(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(k)).lobbyScenarioID)) {
/* 224 */                   scenarioID = a;
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/* 229 */               if (scenarioID >= 0) {
/* 230 */                 startedAdded++;
/*     */                 
/* 232 */                 menuElements.add(new Button_PreviewSmall_Multi(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList
/* 233 */                       .get(k)).lobbyName + " - " + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(k)).lobbyID, ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList
/* 234 */                       .get(k)).lobbyMapID + ": " + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(k)).lobbyScenarioID, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT, scenarioID, ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList
/*     */                       
/* 236 */                       .get(k)).lobbyPlayers + " / " + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(k)).lobbyPlayersMax, k, ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList
/* 237 */                       .get(k)).gameStarted)
/*     */                     {
/*     */                       public void actionElement() {
/* 240 */                         SteamMultiManager.Lobby_MultiData lobby = SteamMultiManager.lobbiesList.get(getCurrent());
/* 241 */                         if (lobby == null) {
/* 242 */                           Game.menuManager.addToast_Error(Game.lang.get("FailedToJoinLobby"), Images.x);
/*     */                           
/*     */                           return;
/*     */                         } 
/* 246 */                         SteamMultiManager.lobbyChat.clear();
/* 247 */                         int scenarioID = -1;
/* 248 */                         String scenarioTag = lobby.lobbyScenarioID;
/*     */                         
/* 250 */                         for (int i = 0; i < Game.mapScenarios.lScenarios_TagsList.size(); i++) {
/* 251 */                           if (((String)Game.mapScenarios.lScenarios_TagsList.get(i)).equals(scenarioTag)) {
/* 252 */                             scenarioID = i;
/*     */                             
/*     */                             break;
/*     */                           } 
/*     */                         } 
/* 257 */                         if (scenarioID < 0) {
/* 258 */                           Game.menuManager.addToast_Error(Game.lang.get("Scenario") + ": " + Game.lang.get("NotFound"), Images.x);
/*     */                           
/*     */                           return;
/*     */                         } 
/* 262 */                         if (LoadSaveFlow.needsScenarioReload(scenarioID, scenarioTag)) {
/* 263 */                           Game.scenarioID = scenarioID;
/* 264 */                           Game.reloadScenario = false;
/* 265 */                           Menu_LoadScenario.editorMode = false;
/* 266 */                           Menu_LoadScenario.goToMenu = View.MULTIPLAYER_LOBBY;
/* 267 */                           SteamMultiManager.steamMatchmaking.joinLobby(lobby.lobbyID);
/* 268 */                           SteamMultiManager.updateIsHost();
/* 269 */                           Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */                           
/*     */                           return;
/*     */                         } 
/* 273 */                         SteamMultiManager.steamMatchmaking.joinLobby(lobby.lobbyID);
/* 274 */                         SteamMultiManager.updateIsHost();
/* 275 */                         Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
/*     */                       }
/*     */                     });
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
/* 276 */                 buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 281 */         if (startedAdded == 0) {
/* 282 */           menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 283 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } 
/*     */       } 
/* 286 */     } catch (Exception ex) {
/* 287 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 290 */     buttonY = 0;
/*     */     
/* 292 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 293 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 294 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 298 */     buttonY = Math.max(buttonY, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT * 4);
/*     */     
/* 300 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 302 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */ 
/*     */     
/* 305 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Multiplayer"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 308 */             return MultiGames.lTime;
/*     */           }
/*     */         }, CFG.GAME_WIDTH / 10, menuY, menuWidth, menuHeight, menuElements, true, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 317 */     oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F));
/* 318 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/* 319 */     oSB.setColor(Color.WHITE);
/*     */     
/* 321 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 323 */     InitGame.background.getTexture().bind(1);
/* 324 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 326 */     ImageManager.getImage(Images.gradientHorizontal2).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 328 */     oSB.flush();
/* 329 */     oSB.setShader(Renderer.shaderDefault);
/*     */ 
/*     */     
/* 332 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 333 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 336 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 337 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 338 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 340 */     oSB.setColor(Color.WHITE);
/*     */     
/* 342 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 348 */     super.setVisible(visible);
/* 349 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Multi\MultiGames.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
