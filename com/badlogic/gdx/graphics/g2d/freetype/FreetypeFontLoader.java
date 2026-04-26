/*    */ package com.badlogic.gdx.graphics.g2d.freetype;
/*    */ 
/*    */ import com.badlogic.gdx.assets.AssetDescriptor;
/*    */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*    */ import com.badlogic.gdx.assets.AssetManager;
/*    */ import com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader;
/*    */ import com.badlogic.gdx.assets.loaders.FileHandleResolver;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*    */ import com.badlogic.gdx.utils.Array;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FreetypeFontLoader
/*    */   extends AsynchronousAssetLoader<BitmapFont, FreetypeFontLoader.FreeTypeFontLoaderParameter>
/*    */ {
/*    */   public FreetypeFontLoader(FileHandleResolver resolver) {
/* 20 */     super(resolver);
/*    */   }
/*    */   
/*    */   public static class FreeTypeFontLoaderParameter
/*    */     extends AssetLoaderParameters<BitmapFont>
/*    */   {
/*    */     public String fontFileName;
/* 27 */     public FreeTypeFontGenerator.FreeTypeFontParameter fontParameters = new FreeTypeFontGenerator.FreeTypeFontParameter();
/*    */   }
/*    */ 
/*    */   
/*    */   public void loadAsync(AssetManager manager, String fileName, FileHandle file, FreeTypeFontLoaderParameter parameter) {
/* 32 */     if (parameter == null) throw new RuntimeException("FreetypeFontParameter must be set in AssetManager#load to point at a TTF file!");
/*    */   
/*    */   }
/*    */   
/*    */   public BitmapFont loadSync(AssetManager manager, String fileName, FileHandle file, FreeTypeFontLoaderParameter parameter) {
/* 37 */     if (parameter == null) throw new RuntimeException("FreetypeFontParameter must be set in AssetManager#load to point at a TTF file!"); 
/* 38 */     FreeTypeFontGenerator generator = (FreeTypeFontGenerator)manager.get(parameter.fontFileName + ".gen", FreeTypeFontGenerator.class);
/* 39 */     BitmapFont font = generator.generateFont(parameter.fontParameters);
/* 40 */     return font;
/*    */   }
/*    */ 
/*    */   
/*    */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle file, FreeTypeFontLoaderParameter parameter) {
/* 45 */     Array<AssetDescriptor> deps = new Array();
/* 46 */     deps.add(new AssetDescriptor(parameter.fontFileName + ".gen", FreeTypeFontGenerator.class));
/* 47 */     return deps;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\freetype\FreetypeFontLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */