package aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSavedGameManager;
import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ReconnectManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.menu.View;
import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadSavingGame;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.Gdx;
import com.codedisaster.steamworks.SteamID;
import com.codedisaster.steamworks.SteamNetworking;
import java.nio.ByteBuffer;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class HotJoinManager {
  private static final int SAVE_CHUNK_SIZE = 32768;
  private static final int TRANSFER_WINDOW_SIZE = 8;
  private static final String SNAPSHOT_BUNDLE_FILE = "__hotjoin_bundle.zip";
  private static final long DOWNLOAD_TIMEOUT_MS = 180000L;
  private static final long COUNTRY_SELECTION_TIMEOUT_MS = 90000L;
  private static final long READY_TIMEOUT_MS = 90000L;
  private static final long CHUNK_RESEND_TIMEOUT_MS = 2500L;

  public static boolean allowHotJoin = true;

  private static HotJoinState state = HotJoinState.NONE;

  private static String activeSessionId = "";
  private static String activePlayerId = "";
  private static String activePlayerName = "";
  private static SteamID activeSteamID = null;
  private static String hostSnapshotSaveKey = "";
  private static String previousSaveKey = "";
  private static String previousLobbySaveKey = "";
  private static String previousLobbyPassword = "";
  private static long stateStartedAt = 0L;
  private static boolean pausedByHotJoin = false;
  private static boolean previousPlayState = true;
  private static int selectedCountryId = -1;
  private static boolean activeReconnectFlow = false;
  private static int activeReconnectCountryId = -1;
  private static boolean activeRecoveryOnlyFlow = false;

  private static final Map<String, Integer> lockedAssignments = new HashMap<String, Integer>();
  private static final Set<Integer> lockedCountries = new HashSet<Integer>();
  private static final Set<String> expectedDownloadPlayers = new HashSet<String>();
  private static final Set<String> downloadCompletedPlayers = new HashSet<String>();
  private static final Set<String> readyPlayers = new HashSet<String>();
  private static final Map<String, Integer> playerDownloadProgress = new HashMap<String, Integer>();
  private static final Map<String, OutboundTransferState> outboundTransfers = new HashMap<String, OutboundTransferState>();

  private static final Set<M_MessageType> HOT_JOIN_MESSAGES = new HashSet<M_MessageType>();
  private static final Set<M_MessageType> ALLOWED_DURING_HOT_JOIN = new HashSet<M_MessageType>();

  private static String clientSessionId = "";
  private static String clientSnapshotSaveKey = "";
  private static String clientStatusText = "";
  private static boolean clientIsJoiningPlayer = false;
  private static boolean clientReconnectFlow = false;
  private static boolean clientRecoveryOnlyFlow = false;
  private static boolean clientDownloadComplete = false;
  private static boolean clientSnapshotEndReceived = false;
  private static int clientExpectedSnapshotFiles = 0;
  private static int clientCompletedSnapshotFiles = 0;
  private static int clientExpectedSnapshotChunks = 0;
  private static int clientCompletedSnapshotChunks = 0;
  private static int clientLastProgressPercent = -1;
  private static final List<Integer> clientAvailableCountries = new ArrayList<Integer>();
  private static final Map<String, SnapshotAssembly> clientAssemblies = new HashMap<String, SnapshotAssembly>();
  private static final Set<String> clientCompletedSnapshotFileNames = new HashSet<String>();

  static {
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_REQUEST);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_ACCEPTED);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_REJECTED);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_STARTED);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_BEGIN);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_CHUNK);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_ACK);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_END);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SNAPSHOT_READY);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_AVAILABLE_COUNTRIES);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_SELECT_COUNTRY);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_COUNTRY_SELECTION_RESULT);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_PROGRESS);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_READY);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_COMPLETED);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_CANCELLED);
    HOT_JOIN_MESSAGES.add(M_MessageType.HOT_JOIN_RESUME_GAME);

    ALLOWED_DURING_HOT_JOIN.addAll(HOT_JOIN_MESSAGES);
    ALLOWED_DURING_HOT_JOIN.add(M_MessageType.EMPTY);
    ALLOWED_DURING_HOT_JOIN.add(M_MessageType.NEW_GAME_SELECT_CIV_TO_HOST);
    ALLOWED_DURING_HOT_JOIN.add(M_MessageType.NEW_GAME_SELECT_CIV_TO_ALL);
  }

  private static class SnapshotAssembly {
    String fileName = "";
    String crc = "";
    int totalChunks = 0;
    int nextChunk = 0;
    int receivedChunks = 0;
    byte[][] chunks = new byte[0][];
    boolean[] received = new boolean[0];
  }

  private static class OutboundFileChunks {
    String fileName = "";
    String crc = "";
    byte[][] chunks = new byte[0][];
    boolean[] acknowledged = new boolean[0];
    long[] sentAt = new long[0];
    int acknowledgedCount = 0;
    int nextChunkToSend = 0;
  }

  private static class OutboundTransferState {
    SteamID memberID;
    List<OutboundFileChunks> files = new ArrayList<OutboundFileChunks>();
    int currentFileIndex = 0;
    int currentChunkIndex = 0;
    int totalChunks = 0;
    int acknowledgedChunks = 0;
    boolean finished = false;
    long lastSentAt = 0L;
  }

  private static String normalize(String value) {
    return (value == null) ? "" : value;
  }

  private static void transition(HotJoinState nextState, String reason) {
    CFG.LOG("[HotJoin] " + state.name() + " -> " + nextState.name() + " | " + reason);
    state = nextState;
    stateStartedAt = System.currentTimeMillis();
  }

  private static void touchHotJoinActivity() {
    stateStartedAt = System.currentTimeMillis();
  }

  public static HotJoinState getState() {
    return state;
  }

  public static boolean isInProgress() {
    return (state != HotJoinState.NONE && state != HotJoinState.CANCELLED && state != HotJoinState.COMPLETED && state != HotJoinState.FAILED);
  }

  public static boolean isHotJoinMessage(M_MessageType messageType) {
    return HOT_JOIN_MESSAGES.contains(messageType);
  }

  public static boolean shouldBlockIncomingMessage(M_MessageType messageType, SteamID sender) {
    if (!isInProgress()) {
      return false;
    }
    if (ALLOWED_DURING_HOT_JOIN.contains(messageType)) {
      return false;
    }
    return SteamMultiManager.isHost();
  }

  public static void update() {
    if (!isInProgress()) {
      return;
    }
    updateOutboundTransfers();
    long timeout = timeoutForState();
    if (timeout > 0L && stateStartedAt > 0L && System.currentTimeMillis() - stateStartedAt > timeout) {
      cancelHotJoin("Hot-Join timeout", true);
    }
  }

  private static void updateOutboundTransfers() {
    if (!SteamMultiManager.isHost() || outboundTransfers.isEmpty()) {
      return;
    }
    List<OutboundTransferState> states = new ArrayList<OutboundTransferState>(outboundTransfers.values());
    for (int i = 0; i < states.size(); i++) {
      OutboundTransferState transfer = states.get(i);
      if (transfer == null || transfer.finished) {
        continue;
      }
      sendCurrentChunk(transfer, true);
    }
  }

  private static long timeoutForState() {
    if (state == HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD) {
      return DOWNLOAD_TIMEOUT_MS;
    }
    if (state == HotJoinState.WAITING_COUNTRY_SELECTION) {
      return COUNTRY_SELECTION_TIMEOUT_MS;
    }
    if (state == HotJoinState.WAITING_READY) {
      return READY_TIMEOUT_MS;
    }
    if (state == HotJoinState.STARTING_FROM_SAVE) {
      return DOWNLOAD_TIMEOUT_MS;
    }
    return 0L;
  }

  public static void handleLobbyMemberEntered(SteamID memberID) {
    if (!SteamMultiManager.isHost()) {
      return;
    }
    if (memberID == null || memberID.equals(SteamMultiManager.playerID)) {
      return;
    }
    if (isInProgress()) {
      reject(memberID, "Hot-Join/Sync islemi devam ediyor, lutfen biraz sonra tekrar dene.");
      return;
    }
    if (!SteamMultiManager.lobbyData.gameStarted) {
      return;
    }
    beginHotJoin(memberID);
  }

  public static void handleLobbyMemberLeft(SteamID memberID) {
    if (!isInProgress() || memberID == null) {
      return;
    }
    String memberId = memberID.toString();
    if (activePlayerId.equals(memberId)) {
      cancelHotJoin("Hot-Join oyuncusu ayrildi.", true);
      return;
    }
    lockedAssignments.remove(memberId);
    expectedDownloadPlayers.remove(memberId);
    downloadCompletedPlayers.remove(memberId);
    readyPlayers.remove(memberId);
  }

  public static boolean tryStartFromLobby() {
    if (!isInProgress()) {
      return false;
    }
    if (!SteamMultiManager.isHost()) {
      return true;
    }
    if (!canStartFromHotJoinLobby()) {
      addToastErrorSafe("Hot-Join icin tum istemciler hazir degil.", Images.x);
      return true;
    }
    startFromSaveForAll();
    return true;
  }

  private static boolean canStartFromHotJoinLobby() {
    if (hostSnapshotSaveKey.length() == 0) {
      return false;
    }
    if (!allConnectedPlayersDownloadedSave()) {
      return false;
    }
    if (activeRecoveryOnlyFlow) {
      return true;
    }
    if (selectedCountryId <= 0) {
      return false;
    }
    if (!isCountryAllowed(selectedCountryId)) {
      return false;
    }
    return true;
  }

  private static boolean allConnectedPlayersDownloadedSave() {
    for (String playerId : expectedDownloadPlayers) {
      if (!downloadCompletedPlayers.contains(playerId)) {
        return false;
      }
    }
    return true;
  }

  private static void beginHotJoin(SteamID memberID) {
    if (!SteamMultiManager.isHost()) {
      return;
    }
    if (!allowHotJoin) {
      reject(memberID, "Bu sunucuda Hot-Join kapali.");
      return;
    }
    if (isInProgress()) {
      reject(memberID, "Su anda baska bir oyuncu katiliyor, lutfen biraz sonra tekrar dene.");
      return;
    }
    activeSteamID = memberID;
    activePlayerId = memberID.toString();
    activePlayerName = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(memberID));
    activeSessionId = "HJ_" + System.currentTimeMillis();
    selectedCountryId = -1;
    ReconnectManager.Reservation reservation = ReconnectManager.getReservation(activePlayerId);
    activeReconnectFlow = (reservation != null && reservation.civID > 0);
    activeReconnectCountryId = activeReconnectFlow ? reservation.civID : -1;
    activeRecoveryOnlyFlow = false;
    transition(HotJoinState.HOT_JOIN_REQUESTED, (activeReconnectFlow ? "reconnect from " : "request from ") + activePlayerName);
    pauseSimulation();
    if (!createServerSnapshot()) {
      cancelHotJoin("Hot-Join save'i olusturulamadi.", true);
      return;
    }
    prepareLockedAssignments();
    prepareLobbyReturnState();
    openLobbyForCurrentClient(activeReconnectFlow ? "Oyuncu yeniden baglaniyor, ulke secme lobisine donuluyor." : "Yeni oyuncu katiliyor, ulke secme lobisine donuluyor.");
    sendAccepted(memberID);
    sendStartedToAll();
    sendCurrentAssignmentsToAll();
    transition(HotJoinState.SENDING_SAVE_TO_NEW_PLAYER, "sending save to clients");
    sendSaveToAllClients();
    transition(HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD, "waiting for save download");
  }

  public static boolean startDesyncRecovery(String reason) {
    if (!SteamMultiManager.isHost() || isInProgress()) {
      return false;
    }
    if (SteamMultiManager.lobbyData == null || !SteamMultiManager.lobbyData.gameStarted) {
      return false;
    }
    activeSteamID = null;
    activePlayerId = "";
    activePlayerName = "Sync Recovery";
    activeSessionId = "DS_" + System.currentTimeMillis();
    selectedCountryId = -1;
    activeReconnectFlow = false;
    activeReconnectCountryId = -1;
    activeRecoveryOnlyFlow = true;
    transition(HotJoinState.HOT_JOIN_REQUESTED, "desync recovery: " + normalize(reason));
    pauseSimulation();
    if (!createServerSnapshot()) {
      cancelHotJoin("Sync toparlama save'i olusturulamadi.", true);
      return true;
    }
    prepareLockedAssignments();
    prepareLobbyReturnState();
    openLobbyForCurrentClient("Sync riski algilandi, host save'i ile toparlama baslatildi.");
    sendStartedToAll();
    sendCurrentAssignmentsToAll();
    transition(HotJoinState.SENDING_SAVE_TO_NEW_PLAYER, "sending recovery save to clients");
    sendSaveToAllClients();
    transition(HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD, "waiting for recovery save download");
    if (allConnectedPlayersDownloadedSave() && canStartFromHotJoinLobby()) {
      startFromSaveForAll();
    }
    return true;
  }

  private static void pauseSimulation() {
    transition(HotJoinState.PAUSING_GAME, "pause simulation");
    try {
      previousPlayState = Game.gameThread.play;
      Game.gameThread.play = false;
      pausedByHotJoin = true;
      aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState.updateGameState();
      CFG.LOG("[HotJoin] Oyun duraklatildi");
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void resumeSimulation() {
    try {
      if (pausedByHotJoin) {
        Game.gameThread.play = previousPlayState;
      }
      pausedByHotJoin = false;
      aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState.updateGameState();
      CFG.LOG("[HotJoin] Oyun devam ettirildi");
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static boolean createServerSnapshot() {
    transition(HotJoinState.SAVING_CURRENT_GAME, "save current game");
    try {
      hostSnapshotSaveKey = "hotjoin_session_" + System.currentTimeMillis();
      previousSaveKey = normalize(SaveGameManager.saveKey);
      previousLobbySaveKey = normalize(SteamMultiManager.lobbyData.saveKey);
      previousLobbyPassword = normalize(SteamMultiManager.lobbyData.password);
      SaveGameManager.saveKey = hostSnapshotSaveKey;
      Menu_LoadSavingGame.goToMenu = View.IN_GAME;
      Menu_LoadSavingGame saver = new Menu_LoadSavingGame();
      while (saver.iStepID <= saver.iNumOfSteps) {
        saver.loadAction();
      }
      CFG.LOG("[HotJoin] Save olusturma tamamlandi: " + hostSnapshotSaveKey);
      return snapshotFolderExists(hostSnapshotSaveKey);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } finally {
      try {
        SaveGameManager.saveKey = (previousSaveKey.length() > 0) ? previousSaveKey : SaveGameManager.saveKey;
      } catch (Exception ex) {
        CFG.exceptionStack(ex);
      }
    }
  }

  private static boolean snapshotFolderExists(String saveKey) {
    FileHandle dir = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/");
    return (dir != null && dir.exists());
  }

  private static void prepareLockedAssignments() {
    lockedAssignments.clear();
    lockedCountries.clear();
    expectedDownloadPlayers.clear();
    downloadCompletedPlayers.clear();
    readyPlayers.clear();
    playerDownloadProgress.clear();
    for (int i = 0; i < M_Players.players.size(); i++) {
      M_Players.PlayerCiv player = M_Players.players.get(i);
      if (player == null || player.playerID == null) {
        continue;
      }
      if (player.playerID.toString().equals(activePlayerId)) {
        continue;
      }
      lockedAssignments.put(player.playerID.toString(), Integer.valueOf(player.civID));
      if (player.civID > 0) {
        lockedCountries.add(Integer.valueOf(player.civID));
      }
    }
    readyPlayers.add(SteamMultiManager.playerID.toString());
    playerDownloadProgress.put(SteamMultiManager.playerID.toString(), Integer.valueOf(100));
    List<SteamID> members = getLobbyMembers();
    for (int i = 0; i < members.size(); i++) {
      SteamID memberID = members.get(i);
      if (memberID != null && !memberID.equals(SteamMultiManager.playerID)) {
        expectedDownloadPlayers.add(memberID.toString());
      }
    }
  }

  private static void prepareLobbyReturnState() {
    transition(HotJoinState.RETURNING_PLAYERS_TO_LOBBY, "return players to lobby");
    try {
      SteamMultiManager.lobbyData.gameStarted = false;
      SteamMultiManager.lobbyData.saveKey = hostSnapshotSaveKey;
      SteamMultiManager.lobbyData.password = "";
      if (SteamMultiManager.steamMatchmaking != null && SteamMultiManager.lobbyData.lobbyID != null) {
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "game_started", "0");
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "save_key", hostSnapshotSaveKey);
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "password", "");
      }
      CFG.LOG("[HotJoin] Oyuncular lobiye donduruluyor");
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendAccepted(SteamID memberID) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_ACCEPTED.ordinal());
      M_Helper.writeStringToBuffer(buffer, activeSessionId);
      M_Helper.writeStringToBuffer(buffer, activePlayerName);
      M_Helper.writeStringToBuffer(buffer, hostSnapshotSaveKey);
      buffer.putLong(DOWNLOAD_TIMEOUT_MS);
      M_Helper.putBoolean(buffer, activeReconnectFlow);
      buffer.flip();
      sendToPlayer(memberID, buffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendStartedToAll() {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_STARTED.ordinal());
      M_Helper.writeStringToBuffer(buffer, activeSessionId);
      M_Helper.writeStringToBuffer(buffer, activePlayerName);
      M_Helper.writeStringToBuffer(buffer, hostSnapshotSaveKey);
      M_Helper.putBoolean(buffer, activeReconnectFlow);
      M_Helper.putBoolean(buffer, activeRecoveryOnlyFlow);
      buffer.flip();
      SteamMultiManager.sendDataToPlayers(buffer);
      String toastPrefix = activeRecoveryOnlyFlow ? "Sync toparlama baslatildi" : ((activeReconnectFlow ? "Oyuncu yeniden baglaniyor: " : "Yeni oyuncu katiliyor: ") + activePlayerName);
      addToastGoldSafe(toastPrefix, Images.v, 5000);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendCurrentAssignmentsToAll() {
    try {
      M_Players.updateCivToAll();
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendSaveToAllClients() {
    outboundTransfers.clear();
    List<SteamID> members = getLobbyMembers();
    for (int i = 0; i < members.size(); i++) {
      SteamID memberID = members.get(i);
      if (memberID == null || memberID.equals(SteamMultiManager.playerID)) {
        continue;
      }
      sendSaveToPlayer(memberID);
    }
  }

  private static void sendSaveToPlayer(SteamID memberID) {
    String folder = "saves/" + Game.map.getFile_ActiveMap_Path() + hostSnapshotSaveKey + "/";
    FileHandle dir = FileManager.getSaveType(folder);
    if (dir == null || !dir.exists()) {
      throw new IllegalStateException("HotJoin save folder missing: " + folder);
    }
    FileHandle[] files = dir.list();
    if (files == null) {
      throw new IllegalStateException("HotJoin save files missing: " + folder);
    }
    OutboundTransferState transfer = new OutboundTransferState();
    transfer.memberID = memberID;
    int fileCount = 1;
    int totalChunks = 0;
    byte[] bundleBytes = buildSnapshotBundle(files);
    OutboundFileChunks entry = new OutboundFileChunks();
    entry.fileName = SNAPSHOT_BUNDLE_FILE;
    entry.crc = crc(bundleBytes);
    entry.chunks = split(bundleBytes);
    entry.acknowledged = new boolean[entry.chunks.length];
    entry.sentAt = new long[entry.chunks.length];
    transfer.files.add(entry);
    totalChunks += entry.chunks.length;
    transfer.totalChunks = totalChunks;
    outboundTransfers.put(memberID.toString(), transfer);
    sendSnapshotBegin(memberID, fileCount, totalChunks);
    sendCurrentChunk(transfer, false);
  }

  private static byte[] buildSnapshotBundle(FileHandle[] files) {
    try {
      ByteArrayOutputStream output = new ByteArrayOutputStream();
      ZipOutputStream zip = new ZipOutputStream(output);
      for (int i = 0; i < files.length; i++) {
        FileHandle file = files[i];
        if (file == null || file.isDirectory()) {
          continue;
        }
        String entryName = file.name();
        if (!isSafeSnapshotEntryName(entryName)) {
          throw new IllegalStateException("Unsafe snapshot file name: " + entryName);
        }
        ZipEntry entry = new ZipEntry(entryName);
        zip.putNextEntry(entry);
        zip.write(file.readBytes());
        zip.closeEntry();
      }
      zip.finish();
      zip.close();
      byte[] result = output.toByteArray();
      output.close();
      CFG.LOG("[HotJoin] Snapshot bundle hazirlandi: " + result.length + " bytes");
      return result;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      throw new IllegalStateException("Failed to build snapshot bundle", ex);
    }
  }

  private static void sendSnapshotBegin(SteamID memberID, int fileCount, int totalChunks) {
    ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
    buffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_BEGIN.ordinal());
    M_Helper.writeStringToBuffer(buffer, activeSessionId);
    M_Helper.writeStringToBuffer(buffer, hostSnapshotSaveKey);
    buffer.putInt(fileCount);
    buffer.putInt(totalChunks);
    buffer.flip();
    sendToPlayer(memberID, buffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
    CFG.LOG("[HotJoin] Save gonderimi basladi -> " + memberID.toString());
  }

  private static void sendSnapshotChunk(SteamID memberID, String fileName, String fileCrc, int chunkIndex, int totalChunks, byte[] chunkBytes) {
    int capacity = 4
      + M_Helper.calculateStringSize(activeSessionId)
      + M_Helper.calculateStringSize(hostSnapshotSaveKey)
      + M_Helper.calculateStringSize(fileName)
      + M_Helper.calculateStringSize(fileCrc)
      + 12
      + ((chunkBytes == null) ? 0 : chunkBytes.length)
      + 64;
    ByteBuffer buffer = ByteBuffer.allocateDirect(Math.max(M_ReadPacket.BUFFER_SIZE_MEDIUM, capacity));
    buffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_CHUNK.ordinal());
    M_Helper.writeStringToBuffer(buffer, activeSessionId);
    M_Helper.writeStringToBuffer(buffer, hostSnapshotSaveKey);
    M_Helper.writeStringToBuffer(buffer, fileName);
    M_Helper.writeStringToBuffer(buffer, fileCrc);
    buffer.putInt(chunkIndex);
    buffer.putInt(totalChunks);
    writeByteArray(buffer, chunkBytes);
    buffer.flip();
    sendToPlayer(memberID, buffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
  }

  private static void sendCurrentChunk(OutboundTransferState transfer, boolean resend) {
    if (transfer == null || transfer.finished) {
      return;
    }
    advanceCompletedFiles(transfer);
    if (transfer.currentFileIndex >= transfer.files.size()) {
      completeTransfer(transfer);
      return;
    }
    OutboundFileChunks file = transfer.files.get(transfer.currentFileIndex);
    if (file == null || file.chunks.length <= 0) {
      transfer.currentFileIndex++;
      transfer.currentChunkIndex = 0;
      sendCurrentChunk(transfer, resend);
      return;
    }
    long now = System.currentTimeMillis();
    int inFlight = 0;
    boolean sentAny = false;
    for (int i = 0; i < file.chunks.length; i++) {
      if (file.acknowledged[i]) {
        continue;
      }
      if (file.sentAt[i] > 0L) {
        inFlight++;
        if (resend && now - file.sentAt[i] >= CHUNK_RESEND_TIMEOUT_MS) {
          sendChunkByIndex(transfer, file, i, true);
          sentAny = true;
        }
      }
    }
    while (inFlight < TRANSFER_WINDOW_SIZE && file.nextChunkToSend < file.chunks.length) {
      int chunkIndex = file.nextChunkToSend;
      file.nextChunkToSend++;
      if (file.acknowledged[chunkIndex]) {
        continue;
      }
      sendChunkByIndex(transfer, file, chunkIndex, false);
      sentAny = true;
      inFlight++;
    }
    if (!sentAny && inFlight <= 0 && file.nextChunkToSend >= file.chunks.length) {
      transfer.lastSentAt = 0L;
    }
  }

  private static void sendChunkByIndex(OutboundTransferState transfer, OutboundFileChunks file, int chunkIndex, boolean resend) {
    if (transfer == null || file == null || chunkIndex < 0 || chunkIndex >= file.chunks.length) {
      return;
    }
    sendSnapshotChunk(
      transfer.memberID,
      file.fileName,
      file.crc,
      chunkIndex,
      file.chunks.length,
      file.chunks[chunkIndex]
    );
    long now = System.currentTimeMillis();
    file.sentAt[chunkIndex] = now;
    transfer.currentChunkIndex = chunkIndex;
    transfer.lastSentAt = now;
    if (resend) {
      CFG.LOG("[HotJoin] Chunk yeniden gonderildi -> " + transfer.memberID.toString() + " file=" + file.fileName + " chunk=" + chunkIndex);
    }
  }

  private static void advanceCompletedFiles(OutboundTransferState transfer) {
    while (transfer != null && transfer.currentFileIndex < transfer.files.size()) {
      OutboundFileChunks file = transfer.files.get(transfer.currentFileIndex);
      if (file == null || file.acknowledgedCount >= file.chunks.length) {
        transfer.currentFileIndex++;
        transfer.currentChunkIndex = 0;
        continue;
      }
      return;
    }
  }

  private static void completeTransfer(OutboundTransferState transfer) {
    if (transfer == null || transfer.finished) {
      return;
    }
    transfer.finished = true;
    transfer.lastSentAt = 0L;
    outboundTransfers.remove(transfer.memberID.toString());
    sendSnapshotEnd(transfer.memberID);
  }

  private static void sendSnapshotEnd(SteamID memberID) {
    ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
    buffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_END.ordinal());
    M_Helper.writeStringToBuffer(buffer, activeSessionId);
    M_Helper.writeStringToBuffer(buffer, hostSnapshotSaveKey);
    buffer.flip();
    sendToPlayer(memberID, buffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
  }

  public static void readAccepted(ByteBuffer buffer) {
    clientSessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    activePlayerName = normalize(M_Helper.readStringFromBuffer(buffer));
    clientSnapshotSaveKey = normalize(M_Helper.readStringFromBuffer(buffer));
    buffer.getLong();
    clientReconnectFlow = buffer.hasRemaining() && M_Helper.readBoolean(buffer);
    clientIsJoiningPlayer = true;
    clientDownloadComplete = false;
    clientExpectedSnapshotFiles = 0;
    clientCompletedSnapshotFiles = 0;
    clientExpectedSnapshotChunks = 0;
    clientCompletedSnapshotChunks = 0;
    clientLastProgressPercent = -1;
    clientAssemblies.clear();
    clientCompletedSnapshotFileNames.clear();
    clientAvailableCountries.clear();
    clientSnapshotEndReceived = false;
    clientStatusText = clientReconnectFlow ? "Sunucu save dosyasi indiriliyor, eski ulkene donuluyor..." : "Sunucu save dosyasi indiriliyor...";
    CFG.LOG("[HotJoin] " + (clientReconnectFlow ? "Reconnect oyuncusu" : "Yeni oyuncu") + " kabul edildi: " + activePlayerName);
    addToastGoldSafe(clientStatusText, Images.v, 5000);
  }

  public static void readRejected(ByteBuffer buffer) {
    String reason = normalize(M_Helper.readStringFromBuffer(buffer));
    addToastErrorSafe(reason, Images.x);
    if (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null) {
      try {
        SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
      } catch (Exception ex) {
        CFG.exceptionStack(ex);
      }
    }
    setViewSafe(View.MULTIPLAYER);
  }

  public static void readStarted(ByteBuffer buffer) {
    clientSessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    String playerName = normalize(M_Helper.readStringFromBuffer(buffer));
    clientSnapshotSaveKey = normalize(M_Helper.readStringFromBuffer(buffer));
    boolean reconnectFlow = buffer.hasRemaining() && M_Helper.readBoolean(buffer);
    boolean recoveryOnlyFlow = buffer.hasRemaining() && M_Helper.readBoolean(buffer);
    clientReconnectFlow = reconnectFlow;
    clientRecoveryOnlyFlow = recoveryOnlyFlow;
    clientStatusText = recoveryOnlyFlow ? "Sync toparlama baslatildi, host save'i indiriliyor." : (reconnectFlow ? "Oyuncu yeniden baglaniyor, ulke secme lobisine donuluyor." : "Yeni oyuncu katiliyor, ulke secme lobisine donuluyor.");
    addToastGoldSafe(recoveryOnlyFlow ? "Sync toparlama baslatildi" : ((reconnectFlow ? "Oyuncu yeniden baglaniyor: " : "Yeni oyuncu katiliyor: ") + playerName), Images.v, 5000);
    if (!clientIsJoiningPlayer) {
      openLobbyForCurrentClient(clientStatusText);
    }
  }

  public static void readSnapshotBegin(ByteBuffer buffer) {
    clientSessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    clientSnapshotSaveKey = normalize(M_Helper.readStringFromBuffer(buffer));
    clientExpectedSnapshotFiles = Math.max(0, buffer.getInt());
    clientExpectedSnapshotChunks = Math.max(0, buffer.getInt());
    clientCompletedSnapshotFiles = 0;
    clientCompletedSnapshotChunks = 0;
    clientDownloadComplete = false;
    clientSnapshotEndReceived = false;
    clientAssemblies.clear();
    clientCompletedSnapshotFileNames.clear();
    clientAvailableCountries.clear();
    clientLastProgressPercent = -1;
    clearClientSnapshotFolder();
    clientStatusText = "Save dosyasi indiriliyor...";
    CFG.LOG("[HotJoin] Save indirme basladi: " + clientSnapshotSaveKey);
    updateClientDownloadProgress(true);
  }

  public static void readSnapshotChunk(ByteBuffer buffer) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
    String fileName = normalize(M_Helper.readStringFromBuffer(buffer));
    String fileCrc = normalize(M_Helper.readStringFromBuffer(buffer));
    int chunkIndex = buffer.getInt();
    int totalChunks = buffer.getInt();
    byte[] chunkBytes = readByteArray(buffer);
    if (!sessionId.equals(clientSessionId) || !saveKey.equals(clientSnapshotSaveKey)) {
      return;
    }
    try {
      if (clientCompletedSnapshotFileNames.contains(fileName)) {
        sendSnapshotAck(fileName, chunkIndex);
        return;
      }
      if (totalChunks <= 0 || chunkIndex < 0 || chunkIndex >= totalChunks) {
        throw new IllegalStateException("Invalid chunk index for " + fileName + ": " + chunkIndex + "/" + totalChunks);
      }
      SnapshotAssembly assembly = clientAssemblies.get(fileName);
      if (assembly == null) {
        assembly = new SnapshotAssembly();
        assembly.fileName = fileName;
        assembly.crc = fileCrc;
        assembly.totalChunks = totalChunks;
        assembly.chunks = new byte[totalChunks][];
        assembly.received = new boolean[totalChunks];
        clientAssemblies.put(fileName, assembly);
      }
      if (assembly.totalChunks != totalChunks || !assembly.crc.equals(fileCrc)) {
        throw new IllegalStateException("Chunk metadata mismatch for " + fileName);
      }
      if (assembly.received[chunkIndex]) {
        sendSnapshotAck(fileName, chunkIndex);
        return;
      }
      assembly.chunks[chunkIndex] = chunkBytes;
      assembly.received[chunkIndex] = true;
      assembly.receivedChunks++;
      assembly.nextChunk = Math.max(assembly.nextChunk, chunkIndex + 1);
      clientCompletedSnapshotChunks++;
      updateClientDownloadProgress(false);
      if (assembly.receivedChunks >= assembly.totalChunks) {
        byte[] bytes = joinRawChunks(assembly);
        if (!assembly.crc.equals(crc(bytes))) {
          byte[] legacyDecodedBytes = tryJoinLegacyBase64Chunks(assembly);
          if (legacyDecodedBytes == null || !assembly.crc.equals(crc(legacyDecodedBytes))) {
            throw new IllegalStateException("Checksum mismatch for " + fileName);
          }
          bytes = legacyDecodedBytes;
          CFG.LOG("[HotJoin] Legacy base64 chunk fallback kullanildi -> " + fileName);
        }
        writeClientSnapshotFile(fileName, bytes);
        clientCompletedSnapshotFiles++;
        clientCompletedSnapshotFileNames.add(fileName);
        clientAssemblies.remove(fileName);
        sendSnapshotAck(fileName, chunkIndex);
        tryFinishClientDownload();
      } else {
        sendSnapshotAck(fileName, chunkIndex);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      requestCancel();
    }
  }

  private static void writeByteArray(ByteBuffer buffer, byte[] bytes) {
    if (bytes == null) {
      buffer.putInt(0);
      return;
    }
    buffer.putInt(bytes.length);
    buffer.put(bytes);
  }

  private static byte[] readByteArray(ByteBuffer buffer) {
    int length = buffer.getInt();
    if (length < 0 || length > buffer.remaining()) {
      throw new IllegalStateException("Invalid hotjoin chunk payload length: " + length + ", remaining=" + buffer.remaining());
    }
    byte[] out = new byte[length];
    buffer.get(out);
    return out;
  }

  private static byte[] joinRawChunks(SnapshotAssembly assembly) {
    try {
      ByteArrayOutputStream output = new ByteArrayOutputStream();
      for (int i = 0; i < assembly.chunks.length; i++) {
        if (!assembly.received[i] || assembly.chunks[i] == null) {
          throw new IllegalStateException("Missing chunk for " + assembly.fileName + ": " + i);
        }
        output.write(assembly.chunks[i]);
      }
      byte[] result = output.toByteArray();
      output.close();
      return result;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      throw new IllegalStateException("Failed to join chunks for " + assembly.fileName, ex);
    }
  }

  private static byte[] tryJoinLegacyBase64Chunks(SnapshotAssembly assembly) {
    try {
      ByteArrayOutputStream output = new ByteArrayOutputStream();
      for (int i = 0; i < assembly.chunks.length; i++) {
        if (!assembly.received[i] || assembly.chunks[i] == null) {
          return null;
        }
        output.write(Base64.getDecoder().decode(assembly.chunks[i]));
      }
      byte[] result = output.toByteArray();
      output.close();
      return result;
    } catch (Exception ex) {
      CFG.LOG("[HotJoin] Legacy base64 fallback basarisiz: " + ex.getMessage());
      return null;
    }
  }

  public static void readSnapshotEnd(ByteBuffer buffer) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
    if (!sessionId.equals(clientSessionId) || !saveKey.equals(clientSnapshotSaveKey)) {
      return;
    }
    clientSnapshotEndReceived = true;
    CFG.LOG("[HotJoin] Save bitis paketi alindi, kalan dosyalar bekleniyor: " + (clientExpectedSnapshotFiles - clientCompletedSnapshotFiles));
    tryFinishClientDownload();
  }

  private static void updateClientDownloadProgress(boolean forceToast) {
    if (clientExpectedSnapshotChunks <= 0) {
      return;
    }
    int percent = Math.min(100, (int)((clientCompletedSnapshotChunks * 100L) / Math.max(1, clientExpectedSnapshotChunks)));
    clientStatusText = "Save indiriliyor... %" + percent;
    if (forceToast || percent >= clientLastProgressPercent + 10 || percent == 100) {
      clientLastProgressPercent = percent;
      addToastGoldSafe(clientStatusText, Images.v, 2500);
      CFG.LOG("[HotJoin] Save indirme ilerleme: %" + percent + " (" + clientCompletedSnapshotChunks + "/" + clientExpectedSnapshotChunks + " chunk)");
      sendDownloadProgress(percent);
    }
  }

  private static void sendDownloadProgress(int percent) {
    if (clientSessionId.length() == 0) {
      return;
    }
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_PROGRESS.ordinal());
      M_Helper.writeStringToBuffer(buffer, clientSessionId);
      buffer.putInt(percent);
      buffer.flip();
      SteamMultiManager.sendDataToHost(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendSnapshotAck(String fileName, int chunkIndex) {
    if (clientSessionId.length() == 0) {
      return;
    }
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_ACK.ordinal());
      M_Helper.writeStringToBuffer(buffer, clientSessionId);
      M_Helper.writeStringToBuffer(buffer, fileName);
      buffer.putInt(chunkIndex);
      buffer.flip();
      SteamMultiManager.sendDataToHost(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void tryFinishClientDownload() {
    if (clientDownloadComplete || !clientSnapshotEndReceived) {
      return;
    }
    if (!clientAssemblies.isEmpty()) {
      return;
    }
    if (clientCompletedSnapshotFiles < clientExpectedSnapshotFiles) {
      return;
    }
    clientDownloadComplete = true;
    clientStatusText = clientRecoveryOnlyFlow ? "Save indirildi, host yeniden baslatiyor." : "Save indirildi.";
    clientLastProgressPercent = 100;
    CFG.LOG("[HotJoin] Save gonderimi tamamlandi");
    sendSnapshotReady();
    if (clientIsJoiningPlayer) {
      openLobbyForCurrentClient(clientReconnectFlow ? "Save indirildi, eski ulkene yeniden baglaniliyor." : "Save indirildi, bos bir ulke sec.");
    }
  }

  public static void readSnapshotReady(ByteBuffer buffer, SteamID sender) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
    String checksum = normalize(M_Helper.readStringFromBuffer(buffer));
    if (!SteamMultiManager.isHost() || sender == null) {
      return;
    }
    if (!sessionId.equals(activeSessionId) || !saveKey.equals(hostSnapshotSaveKey)) {
      return;
    }
    touchHotJoinActivity();
    CFG.LOG("[HotJoin] Save hash dogrulandi -> " + sender.toString() + " | " + checksum);
    downloadCompletedPlayers.add(sender.toString());
    playerDownloadProgress.put(sender.toString(), Integer.valueOf(100));
    if (!sender.toString().equals(activePlayerId)) {
      readyPlayers.add(sender.toString());
    }
    if (sender.toString().equals(activePlayerId)) {
      if (activeReconnectFlow) {
        completeReconnectDownload(sender);
      } else {
        transition(HotJoinState.WAITING_COUNTRY_SELECTION, "new player downloaded save");
        sendAvailableCountries(sender);
      }
    } else if (state == HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD && allConnectedPlayersDownloadedSave()) {
      transition(activeRecoveryOnlyFlow ? HotJoinState.WAITING_READY : HotJoinState.WAITING_COUNTRY_SELECTION, activeRecoveryOnlyFlow ? "all players downloaded recovery save" : "all existing players downloaded save");
      if (activeRecoveryOnlyFlow && canStartFromHotJoinLobby()) {
        startFromSaveForAll();
      }
    }
    if (state == HotJoinState.WAITING_READY && (activeRecoveryOnlyFlow || selectedCountryId > 0) && allConnectedPlayersDownloadedSave() && canStartFromHotJoinLobby()) {
      startFromSaveForAll();
    }
  }

  private static void completeReconnectDownload(SteamID memberID) {
    if (activeReconnectCountryId <= 0 || !isCountryAllowed(activeReconnectCountryId)) {
      cancelHotJoin("Reconnect ulkesi artik uygun degil.", true);
      return;
    }
    selectedCountryId = activeReconnectCountryId;
    upsertPlayerAssignment(memberID, activeReconnectCountryId);
    readyPlayers.add(activePlayerId);
    transition(HotJoinState.WAITING_READY, "reconnect player restored country");
    CFG.LOG("[Reconnect] Oyuncu eski ulkesine baglandi -> " + activePlayerName + " civ=" + activeReconnectCountryId);
    M_Players.updateCivToAll();
    sendCountrySelectionResult(memberID, true, "Reconnect tamamlandi: " + Game.getCiv(activeReconnectCountryId).getCivName());
    if (allConnectedPlayersDownloadedSave() && canStartFromHotJoinLobby()) {
      startFromSaveForAll();
    }
  }

  public static void readProgress(ByteBuffer buffer, SteamID sender) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    int percent = Math.max(0, Math.min(100, buffer.getInt()));
    if (!SteamMultiManager.isHost() || sender == null || !sessionId.equals(activeSessionId)) {
      return;
    }
    touchHotJoinActivity();
    playerDownloadProgress.put(sender.toString(), Integer.valueOf(percent));
    CFG.LOG("[HotJoin] Oyuncu indirme durumu -> " + sender.toString() + ": %" + percent);
    try {
      runOnRenderThread(new Runnable() {
        public void run() {
          if (Game.menuManager.getInMultiLobby()) {
            Game.menuManager.rebuildMultiLobby();
          }
        }
      });
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readSnapshotAck(ByteBuffer buffer, SteamID sender) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    String fileName = normalize(M_Helper.readStringFromBuffer(buffer));
    int chunkIndex = buffer.getInt();
    if (!SteamMultiManager.isHost() || sender == null || !sessionId.equals(activeSessionId)) {
      return;
    }
    OutboundTransferState transfer = outboundTransfers.get(sender.toString());
    if (transfer == null || transfer.finished) {
      return;
    }
    OutboundFileChunks file = findOutboundFile(transfer, fileName);
    if (file == null || chunkIndex < 0 || chunkIndex >= file.chunks.length) {
      return;
    }
    touchHotJoinActivity();
    if (file.acknowledged[chunkIndex]) {
      sendCurrentChunk(transfer, false);
      return;
    }
    if (file.sentAt[chunkIndex] <= 0L) {
      CFG.LOG("[HotJoin] Gonderilmemis chunk ACK reddedildi -> " + sender.toString() + " file=" + fileName + " chunk=" + chunkIndex);
      return;
    }
    file.acknowledged[chunkIndex] = true;
    file.sentAt[chunkIndex] = 0L;
    file.acknowledgedCount++;
    transfer.acknowledgedChunks++;
    advanceCompletedFiles(transfer);
    sendCurrentChunk(transfer, false);
  }

  private static OutboundFileChunks findOutboundFile(OutboundTransferState transfer, String fileName) {
    if (transfer == null || fileName == null) {
      return null;
    }
    for (int i = 0; i < transfer.files.size(); i++) {
      OutboundFileChunks file = transfer.files.get(i);
      if (file != null && file.fileName.equals(fileName)) {
        return file;
      }
    }
    return null;
  }

  public static String getLobbyPlayerStatusSuffix(String playerIdString) {
    if (!isInProgress() || playerIdString == null || playerIdString.length() == 0) {
      return "";
    }
    Integer progress = playerDownloadProgress.get(playerIdString);
    if (progress != null && progress.intValue() < 100) {
      return " [HotJoin %" + progress.intValue() + "]";
    }
    if (progress != null && progress.intValue() >= 100 && activeRecoveryOnlyFlow) {
      return " [Sync hazir]";
    }
    if (progress != null && progress.intValue() >= 100 && playerIdString.equals(activePlayerId) && selectedCountryId <= 0) {
      return " [Save hazir]";
    }
    if (progress != null && progress.intValue() >= 100 && playerIdString.equals(activePlayerId)) {
      return " [Hazir]";
    }
    return "";
  }

  public static boolean toggleAllowHotJoin() {
    allowHotJoin = !allowHotJoin;
    CFG.LOG("[HotJoin] Admin allowHotJoin -> " + (allowHotJoin ? "enabled" : "disabled"));
    return allowHotJoin;
  }

  public static String getAdminSummary() {
    StringBuilder out = new StringBuilder();
    out.append("HotJoin: ").append(allowHotJoin ? "ON" : "OFF");
    out.append(" | state=").append(state.name());
    if (activeRecoveryOnlyFlow) {
      out.append(" | recovery");
    } else if (activeReconnectFlow) {
      out.append(" | reconnect");
    }
    if (hostSnapshotSaveKey.length() > 0) {
      out.append(" | save=").append(hostSnapshotSaveKey);
    }
    return out.toString();
  }

  public static String getAdminTransferSummary() {
    if (!isInProgress()) {
      return "Transfer: idle";
    }
    StringBuilder out = new StringBuilder("Transfer: ");
    if (activePlayerName.length() > 0) {
      out.append(activePlayerName).append(" | ");
    }
    out.append(downloadCompletedPlayers.size()).append("/").append(expectedDownloadPlayers.size()).append(" ready");
    if (playerDownloadProgress.size() > 0) {
      out.append(" | ");
      int added = 0;
      for (Map.Entry<String, Integer> entry : playerDownloadProgress.entrySet()) {
        if (added > 0) {
          out.append(", ");
        }
        out.append(shortPlayerName(entry.getKey())).append(" %").append(entry.getValue().intValue());
        added++;
        if (added >= 3) {
          int more = playerDownloadProgress.size() - added;
          if (more > 0) {
            out.append(", +").append(more);
          }
          break;
        }
      }
    }
    return out.toString();
  }

  public static String getAdminCountrySummary() {
    if (!isInProgress()) {
      return "Countries: locked=" + lockedCountries.size();
    }
    if (activeRecoveryOnlyFlow) {
      return "Countries: recovery keeps existing assignments";
    }
    if (selectedCountryId > 0) {
      try {
        return "Country: " + Game.getCiv(selectedCountryId).getCivName() + " selected";
      } catch (Exception ex) {
        return "Country: civ=" + selectedCountryId + " selected";
      }
    }
    return "Country: waiting selection | locked=" + lockedCountries.size();
  }

  private static String shortPlayerName(String playerId) {
    try {
      SteamID memberID = getMemberByString(playerId);
      if (memberID != null) {
        String name = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(memberID));
        if (name.length() > 0) {
          return name;
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    if (playerId == null || playerId.length() <= 6) {
      return normalize(playerId);
    }
    return playerId.substring(Math.max(0, playerId.length() - 6));
  }

  private static void sendAvailableCountries(SteamID memberID) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
      buffer.putInt(M_MessageType.HOT_JOIN_AVAILABLE_COUNTRIES.ordinal());
      M_Helper.writeStringToBuffer(buffer, activeSessionId);
      List<Integer> countries = buildAvailableCountries();
      M_Helper.writeListToBuffer(buffer, countries);
      buffer.flip();
      sendToPlayer(memberID, buffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readAvailableCountries(ByteBuffer buffer) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    if (!sessionId.equals(clientSessionId)) {
      return;
    }
    clientAvailableCountries.clear();
    clientAvailableCountries.addAll(M_Helper.readListFromBuffer(buffer));
    clientStatusText = "Lutfen bosta olan bir ulke sec.";
    addToastGoldSafe(clientStatusText, Images.v, 5000);
    CFG.LOG("[HotJoin] Bos ulkeler listesi gonderildi");
  }

  public static void handleLobbyCountrySelectionRequest(int civID, String playerIdString) {
    if (!SteamMultiManager.isHost() || !isInProgress()) {
      return;
    }
    String normalizedPlayerId = normalize(playerIdString);
    SteamID memberID = getMemberByString(normalizedPlayerId);
    if (memberID == null) {
      return;
    }
    if (!normalizedPlayerId.equals(activePlayerId)) {
      Integer lockedCiv = lockedAssignments.get(normalizedPlayerId);
      if (lockedCiv != null) {
        forcePlayerAssignment(memberID, lockedCiv.intValue());
        sendCountrySelectionResult(memberID, false, "Mevcut oyuncularin ulkeleri kilitli.");
      }
      M_Players.updateCivToAll();
      return;
    }
    if (!clientSelectionAllowed()) {
      if (civID <= 0) {
        return;
      }
      sendCountrySelectionResult(memberID, false, "Save indirme henuz tamamlanmadi.");
      return;
    }
    if (activeReconnectFlow) {
      if (civID != activeReconnectCountryId) {
        forcePlayerAssignment(memberID, activeReconnectCountryId);
        M_Players.updateCivToAll();
        sendCountrySelectionResult(memberID, false, "Reconnect rezervin eski ulkene kilitli.");
        return;
      }
      if (selectedCountryId <= 0) {
        completeReconnectDownload(memberID);
      } else {
        sendCountrySelectionResult(memberID, true, "Reconnect tamamlandi: " + Game.getCiv(activeReconnectCountryId).getCivName());
        if (allConnectedPlayersDownloadedSave() && canStartFromHotJoinLobby()) {
          startFromSaveForAll();
        }
      }
      return;
    }
    if (selectedCountryId > 0 && readyPlayers.contains(activePlayerId)) {
      forcePlayerAssignment(memberID, selectedCountryId);
      M_Players.updateCivToAll();
      sendCountrySelectionResult(memberID, civID == selectedCountryId, civID == selectedCountryId ? "Ulke secimi zaten hazir." : "Ulke secimi kilitlendi.");
      return;
    }
    if (!isCountryAllowed(civID)) {
      sendCountrySelectionResult(memberID, false, "Bu ulke secilemez.");
      return;
    }
    selectedCountryId = civID;
    upsertPlayerAssignment(memberID, civID);
    readyPlayers.add(activePlayerId);
    transition(HotJoinState.WAITING_READY, "new player selected country");
    CFG.LOG("[HotJoin] Yeni oyuncu ulke secti: " + civID);
    M_Players.updateCivToAll();
    sendCountrySelectionResult(memberID, true, "Ulke secimi kabul edildi.");
  }

  private static boolean clientSelectionAllowed() {
    return (clientSnapshotReadyOnHost() && state != HotJoinState.WAITING_NEW_PLAYER_DOWNLOAD && state != HotJoinState.SENDING_SAVE_TO_NEW_PLAYER);
  }

  private static boolean clientSnapshotReadyOnHost() {
    return downloadCompletedPlayers.contains(activePlayerId);
  }

  private static void forcePlayerAssignment(SteamID memberID, int civID) {
    for (int i = 0; i < M_Players.players.size(); i++) {
      M_Players.PlayerCiv player = M_Players.players.get(i);
      if (player.playerID.equals(memberID)) {
        player.civID = civID;
        player.inTurnID = M_Players.getTurnSeed();
        return;
      }
    }
    M_Players.players.add(new M_Players.PlayerCiv(civID, memberID));
  }

  private static void upsertPlayerAssignment(SteamID memberID, int civID) {
    forcePlayerAssignment(memberID, civID);
  }

  private static void sendCountrySelectionResult(SteamID memberID, boolean accepted, String message) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_COUNTRY_SELECTION_RESULT.ordinal());
      M_Helper.writeStringToBuffer(buffer, activeSessionId);
      M_Helper.putBoolean(buffer, accepted);
      M_Helper.writeStringToBuffer(buffer, message);
      buffer.flip();
      sendToPlayer(memberID, buffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCountrySelectionResult(ByteBuffer buffer) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    boolean accepted = M_Helper.readBoolean(buffer);
    String message = normalize(M_Helper.readStringFromBuffer(buffer));
    if (!sessionId.equals(clientSessionId)) {
      return;
    }
    clientStatusText = message;
    if (accepted) {
      addToastGoldSafe(message, Images.v, 4000);
    } else {
      addToastErrorSafe(message, Images.x);
    }
  }

  public static void readRequest(ByteBuffer buffer, SteamID sender) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    if (!SteamMultiManager.isHost() || sender == null || !sessionId.equals(activeSessionId)) {
      return;
    }
    cancelHotJoin("Istemci hot-join islemini iptal etti.", true);
  }

  public static void readSelectCountry(ByteBuffer buffer, SteamID sender) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    int civID = buffer.getInt();
    if (!SteamMultiManager.isHost() || sender == null || !sessionId.equals(activeSessionId)) {
      return;
    }
    touchHotJoinActivity();
    handleLobbyCountrySelectionRequest(civID, sender.toString());
  }

  public static void readReady(ByteBuffer buffer, SteamID sender) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    if (!SteamMultiManager.isHost() || sender == null || !sessionId.equals(activeSessionId)) {
      return;
    }
    touchHotJoinActivity();
    readyPlayers.add(sender.toString());
  }

  private static void startFromSaveForAll() {
    transition(HotJoinState.STARTING_FROM_SAVE, "starting from hotjoin save");
    try {
      SteamMultiManager.lobbyData.gameStarted = true;
      SteamMultiManager.lobbyData.saveKey = hostSnapshotSaveKey;
      SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
      if (SteamMultiManager.steamMatchmaking != null && SteamMultiManager.lobbyData.lobbyID != null) {
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "game_started", "1");
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "save_key", hostSnapshotSaveKey);
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "password", SteamMultiManager.lobbyData.password);
      }
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_COMPLETED.ordinal());
      M_Helper.writeStringToBuffer(buffer, activeSessionId);
      M_Helper.writeStringToBuffer(buffer, hostSnapshotSaveKey);
      writePlayerAssignments(buffer);
      buffer.flip();
      SteamMultiManager.sendDataToPlayers(buffer);
      CFG.LOG("[HotJoin] Oyun save'den yeniden baslatiliyor");
      LoadSaveFlow.beginMultiplayerResume(hostSnapshotSaveKey);
      setViewWithoutAnimationSafe(View.LOAD_SAVE_GAME);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      cancelHotJoin("Hot-Join save baslatilamadi.", true);
    }
  }

  public static void readCompleted(ByteBuffer buffer) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
    if (!sessionId.equals(clientSessionId)) {
      return;
    }
    SteamMultiManager.lobbyData.gameStarted = true;
    SteamMultiManager.lobbyData.saveKey = saveKey;
    readPlayerAssignments(buffer);
    CFG.LOG("[HotJoin] Oyun save'den yeniden baslatiliyor (client)");
    LoadSaveFlow.beginMultiplayerResume(saveKey);
    setViewWithoutAnimationSafe(View.LOAD_SAVE_GAME);
  }

  private static void writePlayerAssignments(ByteBuffer buffer) {
    buffer.putInt(M_Players.players.size());
    for (int i = 0; i < M_Players.players.size(); i++) {
      M_Players.PlayerCiv player = M_Players.players.get(i);
      buffer.putInt(player.civID);
      M_Helper.writeStringToBuffer(buffer, player.playerID == null ? "" : player.playerID.toString());
    }
  }

  private static void readPlayerAssignments(ByteBuffer buffer) {
    if (buffer == null || !buffer.hasRemaining()) {
      return;
    }
    try {
      int count = buffer.getInt();
      if (count < 0 || count > 64) {
        CFG.LOG("[HotJoin] Oyuncu atama paketi gecersiz: " + count);
        return;
      }
      for (int i = 0; i < count && buffer.hasRemaining(); i++) {
        int civID = buffer.getInt();
        String playerId = normalize(M_Helper.readStringFromBuffer(buffer));
        if (civID <= 0 || playerId.length() == 0) {
          continue;
        }
        SteamID memberID = playerId.equals(SteamMultiManager.playerID.toString()) ? SteamMultiManager.playerID : getMemberByString(playerId);
        if (memberID != null) {
          forcePlayerAssignment(memberID, civID);
        }
      }
      CFG.LOG("[HotJoin] Oyuncu-ulke atamalari alindi: " + count);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCancelled(ByteBuffer buffer) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    String reason = normalize(M_Helper.readStringFromBuffer(buffer));
    if (clientSessionId.length() > 0 && !sessionId.equals(clientSessionId)) {
      return;
    }
    boolean joiningPlayer = clientIsJoiningPlayer;
    CFG.LOG("[HotJoin] Hot-Join iptal edildi: " + reason);
    clearClientState();
    addToastErrorSafe(reason, Images.x);
    if (joiningPlayer) {
      try {
        if (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null) {
          SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
        }
      } catch (Exception ex) {
        CFG.exceptionStack(ex);
      }
      setViewSafe(View.MULTIPLAYER);
      return;
    }
    SteamMultiManager.lobbyData.gameStarted = true;
    returnToInGameViewSafe();
  }

  public static void readResume(ByteBuffer buffer) {
    String sessionId = normalize(M_Helper.readStringFromBuffer(buffer));
    if (clientSessionId.length() > 0 && !sessionId.equals(clientSessionId)) {
      return;
    }
    clearClientState();
    SteamMultiManager.lobbyData.gameStarted = true;
    returnToInGameViewSafe();
  }

  public static void requestCancel() {
    if (clientSessionId.length() == 0) {
      return;
    }
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_REQUEST.ordinal());
      M_Helper.writeStringToBuffer(buffer, clientSessionId);
      buffer.flip();
      SteamMultiManager.sendDataToHost(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendSnapshotReady() {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_SNAPSHOT_READY.ordinal());
      M_Helper.writeStringToBuffer(buffer, clientSessionId);
      M_Helper.writeStringToBuffer(buffer, clientSnapshotSaveKey);
      M_Helper.writeStringToBuffer(buffer, buildLocalSaveChecksum());
      buffer.flip();
      SteamMultiManager.sendDataToHost(buffer);
      CFG.LOG("[HotJoin] Save hash gonderildi");
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static String buildLocalSaveChecksum() {
    try {
      FileHandle dir = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + clientSnapshotSaveKey + "/");
      if (dir == null || !dir.exists()) {
        return "";
      }
      FileHandle[] files = dir.list();
      CRC32 crc = new CRC32();
      for (int i = 0; i < files.length; i++) {
        FileHandle file = files[i];
        if (file == null || file.isDirectory()) {
          continue;
        }
        crc.update(file.readBytes());
      }
      return Long.toHexString(crc.getValue());
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return "";
    }
  }

  public static void cancelHotJoin(String reason, boolean resumeGame) {
    CFG.LOG("[HotJoin] Hot-Join iptal edildi: " + reason);
    if (SteamMultiManager.isHost() && activeSessionId.length() > 0) {
      sendCancelledToAll(reason);
      restoreLobbyStartedState();
      if (resumeGame) {
        sendResumeToAll();
      }
      if (resumeGame) {
        returnToInGameViewSafe();
      }
      resumeSimulation();
    }
    cleanupHostSnapshot();
    clearClientState();
    transition(resumeGame ? HotJoinState.CANCELLED : HotJoinState.FAILED, reason);
    resetServerState();
  }

  private static void sendCancelledToAll(String reason) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_CANCELLED.ordinal());
      M_Helper.writeStringToBuffer(buffer, activeSessionId);
      M_Helper.writeStringToBuffer(buffer, reason);
      buffer.flip();
      SteamMultiManager.sendDataToPlayers(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendResumeToAll() {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_RESUME_GAME.ordinal());
      M_Helper.writeStringToBuffer(buffer, activeSessionId);
      buffer.flip();
      SteamMultiManager.sendDataToPlayers(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void restoreLobbyStartedState() {
    try {
      SteamMultiManager.lobbyData.gameStarted = true;
      SteamMultiManager.lobbyData.saveKey = previousLobbySaveKey;
      SteamMultiManager.lobbyData.password = previousLobbyPassword;
      if (SteamMultiManager.steamMatchmaking != null && SteamMultiManager.lobbyData.lobbyID != null) {
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "game_started", "1");
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "save_key", previousLobbySaveKey);
        SteamMultiManager.steamMatchmaking.setLobbyData(SteamMultiManager.lobbyData.lobbyID, "password", previousLobbyPassword);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void reject(SteamID memberID, String reason) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      buffer.putInt(M_MessageType.HOT_JOIN_REJECTED.ordinal());
      M_Helper.writeStringToBuffer(buffer, reason);
      buffer.flip();
      sendToPlayer(memberID, buffer, M_ReadPacket.channelMain, SteamNetworking.P2PSend.Reliable);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static List<Integer> buildAvailableCountries() {
    List<Integer> countries = new ArrayList<Integer>();
    for (int i = 1; i < Game.getCivsSize(); i++) {
      if (isCountryAllowed(i)) {
        countries.add(Integer.valueOf(i));
      }
    }
    return countries;
  }

  private static boolean isCountryAllowed(int civID) {
    if (civID <= 0 || civID >= Game.getCivsSize()) {
      return false;
    }
    if (lockedCountries.contains(Integer.valueOf(civID))) {
      return false;
    }
    if (ReconnectManager.isCountryReservedForOther(civID, activePlayerId)) {
      return false;
    }
    if (Game.getCiv(civID).getNumOfProvinces() <= 0) {
      return false;
    }
    for (int i = 0; i < M_Players.players.size(); i++) {
      M_Players.PlayerCiv player = M_Players.players.get(i);
      if (player != null && player.civID == civID && !player.playerID.toString().equals(activePlayerId)) {
        return false;
      }
    }
    return true;
  }

  private static void sendToPlayer(SteamID memberID, ByteBuffer buffer, int channel, SteamNetworking.P2PSend type) {
    if (memberID == null || buffer == null) {
      return;
    }
    try {
      SteamMultiManager.steamNetworking.sendP2PPacket(memberID, buffer, type, channel);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void runOnRenderThread(final Runnable runnable) {
    if (runnable == null) {
      return;
    }
    try {
      if (Gdx.app != null) {
        Gdx.app.postRunnable(runnable);
        return;
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    try {
      runnable.run();
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void setViewSafe(final View view) {
    runOnRenderThread(new Runnable() {
      public void run() {
        Game.menuManager.setViewID(view);
      }
    });
  }

  private static void setViewWithoutAnimationSafe(final View view) {
    runOnRenderThread(new Runnable() {
      public void run() {
        Game.menuManager.setViewIDWithoutAnimation(view);
      }
    });
  }

  private static void addToastGoldSafe(final String message, final int image, final int duration) {
    runOnRenderThread(new Runnable() {
      public void run() {
        Game.menuManager.addToastGold(message, image, duration);
      }
    });
  }

  private static void addToastErrorSafe(final String message, final int image) {
    runOnRenderThread(new Runnable() {
      public void run() {
        Game.menuManager.addToast_Error(message, image);
      }
    });
  }

  private static void returnToInGameViewSafe() {
    runOnRenderThread(new Runnable() {
      public void run() {
        Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
        Game.menuManager.setOrderOfMenu_InGame();
      }
    });
  }

  private static List<SteamID> getLobbyMembers() {
    List<SteamID> members = new ArrayList<SteamID>();
    try {
      int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
      for (int i = 0; i < numPlayers; i++) {
        members.add(SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, i));
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return members;
  }

  private static SteamID getMemberByString(String playerIdString) {
    List<SteamID> members = getLobbyMembers();
    for (int i = 0; i < members.size(); i++) {
      SteamID memberID = members.get(i);
      if (memberID != null && playerIdString.equals(memberID.toString())) {
        return memberID;
      }
    }
    return null;
  }

  private static byte[][] split(byte[] bytes) {
    int total = Math.max(1, (int)Math.ceil(bytes.length / (double)SAVE_CHUNK_SIZE));
    byte[][] chunks = new byte[total][];
    for (int i = 0; i < total; i++) {
      int start = i * SAVE_CHUNK_SIZE;
      int end = Math.min(bytes.length, start + SAVE_CHUNK_SIZE);
      int length = Math.max(0, end - start);
      byte[] chunk = new byte[length];
      if (length > 0) {
        System.arraycopy(bytes, start, chunk, 0, length);
      }
      chunks[i] = chunk;
    }
    return chunks;
  }

  private static String crc(byte[] bytes) {
    CRC32 crc = new CRC32();
    crc.update(bytes);
    return Long.toHexString(crc.getValue());
  }

  private static void writeClientSnapshotFile(String fileName, byte[] bytes) {
    if (SNAPSHOT_BUNDLE_FILE.equals(fileName)) {
      extractClientSnapshotBundle(bytes);
      return;
    }
    String path = "saves/" + Game.map.getFile_ActiveMap_Path() + clientSnapshotSaveKey + "/" + fileName;
    FileManager.getSaveType(path).writeBytes(bytes, false);
  }

  private static void extractClientSnapshotBundle(byte[] bytes) {
    try {
      ZipInputStream zip = new ZipInputStream(new ByteArrayInputStream(bytes));
      ZipEntry entry = zip.getNextEntry();
      byte[] buffer = new byte[8192];
      while (entry != null) {
        if (!entry.isDirectory()) {
          String entryName = normalize(entry.getName());
          if (!isSafeSnapshotEntryName(entryName)) {
            throw new IllegalStateException("Unsafe snapshot bundle entry: " + entryName);
          }
          ByteArrayOutputStream out = new ByteArrayOutputStream();
          int read = zip.read(buffer);
          while (read >= 0) {
            if (read > 0) {
              out.write(buffer, 0, read);
            }
            read = zip.read(buffer);
          }
          String path = "saves/" + Game.map.getFile_ActiveMap_Path() + clientSnapshotSaveKey + "/" + entryName;
          FileManager.getSaveType(path).writeBytes(out.toByteArray(), false);
          out.close();
        }
        zip.closeEntry();
        entry = zip.getNextEntry();
      }
      zip.close();
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      throw new IllegalStateException("Failed to extract snapshot bundle", ex);
    }
  }

  private static boolean isSafeSnapshotEntryName(String name) {
    if (name == null || name.length() == 0) {
      return false;
    }
    return name.indexOf("..") < 0 && name.indexOf('/') < 0 && name.indexOf('\\') < 0 && name.indexOf(':') < 0;
  }

  private static void clearClientSnapshotFolder() {
    if (clientSnapshotSaveKey.length() == 0) {
      return;
    }
    try {
      SaveGameManager.deleteSavedGame(clientSnapshotSaveKey, false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void cleanupHostSnapshot() {
    if (hostSnapshotSaveKey.length() == 0) {
      return;
    }
    try {
      SaveGameManager.deleteSavedGame(hostSnapshotSaveKey, false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    previousSaveKey = "";
  }

  private static void resetServerState() {
    activeSessionId = "";
    activePlayerId = "";
    activePlayerName = "";
    activeSteamID = null;
    hostSnapshotSaveKey = "";
    previousLobbySaveKey = "";
    previousLobbyPassword = "";
    selectedCountryId = -1;
    activeReconnectFlow = false;
    activeReconnectCountryId = -1;
    activeRecoveryOnlyFlow = false;
    lockedAssignments.clear();
    lockedCountries.clear();
    expectedDownloadPlayers.clear();
    downloadCompletedPlayers.clear();
    readyPlayers.clear();
    playerDownloadProgress.clear();
    outboundTransfers.clear();
    stateStartedAt = 0L;
    pausedByHotJoin = false;
    previousPlayState = true;
  }

  private static void clearClientState() {
    clientSessionId = "";
    clientSnapshotSaveKey = "";
    clientStatusText = "";
    clientIsJoiningPlayer = false;
    clientReconnectFlow = false;
    clientRecoveryOnlyFlow = false;
    clientDownloadComplete = false;
    clientSnapshotEndReceived = false;
    clientExpectedSnapshotFiles = 0;
    clientCompletedSnapshotFiles = 0;
    clientExpectedSnapshotChunks = 0;
    clientCompletedSnapshotChunks = 0;
    clientLastProgressPercent = -1;
    clientAvailableCountries.clear();
    clientAssemblies.clear();
    clientCompletedSnapshotFileNames.clear();
  }

  private static void openLobbyForCurrentClient(String message) {
    try {
      final String toastMessage = message;
      SteamMultiManager.lobbyData.gameStarted = false;
      runOnRenderThread(new Runnable() {
        public void run() {
          Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_LOBBY);
          Game.menuManager.rebuildMultiLobby();
          Game.menuManager.rebuildNewGameCiv_MultiLobby();
          Game.menuManager.addToastGold(toastMessage, Images.v, 5000);
        }
      });
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void completeLocalResume(String saveKey) {
    SteamMultiManager.lobbyData.gameStarted = true;
    SteamMultiManager.lobbyData.saveKey = saveKey;
    applyLocalPlayerAssignmentAfterResume();
    clearClientState();
    transition(HotJoinState.COMPLETED, "local save load completed");
    if (SteamMultiManager.isHost()) {
      if (activeReconnectFlow) {
        ReconnectManager.completeReconnect(activePlayerId);
      }
      resumeSimulation();
      resetServerState();
    }
  }

  private static void applyLocalPlayerAssignmentAfterResume() {
    try {
      SteamMultiManager.updatePlayerID();
      M_Players.PlayerCiv localPlayer = M_Players.getPlayerBySteamID(SteamMultiManager.playerID);
      if (localPlayer != null && localPlayer.civID > 0 && localPlayer.civID < Game.getCivsSize()) {
        Game.player.iCivID = localPlayer.civID;
        LoadSavedGameManager.playerKey = Game.getCiv(localPlayer.civID).getCivTag();
        try {
          Game.player.currSituation.buildPlayerLegaciesLVL(localPlayer.civID);
          Game.player.currSituation.updateCurrentSituation(localPlayer.civID);
        } catch (Exception ex) {
          CFG.exceptionStack(ex);
        }
        if (Game.getCiv(localPlayer.civID).getCapitalProvinceID() >= 0) {
          Game.mapCoords.centerToProvinceID(Game.getCiv(localPlayer.civID).getCapitalProvinceID());
        }
        CFG.LOG("[HotJoin] Local oyuncu ulkesi uygulandi -> civ=" + localPlayer.civID);
      } else {
        CFG.LOG("[HotJoin] Local oyuncu atamasi bulunamadi, mevcut civ korunuyor: " + Game.player.iCivID);
      }
      Game.clearActiveArmy();
      Game.hoveredArmy.iProvinceID = -1;
      try {
        Game.menuManager.setVisibleInGame_ProvinceArmy(false);
      } catch (Exception ex) {
        CFG.exceptionStack(ex);
      }
      try {
        Game.menuManager.rebuildInGame_Right();
      } catch (Exception ex) {
        CFG.exceptionStack(ex);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
