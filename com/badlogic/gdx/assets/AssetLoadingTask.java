/*     */ package com.badlogic.gdx.assets;
/*     */ 
/*     */ import com.badlogic.gdx.assets.loaders.AssetLoader;
/*     */ import com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader;
/*     */ import com.badlogic.gdx.assets.loaders.SynchronousAssetLoader;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.TimeUtils;
/*     */ import com.badlogic.gdx.utils.async.AsyncExecutor;
/*     */ import com.badlogic.gdx.utils.async.AsyncResult;
/*     */ import com.badlogic.gdx.utils.async.AsyncTask;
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
/*     */ class AssetLoadingTask
/*     */   implements AsyncTask<Void>
/*     */ {
/*     */   AssetManager manager;
/*     */   final AssetDescriptor assetDesc;
/*     */   final AssetLoader loader;
/*     */   final AsyncExecutor executor;
/*     */   final long startTime;
/*     */   volatile boolean asyncDone;
/*     */   volatile boolean dependenciesLoaded;
/*     */   volatile Array<AssetDescriptor> dependencies;
/*     */   volatile AsyncResult<Void> depsFuture;
/*     */   volatile AsyncResult<Void> loadFuture;
/*     */   volatile Object asset;
/*     */   volatile boolean cancel;
/*     */   
/*     */   public AssetLoadingTask(AssetManager manager, AssetDescriptor assetDesc, AssetLoader loader, AsyncExecutor threadPool) {
/*  52 */     this.manager = manager;
/*  53 */     this.assetDesc = assetDesc;
/*  54 */     this.loader = loader;
/*  55 */     this.executor = threadPool;
/*  56 */     this.startTime = (manager.log.getLevel() == 3) ? TimeUtils.nanoTime() : 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Void call() throws Exception {
/*  62 */     if (this.cancel) return null; 
/*  63 */     AsynchronousAssetLoader asyncLoader = (AsynchronousAssetLoader)this.loader;
/*  64 */     if (!this.dependenciesLoaded) {
/*  65 */       this.dependencies = asyncLoader.getDependencies(this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params);
/*  66 */       if (this.dependencies != null) {
/*  67 */         removeDuplicates(this.dependencies);
/*  68 */         this.manager.injectDependencies(this.assetDesc.fileName, this.dependencies);
/*     */       } else {
/*     */         
/*  71 */         asyncLoader.loadAsync(this.manager, this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params);
/*  72 */         this.asyncDone = true;
/*     */       } 
/*     */     } else {
/*  75 */       asyncLoader.loadAsync(this.manager, this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params);
/*  76 */       this.asyncDone = true;
/*     */     } 
/*  78 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean update() {
/*  88 */     if (this.loader instanceof SynchronousAssetLoader) {
/*  89 */       handleSyncLoader();
/*     */     } else {
/*  91 */       handleAsyncLoader();
/*  92 */     }  return (this.asset != null);
/*     */   }
/*     */   
/*     */   private void handleSyncLoader() {
/*  96 */     SynchronousAssetLoader syncLoader = (SynchronousAssetLoader)this.loader;
/*  97 */     if (!this.dependenciesLoaded) {
/*  98 */       this.dependenciesLoaded = true;
/*  99 */       this.dependencies = syncLoader.getDependencies(this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params);
/* 100 */       if (this.dependencies == null) {
/* 101 */         this.asset = syncLoader.load(this.manager, this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params);
/*     */         return;
/*     */       } 
/* 104 */       removeDuplicates(this.dependencies);
/* 105 */       this.manager.injectDependencies(this.assetDesc.fileName, this.dependencies);
/*     */     } else {
/* 107 */       this.asset = syncLoader.load(this.manager, this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params);
/*     */     } 
/*     */   }
/*     */   private void handleAsyncLoader() {
/* 111 */     AsynchronousAssetLoader asyncLoader = (AsynchronousAssetLoader)this.loader;
/* 112 */     if (!this.dependenciesLoaded) {
/* 113 */       if (this.depsFuture == null) {
/* 114 */         this.depsFuture = this.executor.submit(this);
/* 115 */       } else if (this.depsFuture.isDone()) {
/*     */         try {
/* 117 */           this.depsFuture.get();
/* 118 */         } catch (Exception e) {
/* 119 */           throw new GdxRuntimeException("Couldn't load dependencies of asset: " + this.assetDesc.fileName, e);
/*     */         } 
/* 121 */         this.dependenciesLoaded = true;
/* 122 */         if (this.asyncDone)
/* 123 */           this.asset = asyncLoader.loadSync(this.manager, this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params); 
/*     */       } 
/* 125 */     } else if (this.loadFuture == null && !this.asyncDone) {
/* 126 */       this.loadFuture = this.executor.submit(this);
/* 127 */     } else if (this.asyncDone) {
/* 128 */       this.asset = asyncLoader.loadSync(this.manager, this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params);
/* 129 */     } else if (this.loadFuture.isDone()) {
/*     */       try {
/* 131 */         this.loadFuture.get();
/* 132 */       } catch (Exception e) {
/* 133 */         throw new GdxRuntimeException("Couldn't load asset: " + this.assetDesc.fileName, e);
/*     */       } 
/* 135 */       this.asset = asyncLoader.loadSync(this.manager, this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void unload() {
/* 141 */     if (this.loader instanceof AsynchronousAssetLoader)
/* 142 */       ((AsynchronousAssetLoader)this.loader).unloadAsync(this.manager, this.assetDesc.fileName, resolve(this.loader, this.assetDesc), this.assetDesc.params); 
/*     */   }
/*     */   
/*     */   private FileHandle resolve(AssetLoader loader, AssetDescriptor assetDesc) {
/* 146 */     if (assetDesc.file == null) assetDesc.file = loader.resolve(assetDesc.fileName); 
/* 147 */     return assetDesc.file;
/*     */   }
/*     */   
/*     */   private void removeDuplicates(Array<AssetDescriptor> array) {
/* 151 */     boolean ordered = array.ordered;
/* 152 */     array.ordered = true;
/* 153 */     for (int i = 0; i < array.size; i++) {
/* 154 */       String fn = ((AssetDescriptor)array.get(i)).fileName;
/* 155 */       Class type = ((AssetDescriptor)array.get(i)).type;
/* 156 */       for (int j = array.size - 1; j > i; j--) {
/* 157 */         if (type == ((AssetDescriptor)array.get(j)).type && fn.equals(((AssetDescriptor)array.get(j)).fileName)) array.removeIndex(j); 
/*     */       } 
/* 159 */     }  array.ordered = ordered;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\assets\AssetLoadingTask.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */