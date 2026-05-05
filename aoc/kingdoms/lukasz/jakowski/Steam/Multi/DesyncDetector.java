/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.zip.CRC32;
/*     */ 
/*     */ public class DesyncDetector
/*     */ {
/*     */   public static boolean enabled = true;
/*     */   public static boolean autoRecoverWithHotJoinSave = true;
/*     */   public static final long DEFAULT_CHECK_INTERVAL_MS = 60000L;
/*  23 */   public static long checkIntervalMs = 60000L;
/*     */   
/*     */   private static final long WARNING_COOLDOWN_MS = 20000L;
/*     */   private static final int MISMATCHES_BEFORE_WARNING = 2;
/*     */   private static final int MISMATCHES_BEFORE_RECOVERY = 3;
/*  28 */   private static int checkId = 0;
/*  29 */   private static int lastCheckTurn = -1;
/*  30 */   private static long lastCheckSentAt = 0L;
/*  31 */   private static long gameStartedAt = 0L;
/*  32 */   private static long lastHostChecksum = 0L;
/*  33 */   private static int lastRecoveryCheckId = -1;
/*  34 */   private static final Map<String, Integer> mismatchCounts = new HashMap<>();
/*  35 */   private static final Map<String, Integer> turnMismatchCounts = new HashMap<>();
/*  36 */   private static final Map<String, Long> lastWarningAt = new HashMap<>();
/*     */   
/*     */   private static String normalize(String paramString) {
/*  39 */     return (paramString == null) ? "" : paramString;
/*     */   }
/*     */   
/*     */   public static void clear() {
/*  43 */     checkId = 0;
/*  44 */     lastCheckTurn = -1;
/*  45 */     lastCheckSentAt = 0L;
/*  46 */     gameStartedAt = 0L;
/*  47 */     lastHostChecksum = 0L;
/*  48 */     lastRecoveryCheckId = -1;
/*  49 */     mismatchCounts.clear();
/*  50 */     turnMismatchCounts.clear();
/*  51 */     lastWarningAt.clear();
/*     */   }
/*     */   
/*     */   public static void update() {
/*  55 */     if (!enabled || HotJoinManager.isInProgress()) {
/*     */       return;
/*     */     }
/*     */     try {
/*  59 */       if (M_StartGame.isStartInProgress()) {
/*     */         return;
/*     */       }
/*  62 */       if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null || !SteamMultiManager.lobbyData.gameStarted) {
/*     */         return;
/*     */       }
/*  65 */       if (!SteamMultiManager.isHost()) {
/*     */         return;
/*     */       }
/*  68 */       long l = System.currentTimeMillis();
/*  69 */       if (gameStartedAt <= 0L || l - gameStartedAt < 15000L) {
/*     */         return;
/*     */       }
/*  72 */       if (lastCheckSentAt > 0L && l - lastCheckSentAt < checkIntervalMs) {
/*     */         return;
/*     */       }
/*  75 */       sendCheckRequest();
/*  76 */     } catch (Exception exception) {
/*  77 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendCheckRequest() {
/*  82 */     checkId++;
/*  83 */     lastCheckTurn = Game_Calendar.TURN_ID;
/*  84 */     lastHostChecksum = buildChecksum();
/*  85 */     lastCheckSentAt = System.currentTimeMillis();
/*  86 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*  87 */     byteBuffer.putInt(M_MessageType.DESYNC_CHECK_REQUEST.ordinal());
/*  88 */     byteBuffer.putInt(checkId);
/*  89 */     byteBuffer.putInt(lastCheckTurn);
/*  90 */     byteBuffer.putLong(lastHostChecksum);
/*  91 */     M_Helper.writeStringToBuffer(byteBuffer, buildDetail());
/*  92 */     byteBuffer.flip();
/*  93 */     SteamMultiManager.sendDataToPlayers(byteBuffer);
/*  94 */     CFG.LOG("[Desync] Check gonderildi id=" + checkId + " turn=" + lastCheckTurn + " checksum=" + Long.toHexString(lastHostChecksum));
/*     */   }
/*     */   
/*     */   public static void readCheckRequest(ByteBuffer paramByteBuffer) {
/*  98 */     int i = paramByteBuffer.getInt();
/*  99 */     int j = paramByteBuffer.getInt();
/* 100 */     paramByteBuffer.getLong();
/* 101 */     M_Helper.readStringFromBuffer(paramByteBuffer);
/* 102 */     if (!enabled || SteamMultiManager.isHost()) {
/*     */       return;
/*     */     }
/*     */     try {
/* 106 */       long l = buildChecksum();
/* 107 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 108 */       byteBuffer.putInt(M_MessageType.DESYNC_CHECK_RESPONSE.ordinal());
/* 109 */       byteBuffer.putInt(i);
/* 110 */       byteBuffer.putInt(j);
/* 111 */       byteBuffer.putInt(Game_Calendar.TURN_ID);
/* 112 */       byteBuffer.putLong(l);
/* 113 */       M_Helper.writeStringToBuffer(byteBuffer, buildDetail());
/* 114 */       byteBuffer.flip();
/* 115 */       SteamMultiManager.sendDataToHost(byteBuffer);
/* 116 */       CFG.LOG("[Desync] Check cevaplandi id=" + i + " hostTurn=" + j + " localTurn=" + Game_Calendar.TURN_ID + " checksum=" + Long.toHexString(l));
/* 117 */     } catch (Exception exception) {
/* 118 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCheckResponse(ByteBuffer paramByteBuffer, SteamID paramSteamID) {
/* 123 */     int i = paramByteBuffer.getInt();
/* 124 */     int j = paramByteBuffer.getInt();
/* 125 */     int k = paramByteBuffer.getInt();
/* 126 */     long l = paramByteBuffer.getLong();
/* 127 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 128 */     if (!enabled || !SteamMultiManager.isHost() || paramSteamID == null || i != checkId || j != lastCheckTurn) {
/*     */       return;
/*     */     }
/* 131 */     String str2 = paramSteamID.toString();
/* 132 */     if (k != lastCheckTurn) {
/* 133 */       int n = increment(turnMismatchCounts, str2);
/* 134 */       CFG.LOG("[Desync] Turn farki -> " + str2 + " hostTurn=" + lastCheckTurn + " clientTurn=" + k + " count=" + n + " detail=" + str1);
/* 135 */       if (n >= 3) {
/* 136 */         warnAll(paramSteamID, "Turn farki algilandi", lastHostChecksum, l, n);
/* 137 */         triggerRecovery(paramSteamID, "Turn farki algilandi", n);
/*     */       } 
/*     */       return;
/*     */     } 
/* 141 */     turnMismatchCounts.remove(str2);
/* 142 */     if (l == lastHostChecksum) {
/* 143 */       mismatchCounts.remove(str2);
/* 144 */       CFG.LOG("[Desync] OK -> " + str2 + " checksum=" + Long.toHexString(l));
/*     */       return;
/*     */     } 
/* 147 */     int m = increment(mismatchCounts, str2);
/* 148 */     CFG.LOG("[Desync] MISMATCH -> " + str2 + " count=" + m + " host=" + Long.toHexString(lastHostChecksum) + " client=" + Long.toHexString(l) + " detail=" + str1);
/* 149 */     if (m >= 2) {
/* 150 */       warnAll(paramSteamID, "Sync riski algilandi", lastHostChecksum, l, m);
/*     */     }
/* 152 */     if (m >= 3) {
/* 153 */       triggerRecovery(paramSteamID, "Sync riski algilandi", m);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void readWarning(ByteBuffer paramByteBuffer) {
/* 158 */     String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 159 */     String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 160 */     String str3 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 161 */     String str4 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 162 */     int i = paramByteBuffer.getInt();
/* 163 */     String str5 = str2 + ": " + str1 + " (" + i + "x)";
/* 164 */     CFG.LOG("[Desync] Warning alindi -> " + str5 + " host=" + str3 + " client=" + str4);
/* 165 */     Game.menuManager.addToast_Error(str5, Images.x);
/*     */   }
/*     */   
/*     */   public static boolean toggleEnabled() {
/* 169 */     enabled = !enabled;
/* 170 */     CFG.LOG("[Desync] Admin toggle -> " + (enabled ? "enabled" : "disabled"));
/* 171 */     return enabled;
/*     */   }
/*     */   
/*     */   public static boolean toggleAutoRecovery() {
/* 175 */     autoRecoverWithHotJoinSave = !autoRecoverWithHotJoinSave;
/* 176 */     CFG.LOG("[Desync] Admin auto recovery -> " + (autoRecoverWithHotJoinSave ? "enabled" : "disabled"));
/* 177 */     return autoRecoverWithHotJoinSave;
/*     */   }
/*     */   
/*     */   public static long cycleCheckIntervalMs() {
/* 181 */     if (checkIntervalMs < 60000L) {
/* 182 */       checkIntervalMs = 60000L;
/* 183 */     } else if (checkIntervalMs < 120000L) {
/* 184 */       checkIntervalMs = 120000L;
/*     */     } else {
/* 186 */       checkIntervalMs = 30000L;
/*     */     } 
/* 188 */     CFG.LOG("[Desync] Admin check interval -> " + (checkIntervalMs / 1000L) + "s");
/* 189 */     return checkIntervalMs;
/*     */   }
/*     */   
/*     */   public static boolean forceCheckNow() {
/* 193 */     if (!enabled || !SteamMultiManager.isHost() || HotJoinManager.isInProgress() || M_StartGame.isStartInProgress()) {
/* 194 */       return false;
/*     */     }
/* 196 */     if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null || !SteamMultiManager.lobbyData.gameStarted) {
/* 197 */       return false;
/*     */     }
/* 199 */     sendCheckRequest();
/* 200 */     return true;
/*     */   }
/*     */   
/*     */   public static void markGameStarted() {
/* 204 */     gameStartedAt = System.currentTimeMillis();
/* 205 */     lastCheckSentAt = gameStartedAt;
/* 206 */     CFG.LOG("[Desync] Baslangic bekleme aktif: 15s");
/*     */   }
/*     */   
/*     */   public static String getIntervalLabel() {
/* 210 */     long l = Math.max(1L, checkIntervalMs / 1000L);
/* 211 */     if (l % 60L == 0L) {
/* 212 */       return (l / 60L) + "m";
/*     */     }
/* 214 */     return l + "s";
/*     */   }
/*     */   
/*     */   public static String getAdminSummary() {
/* 218 */     return "Desync: " + (enabled ? "ON" : "OFF") + " | autoRecovery=" + (autoRecoverWithHotJoinSave ? "ON" : "OFF") + " | interval=" + getIntervalLabel() + " | check=#" + checkId + " | risks=" + mismatchCounts.size();
/*     */   }
/*     */   
/*     */   private static void warnAll(SteamID paramSteamID, String paramString, long paramLong1, long paramLong2, int paramInt) {
/* 222 */     String str1 = paramSteamID.toString();
/* 223 */     long l = System.currentTimeMillis();
/* 224 */     Long long_ = lastWarningAt.get(str1);
/* 225 */     if (long_ != null && l - long_.longValue() < 20000L) {
/*     */       return;
/*     */     }
/* 228 */     lastWarningAt.put(str1, Long.valueOf(l));
/* 229 */     String str2 = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID));
/* 230 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/* 231 */     byteBuffer.putInt(M_MessageType.DESYNC_WARNING.ordinal());
/* 232 */     M_Helper.writeStringToBuffer(byteBuffer, str2);
/* 233 */     M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 234 */     M_Helper.writeStringToBuffer(byteBuffer, Long.toHexString(paramLong1));
/* 235 */     M_Helper.writeStringToBuffer(byteBuffer, Long.toHexString(paramLong2));
/* 236 */     byteBuffer.putInt(paramInt);
/* 237 */     byteBuffer.flip();
/* 238 */     SteamMultiManager.sendDataToPlayers(byteBuffer);
/* 239 */     Game.menuManager.addToast_Error(paramString + ": " + str2, Images.x);
/* 240 */     CFG.LOG("[Desync] Warning yayinlandi -> " + str2 + " reason=" + paramString + " count=" + paramInt);
/*     */   }
/*     */   
/*     */   private static void triggerRecovery(SteamID paramSteamID, String paramString, int paramInt) {
/* 244 */     if (!autoRecoverWithHotJoinSave || lastRecoveryCheckId == checkId || HotJoinManager.isInProgress()) {
/*     */       return;
/*     */     }
/* 247 */     lastRecoveryCheckId = checkId;
/* 248 */     String str1 = normalize(SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID));
/* 249 */     String str2 = paramString + ": " + str1 + " (" + paramInt + "x)";
/* 250 */     CFG.LOG("[Desync] HotJoin save-lobby recovery deneniyor -> " + str2);
/* 251 */     if (!HotJoinManager.startDesyncRecovery(str2)) {
/* 252 */       CFG.LOG("[Desync] Recovery baslatilamadi -> " + str2);
/*     */     }
/*     */   }
/*     */   
/*     */   private static int increment(Map<String, Integer> paramMap, String paramString) {
/* 257 */     Integer integer = paramMap.get(paramString);
/* 258 */     boolean bool = (integer == null) ? true : (integer.intValue() + 1);
/* 259 */     paramMap.put(paramString, Integer.valueOf(bool));
/* 260 */     return bool;
/*     */   }
/*     */   
/*     */   private static String buildDetail() {
/* 264 */     return "turn=" + Game_Calendar.TURN_ID + ",date=" + Game_Calendar.currentDay + "/" + Game_Calendar.currentMonth + "/" + Game_Calendar.currentYear;
/*     */   }
/*     */   
/*     */   public static long buildChecksum() {
/* 268 */     CRC32 cRC32 = new CRC32();
/*     */     try {
/* 270 */       updateInt(cRC32, Game_Calendar.TURN_ID);
/* 271 */       updateInt(cRC32, Game_Calendar.TURN_ID_HOST);
/* 272 */       updateInt(cRC32, Game_Calendar.currentDay);
/* 273 */       updateInt(cRC32, Game_Calendar.currentMonth);
/* 274 */       updateInt(cRC32, Game_Calendar.currentYear);
/* 275 */       updateInt(cRC32, Game_Calendar.HOUR);
/* 276 */       updatePlayers(cRC32);
/* 277 */       updateCivilizations(cRC32);
/* 278 */       updateProvinces(cRC32);
/* 279 */     } catch (Exception exception) {
/* 280 */       CFG.exceptionStack(exception);
/*     */     } 
/* 282 */     return cRC32.getValue();
/*     */   }
/*     */   
/*     */   private static void updatePlayers(CRC32 paramCRC32) {
/* 286 */     ArrayList<String> arrayList = new ArrayList(); byte b;
/* 287 */     for (b = 0; b < M_Players.players.size(); b++) {
/* 288 */       M_Players.PlayerCiv playerCiv = M_Players.players.get(b);
/* 289 */       if (playerCiv != null && playerCiv.playerID != null)
/*     */       {
/*     */         
/* 292 */         arrayList.add(playerCiv.playerID.toString() + ":" + playerCiv.civID + ":" + playerCiv.inTurnID); } 
/*     */     } 
/* 294 */     Collections.sort(arrayList);
/* 295 */     updateInt(paramCRC32, arrayList.size());
/* 296 */     for (b = 0; b < arrayList.size(); b++) {
/* 297 */       updateString(paramCRC32, arrayList.get(b));
/*     */     }
/*     */   }
/*     */   
/*     */   private static void updateCivilizations(CRC32 paramCRC32) {
/* 302 */     updateInt(paramCRC32, Game.getCivsSize());
/* 303 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 304 */       Civilization civilization = Game.getCiv(b);
/* 305 */       if (civilization == null) {
/* 306 */         updateInt(paramCRC32, -1);
/*     */       } else {
/*     */         
/* 309 */         updateInt(paramCRC32, b);
/* 310 */         updateInt(paramCRC32, civilization.getNumOfProvinces());
/* 311 */         updateInt(paramCRC32, civilization.getCapitalProvinceID());
/* 312 */         updateInt(paramCRC32, civilization.iIdeologyID);
/* 313 */         updateInt(paramCRC32, civilization.iGroupID);
/* 314 */         updateInt(paramCRC32, civilization.iRegiments);
/* 315 */         updateScaled(paramCRC32, civilization.fGold, 100.0F);
/* 316 */         updateScaled(paramCRC32, civilization.fLegacy, 100.0F);
/* 317 */         updateLong(paramCRC32, Math.round(civilization.fManpower));
/* 318 */         updateScaled(paramCRC32, civilization.fDiplomacy, 100.0F);
/* 319 */         for (byte b1 = 0; b1 < civilization.getNumOfProvinces(); b1++)
/* 320 */           updateInt(paramCRC32, civilization.getProvinceID(b1)); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void updateProvinces(CRC32 paramCRC32) {
/* 326 */     int i = Game.getProvincesSize();
/* 327 */     updateInt(paramCRC32, i);
/* 328 */     for (byte b = 0; b < i; b++) {
/* 329 */       Province province = Game.getProvince(b);
/* 330 */       if (province == null) {
/* 331 */         updateInt(paramCRC32, -1);
/*     */       } else {
/*     */         
/* 334 */         updateInt(paramCRC32, province.getCivID());
/* 335 */         updateInt(paramCRC32, province.isOccupied() ? 1 : 0);
/* 336 */         updateInt(paramCRC32, province.getArmySize());
/* 337 */         updateInt(paramCRC32, province.getInfrastructure());
/* 338 */         updateScaled(paramCRC32, province.getEconomy(), 10.0F);
/* 339 */         updateScaled(paramCRC32, province.getManpower(), 10.0F);
/* 340 */         updateScaled(paramCRC32, province.getTaxEfficiency(), 10.0F);
/* 341 */         updateScaled(paramCRC32, province.getGrowthRate(), 10.0F);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   private static void updateScaled(CRC32 paramCRC32, float paramFloat1, float paramFloat2) {
/* 346 */     updateInt(paramCRC32, Math.round(paramFloat1 * paramFloat2));
/*     */   }
/*     */   
/*     */   private static void updateLong(CRC32 paramCRC32, long paramLong) {
/* 350 */     updateInt(paramCRC32, (int)(paramLong & 0xFFFFFFFFL));
/* 351 */     updateInt(paramCRC32, (int)(paramLong >>> 32L & 0xFFFFFFFFL));
/*     */   }
/*     */   
/*     */   private static void updateInt(CRC32 paramCRC32, int paramInt) {
/* 355 */     paramCRC32.update(paramInt & 0xFF);
/* 356 */     paramCRC32.update(paramInt >>> 8 & 0xFF);
/* 357 */     paramCRC32.update(paramInt >>> 16 & 0xFF);
/* 358 */     paramCRC32.update(paramInt >>> 24 & 0xFF);
/*     */   }
/*     */   
/*     */   private static void updateString(CRC32 paramCRC32, String paramString) {
/* 362 */     String str = normalize(paramString);
/* 363 */     updateInt(paramCRC32, str.length());
/* 364 */     for (byte b = 0; b < str.length(); b++)
/* 365 */       updateInt(paramCRC32, str.charAt(b)); 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\DesyncDetector.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */