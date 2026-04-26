/*     */ package com.badlogic.gdx.assets;
/*     */ 
/*     */ import com.badlogic.gdx.assets.loaders.AssetLoader;
/*     */ import com.badlogic.gdx.assets.loaders.BitmapFontLoader;
/*     */ import com.badlogic.gdx.assets.loaders.CubemapLoader;
/*     */ import com.badlogic.gdx.assets.loaders.FileHandleResolver;
/*     */ import com.badlogic.gdx.assets.loaders.I18NBundleLoader;
/*     */ import com.badlogic.gdx.assets.loaders.MusicLoader;
/*     */ import com.badlogic.gdx.assets.loaders.ParticleEffectLoader;
/*     */ import com.badlogic.gdx.assets.loaders.PixmapLoader;
/*     */ import com.badlogic.gdx.assets.loaders.ShaderProgramLoader;
/*     */ import com.badlogic.gdx.assets.loaders.SkinLoader;
/*     */ import com.badlogic.gdx.assets.loaders.SoundLoader;
/*     */ import com.badlogic.gdx.assets.loaders.TextureAtlasLoader;
/*     */ import com.badlogic.gdx.assets.loaders.TextureLoader;
/*     */ import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
/*     */ import com.badlogic.gdx.audio.Music;
/*     */ import com.badlogic.gdx.audio.Sound;
/*     */ import com.badlogic.gdx.graphics.Cubemap;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.ParticleEffect;
/*     */ import com.badlogic.gdx.graphics.g2d.PolygonRegion;
/*     */ import com.badlogic.gdx.graphics.g2d.PolygonRegionLoader;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
/*     */ import com.badlogic.gdx.graphics.g3d.Model;
/*     */ import com.badlogic.gdx.graphics.g3d.loader.G3dModelLoader;
/*     */ import com.badlogic.gdx.graphics.g3d.loader.ObjLoader;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParticleEffect;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParticleEffectLoader;
/*     */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*     */ import com.badlogic.gdx.scenes.scene2d.ui.Skin;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.BaseJsonReader;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.I18NBundle;
/*     */ import com.badlogic.gdx.utils.JsonReader;
/*     */ import com.badlogic.gdx.utils.Logger;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.ObjectIntMap;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import com.badlogic.gdx.utils.ObjectSet;
/*     */ import com.badlogic.gdx.utils.TimeUtils;
/*     */ import com.badlogic.gdx.utils.UBJsonReader;
/*     */ import com.badlogic.gdx.utils.async.AsyncExecutor;
/*     */ import com.badlogic.gdx.utils.async.ThreadUtils;
/*     */ import com.badlogic.gdx.utils.reflect.ClassReflection;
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
/*     */ public class AssetManager
/*     */   implements Disposable
/*     */ {
/*  71 */   final ObjectMap<Class, ObjectMap<String, RefCountedContainer>> assets = new ObjectMap();
/*  72 */   final ObjectMap<String, Class> assetTypes = new ObjectMap();
/*  73 */   final ObjectMap<String, Array<String>> assetDependencies = new ObjectMap();
/*  74 */   final ObjectSet<String> injected = new ObjectSet();
/*     */   
/*  76 */   final ObjectMap<Class, ObjectMap<String, AssetLoader>> loaders = new ObjectMap();
/*  77 */   final Array<AssetDescriptor> loadQueue = new Array();
/*     */   
/*     */   final AsyncExecutor executor;
/*  80 */   final Array<AssetLoadingTask> tasks = new Array();
/*     */   
/*     */   AssetErrorListener listener;
/*     */   
/*     */   int loaded;
/*     */   int toLoad;
/*     */   int peakTasks;
/*     */   final FileHandleResolver resolver;
/*  88 */   Logger log = new Logger("AssetManager", 0);
/*     */ 
/*     */   
/*     */   public AssetManager() {
/*  92 */     this((FileHandleResolver)new InternalFileHandleResolver());
/*     */   }
/*     */ 
/*     */   
/*     */   public AssetManager(FileHandleResolver resolver) {
/*  97 */     this(resolver, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AssetManager(FileHandleResolver resolver, boolean defaultLoaders) {
/* 104 */     this.resolver = resolver;
/* 105 */     if (defaultLoaders) {
/* 106 */       setLoader(BitmapFont.class, (AssetLoader<BitmapFont, AssetLoaderParameters<BitmapFont>>)new BitmapFontLoader(resolver));
/* 107 */       setLoader(Music.class, (AssetLoader<Music, AssetLoaderParameters<Music>>)new MusicLoader(resolver));
/* 108 */       setLoader(Pixmap.class, (AssetLoader<Pixmap, AssetLoaderParameters<Pixmap>>)new PixmapLoader(resolver));
/* 109 */       setLoader(Sound.class, (AssetLoader<Sound, AssetLoaderParameters<Sound>>)new SoundLoader(resolver));
/* 110 */       setLoader(TextureAtlas.class, (AssetLoader<TextureAtlas, AssetLoaderParameters<TextureAtlas>>)new TextureAtlasLoader(resolver));
/* 111 */       setLoader(Texture.class, (AssetLoader<Texture, AssetLoaderParameters<Texture>>)new TextureLoader(resolver));
/* 112 */       setLoader(Skin.class, (AssetLoader<Skin, AssetLoaderParameters<Skin>>)new SkinLoader(resolver));
/* 113 */       setLoader(ParticleEffect.class, (AssetLoader<ParticleEffect, AssetLoaderParameters<ParticleEffect>>)new ParticleEffectLoader(resolver));
/* 114 */       setLoader(ParticleEffect.class, (AssetLoader<ParticleEffect, AssetLoaderParameters<ParticleEffect>>)new ParticleEffectLoader(resolver));
/*     */       
/* 116 */       setLoader(PolygonRegion.class, (AssetLoader<PolygonRegion, AssetLoaderParameters<PolygonRegion>>)new PolygonRegionLoader(resolver));
/* 117 */       setLoader(I18NBundle.class, (AssetLoader<I18NBundle, AssetLoaderParameters<I18NBundle>>)new I18NBundleLoader(resolver));
/* 118 */       setLoader(Model.class, ".g3dj", (AssetLoader<Model, AssetLoaderParameters<Model>>)new G3dModelLoader((BaseJsonReader)new JsonReader(), resolver));
/* 119 */       setLoader(Model.class, ".g3db", (AssetLoader<Model, AssetLoaderParameters<Model>>)new G3dModelLoader((BaseJsonReader)new UBJsonReader(), resolver));
/* 120 */       setLoader(Model.class, ".obj", (AssetLoader<Model, AssetLoaderParameters<Model>>)new ObjLoader(resolver));
/* 121 */       setLoader(ShaderProgram.class, (AssetLoader<ShaderProgram, AssetLoaderParameters<ShaderProgram>>)new ShaderProgramLoader(resolver));
/* 122 */       setLoader(Cubemap.class, (AssetLoader<Cubemap, AssetLoaderParameters<Cubemap>>)new CubemapLoader(resolver));
/*     */     } 
/* 124 */     this.executor = new AsyncExecutor(1, "AssetManager");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FileHandleResolver getFileHandleResolver() {
/* 130 */     return this.resolver;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T> T get(String fileName) {
/* 137 */     return get(fileName, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T> T get(String fileName, Class<T> type) {
/* 145 */     return get(fileName, type, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public synchronized <T> T get(String fileName, boolean required) {
/* 152 */     Class<T> type = (Class<T>)this.assetTypes.get(fileName);
/* 153 */     if (type != null) {
/* 154 */       ObjectMap<String, RefCountedContainer> assetsByType = (ObjectMap<String, RefCountedContainer>)this.assets.get(type);
/* 155 */       if (assetsByType != null) {
/* 156 */         RefCountedContainer assetContainer = (RefCountedContainer)assetsByType.get(fileName);
/* 157 */         if (assetContainer != null) return (T)assetContainer.object; 
/*     */       } 
/*     */     } 
/* 160 */     if (required) throw new GdxRuntimeException("Asset not loaded: " + fileName); 
/* 161 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public synchronized <T> T get(String fileName, Class<T> type, boolean required) {
/* 169 */     ObjectMap<String, RefCountedContainer> assetsByType = (ObjectMap<String, RefCountedContainer>)this.assets.get(type);
/* 170 */     if (assetsByType != null) {
/* 171 */       RefCountedContainer assetContainer = (RefCountedContainer)assetsByType.get(fileName);
/* 172 */       if (assetContainer != null) return (T)assetContainer.object; 
/*     */     } 
/* 174 */     if (required) throw new GdxRuntimeException("Asset not loaded: " + fileName); 
/* 175 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T> T get(AssetDescriptor<T> assetDescriptor) {
/* 182 */     return get(assetDescriptor.fileName, assetDescriptor.type, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T> Array<T> getAll(Class<T> type, Array<T> out) {
/* 188 */     ObjectMap<String, RefCountedContainer> assetsByType = (ObjectMap<String, RefCountedContainer>)this.assets.get(type);
/* 189 */     if (assetsByType != null)
/* 190 */       for (ObjectMap.Values<RefCountedContainer> values = assetsByType.values().iterator(); values.hasNext(); ) { RefCountedContainer assetRef = values.next();
/* 191 */         out.add(assetRef.object); }
/*     */        
/* 193 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized boolean contains(String fileName) {
/* 198 */     if (this.tasks.size > 0 && ((AssetLoadingTask)this.tasks.first()).assetDesc.fileName.equals(fileName)) return true;
/*     */     
/* 200 */     for (int i = 0; i < this.loadQueue.size; i++) {
/* 201 */       if (((AssetDescriptor)this.loadQueue.get(i)).fileName.equals(fileName)) return true; 
/*     */     } 
/* 203 */     return isLoaded(fileName);
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized boolean contains(String fileName, Class type) {
/* 208 */     if (this.tasks.size > 0) {
/* 209 */       AssetDescriptor assetDesc = ((AssetLoadingTask)this.tasks.first()).assetDesc;
/* 210 */       if (assetDesc.type == type && assetDesc.fileName.equals(fileName)) return true;
/*     */     
/*     */     } 
/* 213 */     for (int i = 0; i < this.loadQueue.size; i++) {
/* 214 */       AssetDescriptor assetDesc = (AssetDescriptor)this.loadQueue.get(i);
/* 215 */       if (assetDesc.type == type && assetDesc.fileName.equals(fileName)) return true;
/*     */     
/*     */     } 
/* 218 */     return isLoaded(fileName, type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void unload(String fileName) {
/* 225 */     fileName = fileName.replace('\\', '/');
/*     */ 
/*     */     
/* 228 */     if (this.tasks.size > 0) {
/* 229 */       AssetLoadingTask currentTask = (AssetLoadingTask)this.tasks.first();
/* 230 */       if (currentTask.assetDesc.fileName.equals(fileName)) {
/* 231 */         this.log.info("Unload (from tasks): " + fileName);
/* 232 */         currentTask.cancel = true;
/* 233 */         currentTask.unload();
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 238 */     Class type = (Class)this.assetTypes.get(fileName);
/*     */ 
/*     */     
/* 241 */     int foundIndex = -1;
/* 242 */     for (int i = 0; i < this.loadQueue.size; i++) {
/* 243 */       if (((AssetDescriptor)this.loadQueue.get(i)).fileName.equals(fileName)) {
/* 244 */         foundIndex = i;
/*     */         break;
/*     */       } 
/*     */     } 
/* 248 */     if (foundIndex != -1) {
/* 249 */       this.toLoad--;
/* 250 */       AssetDescriptor desc = (AssetDescriptor)this.loadQueue.removeIndex(foundIndex);
/* 251 */       this.log.info("Unload (from queue): " + fileName);
/*     */ 
/*     */       
/* 254 */       if (type != null && desc.params != null && desc.params.loadedCallback != null) {
/* 255 */         desc.params.loadedCallback.finishedLoading(this, desc.fileName, desc.type);
/*     */       }
/*     */       return;
/*     */     } 
/* 259 */     if (type == null) throw new GdxRuntimeException("Asset not loaded: " + fileName);
/*     */     
/* 261 */     RefCountedContainer assetRef = (RefCountedContainer)((ObjectMap)this.assets.get(type)).get(fileName);
/*     */ 
/*     */     
/* 264 */     assetRef.refCount--;
/* 265 */     if (assetRef.refCount <= 0) {
/* 266 */       this.log.info("Unload (dispose): " + fileName);
/*     */ 
/*     */       
/* 269 */       if (assetRef.object instanceof Disposable) ((Disposable)assetRef.object).dispose();
/*     */ 
/*     */       
/* 272 */       this.assetTypes.remove(fileName);
/* 273 */       ((ObjectMap)this.assets.get(type)).remove(fileName);
/*     */     } else {
/* 275 */       this.log.info("Unload (decrement): " + fileName);
/*     */     } 
/*     */     
/* 278 */     Array<String> dependencies = (Array<String>)this.assetDependencies.get(fileName);
/* 279 */     if (dependencies != null)
/* 280 */       for (Array.ArrayIterator<String> arrayIterator = dependencies.iterator(); arrayIterator.hasNext(); ) { String dependency = arrayIterator.next();
/* 281 */         if (isLoaded(dependency)) unload(dependency);
/*     */          }
/*     */        
/* 284 */     if (assetRef.refCount <= 0) this.assetDependencies.remove(fileName);
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized <T> boolean containsAsset(T asset) {
/* 290 */     ObjectMap<String, RefCountedContainer> assetsByType = (ObjectMap<String, RefCountedContainer>)this.assets.get(asset.getClass());
/* 291 */     if (assetsByType == null) return false; 
/* 292 */     for (ObjectMap.Values<RefCountedContainer> values = assetsByType.values().iterator(); values.hasNext(); ) { RefCountedContainer assetRef = values.next();
/* 293 */       if (assetRef.object == asset || asset.equals(assetRef.object)) return true;  }
/* 294 */      return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T> String getAssetFileName(T asset) {
/* 300 */     for (ObjectMap.Keys<Class<?>> keys = this.assets.keys().iterator(); keys.hasNext(); ) { Class assetType = keys.next();
/* 301 */       ObjectMap<String, RefCountedContainer> assetsByType = (ObjectMap<String, RefCountedContainer>)this.assets.get(assetType);
/* 302 */       for (ObjectMap.Entries<ObjectMap.Entry<String, RefCountedContainer>> entries = assetsByType.iterator(); entries.hasNext(); ) { ObjectMap.Entry<String, RefCountedContainer> entry = entries.next();
/* 303 */         Object object = ((RefCountedContainer)entry.value).object;
/* 304 */         if (object == asset || asset.equals(object)) return (String)entry.key;  }
/*     */        }
/*     */     
/* 307 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean isLoaded(AssetDescriptor assetDesc) {
/* 313 */     return isLoaded(assetDesc.fileName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean isLoaded(String fileName) {
/* 319 */     if (fileName == null) return false; 
/* 320 */     return this.assetTypes.containsKey(fileName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean isLoaded(String fileName, Class type) {
/* 326 */     ObjectMap<String, RefCountedContainer> assetsByType = (ObjectMap<String, RefCountedContainer>)this.assets.get(type);
/* 327 */     if (assetsByType == null) return false; 
/* 328 */     return (assetsByType.get(fileName) != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> AssetLoader getLoader(Class<T> type) {
/* 335 */     return getLoader(type, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> AssetLoader getLoader(Class<T> type, String fileName) {
/* 344 */     ObjectMap<String, AssetLoader> loaders = (ObjectMap<String, AssetLoader>)this.loaders.get(type);
/* 345 */     if (loaders == null || loaders.size < 1) return null; 
/* 346 */     if (fileName == null) return (AssetLoader)loaders.get(""); 
/* 347 */     AssetLoader result = null;
/* 348 */     int length = -1;
/* 349 */     for (ObjectMap.Entries<ObjectMap.Entry<String, AssetLoader>> entries = loaders.entries().iterator(); entries.hasNext(); ) { ObjectMap.Entry<String, AssetLoader> entry = entries.next();
/* 350 */       if (((String)entry.key).length() > length && fileName.endsWith((String)entry.key)) {
/* 351 */         result = (AssetLoader)entry.value;
/* 352 */         length = ((String)entry.key).length();
/*     */       }  }
/*     */     
/* 355 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T> void load(String fileName, Class<T> type) {
/* 362 */     load(fileName, type, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T> void load(String fileName, Class<T> type, AssetLoaderParameters<T> parameter) {
/* 370 */     AssetLoader loader = getLoader(type, fileName);
/* 371 */     if (loader == null) throw new GdxRuntimeException("No loader for type: " + ClassReflection.getSimpleName(type));
/*     */ 
/*     */     
/* 374 */     if (this.loadQueue.size == 0) {
/* 375 */       this.loaded = 0;
/* 376 */       this.toLoad = 0;
/* 377 */       this.peakTasks = 0;
/*     */     } 
/*     */ 
/*     */     
/*     */     int i;
/*     */     
/* 383 */     for (i = 0; i < this.loadQueue.size; i++) {
/* 384 */       AssetDescriptor desc = (AssetDescriptor)this.loadQueue.get(i);
/* 385 */       if (desc.fileName.equals(fileName) && !desc.type.equals(type)) throw new GdxRuntimeException("Asset with name '" + fileName + "' already in preload queue, but has different type (expected: " + 
/*     */             
/* 387 */             ClassReflection.getSimpleName(type) + ", found: " + ClassReflection.getSimpleName(desc.type) + ")");
/*     */     
/*     */     } 
/*     */     
/* 391 */     for (i = 0; i < this.tasks.size; i++) {
/* 392 */       AssetDescriptor desc = ((AssetLoadingTask)this.tasks.get(i)).assetDesc;
/* 393 */       if (desc.fileName.equals(fileName) && !desc.type.equals(type)) throw new GdxRuntimeException("Asset with name '" + fileName + "' already in task list, but has different type (expected: " + 
/*     */             
/* 395 */             ClassReflection.getSimpleName(type) + ", found: " + ClassReflection.getSimpleName(desc.type) + ")");
/*     */     
/*     */     } 
/*     */     
/* 399 */     Class otherType = (Class)this.assetTypes.get(fileName);
/* 400 */     if (otherType != null && !otherType.equals(type)) {
/* 401 */       throw new GdxRuntimeException("Asset with name '" + fileName + "' already loaded, but has different type (expected: " + 
/* 402 */           ClassReflection.getSimpleName(type) + ", found: " + ClassReflection.getSimpleName(otherType) + ")");
/*     */     }
/* 404 */     this.toLoad++;
/* 405 */     AssetDescriptor<T> assetDesc = new AssetDescriptor<>(fileName, type, parameter);
/* 406 */     this.loadQueue.add(assetDesc);
/* 407 */     this.log.debug("Queued: " + assetDesc);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void load(AssetDescriptor desc) {
/* 413 */     load(desc.fileName, desc.type, desc.params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean update() {
/*     */     try {
/* 421 */       if (this.tasks.size == 0) {
/*     */         
/* 423 */         while (this.loadQueue.size != 0 && this.tasks.size == 0) {
/* 424 */           nextTask();
/*     */         }
/* 426 */         if (this.tasks.size == 0) return true; 
/*     */       } 
/* 428 */       return (updateTask() && this.loadQueue.size == 0 && this.tasks.size == 0);
/* 429 */     } catch (Throwable t) {
/* 430 */       handleTaskError(t);
/* 431 */       return (this.loadQueue.size == 0);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean update(int millis) {
/* 440 */     long endTime = TimeUtils.millis() + millis;
/*     */     while (true) {
/* 442 */       boolean done = update();
/* 443 */       if (done || TimeUtils.millis() > endTime) return done; 
/* 444 */       ThreadUtils.yield();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized boolean isFinished() {
/* 451 */     return (this.loadQueue.size == 0 && this.tasks.size == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void finishLoading() {
/* 456 */     this.log.debug("Waiting for loading to complete...");
/* 457 */     while (!update())
/* 458 */       ThreadUtils.yield(); 
/* 459 */     this.log.debug("Loading complete.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T finishLoadingAsset(AssetDescriptor assetDesc) {
/* 465 */     return finishLoadingAsset(assetDesc.fileName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T finishLoadingAsset(String fileName) {
/* 471 */     this.log.debug("Waiting for asset to be loaded: " + fileName);
/*     */     while (true) {
/* 473 */       synchronized (this) {
/* 474 */         Class<T> type = (Class<T>)this.assetTypes.get(fileName);
/* 475 */         if (type != null) {
/* 476 */           ObjectMap<String, RefCountedContainer> assetsByType = (ObjectMap<String, RefCountedContainer>)this.assets.get(type);
/* 477 */           if (assetsByType != null) {
/* 478 */             RefCountedContainer assetContainer = (RefCountedContainer)assetsByType.get(fileName);
/* 479 */             if (assetContainer != null) {
/* 480 */               this.log.debug("Asset loaded: " + fileName);
/* 481 */               return (T)assetContainer.object;
/*     */             } 
/*     */           } 
/*     */         } 
/* 485 */         update();
/*     */       } 
/* 487 */       ThreadUtils.yield();
/*     */     } 
/*     */   }
/*     */   
/*     */   synchronized void injectDependencies(String parentAssetFilename, Array<AssetDescriptor> dependendAssetDescs) {
/* 492 */     ObjectSet<String> injected = this.injected;
/* 493 */     for (Array.ArrayIterator<AssetDescriptor> arrayIterator = dependendAssetDescs.iterator(); arrayIterator.hasNext(); ) { AssetDescriptor desc = arrayIterator.next();
/* 494 */       if (injected.contains(desc.fileName))
/* 495 */         continue;  injected.add(desc.fileName);
/* 496 */       injectDependency(parentAssetFilename, desc); }
/*     */     
/* 498 */     injected.clear(32);
/*     */   }
/*     */ 
/*     */   
/*     */   private synchronized void injectDependency(String parentAssetFilename, AssetDescriptor dependendAssetDesc) {
/* 503 */     Array<String> dependencies = (Array<String>)this.assetDependencies.get(parentAssetFilename);
/* 504 */     if (dependencies == null) {
/* 505 */       dependencies = new Array();
/* 506 */       this.assetDependencies.put(parentAssetFilename, dependencies);
/*     */     } 
/* 508 */     dependencies.add(dependendAssetDesc.fileName);
/*     */ 
/*     */     
/* 511 */     if (isLoaded(dependendAssetDesc.fileName)) {
/* 512 */       this.log.debug("Dependency already loaded: " + dependendAssetDesc);
/* 513 */       Class type = (Class)this.assetTypes.get(dependendAssetDesc.fileName);
/* 514 */       RefCountedContainer assetRef = (RefCountedContainer)((ObjectMap)this.assets.get(type)).get(dependendAssetDesc.fileName);
/* 515 */       assetRef.refCount++;
/* 516 */       incrementRefCountedDependencies(dependendAssetDesc.fileName);
/*     */     } else {
/*     */       
/* 519 */       this.log.info("Loading dependency: " + dependendAssetDesc);
/* 520 */       addTask(dependendAssetDesc);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void nextTask() {
/* 527 */     AssetDescriptor assetDesc = (AssetDescriptor)this.loadQueue.removeIndex(0);
/*     */ 
/*     */     
/* 530 */     if (isLoaded(assetDesc.fileName)) {
/* 531 */       this.log.debug("Already loaded: " + assetDesc);
/* 532 */       Class type = (Class)this.assetTypes.get(assetDesc.fileName);
/* 533 */       RefCountedContainer assetRef = (RefCountedContainer)((ObjectMap)this.assets.get(type)).get(assetDesc.fileName);
/* 534 */       assetRef.refCount++;
/* 535 */       incrementRefCountedDependencies(assetDesc.fileName);
/* 536 */       if (assetDesc.params != null && assetDesc.params.loadedCallback != null)
/* 537 */         assetDesc.params.loadedCallback.finishedLoading(this, assetDesc.fileName, assetDesc.type); 
/* 538 */       this.loaded++;
/*     */     } else {
/*     */       
/* 541 */       this.log.info("Loading: " + assetDesc);
/* 542 */       addTask(assetDesc);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addTask(AssetDescriptor assetDesc) {
/* 548 */     AssetLoader loader = getLoader(assetDesc.type, assetDesc.fileName);
/* 549 */     if (loader == null) throw new GdxRuntimeException("No loader for type: " + ClassReflection.getSimpleName(assetDesc.type)); 
/* 550 */     this.tasks.add(new AssetLoadingTask(this, assetDesc, loader, this.executor));
/* 551 */     this.peakTasks++;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected <T> void addAsset(String fileName, Class<T> type, T asset) {
/* 557 */     this.assetTypes.put(fileName, type);
/*     */ 
/*     */     
/* 560 */     ObjectMap<String, RefCountedContainer> typeToAssets = (ObjectMap<String, RefCountedContainer>)this.assets.get(type);
/* 561 */     if (typeToAssets == null) {
/* 562 */       typeToAssets = new ObjectMap();
/* 563 */       this.assets.put(type, typeToAssets);
/*     */     } 
/* 565 */     RefCountedContainer assetRef = new RefCountedContainer();
/* 566 */     assetRef.object = asset;
/* 567 */     typeToAssets.put(fileName, assetRef);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean updateTask() {
/* 573 */     AssetLoadingTask task = (AssetLoadingTask)this.tasks.peek();
/*     */     
/* 575 */     boolean complete = true;
/*     */     try {
/* 577 */       complete = (task.cancel || task.update());
/* 578 */     } catch (RuntimeException ex) {
/* 579 */       task.cancel = true;
/* 580 */       taskFailed(task.assetDesc, ex);
/*     */     } 
/*     */ 
/*     */     
/* 584 */     if (complete) {
/*     */       
/* 586 */       if (this.tasks.size == 1) {
/* 587 */         this.loaded++;
/* 588 */         this.peakTasks = 0;
/*     */       } 
/* 590 */       this.tasks.pop();
/*     */       
/* 592 */       if (task.cancel) return true;
/*     */       
/* 594 */       addAsset(task.assetDesc.fileName, task.assetDesc.type, task.asset);
/*     */ 
/*     */       
/* 597 */       if (task.assetDesc.params != null && task.assetDesc.params.loadedCallback != null) {
/* 598 */         task.assetDesc.params.loadedCallback.finishedLoading(this, task.assetDesc.fileName, task.assetDesc.type);
/*     */       }
/* 600 */       long endTime = TimeUtils.nanoTime();
/* 601 */       this.log.debug("Loaded: " + ((float)(endTime - task.startTime) / 1000000.0F) + "ms " + task.assetDesc);
/*     */       
/* 603 */       return true;
/*     */     } 
/* 605 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void taskFailed(AssetDescriptor assetDesc, RuntimeException ex) {
/* 611 */     throw ex;
/*     */   }
/*     */   
/*     */   private void incrementRefCountedDependencies(String parent) {
/* 615 */     Array<String> dependencies = (Array<String>)this.assetDependencies.get(parent);
/* 616 */     if (dependencies == null)
/*     */       return; 
/* 618 */     for (Array.ArrayIterator<String> arrayIterator = dependencies.iterator(); arrayIterator.hasNext(); ) { String dependency = arrayIterator.next();
/* 619 */       Class type = (Class)this.assetTypes.get(dependency);
/* 620 */       RefCountedContainer assetRef = (RefCountedContainer)((ObjectMap)this.assets.get(type)).get(dependency);
/* 621 */       assetRef.refCount++;
/* 622 */       incrementRefCountedDependencies(dependency); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void handleTaskError(Throwable t) {
/* 629 */     this.log.error("Error loading asset.", t);
/*     */     
/* 631 */     if (this.tasks.isEmpty()) throw new GdxRuntimeException(t);
/*     */ 
/*     */     
/* 634 */     AssetLoadingTask task = (AssetLoadingTask)this.tasks.pop();
/* 635 */     AssetDescriptor assetDesc = task.assetDesc;
/*     */ 
/*     */     
/* 638 */     if (task.dependenciesLoaded && task.dependencies != null) {
/* 639 */       for (Array.ArrayIterator<AssetDescriptor> arrayIterator = task.dependencies.iterator(); arrayIterator.hasNext(); ) { AssetDescriptor desc = arrayIterator.next();
/* 640 */         unload(desc.fileName); }
/*     */     
/*     */     }
/*     */     
/* 644 */     this.tasks.clear();
/*     */ 
/*     */     
/* 647 */     if (this.listener != null) {
/* 648 */       this.listener.error(assetDesc, t);
/*     */     } else {
/* 650 */       throw new GdxRuntimeException(t);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T, P extends AssetLoaderParameters<T>> void setLoader(Class<T> type, AssetLoader<T, P> loader) {
/* 657 */     setLoader(type, null, loader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized <T, P extends AssetLoaderParameters<T>> void setLoader(Class<T> type, String suffix, AssetLoader<T, P> loader) {
/* 666 */     if (type == null) throw new IllegalArgumentException("type cannot be null."); 
/* 667 */     if (loader == null) throw new IllegalArgumentException("loader cannot be null."); 
/* 668 */     this.log.debug("Loader set: " + ClassReflection.getSimpleName(type) + " -> " + ClassReflection.getSimpleName(loader.getClass()));
/* 669 */     ObjectMap<String, AssetLoader> loaders = (ObjectMap<String, AssetLoader>)this.loaders.get(type);
/* 670 */     if (loaders == null) this.loaders.put(type, loaders = new ObjectMap()); 
/* 671 */     loaders.put((suffix == null) ? "" : suffix, loader);
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized int getLoadedAssets() {
/* 676 */     return this.assetTypes.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized int getQueuedAssets() {
/* 681 */     return this.loadQueue.size + this.tasks.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized float getProgress() {
/* 686 */     if (this.toLoad == 0) return 1.0F; 
/* 687 */     float fractionalLoaded = this.loaded;
/* 688 */     if (this.peakTasks > 0) {
/* 689 */       fractionalLoaded += (this.peakTasks - this.tasks.size) / this.peakTasks;
/*     */     }
/* 691 */     return Math.min(1.0F, fractionalLoaded / this.toLoad);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void setErrorListener(AssetErrorListener listener) {
/* 697 */     this.listener = listener;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void dispose() {
/* 703 */     this.log.debug("Disposing.");
/* 704 */     clear();
/* 705 */     this.executor.dispose();
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void clear() {
/* 710 */     this.loadQueue.clear();
/* 711 */     while (!update());
/*     */ 
/*     */     
/* 714 */     ObjectIntMap<String> dependencyCount = new ObjectIntMap();
/* 715 */     while (this.assetTypes.size > 0) {
/*     */       
/* 717 */       dependencyCount.clear();
/* 718 */       Array<String> assets = this.assetTypes.keys().toArray(); Array.ArrayIterator<String> arrayIterator;
/* 719 */       for (arrayIterator = assets.iterator(); arrayIterator.hasNext(); ) { String asset = arrayIterator.next();
/* 720 */         Array<String> dependencies = (Array<String>)this.assetDependencies.get(asset);
/* 721 */         if (dependencies == null)
/* 722 */           continue;  for (Array.ArrayIterator<String> arrayIterator1 = dependencies.iterator(); arrayIterator1.hasNext(); ) { String dependency = arrayIterator1.next();
/* 723 */           dependencyCount.getAndIncrement(dependency, 0, 1); }
/*     */          }
/*     */ 
/*     */       
/* 727 */       for (arrayIterator = assets.iterator(); arrayIterator.hasNext(); ) { String asset = arrayIterator.next();
/* 728 */         if (dependencyCount.get(asset, 0) == 0) unload(asset);  }
/*     */     
/*     */     } 
/* 731 */     this.assets.clear();
/* 732 */     this.assetTypes.clear();
/* 733 */     this.assetDependencies.clear();
/* 734 */     this.loaded = 0;
/* 735 */     this.toLoad = 0;
/* 736 */     this.peakTasks = 0;
/* 737 */     this.loadQueue.clear();
/* 738 */     this.tasks.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public Logger getLogger() {
/* 743 */     return this.log;
/*     */   }
/*     */   
/*     */   public void setLogger(Logger logger) {
/* 747 */     this.log = logger;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized int getReferenceCount(String fileName) {
/* 753 */     Class type = (Class)this.assetTypes.get(fileName);
/* 754 */     if (type == null) throw new GdxRuntimeException("Asset not loaded: " + fileName); 
/* 755 */     return ((RefCountedContainer)((ObjectMap)this.assets.get(type)).get(fileName)).refCount;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void setReferenceCount(String fileName, int refCount) {
/* 761 */     Class type = (Class)this.assetTypes.get(fileName);
/* 762 */     if (type == null) throw new GdxRuntimeException("Asset not loaded: " + fileName); 
/* 763 */     ((RefCountedContainer)((ObjectMap)this.assets.get(type)).get(fileName)).refCount = refCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized String getDiagnostics() {
/* 768 */     StringBuilder buffer = new StringBuilder(256);
/* 769 */     for (ObjectMap.Entries<ObjectMap.Entry<String, Class<?>>> entries = this.assetTypes.iterator(); entries.hasNext(); ) { ObjectMap.Entry<String, Class<?>> entry = entries.next();
/* 770 */       String fileName = (String)entry.key;
/* 771 */       Class type = (Class)entry.value;
/*     */       
/* 773 */       if (buffer.length() > 0) buffer.append('\n'); 
/* 774 */       buffer.append(fileName);
/* 775 */       buffer.append(", ");
/* 776 */       buffer.append(ClassReflection.getSimpleName(type));
/* 777 */       buffer.append(", refs: ");
/* 778 */       buffer.append(((RefCountedContainer)((ObjectMap)this.assets.get(type)).get(fileName)).refCount);
/*     */       
/* 780 */       Array<String> dependencies = (Array<String>)this.assetDependencies.get(fileName);
/* 781 */       if (dependencies != null) {
/* 782 */         buffer.append(", deps: [");
/* 783 */         for (Array.ArrayIterator<String> arrayIterator = dependencies.iterator(); arrayIterator.hasNext(); ) { String dep = arrayIterator.next();
/* 784 */           buffer.append(dep);
/* 785 */           buffer.append(','); }
/*     */         
/* 787 */         buffer.append(']');
/*     */       }  }
/*     */     
/* 790 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized Array<String> getAssetNames() {
/* 795 */     return this.assetTypes.keys().toArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized Array<String> getDependencies(String fileName) {
/* 800 */     return (Array<String>)this.assetDependencies.get(fileName);
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized Class getAssetType(String fileName) {
/* 805 */     return (Class)this.assetTypes.get(fileName);
/*     */   }
/*     */   
/*     */   static class RefCountedContainer {
/*     */     Object object;
/* 810 */     int refCount = 1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\assets\AssetManager.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */