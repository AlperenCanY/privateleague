package aoc.kingdoms.lukasz.jakowski.Steam.Multi;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.province.Province;
import aoc.kingdoms.lukasz.textures.Images;
import com.codedisaster.steamworks.SteamID;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;

public class DesyncDetector {
  public static boolean enabled = true;
  public static boolean autoRecoverWithHotJoinSave = true;
  public static final long DEFAULT_CHECK_INTERVAL_MS = 60000L;
  public static long checkIntervalMs = DEFAULT_CHECK_INTERVAL_MS;
  private static final long WARNING_COOLDOWN_MS = 20000L;
  private static final int MISMATCHES_BEFORE_WARNING = 2;
  private static final int MISMATCHES_BEFORE_RECOVERY = 3;

  private static int checkId = 0;
  private static int lastCheckTurn = -1;
  private static long lastCheckSentAt = 0L;
  private static long gameStartedAt = 0L;
  private static long lastHostChecksum = 0L;
  private static int lastRecoveryCheckId = -1;
  private static final Map<String, Integer> mismatchCounts = new HashMap<String, Integer>();
  private static final Map<String, Integer> turnMismatchCounts = new HashMap<String, Integer>();
  private static final Map<String, Long> lastWarningAt = new HashMap<String, Long>();

  private static String normalize(String value) {
    return (value == null) ? "" : value;
  }

  public static void clear() {
    checkId = 0;
    lastCheckTurn = -1;
    lastCheckSentAt = 0L;
    gameStartedAt = 0L;
    lastHostChecksum = 0L;
    lastRecoveryCheckId = -1;
    mismatchCounts.clear();
    turnMismatchCounts.clear();
    lastWarningAt.clear();
  }

  public static void update() {
    if (!enabled || HotJoinManager.isInProgress()) {
      return;
    }
    try {
      if (M_StartGame.isStartInProgress()) {
        return;
      }
      if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null || !SteamMultiManager.lobbyData.gameStarted) {
        return;
      }
      if (!SteamMultiManager.isHost()) {
        return;
      }
      long now = System.currentTimeMillis();
      if (gameStartedAt <= 0L || now - gameStartedAt < 15000L) {
        return;
      }
      if (lastCheckSentAt > 0L && now - lastCheckSentAt < checkIntervalMs) {
        return;
      }
      sendCheckRequest();
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendCheckRequest() {
    checkId++;
    lastCheckTurn = Game_Calendar.TURN_ID;
    lastHostChecksum = buildChecksum();
    lastCheckSentAt = System.currentTimeMillis();
    ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
    buffer.putInt(M_MessageType.DESYNC_CHECK_REQUEST.ordinal());
    buffer.putInt(checkId);
    buffer.putInt(lastCheckTurn);
    buffer.putLong(lastHostChecksum);
    M_Helper.writeStringToBuffer(buffer, buildDetail());
    buffer.flip();
    SteamMultiManager.sendDataToPlayers(buffer);
    CFG.LOG("[Desync] Check gonderildi id=" + checkId + " turn=" + lastCheckTurn + " checksum=" + Long.toHexString(lastHostChecksum));
  }

  public static void readCheckRequest(ByteBuffer buffer) {
    int incomingCheckId = buffer.getInt();
    int hostTurn = buffer.getInt();
    buffer.getLong();
    M_Helper.readStringFromBuffer(buffer);
    if (!enabled || SteamMultiManager.isHost()) {
      return;
    }
    try {
      long localChecksum = buildChecksum();
      ByteBuffer response = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
      response.putInt(M_MessageType.DESYNC_CHECK_RESPONSE.ordinal());
      response.putInt(incomingCheckId);
      response.putInt(hostTurn);
      response.putInt(Game_Calendar.TURN_ID);
      response.putLong(localChecksum);
      M_Helper.writeStringToBuffer(response, buildDetail());
      response.flip();
      SteamMultiManager.sendDataToHost(response);
      CFG.LOG("[Desync] Check cevaplandi id=" + incomingCheckId + " hostTurn=" + hostTurn + " localTurn=" + Game_Calendar.TURN_ID + " checksum=" + Long.toHexString(localChecksum));
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCheckResponse(ByteBuffer buffer, SteamID sender) {
    int incomingCheckId = buffer.getInt();
    int hostTurn = buffer.getInt();
    int clientTurn = buffer.getInt();
    long clientChecksum = buffer.getLong();
    String detail = normalize(M_Helper.readStringFromBuffer(buffer));
    if (!enabled || !SteamMultiManager.isHost() || sender == null || incomingCheckId != checkId || hostTurn != lastCheckTurn) {
      return;
    }
    String senderId = sender.toString();
    if (clientTurn != lastCheckTurn) {
      int count = increment(turnMismatchCounts, senderId);
      CFG.LOG("[Desync] Turn farki -> " + senderId + " hostTurn=" + lastCheckTurn + " clientTurn=" + clientTurn + " count=" + count + " detail=" + detail);
      if (count >= 3) {
        warnAll(sender, "Turn farki algilandi", lastHostChecksum, clientChecksum, count);
        triggerRecovery(sender, "Turn farki algilandi", count);
      }
      return;
    }
    turnMismatchCounts.remove(senderId);
    if (clientChecksum == lastHostChecksum) {
      mismatchCounts.remove(senderId);
      CFG.LOG("[Desync] OK -> " + senderId + " checksum=" + Long.toHexString(clientChecksum));
      return;
    }
    int mismatchCount = increment(mismatchCounts, senderId);
    CFG.LOG("[Desync] MISMATCH -> " + senderId + " count=" + mismatchCount + " host=" + Long.toHexString(lastHostChecksum) + " client=" + Long.toHexString(clientChecksum) + " detail=" + detail);
    if (mismatchCount >= MISMATCHES_BEFORE_WARNING) {
      warnAll(sender, "Sync riski algilandi", lastHostChecksum, clientChecksum, mismatchCount);
    }
    if (mismatchCount >= MISMATCHES_BEFORE_RECOVERY) {
      triggerRecovery(sender, "Sync riski algilandi", mismatchCount);
    }
  }

  public static void readWarning(ByteBuffer buffer) {
    String playerName = normalize(M_Helper.readStringFromBuffer(buffer));
    String reason = normalize(M_Helper.readStringFromBuffer(buffer));
    String hostChecksum = normalize(M_Helper.readStringFromBuffer(buffer));
    String clientChecksum = normalize(M_Helper.readStringFromBuffer(buffer));
    int count = buffer.getInt();
    String message = reason + ": " + playerName + " (" + count + "x)";
    CFG.LOG("[Desync] Warning alindi -> " + message + " host=" + hostChecksum + " client=" + clientChecksum);
    Game.menuManager.addToast_Error(message, Images.x);
  }

  public static boolean toggleEnabled() {
    enabled = !enabled;
    CFG.LOG("[Desync] Admin toggle -> " + (enabled ? "enabled" : "disabled"));
    return enabled;
  }

  public static boolean toggleAutoRecovery() {
    autoRecoverWithHotJoinSave = !autoRecoverWithHotJoinSave;
    CFG.LOG("[Desync] Admin auto recovery -> " + (autoRecoverWithHotJoinSave ? "enabled" : "disabled"));
    return autoRecoverWithHotJoinSave;
  }

  public static long cycleCheckIntervalMs() {
    if (checkIntervalMs < 60000L) {
      checkIntervalMs = 60000L;
    } else if (checkIntervalMs < 120000L) {
      checkIntervalMs = 120000L;
    } else {
      checkIntervalMs = 30000L;
    }
    CFG.LOG("[Desync] Admin check interval -> " + (checkIntervalMs / 1000L) + "s");
    return checkIntervalMs;
  }

  public static boolean forceCheckNow() {
    if (!enabled || !SteamMultiManager.isHost() || HotJoinManager.isInProgress() || M_StartGame.isStartInProgress()) {
      return false;
    }
    if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null || !SteamMultiManager.lobbyData.gameStarted) {
      return false;
    }
    sendCheckRequest();
    return true;
  }

  public static void markGameStarted() {
    gameStartedAt = System.currentTimeMillis();
    lastCheckSentAt = gameStartedAt;
    CFG.LOG("[Desync] Baslangic bekleme aktif: 15s");
  }

  public static String getIntervalLabel() {
    long seconds = Math.max(1L, checkIntervalMs / 1000L);
    if (seconds % 60L == 0L) {
      return (seconds / 60L) + "m";
    }
    return seconds + "s";
  }

  public static String getAdminSummary() {
    return "Desync: " + (enabled ? "ON" : "OFF") + " | autoRecovery=" + (autoRecoverWithHotJoinSave ? "ON" : "OFF") + " | interval=" + getIntervalLabel() + " | check=#" + checkId + " | risks=" + mismatchCounts.size();
  }

  private static void warnAll(SteamID sender, String reason, long hostChecksum, long clientChecksum, int count) {
    String senderId = sender.toString();
    long now = System.currentTimeMillis();
    Long lastWarn = lastWarningAt.get(senderId);
    if (lastWarn != null && now - lastWarn.longValue() < WARNING_COOLDOWN_MS) {
      return;
    }
    lastWarningAt.put(senderId, Long.valueOf(now));
    String playerName = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(sender));
    ByteBuffer warning = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
    warning.putInt(M_MessageType.DESYNC_WARNING.ordinal());
    M_Helper.writeStringToBuffer(warning, playerName);
    M_Helper.writeStringToBuffer(warning, reason);
    M_Helper.writeStringToBuffer(warning, Long.toHexString(hostChecksum));
    M_Helper.writeStringToBuffer(warning, Long.toHexString(clientChecksum));
    warning.putInt(count);
    warning.flip();
    SteamMultiManager.sendDataToPlayers(warning);
    Game.menuManager.addToast_Error(reason + ": " + playerName, Images.x);
    CFG.LOG("[Desync] Warning yayinlandi -> " + playerName + " reason=" + reason + " count=" + count);
  }

  private static void triggerRecovery(SteamID sender, String reason, int count) {
    if (!autoRecoverWithHotJoinSave || lastRecoveryCheckId == checkId || HotJoinManager.isInProgress()) {
      return;
    }
    lastRecoveryCheckId = checkId;
    String playerName = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(sender));
    String recoveryReason = reason + ": " + playerName + " (" + count + "x)";
    CFG.LOG("[Desync] HotJoin save-lobby recovery deneniyor -> " + recoveryReason);
    if (!HotJoinManager.startDesyncRecovery(recoveryReason)) {
      CFG.LOG("[Desync] Recovery baslatilamadi -> " + recoveryReason);
    }
  }

  private static int increment(Map<String, Integer> map, String key) {
    Integer current = map.get(key);
    int next = (current == null) ? 1 : current.intValue() + 1;
    map.put(key, Integer.valueOf(next));
    return next;
  }

  private static String buildDetail() {
    return "turn=" + Game_Calendar.TURN_ID + ",date=" + Game_Calendar.currentDay + "/" + Game_Calendar.currentMonth + "/" + Game_Calendar.currentYear;
  }

  public static long buildChecksum() {
    CRC32 crc = new CRC32();
    try {
      updateInt(crc, Game_Calendar.TURN_ID);
      updateInt(crc, Game_Calendar.TURN_ID_HOST);
      updateInt(crc, Game_Calendar.currentDay);
      updateInt(crc, Game_Calendar.currentMonth);
      updateInt(crc, Game_Calendar.currentYear);
      updateInt(crc, Game_Calendar.HOUR);
      updatePlayers(crc);
      updateCivilizations(crc);
      updateProvinces(crc);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return crc.getValue();
  }

  private static void updatePlayers(CRC32 crc) {
    List<String> playerRows = new ArrayList<String>();
    for (int i = 0; i < M_Players.players.size(); i++) {
      M_Players.PlayerCiv player = M_Players.players.get(i);
      if (player == null || player.playerID == null) {
        continue;
      }
      playerRows.add(player.playerID.toString() + ":" + player.civID + ":" + player.inTurnID);
    }
    Collections.sort(playerRows);
    updateInt(crc, playerRows.size());
    for (int i = 0; i < playerRows.size(); i++) {
      updateString(crc, playerRows.get(i));
    }
  }

  private static void updateCivilizations(CRC32 crc) {
    updateInt(crc, Game.getCivsSize());
    for (int i = 1; i < Game.getCivsSize(); i++) {
      Civilization civ = Game.getCiv(i);
      if (civ == null) {
        updateInt(crc, -1);
        continue;
      }
      updateInt(crc, i);
      updateInt(crc, civ.getNumOfProvinces());
      updateInt(crc, civ.getCapitalProvinceID());
      updateInt(crc, civ.iIdeologyID);
      updateInt(crc, civ.iGroupID);
      updateInt(crc, civ.iRegiments);
      updateScaled(crc, civ.fGold, 100.0F);
      updateScaled(crc, civ.fLegacy, 100.0F);
      updateLong(crc, Math.round(civ.fManpower));
      updateScaled(crc, civ.fDiplomacy, 100.0F);
      for (int p = 0; p < civ.getNumOfProvinces(); p++) {
        updateInt(crc, civ.getProvinceID(p));
      }
    }
  }

  private static void updateProvinces(CRC32 crc) {
    int size = Game.getProvincesSize();
    updateInt(crc, size);
    for (int i = 0; i < size; i++) {
      Province province = Game.getProvince(i);
      if (province == null) {
        updateInt(crc, -1);
        continue;
      }
      updateInt(crc, province.getCivID());
      updateInt(crc, province.isOccupied() ? 1 : 0);
      updateInt(crc, province.getArmySize());
      updateInt(crc, province.getInfrastructure());
      updateScaled(crc, province.getEconomy(), 10.0F);
      updateScaled(crc, province.getManpower(), 10.0F);
      updateScaled(crc, province.getTaxEfficiency(), 10.0F);
      updateScaled(crc, province.getGrowthRate(), 10.0F);
    }
  }

  private static void updateScaled(CRC32 crc, float value, float scale) {
    updateInt(crc, Math.round(value * scale));
  }

  private static void updateLong(CRC32 crc, long value) {
    updateInt(crc, (int)(value & 0xFFFFFFFFL));
    updateInt(crc, (int)((value >>> 32) & 0xFFFFFFFFL));
  }

  private static void updateInt(CRC32 crc, int value) {
    crc.update(value & 255);
    crc.update((value >>> 8) & 255);
    crc.update((value >>> 16) & 255);
    crc.update((value >>> 24) & 255);
  }

  private static void updateString(CRC32 crc, String value) {
    String normalized = normalize(value);
    updateInt(crc, normalized.length());
    for (int i = 0; i < normalized.length(); i++) {
      updateInt(crc, normalized.charAt(i));
    }
  }
}
