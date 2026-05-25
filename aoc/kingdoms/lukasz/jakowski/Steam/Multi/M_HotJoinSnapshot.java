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
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Path;
/*     */ import java.text.Normalizer;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import javax.swing.JOptionPane;
/*     */ 
/*     */ public class M_HotJoinSnapshot
/*     */ {
/*     */   private static final int CHUNK_SIZE = 180000;
/*     */   private static final int MAX_SNAPSHOT_FILES = 512;
/*     */   private static final int MAX_CHUNKS_PER_FILE = 1024;
/*     */   private static final int MAX_FILE_BYTES = 67108864;
/*     */   private static final long MAX_SNAPSHOT_BYTES = 268435456L;
/*  27 */   private static final String[] SAVE_FILE_NAMES = new String[] { "Details.json", "Provinces_Data.json", "Provinces_Data2.json", "Provinces_Data3.json", "Provinces_Data4.json", "Provinces_Data5.json", "Provinces_Data6.json", "Provinces_Data7.json", "Provinces_Data8.json", "Provinces_Data9.json", "Provinces_Data10.json", "Provinces_Population.json", "Vassals.json", "Relations.json", "Relations2.json", "Alliances.json", "Rivals.json", "RelationsImprove.json", "RelationsDamage.json", "Defensive.json", "Trcues.json", "NonAggression.json", "MilitaryAccess.json", "Guarantee.json", "Wars.json", "Provinces_BuildingsConstruction.json", "Provinces_InvestEconomy.json", "Provinces_InvestTax.json", "Provinces_InvestManpower.json", "Provinces_InvestGrowth.json", "Provinces_InvestInfrastructure.json", "Provinces_CoreCreation.json", "Provinces_Conversion.json", "Provinces_WonderConstruction.json", "NukesProduction.json", "UnlockedTechnologies.json", "ResearchProgress.json", "Laws.json", "RecruitArmy.json", "RecruitArmyCreate.json", "Advantages.json", "Plagues.json", "Provinces_Plagues.json", "Rulers.json", "RulersBonuses.json", "AdvisorAdministration.json", "AdvisorAdministrationBonuses.json", "AdvisorEconomy.json", "AdvisorEconomyBonuses.json", "AdvisorInnovation.json", "AdvisorInnovationBonuses.json", "AdvisorMilitary.json", "AdvisorMilitaryBonuses.json", "GeneralsNotAssigned.json", "EventsData.json", "EventsData2.json", "EventsData3.json", "Civs.json", "Civs2.json", "Civs3.json", "Civs4.json", "BonusesTemp.json", "EventsVariables.json", "EventsVariables2.json", "GoldenAge.json", "Loans.json", "Legacies.json", "MoveUnits.json", "RebelsMoveUnits.json", "Rebels.json", "Battles.json", "PlayerData.json", "PlayerStats.json", "PlayerStats2.json", "PlayerStats3.json", "AllianceSpecial.json", "AI_Merge.json", "AI_CreateNewArmy.json", "AI_Diplomacy.json", "AI_Budget.json" };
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
/*     */ 
/*     */   
/*  50 */   private static String incomingSaveKey = "";
/*     */   private static String acceptedIncomingSaveKey = "";
/*  51 */   private static int expectedFiles = 0;
/*  52 */   private static int receivedFiles = 0;
/*  53 */   private static long receivedBytes = 0L;
/*     */   private static volatile boolean consentPromptOpen = false;
/*  55 */   private static final Map<String, IncomingFileState> incomingFiles = new HashMap<>();
/*  56 */   private static final Set<String> receivedFileNames = new HashSet<>();
/*     */   
/*     */   private static class IncomingFileState {
/*  59 */     ByteArrayOutputStream output = new ByteArrayOutputStream();
/*  60 */     int expectedChunks = 0;
/*  61 */     int receivedChunks = 0;
/*  62 */     int receivedBytes = 0;
/*     */   }
/*     */   
/*     */   private static String normalize(String paramString) {
/*  66 */     return (paramString == null) ? "" : paramString;
/*     */   }
/*     */   
/*     */   private static void clearIncomingSnapshotState() {
/*  70 */     incomingSaveKey = "";
/*     */     acceptedIncomingSaveKey = "";
/*  71 */     expectedFiles = 0;
/*  72 */     receivedFiles = 0;
/*  73 */     receivedBytes = 0L;
/*  74 */     incomingFiles.clear();
/*  75 */     receivedFileNames.clear();
/*     */   }
/*     */   
/*     */   public static boolean isReceivingSnapshot() {
/*     */     return incomingSaveKey.length() > 0 || acceptedIncomingSaveKey.length() > 0 || expectedFiles > 0 || !incomingFiles.isEmpty() || consentPromptOpen;
/*     */   }
/*     */   
/*     */   private static boolean isSafeSaveKey(String paramString) {
/*  79 */     if (paramString == null || paramString.length() == 0 || paramString.length() > 128) return false; 
/*     */     String str = normalizeSecurityString(paramString);
/*     */     if (!str.equals(paramString)) return false; 
/*  80 */     if (str.equals(".") || str.equals("..") || str.indexOf("..") >= 0) return false; 
/*  81 */     for (int b = 0; b < str.length(); b++) {
/*  82 */       char c = str.charAt(b);
/*  83 */       if (!isSafeAsciiNameChar(c)) return false;
/*     */     } 
/*  88 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean isSafePlainFileName(String paramString) {
/*  92 */     if (paramString == null || paramString.length() == 0 || paramString.length() > 96) return false; 
/*     */     String str = normalizeSecurityString(paramString);
/*     */     if (!str.equals(paramString)) return false; 
/*  93 */     if (str.equals(".") || str.equals("..") || str.indexOf("..") >= 0) return false; 
/*  94 */     for (int b = 0; b < str.length(); b++) {
/*  95 */       char c = str.charAt(b);
/*  96 */       if (!isSafeAsciiFileChar(c)) return false;
/*     */     } 
/* 100 */     return str.endsWith(".json");
/*     */   }
/*     */   
/*     */   private static String normalizeSecurityString(String paramString) {
/*     */     return Normalizer.normalize(normalize(paramString), Normalizer.Form.NFKC);
/*     */   }
/*     */   
/*     */   private static boolean isSafeAsciiNameChar(char paramChar) {
/*     */     return ((paramChar >= 'A' && paramChar <= 'Z') || (paramChar >= 'a' && paramChar <= 'z') || (paramChar >= '0' && paramChar <= '9') || paramChar == '_' || paramChar == '-');
/*     */   }
/*     */   
/*     */   private static boolean isSafeAsciiFileChar(char paramChar) {
/*     */     return (isSafeAsciiNameChar(paramChar) || paramChar == '.');
/*     */   }
/*     */   
/*     */   private static boolean isIndexedSaveFile(String paramString1, String paramString2) {
/* 104 */     if (!paramString1.startsWith(paramString2) || !paramString1.endsWith(".json")) return false; 
/* 105 */     int i = paramString2.length();
/* 106 */     int j = paramString1.length() - ".json".length();
/* 107 */     if (i >= j) return false; 
/* 108 */     for (int k = i; k < j; k++) {
/* 109 */       char c = paramString1.charAt(k);
/* 110 */       if (c < '0' || c > '9') return false; 
/*     */     } 
/* 112 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean isAllowedSaveFileName(String paramString) {
/* 116 */     if (!isSafePlainFileName(paramString)) return false; 
/* 117 */     if (isIndexedSaveFile(paramString, "Provinces_Buildings_") || isIndexedSaveFile(paramString, "Provinces_Armies_")) return true; 
/* 118 */     for (String str : SAVE_FILE_NAMES) {
/* 119 */       if (str.equals(paramString)) return true; 
/*     */     } 
/* 121 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean isSnapshotSenderTrusted(SteamID paramSteamID) {
/*     */     try {
/*     */       if (VDSClient.isEnabled()) {
/*     */         return (paramSteamID != null && paramSteamID.equals(VDSClient.getHostSteamID()));
/*     */       }
/* 126 */       if (paramSteamID == null || SteamMultiManager.steamMatchmaking == null || SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null)
/*     */       {
/* 128 */         return false;
/*     */       }
/* 130 */       SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID);
/* 131 */       return (steamID != null && paramSteamID.equals(steamID));
/* 132 */     } catch (Exception exception) {
/* 133 */       CFG.exceptionStack(exception);
/* 134 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String getSaveFolderPath(String paramString) {
/* 139 */     return "saves/" + Game.map.getFile_ActiveMap_Path() + paramString;
/*     */   }
/*     */   
/*     */   private static FileHandle getSaveFolder(String paramString) {
/* 143 */     return FileManager.getSaveType(getSaveFolderPath(paramString));
/*     */   }
/*     */   
/*     */   private static boolean isSafeResolvedSavePath(String paramString) {
/*     */     try {
/*     */       if (!isSafeSaveKey(paramString)) return false; 
/*     */       FileHandle root = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path());
/*     */       FileHandle target = getSaveFolder(paramString);
/*     */       Path rootPath = canonicalPath(root);
/*     */       Path targetPath = canonicalPath(target);
/*     */       return containsSavesSegment(targetPath) && targetPath.startsWith(rootPath);
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isSafeResolvedSaveFilePath(String paramString1, String paramString2) {
/*     */     try {
/*     */       if (!isSafeSaveKey(paramString1) || !isAllowedSaveFileName(paramString2)) return false; 
/*     */       FileHandle root = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path());
/*     */       FileHandle target = getSaveFolder(paramString1).child(paramString2);
/*     */       Path rootPath = canonicalPath(root);
/*     */       Path targetPath = canonicalPath(target);
/*     */       return containsSavesSegment(targetPath) && targetPath.startsWith(rootPath);
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Path canonicalPath(FileHandle paramFileHandle) throws IOException {
/*     */     File file = paramFileHandle.file();
/*     */     return file.getCanonicalFile().toPath().normalize().toAbsolutePath();
/*     */   }
/*     */   
/*     */   private static boolean containsSavesSegment(Path paramPath) {
/*     */     for (int i = 0; i < paramPath.getNameCount(); i++) {
/*     */       if ("saves".equals(paramPath.getName(i).toString())) return true; 
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   
/*     */   private static void ensureSaveListed(String paramString) {
/*     */     try {
/*     */       if (!isSafeResolvedSavePath(paramString)) return; 
/* 148 */       String str1 = "saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt";
/* 149 */       FileHandle fileHandle = FileManager.getSaveType(str1);
/* 150 */       String str2 = fileHandle.exists() ? fileHandle.readString() : "";
/* 151 */       String str3 = paramString + ";";
/* 152 */       if (str2.indexOf(str3) < 0) {
/* 153 */         fileHandle.writeString(str2 + str3, false);
/*     */       }
/* 155 */     } catch (Exception exception) {
/* 156 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean looksLikeJson(byte[] paramArrayOfbyte) {
/* 161 */     if (paramArrayOfbyte == null || paramArrayOfbyte.length == 0 || paramArrayOfbyte.length > 67108864) return false; 
/* 162 */     int i = -1;
/* 163 */     int j = -1;
/* 164 */     for (int b = 0; b < paramArrayOfbyte.length; b++) {
/* 165 */       int k = paramArrayOfbyte[b] & 0xFF;
/* 166 */       if (k == 0) return false; 
/* 167 */       if (k < 32 && k != 10 && k != 13 && k != 9) return false; 
/* 168 */       if (!Character.isWhitespace((char)k)) {
/* 169 */         if (i < 0) i = k; 
/* 170 */         j = k;
/*     */       } 
/*     */     } 
/* 173 */     if ((i != 123 || j != 125) && (i != 91 || j != 93)) return false; 
/* 174 */     String str = new String(paramArrayOfbyte, StandardCharsets.UTF_8);
/* 175 */     return (str.indexOf('�') < 0);
/*     */   }
/*     */   
/*     */   public static void requestSnapshot(String paramString) {
/*     */     try {
/* 180 */       final String requestedSaveKey = normalize(paramString);
/* 181 */       if (!isSafeSaveKey(requestedSaveKey))
/* 182 */         return;  if (consentPromptOpen) {
/* 183 */         System.out.println("[LR Hotjoin Consent] Hotjoin consent prompt already open, ignoring duplicate request.");
/*     */         return;
/*     */       } 
/* 186 */       consentPromptOpen = true;
/* 187 */       (new Thread(new Runnable()
/*     */           {
/*     */             public void run() {
/*     */               try {
/* 191 */                 if (!M_HotJoinSnapshot.showHotjoinConsentDialog()) {
/* 192 */                   System.out.println("[LR Hotjoin Consent] Hotjoin snapshot declined before transfer request.");
/* 193 */                   M_HotJoinSnapshot.rejectHotjoinBeforeTransfer();
/*     */                   return;
/*     */                 } 
/* 196 */                 System.out.println("[LR Hotjoin Consent] Hotjoin snapshot accepted before transfer request.");
/* 197 */                 M_HotJoinSnapshot.sendSnapshotRequestAfterConsent(requestedSaveKey);
/* 198 */               } catch (Exception exception) {
/* 199 */                 CFG.exceptionStack(exception);
/*     */               } finally {
/* 201 */                 M_HotJoinSnapshot.consentPromptOpen = false;
/*     */               } 
/*     */             }
/* 204 */           },  "LR-Hotjoin-Consent-Client")).start();
/* 205 */     } catch (Exception exception) {
/* 206 */       consentPromptOpen = false;
/* 207 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendSnapshotRequestAfterConsent(String paramString) {
/*     */     try {
/* 213 */       paramString = normalize(paramString);
/* 214 */       if (!isSafeSaveKey(paramString))
/* 215 */         return;  clearIncomingSnapshotState();
/*     */       acceptedIncomingSaveKey = paramString;
/*     */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/* 216 */       byteBuffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_REQUEST.ordinal());
/* 217 */       M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 218 */       byteBuffer.flip();
/* 219 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 220 */       Game.menuManager.addToastGold("Receiving Hotjoin Snapshot", Images.world);
/* 221 */     } catch (Exception exception) {
/* 222 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean showHotjoinConsentDialog() {
/* 227 */     String str = "Transfer edilen dosyaların içeriği tamamen host kullanıcısının sorumluluğundadır.\n\nMod ekibimiz bu dosyaları gerçek zamanlı olarak denetleme yetkisine sahip değildir.";
/*     */     
/* 229 */     Object[] arrayOfObject = { "Kabul ediyorum", "Kabul etmiyorum" };
/* 230 */     int i = JOptionPane.showOptionDialog(null, str, "Hotjoin Dosya Transferi", 0, 2, null, arrayOfObject, arrayOfObject[1]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 239 */     return (i == 0);
/*     */   }
/*     */   
/*     */   private static void rejectHotjoinBeforeTransfer() {
/* 243 */     clearIncomingSnapshotState();
/*     */     try {
/* 245 */       SteamMultiManager.resetLoadedSaveLinkState();
/* 246 */       if (SteamMultiManager.steamMatchmaking != null && SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null)
/*     */       {
/* 248 */         SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
/*     */       }
/* 250 */       if (Game.menuManager != null) {
/* 251 */         Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */       }
/* 253 */     } catch (Exception exception) {
/* 254 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequest(SteamID paramSteamID, ByteBuffer paramByteBuffer) {
/*     */     try {
/* 260 */       if (!SteamMultiManager.isHost())
/* 261 */         return;  String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 262 */       if (!isSafeSaveKey(str))
/* 263 */         return;  String str2 = VDSClient.isEnabled() ? normalize(VDSClient.getCurrentLobbySaveKey()) : ((SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.saveKey == null) ? "" : SteamMultiManager.lobbyData.saveKey);
/* 264 */       String str3 = (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.saveKey == null) ? "" : normalize(SteamMultiManager.lobbyData.saveKey);
/*      */       if (!str.equals(str2) && !str.equals(str3)) {
/*     */         return;
/*     */       }
/* 267 */       sendSnapshotToPlayer(paramSteamID, str);
/* 268 */     } catch (Exception exception) {
/* 269 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendSnapshotBegin(SteamID paramSteamID, String paramString, int paramInt) {
/*     */     if (VDSClient.isEnabled()) {
/*     */       VDSClient.sendHotjoinBegin(paramSteamID, paramString, paramInt);
/*     */       return;
/*     */     }
/* 274 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/* 275 */     byteBuffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_BEGIN.ordinal());
/* 276 */     M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 277 */     byteBuffer.putInt(paramInt);
/* 278 */     byteBuffer.flip();
/* 279 */     SteamMultiManager.sendDataToPlayer_Large(byteBuffer, paramSteamID);
/*     */   }
/*     */   
/*     */   private static void sendSnapshotComplete(SteamID paramSteamID, String paramString) {
/*     */     if (VDSClient.isEnabled()) {
/*     */       VDSClient.sendHotjoinComplete(paramSteamID, paramString);
/*     */       return;
/*     */     }
/* 283 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/* 284 */     byteBuffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_COMPLETE.ordinal());
/* 285 */     M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 286 */     byteBuffer.flip();
/* 287 */     SteamMultiManager.sendDataToPlayer_Large(byteBuffer, paramSteamID);
/*     */   }
/*     */   
/*     */   private static void sendSnapshotFileChunk(SteamID paramSteamID, String paramString1, String paramString2, int paramInt1, int paramInt2, byte[] paramArrayOfbyte, int paramInt3, int paramInt4) {
/*     */     if (VDSClient.isEnabled()) {
/*     */       VDSClient.sendHotjoinFileChunk(paramSteamID, paramString1, paramString2, paramInt1, paramInt2, paramArrayOfbyte, paramInt3, paramInt4);
/*     */       return;
/*     */     }
/* 291 */     int i = 4 + M_Helper.calculateStringSize(paramString1) + M_Helper.calculateStringSize(paramString2) + 12 + 4 + paramInt4;
/* 292 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(Math.max(i, 64));
/* 293 */     byteBuffer.putInt(M_MessageType.HOTJOIN_SNAPSHOT_FILE_CHUNK.ordinal());
/* 294 */     M_Helper.writeStringToBuffer(byteBuffer, paramString1);
/* 295 */     M_Helper.writeStringToBuffer(byteBuffer, paramString2);
/* 296 */     byteBuffer.putInt(paramInt1);
/* 297 */     byteBuffer.putInt(paramInt2);
/* 298 */     byteBuffer.putInt(paramInt4);
/* 299 */     byteBuffer.put(paramArrayOfbyte, paramInt3, paramInt4);
/* 300 */     byteBuffer.flip();
/* 301 */     SteamMultiManager.sendDataToPlayer_Large(byteBuffer, paramSteamID);
/*     */   }
/*     */   
/*     */   private static void sendSnapshotToPlayer(SteamID paramSteamID, String paramString) {
/*     */     try {
/* 306 */       if (!isSafeResolvedSavePath(paramString))
/* 307 */         return;  FileHandle fileHandle = FileManager.loadFile(getSaveFolderPath(paramString));
/* 308 */       if (!fileHandle.exists() || !fileHandle.isDirectory()) {
/*      */         if (Game.menuManager != null) Game.menuManager.addToast_Error("Hotjoin save klasoru bulunamadi", Images.x);
/* 309 */         return;
/*      */       }  FileHandle[] arrayOfFileHandle = fileHandle.list();
/* 310 */       int b = 0;
/* 311 */       for (FileHandle fileHandle1 : arrayOfFileHandle) {
/* 312 */         if (fileHandle1 != null && !fileHandle1.isDirectory() && isAllowedSaveFileName(fileHandle1.name()) && looksLikeJson(fileHandle1.readBytes())) b++; 
/*     */       } 
/* 314 */       if (b <= 0 || b > 'Ȁ')
/* 315 */         return;  sendSnapshotBegin(paramSteamID, paramString, b);
/* 316 */       for (FileHandle fileHandle1 : arrayOfFileHandle) {
/* 317 */         if (fileHandle1 != null && !fileHandle1.isDirectory() && isAllowedSaveFileName(fileHandle1.name())) {
/* 318 */           byte[] arrayOfByte = fileHandle1.readBytes();
/* 319 */           if (looksLikeJson(arrayOfByte)) {
/* 320 */             int i = Math.max(1, (arrayOfByte.length + 180000 - 1) / 180000);
/* 321 */             if (i <= 1024)
/* 322 */               for (int b1 = 0; b1 < i; b1++)
/* 323 */               { int j = b1 * 180000;
/* 324 */                 int k = Math.min(180000, arrayOfByte.length - j);
/* 325 */                 sendSnapshotFileChunk(paramSteamID, paramString, fileHandle1.name(), b1, i, arrayOfByte, j, k); }  
/*     */           } 
/*     */         } 
/* 328 */       }  sendSnapshotComplete(paramSteamID, paramString);
/* 329 */     } catch (Exception exception) {
/* 330 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readBegin(SteamID paramSteamID, ByteBuffer paramByteBuffer) {
/*     */     try {
/* 336 */       if (!isSnapshotSenderTrusted(paramSteamID))
/* 337 */         return;  String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 338 */       int i = paramByteBuffer.getInt();
/* 339 */       if (!isSafeSaveKey(str) || !str.equals(acceptedIncomingSaveKey)) return; 
/*     */       if (i <= 0 || i > 512) {
/* 340 */         clearIncomingSnapshotState();
/*     */         return;
/*     */       } 
/* 343 */       incomingSaveKey = str;
/* 344 */       expectedFiles = i;
/* 345 */       receivedFiles = 0;
/* 346 */       receivedBytes = 0L;
/* 347 */       incomingFiles.clear();
/* 348 */       receivedFileNames.clear();
/* 349 */       FileHandle fileHandle = getSaveFolder(incomingSaveKey);
/*     */       if (!isSafeResolvedSavePath(incomingSaveKey)) {
/*     */         clearIncomingSnapshotState();
/*     */         return;
/*     */       }
/*     */       try {
/* 351 */         if (fileHandle.exists()) fileHandle.deleteDirectory(); 
/* 352 */       } catch (Exception exception) {}
/*     */       
/* 354 */       fileHandle.mkdirs();
/* 355 */     } catch (Exception exception) {
/* 356 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readFileChunk(SteamID paramSteamID, ByteBuffer paramByteBuffer) {
/*     */     try {
/* 362 */       if (!isSnapshotSenderTrusted(paramSteamID))
/* 363 */         return;  String str1 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 364 */       String str2 = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 365 */       int i = paramByteBuffer.getInt();
/* 366 */       int j = paramByteBuffer.getInt();
/* 367 */       int k = paramByteBuffer.getInt();
/* 368 */       if (!isSafeSaveKey(str1) || !str1.equals(incomingSaveKey) || !isAllowedSaveFileName(str2) || receivedFileNames
/* 369 */         .contains(str2))
/* 370 */         return;  if (i < 0 || j <= 0 || j > 1024 || i >= j || k < 0 || k > 180000 || k > paramByteBuffer
/* 371 */         .remaining())
/* 372 */         return;  IncomingFileState incomingFileState = incomingFiles.get(str2);
/* 373 */       if (incomingFileState == null) {
/* 374 */         incomingFileState = new IncomingFileState();
/* 375 */         incomingFileState.expectedChunks = j;
/* 376 */         incomingFiles.put(str2, incomingFileState);
/*     */       } 
/* 378 */       if (incomingFileState.expectedChunks != j) {
/* 379 */         incomingFiles.remove(str2);
/*     */         return;
/*     */       } 
/* 382 */       if (i != incomingFileState.receivedChunks)
/* 383 */         return;  if (incomingFileState.receivedBytes + k > 67108864L || receivedBytes + k > 268435456L) {
/* 384 */         incomingFiles.remove(str2);
/*     */         return;
/*     */       } 
/* 387 */       byte[] arrayOfByte = new byte[k];
/* 388 */       paramByteBuffer.get(arrayOfByte);
/* 389 */       incomingFileState.output.write(arrayOfByte);
/* 390 */       incomingFileState.receivedChunks++;
/* 391 */       incomingFileState.receivedBytes += k;
/* 392 */       receivedBytes += k;
/* 393 */       if (incomingFileState.receivedChunks >= incomingFileState.expectedChunks) {
/* 394 */         byte[] arrayOfByte1 = incomingFileState.output.toByteArray();
/* 395 */         if (!looksLikeJson(arrayOfByte1)) {
/* 396 */           incomingFiles.remove(str2);
/*     */           return;
/*     */         } 
/*     */         if (!isSafeResolvedSaveFilePath(str1, str2)) {
/*     */           incomingFiles.remove(str2);
/*     */           return;
/*     */         }
/* 399 */         FileHandle fileHandle = getSaveFolder(str1).child(str2);
/* 400 */         fileHandle.parent().mkdirs();
/* 401 */         fileHandle.writeBytes(arrayOfByte1, false);
/* 402 */         incomingFiles.remove(str2);
/* 403 */         receivedFileNames.add(str2);
/* 404 */         receivedFiles++;
/*     */       } 
/* 406 */     } catch (Exception exception) {
/* 407 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readComplete(SteamID paramSteamID, ByteBuffer paramByteBuffer) {
/*     */     try {
/* 413 */       if (!isSnapshotSenderTrusted(paramSteamID))
/* 414 */         return;  String str = normalize(M_Helper.readStringFromBuffer(paramByteBuffer));
/* 415 */       if (!isSafeSaveKey(str) || !str.equals(incomingSaveKey) || expectedFiles <= 0 || receivedFiles != expectedFiles || 
/* 416 */         !incomingFiles.isEmpty() || 
/* 417 */         !receivedFileNames.contains("Details.json")) {
/*     */         return;
/*     */       }
/* 420 */       ensureSaveListed(str);
/* 421 */       clearIncomingSnapshotState();
/*     */       final String saveKey = str;
/*     */       if (VDSClient.isEnabled()) {
/*     */         VDSClient.postToGameThread(new Runnable()
/*     */             {
/*     */               public void run() {
/*     */                 M_HotJoinSnapshot.finishSnapshotLoad(saveKey);
/*     */               }
/*     */             });
/*     */       } else {
/*     */         finishSnapshotLoad(saveKey);
/*     */       }
/* 425 */     } catch (Exception exception) {
/* 426 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void finishSnapshotLoad(String paramString) {
/*     */     try {
/*     */       LoadSaveFlow.beginMultiplayerJoin(paramString);
/*     */       SteamMultiManager.markHotJoinSnapshotReady(paramString);
/*     */       Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVED_GAME);
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_HotJoinSnapshot.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */
