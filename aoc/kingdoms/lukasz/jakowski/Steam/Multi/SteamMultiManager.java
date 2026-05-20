/*      */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Merge;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy_AI;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleStart;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_AdvantageUnlock;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Research;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_Alliance;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Guarantee;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Rivals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SendInsult;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_AI;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Moved;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuilding;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_ConvertReligion;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_CreateCore;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_GrowthRate;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_IncreaseManpower;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Infrastructure;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Invest;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_TaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Wonder;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*      */ import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadSavingGame;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiGames;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobbyCreate;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.codedisaster.steamworks.SteamAPICall;
/*      */ import com.codedisaster.steamworks.SteamAuth;
/*      */ import com.codedisaster.steamworks.SteamAuthTicket;
/*      */ import com.codedisaster.steamworks.SteamFriends;
/*      */ import com.codedisaster.steamworks.SteamFriendsCallback;
/*      */ import com.codedisaster.steamworks.SteamID;
/*      */ import com.codedisaster.steamworks.SteamMatchmaking;
/*      */ import com.codedisaster.steamworks.SteamMatchmakingCallback;
/*      */ import com.codedisaster.steamworks.SteamNetworking;
/*      */ import com.codedisaster.steamworks.SteamNetworkingCallback;
/*      */ import com.codedisaster.steamworks.SteamResult;
/*      */ import com.codedisaster.steamworks.SteamUser;
/*      */ import com.codedisaster.steamworks.SteamUserCallback;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class SteamMultiManager
/*      */ {
/*      */   public static SteamNetworking steamNetworking;
/*      */   public static SteamMatchmaking steamMatchmaking;
/*      */   public static SteamFriends steamFriends;
/*      */   public static SteamUser steamUser;
/*      */   public static SteamID steamID;
/*      */   public static SteamID steamIDMember;
/*   78 */   public static Lobby_MultiData lobbyData = new Lobby_MultiData();
/*      */ 
/*      */   
/*      */   public static class Lobby_MultiData
/*      */   {
/*      */     public SteamID lobbyID;
/*      */     
/*      */     public String lobbyName;
/*      */     
/*      */     public String lobbyMapID;
/*      */     public String lobbyScenarioID;
/*   89 */     public String saveKey = "";
/*      */     public String password;
/*      */     public boolean gameStarted = false;
/*      */     public boolean coopEnabled = false;
/*      */     public boolean FOG_OF_WAR;
/*      */     public int difficulty;
/*      */     public int lobbyPlayers;
/*      */     public int lobbyPlayersMax;
/*      */   }
/*   98 */   public static List<Lobby_MultiData> lobbiesList = new ArrayList<>();
/*      */   
/*  100 */   public static List<String> lobbyChat = new ArrayList<>();
/*      */   public static final String MULTI_GIFT_PREFIX = "[AOH3_MULTI_GIFT];";
/*      */   public static final String HOTJOIN_PASSWORD_KEY = "password_joinable";
/*      */   public static final String LOBBY_DATA_COOP_KEY = "coop_enabled";
/*  104 */   public static String loadedSaveHostKey = "";
/*  105 */   public static String pendingJoinSaveKey = "";
/*  106 */   public static String pendingJoinLobbyName = "";
/*      */   private static boolean hotJoinSavePending = false;
/*  108 */   private static String hotJoinPendingSaveKey = "";
/*  109 */   private static int hotJoinReturnLocalCivID = 0;
/*      */   private static boolean hotJoinJoinRequestPending = false;
/*      */   private static boolean hotJoinLoadFromCurrentLobby = false;
/*      */   
/*      */   public static void clearData() {
/*  114 */     lobbyChat.clear();
/*  115 */     M_Players.players.clear();
/*      */     
/*  117 */     M_BattleStart.battleStartedList.clear();
/*  118 */     M_BattleStart.battleCommands_Buffer.clear();
/*      */     
/*  120 */     M_MoveUnits_Moved.movedArmies.clear();
/*      */     
/*  122 */     M_MoveUnits_Command_2.moveUnitsCommands.clear();
/*  123 */     M_MoveUnits_Command_2.moveUnitsCommands_Buffer.clear();
/*      */     
/*  125 */     M_Invest.provinceInvests.clear();
/*  126 */     M_TaxEfficiency.provinceInvests.clear();
/*  127 */     M_IncreaseManpower.provinceInvests.clear();
/*  128 */     M_GrowthRate.provinceInvests.clear();
/*  129 */     M_Infrastructure.provinceInvests.clear();
/*      */     
/*  131 */     M_ConvertReligion.provincesIDs.clear();
/*  132 */     M_CreateCore.provincesIDs.clear();
/*      */     
/*  134 */     M_BuildBuilding.provinceBuild.clear();
/*      */     
/*  136 */     M_Wonder.provincesIDs.clear();
/*      */     
/*  138 */     M_Advisor.advisorsUpdates.clear();
/*      */     
/*  140 */     M_ArmyRecruit.armyRecruitList.clear();
/*      */     
/*  142 */     M_Army_Merge.armies.clear();
/*      */     
/*  144 */     M_CreateNewArmy_AI.aiCreateNewArmyTasks.clear();
/*  145 */     M_CreateNewArmy_AI.aiCreateNewArmyTasks_CivID.clear();
/*      */     
/*  147 */     M_Rivals.data.clear();
/*  148 */     M_Alliance.data.clear();
/*  149 */     M_DefensivePact.data.clear();
/*  150 */     M_NonAggressionPact.data.clear();
/*  151 */     M_Guarantee.data.clear();
/*  152 */     M_OfferMilitaryAccess.data.clear();
/*      */     
/*  154 */     M_ImproveRelations.diplomacyData.clear();
/*  155 */     M_DamageRelations.diplomacyData.clear();
/*      */     
/*  157 */     M_SendInsult.data.clear();
/*      */     
/*  159 */     M_Research.unlockData.clear();
/*  160 */     M_AdvantageUnlock.unlockData.clear();
/*      */     
/*  162 */     M_General_Recruit_AI.generalRecruitList.clear();
/*  163 */     LeagueResourceMarketManager.clearData();
/*  164 */     hotJoinSavePending = false;
/*  165 */     hotJoinPendingSaveKey = "";
/*  166 */     hotJoinReturnLocalCivID = 0;
/*  167 */     hotJoinJoinRequestPending = false;
/*  168 */     hotJoinLoadFromCurrentLobby = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void init() {
/*      */     if (VDSClient.isEnabled()) {
/*      */       steamMatchmaking = VDSMatchmaking.createProxy();
/*      */       steamFriends = VDSFriends.createProxy();
/*      */       updatePlayerID();
/*      */       return;
/*      */     }
/*  175 */     steamUser = new SteamUser(new SteamUserCallback()
/*      */         {
/*      */           public void onAuthSessionTicket(SteamAuthTicket param1SteamAuthTicket, SteamResult param1SteamResult) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onValidateAuthTicket(SteamID param1SteamID1, SteamAuth.AuthSessionResponse param1AuthSessionResponse, SteamID param1SteamID2) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onMicroTxnAuthorization(int param1Int, long param1Long, boolean param1Boolean) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onEncryptedAppTicket(SteamResult param1SteamResult) {}
/*      */         });
/*  197 */     steamFriends = new SteamFriends(new SteamFriendsCallback()
/*      */         {
/*      */           public void onSetPersonaNameResponse(boolean param1Boolean1, boolean param1Boolean2, SteamResult param1SteamResult) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onPersonaStateChange(SteamID param1SteamID, SteamFriends.PersonaChange param1PersonaChange) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onGameOverlayActivated(boolean param1Boolean) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onGameLobbyJoinRequested(SteamID param1SteamID1, SteamID param1SteamID2) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onAvatarImageLoaded(SteamID param1SteamID, int param1Int1, int param1Int2, int param1Int3) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onFriendRichPresenceUpdate(SteamID param1SteamID, int param1Int) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onGameRichPresenceJoinRequested(SteamID param1SteamID, String param1String) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onGameServerChangeRequested(String param1String1, String param1String2) {}
/*      */         });
/*  239 */     steamMatchmaking = new SteamMatchmaking(new SteamMatchmakingCallback()
/*      */         {
/*      */           public void onFavoritesListChanged(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, boolean param1Boolean, int param1Int6) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onLobbyInvite(SteamID param1SteamID1, SteamID param1SteamID2, long param1Long) {
/*  247 */             CFG.LOG("onLobbyInvite: , steamIDUser: " + String.valueOf(param1SteamID1) + ", steamIDLobby: " + String.valueOf(param1SteamID2) + ", gameID: " + param1Long);
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onLobbyEnter(SteamID param1SteamID, int param1Int, boolean param1Boolean, SteamMatchmaking.ChatRoomEnterResponse param1ChatRoomEnterResponse) {
/*  254 */             CFG.LOG("onLobbyEnter: , steamIDLobby: " + String.valueOf(param1SteamID));
/*      */             
/*  256 */             if (param1ChatRoomEnterResponse == SteamMatchmaking.ChatRoomEnterResponse.Success) {
/*  257 */               CFG.LOG(Game.lang.get("SuccessfullyJoinedLobbyWithID") + ": " + Game.lang.get("SuccessfullyJoinedLobbyWithID"));
/*      */ 
/*      */               
/*  260 */               SteamMultiManager.refreshLobbyData(param1SteamID);
/*      */               
/*  262 */               CFG.LOG("onLobbyEnter: " + Game.lang.get("JoinedLobbyName") + ": " + SteamMultiManager.lobbyData.lobbyName);
/*      */               
/*  264 */               Game.menuManager.addToastGold(Game.lang.get("JoinedLobbyName") + ": " + Game.lang.get("JoinedLobbyName"), Images.v);
/*      */               
/*  266 */               SteamMultiManager.sendLobbyMessage2(SteamMultiManager.lobbyData.lobbyID, " " + Game.lang.get("HasEnteredTheLobby"));
/*      */               
/*  268 */               if (!SteamMultiManager.isHost()) {
/*  269 */                 Game.player.iCivID = 0;
/*  270 */                 M_Players.updateCivToHost();
/*  271 */                 if (SteamMultiManager.hotJoinJoinRequestPending && SteamMultiManager.lobbyData.saveKey != null && SteamMultiManager.lobbyData.saveKey.length() > 0) {
/*  272 */                   SteamMultiManager.hotJoinJoinRequestPending = false;
/*  273 */                   M_HotJoinSnapshot.requestSnapshot(SteamMultiManager.lobbyData.saveKey);
/*      */                 } 
/*      */               } 
/*      */             } else {
/*      */               
/*  278 */               CFG.LOG("onLobbyEnter: " + Game.lang.get("FailedToJoinLobby") + ". " + Game.lang.get("Error") + ": " + param1ChatRoomEnterResponse.name());
/*      */               
/*  280 */               Game.menuManager.addToast_Error(Game.lang.get("FailedToJoinLobby") + " " + Game.lang.get("FailedToJoinLobby") + ": " + Game.lang.get("FailedToJoinLobby"), Images.x);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyDataUpdate(SteamID param1SteamID1, SteamID param1SteamID2, boolean param1Boolean) {
/*  286 */             CFG.LOG("onLobbyDataUpdate, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDMember: " + String.valueOf(param1SteamID2) + ", success: " + param1Boolean);
/*      */             
/*  288 */             if (param1Boolean) {
/*  289 */               SteamMultiManager.refreshLobbyData(param1SteamID1);
/*  290 */               SteamMultiManager.steamIDMember = param1SteamID2;
/*      */               
/*      */               try {
/*  293 */                 if (Game.menuManager.getInMultiLobby()) {
/*  294 */                   Game.menuManager.rebuildMultiLobby();
/*  295 */                   Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */                 } 
/*  297 */               } catch (Exception exception) {
/*  298 */                 CFG.exceptionStack(exception);
/*      */               } 
/*      */               
/*  301 */               SteamMultiManager.updateIsHost();
/*  302 */               SteamMultiManager.updatePlayerID();
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyChatUpdate(SteamID param1SteamID1, SteamID param1SteamID2, SteamID param1SteamID3, SteamMatchmaking.ChatMemberStateChange param1ChatMemberStateChange) {
/*  308 */             CFG.LOG("onLobbyChatUpdate, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDUserChanged: " + String.valueOf(param1SteamID2) + ", steamIDMakingChange: " + String.valueOf(param1SteamID3) + ", stateChange: " + param1ChatMemberStateChange.name());
/*      */             
/*  310 */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left)) {
/*  311 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*      */               
/*  313 */               String str2 = str1 + ": " + str1;
/*      */               
/*  315 */               SteamMultiManager.addLobbyChatMessage(str2);
/*  316 */               if (Game.menuManager.getInMultiLobby()) {
/*  317 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*  319 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  320 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */               }
/*      */             
/*  323 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected)) {
/*  324 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*      */               
/*  326 */               String str2 = str1 + ": " + str1;
/*      */               
/*  328 */               SteamMultiManager.addLobbyChatMessage(str2);
/*  329 */               if (Game.menuManager.getInMultiLobby()) {
/*  330 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*  332 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  333 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */               }
/*      */             
/*  336 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked)) {
/*  337 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*      */               
/*  339 */               String str2 = str1 + ": " + str1;
/*      */               
/*  341 */               SteamMultiManager.addLobbyChatMessage(str2);
/*  342 */               if (Game.menuManager.getInMultiLobby()) {
/*  343 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*  345 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  346 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */               }
/*      */             
/*  349 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/*  350 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*      */               
/*  352 */               String str2 = str1 + ": " + str1;
/*      */               
/*  354 */               SteamMultiManager.addLobbyChatMessage(str2);
/*  355 */               if (Game.menuManager.getInMultiLobby()) {
/*  356 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*  358 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  359 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */               } 
/*      */             } 
/*      */             
/*  363 */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/*  364 */               SteamMultiManager.handleLobbyMemberLeft(param1SteamID2);
/*      */             }
/*      */             
/*  367 */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Entered) && 
/*  368 */               SteamMultiManager.isHost()) {
/*  369 */               ByteBuffer byteBuffer = ByteBuffer.allocateDirect(8);
/*      */               
/*  371 */               byteBuffer.putInt(M_MessageType.EMPTY.ordinal());
/*  372 */               byteBuffer.putInt(0);
/*      */               
/*  374 */               byteBuffer.flip();
/*      */               
/*  376 */               SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*      */             } 
/*      */ 
/*      */             
/*  380 */             if (Game.menuManager.getInMultiLobby()) {
/*  381 */               Game.menuManager.rebuildMultiLobby();
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyChatMessage(SteamID param1SteamID1, SteamID param1SteamID2, SteamMatchmaking.ChatEntryType param1ChatEntryType, int param1Int) {
/*      */             try {
/*  388 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.Entered) {
/*  389 */                 String str = SteamMultiManager.steamFriends.getPersonaName();
/*      */                 
/*  391 */                 SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/*  392 */                 if (Game.menuManager.getInMultiLobby()) {
/*  393 */                   Game.menuManager.rebuildMultiLobby();
/*      */                 }
/*      */               } 
/*      */               
/*  397 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.Disconnected) {
/*  398 */                 String str = SteamMultiManager.steamFriends.getPersonaName();
/*      */                 
/*  400 */                 SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/*  401 */                 if (Game.menuManager.getInMultiLobby()) {
/*  402 */                   Game.menuManager.rebuildMultiLobby();
/*      */                 }
/*      */               } 
/*      */               
/*  406 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.ChatMsg) {
/*      */                 
/*  408 */                 ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4096);
/*      */ 
/*      */                 
/*  411 */                 SteamMatchmaking.ChatEntry chatEntry = new SteamMatchmaking.ChatEntry();
/*      */ 
/*      */                 
/*      */                 try {
/*  415 */                   int i = SteamMultiManager.steamMatchmaking.getLobbyChatEntry(param1SteamID1, param1Int, chatEntry, byteBuffer);
/*      */                   
/*  417 */                   if (i > 0) {
/*      */                     
/*  419 */                     byte[] arrayOfByte = new byte[i];
/*  420 */                     byteBuffer.get(arrayOfByte);
/*      */ 
/*      */                     
/*  423 */                     String str = new String(arrayOfByte);
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*  428 */                     if (SteamMultiManager.handleHiddenLobbyCommand(str)) {
/*      */                       return;
/*      */                     }
/*  431 */                     if (str.indexOf(M_StartGame.HOTJOIN_RETURN_TO_LOBBY) >= 0) {
/*  432 */                       if (Game.player.iCivID > 0) {
/*  433 */                         SteamMultiManager.hotJoinReturnLocalCivID = Game.player.iCivID;
/*      */                       }
/*  435 */                       SteamMultiManager.enterHotJoinLobbyState();
/*      */                       return;
/*      */                     } 
/*  438 */                     if (Game.menuManager.getInMultiLobby() && str.indexOf(M_StartGame.START_GAME) >= 0) {
/*  439 */                       M_StartGame.startGameAll();
/*      */                       
/*  441 */                       SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
/*  442 */                       SteamMultiManager.lobbyData.gameStarted = true;
/*  443 */                       SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID1, "game_started", "1");
/*  444 */                       SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID1, "password", SteamMultiManager.lobbyData.password);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*      */                     }
/*  454 */                     else if (Game.menuManager.getInMultiLobby()) {
/*  455 */                       SteamMultiManager.addLobbyChatMessage(str);
/*  456 */                       Game.menuManager.rebuildMultiLobby();
/*      */                     } else {
/*      */                       
/*  459 */                       int j = 0;
/*      */                       
/*  461 */                       if (str.indexOf(";") > 0) {
/*      */                         try {
/*  463 */                           j = Integer.parseInt(str.substring(0, str.indexOf(';')));
/*  464 */                         } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                         
/*      */                         try {
/*  469 */                           str = str.substring(str.indexOf(';') + 1, str.length());
/*  470 */                         } catch (Exception exception) {}
/*      */                       } 
/*      */ 
/*      */ 
/*      */                       
/*  475 */                       if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  476 */                         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, j));
/*      */                       }
/*      */                     }
/*      */                   
/*      */                   } else {
/*      */                     
/*  482 */                     Game.menuManager.addToast_Error("No chat message retrieved or invalid chat ID.");
/*      */                   } 
/*  484 */                 } catch (Exception exception) {
/*  485 */                   CFG.exceptionStack(exception);
/*      */                 } 
/*      */               } else {
/*      */                 
/*  489 */                 Game.menuManager.addToast_Error("Received a non-chat message: " + String.valueOf(param1ChatEntryType));
/*      */               } 
/*  491 */             } catch (Exception exception) {
/*  492 */               CFG.exceptionStack(exception);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyGameCreated(SteamID param1SteamID1, SteamID param1SteamID2, int param1Int, short param1Short) {
/*  498 */             CFG.LOG("onLobbyGameCreated, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDGameServer: " + param1SteamID2.getAccountID() + ", IP: " + param1Int + ", Port: " + param1Short);
/*      */             
/*  500 */             String str = Game.lang.get("LobbyCreated") + ", LobbyID: " + Game.lang.get("LobbyCreated");
/*      */             
/*  502 */             SteamMultiManager.addLobbyChatMessage(str);
/*  503 */             if (Game.menuManager.getInMultiLobby()) {
/*  504 */               Game.menuManager.rebuildMultiLobby();
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyMatchList(int param1Int) {
/*  510 */             CFG.LOG("onLobbyMatchList, lobbiesMatching: " + param1Int);
/*      */             
/*      */             try {
/*  513 */               SteamMultiManager.lobbiesList.clear();
/*      */               
/*  515 */               for (byte b = 0; b < param1Int; b = (byte)(b + 1)) {
/*  516 */                 SteamMultiManager.Lobby_MultiData lobby_MultiData = new SteamMultiManager.Lobby_MultiData();
/*      */                 
/*  518 */                 lobby_MultiData.lobbyID = SteamMultiManager.steamMatchmaking.getLobbyByIndex(b);
/*  519 */                 lobby_MultiData.lobbyName = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "name");
/*  520 */                 lobby_MultiData.lobbyMapID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "map_id");
/*  521 */                 lobby_MultiData.lobbyScenarioID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "scenario_id");
/*  522 */                 lobby_MultiData.saveKey = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "save_key");
/*  523 */                 lobby_MultiData.password = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "password");
/*  524 */                 lobby_MultiData.gameStarted = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "game_started").equals("1");
/*  525 */                 lobby_MultiData.coopEnabled = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "coop_enabled").equals("1");
/*      */                 
/*  527 */                 lobby_MultiData.lobbyPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(lobby_MultiData.lobbyID);
/*  528 */                 lobby_MultiData.lobbyPlayersMax = SteamMultiManager.steamMatchmaking.getLobbyMemberLimit(lobby_MultiData.lobbyID);
/*      */                 
/*  530 */                 SteamMultiManager.lobbiesList.add(lobby_MultiData);
/*      */               } 
/*      */               
/*  533 */               if (SteamMultiManager.pendingJoinSaveKey.length() > 0) {
/*  534 */                 if (!SteamMultiManager.tryJoinPendingSaveLobby()) {
/*  535 */                   MultiGames.sSearch = SteamMultiManager.pendingJoinLobbyName;
/*  536 */                   if (Game.menuManager.getInMultiGames()) {
/*  537 */                     Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*      */                   }
/*      */                 } 
/*  540 */               } else if (Game.menuManager.getInMultiGames()) {
/*  541 */                 Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*      */               } 
/*  543 */             } catch (Exception exception) {
/*  544 */               CFG.exceptionStack(exception);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyKicked(SteamID param1SteamID1, SteamID param1SteamID2, boolean param1Boolean) {
/*  550 */             CFG.LOG("onLobbyKicked, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDAdmin: " + String.valueOf(param1SteamID2) + ", kickedDueToDisconnect: " + param1Boolean);
/*      */             
/*  552 */             Game.menuManager.addToast_Error("KickedFromTheLobby", Images.x);
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyCreated(SteamResult param1SteamResult, SteamID param1SteamID) {
/*  557 */             CFG.LOG("onLobbyCreated, steamIDLobby: " + String.valueOf(param1SteamID) + ", result: " + param1SteamResult.name());
/*      */             
/*  559 */             Game.menuManager.addToastGold(Game.lang.get("Result") + ": " + Game.lang.get("Result"), Images.settings);
/*      */             
/*  561 */             if (param1SteamResult == SteamResult.OK) {
/*  562 */               SteamMultiManager.lobbyData.lobbyID = param1SteamID;
/*      */               
/*  564 */               String str = MultiLobbyCreate.visibilityType ? "" : MultiLobbyCreate.password;
/*  565 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "name", MultiLobbyCreate.sName);
/*  566 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "map_id", ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder);
/*  567 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "scenario_id", Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID));
/*  568 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "password", str);
/*  569 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "game_started", "0");
/*  570 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "save_key", (SteamMultiManager.loadedSaveHostKey == null) ? "" : SteamMultiManager.loadedSaveHostKey);
/*  571 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "password_joinable", str);
/*  572 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "coop_enabled", "0");
/*      */ 
/*      */               
/*  575 */               SteamMultiManager.lobbyData.lobbyName = MultiLobbyCreate.sName;
/*  576 */               SteamMultiManager.lobbyData.lobbyMapID = ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder;
/*  577 */               SteamMultiManager.lobbyData.lobbyScenarioID = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/*  578 */               SteamMultiManager.lobbyData.saveKey = (SteamMultiManager.loadedSaveHostKey == null) ? "" : SteamMultiManager.loadedSaveHostKey;
/*  579 */               SteamMultiManager.lobbyData.password = str;
/*  580 */               SteamMultiManager.lobbyData.coopEnabled = false;
/*      */               
/*  582 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "fog", Game.FOG_OF_WAR ? "1" : "0");
/*  583 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "difficulty", "" + Game.difficultyID);
/*  584 */               SteamMultiManager.loadedSaveHostKey = "";
/*      */ 
/*      */               
/*  587 */               M_Players.players.clear();
/*  588 */               M_Players.players.add(new M_Players.PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/*      */               
/*  590 */               M_Players.updateCivToAll();
/*      */             } else {
/*      */               
/*  593 */               Game.menuManager.addToast_Error(Game.lang.get("CreateLobby") + ": " + Game.lang.get("CreateLobby") + ": " + Game.lang.get("CreateLobby"), Images.x);
/*  594 */               Game.menuManager.setViewID(View.MULTIPLAYER);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onFavoritesListAccountsUpdated(SteamResult param1SteamResult) {
/*  600 */             CFG.LOG("onFavoritesListAccountsUpdated, result: " + param1SteamResult.toString());
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*  605 */     steamNetworking = new SteamNetworking(new SteamNetworkingCallback()
/*      */         {
/*      */           public void onP2PSessionConnectFail(SteamID param1SteamID, SteamNetworking.P2PSessionError param1P2PSessionError) {
/*  608 */             CFG.LOG("onP2PSessionConnectFail, steamIDRemote: " + String.valueOf(param1SteamID) + ", sessionError: " + param1P2PSessionError.name());
/*      */             
/*  610 */             String str = Game.lang.get("P2PSessionConnectFail") + ": " + Game.lang.get("P2PSessionConnectFail");
/*      */             
/*  612 */             SteamMultiManager.addLobbyChatMessage(str);
/*  613 */             if (Game.menuManager.getInMultiLobby()) {
/*  614 */               Game.menuManager.rebuildMultiLobby();
/*      */             }
/*  616 */             else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  617 */               Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onP2PSessionRequest(SteamID param1SteamID) {
/*  623 */             CFG.LOG("onP2PSessionRequest, steamIDRemote: " + String.valueOf(param1SteamID));
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */   
/*      */   public static void createLobby() {
/*      */     if (VDSClient.isEnabled()) {
/*      */       lobbyChat.clear();
/*      */       String str = MultiLobbyCreate.visibilityType ? "" : MultiLobbyCreate.password;
/*      */       String str2 = (loadedSaveHostKey == null) ? "" : loadedSaveHostKey;
/*      */       lobbyData.lobbyPlayers = 1;
/*      */       lobbyData.lobbyPlayersMax = MultiLobbyCreate.players;
/*      */       lobbyData.gameStarted = false;
/*      */       lobbyData.coopEnabled = false;
/*      */       lobbyData.FOG_OF_WAR = Game.FOG_OF_WAR;
/*      */       lobbyData.difficulty = Game.difficultyID;
/*      */       VDSClient.createLobby(MultiLobbyCreate.sName, str, str2, ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder, Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID), MultiLobbyCreate.players, false, false, Game.FOG_OF_WAR, Game.difficultyID);
/*      */       return;
/*      */     }
/*  630 */     lobbyChat.clear();
/*  631 */     SteamAPICall steamAPICall = steamMatchmaking.createLobby(MultiLobbyCreate.visibilityType ? SteamMatchmaking.LobbyType.Public : SteamMatchmaking.LobbyType.Public, MultiLobbyCreate.players);
/*      */     
/*  633 */     lobbyData.lobbyPlayers = 1;
/*  634 */     lobbyData.lobbyPlayersMax = MultiLobbyCreate.players;
/*      */     
/*  636 */     lobbyData.gameStarted = false;
/*  637 */     lobbyData.coopEnabled = false;
/*      */     
/*  639 */     lobbyData.FOG_OF_WAR = Game.FOG_OF_WAR;
/*  640 */     lobbyData.difficulty = Game.difficultyID;
/*      */   }
/*      */   
/*      */   public static void prepareLoadedSaveHost(String paramString) {
/*  644 */     loadedSaveHostKey = (paramString == null) ? "" : paramString;
/*      */   }
/*      */   
/*      */   public static void prepareLoadedSaveJoin(String paramString1, String paramString2) {
/*  648 */     pendingJoinSaveKey = (paramString1 == null) ? "" : paramString1;
/*  649 */     pendingJoinLobbyName = (paramString2 == null) ? "" : paramString2;
/*      */   }
/*      */   
/*      */   public static void resetLoadedSaveLinkState() {
/*  653 */     loadedSaveHostKey = "";
/*  654 */     pendingJoinSaveKey = "";
/*  655 */     pendingJoinLobbyName = "";
/*  656 */     hotJoinLoadFromCurrentLobby = false;
/*      */     hotJoinJoinRequestPending = false;
/*      */     hotJoinSavePending = false;
/*      */     hotJoinPendingSaveKey = "";
/*      */     hotJoinReturnLocalCivID = 0;
/*      */   }
/*      */   
/*      */   public static void beginHotJoinJoin(Lobby_MultiData paramLobby_MultiData) {
/*      */     try {
/*  661 */       if (paramLobby_MultiData == null || paramLobby_MultiData.lobbyID == null || paramLobby_MultiData.saveKey == null || paramLobby_MultiData.saveKey.length() == 0) {
/*      */         return;
/*      */       }
/*      */       resetLoadedSaveLinkState();
/*  664 */       hotJoinJoinRequestPending = true;
/*  665 */       hotJoinLoadFromCurrentLobby = false;
/*  666 */       pendingJoinSaveKey = paramLobby_MultiData.saveKey;
/*  667 */       pendingJoinLobbyName = paramLobby_MultiData.lobbyName;
/*      */       if (VDSClient.isEnabled()) {
/*      */         VDSClient.joinLobby(paramLobby_MultiData.lobbyID, "");
/*      */         Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/*      */         return;
/*      */       }
/*  668 */       steamMatchmaking.joinLobby(paramLobby_MultiData.lobbyID);
/*  669 */       Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/*  670 */     } catch (Exception exception) {
/*  671 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void markHotJoinSnapshotReady(String paramString) {
/*  676 */     pendingJoinSaveKey = (paramString == null) ? "" : paramString;
/*      */     if (hotJoinReturnLocalCivID <= 0 && Game.player != null && Game.player.iCivID > 0) {
/*      */       hotJoinReturnLocalCivID = Game.player.iCivID;
/*      */     }
/*  677 */     hotJoinLoadFromCurrentLobby = true;
/*      */   }
/*      */   
/*      */   public static boolean consumeHotJoinLoadFromCurrentLobby() {
/*  681 */     boolean bool = hotJoinLoadFromCurrentLobby;
/*  682 */     hotJoinLoadFromCurrentLobby = false;
/*  683 */     hotJoinJoinRequestPending = false;
/*      */     pendingJoinSaveKey = "";
/*      */     pendingJoinLobbyName = "";
/*  684 */     return bool;
/*      */   }
/*      */   
/*      */   public static boolean tryJoinPendingSaveLobby() {
/*      */     try {
/*  689 */       if (pendingJoinSaveKey == null || pendingJoinSaveKey.length() == 0) {
/*  690 */         return false;
/*      */       }
/*  692 */       for (byte b = 0; b < lobbiesList.size(); b++) {
/*  693 */         Lobby_MultiData lobby_MultiData = lobbiesList.get(b);
/*  694 */         if (!lobby_MultiData.gameStarted && pendingJoinSaveKey.equals(lobby_MultiData.saveKey)) {
/*  695 */           if (lobby_MultiData.password != null && lobby_MultiData.password.length() > 0) {
/*  696 */             return false;
/*      */           }
/*      */           if (VDSClient.isEnabled()) {
/*      */             VDSClient.joinLobby(lobby_MultiData.lobbyID, "");
/*      */             Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
/*      */             updateIsHost();
/*      */             pendingJoinSaveKey = "";
/*      */             pendingJoinLobbyName = "";
/*      */             return true;
/*      */           }
/*  698 */           steamMatchmaking.joinLobby(lobby_MultiData.lobbyID);
/*  699 */           Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
/*  700 */           updateIsHost();
/*  701 */           pendingJoinSaveKey = "";
/*  702 */           pendingJoinLobbyName = "";
/*  703 */           return true;
/*      */         } 
/*      */       } 
/*  706 */     } catch (Exception exception) {
/*  707 */       CFG.exceptionStack(exception);
/*      */     } 
/*  709 */     return false;
/*      */   }
/*      */   
/*      */   public static void sendLobbyMessage(SteamID paramSteamID, String paramString) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendLobbyText(paramString);
/*      */       return;
/*      */     }
/*  713 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/*  714 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, steamFriends.getPersonaName() + ": " + steamFriends.getPersonaName());
/*      */     }
/*      */   }
/*      */   
/*      */   public static void sendLobbyMessage2(SteamID paramSteamID, String paramString) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendLobbyText(paramString);
/*      */       return;
/*      */     }
/*  719 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/*  720 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, steamFriends.getPersonaName() + steamFriends.getPersonaName());
/*      */     }
/*      */   }
/*      */   
/*      */   public static void sendLobbyMessage3(SteamID paramSteamID, String paramString) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendLobbyText(paramString);
/*      */       return;
/*      */     }
/*  725 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/*  726 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, paramString);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void sendLobbyMessage_InGame(SteamID paramSteamID, String paramString) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendLobbyText("" + Game.player.iCivID + ";" + paramString);
/*      */       return;
/*      */     }
/*  731 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/*  732 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, "" + Game.player.iCivID + ";" + Game.player.iCivID);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void addLobbyChatMessage(String paramString) {
/*  737 */     lobbyChat.add(paramString);
/*      */     
/*  739 */     if (lobbyChat.size() > 15) {
/*  740 */       lobbyChat.remove(0);
/*      */     }
/*      */   }
/*      */   
/*      */   public static boolean handleHiddenLobbyCommand(String paramString) {
/*      */     try {
/*  746 */       if (paramString == null) {
/*  747 */         return false;
/*      */       }
/*  749 */       if (paramString.startsWith("[AOH3_MULTI_GIFT];")) {
/*  750 */         String[] arrayOfString = paramString.substring("[AOH3_MULTI_GIFT];".length()).split(";");
/*  751 */         if (arrayOfString.length >= 3) {
/*  752 */           int i = Integer.parseInt(arrayOfString[0].trim());
/*  753 */           int j = Integer.parseInt(arrayOfString[1].trim());
/*  754 */           int k = Integer.parseInt(arrayOfString[2].trim());
/*  755 */           if (i != Game.player.iCivID) {
/*  756 */             DiplomacyManager.giftGold(i, j, k);
/*      */           }
/*      */         } 
/*  759 */         return true;
/*      */       } 
/*  761 */       if (LeagueResourceMarketManager.handleHiddenCommand(paramString)) {
/*  762 */         return true;
/*      */       }
/*      */       if (paramString.startsWith("[AOH3_MULTI_COOP];")) {
/*      */         String str = paramString.substring("[AOH3_MULTI_COOP];".length()).trim();
/*      */         if (lobbyData != null) {
/*      */           lobbyData.coopEnabled = str.equals("1") || str.equalsIgnoreCase("true");
/*      */         }
/*      */         if (Game.menuManager != null && Game.menuManager.getInMultiLobby()) {
/*      */           Game.menuManager.rebuildMultiLobby();
/*      */           Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */         }
/*      */         return true;
/*      */       }
/*  764 */     } catch (Exception exception) {
/*  765 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  768 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  773 */   public static SteamID playerID = new SteamID();
/*      */   public static boolean isHost = false;
/*      */   
/*      */   public static void updatePlayerID() {
/*      */     if (VDSClient.isEnabled()) {
/*      */       playerID = VDSClient.getLocalSteamID();
/*      */       return;
/*      */     }
/*  777 */     playerID = steamUser.getSteamID();
/*      */   }
/*      */   
/*      */   public static boolean isPlayer(SteamID paramSteamID) {
/*  781 */     return paramSteamID.equals(playerID);
/*      */   }
/*      */   
/*      */   public static void updateIsHost() {
/*      */     try {
/*      */       if (VDSClient.isEnabled()) {
/*      */         isHost = VDSClient.isHost();
/*      */         return;
/*      */       }
/*  786 */       isHost = steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamUser.getSteamID());
/*  787 */     } catch (Exception exception) {}
/*      */   }
/*      */   
/*      */   public static boolean isLobbyMember(SteamID paramSteamID) {
/*      */     try {
/*      */       if (VDSClient.isEnabled()) {
/*      */         return VDSClient.isLobbyMember(paramSteamID);
/*      */       }
/*  792 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*  793 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  794 */         if (steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b).equals(paramSteamID)) {
/*  795 */           return true;
/*      */         }
/*      */       } 
/*  798 */     } catch (Exception exception) {
/*  799 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  802 */     return false;
/*      */   }
/*      */   
/*      */   public static void handleLobbyMemberLeft(SteamID paramSteamID) {
/*      */     try {
/*  807 */       boolean bool = M_Players.removePlayer(paramSteamID);
/*  808 */       updateIsHost();
/*  809 */       if (bool && isHost()) {
/*  810 */         Game.gameThread.play = false;
/*  811 */         M_Players.updateCivToAll();
/*  812 */         M_GameState.updateGameState();
/*      */       } 
/*  814 */     } catch (Exception exception) {
/*  815 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isHost() {
/*  822 */     updateIsHost();
/*  823 */     return isHost;
/*      */   }
/*      */   
/*      */   public static String buildHotJoinSaveKey() {
/*  827 */     if (lobbyData.saveKey != null && lobbyData.saveKey.length() > 0) {
/*  828 */       return lobbyData.saveKey;
/*      */     }
/*  830 */     String str = (lobbyData.lobbyID == null) ? "0" : lobbyData.lobbyID.toString();
/*  831 */     return ("hotjoin_" + str + "_" + CFG.currentTimeMillis).replace(" ", "_");
/*      */   }
/*      */   
/*      */   public static void requestHotJoinSnapshot() {
/*  835 */     if (!isHost() || lobbyData == null || lobbyData.lobbyID == null) {
/*      */       return;
/*      */     }
/*  838 */     hotJoinPendingSaveKey = buildHotJoinSaveKey();
/*  839 */     hotJoinSavePending = true;
/*  840 */     hotJoinReturnLocalCivID = Game.player.iCivID;
/*  841 */     SaveGameManager.saveKey = hotJoinPendingSaveKey;
/*  842 */     Menu_LoadSavingGame.goToMenu = View.MULTIPLAYER_LOBBY;
/*  843 */     Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVE_GAME);
/*      */   }
/*      */   
/*      */   public static boolean hasPendingHotJoinSnapshot() {
/*  847 */     return hotJoinSavePending;
/*      */   }
/*      */   
/*      */   public static void finishPendingHotJoinSnapshot() {
/*  851 */     if (!hotJoinSavePending || !isHost() || lobbyData == null || lobbyData.lobbyID == null) {
/*      */       return;
/*      */     }
/*      */     try {
/*  855 */       lobbyData.saveKey = hotJoinPendingSaveKey;
/*  856 */       lobbyData.gameStarted = false;
/*  857 */       lobbyData.password = "";
/*      */       if (VDSClient.isEnabled()) {
/*      */         VDSClient.updateLobbyState(hotJoinPendingSaveKey, "", false, lobbyData.coopEnabled, lobbyData.FOG_OF_WAR, lobbyData.difficulty);
/*      */         M_StartGame.startHotJoin(lobbyData.lobbyID);
/*      */         return;
/*      */       }
/*  858 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "save_key", hotJoinPendingSaveKey);
/*  859 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "game_started", "0");
/*  860 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "password", "");
/*  861 */       M_StartGame.startHotJoin(lobbyData.lobbyID);
/*  862 */     } catch (Exception exception) {
/*  863 */       CFG.exceptionStack(exception);
/*      */     } finally {
/*  865 */       hotJoinSavePending = false;
/*  866 */       hotJoinPendingSaveKey = "";
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void enterHotJoinLobbyState() {
/*      */     try {
/*      */       if (VDSClient.isEnabled() && lobbyData != null) {
/*      */         lobbyData.gameStarted = false;
/*      */         lobbyData.password = "";
/*      */       }
/*  872 */       if (!VDSClient.isEnabled() && steamMatchmaking != null && lobbyData != null && lobbyData.lobbyID != null) {
/*  873 */         lobbyData.saveKey = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "save_key");
/*  874 */         lobbyData.password = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "password");
/*  875 */         lobbyData.gameStarted = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "game_started").equals("1");
/*      */       } 
/*  877 */       if (hotJoinReturnLocalCivID <= 0) {
/*  878 */         M_Players.PlayerCiv playerCiv = M_Players.getPlayerBySteamID(playerID);
/*  879 */         if (playerCiv != null && playerCiv.civID > 0) {
/*  880 */           hotJoinReturnLocalCivID = playerCiv.civID;
/*      */         }
/*      */       } 
/*  883 */       if (hotJoinReturnLocalCivID > 0) {
/*  884 */         Game.player.iCivID = hotJoinReturnLocalCivID;
/*      */       }
/*  886 */       Game.gameThread.play = false;
/*  887 */       Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/*  888 */       if (isHost()) {
/*  889 */         M_Players.updateHostCiv();
/*  890 */       } else if (Game.player.iCivID > 0) {
/*  891 */         M_Players.updateCivToHost();
/*      */       } 
/*  893 */       Game.menuManager.rebuildMultiLobby();
/*  894 */       Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */       hotJoinReturnLocalCivID = 0;
/*  895 */     } catch (Exception exception) {
/*  896 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToHost(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToHost(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/*  902 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/*  904 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  905 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/*  907 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*      */           
/*  909 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*  914 */     } catch (Exception exception) {
/*  915 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToHost_Large(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToHost(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/*  921 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/*  923 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  924 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/*  926 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*      */           
/*  928 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelLarge);
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*  933 */     } catch (Exception exception) {
/*  934 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToHost_Command(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToHost(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/*  940 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/*  942 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  943 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/*  945 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*      */           
/*  947 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommands);
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*  952 */     } catch (Exception exception) {
/*  953 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToAll(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/*  959 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/*  961 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  962 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/*  964 */         if (!isPlayer(steamID))
/*      */         {
/*  966 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*      */         }
/*      */       } 
/*  969 */     } catch (Exception exception) {
/*  970 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_Large(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToAll(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/*  976 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/*  978 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  979 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/*  981 */         if (!isPlayer(steamID))
/*      */         {
/*  983 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelLarge);
/*      */         }
/*      */       } 
/*  986 */     } catch (Exception exception) {
/*  987 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_MoveUnits(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToAll(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/*  993 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/*  995 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  996 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/*  998 */         if (!isPlayer(steamID))
/*      */         {
/* 1000 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelCommandsLarge);
/*      */         }
/*      */       } 
/* 1003 */     } catch (Exception exception) {
/* 1004 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_Command(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToAll(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/* 1010 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1012 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1013 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1015 */         if (!isPlayer(steamID))
/*      */         {
/* 1017 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommands);
/*      */         }
/*      */       } 
/* 1020 */     } catch (Exception exception) {
/* 1021 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_CommandsLarge(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToAll(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/* 1027 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1029 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1030 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1032 */         if (!isPlayer(steamID))
/*      */         {
/* 1034 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommandsLarge);
/*      */         }
/*      */       } 
/* 1037 */     } catch (Exception exception) {
/* 1038 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayer_Kick(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToPlayer(paramByteBuffer, paramSteamID);
/*      */       return;
/*      */     }
/*      */     try {
/* 1044 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1046 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1047 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1049 */         if (steamID.equals(paramSteamID))
/*      */         {
/* 1051 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*      */         }
/*      */       } 
/* 1054 */     } catch (Exception exception) {
/* 1055 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayer_Large(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToPlayer(paramByteBuffer, paramSteamID);
/*      */       return;
/*      */     }
/*      */     try {
/* 1061 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1063 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1064 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1066 */         if (steamID.equals(paramSteamID))
/*      */         {
/* 1068 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelLarge);
/*      */         }
/*      */       } 
/* 1071 */     } catch (Exception exception) {
/* 1072 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_GameState(ByteBuffer paramByteBuffer) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToAll(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/* 1078 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1080 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1081 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1083 */         if (!isPlayer(steamID))
/*      */         {
/* 1085 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelGameState);
/*      */         }
/*      */       } 
/* 1088 */     } catch (Exception exception) {
/* 1089 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_AllChannelsTurns(ByteBuffer paramByteBuffer, int paramInt) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.sendDataToAll(paramByteBuffer);
/*      */       return;
/*      */     }
/*      */     try {
/* 1095 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1097 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1098 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1100 */         if (!isPlayer(steamID)) {
/* 1101 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, paramInt);
/*      */         }
/*      */       } 
/* 1104 */     } catch (Exception exception) {
/* 1105 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void updateLobbyData() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void refreshLobbyData(SteamID paramSteamID) {
/*      */     try {
/*      */       if (VDSClient.isEnabled()) {
/*      */         VDSClient.LobbyInfo lobbyInfo = VDSClient.lobbyInfoFromSteamID(paramSteamID);
/*      */         if (lobbyInfo == null) return;
/*      */         applyVDSLobbyInfo(lobbyInfo);
/*      */         return;
/*      */       }
/* 1121 */       if (steamMatchmaking == null || paramSteamID == null) {
/*      */         return;
/*      */       }
/* 1124 */       lobbyData.lobbyID = paramSteamID;
/* 1125 */       lobbyData.lobbyName = steamMatchmaking.getLobbyData(paramSteamID, "name");
/* 1126 */       lobbyData.lobbyMapID = steamMatchmaking.getLobbyData(paramSteamID, "map_id");
/* 1127 */       lobbyData.lobbyScenarioID = steamMatchmaking.getLobbyData(paramSteamID, "scenario_id");
/* 1128 */       lobbyData.saveKey = steamMatchmaking.getLobbyData(paramSteamID, "save_key");
/* 1129 */       lobbyData.password = steamMatchmaking.getLobbyData(paramSteamID, "password");
/* 1130 */       lobbyData.gameStarted = steamMatchmaking.getLobbyData(paramSteamID, "game_started").equals("1");
/* 1131 */       lobbyData.coopEnabled = steamMatchmaking.getLobbyData(paramSteamID, "coop_enabled").equals("1");
/* 1132 */       lobbyData.FOG_OF_WAR = steamMatchmaking.getLobbyData(paramSteamID, "fog").equals("1");
/*      */       try {
/* 1134 */         lobbyData.difficulty = Integer.parseInt(steamMatchmaking.getLobbyData(paramSteamID, "difficulty"));
/* 1135 */       } catch (Exception exception) {
/* 1136 */         CFG.exceptionStack(exception);
/*      */       } 
/* 1138 */       lobbyData.lobbyPlayers = steamMatchmaking.getNumLobbyMembers(paramSteamID);
/* 1139 */       lobbyData.lobbyPlayersMax = steamMatchmaking.getLobbyMemberLimit(paramSteamID);
/* 1140 */     } catch (Exception exception) {
/* 1141 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void applyVDSLobbyInfo(VDSClient.LobbyInfo lobbyInfo) {
/*      */     lobbyData.lobbyID = VDSClient.steamIDForLobbyId(lobbyInfo.id);
/*      */     lobbyData.lobbyName = lobbyInfo.name;
/*      */     lobbyData.lobbyMapID = lobbyInfo.mapId;
/*      */     lobbyData.lobbyScenarioID = lobbyInfo.scenarioId;
/*      */     lobbyData.saveKey = lobbyInfo.saveKey;
/*      */     lobbyData.password = lobbyInfo.hasPassword ? lobbyData.password : "";
/*      */     lobbyData.gameStarted = lobbyInfo.gameStarted;
/*      */     lobbyData.coopEnabled = lobbyInfo.coopEnabled;
/*      */     lobbyData.FOG_OF_WAR = lobbyInfo.fogOfWar;
/*      */     lobbyData.difficulty = lobbyInfo.difficulty;
/*      */     lobbyData.lobbyPlayers = lobbyInfo.players;
/*      */     lobbyData.lobbyPlayersMax = lobbyInfo.maxPlayers;
/*      */     updatePlayerID();
/*      */     updateIsHost();
/*      */   }
/*      */   
/*      */   public static void onVDSLobbyCreated(VDSClient.LobbyInfo lobbyInfo) {
/*      */     try {
/*      */       applyVDSLobbyInfo(lobbyInfo);
/*      */       loadedSaveHostKey = "";
/*      */       M_Players.players.clear();
/*      */       M_Players.players.add(new M_Players.PlayerCiv(Game.player.iCivID, playerID));
/*      */       if (Game.menuManager != null && !Game.reloadScenario) {
/*      */         Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/*      */       }
/*      */       M_Players.updateCivToAll();
/*      */       if (Game.menuManager != null) {
/*      */         Game.menuManager.rebuildMultiLobby();
/*      */       }
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void onVDSLobbyJoined(VDSClient.LobbyInfo lobbyInfo) {
/*      */     try {
/*      */       applyVDSLobbyInfo(lobbyInfo);
/*      */       if (Game.menuManager != null) {
/*      */         Game.menuManager.addToastGold(Game.lang.get("JoinedLobbyName") + ": " + lobbyData.lobbyName, Images.v);
/*      */       }
/*      */       if (!isHost()) {
/*      */         Game.player.iCivID = 0;
/*      */         M_Players.updateCivToHost();
/*      */         if (hotJoinJoinRequestPending && lobbyData.saveKey != null && lobbyData.saveKey.length() > 0) {
/*      */           hotJoinJoinRequestPending = false;
/*      */           M_HotJoinSnapshot.requestSnapshot(lobbyData.saveKey);
/*      */         }
/*      */       }
/*      */       if (Game.menuManager != null && !Game.reloadScenario) {
/*      */         Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/*      */       }
/*      */       if (Game.menuManager != null) {
/*      */         Game.menuManager.rebuildMultiLobby();
/*      */         if (Game.menuManager.getInMultiLobby()) {
/*      */           Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */         }
/*      */       }
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void onVDSHostChanged(VDSClient.LobbyInfo lobbyInfo) {
/*      */     try {
/*      */       applyVDSLobbyInfo(lobbyInfo);
/*      */       lobbyData.lobbyPlayers = VDSClient.getLobbyMemberSteamIDs().size();
/*      */       if (isHost()) {
/*      */         M_Players.updateHostCiv();
/*      */         try {
/*      */           if (Game.menuManager != null && Game.menuManager.getInGame()) {
/*      */             Game.gameThread.play = false;
/*      */           }
/*      */         } catch (Exception ignored) {}
/*      */       } else if (Game.player.iCivID > 0) {
/*      */         M_Players.updateCivToHost();
/*      */       }
/*      */       if (Game.menuManager != null && Game.menuManager.getInMultiLobby()) {
/*      */         Game.menuManager.rebuildMultiLobby();
/*      */         Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */       }
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void onVDSLobbyList(List<VDSClient.LobbyInfo> lobbies) {
/*      */     try {
/*      */       lobbiesList.clear();
/*      */       for (int i = 0; i < lobbies.size(); i++) {
/*      */         VDSClient.LobbyInfo lobbyInfo = lobbies.get(i);
/*      */         Lobby_MultiData lobby_MultiData = new Lobby_MultiData();
/*      */         lobby_MultiData.lobbyID = VDSClient.steamIDForLobbyId(lobbyInfo.id);
/*      */         lobby_MultiData.lobbyName = lobbyInfo.name;
/*      */         lobby_MultiData.lobbyMapID = lobbyInfo.mapId;
/*      */         lobby_MultiData.lobbyScenarioID = lobbyInfo.scenarioId;
/*      */         lobby_MultiData.saveKey = lobbyInfo.saveKey;
/*      */         lobby_MultiData.password = lobbyInfo.hasPassword ? "1" : "";
/*      */         lobby_MultiData.gameStarted = lobbyInfo.gameStarted;
/*      */         lobby_MultiData.coopEnabled = lobbyInfo.coopEnabled;
/*      */         lobby_MultiData.FOG_OF_WAR = lobbyInfo.fogOfWar;
/*      */         lobby_MultiData.difficulty = lobbyInfo.difficulty;
/*      */         lobby_MultiData.lobbyPlayers = lobbyInfo.players;
/*      */         lobby_MultiData.lobbyPlayersMax = lobbyInfo.maxPlayers;
/*      */         lobbiesList.add(lobby_MultiData);
/*      */       }
/*      */       if (Game.menuManager == null) {
/*      */         return;
/*      */       }
/*      */       if (pendingJoinSaveKey.length() > 0) {
/*      */         if (!tryJoinPendingSaveLobby()) {
/*      */           MultiGames.sSearch = pendingJoinLobbyName;
/*      */           if (Game.menuManager.getInMultiGames()) {
/*      */             Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*      */           }
/*      */         }
/*      */       } else if (Game.menuManager.getInMultiGames()) {
/*      */         Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*      */       }
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void onVDSPlayerJoined(SteamID steamID) {
/*      */     try {
/*      */       lobbyData.lobbyPlayers = VDSClient.getLobbyMemberSteamIDs().size();
/*      */       if (isHost()) {
/*      */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(8);
/*      */         byteBuffer.putInt(M_MessageType.EMPTY.ordinal());
/*      */         byteBuffer.putInt(0);
/*      */         byteBuffer.flip();
/*      */         sendDataToPlayers_Command(byteBuffer);
/*      */         M_Players.updateCivToAll();
/*      */       }
/*      */       if (Game.menuManager != null && Game.menuManager.getInMultiLobby()) {
/*      */         Game.menuManager.rebuildMultiLobby();
/*      */         Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */       }
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void onVDSPlayerLeft(SteamID steamID) {
/*      */     handleLobbyMemberLeft(steamID);
/*      */     lobbyData.lobbyPlayers = VDSClient.getLobbyMemberSteamIDs().size();
/*      */     if (Game.menuManager != null && Game.menuManager.getInMultiLobby()) {
/*      */       Game.menuManager.rebuildMultiLobby();
/*      */     }
/*      */   }
/*      */   
/*      */   public static boolean isCoopEnabled() {
/* 1146 */     return (lobbyData != null && lobbyData.coopEnabled);
/*      */   }
/*      */   
/*      */   public static void setCoopEnabled(boolean paramBoolean) {
/*      */     try {
/* 1151 */       lobbyData.coopEnabled = paramBoolean;
/*      */       if (VDSClient.isEnabled() && isHost()) {
/*      */         VDSClient.updateLobbyState(lobbyData.saveKey, lobbyData.password, lobbyData.gameStarted, paramBoolean, lobbyData.FOG_OF_WAR, lobbyData.difficulty);
/*      */         VDSClient.sendLobbyText("[AOH3_MULTI_COOP];" + (paramBoolean ? "1" : "0"));
/*      */         return;
/*      */       }
/* 1152 */       if (isHost() && steamMatchmaking != null && lobbyData != null && lobbyData.lobbyID != null) {
/* 1153 */         steamMatchmaking.setLobbyData(lobbyData.lobbyID, "coop_enabled", paramBoolean ? "1" : "0");
/*      */       }
/* 1155 */     } catch (Exception exception) {
/* 1156 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void kickPlayer(SteamID paramSteamID) {
/*      */     if (VDSClient.isEnabled()) {
/*      */       VDSClient.kickPlayer(paramSteamID);
/*      */       M_PlayersKick.serializeCommand(paramSteamID);
/*      */       M_Players.removePlayer(paramSteamID);
/*      */       lobbyData.lobbyPlayers = VDSClient.getLobbyMemberSteamIDs().size();
/*      */       if (Game.menuManager.getInMultiLobby()) {
/*      */         Game.menuManager.rebuildMultiLobby();
/*      */       }
/*      */       return;
/*      */     }
/* 1168 */     int i = 0;
/*      */     
/* 1170 */     for (byte b = 0; b < M_Players.players.size(); b = (byte)(b + 1)) {
/* 1171 */       if (((M_Players.PlayerCiv)M_Players.players.get(b)).playerID.toString().equals(paramSteamID.toString())) {
/* 1172 */         i = ((M_Players.PlayerCiv)M_Players.players.get(b)).civID;
/* 1173 */         M_Players.players.remove(b);
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/* 1178 */     M_PlayersKick.serializeCommand(paramSteamID);
/*      */     
/* 1180 */     steamMatchmaking.setLobbyMemberData(lobbyData.lobbyID, "kick_member", paramSteamID.toString());
/* 1181 */     sendLobbyMessage(lobbyData.lobbyID, Game.lang.get("KickedFromTheLobby") + Game.lang.get("KickedFromTheLobby"));
/* 1182 */     steamNetworking.closeP2PSessionWithUser(paramSteamID);
/*      */     
/* 1184 */     if (Game.menuManager.getInMultiLobby()) {
/* 1185 */       Game.menuManager.rebuildMultiLobby();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void kickPlayer(int paramInt) {
/* 1190 */     for (byte b = 0; b < M_Players.players.size(); b = (byte)(b + 1)) {
/* 1191 */       if (((M_Players.PlayerCiv)M_Players.players.get(b)).civID == paramInt) {
/* 1192 */         kickPlayer(((M_Players.PlayerCiv)M_Players.players.get(b)).playerID);
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void kickPlayerID(int paramInt) {
/*      */     try {
/*      */       if (lobbyData != null && lobbyData.lobbyID != null && steamMatchmaking != null) {
/*      */         int i = VDSClient.isEnabled() ? VDSClient.getLobbyMemberSteamIDs().size() : steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */         if (paramInt >= 0 && paramInt < i) {
/*      */           SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, paramInt);
/*      */           if (steamID != null) {
/*      */             kickPlayer(steamID);
/*      */             return;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */     } 
/* 1199 */     if (paramInt >= 0 && paramInt < M_Players.players.size()) {
/*      */       kickPlayer(((M_Players.PlayerCiv)M_Players.players.get(paramInt)).playerID);
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\SteamMultiManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */
