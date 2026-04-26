/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.codedisaster.steamworks.SteamUGC;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FileManager
/*     */ {
/*     */   public static LoadInterface loadInterface;
/*     */   public static boolean IS_MAC = false;
/*     */   
/*     */   public static FileHandle getSaveType(String sFile) {
/*  22 */     return loadInterface.getSaveType(sFile);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void initLoadInterface() {
/*  28 */     if (CFG.isDesktop()) {
/*  29 */       if (IS_MAC) {
/*     */         
/*  31 */         loadInterface = new LoadInterface() {
/*     */             public FileHandle loadFile(String sFile) {
/*     */               int i;
/*  34 */               for (i = 0; i < SteamManager.modsFoldersSize; i++) {
/*  35 */                 if (Gdx.files.external((String)SteamManager.modsFolders.get(i) + sFile).exists()) {
/*  36 */                   return Gdx.files.external((String)SteamManager.modsFolders.get(i) + sFile);
/*     */                 }
/*     */                 
/*  39 */                 if (Gdx.files.internal((String)SteamManager.modsFolders.get(i) + sFile).exists()) {
/*  40 */                   return Gdx.files.internal((String)SteamManager.modsFolders.get(i) + sFile);
/*     */                 }
/*     */               } 
/*     */               
/*  44 */               for (i = 0; i < SteamManager.itemsInstalledSize; i++) {
/*  45 */                 if (Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + sFile).exists()) {
/*  46 */                   return Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + sFile);
/*     */                 }
/*     */               } 
/*     */               
/*  50 */               if (Gdx.files.external(sFile).exists()) {
/*  51 */                 return Gdx.files.external(sFile);
/*     */               }
/*     */               
/*  54 */               return Gdx.files.internal(sFile);
/*     */             }
/*     */ 
/*     */             
/*     */             public FileHandle getSaveType(String sFile) {
/*  59 */               return Gdx.files.external(sFile);
/*     */             }
/*     */           };
/*     */       } else {
/*     */         
/*  64 */         loadInterface = new LoadInterface() {
/*     */             public FileHandle loadFile(String sFile) {
/*     */               int i;
/*  67 */               for (i = 0; i < SteamManager.modsFoldersSize; i++) {
/*  68 */                 if (Gdx.files.internal((String)SteamManager.modsFolders.get(i) + sFile).exists()) {
/*  69 */                   return Gdx.files.internal((String)SteamManager.modsFolders.get(i) + sFile);
/*     */                 }
/*     */               } 
/*     */               
/*  73 */               for (i = 0; i < SteamManager.itemsInstalledSize; i++) {
/*  74 */                 if (Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + sFile).exists()) {
/*  75 */                   return Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + sFile);
/*     */                 }
/*     */               } 
/*     */               
/*  79 */               return Gdx.files.internal(sFile);
/*     */             }
/*     */ 
/*     */             
/*     */             public FileHandle getSaveType(String sFile) {
/*  84 */               return Gdx.files.local(sFile);
/*     */             }
/*     */           };
/*     */       } 
/*     */     } else {
/*     */       
/*  90 */       loadInterface = new LoadInterface()
/*     */         {
/*     */           public FileHandle loadFile(String sFile) {
/*  93 */             if (Gdx.files.local(sFile).exists()) {
/*  94 */               return Gdx.files.local(sFile);
/*     */             }
/*     */             
/*  97 */             return Gdx.files.internal(sFile);
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public FileHandle getSaveType(String sFile) {
/* 103 */             return Gdx.files.local(sFile);
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static FileHandle loadFile(String sFile) {
/* 112 */     return loadInterface.loadFile(sFile);
/*     */   }
/*     */   
/*     */   public static interface LoadInterface {
/*     */     FileHandle loadFile(String param1String);
/*     */     
/*     */     FileHandle getSaveType(String param1String);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\FileManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */