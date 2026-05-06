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
import java.util.Map;

public class M_HotJoinSnapshot {
  private static final int CHUNK_SIZE = 180000;
  private static String incomingSaveKey = "";
  private static int expectedFiles = 0;
  private static int receivedFiles = 0;
  private static final Map<String, IncomingFileState> incomingFiles = new HashMap<>();

  private static class IncomingFileState {
    ByteArrayOutputStream output = new ByteArrayOutputStream();
    int expectedChunks = 0;
    int receivedChunks = 0;
  }

  private static String normalize(String value) {
    return (value == null) ? "" : value;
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
        fileList.writeString(content + tag, false);
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void requestSnapshot(String saveKey) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
      buffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_REQUEST.ordinal());
      M_Helper.writeStringToBuffer(buffer, normalize(saveKey));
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
      if (saveKey.length() == 0) {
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
      FileHandle saveFolder = FileManager.loadFile(getSaveFolderPath(saveKey));
      if (!saveFolder.exists() || !saveFolder.isDirectory()) {
        return;
      }
      FileHandle[] files = saveFolder.list();
      int fileCount = 0;
      for (int i = 0; i < files.length; i++) {
        if (files[i] != null && !files[i].isDirectory()) {
          fileCount++;
        }
      }
      sendSnapshotBegin(target, saveKey, fileCount);
      for (int i = 0; i < files.length; i++) {
        FileHandle file = files[i];
        if (file == null || file.isDirectory()) {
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

  public static void readBegin(ByteBuffer buffer) {
    try {
      incomingSaveKey = normalize(M_Helper.readStringFromBuffer(buffer));
      expectedFiles = Math.max(0, buffer.getInt());
      receivedFiles = 0;
      incomingFiles.clear();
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

  public static void readFileChunk(ByteBuffer buffer) {
    try {
      String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
      String fileName = normalize(M_Helper.readStringFromBuffer(buffer));
      int chunkIndex = buffer.getInt();
      int totalChunks = Math.max(1, buffer.getInt());
      int length = Math.max(0, buffer.getInt());
      byte[] data = new byte[length];
      buffer.get(data);
      if (!saveKey.equals(incomingSaveKey) || fileName.length() == 0) {
        return;
      }
      IncomingFileState state = incomingFiles.get(fileName);
      if (state == null) {
        state = new IncomingFileState();
        state.expectedChunks = totalChunks;
        incomingFiles.put(fileName, state);
      }
      if (chunkIndex != state.receivedChunks) {
        return;
      }
      state.output.write(data);
      state.receivedChunks++;
      if (state.receivedChunks >= state.expectedChunks) {
        FileHandle file = FileManager.getSaveType(getSaveFolderPath(saveKey) + "/" + fileName);
        file.parent().mkdirs();
        file.writeBytes(state.output.toByteArray(), false);
        incomingFiles.remove(fileName);
        receivedFiles++;
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readComplete(ByteBuffer buffer) {
    try {
      String saveKey = normalize(M_Helper.readStringFromBuffer(buffer));
      if (!saveKey.equals(incomingSaveKey)) {
        return;
      }
      ensureSaveListed(saveKey);
      incomingFiles.clear();
      incomingSaveKey = "";
      expectedFiles = 0;
      receivedFiles = 0;
      LoadSaveFlow.beginMultiplayerJoin(saveKey);
      SteamMultiManager.markHotJoinSnapshotReady(saveKey);
      Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVED_GAME);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }
}
