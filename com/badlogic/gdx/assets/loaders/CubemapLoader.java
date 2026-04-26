/*     */ package com.badlogic.gdx.assets.loaders;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetDescriptor;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Cubemap;
/*     */ import com.badlogic.gdx.graphics.CubemapData;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.glutils.KTXTextureData;
/*     */ import com.badlogic.gdx.utils.Array;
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
/*     */ public class CubemapLoader
/*     */   extends AsynchronousAssetLoader<Cubemap, CubemapLoader.CubemapParameter>
/*     */ {
/*     */   public static class CubemapLoaderInfo
/*     */   {
/*     */     String filename;
/*     */     CubemapData data;
/*     */     Cubemap cubemap;
/*     */   }
/*  44 */   CubemapLoaderInfo info = new CubemapLoaderInfo();
/*     */   
/*     */   public CubemapLoader(FileHandleResolver resolver) {
/*  47 */     super(resolver);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadAsync(AssetManager manager, String fileName, FileHandle file, CubemapParameter parameter) {
/*  52 */     this.info.filename = fileName;
/*  53 */     if (parameter == null || parameter.cubemapData == null) {
/*  54 */       Pixmap.Format format = null;
/*  55 */       boolean genMipMaps = false;
/*  56 */       this.info.cubemap = null;
/*     */       
/*  58 */       if (parameter != null) {
/*  59 */         format = parameter.format;
/*  60 */         this.info.cubemap = parameter.cubemap;
/*     */       } 
/*     */       
/*  63 */       if (fileName.contains(".ktx") || fileName.contains(".zktx")) {
/*  64 */         this.info.data = (CubemapData)new KTXTextureData(file, genMipMaps);
/*     */       }
/*     */     } else {
/*  67 */       this.info.data = parameter.cubemapData;
/*  68 */       this.info.cubemap = parameter.cubemap;
/*     */     } 
/*  70 */     if (!this.info.data.isPrepared()) this.info.data.prepare();
/*     */   
/*     */   }
/*     */   
/*     */   public Cubemap loadSync(AssetManager manager, String fileName, FileHandle file, CubemapParameter parameter) {
/*  75 */     if (this.info == null) return null; 
/*  76 */     Cubemap cubemap = this.info.cubemap;
/*  77 */     if (cubemap != null) {
/*  78 */       cubemap.load(this.info.data);
/*     */     } else {
/*  80 */       cubemap = new Cubemap(this.info.data);
/*     */     } 
/*  82 */     if (parameter != null) {
/*  83 */       cubemap.setFilter(parameter.minFilter, parameter.magFilter);
/*  84 */       cubemap.setWrap(parameter.wrapU, parameter.wrapV);
/*     */     } 
/*  86 */     return cubemap;
/*     */   }
/*     */ 
/*     */   
/*     */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle file, CubemapParameter parameter) {
/*  91 */     return null;
/*     */   }
/*     */   
/*     */   public static class CubemapParameter
/*     */     extends AssetLoaderParameters<Cubemap> {
/*  96 */     public Pixmap.Format format = null;
/*     */     
/*  98 */     public Cubemap cubemap = null;
/*     */     
/* 100 */     public CubemapData cubemapData = null;
/* 101 */     public Texture.TextureFilter minFilter = Texture.TextureFilter.Nearest;
/* 102 */     public Texture.TextureFilter magFilter = Texture.TextureFilter.Nearest;
/* 103 */     public Texture.TextureWrap wrapU = Texture.TextureWrap.ClampToEdge;
/* 104 */     public Texture.TextureWrap wrapV = Texture.TextureWrap.ClampToEdge;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\assets\loaders\CubemapLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */