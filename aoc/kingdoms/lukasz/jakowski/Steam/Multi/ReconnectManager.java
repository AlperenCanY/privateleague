/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class ReconnectManager {
/*     */   public static boolean enabled = true;
/*     */   public static final long DEFAULT_RECONNECT_GRACE_MS = 300000L;
/*  15 */   public static long reconnectGraceMs = 300000L;
/*     */   
/*     */   public static class Reservation {
/*  18 */     public String playerId = "";
/*  19 */     public String playerName = "";
/*  20 */     public String saveKey = "";
/*  21 */     public int civID = 0;
/*  22 */     public long expiresAt = 0L;
/*     */   }
/*     */   
/*  25 */   private static final Map<String, Reservation> reservations = new HashMap<>();
/*     */   
/*     */   private static String normalize(String paramString) {
/*  28 */     return (paramString == null) ? "" : paramString;
/*     */   }
/*     */   
/*     */   public static void update() {
/*  32 */     purgeExpired();
/*     */   }
/*     */   
/*     */   public static void clearReservations() {
/*  36 */     reservations.clear();
/*     */   }
/*     */   
/*     */   public static void handleLobbyMemberLeft(SteamID paramSteamID, boolean paramBoolean) {
/*  40 */     if (!enabled || !paramBoolean || paramSteamID == null || !SteamMultiManager.isHost()) {
/*     */       return;
/*     */     }
/*     */     try {
/*  44 */       if (SteamMultiManager.lobbyData == null || !SteamMultiManager.lobbyData.gameStarted || HotJoinManager.isInProgress()) {
/*     */         return;
/*     */       }
/*  47 */       M_Players.PlayerCiv playerCiv = M_Players.getPlayerBySteamID(paramSteamID);
/*  48 */       if (playerCiv == null || playerCiv.civID <= 0) {
/*     */         return;
/*     */       }
/*  51 */       Reservation reservation = new Reservation();
/*  52 */       reservation.playerId = paramSteamID.toString();
/*  53 */       reservation.playerName = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID));
/*  54 */       reservation.saveKey = normalize(SteamMultiManager.lobbyData.saveKey);
/*  55 */       reservation.civID = playerCiv.civID;
/*  56 */       reservation.expiresAt = System.currentTimeMillis() + reconnectGraceMs;
/*  57 */       reservations.put(reservation.playerId, reservation);
/*  58 */       CFG.LOG("[Reconnect] Oyuncu ulkesi rezerve edildi -> " + reservation.playerName + " civ=" + reservation.civID + " sure=" + getRemainingSeconds(reservation.playerId) + "s");
/*  59 */       Game.menuManager.addToastGold("Reconnect rezervi: " + reservation.playerName + " (" + Game.getCiv(reservation.civID).getCivName() + ")", Images.v, 5000);
/*  60 */     } catch (Exception exception) {
/*  61 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void handleLobbyMemberEntered(SteamID paramSteamID) {
/*  66 */     if (paramSteamID == null || !SteamMultiManager.isHost()) {
/*     */       return;
/*     */     }
/*  69 */     purgeExpired();
/*  70 */     Reservation reservation = getReservation(paramSteamID.toString());
/*  71 */     if (reservation != null) {
/*  72 */       CFG.LOG("[Reconnect] Reconnect adayi geri geldi -> " + reservation.playerName + " civ=" + reservation.civID);
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean toggleEnabled() {
/*  77 */     enabled = !enabled;
/*  78 */     CFG.LOG("[Reconnect] Admin toggle -> " + (enabled ? "enabled" : "disabled"));
/*  79 */     return enabled;
/*     */   }
/*     */   
/*     */   public static long cycleReconnectGraceMs() {
/*  83 */     if (reconnectGraceMs < 300000L) {
/*  84 */       reconnectGraceMs = 300000L;
/*  85 */     } else if (reconnectGraceMs < 600000L) {
/*  86 */       reconnectGraceMs = 600000L;
/*  87 */     } else if (reconnectGraceMs < 900000L) {
/*  88 */       reconnectGraceMs = 900000L;
/*     */     } else {
/*  90 */       reconnectGraceMs = 180000L;
/*     */     } 
/*  92 */     CFG.LOG("[Reconnect] Admin grace window -> " + reconnectGraceMs / 1000L + "s");
/*  93 */     return reconnectGraceMs;
/*     */   }
/*     */   
/*     */   public static int getReservationCount() {
/*  97 */     purgeExpired();
/*  98 */     return reservations.size();
/*     */   }
/*     */   
/*     */   public static String getGraceLabel() {
/* 102 */     long l = Math.max(1L, reconnectGraceMs / 1000L);
/* 103 */     if (l % 60L == 0L) {
/* 104 */       return "" + l / 60L + "m";
/*     */     }
/* 106 */     return "" + l + "s";
/*     */   }
/*     */   
/*     */   public static String getAdminSummary() {
/* 110 */     purgeExpired();
/* 111 */     return "Reconnect: " + (enabled ? "ON" : "OFF") + " | lock=" + getGraceLabel() + " | reserved=" + reservations.size();
/*     */   }
/*     */   
/*     */   public static String getReservationsSummary() {
/* 115 */     purgeExpired();
/* 116 */     if (reservations.isEmpty()) {
/* 117 */       return "Reconnect locks: none";
/*     */     }
/* 119 */     StringBuilder stringBuilder = new StringBuilder("Reconnect locks: ");
/* 120 */     byte b = 0;
/* 121 */     for (Reservation reservation : reservations.values()) {
/* 122 */       if (reservation == null) {
/*     */         continue;
/*     */       }
/* 125 */       if (b) {
/* 126 */         stringBuilder.append(", ");
/*     */       }
/* 128 */       stringBuilder.append(reservation.playerName).append(" ");
/*     */       try {
/* 130 */         stringBuilder.append(Game.getCiv(reservation.civID).getCivName());
/* 131 */       } catch (Exception exception) {
/* 132 */         stringBuilder.append("civ=").append(reservation.civID);
/*     */       } 
/* 134 */       stringBuilder.append(" ").append(getRemainingSeconds(reservation.playerId)).append("s");
/* 135 */       b++;
/* 136 */       if (b >= 3) {
/* 137 */         int i = reservations.size() - b;
/* 138 */         if (i > 0) {
/* 139 */           stringBuilder.append(", +").append(i);
/*     */         }
/*     */         break;
/*     */       } 
/*     */     } 
/* 144 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public static Reservation getReservation(String paramString) {
/* 148 */     purgeExpired();
/* 149 */     Reservation reservation = reservations.get(normalize(paramString));
/* 150 */     if (reservation == null) {
/* 151 */       return null;
/*     */     }
/* 153 */     if (reservation.expiresAt <= System.currentTimeMillis()) {
/* 154 */       reservations.remove(reservation.playerId);
/* 155 */       return null;
/*     */     } 
/* 157 */     return reservation;
/*     */   }
/*     */   
/*     */   public static boolean isReconnectCandidate(String paramString) {
/* 161 */     return (getReservation(paramString) != null);
/*     */   }
/*     */   
/*     */   public static int getReservedCiv(String paramString) {
/* 165 */     Reservation reservation = getReservation(paramString);
/* 166 */     return (reservation == null) ? 0 : reservation.civID;
/*     */   }
/*     */   
/*     */   public static boolean isCountryReservedForOther(int paramInt, String paramString) {
/* 170 */     purgeExpired();
/* 171 */     String str = normalize(paramString);
/* 172 */     Iterator<Reservation> iterator = reservations.values().iterator();
/* 173 */     while (iterator.hasNext()) {
/* 174 */       Reservation reservation = iterator.next();
/* 175 */       if (reservation.expiresAt <= System.currentTimeMillis()) {
/* 176 */         iterator.remove();
/*     */         continue;
/*     */       } 
/* 179 */       if (reservation.civID == paramInt && !reservation.playerId.equals(str)) {
/* 180 */         return true;
/*     */       }
/*     */     } 
/* 183 */     return false;
/*     */   }
/*     */   
/*     */   public static void completeReconnect(String paramString) {
/* 187 */     Reservation reservation = reservations.remove(normalize(paramString));
/* 188 */     if (reservation != null) {
/* 189 */       CFG.LOG("[Reconnect] Rezerv tamamlandi -> " + reservation.playerName + " civ=" + reservation.civID);
/*     */     }
/*     */   }
/*     */   
/*     */   public static String getLobbyStatusSuffix(String paramString) {
/* 194 */     Reservation reservation = getReservation(paramString);
/* 195 */     if (reservation == null) {
/* 196 */       return "";
/*     */     }
/* 198 */     return " [Reconnect " + getRemainingSeconds(paramString) + "s]";
/*     */   }
/*     */   
/*     */   public static long getRemainingSeconds(String paramString) {
/* 202 */     Reservation reservation = reservations.get(normalize(paramString));
/* 203 */     if (reservation == null) {
/* 204 */       return 0L;
/*     */     }
/* 206 */     return Math.max(0L, (reservation.expiresAt - System.currentTimeMillis()) / 1000L);
/*     */   }
/*     */   
/*     */   private static void purgeExpired() {
/* 210 */     long l = System.currentTimeMillis();
/* 211 */     Iterator<Map.Entry> iterator = reservations.entrySet().iterator();
/* 212 */     while (iterator.hasNext()) {
/* 213 */       Map.Entry entry = iterator.next();
/* 214 */       Reservation reservation = (Reservation)entry.getValue();
/* 215 */       if (reservation == null || reservation.expiresAt <= l) {
/* 216 */         if (reservation != null) {
/* 217 */           CFG.LOG("[Reconnect] Rezerv zaman asimina ugradi -> " + reservation.playerName + " civ=" + reservation.civID);
/*     */         }
/* 219 */         iterator.remove();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\ReconnectManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */