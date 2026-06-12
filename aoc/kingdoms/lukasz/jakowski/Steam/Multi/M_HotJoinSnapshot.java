/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ public class M_HotJoinSnapshot
/*     */ {
/*     */   private static final int CHUNK_SIZE = 180000;
/*     */   private static final int MAX_SNAPSHOT_FILES = 512;
/*  23 */   private static final String[] SAVE_FILE_NAMES = new String[] { "Details.json", "Provinces_Data.json", "Provinces_Data2.json", "Provinces_Data3.json", "Provinces_Data4.json", "Provinces_Data5.json", "Provinces_Data6.json", "Provinces_Data7.json", "Provinces_Data8.json", "Provinces_Data9.json", "Provinces_Data10.json", "Provinces_Population.json", "Vassals.json", "Relations.json", "Relations2.json", "Alliances.json", "Rivals.json", "RelationsImprove.json", "RelationsDamage.json", "Defensive.json", "Trcues.json", "NonAggression.json", "MilitaryAccess.json", "Guarantee.json", "Wars.json", "Provinces_BuildingsConstruction.json", "Provinces_InvestEconomy.json", "Provinces_InvestTax.json", "Provinces_InvestManpower.json", "Provinces_InvestGrowth.json", "Provinces_InvestInfrastructure.json", "Provinces_CoreCreation.json", "Provinces_Conversion.json", "Provinces_WonderConstruction.json", "NukesProduction.json", "UnlockedTechnologies.json", "ResearchProgress.json", "Laws.json", "RecruitArmy.json", "RecruitArmyCreate.json", "Advantages.json", "Plagues.json", "Provinces_Plagues.json", "Rulers.json", "RulersBonuses.json", "AdvisorAdministration.json", "AdvisorAdministrationBonuses.json", "AdvisorEconomy.json", "AdvisorEconomyBonuses.json", "AdvisorInnovation.json", "AdvisorInnovationBonuses.json", "AdvisorMilitary.json", "AdvisorMilitaryBonuses.json", "GeneralsNotAssigned.json", "EventsData.json", "EventsData2.json", "EventsData3.json", "Civs.json", "Civs2.json", "Civs3.json", "Civs4.json", "BonusesTemp.json", "EventsVariables.json", "EventsVariables2.json", "GoldenAge.json", "Loans.json", "Legacies.json", "MoveUnits.json", "RebelsMoveUnits.json", "Rebels.json", "Battles.json", "PlayerData.json", "PlayerStats.json", "PlayerStats2.json", "PlayerStats3.json", "AllianceSpecial.json", "AI_Merge.json", "AI_CreateNewArmy.json", "AI_Diplomacy.json", "AI_Budget.json" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int MAX_CHUNKS_PER_FILE = 1024;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int MAX_FILE_BYTES = 134217728;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final long MAX_SNAPSHOT_BYTES = 536870912L;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   private static String incomingSaveKey = "";
/* 106 */   private static int expectedFiles = 0;
/* 107 */   private static int receivedFiles = 0;
/* 108 */   private static long receivedBytes = 0L;
/* 109 */   private static final Map<String, IncomingFileState> incomingFiles = new HashMap<>();
/* 110 */   private static final Set<String> receivedFileNames = new HashSet<>();
/*     */   
/*     */   private static class IncomingFileState {
/* 113 */     ByteArrayOutputStream output = new ByteArrayOutputStream();
/* 114 */     int expectedChunks = 0;
/* 115 */     int receivedChunks = 0;
/* 116 */     int receivedBytes = 0;
/*     */   }
/*     */   
/*     */   private static String normalize(String paramString) {
/* 120 */     return (paramString == null) ? "" : paramString;
/*     */   }
/*     */   
/*     */   private static void clearIncomingSnapshotState() {
/* 124 */     incomingSaveKey = "";
/* 125 */     expectedFiles = 0;
/* 126 */     receivedFiles = 0;
/* 127 */     receivedBytes = 0L;
/* 128 */     incomingFiles.clear();
/* 129 */     receivedFileNames.clear();
/*     */   }
/*     */   
/*     */   private static boolean isSafeSaveKey(String paramString) {
/* 133 */     if (paramString == null || paramString.length() == 0 || paramString.length() > 128) {
/* 134 */       return false;
/*     */     }
/* 136 */     if (paramString.equals(".") || paramString.equals("..") || paramString.indexOf("..") >= 0) {
/* 137 */       return false;
/*     */     }
/* 139 */     for (byte b = 0; b < paramString.length(); b++) {
/* 140 */       char c = paramString.charAt(b);
/* 141 */       if (Character.isISOControl(c) || c == '/' || c == '\\' || c == ':' || c == '*' || c == '?' || c == '"' || c == '<' || c == '>' || c == '|') {
/* 142 */         return false;
/*     */       }
/*     */     } 
/* 145 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean isSafePlainFileName(String paramString) {
/* 149 */     if (paramString == null || paramString.length() == 0 || paramString.length() > 96) {
/* 150 */       return false;
/*     */     }
/* 152 */     if (paramString.equals(".") || paramString.equals("..") || paramString.indexOf("..") >= 0) {
/* 153 */       return false;
/*     */     }
/* 155 */     for (byte b = 0; b < paramString.length(); b++) {
/* 156 */       char c = paramString.charAt(b);
/* 157 */       if ((c < 'A' || c > 'Z') && (c < 'a' || c > 'z') && (c < '0' || c > '9') && c != '_' && c != '.') {
/* 158 */         return false;
/*     */       }
/*     */     } 
/* 161 */     return paramString.endsWith(".json");
/*     */   }
/*     */   
/*     */   private static boolean isIndexedSaveFile(String paramString1, String paramString2) {
/* 165 */     if (!paramString1.startsWith(paramString2) || !paramString1.endsWith(".json")) {
/* 166 */       return false;
/*     */     }
/* 168 */     int i = paramString2.length();
/* 169 */     int j = paramString1.length() - ".json".length();
/* 170 */     if (i >= j) {
/* 171 */       return false;
/*     */     }
/* 173 */     for (int k = i; k < j; k++) {
/* 174 */       char c = paramString1.charAt(k);
/* 175 */       if (c < '0' || c > '9') {
/* 176 */         return false;
/*     */       }
/*     */     } 
/* 179 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean isAllowedSaveFileName(String paramString) {
/* 183 */     if (!isSafePlainFileName(paramString)) {
/* 184 */       return false;
/*     */     }
/* 186 */     if (isIndexedSaveFile(paramString, "Provinces_Buildings_") || isIndexedSaveFile(paramString, "Provinces_Armies_")) {
/* 187 */       return true;
/*     */     }
/* 189 */     for (byte b = 0; b < SAVE_FILE_NAMES.length; b++) {
/* 190 */       if (SAVE_FILE_NAMES[b].equals(paramString)) {
/* 191 */         return true;
/*     */       }
/*     */     } 
/* 194 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean isSnapshotSenderTrusted(SteamID paramSteamID) {
/*     */     try {
/* 199 */       if (paramSteamID == null || SteamMultiManager.steamMatchmaking == null || SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null) {
/* 200 */         return false;
/*     */       }
/* 202 */       SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID);
/* 203 */       return (steamID != null && paramSteamID.equals(steamID));
/* 204 */     } catch (Exception exception) {
/* 205 */       CFG.exceptionStack(exception);
/* 206 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String getSaveFolderPath(String paramString) {
/* 211 */     return "saves/" + Game.map.getFile_ActiveMap_Path() + paramString;
/*     */   }
/*     */   
/*     */   private static FileHandle getSaveFolder(String paramString) {
/* 215 */     return FileManager.getSaveType(getSaveFolderPath(paramString));
/*     */   }
/*     */   
/*     */   private static void ensureSaveListed(String paramString) {
/*     */     try {
/* 220 */       String str1 = "saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt";
/* 221 */       FileHandle fileHandle = FileManager.getSaveType(str1);
/* 222 */       String str2 = fileHandle.exists() ? fileHandle.readString() : "";
/* 223 */       String str3 = paramString + ";";
/* 224 */       if (str2.indexOf(str3) < 0) {
/* 225 */         StringBuilder stringBuilder = new StringBuilder(str2);
/* 226 */         stringBuilder.append(paramString);
/* 227 */         stringBuilder.append(';');
/* 228 */         fileHandle.writeString(stringBuilder.toString(), false);
/*     */       } 
/* 230 */     } catch (Exception exception) {
/* 231 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void requestSnapshot(String paramString) {
/*     */     try {
/* 237 */       paramString = normalize(paramString);
/* 238 */       if (!isSafeSaveKey(paramString)) {
/*     */         return;
/*     */       }
/* 241 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/* 242 */       byteBuffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_REQUEST.ordinal());
/* 243 */       M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 244 */       byteBuffer.flip();
/* 245 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 246 */       Game.menuManager.addToastGold("Receiving Hotjoin Snapshot", Images.world);
/* 247 */     } catch (Exception exception) {
/* 248 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequest(SteamID paramSteamID, ByteBuffer paramByteBuffer) {
/*     */     try {
/* 254 */       if (!SteamMultiManager.isHost()) {
/*     */         return;
/*     */       }
/* 257 */       String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 258 */       if (!isSafeSaveKey(str)) {
/*     */         return;
/*     */       }
/* 261 */       if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.saveKey == null || !str.equals(SteamMultiManager.lobbyData.saveKey)) {
/*     */         return;
/*     */       }
/* 264 */       sendSnapshotToPlayer(paramSteamID, str);
/* 265 */     } catch (Exception exception) {
/* 266 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendSnapshotBegin(SteamID paramSteamID, String paramString, int paramInt) {
/* 271 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/* 272 */     byteBuffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_BEGIN.ordinal());
/* 273 */     M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 274 */     byteBuffer.putInt(paramInt);
/* 275 */     byteBuffer.flip();
/* 276 */     SteamMultiManager.sendDataToPlayer_Large(byteBuffer, paramSteamID);
/*     */   }
/*     */   
/*     */   private static void sendSnapshotComplete(SteamID paramSteamID, String paramString) {
/* 280 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/* 281 */     byteBuffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_COMPLETE.ordinal());
/* 282 */     M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 283 */     byteBuffer.flip();
/* 284 */     SteamMultiManager.sendDataToPlayer_Large(byteBuffer, paramSteamID);
/*     */   }
/*     */   
/*     */   private static void sendSnapshotFileChunk(SteamID paramSteamID, String paramString1, String paramString2, int paramInt1, int paramInt2, byte[] paramArrayOfbyte, int paramInt3, int paramInt4) {
/* 288 */     int i = 4 + M_Helper.calculateStringSize(paramString1) + M_Helper.calculateStringSize(paramString2) + 12 + 4 + paramInt4;
/* 289 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(Math.max(i, 64));
/* 290 */     byteBuffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_FILE_CHUNK.ordinal());
/* 291 */     M_Helper.writeStringToBuffer(byteBuffer, paramString1);
/* 292 */     M_Helper.writeStringToBuffer(byteBuffer, paramString2);
/* 293 */     byteBuffer.putInt(paramInt1);
/* 294 */     byteBuffer.putInt(paramInt2);
/* 295 */     byteBuffer.putInt(paramInt4);
/* 296 */     byteBuffer.put(paramArrayOfbyte, paramInt3, paramInt4);
/* 297 */     byteBuffer.flip();
/* 298 */     SteamMultiManager.sendDataToPlayer_Large(byteBuffer, paramSteamID);
/*     */   }
/*     */   
/*     */   private static void sendSnapshotToPlayer(SteamID paramSteamID, String paramString) {
/*     */     try {
/* 303 */       if (!isSafeSaveKey(paramString)) {
/*     */         return;
/*     */       }
/* 306 */       FileHandle fileHandle = FileManager.loadFile(getSaveFolderPath(paramString));
/* 307 */       if (!fileHandle.exists() || !fileHandle.isDirectory()) {
/*     */         return;
/*     */       }
/* 310 */       FileHandle[] arrayOfFileHandle = fileHandle.list();
/* 311 */       byte b1 = 0; byte b2;
/* 312 */       for (b2 = 0; b2 < arrayOfFileHandle.length; b2++) {
/* 313 */         if (arrayOfFileHandle[b2] != null && !arrayOfFileHandle[b2].isDirectory() && isAllowedSaveFileName(arrayOfFileHandle[b2].name())) {
/* 314 */           b1++;
/*     */         }
/*     */       } 
/* 317 */       if (b1 <= 0 || b1 > 'Ȁ') {
/*     */         return;
/*     */       }
/* 320 */       sendSnapshotBegin(paramSteamID, paramString, b1);
/* 321 */       for (b2 = 0; b2 < arrayOfFileHandle.length; b2++) {
/* 322 */         FileHandle fileHandle1 = arrayOfFileHandle[b2];
/* 323 */         if (fileHandle1 != null && !fileHandle1.isDirectory() && isAllowedSaveFileName(fileHandle1.name())) {
/*     */ 
/*     */           
/* 326 */           byte[] arrayOfByte = fileHandle1.readBytes();
/* 327 */           int i = Math.max(1, (arrayOfByte.length + 180000 - 1) / 180000);
/* 328 */           for (byte b = 0; b < i; b++) {
/* 329 */             int j = b * 180000;
/* 330 */             int k = Math.min(180000, arrayOfByte.length - j);
/* 331 */             sendSnapshotFileChunk(paramSteamID, paramString, fileHandle1.name(), b, i, arrayOfByte, j, k);
/*     */           } 
/*     */         } 
/* 334 */       }  sendSnapshotComplete(paramSteamID, paramString);
/* 335 */     } catch (Exception exception) {
/* 336 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readBegin(SteamID paramSteamID, ByteBuffer paramByteBuffer) {
/*     */     try {
/* 342 */       if (!isSnapshotSenderTrusted(paramSteamID)) {
/*     */         return;
/*     */       }
/* 345 */       String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 346 */       int i = paramByteBuffer.getInt();
/* 347 */       if (!isSafeSaveKey(str) || i <= 0 || i > 512) {
/* 348 */         clearIncomingSnapshotState();
/*     */         return;
/*     */       } 
/* 351 */       incomingSaveKey = str;
/* 352 */       expectedFiles = i;
/* 353 */       receivedFiles = 0;
/* 354 */       receivedBytes = 0L;
/* 355 */       incomingFiles.clear();
/* 356 */       receivedFileNames.clear();
/* 357 */       FileHandle fileHandle = getSaveFolder(incomingSaveKey);
/*     */       try {
/* 359 */         if (fileHandle.exists()) {
/* 360 */           fileHandle.deleteDirectory();
/*     */         }
/* 362 */       } catch (Exception exception) {}
/* 363 */       fileHandle.mkdirs();
/* 364 */     } catch (Exception exception) {
/* 365 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readFileChunk(SteamID paramSteamID, ByteBuffer paramByteBuffer) {
/*     */     try {
/* 371 */       if (!isSnapshotSenderTrusted(paramSteamID)) {
/*     */         return;
/*     */       }
/* 374 */       String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 375 */       String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 376 */       int i = paramByteBuffer.getInt();
/* 377 */       int j = paramByteBuffer.getInt();
/* 378 */       int k = paramByteBuffer.getInt();
/* 379 */       if (!isSafeSaveKey(str1) || !str1.equals(incomingSaveKey) || !isAllowedSaveFileName(str2) || receivedFileNames.contains(str2)) {
/*     */         return;
/*     */       }
/* 382 */       if (i < 0 || j <= 0 || j > 1024 || i >= j || k < 0 || k > 180000 || k > paramByteBuffer.remaining()) {
/*     */         return;
/*     */       }
/* 385 */       IncomingFileState incomingFileState = incomingFiles.get(str2);
/* 386 */       if (incomingFileState == null) {
/* 387 */         incomingFileState = new IncomingFileState();
/* 388 */         incomingFileState.expectedChunks = j;
/* 389 */         incomingFiles.put(str2, incomingFileState);
/*     */       } 
/* 391 */       if (incomingFileState.expectedChunks != j) {
/* 392 */         incomingFiles.remove(str2);
/*     */         return;
/*     */       } 
/* 395 */       if (i != incomingFileState.receivedChunks) {
/*     */         return;
/*     */       }
/* 398 */       if (incomingFileState.receivedBytes + k > 134217728L || receivedBytes + k > 536870912L) {
/* 399 */         incomingFiles.remove(str2);
/*     */         return;
/*     */       } 
/* 402 */       byte[] arrayOfByte = new byte[k];
/* 403 */       paramByteBuffer.get(arrayOfByte);
/* 404 */       incomingFileState.output.write(arrayOfByte);
/* 405 */       incomingFileState.receivedChunks++;
/* 406 */       incomingFileState.receivedBytes += k;
/* 407 */       receivedBytes += k;
/* 408 */       if (incomingFileState.receivedChunks >= incomingFileState.expectedChunks) {
/* 409 */         FileHandle fileHandle = getSaveFolder(str1).child(str2);
/* 410 */         fileHandle.parent().mkdirs();
/* 411 */         fileHandle.writeBytes(incomingFileState.output.toByteArray(), false);
/* 412 */         incomingFiles.remove(str2);
/* 413 */         receivedFileNames.add(str2);
/* 414 */         receivedFiles++;
/*     */       } 
/* 416 */     } catch (Exception exception) {
/* 417 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readComplete(SteamID paramSteamID, ByteBuffer paramByteBuffer) {
/*     */     try {
/* 423 */       if (!isSnapshotSenderTrusted(paramSteamID)) {
/*     */         return;
/*     */       }
/* 426 */       String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 427 */       if (!isSafeSaveKey(str) || !str.equals(incomingSaveKey) || expectedFiles <= 0 || receivedFiles != expectedFiles || !incomingFiles.isEmpty() || !receivedFileNames.contains("Details.json")) {
/*     */         return;
/*     */       }
/* 430 */       ensureSaveListed(str);
/* 431 */       clearIncomingSnapshotState();
/* 432 */       LoadSaveFlow.beginMultiplayerJoin(str);
/* 433 */       SteamMultiManager.markHotJoinSnapshotReady(str);
/* 434 */       Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVED_GAME);
/* 435 */     } catch (Exception exception) {
/* 436 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_HotJoinSnapshot.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */