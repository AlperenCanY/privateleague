/*     */ package com.badlogic.gdx.graphics.g3d.particles;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.assets.AssetDescriptor;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader;
/*     */ import com.badlogic.gdx.assets.loaders.FileHandleResolver;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import com.badlogic.gdx.utils.reflect.ClassReflection;
/*     */ import java.io.IOException;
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
/*     */ public class ParticleEffectLoader
/*     */   extends AsynchronousAssetLoader<ParticleEffect, ParticleEffectLoader.ParticleEffectLoadParameter>
/*     */ {
/*  43 */   protected Array<ObjectMap.Entry<String, ResourceData<ParticleEffect>>> items = new Array();
/*     */   
/*     */   public ParticleEffectLoader(FileHandleResolver resolver) {
/*  46 */     super(resolver);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadAsync(AssetManager manager, String fileName, FileHandle file, ParticleEffectLoadParameter parameter) {}
/*     */ 
/*     */   
/*     */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle file, ParticleEffectLoadParameter parameter) {
/*  55 */     Json json = new Json();
/*  56 */     ResourceData<ParticleEffect> data = (ResourceData<ParticleEffect>)json.fromJson(ResourceData.class, file);
/*  57 */     Array<ResourceData.AssetData> assets = null;
/*  58 */     synchronized (this.items) {
/*  59 */       ObjectMap.Entry<String, ResourceData<ParticleEffect>> entry = new ObjectMap.Entry();
/*  60 */       entry.key = fileName;
/*  61 */       entry.value = data;
/*  62 */       this.items.add(entry);
/*  63 */       assets = data.getAssets();
/*     */     } 
/*     */     
/*  66 */     Array<AssetDescriptor> descriptors = new Array();
/*  67 */     for (Array.ArrayIterator<ResourceData.AssetData> arrayIterator = assets.iterator(); arrayIterator.hasNext(); ) { ResourceData.AssetData<?> assetData = arrayIterator.next();
/*     */ 
/*     */       
/*  70 */       if (!resolve(assetData.filename).exists()) {
/*  71 */         assetData.filename = file.parent().child(Gdx.files.internal(assetData.filename).name()).path();
/*     */       }
/*     */       
/*  74 */       if (assetData.type == ParticleEffect.class) {
/*  75 */         descriptors.add(new AssetDescriptor(assetData.filename, assetData.type, parameter)); continue;
/*     */       } 
/*  77 */       descriptors.add(new AssetDescriptor(assetData.filename, assetData.type)); }
/*     */ 
/*     */     
/*  80 */     return descriptors;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ParticleEffect effect, ParticleEffectSaveParameter parameter) throws IOException {
/*  86 */     ResourceData<ParticleEffect> data = new ResourceData<>(effect);
/*     */ 
/*     */     
/*  89 */     effect.save(parameter.manager, data);
/*     */ 
/*     */     
/*  92 */     if (parameter.batches != null) {
/*  93 */       for (Array.ArrayIterator<ParticleBatch> arrayIterator = parameter.batches.iterator(); arrayIterator.hasNext(); ) { ParticleBatch<?> batch = arrayIterator.next();
/*  94 */         boolean save = false;
/*  95 */         for (Array.ArrayIterator<ParticleController> arrayIterator1 = effect.getControllers().iterator(); arrayIterator1.hasNext(); ) { ParticleController controller = arrayIterator1.next();
/*  96 */           if (controller.renderer.isCompatible(batch)) {
/*  97 */             save = true;
/*     */             
/*     */             break;
/*     */           }  }
/*     */         
/* 102 */         if (save) batch.save(parameter.manager, data);
/*     */          }
/*     */     
/*     */     }
/*     */     
/* 107 */     Json json = new Json();
/* 108 */     json.toJson(data, parameter.file);
/*     */   }
/*     */ 
/*     */   
/*     */   public ParticleEffect loadSync(AssetManager manager, String fileName, FileHandle file, ParticleEffectLoadParameter parameter) {
/* 113 */     ResourceData<ParticleEffect> effectData = null;
/* 114 */     synchronized (this.items) {
/* 115 */       for (int i = 0; i < this.items.size; i++) {
/* 116 */         ObjectMap.Entry<String, ResourceData<ParticleEffect>> entry = (ObjectMap.Entry<String, ResourceData<ParticleEffect>>)this.items.get(i);
/* 117 */         if (((String)entry.key).equals(fileName)) {
/* 118 */           effectData = (ResourceData<ParticleEffect>)entry.value;
/* 119 */           this.items.removeIndex(i);
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 125 */     ((ParticleEffect)effectData.resource).load(manager, effectData);
/* 126 */     if (parameter != null) {
/* 127 */       if (parameter.batches != null) {
/* 128 */         for (Array.ArrayIterator<ParticleBatch> arrayIterator = parameter.batches.iterator(); arrayIterator.hasNext(); ) { ParticleBatch<?> batch = arrayIterator.next();
/* 129 */           batch.load(manager, effectData); }
/*     */       
/*     */       }
/* 132 */       ((ParticleEffect)effectData.resource).setBatch(parameter.batches);
/*     */     } 
/* 134 */     return (ParticleEffect)effectData.resource;
/*     */   }
/*     */   
/*     */   private <T> T find(Array<?> array, Class<T> type) {
/* 138 */     for (Array.ArrayIterator arrayIterator = array.iterator(); arrayIterator.hasNext(); ) { Object object = arrayIterator.next();
/* 139 */       if (ClassReflection.isAssignableFrom(type, object.getClass())) return (T)object;  }
/*     */     
/* 141 */     return null;
/*     */   }
/*     */   
/*     */   public static class ParticleEffectLoadParameter extends AssetLoaderParameters<ParticleEffect> {
/*     */     Array<ParticleBatch<?>> batches;
/*     */     
/*     */     public ParticleEffectLoadParameter(Array<ParticleBatch<?>> batches) {
/* 148 */       this.batches = batches;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ParticleEffectSaveParameter
/*     */     extends AssetLoaderParameters<ParticleEffect>
/*     */   {
/*     */     Array<ParticleBatch<?>> batches;
/*     */     FileHandle file;
/*     */     AssetManager manager;
/*     */     
/*     */     public ParticleEffectSaveParameter(FileHandle file, AssetManager manager, Array<ParticleBatch<?>> batches) {
/* 161 */       this.batches = batches;
/* 162 */       this.file = file;
/* 163 */       this.manager = manager;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\ParticleEffectLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */