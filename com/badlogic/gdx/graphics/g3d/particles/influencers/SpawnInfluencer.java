/*     */ package com.badlogic.gdx.graphics.g3d.particles.influencers;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ResourceData;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.values.PointSpawnShapeValue;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SpawnInfluencer
/*     */   extends Influencer
/*     */ {
/*     */   public SpawnShapeValue spawnShapeValue;
/*     */   ParallelArray.FloatChannel positionChannel;
/*     */   ParallelArray.FloatChannel rotationChannel;
/*     */   
/*     */   public SpawnInfluencer() {
/*  37 */     this.spawnShapeValue = (SpawnShapeValue)new PointSpawnShapeValue();
/*     */   }
/*     */   
/*     */   public SpawnInfluencer(SpawnShapeValue spawnShapeValue) {
/*  41 */     this.spawnShapeValue = spawnShapeValue;
/*     */   }
/*     */   
/*     */   public SpawnInfluencer(SpawnInfluencer source) {
/*  45 */     this.spawnShapeValue = source.spawnShapeValue.copy();
/*     */   }
/*     */ 
/*     */   
/*     */   public void init() {
/*  50 */     this.spawnShapeValue.init();
/*     */   }
/*     */ 
/*     */   
/*     */   public void allocateChannels() {
/*  55 */     this.positionChannel = (ParallelArray.FloatChannel)this.controller.particles.addChannel(ParticleChannels.Position);
/*  56 */     this.rotationChannel = (ParallelArray.FloatChannel)this.controller.particles.addChannel(ParticleChannels.Rotation3D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  61 */     this.spawnShapeValue.start();
/*     */   }
/*     */   public void activateParticles(int startIndex, int count) {
/*     */     int i;
/*     */     int c;
/*  66 */     for (i = startIndex * this.positionChannel.strideSize, c = i + count * this.positionChannel.strideSize; i < c; i += this.positionChannel.strideSize) {
/*  67 */       this.spawnShapeValue.spawn(TMP_V1, this.controller.emitter.percent);
/*  68 */       TMP_V1.mul(this.controller.transform);
/*  69 */       this.positionChannel.data[i + 0] = TMP_V1.x;
/*  70 */       this.positionChannel.data[i + 1] = TMP_V1.y;
/*  71 */       this.positionChannel.data[i + 2] = TMP_V1.z;
/*     */     } 
/*  73 */     for (i = startIndex * this.rotationChannel.strideSize, c = i + count * this.rotationChannel.strideSize; i < c; i += this.rotationChannel.strideSize) {
/*  74 */       this.controller.transform.getRotation(TMP_Q, true);
/*  75 */       this.rotationChannel.data[i + 0] = TMP_Q.x;
/*  76 */       this.rotationChannel.data[i + 1] = TMP_Q.y;
/*  77 */       this.rotationChannel.data[i + 2] = TMP_Q.z;
/*  78 */       this.rotationChannel.data[i + 3] = TMP_Q.w;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SpawnInfluencer copy() {
/*  84 */     return new SpawnInfluencer(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(Json json) {
/*  89 */     json.writeValue("spawnShape", this.spawnShapeValue, SpawnShapeValue.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public void read(Json json, JsonValue jsonData) {
/*  94 */     this.spawnShapeValue = (SpawnShapeValue)json.readValue("spawnShape", SpawnShapeValue.class, jsonData);
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(AssetManager manager, ResourceData data) {
/*  99 */     this.spawnShapeValue.save(manager, data);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(AssetManager manager, ResourceData data) {
/* 104 */     this.spawnShapeValue.load(manager, data);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\influencers\SpawnInfluencer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */