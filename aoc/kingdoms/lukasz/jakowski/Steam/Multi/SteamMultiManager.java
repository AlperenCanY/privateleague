/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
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
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadSavingGame;
/*     */ import aoc.kingdoms.lukasz.menus.Multi.MultiGames;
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
/*  73 */   public static Lobby_MultiData lobbyData = new Lobby_MultiData();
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
/*     */     public String saveKey = "";
/*     */     public String password;
/*     */     public boolean gameStarted = false;
/*     */     public boolean coopEnabled = false;
/*     */     public boolean FOG_OF_WAR;
/*     */     public int difficulty;
/*     */     public int lobbyPlayers;
/*     */     public int lobbyPlayersMax;
/*     */   }
/*  91 */   public static List<Lobby_MultiData> lobbiesList = new ArrayList<>();
/*     */   
/*  93 */   public static List<String> lobbyChat = new ArrayList<>();
/*     */   public static final String MULTI_GIFT_PREFIX = "[AOH3_MULTI_GIFT];";
/*     */   public static final String HOTJOIN_PASSWORD_KEY = "password_joinable";
/*     */   public static final String LOBBY_DATA_COOP_KEY = "coop_enabled";
/*     */   public static String loadedSaveHostKey = "";
/*     */   public static String pendingJoinSaveKey = "";
/*     */   public static String pendingJoinLobbyName = "";
/*     */   private static boolean hotJoinSavePending = false;
/*     */   private static String hotJoinPendingSaveKey = "";
/*     */   private static int hotJoinReturnLocalCivID = 0;
/*     */   private static boolean hotJoinJoinRequestPending = false;
/*     */   private static boolean hotJoinLoadFromCurrentLobby = false;
/*     */   
/*     */   public static void clearData() {
/*  96 */     lobbyChat.clear();
/*  97 */     M_Players.players.clear();
/*     */     
/*  98 */     M_BattleStart.battleStartedList.clear();
/*  99 */     M_BattleStart.battleCommands_Buffer.clear();
/*     */     
/* 101 */     M_MoveUnits_Moved.movedArmies.clear();
/*     */     
/* 103 */     M_MoveUnits_Command_2.moveUnitsCommands.clear();
/* 104 */     M_MoveUnits_Command_2.moveUnitsCommands_Buffer.clear();
/*     */     
/* 106 */     M_Invest.provinceInvests.clear();
/* 107 */     M_TaxEfficiency.provinceInvests.clear();
/* 108 */     M_IncreaseManpower.provinceInvests.clear();
/* 109 */     M_GrowthRate.provinceInvests.clear();
/* 110 */     M_Infrastructure.provinceInvests.clear();
/*     */     
/* 112 */     M_ConvertReligion.provincesIDs.clear();
/* 113 */     M_CreateCore.provincesIDs.clear();
/*     */     
/* 115 */     M_BuildBuilding.provinceBuild.clear();
/*     */     
/* 117 */     M_Wonder.provincesIDs.clear();
/*     */     
/* 119 */     M_Advisor.advisorsUpdates.clear();
/*     */     
/* 121 */     M_ArmyRecruit.armyRecruitList.clear();
/*     */     
/* 123 */     M_Army_Merge.armies.clear();
/*     */     
/* 125 */     M_CreateNewArmy_AI.aiCreateNewArmyTasks.clear();
/* 126 */     M_CreateNewArmy_AI.aiCreateNewArmyTasks_CivID.clear();
/*     */     
/* 128 */     M_Rivals.data.clear();
/* 129 */     M_Alliance.data.clear();
/* 130 */     M_DefensivePact.data.clear();
/* 131 */     M_NonAggressionPact.data.clear();
/* 132 */     M_Guarantee.data.clear();
/* 133 */     M_OfferMilitaryAccess.data.clear();
/*     */     
/* 135 */     M_ImproveRelations.diplomacyData.clear();
/* 136 */     M_DamageRelations.diplomacyData.clear();
/*     */     
/* 138 */     M_SendInsult.data.clear();
/*     */     
/* 140 */     M_Research.unlockData.clear();
/* 141 */     M_AdvantageUnlock.unlockData.clear();
/*     */     
/* 143 */     M_General_Recruit_AI.generalRecruitList.clear();
/* 144 */     LeagueResourceMarketManager.clearData();
/* 145 */     hotJoinSavePending = false;
/* 146 */     hotJoinPendingSaveKey = "";
/* 147 */     hotJoinReturnLocalCivID = 0;
/* 148 */     hotJoinJoinRequestPending = false;
/* 149 */     hotJoinLoadFromCurrentLobby = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void init() {
/* 150 */     steamUser = new SteamUser(new SteamUserCallback()
/*     */         {
/*     */           public void onAuthSessionTicket(SteamAuthTicket param1SteamAuthTicket, SteamResult param1SteamResult) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onValidateAuthTicket(SteamID param1SteamID1, SteamAuth.AuthSessionResponse param1AuthSessionResponse, SteamID param1SteamID2) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onMicroTxnAuthorization(int param1Int, long param1Long, boolean param1Boolean) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onEncryptedAppTicket(SteamResult param1SteamResult) {}
/*     */         });
/* 172 */     steamFriends = new SteamFriends(new SteamFriendsCallback()
/*     */         {
/*     */           public void onSetPersonaNameResponse(boolean param1Boolean1, boolean param1Boolean2, SteamResult param1SteamResult) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onPersonaStateChange(SteamID param1SteamID, SteamFriends.PersonaChange param1PersonaChange) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onGameOverlayActivated(boolean param1Boolean) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onGameLobbyJoinRequested(SteamID param1SteamID1, SteamID param1SteamID2) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onAvatarImageLoaded(SteamID param1SteamID, int param1Int1, int param1Int2, int param1Int3) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onFriendRichPresenceUpdate(SteamID param1SteamID, int param1Int) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onGameRichPresenceJoinRequested(SteamID param1SteamID, String param1String) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onGameServerChangeRequested(String param1String1, String param1String2) {}
/*     */         });
/* 214 */     steamMatchmaking = new SteamMatchmaking(new SteamMatchmakingCallback()
/*     */         {
/*     */           public void onFavoritesListChanged(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, boolean param1Boolean, int param1Int6) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onLobbyInvite(SteamID param1SteamID1, SteamID param1SteamID2, long param1Long) {
/* 222 */             CFG.LOG("onLobbyInvite: , steamIDUser: " + String.valueOf(param1SteamID1) + ", steamIDLobby: " + String.valueOf(param1SteamID2) + ", gameID: " + param1Long);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onLobbyEnter(SteamID param1SteamID, int param1Int, boolean param1Boolean, SteamMatchmaking.ChatRoomEnterResponse param1ChatRoomEnterResponse) {
/* 229 */             CFG.LOG("onLobbyEnter: , steamIDLobby: " + String.valueOf(param1SteamID));
/*     */             
/* 231 */             if (param1ChatRoomEnterResponse == SteamMatchmaking.ChatRoomEnterResponse.Success) {
/* 232 */               CFG.LOG(Game.lang.get("SuccessfullyJoinedLobbyWithID") + ": " + Game.lang.get("SuccessfullyJoinedLobbyWithID"));
/*     */ 
/*     */               
/* 235 */               SteamMultiManager.refreshLobbyData(param1SteamID);
/*     */               
/* 253 */               CFG.LOG("onLobbyEnter: " + Game.lang.get("JoinedLobbyName") + ": " + SteamMultiManager.lobbyData.lobbyName);
/*     */               
/* 255 */               Game.menuManager.addToastGold(Game.lang.get("JoinedLobbyName") + ": " + Game.lang.get("JoinedLobbyName"), Images.v);
/*     */               
/* 257 */               SteamMultiManager.sendLobbyMessage2(SteamMultiManager.lobbyData.lobbyID, " " + Game.lang.get("HasEnteredTheLobby"));
/*     */               
/* 259 */               if (!SteamMultiManager.isHost()) {
/* 260 */                 Game.player.iCivID = 0;
/* 261 */                 M_Players.updateCivToHost();
/* 262 */                 if (SteamMultiManager.hotJoinJoinRequestPending && SteamMultiManager.lobbyData.saveKey != null && SteamMultiManager.lobbyData.saveKey.length() > 0) {
/* 263 */                   SteamMultiManager.hotJoinJoinRequestPending = false;
/* 264 */                   M_HotJoinSnapshot.requestSnapshot(SteamMultiManager.lobbyData.saveKey);
/*     */                 }
/*     */               } 
/*     */             } else {
/*     */               
/* 265 */               CFG.LOG("onLobbyEnter: " + Game.lang.get("FailedToJoinLobby") + ". " + Game.lang.get("Error") + ": " + param1ChatRoomEnterResponse.name());
/*     */               
/* 267 */               Game.menuManager.addToast_Error(Game.lang.get("FailedToJoinLobby") + " " + Game.lang.get("FailedToJoinLobby") + ": " + Game.lang.get("Error"), Images.x);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyDataUpdate(SteamID param1SteamID1, SteamID param1SteamID2, boolean param1Boolean) {
/* 273 */             CFG.LOG("onLobbyDataUpdate, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDMember: " + String.valueOf(param1SteamID2) + ", success: " + param1Boolean);
/*     */             
/* 275 */             if (param1Boolean) {
/* 276 */               SteamMultiManager.refreshLobbyData(param1SteamID1);
/* 277 */               SteamMultiManager.steamIDMember = param1SteamID2;
/*     */               
/*     */               try {
/* 280 */                 if (Game.menuManager.getInMultiLobby()) {
/* 281 */                   Game.menuManager.rebuildMultiLobby();
/* 282 */                   Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */                 }
/* 284 */               } catch (Exception exception) {
/* 285 */                 CFG.exceptionStack(exception);
/*     */               } 
/*     */               
/* 288 */               SteamMultiManager.updateIsHost();
/* 289 */               SteamMultiManager.updatePlayerID();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyChatUpdate(SteamID param1SteamID1, SteamID param1SteamID2, SteamID param1SteamID3, SteamMatchmaking.ChatMemberStateChange param1ChatMemberStateChange) {
/* 294 */             CFG.LOG("onLobbyChatUpdate, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDUserChanged: " + String.valueOf(param1SteamID2) + ", steamIDMakingChange: " + String.valueOf(param1SteamID3) + ", stateChange: " + param1ChatMemberStateChange.name());
/*     */             
/* 296 */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left)) {
/* 297 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*     */               
/* 299 */               String str2 = str1 + ": " + str1;
/*     */               
/* 301 */               SteamMultiManager.addLobbyChatMessage(str2);
/* 302 */               if (Game.menuManager.getInMultiLobby()) {
/* 303 */                 Game.menuManager.rebuildMultiLobby();
/*     */               }
/* 305 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 306 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */               }
/*     */             
/* 309 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected)) {
/* 310 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*     */               
/* 312 */               String str2 = str1 + ": " + str1;
/*     */               
/* 314 */               SteamMultiManager.addLobbyChatMessage(str2);
/* 315 */               if (Game.menuManager.getInMultiLobby()) {
/* 316 */                 Game.menuManager.rebuildMultiLobby();
/*     */               }
/* 318 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 319 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */               }
/*     */             
/* 322 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked)) {
/* 323 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*     */               
/* 325 */               String str2 = str1 + ": " + str1;
/*     */               
/* 327 */               SteamMultiManager.addLobbyChatMessage(str2);
/* 328 */               if (Game.menuManager.getInMultiLobby()) {
/* 329 */                 Game.menuManager.rebuildMultiLobby();
/*     */               }
/* 331 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 332 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */               }
/*     */             
/* 335 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/* 336 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*     */               
/* 338 */               String str2 = str1 + ": " + str1;
/*     */               
/* 340 */               SteamMultiManager.addLobbyChatMessage(str2);
/* 341 */               if (Game.menuManager.getInMultiLobby()) {
/* 342 */                 Game.menuManager.rebuildMultiLobby();
/*     */               }
/* 344 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 345 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */               } 
/*     */             } 
/*     */             
/*     */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/*     */               SteamMultiManager.handleLobbyMemberLeft(param1SteamID2);
/*     */             }
/*     */             
/* 349 */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Entered) && 
/* 350 */               SteamMultiManager.isHost()) {
/* 351 */               ByteBuffer byteBuffer = ByteBuffer.allocateDirect(8);
/*     */               
/* 353 */               byteBuffer.putInt(M_MessageType.EMPTY.ordinal());
/* 354 */               byteBuffer.putInt(0);
/*     */               
/* 356 */               byteBuffer.flip();
/*     */               
/* 358 */               SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*     */             } 
/*     */ 
/*     */             
/* 362 */             if (Game.menuManager.getInMultiLobby()) {
/* 363 */               Game.menuManager.rebuildMultiLobby();
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyChatMessage(SteamID param1SteamID1, SteamID param1SteamID2, SteamMatchmaking.ChatEntryType param1ChatEntryType, int param1Int) {
/*     */             try {
/* 370 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.Entered) {
/* 371 */                 String str = SteamMultiManager.steamFriends.getPersonaName();
/*     */                 
/* 373 */                 SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/* 374 */                 if (Game.menuManager.getInMultiLobby()) {
/* 375 */                   Game.menuManager.rebuildMultiLobby();
/*     */                 }
/*     */               } 
/*     */               
/* 379 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.Disconnected) {
/* 380 */                 String str = SteamMultiManager.steamFriends.getPersonaName();
/*     */                 
/* 382 */                 SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/* 383 */                 if (Game.menuManager.getInMultiLobby()) {
/* 384 */                   Game.menuManager.rebuildMultiLobby();
/*     */                 }
/*     */               } 
/*     */               
/* 388 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.ChatMsg) {
/*     */                 
/* 390 */                 ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4096);
/*     */ 
/*     */                 
/* 393 */                 SteamMatchmaking.ChatEntry chatEntry = new SteamMatchmaking.ChatEntry();
/*     */ 
/*     */                 
/*     */                 try {
/* 397 */                   int i = SteamMultiManager.steamMatchmaking.getLobbyChatEntry(param1SteamID1, param1Int, chatEntry, byteBuffer);
/*     */                   
/* 399 */                   if (i > 0) {
/*     */                     
/* 401 */                     byte[] arrayOfByte = new byte[i];
/* 402 */                     byteBuffer.get(arrayOfByte);
/*     */ 
/*     */                     
/* 405 */                     String str = new String(arrayOfByte);
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/*     */                     if (SteamMultiManager.handleHiddenLobbyCommand(str)) {
/*     */                       return;
/*     */                     }
/* 410 */                     if (str.indexOf(M_StartGame.HOTJOIN_RETURN_TO_LOBBY) >= 0) {
/* 411 */                       if (Game.player.iCivID > 0) {
/* 412 */                         SteamMultiManager.hotJoinReturnLocalCivID = Game.player.iCivID;
/*     */                       }
/* 411 */                       SteamMultiManager.enterHotJoinLobbyState();
/*     */                       return;
/*     */                     }
/* 414 */                     if (Game.menuManager.getInMultiLobby() && str.indexOf(M_StartGame.START_GAME) >= 0) {
/* 415 */                       M_StartGame.startGameAll();
/*     */                       
/* 413 */                       SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
/* 414 */                       SteamMultiManager.lobbyData.gameStarted = true;
/* 415 */                       SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID1, "game_started", "1");
/* 416 */                       SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID1, "password", SteamMultiManager.lobbyData.password);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/*     */                     }
/* 426 */                     else if (Game.menuManager.getInMultiLobby()) {
/* 427 */                       SteamMultiManager.addLobbyChatMessage(str);
/* 428 */                       Game.menuManager.rebuildMultiLobby();
/*     */                     } else {
/*     */                       
/* 431 */                       int j = 0;
/*     */                       
/* 433 */                       if (str.indexOf(";") > 0) {
/*     */                         try {
/* 435 */                           j = Integer.parseInt(str.substring(0, str.indexOf(';')));
/* 436 */                         } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */                         
/*     */                         try {
/* 441 */                           str = str.substring(str.indexOf(';') + 1, str.length());
/* 442 */                         } catch (Exception exception) {}
/*     */                       } 
/*     */ 
/*     */ 
/*     */                       
/* 447 */                       if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 448 */                         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, j));
/*     */                       }
/*     */                     }
/*     */                   
/*     */                   } else {
/*     */                     
/* 454 */                     Game.menuManager.addToast_Error("No chat message retrieved or invalid chat ID.");
/*     */                   } 
/* 456 */                 } catch (Exception exception) {
/* 457 */                   CFG.exceptionStack(exception);
/*     */                 } 
/*     */               } else {
/*     */                 
/* 461 */                 Game.menuManager.addToast_Error("Received a non-chat message: " + String.valueOf(param1ChatEntryType));
/*     */               } 
/* 463 */             } catch (Exception exception) {
/* 464 */               CFG.exceptionStack(exception);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyGameCreated(SteamID param1SteamID1, SteamID param1SteamID2, int param1Int, short param1Short) {
/* 470 */             CFG.LOG("onLobbyGameCreated, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDGameServer: " + param1SteamID2.getAccountID() + ", IP: " + param1Int + ", Port: " + param1Short);
/*     */             
/* 472 */             String str = Game.lang.get("LobbyCreated") + ", LobbyID: " + Game.lang.get("LobbyCreated");
/*     */             
/* 474 */             SteamMultiManager.addLobbyChatMessage(str);
/* 475 */             if (Game.menuManager.getInMultiLobby()) {
/* 476 */               Game.menuManager.rebuildMultiLobby();
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyMatchList(int param1Int) {
/* 482 */             CFG.LOG("onLobbyMatchList, lobbiesMatching: " + param1Int);
/*     */             
/*     */             try {
/* 485 */               SteamMultiManager.lobbiesList.clear();
/*     */               
/* 487 */               for (byte b = 0; b < param1Int; b++) {
/* 488 */                 SteamMultiManager.Lobby_MultiData lobby_MultiData = new SteamMultiManager.Lobby_MultiData();
/*     */                 
/* 490 */                 lobby_MultiData.lobbyID = SteamMultiManager.steamMatchmaking.getLobbyByIndex(b);
/* 491 */                 lobby_MultiData.lobbyName = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "name");
/* 492 */                 lobby_MultiData.lobbyMapID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "map_id");
/* 493 */                 lobby_MultiData.lobbyScenarioID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "scenario_id");
/* 494 */                 lobby_MultiData.saveKey = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "save_key");
/* 495 */                 lobby_MultiData.password = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "password");
/* 496 */                 lobby_MultiData.gameStarted = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "game_started").equals("1");
/* 497 */                 lobby_MultiData.coopEnabled = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, LOBBY_DATA_COOP_KEY).equals("1");
/*     */                 
/* 498 */                 lobby_MultiData.lobbyPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(lobby_MultiData.lobbyID);
/* 499 */                 lobby_MultiData.lobbyPlayersMax = SteamMultiManager.steamMatchmaking.getLobbyMemberLimit(lobby_MultiData.lobbyID);
/*     */                 
/* 501 */                 SteamMultiManager.lobbiesList.add(lobby_MultiData);
/*     */               } 
/*     */               
/* 504 */               if (SteamMultiManager.pendingJoinSaveKey.length() > 0) {
/* 505 */                 if (!SteamMultiManager.tryJoinPendingSaveLobby()) {
/* 506 */                   MultiGames.sSearch = SteamMultiManager.pendingJoinLobbyName;
/* 507 */                   if (Game.menuManager.getInMultiGames()) {
/* 508 */                     Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*     */                   }
/*     */                 }
/* 511 */               } else if (Game.menuManager.getInMultiGames()) {
/* 512 */                 Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*     */               }
/* 514 */             } catch (Exception exception) {
/* 515 */               CFG.exceptionStack(exception);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyKicked(SteamID param1SteamID1, SteamID param1SteamID2, boolean param1Boolean) {
/* 513 */             CFG.LOG("onLobbyKicked, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDAdmin: " + String.valueOf(param1SteamID2) + ", kickedDueToDisconnect: " + param1Boolean);
/*     */             
/* 515 */             Game.menuManager.addToast_Error("KickedFromTheLobby", Images.x);
/*     */           }
/*     */ 
/*     */           
/*     */           public void onLobbyCreated(SteamResult param1SteamResult, SteamID param1SteamID) {
/* 520 */             CFG.LOG("onLobbyCreated, steamIDLobby: " + String.valueOf(param1SteamID) + ", result: " + param1SteamResult.name());
/*     */             
/* 522 */             Game.menuManager.addToastGold(Game.lang.get("Result") + ": " + Game.lang.get("Result"), Images.settings);
/*     */             
/* 524 */             if (param1SteamResult == SteamResult.OK) {
/* 525 */               SteamMultiManager.lobbyData.lobbyID = param1SteamID;
/*     */               
/*     */               String lobbyPassword = MultiLobbyCreate.visibilityType ? "" : MultiLobbyCreate.password;
/* 527 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "name", MultiLobbyCreate.sName);
/* 528 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "map_id", ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder);
/* 529 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "scenario_id", Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID));
/* 530 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "password", lobbyPassword);
/* 531 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "game_started", "0");
/* 532 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "save_key", (SteamMultiManager.loadedSaveHostKey == null) ? "" : SteamMultiManager.loadedSaveHostKey);
/* 533 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, HOTJOIN_PASSWORD_KEY, lobbyPassword);
/* 534 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, LOBBY_DATA_COOP_KEY, "0");
/*     */ 
/*     */               
/* 534 */               SteamMultiManager.lobbyData.lobbyName = MultiLobbyCreate.sName;
/* 535 */               SteamMultiManager.lobbyData.lobbyMapID = ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder;
/* 536 */               SteamMultiManager.lobbyData.lobbyScenarioID = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/* 537 */               SteamMultiManager.lobbyData.saveKey = (SteamMultiManager.loadedSaveHostKey == null) ? "" : SteamMultiManager.loadedSaveHostKey;
/* 537 */               SteamMultiManager.lobbyData.password = lobbyPassword;
/* 538 */               SteamMultiManager.lobbyData.coopEnabled = false;
/*     */               
/* 539 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "fog", Game.FOG_OF_WAR ? "1" : "0");
/* 540 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "difficulty", "" + Game.difficultyID);
/* 541 */               SteamMultiManager.loadedSaveHostKey = "";
/*     */ 
/*     */               
/* 543 */               M_Players.players.clear();
/* 544 */               M_Players.players.add(new M_Players.PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/*     */               
/* 546 */               M_Players.updateCivToAll();
/*     */             } else {
/*     */               
/* 549 */               Game.menuManager.addToast_Error(Game.lang.get("CreateLobby") + ": " + Game.lang.get("CreateLobby") + ": " + Game.lang.get("Result"), Images.x);
/* 550 */               Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onFavoritesListAccountsUpdated(SteamResult param1SteamResult) {
/* 556 */             CFG.LOG("onFavoritesListAccountsUpdated, result: " + param1SteamResult.toString());
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 561 */     steamNetworking = new SteamNetworking(new SteamNetworkingCallback()
/*     */         {
/*     */           public void onP2PSessionConnectFail(SteamID param1SteamID, SteamNetworking.P2PSessionError param1P2PSessionError) {
/* 564 */             CFG.LOG("onP2PSessionConnectFail, steamIDRemote: " + String.valueOf(param1SteamID) + ", sessionError: " + param1P2PSessionError.name());
/*     */             
/* 566 */             String str = Game.lang.get("P2PSessionConnectFail") + ": " + Game.lang.get("P2PSessionConnectFail");
/*     */             
/* 568 */             SteamMultiManager.addLobbyChatMessage(str);
/* 569 */             if (Game.menuManager.getInMultiLobby()) {
/* 570 */               Game.menuManager.rebuildMultiLobby();
/*     */             }
/* 572 */             else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 573 */               Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void onP2PSessionRequest(SteamID param1SteamID) {
/* 579 */             CFG.LOG("onP2PSessionRequest, steamIDRemote: " + String.valueOf(param1SteamID));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public static void createLobby() {
/* 586 */     lobbyChat.clear();
/* 587 */     SteamAPICall steamAPICall = steamMatchmaking.createLobby(MultiLobbyCreate.visibilityType ? SteamMatchmaking.LobbyType.Public : SteamMatchmaking.LobbyType.Public, MultiLobbyCreate.players);
/*     */     
/* 589 */     lobbyData.lobbyPlayers = 1;
/* 590 */     lobbyData.lobbyPlayersMax = MultiLobbyCreate.players;
/*     */     
/* 592 */     lobbyData.gameStarted = false;
/* 593 */     lobbyData.coopEnabled = false;
/*     */     
/* 594 */     lobbyData.FOG_OF_WAR = Game.FOG_OF_WAR;
/* 595 */     lobbyData.difficulty = Game.difficultyID;
/*     */   }
/*     */ 
/*     */   public static void prepareLoadedSaveHost(String saveKey) {
/* 599 */     loadedSaveHostKey = ((saveKey == null) ? "" : saveKey);
/*     */   }
/*     */ 
/*     */   public static void prepareLoadedSaveJoin(String saveKey, String lobbyName) {
/* 603 */     pendingJoinSaveKey = ((saveKey == null) ? "" : saveKey);
/* 604 */     pendingJoinLobbyName = ((lobbyName == null) ? "" : lobbyName);
/*     */   }
/*     */ 
/*     */   public static void resetLoadedSaveLinkState() {
/* 608 */     loadedSaveHostKey = "";
/* 609 */     pendingJoinSaveKey = "";
/* 610 */     pendingJoinLobbyName = "";
/* 611 */     hotJoinLoadFromCurrentLobby = false;
/*     */   }
/*     */   
/*     */   public static void beginHotJoinJoin(Lobby_MultiData lobby) {
/*     */     try {
/* 615 */       if (lobby == null || lobby.lobbyID == null || lobby.saveKey == null || lobby.saveKey.length() == 0) {
/*     */         return;
/*     */       }
/* 618 */       hotJoinJoinRequestPending = true;
/* 619 */       hotJoinLoadFromCurrentLobby = false;
/* 620 */       pendingJoinSaveKey = lobby.saveKey;
/* 621 */       pendingJoinLobbyName = lobby.lobbyName;
/* 622 */       steamMatchmaking.joinLobby(lobby.lobbyID);
/* 623 */       Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/*     */     } catch (Exception exception) {
/* 625 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void markHotJoinSnapshotReady(String saveKey) {
/* 630 */     pendingJoinSaveKey = ((saveKey == null) ? "" : saveKey);
/* 631 */     hotJoinLoadFromCurrentLobby = true;
/*     */   }
/*     */   
/*     */   public static boolean consumeHotJoinLoadFromCurrentLobby() {
/* 635 */     boolean result = hotJoinLoadFromCurrentLobby;
/* 636 */     hotJoinLoadFromCurrentLobby = false;
/* 637 */     hotJoinJoinRequestPending = false;
/* 638 */     return result;
/*     */   }
/*     */ 
/*     */   public static boolean tryJoinPendingSaveLobby() {
/*     */     try {
/* 614 */       if (pendingJoinSaveKey == null || pendingJoinSaveKey.length() == 0) {
/* 615 */         return false;
/*     */       }
/* 617 */       for (int i = 0; i < lobbiesList.size(); i++) {
/* 618 */         Lobby_MultiData lobby = lobbiesList.get(i);
/* 619 */         if (!lobby.gameStarted && pendingJoinSaveKey.equals(lobby.saveKey)) {
/* 620 */           if (lobby.password != null && lobby.password.length() > 0) {
/* 621 */             return false;
/*     */           }
/* 623 */           steamMatchmaking.joinLobby(lobby.lobbyID);
/* 624 */           Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
/* 625 */           updateIsHost();
/* 626 */           pendingJoinSaveKey = "";
/* 627 */           pendingJoinLobbyName = "";
/* 628 */           return true;
/*     */         } 
/*     */       } 
/* 631 */     } catch (Exception exception) {
/* 632 */       CFG.exceptionStack(exception);
/*     */     } 
/* 634 */     return false;
/*     */   }
/*     */   
/*     */   public static void sendLobbyMessage(SteamID paramSteamID, String paramString) {
/* 599 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/* 600 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, steamFriends.getPersonaName() + ": " + paramString);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void sendLobbyMessage2(SteamID paramSteamID, String paramString) {
/* 605 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/* 606 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, steamFriends.getPersonaName() + paramString);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void sendLobbyMessage3(SteamID paramSteamID, String paramString) {
/* 611 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/* 612 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, paramString);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void sendLobbyMessage_InGame(SteamID paramSteamID, String paramString) {
/* 617 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/* 618 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, "" + Game.player.iCivID + ";" + paramString);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void addLobbyChatMessage(String paramString) {
/* 623 */     lobbyChat.add(paramString);
/*     */     
/* 625 */     if (lobbyChat.size() > 15) {
/* 626 */       lobbyChat.remove(0);
/*     */     }
/*     */   }
/*     */ 
/*     */   public static boolean handleHiddenLobbyCommand(String paramString) {
/*     */     try {
/*     */       if (paramString == null) {
/*     */         return false;
/*     */       }
/*     */       if (paramString.startsWith(MULTI_GIFT_PREFIX)) {
/*     */         String[] data = paramString.substring(MULTI_GIFT_PREFIX.length()).split(";");
/*     */         if (data.length >= 3) {
/*     */           int fromCivID = Integer.parseInt(data[0].trim());
/*     */           int toCivID = Integer.parseInt(data[1].trim());
/*     */           int clicks = Integer.parseInt(data[2].trim());
/*     */           if (fromCivID != Game.player.iCivID) {
/*     */             DiplomacyManager.giftGold(fromCivID, toCivID, clicks);
/*     */           }
/*     */         }
/*     */         return true;
/*     */       } 
/*     */       if (LeagueResourceMarketManager.handleHiddenCommand(paramString)) {
/*     */         return true;
/*     */       }
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     }
/*     */     
/*     */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 632 */   public static SteamID playerID = new SteamID();
/*     */   public static boolean isHost = false;
/*     */   
/*     */   public static void updatePlayerID() {
/* 636 */     playerID = steamUser.getSteamID();
/*     */   }
/*     */   
/*     */   public static boolean isPlayer(SteamID paramSteamID) {
/* 640 */     return paramSteamID.equals(playerID);
/*     */   }
/*     */   
/*     */   public static void updateIsHost() {
/*     */     try {
/* 645 */       isHost = steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamUser.getSteamID());
/* 646 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */   public static boolean isLobbyMember(SteamID paramSteamID) {
/*     */     try {
/*     */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       for (byte b = 0; b < i; b++) {
/*     */         if (steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b).equals(paramSteamID)) {
/*     */           return true;
/*     */         }
/*     */       }
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/*     */     return false;
/*     */   }
/*     */   
/*     */   public static void handleLobbyMemberLeft(SteamID paramSteamID) {
/*     */     try {
/*     */       boolean removed = M_Players.removePlayer(paramSteamID);
/*     */       updateIsHost();
/*     */       if (removed && isHost()) {
/*     */         Game.gameThread.play = true;
/*     */         M_Players.updateCivToAll();
/*     */         aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState.updateGameState();
/*     */       }
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isHost() {
/*     */     updateIsHost();
/* 652 */     return isHost;
/*     */   }
/*     */   
/*     */   public static String buildHotJoinSaveKey() {
/* 656 */     if (lobbyData.saveKey != null && lobbyData.saveKey.length() > 0) {
/* 657 */       return lobbyData.saveKey;
/*     */     }
/* 659 */     String lobbyToken = (lobbyData.lobbyID == null) ? "0" : lobbyData.lobbyID.toString();
/* 660 */     return ("hotjoin_" + lobbyToken + "_" + CFG.currentTimeMillis).replace(" ", "_");
/*     */   }
/*     */   
/*     */   public static void requestHotJoinSnapshot() {
/* 664 */     if (!isHost() || lobbyData == null || lobbyData.lobbyID == null) {
/*     */       return;
/*     */     }
/* 667 */     hotJoinPendingSaveKey = buildHotJoinSaveKey();
/* 668 */     hotJoinSavePending = true;
/* 669 */     hotJoinReturnLocalCivID = Game.player.iCivID;
/* 670 */     SaveGameManager.saveKey = hotJoinPendingSaveKey;
/* 671 */     Menu_LoadSavingGame.goToMenu = View.MULTIPLAYER_LOBBY;
/* 672 */     Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVE_GAME);
/*     */   }
/*     */   
/*     */   public static boolean hasPendingHotJoinSnapshot() {
/* 675 */     return hotJoinSavePending;
/*     */   }
/*     */   
/*     */   public static void finishPendingHotJoinSnapshot() {
/* 679 */     if (!hotJoinSavePending || !isHost() || lobbyData == null || lobbyData.lobbyID == null) {
/*     */       return;
/*     */     }
/*     */     try {
/* 683 */       lobbyData.saveKey = hotJoinPendingSaveKey;
/* 684 */       lobbyData.gameStarted = false;
/* 685 */       lobbyData.password = "";
/* 686 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "save_key", hotJoinPendingSaveKey);
/* 687 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "game_started", "0");
/* 688 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "password", "");
/* 689 */       M_StartGame.startHotJoin(lobbyData.lobbyID);
/* 690 */     } catch (Exception exception) {
/* 691 */       CFG.exceptionStack(exception);
/*     */     } finally {
/* 693 */       hotJoinSavePending = false;
/* 694 */       hotJoinPendingSaveKey = "";
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void enterHotJoinLobbyState() {
/*     */     try {
/* 700 */       if (steamMatchmaking != null && lobbyData != null && lobbyData.lobbyID != null) {
/* 701 */         lobbyData.saveKey = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "save_key");
/* 702 */         lobbyData.password = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "password");
/* 703 */         lobbyData.gameStarted = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "game_started").equals("1");
/*     */       }
/* 705 */       if (hotJoinReturnLocalCivID <= 0) {
/* 706 */         M_Players.PlayerCiv playerCiv = M_Players.getPlayerBySteamID(playerID);
/* 707 */         if (playerCiv != null && playerCiv.civID > 0) {
/* 708 */           hotJoinReturnLocalCivID = playerCiv.civID;
/*     */         }
/*     */       }
/* 711 */       if (hotJoinReturnLocalCivID > 0) {
/* 712 */         Game.player.iCivID = hotJoinReturnLocalCivID;
/*     */       }
/* 714 */       Game.gameThread.play = false;
/* 715 */       Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/* 716 */       if (isHost()) {
/* 717 */         M_Players.updateHostCiv();
/* 718 */       } else if (Game.player.iCivID > 0) {
/* 719 */         M_Players.updateCivToHost();
/*     */       }
/* 721 */       Game.menuManager.rebuildMultiLobby();
/* 722 */       Game.menuManager.rebuildNewGameCiv_MultiLobby();
/* 723 */     } catch (Exception exception) {
/* 724 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 657 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 659 */       for (byte b = 0; b < i; b++) {
/* 660 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 662 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*     */           
/* 664 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 669 */     } catch (Exception exception) {
/* 670 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToHost_Large(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 676 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 678 */       for (byte b = 0; b < i; b++) {
/* 679 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 681 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*     */           
/* 683 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelLarge);
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 688 */     } catch (Exception exception) {
/* 689 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToHost_Command(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 695 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 697 */       for (byte b = 0; b < i; b++) {
/* 698 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 700 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*     */           
/* 702 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommands);
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 707 */     } catch (Exception exception) {
/* 708 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 714 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 716 */       for (byte b = 0; b < i; b++) {
/* 717 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 719 */         if (!isPlayer(steamID))
/*     */         {
/* 721 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */         }
/*     */       } 
/* 724 */     } catch (Exception exception) {
/* 725 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_Large(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 731 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 733 */       for (byte b = 0; b < i; b++) {
/* 734 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 736 */         if (!isPlayer(steamID))
/*     */         {
/* 738 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelLarge);
/*     */         }
/*     */       } 
/* 741 */     } catch (Exception exception) {
/* 742 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_MoveUnits(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 748 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 750 */       for (byte b = 0; b < i; b++) {
/* 751 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 753 */         if (!isPlayer(steamID))
/*     */         {
/* 755 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelCommandsLarge);
/*     */         }
/*     */       } 
/* 758 */     } catch (Exception exception) {
/* 759 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_Command(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 765 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 767 */       for (byte b = 0; b < i; b++) {
/* 768 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 770 */         if (!isPlayer(steamID))
/*     */         {
/* 772 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommands);
/*     */         }
/*     */       } 
/* 775 */     } catch (Exception exception) {
/* 776 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_CommandsLarge(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 782 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 784 */       for (byte b = 0; b < i; b++) {
/* 785 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 787 */         if (!isPlayer(steamID))
/*     */         {
/* 789 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommandsLarge);
/*     */         }
/*     */       } 
/* 792 */     } catch (Exception exception) {
/* 793 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayer_Kick(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/*     */     try {
/* 799 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 801 */       for (byte b = 0; b < i; b++) {
/* 802 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 804 */         if (steamID.equals(paramSteamID))
/*     */         {
/* 806 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */         }
/*     */       } 
/* 809 */     } catch (Exception exception) {
/* 810 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayer_Large(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/*     */     try {
/* 814 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 816 */       for (byte b = 0; b < i; b++) {
/* 817 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 819 */         if (steamID.equals(paramSteamID))
/*     */         {
/* 821 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelLarge);
/*     */         }
/*     */       } 
/* 824 */     } catch (Exception exception) {
/* 825 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_GameState(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 816 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 818 */       for (byte b = 0; b < i; b++) {
/* 819 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 821 */         if (!isPlayer(steamID))
/*     */         {
/* 823 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelGameState);
/*     */         }
/*     */       } 
/* 826 */     } catch (Exception exception) {
/* 827 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendDataToPlayers_AllChannelsTurns(ByteBuffer paramByteBuffer, int paramInt) {
/*     */     try {
/* 833 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*     */       
/* 835 */       for (byte b = 0; b < i; b++) {
/* 836 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*     */         
/* 838 */         if (!isPlayer(steamID)) {
/* 839 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, paramInt);
/*     */         }
/*     */       } 
/* 842 */     } catch (Exception exception) {
/* 843 */       CFG.exceptionStack(exception);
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
/*     */   public static void updateLobbyData() {}
/*     */   
/*     */   public static void refreshLobbyData(SteamID lobbyID) {
/*     */     try {
/*     */       if (steamMatchmaking == null || lobbyID == null) {
/*     */         return;
/*     */       }
/*     */       lobbyData.lobbyID = lobbyID;
/*     */       lobbyData.lobbyName = steamMatchmaking.getLobbyData(lobbyID, "name");
/*     */       lobbyData.lobbyMapID = steamMatchmaking.getLobbyData(lobbyID, "map_id");
/*     */       lobbyData.lobbyScenarioID = steamMatchmaking.getLobbyData(lobbyID, "scenario_id");
/*     */       lobbyData.saveKey = steamMatchmaking.getLobbyData(lobbyID, "save_key");
/*     */       lobbyData.password = steamMatchmaking.getLobbyData(lobbyID, "password");
/*     */       lobbyData.gameStarted = steamMatchmaking.getLobbyData(lobbyID, "game_started").equals("1");
/*     */       lobbyData.coopEnabled = steamMatchmaking.getLobbyData(lobbyID, LOBBY_DATA_COOP_KEY).equals("1");
/*     */       lobbyData.FOG_OF_WAR = steamMatchmaking.getLobbyData(lobbyID, "fog").equals("1");
/*     */       try {
/*     */         lobbyData.difficulty = Integer.parseInt(steamMatchmaking.getLobbyData(lobbyID, "difficulty"));
/*     */       } catch (Exception exception) {
/*     */         CFG.exceptionStack(exception);
/*     */       } 
/*     */       lobbyData.lobbyPlayers = steamMatchmaking.getNumLobbyMembers(lobbyID);
/*     */       lobbyData.lobbyPlayersMax = steamMatchmaking.getLobbyMemberLimit(lobbyID);
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isCoopEnabled() {
/*     */     return (lobbyData != null && lobbyData.coopEnabled);
/*     */   }
/*     */   
/*     */   public static void setCoopEnabled(boolean enabled) {
/*     */     try {
/*     */       lobbyData.coopEnabled = enabled;
/*     */       if (isHost() && steamMatchmaking != null && lobbyData != null && lobbyData.lobbyID != null) {
/*     */         steamMatchmaking.setLobbyData(lobbyData.lobbyID, LOBBY_DATA_COOP_KEY, enabled ? "1" : "0");
/*     */       }
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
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
/*     */   public static void kickPlayer(SteamID paramSteamID) {
/* 865 */     int i = 0;
/*     */     
/* 867 */     for (byte b = 0; b < M_Players.players.size(); b++) {
/* 868 */       if (((M_Players.PlayerCiv)M_Players.players.get(b)).playerID.toString().equals(paramSteamID.toString())) {
/* 869 */         i = ((M_Players.PlayerCiv)M_Players.players.get(b)).civID;
/* 870 */         M_Players.players.remove(b);
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 875 */     M_PlayersKick.serializeCommand(paramSteamID);
/*     */     
/* 877 */     steamMatchmaking.setLobbyMemberData(lobbyData.lobbyID, "kick_member", paramSteamID.toString());
/* 878 */     sendLobbyMessage(lobbyData.lobbyID, Game.lang.get("KickedFromTheLobby") + Game.lang.get("KickedFromTheLobby"));
/* 879 */     steamNetworking.closeP2PSessionWithUser(paramSteamID);
/*     */     
/* 881 */     if (Game.menuManager.getInMultiLobby()) {
/* 882 */       Game.menuManager.rebuildMultiLobby();
/*     */     }
/*     */   }
/*     */   
/*     */   public static void kickPlayer(int paramInt) {
/* 887 */     for (byte b = 0; b < M_Players.players.size(); b++) {
/* 888 */       if (((M_Players.PlayerCiv)M_Players.players.get(b)).civID == paramInt) {
/* 889 */         kickPlayer(((M_Players.PlayerCiv)M_Players.players.get(b)).playerID);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void kickPlayerID(int paramInt) {
/* 896 */     kickPlayer(((M_Players.PlayerCiv)M_Players.players.get(paramInt)).playerID);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\SteamMultiManager.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */
