/*    */ package com.badlogic.gdx.backends.lwjgl3;
/*    */ 
/*    */ import com.badlogic.gdx.Files;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import java.io.File;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Lwjgl3Files
/*    */   implements Files
/*    */ {
/* 27 */   public static final String externalPath = System.getProperty("user.home") + File.separator;
/* 28 */   public static final String localPath = (new File("")).getAbsolutePath() + File.separator;
/*    */ 
/*    */   
/*    */   public FileHandle getFileHandle(String fileName, Files.FileType type) {
/* 32 */     return new Lwjgl3FileHandle(fileName, type);
/*    */   }
/*    */ 
/*    */   
/*    */   public FileHandle classpath(String path) {
/* 37 */     return new Lwjgl3FileHandle(path, Files.FileType.Classpath);
/*    */   }
/*    */ 
/*    */   
/*    */   public FileHandle internal(String path) {
/* 42 */     return new Lwjgl3FileHandle(path, Files.FileType.Internal);
/*    */   }
/*    */ 
/*    */   
/*    */   public FileHandle external(String path) {
/* 47 */     return new Lwjgl3FileHandle(path, Files.FileType.External);
/*    */   }
/*    */ 
/*    */   
/*    */   public FileHandle absolute(String path) {
/* 52 */     return new Lwjgl3FileHandle(path, Files.FileType.Absolute);
/*    */   }
/*    */ 
/*    */   
/*    */   public FileHandle local(String path) {
/* 57 */     return new Lwjgl3FileHandle(path, Files.FileType.Local);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getExternalStoragePath() {
/* 62 */     return externalPath;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isExternalStorageAvailable() {
/* 67 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getLocalStoragePath() {
/* 72 */     return localPath;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isLocalStorageAvailable() {
/* 77 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3Files.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */