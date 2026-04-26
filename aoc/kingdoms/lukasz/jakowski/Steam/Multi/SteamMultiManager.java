/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Merge;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy_AI;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleStart;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_AdvantageUnlock;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Research;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_Alliance;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePact;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Guarantee;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPact;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Rivals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SendInsult;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelations;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelations;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_AI;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Moved;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuilding;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_ConvertReligion;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_CreateCore;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_GrowthRate;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_IncreaseManpower;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Infrastructure;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Invest;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_TaxEfficiency;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Wonder;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobbyCreate;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.codedisaster.steamworks.SteamAPICall;
/*     */ import com.codedisaster.steamworks.SteamAuth;
/*     */ import com.codedisaster.steamworks.SteamAuthTicket;
/*     */ import com.codedisaster.steamworks.SteamFriends;
/*     */ import com.codedisaster.steamworks.SteamFriendsCallback;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import com.codedisaster.steamworks.SteamMatchmaking;
/*     */ import com.codedisaster.steamworks.SteamMatchmakingCallback;
/*     */ import com.codedisaster.steamworks.SteamNetworking;
/*     */ import com.codedisaster.steamworks.SteamNetworkingCallback;
/*     */ import com.codedisaster.steamworks.SteamResult;
/*     */ import com.codedisaster.steamworks.SteamUser;
/*     */ import com.codedisaster.steamworks.SteamUserCallback;
/*     */ import java.nio.ByteBuffer;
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
/*     */ public class SteamMultiManager
/*     */ {
/*     */   public static SteamNetworking steamNetworking;
/*     */   public static SteamMatchmaking steamMatchmaking;
/*     */   public static SteamFriends steamFriends;
/*     */   public static SteamUser steamUser;
/*     */   public static SteamID steamID;
/*     */   public static SteamID steamIDMember;
/*  69 */   public static Lobby_MultiData lobbyData = new Lobby_MultiData();
/*     */ 
/*     */   
/*     */   public static class Lobby_MultiData
/*     */   {
/*     */     public SteamID lobbyID;
/*     */     
/*     */     public String lobbyName;
/*     */     
/*     */     public String lobbyMapID;
/*     */     public String lobbyScenarioID;
/*     */     public String password;
/*     */     public boolean gameStarted = false;
/*     */     public boolean FOG_OF_WAR;
/*     */     public int difficulty;
/*     */     public int lobbyPlayers;
/*     */     public int lobbyPlayersMax;
/*     */   }
/*  87 */   public static List<Lobby_MultiData> lobbiesList = new ArrayList<>();
/*     */   
/*  89 */   public static List<String> lobbyChat = new ArrayList<>();
/*     */   
/*     */   public static void clearData() {
/*  92 */     lobbyChat.clear();
/*     */     
/*  94 */     M_BattleStart.battleStartedList.clear();
/*  95 */     M_BattleStart.battleCommands_Buffer.clear();
/*     */     
/*  97 */     M_MoveUnits_Moved.movedArmies.clear();
/*     */     
/*  99 */     M_MoveUnits_Command_2.moveUnitsCommands.clear();
/* 100 */     M_MoveUnits_Command_2.moveUnitsCommands_Buffer.clear();
/*     */     
/* 102 */     M_Invest.provinceInvests.clear();
/* 103 */     M_TaxEfficiency.provinceInvests.clear();
/* 104 */     M_IncreaseManpower.provinceInvests.clear();
/* 105 */     M_GrowthRate.provinceInvests.clear();
/* 106 */     M_Infrastructure.provinceInvests.clear();
/*     */     
/* 108 */     M_ConvertReligion.provincesIDs.clear();
/* 109 */     M_CreateCore.provincesIDs.clear();
/*     */     
/* 111 */     M_BuildBuilding.provinceBuild.clear();
/*     */     
/* 113 */     M_Wonder.provincesIDs.clear();
/*     */     
/* 115 */     M_Advisor.advisorsUpdates.clear();
/*     */     
/* 117 */     M_ArmyRecruit.armyRecruitList.clear();
/*     */     
/* 119 */     M_Army_Merge.armies.clear();
/*     */     
/* 121 */     M_CreateNewArmy_AI.aiCreateNewArmyTasks.clear();
/* 122 */     M_CreateNewArmy_AI.aiCreateNewArmyTasks_CivID.clear();
/*     */     
/* 124 */     M_Rivals.data.clear();
/* 125 */     M_Alliance.data.clear();
/* 126 */     M_DefensivePact.data.clear();
/* 127 */     M_NonAggressionPact.data.clear();
/* 128 */     M_Guarantee.data.clear();
/* 129 */     M_OfferMilitaryAccess.data.clear();
/*     */     
/* 131 */     M_ImproveRelations.diplomacyData.clear();
/* 132 */     M_DamageRelations.diplomacyData.clear();
/*     */     
/* 134 */     M_SendInsult.data.clear();
/*     */     
/* 136 */     M_Research.unlockData.clear();
/* 137 */     M_AdvantageUnlock.unlockData.clear();
/*     */     
/* 139 */     M_General_Recruit_AI.generalRecruitList.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void init() {
/* 142 */     steamUser = new SteamUser(new SteamUserCallback()
/*     */         {
/*     */           public void onAuthSessionTicket(SteamAuthTicket authTicket, SteamResult result) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onValidateAuthTicket(SteamID steamID, SteamAuth.AuthSessionResponse authSessionResponse, SteamID ownerSteamID) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onMicroTxnAuthorization(int appID, long orderID, boolean authorized) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onEncryptedAppTicket(SteamResult result) {}
/*     */         });
/* 164 */     steamFriends = new SteamFriends(new SteamFriendsCallback()
/*     */         {
/*     */           public void onSetPersonaNameResponse(boolean success, boolean localSuccess, SteamResult result) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onPersonaStateChange(SteamID steamID, SteamFriends.PersonaChange change) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onGameOverlayActivated(boolean active) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onGameLobbyJoinRequested(SteamID steamIDLobby, SteamID steamIDFriend) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onAvatarImageLoaded(SteamID steamID, int image, int width, int height) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onFriendRichPresenceUpdate(SteamID steamIDFriend, int appID) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onGameRichPresenceJoinRequested(SteamID steamIDFriend, String connect) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onGameServerChangeRequested(String server, String password) {}
/*     */         });
/* 206 */     steamMatchmaking = new SteamMatchmaking(new SteamMatchmakingCallback()
/*     */         {
/*     */           public void onFavoritesListChanged(int ip, int queryPort, int connPort, int appID, int flags, boolean add, int accountID) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onLobbyInvite(SteamID steamIDUser, SteamID steamIDLobby, long gameID) {
/* 214 */             CFG.LOG("onLobbyInvite: , steamIDUser: " + steamIDUser + ", steamIDLobby: " + steamIDLobby + ", gameID: " + gameID);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onLobbyEnter(SteamID steamIDLobby, int chatPermissions, boolean blocked, SteamMatchmaking.ChatRoomEnterResponse response) {
/* 221 */             CFG.LOG("onLobbyEnter: , steamIDLobby: " + steamIDLobby);
/*     */             
/* 223 */             if (response == SteamMatchmaking.ChatRoomEnterResponse.Success) {
/* 224 */               CFG.LOG(Game.lang.get("SuccessfullyJoinedLobbyWithID") + ": " + steamIDLobby);
/*     */ 
/*     */               
/* 227 */               SteamMultiManager.lobbyData.lobbyID = steamIDLobby;
/* 228 */               SteamMultiManager.lobbyData.lobbyName = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "name");
/* 229 */               SteamMultiManager.lobbyData.lobbyMapID = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "map_id");
/* 230 */               SteamMultiManager.lobbyData.lobbyScenarioID = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "scenario_id");
/* 231 */               SteamMultiManager.lobbyData.password = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "password");
/* 232 */               SteamMultiManager.lobbyData.gameStarted = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "game_started").equals("1");
/*     */               
/* 234 */               SteamMultiManager.lobbyData.FOG_OF_WAR = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "fog").equals("1");
/*     */               
/*     */               try {
/* 237 */                 SteamMultiManager.lobbyData.difficulty = Integer.parseInt(SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "difficulty"));
/* 238 */               } catch (Exception ex) {
/* 239 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */               
/* 242 */               SteamMultiManager.lobbyData.lobbyPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/* 243 */               SteamMultiManager.lobbyData.lobbyPlayersMax = SteamMultiManager.steamMatchmaking.getLobbyMemberLimit(SteamMultiManager.lobbyData.lobbyID);
/*     */               
/* 245 */               CFG.LOG("onLobbyEnter: " + Game.lang.get("JoinedLobbyName") + ": " + SteamMultiManager.lobbyData.lobbyName);
/*     */               
/* 247 */               Game.menuManager.addToastGold(Game.lang.get("JoinedLobbyName") + ": " + SteamMultiManager.lobbyData.lobbyName, Images.v);
/*     */               
/* 249 */               SteamMultiManager.sendLobbyMessage2(SteamMultiManager.lobbyData.lobbyID, " " + Game.lang.get("HasEnteredTheLobby"));
/*     */               
/* 251 */               if (!SteamMultiManager.isHost()) {
/* 252 */                 Game.player.iCivID = 0;
/* 253 */                 M_Players.updateCivToHost();
/*     */               } 
/*     */             } else {
/*     */               
/* 257 */               CFG.LOG("onLobbyEnter: " + Game.lang.get("FailedToJoinLobby") + ". " + Game.lang.get("Error") + ": " + response.name());
/*     */               
/* 259 */               Game.menuManager.addToast_Error(Game.lang.get("FailedToJoinLobby") + " " + Game.lang.get("Error") + ": " + response.name(), Images.x);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyDataUpdate(SteamID steamIDLobby, SteamID steamIDMember, boolean success) {
/* 265 */             CFG.LOG("onLobbyDataUpdate, steamIDLobby: " + steamIDLobby + ", steamIDMember: " + steamIDMember + ", success: " + success);
/*     */             
/* 267 */             if (success) {
/* 268 */               SteamMultiManager.lobbyData.lobbyID = steamIDLobby;
/* 269 */               SteamMultiManager.steamIDMember = steamIDMember;
/*     */               
/*     */               try {
/* 272 */                 if (Game.menuManager.getInMultiLobby()) {
/* 273 */                   Game.menuManager.rebuildMultiLobby();
/*     */                 }
/* 275 */               } catch (Exception ex) {
/* 276 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */               
/* 279 */               SteamMultiManager.updateIsHost();
/* 280 */               SteamMultiManager.updatePlayerID();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyChatUpdate(SteamID steamIDLobby, SteamID steamIDUserChanged, SteamID steamIDMakingChange, SteamMatchmaking.ChatMemberStateChange stateChange) {
/* 286 */             CFG.LOG("onLobbyChatUpdate, steamIDLobby: " + steamIDLobby + ", steamIDUserChanged: " + steamIDUserChanged + ", steamIDMakingChange: " + steamIDMakingChange + ", stateChange: " + stateChange.name());
/*     */             
/* 288 */             if (stateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left)) {
/* 289 */               String playerName = SteamMultiManager.steamFriends.getFriendPersonaName(steamIDUserChanged);
/*     */               
/* 291 */               String message = playerName + ": " + Game.lang.get("PlayerHasLeftTheLobby");
/*     */               
/* 293 */               SteamMultiManager.addLobbyChatMessage(message);
/* 294 */               SteamMultiManager.cleanupDisconnectedPlayer(steamIDUserChanged);
/* 294 */               if (Game.menuManager.getInMultiLobby()) {
/* 295 */                 Game.menuManager.rebuildMultiLobby();
/*     */               }
/* 297 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 298 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, message, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */               }
/*     */             
/* 301 */             } else if (stateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected)) {
/* 302 */               String playerName = SteamMultiManager.steamFriends.getFriendPersonaName(steamIDUserChanged);
/*     */               
/* 304 */               String message = playerName + ": " + Game.lang.get("PlayerHasDisconnected");
/*     */               
/* 306 */               SteamMultiManager.addLobbyChatMessage(message);
/* 307 */               SteamMultiManager.cleanupDisconnectedPlayer(steamIDUserChanged);
/* 307 */               if (Game.menuManager.getInMultiLobby()) {
/* 308 */                 Game.menuManager.rebuildMultiLobby();
/*     */               }
/* 310 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 311 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, message, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */               }
/*     */             
/* 314 */             } else if (stateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked)) {
/* 315 */               String playerName = SteamMultiManager.steamFriends.getFriendPersonaName(steamIDUserChanged);
/*     */               
/* 317 */               String message = playerName + ": " + Game.lang.get("PlayerHasBeenKickedFromTheLobby");
/*     */               
/* 319 */               SteamMultiManager.addLobbyChatMessage(message);
/* 320 */               SteamMultiManager.cleanupDisconnectedPlayer(steamIDUserChanged);
/* 320 */               if (Game.menuManager.getInMultiLobby()) {
/* 321 */                 Game.menuManager.rebuildMultiLobby();
/*     */               }
/* 323 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 324 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, message, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */               }
/*     */             
/* 327 */             } else if (stateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/* 328 */               String playerName = SteamMultiManager.steamFriends.getFriendPersonaName(steamIDUserChanged);
/*     */               
/* 330 */               String message = playerName + ": " + Game.lang.get("PlayerHasBeenBannedFromTheLobby");
/*     */               
/* 332 */               SteamMultiManager.addLobbyChatMessage(message);
/* 333 */               SteamMultiManager.cleanupDisconnectedPlayer(steamIDUserChanged);
/* 333 */               if (Game.menuManager.getInMultiLobby()) {
/* 334 */                 Game.menuManager.rebuildMultiLobby();
/*     */               }
/* 336 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 337 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, message, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */               } 
/*     */             } 
/*     */             
/* 341 */             if (stateChange.equals(SteamMatchmaking.ChatMemberStateChange.Entered) && 
/* 342 */               SteamMultiManager.isHost()) {
/* 343 */               ByteBuffer buffer = ByteBuffer.allocateDirect(8);
/*     */               
/* 345 */               buffer.putInt(M_MessageType.EMPTY.ordinal());
/* 346 */               buffer.putInt(0);
/*     */               
/* 348 */               buffer.flip();
/*     */               
/* 350 */               SteamMultiManager.sendDataToPlayers_Command(buffer);
/*     */             } 
/*     */ 
/*     */             
/* 354 */             if (Game.menuManager.getInMultiLobby()) {
/* 355 */               Game.menuManager.rebuildMultiLobby();
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyChatMessage(SteamID steamIDLobby, SteamID steamIDUser, SteamMatchmaking.ChatEntryType entryType, int chatID) {
/*     */             try {
/* 362 */               if (entryType == SteamMatchmaking.ChatEntryType.Entered) {
/* 363 */                 String playerName = SteamMultiManager.steamFriends.getPersonaName();
/*     */                 
/* 365 */                 SteamMultiManager.addLobbyChatMessage(playerName + ": " + Game.lang.get("PlayerHasEnteredTheLobby"));
/* 366 */                 if (Game.menuManager.getInMultiLobby()) {
/* 367 */                   Game.menuManager.rebuildMultiLobby();
/*     */                 }
/*     */               } 
/*     */               
/* 371 */               if (entryType == SteamMatchmaking.ChatEntryType.Disconnected) {
/* 372 */                 String playerName = SteamMultiManager.steamFriends.getPersonaName();
/*     */                 
/* 374 */                 SteamMultiManager.addLobbyChatMessage(playerName + ": " + Game.lang.get("PlayerHasLeftTheLobby"));
/* 375 */                 if (Game.menuManager.getInMultiLobby()) {
/* 376 */                   Game.menuManager.rebuildMultiLobby();
/*     */                 }
/*     */               } 
/*     */               
/* 380 */               if (entryType == SteamMatchmaking.ChatEntryType.ChatMsg) {
/*     */                 
/* 382 */                 ByteBuffer buffer = ByteBuffer.allocateDirect(4096);
/*     */ 
/*     */                 
/* 385 */                 SteamMatchmaking.ChatEntry chatEntry = new SteamMatchmaking.ChatEntry();
/*     */ 
/*     */                 
/*     */                 try {
/* 389 */                   int messageSize = SteamMultiManager.steamMatchmaking.getLobbyChatEntry(steamIDLobby, chatID, chatEntry, buffer);
/*     */                   
/* 391 */                   if (messageSize > 0) {
/*     */                     
/* 393 */                     byte[] messageBytes = new byte[messageSize];
/* 394 */                     buffer.get(messageBytes);
/*     */ 
/*     */                     
/* 397 */                     String message = new String(messageBytes);
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 402 */                     if (Game.menuManager.getInMultiLobby() && message.indexOf(M_StartGame.START_GAME) >= 0) {
/* 403 */                       M_StartGame.startGameAll();
/*     */                       
/* 405 */                       SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
/* 406 */                       SteamMultiManager.lobbyData.gameStarted = true;
/* 407 */                       SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "game_started", "1");
/* 408 */                       SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "password", SteamMultiManager.lobbyData.password);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/*     */                     }
/* 418 */                     else if (Game.menuManager.getInMultiLobby()) {
/* 419 */                       SteamMultiManager.addLobbyChatMessage(message);
/* 420 */                       Game.menuManager.rebuildMultiLobby();
/*     */                     } else {
/*     */                       
/* 423 */                       int fromCivID = 0;
/*     */                       
/* 425 */                       if (message.indexOf(";") > 0) {
/*     */                         try {
/* 427 */                           fromCivID = Integer.parseInt(message.substring(0, message.indexOf(';')));
/* 428 */                         } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */                         
/*     */                         try {
/* 433 */                           message = message.substring(message.indexOf(';') + 1, message.length());
/* 434 */                         } catch (Exception exception) {}
/*     */                       } 
/*     */ 
/*     */ 
/*     */                       
/* 439 */                       if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 440 */                         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, message, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, fromCivID));
/*     */                       }
/*     */                     }
/*     */                   
/*     */                   } else {
/*     */                     
/* 446 */                     Game.menuManager.addToast_Error("No chat message retrieved or invalid chat ID.");
/*     */                   } 
/* 448 */                 } catch (Exception e) {
/* 449 */                   CFG.exceptionStack(e);
/*     */                 } 
/*     */               } else {
/*     */                 
/* 453 */                 Game.menuManager.addToast_Error("Received a non-chat message: " + entryType);
/*     */               } 
/* 455 */             } catch (Exception ex) {
/* 456 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyGameCreated(SteamID steamIDLobby, SteamID steamIDGameServer, int ip, short port) {
/* 462 */             CFG.LOG("onLobbyGameCreated, steamIDLobby: " + steamIDLobby + ", steamIDGameServer: " + steamIDGameServer.getAccountID() + ", IP: " + ip + ", Port: " + port);
/*     */             
/* 464 */             String message = Game.lang.get("LobbyCreated") + ", LobbyID: " + steamIDLobby;
/*     */             
/* 466 */             SteamMultiManager.addLobbyChatMessage(message);
/* 467 */             if (Game.menuManager.getInMultiLobby()) {
/* 468 */               Game.menuManager.rebuildMultiLobby();
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyMatchList(int lobbiesMatching) {
/* 474 */             CFG.LOG("onLobbyMatchList, lobbiesMatching: " + lobbiesMatching);
/*     */             
/*     */             try {
/* 477 */               SteamMultiManager.lobbiesList.clear();
/*     */               
/* 479 */               for (int i = 0; i < lobbiesMatching; i++) {
/* 480 */                 SteamMultiManager.Lobby_MultiData lobbyMultiData = new SteamMultiManager.Lobby_MultiData();
/*     */                 
/* 482 */                 lobbyMultiData.lobbyID = SteamMultiManager.steamMatchmaking.getLobbyByIndex(i);
/* 483 */                 lobbyMultiData.lobbyName = SteamMultiManager.steamMatchmaking.getLobbyData(lobbyMultiData.lobbyID, "name");
/* 484 */                 lobbyMultiData.lobbyMapID = SteamMultiManager.steamMatchmaking.getLobbyData(lobbyMultiData.lobbyID, "map_id");
/* 485 */                 lobbyMultiData.lobbyScenarioID = SteamMultiManager.steamMatchmaking.getLobbyData(lobbyMultiData.lobbyID, "scenario_id");
/* 486 */                 lobbyMultiData.password = SteamMultiManager.steamMatchmaking.getLobbyData(lobbyMultiData.lobbyID, "password");
/* 487 */                 lobbyMultiData.gameStarted = SteamMultiManager.steamMatchmaking.getLobbyData(lobbyMultiData.lobbyID, "game_started").equals("1");
/*     */                 
/* 489 */                 lobbyMultiData.lobbyPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(lobbyMultiData.lobbyID);
/* 490 */                 lobbyMultiData.lobbyPlayersMax = SteamMultiManager.steamMatchmaking.getLobbyMemberLimit(lobbyMultiData.lobbyID);
/*     */                 
/* 492 */                 SteamMultiManager.lobbiesList.add(lobbyMultiData);
/*     */               } 
/*     */               
/* 495 */               if (Game.menuManager.getInMultiGames()) {
/* 496 */                 Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*     */               }
/* 498 */             } catch (Exception ex) {
/* 499 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyKicked(SteamID steamIDLobby, SteamID steamIDAdmin, boolean kickedDueToDisconnect) {
/* 505 */             CFG.LOG("onLobbyKicked, steamIDLobby: " + steamIDLobby + ", steamIDAdmin: " + steamIDAdmin + ", kickedDueToDisconnect: " + kickedDueToDisconnect);
/*     */             
/* 507 */             Game.menuManager.addToast_Error("KickedFromTheLobby", Images.x);
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyCreated(SteamResult result, SteamID steamIDLobby) {
/* 512 */             CFG.LOG("onLobbyCreated, steamIDLobby: " + steamIDLobby + ", result: " + result.name());
/*     */             
/* 514 */             Game.menuManager.addToastGold(Game.lang.get("Result") + ": " + result.name(), Images.settings);
/*     */             
/* 516 */             if (result == SteamResult.OK) {
/* 517 */               SteamMultiManager.lobbyData.lobbyID = steamIDLobby;
/*     */               
/* 519 */               SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "name", MultiLobbyCreate.sName);
/* 520 */               SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "map_id", "" + ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder);
/* 521 */               SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "scenario_id", "" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID));
/* 522 */               SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "password", "" + MultiLobbyCreate.password);
/* 523 */               SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "game_started", "0");
/*     */ 
/*     */               
/* 526 */               SteamMultiManager.lobbyData.lobbyName = MultiLobbyCreate.sName;
/* 527 */               SteamMultiManager.lobbyData.lobbyMapID = ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder;
/* 528 */               SteamMultiManager.lobbyData.lobbyScenarioID = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/* 529 */               SteamMultiManager.lobbyData.password = MultiLobbyCreate.password;
/*     */               
/* 531 */               SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "fog", "" + (Game.FOG_OF_WAR ? "1" : "0"));
/* 532 */               SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "difficulty", "" + Game.difficultyID);
/*     */ 
/*     */               
/* 535 */               M_Players.players.clear();
/* 536 */               M_Players.players.add(new M_Players.PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/*     */               
/* 538 */               M_Players.updateCivToAll();
/*     */             } else {
/*     */               
/* 541 */               Game.menuManager.addToast_Error(Game.lang.get("CreateLobby") + ": " + Game.lang.get("Result") + ": " + result.name(), Images.x);
/* 542 */               Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onFavoritesListAccountsUpdated(SteamResult result) {
/* 548 */             CFG.LOG("onFavoritesListAccountsUpdated, result: " + result.toString());
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 553 */     steamNetworking = new SteamNetworking(new SteamNetworkingCallback()
/*     */         {
/*     */           public void onP2PSessionConnectFail(SteamID steamIDRemote, SteamNetworking.P2PSessionError sessionError) {
/* 556 */             CFG.LOG("onP2PSessionConnectFail, steamIDRemote: " + steamIDRemote + ", sessionError: " + sessionError.name());
/*     */             
/* 558 */             String message = Game.lang.get("P2PSessionConnectFail") + ": " + sessionError.name();
/*     */             
/* 560 */             SteamMultiManager.addLobbyChatMessage(message);
/* 561 */             SteamMultiManager.cleanupDisconnectedPlayer(steamIDRemote);
/* 561 */             if (Game.menuManager.getInMultiLobby()) {
/* 562 */               Game.menuManager.rebuildMultiLobby();
/*     */             }
/* 564 */             else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 565 */               Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, message, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onP2PSessionRequest(SteamID steamIDRemote) {
/* 571 */             CFG.LOG("onP2PSessionRequest, steamIDRemote: " + steamIDRemote);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public static void createLobby() {
/* 578 */     lobbyChat.clear();
/* 579 */     SteamAPICall steamAPICall = steamMatchmaking.createLobby(MultiLobbyCreate.visibilityType ? SteamMatchmaking.LobbyType.Public : SteamMatchmaking.LobbyType.Public, MultiLobbyCreate.players);
/*     */     
/* 581 */     lobbyData.lobbyPlayers = 1;
/* 582 */     lobbyData.lobbyPlayersMax = MultiLobbyCreate.players;
/*     */     
/* 584 */     lobbyData.gameStarted = false;
/*     */     
/* 586 */     lobbyData.FOG_OF_WAR = Game.FOG_OF_WAR;
/* 587 */     lobbyData.difficulty = Game.difficultyID;
/*     */   }
/*     */   
/*     */   public static void sendLobbyMessage(SteamID lobbyID, String message) {
/* 591 */     if (steamMatchmaking != null && lobbyID != null && message != null && message.length() > 0) {
/* 592 */       steamMatchmaking.sendLobbyChatMsg(lobbyID, steamFriends.getPersonaName() + ": " + message);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void sendLobbyMessage2(SteamID lobbyID, String message) {
/* 597 */     if (steamMatchmaking != null && lobbyID != null && message != null && message.length() > 0) {
/* 598 */       steamMatchmaking.sendLobbyChatMsg(lobbyID, steamFriends.getPersonaName() + message);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void sendLobbyMessage3(SteamID lobbyID, String message) {
/* 603 */     if (steamMatchmaking != null && lobbyID != null && message != null && message.length() > 0) {
/* 604 */       steamMatchmaking.sendLobbyChatMsg(lobbyID, message);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void sendLobbyMessage_InGame(SteamID lobbyID, String message) {
/* 609 */     if (steamMatchmaking != null && lobbyID != null && message != null && message.length() > 0) {
/* 610 */       steamMatchmaking.sendLobbyChatMsg(lobbyID, Game.player.iCivID + ";" + message);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void addLobbyChatMessage(String message) {
/* 615 */     lobbyChat.add(message);
/*     */     
/* 617 */     if (lobbyChat.size() > 15) {
/* 618 */       lobbyChat.remove(0);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 624 */   public static SteamID playerID = new SteamID();
/*     */   public static boolean isHost = false;
/*     */   
/*     */   public static void updatePlayerID() {
/* 628 */     playerID = steamUser.getSteamID();
/*     */   }
/*     */   
/*     */   public static boolean isPlayer(SteamID playerID) {
/* 632 */     return playerID.equals(SteamMultiManager.playerID);
/*     */   }
/*     */   
/*     */   public static void updateIsHost() {
/*     */     try {
/* 637 */       isHost = steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamUser.getSteamID());
/* 638 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isHost() {
/* 644 */     return isHost;
/*     */   }
/*     */   
/*     */   public static void sendDataToHost(ByteBuffer buffer) {
/*     */     try {
/* 649 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 651 */       for (int i = 0; i < numPlayers; i++) {
/* 652 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 654 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(playerID)) {
/*     */           
/* 656 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 661 */     } catch (Exception ex) {
/* 662 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToHost_Large(ByteBuffer buffer) {
/*     */     try {
/* 668 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 670 */       for (int i = 0; i < numPlayers; i++) {
/* 671 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 673 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(playerID)) {
/*     */           
/* 675 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelLarge);
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 680 */     } catch (Exception ex) {
/* 681 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToHost_Command(ByteBuffer buffer) {
/*     */     try {
/* 687 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 689 */       for (int i = 0; i < numPlayers; i++) {
/* 690 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 692 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(playerID)) {
/*     */           
/* 694 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommands);
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 699 */     } catch (Exception ex) {
/* 700 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers(ByteBuffer buffer) {
/*     */     try {
/* 706 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 708 */       for (int i = 0; i < numPlayers; i++) {
/* 709 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 711 */         if (!isPlayer(playerID))
/*     */         {
/* 713 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */         }
/*     */       } 
/* 716 */     } catch (Exception ex) {
/* 717 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_Large(ByteBuffer buffer) {
/*     */     try {
/* 723 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 725 */       for (int i = 0; i < numPlayers; i++) {
/* 726 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 728 */         if (!isPlayer(playerID))
/*     */         {
/* 730 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelLarge);
/*     */         }
/*     */       } 
/* 733 */     } catch (Exception ex) {
/* 734 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_MoveUnits(ByteBuffer buffer) {
/*     */     try {
/* 740 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 742 */       for (int i = 0; i < numPlayers; i++) {
/* 743 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 745 */         if (!isPlayer(playerID))
/*     */         {
/* 747 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelCommandsLarge);
/*     */         }
/*     */       } 
/* 750 */     } catch (Exception ex) {
/* 751 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_Command(ByteBuffer buffer) {
/*     */     try {
/* 757 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 759 */       for (int i = 0; i < numPlayers; i++) {
/* 760 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 762 */         if (!isPlayer(playerID))
/*     */         {
/* 764 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommands);
/*     */         }
/*     */       } 
/* 767 */     } catch (Exception ex) {
/* 768 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_CommandsLarge(ByteBuffer buffer) {
/*     */     try {
/* 774 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 776 */       for (int i = 0; i < numPlayers; i++) {
/* 777 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 779 */         if (!isPlayer(playerID))
/*     */         {
/* 781 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommandsLarge);
/*     */         }
/*     */       } 
/* 784 */     } catch (Exception ex) {
/* 785 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayer_Kick(ByteBuffer buffer, SteamID toPlayerID) {
/*     */     try {
/* 791 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 793 */       for (int i = 0; i < numPlayers; i++) {
/* 794 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 796 */         if (playerID.equals(toPlayerID))
/*     */         {
/* 798 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */         }
/*     */       } 
/* 801 */     } catch (Exception ex) {
/* 802 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_GameState(ByteBuffer buffer) {
/*     */     try {
/* 808 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 810 */       for (int i = 0; i < numPlayers; i++) {
/* 811 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 813 */         if (!isPlayer(playerID))
/*     */         {
/* 815 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelGameState);
/*     */         }
/*     */       } 
/* 818 */     } catch (Exception ex) {
/* 819 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_AllChannelsTurns(ByteBuffer buffer, int channelID) {
/*     */     try {
/* 825 */       int numPlayers = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 827 */       for (int i = 0; i < numPlayers; i++) {
/* 828 */         SteamID playerID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, i);
/*     */         
/* 830 */         if (!isPlayer(playerID)) {
/* 831 */           steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, channelID);
/*     */         }
/*     */       } 
/* 834 */     } catch (Exception ex) {
/* 835 */       CFG.exceptionStack(ex);
/*     */     } 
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
/*     */   public static void cleanupDisconnectedPlayer(SteamID targetSteamID) {
/*     */     try {
/*     */       if (targetSteamID == null || targetSteamID.equals(playerID)) return;
/*     */       M_Players.removePlayer(targetSteamID);
/*     */       M_Players.rebuildLobbyPlayersOnly();
/*     */       if (isHost()) {
/*     */         try { steamNetworking.closeP2PSessionWithUser(targetSteamID); } catch (Exception exception) {}
/*     */         M_Players.updateCivToAll();
/*     */       }
/*     */       if (Game.menuManager.getInMultiLobby()) {
/*     */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */   }
/*     */ 
/*     */   public static void updateLobbyData() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void kickPlayer(SteamID targetSteamID) {
/*     */     try {
/*     */       if (targetSteamID == null || targetSteamID.equals(playerID) || steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(targetSteamID)) return;
/*     */       int civID = M_Players.removePlayer(targetSteamID);
/*     */       M_Players.rebuildLobbyPlayersOnly();
/*     */       M_Players.updateCivToAll();
/*     */       M_PlayersKick.serializeCommand(targetSteamID);
/*     */       steamMatchmaking.setLobbyMemberData(lobbyData.lobbyID, "kick_member", targetSteamID.toString());
/*     */       sendLobbyMessage(lobbyData.lobbyID, Game.lang.get("KickedFromTheLobby") + ((civID > 0) ? (": " + Game.getCiv(civID).getCivName()) : ""));
/*     */       steamNetworking.closeP2PSessionWithUser(targetSteamID);
/*     */       if (Game.menuManager.getInMultiLobby()) {
/*     */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void kickPlayer(int civID) {
/* 879 */     for (int i = 0; i < M_Players.players.size(); i++) {
/* 880 */       if (((M_Players.PlayerCiv)M_Players.players.get(i)).civID == civID) {
/* 881 */         kickPlayer(((M_Players.PlayerCiv)M_Players.players.get(i)).playerID);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void kickPlayerID(int id) {
/* 888 */     if (id >= 0 && id < M_Players.players.size()) {
/* 889 */       kickPlayer(((M_Players.PlayerCiv)M_Players.players.get(id)).playerID);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\SteamMultiManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
