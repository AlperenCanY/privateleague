package aoc.kingdoms.lukasz.jakowski.Steam.Multi;

import com.codedisaster.steamworks.SteamAPICall;
import com.codedisaster.steamworks.SteamID;
import com.codedisaster.steamworks.SteamMatchmaking;
import com.codedisaster.steamworks.SteamMatchmakingCallback;
import com.codedisaster.steamworks.SteamMatchmakingKeyValuePair;
import java.lang.reflect.Field;
import java.util.List;
import sun.misc.Unsafe;

public class VDSMatchmaking extends SteamMatchmaking {
  public VDSMatchmaking() {
    super((SteamMatchmakingCallback)null);
  }

  public static SteamMatchmaking createProxy() {
    try {
      Field field = Unsafe.class.getDeclaredField("theUnsafe");
      field.setAccessible(true);
      return (SteamMatchmaking)((Unsafe)field.get(null)).allocateInstance(VDSMatchmaking.class);
    } catch (Throwable ignored) {
      try {
        return new VDSMatchmaking();
      } catch (Throwable ignoredAgain) {
        return null;
      }
    }
  }

  public int getNumLobbyMembers(SteamID lobbyID) {
    int size = VDSClient.getLobbyMemberSteamIDs().size();
    if (size > 0) {
      return size;
    }
    return Math.max(0, SteamMultiManager.lobbyData.lobbyPlayers);
  }

  public SteamID getLobbyMemberByIndex(SteamID lobbyID, int index) {
    List<SteamID> members = VDSClient.getLobbyMemberSteamIDs();
    if (index >= 0 && index < members.size()) {
      return members.get(index);
    }
    if (index == 0) {
      return VDSClient.getHostSteamID();
    }
    return VDSClient.getLocalSteamID();
  }

  public SteamID getLobbyOwner(SteamID lobbyID) {
    return VDSClient.getHostSteamID();
  }

  public int getLobbyMemberLimit(SteamID lobbyID) {
    int max = SteamMultiManager.lobbyData.lobbyPlayersMax;
    return max > 0 ? max : 32;
  }

  public String getLobbyData(SteamID lobbyID, String key) {
    if ("name".equals(key)) return safe(SteamMultiManager.lobbyData.lobbyName);
    if ("map_id".equals(key)) return safe(SteamMultiManager.lobbyData.lobbyMapID);
    if ("scenario_id".equals(key)) return safe(SteamMultiManager.lobbyData.lobbyScenarioID);
    if ("save_key".equals(key)) return safe(SteamMultiManager.lobbyData.saveKey);
    if ("password".equals(key)) return safe(SteamMultiManager.lobbyData.password);
    if ("game_started".equals(key)) return SteamMultiManager.lobbyData.gameStarted ? "1" : "0";
    if ("coop_enabled".equals(key)) return SteamMultiManager.lobbyData.coopEnabled ? "1" : "0";
    if ("fog".equals(key)) return SteamMultiManager.lobbyData.FOG_OF_WAR ? "1" : "0";
    if ("difficulty".equals(key)) return Integer.toString(SteamMultiManager.lobbyData.difficulty);
    return "";
  }

  public boolean setLobbyData(SteamID lobbyID, String key, String value) {
    if ("password".equals(key)) SteamMultiManager.lobbyData.password = safe(value);
    if ("game_started".equals(key)) SteamMultiManager.lobbyData.gameStarted = "1".equals(value);
    if ("coop_enabled".equals(key)) SteamMultiManager.lobbyData.coopEnabled = "1".equals(value);
    if ("fog".equals(key)) SteamMultiManager.lobbyData.FOG_OF_WAR = "1".equals(value);
    return true;
  }

  public boolean setLobbyData(SteamID lobbyID, SteamMatchmakingKeyValuePair keyValuePair) {
    return true;
  }

  public String getLobbyMemberData(SteamID lobbyID, SteamID userID, String key) {
    return "";
  }

  public void setLobbyMemberData(SteamID lobbyID, String key, String value) {}

  public void setLobbyMemberData(SteamID lobbyID, SteamMatchmakingKeyValuePair keyValuePair) {}

  public SteamAPICall requestLobbyList() {
    VDSClient.requestLobbyList();
    return null;
  }

  public SteamID getLobbyByIndex(int index) {
    if (index >= 0 && index < SteamMultiManager.lobbiesList.size()) {
      return SteamMultiManager.lobbiesList.get(index).lobbyID;
    }
    return VDSClient.getLocalSteamID();
  }

  public SteamAPICall joinLobby(SteamID lobbyID) {
    VDSClient.joinLobby(lobbyID, "");
    return null;
  }

  public void leaveLobby(SteamID lobbyID) {
    VDSClient.leaveLobby();
  }

  public boolean sendLobbyChatMsg(SteamID lobbyID, String message) {
    VDSClient.sendLobbyText(message);
    return true;
  }

  public boolean setLobbyMemberLimit(SteamID lobbyID, int maxMembers) {
    SteamMultiManager.lobbyData.lobbyPlayersMax = maxMembers;
    return true;
  }

  public boolean setLobbyJoinable(SteamID lobbyID, boolean joinable) {
    return true;
  }

  public boolean setLobbyOwner(SteamID lobbyID, SteamID userID) {
    return true;
  }

  public void dispose() {}

  private static String safe(String value) {
    return value == null ? "" : value;
  }
}
