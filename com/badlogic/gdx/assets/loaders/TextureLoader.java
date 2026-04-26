/*     */ package com.badlogic.gdx.assets.loaders;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetDescriptor;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.TextureData;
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
/*     */ public class TextureLoader
/*     */   extends AsynchronousAssetLoader<Texture, TextureLoader.TextureParameter>
/*     */ {
/*     */   public static class TextureLoaderInfo
/*     */   {
/*     */     String filename;
/*     */     TextureData data;
/*     */     Texture texture;
/*     */   }
/*  42 */   TextureLoaderInfo info = new TextureLoaderInfo();
/*     */   
/*     */   public TextureLoader(FileHandleResolver resolver) {
/*  45 */     super(resolver);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadAsync(AssetManager manager, String fileName, FileHandle file, TextureParameter parameter) {
/*  50 */     this.info.filename = fileName;
/*  51 */     if (parameter == null || parameter.textureData == null) {
/*  52 */       Pixmap.Format format = null;
/*  53 */       boolean genMipMaps = false;
/*  54 */       this.info.texture = null;
/*     */       
/*  56 */       if (parameter != null) {
/*  57 */         format = parameter.format;
/*  58 */         genMipMaps = parameter.genMipMaps;
/*  59 */         this.info.texture = parameter.texture;
/*     */       } 
/*     */       
/*  62 */       this.info.data = TextureData.Factory.loadFromFile(file, format, genMipMaps);
/*     */     } else {
/*  64 */       this.info.data = parameter.textureData;
/*  65 */       this.info.texture = parameter.texture;
/*     */     } 
/*  67 */     if (!this.info.data.isPrepared()) this.info.data.prepare();
/*     */   
/*     */   }
/*     */   
/*     */   public Texture loadSync(AssetManager manager, String fileName, FileHandle file, TextureParameter parameter) {
/*  72 */     if (this.info == null) return null; 
/*  73 */     Texture texture = this.info.texture;
/*  74 */     if (texture != null) {
/*  75 */       texture.load(this.info.data);
/*     */     } else {
/*  77 */       texture = new Texture(this.info.data);
/*     */     } 
/*  79 */     if (parameter != null) {
/*  80 */       texture.setFilter(parameter.minFilter, parameter.magFilter);
/*  81 */       texture.setWrap(parameter.wrapU, parameter.wrapV);
/*     */     } 
/*  83 */     return texture;
/*     */   }
/*     */ 
/*     */   
/*     */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle file, TextureParameter parameter) {
/*  88 */     return null;
/*     */   }
/*     */   
/*     */   public static class TextureParameter
/*     */     extends AssetLoaderParameters<Texture> {
/*  93 */     public Pixmap.Format format = null;
/*     */     
/*     */     public boolean genMipMaps = false;
/*     */     
/*  97 */     public Texture texture = null;
/*     */     
/*  99 */     public TextureData textureData = null;
/* 100 */     public Texture.TextureFilter minFilter = Texture.TextureFilter.Nearest;
/* 101 */     public Texture.TextureFilter magFilter = Texture.TextureFilter.Nearest;
/* 102 */     public Texture.TextureWrap wrapU = Texture.TextureWrap.ClampToEdge;
/* 103 */     public Texture.TextureWrap wrapV = Texture.TextureWrap.ClampToEdge;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\assets\loaders\TextureLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */