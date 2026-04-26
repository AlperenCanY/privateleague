/*    */ package com.badlogic.gdx;
/*    */ 
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Files
/*    */ {
/*    */   FileHandle getFileHandle(String paramString, FileType paramFileType);
/*    */   
/*    */   FileHandle classpath(String paramString);
/*    */   
/*    */   FileHandle internal(String paramString);
/*    */   
/*    */   FileHandle external(String paramString);
/*    */   
/*    */   FileHandle absolute(String paramString);
/*    */   
/*    */   FileHandle local(String paramString);
/*    */   
/*    */   String getExternalStoragePath();
/*    */   
/*    */   boolean isExternalStorageAvailable();
/*    */   
/*    */   String getLocalStoragePath();
/*    */   
/*    */   boolean isLocalStorageAvailable();
/*    */   
/*    */   public enum FileType
/*    */   {
/* 33 */     Classpath,
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 38 */     Internal,
/*    */ 
/*    */     
/* 41 */     External,
/*    */ 
/*    */ 
/*    */     
/* 45 */     Absolute,
/*    */ 
/*    */     
/* 48 */     Local;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\Files.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */