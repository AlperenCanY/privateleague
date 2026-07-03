/*    */ package com.badlogic.gdx.assets.loaders;
/*    */ 
/*    */ import com.badlogic.gdx.assets.AssetDescriptor;
/*    */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import com.badlogic.gdx.utils.Array;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class AssetLoader<T, P extends AssetLoaderParameters<T>>
/*    */ {
/*    */   private FileHandleResolver resolver;
/*    */   
/*    */   public AssetLoader(FileHandleResolver resolver) {
/* 36 */     this.resolver = resolver;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public FileHandle resolve(String fileName) {
/* 42 */     return this.resolver.resolve(fileName);
/*    */   }
/*    */   
/*    */   public abstract Array<AssetDescriptor> getDependencies(String paramString, FileHandle paramFileHandle, P paramP);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\assets\loaders\AssetLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */