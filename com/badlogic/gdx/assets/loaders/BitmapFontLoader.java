/*     */ package com.badlogic.gdx.assets.loaders;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetDescriptor;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class BitmapFontLoader
/*     */   extends AsynchronousAssetLoader<BitmapFont, BitmapFontLoader.BitmapFontParameter>
/*     */ {
/*     */   BitmapFont.BitmapFontData data;
/*     */   
/*     */   public BitmapFontLoader(FileHandleResolver resolver) {
/*  40 */     super(resolver);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle file, BitmapFontParameter parameter) {
/*  47 */     Array<AssetDescriptor> deps = new Array();
/*  48 */     if (parameter != null && parameter.bitmapFontData != null) {
/*  49 */       this.data = parameter.bitmapFontData;
/*  50 */       return deps;
/*     */     } 
/*     */     
/*  53 */     this.data = new BitmapFont.BitmapFontData(file, (parameter != null && parameter.flip));
/*  54 */     if (parameter != null && parameter.atlasName != null) {
/*  55 */       deps.add(new AssetDescriptor(parameter.atlasName, TextureAtlas.class));
/*     */     } else {
/*  57 */       for (int i = 0; i < (this.data.getImagePaths()).length; i++) {
/*  58 */         String path = this.data.getImagePath(i);
/*  59 */         FileHandle resolved = resolve(path);
/*     */         
/*  61 */         TextureLoader.TextureParameter textureParams = new TextureLoader.TextureParameter();
/*     */         
/*  63 */         if (parameter != null) {
/*  64 */           textureParams.genMipMaps = parameter.genMipMaps;
/*  65 */           textureParams.minFilter = parameter.minFilter;
/*  66 */           textureParams.magFilter = parameter.magFilter;
/*     */         } 
/*     */         
/*  69 */         AssetDescriptor descriptor = new AssetDescriptor(resolved, Texture.class, textureParams);
/*  70 */         deps.add(descriptor);
/*     */       } 
/*     */     } 
/*     */     
/*  74 */     return deps;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadAsync(AssetManager manager, String fileName, FileHandle file, BitmapFontParameter parameter) {}
/*     */ 
/*     */   
/*     */   public BitmapFont loadSync(AssetManager manager, String fileName, FileHandle file, BitmapFontParameter parameter) {
/*  83 */     if (parameter != null && parameter.atlasName != null) {
/*  84 */       TextureAtlas atlas = (TextureAtlas)manager.get(parameter.atlasName, TextureAtlas.class);
/*  85 */       String name = file.sibling(this.data.imagePaths[0]).nameWithoutExtension().toString();
/*  86 */       TextureAtlas.AtlasRegion region = atlas.findRegion(name);
/*     */       
/*  88 */       if (region == null)
/*  89 */         throw new GdxRuntimeException("Could not find font region " + name + " in atlas " + parameter.atlasName); 
/*  90 */       return new BitmapFont(file, (TextureRegion)region);
/*     */     } 
/*  92 */     int n = (this.data.getImagePaths()).length;
/*  93 */     Array<TextureRegion> regs = new Array(n);
/*  94 */     for (int i = 0; i < n; i++) {
/*  95 */       regs.add(new TextureRegion((Texture)manager.get(this.data.getImagePath(i), Texture.class)));
/*     */     }
/*  97 */     return new BitmapFont(this.data, regs, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class BitmapFontParameter
/*     */     extends AssetLoaderParameters<BitmapFont>
/*     */   {
/*     */     public boolean flip = false;
/*     */ 
/*     */     
/*     */     public boolean genMipMaps = false;
/*     */ 
/*     */     
/* 112 */     public Texture.TextureFilter minFilter = Texture.TextureFilter.Nearest;
/*     */ 
/*     */     
/* 115 */     public Texture.TextureFilter magFilter = Texture.TextureFilter.Nearest;
/*     */ 
/*     */ 
/*     */     
/* 119 */     public BitmapFont.BitmapFontData bitmapFontData = null;
/*     */ 
/*     */ 
/*     */     
/* 123 */     public String atlasName = null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\assets\loaders\BitmapFontLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */