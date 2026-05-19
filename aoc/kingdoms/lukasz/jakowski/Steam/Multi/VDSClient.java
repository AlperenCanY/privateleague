package aoc.kingdoms.lukasz.jakowski.Steam.Multi;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
import aoc.kingdoms.lukasz.menu.View;
import aoc.kingdoms.lukasz.textures.Images;
import com.codedisaster.steamworks.SteamID;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import javax.swing.JOptionPane;

public class VDSClient {
  public static final boolean ENABLED = true;
  public static final String SERVER_HOST = "146.103.24.224";
  public static final int SERVER_PORT = 27890;
  public static final int SERVER_AUTH_PORT = 27891;
  private static final String AUTH_PATH = "/auth/hwid";
  private static final int MAGIC = 0x4C564453;
  private static final int VERSION = 1;
  private static final int CHAT_MAGIC = 0x4C434854;
  private static final int TYPE_HELLO = 1;
  private static final int TYPE_CREATE_LOBBY = 2;
  private static final int TYPE_LIST_LOBBIES = 3;
  private static final int TYPE_JOIN_LOBBY = 4;
  private static final int TYPE_LEAVE_LOBBY = 5;
  private static final int TYPE_UPDATE_LOBBY = 6;
  private static final int TYPE_RELAY_TO_HOST = 10;
  private static final int TYPE_RELAY_TO_ALL = 11;
  private static final int TYPE_RELAY_TO_PLAYER = 12;
  private static final int TYPE_HOTJOIN_BEGIN = 20;
  private static final int TYPE_HOTJOIN_FILE_CHUNK = 21;
  private static final int TYPE_HOTJOIN_COMPLETE = 22;
  private static final int TYPE_START_GAME = 23;
  private static final int TYPE_KICK_PLAYER = 24;
  private static final int TYPE_SERVER_WELCOME = 100;
  private static final int TYPE_LOBBY_CREATED = 101;
  private static final int TYPE_LOBBY_LIST = 102;
  private static final int TYPE_JOINED_LOBBY = 103;
  private static final int TYPE_PLAYER_JOINED = 104;
  private static final int TYPE_PLAYER_LEFT = 105;
  private static final int TYPE_HOST_CHANGED = 106;
  private static final int TYPE_RELAY = 110;
  private static final int TYPE_HOTJOIN_REJECTED = 121;
  private static final int TYPE_HOTJOIN_FORWARD_BEGIN = 122;
  private static final int TYPE_HOTJOIN_FORWARD_CHUNK = 123;
  private static final int TYPE_HOTJOIN_FORWARD_COMPLETE = 124;
  private static final int TYPE_START_GAME_SIGNAL = 125;
  private static final int TYPE_KICKED = 126;
  private static final int TYPE_ERROR = 199;
  private static final int MAX_FRAME_BYTES = 266240;
  private static final Object LOCK = new Object();
  private static Socket socket;
  private static DataInputStream in;
  private static DataOutputStream out;
  private static volatile boolean connected = false;
  private static volatile boolean connecting = false;
  private static volatile String localClientId = "";
  private static volatile String currentLobbyId = "";
  private static volatile String hostClientId = "";
  private static volatile String playerName = "";
  private static volatile String cachedHardwareIdHash = "";
  private static volatile boolean hwidAuthOk = false;
  private static volatile boolean hwidAuthBlocked = false;
  private static volatile String hwidAuthName = "";
  private static volatile String hwidAuthMessage = "";
  private static volatile boolean playerNamePrompted = false;
  private static volatile boolean playerNamePromptScheduled = false;
  private static volatile long mainMenuReadyAt = 0L;
  private static volatile boolean pendingStartGameSignal = false;
  private static volatile long pendingStartGameUntil = 0L;
  private static final ConcurrentLinkedQueue<IncomingPacket> incomingPackets = new ConcurrentLinkedQueue<IncomingPacket>();
  private static final Map<String, SteamID> steamByClientId = new ConcurrentHashMap<String, SteamID>();
  private static final Map<String, String> clientIdBySteamString = new ConcurrentHashMap<String, String>();
  private static final Map<String, SteamID> steamByLobbyId = new ConcurrentHashMap<String, SteamID>();
  private static final Map<String, String> lobbyIdBySteamString = new ConcurrentHashMap<String, String>();
  private static final Map<String, LobbyInfo> knownLobbies = new ConcurrentHashMap<String, LobbyInfo>();
  private static final Map<String, PlayerInfo> currentMembers = new ConcurrentHashMap<String, PlayerInfo>();
  private static final ConcurrentLinkedQueue<Runnable> mainThreadTasks = new ConcurrentLinkedQueue<Runnable>();

  public static class LobbyInfo {
    public String id = "";
    public String name = "";
    public String mapId = "";
    public String scenarioId = "";
    public String saveKey = "";
    public boolean hasPassword = false;
    public boolean gameStarted = false;
    public boolean coopEnabled = false;
    public boolean fogOfWar = false;
    public int difficulty = 0;
    public int maxPlayers = 0;
    public int players = 0;
    public PlayerInfo host = new PlayerInfo();
  }

  public static class PlayerInfo {
    public String id = "";
    public String name = "Player";
  }

  public static class IncomingPacket {
    public final SteamID sender;
    public final byte[] data;

    public IncomingPacket(SteamID sender, byte[] data) {
      this.sender = sender;
      this.data = data;
    }
  }

  private interface FrameWriter {
    void write(DataOutputStream out) throws IOException;
  }

  public static boolean isEnabled() {
    return ENABLED;
  }

  public static boolean isConnected() {
    return connected && socket != null && !socket.isClosed();
  }

  public static boolean connect() {
    if (!ENABLED) {
      return false;
    }
    if (!ensureHwidAuth()) {
      return false;
    }
    if (isConnected()) {
      return true;
    }
    synchronized (LOCK) {
      if (isConnected()) {
        return true;
      }
      if (connecting) {
        return waitForWelcome(2500);
      }
      connecting = true;
      try {
        socket = new Socket();
        socket.connect(new InetSocketAddress(SERVER_HOST, SERVER_PORT), 5000);
        socket.setTcpNoDelay(true);
        in = new DataInputStream(socket.getInputStream());
        out = new DataOutputStream(socket.getOutputStream());
        connected = true;
        Thread thread = new Thread(new Runnable() {
          public void run() {
            readLoop();
          }
        }, "League-VDS-Client");
        thread.setDaemon(true);
        thread.start();
        sendHello();
      } catch (Exception exception) {
        connected = false;
        closeQuietly();
        CFG.exceptionStack(exception);
        try {
          Game.menuManager.addToast_Error("VDS baglantisi kurulamadi: " + SERVER_HOST + ":" + SERVER_PORT, Images.x);
        } catch (Exception ignored) {}
        connecting = false;
        return false;
      }
    }
    return waitForWelcome(5000);
  }

  private static boolean waitForWelcome(long millis) {
    long end = System.currentTimeMillis() + millis;
    while (System.currentTimeMillis() < end) {
      if (localClientId.length() > 0 && isConnected()) {
        connecting = false;
        return true;
      }
      try {
        Thread.sleep(25L);
      } catch (InterruptedException interruptedException) {
        Thread.currentThread().interrupt();
        break;
      }
    }
    connecting = false;
    return isConnected();
  }

  public static void disconnect() {
    try {
      sendFrame(TYPE_LEAVE_LOBBY, new FrameWriter() {
        public void write(DataOutputStream out) {}
      });
    } catch (Exception ignored) {}
    closeQuietly();
  }

  public static void postToGameThread(final Runnable runnable) {
    if (runnable == null) {
      return;
    }
    try {
      if (com.badlogic.gdx.Gdx.app != null) {
        com.badlogic.gdx.Gdx.app.postRunnable(new Runnable() {
          public void run() {
            runTask(runnable);
          }
        });
        return;
      }
    } catch (Throwable ignored) {}
    mainThreadTasks.add(runnable);
  }

  public static void flushGameThreadTasks() {
    Runnable runnable;
    while ((runnable = mainThreadTasks.poll()) != null) {
      runTask(runnable);
    }
    flushPendingStartGameSignal();
  }

  private static void runTask(Runnable runnable) {
    try {
      runnable.run();
    } catch (Throwable throwable) {
      CFG.exceptionStack(throwable);
    }
  }

  public static void leaveLobby() {
    try {
      if (connect()) {
        sendFrame(TYPE_LEAVE_LOBBY, new FrameWriter() {
          public void write(DataOutputStream out) {}
        });
      }
    } catch (Exception ignored) {}
    currentLobbyId = "";
    hostClientId = "";
    currentMembers.clear();
  }

  private static void closeQuietly() {
    connected = false;
    try {
      if (socket != null) {
        socket.close();
      }
    } catch (Exception ignored) {}
    socket = null;
    in = null;
    out = null;
    currentLobbyId = "";
    hostClientId = "";
    currentMembers.clear();
    incomingPackets.clear();
  }

  private static void sendHello() throws IOException {
    sendFrame(TYPE_HELLO, new FrameWriter() {
      public void write(DataOutputStream out) throws IOException {
        writeString(out, getPlayerName());
        writeString(out, getHardwareIdHash());
      }
    });
  }

  public static String getPlayerName() {
    String name = playerName;
    if (name.length() > 0) {
      return name;
    }
    name = getDefaultPlayerName();
    return name.length() == 0 ? "Player" : name;
  }

  public static boolean hasPlayerName() {
    return playerName.length() > 0;
  }

  public static void promptPlayerNameOnMainMenu() {
    if (!ENABLED || playerNamePrompted || playerNamePromptScheduled || playerName.length() > 0) {
      return;
    }
    long now = System.currentTimeMillis();
    if (mainMenuReadyAt == 0L) {
      mainMenuReadyAt = now;
      return;
    }
    if (now - mainMenuReadyAt < 350L) {
      return;
    }
    playerNamePromptScheduled = true;
    Thread thread = new Thread(new Runnable() {
      public void run() {
        try {
          promptPlayerNameNow();
        } finally {
          playerNamePromptScheduled = false;
        }
      }
    }, "League-VDS-Nick");
    thread.setDaemon(true);
    thread.start();
  }

  public static void promptPlayerNameNow() {
    if (playerName.length() > 0) {
      playerNamePrompted = true;
      return;
    }
    String fallback = getDefaultPlayerName();
    if (fallback.length() == 0) {
      fallback = "Player";
    }
    String value = null;
    try {
      value = (String)JOptionPane.showInputDialog(null, "Multiplayer nickini gir:", "League Multiplayer", JOptionPane.QUESTION_MESSAGE, null, null, fallback);
    } catch (Throwable ignored) {}
    value = sanitizePlayerName(value);
    if (value.length() == 0) {
      value = fallback;
    }
    playerName = value.length() == 0 ? "Player" : value;
    playerNamePrompted = true;
    if (!ensureHwidAuth()) {
      return;
    }
    updateNameOnServer();
  }

  private static void updateNameOnServer() {
    try {
      if (isConnected()) {
        sendHello();
      }
    } catch (Throwable throwable) {
      CFG.exceptionStack(throwable);
    }
  }

  private static String getDefaultPlayerName() {
    return sanitizePlayerName(System.getProperty("user.name", "Player"));
  }

  private static String sanitizePlayerName(String value) {
    if (value == null) {
      return "";
    }
    value = value.trim();
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < value.length() && builder.length() < 32; i++) {
      char c = value.charAt(i);
      if (!Character.isISOControl(c)) {
        builder.append(c);
      }
    }
    return builder.toString().trim();
  }

  private static boolean ensureHwidAuth() {
    String name = getPlayerName();
    if (hwidAuthBlocked) {
      showHwidAuthBlocked(hwidAuthMessage);
      return false;
    }
    if (hwidAuthOk && hwidAuthName.equals(name)) {
      return true;
    }
    String hwidHash = getHardwareIdHash();
    if (hwidHash.length() == 0) {
      hwidAuthBlocked = true;
      hwidAuthMessage = "HWID dogrulamasi basarisiz.";
      showHwidAuthBlocked(hwidAuthMessage);
      return false;
    }
    String message = postHwidAuth(name, hwidHash);
    if (message.length() == 0) {
      hwidAuthOk = true;
      hwidAuthName = name;
      return true;
    }
    hwidAuthBlocked = true;
    hwidAuthMessage = message;
    closeQuietly();
    showHwidAuthBlocked(message);
    return false;
  }

  private static String postHwidAuth(String name, String hwidHash) {
    HttpURLConnection connection = null;
    try {
      URL url = new URL("http://" + SERVER_HOST + ":" + SERVER_AUTH_PORT + AUTH_PATH);
      connection = (HttpURLConnection)url.openConnection();
      connection.setConnectTimeout(3500);
      connection.setReadTimeout(5000);
      connection.setRequestMethod("POST");
      connection.setDoOutput(true);
      connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
      byte[] body = ("{\"name\":\"" + jsonEscape(name) + "\",\"hwid\":\"" + jsonEscape(hwidHash) + "\"}").getBytes("UTF-8");
      connection.setFixedLengthStreamingMode(body.length);
      OutputStream output = connection.getOutputStream();
      output.write(body);
      output.close();
      int code = connection.getResponseCode();
      InputStream input = code >= 200 && code < 400 ? connection.getInputStream() : connection.getErrorStream();
      String response = readStream(input);
      if (code >= 200 && code < 300 && response.indexOf("\"allowed\":true") >= 0) {
        return "";
      }
      String message = jsonField(response, "message");
      return message.length() == 0 ? "Banlandiniz, iceri giremezsiniz!" : message;
    } catch (Throwable throwable) {
      CFG.exceptionStack(throwable);
      return "VDS HWID dogrulamasi yapilamadi.";
    } finally {
      if (connection != null) {
        connection.disconnect();
      }
    }
  }

  private static void showHwidAuthBlocked(final String message) {
    final String text = (message == null || message.length() == 0) ? "Banlandiniz, iceri giremezsiniz!" : message;
    try {
      JOptionPane.showMessageDialog(null, text, "League Multiplayer", JOptionPane.ERROR_MESSAGE);
    } catch (Throwable ignored) {}
    postToGameThread(new Runnable() {
      public void run() {
        if (Game.menuManager != null) {
          Game.menuManager.addToast_Error(text, Images.x);
        }
      }
    });
  }

  public static String getHardwareIdHash() {
    String cached = cachedHardwareIdHash;
    if (cached.length() > 0) {
      return cached;
    }
    cached = sha256Hex("LeaguePrivateHWID|" + buildHardwareFingerprint());
    cachedHardwareIdHash = cached;
    return cached;
  }

  private static String buildHardwareFingerprint() {
    StringBuilder builder = new StringBuilder();
    appendFingerprint(builder, "os.name", System.getProperty("os.name", ""));
    appendFingerprint(builder, "os.arch", System.getProperty("os.arch", ""));
    appendFingerprint(builder, "user.name", System.getProperty("user.name", ""));
    appendFingerprint(builder, "user.home", System.getProperty("user.home", ""));
    appendFingerprint(builder, "COMPUTERNAME", System.getenv("COMPUTERNAME"));
    appendFingerprint(builder, "PROCESSOR_IDENTIFIER", System.getenv("PROCESSOR_IDENTIFIER"));
    appendFingerprint(builder, "PROCESSOR_ARCHITECTURE", System.getenv("PROCESSOR_ARCHITECTURE"));
    appendFingerprint(builder, "MachineGuid", readWindowsMachineGuid());
    try {
      TreeSet<String> macs = new TreeSet<String>();
      Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
      while (interfaces != null && interfaces.hasMoreElements()) {
        NetworkInterface networkInterface = interfaces.nextElement();
        if (networkInterface == null || networkInterface.isLoopback() || networkInterface.isVirtual()) {
          continue;
        }
        byte[] mac = networkInterface.getHardwareAddress();
        if (mac != null && mac.length >= 6) {
          macs.add(bytesToHex(mac));
        }
      }
      for (String mac : macs) {
        appendFingerprint(builder, "mac", mac);
      }
    } catch (Throwable ignored) {}
    if (builder.length() == 0) {
      appendFingerprint(builder, "fallback", "unknown");
    }
    return builder.toString();
  }

  private static void appendFingerprint(StringBuilder builder, String key, String value) {
    if (value != null && value.trim().length() > 0) {
      builder.append(key).append('=').append(value.trim()).append('|');
    }
  }

  private static String readWindowsMachineGuid() {
    try {
      String os = System.getProperty("os.name", "").toLowerCase();
      if (os.indexOf("win") < 0) {
        return "";
      }
      Process process = new ProcessBuilder("reg", "query", "HKLM\\SOFTWARE\\Microsoft\\Cryptography", "/v", "MachineGuid").redirectErrorStream(true).start();
      if (!process.waitFor(1200L, TimeUnit.MILLISECONDS)) {
        process.destroy();
        return "";
      }
      String output = readStream(process.getInputStream());
      String[] lines = output.split("\\r?\\n");
      for (int i = 0; i < lines.length; i++) {
        String line = lines[i].trim();
        if (line.indexOf("MachineGuid") >= 0) {
          String[] parts = line.split("\\s+");
          if (parts.length > 0) {
            return parts[parts.length - 1];
          }
        }
      }
    } catch (Throwable ignored) {}
    return "";
  }

  private static String readStream(InputStream input) throws IOException {
    if (input == null) {
      return "";
    }
    BufferedReader reader = new BufferedReader(new InputStreamReader(input, "UTF-8"));
    StringBuilder builder = new StringBuilder();
    String line;
    while ((line = reader.readLine()) != null) {
      builder.append(line).append('\n');
    }
    reader.close();
    return builder.toString();
  }

  private static String jsonEscape(String value) {
    if (value == null) {
      return "";
    }
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < value.length(); i++) {
      char c = value.charAt(i);
      if (c == '"' || c == '\\') {
        builder.append('\\').append(c);
      } else if (c >= 32) {
        builder.append(c);
      }
    }
    return builder.toString();
  }

  private static String jsonField(String json, String key) {
    if (json == null || key == null) {
      return "";
    }
    String needle = "\"" + key + "\"";
    int pos = json.indexOf(needle);
    if (pos < 0) {
      return "";
    }
    pos = json.indexOf(':', pos + needle.length());
    if (pos < 0) {
      return "";
    }
    pos = json.indexOf('"', pos + 1);
    if (pos < 0) {
      return "";
    }
    StringBuilder builder = new StringBuilder();
    for (int i = pos + 1; i < json.length(); i++) {
      char c = json.charAt(i);
      if (c == '"') {
        break;
      }
      if (c == '\\' && i + 1 < json.length()) {
        builder.append(json.charAt(++i));
      } else {
        builder.append(c);
      }
    }
    return builder.toString();
  }

  private static String sha256Hex(String value) {
    try {
      MessageDigest digest = MessageDigest.getInstance("SHA-256");
      return bytesToHex(digest.digest(value.getBytes("UTF-8")));
    } catch (Throwable throwable) {
      return "";
    }
  }

  private static String bytesToHex(byte[] bytes) {
    char[] hex = new char[bytes.length * 2];
    char[] table = "0123456789abcdef".toCharArray();
    for (int i = 0; i < bytes.length; i++) {
      int value = bytes[i] & 0xFF;
      hex[i * 2] = table[value >>> 4];
      hex[i * 2 + 1] = table[value & 15];
    }
    return new String(hex);
  }

  public static void createLobby(final String name, final String password, final String saveKey, final String mapId, final String scenarioId, final int maxPlayers, final boolean gameStarted, final boolean coopEnabled, final boolean fogOfWar, final int difficulty) {
    try {
      if (!connect()) {
        return;
      }
      sendFrame(TYPE_CREATE_LOBBY, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeString(out, name);
          writeString(out, password);
          writeString(out, saveKey);
          writeString(out, mapId);
          writeString(out, scenarioId);
          out.writeBoolean(gameStarted);
          out.writeBoolean(coopEnabled);
          out.writeBoolean(fogOfWar);
          out.writeInt(difficulty);
          out.writeInt(maxPlayers);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void updateLobbyState(final String saveKey, final String password, final boolean gameStarted, final boolean coopEnabled, final boolean fogOfWar, final int difficulty) {
    try {
      if (!connect()) {
        return;
      }
      LobbyInfo lobbyInfo = knownLobbies.get(currentLobbyId);
      if (lobbyInfo != null) {
        lobbyInfo.saveKey = saveKey == null ? "" : saveKey;
        lobbyInfo.hasPassword = password != null && password.length() > 0;
        lobbyInfo.gameStarted = gameStarted;
        lobbyInfo.coopEnabled = coopEnabled;
        lobbyInfo.fogOfWar = fogOfWar;
        lobbyInfo.difficulty = difficulty;
      }
      sendFrame(TYPE_UPDATE_LOBBY, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeString(out, saveKey);
          writeString(out, password);
          out.writeBoolean(gameStarted);
          out.writeBoolean(coopEnabled);
          out.writeBoolean(fogOfWar);
          out.writeInt(difficulty);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void requestLobbyList() {
    try {
      if (!connect()) {
        return;
      }
      sendFrame(TYPE_LIST_LOBBIES, new FrameWriter() {
        public void write(DataOutputStream out) {}
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void joinLobby(SteamID lobbySteamID, final String password) {
    String lobbyId = lobbyIdFromSteamID(lobbySteamID);
    if (lobbyId == null) {
      return;
    }
    joinLobby(lobbyId, password);
  }

  public static void joinLobby(final String lobbyId, final String password) {
    try {
      if (!connect()) {
        return;
      }
      sendFrame(TYPE_JOIN_LOBBY, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeString(out, lobbyId);
          writeString(out, password);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void sendDataToHost(ByteBuffer buffer) {
    sendPayload(TYPE_RELAY_TO_HOST, buffer, null);
  }

  public static void sendDataToAll(ByteBuffer buffer) {
    sendPayload(isHost() ? TYPE_RELAY_TO_ALL : TYPE_RELAY_TO_HOST, buffer, null);
  }

  public static void sendDataToPlayer(ByteBuffer buffer, SteamID target) {
    sendPayload(TYPE_RELAY_TO_PLAYER, buffer, steamIdToClientId(target));
  }

  private static void sendPayload(final int type, ByteBuffer buffer, final String targetClientId) {
    try {
      if (!connect()) {
        return;
      }
      final byte[] payload = copyBuffer(buffer);
      sendFrame(type, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          if (type == TYPE_RELAY_TO_PLAYER) {
            writeString(out, targetClientId == null ? "" : targetClientId);
          }
          writeBytes(out, payload);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void sendLobbyText(final String text) {
    try {
      if (text == null || text.length() == 0 || !connect()) {
        return;
      }
      if (isHost()) {
        handleLobbyText(getLocalSteamID(), text);
      }
      final byte[] payload = encodeLobbyText(text, localClientId);
      sendFrame(isHost() ? TYPE_RELAY_TO_ALL : TYPE_RELAY_TO_HOST, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeBytes(out, payload);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  private static void rebroadcastLobbyText(final String originClientId, final String text) {
    try {
      if (!connect()) {
        return;
      }
      final byte[] payload = encodeLobbyText(text, originClientId);
      sendFrame(TYPE_RELAY_TO_ALL, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeBytes(out, payload);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void sendHotjoinBegin(SteamID target, final String saveKey, final int files) {
    final String targetId = steamIdToClientId(target);
    if (targetId == null) {
      try {
        if (Game.menuManager != null) {
          Game.menuManager.addToast_Error("Hotjoin hedef oyuncu bulunamadi", Images.x);
        }
      } catch (Exception ignored) {}
      return;
    }
    try {
      sendFrame(TYPE_HOTJOIN_BEGIN, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeString(out, targetId);
          writeString(out, saveKey);
          out.writeInt(files);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void sendHotjoinFileChunk(SteamID target, final String saveKey, final String fileName, final int chunkIndex, final int chunkCount, final byte[] data, final int offset, final int length) {
    final String targetId = steamIdToClientId(target);
    if (targetId == null) {
      return;
    }
    try {
      final byte[] chunk = new byte[length];
      System.arraycopy(data, offset, chunk, 0, length);
      sendFrame(TYPE_HOTJOIN_FILE_CHUNK, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeString(out, targetId);
          writeString(out, saveKey);
          writeString(out, fileName);
          out.writeInt(chunkIndex);
          out.writeInt(chunkCount);
          writeBytes(out, chunk);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void sendHotjoinComplete(SteamID target, final String saveKey) {
    final String targetId = steamIdToClientId(target);
    if (targetId == null) {
      return;
    }
    try {
      sendFrame(TYPE_HOTJOIN_COMPLETE, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeString(out, targetId);
          writeString(out, saveKey);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void sendStartGame() {
    try {
      if (!connect()) {
        return;
      }
      sendFrame(TYPE_START_GAME, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {}
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void kickPlayer(SteamID target) {
    final String targetClientId = steamIdToClientId(target);
    if (targetClientId == null || targetClientId.length() == 0) {
      return;
    }
    try {
      if (!connect()) {
        return;
      }
      sendFrame(TYPE_KICK_PLAYER, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeString(out, targetClientId);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static boolean hasIncomingPacket(int channel, int[] sizeOut) {
    IncomingPacket packet = incomingPackets.peek();
    if (packet == null) {
      return false;
    }
    if (sizeOut != null && sizeOut.length > 0) {
      sizeOut[0] = packet.data.length;
    }
    return true;
  }

  public static IncomingPacket pollIncomingPacket(int channel) {
    return incomingPackets.poll();
  }

  public static SteamID getLocalSteamID() {
    if (localClientId.length() == 0) {
      return steamIdForClientId("local");
    }
    return steamIdForClientId(localClientId);
  }

  public static SteamID getHostSteamID() {
    if (hostClientId.length() == 0) {
      return getLocalSteamID();
    }
    return steamIdForClientId(hostClientId);
  }

  public static boolean isHost() {
    return localClientId.length() > 0 && localClientId.equals(hostClientId);
  }

  public static boolean isLobbyMember(SteamID steamID) {
    String clientId = steamIdToClientId(steamID);
    return clientId != null && currentMembers.containsKey(clientId);
  }

  public static List<SteamID> getLobbyMemberSteamIDs() {
    List<SteamID> out = new ArrayList<SteamID>();
    for (String id : currentMembers.keySet()) {
      out.add(steamIdForClientId(id));
    }
    return out;
  }

  public static String getLobbyMemberName(SteamID steamID) {
    String clientId = steamIdToClientId(steamID);
    if (clientId != null) {
      PlayerInfo player = currentMembers.get(clientId);
      if (player != null && player.name != null && player.name.length() > 0) {
        return player.name;
      }
      if (clientId.equals(localClientId)) {
        return getPlayerName();
      }
    }
    return "Player";
  }

  public static SteamID steamIDFromString(String value) {
    String clientId = clientIdBySteamString.get(value);
    if (clientId == null) {
      return null;
    }
    return steamIdForClientId(clientId);
  }

  public static String steamIdToClientId(SteamID steamID) {
    if (steamID == null) {
      return null;
    }
    return clientIdBySteamString.get(steamID.toString());
  }

  public static String lobbyIdFromSteamID(SteamID steamID) {
    if (steamID == null) {
      return null;
    }
    return lobbyIdBySteamString.get(steamID.toString());
  }

  public static LobbyInfo lobbyInfoFromSteamID(SteamID steamID) {
    String lobbyId = lobbyIdFromSteamID(steamID);
    return lobbyId == null ? null : knownLobbies.get(lobbyId);
  }
  
  public static String getCurrentLobbySaveKey() {
    LobbyInfo lobbyInfo = knownLobbies.get(currentLobbyId);
    return lobbyInfo == null || lobbyInfo.saveKey == null ? "" : lobbyInfo.saveKey;
  }

  public static SteamID steamIDForLobbyId(String lobbyId) {
    return steamIdForLobbyId(lobbyId);
  }

  private static void readLoop() {
    try {
      while (connected && socket != null && !socket.isClosed()) {
        int length;
        try {
          length = in.readInt();
        } catch (EOFException eofException) {
          break;
        }
        if (length <= 0 || length > MAX_FRAME_BYTES) {
          throw new IOException("bad VDS frame length " + length);
        }
        byte[] payload = new byte[length];
        in.readFully(payload);
        handleFrame(payload);
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    } finally {
      closeQuietly();
    }
  }

  private static void handleFrame(byte[] payload) throws IOException {
    DataInputStream input = new DataInputStream(new ByteArrayInputStream(payload));
    int magic = input.readInt();
    int version = input.readInt();
    int type = input.readInt();
    if (magic != MAGIC || version != VERSION) {
      throw new IOException("bad VDS protocol");
    }
    if (type == TYPE_SERVER_WELCOME) {
      localClientId = readString(input);
      steamIdForClientId(localClientId);
      input.readInt();
      input.readInt();
    } else if (type == TYPE_LOBBY_CREATED) {
      final LobbyInfo lobby = readLobbyInfo(input);
      applyKnownLobby(lobby);
      currentLobbyId = lobby.id;
      hostClientId = lobby.host.id;
      currentMembers.clear();
      currentMembers.put(localClientId, new PlayerInfo());
      currentMembers.get(localClientId).id = localClientId;
      currentMembers.get(localClientId).name = getPlayerName();
      postToGameThread(new Runnable() {
        public void run() {
          SteamMultiManager.onVDSLobbyCreated(lobby);
        }
      });
    } else if (type == TYPE_LOBBY_LIST) {
      int count = input.readInt();
      final List<LobbyInfo> lobbies = new ArrayList<LobbyInfo>();
      knownLobbies.clear();
      for (int i = 0; i < count; i++) {
        LobbyInfo lobby = readLobbyInfo(input);
        applyKnownLobby(lobby);
        lobbies.add(lobby);
      }
      postToGameThread(new Runnable() {
        public void run() {
          SteamMultiManager.onVDSLobbyList(lobbies);
        }
      });
    } else if (type == TYPE_JOINED_LOBBY) {
      final LobbyInfo lobby = readLobbyInfo(input);
      String hostId = readString(input);
      lobby.host.id = hostId;
      applyKnownLobby(lobby);
      currentLobbyId = lobby.id;
      hostClientId = hostId;
      currentMembers.clear();
      int memberCount = input.readInt();
      for (int i = 0; i < memberCount; i++) {
        PlayerInfo member = readPlayerInfo(input);
        currentMembers.put(member.id, member);
      }
      postToGameThread(new Runnable() {
        public void run() {
          SteamMultiManager.onVDSLobbyJoined(lobby);
        }
      });
    } else if (type == TYPE_PLAYER_JOINED) {
      PlayerInfo player = readPlayerInfo(input);
      currentMembers.put(player.id, player);
      steamIdForClientId(player.id);
      final SteamID steamID = steamIdForClientId(player.id);
      postToGameThread(new Runnable() {
        public void run() {
          SteamMultiManager.onVDSPlayerJoined(steamID);
        }
      });
    } else if (type == TYPE_PLAYER_LEFT) {
      String clientId = readString(input);
      currentMembers.remove(clientId);
      final SteamID steamID = steamIdForClientId(clientId);
      postToGameThread(new Runnable() {
        public void run() {
          SteamMultiManager.onVDSPlayerLeft(steamID);
        }
      });
    } else if (type == TYPE_START_GAME_SIGNAL) {
      readString(input);
      scheduleStartGameFromNetwork();
    } else if (type == TYPE_HOST_CHANGED) {
      final LobbyInfo lobby = readLobbyInfo(input);
      String hostId = readString(input);
      lobby.host.id = hostId;
      applyKnownLobby(lobby);
      currentLobbyId = lobby.id;
      hostClientId = hostId;
      currentMembers.clear();
      int memberCount = input.readInt();
      for (int i = 0; i < memberCount; i++) {
        PlayerInfo member = readPlayerInfo(input);
        currentMembers.put(member.id, member);
      }
      postToGameThread(new Runnable() {
        public void run() {
          SteamMultiManager.onVDSHostChanged(lobby);
        }
      });
    } else if (type == TYPE_RELAY) {
      String sourceId = readString(input);
      int relayType = input.readInt();
      byte[] data = readBytes(input);
      receiveRelay(sourceId, relayType, data);
    } else if (type == TYPE_HOTJOIN_REJECTED) {
      final String reason = readString(input);
      postToGameThread(new Runnable() {
        public void run() {
          if (Game.menuManager != null) {
            Game.menuManager.addToast_Error("Hotjoin reddedildi: " + reason, Images.x);
          }
        }
      });
    } else if (type == TYPE_HOTJOIN_FORWARD_BEGIN) {
      String saveKey = readString(input);
      int files = input.readInt();
      readHotjoinBeginDirect(saveKey, files);
    } else if (type == TYPE_HOTJOIN_FORWARD_CHUNK) {
      String saveKey = readString(input);
      String fileName = readString(input);
      int chunkIndex = input.readInt();
      int chunkCount = input.readInt();
      byte[] chunk = readBytes(input);
      readHotjoinChunkDirect(saveKey, fileName, chunkIndex, chunkCount, chunk);
    } else if (type == TYPE_HOTJOIN_FORWARD_COMPLETE) {
      String saveKey = readString(input);
      readHotjoinCompleteDirect(saveKey);
    } else if (type == TYPE_KICKED) {
      final String message = readString(input);
      postToGameThread(new Runnable() {
        public void run() {
          try {
            leaveLobby();
            SteamMultiManager.resetLoadedSaveLinkState();
            if (SteamMultiManager.lobbyData != null) {
              SteamMultiManager.lobbyData.gameStarted = false;
            }
            try {
              Game.gameThread.play = false;
            } catch (Exception ignored) {}
            if (Game.menuManager != null) {
              Game.menuManager.addToast_Error(message.length() == 0 ? "Kicked from lobby" : message, Images.x);
              Game.menuManager.setViewID(View.MULTIPLAYER);
            }
          } catch (Exception exception) {
            CFG.exceptionStack(exception);
          }
        }
      });
    } else if (type == TYPE_ERROR) {
      final String message = readString(input);
      postToGameThread(new Runnable() {
        public void run() {
          if (Game.menuManager != null) {
            Game.menuManager.addToast_Error("VDS: " + message, Images.x);
          }
        }
      });
    }
  }

  private static void receiveRelay(String sourceId, int relayType, byte[] data) {
    if (data == null || data.length < 4) {
      return;
    }
    ByteBuffer buffer = ByteBuffer.wrap(data);
    int marker = buffer.getInt();
    if (marker == CHAT_MAGIC) {
      final String text = M_Helper.readStringFromBuffer(buffer);
      String originClientId = sourceId;
      try {
        if (buffer.hasRemaining()) {
          originClientId = readStringFromBufferSafe(buffer, sourceId);
        }
      } catch (Exception ignored) {}
      final String originalSenderId = originClientId;
      final SteamID sender = steamIdForClientId(originalSenderId);
      final boolean rebroadcast = isHost() && !sourceId.equals(localClientId);
      postToGameThread(new Runnable() {
        public void run() {
          handleLobbyText(sender, text);
          if (rebroadcast) {
            rebroadcastLobbyText(originalSenderId, text);
          }
        }
      });
      return;
    }
    incomingPackets.add(new IncomingPacket(steamIdForClientId(sourceId), data));
    if (isHost() && relayType == TYPE_RELAY_TO_HOST && !sourceId.equals(localClientId) && shouldRebroadcastRelay(data)) {
      rebroadcastPayloadToPlayers(data);
    }
  }

  public static void scheduleStartGameFromNetwork() {
    pendingStartGameSignal = true;
    pendingStartGameUntil = System.currentTimeMillis() + 20000L;
    postToGameThread(new Runnable() {
      public void run() {
        if (handleStartGameSignal()) {
          pendingStartGameSignal = false;
        }
      }
    });
  }

  private static void flushPendingStartGameSignal() {
    if (!pendingStartGameSignal) {
      return;
    }
    if (System.currentTimeMillis() > pendingStartGameUntil) {
      pendingStartGameSignal = false;
      return;
    }
    if (handleStartGameSignal()) {
      pendingStartGameSignal = false;
    }
  }

  private static boolean handleStartGameSignal() {
    try {
      if (SteamMultiManager.lobbyData == null) {
        return false;
      }
      if (Game.menuManager == null) {
        return false;
      }
      boolean inMultiLobby = Game.menuManager.getInMultiLobby();
      boolean inGame = Game.menuManager.getInGame();
      boolean inLegacies = Game.menuManager.getInGameLegacies();
      int currentView = Game.menuManager.getViewID();
      boolean loadingSave = currentView == Game.menuManager.getViewID(View.LOAD_SAVED_GAME) || currentView == Game.menuManager.getViewID(View.LOAD_SAVE_GAME);
      if (!isHost() && M_HotJoinSnapshot.isReceivingSnapshot()) {
        return false;
      }
      if (isHost() && (inGame || inLegacies)) {
        return true;
      }
      boolean shouldStart = inMultiLobby || (!inGame && !inLegacies && !loadingSave);
      if (!shouldStart && !isHost() && SteamMultiManager.lobbyData.gameStarted) {
        shouldStart = true;
      }
      if (shouldStart) {
        M_StartGame.startGameAll();
        SteamMultiManager.lobbyData.gameStarted = true;
        if (isHost()) {
          SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
          updateLobbyState(SteamMultiManager.lobbyData.saveKey, SteamMultiManager.lobbyData.password, true, SteamMultiManager.lobbyData.coopEnabled, SteamMultiManager.lobbyData.FOG_OF_WAR, SteamMultiManager.lobbyData.difficulty);
        }
        return true;
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
    return false;
  }

  private static boolean shouldRebroadcastRelay(byte[] data) {
    try {
      if (data == null || data.length < 4) {
        return false;
      }
      ByteBuffer buffer = ByteBuffer.wrap(data).asReadOnlyBuffer();
      int ordinal = buffer.getInt();
      M_MessageType[] values = M_MessageType.values();
      if (ordinal < 0 || ordinal >= values.length) {
        return false;
      }
      String name = values[ordinal].name();
      return !name.endsWith("_REQUEST") && !name.endsWith("_TO_HOST");
    } catch (Throwable throwable) {
      CFG.exceptionStack(throwable);
      return false;
    }
  }

  private static void rebroadcastPayloadToPlayers(final byte[] payload) {
    try {
      if (!connect()) {
        return;
      }
      sendFrame(TYPE_RELAY_TO_ALL, new FrameWriter() {
        public void write(DataOutputStream out) throws IOException {
          writeBytes(out, payload);
        }
      });
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  private static void handleLobbyText(SteamID sender, String text) {
    if (text == null) {
      return;
    }
    if (Game.menuManager == null) {
      return;
    }
    try {
      if (text.indexOf(M_StartGame.HOTJOIN_RETURN_TO_LOBBY) >= 0) {
        SteamMultiManager.enterHotJoinLobbyState();
        return;
      }
      if (text.indexOf(M_StartGame.START_GAME) >= 0) {
        scheduleStartGameFromNetwork();
        handleStartGameSignal();
        return;
      }
      if (SteamMultiManager.handleHiddenLobbyCommand(text)) {
        return;
      }
      if (Game.menuManager.getInMultiLobby()) {
        SteamMultiManager.addLobbyChatMessage(formatLobbyText(sender, text));
        Game.menuManager.rebuildMultiLobby();
      } else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
        ChatText chatText = parseChatText(sender, text);
        Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, chatText.message, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, chatText.civID));
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  private static String formatLobbyText(SteamID sender, String text) {
    ChatText chatText = parseChatText(sender, text);
    String name = chatText.name;
    if (name == null || name.length() == 0) {
      name = getLobbyMemberName(sender);
    }
    if (name == null || name.length() == 0) {
      name = "Player";
    }
    return name + ": " + chatText.message;
  }

  private static ChatText parseChatText(SteamID sender, String text) {
    ChatText out = new ChatText();
    out.civID = 0;
    out.message = text == null ? "" : text;
    out.name = getLobbyMemberName(sender);
    try {
      int separator = out.message.indexOf(';');
      if (separator > 0) {
        int civID = Integer.parseInt(out.message.substring(0, separator).trim());
        out.civID = civID;
        out.message = out.message.substring(separator + 1);
        if (civID > 0 && Game.getCiv(civID) != null) {
          out.name = Game.getCiv(civID).getCivName();
        }
      }
    } catch (Exception ignored) {}
    return out;
  }

  private static class ChatText {
    int civID;
    String name;
    String message;
  }

  private static LobbyInfo readLobbyInfo(DataInputStream input) throws IOException {
    LobbyInfo lobby = new LobbyInfo();
    lobby.id = readString(input);
    lobby.name = readString(input);
    lobby.mapId = readString(input);
    lobby.scenarioId = readString(input);
    lobby.saveKey = readString(input);
    lobby.hasPassword = input.readBoolean();
    lobby.gameStarted = input.readBoolean();
    lobby.coopEnabled = input.readBoolean();
    lobby.fogOfWar = input.readBoolean();
    lobby.difficulty = input.readInt();
    lobby.maxPlayers = input.readInt();
    lobby.players = input.readInt();
    lobby.host = readPlayerInfo(input);
    return lobby;
  }

  private static PlayerInfo readPlayerInfo(DataInputStream input) throws IOException {
    PlayerInfo player = new PlayerInfo();
    player.id = readString(input);
    player.name = readString(input);
    steamIdForClientId(player.id);
    return player;
  }

  private static void applyKnownLobby(LobbyInfo lobby) {
    knownLobbies.put(lobby.id, lobby);
    steamIdForLobbyId(lobby.id);
    steamIdForClientId(lobby.host.id);
  }

  private static byte[] encodeLobbyText(String text, String originClientId) {
    ByteBuffer buffer = ByteBuffer.allocate(4 + M_Helper.calculateStringSize(text) + M_Helper.calculateStringSize(originClientId));
    buffer.putInt(CHAT_MAGIC);
    M_Helper.writeStringToBuffer(buffer, text);
    M_Helper.writeStringToBuffer(buffer, originClientId == null ? "" : originClientId);
    return copyBuffer((ByteBuffer)buffer.flip());
  }

  private static String readStringFromBufferSafe(ByteBuffer buffer, String fallback) {
    try {
      String out = M_Helper.readStringFromBuffer(buffer);
      return out == null || out.length() == 0 ? fallback : out;
    } catch (Exception exception) {
      return fallback;
    }
  }

  private static byte[] buildHotjoinBegin(String saveKey, int files) {
    ByteBuffer buffer = ByteBuffer.allocate(4 + M_Helper.calculateStringSize(saveKey) + 4);
    buffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_BEGIN.ordinal());
    M_Helper.writeStringToBuffer(buffer, saveKey);
    buffer.putInt(files);
    return copyBuffer((ByteBuffer)buffer.flip());
  }

  private static byte[] buildHotjoinChunk(String saveKey, String fileName, int chunkIndex, int chunkCount, byte[] chunk) {
    ByteBuffer buffer = ByteBuffer.allocate(4 + M_Helper.calculateStringSize(saveKey) + M_Helper.calculateStringSize(fileName) + 12 + chunk.length);
    buffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_FILE_CHUNK.ordinal());
    M_Helper.writeStringToBuffer(buffer, saveKey);
    M_Helper.writeStringToBuffer(buffer, fileName);
    buffer.putInt(chunkIndex);
    buffer.putInt(chunkCount);
    buffer.putInt(chunk.length);
    buffer.put(chunk);
    return copyBuffer((ByteBuffer)buffer.flip());
  }

  private static byte[] buildHotjoinComplete(String saveKey) {
    ByteBuffer buffer = ByteBuffer.allocate(4 + M_Helper.calculateStringSize(saveKey));
    buffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_COMPLETE.ordinal());
    M_Helper.writeStringToBuffer(buffer, saveKey);
    return copyBuffer((ByteBuffer)buffer.flip());
  }

  private static ByteBuffer hotjoinBody(byte[] packet) {
    ByteBuffer buffer = ByteBuffer.wrap(packet);
    buffer.getInt();
    return buffer;
  }

  private static void readHotjoinBeginDirect(String saveKey, int files) {
    M_HotJoinSnapshot.readBegin(getHostSteamID(), hotjoinBody(buildHotjoinBegin(saveKey, files)));
  }

  private static void readHotjoinChunkDirect(String saveKey, String fileName, int chunkIndex, int chunkCount, byte[] chunk) {
    M_HotJoinSnapshot.readFileChunk(getHostSteamID(), hotjoinBody(buildHotjoinChunk(saveKey, fileName, chunkIndex, chunkCount, chunk)));
  }

  private static void readHotjoinCompleteDirect(String saveKey) {
    M_HotJoinSnapshot.readComplete(getHostSteamID(), hotjoinBody(buildHotjoinComplete(saveKey)));
    if (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.gameStarted) {
      scheduleStartGameFromNetwork();
    }
  }

  private static byte[] copyBuffer(ByteBuffer source) {
    ByteBuffer duplicate = source.asReadOnlyBuffer();
    byte[] data = new byte[duplicate.remaining()];
    duplicate.get(data);
    return data;
  }

  private static synchronized SteamID steamIdForClientId(String clientId) {
    if (clientId == null || clientId.length() == 0) {
      clientId = "unknown";
    }
    SteamID existing = steamByClientId.get(clientId);
    if (existing != null) {
      return existing;
    }
    SteamID created = SteamID.createFromNativeHandle(stableHandle("client:" + clientId));
    steamByClientId.put(clientId, created);
    clientIdBySteamString.put(created.toString(), clientId);
    return created;
  }

  private static synchronized SteamID steamIdForLobbyId(String lobbyId) {
    SteamID existing = steamByLobbyId.get(lobbyId);
    if (existing != null) {
      return existing;
    }
    SteamID created = SteamID.createFromNativeHandle(stableHandle("lobby:" + lobbyId));
    steamByLobbyId.put(lobbyId, created);
    lobbyIdBySteamString.put(created.toString(), lobbyId);
    return created;
  }

  private static long stableHandle(String value) {
    try {
      MessageDigest digest = MessageDigest.getInstance("SHA-256");
      byte[] hash = digest.digest(value.getBytes("UTF-8"));
      long out = 0x5600000000000000L;
      for (int i = 0; i < 8; i++) {
        out ^= ((long)hash[i] & 0xFFL) << (i * 8);
      }
      if (out == 0L) {
        out = 1L;
      }
      return out;
    } catch (Exception exception) {
      long out = 1125899906842597L;
      for (int i = 0; i < value.length(); i++) {
        out = 31L * out + value.charAt(i);
      }
      return out == 0L ? 1L : out;
    }
  }

  private static synchronized void sendFrame(int type, FrameWriter writer) throws IOException {
    if (!isConnected() || out == null) {
      throw new IOException("VDS not connected");
    }
    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    DataOutputStream frame = new DataOutputStream(buffer);
    frame.writeInt(MAGIC);
    frame.writeInt(VERSION);
    frame.writeInt(type);
    writer.write(frame);
    frame.flush();
    byte[] payload = buffer.toByteArray();
    out.writeInt(payload.length);
    out.write(payload);
    out.flush();
  }

  private static void writeString(DataOutputStream output, String value) throws IOException {
    output.writeUTF(value == null ? "" : value);
  }

  private static String readString(DataInputStream input) throws IOException {
    return input.readUTF();
  }

  private static void writeBytes(DataOutputStream output, byte[] data) throws IOException {
    output.writeInt(data == null ? 0 : data.length);
    if (data != null) {
      output.write(data);
    }
  }

  private static byte[] readBytes(DataInputStream input) throws IOException {
    int length = input.readInt();
    if (length < 0 || length > MAX_FRAME_BYTES) {
      throw new IOException("bad payload size " + length);
    }
    byte[] data = new byte[length];
    input.readFully(data);
    return data;
  }
}
