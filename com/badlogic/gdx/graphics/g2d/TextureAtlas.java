/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import com.badlogic.gdx.utils.ObjectSet;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.util.Comparator;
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
/*     */ 
/*     */ public class TextureAtlas
/*     */   implements Disposable
/*     */ {
/*  46 */   private final ObjectSet<Texture> textures = new ObjectSet(4);
/*  47 */   private final Array<AtlasRegion> regions = new Array();
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureAtlas() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureAtlas(String internalPackFile) {
/*  56 */     this(Gdx.files.internal(internalPackFile));
/*     */   }
/*     */ 
/*     */   
/*     */   public TextureAtlas(FileHandle packFile) {
/*  61 */     this(packFile, packFile.parent());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureAtlas(FileHandle packFile, boolean flip) {
/*  67 */     this(packFile, packFile.parent(), flip);
/*     */   }
/*     */   
/*     */   public TextureAtlas(FileHandle packFile, FileHandle imagesDir) {
/*  71 */     this(packFile, imagesDir, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public TextureAtlas(FileHandle packFile, FileHandle imagesDir, boolean flip) {
/*  76 */     this(new TextureAtlasData(packFile, imagesDir, flip));
/*     */   }
/*     */   
/*     */   public TextureAtlas(TextureAtlasData data) {
/*  80 */     load(data);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(TextureAtlasData data) {
/*  85 */     this.textures.ensureCapacity(data.pages.size); Array.ArrayIterator<TextureAtlasData.Page> arrayIterator;
/*  86 */     for (arrayIterator = data.pages.iterator(); arrayIterator.hasNext(); ) { TextureAtlasData.Page page = arrayIterator.next();
/*  87 */       if (page.texture == null) page.texture = new Texture(page.textureFile, page.format, page.useMipMaps); 
/*  88 */       page.texture.setFilter(page.minFilter, page.magFilter);
/*  89 */       page.texture.setWrap(page.uWrap, page.vWrap);
/*  90 */       this.textures.add(page.texture); }
/*     */ 
/*     */     
/*  93 */     this.regions.ensureCapacity(data.regions.size);
/*  94 */     for (arrayIterator = data.regions.iterator(); arrayIterator.hasNext(); ) { TextureAtlasData.Region region = (TextureAtlasData.Region)arrayIterator.next();
/*  95 */       AtlasRegion atlasRegion = new AtlasRegion(region.page.texture, region.left, region.top, region.rotate ? region.height : region.width, region.rotate ? region.width : region.height);
/*     */ 
/*     */       
/*  98 */       atlasRegion.index = region.index;
/*  99 */       atlasRegion.name = region.name;
/* 100 */       atlasRegion.offsetX = region.offsetX;
/* 101 */       atlasRegion.offsetY = region.offsetY;
/* 102 */       atlasRegion.originalHeight = region.originalHeight;
/* 103 */       atlasRegion.originalWidth = region.originalWidth;
/* 104 */       atlasRegion.rotate = region.rotate;
/* 105 */       atlasRegion.degrees = region.degrees;
/* 106 */       atlasRegion.names = region.names;
/* 107 */       atlasRegion.values = region.values;
/* 108 */       if (region.flip) atlasRegion.flip(false, true); 
/* 109 */       this.regions.add(atlasRegion); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public AtlasRegion addRegion(String name, Texture texture, int x, int y, int width, int height) {
/* 115 */     this.textures.add(texture);
/* 116 */     AtlasRegion region = new AtlasRegion(texture, x, y, width, height);
/* 117 */     region.name = name;
/* 118 */     this.regions.add(region);
/* 119 */     return region;
/*     */   }
/*     */ 
/*     */   
/*     */   public AtlasRegion addRegion(String name, TextureRegion textureRegion) {
/* 124 */     this.textures.add(textureRegion.texture);
/* 125 */     AtlasRegion region = new AtlasRegion(textureRegion);
/* 126 */     region.name = name;
/* 127 */     this.regions.add(region);
/* 128 */     return region;
/*     */   }
/*     */ 
/*     */   
/*     */   public Array<AtlasRegion> getRegions() {
/* 133 */     return this.regions;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public AtlasRegion findRegion(String name) {
/* 139 */     for (int i = 0, n = this.regions.size; i < n; i++) {
/* 140 */       if (((AtlasRegion)this.regions.get(i)).name.equals(name)) return (AtlasRegion)this.regions.get(i); 
/* 141 */     }  return null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public AtlasRegion findRegion(String name, int index) {
/* 147 */     for (int i = 0, n = this.regions.size; i < n; ) {
/* 148 */       AtlasRegion region = (AtlasRegion)this.regions.get(i);
/* 149 */       if (!region.name.equals(name) || 
/* 150 */         region.index != index) { i++; continue; }
/* 151 */        return region;
/*     */     } 
/* 153 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<AtlasRegion> findRegions(String name) {
/* 160 */     Array<AtlasRegion> matched = new Array(AtlasRegion.class);
/* 161 */     for (int i = 0, n = this.regions.size; i < n; i++) {
/* 162 */       AtlasRegion region = (AtlasRegion)this.regions.get(i);
/* 163 */       if (region.name.equals(name)) matched.add(new AtlasRegion(region)); 
/*     */     } 
/* 165 */     return matched;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<Sprite> createSprites() {
/* 172 */     Array<Sprite> sprites = new Array(true, this.regions.size, Sprite.class);
/* 173 */     for (int i = 0, n = this.regions.size; i < n; i++)
/* 174 */       sprites.add(newSprite((AtlasRegion)this.regions.get(i))); 
/* 175 */     return sprites;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public Sprite createSprite(String name) {
/* 183 */     for (int i = 0, n = this.regions.size; i < n; i++) {
/* 184 */       if (((AtlasRegion)this.regions.get(i)).name.equals(name)) return newSprite((AtlasRegion)this.regions.get(i)); 
/* 185 */     }  return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public Sprite createSprite(String name, int index) {
/* 192 */     for (int i = 0, n = this.regions.size; i < n; ) {
/* 193 */       AtlasRegion region = (AtlasRegion)this.regions.get(i);
/* 194 */       if (region.index != index || 
/* 195 */         !region.name.equals(name)) { i++; continue; }
/* 196 */        return newSprite((AtlasRegion)this.regions.get(i));
/*     */     } 
/* 198 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<Sprite> createSprites(String name) {
/* 206 */     Array<Sprite> matched = new Array(Sprite.class);
/* 207 */     for (int i = 0, n = this.regions.size; i < n; i++) {
/* 208 */       AtlasRegion region = (AtlasRegion)this.regions.get(i);
/* 209 */       if (region.name.equals(name)) matched.add(newSprite(region)); 
/*     */     } 
/* 211 */     return matched;
/*     */   }
/*     */   
/*     */   private Sprite newSprite(AtlasRegion region) {
/* 215 */     if (region.packedWidth == region.originalWidth && region.packedHeight == region.originalHeight) {
/* 216 */       if (region.rotate) {
/* 217 */         Sprite sprite = new Sprite(region);
/* 218 */         sprite.setBounds(0.0F, 0.0F, region.getRegionHeight(), region.getRegionWidth());
/* 219 */         sprite.rotate90(true);
/* 220 */         return sprite;
/*     */       } 
/* 222 */       return new Sprite(region);
/*     */     } 
/* 224 */     return new AtlasSprite(region);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public NinePatch createPatch(String name) {
/* 231 */     for (int i = 0, n = this.regions.size; i < n; i++) {
/* 232 */       AtlasRegion region = (AtlasRegion)this.regions.get(i);
/* 233 */       if (region.name.equals(name)) {
/* 234 */         int[] splits = region.findValue("split");
/* 235 */         if (splits == null) throw new IllegalArgumentException("Region does not have ninepatch splits: " + name); 
/* 236 */         NinePatch patch = new NinePatch(region, splits[0], splits[1], splits[2], splits[3]);
/* 237 */         int[] pads = region.findValue("pad");
/* 238 */         if (pads != null) patch.setPadding(pads[0], pads[1], pads[2], pads[3]); 
/* 239 */         return patch;
/*     */       } 
/*     */     } 
/* 242 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public ObjectSet<Texture> getTextures() {
/* 247 */     return this.textures;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 253 */     for (ObjectSet.ObjectSetIterator<Texture> objectSetIterator = this.textures.iterator(); objectSetIterator.hasNext(); ) { Texture texture = objectSetIterator.next();
/* 254 */       texture.dispose(); }
/* 255 */      this.textures.clear(0);
/*     */   }
/*     */   
/*     */   public static class TextureAtlasData {
/* 259 */     final Array<Page> pages = new Array();
/* 260 */     final Array<Region> regions = new Array();
/*     */ 
/*     */     
/*     */     public TextureAtlasData() {}
/*     */     
/*     */     public TextureAtlasData(FileHandle packFile, FileHandle imagesDir, boolean flip) {
/* 266 */       load(packFile, imagesDir, flip);
/*     */     }
/*     */     
/*     */     public void load(FileHandle packFile, FileHandle imagesDir, boolean flip) {
/* 270 */       final String[] entry = new String[5];
/*     */       
/* 272 */       ObjectMap<String, Field<Page>> pageFields = new ObjectMap(15, 0.99F);
/* 273 */       pageFields.put("size", new Field<Page>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Page page) {
/* 275 */               page.width = Integer.parseInt(entry[1]);
/* 276 */               page.height = Integer.parseInt(entry[2]);
/*     */             }
/*     */           });
/* 279 */       pageFields.put("format", new Field<Page>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Page page) {
/* 281 */               page.format = Pixmap.Format.valueOf(entry[1]);
/*     */             }
/*     */           });
/* 284 */       pageFields.put("filter", new Field<Page>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Page page) {
/* 286 */               page.minFilter = Texture.TextureFilter.valueOf(entry[1]);
/* 287 */               page.magFilter = Texture.TextureFilter.valueOf(entry[2]);
/* 288 */               page.useMipMaps = page.minFilter.isMipMap();
/*     */             }
/*     */           });
/* 291 */       pageFields.put("repeat", new Field<Page>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Page page) {
/* 293 */               if (entry[1].indexOf('x') != -1) page.uWrap = Texture.TextureWrap.Repeat; 
/* 294 */               if (entry[1].indexOf('y') != -1) page.vWrap = Texture.TextureWrap.Repeat; 
/*     */             }
/*     */           });
/* 297 */       pageFields.put("pma", new Field<Page>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Page page) {
/* 299 */               page.pma = entry[1].equals("true");
/*     */             }
/*     */           });
/*     */       
/* 303 */       final boolean[] hasIndexes = { false };
/* 304 */       ObjectMap<String, Field<Region>> regionFields = new ObjectMap(127, 0.99F);
/* 305 */       regionFields.put("xy", new Field<Region>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Region region) {
/* 307 */               region.left = Integer.parseInt(entry[1]);
/* 308 */               region.top = Integer.parseInt(entry[2]);
/*     */             }
/*     */           });
/* 311 */       regionFields.put("size", new Field<Region>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Region region) {
/* 313 */               region.width = Integer.parseInt(entry[1]);
/* 314 */               region.height = Integer.parseInt(entry[2]);
/*     */             }
/*     */           });
/* 317 */       regionFields.put("bounds", new Field<Region>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Region region) {
/* 319 */               region.left = Integer.parseInt(entry[1]);
/* 320 */               region.top = Integer.parseInt(entry[2]);
/* 321 */               region.width = Integer.parseInt(entry[3]);
/* 322 */               region.height = Integer.parseInt(entry[4]);
/*     */             }
/*     */           });
/* 325 */       regionFields.put("offset", new Field<Region>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Region region) {
/* 327 */               region.offsetX = Integer.parseInt(entry[1]);
/* 328 */               region.offsetY = Integer.parseInt(entry[2]);
/*     */             }
/*     */           });
/* 331 */       regionFields.put("orig", new Field<Region>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Region region) {
/* 333 */               region.originalWidth = Integer.parseInt(entry[1]);
/* 334 */               region.originalHeight = Integer.parseInt(entry[2]);
/*     */             }
/*     */           });
/* 337 */       regionFields.put("offsets", new Field<Region>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Region region) {
/* 339 */               region.offsetX = Integer.parseInt(entry[1]);
/* 340 */               region.offsetY = Integer.parseInt(entry[2]);
/* 341 */               region.originalWidth = Integer.parseInt(entry[3]);
/* 342 */               region.originalHeight = Integer.parseInt(entry[4]);
/*     */             }
/*     */           });
/* 345 */       regionFields.put("rotate", new Field<Region>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Region region) {
/* 347 */               String value = entry[1];
/* 348 */               if (value.equals("true")) {
/* 349 */                 region.degrees = 90;
/* 350 */               } else if (!value.equals("false")) {
/* 351 */                 region.degrees = Integer.parseInt(value);
/* 352 */               }  region.rotate = (region.degrees == 90);
/*     */             }
/*     */           });
/* 355 */       regionFields.put("index", new Field<Region>() {
/*     */             public void parse(TextureAtlas.TextureAtlasData.Region region) {
/* 357 */               region.index = Integer.parseInt(entry[1]);
/* 358 */               if (region.index != -1) hasIndexes[0] = true;
/*     */             
/*     */             }
/*     */           });
/* 362 */       BufferedReader reader = new BufferedReader(new InputStreamReader(packFile.read()), 1024);
/*     */       try {
/* 364 */         String line = reader.readLine();
/*     */         
/* 366 */         while (line != null && line.trim().length() == 0) {
/* 367 */           line = reader.readLine();
/*     */         }
/*     */         
/* 370 */         while (line != null && line.trim().length() != 0 && 
/* 371 */           readEntry(entry, line) != 0) {
/* 372 */           line = reader.readLine();
/*     */         }
/*     */         
/* 375 */         Page page = null;
/* 376 */         Array<Object> names = null, values = null;
/*     */         
/* 378 */         while (line != null) {
/* 379 */           if (line.trim().length() == 0) {
/* 380 */             page = null;
/* 381 */             line = reader.readLine(); continue;
/* 382 */           }  if (page == null) {
/* 383 */             page = new Page();
/* 384 */             page.textureFile = imagesDir.child(line);
/*     */             
/* 386 */             while (readEntry(entry, line = reader.readLine()) != 0) {
/* 387 */               Field<Page> field = (Field)pageFields.get(entry[0]);
/* 388 */               if (field != null) field.parse(page); 
/*     */             } 
/* 390 */             this.pages.add(page); continue;
/*     */           } 
/* 392 */           Region region = new Region();
/* 393 */           region.page = page;
/* 394 */           region.name = line.trim();
/* 395 */           if (flip) region.flip = true; 
/*     */           while (true) {
/* 397 */             int count = readEntry(entry, line = reader.readLine());
/* 398 */             if (count == 0)
/* 399 */               break;  Field<Region> field = (Field)regionFields.get(entry[0]);
/* 400 */             if (field != null) {
/* 401 */               field.parse(region); continue;
/*     */             } 
/* 403 */             if (names == null) {
/* 404 */               names = new Array(8);
/* 405 */               values = new Array(8);
/*     */             } 
/* 407 */             names.add(entry[0]);
/* 408 */             int[] entryValues = new int[count];
/* 409 */             for (int i = 0; i < count; i++) {
/*     */               try {
/* 411 */                 entryValues[i] = Integer.parseInt(entry[i + 1]);
/* 412 */               } catch (NumberFormatException numberFormatException) {}
/*     */             } 
/*     */             
/* 415 */             values.add(entryValues);
/*     */           } 
/*     */           
/* 418 */           if (region.originalWidth == 0 && region.originalHeight == 0) {
/* 419 */             region.originalWidth = region.width;
/* 420 */             region.originalHeight = region.height;
/*     */           } 
/* 422 */           if (names != null && names.size > 0) {
/* 423 */             region.names = (String[])names.toArray(String.class);
/* 424 */             region.values = (int[][])values.toArray(int[].class);
/* 425 */             names.clear();
/* 426 */             values.clear();
/*     */           } 
/* 428 */           this.regions.add(region);
/*     */         }
/*     */       
/* 431 */       } catch (Exception ex) {
/* 432 */         throw new GdxRuntimeException("Error reading texture atlas file: " + packFile, ex);
/*     */       } finally {
/* 434 */         StreamUtils.closeQuietly(reader);
/*     */       } 
/*     */       
/* 437 */       if (hasIndexes[0]) {
/* 438 */         this.regions.sort(new Comparator<Region>() {
/*     */               public int compare(TextureAtlas.TextureAtlasData.Region region1, TextureAtlas.TextureAtlasData.Region region2) {
/* 440 */                 int i1 = region1.index;
/* 441 */                 if (i1 == -1) i1 = Integer.MAX_VALUE; 
/* 442 */                 int i2 = region2.index;
/* 443 */                 if (i2 == -1) i2 = Integer.MAX_VALUE; 
/* 444 */                 return i1 - i2;
/*     */               }
/*     */             });
/*     */       }
/*     */     }
/*     */     
/*     */     public Array<Page> getPages() {
/* 451 */       return this.pages;
/*     */     }
/*     */     
/*     */     public Array<Region> getRegions() {
/* 455 */       return this.regions;
/*     */     }
/*     */     
/*     */     private static int readEntry(String[] entry, @Null String line) throws IOException {
/* 459 */       if (line == null) return 0; 
/* 460 */       line = line.trim();
/* 461 */       if (line.length() == 0) return 0; 
/* 462 */       int colon = line.indexOf(':');
/* 463 */       if (colon == -1) return 0; 
/* 464 */       entry[0] = line.substring(0, colon).trim();
/* 465 */       for (int i = 1, lastMatch = colon + 1;; i++) {
/* 466 */         int comma = line.indexOf(',', lastMatch);
/* 467 */         if (comma == -1) {
/* 468 */           entry[i] = line.substring(lastMatch).trim();
/* 469 */           return i;
/*     */         } 
/* 471 */         entry[i] = line.substring(lastMatch, comma).trim();
/* 472 */         lastMatch = comma + 1;
/* 473 */         if (i == 4) return 4; 
/*     */       } 
/*     */     }
/*     */     
/*     */     private static interface Field<T> {
/*     */       void parse(T param2T);
/*     */     }
/*     */     
/*     */     public static class Page { @Null
/*     */       public FileHandle textureFile;
/*     */       @Null
/*     */       public Texture texture;
/*     */       public float width;
/*     */       public float height;
/*     */       public boolean useMipMaps;
/* 488 */       public Pixmap.Format format = Pixmap.Format.RGBA8888;
/* 489 */       public Texture.TextureFilter minFilter = Texture.TextureFilter.Nearest; public Texture.TextureFilter magFilter = Texture.TextureFilter.Nearest;
/* 490 */       public Texture.TextureWrap uWrap = Texture.TextureWrap.ClampToEdge; public Texture.TextureWrap vWrap = Texture.TextureWrap.ClampToEdge; public boolean pma; }
/*     */     public static class Region { public TextureAtlas.TextureAtlasData.Page page; public String name;
/*     */       public int left;
/*     */       public int top;
/*     */       public int width;
/*     */       public int height;
/*     */       public float offsetX;
/*     */       public float offsetY;
/*     */       public int originalWidth;
/*     */       public int originalHeight;
/*     */       public int degrees;
/*     */       public boolean rotate;
/* 502 */       public int index = -1; @Null
/*     */       public String[] names; @Null
/*     */       public int[][] values;
/*     */       public boolean flip;
/*     */       
/*     */       @Null
/* 508 */       public int[] findValue(String name) { if (this.names != null)
/* 509 */           for (int i = 0, n = this.names.length; i < n; i++) {
/* 510 */             if (name.equals(this.names[i])) return this.values[i]; 
/*     */           }  
/* 512 */         return null; } } } public static class Page { @Null public FileHandle textureFile; @Null public Texture texture; public float width; public float height; public boolean useMipMaps; public Pixmap.Format format; public Texture.TextureFilter minFilter; public Texture.TextureFilter magFilter; public Texture.TextureWrap uWrap; public Texture.TextureWrap vWrap; public boolean pma; public Page() { this.format = Pixmap.Format.RGBA8888; this.minFilter = Texture.TextureFilter.Nearest; this.magFilter = Texture.TextureFilter.Nearest; this.uWrap = Texture.TextureWrap.ClampToEdge; this.vWrap = Texture.TextureWrap.ClampToEdge; } } public static class Region { public TextureAtlas.TextureAtlasData.Page page; public String name; public int left; public int top; @Null public int[] findValue(String name) { if (this.names != null) for (int i = 0, n = this.names.length; i < n; i++) { if (name.equals(this.names[i])) return this.values[i];  }   return null; }
/*     */     
/*     */     public int width; public int height; public float offsetX; public float offsetY; public int originalWidth; public int originalHeight; public int degrees; public boolean rotate; public int index; @Null
/*     */     public String[] names;
/*     */     @Null
/*     */     public int[][] values;
/*     */     public boolean flip;
/*     */     
/*     */     public Region() {
/*     */       this.index = -1;
/*     */     } }
/*     */   
/* 524 */   public static class AtlasRegion extends TextureRegion { public int index = -1;
/*     */ 
/*     */ 
/*     */     
/*     */     public String name;
/*     */ 
/*     */ 
/*     */     
/*     */     public float offsetX;
/*     */ 
/*     */     
/*     */     public float offsetY;
/*     */ 
/*     */     
/*     */     public int packedWidth;
/*     */ 
/*     */     
/*     */     public int packedHeight;
/*     */ 
/*     */     
/*     */     public int originalWidth;
/*     */ 
/*     */     
/*     */     public int originalHeight;
/*     */ 
/*     */     
/*     */     public boolean rotate;
/*     */ 
/*     */     
/*     */     public int degrees;
/*     */ 
/*     */     
/*     */     @Null
/*     */     public String[] names;
/*     */ 
/*     */     
/*     */     @Null
/*     */     public int[][] values;
/*     */ 
/*     */ 
/*     */     
/*     */     public AtlasRegion(Texture texture, int x, int y, int width, int height) {
/* 566 */       super(texture, x, y, width, height);
/* 567 */       this.originalWidth = width;
/* 568 */       this.originalHeight = height;
/* 569 */       this.packedWidth = width;
/* 570 */       this.packedHeight = height;
/*     */     }
/*     */     
/*     */     public AtlasRegion(AtlasRegion region) {
/* 574 */       setRegion(region);
/* 575 */       this.index = region.index;
/* 576 */       this.name = region.name;
/* 577 */       this.offsetX = region.offsetX;
/* 578 */       this.offsetY = region.offsetY;
/* 579 */       this.packedWidth = region.packedWidth;
/* 580 */       this.packedHeight = region.packedHeight;
/* 581 */       this.originalWidth = region.originalWidth;
/* 582 */       this.originalHeight = region.originalHeight;
/* 583 */       this.rotate = region.rotate;
/* 584 */       this.degrees = region.degrees;
/* 585 */       this.names = region.names;
/* 586 */       this.values = region.values;
/*     */     }
/*     */     
/*     */     public AtlasRegion(TextureRegion region) {
/* 590 */       setRegion(region);
/* 591 */       this.packedWidth = region.getRegionWidth();
/* 592 */       this.packedHeight = region.getRegionHeight();
/* 593 */       this.originalWidth = this.packedWidth;
/* 594 */       this.originalHeight = this.packedHeight;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void flip(boolean x, boolean y) {
/* 601 */       super.flip(x, y);
/* 602 */       if (x) this.offsetX = this.originalWidth - this.offsetX - getRotatedPackedWidth(); 
/* 603 */       if (y) this.offsetY = this.originalHeight - this.offsetY - getRotatedPackedHeight();
/*     */     
/*     */     }
/*     */ 
/*     */     
/*     */     public float getRotatedPackedWidth() {
/* 609 */       return this.rotate ? this.packedHeight : this.packedWidth;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public float getRotatedPackedHeight() {
/* 615 */       return this.rotate ? this.packedWidth : this.packedHeight;
/*     */     }
/*     */     @Null
/*     */     public int[] findValue(String name) {
/* 619 */       if (this.names != null)
/* 620 */         for (int i = 0, n = this.names.length; i < n; i++) {
/* 621 */           if (name.equals(this.names[i])) return this.values[i]; 
/*     */         }  
/* 623 */       return null;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 627 */       return this.name;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static class AtlasSprite
/*     */     extends Sprite {
/*     */     final TextureAtlas.AtlasRegion region;
/*     */     float originalOffsetX;
/*     */     float originalOffsetY;
/*     */     
/*     */     public AtlasSprite(TextureAtlas.AtlasRegion region) {
/* 638 */       this.region = new TextureAtlas.AtlasRegion(region);
/* 639 */       this.originalOffsetX = region.offsetX;
/* 640 */       this.originalOffsetY = region.offsetY;
/* 641 */       setRegion(region);
/* 642 */       setOrigin(region.originalWidth / 2.0F, region.originalHeight / 2.0F);
/* 643 */       int width = region.getRegionWidth();
/* 644 */       int height = region.getRegionHeight();
/* 645 */       if (region.rotate) {
/* 646 */         super.rotate90(true);
/* 647 */         super.setBounds(region.offsetX, region.offsetY, height, width);
/*     */       } else {
/* 649 */         super.setBounds(region.offsetX, region.offsetY, width, height);
/* 650 */       }  setColor(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     }
/*     */     
/*     */     public AtlasSprite(AtlasSprite sprite) {
/* 654 */       this.region = sprite.region;
/* 655 */       this.originalOffsetX = sprite.originalOffsetX;
/* 656 */       this.originalOffsetY = sprite.originalOffsetY;
/* 657 */       set(sprite);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setPosition(float x, float y) {
/* 662 */       super.setPosition(x + this.region.offsetX, y + this.region.offsetY);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setX(float x) {
/* 667 */       super.setX(x + this.region.offsetX);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setY(float y) {
/* 672 */       super.setY(y + this.region.offsetY);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setBounds(float x, float y, float width, float height) {
/* 677 */       float widthRatio = width / this.region.originalWidth;
/* 678 */       float heightRatio = height / this.region.originalHeight;
/* 679 */       this.region.offsetX = this.originalOffsetX * widthRatio;
/* 680 */       this.region.offsetY = this.originalOffsetY * heightRatio;
/* 681 */       int packedWidth = this.region.rotate ? this.region.packedHeight : this.region.packedWidth;
/* 682 */       int packedHeight = this.region.rotate ? this.region.packedWidth : this.region.packedHeight;
/* 683 */       super.setBounds(x + this.region.offsetX, y + this.region.offsetY, packedWidth * widthRatio, packedHeight * heightRatio);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setSize(float width, float height) {
/* 688 */       setBounds(getX(), getY(), width, height);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setOrigin(float originX, float originY) {
/* 693 */       super.setOrigin(originX - this.region.offsetX, originY - this.region.offsetY);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setOriginCenter() {
/* 698 */       super.setOrigin(this.width / 2.0F - this.region.offsetX, this.height / 2.0F - this.region.offsetY);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void flip(boolean x, boolean y) {
/* 704 */       if (this.region.rotate) {
/* 705 */         super.flip(y, x);
/*     */       } else {
/* 707 */         super.flip(x, y);
/*     */       } 
/* 709 */       float oldOriginX = getOriginX();
/* 710 */       float oldOriginY = getOriginY();
/* 711 */       float oldOffsetX = this.region.offsetX;
/* 712 */       float oldOffsetY = this.region.offsetY;
/*     */       
/* 714 */       float widthRatio = getWidthRatio();
/* 715 */       float heightRatio = getHeightRatio();
/*     */       
/* 717 */       this.region.offsetX = this.originalOffsetX;
/* 718 */       this.region.offsetY = this.originalOffsetY;
/* 719 */       this.region.flip(x, y);
/* 720 */       this.originalOffsetX = this.region.offsetX;
/* 721 */       this.originalOffsetY = this.region.offsetY;
/* 722 */       this.region.offsetX *= widthRatio;
/* 723 */       this.region.offsetY *= heightRatio;
/*     */ 
/*     */       
/* 726 */       translate(this.region.offsetX - oldOffsetX, this.region.offsetY - oldOffsetY);
/* 727 */       setOrigin(oldOriginX, oldOriginY);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void rotate90(boolean clockwise) {
/* 733 */       super.rotate90(clockwise);
/*     */       
/* 735 */       float oldOriginX = getOriginX();
/* 736 */       float oldOriginY = getOriginY();
/* 737 */       float oldOffsetX = this.region.offsetX;
/* 738 */       float oldOffsetY = this.region.offsetY;
/*     */       
/* 740 */       float widthRatio = getWidthRatio();
/* 741 */       float heightRatio = getHeightRatio();
/*     */       
/* 743 */       if (clockwise) {
/* 744 */         this.region.offsetX = oldOffsetY;
/* 745 */         this.region.offsetY = this.region.originalHeight * heightRatio - oldOffsetX - this.region.packedWidth * widthRatio;
/*     */       } else {
/* 747 */         this.region.offsetX = this.region.originalWidth * widthRatio - oldOffsetY - this.region.packedHeight * heightRatio;
/* 748 */         this.region.offsetY = oldOffsetX;
/*     */       } 
/*     */ 
/*     */       
/* 752 */       translate(this.region.offsetX - oldOffsetX, this.region.offsetY - oldOffsetY);
/* 753 */       setOrigin(oldOriginX, oldOriginY);
/*     */     }
/*     */ 
/*     */     
/*     */     public float getX() {
/* 758 */       return super.getX() - this.region.offsetX;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getY() {
/* 763 */       return super.getY() - this.region.offsetY;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getOriginX() {
/* 768 */       return super.getOriginX() + this.region.offsetX;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getOriginY() {
/* 773 */       return super.getOriginY() + this.region.offsetY;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getWidth() {
/* 778 */       return super.getWidth() / this.region.getRotatedPackedWidth() * this.region.originalWidth;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getHeight() {
/* 783 */       return super.getHeight() / this.region.getRotatedPackedHeight() * this.region.originalHeight;
/*     */     }
/*     */     
/*     */     public float getWidthRatio() {
/* 787 */       return super.getWidth() / this.region.getRotatedPackedWidth();
/*     */     }
/*     */     
/*     */     public float getHeightRatio() {
/* 791 */       return super.getHeight() / this.region.getRotatedPackedHeight();
/*     */     }
/*     */     
/*     */     public TextureAtlas.AtlasRegion getAtlasRegion() {
/* 795 */       return this.region;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 799 */       return this.region.toString();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\TextureAtlas.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */