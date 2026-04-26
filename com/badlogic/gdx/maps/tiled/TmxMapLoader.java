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
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.maps.ImageResolver;
/*     */ import com.badlogic.gdx.maps.MapProperties;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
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
/*     */ public class TmxMapLoader
/*     */   extends BaseTmxMapLoader<TmxMapLoader.Parameters>
/*     */ {
/*     */   public static class Parameters
/*     */     extends BaseTmxMapLoader.Parameters {}
/*     */   
/*     */   public TmxMapLoader() {
/*  43 */     super((FileHandleResolver)new InternalFileHandleResolver());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TmxMapLoader(FileHandleResolver resolver) {
/*  50 */     super(resolver);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TiledMap load(String fileName) {
/*  59 */     return load(fileName, new Parameters());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TiledMap load(String fileName, Parameters parameter) {
/*  68 */     FileHandle tmxFile = resolve(fileName);
/*     */     
/*  70 */     this.root = this.xml.parse(tmxFile);
/*     */     
/*  72 */     ObjectMap<String, Texture> textures = new ObjectMap();
/*     */     
/*  74 */     Array<FileHandle> textureFiles = getDependencyFileHandles(tmxFile);
/*  75 */     for (Array.ArrayIterator<FileHandle> arrayIterator = textureFiles.iterator(); arrayIterator.hasNext(); ) { FileHandle textureFile = arrayIterator.next();
/*  76 */       Texture texture = new Texture(textureFile, parameter.generateMipMaps);
/*  77 */       texture.setFilter(parameter.textureMinFilter, parameter.textureMagFilter);
/*  78 */       textures.put(textureFile.path(), texture); }
/*     */ 
/*     */     
/*  81 */     TiledMap map = loadTiledMap(tmxFile, parameter, (ImageResolver)new ImageResolver.DirectImageResolver(textures));
/*  82 */     map.setOwnedResources(textures.values().toArray());
/*  83 */     return map;
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadAsync(AssetManager manager, String fileName, FileHandle tmxFile, Parameters parameter) {
/*  88 */     this.map = loadTiledMap(tmxFile, parameter, (ImageResolver)new ImageResolver.AssetManagerImageResolver(manager));
/*     */   }
/*     */ 
/*     */   
/*     */   public TiledMap loadSync(AssetManager manager, String fileName, FileHandle file, Parameters parameter) {
/*  93 */     return this.map;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Array<AssetDescriptor> getDependencyAssetDescriptors(FileHandle tmxFile, TextureLoader.TextureParameter textureParameter) {
/*  98 */     Array<AssetDescriptor> descriptors = new Array();
/*     */     
/* 100 */     Array<FileHandle> fileHandles = getDependencyFileHandles(tmxFile);
/* 101 */     for (Array.ArrayIterator<FileHandle> arrayIterator = fileHandles.iterator(); arrayIterator.hasNext(); ) { FileHandle handle = arrayIterator.next();
/* 102 */       descriptors.add(new AssetDescriptor(handle, Texture.class, (AssetLoaderParameters)textureParameter)); }
/*     */ 
/*     */     
/* 105 */     return descriptors;
/*     */   }
/*     */   
/*     */   protected Array<FileHandle> getDependencyFileHandles(FileHandle tmxFile) {
/* 109 */     Array<FileHandle> fileHandles = new Array();
/*     */     
/*     */     Array.ArrayIterator<XmlReader.Element> arrayIterator;
/* 112 */     for (arrayIterator = this.root.getChildrenByName("tileset").iterator(); arrayIterator.hasNext(); ) { XmlReader.Element tileset = arrayIterator.next();
/* 113 */       String source = tileset.getAttribute("source", null);
/* 114 */       if (source != null) {
/* 115 */         FileHandle tsxFile = getRelativeFileHandle(tmxFile, source);
/* 116 */         tileset = this.xml.parse(tsxFile);
/* 117 */         XmlReader.Element element = tileset.getChildByName("image");
/* 118 */         if (element != null) {
/* 119 */           String imageSource = tileset.getChildByName("image").getAttribute("source");
/* 120 */           FileHandle image = getRelativeFileHandle(tsxFile, imageSource);
/* 121 */           fileHandles.add(image); continue;
/*     */         } 
/* 123 */         for (Array.ArrayIterator<XmlReader.Element> arrayIterator2 = tileset.getChildrenByName("tile").iterator(); arrayIterator2.hasNext(); ) { XmlReader.Element tile = arrayIterator2.next();
/* 124 */           String imageSource = tile.getChildByName("image").getAttribute("source");
/* 125 */           FileHandle image = getRelativeFileHandle(tsxFile, imageSource);
/* 126 */           fileHandles.add(image); }
/*     */         
/*     */         continue;
/*     */       } 
/* 130 */       XmlReader.Element imageElement = tileset.getChildByName("image");
/* 131 */       if (imageElement != null) {
/* 132 */         String imageSource = tileset.getChildByName("image").getAttribute("source");
/* 133 */         FileHandle image = getRelativeFileHandle(tmxFile, imageSource);
/* 134 */         fileHandles.add(image); continue;
/*     */       } 
/* 136 */       for (Array.ArrayIterator<XmlReader.Element> arrayIterator1 = tileset.getChildrenByName("tile").iterator(); arrayIterator1.hasNext(); ) { XmlReader.Element tile = arrayIterator1.next();
/* 137 */         String imageSource = tile.getChildByName("image").getAttribute("source");
/* 138 */         FileHandle image = getRelativeFileHandle(tmxFile, imageSource);
/* 139 */         fileHandles.add(image); }
/*     */        }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     for (arrayIterator = this.root.getChildrenByName("imagelayer").iterator(); arrayIterator.hasNext(); ) { XmlReader.Element imageLayer = arrayIterator.next();
/* 147 */       XmlReader.Element image = imageLayer.getChildByName("image");
/* 148 */       String source = image.getAttribute("source", null);
/*     */       
/* 150 */       if (source != null) {
/* 151 */         FileHandle handle = getRelativeFileHandle(tmxFile, source);
/* 152 */         fileHandles.add(handle);
/*     */       }  }
/*     */ 
/*     */     
/* 156 */     return fileHandles;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void addStaticTiles(FileHandle tmxFile, ImageResolver imageResolver, TiledMapTileSet tileSet, XmlReader.Element element, Array<XmlReader.Element> tileElements, String name, int firstgid, int tilewidth, int tileheight, int spacing, int margin, String source, int offsetX, int offsetY, String imageSource, int imageWidth, int imageHeight, FileHandle image) {
/* 164 */     MapProperties props = tileSet.getProperties();
/* 165 */     if (image != null) {
/*     */       
/* 167 */       TextureRegion texture = imageResolver.getImage(image.path());
/*     */       
/* 169 */       props.put("imagesource", imageSource);
/* 170 */       props.put("imagewidth", Integer.valueOf(imageWidth));
/* 171 */       props.put("imageheight", Integer.valueOf(imageHeight));
/* 172 */       props.put("tilewidth", Integer.valueOf(tilewidth));
/* 173 */       props.put("tileheight", Integer.valueOf(tileheight));
/* 174 */       props.put("margin", Integer.valueOf(margin));
/* 175 */       props.put("spacing", Integer.valueOf(spacing));
/*     */       
/* 177 */       int stopWidth = texture.getRegionWidth() - tilewidth;
/* 178 */       int stopHeight = texture.getRegionHeight() - tileheight;
/*     */       
/* 180 */       int id = firstgid;
/*     */       int y;
/* 182 */       for (y = margin; y <= stopHeight; y += tileheight + spacing) {
/* 183 */         int x; for (x = margin; x <= stopWidth; x += tilewidth + spacing) {
/* 184 */           TextureRegion tileRegion = new TextureRegion(texture, x, y, tilewidth, tileheight);
/* 185 */           int tileId = id++;
/* 186 */           addStaticTiledMapTile(tileSet, tileRegion, tileId, offsetX, offsetY);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 191 */       for (Array.ArrayIterator<XmlReader.Element> arrayIterator = tileElements.iterator(); arrayIterator.hasNext(); ) { XmlReader.Element tileElement = arrayIterator.next();
/* 192 */         XmlReader.Element imageElement = tileElement.getChildByName("image");
/* 193 */         if (imageElement != null) {
/* 194 */           imageSource = imageElement.getAttribute("source");
/*     */           
/* 196 */           if (source != null) {
/* 197 */             image = getRelativeFileHandle(getRelativeFileHandle(tmxFile, source), imageSource);
/*     */           } else {
/* 199 */             image = getRelativeFileHandle(tmxFile, imageSource);
/*     */           } 
/*     */         } 
/* 202 */         TextureRegion texture = imageResolver.getImage(image.path());
/* 203 */         int tileId = firstgid + tileElement.getIntAttribute("id");
/* 204 */         addStaticTiledMapTile(tileSet, texture, tileId, offsetX, offsetY); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\TmxMapLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */