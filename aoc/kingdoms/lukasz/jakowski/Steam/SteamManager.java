/*     */ package aoc.kingdoms.lukasz.jakowski.Steam;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_Load_Workshop;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.codedisaster.steamworks.SteamAPI;
/*     */ import com.codedisaster.steamworks.SteamAPICall;
/*     */ import com.codedisaster.steamworks.SteamException;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import com.codedisaster.steamworks.SteamLeaderboardEntriesHandle;
/*     */ import com.codedisaster.steamworks.SteamLeaderboardHandle;
/*     */ import com.codedisaster.steamworks.SteamPublishedFileID;
/*     */ import com.codedisaster.steamworks.SteamRemoteStorage;
/*     */ import com.codedisaster.steamworks.SteamRemoteStorageCallback;
/*     */ import com.codedisaster.steamworks.SteamResult;
/*     */ import com.codedisaster.steamworks.SteamUGC;
/*     */ import com.codedisaster.steamworks.SteamUGCCallback;
/*     */ import com.codedisaster.steamworks.SteamUGCDetails;
/*     */ import com.codedisaster.steamworks.SteamUGCHandle;
/*     */ import com.codedisaster.steamworks.SteamUGCQuery;
/*     */ import com.codedisaster.steamworks.SteamUGCUpdateHandle;
/*     */ import com.codedisaster.steamworks.SteamUserStats;
/*     */ import com.codedisaster.steamworks.SteamUserStatsCallback;
/*     */ import com.codedisaster.steamworks.SteamUtils;
/*     */ import com.codedisaster.steamworks.SteamUtilsCallback;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SteamManager
/*     */ {
/*     */   public static final int APP_ID = 2772750;
/*     */   public static boolean initSteam = true;
/*  45 */   public static List<String> modsFolders = new ArrayList<>();
/*  46 */   public static int modsFoldersSize = 0;
/*     */   
/*  48 */   public static List<SteamUGC.ItemInstallInfo> itemsInstalled = new ArrayList<>();
/*  49 */   public static int itemsInstalledSize = 0;
/*     */   
/*  51 */   public static List<String> modsFoldersAll = new ArrayList<>();
/*  52 */   public static List<String> modsFoldersAll_ModName = new ArrayList<>();
/*  53 */   public static List<SteamUGC.ItemInstallInfo> itemsInstalledAll = new ArrayList<>();
/*     */   
/*  55 */   public static List<String> modsTurnedOff = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*  59 */   public static SteamPublishedFileID createItem_steamPublishedFileID = null;
/*     */   
/*  61 */   public static SteamRemoteStorage steamRemoteStorage = null;
/*     */   
/*  63 */   public static SteamUGC steamUGC = null;
/*  64 */   public static SteamUGCCallback steamUGCCallback = null;
/*     */   
/*  66 */   public static SteamUtils steamUtils = null;
/*  67 */   public static SteamUserStats userStats = null;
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
/*     */   public static boolean DONE = false;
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
/*     */   public static class ModData
/*     */   {
/*     */     public String Name;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String Description;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String[] Tags;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String ChangeNote;
/*     */   }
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
/*     */   public static void loadSubscribedItems() {
/*     */     try {
/* 135 */       SteamMultiManager.init();
/* 136 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateSteam_runCallbacks() {
/*     */     if (aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient.isEnabled()) {
/*     */       aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient.flushGameThreadTasks();
/*     */       aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient.promptPlayerNameOnMainMenu();
/*     */       return;
/*     */     }
/* 146 */     if (SteamAPI.isSteamRunning()) {
/* 147 */       SteamAPI.runCallbacks();
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void init() {
/*     */     if (aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient.isEnabled()) {
/*     */       initSteam = false;
/*     */       try {
/*     */         SteamAPI.loadLibraries();
/*     */       } catch (Throwable throwable) {
/*     */         throwable.printStackTrace();
/*     */       }
/*     */       try {
/*     */         SteamMultiManager.init();
/*     */       } catch (Throwable throwable) {
/*     */         throwable.printStackTrace();
/*     */       }
/*     */       return;
/*     */     }
/* 152 */     if (!initSteam || !CFG.isDesktop()) {
/*     */       return;
/*     */     }
/*     */     
/* 156 */     if (steamUGC == null) {
/*     */       try {
/* 158 */         SteamAPI.loadLibraries();
/*     */         
/* 160 */         if (SteamAPI.init() || SteamAPI.restartAppIfNecessary(2772750));
/*     */       
/*     */       }
/* 163 */       catch (SteamException ex) {
/* 164 */         ex.printStackTrace();
/*     */       } 
/*     */       
/* 167 */       steamRemoteStorage = new SteamRemoteStorage(new SteamRemoteStorageCallback()
/*     */           {
/*     */             public void onFileShareResult(SteamUGCHandle steamUGCHandle, String s, SteamResult steamResult) {
/* 170 */               Gdx.app.log("SteamRemoteStorage", "onFileShareResult");
/*     */             }
/*     */ 
/*     */             
/*     */             public void onDownloadUGCResult(SteamUGCHandle steamUGCHandle, SteamResult steamResult) {
/* 175 */               Gdx.app.log("SteamRemoteStorage", "onDownloadUGCResult");
/*     */             }
/*     */ 
/*     */             
/*     */             public void onPublishFileResult(SteamPublishedFileID steamPublishedFileID, boolean b, SteamResult steamResult) {
/* 180 */               Gdx.app.log("SteamRemoteStorage", "onPublishFileResult");
/*     */             }
/*     */ 
/*     */             
/*     */             public void onUpdatePublishedFileResult(SteamPublishedFileID steamPublishedFileID, boolean b, SteamResult steamResult) {
/* 185 */               Gdx.app.log("SteamRemoteStorage", "onUpdatePublishedFileResult");
/*     */             }
/*     */ 
/*     */             
/*     */             public void onPublishedFileSubscribed(SteamPublishedFileID steamPublishedFileID, int i) {
/* 190 */               Gdx.app.log("SteamRemoteStorage", "onPublishedFileSubscribed");
/*     */             }
/*     */ 
/*     */             
/*     */             public void onPublishedFileUnsubscribed(SteamPublishedFileID steamPublishedFileID, int i) {
/* 195 */               Gdx.app.log("SteamRemoteStorage", "onPublishedFileUnsubscribed");
/*     */             }
/*     */ 
/*     */             
/*     */             public void onPublishedFileDeleted(SteamPublishedFileID steamPublishedFileID, int i) {
/* 200 */               Gdx.app.log("SteamRemoteStorage", "onPublishedFileDeleted");
/*     */             }
/*     */ 
/*     */             
/*     */             public void onFileWriteAsyncComplete(SteamResult steamResult) {
/* 205 */               Gdx.app.log("SteamRemoteStorage", "onFileWriteAsyncComplete");
/*     */             }
/*     */ 
/*     */             
/*     */             public void onFileReadAsyncComplete(SteamAPICall steamAPICall, SteamResult steamResult, int i, int i1) {
/* 210 */               Gdx.app.log("SteamRemoteStorage", "onFileReadAsyncComplete");
/*     */             }
/*     */           });
/*     */ 
/*     */ 
/*     */       
/* 216 */       steamUGCCallback = new SteamUGCCallback()
/*     */         {
/*     */           public void onUGCQueryCompleted(SteamUGCQuery steamUGCQuery, int i, int i1, boolean b, SteamResult steamResult) {
/* 219 */             Gdx.app.log("onUGCQueryCompleted", "onUGCQueryCompleted");
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onSubscribeItem(SteamPublishedFileID steamPublishedFileID, SteamResult steamResult) {
/* 226 */             Gdx.app.log("SteamUGC", "onSubscribeItem");
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void onUnsubscribeItem(SteamPublishedFileID steamPublishedFileID, SteamResult steamResult) {
/* 232 */             Gdx.app.log("SteamUGC", "onUnsubscribeItem");
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void onRequestUGCDetails(SteamUGCDetails steamUGCDetails, SteamResult steamResult) {
/* 238 */             Gdx.app.log("SteamUGC", "onRequestUGCDetails");
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onCreateItem(SteamPublishedFileID steamPublishedFileID, boolean b, SteamResult steamResult) {
/* 246 */             Gdx.app.log("SteamUGC", "onCreateItem");
/*     */             
/* 248 */             SteamManager.createItem_steamPublishedFileID = steamPublishedFileID;
/*     */             
/* 250 */             if (steamResult == SteamResult.OK) {
/* 251 */               Game.menuManager.addToastGold(Game.lang.get("UploadedSuccessfully"), Images.technology2, 60000);
/*     */             } else {
/*     */               
/* 254 */               Game.menuManager.addToastGold("Create: " + Game.lang.get("Error"), Images.technology2, 60000);
/*     */             } 
/*     */             
/* 257 */             SteamManager.DONE = true;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void onSubmitItemUpdate(SteamPublishedFileID steamPublishedFileID, boolean b, SteamResult steamResult) {
/* 263 */             Gdx.app.log("SteamUGC", "onSubmitItemUpdate");
/*     */             
/* 265 */             if (steamResult == SteamResult.OK) {
/* 266 */               Game.menuManager.addToastGold(Game.lang.get("UploadedSuccessfully"), Images.technology2, 60000);
/*     */             } else {
/*     */               
/* 269 */               Game.menuManager.addToastGold("Update" + Game.lang.get("Error") + ": " + steamResult.name(), Images.technology2, 60000);
/*     */             } 
/*     */             
/* 272 */             SteamManager.DONE = true;
/* 273 */             Menu_Load_Workshop.uploaded = true;
/*     */           }
/*     */ 
/*     */           
/*     */           public void onDownloadItemResult(int i, SteamPublishedFileID steamPublishedFileID, SteamResult steamResult) {
/* 278 */             Gdx.app.log("SteamUGC", "onDownloadItemResult");
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void onUserFavoriteItemsListChanged(SteamPublishedFileID steamPublishedFileID, boolean b, SteamResult steamResult) {
/* 285 */             Gdx.app.log("SteamUGC", "onUserFavoriteItemsListChanged");
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void onSetUserItemVote(SteamPublishedFileID steamPublishedFileID, boolean b, SteamResult steamResult) {
/* 291 */             Gdx.app.log("SteamUGC", "onSetUserItemVote");
/*     */           }
/*     */ 
/*     */           
/*     */           public void onGetUserItemVote(SteamPublishedFileID steamPublishedFileID, boolean b, boolean b1, boolean b2, SteamResult steamResult) {
/* 296 */             Gdx.app.log("SteamUGC", "onGetUserItemVote");
/*     */           }
/*     */ 
/*     */           
/*     */           public void onStartPlaytimeTracking(SteamResult steamResult) {
/* 301 */             Gdx.app.log("SteamUGC", "onStartPlaytimeTracking");
/*     */           }
/*     */ 
/*     */           
/*     */           public void onStopPlaytimeTracking(SteamResult steamResult) {
/* 306 */             Gdx.app.log("SteamUGC", "onStopPlaytimeTracking");
/*     */           }
/*     */ 
/*     */           
/*     */           public void onStopPlaytimeTrackingForAllItems(SteamResult steamResult) {
/* 311 */             Gdx.app.log("SteamUGC", "onStopPlaytimeTrackingForAllItems");
/*     */           }
/*     */ 
/*     */           
/*     */           public void onDeleteItem(SteamPublishedFileID steamPublishedFileID, SteamResult steamResult) {
/* 316 */             Gdx.app.log("SteamUGC", "onDeleteItem");
/*     */           }
/*     */         };
/*     */ 
/*     */       
/* 321 */       steamUGC = new SteamUGC(steamUGCCallback);
/*     */       
/* 323 */       steamUtils = new SteamUtils(new SteamUtilsCallback()
/*     */           {
/*     */             public void onSteamShutdown() {
/* 326 */               Gdx.app.log("SteamUtils", "onSteamShutdown");
/* 327 */               SteamAPI.shutdown();
/*     */             }
/*     */           });
/*     */       
/* 331 */       userStats = new SteamUserStats(new SteamUserStatsCallback()
/*     */           {
/*     */             public void onUserStatsReceived(long gameId, SteamID steamIDUser, SteamResult result) {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void onUserStatsStored(long gameId, SteamResult result) {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void onUserStatsUnloaded(SteamID steamIDUser) {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void onUserAchievementStored(long gameId, boolean isGroupAchievement, String achievementName, int curProgress, int maxProgress) {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void onLeaderboardFindResult(SteamLeaderboardHandle leaderboard, boolean found) {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void onLeaderboardScoresDownloaded(SteamLeaderboardHandle leaderboard, SteamLeaderboardEntriesHandle entries, int numEntries) {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void onLeaderboardScoreUploaded(boolean success, SteamLeaderboardHandle leaderboard, int score, boolean scoreChanged, int globalRankNew, int globalRankPrevious) {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void onNumberOfCurrentPlayersReceived(boolean success, int players) {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void onGlobalStatsReceived(long gameId, SteamResult result) {}
/*     */           });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void createItem(String modFolder) {
/*     */     try {
/*     */       FileHandle file;
/* 384 */       DONE = false;
/*     */       
/* 386 */       CFG.LOG("mods/" + modFolder + "/id.txt");
/*     */       
/* 388 */       if (FileManager.IS_MAC && Gdx.files.external("mods/" + modFolder + "/id.txt").exists()) {
/* 389 */         FileHandle fileList = Gdx.files.external("mods/" + modFolder + "/id.txt");
/* 390 */         String fileContent = fileList.readString();
/*     */         
/* 392 */         createItem_steamPublishedFileID = new SteamPublishedFileID(Long.parseLong(fileContent));
/*     */       }
/* 394 */       else if (Gdx.files.internal("mods/" + modFolder + "/id.txt").exists()) {
/* 395 */         FileHandle fileList = Gdx.files.internal("mods/" + modFolder + "/id.txt");
/* 396 */         String fileContent = fileList.readString();
/*     */         
/* 398 */         createItem_steamPublishedFileID = new SteamPublishedFileID(Long.parseLong(fileContent));
/*     */       } else {
/*     */         
/* 401 */         SteamAPICall steamAPICall = steamUGC.createItem(2772750, SteamRemoteStorage.WorkshopFileType.Community);
/*     */ 
/*     */         
/* 404 */         CFG.LOG("createItem", "steamAPICall.isValid: " + steamAPICall.isValid());
/*     */         
/* 406 */         while (!DONE) {
/* 407 */           SteamAPI.runCallbacks();
/*     */           try {
/* 409 */             Thread.sleep(250L);
/* 410 */           } catch (InterruptedException e) {
/* 411 */             throw new SteamException(e);
/*     */           } 
/*     */         } 
/*     */         
/*     */         try {
/* 416 */           FileHandle fileSave = FileManager.getSaveType("mods/" + modFolder + "/id.txt");
/* 417 */           fileSave.writeString("" + Long.parseLong(createItem_steamPublishedFileID.toString(), 16), false);
/* 418 */         } catch (Exception ex) {
/* 419 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 424 */       Json json = new Json();
/*     */ 
/*     */       
/* 427 */       if (FileManager.IS_MAC) {
/* 428 */         file = Gdx.files.external("mods/" + modFolder + "/mod.txt");
/*     */       } else {
/* 430 */         file = Gdx.files.internal("mods/" + modFolder + "/mod.txt");
/*     */       } 
/*     */       
/* 433 */       ModData modData = (ModData)json.fromJson(ModData.class, file);
/*     */       
/* 435 */       SteamUGCUpdateHandle updateHandle = steamUGC.startItemUpdate(2772750, createItem_steamPublishedFileID);
/*     */       
/* 437 */       String nPath = (new FileHandle("mods/" + modFolder + "/")).file().getAbsolutePath();
/* 438 */       Gdx.app.log("nPath", "nPath: " + nPath);
/*     */       
/* 440 */       steamUGC.setItemContent(updateHandle, nPath);
/*     */       
/* 442 */       CFG.LOG("modData.Name: " + modData.Name);
/*     */       
/* 444 */       steamUGC.setItemTitle(updateHandle, modData.Name);
/* 445 */       steamUGC.setItemTags(updateHandle, modData.Tags);
/* 446 */       steamUGC.setItemDescription(updateHandle, modData.Description);
/*     */       
/* 448 */       CFG.LOG((new FileHandle("mods/" + modFolder + "/logo.png")).file().getAbsolutePath());
/*     */       
/* 450 */       steamUGC.setItemPreview(updateHandle, (new FileHandle("mods/" + modFolder + "/logo.png")).file().getAbsolutePath());
/* 451 */       steamUGC.setItemVisibility(updateHandle, SteamRemoteStorage.PublishedFileVisibility.Public);
/*     */       
/* 453 */       steamUGC.submitItemUpdate(updateHandle, modData.ChangeNote);
/*     */       
/* 455 */       SteamUGC.ItemUpdateInfo updateInfo = new SteamUGC.ItemUpdateInfo();
/* 456 */       steamUGC.getItemUpdateProgress(updateHandle, updateInfo);
/*     */       
/* 458 */       DONE = false;
/*     */       
/* 460 */       while (!DONE) {
/* 461 */         SteamAPI.runCallbacks();
/* 462 */         steamUGC.getItemUpdateProgress(updateHandle, updateInfo);
/*     */         
/* 464 */         Gdx.app.log("Progress", "Progress: " + updateInfo.getBytesProcessed() + "/" + updateInfo.getBytesTotal());
/*     */         
/*     */         try {
/* 467 */           Thread.sleep(250L);
/* 468 */         } catch (InterruptedException e) {
/* 469 */           throw new SteamException(e);
/*     */         } 
/*     */       } 
/* 472 */     } catch (Exception ex) {
/* 473 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void addModsTurnedOff(String folder) {
/* 480 */     if (folder != null && folder.length() > 0) {
/* 481 */       if (!modsTurnedOff.contains(folder)) {
/* 482 */         modsTurnedOff.add(folder);
/*     */       } else {
/*     */         
/* 485 */         removeModsTurnedOff(folder);
/*     */       } 
/*     */       
/* 488 */       saveModsTurnedOff();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void removeModsTurnedOff(String folder) {
/* 493 */     if (folder.length() > 0) {
/* 494 */       for (int i = modsTurnedOff.size() - 1; i >= 0; i--) {
/* 495 */         if (((String)modsTurnedOff.get(i)).equals(folder)) {
/* 496 */           modsTurnedOff.remove(i);
/*     */           
/* 498 */           saveModsTurnedOff();
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean isTurnedOn(String folder) {
/* 506 */     if (folder != null && folder.length() > 0) {
/* 507 */       for (int i = modsTurnedOff.size() - 1; i >= 0; i--) {
/* 508 */         if (((String)modsTurnedOff.get(i)).equals(folder)) {
/* 509 */           return false;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 514 */     return true;
/*     */   }
/*     */   
/*     */   public static void saveModsTurnedOff() {
/* 518 */     FileHandle fileSave = FileManager.getSaveType("settings/ModsOff.txt");
/*     */     
/* 520 */     if (modsTurnedOff.isEmpty()) {
/* 521 */       if (FileManager.getSaveType("settings/ModsOff.txt").exists()) {
/* 522 */         FileManager.getSaveType("settings/ModsOff.txt").delete();
/*     */       }
/*     */     } else {
/*     */       
/* 526 */       for (int i = 0; i < modsTurnedOff.size(); i++)
/* 527 */         fileSave.writeString((String)modsTurnedOff.get(i) + ";", (i != 0)); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readModsTurnedOff() {
/*     */     int j;
/* 533 */     for (j = 0; j < modsFolders.size(); j++) {
/* 534 */       modsFoldersAll.add(modsFolders.get(j));
/*     */     }
/*     */     
/* 537 */     for (j = 0; j < itemsInstalled.size(); j++) {
/* 538 */       itemsInstalledAll.add(itemsInstalled.get(j));
/*     */       
/*     */       try {
/* 541 */         if (Gdx.files.absolute(((SteamUGC.ItemInstallInfo)itemsInstalled.get(j)).getFolder() + "/mod.txt").exists()) {
/* 542 */           FileHandle file = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)itemsInstalled.get(j)).getFolder() + "/mod.txt");
/*     */           
/* 544 */           String tempTags = file.readString();
/*     */           
/* 546 */           Pattern pattern = Pattern.compile("Name:\\s*\"(.*?)\"");
/* 547 */           Matcher matcher = pattern.matcher(tempTags);
/*     */           
/* 549 */           if (matcher.find()) {
/* 550 */             String name = matcher.group(1);
/* 551 */             modsFoldersAll_ModName.add(name);
/*     */           } else {
/* 553 */             modsFoldersAll_ModName.add(((SteamUGC.ItemInstallInfo)itemsInstalled.get(j)).getFolder());
/*     */           } 
/*     */         } 
/* 556 */       } catch (Exception ex) {
/* 557 */         modsFoldersAll_ModName.add(((SteamUGC.ItemInstallInfo)itemsInstalled.get(j)).getFolder());
/*     */       } 
/*     */     } 
/*     */     
/*     */     try {
/* 562 */       if (Gdx.files.internal("settings/ModsOff.txt").exists() || (FileManager.IS_MAC && Gdx.files.external("settings/ModsOff.txt").exists())) {
/*     */         FileHandle file;
/* 564 */         if (FileManager.IS_MAC) {
/* 565 */           file = Gdx.files.external("settings/ModsOff.txt");
/*     */         } else {
/* 567 */           file = Gdx.files.internal("settings/ModsOff.txt");
/*     */         } 
/*     */         
/* 570 */         String tempTags = file.readString();
/*     */         
/* 572 */         modsTurnedOff.clear();
/*     */         
/* 574 */         String[] split = tempTags.split(";");
/*     */         int i;
/* 576 */         for (i = 0; i < split.length; i++) {
/* 577 */           modsTurnedOff.add(split[i]);
/*     */         }
/*     */         
/* 580 */         for (i = 0; i < modsTurnedOff.size(); i++) {
/* 581 */           int k; for (k = modsFolders.size() - 1; k >= 0; k--) {
/* 582 */             if (((String)modsTurnedOff.get(i)).equals(modsFolders.get(k))) {
/* 583 */               modsFolders.remove(k);
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/* 588 */           for (k = itemsInstalled.size() - 1; k >= 0; k--) {
/* 589 */             if (((String)modsTurnedOff.get(i)).equals(((SteamUGC.ItemInstallInfo)itemsInstalled.get(k)).getFolder())) {
/* 590 */               itemsInstalled.remove(k);
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/* 596 */         modsFoldersSize = modsFolders.size();
/* 597 */         itemsInstalledSize = itemsInstalled.size();
/*     */       } 
/* 599 */     } catch (Exception ex) {
/* 600 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\SteamManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
