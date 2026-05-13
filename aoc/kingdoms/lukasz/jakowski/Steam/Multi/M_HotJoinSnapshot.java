package aoc.kingdoms.lukasz.jakowski.Steam.Multi;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
import aoc.kingdoms.lukasz.menu.View;
import com.badlogic.gdx.files.FileHandle;
import com.codedisaster.steamworks.SteamID;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class M_HotJoinSnapshot {
  private static final int CHUNK_SIZE = 180000;
  private static final int MAX_SNAPSHOT_FILES = 512;
  private static final int MAX_CHUNKS_PER_FILE = 1024;
  private static final int MAX_FILE_BYTES = 134217728;
  private static final long MAX_SNAPSHOT_BYTES = 536870912L;
  private static final String[] SAVE_FILE_NAMES = new String[] {
    "Details.json",
    "Provinces_Data.json",
    "Provinces_Data2.json",
    "Provinces_Data3.json",
    "Provinces_Data4.json",
    "Provinces_Data5.json",
    "Provinces_Data6.json",
    "Provinces_Data7.json",
    "Provinces_Data8.json",
    "Provinces_Data9.json",
    "Provinces_Data10.json",
    "Provinces_Population.json",
    "Vassals.json",
    "Relations.json",
    "Relations2.json",
    "Alliances.json",
    "Rivals.json",
    "RelationsImprove.json",
    "RelationsDamage.json",
    "Defensive.json",
    "Trcues.json",
    "NonAggression.json",
    "MilitaryAccess.json",
    "Guarantee.json",
    "Wars.json",
    "Provinces_BuildingsConstruction.json",
    "Provinces_InvestEconomy.json",
    "Provinces_InvestTax.json",
    "Provinces_InvestManpower.json",
    "Provinces_InvestGrowth.json",
    "Provinces_InvestInfrastructure.json",
    "Provinces_CoreCreation.json",
    "Provinces_Conversion.json",
    "Provinces_WonderConstruction.json",
    "NukesProduction.json",
    "UnlockedTechnologies.json",
    "ResearchProgress.json",
    "Laws.json",
    "RecruitArmy.json",
    "RecruitArmyCreate.json",
    "Advantages.json",
    "Plagues.json",
    "Provinces_Plagues.json",
    "Rulers.json",
    "RulersBonuses.json",
    "AdvisorAdministration.json",
    "AdvisorAdministrationBonuses.json",
    "AdvisorEconomy.json",
    "AdvisorEconomyBonuses.json",
    "AdvisorInnovation.json",
    "AdvisorInnovationBonuses.json",
    "AdvisorMilitary.json",
    "AdvisorMilitaryBonuses.json",
    "GeneralsNotAssigned.json",
    "EventsData.json",
    "EventsData2.json",
    "EventsData3.json",
    "Civs.json",
    "Civs2.json",
    "Civs3.json",
    "Civs4.json",
    "BonusesTemp.json",
    "EventsVariables.json",
    "EventsVariables2.json",
    "GoldenAge.json",
    "Loans.json",
    "Legacies.json",
    "MoveUnits.json",
    "RebelsMoveUnits.json",
    "Rebels.json",
    "Battles.json",
    "PlayerData.json",
    "PlayerStats.json",
    "PlayerStats2.json",
    "PlayerStats3.json",
    "AllianceSpecial.json",
    "AI_Merge.json",
    "AI_CreateNewArmy.json",
    "AI_Diplomacy.json",
    "AI_Budget.json"
  };
  private static String incomingSaveKey = "";
  private static int expectedFiles = 0;
  private static int receivedFiles = 0;
  private static long receivedBytes = 0L;
  private static final Map<String, IncomingFileState> incomingFiles = new HashMap<>();
  private static final Set<String> receivedFileNames = new HashSet<>();

  private static class IncomingFileState {
    ByteArrayOutputStream output = new ByteArrayOutputStream();
    int expectedChunks = 0;
    int receivedChunks = 0;
    int receivedBytes = 0;
  }

  private static String normalize(String value) {
    return (value == null) ? "" : value;
  }

  private static void clearIncomingSnapshotState() {
    incomingSaveKey = "";
    expectedFiles = 0;
    receivedFiles = 0;
    receivedBytes = 0L;
    incomingFiles.clear();
    receivedFileNames.clear();
  }

  private static boolean isSafeSaveKey(String value) {
    if (value == null || value.length() == 0 || value.length() > 128) {
      return false;
    }
    if (value.equals(".") || value.equals("..") || value.indexOf("..") >= 0) {
      return false;
    }
    for (int i = 0; i < value.length(); i++) {
      char c = value.charAt(i);
      if (Character.isISOControl(c) || c == '/' || c == '\\' || c == ':' || c == '*' || c == '?' || c == '"' || c == '<' || c == '>' || c == '|') {
        return false;
      }
    }
    return true;
  }

  private static boolean isSafePlainFileName(String value) {
    if (value == null || value.length() == 0 || value.length() > 96) {
      return false;
    }
    if (value.equals(".") || value.equals("..") || value.indexOf("..") >= 0) {
      return false;
    }
    for (int i = 0; i < value.length(); i++) {
      char c = value.charAt(i);
      if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '_' || c == '.')) {
        return false;
      }
    }
    return value.endsWith(".json");
  }

  private static boolean isIndexedSaveFile(String fileName, String prefix) {
    if (!fileName.startsWith(prefix) || !fileName.endsWith(".json")) {
      return false;
    }
    int begin = prefix.length();
    int end = fileName.length() - ".json".length();
    if (begin >= end) {
      return false;
    }
    for (int i = begin; i < end; i++) {
      char c = fileName.charAt(i);
      if (c < '0' || c > '9') {
        return false;
      }
    }
    return true;
  }

  private static boolean isAllowedSaveFileName(String fileName) {
    if (!isSafePlainFileName(fileName)) {
      return false;
    }
    if (isIndexedSaveFile(fileName, "Provinces_Buildings_") || isIndexedSaveFile(fileName, "Provinces_Armies_")) {
      return true;
    }
    for (int i = 0; i < SAVE_FILE_NAMES.length; i++) {
      if (SAVE_FILE_NAMES[i].equals(fileName)) {
        return true;
      }
    }
    return false;
  }

  private static boolean isSnapshotSenderTrusted(SteamID sender) {
    try {
      if (sender == null || SteamMultiManager.steamMatchmaking == null || SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null) {
        return false;
      }
      SteamID owner = SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID);
      return owner != null && sender.equals(owner);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      return false;
    }
  }

  private static String getSaveFolderPath(String saveKey) {
    return "saves/" + Game.map.getFile_ActiveMap_Path() + saveKey;
  }

  private static FileHandle getSaveFolder(String saveKey) {
    return FileManager.getSaveType(getSaveFolderPath(saveKey));
  }

  private static void ensureSaveListed(String saveKey) {
    try {
      String listPath = "saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt";
      FileHandle fileList = FileManager.getSaveType(listPath);
      String content = fileList.exists() ? fileList.readString() : "";
      String tag = saveKey + ";";
      if (content.indexOf(tag) < 0) {
        StringBuilder updatedContent = new StringBuilder(content);
        updatedContent.append(saveKey);
        updatedContent.append(';');
        fileList.writeString(updatedContent.toString(), false);
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void requestSnapshot(String saveKey) {
    try {
      saveKey = normalize(saveKey);
      if (!isSafeSaveKey(saveKey)) {
        return;
      }
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
      buffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_REQUEST.ordinal());
      M_Helper.writeStringToBuffer(buffer, saveKey);
      buffer.flip();
      SteamMultiManager.sendDataToHost_Command(buffer);
      Game.menuManager.addToastGold("Receiving Hotjoin Snapshot", aoc.kingdoms.lukasz.textures.Images.world);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readRequest(SteamID sender, ByteBuffer buffer) {
    try {
      if (!SteamMultiManager.isHost()) {
        return;
      }
      String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
      if (!isSafeSaveKey(saveKey)) {
        return;
      }
      if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.saveKey == null || !saveKey.equals(SteamMultiManager.lobbyData.saveKey)) {
        return;
      }
      sendSnapshotToPlayer(sender, saveKey);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  private static void sendSnapshotBegin(SteamID target, String saveKey, int fileCount) {
    ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
    buffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_BEGIN.ordinal());
    M_Helper.writeStringToBuffer(buffer, saveKey);
    buffer.putInt(fileCount);
    buffer.flip();
    SteamMultiManager.sendDataToPlayer_Large(buffer, target);
  }

  private static void sendSnapshotComplete(SteamID target, String saveKey) {
    ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
    buffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_COMPLETE.ordinal());
    M_Helper.writeStringToBuffer(buffer, saveKey);
    buffer.flip();
    SteamMultiManager.sendDataToPlayer_Large(buffer, target);
  }

  private static void sendSnapshotFileChunk(SteamID target, String saveKey, String fileName, int chunkIndex, int totalChunks, byte[] data, int offset, int length) {
    int capacity = 4 + M_Helper.calculateStringSize(saveKey) + M_Helper.calculateStringSize(fileName) + 12 + 4 + length;
    ByteBuffer buffer = ByteBuffer.allocateDirect(Math.max(capacity, 64));
    buffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_FILE_CHUNK.ordinal());
    M_Helper.writeStringToBuffer(buffer, saveKey);
    M_Helper.writeStringToBuffer(buffer, fileName);
    buffer.putInt(chunkIndex);
    buffer.putInt(totalChunks);
    buffer.putInt(length);
    buffer.put(data, offset, length);
    buffer.flip();
    SteamMultiManager.sendDataToPlayer_Large(buffer, target);
  }

  private static void sendSnapshotToPlayer(SteamID target, String saveKey) {
    try {
      if (!isSafeSaveKey(saveKey)) {
        return;
      }
      FileHandle saveFolder = FileManager.loadFile(getSaveFolderPath(saveKey));
      if (!saveFolder.exists() || !saveFolder.isDirectory()) {
        return;
      }
      FileHandle[] files = saveFolder.list();
      int fileCount = 0;
      for (int i = 0; i < files.length; i++) {
        if (files[i] != null && !files[i].isDirectory() && isAllowedSaveFileName(files[i].name())) {
          fileCount++;
        }
      }
      if (fileCount <= 0 || fileCount > MAX_SNAPSHOT_FILES) {
        return;
      }
      sendSnapshotBegin(target, saveKey, fileCount);
      for (int i = 0; i < files.length; i++) {
        FileHandle file = files[i];
        if (file == null || file.isDirectory() || !isAllowedSaveFileName(file.name())) {
          continue;
        }
        byte[] bytes = file.readBytes();
        int totalChunks = Math.max(1, (bytes.length + CHUNK_SIZE - 1) / CHUNK_SIZE);
        for (int chunkIndex = 0; chunkIndex < totalChunks; chunkIndex++) {
          int offset = chunkIndex * CHUNK_SIZE;
          int length = Math.min(CHUNK_SIZE, bytes.length - offset);
          sendSnapshotFileChunk(target, saveKey, file.name(), chunkIndex, totalChunks, bytes, offset, length);
        }
      }
      sendSnapshotComplete(target, saveKey);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readBegin(SteamID sender, ByteBuffer buffer) {
    try {
      if (!isSnapshotSenderTrusted(sender)) {
        return;
      }
      String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
      int fileCount = buffer.getInt();
      if (!isSafeSaveKey(saveKey) || fileCount <= 0 || fileCount > MAX_SNAPSHOT_FILES) {
        clearIncomingSnapshotState();
        return;
      }
      incomingSaveKey = saveKey;
      expectedFiles = fileCount;
      receivedFiles = 0;
      receivedBytes = 0L;
      incomingFiles.clear();
      receivedFileNames.clear();
      FileHandle dir = getSaveFolder(incomingSaveKey);
      try {
        if (dir.exists()) {
          dir.deleteDirectory();
        }
      } catch (Exception exception) {}
      dir.mkdirs();
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readFileChunk(SteamID sender, ByteBuffer buffer) {
    try {
      if (!isSnapshotSenderTrusted(sender)) {
        return;
      }
      String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
      String fileName = normalize(M_Helper.readStringFromBuffer(buffer));
      int chunkIndex = buffer.getInt();
      int totalChunks = buffer.getInt();
      int length = buffer.getInt();
      if (!isSafeSaveKey(saveKey) || !saveKey.equals(incomingSaveKey) || !isAllowedSaveFileName(fileName) || receivedFileNames.contains(fileName)) {
        return;
      }
      if (chunkIndex < 0 || totalChunks <= 0 || totalChunks > MAX_CHUNKS_PER_FILE || chunkIndex >= totalChunks || length < 0 || length > CHUNK_SIZE || length > buffer.remaining()) {
        return;
      }
      IncomingFileState state = incomingFiles.get(fileName);
      if (state == null) {
        state = new IncomingFileState();
        state.expectedChunks = totalChunks;
        incomingFiles.put(fileName, state);
      }
      if (state.expectedChunks != totalChunks) {
        incomingFiles.remove(fileName);
        return;
      }
      if (chunkIndex != state.receivedChunks) {
        return;
      }
      if ((long)state.receivedBytes + (long)length > (long)MAX_FILE_BYTES || receivedBytes + (long)length > MAX_SNAPSHOT_BYTES) {
        incomingFiles.remove(fileName);
        return;
      }
      byte[] data = new byte[length];
      buffer.get(data);
      state.output.write(data);
      state.receivedChunks++;
      state.receivedBytes += length;
      receivedBytes += length;
      if (state.receivedChunks >= state.expectedChunks) {
        FileHandle file = getSaveFolder(saveKey).child(fileName);
        file.parent().mkdirs();
        file.writeBytes(state.output.toByteArray(), false);
        incomingFiles.remove(fileName);
        receivedFileNames.add(fileName);
        receivedFiles++;
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readComplete(SteamID sender, ByteBuffer buffer) {
    try {
      if (!isSnapshotSenderTrusted(sender)) {
        return;
      }
      String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
      if (!isSafeSaveKey(saveKey) || !saveKey.equals(incomingSaveKey) || expectedFiles <= 0 || receivedFiles != expectedFiles || !incomingFiles.isEmpty() || !receivedFileNames.contains("Details.json")) {
        return;
      }
      ensureSaveListed(saveKey);
      clearIncomingSnapshotState();
      LoadSaveFlow.beginMultiplayerJoin(saveKey);
      SteamMultiManager.markHotJoinSnapshotReady(saveKey);
      Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVED_GAME);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }
}
