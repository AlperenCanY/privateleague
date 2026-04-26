/*    */ package com.badlogic.gdx.assets;
/*    */ 
/*    */ import com.badlogic.gdx.files.FileHandle;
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
/*    */ 
/*    */ 
/*    */ public class AssetDescriptor<T>
/*    */ {
/*    */   public final String fileName;
/*    */   public final Class<T> type;
/*    */   public final AssetLoaderParameters params;
/*    */   public FileHandle file;
/*    */   
/*    */   public AssetDescriptor(String fileName, Class<T> assetType) {
/* 32 */     this(fileName, assetType, (AssetLoaderParameters<T>)null);
/*    */   }
/*    */ 
/*    */   
/*    */   public AssetDescriptor(FileHandle file, Class<T> assetType) {
/* 37 */     this(file, assetType, (AssetLoaderParameters<T>)null);
/*    */   }
/*    */   
/*    */   public AssetDescriptor(String fileName, Class<T> assetType, AssetLoaderParameters<T> params) {
/* 41 */     this.fileName = fileName.replace('\\', '/');
/* 42 */     this.type = assetType;
/* 43 */     this.params = params;
/*    */   }
/*    */ 
/*    */   
/*    */   public AssetDescriptor(FileHandle file, Class<T> assetType, AssetLoaderParameters<T> params) {
/* 48 */     this.fileName = file.path().replace('\\', '/');
/* 49 */     this.file = file;
/* 50 */     this.type = assetType;
/* 51 */     this.params = params;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 56 */     StringBuilder sb = new StringBuilder();
/* 57 */     sb.append(this.fileName);
/* 58 */     sb.append(", ");
/* 59 */     sb.append(this.type.getName());
/* 60 */     return sb.toString();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\assets\AssetDescriptor.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */