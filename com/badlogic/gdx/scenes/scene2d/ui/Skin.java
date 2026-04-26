/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.NinePatch;
/*     */ import com.badlogic.gdx.graphics.g2d.Sprite;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.SpriteDrawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.TiledDrawable;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import com.badlogic.gdx.utils.SerializationException;
/*     */ import com.badlogic.gdx.utils.reflect.ClassReflection;
/*     */ import com.badlogic.gdx.utils.reflect.Method;
/*     */ import com.badlogic.gdx.utils.reflect.ReflectionException;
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
/*     */ 
/*     */ public class Skin
/*     */   implements Disposable
/*     */ {
/*  59 */   ObjectMap<Class, ObjectMap<String, Object>> resources = new ObjectMap();
/*     */   TextureAtlas atlas;
/*  61 */   float scale = 1.0F;
/*     */   
/*  63 */   private final ObjectMap<String, Class> jsonClassTags = new ObjectMap(defaultTagClasses.length);
/*     */   
/*  65 */   public Skin() { for (Class c : defaultTagClasses)
/*  66 */       this.jsonClassTags.put(c.getSimpleName(), c);  } public Skin(FileHandle skinFile) { for (Class c : defaultTagClasses) this.jsonClassTags.put(c.getSimpleName(), c);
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
/*  77 */     FileHandle atlasFile = skinFile.sibling(skinFile.nameWithoutExtension() + ".atlas");
/*  78 */     if (atlasFile.exists()) {
/*  79 */       this.atlas = new TextureAtlas(atlasFile);
/*  80 */       addRegions(this.atlas);
/*     */     } 
/*     */     
/*  83 */     load(skinFile); }
/*     */ 
/*     */   
/*     */   public Skin(FileHandle skinFile, TextureAtlas atlas) {
/*     */     for (Class c : defaultTagClasses)
/*     */       this.jsonClassTags.put(c.getSimpleName(), c); 
/*  89 */     this.atlas = atlas;
/*  90 */     addRegions(atlas);
/*  91 */     load(skinFile);
/*     */   }
/*     */   
/*     */   public Skin(TextureAtlas atlas) {
/*     */     for (Class c : defaultTagClasses)
/*     */       this.jsonClassTags.put(c.getSimpleName(), c); 
/*  97 */     this.atlas = atlas;
/*  98 */     addRegions(atlas);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(FileHandle skinFile) {
/*     */     try {
/* 104 */       getJsonLoader(skinFile).fromJson(Skin.class, skinFile);
/* 105 */     } catch (SerializationException ex) {
/* 106 */       throw new SerializationException("Error reading file: " + skinFile, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void addRegions(TextureAtlas atlas) {
/* 112 */     Array<TextureAtlas.AtlasRegion> regions = atlas.getRegions();
/* 113 */     for (int i = 0, n = regions.size; i < n; i++) {
/* 114 */       TextureAtlas.AtlasRegion region = (TextureAtlas.AtlasRegion)regions.get(i);
/* 115 */       String name = region.name;
/* 116 */       if (region.index != -1) {
/* 117 */         name = name + "_" + region.index;
/*     */       }
/* 119 */       add(name, region, TextureRegion.class);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void add(String name, Object resource) {
/* 124 */     add(name, resource, resource.getClass());
/*     */   }
/*     */   
/*     */   public void add(String name, Object resource, Class<TextureRegion> type) {
/* 128 */     if (name == null) throw new IllegalArgumentException("name cannot be null."); 
/* 129 */     if (resource == null) throw new IllegalArgumentException("resource cannot be null."); 
/* 130 */     ObjectMap<String, Object> typeResources = (ObjectMap<String, Object>)this.resources.get(type);
/* 131 */     if (typeResources == null) {
/* 132 */       typeResources = new ObjectMap((type == TextureRegion.class || type == Drawable.class || type == Sprite.class) ? 256 : 64);
/* 133 */       this.resources.put(type, typeResources);
/*     */     } 
/* 135 */     typeResources.put(name, resource);
/*     */   }
/*     */   
/*     */   public void remove(String name, Class type) {
/* 139 */     if (name == null) throw new IllegalArgumentException("name cannot be null."); 
/* 140 */     ObjectMap<String, Object> typeResources = (ObjectMap<String, Object>)this.resources.get(type);
/* 141 */     typeResources.remove(name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T get(Class<T> type) {
/* 147 */     return get("default", type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T get(String name, Class<T> type) {
/* 153 */     if (name == null) throw new IllegalArgumentException("name cannot be null."); 
/* 154 */     if (type == null) throw new IllegalArgumentException("type cannot be null.");
/*     */     
/* 156 */     if (type == Drawable.class) return (T)getDrawable(name); 
/* 157 */     if (type == TextureRegion.class) return (T)getRegion(name); 
/* 158 */     if (type == NinePatch.class) return (T)getPatch(name); 
/* 159 */     if (type == Sprite.class) return (T)getSprite(name);
/*     */     
/* 161 */     ObjectMap<String, Object> typeResources = (ObjectMap<String, Object>)this.resources.get(type);
/* 162 */     if (typeResources == null) throw new GdxRuntimeException("No " + type.getName() + " registered with name: " + name); 
/* 163 */     Object resource = typeResources.get(name);
/* 164 */     if (resource == null) throw new GdxRuntimeException("No " + type.getName() + " registered with name: " + name); 
/* 165 */     return (T)resource;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public <T> T optional(String name, Class<T> type) {
/* 171 */     if (name == null) throw new IllegalArgumentException("name cannot be null."); 
/* 172 */     if (type == null) throw new IllegalArgumentException("type cannot be null."); 
/* 173 */     ObjectMap<String, Object> typeResources = (ObjectMap<String, Object>)this.resources.get(type);
/* 174 */     if (typeResources == null) return null; 
/* 175 */     return (T)typeResources.get(name);
/*     */   }
/*     */   
/*     */   public boolean has(String name, Class type) {
/* 179 */     ObjectMap<String, Object> typeResources = (ObjectMap<String, Object>)this.resources.get(type);
/* 180 */     if (typeResources == null) return false; 
/* 181 */     return typeResources.containsKey(name);
/*     */   }
/*     */   
/*     */   @Null
/*     */   public <T> ObjectMap<String, T> getAll(Class<T> type) {
/* 186 */     return (ObjectMap<String, T>)this.resources.get(type);
/*     */   }
/*     */   
/*     */   public Color getColor(String name) {
/* 190 */     return get(name, Color.class);
/*     */   }
/*     */   
/*     */   public BitmapFont getFont(String name) {
/* 194 */     return get(name, BitmapFont.class);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureRegion getRegion(String name) {
/* 200 */     TextureRegion region = optional(name, TextureRegion.class);
/* 201 */     if (region != null) return region;
/*     */     
/* 203 */     Texture texture = optional(name, Texture.class);
/* 204 */     if (texture == null) throw new GdxRuntimeException("No TextureRegion or Texture registered with name: " + name); 
/* 205 */     region = new TextureRegion(texture);
/* 206 */     add(name, region, TextureRegion.class);
/* 207 */     return region;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public Array<TextureRegion> getRegions(String regionName) {
/* 212 */     Array<TextureRegion> regions = null;
/* 213 */     int i = 0;
/* 214 */     TextureRegion region = optional(regionName + "_" + i++, TextureRegion.class);
/* 215 */     if (region != null) {
/* 216 */       regions = new Array();
/* 217 */       while (region != null) {
/* 218 */         regions.add(region);
/* 219 */         region = optional(regionName + "_" + i++, TextureRegion.class);
/*     */       } 
/*     */     } 
/* 222 */     return regions;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TiledDrawable getTiledDrawable(String name) {
/* 228 */     TiledDrawable tiled = optional(name, TiledDrawable.class);
/* 229 */     if (tiled != null) return tiled;
/*     */     
/* 231 */     tiled = new TiledDrawable(getRegion(name));
/* 232 */     tiled.setName(name);
/* 233 */     if (this.scale != 1.0F) {
/* 234 */       scale((Drawable)tiled);
/* 235 */       tiled.setScale(this.scale);
/*     */     } 
/* 237 */     add(name, tiled, TiledDrawable.class);
/* 238 */     return tiled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NinePatch getPatch(String name) {
/* 245 */     NinePatch patch = optional(name, NinePatch.class);
/* 246 */     if (patch != null) return patch;
/*     */     
/*     */     try {
/* 249 */       TextureRegion region = getRegion(name);
/* 250 */       if (region instanceof TextureAtlas.AtlasRegion) {
/* 251 */         int[] splits = ((TextureAtlas.AtlasRegion)region).findValue("split");
/* 252 */         if (splits != null) {
/* 253 */           patch = new NinePatch(region, splits[0], splits[1], splits[2], splits[3]);
/* 254 */           int[] pads = ((TextureAtlas.AtlasRegion)region).findValue("pad");
/* 255 */           if (pads != null) patch.setPadding(pads[0], pads[1], pads[2], pads[3]); 
/*     */         } 
/*     */       } 
/* 258 */       if (patch == null) patch = new NinePatch(region); 
/* 259 */       if (this.scale != 1.0F) patch.scale(this.scale, this.scale); 
/* 260 */       add(name, patch, NinePatch.class);
/* 261 */       return patch;
/* 262 */     } catch (GdxRuntimeException ex) {
/* 263 */       throw new GdxRuntimeException("No NinePatch, TextureRegion, or Texture registered with name: " + name);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Sprite getSprite(String name) {
/* 271 */     Sprite sprite = optional(name, Sprite.class);
/* 272 */     if (sprite != null) return sprite;  try {
/*     */       TextureAtlas.AtlasSprite atlasSprite;
/*     */       Sprite sprite1;
/* 275 */       TextureRegion textureRegion = getRegion(name);
/* 276 */       if (textureRegion instanceof TextureAtlas.AtlasRegion) {
/* 277 */         TextureAtlas.AtlasRegion region = (TextureAtlas.AtlasRegion)textureRegion;
/* 278 */         if (region.rotate || region.packedWidth != region.originalWidth || region.packedHeight != region.originalHeight)
/* 279 */           atlasSprite = new TextureAtlas.AtlasSprite(region); 
/*     */       } 
/* 281 */       if (atlasSprite == null) sprite1 = new Sprite(textureRegion); 
/* 282 */       if (this.scale != 1.0F) sprite1.setSize(sprite1.getWidth() * this.scale, sprite1.getHeight() * this.scale); 
/* 283 */       add(name, sprite1, Sprite.class);
/* 284 */       return sprite1;
/* 285 */     } catch (GdxRuntimeException ex) {
/* 286 */       throw new GdxRuntimeException("No NinePatch, TextureRegion, or Texture registered with name: " + name);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Drawable getDrawable(String name) {
/*     */     TextureRegionDrawable textureRegionDrawable;
/*     */     SpriteDrawable spriteDrawable;
/* 293 */     Drawable drawable = optional(name, Drawable.class);
/* 294 */     if (drawable != null) return drawable;
/*     */ 
/*     */     
/*     */     try {
/* 298 */       TextureRegion textureRegion = getRegion(name);
/* 299 */       if (textureRegion instanceof TextureAtlas.AtlasRegion) {
/* 300 */         TextureAtlas.AtlasRegion region = (TextureAtlas.AtlasRegion)textureRegion;
/* 301 */         if (region.findValue("split") != null) {
/* 302 */           NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(getPatch(name));
/* 303 */         } else if (region.rotate || region.packedWidth != region.originalWidth || region.packedHeight != region.originalHeight) {
/* 304 */           spriteDrawable = new SpriteDrawable(getSprite(name));
/*     */         } 
/* 306 */       }  if (spriteDrawable == null) {
/* 307 */         textureRegionDrawable = new TextureRegionDrawable(textureRegion);
/* 308 */         if (this.scale != 1.0F) scale((Drawable)textureRegionDrawable); 
/*     */       } 
/* 310 */     } catch (GdxRuntimeException gdxRuntimeException) {}
/*     */ 
/*     */ 
/*     */     
/* 314 */     if (textureRegionDrawable == null) {
/* 315 */       NinePatch patch = optional(name, NinePatch.class);
/* 316 */       if (patch != null) {
/* 317 */         NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(patch);
/*     */       } else {
/* 319 */         Sprite sprite = optional(name, Sprite.class);
/* 320 */         if (sprite != null) {
/* 321 */           spriteDrawable = new SpriteDrawable(sprite);
/*     */         } else {
/* 323 */           throw new GdxRuntimeException("No Drawable, NinePatch, TextureRegion, Texture, or Sprite registered with name: " + name);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 328 */     if (spriteDrawable instanceof BaseDrawable) ((BaseDrawable)spriteDrawable).setName(name);
/*     */     
/* 330 */     add(name, spriteDrawable, Drawable.class);
/* 331 */     return (Drawable)spriteDrawable;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public String find(Object resource) {
/* 337 */     if (resource == null) throw new IllegalArgumentException("style cannot be null."); 
/* 338 */     ObjectMap<String, Object> typeResources = (ObjectMap<String, Object>)this.resources.get(resource.getClass());
/* 339 */     if (typeResources == null) return null; 
/* 340 */     return (String)typeResources.findKey(resource, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Drawable newDrawable(String name) {
/* 345 */     return newDrawable(getDrawable(name));
/*     */   }
/*     */ 
/*     */   
/*     */   public Drawable newDrawable(String name, float r, float g, float b, float a) {
/* 350 */     return newDrawable(getDrawable(name), new Color(r, g, b, a));
/*     */   }
/*     */ 
/*     */   
/*     */   public Drawable newDrawable(String name, Color tint) {
/* 355 */     return newDrawable(getDrawable(name), tint);
/*     */   }
/*     */ 
/*     */   
/*     */   public Drawable newDrawable(Drawable drawable) {
/* 360 */     if (drawable instanceof TiledDrawable) return (Drawable)new TiledDrawable((TextureRegionDrawable)drawable); 
/* 361 */     if (drawable instanceof TextureRegionDrawable) return (Drawable)new TextureRegionDrawable((TextureRegionDrawable)drawable); 
/* 362 */     if (drawable instanceof NinePatchDrawable) return (Drawable)new NinePatchDrawable((NinePatchDrawable)drawable); 
/* 363 */     if (drawable instanceof SpriteDrawable) return (Drawable)new SpriteDrawable((SpriteDrawable)drawable); 
/* 364 */     throw new GdxRuntimeException("Unable to copy, unknown drawable type: " + drawable.getClass());
/*     */   }
/*     */ 
/*     */   
/*     */   public Drawable newDrawable(Drawable drawable, float r, float g, float b, float a) {
/* 369 */     return newDrawable(drawable, new Color(r, g, b, a));
/*     */   }
/*     */ 
/*     */   
/*     */   public Drawable newDrawable(Drawable drawable, Color tint) {
/*     */     SpriteDrawable spriteDrawable;
/* 375 */     if (drawable instanceof TextureRegionDrawable) {
/* 376 */       Drawable newDrawable = ((TextureRegionDrawable)drawable).tint(tint);
/* 377 */     } else if (drawable instanceof NinePatchDrawable) {
/* 378 */       NinePatchDrawable ninePatchDrawable = ((NinePatchDrawable)drawable).tint(tint);
/* 379 */     } else if (drawable instanceof SpriteDrawable) {
/* 380 */       spriteDrawable = ((SpriteDrawable)drawable).tint(tint);
/*     */     } else {
/* 382 */       throw new GdxRuntimeException("Unable to copy, unknown drawable type: " + drawable.getClass());
/*     */     } 
/* 384 */     if (spriteDrawable instanceof BaseDrawable) {
/* 385 */       BaseDrawable named = (BaseDrawable)spriteDrawable;
/* 386 */       if (drawable instanceof BaseDrawable) {
/* 387 */         named.setName(((BaseDrawable)drawable).getName() + " (" + tint + ")");
/*     */       } else {
/* 389 */         named.setName(" (" + tint + ")");
/*     */       } 
/*     */     } 
/* 392 */     return (Drawable)spriteDrawable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void scale(Drawable drawble) {
/* 399 */     drawble.setLeftWidth(drawble.getLeftWidth() * this.scale);
/* 400 */     drawble.setRightWidth(drawble.getRightWidth() * this.scale);
/* 401 */     drawble.setBottomHeight(drawble.getBottomHeight() * this.scale);
/* 402 */     drawble.setTopHeight(drawble.getTopHeight() * this.scale);
/* 403 */     drawble.setMinWidth(drawble.getMinWidth() * this.scale);
/* 404 */     drawble.setMinHeight(drawble.getMinHeight() * this.scale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScale(float scale) {
/* 414 */     this.scale = scale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEnabled(Actor actor, boolean enabled) {
/* 423 */     Method method = findMethod(actor.getClass(), "getStyle");
/* 424 */     if (method == null)
/*     */       return; 
/*     */     try {
/* 427 */       style = method.invoke(actor, new Object[0]);
/* 428 */     } catch (Exception ignored) {
/*     */       return;
/*     */     } 
/*     */     
/* 432 */     String name = find(style);
/* 433 */     if (name == null)
/* 434 */       return;  name = name.replace("-disabled", "") + (enabled ? "" : "-disabled");
/* 435 */     Object style = get(name, style.getClass());
/*     */     
/* 437 */     method = findMethod(actor.getClass(), "setStyle");
/* 438 */     if (method == null)
/*     */       return;  try {
/* 440 */       method.invoke(actor, new Object[] { style });
/* 441 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public TextureAtlas getAtlas() {
/* 447 */     return this.atlas;
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 452 */     if (this.atlas != null) this.atlas.dispose(); 
/* 453 */     for (ObjectMap.Values<ObjectMap<String, Object>> values = this.resources.values().iterator(); values.hasNext(); ) { ObjectMap<String, Object> entry = values.next();
/* 454 */       for (ObjectMap.Values values1 = entry.values().iterator(); values1.hasNext(); ) { Object resource = values1.next();
/* 455 */         if (resource instanceof Disposable) ((Disposable)resource).dispose();  }
/*     */        }
/*     */   
/*     */   }
/*     */   protected Json getJsonLoader(final FileHandle skinFile) {
/* 460 */     final Skin skin = this;
/*     */     
/* 462 */     Json json = new Json()
/*     */       {
/*     */         private static final String parentFieldName = "parent";
/*     */         
/*     */         public <T> T readValue(Class<T> type, Class elementType, JsonValue jsonData) {
/* 467 */           if (jsonData != null && jsonData.isString() && !ClassReflection.isAssignableFrom(CharSequence.class, type))
/* 468 */             return Skin.this.get(jsonData.asString(), type); 
/* 469 */           return (T)super.readValue(type, elementType, jsonData);
/*     */         }
/*     */         
/*     */         protected boolean ignoreUnknownField(Class type, String fieldName) {
/* 473 */           return fieldName.equals("parent");
/*     */         }
/*     */         
/*     */         public void readFields(Object object, JsonValue jsonMap) {
/* 477 */           if (jsonMap.has("parent")) {
/* 478 */             String parentName = (String)readValue("parent", String.class, jsonMap);
/* 479 */             Class<?> parentType = object.getClass();
/*     */             while (true) {
/*     */               try {
/* 482 */                 copyFields(Skin.this.get(parentName, parentType), object);
/*     */                 break;
/* 484 */               } catch (GdxRuntimeException ex) {
/* 485 */                 parentType = parentType.getSuperclass();
/* 486 */                 if (parentType == Object.class) {
/* 487 */                   SerializationException se = new SerializationException("Unable to find parent resource with name: " + parentName);
/*     */                   
/* 489 */                   se.addTrace(jsonMap.child.trace());
/* 490 */                   throw se;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/* 495 */           super.readFields(object, jsonMap);
/*     */         }
/*     */       };
/* 498 */     json.setTypeName(null);
/* 499 */     json.setUsePrototypes(false);
/*     */     
/* 501 */     json.setSerializer(Skin.class, (Json.Serializer)new Json.ReadOnlySerializer<Skin>() {
/*     */           public Skin read(Json json, JsonValue typeToValueMap, Class ignored) {
/* 503 */             for (JsonValue valueMap = typeToValueMap.child; valueMap != null; valueMap = valueMap.next) {
/*     */               try {
/* 505 */                 Class type = json.getClass(valueMap.name());
/* 506 */                 if (type == null) type = ClassReflection.forName(valueMap.name()); 
/* 507 */                 readNamedObjects(json, type, valueMap);
/* 508 */               } catch (ReflectionException ex) {
/* 509 */                 throw new SerializationException(ex);
/*     */               } 
/*     */             } 
/* 512 */             return skin;
/*     */           }
/*     */           
/*     */           private void readNamedObjects(Json json, Class<Skin.TintedDrawable> type, JsonValue valueMap) {
/* 516 */             Class<Drawable> addType = (type == Skin.TintedDrawable.class) ? Drawable.class : type;
/* 517 */             for (JsonValue valueEntry = valueMap.child; valueEntry != null; valueEntry = valueEntry.next) {
/* 518 */               Object object = json.readValue(type, valueEntry);
/* 519 */               if (object != null) {
/*     */                 try {
/* 521 */                   Skin.this.add(valueEntry.name, object, addType);
/* 522 */                   if (addType != Drawable.class && ClassReflection.isAssignableFrom(Drawable.class, addType))
/* 523 */                     Skin.this.add(valueEntry.name, object, Drawable.class); 
/* 524 */                 } catch (Exception ex) {
/* 525 */                   throw new SerializationException("Error reading " + 
/* 526 */                       ClassReflection.getSimpleName(type) + ": " + valueEntry.name, ex);
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           }
/*     */         });
/* 532 */     json.setSerializer(BitmapFont.class, (Json.Serializer)new Json.ReadOnlySerializer<BitmapFont>() {
/*     */           public BitmapFont read(Json json, JsonValue jsonData, Class type) {
/* 534 */             String path = (String)json.readValue("file", String.class, jsonData);
/* 535 */             int scaledSize = ((Integer)json.readValue("scaledSize", int.class, Integer.valueOf(-1), jsonData)).intValue();
/* 536 */             Boolean flip = (Boolean)json.readValue("flip", Boolean.class, Boolean.valueOf(false), jsonData);
/* 537 */             Boolean markupEnabled = (Boolean)json.readValue("markupEnabled", Boolean.class, Boolean.valueOf(false), jsonData);
/*     */             
/* 539 */             FileHandle fontFile = skinFile.parent().child(path);
/* 540 */             if (!fontFile.exists()) fontFile = Gdx.files.internal(path); 
/* 541 */             if (!fontFile.exists()) throw new SerializationException("Font file not found: " + fontFile);
/*     */ 
/*     */             
/* 544 */             String regionName = fontFile.nameWithoutExtension();
/*     */             try {
/*     */               BitmapFont font;
/* 547 */               Array<TextureRegion> regions = skin.getRegions(regionName);
/* 548 */               if (regions != null) {
/* 549 */                 font = new BitmapFont(new BitmapFont.BitmapFontData(fontFile, flip.booleanValue()), regions, true);
/*     */               } else {
/* 551 */                 TextureRegion region = skin.<TextureRegion>optional(regionName, TextureRegion.class);
/* 552 */                 if (region != null) {
/* 553 */                   font = new BitmapFont(fontFile, region, flip.booleanValue());
/*     */                 } else {
/* 555 */                   FileHandle imageFile = fontFile.parent().child(regionName + ".png");
/* 556 */                   if (imageFile.exists()) {
/* 557 */                     font = new BitmapFont(fontFile, imageFile, flip.booleanValue());
/*     */                   } else {
/* 559 */                     font = new BitmapFont(fontFile, flip.booleanValue());
/*     */                   } 
/*     */                 } 
/* 562 */               }  (font.getData()).markupEnabled = markupEnabled.booleanValue();
/*     */               
/* 564 */               if (scaledSize != -1) font.getData().setScale(scaledSize / font.getCapHeight()); 
/* 565 */               return font;
/* 566 */             } catch (RuntimeException ex) {
/* 567 */               throw new SerializationException("Error loading bitmap font: " + fontFile, ex);
/*     */             } 
/*     */           }
/*     */         });
/*     */     
/* 572 */     json.setSerializer(Color.class, (Json.Serializer)new Json.ReadOnlySerializer<Color>() {
/*     */           public Color read(Json json, JsonValue jsonData, Class type) {
/* 574 */             if (jsonData.isString()) return Skin.this.<Color>get(jsonData.asString(), Color.class); 
/* 575 */             String hex = (String)json.readValue("hex", String.class, null, jsonData);
/* 576 */             if (hex != null) return Color.valueOf(hex); 
/* 577 */             float r = ((Float)json.readValue("r", float.class, Float.valueOf(0.0F), jsonData)).floatValue();
/* 578 */             float g = ((Float)json.readValue("g", float.class, Float.valueOf(0.0F), jsonData)).floatValue();
/* 579 */             float b = ((Float)json.readValue("b", float.class, Float.valueOf(0.0F), jsonData)).floatValue();
/* 580 */             float a = ((Float)json.readValue("a", float.class, Float.valueOf(1.0F), jsonData)).floatValue();
/* 581 */             return new Color(r, g, b, a);
/*     */           }
/*     */         });
/*     */     
/* 585 */     json.setSerializer(TintedDrawable.class, (Json.Serializer)new Json.ReadOnlySerializer() {
/*     */           public Object read(Json json, JsonValue jsonData, Class type) {
/* 587 */             String name = (String)json.readValue("name", String.class, jsonData);
/* 588 */             Color color = (Color)json.readValue("color", Color.class, jsonData);
/* 589 */             if (color == null) throw new SerializationException("TintedDrawable missing color: " + jsonData); 
/* 590 */             Drawable drawable = Skin.this.newDrawable(name, color);
/* 591 */             if (drawable instanceof BaseDrawable) {
/* 592 */               BaseDrawable named = (BaseDrawable)drawable;
/* 593 */               named.setName(jsonData.name + " (" + name + ", " + color + ")");
/*     */             } 
/* 595 */             return drawable;
/*     */           }
/*     */         });
/*     */     
/* 599 */     for (ObjectMap.Entries<ObjectMap.Entry<String, Class<?>>> entries = this.jsonClassTags.iterator(); entries.hasNext(); ) { ObjectMap.Entry<String, Class<?>> entry = entries.next();
/* 600 */       json.addClassTag((String)entry.key, (Class)entry.value); }
/*     */     
/* 602 */     return json;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectMap<String, Class> getJsonClassTags() {
/* 609 */     return this.jsonClassTags;
/*     */   }
/*     */   
/* 612 */   private static final Class[] defaultTagClasses = new Class[] { BitmapFont.class, Color.class, TintedDrawable.class, NinePatchDrawable.class, SpriteDrawable.class, TextureRegionDrawable.class, TiledDrawable.class, Button.ButtonStyle.class, CheckBox.CheckBoxStyle.class, ImageButton.ImageButtonStyle.class, ImageTextButton.ImageTextButtonStyle.class, Label.LabelStyle.class, List.ListStyle.class, ProgressBar.ProgressBarStyle.class, ScrollPane.ScrollPaneStyle.class, SelectBox.SelectBoxStyle.class, Slider.SliderStyle.class, SplitPane.SplitPaneStyle.class, TextButton.TextButtonStyle.class, TextField.TextFieldStyle.class, TextTooltip.TextTooltipStyle.class, Touchpad.TouchpadStyle.class, Tree.TreeStyle.class, Window.WindowStyle.class };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   private static Method findMethod(Class type, String name) {
/* 621 */     Method[] methods = ClassReflection.getMethods(type);
/* 622 */     for (int i = 0, n = methods.length; i < n; i++) {
/* 623 */       Method method = methods[i];
/* 624 */       if (method.getName().equals(name)) return method; 
/*     */     } 
/* 626 */     return null;
/*     */   }
/*     */   
/*     */   public static class TintedDrawable {
/*     */     public String name;
/*     */     public Color color;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Skin.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */