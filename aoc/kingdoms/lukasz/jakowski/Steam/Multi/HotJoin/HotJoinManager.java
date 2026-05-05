/*      */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSavedGameManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ReconnectManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadSavingGame;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.codedisaster.steamworks.SteamID;
/*      */ import com.codedisaster.steamworks.SteamNetworking;
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Base64;
/*      */ import java.util.HashMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Set;
/*      */ import java.util.zip.CRC32;
/*      */ import java.util.zip.ZipEntry;
/*      */ import java.util.zip.ZipInputStream;
/*      */ import java.util.zip.ZipOutputStream;
/*      */ 
/*      */ public class HotJoinManager
/*      */ {
/*      */   private static final int SAVE_CHUNK_SIZE = 32768;
/*      */   private static final int TRANSFER_WINDOW_SIZE = 8;
/*      */   private static final String SNAPSHOT_BUNDLE_FILE = "__hotjoin_bundle.zip";
/*      */   private static final long DOWNLOAD_TIMEOUT_MS = 180000L;
/*      */   private static final long COUNTRY_SELECTION_TIMEOUT_MS = 90000L;
/*      */   private static final long READY_TIMEOUT_MS = 90000L;
/*      */   private static final long CHUNK_RESEND_TIMEOUT_MS = 2500L;
/*      */   public static boolean allowHotJoin = true;
/*   48 */   private static HotJoinState state = HotJoinState.NONE;
/*      */   
/*   50 */   private static String activeSessionId = "";
/*   51 */   private static String activePlayerId = "";
/*   52 */   private static String activePlayerName = "";
/*   53 */   private static SteamID activeSteamID = null;
/*   54 */   private static String hostSnapshotSaveKey = "";
/*   55 */   private static String previousSaveKey = "";
/*   56 */   private static String previousLobbySaveKey = "";
/*   57 */   private static String previousLobbyPassword = "";
/*   58 */   private static long stateStartedAt = 0L;
/*      */   private static boolean pausedByHotJoin = false;
/*      */   private static boolean previousPlayState = true;
/*   61 */   private static int selectedCountryId = -1;
/*      */   private static boolean activeReconnectFlow = false;
/*   63 */   private static int activeReconnectCountryId = -1;
/*      */   
/*      */   private static boolean activeRecoveryOnlyFlow = false;
/*   66 */   private static final Map<String, Integer> lockedAssignments = new HashMap<>();
/*   67 */   private static final Set<Integer> lockedCountries = new HashSet<>();
/*   68 */   private static final Set<String> expectedDownloadPlayers = new HashSet<>();
/*   69 */   private static final Set<String> downloadCompletedPlayers = new HashSet<>();
/*   70 */   private static final Set<String> readyPlayers = new HashSet<>();
/*   71 */   private static final Map<String, Integer> playerDownloadProgress = new HashMap<>();
/*   72 */   private static final Map<String, OutboundTransferState> outboundTransfers = new HashMap<>();
/*      */   
/*   74 */   private static final Set<M_MessageType> HOT_JOIN_MESSAGES = new HashSet<>();
/*   75 */   private static final Set<M_MessageType> ALLOWED_DURING_HOT_JOIN = new HashSet<>();
/*      */   
/*   77 */   private static String clientSessionId = "";
/*   78 */   private static String clientSnapshotSaveKey = "";
/*   79 */   private static String clientStatusText = "";
/*      */   private static boolean clientIsJoiningPlayer = false;
/*      */   private static boolean clientReconnectFlow = false;
/*      */   private static boolean clientRecoveryOnlyFlow = false;
/*      */   private static boolean clientDownloadComplete = false;
/*      */   private static boolean clientSnapshotEndReceived = false;
/*   85 */   private static int clientExpectedSnapshotFiles = 0;
/*   86 */   private static int clientCompletedSnapshotFiles = 0;
/*   87 */   private static int clientExpectedSnapshotChunks = 0;
/*   88 */   private static int clientCompletedSnapshotChunks = 0;
/*   89 */   private static int clientLastProgressPercent = -1;
/*   90 */   private static final List<Integer> clientAvailableCountries = new ArrayList<>();
/*   91 */   private static final Map<String, SnapshotAssembly> clientAssemblies = new HashMap<>();
/*   92 */   private static final Set<String> clientCompletedSnapshotFileNames = new HashSet<>();
/*      */   
/*      */   static {
/*   95 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_REQUEST);
/*   96 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_ACCEPTED);
/*   97 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_REJECTED);
/*   98 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_STARTED);
/*   99 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_BEGIN);
/*  100 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_CHUNK);
/*  101 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_ACK);
/*  102 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_END);
/*  103 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_READY);
/*  104 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_AVAILABLE_COUNTRIES);
/*  105 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SELECT_COUNTRY);
/*  106 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_COUNTRY_SELECTION_RESULT);
/*  107 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_PROGRESS);
/*  108 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_READY);
/*  109 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_COMPLETED);
/*  110 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_CANCELLED);
/*  111 */     HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_RESUME_GAME);
/*      */     
/*  113 */     ALLOWED_DURING_HOT_JOIN.addAll(HOT_JOIN_MESSAGES);
/*  114 */     ALLOWED_DURING_HOT_JOIN.add(M_MessageType.EMPTY);
/*  115 */     ALLOWED_DURING_HOT_JOIN.add(M_MessageType.NEW_GAME_SELECT_CIV_TO_HOST);
/*  116 */     ALLOWED_DURING_HOT_JOIN.add(M_MessageType.NEW_GAME_SELECT_CIV_TO_ALL);
/*      */   }
/*      */   
/*      */   private static class SnapshotAssembly {
/*  120 */     String fileName = "";
/*  121 */     String crc = "";
/*  122 */     int totalChunks = 0;
/*  123 */     int nextChunk = 0;
/*  124 */     int receivedChunks = 0;
/*  125 */     byte[][] chunks = new byte[0][];
/*  126 */     boolean[] received = new boolean[0];
/*      */   }
/*      */   
/*      */   private static class OutboundFileChunks {
/*  130 */     String fileName = "";
/*  131 */     String crc = "";
/*  132 */     byte[][] chunks = new byte[0][];
/*  133 */     boolean[] acknowledged = new boolean[0];
/*  134 */     long[] sentAt = new long[0];
/*  135 */     int acknowledgedCount = 0;
/*  136 */     int nextChunkToSend = 0;
/*      */   }
/*      */   
/*      */   private static class OutboundTransferState {
/*      */     SteamID memberID;
/*  141 */     List<HotJoinManager.OutboundFileChunks> files = new ArrayList<>();
/*  142 */     int currentFileIndex = 0;
/*  143 */     int currentChunkIndex = 0;
/*  144 */     int totalChunks = 0;
/*  145 */     int acknowledgedChunks = 0;
/*      */     boolean finished = false;
/*  147 */     long lastSentAt = 0L;
/*      */   }
/*      */   
/*      */   private static String normalize(String paramString) {
/*  151 */     return (paramString == null) ? "" : paramString;
/*      */   }
/*      */   
/*      */   private static void transition(HotJoinState paramHotJoinState, String paramString) {
/*  155 */     CFG.LOG("[HotJoin] " + state.name() + " -> " + paramHotJoinState.name() + " | " + paramString);
/*  156 */     state = paramHotJoinState;
/*  157 */     stateStartedAt = System.currentTimeMillis();
/*      */   }
/*      */   
/*      */   private static void touchHotJoinActivity() {
/*  161 */     stateStartedAt = System.currentTimeMillis();
/*      */   }
/*      */   
/*      */   public static HotJoinState getState() {
/*  165 */     return state;
/*      */   }
/*      */   
/*      */   public static boolean isInProgress() {
/*  169 */     return (state != HotJoinState.NONE && state != HotJoinState.CANCELLED && state != HotJoinState.COMPLETED && state != HotJoinState.FAILED);
/*      */   }
/*      */   
/*      */   public static boolean isHotJoinMessage(M_MessageType paramM_MessageType) {
/*  173 */     return HOT_JOIN_MESSAGES.contains(paramM_MessageType);
/*      */   }
/*      */   
/*      */   public static boolean shouldBlockIncomingMessage(M_MessageType paramM_MessageType, SteamID paramSteamID) {
/*  177 */     if (!isInProgress()) {
/*  178 */       return false;
/*      */     }
/*  180 */     if (ALLOWED_DURING_HOT_JOIN.contains(paramM_MessageType)) {
/*  181 */       return false;
/*      */     }
/*  183 */     return SteamMultiManager.isHost();
/*      */   }
/*      */   
/*      */   public static void update() {
/*  187 */     if (!isInProgress()) {
/*      */       return;
/*      */     }
/*  190 */     updateOutboundTransfers();
/*  191 */     long l = timeoutForState();
/*  192 */     if (l > 0L && stateStartedAt > 0L && System.currentTimeMillis() - stateStartedAt > l) {
/*  193 */       cancelHotJoin("Hot-Join timeout", true);
/*      */     }
/*      */   }
/*      */   
/*      */   private static void updateOutboundTransfers() {
/*  198 */     if (!SteamMultiManager.isHost() || outboundTransfers.isEmpty()) {
/*      */       return;
/*      */     }
/*  201 */     ArrayList<OutboundTransferState> arrayList = new ArrayList(outboundTransfers.values());
/*  202 */     for (byte b = 0; b < arrayList.size(); b++) {
/*  203 */       OutboundTransferState outboundTransferState = arrayList.get(b);
/*  204 */       if (outboundTransferState != null && !outboundTransferState.finished)
/*      */       {
/*      */         
/*  207 */         sendCurrentChunk(outboundTransferState, true); } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private static long timeoutForState() {
/*  212 */     if (state == HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD) {
/*  213 */       return 180000L;
/*      */     }
/*  215 */     if (state == HotJoinState.WAITING_COUNTRY_SELECTION) {
/*  216 */       return 90000L;
/*      */     }
/*  218 */     if (state == HotJoinState.WAITING_READY) {
/*  219 */       return 90000L;
/*      */     }
/*  221 */     if (state == HotJoinState.STARTING_FROM_SAVE) {
/*  222 */       return 180000L;
/*      */     }
/*  224 */     return 0L;
/*      */   }
/*      */   
/*      */   public static void handleLobbyMemberEntered(SteamID paramSteamID) {
/*  228 */     if (!SteamMultiManager.isHost()) {
/*      */       return;
/*      */     }
/*  231 */     if (paramSteamID == null || paramSteamID.equals(SteamMultiManager.playerID)) {
/*      */       return;
/*      */     }
/*  234 */     if (isInProgress()) {
/*  235 */       reject(paramSteamID, "Hot-Join/Sync islemi devam ediyor, lutfen biraz sonra tekrar dene.");
/*      */       return;
/*      */     } 
/*  238 */     if (!SteamMultiManager.lobbyData.gameStarted) {
/*      */       return;
/*      */     }
/*  241 */     beginHotJoin(paramSteamID);
/*      */   }
/*      */   
/*      */   public static void handleLobbyMemberLeft(SteamID paramSteamID) {
/*  245 */     if (!isInProgress() || paramSteamID == null) {
/*      */       return;
/*      */     }
/*  248 */     String str = paramSteamID.toString();
/*  249 */     if (activePlayerId.equals(str)) {
/*  250 */       cancelHotJoin("Hot-Join oyuncusu ayrildi.", true);
/*      */       return;
/*      */     } 
/*  253 */     lockedAssignments.remove(str);
/*  254 */     expectedDownloadPlayers.remove(str);
/*  255 */     downloadCompletedPlayers.remove(str);
/*  256 */     readyPlayers.remove(str);
/*      */   }
/*      */   
/*      */   public static boolean tryStartFromLobby() {
/*  260 */     if (!isInProgress()) {
/*  261 */       return false;
/*      */     }
/*  263 */     if (!SteamMultiManager.isHost()) {
/*  264 */       return true;
/*      */     }
/*  266 */     if (!canStartFromHotJoinLobby()) {
/*  267 */       addToastErrorSafe("Hot-Join icin tum istemciler hazir degil.", Images.x);
/*  268 */       return true;
/*      */     } 
/*  270 */     startFromSaveForAll();
/*  271 */     return true;
/*      */   }
/*      */   
/*      */   private static boolean canStartFromHotJoinLobby() {
/*  275 */     if (hostSnapshotSaveKey.length() == 0) {
/*  276 */       return false;
/*      */     }
/*  278 */     if (!allConnectedPlayersDownloadedSave()) {
/*  279 */       return false;
/*      */     }
/*  281 */     if (activeRecoveryOnlyFlow) {
/*  282 */       return true;
/*      */     }
/*  284 */     if (selectedCountryId <= 0) {
/*  285 */       return false;
/*      */     }
/*  287 */     if (!isCountryAllowed(selectedCountryId)) {
/*  288 */       return false;
/*      */     }
/*  290 */     return true;
/*      */   }
/*      */   
/*      */   private static boolean allConnectedPlayersDownloadedSave() {
/*  294 */     for (String str : expectedDownloadPlayers) {
/*  295 */       if (!downloadCompletedPlayers.contains(str)) {
/*  296 */         return false;
/*      */       }
/*      */     } 
/*  299 */     return true;
/*      */   }
/*      */   
/*      */   private static void beginHotJoin(SteamID paramSteamID) {
/*  303 */     if (!SteamMultiManager.isHost()) {
/*      */       return;
/*      */     }
/*  306 */     if (!allowHotJoin) {
/*  307 */       reject(paramSteamID, "Bu sunucuda Hot-Join kapali.");
/*      */       return;
/*      */     } 
/*  310 */     if (isInProgress()) {
/*  311 */       reject(paramSteamID, "Su anda baska bir oyuncu katiliyor, lutfen biraz sonra tekrar dene.");
/*      */       return;
/*      */     } 
/*  314 */     activeSteamID = paramSteamID;
/*  315 */     activePlayerId = paramSteamID.toString();
/*  316 */     activePlayerName = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID));
/*  317 */     activeSessionId = "HJ_" + System.currentTimeMillis();
/*  318 */     selectedCountryId = -1;
/*  319 */     ReconnectManager.Reservation reservation = ReconnectManager.getReservation(activePlayerId);
/*  320 */     activeReconnectFlow = (reservation != null && reservation.civID > 0);
/*  321 */     activeReconnectCountryId = activeReconnectFlow ? reservation.civID : -1;
/*  322 */     activeRecoveryOnlyFlow = false;
/*  323 */     transition(HotJoinState.HOT_JOIN_REQUESTED, (activeReconnectFlow ? "reconnect from " : "request from ") + (activeReconnectFlow ? "reconnect from " : "request from "));
/*  324 */     pauseSimulation();
/*  325 */     if (!createServerSnapshot()) {
/*  326 */       cancelHotJoin("Hot-Join save'i olusturulamadi.", true);
/*      */       return;
/*      */     } 
/*  329 */     prepareLockedAssignments();
/*  330 */     prepareLobbyReturnState();
/*  331 */     openLobbyForCurrentClient(activeReconnectFlow ? "Oyuncu yeniden baglaniyor, ulke secme lobisine donuluyor." : "Yeni oyuncu katiliyor, ulke secme lobisine donuluyor.");
/*  332 */     sendAccepted(paramSteamID);
/*  333 */     sendStartedToAll();
/*  334 */     sendCurrentAssignmentsToAll();
/*  335 */     transition(HotJoinState.SENDING_SAVE_TO_NEW_PLAYER, "sending save to clients");
/*  336 */     sendSaveToAllClients();
/*  337 */     transition(HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD, "waiting for save download");
/*      */   }
/*      */   
/*      */   public static boolean startDesyncRecovery(String paramString) {
/*  341 */     if (!SteamMultiManager.isHost() || isInProgress()) {
/*  342 */       return false;
/*      */     }
/*  344 */     if (SteamMultiManager.lobbyData == null || !SteamMultiManager.lobbyData.gameStarted) {
/*  345 */       return false;
/*      */     }
/*  347 */     activeSteamID = null;
/*  348 */     activePlayerId = "";
/*  349 */     activePlayerName = "Sync Recovery";
/*  350 */     activeSessionId = "DS_" + System.currentTimeMillis();
/*  351 */     selectedCountryId = -1;
/*  352 */     activeReconnectFlow = false;
/*  353 */     activeReconnectCountryId = -1;
/*  354 */     activeRecoveryOnlyFlow = true;
/*  355 */     transition(HotJoinState.HOT_JOIN_REQUESTED, "desync recovery: " + normalize(paramString));
/*  356 */     pauseSimulation();
/*  357 */     if (!createServerSnapshot()) {
/*  358 */       cancelHotJoin("Sync toparlama save'i olusturulamadi.", true);
/*  359 */       return true;
/*      */     } 
/*  361 */     prepareLockedAssignments();
/*  362 */     prepareLobbyReturnState();
/*  363 */     openLobbyForCurrentClient("Sync riski algilandi, host save'i ile toparlama baslatildi.");
/*  364 */     sendStartedToAll();
/*  365 */     sendCurrentAssignmentsToAll();
/*  366 */     transition(HotJoinState.SENDING_SAVE_TO_NEW_PLAYER, "sending recovery save to clients");
/*  367 */     sendSaveToAllClients();
/*  368 */     transition(HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD, "waiting for recovery save download");
/*  369 */     if (allConnectedPlayersDownloadedSave() && canStartFromHotJoinLobby()) {
/*  370 */       startFromSaveForAll();
/*      */     }
/*  372 */     return true;
/*      */   }
/*      */   
/*      */   private static void pauseSimulation() {
/*  376 */     transition(HotJoinState.PAUSING_GAME, "pause simulation");
/*      */     try {
/*  378 */       previousPlayState = Game.gameThread.play;
/*  379 */       Game.gameThread.play = false;
/*  380 */       pausedByHotJoin = true;
/*  381 */       M_GameState.updateGameState();
/*  382 */       CFG.LOG("[HotJoin] Oyun duraklatildi");
/*  383 */     } catch (Exception exception) {
/*  384 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void resumeSimulation() {
/*      */     try {
/*  390 */       if (pausedByHotJoin) {
/*  391 */         Game.gameThread.play = previousPlayState;
/*      */       }
/*  393 */       pausedByHotJoin = false;
/*  394 */       M_GameState.updateGameState();
/*  395 */       CFG.LOG("[HotJoin] Oyun devam ettirildi");
/*  396 */     } catch (Exception exception) {
/*  397 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static boolean createServerSnapshot() {
/*  402 */     transition(HotJoinState.SAVING_CURRENT_GAME, "save current game");
/*      */     try {
/*  404 */       hostSnapshotSaveKey = "hotjoin_session_" + System.currentTimeMillis();
/*  405 */       previousSaveKey = normalize(SaveGameManager.saveKey);
/*  406 */       previousLobbySaveKey = normalize(SteamMultiManager.lobbyData.saveKey);
/*  407 */       previousLobbyPassword = normalize(SteamMultiManager.lobbyData.password);
/*  408 */       SaveGameManager.saveKey = hostSnapshotSaveKey;
/*  409 */       Menu_LoadSavingGame.goToMenu = View.IN_GAME;
/*  410 */       Menu_LoadSavingGame menu_LoadSavingGame = new Menu_LoadSavingGame();
/*  411 */       while (menu_LoadSavingGame.iStepID <= menu_LoadSavingGame.iNumOfSteps) {
/*  412 */         menu_LoadSavingGame.loadAction();
/*      */       }
/*  414 */       CFG.LOG("[HotJoin] Save olusturma tamamlandi: " + hostSnapshotSaveKey);
/*  415 */       return snapshotFolderExists(hostSnapshotSaveKey);
/*  416 */     } catch (Exception exception) {
/*  417 */       CFG.exceptionStack(exception);
/*  418 */       return false;
/*      */     } finally {
/*      */       try {
/*  421 */         SaveGameManager.saveKey = (previousSaveKey.length() > 0) ? previousSaveKey : SaveGameManager.saveKey;
/*  422 */       } catch (Exception exception) {
/*  423 */         CFG.exceptionStack(exception);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private static boolean snapshotFolderExists(String paramString) {
/*  429 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/");
/*  430 */     return (fileHandle != null && fileHandle.exists());
/*      */   }
/*      */   
/*      */   private static void prepareLockedAssignments() {
/*  434 */     lockedAssignments.clear();
/*  435 */     lockedCountries.clear();
/*  436 */     expectedDownloadPlayers.clear();
/*  437 */     downloadCompletedPlayers.clear();
/*  438 */     readyPlayers.clear();
/*  439 */     playerDownloadProgress.clear();
/*  440 */     for (byte b1 = 0; b1 < M_Players.players.size(); b1++) {
/*  441 */       M_Players.PlayerCiv playerCiv = M_Players.players.get(b1);
/*  442 */       if (playerCiv != null && playerCiv.playerID != null)
/*      */       {
/*      */         
/*  445 */         if (!playerCiv.playerID.toString().equals(activePlayerId)) {
/*      */ 
/*      */           
/*  448 */           lockedAssignments.put(playerCiv.playerID.toString(), Integer.valueOf(playerCiv.civID));
/*  449 */           if (playerCiv.civID > 0)
/*  450 */             lockedCountries.add(Integer.valueOf(playerCiv.civID)); 
/*      */         }  } 
/*      */     } 
/*  453 */     readyPlayers.add(SteamMultiManager.playerID.toString());
/*  454 */     playerDownloadProgress.put(SteamMultiManager.playerID.toString(), Integer.valueOf(100));
/*  455 */     List<SteamID> list = getLobbyMembers();
/*  456 */     for (byte b2 = 0; b2 < list.size(); b2++) {
/*  457 */       SteamID steamID = list.get(b2);
/*  458 */       if (steamID != null && !steamID.equals(SteamMultiManager.playerID)) {
/*  459 */         expectedDownloadPlayers.add(steamID.toString());
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void prepareLobbyReturnState() {
/*  465 */     transition(HotJoinState.RETURNING_PLAYERS_TO_LOBBY, "return players to lobby");
/*      */     try {
/*  467 */       SteamMultiManager.lobbyData.gameStarted = false;
/*  468 */       SteamMultiManager.lobbyData.saveKey = hostSnapshotSaveKey;
/*  469 */       SteamMultiManager.lobbyData.password = "";
/*  470 */       if (SteamMultiManager.steamMatchmaking != null && SteamMultiManager.lobbyData.lobbyID != null) {
/*  471 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "game_started", "0");
/*  472 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "save_key", hostSnapshotSaveKey);
/*  473 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "password", "");
/*      */       } 
/*  475 */       CFG.LOG("[HotJoin] Oyuncular lobiye donduruluyor");
/*  476 */     } catch (Exception exception) {
/*  477 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendAccepted(SteamID paramSteamID) {
/*      */     try {
/*  483 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*  484 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_ACCEPTED.ordinal());
/*  485 */       M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/*  486 */       M_Helper.writeStringToBuffer(byteBuffer, activePlayerName);
/*  487 */       M_Helper.writeStringToBuffer(byteBuffer, hostSnapshotSaveKey);
/*  488 */       byteBuffer.putLong(180000L);
/*  489 */       M_Helper.putBoolean(byteBuffer, activeReconnectFlow);
/*  490 */       byteBuffer.flip();
/*  491 */       sendToPlayer(paramSteamID, byteBuffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
/*  492 */     } catch (Exception exception) {
/*  493 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendStartedToAll() {
/*      */     try {
/*  499 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*  500 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_STARTED.ordinal());
/*  501 */       M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/*  502 */       M_Helper.writeStringToBuffer(byteBuffer, activePlayerName);
/*  503 */       M_Helper.writeStringToBuffer(byteBuffer, hostSnapshotSaveKey);
/*  504 */       M_Helper.putBoolean(byteBuffer, activeReconnectFlow);
/*  505 */       M_Helper.putBoolean(byteBuffer, activeRecoveryOnlyFlow);
/*  506 */       byteBuffer.flip();
/*  507 */       SteamMultiManager.sendDataToPlayers(byteBuffer);
/*  508 */       String str = activeRecoveryOnlyFlow ? "Sync toparlama baslatildi" : ((activeReconnectFlow ? "Oyuncu yeniden baglaniyor: " : "Yeni oyuncu katiliyor: ") + (activeReconnectFlow ? "Oyuncu yeniden baglaniyor: " : "Yeni oyuncu katiliyor: "));
/*  509 */       addToastGoldSafe(str, Images.v, 5000);
/*  510 */     } catch (Exception exception) {
/*  511 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendCurrentAssignmentsToAll() {
/*      */     try {
/*  517 */       M_Players.updateCivToAll();
/*  518 */     } catch (Exception exception) {
/*  519 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendSaveToAllClients() {
/*  524 */     outboundTransfers.clear();
/*  525 */     List<SteamID> list = getLobbyMembers();
/*  526 */     for (byte b = 0; b < list.size(); b++) {
/*  527 */       SteamID steamID = list.get(b);
/*  528 */       if (steamID != null && !steamID.equals(SteamMultiManager.playerID))
/*      */       {
/*      */         
/*  531 */         sendSaveToPlayer(steamID); } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendSaveToPlayer(SteamID paramSteamID) {
/*  536 */     String str = "saves/" + Game.map.getFile_ActiveMap_Path() + hostSnapshotSaveKey + "/";
/*  537 */     FileHandle fileHandle = FileManager.getSaveType(str);
/*  538 */     if (fileHandle == null || !fileHandle.exists()) {
/*  539 */       throw new IllegalStateException("HotJoin save folder missing: " + str);
/*      */     }
/*  541 */     FileHandle[] arrayOfFileHandle = fileHandle.list();
/*  542 */     if (arrayOfFileHandle == null) {
/*  543 */       throw new IllegalStateException("HotJoin save files missing: " + str);
/*      */     }
/*  545 */     OutboundTransferState outboundTransferState = new OutboundTransferState();
/*  546 */     outboundTransferState.memberID = paramSteamID;
/*  547 */     boolean bool = true;
/*  548 */     int i = 0;
/*  549 */     byte[] arrayOfByte = buildSnapshotBundle(arrayOfFileHandle);
/*  550 */     OutboundFileChunks outboundFileChunks = new OutboundFileChunks();
/*  551 */     outboundFileChunks.fileName = "__hotjoin_bundle.zip";
/*  552 */     outboundFileChunks.crc = crc(arrayOfByte);
/*  553 */     outboundFileChunks.chunks = split(arrayOfByte);
/*  554 */     outboundFileChunks.acknowledged = new boolean[outboundFileChunks.chunks.length];
/*  555 */     outboundFileChunks.sentAt = new long[outboundFileChunks.chunks.length];
/*  556 */     outboundTransferState.files.add(outboundFileChunks);
/*  557 */     i += outboundFileChunks.chunks.length;
/*  558 */     outboundTransferState.totalChunks = i;
/*  559 */     outboundTransfers.put(paramSteamID.toString(), outboundTransferState);
/*  560 */     sendSnapshotBegin(paramSteamID, bool, i);
/*  561 */     sendCurrentChunk(outboundTransferState, false);
/*      */   }
/*      */   
/*      */   private static byte[] buildSnapshotBundle(FileHandle[] paramArrayOfFileHandle) {
/*      */     try {
/*  566 */       ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/*  567 */       ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
/*  568 */       for (byte b = 0; b < paramArrayOfFileHandle.length; b++) {
/*  569 */         FileHandle fileHandle = paramArrayOfFileHandle[b];
/*  570 */         if (fileHandle != null && !fileHandle.isDirectory()) {
/*      */ 
/*      */           
/*  573 */           String str = fileHandle.name();
/*  574 */           if (!isSafeSnapshotEntryName(str)) {
/*  575 */             throw new IllegalStateException("Unsafe snapshot file name: " + str);
/*      */           }
/*  577 */           ZipEntry zipEntry = new ZipEntry(str);
/*  578 */           zipOutputStream.putNextEntry(zipEntry);
/*  579 */           zipOutputStream.write(fileHandle.readBytes());
/*  580 */           zipOutputStream.closeEntry();
/*      */         } 
/*  582 */       }  zipOutputStream.finish();
/*  583 */       zipOutputStream.close();
/*  584 */       byte[] arrayOfByte = byteArrayOutputStream.toByteArray();
/*  585 */       byteArrayOutputStream.close();
/*  586 */       CFG.LOG("[HotJoin] Snapshot bundle hazirlandi: " + arrayOfByte.length + " bytes");
/*  587 */       return arrayOfByte;
/*  588 */     } catch (Exception exception) {
/*  589 */       CFG.exceptionStack(exception);
/*  590 */       throw new IllegalStateException("Failed to build snapshot bundle", exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendSnapshotBegin(SteamID paramSteamID, int paramInt1, int paramInt2) {
/*  595 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*  596 */     byteBuffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_BEGIN.ordinal());
/*  597 */     M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/*  598 */     M_Helper.writeStringToBuffer(byteBuffer, hostSnapshotSaveKey);
/*  599 */     byteBuffer.putInt(paramInt1);
/*  600 */     byteBuffer.putInt(paramInt2);
/*  601 */     byteBuffer.flip();
/*  602 */     sendToPlayer(paramSteamID, byteBuffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
/*  603 */     CFG.LOG("[HotJoin] Save gonderimi basladi -> " + paramSteamID.toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void sendSnapshotChunk(SteamID paramSteamID, String paramString1, String paramString2, int paramInt1, int paramInt2, byte[] paramArrayOfbyte) {
/*  613 */     int i = 4 + M_Helper.calculateStringSize(activeSessionId) + M_Helper.calculateStringSize(hostSnapshotSaveKey) + M_Helper.calculateStringSize(paramString1) + M_Helper.calculateStringSize(paramString2) + 12 + ((paramArrayOfbyte == null) ? 0 : paramArrayOfbyte.length) + 64;
/*      */     
/*  615 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(Math.max(M_ReadPacket.BUFFER_SIZE_MEDIUM, i));
/*  616 */     byteBuffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_CHUNK.ordinal());
/*  617 */     M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/*  618 */     M_Helper.writeStringToBuffer(byteBuffer, hostSnapshotSaveKey);
/*  619 */     M_Helper.writeStringToBuffer(byteBuffer, paramString1);
/*  620 */     M_Helper.writeStringToBuffer(byteBuffer, paramString2);
/*  621 */     byteBuffer.putInt(paramInt1);
/*  622 */     byteBuffer.putInt(paramInt2);
/*  623 */     writeByteArray(byteBuffer, paramArrayOfbyte);
/*  624 */     byteBuffer.flip();
/*  625 */     sendToPlayer(paramSteamID, byteBuffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
/*      */   }
/*      */   
/*      */   private static void sendCurrentChunk(OutboundTransferState paramOutboundTransferState, boolean paramBoolean) {
/*  629 */     if (paramOutboundTransferState == null || paramOutboundTransferState.finished) {
/*      */       return;
/*      */     }
/*  632 */     advanceCompletedFiles(paramOutboundTransferState);
/*  633 */     if (paramOutboundTransferState.currentFileIndex >= paramOutboundTransferState.files.size()) {
/*  634 */       completeTransfer(paramOutboundTransferState);
/*      */       return;
/*      */     } 
/*  637 */     OutboundFileChunks outboundFileChunks = paramOutboundTransferState.files.get(paramOutboundTransferState.currentFileIndex);
/*  638 */     if (outboundFileChunks == null || outboundFileChunks.chunks.length <= 0) {
/*  639 */       paramOutboundTransferState.currentFileIndex++;
/*  640 */       paramOutboundTransferState.currentChunkIndex = 0;
/*  641 */       sendCurrentChunk(paramOutboundTransferState, paramBoolean);
/*      */       return;
/*      */     } 
/*  644 */     long l = System.currentTimeMillis();
/*  645 */     byte b = 0;
/*  646 */     boolean bool = false; int i;
/*  647 */     for (i = 0; i < outboundFileChunks.chunks.length; i++) {
/*  648 */       if (!outboundFileChunks.acknowledged[i])
/*      */       {
/*      */         
/*  651 */         if (outboundFileChunks.sentAt[i] > 0L) {
/*  652 */           b++;
/*  653 */           if (paramBoolean && l - outboundFileChunks.sentAt[i] >= 2500L) {
/*  654 */             sendChunkByIndex(paramOutboundTransferState, outboundFileChunks, i, true);
/*  655 */             bool = true;
/*      */           } 
/*      */         }  } 
/*      */     } 
/*  659 */     while (b < 8 && outboundFileChunks.nextChunkToSend < outboundFileChunks.chunks.length) {
/*  660 */       i = outboundFileChunks.nextChunkToSend;
/*  661 */       outboundFileChunks.nextChunkToSend++;
/*  662 */       if (outboundFileChunks.acknowledged[i]) {
/*      */         continue;
/*      */       }
/*  665 */       sendChunkByIndex(paramOutboundTransferState, outboundFileChunks, i, false);
/*  666 */       bool = true;
/*  667 */       b++;
/*      */     } 
/*  669 */     if (!bool && b <= 0 && outboundFileChunks.nextChunkToSend >= outboundFileChunks.chunks.length) {
/*  670 */       paramOutboundTransferState.lastSentAt = 0L;
/*      */     }
/*      */   }
/*      */   
/*      */   private static void sendChunkByIndex(OutboundTransferState paramOutboundTransferState, OutboundFileChunks paramOutboundFileChunks, int paramInt, boolean paramBoolean) {
/*  675 */     if (paramOutboundTransferState == null || paramOutboundFileChunks == null || paramInt < 0 || paramInt >= paramOutboundFileChunks.chunks.length) {
/*      */       return;
/*      */     }
/*  678 */     sendSnapshotChunk(paramOutboundTransferState.memberID, paramOutboundFileChunks.fileName, paramOutboundFileChunks.crc, paramInt, paramOutboundFileChunks.chunks.length, paramOutboundFileChunks.chunks[paramInt]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  686 */     long l = System.currentTimeMillis();
/*  687 */     paramOutboundFileChunks.sentAt[paramInt] = l;
/*  688 */     paramOutboundTransferState.currentChunkIndex = paramInt;
/*  689 */     paramOutboundTransferState.lastSentAt = l;
/*  690 */     if (paramBoolean) {
/*  691 */       CFG.LOG("[HotJoin] Chunk yeniden gonderildi -> " + paramOutboundTransferState.memberID.toString() + " file=" + paramOutboundFileChunks.fileName + " chunk=" + paramInt);
/*      */     }
/*      */   }
/*      */   
/*      */   private static void advanceCompletedFiles(OutboundTransferState paramOutboundTransferState) {
/*  696 */     while (paramOutboundTransferState != null && paramOutboundTransferState.currentFileIndex < paramOutboundTransferState.files.size()) {
/*  697 */       OutboundFileChunks outboundFileChunks = paramOutboundTransferState.files.get(paramOutboundTransferState.currentFileIndex);
/*  698 */       if (outboundFileChunks == null || outboundFileChunks.acknowledgedCount >= outboundFileChunks.chunks.length) {
/*  699 */         paramOutboundTransferState.currentFileIndex++;
/*  700 */         paramOutboundTransferState.currentChunkIndex = 0;
/*      */         continue;
/*      */       } 
/*      */       return;
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void completeTransfer(OutboundTransferState paramOutboundTransferState) {
/*  708 */     if (paramOutboundTransferState == null || paramOutboundTransferState.finished) {
/*      */       return;
/*      */     }
/*  711 */     paramOutboundTransferState.finished = true;
/*  712 */     paramOutboundTransferState.lastSentAt = 0L;
/*  713 */     outboundTransfers.remove(paramOutboundTransferState.memberID.toString());
/*  714 */     sendSnapshotEnd(paramOutboundTransferState.memberID);
/*      */   }
/*      */   
/*      */   private static void sendSnapshotEnd(SteamID paramSteamID) {
/*  718 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*  719 */     byteBuffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_END.ordinal());
/*  720 */     M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/*  721 */     M_Helper.writeStringToBuffer(byteBuffer, hostSnapshotSaveKey);
/*  722 */     byteBuffer.flip();
/*  723 */     sendToPlayer(paramSteamID, byteBuffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
/*      */   }
/*      */   
/*      */   public static void readAccepted(ByteBuffer paramByteBuffer) {
/*  727 */     clientSessionId = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  728 */     activePlayerName = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  729 */     clientSnapshotSaveKey = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  730 */     paramByteBuffer.getLong();
/*  731 */     clientReconnectFlow = (paramByteBuffer.hasRemaining() && M_Helper.readBoolean(paramByteBuffer));
/*  732 */     clientIsJoiningPlayer = true;
/*  733 */     clientDownloadComplete = false;
/*  734 */     clientExpectedSnapshotFiles = 0;
/*  735 */     clientCompletedSnapshotFiles = 0;
/*  736 */     clientExpectedSnapshotChunks = 0;
/*  737 */     clientCompletedSnapshotChunks = 0;
/*  738 */     clientLastProgressPercent = -1;
/*  739 */     clientAssemblies.clear();
/*  740 */     clientCompletedSnapshotFileNames.clear();
/*  741 */     clientAvailableCountries.clear();
/*  742 */     clientSnapshotEndReceived = false;
/*  743 */     clientStatusText = clientReconnectFlow ? "Sunucu save dosyasi indiriliyor, eski ulkene donuluyor..." : "Sunucu save dosyasi indiriliyor...";
/*  744 */     CFG.LOG("[HotJoin] " + (clientReconnectFlow ? "Reconnect oyuncusu" : "Yeni oyuncu") + " kabul edildi: " + activePlayerName);
/*  745 */     addToastGoldSafe(clientStatusText, Images.v, 5000);
/*      */   }
/*      */   
/*      */   public static void readRejected(ByteBuffer paramByteBuffer) {
/*  749 */     String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  750 */     addToastErrorSafe(str, Images.x);
/*  751 */     if (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null) {
/*      */       try {
/*  753 */         SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
/*  754 */       } catch (Exception exception) {
/*  755 */         CFG.exceptionStack(exception);
/*      */       } 
/*      */     }
/*  758 */     setViewSafe(View.MULTIPLAYER);
/*      */   }
/*      */   
/*      */   public static void readStarted(ByteBuffer paramByteBuffer) {
/*  762 */     clientSessionId = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  763 */     String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  764 */     clientSnapshotSaveKey = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  765 */     boolean bool1 = (paramByteBuffer.hasRemaining() && M_Helper.readBoolean(paramByteBuffer)) ? true : false;
/*  766 */     boolean bool2 = (paramByteBuffer.hasRemaining() && M_Helper.readBoolean(paramByteBuffer)) ? true : false;
/*  767 */     clientReconnectFlow = bool1;
/*  768 */     clientRecoveryOnlyFlow = bool2;
/*  769 */     clientStatusText = bool2 ? "Sync toparlama baslatildi, host save'i indiriliyor." : (bool1 ? "Oyuncu yeniden baglaniyor, ulke secme lobisine donuluyor." : "Yeni oyuncu katiliyor, ulke secme lobisine donuluyor.");
/*  770 */     addToastGoldSafe(bool2 ? "Sync toparlama baslatildi" : ((bool1 ? "Oyuncu yeniden baglaniyor: " : "Yeni oyuncu katiliyor: ") + (bool1 ? "Oyuncu yeniden baglaniyor: " : "Yeni oyuncu katiliyor: ")), Images.v, 5000);
/*  771 */     if (!clientIsJoiningPlayer) {
/*  772 */       openLobbyForCurrentClient(clientStatusText);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void readSnapshotBegin(ByteBuffer paramByteBuffer) {
/*  777 */     clientSessionId = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  778 */     clientSnapshotSaveKey = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  779 */     clientExpectedSnapshotFiles = Math.max(0, paramByteBuffer.getInt());
/*  780 */     clientExpectedSnapshotChunks = Math.max(0, paramByteBuffer.getInt());
/*  781 */     clientCompletedSnapshotFiles = 0;
/*  782 */     clientCompletedSnapshotChunks = 0;
/*  783 */     clientDownloadComplete = false;
/*  784 */     clientSnapshotEndReceived = false;
/*  785 */     clientAssemblies.clear();
/*  786 */     clientCompletedSnapshotFileNames.clear();
/*  787 */     clientAvailableCountries.clear();
/*  788 */     clientLastProgressPercent = -1;
/*  789 */     clearClientSnapshotFolder();
/*  790 */     clientStatusText = "Save dosyasi indiriliyor...";
/*  791 */     CFG.LOG("[HotJoin] Save indirme basladi: " + clientSnapshotSaveKey);
/*  792 */     updateClientDownloadProgress(true);
/*      */   }
/*      */   
/*      */   public static void readSnapshotChunk(ByteBuffer paramByteBuffer) {
/*  796 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  797 */     String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  798 */     String str3 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  799 */     String str4 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  800 */     int i = paramByteBuffer.getInt();
/*  801 */     int j = paramByteBuffer.getInt();
/*  802 */     byte[] arrayOfByte = readByteArray(paramByteBuffer);
/*  803 */     if (!str1.equals(clientSessionId) || !str2.equals(clientSnapshotSaveKey)) {
/*      */       return;
/*      */     }
/*      */     try {
/*  807 */       if (clientCompletedSnapshotFileNames.contains(str3)) {
/*  808 */         sendSnapshotAck(str3, i);
/*      */         return;
/*      */       } 
/*  811 */       if (j <= 0 || i < 0 || i >= j) {
/*  812 */         throw new IllegalStateException("Invalid chunk index for " + str3 + ": " + i + "/" + j);
/*      */       }
/*  814 */       SnapshotAssembly snapshotAssembly = clientAssemblies.get(str3);
/*  815 */       if (snapshotAssembly == null) {
/*  816 */         snapshotAssembly = new SnapshotAssembly();
/*  817 */         snapshotAssembly.fileName = str3;
/*  818 */         snapshotAssembly.crc = str4;
/*  819 */         snapshotAssembly.totalChunks = j;
/*  820 */         snapshotAssembly.chunks = new byte[j][];
/*  821 */         snapshotAssembly.received = new boolean[j];
/*  822 */         clientAssemblies.put(str3, snapshotAssembly);
/*      */       } 
/*  824 */       if (snapshotAssembly.totalChunks != j || !snapshotAssembly.crc.equals(str4)) {
/*  825 */         throw new IllegalStateException("Chunk metadata mismatch for " + str3);
/*      */       }
/*  827 */       if (snapshotAssembly.received[i]) {
/*  828 */         sendSnapshotAck(str3, i);
/*      */         return;
/*      */       } 
/*  831 */       snapshotAssembly.chunks[i] = arrayOfByte;
/*  832 */       snapshotAssembly.received[i] = true;
/*  833 */       snapshotAssembly.receivedChunks++;
/*  834 */       snapshotAssembly.nextChunk = Math.max(snapshotAssembly.nextChunk, i + 1);
/*  835 */       clientCompletedSnapshotChunks++;
/*  836 */       updateClientDownloadProgress(false);
/*  837 */       if (snapshotAssembly.receivedChunks >= snapshotAssembly.totalChunks) {
/*  838 */         byte[] arrayOfByte1 = joinRawChunks(snapshotAssembly);
/*  839 */         if (!snapshotAssembly.crc.equals(crc(arrayOfByte1))) {
/*  840 */           byte[] arrayOfByte2 = tryJoinLegacyBase64Chunks(snapshotAssembly);
/*  841 */           if (arrayOfByte2 == null || !snapshotAssembly.crc.equals(crc(arrayOfByte2))) {
/*  842 */             throw new IllegalStateException("Checksum mismatch for " + str3);
/*      */           }
/*  844 */           arrayOfByte1 = arrayOfByte2;
/*  845 */           CFG.LOG("[HotJoin] Legacy base64 chunk fallback kullanildi -> " + str3);
/*      */         } 
/*  847 */         writeClientSnapshotFile(str3, arrayOfByte1);
/*  848 */         clientCompletedSnapshotFiles++;
/*  849 */         clientCompletedSnapshotFileNames.add(str3);
/*  850 */         clientAssemblies.remove(str3);
/*  851 */         sendSnapshotAck(str3, i);
/*  852 */         tryFinishClientDownload();
/*      */       } else {
/*  854 */         sendSnapshotAck(str3, i);
/*      */       } 
/*  856 */     } catch (Exception exception) {
/*  857 */       CFG.exceptionStack(exception);
/*  858 */       requestCancel();
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void writeByteArray(ByteBuffer paramByteBuffer, byte[] paramArrayOfbyte) {
/*  863 */     if (paramArrayOfbyte == null) {
/*  864 */       paramByteBuffer.putInt(0);
/*      */       return;
/*      */     } 
/*  867 */     paramByteBuffer.putInt(paramArrayOfbyte.length);
/*  868 */     paramByteBuffer.put(paramArrayOfbyte);
/*      */   }
/*      */   
/*      */   private static byte[] readByteArray(ByteBuffer paramByteBuffer) {
/*  872 */     int i = paramByteBuffer.getInt();
/*  873 */     if (i < 0 || i > paramByteBuffer.remaining()) {
/*  874 */       throw new IllegalStateException("Invalid hotjoin chunk payload length: " + i + ", remaining=" + paramByteBuffer.remaining());
/*      */     }
/*  876 */     byte[] arrayOfByte = new byte[i];
/*  877 */     paramByteBuffer.get(arrayOfByte);
/*  878 */     return arrayOfByte;
/*      */   }
/*      */   
/*      */   private static byte[] joinRawChunks(SnapshotAssembly paramSnapshotAssembly) {
/*      */     try {
/*  883 */       ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/*  884 */       for (byte b = 0; b < paramSnapshotAssembly.chunks.length; b++) {
/*  885 */         if (!paramSnapshotAssembly.received[b] || paramSnapshotAssembly.chunks[b] == null) {
/*  886 */           throw new IllegalStateException("Missing chunk for " + paramSnapshotAssembly.fileName + ": " + b);
/*      */         }
/*  888 */         byteArrayOutputStream.write(paramSnapshotAssembly.chunks[b]);
/*      */       } 
/*  890 */       byte[] arrayOfByte = byteArrayOutputStream.toByteArray();
/*  891 */       byteArrayOutputStream.close();
/*  892 */       return arrayOfByte;
/*  893 */     } catch (Exception exception) {
/*  894 */       CFG.exceptionStack(exception);
/*  895 */       throw new IllegalStateException("Failed to join chunks for " + paramSnapshotAssembly.fileName, exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static byte[] tryJoinLegacyBase64Chunks(SnapshotAssembly paramSnapshotAssembly) {
/*      */     try {
/*  901 */       ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/*  902 */       for (byte b = 0; b < paramSnapshotAssembly.chunks.length; b++) {
/*  903 */         if (!paramSnapshotAssembly.received[b] || paramSnapshotAssembly.chunks[b] == null) {
/*  904 */           return null;
/*      */         }
/*  906 */         byteArrayOutputStream.write(Base64.getDecoder().decode(paramSnapshotAssembly.chunks[b]));
/*      */       } 
/*  908 */       byte[] arrayOfByte = byteArrayOutputStream.toByteArray();
/*  909 */       byteArrayOutputStream.close();
/*  910 */       return arrayOfByte;
/*  911 */     } catch (Exception exception) {
/*  912 */       CFG.LOG("[HotJoin] Legacy base64 fallback basarisiz: " + exception.getMessage());
/*  913 */       return null;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void readSnapshotEnd(ByteBuffer paramByteBuffer) {
/*  918 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  919 */     String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  920 */     if (!str1.equals(clientSessionId) || !str2.equals(clientSnapshotSaveKey)) {
/*      */       return;
/*      */     }
/*  923 */     clientSnapshotEndReceived = true;
/*  924 */     CFG.LOG("[HotJoin] Save bitis paketi alindi, kalan dosyalar bekleniyor: " + clientExpectedSnapshotFiles - clientCompletedSnapshotFiles);
/*  925 */     tryFinishClientDownload();
/*      */   }
/*      */   
/*      */   private static void updateClientDownloadProgress(boolean paramBoolean) {
/*  929 */     if (clientExpectedSnapshotChunks <= 0) {
/*      */       return;
/*      */     }
/*  932 */     int i = Math.min(100, (int)(clientCompletedSnapshotChunks * 100L / Math.max(1, clientExpectedSnapshotChunks)));
/*  933 */     clientStatusText = "Save indiriliyor... %" + i;
/*  934 */     if (paramBoolean || i >= clientLastProgressPercent + 10 || i == 100) {
/*  935 */       clientLastProgressPercent = i;
/*  936 */       addToastGoldSafe(clientStatusText, Images.v, 2500);
/*  937 */       CFG.LOG("[HotJoin] Save indirme ilerleme: %" + i + " (" + clientCompletedSnapshotChunks + "/" + clientExpectedSnapshotChunks + " chunk)");
/*  938 */       sendDownloadProgress(i);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendDownloadProgress(int paramInt) {
/*  943 */     if (clientSessionId.length() == 0) {
/*      */       return;
/*      */     }
/*      */     try {
/*  947 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*  948 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_PROGRESS.ordinal());
/*  949 */       M_Helper.writeStringToBuffer(byteBuffer, clientSessionId);
/*  950 */       byteBuffer.putInt(paramInt);
/*  951 */       byteBuffer.flip();
/*  952 */       SteamMultiManager.sendDataToHost(byteBuffer);
/*  953 */     } catch (Exception exception) {
/*  954 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendSnapshotAck(String paramString, int paramInt) {
/*  959 */     if (clientSessionId.length() == 0) {
/*      */       return;
/*      */     }
/*      */     try {
/*  963 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*  964 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_ACK.ordinal());
/*  965 */       M_Helper.writeStringToBuffer(byteBuffer, clientSessionId);
/*  966 */       M_Helper.writeStringToBuffer(byteBuffer, paramString);
/*  967 */       byteBuffer.putInt(paramInt);
/*  968 */       byteBuffer.flip();
/*  969 */       SteamMultiManager.sendDataToHost(byteBuffer);
/*  970 */     } catch (Exception exception) {
/*  971 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void tryFinishClientDownload() {
/*  976 */     if (clientDownloadComplete || !clientSnapshotEndReceived) {
/*      */       return;
/*      */     }
/*  979 */     if (!clientAssemblies.isEmpty()) {
/*      */       return;
/*      */     }
/*  982 */     if (clientCompletedSnapshotFiles < clientExpectedSnapshotFiles) {
/*      */       return;
/*      */     }
/*  985 */     clientDownloadComplete = true;
/*  986 */     clientStatusText = clientRecoveryOnlyFlow ? "Save indirildi, host yeniden baslatiyor." : "Save indirildi.";
/*  987 */     clientLastProgressPercent = 100;
/*  988 */     CFG.LOG("[HotJoin] Save gonderimi tamamlandi");
/*  989 */     sendSnapshotReady();
/*  990 */     if (clientIsJoiningPlayer) {
/*  991 */       openLobbyForCurrentClient(clientReconnectFlow ? "Save indirildi, eski ulkene yeniden baglaniliyor." : "Save indirildi, bos bir ulke sec.");
/*      */     }
/*      */   }
/*      */   
/*      */   public static void readSnapshotReady(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/*  996 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  997 */     String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  998 */     String str3 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/*  999 */     if (!SteamMultiManager.isHost() || paramSteamID == null) {
/*      */       return;
/*      */     }
/* 1002 */     if (!str1.equals(activeSessionId) || !str2.equals(hostSnapshotSaveKey)) {
/*      */       return;
/*      */     }
/* 1005 */     touchHotJoinActivity();
/* 1006 */     CFG.LOG("[HotJoin] Save hash dogrulandi -> " + paramSteamID.toString() + " | " + str3);
/* 1007 */     downloadCompletedPlayers.add(paramSteamID.toString());
/* 1008 */     playerDownloadProgress.put(paramSteamID.toString(), Integer.valueOf(100));
/* 1009 */     if (!paramSteamID.toString().equals(activePlayerId)) {
/* 1010 */       readyPlayers.add(paramSteamID.toString());
/*      */     }
/* 1012 */     if (paramSteamID.toString().equals(activePlayerId)) {
/* 1013 */       if (activeReconnectFlow) {
/* 1014 */         completeReconnectDownload(paramSteamID);
/*      */       } else {
/* 1016 */         transition(HotJoinState.WAITING_COUNTRY_SELECTION, "new player downloaded save");
/* 1017 */         sendAvailableCountries(paramSteamID);
/*      */       } 
/* 1019 */     } else if (state == HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD && allConnectedPlayersDownloadedSave()) {
/* 1020 */       transition(activeRecoveryOnlyFlow ? HotJoinState.WAITING_READY : HotJoinState.WAITING_COUNTRY_SELECTION, activeRecoveryOnlyFlow ? "all players downloaded recovery save" : "all existing players downloaded save");
/* 1021 */       if (activeRecoveryOnlyFlow && canStartFromHotJoinLobby()) {
/* 1022 */         startFromSaveForAll();
/*      */       }
/*      */     } 
/* 1025 */     if (state == HotJoinState.WAITING_READY && (activeRecoveryOnlyFlow || selectedCountryId > 0) && allConnectedPlayersDownloadedSave() && canStartFromHotJoinLobby()) {
/* 1026 */       startFromSaveForAll();
/*      */     }
/*      */   }
/*      */   
/*      */   private static void completeReconnectDownload(SteamID paramSteamID) {
/* 1031 */     if (activeReconnectCountryId <= 0 || !isCountryAllowed(activeReconnectCountryId)) {
/* 1032 */       cancelHotJoin("Reconnect ulkesi artik uygun degil.", true);
/*      */       return;
/*      */     } 
/* 1035 */     selectedCountryId = activeReconnectCountryId;
/* 1036 */     upsertPlayerAssignment(paramSteamID, activeReconnectCountryId);
/* 1037 */     readyPlayers.add(activePlayerId);
/* 1038 */     transition(HotJoinState.WAITING_READY, "reconnect player restored country");
/* 1039 */     CFG.LOG("[Reconnect] Oyuncu eski ulkesine baglandi -> " + activePlayerName + " civ=" + activeReconnectCountryId);
/* 1040 */     M_Players.updateCivToAll();
/* 1041 */     sendCountrySelectionResult(paramSteamID, true, "Reconnect tamamlandi: " + Game.getCiv(activeReconnectCountryId).getCivName());
/* 1042 */     if (allConnectedPlayersDownloadedSave() && canStartFromHotJoinLobby()) {
/* 1043 */       startFromSaveForAll();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void readProgress(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/* 1048 */     String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1049 */     int i = Math.max(0, Math.min(100, paramByteBuffer.getInt()));
/* 1050 */     if (!SteamMultiManager.isHost() || paramSteamID == null || !str.equals(activeSessionId)) {
/*      */       return;
/*      */     }
/* 1053 */     touchHotJoinActivity();
/* 1054 */     playerDownloadProgress.put(paramSteamID.toString(), Integer.valueOf(i));
/* 1055 */     CFG.LOG("[HotJoin] Oyuncu indirme durumu -> " + paramSteamID.toString() + ": %" + i);
/*      */     try {
/* 1057 */       runOnRenderThread(new Runnable() {
/*      */             public void run() {
/* 1059 */               if (Game.menuManager.getInMultiLobby()) {
/* 1060 */                 Game.menuManager.rebuildMultiLobby();
/*      */               }
/*      */             }
/*      */           });
/* 1064 */     } catch (Exception exception) {
/* 1065 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void readSnapshotAck(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/* 1070 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1071 */     String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1072 */     int i = paramByteBuffer.getInt();
/* 1073 */     if (!SteamMultiManager.isHost() || paramSteamID == null || !str1.equals(activeSessionId)) {
/*      */       return;
/*      */     }
/* 1076 */     OutboundTransferState outboundTransferState = outboundTransfers.get(paramSteamID.toString());
/* 1077 */     if (outboundTransferState == null || outboundTransferState.finished) {
/*      */       return;
/*      */     }
/* 1080 */     OutboundFileChunks outboundFileChunks = findOutboundFile(outboundTransferState, str2);
/* 1081 */     if (outboundFileChunks == null || i < 0 || i >= outboundFileChunks.chunks.length) {
/*      */       return;
/*      */     }
/* 1084 */     touchHotJoinActivity();
/* 1085 */     if (outboundFileChunks.acknowledged[i]) {
/* 1086 */       sendCurrentChunk(outboundTransferState, false);
/*      */       return;
/*      */     } 
/* 1089 */     if (outboundFileChunks.sentAt[i] <= 0L) {
/* 1090 */       CFG.LOG("[HotJoin] Gonderilmemis chunk ACK reddedildi -> " + paramSteamID.toString() + " file=" + str2 + " chunk=" + i);
/*      */       return;
/*      */     } 
/* 1093 */     outboundFileChunks.acknowledged[i] = true;
/* 1094 */     outboundFileChunks.sentAt[i] = 0L;
/* 1095 */     outboundFileChunks.acknowledgedCount++;
/* 1096 */     outboundTransferState.acknowledgedChunks++;
/* 1097 */     advanceCompletedFiles(outboundTransferState);
/* 1098 */     sendCurrentChunk(outboundTransferState, false);
/*      */   }
/*      */   
/*      */   private static OutboundFileChunks findOutboundFile(OutboundTransferState paramOutboundTransferState, String paramString) {
/* 1102 */     if (paramOutboundTransferState == null || paramString == null) {
/* 1103 */       return null;
/*      */     }
/* 1105 */     for (byte b = 0; b < paramOutboundTransferState.files.size(); b++) {
/* 1106 */       OutboundFileChunks outboundFileChunks = paramOutboundTransferState.files.get(b);
/* 1107 */       if (outboundFileChunks != null && outboundFileChunks.fileName.equals(paramString)) {
/* 1108 */         return outboundFileChunks;
/*      */       }
/*      */     } 
/* 1111 */     return null;
/*      */   }
/*      */   
/*      */   public static String getLobbyPlayerStatusSuffix(String paramString) {
/* 1115 */     if (!isInProgress() || paramString == null || paramString.length() == 0) {
/* 1116 */       return "";
/*      */     }
/* 1118 */     Integer integer = playerDownloadProgress.get(paramString);
/* 1119 */     if (integer != null && integer.intValue() < 100) {
/* 1120 */       return " [HotJoin %" + integer.intValue() + "]";
/*      */     }
/* 1122 */     if (integer != null && integer.intValue() >= 100 && activeRecoveryOnlyFlow) {
/* 1123 */       return " [Sync hazir]";
/*      */     }
/* 1125 */     if (integer != null && integer.intValue() >= 100 && paramString.equals(activePlayerId) && selectedCountryId <= 0) {
/* 1126 */       return " [Save hazir]";
/*      */     }
/* 1128 */     if (integer != null && integer.intValue() >= 100 && paramString.equals(activePlayerId)) {
/* 1129 */       return " [Hazir]";
/*      */     }
/* 1131 */     return "";
/*      */   }
/*      */   
/*      */   public static boolean toggleAllowHotJoin() {
/* 1135 */     allowHotJoin = !allowHotJoin;
/* 1136 */     CFG.LOG("[HotJoin] Admin allowHotJoin -> " + (allowHotJoin ? "enabled" : "disabled"));
/* 1137 */     return allowHotJoin;
/*      */   }
/*      */   
/*      */   public static String getAdminSummary() {
/* 1141 */     StringBuilder stringBuilder = new StringBuilder();
/* 1142 */     stringBuilder.append("HotJoin: ").append(allowHotJoin ? "ON" : "OFF");
/* 1143 */     stringBuilder.append(" | state=").append(state.name());
/* 1144 */     if (activeRecoveryOnlyFlow) {
/* 1145 */       stringBuilder.append(" | recovery");
/* 1146 */     } else if (activeReconnectFlow) {
/* 1147 */       stringBuilder.append(" | reconnect");
/*      */     } 
/* 1149 */     if (hostSnapshotSaveKey.length() > 0) {
/* 1150 */       stringBuilder.append(" | save=").append(hostSnapshotSaveKey);
/*      */     }
/* 1152 */     return stringBuilder.toString();
/*      */   }
/*      */   
/*      */   public static String getAdminTransferSummary() {
/* 1156 */     if (!isInProgress()) {
/* 1157 */       return "Transfer: idle";
/*      */     }
/* 1159 */     StringBuilder stringBuilder = new StringBuilder("Transfer: ");
/* 1160 */     if (activePlayerName.length() > 0) {
/* 1161 */       stringBuilder.append(activePlayerName).append(" | ");
/*      */     }
/* 1163 */     stringBuilder.append(downloadCompletedPlayers.size()).append("/").append(expectedDownloadPlayers.size()).append(" ready");
/* 1164 */     if (playerDownloadProgress.size() > 0) {
/* 1165 */       stringBuilder.append(" | ");
/* 1166 */       byte b = 0;
/* 1167 */       for (Map.Entry<String, Integer> entry : playerDownloadProgress.entrySet()) {
/* 1168 */         if (b) {
/* 1169 */           stringBuilder.append(", ");
/*      */         }
/* 1171 */         stringBuilder.append(shortPlayerName((String)entry.getKey())).append(" %").append(((Integer)entry.getValue()).intValue());
/* 1172 */         b++;
/* 1173 */         if (b >= 3) {
/* 1174 */           int i = playerDownloadProgress.size() - b;
/* 1175 */           if (i > 0) {
/* 1176 */             stringBuilder.append(", +").append(i);
/*      */           }
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/* 1182 */     return stringBuilder.toString();
/*      */   }
/*      */   
/*      */   public static String getAdminCountrySummary() {
/* 1186 */     if (!isInProgress()) {
/* 1187 */       return "Countries: locked=" + lockedCountries.size();
/*      */     }
/* 1189 */     if (activeRecoveryOnlyFlow) {
/* 1190 */       return "Countries: recovery keeps existing assignments";
/*      */     }
/* 1192 */     if (selectedCountryId > 0) {
/*      */       try {
/* 1194 */         return "Country: " + Game.getCiv(selectedCountryId).getCivName() + " selected";
/* 1195 */       } catch (Exception exception) {
/* 1196 */         return "Country: civ=" + selectedCountryId + " selected";
/*      */       } 
/*      */     }
/* 1199 */     return "Country: waiting selection | locked=" + lockedCountries.size();
/*      */   }
/*      */   
/*      */   private static String shortPlayerName(String paramString) {
/*      */     try {
/* 1204 */       SteamID steamID = getMemberByString(paramString);
/* 1205 */       if (steamID != null) {
/* 1206 */         String str = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(steamID));
/* 1207 */         if (str.length() > 0) {
/* 1208 */           return str;
/*      */         }
/*      */       } 
/* 1211 */     } catch (Exception exception) {
/* 1212 */       CFG.exceptionStack(exception);
/*      */     } 
/* 1214 */     if (paramString == null || paramString.length() <= 6) {
/* 1215 */       return normalize(paramString);
/*      */     }
/* 1217 */     return paramString.substring(Math.max(0, paramString.length() - 6));
/*      */   }
/*      */   
/*      */   private static void sendAvailableCountries(SteamID paramSteamID) {
/*      */     try {
/* 1222 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/* 1223 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_AVAILABLE_COUNTRIES.ordinal());
/* 1224 */       M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/* 1225 */       List<Integer> list = buildAvailableCountries();
/* 1226 */       M_Helper.writeListToBuffer(byteBuffer, list);
/* 1227 */       byteBuffer.flip();
/* 1228 */       sendToPlayer(paramSteamID, byteBuffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
/* 1229 */     } catch (Exception exception) {
/* 1230 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void readAvailableCountries(ByteBuffer paramByteBuffer) {
/* 1235 */     String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1236 */     if (!str.equals(clientSessionId)) {
/*      */       return;
/*      */     }
/* 1239 */     clientAvailableCountries.clear();
/* 1240 */     clientAvailableCountries.addAll(M_Helper.readListFromBuffer(paramByteBuffer));
/* 1241 */     clientStatusText = "Lutfen bosta olan bir ulke sec.";
/* 1242 */     addToastGoldSafe(clientStatusText, Images.v, 5000);
/* 1243 */     CFG.LOG("[HotJoin] Bos ulkeler listesi gonderildi");
/*      */   }
/*      */   
/*      */   public static void handleLobbyCountrySelectionRequest(int paramInt, String paramString) {
/* 1247 */     if (!SteamMultiManager.isHost() || !isInProgress()) {
/*      */       return;
/*      */     }
/* 1250 */     String str = normalize(paramString);
/* 1251 */     SteamID steamID = getMemberByString(str);
/* 1252 */     if (steamID == null) {
/*      */       return;
/*      */     }
/* 1255 */     if (!str.equals(activePlayerId)) {
/* 1256 */       Integer integer = lockedAssignments.get(str);
/* 1257 */       if (integer != null) {
/* 1258 */         forcePlayerAssignment(steamID, integer.intValue());
/* 1259 */         sendCountrySelectionResult(steamID, false, "Mevcut oyuncularin ulkeleri kilitli.");
/*      */       } 
/* 1261 */       M_Players.updateCivToAll();
/*      */       return;
/*      */     } 
/* 1264 */     if (!clientSelectionAllowed()) {
/* 1265 */       if (paramInt <= 0) {
/*      */         return;
/*      */       }
/* 1268 */       sendCountrySelectionResult(steamID, false, "Save indirme henuz tamamlanmadi.");
/*      */       return;
/*      */     } 
/* 1271 */     if (activeReconnectFlow) {
/* 1272 */       if (paramInt != activeReconnectCountryId) {
/* 1273 */         forcePlayerAssignment(steamID, activeReconnectCountryId);
/* 1274 */         M_Players.updateCivToAll();
/* 1275 */         sendCountrySelectionResult(steamID, false, "Reconnect rezervin eski ulkene kilitli.");
/*      */         return;
/*      */       } 
/* 1278 */       if (selectedCountryId <= 0) {
/* 1279 */         completeReconnectDownload(steamID);
/*      */       } else {
/* 1281 */         sendCountrySelectionResult(steamID, true, "Reconnect tamamlandi: " + Game.getCiv(activeReconnectCountryId).getCivName());
/* 1282 */         if (allConnectedPlayersDownloadedSave() && canStartFromHotJoinLobby()) {
/* 1283 */           startFromSaveForAll();
/*      */         }
/*      */       } 
/*      */       return;
/*      */     } 
/* 1288 */     if (selectedCountryId > 0 && readyPlayers.contains(activePlayerId)) {
/* 1289 */       forcePlayerAssignment(steamID, selectedCountryId);
/* 1290 */       M_Players.updateCivToAll();
/* 1291 */       sendCountrySelectionResult(steamID, (paramInt == selectedCountryId), (paramInt == selectedCountryId) ? "Ulke secimi zaten hazir." : "Ulke secimi kilitlendi.");
/*      */       return;
/*      */     } 
/* 1294 */     if (!isCountryAllowed(paramInt)) {
/* 1295 */       sendCountrySelectionResult(steamID, false, "Bu ulke secilemez.");
/*      */       return;
/*      */     } 
/* 1298 */     selectedCountryId = paramInt;
/* 1299 */     upsertPlayerAssignment(steamID, paramInt);
/* 1300 */     readyPlayers.add(activePlayerId);
/* 1301 */     transition(HotJoinState.WAITING_READY, "new player selected country");
/* 1302 */     CFG.LOG("[HotJoin] Yeni oyuncu ulke secti: " + paramInt);
/* 1303 */     M_Players.updateCivToAll();
/* 1304 */     sendCountrySelectionResult(steamID, true, "Ulke secimi kabul edildi.");
/*      */   }
/*      */   
/*      */   private static boolean clientSelectionAllowed() {
/* 1308 */     return (clientSnapshotReadyOnHost() && state != HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD && state != HotJoinState.SENDING_SAVE_TO_NEW_PLAYER);
/*      */   }
/*      */   
/*      */   private static boolean clientSnapshotReadyOnHost() {
/* 1312 */     return downloadCompletedPlayers.contains(activePlayerId);
/*      */   }
/*      */   
/*      */   private static void forcePlayerAssignment(SteamID paramSteamID, int paramInt) {
/* 1316 */     for (byte b = 0; b < M_Players.players.size(); b++) {
/* 1317 */       M_Players.PlayerCiv playerCiv = M_Players.players.get(b);
/* 1318 */       if (playerCiv.playerID.equals(paramSteamID)) {
/* 1319 */         playerCiv.civID = paramInt;
/* 1320 */         playerCiv.inTurnID = M_Players.getTurnSeed();
/*      */         return;
/*      */       } 
/*      */     } 
/* 1324 */     M_Players.players.add(new M_Players.PlayerCiv(paramInt, paramSteamID));
/*      */   }
/*      */   
/*      */   private static void upsertPlayerAssignment(SteamID paramSteamID, int paramInt) {
/* 1328 */     forcePlayerAssignment(paramSteamID, paramInt);
/*      */   }
/*      */   
/*      */   private static void sendCountrySelectionResult(SteamID paramSteamID, boolean paramBoolean, String paramString) {
/*      */     try {
/* 1333 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 1334 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_COUNTRY_SELECTION_RESULT.ordinal());
/* 1335 */       M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/* 1336 */       M_Helper.putBoolean(byteBuffer, paramBoolean);
/* 1337 */       M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 1338 */       byteBuffer.flip();
/* 1339 */       sendToPlayer(paramSteamID, byteBuffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
/* 1340 */     } catch (Exception exception) {
/* 1341 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void readCountrySelectionResult(ByteBuffer paramByteBuffer) {
/* 1346 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1347 */     boolean bool = M_Helper.readBoolean(paramByteBuffer);
/* 1348 */     String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1349 */     if (!str1.equals(clientSessionId)) {
/*      */       return;
/*      */     }
/* 1352 */     clientStatusText = str2;
/* 1353 */     if (bool) {
/* 1354 */       addToastGoldSafe(str2, Images.v, 4000);
/*      */     } else {
/* 1356 */       addToastErrorSafe(str2, Images.x);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void readRequest(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/* 1361 */     String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1362 */     if (!SteamMultiManager.isHost() || paramSteamID == null || !str.equals(activeSessionId)) {
/*      */       return;
/*      */     }
/* 1365 */     cancelHotJoin("Istemci hot-join islemini iptal etti.", true);
/*      */   }
/*      */   
/*      */   public static void readSelectCountry(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/* 1369 */     String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1370 */     int i = paramByteBuffer.getInt();
/* 1371 */     if (!SteamMultiManager.isHost() || paramSteamID == null || !str.equals(activeSessionId)) {
/*      */       return;
/*      */     }
/* 1374 */     touchHotJoinActivity();
/* 1375 */     handleLobbyCountrySelectionRequest(i, paramSteamID.toString());
/*      */   }
/*      */   
/*      */   public static void readReady(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/* 1379 */     String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1380 */     if (!SteamMultiManager.isHost() || paramSteamID == null || !str.equals(activeSessionId)) {
/*      */       return;
/*      */     }
/* 1383 */     touchHotJoinActivity();
/* 1384 */     readyPlayers.add(paramSteamID.toString());
/*      */   }
/*      */   
/*      */   private static void startFromSaveForAll() {
/* 1388 */     transition(HotJoinState.STARTING_FROM_SAVE, "starting from hotjoin save");
/*      */     try {
/* 1390 */       SteamMultiManager.lobbyData.gameStarted = true;
/* 1391 */       SteamMultiManager.lobbyData.saveKey = hostSnapshotSaveKey;
/* 1392 */       SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
/* 1393 */       if (SteamMultiManager.steamMatchmaking != null && SteamMultiManager.lobbyData.lobbyID != null) {
/* 1394 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "game_started", "1");
/* 1395 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "save_key", hostSnapshotSaveKey);
/* 1396 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "password", SteamMultiManager.lobbyData.password);
/*      */       } 
/* 1398 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 1399 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_COMPLETED.ordinal());
/* 1400 */       M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/* 1401 */       M_Helper.writeStringToBuffer(byteBuffer, hostSnapshotSaveKey);
/* 1402 */       writePlayerAssignments(byteBuffer);
/* 1403 */       byteBuffer.flip();
/* 1404 */       SteamMultiManager.sendDataToPlayers(byteBuffer);
/* 1405 */       CFG.LOG("[HotJoin] Oyun save'den yeniden baslatiliyor");
/* 1406 */       LoadSaveFlow.beginMultiplayerResume(hostSnapshotSaveKey);
/* 1407 */       setViewWithoutAnimationSafe(View.LOAD_SAVE_GAME);
/* 1408 */     } catch (Exception exception) {
/* 1409 */       CFG.exceptionStack(exception);
/* 1410 */       cancelHotJoin("Hot-Join save baslatilamadi.", true);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void readCompleted(ByteBuffer paramByteBuffer) {
/* 1415 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1416 */     String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1417 */     if (!str1.equals(clientSessionId)) {
/*      */       return;
/*      */     }
/* 1420 */     SteamMultiManager.lobbyData.gameStarted = true;
/* 1421 */     SteamMultiManager.lobbyData.saveKey = str2;
/* 1422 */     readPlayerAssignments(paramByteBuffer);
/* 1423 */     CFG.LOG("[HotJoin] Oyun save'den yeniden baslatiliyor (client)");
/* 1424 */     LoadSaveFlow.beginMultiplayerResume(str2);
/* 1425 */     setViewWithoutAnimationSafe(View.LOAD_SAVE_GAME);
/*      */   }
/*      */   
/*      */   private static void writePlayerAssignments(ByteBuffer paramByteBuffer) {
/* 1429 */     paramByteBuffer.putInt(M_Players.players.size());
/* 1430 */     for (byte b = 0; b < M_Players.players.size(); b++) {
/* 1431 */       M_Players.PlayerCiv playerCiv = M_Players.players.get(b);
/* 1432 */       paramByteBuffer.putInt(playerCiv.civID);
/* 1433 */       M_Helper.writeStringToBuffer(paramByteBuffer, (playerCiv.playerID == null) ? "" : playerCiv.playerID.toString());
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void readPlayerAssignments(ByteBuffer paramByteBuffer) {
/* 1438 */     if (paramByteBuffer == null || !paramByteBuffer.hasRemaining()) {
/*      */       return;
/*      */     }
/*      */     try {
/* 1442 */       int i = paramByteBuffer.getInt();
/* 1443 */       if (i < 0 || i > 64) {
/* 1444 */         CFG.LOG("[HotJoin] Oyuncu atama paketi gecersiz: " + i);
/*      */         return;
/*      */       } 
/* 1447 */       for (byte b = 0; b < i && paramByteBuffer.hasRemaining(); b++) {
/* 1448 */         int j = paramByteBuffer.getInt();
/* 1449 */         String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1450 */         if (j > 0 && str.length() != 0) {
/*      */ 
/*      */           
/* 1453 */           SteamID steamID = str.equals(SteamMultiManager.playerID.toString()) ? SteamMultiManager.playerID : getMemberByString(str);
/* 1454 */           if (steamID != null)
/* 1455 */             forcePlayerAssignment(steamID, j); 
/*      */         } 
/*      */       } 
/* 1458 */       CFG.LOG("[HotJoin] Oyuncu-ulke atamalari alindi: " + i);
/* 1459 */     } catch (Exception exception) {
/* 1460 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void readCancelled(ByteBuffer paramByteBuffer) {
/* 1465 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1466 */     String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1467 */     if (clientSessionId.length() > 0 && !str1.equals(clientSessionId)) {
/*      */       return;
/*      */     }
/* 1470 */     boolean bool = clientIsJoiningPlayer;
/* 1471 */     CFG.LOG("[HotJoin] Hot-Join iptal edildi: " + str2);
/* 1472 */     clearClientState();
/* 1473 */     addToastErrorSafe(str2, Images.x);
/* 1474 */     if (bool) {
/*      */       try {
/* 1476 */         if (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null) {
/* 1477 */           SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
/*      */         }
/* 1479 */       } catch (Exception exception) {
/* 1480 */         CFG.exceptionStack(exception);
/*      */       } 
/* 1482 */       setViewSafe(View.MULTIPLAYER);
/*      */       return;
/*      */     } 
/* 1485 */     SteamMultiManager.lobbyData.gameStarted = true;
/* 1486 */     returnToInGameViewSafe();
/*      */   }
/*      */   
/*      */   public static void readResume(ByteBuffer paramByteBuffer) {
/* 1490 */     String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 1491 */     if (clientSessionId.length() > 0 && !str.equals(clientSessionId)) {
/*      */       return;
/*      */     }
/* 1494 */     clearClientState();
/* 1495 */     SteamMultiManager.lobbyData.gameStarted = true;
/* 1496 */     returnToInGameViewSafe();
/*      */   }
/*      */   
/*      */   public static void requestCancel() {
/* 1500 */     if (clientSessionId.length() == 0) {
/*      */       return;
/*      */     }
/*      */     try {
/* 1504 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 1505 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_REQUEST.ordinal());
/* 1506 */       M_Helper.writeStringToBuffer(byteBuffer, clientSessionId);
/* 1507 */       byteBuffer.flip();
/* 1508 */       SteamMultiManager.sendDataToHost(byteBuffer);
/* 1509 */     } catch (Exception exception) {
/* 1510 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendSnapshotReady() {
/*      */     try {
/* 1516 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 1517 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_READY.ordinal());
/* 1518 */       M_Helper.writeStringToBuffer(byteBuffer, clientSessionId);
/* 1519 */       M_Helper.writeStringToBuffer(byteBuffer, clientSnapshotSaveKey);
/* 1520 */       M_Helper.writeStringToBuffer(byteBuffer, buildLocalSaveChecksum());
/* 1521 */       byteBuffer.flip();
/* 1522 */       SteamMultiManager.sendDataToHost(byteBuffer);
/* 1523 */       CFG.LOG("[HotJoin] Save hash gonderildi");
/* 1524 */     } catch (Exception exception) {
/* 1525 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static String buildLocalSaveChecksum() {
/*      */     try {
/* 1531 */       FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + clientSnapshotSaveKey + "/");
/* 1532 */       if (fileHandle == null || !fileHandle.exists()) {
/* 1533 */         return "";
/*      */       }
/* 1535 */       FileHandle[] arrayOfFileHandle = fileHandle.list();
/* 1536 */       CRC32 cRC32 = new CRC32();
/* 1537 */       for (byte b = 0; b < arrayOfFileHandle.length; b++) {
/* 1538 */         FileHandle fileHandle1 = arrayOfFileHandle[b];
/* 1539 */         if (fileHandle1 != null && !fileHandle1.isDirectory())
/*      */         {
/*      */           
/* 1542 */           cRC32.update(fileHandle1.readBytes()); } 
/*      */       } 
/* 1544 */       return Long.toHexString(cRC32.getValue());
/* 1545 */     } catch (Exception exception) {
/* 1546 */       CFG.exceptionStack(exception);
/* 1547 */       return "";
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void cancelHotJoin(String paramString, boolean paramBoolean) {
/* 1552 */     CFG.LOG("[HotJoin] Hot-Join iptal edildi: " + paramString);
/* 1553 */     if (SteamMultiManager.isHost() && activeSessionId.length() > 0) {
/* 1554 */       sendCancelledToAll(paramString);
/* 1555 */       restoreLobbyStartedState();
/* 1556 */       if (paramBoolean) {
/* 1557 */         sendResumeToAll();
/*      */       }
/* 1559 */       if (paramBoolean) {
/* 1560 */         returnToInGameViewSafe();
/*      */       }
/* 1562 */       resumeSimulation();
/*      */     } 
/* 1564 */     cleanupHostSnapshot();
/* 1565 */     clearClientState();
/* 1566 */     transition(paramBoolean ? HotJoinState.CANCELLED : HotJoinState.FAILED, paramString);
/* 1567 */     resetServerState();
/*      */   }
/*      */   
/*      */   private static void sendCancelledToAll(String paramString) {
/*      */     try {
/* 1572 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 1573 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_CANCELLED.ordinal());
/* 1574 */       M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/* 1575 */       M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 1576 */       byteBuffer.flip();
/* 1577 */       SteamMultiManager.sendDataToPlayers(byteBuffer);
/* 1578 */     } catch (Exception exception) {
/* 1579 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void sendResumeToAll() {
/*      */     try {
/* 1585 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 1586 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_RESUME_GAME.ordinal());
/* 1587 */       M_Helper.writeStringToBuffer(byteBuffer, activeSessionId);
/* 1588 */       byteBuffer.flip();
/* 1589 */       SteamMultiManager.sendDataToPlayers(byteBuffer);
/* 1590 */     } catch (Exception exception) {
/* 1591 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void restoreLobbyStartedState() {
/*      */     try {
/* 1597 */       SteamMultiManager.lobbyData.gameStarted = true;
/* 1598 */       SteamMultiManager.lobbyData.saveKey = previousLobbySaveKey;
/* 1599 */       SteamMultiManager.lobbyData.password = previousLobbyPassword;
/* 1600 */       if (SteamMultiManager.steamMatchmaking != null && SteamMultiManager.lobbyData.lobbyID != null) {
/* 1601 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "game_started", "1");
/* 1602 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "save_key", previousLobbySaveKey);
/* 1603 */         SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "password", previousLobbyPassword);
/*      */       } 
/* 1605 */     } catch (Exception exception) {
/* 1606 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void reject(SteamID paramSteamID, String paramString) {
/*      */     try {
/* 1612 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 1613 */       byteBuffer.putInt(M_MessageType.HOT_JOIN_REJECTED.ordinal());
/* 1614 */       M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 1615 */       byteBuffer.flip();
/* 1616 */       sendToPlayer(paramSteamID, byteBuffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
/* 1617 */     } catch (Exception exception) {
/* 1618 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static List<Integer> buildAvailableCountries() {
/* 1623 */     ArrayList<Integer> arrayList = new ArrayList();
/* 1624 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1625 */       if (isCountryAllowed(b)) {
/* 1626 */         arrayList.add(Integer.valueOf(b));
/*      */       }
/*      */     } 
/* 1629 */     return arrayList;
/*      */   }
/*      */   
/*      */   private static boolean isCountryAllowed(int paramInt) {
/* 1633 */     if (paramInt <= 0 || paramInt >= Game.getCivsSize()) {
/* 1634 */       return false;
/*      */     }
/* 1636 */     if (lockedCountries.contains(Integer.valueOf(paramInt))) {
/* 1637 */       return false;
/*      */     }
/* 1639 */     if (ReconnectManager.isCountryReservedForOther(paramInt, activePlayerId)) {
/* 1640 */       return false;
/*      */     }
/* 1642 */     if (Game.getCiv(paramInt).getNumOfProvinces() <= 0) {
/* 1643 */       return false;
/*      */     }
/* 1645 */     for (byte b = 0; b < M_Players.players.size(); b++) {
/* 1646 */       M_Players.PlayerCiv playerCiv = M_Players.players.get(b);
/* 1647 */       if (playerCiv != null && playerCiv.civID == paramInt && !playerCiv.playerID.toString().equals(activePlayerId)) {
/* 1648 */         return false;
/*      */       }
/*      */     } 
/* 1651 */     return true;
/*      */   }
/*      */   
/*      */   private static void sendToPlayer(SteamID paramSteamID, ByteBuffer paramByteBuffer, int paramInt, SteamNetworking.P2PSend paramP2PSend) {
/* 1655 */     if (paramSteamID == null || paramByteBuffer == null) {
/*      */       return;
/*      */     }
/*      */     try {
/* 1659 */       SteamMultiManager.steamNetworking.sendP2PPacket(paramSteamID, paramByteBuffer, paramP2PSend, paramInt);
/* 1660 */     } catch (Exception exception) {
/* 1661 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void runOnRenderThread(Runnable paramRunnable) {
/* 1666 */     if (paramRunnable == null) {
/*      */       return;
/*      */     }
/*      */     try {
/* 1670 */       if (Gdx.app != null) {
/* 1671 */         Gdx.app.postRunnable(paramRunnable);
/*      */         return;
/*      */       } 
/* 1674 */     } catch (Exception exception) {
/* 1675 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     try {
/* 1678 */       paramRunnable.run();
/* 1679 */     } catch (Exception exception) {
/* 1680 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void setViewSafe(final View view) {
/* 1685 */     runOnRenderThread(new Runnable() {
/*      */           public void run() {
/* 1687 */             Game.menuManager.setViewID(view);
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   private static void setViewWithoutAnimationSafe(final View view) {
/* 1693 */     runOnRenderThread(new Runnable() {
/*      */           public void run() {
/* 1695 */             Game.menuManager.setViewIDWithoutAnimation(view);
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   private static void addToastGoldSafe(final String message, final int image, final int duration) {
/* 1701 */     runOnRenderThread(new Runnable() {
/*      */           public void run() {
/* 1703 */             Game.menuManager.addToastGold(message, image, duration);
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   private static void addToastErrorSafe(final String message, final int image) {
/* 1709 */     runOnRenderThread(new Runnable() {
/*      */           public void run() {
/* 1711 */             Game.menuManager.addToast_Error(message, image);
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   private static void returnToInGameViewSafe() {
/* 1717 */     runOnRenderThread(new Runnable() {
/*      */           public void run() {
/* 1719 */             Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/* 1720 */             Game.menuManager.setOrderOfMenu_InGame();
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   private static List<SteamID> getLobbyMembers() {
/* 1726 */     ArrayList<SteamID> arrayList = new ArrayList();
/*      */     try {
/* 1728 */       int i = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/* 1729 */       for (byte b = 0; b < i; b++) {
/* 1730 */         arrayList.add(SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b));
/*      */       }
/* 1732 */     } catch (Exception exception) {
/* 1733 */       CFG.exceptionStack(exception);
/*      */     } 
/* 1735 */     return arrayList;
/*      */   }
/*      */   
/*      */   private static SteamID getMemberByString(String paramString) {
/* 1739 */     List<SteamID> list = getLobbyMembers();
/* 1740 */     for (byte b = 0; b < list.size(); b++) {
/* 1741 */       SteamID steamID = list.get(b);
/* 1742 */       if (steamID != null && paramString.equals(steamID.toString())) {
/* 1743 */         return steamID;
/*      */       }
/*      */     } 
/* 1746 */     return null;
/*      */   }
/*      */   
/*      */   private static byte[][] split(byte[] paramArrayOfbyte) {
/* 1750 */     int i = Math.max(1, (int)Math.ceil(paramArrayOfbyte.length / 32768.0D));
/* 1751 */     byte[][] arrayOfByte = new byte[i][];
/* 1752 */     for (byte b = 0; b < i; b++) {
/* 1753 */       int j = b * 32768;
/* 1754 */       int k = Math.min(paramArrayOfbyte.length, j + 32768);
/* 1755 */       int m = Math.max(0, k - j);
/* 1756 */       byte[] arrayOfByte1 = new byte[m];
/* 1757 */       if (m > 0) {
/* 1758 */         System.arraycopy(paramArrayOfbyte, j, arrayOfByte1, 0, m);
/*      */       }
/* 1760 */       arrayOfByte[b] = arrayOfByte1;
/*      */     } 
/* 1762 */     return arrayOfByte;
/*      */   }
/*      */   
/*      */   private static String crc(byte[] paramArrayOfbyte) {
/* 1766 */     CRC32 cRC32 = new CRC32();
/* 1767 */     cRC32.update(paramArrayOfbyte);
/* 1768 */     return Long.toHexString(cRC32.getValue());
/*      */   }
/*      */   
/*      */   private static void writeClientSnapshotFile(String paramString, byte[] paramArrayOfbyte) {
/* 1772 */     if ("__hotjoin_bundle.zip".equals(paramString)) {
/* 1773 */       extractClientSnapshotBundle(paramArrayOfbyte);
/*      */       return;
/*      */     } 
/* 1776 */     String str = "saves/" + Game.map.getFile_ActiveMap_Path() + clientSnapshotSaveKey + "/" + paramString;
/* 1777 */     FileManager.getSaveType(str).writeBytes(paramArrayOfbyte, false);
/*      */   }
/*      */   
/*      */   private static void extractClientSnapshotBundle(byte[] paramArrayOfbyte) {
/*      */     try {
/* 1782 */       ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(paramArrayOfbyte));
/* 1783 */       ZipEntry zipEntry = zipInputStream.getNextEntry();
/* 1784 */       byte[] arrayOfByte = new byte[8192];
/* 1785 */       while (zipEntry != null) {
/* 1786 */         if (!zipEntry.isDirectory()) {
/* 1787 */           String str1 = normalize(zipEntry.getName());
/* 1788 */           if (!isSafeSnapshotEntryName(str1)) {
/* 1789 */             throw new IllegalStateException("Unsafe snapshot bundle entry: " + str1);
/*      */           }
/* 1791 */           ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 1792 */           int i = zipInputStream.read(arrayOfByte);
/* 1793 */           while (i >= 0) {
/* 1794 */             if (i > 0) {
/* 1795 */               byteArrayOutputStream.write(arrayOfByte, 0, i);
/*      */             }
/* 1797 */             i = zipInputStream.read(arrayOfByte);
/*      */           } 
/* 1799 */           String str2 = "saves/" + Game.map.getFile_ActiveMap_Path() + clientSnapshotSaveKey + "/" + str1;
/* 1800 */           FileManager.getSaveType(str2).writeBytes(byteArrayOutputStream.toByteArray(), false);
/* 1801 */           byteArrayOutputStream.close();
/*      */         } 
/* 1803 */         zipInputStream.closeEntry();
/* 1804 */         zipEntry = zipInputStream.getNextEntry();
/*      */       } 
/* 1806 */       zipInputStream.close();
/* 1807 */     } catch (Exception exception) {
/* 1808 */       CFG.exceptionStack(exception);
/* 1809 */       throw new IllegalStateException("Failed to extract snapshot bundle", exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static boolean isSafeSnapshotEntryName(String paramString) {
/* 1814 */     if (paramString == null || paramString.length() == 0) {
/* 1815 */       return false;
/*      */     }
/* 1817 */     return (paramString.indexOf("..") < 0 && paramString.indexOf('/') < 0 && paramString.indexOf('\\') < 0 && paramString.indexOf(':') < 0);
/*      */   }
/*      */   
/*      */   private static void clearClientSnapshotFolder() {
/* 1821 */     if (clientSnapshotSaveKey.length() == 0) {
/*      */       return;
/*      */     }
/*      */     try {
/* 1825 */       SaveGameManager.deleteSavedGame(clientSnapshotSaveKey, false);
/* 1826 */     } catch (Exception exception) {
/* 1827 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void cleanupHostSnapshot() {
/* 1832 */     if (hostSnapshotSaveKey.length() == 0) {
/*      */       return;
/*      */     }
/*      */     try {
/* 1836 */       SaveGameManager.deleteSavedGame(hostSnapshotSaveKey, false);
/* 1837 */     } catch (Exception exception) {
/* 1838 */       CFG.exceptionStack(exception);
/*      */     } 
/* 1840 */     previousSaveKey = "";
/*      */   }
/*      */   
/*      */   private static void resetServerState() {
/* 1844 */     activeSessionId = "";
/* 1845 */     activePlayerId = "";
/* 1846 */     activePlayerName = "";
/* 1847 */     activeSteamID = null;
/* 1848 */     hostSnapshotSaveKey = "";
/* 1849 */     previousLobbySaveKey = "";
/* 1850 */     previousLobbyPassword = "";
/* 1851 */     selectedCountryId = -1;
/* 1852 */     activeReconnectFlow = false;
/* 1853 */     activeReconnectCountryId = -1;
/* 1854 */     activeRecoveryOnlyFlow = false;
/* 1855 */     lockedAssignments.clear();
/* 1856 */     lockedCountries.clear();
/* 1857 */     expectedDownloadPlayers.clear();
/* 1858 */     downloadCompletedPlayers.clear();
/* 1859 */     readyPlayers.clear();
/* 1860 */     playerDownloadProgress.clear();
/* 1861 */     outboundTransfers.clear();
/* 1862 */     stateStartedAt = 0L;
/* 1863 */     pausedByHotJoin = false;
/* 1864 */     previousPlayState = true;
/*      */   }
/*      */   
/*      */   private static void clearClientState() {
/* 1868 */     clientSessionId = "";
/* 1869 */     clientSnapshotSaveKey = "";
/* 1870 */     clientStatusText = "";
/* 1871 */     clientIsJoiningPlayer = false;
/* 1872 */     clientReconnectFlow = false;
/* 1873 */     clientRecoveryOnlyFlow = false;
/* 1874 */     clientDownloadComplete = false;
/* 1875 */     clientSnapshotEndReceived = false;
/* 1876 */     clientExpectedSnapshotFiles = 0;
/* 1877 */     clientCompletedSnapshotFiles = 0;
/* 1878 */     clientExpectedSnapshotChunks = 0;
/* 1879 */     clientCompletedSnapshotChunks = 0;
/* 1880 */     clientLastProgressPercent = -1;
/* 1881 */     clientAvailableCountries.clear();
/* 1882 */     clientAssemblies.clear();
/* 1883 */     clientCompletedSnapshotFileNames.clear();
/*      */   }
/*      */   
/*      */   private static void openLobbyForCurrentClient(String paramString) {
/*      */     try {
/* 1888 */       final String toastMessage = paramString;
/* 1889 */       SteamMultiManager.lobbyData.gameStarted = false;
/* 1890 */       runOnRenderThread(new Runnable() {
/*      */             public void run() {
/* 1892 */               Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
/* 1893 */               Game.menuManager.rebuildMultiLobby();
/* 1894 */               Game.menuManager.rebuildNewGameCiv_MultiLobby();
/* 1895 */               Game.menuManager.addToastGold(toastMessage, Images.v, 5000);
/*      */             }
/*      */           });
/* 1898 */     } catch (Exception exception) {
/* 1899 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void completeLocalResume(String paramString) {
/* 1904 */     SteamMultiManager.lobbyData.gameStarted = true;
/* 1905 */     SteamMultiManager.lobbyData.saveKey = paramString;
/* 1906 */     applyLocalPlayerAssignmentAfterResume();
/* 1907 */     clearClientState();
/* 1908 */     transition(HotJoinState.COMPLETED, "local save load completed");
/* 1909 */     if (SteamMultiManager.isHost()) {
/* 1910 */       if (activeReconnectFlow) {
/* 1911 */         ReconnectManager.completeReconnect(activePlayerId);
/*      */       }
/* 1913 */       resumeSimulation();
/* 1914 */       resetServerState();
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void applyLocalPlayerAssignmentAfterResume() {
/*      */     try {
/* 1920 */       SteamMultiManager.updatePlayerID();
/* 1921 */       M_Players.PlayerCiv playerCiv = M_Players.getPlayerBySteamID(SteamMultiManager.playerID);
/* 1922 */       if (playerCiv != null && playerCiv.civID > 0 && playerCiv.civID < Game.getCivsSize()) {
/* 1923 */         Game.player.iCivID = playerCiv.civID;
/* 1924 */         LoadSavedGameManager.playerKey = Game.getCiv(playerCiv.civID).getCivTag();
/*      */         try {
/* 1926 */           Game.player.currSituation.buildPlayerLegaciesLVL(playerCiv.civID);
/* 1927 */           Game.player.currSituation.updateCurrentSituation(playerCiv.civID);
/* 1928 */         } catch (Exception exception) {
/* 1929 */           CFG.exceptionStack(exception);
/*      */         } 
/* 1931 */         if (Game.getCiv(playerCiv.civID).getCapitalProvinceID() >= 0) {
/* 1932 */           Game.mapCoords.centerToProvinceID(Game.getCiv(playerCiv.civID).getCapitalProvinceID());
/*      */         }
/* 1934 */         CFG.LOG("[HotJoin] Local oyuncu ulkesi uygulandi -> civ=" + playerCiv.civID);
/*      */       } else {
/* 1936 */         CFG.LOG("[HotJoin] Local oyuncu atamasi bulunamadi, mevcut civ korunuyor: " + Game.player.iCivID);
/*      */       } 
/* 1938 */       Game.clearActiveArmy();
/* 1939 */       Game.hoveredArmy.iProvinceID = -1;
/*      */       try {
/* 1941 */         Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/* 1942 */       } catch (Exception exception) {
/* 1943 */         CFG.exceptionStack(exception);
/*      */       } 
/*      */       try {
/* 1946 */         Game.menuManager.rebuildInGame_Right();
/* 1947 */       } catch (Exception exception) {
/* 1948 */         CFG.exceptionStack(exception);
/*      */       } 
/* 1950 */     } catch (Exception exception) {
/* 1951 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\HotJoin\HotJoinManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */