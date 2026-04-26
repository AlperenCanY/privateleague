/*    */ package com.badlogic.gdx.assets.loaders;
/*    */ 
/*    */ import com.badlogic.gdx.assets.AssetDescriptor;
/*    */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*    */ import com.badlogic.gdx.assets.AssetManager;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import com.badlogic.gdx.graphics.Texture;
/*    */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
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
/*    */ public class TextureAtlasLoader
/*    */   extends SynchronousAssetLoader<TextureAtlas, TextureAtlasLoader.TextureAtlasParameter>
/*    */ {
/*    */   TextureAtlas.TextureAtlasData data;
/*    */   
/*    */   public TextureAtlasLoader(FileHandleResolver resolver) {
/* 36 */     super(resolver);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TextureAtlas load(AssetManager assetManager, String fileName, FileHandle file, TextureAtlasParameter parameter) {
/* 43 */     for (Array.ArrayIterator<TextureAtlas.TextureAtlasData.Page> arrayIterator = this.data.getPages().iterator(); arrayIterator.hasNext(); ) { TextureAtlas.TextureAtlasData.Page page = arrayIterator.next();
/* 44 */       Texture texture = (Texture)assetManager.get(page.textureFile.path().replaceAll("\\\\", "/"), Texture.class);
/* 45 */       page.texture = texture; }
/*    */ 
/*    */     
/* 48 */     TextureAtlas atlas = new TextureAtlas(this.data);
/* 49 */     this.data = null;
/* 50 */     return atlas;
/*    */   }
/*    */ 
/*    */   
/*    */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle atlasFile, TextureAtlasParameter parameter) {
/* 55 */     FileHandle imgDir = atlasFile.parent();
/*    */     
/* 57 */     if (parameter != null) {
/* 58 */       this.data = new TextureAtlas.TextureAtlasData(atlasFile, imgDir, parameter.flip);
/*    */     } else {
/* 60 */       this.data = new TextureAtlas.TextureAtlasData(atlasFile, imgDir, false);
/*    */     } 
/*    */     
/* 63 */     Array<AssetDescriptor> dependencies = new Array();
/* 64 */     for (Array.ArrayIterator<TextureAtlas.TextureAtlasData.Page> arrayIterator = this.data.getPages().iterator(); arrayIterator.hasNext(); ) { TextureAtlas.TextureAtlasData.Page page = arrayIterator.next();
/* 65 */       TextureLoader.TextureParameter params = new TextureLoader.TextureParameter();
/* 66 */       params.format = page.format;
/* 67 */       params.genMipMaps = page.useMipMaps;
/* 68 */       params.minFilter = page.minFilter;
/* 69 */       params.magFilter = page.magFilter;
/* 70 */       dependencies.add(new AssetDescriptor(page.textureFile, Texture.class, params)); }
/*    */     
/* 72 */     return dependencies;
/*    */   }
/*    */   
/*    */   public static class TextureAtlasParameter
/*    */     extends AssetLoaderParameters<TextureAtlas>
/*    */   {
/*    */     public boolean flip = false;
/*    */     
/*    */     public TextureAtlasParameter() {}
/*    */     
/*    */     public TextureAtlasParameter(boolean flip) {
/* 83 */       this.flip = flip;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\assets\loaders\TextureAtlasLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */