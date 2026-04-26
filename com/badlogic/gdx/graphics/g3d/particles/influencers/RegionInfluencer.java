/*     */ package com.badlogic.gdx.graphics.g3d.particles.influencers;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ResourceData;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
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
/*     */ public abstract class RegionInfluencer
/*     */   extends Influencer
/*     */ {
/*     */   public Array<AspectTextureRegion> regions;
/*     */   ParallelArray.FloatChannel regionChannel;
/*     */   public String atlasName;
/*     */   private static final String ASSET_DATA = "atlasAssetData";
/*     */   
/*     */   public static class Single
/*     */     extends RegionInfluencer
/*     */   {
/*     */     public Single() {}
/*     */     
/*     */     public Single(Single regionInfluencer) {
/*  40 */       super(regionInfluencer);
/*     */     }
/*     */     
/*     */     public Single(TextureRegion textureRegion) {
/*  44 */       super(new TextureRegion[] { textureRegion });
/*     */     }
/*     */     
/*     */     public Single(Texture texture) {
/*  48 */       super(texture);
/*     */     }
/*     */ 
/*     */     
/*     */     public void init() {
/*  53 */       RegionInfluencer.AspectTextureRegion region = ((RegionInfluencer.AspectTextureRegion[])this.regions.items)[0];
/*  54 */       for (int i = 0, c = this.controller.emitter.maxParticleCount * this.regionChannel.strideSize; i < c; i += this.regionChannel.strideSize) {
/*  55 */         this.regionChannel.data[i + 0] = region.u;
/*  56 */         this.regionChannel.data[i + 1] = region.v;
/*  57 */         this.regionChannel.data[i + 2] = region.u2;
/*  58 */         this.regionChannel.data[i + 3] = region.v2;
/*  59 */         this.regionChannel.data[i + 4] = 0.5F;
/*  60 */         this.regionChannel.data[i + 5] = region.halfInvAspectRatio;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public Single copy() {
/*  66 */       return new Single(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Random
/*     */     extends RegionInfluencer
/*     */   {
/*     */     public Random() {}
/*     */     
/*     */     public Random(Random regionInfluencer) {
/*  76 */       super(regionInfluencer);
/*     */     }
/*     */     
/*     */     public Random(TextureRegion textureRegion) {
/*  80 */       super(new TextureRegion[] { textureRegion });
/*     */     }
/*     */     
/*     */     public Random(Texture texture) {
/*  84 */       super(texture);
/*     */     }
/*     */ 
/*     */     
/*     */     public void activateParticles(int startIndex, int count) {
/*  89 */       for (int i = startIndex * this.regionChannel.strideSize, c = i + count * this.regionChannel.strideSize; i < c; i += this.regionChannel.strideSize) {
/*  90 */         RegionInfluencer.AspectTextureRegion region = (RegionInfluencer.AspectTextureRegion)this.regions.random();
/*  91 */         this.regionChannel.data[i + 0] = region.u;
/*  92 */         this.regionChannel.data[i + 1] = region.v;
/*  93 */         this.regionChannel.data[i + 2] = region.u2;
/*  94 */         this.regionChannel.data[i + 3] = region.v2;
/*  95 */         this.regionChannel.data[i + 4] = 0.5F;
/*  96 */         this.regionChannel.data[i + 5] = region.halfInvAspectRatio;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public Random copy() {
/* 102 */       return new Random(this);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Animated
/*     */     extends RegionInfluencer
/*     */   {
/*     */     ParallelArray.FloatChannel lifeChannel;
/*     */     
/*     */     public Animated() {}
/*     */     
/*     */     public Animated(Animated regionInfluencer) {
/* 115 */       super(regionInfluencer);
/*     */     }
/*     */     
/*     */     public Animated(TextureRegion textureRegion) {
/* 119 */       super(new TextureRegion[] { textureRegion });
/*     */     }
/*     */     
/*     */     public Animated(Texture texture) {
/* 123 */       super(texture);
/*     */     }
/*     */ 
/*     */     
/*     */     public void allocateChannels() {
/* 128 */       super.allocateChannels();
/* 129 */       this.lifeChannel = (ParallelArray.FloatChannel)this.controller.particles.addChannel(ParticleChannels.Life);
/*     */     }
/*     */ 
/*     */     
/*     */     public void update() {
/* 134 */       for (int i = 0, l = 2, c = this.controller.particles.size * this.regionChannel.strideSize; i < c; i += this.regionChannel.strideSize, l += this.lifeChannel.strideSize) {
/* 135 */         RegionInfluencer.AspectTextureRegion region = (RegionInfluencer.AspectTextureRegion)this.regions.get((int)(this.lifeChannel.data[l] * (this.regions.size - 1)));
/* 136 */         this.regionChannel.data[i + 0] = region.u;
/* 137 */         this.regionChannel.data[i + 1] = region.v;
/* 138 */         this.regionChannel.data[i + 2] = region.u2;
/* 139 */         this.regionChannel.data[i + 3] = region.v2;
/* 140 */         this.regionChannel.data[i + 4] = 0.5F;
/* 141 */         this.regionChannel.data[i + 5] = region.halfInvAspectRatio;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public Animated copy() {
/* 147 */       return new Animated(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class AspectTextureRegion {
/*     */     public float u;
/*     */     public float v;
/*     */     public float u2;
/*     */     public float v2;
/*     */     public float halfInvAspectRatio;
/*     */     public String imageName;
/*     */     
/*     */     public AspectTextureRegion() {}
/*     */     
/*     */     public AspectTextureRegion(AspectTextureRegion aspectTextureRegion) {
/* 162 */       set(aspectTextureRegion);
/*     */     }
/*     */     
/*     */     public AspectTextureRegion(TextureRegion region) {
/* 166 */       set(region);
/*     */     }
/*     */     
/*     */     public void set(TextureRegion region) {
/* 170 */       this.u = region.getU();
/* 171 */       this.v = region.getV();
/* 172 */       this.u2 = region.getU2();
/* 173 */       this.v2 = region.getV2();
/* 174 */       this.halfInvAspectRatio = 0.5F * region.getRegionHeight() / region.getRegionWidth();
/* 175 */       if (region instanceof TextureAtlas.AtlasRegion) {
/* 176 */         this.imageName = ((TextureAtlas.AtlasRegion)region).name;
/*     */       }
/*     */     }
/*     */     
/*     */     public void set(AspectTextureRegion aspectTextureRegion) {
/* 181 */       this.u = aspectTextureRegion.u;
/* 182 */       this.v = aspectTextureRegion.v;
/* 183 */       this.u2 = aspectTextureRegion.u2;
/* 184 */       this.v2 = aspectTextureRegion.v2;
/* 185 */       this.halfInvAspectRatio = aspectTextureRegion.halfInvAspectRatio;
/* 186 */       this.imageName = aspectTextureRegion.imageName;
/*     */     }
/*     */     public void updateUV(TextureAtlas atlas) {
/* 189 */       if (this.imageName == null) {
/*     */         return;
/*     */       }
/* 192 */       TextureAtlas.AtlasRegion region = atlas.findRegion(this.imageName);
/* 193 */       this.u = region.getU();
/* 194 */       this.v = region.getV();
/* 195 */       this.u2 = region.getU2();
/* 196 */       this.v2 = region.getV2();
/* 197 */       this.halfInvAspectRatio = 0.5F * region.getRegionHeight() / region.getRegionWidth();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RegionInfluencer(int regionsCount) {
/* 206 */     this.regions = new Array(false, regionsCount, AspectTextureRegion.class);
/*     */   }
/*     */   
/*     */   public RegionInfluencer() {
/* 210 */     this(1);
/* 211 */     AspectTextureRegion aspectRegion = new AspectTextureRegion();
/* 212 */     aspectRegion.u = aspectRegion.v = 0.0F;
/* 213 */     aspectRegion.u2 = aspectRegion.v2 = 1.0F;
/* 214 */     aspectRegion.halfInvAspectRatio = 0.5F;
/* 215 */     this.regions.add(aspectRegion);
/*     */   }
/*     */ 
/*     */   
/*     */   public RegionInfluencer(TextureRegion... regions) {
/* 220 */     setAtlasName((String)null);
/* 221 */     this.regions = new Array(false, regions.length, AspectTextureRegion.class);
/* 222 */     add(regions);
/*     */   }
/*     */   
/*     */   public RegionInfluencer(Texture texture) {
/* 226 */     this(new TextureRegion[] { new TextureRegion(texture) });
/*     */   }
/*     */   
/*     */   public RegionInfluencer(RegionInfluencer regionInfluencer) {
/* 230 */     this(regionInfluencer.regions.size);
/* 231 */     this.regions.ensureCapacity(regionInfluencer.regions.size);
/* 232 */     for (int i = 0; i < regionInfluencer.regions.size; i++)
/* 233 */       this.regions.add(new AspectTextureRegion((AspectTextureRegion)regionInfluencer.regions.get(i))); 
/*     */   }
/*     */   
/*     */   public void setAtlasName(String atlasName) {
/* 237 */     this.atlasName = atlasName;
/*     */   }
/*     */   public void add(TextureRegion... regions) {
/* 240 */     this.regions.ensureCapacity(regions.length);
/* 241 */     for (TextureRegion region : regions) {
/* 242 */       this.regions.add(new AspectTextureRegion(region));
/*     */     }
/*     */   }
/*     */   
/*     */   public void clear() {
/* 247 */     this.atlasName = null;
/* 248 */     this.regions.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(AssetManager manager, ResourceData resources) {
/* 253 */     super.load(manager, resources);
/* 254 */     ResourceData.SaveData data = resources.getSaveData("atlasAssetData");
/* 255 */     if (data == null) {
/*     */       return;
/*     */     }
/*     */     
/* 259 */     TextureAtlas atlas = (TextureAtlas)manager.get(data.loadAsset());
/* 260 */     for (Array.ArrayIterator<AspectTextureRegion> arrayIterator = this.regions.iterator(); arrayIterator.hasNext(); ) { AspectTextureRegion atr = arrayIterator.next();
/* 261 */       atr.updateUV(atlas); }
/*     */   
/*     */   }
/*     */   
/*     */   public void save(AssetManager manager, ResourceData resources) {
/* 266 */     super.save(manager, resources);
/* 267 */     if (this.atlasName != null) {
/* 268 */       ResourceData.SaveData data = resources.getSaveData("atlasAssetData");
/* 269 */       if (data == null) {
/* 270 */         data = resources.createSaveData("atlasAssetData");
/*     */       }
/* 272 */       data.saveAsset(this.atlasName, TextureAtlas.class);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void allocateChannels() {
/* 277 */     this.regionChannel = (ParallelArray.FloatChannel)this.controller.particles.addChannel(ParticleChannels.TextureRegion);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(Json json) {
/* 282 */     json.writeValue("regions", this.regions, Array.class, AspectTextureRegion.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public void read(Json json, JsonValue jsonData) {
/* 287 */     this.regions.clear();
/* 288 */     this.regions.addAll((Array)json.readValue("regions", Array.class, AspectTextureRegion.class, jsonData));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\influencers\RegionInfluencer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */