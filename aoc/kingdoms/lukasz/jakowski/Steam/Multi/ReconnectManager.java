package aoc.kingdoms.lukasz.jakowski.Steam.Multi;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.codedisaster.steamworks.SteamID;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ReconnectManager {
  public static boolean enabled = true;
  public static final long DEFAULT_RECONNECT_GRACE_MS = 300000L;
  public static long reconnectGraceMs = DEFAULT_RECONNECT_GRACE_MS;

  public static class Reservation {
    public String playerId = "";
    public String playerName = "";
    public String saveKey = "";
    public int civID = 0;
    public long expiresAt = 0L;
  }

  private static final Map<String, Reservation> reservations = new HashMap<String, Reservation>();

  private static String normalize(String value) {
    return (value == null) ? "" : value;
  }

  public static void update() {
    purgeExpired();
  }

  public static void clearReservations() {
    reservations.clear();
  }

  public static void handleLobbyMemberLeft(SteamID memberID, boolean canReserve) {
    if (!enabled || !canReserve || memberID == null || !SteamMultiManager.isHost()) {
      return;
    }
    try {
      if (SteamMultiManager.lobbyData == null || !SteamMultiManager.lobbyData.gameStarted || HotJoinManager.isInProgress()) {
        return;
      }
      M_Players.PlayerCiv player = M_Players.getPlayerBySteamID(memberID);
      if (player == null || player.civID <= 0) {
        return;
      }
      Reservation reservation = new Reservation();
      reservation.playerId = memberID.toString();
      reservation.playerName = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(memberID));
      reservation.saveKey = normalize(SteamMultiManager.lobbyData.saveKey);
      reservation.civID = player.civID;
      reservation.expiresAt = System.currentTimeMillis() + reconnectGraceMs;
      reservations.put(reservation.playerId, reservation);
      CFG.LOG("[Reconnect] Oyuncu ulkesi rezerve edildi -> " + reservation.playerName + " civ=" + reservation.civID + " sure=" + getRemainingSeconds(reservation.playerId) + "s");
      Game.menuManager.addToastGold("Reconnect rezervi: " + reservation.playerName + " (" + Game.getCiv(reservation.civID).getCivName() + ")", Images.v, 5000);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void handleLobbyMemberEntered(SteamID memberID) {
    if (memberID == null || !SteamMultiManager.isHost()) {
      return;
    }
    purgeExpired();
    Reservation reservation = getReservation(memberID.toString());
    if (reservation != null) {
      CFG.LOG("[Reconnect] Reconnect adayi geri geldi -> " + reservation.playerName + " civ=" + reservation.civID);
    }
  }

  public static boolean toggleEnabled() {
    enabled = !enabled;
    CFG.LOG("[Reconnect] Admin toggle -> " + (enabled ? "enabled" : "disabled"));
    return enabled;
  }

  public static long cycleReconnectGraceMs() {
    if (reconnectGraceMs < 300000L) {
      reconnectGraceMs = 300000L;
    } else if (reconnectGraceMs < 600000L) {
      reconnectGraceMs = 600000L;
    } else if (reconnectGraceMs < 900000L) {
      reconnectGraceMs = 900000L;
    } else {
      reconnectGraceMs = 180000L;
    }
    CFG.LOG("[Reconnect] Admin grace window -> " + (reconnectGraceMs / 1000L) + "s");
    return reconnectGraceMs;
  }

  public static int getReservationCount() {
    purgeExpired();
    return reservations.size();
  }

  public static String getGraceLabel() {
    long seconds = Math.max(1L, reconnectGraceMs / 1000L);
    if (seconds % 60L == 0L) {
      return (seconds / 60L) + "m";
    }
    return seconds + "s";
  }

  public static String getAdminSummary() {
    purgeExpired();
    return "Reconnect: " + (enabled ? "ON" : "OFF") + " | lock=" + getGraceLabel() + " | reserved=" + reservations.size();
  }

  public static String getReservationsSummary() {
    purgeExpired();
    if (reservations.isEmpty()) {
      return "Reconnect locks: none";
    }
    StringBuilder out = new StringBuilder("Reconnect locks: ");
    int added = 0;
    for (Reservation reservation : reservations.values()) {
      if (reservation == null) {
        continue;
      }
      if (added > 0) {
        out.append(", ");
      }
      out.append(reservation.playerName).append(" ");
      try {
        out.append(Game.getCiv(reservation.civID).getCivName());
      } catch (Exception ex) {
        out.append("civ=").append(reservation.civID);
      }
      out.append(" ").append(getRemainingSeconds(reservation.playerId)).append("s");
      added++;
      if (added >= 3) {
        int more = reservations.size() - added;
        if (more > 0) {
          out.append(", +").append(more);
        }
        break;
      }
    }
    return out.toString();
  }

  public static Reservation getReservation(String playerId) {
    purgeExpired();
    Reservation reservation = reservations.get(normalize(playerId));
    if (reservation == null) {
      return null;
    }
    if (reservation.expiresAt <= System.currentTimeMillis()) {
      reservations.remove(reservation.playerId);
      return null;
    }
    return reservation;
  }

  public static boolean isReconnectCandidate(String playerId) {
    return getReservation(playerId) != null;
  }

  public static int getReservedCiv(String playerId) {
    Reservation reservation = getReservation(playerId);
    return (reservation == null) ? 0 : reservation.civID;
  }

  public static boolean isCountryReservedForOther(int civID, String playerId) {
    purgeExpired();
    String normalizedPlayerId = normalize(playerId);
    Iterator<Reservation> iterator = reservations.values().iterator();
    while (iterator.hasNext()) {
      Reservation reservation = iterator.next();
      if (reservation.expiresAt <= System.currentTimeMillis()) {
        iterator.remove();
        continue;
      }
      if (reservation.civID == civID && !reservation.playerId.equals(normalizedPlayerId)) {
        return true;
      }
    }
    return false;
  }

  public static void completeReconnect(String playerId) {
    Reservation reservation = reservations.remove(normalize(playerId));
    if (reservation != null) {
      CFG.LOG("[Reconnect] Rezerv tamamlandi -> " + reservation.playerName + " civ=" + reservation.civID);
    }
  }

  public static String getLobbyStatusSuffix(String playerId) {
    Reservation reservation = getReservation(playerId);
    if (reservation == null) {
      return "";
    }
    return " [Reconnect " + getRemainingSeconds(playerId) + "s]";
  }

  public static long getRemainingSeconds(String playerId) {
    Reservation reservation = reservations.get(normalize(playerId));
    if (reservation == null) {
      return 0L;
    }
    return Math.max(0L, (reservation.expiresAt - System.currentTimeMillis()) / 1000L);
  }

  private static void purgeExpired() {
    long now = System.currentTimeMillis();
    Iterator<Map.Entry<String, Reservation>> iterator = reservations.entrySet().iterator();
    while (iterator.hasNext()) {
      Map.Entry<String, Reservation> entry = iterator.next();
      Reservation reservation = entry.getValue();
      if (reservation == null || reservation.expiresAt <= now) {
        if (reservation != null) {
          CFG.LOG("[Reconnect] Rezerv zaman asimina ugradi -> " + reservation.playerName + " civ=" + reservation.civID);
        }
        iterator.remove();
      }
    }
  }
}
