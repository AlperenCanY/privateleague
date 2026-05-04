/*     */ package aoc.kingdoms.lukasz.menus.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_StartGame;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.DesyncDetector;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ReconnectManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_PreviewSmall_Multi;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ScenarioPreview;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.codedisaster.steamworks.SteamID;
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
/*     */ 
/*     */ public class MultiLobby
/*     */   extends Menu
/*     */ {
/*  52 */   public static String sendMessage = "";
/*     */   public static boolean showHostAdminPanel = false;
/*     */   
/*     */   public MultiLobby() {
/*  55 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  57 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  58 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  60 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  62 */     int menuX = CFG.PADDING * 2;
/*  63 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  65 */     int buttonY = CFG.PADDING * 2;
/*  66 */     int maxIconW = ImageManager.getImage(Images.settings).getWidth() + CFG.PADDING * 2;
/*  67 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*     */     boolean lobbyReady = SteamMultiManager.hasActiveLobby();
/*     */     boolean isHost = lobbyReady && SteamMultiManager.isHost();
/*  69 */     int topButtonW = isHost ? ((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3) : ((menuWidth - paddingLeft * 2 - CFG.PADDING) / 2);
/*     */     
/*  71 */     if (isHost) {
/*  72 */       menuElements.add(new ButtonGame(Game.lang.get("Back"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, topButtonW, true)
/*     */           {
/*     */             public void actionElement() {
/*  75 */               SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
/*  76 */               Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */             }
/*     */           });
/*     */       
/*  80 */       menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("StartGame"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + topButtonW, buttonY, topButtonW, true, Images.play)
/*     */           {
/*     */             public void actionElement() {
/*  83 */               SteamMultiManager.updateIsHost();
/*     */               if (HotJoinManager.tryStartFromLobby()) {
/*     */                 return;
/*     */               }
/*  85 */               M_StartGame.startGame(SteamMultiManager.lobbyData.lobbyID);
/*     */             }
/*     */           });
/*     */       menuElements.add(new ButtonGame_ImageSparks("Admin", CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING * 2 + topButtonW * 2, buttonY, topButtonW, true, Images.settings)
/*     */           {
/*     */             public void actionElement() {
/*     */               MultiLobby.showHostAdminPanel = !MultiLobby.showHostAdminPanel;
/*     */               Game.menuManager.rebuildMultiLobby();
/*     */             }
/*     */           });
/*     */     } else {
/*     */       
/*  90 */       menuElements.add(new ButtonGame(Game.lang.get("Back"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */           {
/*     */             public void actionElement() {
/*  93 */               SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
/*  94 */               Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */             }
/*     */           });
/*     */     } 
/*  98 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 100 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Lobby") + ": " + SteamMultiManager.lobbyData.lobbyName, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 101 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 103 */     int scenarioID = 0;
/*     */     
/* 105 */     for (int a = 0; a < Game.mapScenarios.SCENARIOS_SIZE; a++) {
/* 106 */       if (((String)Game.mapScenarios.lScenarios_TagsList.get(a)).equals(SteamMultiManager.lobbyData.lobbyScenarioID)) {
/* 107 */         scenarioID = a;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 112 */     menuElements.add(new Button_PreviewSmall_Multi(SteamMultiManager.lobbyData.lobbyName + " - " + SteamMultiManager.lobbyData.lobbyID, SteamMultiManager.lobbyData.lobbyMapID + ": " + SteamMultiManager.lobbyData.lobbyScenarioID, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT, scenarioID, SteamMultiManager.lobbyData.lobbyPlayers + " / " + SteamMultiManager.lobbyData.lobbyPlayersMax, 0, false)
/*     */         {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 120 */             Game.menuManager.rebuildMultiLobby();
/* 121 */             Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 126 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 127 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 129 */             nData.add(new MenuElement_HoverElement_Type_ScenarioPreview(this.scenarioID));
/* 130 */             nElements.add(new MenuElement_HoverElement(nData));
/* 131 */             nData.clear();
/*     */             
/*     */             try {
/* 134 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LobbyName") + ": ", "" + SteamMultiManager.lobbyData.lobbyName, Images.settings, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 135 */               nElements.add(new MenuElement_HoverElement(nData));
/* 136 */               nData.clear();
/*     */               
/* 138 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LobbyID") + ": ", "" + SteamMultiManager.lobbyData.lobbyID, Images.settings, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 139 */               nElements.add(new MenuElement_HoverElement(nData));
/* 140 */               nData.clear();
/*     */               
/* 142 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 143 */               nElements.add(new MenuElement_HoverElement(nData));
/* 144 */               nData.clear();
/*     */               
/* 146 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MapType") + ": ", "" + SteamMultiManager.lobbyData.lobbyMapID, Images.world, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 147 */               nElements.add(new MenuElement_HoverElement(nData));
/* 148 */               nData.clear();
/*     */               
/* 150 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Scenario") + ": ", "" + SteamMultiManager.lobbyData.lobbyScenarioID, Images.world, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 151 */               nElements.add(new MenuElement_HoverElement(nData));
/* 152 */               nData.clear();
/*     */               
/* 154 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 155 */               nElements.add(new MenuElement_HoverElement(nData));
/* 156 */               nData.clear();
/*     */               
/* 158 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Players") + ": ", "" + SteamMultiManager.lobbyData.lobbyPlayers + " / " + SteamMultiManager.lobbyData.lobbyPlayersMax, Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 159 */               nElements.add(new MenuElement_HoverElement(nData));
/* 160 */               nData.clear();
/*     */             }
/* 162 */             catch (Exception ex) {
/* 163 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */             
/* 166 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 169 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     if (isHost) {
/*     */       buttonY = addHostAdminPanel(menuElements, paddingLeft, buttonY, menuWidth);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 177 */       int j = CFG.BUTTON_HEIGHT3;
/*     */       
/* 179 */       int numPlayers = lobbyReady ? SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID) : 0;
/*     */       
/* 181 */       int btnW = menuWidth - paddingLeft * 2;
/* 182 */       int btnW2 = CFG.BUTTON_WIDTH;
/*     */       
/* 184 */       if (isHost) {
/* 185 */         btnW = menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_WIDTH;
/* 186 */         btnW2 = CFG.BUTTON_WIDTH;
/*     */       } 
/*     */ 
/*     */       
/* 190 */       for (int k = 0; k < numPlayers; k++) {
/* 191 */         SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, k);
/*     */         
/* 193 */         int playerCivID = getPlayerCivID(playerID);
/*     */         
/* 195 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_Religion((
/* 196 */               SteamMultiManager.isLobbyOwner(playerID) ? (Game.lang.get("Host") + ": ") : "") + SteamMultiManager.steamFriends.getFriendPersonaName(playerID) + ": " + Game.getCiv(playerCivID).getCivName() + HotJoinManager.getLobbyPlayerStatusSuffix(playerID.toString()), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, btnW, j, playerCivID)
/*     */             {
/*     */               
/*     */               public void actionElement()
/*     */               {
/* 201 */                 if (getCurrent() > 0 && Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/* 202 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                 }
/*     */                 
/* 205 */                 Game.menuManager.addToastGold(getText(), Images.council);
/*     */               }
/*     */             });
/*     */         
/* 209 */         if (isHost) {
/*     */           final SteamID kickTargetID = playerID;
/* 210 */           menuElements.add(new ButtonGame2(Game.lang.get("Kick"), CFG.FONT_REGULAR_SMALL, -1, paddingLeft + CFG.PADDING + btnW, buttonY, btnW2, !SteamMultiManager.isPlayer(playerID), j) {
/* 211 */                 int id = 0;
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 215 */                   if (kickTargetID != null && !SteamMultiManager.isPlayer(kickTargetID)) {
/* 216 */                     SteamMultiManager.kickPlayer(kickTargetID);
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void setCurrent(int nCurrent) {
/* 222 */                   this.id = nCurrent;
/*     */                 }
/*     */               });
/* 225 */           ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(k);
/*     */         } 
/*     */         
/* 228 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/* 230 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 235 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Chat"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, Game.lang.get("Players") + ": " + SteamMultiManager.lobbyData.lobbyPlayers + " / " + SteamMultiManager.lobbyData.lobbyPlayersMax));
/* 236 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 238 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Chat") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/* 241 */             return MultiLobby.sendMessage + Keyboard.getKeyboardVerticalLine();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 246 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.LOBBY_MESSAGE, MultiLobby.sendMessage);
/*     */           }
/*     */         });
/* 249 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 252 */     int buttonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */     int i;
/* 254 */     for (i = SteamMultiManager.lobbyChat.size() - 1; i >= 0; i--) {
/* 255 */       menuElements.add(new Text_StaticBG(SteamMultiManager.lobbyChat.get(i), CFG.FONT_REGULAR_SMALL, paddingLeft, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH));
/* 256 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 261 */     buttonY = 0;
/*     */     int iSize;
/* 263 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 264 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 265 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 269 */     buttonY = Math.max(buttonY, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT * 4);
/*     */     
/* 271 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 273 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 275 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Multiplayer") + " - " + Game.lang.get("Lobby"), true, false, Images.title500), menuX, menuY, menuWidth, menuHeight, menuElements, true, false);
/*     */   }
/*     */   
/*     */   private static int addHostAdminPanel(List<MenuElement> menuElements, int paddingLeft, int buttonY, int menuWidth) {
/*     */     if (!showHostAdminPanel) {
/*     */       return buttonY;
/*     */     }
/*     */     int fullW = menuWidth - paddingLeft * 2;
/*     */     int halfW = (fullW - CFG.PADDING) / 2;
/*     */     int thirdW = (fullW - CFG.PADDING * 2) / 3;
/*     */     int rowH = CFG.BUTTON_HEIGHT3;
/*     */     menuElements.add(new Text_Title_v2_TextLR("Host Admin", CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, "Host only"));
/*     */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     buttonY = addAdminInfo(menuElements, paddingLeft, buttonY, fullW, HotJoinManager.getAdminSummary());
/*     */     buttonY = addAdminInfo(menuElements, paddingLeft, buttonY, fullW, HotJoinManager.getAdminTransferSummary());
/*     */     buttonY = addAdminInfo(menuElements, paddingLeft, buttonY, fullW, HotJoinManager.getAdminCountrySummary());
/*     */     buttonY = addAdminInfo(menuElements, paddingLeft, buttonY, fullW, ReconnectManager.getAdminSummary());
/*     */     buttonY = addAdminInfo(menuElements, paddingLeft, buttonY, fullW, ReconnectManager.getReservationsSummary());
/*     */     buttonY = addAdminInfo(menuElements, paddingLeft, buttonY, fullW, DesyncDetector.getAdminSummary());
/*     */     menuElements.add(new ButtonGame2("HotJoin: " + onOff(HotJoinManager.allowHotJoin), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, halfW, true, rowH) {
/*     */           public void actionElement() {
/*     */             HotJoinManager.toggleAllowHotJoin();
/*     */             toastAndRebuild("HotJoin " + onOff(HotJoinManager.allowHotJoin), true);
/*     */           }
/*     */         });
/*     */     menuElements.add(new ButtonGame2("Reconnect: " + onOff(ReconnectManager.enabled), CFG.FONT_REGULAR_SMALL, -1, paddingLeft + CFG.PADDING + halfW, buttonY, halfW, true, rowH) {
/*     */           public void actionElement() {
/*     */             ReconnectManager.toggleEnabled();
/*     */             toastAndRebuild("Reconnect " + onOff(ReconnectManager.enabled), true);
/*     */           }
/*     */         });
/*     */     buttonY += rowH + CFG.PADDING;
/*     */     menuElements.add(new ButtonGame2("Reconnect Lock: " + ReconnectManager.getGraceLabel(), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, halfW, true, rowH) {
/*     */           public void actionElement() {
/*     */             ReconnectManager.cycleReconnectGraceMs();
/*     */             toastAndRebuild("Reconnect lock: " + ReconnectManager.getGraceLabel(), true);
/*     */           }
/*     */         });
/*     */     menuElements.add(new ButtonGame2("Clear Reconnect Locks", CFG.FONT_REGULAR_SMALL, -1, paddingLeft + CFG.PADDING + halfW, buttonY, halfW, true, rowH) {
/*     */           public void actionElement() {
/*     */             ReconnectManager.clearReservations();
/*     */             toastAndRebuild("Reconnect locks cleared", true);
/*     */           }
/*     */         });
/*     */     buttonY += rowH + CFG.PADDING;
/*     */     menuElements.add(new ButtonGame2("Desync: " + onOff(DesyncDetector.enabled), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, thirdW, true, rowH) {
/*     */           public void actionElement() {
/*     */             DesyncDetector.toggleEnabled();
/*     */             toastAndRebuild("Desync " + onOff(DesyncDetector.enabled), true);
/*     */           }
/*     */         });
/*     */     menuElements.add(new ButtonGame2("AutoFix: " + onOff(DesyncDetector.autoRecoverWithHotJoinSave), CFG.FONT_REGULAR_SMALL, -1, paddingLeft + CFG.PADDING + thirdW, buttonY, thirdW, true, rowH) {
/*     */           public void actionElement() {
/*     */             DesyncDetector.toggleAutoRecovery();
/*     */             toastAndRebuild("Desync AutoFix " + onOff(DesyncDetector.autoRecoverWithHotJoinSave), true);
/*     */           }
/*     */         });
/*     */     menuElements.add(new ButtonGame2("Check: " + DesyncDetector.getIntervalLabel(), CFG.FONT_REGULAR_SMALL, -1, paddingLeft + CFG.PADDING * 2 + thirdW * 2, buttonY, thirdW, true, rowH) {
/*     */           public void actionElement() {
/*     */             DesyncDetector.cycleCheckIntervalMs();
/*     */             toastAndRebuild("Desync check: " + DesyncDetector.getIntervalLabel(), true);
/*     */           }
/*     */         });
/*     */     buttonY += rowH + CFG.PADDING;
/*     */     boolean canRunCheck = (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.gameStarted && DesyncDetector.enabled && !HotJoinManager.isInProgress());
/*     */     boolean canRecover = (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.gameStarted && !HotJoinManager.isInProgress());
/*     */     menuElements.add(new ButtonGame2("Run Check Now", CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, thirdW, canRunCheck, rowH) {
/*     */           public void actionElement() {
/*     */             if (DesyncDetector.forceCheckNow()) {
/*     */               toastAndRebuild("Desync check sent", true);
/*     */             } else {
/*     */               toastAndRebuild("Desync check cannot run now", false);
/*     */             }
/*     */           }
/*     */         });
/*     */     menuElements.add(new ButtonGame2("Sync Recovery", CFG.FONT_REGULAR_SMALL, -1, paddingLeft + CFG.PADDING + thirdW, buttonY, thirdW, canRecover, rowH) {
/*     */           public void actionElement() {
/*     */             if (HotJoinManager.startDesyncRecovery("Host Admin manual recovery")) {
/*     */               toastAndRebuild("Sync recovery started", true);
/*     */             } else {
/*     */               toastAndRebuild("Sync recovery cannot start now", false);
/*     */             }
/*     */           }
/*     */         });
/*     */     menuElements.add(new ButtonGame2("Cancel Flow", CFG.FONT_REGULAR_SMALL, -1, paddingLeft + CFG.PADDING * 2 + thirdW * 2, buttonY, thirdW, HotJoinManager.isInProgress(), rowH) {
/*     */           public void actionElement() {
/*     */             HotJoinManager.cancelHotJoin("Host admin cancelled active flow", true);
/*     */             toastAndRebuild("Active flow cancelled", true);
/*     */           }
/*     */         });
/*     */     buttonY += rowH + CFG.PADDING;
/*     */     menuElements.add(new ButtonGame2("Refresh Admin Panel", CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, fullW, true, rowH) {
/*     */           public void actionElement() {
/*     */             Game.menuManager.rebuildMultiLobby();
/*     */           }
/*     */         });
/*     */     buttonY += rowH + CFG.PADDING;
/*     */     return buttonY;
/*     */   }
/*     */ 
/*     */   private static int addAdminInfo(List<MenuElement> menuElements, int paddingLeft, int buttonY, int width, String text) {
/*     */     menuElements.add(new Text_StaticBG(text, CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, width, CFG.TEXT_HEIGHT + CFG.PADDING * 3));
/*     */     return buttonY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */   }
/*     */ 
/*     */   private static String onOff(boolean value) {
/*     */     return value ? "ON" : "OFF";
/*     */   }
/*     */ 
/*     */   private static void toastAndRebuild(String message, boolean success) {
/*     */     if (success) {
/*     */       Game.menuManager.addToastGold(message, Images.v, 3500);
/*     */     } else {
/*     */       Game.menuManager.addToast_Error(message, Images.x);
/*     */     }
/*     */     Game.menuManager.rebuildMultiLobby();
/*     */   }
/*     */ 
/*     */   public static int getPlayerCivID(SteamID playerID) {
/*     */     try {
/* 280 */       for (int i = 0; i < M_Players.players.size(); i++) {
/* 281 */         if (((M_Players.PlayerCiv)M_Players.players.get(i)).playerID.equals(playerID)) {
/* 282 */           return ((M_Players.PlayerCiv)M_Players.players.get(i)).civID;
/*     */         }
/*     */       } 
/* 285 */     } catch (Exception ex) {
/* 286 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 289 */     return 0;
/*     */   }
/*     */   
/*     */   public String getPlayerCivID_Name(SteamID playerID) {
/*     */     try {
/* 294 */       for (int i = 0; i < M_Players.players.size(); i++) {
/* 295 */         if (((M_Players.PlayerCiv)M_Players.players.get(i)).playerID.equals(playerID)) {
/* 296 */           return Game.getCiv(((M_Players.PlayerCiv)M_Players.players.get(i)).civID).getCivName();
/*     */         }
/*     */       } 
/* 299 */     } catch (Exception ex) {
/* 300 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 303 */     return Game.lang.get("Unknown");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 324 */     HotJoinManager.update();
/* 324 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 325 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.BUTTON_HEIGHT / 2);
/* 326 */     oSB.setColor(Color.WHITE);
/*     */     
/* 328 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 329 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 330 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 332 */     oSB.setColor(Color.WHITE);
/*     */     
/* 334 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Multi\MultiLobby.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
