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
/*  101 */   public static List<String> readyPlayerIDs = new ArrayList<>();
/*      */   public static final String MULTI_GIFT_PREFIX = "[AOH3_MULTI_GIFT];";
/*      */   public static final String MULTI_READY_PREFIX = "[AOH3_MULTI_READY];";
/*      */   public static final String LOBBY_READY_KEY = "league_ready";
/*      */   public static final String HOTJOIN_PASSWORD_KEY = "password_joinable";
/*      */   public static final String LOBBY_DATA_COOP_KEY = "coop_enabled";
/*  107 */   public static String loadedSaveHostKey = "";
/*  108 */   public static String pendingJoinSaveKey = "";
/*  109 */   public static String pendingJoinLobbyName = "";
/*      */   private static boolean hotJoinSavePending = false;
/*  111 */   private static String hotJoinPendingSaveKey = "";
/*  112 */   private static int hotJoinReturnLocalCivID = 0;
/*      */   private static boolean hotJoinJoinRequestPending = false;
/*      */   private static boolean hotJoinLoadFromCurrentLobby = false;
/*      */   
/*      */   public static void clearData() {
/*  117 */     lobbyChat.clear();
/*  118 */     readyPlayerIDs.clear();
/*  119 */     M_Players.players.clear();
/*      */     
/*  121 */     M_BattleStart.battleStartedList.clear();
/*  122 */     M_BattleStart.battleCommands_Buffer.clear();
/*      */     
/*  124 */     M_MoveUnits_Moved.movedArmies.clear();
/*      */     
/*  126 */     M_MoveUnits_Command_2.moveUnitsCommands.clear();
/*  127 */     M_MoveUnits_Command_2.moveUnitsCommands_Buffer.clear();
/*      */     
/*  129 */     M_Invest.provinceInvests.clear();
/*  130 */     M_TaxEfficiency.provinceInvests.clear();
/*  131 */     M_IncreaseManpower.provinceInvests.clear();
/*  132 */     M_GrowthRate.provinceInvests.clear();
/*  133 */     M_Infrastructure.provinceInvests.clear();
/*      */     
/*  135 */     M_ConvertReligion.provincesIDs.clear();
/*  136 */     M_CreateCore.provincesIDs.clear();
/*      */     
/*  138 */     M_BuildBuilding.provinceBuild.clear();
/*      */     
/*  140 */     M_Wonder.provincesIDs.clear();
/*      */     
/*  142 */     M_Advisor.advisorsUpdates.clear();
/*      */     
/*  144 */     M_ArmyRecruit.armyRecruitList.clear();
/*      */     
/*  146 */     M_Army_Merge.armies.clear();
/*      */     
/*  148 */     M_CreateNewArmy_AI.aiCreateNewArmyTasks.clear();
/*  149 */     M_CreateNewArmy_AI.aiCreateNewArmyTasks_CivID.clear();
/*      */     
/*  151 */     M_Rivals.data.clear();
/*  152 */     M_Alliance.data.clear();
/*  153 */     M_DefensivePact.data.clear();
/*  154 */     M_NonAggressionPact.data.clear();
/*  155 */     M_Guarantee.data.clear();
/*  156 */     M_OfferMilitaryAccess.data.clear();
/*      */     
/*  158 */     M_ImproveRelations.diplomacyData.clear();
/*  159 */     M_DamageRelations.diplomacyData.clear();
/*      */     
/*  161 */     M_SendInsult.data.clear();
/*      */     
/*  163 */     M_Research.unlockData.clear();
/*  164 */     M_AdvantageUnlock.unlockData.clear();
/*      */     
/*  166 */     M_General_Recruit_AI.generalRecruitList.clear();
/*  167 */     LeagueResourceMarketManager.clearData();
/*  168 */     hotJoinSavePending = false;
/*  169 */     hotJoinPendingSaveKey = "";
/*  170 */     hotJoinReturnLocalCivID = 0;
/*  171 */     hotJoinJoinRequestPending = false;
/*  172 */     hotJoinLoadFromCurrentLobby = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void init() {
/*  179 */     steamUser = new SteamUser(new SteamUserCallback()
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
/*  201 */     steamFriends = new SteamFriends(new SteamFriendsCallback()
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
/*  243 */     steamMatchmaking = new SteamMatchmaking(new SteamMatchmakingCallback()
/*      */         {
/*      */           public void onFavoritesListChanged(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, boolean param1Boolean, int param1Int6) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onLobbyInvite(SteamID param1SteamID1, SteamID param1SteamID2, long param1Long) {
/*  251 */             CFG.LOG("onLobbyInvite: , steamIDUser: " + String.valueOf(param1SteamID1) + ", steamIDLobby: " + String.valueOf(param1SteamID2) + ", gameID: " + param1Long);
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void onLobbyEnter(SteamID param1SteamID, int param1Int, boolean param1Boolean, SteamMatchmaking.ChatRoomEnterResponse param1ChatRoomEnterResponse) {
/*  258 */             CFG.LOG("onLobbyEnter: , steamIDLobby: " + String.valueOf(param1SteamID));
/*      */             
/*  260 */             if (param1ChatRoomEnterResponse == SteamMatchmaking.ChatRoomEnterResponse.Success) {
/*  261 */               CFG.LOG(Game.lang.get("SuccessfullyJoinedLobbyWithID") + ": " + Game.lang.get("SuccessfullyJoinedLobbyWithID"));
/*      */ 
/*      */               
/*  264 */               SteamMultiManager.refreshLobbyData(param1SteamID);
/*      */               
/*  266 */               CFG.LOG("onLobbyEnter: " + Game.lang.get("JoinedLobbyName") + ": " + SteamMultiManager.lobbyData.lobbyName);
/*      */               
/*  268 */               Game.menuManager.addToastGold(Game.lang.get("JoinedLobbyName") + ": " + Game.lang.get("JoinedLobbyName"), Images.v);
/*      */               
/*  270 */               SteamMultiManager.sendLobbyMessage2(SteamMultiManager.lobbyData.lobbyID, " " + Game.lang.get("HasEnteredTheLobby"));
/*      */               
/*  272 */               if (!SteamMultiManager.isHost()) {
/*  273 */                 Game.player.iCivID = 0;
/*  274 */                 M_Players.updateCivToHost();
/*  275 */                 if (SteamMultiManager.hotJoinJoinRequestPending && SteamMultiManager.lobbyData.saveKey != null && SteamMultiManager.lobbyData.saveKey.length() > 0) {
/*  276 */                   SteamMultiManager.hotJoinJoinRequestPending = false;
/*  277 */                   M_HotJoinSnapshot.requestSnapshot(SteamMultiManager.lobbyData.saveKey);
/*      */                 } 
/*      */               } 
/*      */             } else {
/*      */               
/*  282 */               CFG.LOG("onLobbyEnter: " + Game.lang.get("FailedToJoinLobby") + ". " + Game.lang.get("Error") + ": " + param1ChatRoomEnterResponse.name());
/*      */               
/*  284 */               Game.menuManager.addToast_Error(Game.lang.get("FailedToJoinLobby") + " " + Game.lang.get("FailedToJoinLobby") + ": " + Game.lang.get("Error"), Images.x);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyDataUpdate(SteamID param1SteamID1, SteamID param1SteamID2, boolean param1Boolean) {
/*  290 */             CFG.LOG("onLobbyDataUpdate, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDMember: " + String.valueOf(param1SteamID2) + ", success: " + param1Boolean);
/*      */             
/*  292 */             if (param1Boolean) {
/*  293 */               SteamMultiManager.refreshLobbyData(param1SteamID1);
/*  294 */               SteamMultiManager.steamIDMember = param1SteamID2;
/*      */               
/*      */               try {
/*  297 */                 if (Game.menuManager.getInMultiLobby()) {
/*  298 */                   Game.menuManager.rebuildMultiLobby();
/*  299 */                   Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*      */                 } 
/*  301 */               } catch (Exception exception) {
/*  302 */                 CFG.exceptionStack(exception);
/*      */               } 
/*      */               
/*  305 */               SteamMultiManager.updateIsHost();
/*  306 */               SteamMultiManager.updatePlayerID();
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyChatUpdate(SteamID param1SteamID1, SteamID param1SteamID2, SteamID param1SteamID3, SteamMatchmaking.ChatMemberStateChange param1ChatMemberStateChange) {
/*  312 */             CFG.LOG("onLobbyChatUpdate, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDUserChanged: " + String.valueOf(param1SteamID2) + ", steamIDMakingChange: " + String.valueOf(param1SteamID3) + ", stateChange: " + param1ChatMemberStateChange.name());
/*      */             
/*  314 */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left)) {
/*  315 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*      */               
/*  317 */               String str2 = str1 + ": " + str1;
/*      */               
/*  319 */               SteamMultiManager.addLobbyChatMessage(str2);
/*  320 */               if (Game.menuManager.getInMultiLobby()) {
/*  321 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*  323 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  324 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */               }
/*      */             
/*  327 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected)) {
/*  328 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*      */               
/*  330 */               String str2 = str1 + ": " + str1;
/*      */               
/*  332 */               SteamMultiManager.addLobbyChatMessage(str2);
/*  333 */               if (Game.menuManager.getInMultiLobby()) {
/*  334 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*  336 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  337 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */               }
/*      */             
/*  340 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked)) {
/*  341 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*      */               
/*  343 */               String str2 = str1 + ": " + str1;
/*      */               
/*  345 */               SteamMultiManager.addLobbyChatMessage(str2);
/*  346 */               if (Game.menuManager.getInMultiLobby()) {
/*  347 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*  349 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  350 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */               }
/*      */             
/*  353 */             } else if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/*  354 */               String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(param1SteamID2);
/*      */               
/*  356 */               String str2 = str1 + ": " + str1;
/*      */               
/*  358 */               SteamMultiManager.addLobbyChatMessage(str2);
/*  359 */               if (Game.menuManager.getInMultiLobby()) {
/*  360 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*  362 */               else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  363 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */               } 
/*      */             } 
/*      */             
/*  367 */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked) || param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/*  368 */               SteamMultiManager.handleLobbyMemberLeft(param1SteamID2);
/*      */             }
/*      */             
/*  371 */             if (param1ChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Entered) && 
/*  372 */               SteamMultiManager.isHost()) {
/*  373 */               ByteBuffer byteBuffer = ByteBuffer.allocateDirect(8);
/*      */               
/*  375 */               byteBuffer.putInt(M_MessageType.EMPTY.ordinal());
/*  376 */               byteBuffer.putInt(0);
/*      */               
/*  378 */               byteBuffer.flip();
/*      */               
/*  380 */               SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*      */             } 
/*      */ 
/*      */             
/*  384 */             if (Game.menuManager.getInMultiLobby()) {
/*  385 */               Game.menuManager.rebuildMultiLobby();
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyChatMessage(SteamID param1SteamID1, SteamID param1SteamID2, SteamMatchmaking.ChatEntryType param1ChatEntryType, int param1Int) {
/*      */             try {
/*  392 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.Entered) {
/*  393 */                 String str = SteamMultiManager.steamFriends.getPersonaName();
/*      */                 
/*  395 */                 SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/*  396 */                 if (Game.menuManager.getInMultiLobby()) {
/*  397 */                   Game.menuManager.rebuildMultiLobby();
/*      */                 }
/*      */               } 
/*      */               
/*  401 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.Disconnected) {
/*  402 */                 String str = SteamMultiManager.steamFriends.getPersonaName();
/*      */                 
/*  404 */                 SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/*  405 */                 if (Game.menuManager.getInMultiLobby()) {
/*  406 */                   Game.menuManager.rebuildMultiLobby();
/*      */                 }
/*      */               } 
/*      */               
/*  410 */               if (param1ChatEntryType == SteamMatchmaking.ChatEntryType.ChatMsg) {
/*      */                 
/*  412 */                 ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4096);
/*      */ 
/*      */                 
/*  415 */                 SteamMatchmaking.ChatEntry chatEntry = new SteamMatchmaking.ChatEntry();
/*      */ 
/*      */                 
/*      */                 try {
/*  419 */                   int i = SteamMultiManager.steamMatchmaking.getLobbyChatEntry(param1SteamID1, param1Int, chatEntry, byteBuffer);
/*      */                   
/*  421 */                   if (i > 0) {
/*      */                     
/*  423 */                     byte[] arrayOfByte = new byte[i];
/*  424 */                     byteBuffer.get(arrayOfByte);
/*      */ 
/*      */                     
/*  427 */                     String str = new String(arrayOfByte);
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*  432 */                     if (SteamMultiManager.handleHiddenLobbyCommand(str)) {
/*      */                       return;
/*      */                     }
/*  435 */                     if (str.indexOf(M_StartGame.HOTJOIN_RETURN_TO_LOBBY) >= 0) {
/*  436 */                       if (Game.player.iCivID > 0) {
/*  437 */                         SteamMultiManager.hotJoinReturnLocalCivID = Game.player.iCivID;
/*      */                       }
/*  439 */                       SteamMultiManager.enterHotJoinLobbyState();
/*      */                       return;
/*      */                     } 
/*  442 */                     if (Game.menuManager.getInMultiLobby() && str.indexOf(M_StartGame.START_GAME) >= 0) {
/*  443 */                       M_StartGame.startGameAll();
/*      */                       
/*  445 */                       SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
/*  446 */                       SteamMultiManager.lobbyData.gameStarted = true;
/*  447 */                       SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID1, "game_started", "1");
/*  448 */                       SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID1, "password", SteamMultiManager.lobbyData.password);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*      */                     }
/*  458 */                     else if (Game.menuManager.getInMultiLobby()) {
/*  459 */                       SteamMultiManager.addLobbyChatMessage(str);
/*  460 */                       Game.menuManager.rebuildMultiLobby();
/*      */                     } else {
/*      */                       
/*  463 */                       int j = 0;
/*      */                       
/*  465 */                       if (str.indexOf(";") > 0) {
/*      */                         try {
/*  467 */                           j = Integer.parseInt(str.substring(0, str.indexOf(';')));
/*  468 */                         } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                         
/*      */                         try {
/*  473 */                           str = str.substring(str.indexOf(';') + 1, str.length());
/*  474 */                         } catch (Exception exception) {}
/*      */                       } 
/*      */ 
/*      */ 
/*      */                       
/*  479 */                       if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  480 */                         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, j));
/*      */                       }
/*      */                     }
/*      */                   
/*      */                   } else {
/*      */                     
/*  486 */                     Game.menuManager.addToast_Error("No chat message retrieved or invalid chat ID.");
/*      */                   } 
/*  488 */                 } catch (Exception exception) {
/*  489 */                   CFG.exceptionStack(exception);
/*      */                 } 
/*      */               } else {
/*      */                 
/*  493 */                 Game.menuManager.addToast_Error("Received a non-chat message: " + String.valueOf(param1ChatEntryType));
/*      */               } 
/*  495 */             } catch (Exception exception) {
/*  496 */               CFG.exceptionStack(exception);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyGameCreated(SteamID param1SteamID1, SteamID param1SteamID2, int param1Int, short param1Short) {
/*  502 */             CFG.LOG("onLobbyGameCreated, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDGameServer: " + param1SteamID2.getAccountID() + ", IP: " + param1Int + ", Port: " + param1Short);
/*      */             
/*  504 */             String str = Game.lang.get("LobbyCreated") + ", LobbyID: " + Game.lang.get("LobbyCreated");
/*      */             
/*  506 */             SteamMultiManager.addLobbyChatMessage(str);
/*  507 */             if (Game.menuManager.getInMultiLobby()) {
/*  508 */               Game.menuManager.rebuildMultiLobby();
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyMatchList(int param1Int) {
/*  514 */             CFG.LOG("onLobbyMatchList, lobbiesMatching: " + param1Int);
/*      */             
/*      */             try {
/*  517 */               SteamMultiManager.lobbiesList.clear();
/*      */               
/*  519 */               for (byte b = 0; b < param1Int; b = (byte)(b + 1)) {
/*  520 */                 SteamMultiManager.Lobby_MultiData lobby_MultiData = new SteamMultiManager.Lobby_MultiData();
/*      */                 
/*  522 */                 lobby_MultiData.lobbyID = SteamMultiManager.steamMatchmaking.getLobbyByIndex(b);
/*  523 */                 lobby_MultiData.lobbyName = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "name");
/*  524 */                 lobby_MultiData.lobbyMapID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "map_id");
/*  525 */                 lobby_MultiData.lobbyScenarioID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "scenario_id");
/*  526 */                 lobby_MultiData.saveKey = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "save_key");
/*  527 */                 lobby_MultiData.password = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "password");
/*  528 */                 lobby_MultiData.gameStarted = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "game_started").equals("1");
/*  529 */                 lobby_MultiData.coopEnabled = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "coop_enabled").equals("1");
/*      */                 
/*  531 */                 lobby_MultiData.lobbyPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(lobby_MultiData.lobbyID);
/*  532 */                 lobby_MultiData.lobbyPlayersMax = SteamMultiManager.steamMatchmaking.getLobbyMemberLimit(lobby_MultiData.lobbyID);
/*      */                 
/*  534 */                 SteamMultiManager.lobbiesList.add(lobby_MultiData);
/*      */               } 
/*      */               
/*  537 */               if (SteamMultiManager.pendingJoinSaveKey.length() > 0) {
/*  538 */                 if (!SteamMultiManager.tryJoinPendingSaveLobby()) {
/*  539 */                   MultiGames.sSearch = SteamMultiManager.pendingJoinLobbyName;
/*  540 */                   if (Game.menuManager.getInMultiGames()) {
/*  541 */                     Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*      */                   }
/*      */                 } 
/*  544 */               } else if (Game.menuManager.getInMultiGames()) {
/*  545 */                 Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*      */               } 
/*  547 */             } catch (Exception exception) {
/*  548 */               CFG.exceptionStack(exception);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyKicked(SteamID param1SteamID1, SteamID param1SteamID2, boolean param1Boolean) {
/*  554 */             CFG.LOG("onLobbyKicked, steamIDLobby: " + String.valueOf(param1SteamID1) + ", steamIDAdmin: " + String.valueOf(param1SteamID2) + ", kickedDueToDisconnect: " + param1Boolean);
/*      */             
/*  556 */             Game.menuManager.addToast_Error("KickedFromTheLobby", Images.x);
/*      */           }
/*      */ 
/*      */           
/*      */           public void onLobbyCreated(SteamResult param1SteamResult, SteamID param1SteamID) {
/*  561 */             CFG.LOG("onLobbyCreated, steamIDLobby: " + String.valueOf(param1SteamID) + ", result: " + param1SteamResult.name());
/*      */             
/*  563 */             Game.menuManager.addToastGold(Game.lang.get("Result") + ": " + Game.lang.get("Result"), Images.settings);
/*      */             
/*  565 */             if (param1SteamResult == SteamResult.OK) {
/*  566 */               SteamMultiManager.lobbyData.lobbyID = param1SteamID;
/*      */               
/*  568 */               String str = MultiLobbyCreate.visibilityType ? "" : MultiLobbyCreate.password;
/*  569 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "name", MultiLobbyCreate.sName);
/*  570 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "map_id", ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder);
/*  571 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "scenario_id", Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID));
/*  572 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "password", str);
/*  573 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "game_started", "0");
/*  574 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "save_key", (SteamMultiManager.loadedSaveHostKey == null) ? "" : SteamMultiManager.loadedSaveHostKey);
/*  575 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "password_joinable", str);
/*  576 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "coop_enabled", "0");
/*      */ 
/*      */               
/*  579 */               SteamMultiManager.lobbyData.lobbyName = MultiLobbyCreate.sName;
/*  580 */               SteamMultiManager.lobbyData.lobbyMapID = ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder;
/*  581 */               SteamMultiManager.lobbyData.lobbyScenarioID = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/*  582 */               SteamMultiManager.lobbyData.saveKey = (SteamMultiManager.loadedSaveHostKey == null) ? "" : SteamMultiManager.loadedSaveHostKey;
/*  583 */               SteamMultiManager.lobbyData.password = str;
/*  584 */               SteamMultiManager.lobbyData.coopEnabled = false;
/*      */               
/*  586 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "fog", Game.FOG_OF_WAR ? "1" : "0");
/*  587 */               SteamMultiManager.steamMatchmaking.setLobbyData(param1SteamID, "difficulty", "" + Game.difficultyID);
/*  588 */               SteamMultiManager.loadedSaveHostKey = "";
/*      */ 
/*      */               
/*  591 */               M_Players.players.clear();
/*  592 */               M_Players.players.add(new M_Players.PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/*      */               
/*  594 */               M_Players.updateCivToAll();
/*      */             } else {
/*      */               
/*  597 */               Game.menuManager.addToast_Error(Game.lang.get("CreateLobby") + ": " + Game.lang.get("CreateLobby") + ": " + Game.lang.get("Result"), Images.x);
/*  598 */               Game.menuManager.setViewID(View.MULTIPLAYER);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onFavoritesListAccountsUpdated(SteamResult param1SteamResult) {
/*  604 */             CFG.LOG("onFavoritesListAccountsUpdated, result: " + param1SteamResult.toString());
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*  609 */     steamNetworking = new SteamNetworking(new SteamNetworkingCallback()
/*      */         {
/*      */           public void onP2PSessionConnectFail(SteamID param1SteamID, SteamNetworking.P2PSessionError param1P2PSessionError) {
/*  612 */             CFG.LOG("onP2PSessionConnectFail, steamIDRemote: " + String.valueOf(param1SteamID) + ", sessionError: " + param1P2PSessionError.name());
/*      */             
/*  614 */             String str = Game.lang.get("P2PSessionConnectFail") + ": " + Game.lang.get("P2PSessionConnectFail");
/*      */             
/*  616 */             SteamMultiManager.addLobbyChatMessage(str);
/*  617 */             if (Game.menuManager.getInMultiLobby()) {
/*  618 */               Game.menuManager.rebuildMultiLobby();
/*      */             }
/*  620 */             else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/*  621 */               Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void onP2PSessionRequest(SteamID param1SteamID) {
/*  627 */             CFG.LOG("onP2PSessionRequest, steamIDRemote: " + String.valueOf(param1SteamID));
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */   
/*      */   public static void createLobby() {
/*  634 */     lobbyChat.clear();
/*  635 */     SteamAPICall steamAPICall = steamMatchmaking.createLobby(MultiLobbyCreate.visibilityType ? SteamMatchmaking.LobbyType.Public : SteamMatchmaking.LobbyType.Public, MultiLobbyCreate.players);
/*      */     
/*  637 */     lobbyData.lobbyPlayers = 1;
/*  638 */     lobbyData.lobbyPlayersMax = MultiLobbyCreate.players;
/*      */     
/*  640 */     lobbyData.gameStarted = false;
/*  641 */     lobbyData.coopEnabled = false;
/*      */     
/*  643 */     lobbyData.FOG_OF_WAR = Game.FOG_OF_WAR;
/*  644 */     lobbyData.difficulty = Game.difficultyID;
/*      */   }
/*      */   
/*      */   public static void prepareLoadedSaveHost(String paramString) {
/*  648 */     loadedSaveHostKey = (paramString == null) ? "" : paramString;
/*      */   }
/*      */   
/*      */   public static void prepareLoadedSaveJoin(String paramString1, String paramString2) {
/*  652 */     pendingJoinSaveKey = (paramString1 == null) ? "" : paramString1;
/*  653 */     pendingJoinLobbyName = (paramString2 == null) ? "" : paramString2;
/*      */   }
/*      */   
/*      */   public static void resetLoadedSaveLinkState() {
/*  657 */     loadedSaveHostKey = "";
/*  658 */     pendingJoinSaveKey = "";
/*  659 */     pendingJoinLobbyName = "";
/*  660 */     hotJoinLoadFromCurrentLobby = false;
/*      */   }
/*      */   
/*      */   public static void beginHotJoinJoin(Lobby_MultiData paramLobby_MultiData) {
/*      */     try {
/*  665 */       if (paramLobby_MultiData == null || paramLobby_MultiData.lobbyID == null || paramLobby_MultiData.saveKey == null || paramLobby_MultiData.saveKey.length() == 0) {
/*      */         return;
/*      */       }
/*  668 */       hotJoinJoinRequestPending = true;
/*  669 */       hotJoinLoadFromCurrentLobby = false;
/*  670 */       pendingJoinSaveKey = paramLobby_MultiData.saveKey;
/*  671 */       pendingJoinLobbyName = paramLobby_MultiData.lobbyName;
/*  672 */       steamMatchmaking.joinLobby(paramLobby_MultiData.lobbyID);
/*  673 */       Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/*  674 */     } catch (Exception exception) {
/*  675 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void markHotJoinSnapshotReady(String paramString) {
/*  680 */     pendingJoinSaveKey = (paramString == null) ? "" : paramString;
/*  681 */     hotJoinLoadFromCurrentLobby = true;
/*      */   }
/*      */   
/*      */   public static boolean consumeHotJoinLoadFromCurrentLobby() {
/*  685 */     boolean bool = hotJoinLoadFromCurrentLobby;
/*  686 */     hotJoinLoadFromCurrentLobby = false;
/*  687 */     hotJoinJoinRequestPending = false;
/*  688 */     return bool;
/*      */   }
/*      */   
/*      */   public static boolean tryJoinPendingSaveLobby() {
/*      */     try {
/*  693 */       if (pendingJoinSaveKey == null || pendingJoinSaveKey.length() == 0) {
/*  694 */         return false;
/*      */       }
/*  696 */       for (byte b = 0; b < lobbiesList.size(); b++) {
/*  697 */         Lobby_MultiData lobby_MultiData = lobbiesList.get(b);
/*  698 */         if (!lobby_MultiData.gameStarted && pendingJoinSaveKey.equals(lobby_MultiData.saveKey)) {
/*  699 */           if (lobby_MultiData.password != null && lobby_MultiData.password.length() > 0) {
/*  700 */             return false;
/*      */           }
/*  702 */           steamMatchmaking.joinLobby(lobby_MultiData.lobbyID);
/*  703 */           Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
/*  704 */           updateIsHost();
/*  705 */           pendingJoinSaveKey = "";
/*  706 */           pendingJoinLobbyName = "";
/*  707 */           return true;
/*      */         } 
/*      */       } 
/*  710 */     } catch (Exception exception) {
/*  711 */       CFG.exceptionStack(exception);
/*      */     } 
/*  713 */     return false;
/*      */   }
/*      */   
/*      */   public static void sendLobbyMessage(SteamID paramSteamID, String paramString) {
/*  717 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/*  718 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, steamFriends.getPersonaName() + ": " + paramString);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void sendLobbyMessage2(SteamID paramSteamID, String paramString) {
/*  723 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/*  724 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, steamFriends.getPersonaName() + paramString);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void sendLobbyMessage3(SteamID paramSteamID, String paramString) {
/*  729 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/*  730 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, paramString);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void sendLobbyMessage_InGame(SteamID paramSteamID, String paramString) {
/*  735 */     if (steamMatchmaking != null && paramSteamID != null && paramString != null && paramString.length() > 0) {
/*  736 */       steamMatchmaking.sendLobbyChatMsg(paramSteamID, "" + Game.player.iCivID + ";" + paramString);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void addLobbyChatMessage(String paramString) {
/*  741 */     lobbyChat.add(paramString);
/*      */     
/*  743 */     if (lobbyChat.size() > 15) {
/*  744 */       lobbyChat.remove(0);
/*      */     }
/*      */   }
/*      */   
/*      */   private static void setReadyState(String paramString, boolean paramBoolean) {
/*  749 */     if (paramString == null || paramString.length() == 0) {
/*      */       return;
/*      */     }
/*  752 */     readyPlayerIDs.remove(paramString);
/*  753 */     if (paramBoolean) {
/*  754 */       readyPlayerIDs.add(paramString);
/*      */     }
/*      */   }
/*      */   
/*      */   public static boolean isPlayerReady(SteamID paramSteamID) {
/*      */     try {
/*  760 */       if (paramSteamID == null) {
/*  761 */         return false;
/*      */       }
/*  763 */       String str = paramSteamID.toString();
/*  764 */       if (readyPlayerIDs.contains(str)) {
/*  765 */         return true;
/*      */       }
/*  767 */       if (steamMatchmaking != null && lobbyData != null && lobbyData.lobbyID != null) {
/*  768 */         return "1".equals(steamMatchmaking.getLobbyMemberData(lobbyData.lobbyID, paramSteamID, "league_ready"));
/*      */       }
/*  770 */     } catch (Exception exception) {
/*  771 */       CFG.exceptionStack(exception);
/*      */     } 
/*  773 */     return false;
/*      */   }
/*      */   
/*      */   public static void toggleReady() {
/*      */     try {
/*  778 */       if (steamMatchmaking == null || lobbyData == null || lobbyData.lobbyID == null || playerID == null) {
/*      */         return;
/*      */       }
/*  781 */       boolean bool = !isPlayerReady(playerID) ? true : false;
/*  782 */       String str = bool ? "1" : "0";
/*  783 */       setReadyState(playerID.toString(), bool);
/*  784 */       steamMatchmaking.setLobbyMemberData(lobbyData.lobbyID, "league_ready", str);
/*  785 */       sendLobbyMessage3(lobbyData.lobbyID, "[AOH3_MULTI_READY];" + playerID.toString() + ";" + str);
/*  786 */       if (Game.menuManager.getInMultiLobby()) {
/*  787 */         Game.menuManager.rebuildMultiLobby();
/*      */       }
/*  789 */       if (Game.menuManager.getVisibleInGame_Court()) {
/*  790 */         Game.menuManager.rebuildInGame_Court_Multi();
/*      */       }
/*  792 */     } catch (Exception exception) {
/*  793 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static boolean handleHiddenLobbyCommand(String paramString) {
/*      */     try {
/*  799 */       if (paramString == null) {
/*  800 */         return false;
/*      */       }
/*  802 */       if (paramString.startsWith("[AOH3_MULTI_READY];")) {
/*  803 */         String[] arrayOfString = paramString.substring("[AOH3_MULTI_READY];".length()).split(";");
/*  804 */         if (arrayOfString.length >= 2) {
/*  805 */           setReadyState(arrayOfString[0].trim(), "1".equals(arrayOfString[1].trim()));
/*      */         }
/*  807 */         if (Game.menuManager.getInMultiLobby()) {
/*  808 */           Game.menuManager.rebuildMultiLobby();
/*      */         }
/*  810 */         if (Game.menuManager.getVisibleInGame_Court()) {
/*  811 */           Game.menuManager.rebuildInGame_Court_Multi();
/*      */         }
/*  813 */         return true;
/*      */       } 
/*  815 */       if (paramString.startsWith("[AOH3_MULTI_GIFT];")) {
/*  816 */         String[] arrayOfString = paramString.substring("[AOH3_MULTI_GIFT];".length()).split(";");
/*  817 */         if (arrayOfString.length >= 3) {
/*  818 */           int i = Integer.parseInt(arrayOfString[0].trim());
/*  819 */           int j = Integer.parseInt(arrayOfString[1].trim());
/*  820 */           int k = Integer.parseInt(arrayOfString[2].trim());
/*  821 */           if (i != Game.player.iCivID) {
/*  822 */             DiplomacyManager.giftGold(i, j, k);
/*      */           }
/*      */         } 
/*  825 */         return true;
/*      */       } 
/*  827 */       if (LeagueResourceMarketManager.handleHiddenCommand(paramString)) {
/*  828 */         return true;
/*      */       }
/*  830 */     } catch (Exception exception) {
/*  831 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  834 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  839 */   public static SteamID playerID = new SteamID();
/*      */   public static boolean isHost = false;
/*      */   
/*      */   public static void updatePlayerID() {
/*  843 */     playerID = steamUser.getSteamID();
/*      */   }
/*      */   
/*      */   public static boolean isPlayer(SteamID paramSteamID) {
/*  847 */     return paramSteamID.equals(playerID);
/*      */   }
/*      */   
/*      */   public static void updateIsHost() {
/*      */     try {
/*  852 */       isHost = steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamUser.getSteamID());
/*  853 */     } catch (Exception exception) {}
/*      */   }
/*      */   
/*      */   public static boolean isLobbyMember(SteamID paramSteamID) {
/*      */     try {
/*  858 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*  859 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  860 */         if (steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b).equals(paramSteamID)) {
/*  861 */           return true;
/*      */         }
/*      */       } 
/*  864 */     } catch (Exception exception) {
/*  865 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  868 */     return false;
/*      */   }
/*      */   
/*      */   public static void handleLobbyMemberLeft(SteamID paramSteamID) {
/*      */     try {
/*  873 */       boolean bool = M_Players.removePlayer(paramSteamID);
/*  874 */       updateIsHost();
/*  875 */       if (bool && isHost()) {
/*  876 */         Game.gameThread.play = true;
/*  877 */         M_Players.updateCivToAll();
/*  878 */         M_GameState.updateGameState();
/*      */       } 
/*  880 */     } catch (Exception exception) {
/*  881 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isHost() {
/*  888 */     updateIsHost();
/*  889 */     return isHost;
/*      */   }
/*      */   
/*      */   public static String buildHotJoinSaveKey() {
/*  893 */     if (lobbyData.saveKey != null && lobbyData.saveKey.length() > 0) {
/*  894 */       return lobbyData.saveKey;
/*      */     }
/*  896 */     String str = (lobbyData.lobbyID == null) ? "0" : lobbyData.lobbyID.toString();
/*  897 */     return ("hotjoin_" + str + "_" + CFG.currentTimeMillis).replace(" ", "_");
/*      */   }
/*      */   
/*      */   public static void requestHotJoinSnapshot() {
/*  901 */     if (!isHost() || lobbyData == null || lobbyData.lobbyID == null) {
/*      */       return;
/*      */     }
/*  904 */     hotJoinPendingSaveKey = buildHotJoinSaveKey();
/*  905 */     hotJoinSavePending = true;
/*  906 */     hotJoinReturnLocalCivID = Game.player.iCivID;
/*  907 */     SaveGameManager.saveKey = hotJoinPendingSaveKey;
/*  908 */     Menu_LoadSavingGame.goToMenu = View.MULTIPLAYER_LOBBY;
/*  909 */     Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVE_GAME);
/*      */   }
/*      */   
/*      */   public static boolean hasPendingHotJoinSnapshot() {
/*  913 */     return hotJoinSavePending;
/*      */   }
/*      */   
/*      */   public static void finishPendingHotJoinSnapshot() {
/*  917 */     if (!hotJoinSavePending || !isHost() || lobbyData == null || lobbyData.lobbyID == null) {
/*      */       return;
/*      */     }
/*      */     try {
/*  921 */       lobbyData.saveKey = hotJoinPendingSaveKey;
/*  922 */       lobbyData.gameStarted = false;
/*  923 */       lobbyData.password = "";
/*  924 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "save_key", hotJoinPendingSaveKey);
/*  925 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "game_started", "0");
/*  926 */       steamMatchmaking.setLobbyData(lobbyData.lobbyID, "password", "");
/*  927 */       M_StartGame.startHotJoin(lobbyData.lobbyID);
/*  928 */     } catch (Exception exception) {
/*  929 */       CFG.exceptionStack(exception);
/*      */     } finally {
/*  931 */       hotJoinSavePending = false;
/*  932 */       hotJoinPendingSaveKey = "";
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void enterHotJoinLobbyState() {
/*      */     try {
/*  938 */       if (steamMatchmaking != null && lobbyData != null && lobbyData.lobbyID != null) {
/*  939 */         lobbyData.saveKey = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "save_key");
/*  940 */         lobbyData.password = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "password");
/*  941 */         lobbyData.gameStarted = steamMatchmaking.getLobbyData(lobbyData.lobbyID, "game_started").equals("1");
/*      */       } 
/*  943 */       if (hotJoinReturnLocalCivID <= 0) {
/*  944 */         M_Players.PlayerCiv playerCiv = M_Players.getPlayerBySteamID(playerID);
/*  945 */         if (playerCiv != null && playerCiv.civID > 0) {
/*  946 */           hotJoinReturnLocalCivID = playerCiv.civID;
/*      */         }
/*      */       } 
/*  949 */       if (hotJoinReturnLocalCivID > 0) {
/*  950 */         Game.player.iCivID = hotJoinReturnLocalCivID;
/*      */       }
/*  952 */       Game.gameThread.play = false;
/*  953 */       Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/*  954 */       if (isHost()) {
/*  955 */         M_Players.updateHostCiv();
/*  956 */       } else if (Game.player.iCivID > 0) {
/*  957 */         M_Players.updateCivToHost();
/*      */       } 
/*  959 */       Game.menuManager.rebuildMultiLobby();
/*  960 */       Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*  961 */     } catch (Exception exception) {
/*  962 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToHost(ByteBuffer paramByteBuffer) {
/*      */     try {
/*  968 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/*  970 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  971 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/*  973 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*      */           
/*  975 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*  980 */     } catch (Exception exception) {
/*  981 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToHost_Large(ByteBuffer paramByteBuffer) {
/*      */     try {
/*  987 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/*  989 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/*  990 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/*  992 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*      */           
/*  994 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelLarge);
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*  999 */     } catch (Exception exception) {
/* 1000 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToHost_Command(ByteBuffer paramByteBuffer) {
/*      */     try {
/* 1006 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1008 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1009 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1011 */         if (steamMatchmaking.getLobbyOwner(lobbyData.lobbyID).equals(steamID)) {
/*      */           
/* 1013 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommands);
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/* 1018 */     } catch (Exception exception) {
/* 1019 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers(ByteBuffer paramByteBuffer) {
/*      */     try {
/* 1025 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1027 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1028 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1030 */         if (!isPlayer(steamID))
/*      */         {
/* 1032 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*      */         }
/*      */       } 
/* 1035 */     } catch (Exception exception) {
/* 1036 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_Large(ByteBuffer paramByteBuffer) {
/*      */     try {
/* 1042 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1044 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1045 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1047 */         if (!isPlayer(steamID))
/*      */         {
/* 1049 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelLarge);
/*      */         }
/*      */       } 
/* 1052 */     } catch (Exception exception) {
/* 1053 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_MoveUnits(ByteBuffer paramByteBuffer) {
/*      */     try {
/* 1059 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1061 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1062 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1064 */         if (!isPlayer(steamID))
/*      */         {
/* 1066 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelCommandsLarge);
/*      */         }
/*      */       } 
/* 1069 */     } catch (Exception exception) {
/* 1070 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_Command(ByteBuffer paramByteBuffer) {
/*      */     try {
/* 1076 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1078 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1079 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1081 */         if (!isPlayer(steamID))
/*      */         {
/* 1083 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommands);
/*      */         }
/*      */       } 
/* 1086 */     } catch (Exception exception) {
/* 1087 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_CommandsLarge(ByteBuffer paramByteBuffer) {
/*      */     try {
/* 1093 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1095 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1096 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1098 */         if (!isPlayer(steamID))
/*      */         {
/* 1100 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelCommandsLarge);
/*      */         }
/*      */       } 
/* 1103 */     } catch (Exception exception) {
/* 1104 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayer_Kick(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/*      */     try {
/* 1110 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1112 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1113 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1115 */         if (steamID.equals(paramSteamID))
/*      */         {
/* 1117 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*      */         }
/*      */       } 
/* 1120 */     } catch (Exception exception) {
/* 1121 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayer_Large(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/*      */     try {
/* 1127 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1129 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1130 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1132 */         if (steamID.equals(paramSteamID))
/*      */         {
/* 1134 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.ReliableWithBuffering, M_ReadPacket.channelLarge);
/*      */         }
/*      */       } 
/* 1137 */     } catch (Exception exception) {
/* 1138 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_GameState(ByteBuffer paramByteBuffer) {
/*      */     try {
/* 1144 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1146 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1147 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1149 */         if (!isPlayer(steamID))
/*      */         {
/* 1151 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelGameState);
/*      */         }
/*      */       } 
/* 1154 */     } catch (Exception exception) {
/* 1155 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void sendDataToPlayers_AllChannelsTurns(ByteBuffer paramByteBuffer, int paramInt) {
/*      */     try {
/* 1161 */       int i = steamMatchmaking.getNumLobbyMembers(lobbyData.lobbyID);
/*      */       
/* 1163 */       for (byte b = 0; b < i; b = (byte)(b + 1)) {
/* 1164 */         SteamID steamID = steamMatchmaking.getLobbyMemberByIndex(lobbyData.lobbyID, b);
/*      */         
/* 1166 */         if (!isPlayer(steamID)) {
/* 1167 */           steamNetworking.sendP2PPacket(steamID, paramByteBuffer, SteamNetworking.P2PSend.Reliable, paramInt);
/*      */         }
/*      */       } 
/* 1170 */     } catch (Exception exception) {
/* 1171 */       CFG.exceptionStack(exception);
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
/* 1187 */       if (steamMatchmaking == null || paramSteamID == null) {
/*      */         return;
/*      */       }
/* 1190 */       lobbyData.lobbyID = paramSteamID;
/* 1191 */       lobbyData.lobbyName = steamMatchmaking.getLobbyData(paramSteamID, "name");
/* 1192 */       lobbyData.lobbyMapID = steamMatchmaking.getLobbyData(paramSteamID, "map_id");
/* 1193 */       lobbyData.lobbyScenarioID = steamMatchmaking.getLobbyData(paramSteamID, "scenario_id");
/* 1194 */       lobbyData.saveKey = steamMatchmaking.getLobbyData(paramSteamID, "save_key");
/* 1195 */       lobbyData.password = steamMatchmaking.getLobbyData(paramSteamID, "password");
/* 1196 */       lobbyData.gameStarted = steamMatchmaking.getLobbyData(paramSteamID, "game_started").equals("1");
/* 1197 */       lobbyData.coopEnabled = steamMatchmaking.getLobbyData(paramSteamID, "coop_enabled").equals("1");
/* 1198 */       lobbyData.FOG_OF_WAR = steamMatchmaking.getLobbyData(paramSteamID, "fog").equals("1");
/*      */       try {
/* 1200 */         lobbyData.difficulty = Integer.parseInt(steamMatchmaking.getLobbyData(paramSteamID, "difficulty"));
/* 1201 */       } catch (Exception exception) {
/* 1202 */         CFG.exceptionStack(exception);
/*      */       } 
/* 1204 */       lobbyData.lobbyPlayers = steamMatchmaking.getNumLobbyMembers(paramSteamID);
/* 1205 */       lobbyData.lobbyPlayersMax = steamMatchmaking.getLobbyMemberLimit(paramSteamID);
/* 1206 */     } catch (Exception exception) {
/* 1207 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static boolean isCoopEnabled() {
/* 1212 */     return (lobbyData != null && lobbyData.coopEnabled);
/*      */   }
/*      */   
/*      */   public static void setCoopEnabled(boolean paramBoolean) {
/*      */     try {
/* 1217 */       lobbyData.coopEnabled = paramBoolean;
/* 1218 */       if (isHost() && steamMatchmaking != null && lobbyData != null && lobbyData.lobbyID != null) {
/* 1219 */         steamMatchmaking.setLobbyData(lobbyData.lobbyID, "coop_enabled", paramBoolean ? "1" : "0");
/*      */       }
/* 1221 */     } catch (Exception exception) {
/* 1222 */       CFG.exceptionStack(exception);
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
/* 1234 */     int i = 0;
/*      */     
/* 1236 */     for (byte b = 0; b < M_Players.players.size(); b = (byte)(b + 1)) {
/* 1237 */       if (((M_Players.PlayerCiv)M_Players.players.get(b)).playerID.toString().equals(paramSteamID.toString())) {
/* 1238 */         i = ((M_Players.PlayerCiv)M_Players.players.get(b)).civID;
/* 1239 */         M_Players.players.remove(b);
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/* 1244 */     M_PlayersKick.serializeCommand(paramSteamID);
/*      */     
/* 1246 */     steamMatchmaking.setLobbyMemberData(lobbyData.lobbyID, "kick_member", paramSteamID.toString());
/* 1247 */     sendLobbyMessage(lobbyData.lobbyID, Game.lang.get("KickedFromTheLobby") + Game.lang.get("KickedFromTheLobby"));
/* 1248 */     steamNetworking.closeP2PSessionWithUser(paramSteamID);
/*      */     
/* 1250 */     if (Game.menuManager.getInMultiLobby()) {
/* 1251 */       Game.menuManager.rebuildMultiLobby();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void kickPlayer(int paramInt) {
/* 1256 */     for (byte b = 0; b < M_Players.players.size(); b = (byte)(b + 1)) {
/* 1257 */       if (((M_Players.PlayerCiv)M_Players.players.get(b)).civID == paramInt) {
/* 1258 */         kickPlayer(((M_Players.PlayerCiv)M_Players.players.get(b)).playerID);
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void kickPlayerID(int paramInt) {
/* 1265 */     kickPlayer(((M_Players.PlayerCiv)M_Players.players.get(paramInt)).playerID);
/*      */   }
/*      */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\SteamMultiManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */