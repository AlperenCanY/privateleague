/*     */ package com.badlogic.gdx.maps.tiled;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetDescriptor;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.assets.loaders.FileHandleResolver;
/*     */ import com.badlogic.gdx.assets.loaders.TextureLoader;
/*     */ import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.maps.ImageResolver;
/*     */ import com.badlogic.gdx.maps.MapProperties;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.ObjectSet;
/*     */ import com.badlogic.gdx.utils.XmlReader;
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
/*     */ 
/*     */ 
/*     */ public class AtlasTmxMapLoader
/*     */   extends BaseTmxMapLoader<AtlasTmxMapLoader.AtlasTiledMapLoaderParameters>
/*     */ {
/*     */   public static class AtlasTiledMapLoaderParameters
/*     */     extends BaseTmxMapLoader.Parameters
/*     */   {
/*     */     public boolean forceTextureFilters = false;
/*     */   }
/*     */   
/*     */   public static class DirectAtlasResolver
/*     */     implements AtlasResolver
/*     */   {
/*     */     private final TextureAtlas atlas;
/*     */     
/*     */     public DirectAtlasResolver(TextureAtlas atlas) {
/*  58 */       this.atlas = atlas;
/*     */     }
/*     */ 
/*     */     
/*     */     public TextureAtlas getAtlas() {
/*  63 */       return this.atlas;
/*     */     }
/*     */     
/*     */     public TextureRegion getImage(String name)
/*     */     {
/*  68 */       return (TextureRegion)this.atlas.findRegion(name); } } protected static interface AtlasResolver extends ImageResolver { TextureAtlas getAtlas(); public static class DirectAtlasResolver implements AtlasResolver { public TextureRegion getImage(String name) { return (TextureRegion)this.atlas.findRegion(name); }
/*     */        private final TextureAtlas atlas; public DirectAtlasResolver(TextureAtlas atlas) {
/*     */         this.atlas = atlas;
/*     */       }
/*     */       public TextureAtlas getAtlas() {
/*     */         return this.atlas;
/*     */       } }
/*     */     public static class AssetManagerAtlasResolver implements AtlasResolver { private final AssetManager assetManager; private final String atlasName;
/*     */       public AssetManagerAtlasResolver(AssetManager assetManager, String atlasName) {
/*  77 */         this.assetManager = assetManager;
/*  78 */         this.atlasName = atlasName;
/*     */       }
/*     */ 
/*     */       
/*     */       public TextureAtlas getAtlas() {
/*  83 */         return (TextureAtlas)this.assetManager.get(this.atlasName, TextureAtlas.class);
/*     */       }
/*     */       
/*     */       public TextureRegion getImage(String name)
/*     */       {
/*  88 */         return (TextureRegion)getAtlas().findRegion(name); } } } public static class AssetManagerAtlasResolver implements AtlasResolver { private final AssetManager assetManager; private final String atlasName; public TextureRegion getImage(String name) { return (TextureRegion)getAtlas().findRegion(name); } public AssetManagerAtlasResolver(AssetManager assetManager, String atlasName) {
/*     */       this.assetManager = assetManager;
/*     */       this.atlasName = atlasName;
/*     */     } public TextureAtlas getAtlas() {
/*     */       return (TextureAtlas)this.assetManager.get(this.atlasName, TextureAtlas.class);
/*  93 */     } } protected Array<Texture> trackedTextures = new Array();
/*     */   
/*     */   protected AtlasResolver atlasResolver;
/*     */   
/*     */   public AtlasTmxMapLoader() {
/*  98 */     super((FileHandleResolver)new InternalFileHandleResolver());
/*     */   }
/*     */   
/*     */   public AtlasTmxMapLoader(FileHandleResolver resolver) {
/* 102 */     super(resolver);
/*     */   }
/*     */   
/*     */   public TiledMap load(String fileName) {
/* 106 */     return load(fileName, new AtlasTiledMapLoaderParameters());
/*     */   }
/*     */   
/*     */   public TiledMap load(String fileName, AtlasTiledMapLoaderParameters parameter) {
/* 110 */     FileHandle tmxFile = resolve(fileName);
/*     */     
/* 112 */     this.root = this.xml.parse(tmxFile);
/*     */     
/* 114 */     FileHandle atlasFileHandle = getAtlasFileHandle(tmxFile);
/* 115 */     TextureAtlas atlas = new TextureAtlas(atlasFileHandle);
/* 116 */     this.atlasResolver = new AtlasResolver.DirectAtlasResolver(atlas);
/*     */     
/* 118 */     TiledMap map = loadTiledMap(tmxFile, parameter, this.atlasResolver);
/* 119 */     map.setOwnedResources(new Array((Object[])new TextureAtlas[] { atlas }));
/* 120 */     setTextureFilters(parameter.textureMinFilter, parameter.textureMagFilter);
/* 121 */     return map;
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadAsync(AssetManager manager, String fileName, FileHandle tmxFile, AtlasTiledMapLoaderParameters parameter) {
/* 126 */     FileHandle atlasHandle = getAtlasFileHandle(tmxFile);
/* 127 */     this.atlasResolver = new AtlasResolver.AssetManagerAtlasResolver(manager, atlasHandle.path());
/*     */     
/* 129 */     this.map = loadTiledMap(tmxFile, parameter, this.atlasResolver);
/*     */   }
/*     */ 
/*     */   
/*     */   public TiledMap loadSync(AssetManager manager, String fileName, FileHandle file, AtlasTiledMapLoaderParameters parameter) {
/* 134 */     if (parameter != null) {
/* 135 */       setTextureFilters(parameter.textureMinFilter, parameter.textureMagFilter);
/*     */     }
/*     */     
/* 138 */     return this.map;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Array<AssetDescriptor> getDependencyAssetDescriptors(FileHandle tmxFile, TextureLoader.TextureParameter textureParameter) {
/* 143 */     Array<AssetDescriptor> descriptors = new Array();
/*     */ 
/*     */     
/* 146 */     FileHandle atlasFileHandle = getAtlasFileHandle(tmxFile);
/* 147 */     if (atlasFileHandle != null) {
/* 148 */       descriptors.add(new AssetDescriptor(atlasFileHandle, TextureAtlas.class));
/*     */     }
/*     */     
/* 151 */     return descriptors;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void addStaticTiles(FileHandle tmxFile, ImageResolver imageResolver, TiledMapTileSet tileSet, XmlReader.Element element, Array<XmlReader.Element> tileElements, String name, int firstgid, int tilewidth, int tileheight, int spacing, int margin, String source, int offsetX, int offsetY, String imageSource, int imageWidth, int imageHeight, FileHandle image) {
/* 159 */     TextureAtlas atlas = this.atlasResolver.getAtlas();
/* 160 */     String regionsName = name;
/*     */     
/* 162 */     for (ObjectSet.ObjectSetIterator<Texture> objectSetIterator = atlas.getTextures().iterator(); objectSetIterator.hasNext(); ) { Texture texture = objectSetIterator.next();
/* 163 */       this.trackedTextures.add(texture); }
/*     */ 
/*     */     
/* 166 */     MapProperties props = tileSet.getProperties();
/* 167 */     props.put("imagesource", imageSource);
/* 168 */     props.put("imagewidth", Integer.valueOf(imageWidth));
/* 169 */     props.put("imageheight", Integer.valueOf(imageHeight));
/* 170 */     props.put("tilewidth", Integer.valueOf(tilewidth));
/* 171 */     props.put("tileheight", Integer.valueOf(tileheight));
/* 172 */     props.put("margin", Integer.valueOf(margin));
/* 173 */     props.put("spacing", Integer.valueOf(spacing));
/*     */     
/* 175 */     if (imageSource != null && imageSource.length() > 0) {
/* 176 */       int lastgid = firstgid + imageWidth / tilewidth * imageHeight / tileheight - 1;
/* 177 */       for (Array.ArrayIterator<TextureAtlas.AtlasRegion> arrayIterator1 = atlas.findRegions(regionsName).iterator(); arrayIterator1.hasNext(); ) { TextureAtlas.AtlasRegion region = arrayIterator1.next();
/*     */         
/* 179 */         if (region != null) {
/* 180 */           int tileId = firstgid + region.index;
/* 181 */           if (tileId >= firstgid && tileId <= lastgid) {
/* 182 */             addStaticTiledMapTile(tileSet, (TextureRegion)region, tileId, offsetX, offsetY);
/*     */           }
/*     */         }  }
/*     */     
/*     */     } 
/*     */ 
/*     */     
/* 189 */     for (Array.ArrayIterator<XmlReader.Element> arrayIterator = tileElements.iterator(); arrayIterator.hasNext(); ) { XmlReader.Element tileElement = arrayIterator.next();
/* 190 */       int tileId = firstgid + tileElement.getIntAttribute("id", 0);
/* 191 */       TiledMapTile tile = tileSet.getTile(tileId);
/* 192 */       if (tile == null) {
/* 193 */         XmlReader.Element imageElement = tileElement.getChildByName("image");
/* 194 */         if (imageElement != null) {
/* 195 */           String regionName = imageElement.getAttribute("source");
/* 196 */           regionName = regionName.substring(0, regionName.lastIndexOf('.'));
/* 197 */           TextureAtlas.AtlasRegion region = atlas.findRegion(regionName);
/* 198 */           if (region == null)
/* 199 */             throw new GdxRuntimeException("Tileset atlasRegion not found: " + regionName); 
/* 200 */           addStaticTiledMapTile(tileSet, (TextureRegion)region, tileId, offsetX, offsetY);
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected FileHandle getAtlasFileHandle(FileHandle tmxFile) {
/* 207 */     XmlReader.Element properties = this.root.getChildByName("properties");
/*     */     
/* 209 */     String atlasFilePath = null;
/* 210 */     if (properties != null) {
/* 211 */       for (Array.ArrayIterator<XmlReader.Element> arrayIterator = properties.getChildrenByName("property").iterator(); arrayIterator.hasNext(); ) { XmlReader.Element property = arrayIterator.next();
/* 212 */         String name = property.getAttribute("name");
/* 213 */         if (name.startsWith("atlas")) {
/* 214 */           atlasFilePath = property.getAttribute("value");
/*     */           break;
/*     */         }  }
/*     */     
/*     */     }
/* 219 */     if (atlasFilePath == null) {
/* 220 */       throw new GdxRuntimeException("The map is missing the 'atlas' property");
/*     */     }
/* 222 */     FileHandle fileHandle = getRelativeFileHandle(tmxFile, atlasFilePath);
/* 223 */     if (!fileHandle.exists()) {
/* 224 */       throw new GdxRuntimeException("The 'atlas' file could not be found: '" + atlasFilePath + "'");
/*     */     }
/* 226 */     return fileHandle;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setTextureFilters(Texture.TextureFilter min, Texture.TextureFilter mag) {
/* 231 */     for (Array.ArrayIterator<Texture> arrayIterator = this.trackedTextures.iterator(); arrayIterator.hasNext(); ) { Texture texture = arrayIterator.next();
/* 232 */       texture.setFilter(min, mag); }
/*     */     
/* 234 */     this.trackedTextures.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\AtlasTmxMapLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */