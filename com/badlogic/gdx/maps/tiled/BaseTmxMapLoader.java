/*     */ package com.badlogic.gdx.maps.tiled;
/*     */ import com.badlogic.gdx.assets.AssetDescriptor;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.loaders.FileHandleResolver;
/*     */ import com.badlogic.gdx.assets.loaders.TextureLoader;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.maps.ImageResolver;
/*     */ import com.badlogic.gdx.maps.MapGroupLayer;
/*     */ import com.badlogic.gdx.maps.MapLayer;
/*     */ import com.badlogic.gdx.maps.MapLayers;
/*     */ import com.badlogic.gdx.maps.MapObject;
/*     */ import com.badlogic.gdx.maps.MapObjects;
/*     */ import com.badlogic.gdx.maps.MapProperties;
/*     */ import com.badlogic.gdx.maps.objects.EllipseMapObject;
/*     */ import com.badlogic.gdx.maps.objects.PolylineMapObject;
/*     */ import com.badlogic.gdx.maps.objects.RectangleMapObject;
/*     */ import com.badlogic.gdx.maps.tiled.objects.TiledMapTileMapObject;
/*     */ import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
/*     */ import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
/*     */ import com.badlogic.gdx.math.Polygon;
/*     */ import com.badlogic.gdx.math.Polyline;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.IntArray;
/*     */ import com.badlogic.gdx.utils.XmlReader;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.StringTokenizer;
/*     */ 
/*     */ public abstract class BaseTmxMapLoader<P extends BaseTmxMapLoader.Parameters> extends AsynchronousAssetLoader<TiledMap, P> {
/*     */   protected static final int FLAG_FLIP_HORIZONTALLY = -2147483648;
/*     */   protected static final int FLAG_FLIP_VERTICALLY = 1073741824;
/*     */   protected static final int FLAG_FLIP_DIAGONALLY = 536870912;
/*     */   protected static final int MASK_CLEAR = -536870912;
/*     */   
/*     */   public static class Parameters extends AssetLoaderParameters<TiledMap> {
/*  41 */     public Texture.TextureFilter textureMinFilter = Texture.TextureFilter.Nearest;
/*     */     public boolean generateMipMaps = false;
/*  43 */     public Texture.TextureFilter textureMagFilter = Texture.TextureFilter.Nearest;
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean convertObjectToTileSpace = false;
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean flipY = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  56 */   protected XmlReader xml = new XmlReader();
/*     */   
/*     */   protected XmlReader.Element root;
/*     */   
/*     */   protected boolean convertObjectToTileSpace;
/*     */   protected boolean flipY = true;
/*     */   protected int mapTileWidth;
/*     */   protected int mapTileHeight;
/*     */   protected int mapWidthInPixels;
/*     */   protected int mapHeightInPixels;
/*     */   protected TiledMap map;
/*     */   
/*     */   public BaseTmxMapLoader(FileHandleResolver resolver) {
/*  69 */     super(resolver);
/*     */   }
/*     */ 
/*     */   
/*     */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle tmxFile, P parameter) {
/*  74 */     this.root = this.xml.parse(tmxFile);
/*     */     
/*  76 */     TextureLoader.TextureParameter textureParameter = new TextureLoader.TextureParameter();
/*  77 */     if (parameter != null) {
/*  78 */       textureParameter.genMipMaps = ((Parameters)parameter).generateMipMaps;
/*  79 */       textureParameter.minFilter = ((Parameters)parameter).textureMinFilter;
/*  80 */       textureParameter.magFilter = ((Parameters)parameter).textureMagFilter;
/*     */     } 
/*     */     
/*  83 */     return getDependencyAssetDescriptors(tmxFile, textureParameter);
/*     */   }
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
/*     */   protected TiledMap loadTiledMap(FileHandle tmxFile, P parameter, ImageResolver imageResolver) {
/*  97 */     this.map = new TiledMap();
/*     */     
/*  99 */     if (parameter != null) {
/* 100 */       this.convertObjectToTileSpace = ((Parameters)parameter).convertObjectToTileSpace;
/* 101 */       this.flipY = ((Parameters)parameter).flipY;
/*     */     } else {
/* 103 */       this.convertObjectToTileSpace = false;
/* 104 */       this.flipY = true;
/*     */     } 
/*     */     
/* 107 */     String mapOrientation = this.root.getAttribute("orientation", null);
/* 108 */     int mapWidth = this.root.getIntAttribute("width", 0);
/* 109 */     int mapHeight = this.root.getIntAttribute("height", 0);
/* 110 */     int tileWidth = this.root.getIntAttribute("tilewidth", 0);
/* 111 */     int tileHeight = this.root.getIntAttribute("tileheight", 0);
/* 112 */     int hexSideLength = this.root.getIntAttribute("hexsidelength", 0);
/* 113 */     String staggerAxis = this.root.getAttribute("staggeraxis", null);
/* 114 */     String staggerIndex = this.root.getAttribute("staggerindex", null);
/* 115 */     String mapBackgroundColor = this.root.getAttribute("backgroundcolor", null);
/*     */     
/* 117 */     MapProperties mapProperties = this.map.getProperties();
/* 118 */     if (mapOrientation != null) {
/* 119 */       mapProperties.put("orientation", mapOrientation);
/*     */     }
/* 121 */     mapProperties.put("width", Integer.valueOf(mapWidth));
/* 122 */     mapProperties.put("height", Integer.valueOf(mapHeight));
/* 123 */     mapProperties.put("tilewidth", Integer.valueOf(tileWidth));
/* 124 */     mapProperties.put("tileheight", Integer.valueOf(tileHeight));
/* 125 */     mapProperties.put("hexsidelength", Integer.valueOf(hexSideLength));
/* 126 */     if (staggerAxis != null) {
/* 127 */       mapProperties.put("staggeraxis", staggerAxis);
/*     */     }
/* 129 */     if (staggerIndex != null) {
/* 130 */       mapProperties.put("staggerindex", staggerIndex);
/*     */     }
/* 132 */     if (mapBackgroundColor != null) {
/* 133 */       mapProperties.put("backgroundcolor", mapBackgroundColor);
/*     */     }
/* 135 */     this.mapTileWidth = tileWidth;
/* 136 */     this.mapTileHeight = tileHeight;
/* 137 */     this.mapWidthInPixels = mapWidth * tileWidth;
/* 138 */     this.mapHeightInPixels = mapHeight * tileHeight;
/*     */     
/* 140 */     if (mapOrientation != null && 
/* 141 */       "staggered".equals(mapOrientation) && 
/* 142 */       mapHeight > 1) {
/* 143 */       this.mapWidthInPixels += tileWidth / 2;
/* 144 */       this.mapHeightInPixels = this.mapHeightInPixels / 2 + tileHeight / 2;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 149 */     XmlReader.Element properties = this.root.getChildByName("properties");
/* 150 */     if (properties != null) {
/* 151 */       loadProperties(this.map.getProperties(), properties);
/*     */     }
/*     */     
/* 154 */     Array<XmlReader.Element> tilesets = this.root.getChildrenByName("tileset");
/* 155 */     for (Array.ArrayIterator<XmlReader.Element> arrayIterator = tilesets.iterator(); arrayIterator.hasNext(); ) { XmlReader.Element element = arrayIterator.next();
/* 156 */       loadTileSet(element, tmxFile, imageResolver);
/* 157 */       this.root.removeChild(element); }
/*     */ 
/*     */     
/* 160 */     for (int i = 0, j = this.root.getChildCount(); i < j; i++) {
/* 161 */       XmlReader.Element element = this.root.getChild(i);
/* 162 */       loadLayer(this.map, this.map.getLayers(), element, tmxFile, imageResolver);
/*     */     } 
/* 164 */     return this.map;
/*     */   }
/*     */   
/*     */   protected void loadLayer(TiledMap map, MapLayers parentLayers, XmlReader.Element element, FileHandle tmxFile, ImageResolver imageResolver) {
/* 168 */     String name = element.getName();
/* 169 */     if (name.equals("group")) {
/* 170 */       loadLayerGroup(map, parentLayers, element, tmxFile, imageResolver);
/* 171 */     } else if (name.equals("layer")) {
/* 172 */       loadTileLayer(map, parentLayers, element);
/* 173 */     } else if (name.equals("objectgroup")) {
/* 174 */       loadObjectGroup(map, parentLayers, element);
/* 175 */     } else if (name.equals("imagelayer")) {
/* 176 */       loadImageLayer(map, parentLayers, element, tmxFile, imageResolver);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void loadLayerGroup(TiledMap map, MapLayers parentLayers, XmlReader.Element element, FileHandle tmxFile, ImageResolver imageResolver) {
/* 181 */     if (element.getName().equals("group")) {
/* 182 */       MapGroupLayer groupLayer = new MapGroupLayer();
/* 183 */       loadBasicLayerInfo((MapLayer)groupLayer, element);
/*     */       
/* 185 */       XmlReader.Element properties = element.getChildByName("properties");
/* 186 */       if (properties != null) {
/* 187 */         loadProperties(groupLayer.getProperties(), properties);
/*     */       }
/*     */       
/* 190 */       for (int i = 0, j = element.getChildCount(); i < j; i++) {
/* 191 */         XmlReader.Element child = element.getChild(i);
/* 192 */         loadLayer(map, groupLayer.getLayers(), child, tmxFile, imageResolver);
/*     */       } 
/*     */       
/* 195 */       for (MapLayer layer : groupLayer.getLayers()) {
/* 196 */         layer.setParent((MapLayer)groupLayer);
/*     */       }
/*     */       
/* 199 */       parentLayers.add((MapLayer)groupLayer);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void loadTileLayer(TiledMap map, MapLayers parentLayers, XmlReader.Element element) {
/* 204 */     if (element.getName().equals("layer")) {
/* 205 */       int width = element.getIntAttribute("width", 0);
/* 206 */       int height = element.getIntAttribute("height", 0);
/* 207 */       int tileWidth = ((Integer)map.getProperties().get("tilewidth", Integer.class)).intValue();
/* 208 */       int tileHeight = ((Integer)map.getProperties().get("tileheight", Integer.class)).intValue();
/* 209 */       TiledMapTileLayer layer = new TiledMapTileLayer(width, height, tileWidth, tileHeight);
/*     */       
/* 211 */       loadBasicLayerInfo(layer, element);
/*     */       
/* 213 */       int[] ids = getTileIds(element, width, height);
/* 214 */       TiledMapTileSets tilesets = map.getTileSets();
/* 215 */       for (int y = 0; y < height; y++) {
/* 216 */         for (int x = 0; x < width; x++) {
/* 217 */           int id = ids[y * width + x];
/* 218 */           boolean flipHorizontally = ((id & Integer.MIN_VALUE) != 0);
/* 219 */           boolean flipVertically = ((id & 0x40000000) != 0);
/* 220 */           boolean flipDiagonally = ((id & 0x20000000) != 0);
/*     */           
/* 222 */           TiledMapTile tile = tilesets.getTile(id & 0x1FFFFFFF);
/* 223 */           if (tile != null) {
/* 224 */             TiledMapTileLayer.Cell cell = createTileLayerCell(flipHorizontally, flipVertically, flipDiagonally);
/* 225 */             cell.setTile(tile);
/* 226 */             layer.setCell(x, this.flipY ? (height - 1 - y) : y, cell);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 231 */       XmlReader.Element properties = element.getChildByName("properties");
/* 232 */       if (properties != null) {
/* 233 */         loadProperties(layer.getProperties(), properties);
/*     */       }
/* 235 */       parentLayers.add(layer);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void loadObjectGroup(TiledMap map, MapLayers parentLayers, XmlReader.Element element) {
/* 240 */     if (element.getName().equals("objectgroup")) {
/* 241 */       MapLayer layer = new MapLayer();
/* 242 */       loadBasicLayerInfo(layer, element);
/* 243 */       XmlReader.Element properties = element.getChildByName("properties");
/* 244 */       if (properties != null) {
/* 245 */         loadProperties(layer.getProperties(), properties);
/*     */       }
/*     */       
/* 248 */       for (Array.ArrayIterator<XmlReader.Element> arrayIterator = element.getChildrenByName("object").iterator(); arrayIterator.hasNext(); ) { XmlReader.Element objectElement = arrayIterator.next();
/* 249 */         loadObject(map, layer, objectElement); }
/*     */ 
/*     */       
/* 252 */       parentLayers.add(layer);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void loadImageLayer(TiledMap map, MapLayers parentLayers, XmlReader.Element element, FileHandle tmxFile, ImageResolver imageResolver) {
/* 257 */     if (element.getName().equals("imagelayer")) {
/* 258 */       float x = 0.0F;
/* 259 */       float y = 0.0F;
/* 260 */       if (element.hasAttribute("offsetx")) {
/* 261 */         x = Float.parseFloat(element.getAttribute("offsetx", "0"));
/*     */       } else {
/* 263 */         x = Float.parseFloat(element.getAttribute("x", "0"));
/*     */       } 
/* 265 */       if (element.hasAttribute("offsety")) {
/* 266 */         y = Float.parseFloat(element.getAttribute("offsety", "0"));
/*     */       } else {
/* 268 */         y = Float.parseFloat(element.getAttribute("y", "0"));
/*     */       } 
/* 270 */       if (this.flipY) y = this.mapHeightInPixels - y;
/*     */       
/* 272 */       TextureRegion texture = null;
/*     */       
/* 274 */       XmlReader.Element image = element.getChildByName("image");
/*     */       
/* 276 */       if (image != null) {
/* 277 */         String source = image.getAttribute("source");
/* 278 */         FileHandle handle = getRelativeFileHandle(tmxFile, source);
/* 279 */         texture = imageResolver.getImage(handle.path());
/* 280 */         y -= texture.getRegionHeight();
/*     */       } 
/*     */       
/* 283 */       TiledMapImageLayer layer = new TiledMapImageLayer(texture, x, y);
/*     */       
/* 285 */       loadBasicLayerInfo(layer, element);
/*     */       
/* 287 */       XmlReader.Element properties = element.getChildByName("properties");
/* 288 */       if (properties != null) {
/* 289 */         loadProperties(layer.getProperties(), properties);
/*     */       }
/*     */       
/* 292 */       parentLayers.add(layer);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void loadBasicLayerInfo(MapLayer layer, XmlReader.Element element) {
/* 297 */     String name = element.getAttribute("name", null);
/* 298 */     float opacity = Float.parseFloat(element.getAttribute("opacity", "1.0"));
/* 299 */     boolean visible = (element.getIntAttribute("visible", 1) == 1);
/* 300 */     float offsetX = element.getFloatAttribute("offsetx", 0.0F);
/* 301 */     float offsetY = element.getFloatAttribute("offsety", 0.0F);
/*     */     
/* 303 */     layer.setName(name);
/* 304 */     layer.setOpacity(opacity);
/* 305 */     layer.setVisible(visible);
/* 306 */     layer.setOffsetX(offsetX);
/* 307 */     layer.setOffsetY(offsetY);
/*     */   }
/*     */   
/*     */   protected void loadObject(TiledMap map, MapLayer layer, XmlReader.Element element) {
/* 311 */     loadObject(map, layer.getObjects(), element, this.mapHeightInPixels);
/*     */   }
/*     */   
/*     */   protected void loadObject(TiledMap map, TiledMapTile tile, XmlReader.Element element) {
/* 315 */     loadObject(map, tile.getObjects(), element, tile.getTextureRegion().getRegionHeight());
/*     */   }
/*     */   
/*     */   protected void loadObject(TiledMap map, MapObjects objects, XmlReader.Element element, float heightInPixels) {
/* 319 */     if (element.getName().equals("object")) {
/* 320 */       EllipseMapObject ellipseMapObject; RectangleMapObject rectangleMapObject; MapObject object = null;
/*     */       
/* 322 */       float scaleX = this.convertObjectToTileSpace ? (1.0F / this.mapTileWidth) : 1.0F;
/* 323 */       float scaleY = this.convertObjectToTileSpace ? (1.0F / this.mapTileHeight) : 1.0F;
/*     */       
/* 325 */       float x = element.getFloatAttribute("x", 0.0F) * scaleX;
/* 326 */       float y = (this.flipY ? (heightInPixels - element.getFloatAttribute("y", 0.0F)) : element.getFloatAttribute("y", 0.0F)) * scaleY;
/*     */       
/* 328 */       float width = element.getFloatAttribute("width", 0.0F) * scaleX;
/* 329 */       float height = element.getFloatAttribute("height", 0.0F) * scaleY;
/*     */       
/* 331 */       if (element.getChildCount() > 0) {
/* 332 */         XmlReader.Element child = null;
/* 333 */         if ((child = element.getChildByName("polygon")) != null) {
/* 334 */           String[] points = child.getAttribute("points").split(" ");
/* 335 */           float[] vertices = new float[points.length * 2];
/* 336 */           for (int i = 0; i < points.length; i++) {
/* 337 */             String[] point = points[i].split(",");
/* 338 */             vertices[i * 2] = Float.parseFloat(point[0]) * scaleX;
/* 339 */             vertices[i * 2 + 1] = Float.parseFloat(point[1]) * scaleY * (this.flipY ? -1 : true);
/*     */           } 
/* 341 */           Polygon polygon = new Polygon(vertices);
/* 342 */           polygon.setPosition(x, y);
/* 343 */           PolygonMapObject polygonMapObject = new PolygonMapObject(polygon);
/* 344 */         } else if ((child = element.getChildByName("polyline")) != null) {
/* 345 */           String[] points = child.getAttribute("points").split(" ");
/* 346 */           float[] vertices = new float[points.length * 2];
/* 347 */           for (int i = 0; i < points.length; i++) {
/* 348 */             String[] point = points[i].split(",");
/* 349 */             vertices[i * 2] = Float.parseFloat(point[0]) * scaleX;
/* 350 */             vertices[i * 2 + 1] = Float.parseFloat(point[1]) * scaleY * (this.flipY ? -1 : true);
/*     */           } 
/* 352 */           Polyline polyline = new Polyline(vertices);
/* 353 */           polyline.setPosition(x, y);
/* 354 */           PolylineMapObject polylineMapObject = new PolylineMapObject(polyline);
/* 355 */         } else if ((child = element.getChildByName("ellipse")) != null) {
/* 356 */           ellipseMapObject = new EllipseMapObject(x, this.flipY ? (y - height) : y, width, height);
/*     */         } 
/*     */       } 
/* 359 */       if (ellipseMapObject == null) {
/* 360 */         String gid = null;
/* 361 */         if ((gid = element.getAttribute("gid", null)) != null) {
/* 362 */           int i = (int)Long.parseLong(gid);
/* 363 */           boolean flipHorizontally = ((i & Integer.MIN_VALUE) != 0);
/* 364 */           boolean flipVertically = ((i & 0x40000000) != 0);
/*     */           
/* 366 */           TiledMapTile tile = map.getTileSets().getTile(i & 0x1FFFFFFF);
/* 367 */           TiledMapTileMapObject tiledMapTileMapObject = new TiledMapTileMapObject(tile, flipHorizontally, flipVertically);
/* 368 */           TextureRegion textureRegion = tiledMapTileMapObject.getTextureRegion();
/* 369 */           tiledMapTileMapObject.getProperties().put("gid", Integer.valueOf(i));
/* 370 */           tiledMapTileMapObject.setX(x);
/* 371 */           tiledMapTileMapObject.setY(this.flipY ? y : (y - height));
/* 372 */           float objectWidth = element.getFloatAttribute("width", textureRegion.getRegionWidth());
/* 373 */           float objectHeight = element.getFloatAttribute("height", textureRegion.getRegionHeight());
/* 374 */           tiledMapTileMapObject.setScaleX(scaleX * objectWidth / textureRegion.getRegionWidth());
/* 375 */           tiledMapTileMapObject.setScaleY(scaleY * objectHeight / textureRegion.getRegionHeight());
/* 376 */           tiledMapTileMapObject.setRotation(element.getFloatAttribute("rotation", 0.0F));
/* 377 */           TiledMapTileMapObject tiledMapTileMapObject1 = tiledMapTileMapObject;
/*     */         } else {
/* 379 */           rectangleMapObject = new RectangleMapObject(x, this.flipY ? (y - height) : y, width, height);
/*     */         } 
/*     */       } 
/* 382 */       rectangleMapObject.setName(element.getAttribute("name", null));
/* 383 */       String rotation = element.getAttribute("rotation", null);
/* 384 */       if (rotation != null) {
/* 385 */         rectangleMapObject.getProperties().put("rotation", Float.valueOf(Float.parseFloat(rotation)));
/*     */       }
/* 387 */       String type = element.getAttribute("type", null);
/* 388 */       if (type != null) {
/* 389 */         rectangleMapObject.getProperties().put("type", type);
/*     */       }
/* 391 */       int id = element.getIntAttribute("id", 0);
/* 392 */       if (id != 0) {
/* 393 */         rectangleMapObject.getProperties().put("id", Integer.valueOf(id));
/*     */       }
/* 395 */       rectangleMapObject.getProperties().put("x", Float.valueOf(x));
/*     */       
/* 397 */       if (rectangleMapObject instanceof TiledMapTileMapObject) {
/* 398 */         rectangleMapObject.getProperties().put("y", Float.valueOf(y));
/*     */       } else {
/* 400 */         rectangleMapObject.getProperties().put("y", Float.valueOf(this.flipY ? (y - height) : y));
/*     */       } 
/* 402 */       rectangleMapObject.getProperties().put("width", Float.valueOf(width));
/* 403 */       rectangleMapObject.getProperties().put("height", Float.valueOf(height));
/* 404 */       rectangleMapObject.setVisible((element.getIntAttribute("visible", 1) == 1));
/* 405 */       XmlReader.Element properties = element.getChildByName("properties");
/* 406 */       if (properties != null) {
/* 407 */         loadProperties(rectangleMapObject.getProperties(), properties);
/*     */       }
/* 409 */       objects.add((MapObject)rectangleMapObject);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void loadProperties(MapProperties properties, XmlReader.Element element) {
/* 414 */     if (element == null)
/* 415 */       return;  if (element.getName().equals("properties")) {
/* 416 */       for (Array.ArrayIterator<XmlReader.Element> arrayIterator = element.getChildrenByName("property").iterator(); arrayIterator.hasNext(); ) { XmlReader.Element property = arrayIterator.next();
/* 417 */         String name = property.getAttribute("name", null);
/* 418 */         String value = property.getAttribute("value", null);
/* 419 */         String type = property.getAttribute("type", null);
/* 420 */         if (value == null) {
/* 421 */           value = property.getText();
/*     */         }
/* 423 */         Object castValue = castProperty(name, value, type);
/* 424 */         properties.put(name, castValue); }
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   protected Object castProperty(String name, String value, String type) {
/* 430 */     if (type == null)
/* 431 */       return value; 
/* 432 */     if (type.equals("int"))
/* 433 */       return Integer.valueOf(value); 
/* 434 */     if (type.equals("float"))
/* 435 */       return Float.valueOf(value); 
/* 436 */     if (type.equals("bool"))
/* 437 */       return Boolean.valueOf(value); 
/* 438 */     if (type.equals("color")) {
/*     */       
/* 440 */       String opaqueColor = value.substring(3);
/* 441 */       String alpha = value.substring(1, 3);
/* 442 */       return Color.valueOf(opaqueColor + alpha);
/*     */     } 
/* 444 */     throw new GdxRuntimeException("Wrong type given for property " + name + ", given : " + type + ", supported : string, bool, int, float, color");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected TiledMapTileLayer.Cell createTileLayerCell(boolean flipHorizontally, boolean flipVertically, boolean flipDiagonally) {
/* 450 */     TiledMapTileLayer.Cell cell = new TiledMapTileLayer.Cell();
/* 451 */     if (flipDiagonally) {
/* 452 */       if (flipHorizontally && flipVertically) {
/* 453 */         cell.setFlipHorizontally(true);
/* 454 */         cell.setRotation(3);
/* 455 */       } else if (flipHorizontally) {
/* 456 */         cell.setRotation(3);
/* 457 */       } else if (flipVertically) {
/* 458 */         cell.setRotation(1);
/*     */       } else {
/* 460 */         cell.setFlipVertically(true);
/* 461 */         cell.setRotation(3);
/*     */       } 
/*     */     } else {
/* 464 */       cell.setFlipHorizontally(flipHorizontally);
/* 465 */       cell.setFlipVertically(flipVertically);
/*     */     } 
/* 467 */     return cell;
/*     */   }
/*     */   
/*     */   public static int[] getTileIds(XmlReader.Element element, int width, int height) {
/* 471 */     XmlReader.Element data = element.getChildByName("data");
/* 472 */     String encoding = data.getAttribute("encoding", null);
/* 473 */     if (encoding == null) {
/* 474 */       throw new GdxRuntimeException("Unsupported encoding (XML) for TMX Layer Data");
/*     */     }
/* 476 */     int[] ids = new int[width * height];
/* 477 */     if (encoding.equals("csv")) {
/* 478 */       String[] array = data.getText().split(",");
/* 479 */       for (int i = 0; i < array.length; i++) {
/* 480 */         ids[i] = (int)Long.parseLong(array[i].trim());
/*     */       }
/*     */     }
/* 483 */     else if (encoding.equals("base64")) {
/* 484 */       InputStream is = null;
/*     */       try {
/* 486 */         String compression = data.getAttribute("compression", null);
/* 487 */         byte[] bytes = Base64Coder.decode(data.getText());
/* 488 */         if (compression == null) {
/* 489 */           is = new ByteArrayInputStream(bytes);
/* 490 */         } else if (compression.equals("gzip")) {
/* 491 */           is = new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(bytes), bytes.length));
/* 492 */         } else if (compression.equals("zlib")) {
/* 493 */           is = new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(bytes)));
/*     */         } else {
/* 495 */           throw new GdxRuntimeException("Unrecognised compression (" + compression + ") for TMX Layer Data");
/*     */         } 
/* 497 */         byte[] temp = new byte[4];
/* 498 */         for (int y = 0; y < height; y++) {
/* 499 */           for (int x = 0; x < width; x++) {
/* 500 */             int read = is.read(temp);
/* 501 */             while (read < temp.length) {
/* 502 */               int curr = is.read(temp, read, temp.length - read);
/* 503 */               if (curr == -1)
/* 504 */                 break;  read += curr;
/*     */             } 
/* 506 */             if (read != temp.length)
/* 507 */               throw new GdxRuntimeException("Error Reading TMX Layer Data: Premature end of tile data"); 
/* 508 */             ids[y * width + x] = unsignedByteToInt(temp[0]) | unsignedByteToInt(temp[1]) << 8 | 
/* 509 */               unsignedByteToInt(temp[2]) << 16 | unsignedByteToInt(temp[3]) << 24;
/*     */           } 
/*     */         } 
/* 512 */       } catch (IOException e) {
/* 513 */         throw new GdxRuntimeException("Error Reading TMX Layer Data - IOException: " + e.getMessage());
/*     */       } finally {
/* 515 */         StreamUtils.closeQuietly(is);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 520 */       throw new GdxRuntimeException("Unrecognised encoding (" + encoding + ") for TMX Layer Data");
/*     */     } 
/*     */     
/* 523 */     return ids;
/*     */   }
/*     */   
/*     */   protected static int unsignedByteToInt(byte b) {
/* 527 */     return b & 0xFF;
/*     */   }
/*     */   
/*     */   protected static FileHandle getRelativeFileHandle(FileHandle file, String path) {
/* 531 */     StringTokenizer tokenizer = new StringTokenizer(path, "\\/");
/* 532 */     FileHandle result = file.parent();
/* 533 */     while (tokenizer.hasMoreElements()) {
/* 534 */       String token = tokenizer.nextToken();
/* 535 */       if (token.equals("..")) {
/* 536 */         result = result.parent(); continue;
/*     */       } 
/* 538 */       result = result.child(token);
/*     */     } 
/*     */     
/* 541 */     return result;
/*     */   }
/*     */   
/*     */   protected void loadTileSet(XmlReader.Element element, FileHandle tmxFile, ImageResolver imageResolver) {
/* 545 */     if (element.getName().equals("tileset")) {
/* 546 */       int firstgid = element.getIntAttribute("firstgid", 1);
/* 547 */       String imageSource = "";
/* 548 */       int imageWidth = 0;
/* 549 */       int imageHeight = 0;
/* 550 */       FileHandle image = null;
/*     */       
/* 552 */       String source = element.getAttribute("source", null);
/* 553 */       if (source != null) {
/* 554 */         FileHandle tsx = getRelativeFileHandle(tmxFile, source);
/*     */         try {
/* 556 */           element = this.xml.parse(tsx);
/* 557 */           XmlReader.Element imageElement = element.getChildByName("image");
/* 558 */           if (imageElement != null) {
/* 559 */             imageSource = imageElement.getAttribute("source");
/* 560 */             imageWidth = imageElement.getIntAttribute("width", 0);
/* 561 */             imageHeight = imageElement.getIntAttribute("height", 0);
/* 562 */             image = getRelativeFileHandle(tsx, imageSource);
/*     */           } 
/* 564 */         } catch (SerializationException e) {
/* 565 */           throw new GdxRuntimeException("Error parsing external tileset.");
/*     */         } 
/*     */       } else {
/* 568 */         XmlReader.Element imageElement = element.getChildByName("image");
/* 569 */         if (imageElement != null) {
/* 570 */           imageSource = imageElement.getAttribute("source");
/* 571 */           imageWidth = imageElement.getIntAttribute("width", 0);
/* 572 */           imageHeight = imageElement.getIntAttribute("height", 0);
/* 573 */           image = getRelativeFileHandle(tmxFile, imageSource);
/*     */         } 
/*     */       } 
/* 576 */       String name = element.get("name", null);
/* 577 */       int tilewidth = element.getIntAttribute("tilewidth", 0);
/* 578 */       int tileheight = element.getIntAttribute("tileheight", 0);
/* 579 */       int spacing = element.getIntAttribute("spacing", 0);
/* 580 */       int margin = element.getIntAttribute("margin", 0);
/*     */       
/* 582 */       XmlReader.Element offset = element.getChildByName("tileoffset");
/* 583 */       int offsetX = 0;
/* 584 */       int offsetY = 0;
/* 585 */       if (offset != null) {
/* 586 */         offsetX = offset.getIntAttribute("x", 0);
/* 587 */         offsetY = offset.getIntAttribute("y", 0);
/*     */       } 
/* 589 */       TiledMapTileSet tileSet = new TiledMapTileSet();
/*     */ 
/*     */       
/* 592 */       tileSet.setName(name);
/* 593 */       MapProperties tileSetProperties = tileSet.getProperties();
/* 594 */       XmlReader.Element properties = element.getChildByName("properties");
/* 595 */       if (properties != null) {
/* 596 */         loadProperties(tileSetProperties, properties);
/*     */       }
/* 598 */       tileSetProperties.put("firstgid", Integer.valueOf(firstgid));
/*     */ 
/*     */       
/* 601 */       Array<XmlReader.Element> tileElements = element.getChildrenByName("tile");
/*     */       
/* 603 */       addStaticTiles(tmxFile, imageResolver, tileSet, element, tileElements, name, firstgid, tilewidth, tileheight, spacing, margin, source, offsetX, offsetY, imageSource, imageWidth, imageHeight, image);
/*     */ 
/*     */       
/* 606 */       Array<AnimatedTiledMapTile> animatedTiles = new Array();
/*     */       Array.ArrayIterator<XmlReader.Element> arrayIterator;
/* 608 */       for (arrayIterator = tileElements.iterator(); arrayIterator.hasNext(); ) { XmlReader.Element tileElement = arrayIterator.next();
/* 609 */         int localtid = tileElement.getIntAttribute("id", 0);
/* 610 */         TiledMapTile tile = tileSet.getTile(firstgid + localtid);
/* 611 */         if (tile != null) {
/* 612 */           AnimatedTiledMapTile animatedTiledMapTile1, animatedTile = createAnimatedTile(tileSet, tile, tileElement, firstgid);
/* 613 */           if (animatedTile != null) {
/* 614 */             animatedTiles.add(animatedTile);
/* 615 */             animatedTiledMapTile1 = animatedTile;
/*     */           } 
/* 617 */           addTileProperties((TiledMapTile)animatedTiledMapTile1, tileElement);
/* 618 */           addTileObjectGroup((TiledMapTile)animatedTiledMapTile1, tileElement);
/*     */         }  }
/*     */ 
/*     */ 
/*     */       
/* 623 */       for (arrayIterator = animatedTiles.iterator(); arrayIterator.hasNext(); ) { AnimatedTiledMapTile animatedTile = (AnimatedTiledMapTile)arrayIterator.next();
/* 624 */         tileSet.putTile(animatedTile.getId(), (TiledMapTile)animatedTile); }
/*     */ 
/*     */       
/* 627 */       this.map.getTileSets().addTileSet(tileSet);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void addTileProperties(TiledMapTile tile, XmlReader.Element tileElement) {
/* 636 */     String terrain = tileElement.getAttribute("terrain", null);
/* 637 */     if (terrain != null) {
/* 638 */       tile.getProperties().put("terrain", terrain);
/*     */     }
/* 640 */     String probability = tileElement.getAttribute("probability", null);
/* 641 */     if (probability != null) {
/* 642 */       tile.getProperties().put("probability", probability);
/*     */     }
/* 644 */     XmlReader.Element properties = tileElement.getChildByName("properties");
/* 645 */     if (properties != null) {
/* 646 */       loadProperties(tile.getProperties(), properties);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void addTileObjectGroup(TiledMapTile tile, XmlReader.Element tileElement) {
/* 651 */     XmlReader.Element objectgroupElement = tileElement.getChildByName("objectgroup");
/* 652 */     if (objectgroupElement != null) {
/* 653 */       for (Array.ArrayIterator<XmlReader.Element> arrayIterator = objectgroupElement.getChildrenByName("object").iterator(); arrayIterator.hasNext(); ) { XmlReader.Element objectElement = arrayIterator.next();
/* 654 */         loadObject(this.map, tile, objectElement); }
/*     */     
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected AnimatedTiledMapTile createAnimatedTile(TiledMapTileSet tileSet, TiledMapTile tile, XmlReader.Element tileElement, int firstgid) {
/* 661 */     XmlReader.Element animationElement = tileElement.getChildByName("animation");
/* 662 */     if (animationElement != null) {
/* 663 */       Array<StaticTiledMapTile> staticTiles = new Array();
/* 664 */       IntArray intervals = new IntArray();
/* 665 */       for (Array.ArrayIterator<XmlReader.Element> arrayIterator = animationElement.getChildrenByName("frame").iterator(); arrayIterator.hasNext(); ) { XmlReader.Element frameElement = arrayIterator.next();
/* 666 */         staticTiles.add(tileSet.getTile(firstgid + frameElement.getIntAttribute("tileid")));
/* 667 */         intervals.add(frameElement.getIntAttribute("duration")); }
/*     */ 
/*     */       
/* 670 */       AnimatedTiledMapTile animatedTile = new AnimatedTiledMapTile(intervals, staticTiles);
/* 671 */       animatedTile.setId(tile.getId());
/* 672 */       return animatedTile;
/*     */     } 
/* 674 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addStaticTiledMapTile(TiledMapTileSet tileSet, TextureRegion textureRegion, int tileId, float offsetX, float offsetY) {
/* 679 */     StaticTiledMapTile staticTiledMapTile = new StaticTiledMapTile(textureRegion);
/* 680 */     staticTiledMapTile.setId(tileId);
/* 681 */     staticTiledMapTile.setOffsetX(offsetX);
/* 682 */     staticTiledMapTile.setOffsetY(this.flipY ? -offsetY : offsetY);
/* 683 */     tileSet.putTile(tileId, (TiledMapTile)staticTiledMapTile);
/*     */   }
/*     */   
/*     */   protected abstract Array<AssetDescriptor> getDependencyAssetDescriptors(FileHandle paramFileHandle, TextureLoader.TextureParameter paramTextureParameter);
/*     */   
/*     */   protected abstract void addStaticTiles(FileHandle paramFileHandle1, ImageResolver paramImageResolver, TiledMapTileSet paramTiledMapTileSet, XmlReader.Element paramElement, Array<XmlReader.Element> paramArray, String paramString1, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, String paramString2, int paramInt6, int paramInt7, String paramString3, int paramInt8, int paramInt9, FileHandle paramFileHandle2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\BaseTmxMapLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */