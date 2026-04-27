/*     */ package aoc.kingdoms.lukasz.menus.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2;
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
/*     */ public class MultiPassword
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*  39 */   public static String password = "";
/*     */   
/*  41 */   public static int lobbyID = 0;
/*     */   
/*     */   public MultiPassword() {
/*  44 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  46 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  47 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  49 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  51 */     int menuX = CFG.PADDING * 2;
/*  52 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  54 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  56 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  58 */     menuElements.add(new ButtonGame(Game.lang.get("Back"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  61 */             Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */           }
/*     */         });
/*  64 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  67 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("EnterPassword"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  68 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  74 */     menuElements.add(new ButtonMain(Game.lang.get("Password") + ": ", 1, textPosX, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/*  77 */             return super.getTextToDraw() + MultiPassword.password + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.MULTI_JOIN_LOBBY_PASSWORD) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  82 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.MULTI_JOIN_LOBBY_PASSWORD, MultiPassword.password);
/*     */           }
/*     */         });
/*  85 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/*  89 */     menuElements.add(new Text_Desc2(Game.lang.get("ThisLobbyIsPrivateAndRequiresAPasswordToJoin"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  90 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     menuElements.add(new ButtonGame(Game.lang.get("JoinTheLobby"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*     */             try {
/* 103 */               if (((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(MultiPassword.lobbyID)).password.equals(MultiPassword.password)) {
/* 104 */                 int scenarioID = -1;
/* 105 */                 String scenarioTag = ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(MultiPassword.lobbyID)).lobbyScenarioID;
/*     */                 
/* 106 */                 for (int i = 0; i < Game.mapScenarios.lScenarios_TagsList.size(); i++) {
/* 107 */                   if (((String)Game.mapScenarios.lScenarios_TagsList.get(i)).equals(scenarioTag)) {
/* 108 */                     scenarioID = i;
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 113 */                 if (scenarioID >= 0) {
/* 114 */                   if (LoadSaveFlow.needsScenarioReload(scenarioID, scenarioTag)) {
/* 115 */                     Game.scenarioID = scenarioID;
/* 116 */                     Game.reloadScenario = false;
/*     */                     
/* 118 */                     Menu_LoadScenario.editorMode = false;
/* 119 */                     Menu_LoadScenario.goToMenu = View.MULTIPLAYER_LOBBY;
/*     */ 
/*     */                     
/* 122 */                     if (SteamMultiManager.steamMatchmaking.getLobbyData(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(MultiPassword.lobbyID)).lobbyID, "game_started").equals("0")) {
/* 123 */                       SteamMultiManager.steamMatchmaking.joinLobby(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(MultiPassword.lobbyID)).lobbyID);
/* 124 */                       SteamMultiManager.updateIsHost();
/*     */                       
/* 126 */                       Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */                     } else {
/*     */                       
/* 129 */                       Game.menuManager.addToast_Error(Game.lang.get("GamesStarted"), Images.x);
/* 130 */                       Game.menuManager.setViewID(View.MAINMENU);
/*     */                     }
/*     */                   
/*     */                   }
/* 134 */                   else if (SteamMultiManager.steamMatchmaking.getLobbyData(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(MultiPassword.lobbyID)).lobbyID, "game_started").equals("0")) {
/* 135 */                     SteamMultiManager.steamMatchmaking.joinLobby(((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(MultiPassword.lobbyID)).lobbyID);
/* 136 */                     Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
/*     */                     
/* 138 */                     SteamMultiManager.updateIsHost();
/*     */                   } else {
/*     */                     
/* 141 */                     Game.menuManager.addToast_Error(Game.lang.get("GamesStarted"), Images.x);
/* 142 */                     Game.menuManager.setViewID(View.MAINMENU);
/*     */                   }
/*     */                 
/*     */                 }
/*     */               } else {
/*     */                 
/* 148 */                 Game.menuManager.addToast_Error(Game.lang.get("IncorrectPassword"), Images.x);
/*     */               } 
/* 150 */             } catch (Exception ex) {
/* 151 */               Game.menuManager.addToast_Error(Game.lang.get("Error"), Images.x);
/* 152 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */           }
/*     */         });
/* 156 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 158 */     buttonY = 0;
/*     */     
/* 160 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 161 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 162 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 166 */     buttonY = Math.max(buttonY, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT * 4);
/*     */     
/* 168 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 170 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 172 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Multiplayer") + " - " + Game.lang.get("PasswordRequired"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 175 */             return MultiPassword.lTime;
/*     */           }
/*     */         }, CFG.GAME_WIDTH / 10, menuY, menuWidth, menuHeight, menuElements, true, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 184 */     oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F));
/* 185 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/* 186 */     oSB.setColor(Color.WHITE);
/*     */     
/* 188 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 190 */     InitGame.background.getTexture().bind(1);
/* 191 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 193 */     ImageManager.getImage(Images.gradientHorizontal2).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 195 */     oSB.flush();
/* 196 */     oSB.setShader(Renderer.shaderDefault);
/*     */ 
/*     */     
/* 199 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 200 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 203 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 204 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 205 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 207 */     oSB.setColor(Color.WHITE);
/*     */     
/* 209 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 215 */     super.setVisible(visible);
/* 216 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Multi\MultiPassword.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
