/*     */ package com.badlogic.gdx.graphics.g3d.particles;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.emitters.Emitter;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.influencers.Influencer;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.renderers.ParticleControllerRenderer;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Quaternion;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.math.collision.BoundingBox;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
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
/*     */ public class ParticleController
/*     */   implements Json.Serializable, ResourceData.Configurable
/*     */ {
/*     */   protected static final float DEFAULT_TIME_STEP = 0.016666668F;
/*     */   public String name;
/*     */   public Emitter emitter;
/*     */   public Array<Influencer> influencers;
/*     */   public ParticleControllerRenderer<?, ?> renderer;
/*     */   public ParallelArray particles;
/*     */   public ParticleChannels particleChannels;
/*     */   public Matrix4 transform;
/*     */   public Vector3 scale;
/*     */   protected BoundingBox boundingBox;
/*     */   public float deltaTime;
/*     */   public float deltaTimeSqr;
/*     */   
/*     */   public ParticleController() {
/*  71 */     this.transform = new Matrix4();
/*  72 */     this.scale = new Vector3(1.0F, 1.0F, 1.0F);
/*  73 */     this.influencers = new Array(true, 3, Influencer.class);
/*  74 */     setTimeStep(0.016666668F);
/*     */   }
/*     */   
/*     */   public ParticleController(String name, Emitter emitter, ParticleControllerRenderer<?, ?> renderer, Influencer... influencers) {
/*  78 */     this();
/*  79 */     this.name = name;
/*  80 */     this.emitter = emitter;
/*  81 */     this.renderer = renderer;
/*  82 */     this.particleChannels = new ParticleChannels();
/*  83 */     this.influencers = new Array((Object[])influencers);
/*     */   }
/*     */ 
/*     */   
/*     */   private void setTimeStep(float timeStep) {
/*  88 */     this.deltaTime = timeStep;
/*  89 */     this.deltaTimeSqr = this.deltaTime * this.deltaTime;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTransform(Matrix4 transform) {
/*  95 */     this.transform.set(transform);
/*  96 */     transform.getScale(this.scale);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTransform(float x, float y, float z, float qx, float qy, float qz, float qw, float scale) {
/* 101 */     this.transform.set(x, y, z, qx, qy, qz, qw, scale, scale, scale);
/* 102 */     this.scale.set(scale, scale, scale);
/*     */   }
/*     */ 
/*     */   
/*     */   public void rotate(Quaternion rotation) {
/* 107 */     this.transform.rotate(rotation);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotate(Vector3 axis, float angle) {
/* 114 */     this.transform.rotate(axis, angle);
/*     */   }
/*     */ 
/*     */   
/*     */   public void translate(Vector3 translation) {
/* 119 */     this.transform.translate(translation);
/*     */   }
/*     */   
/*     */   public void setTranslation(Vector3 translation) {
/* 123 */     this.transform.setTranslation(translation);
/*     */   }
/*     */ 
/*     */   
/*     */   public void scale(float scaleX, float scaleY, float scaleZ) {
/* 128 */     this.transform.scale(scaleX, scaleY, scaleZ);
/* 129 */     this.transform.getScale(this.scale);
/*     */   }
/*     */ 
/*     */   
/*     */   public void scale(Vector3 scale) {
/* 134 */     scale(scale.x, scale.y, scale.z);
/*     */   }
/*     */ 
/*     */   
/*     */   public void mul(Matrix4 transform) {
/* 139 */     this.transform.mul(transform);
/* 140 */     this.transform.getScale(this.scale);
/*     */   }
/*     */ 
/*     */   
/*     */   public void getTransform(Matrix4 transform) {
/* 145 */     transform.set(this.transform);
/*     */   }
/*     */   
/*     */   public boolean isComplete() {
/* 149 */     return this.emitter.isComplete();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() {
/* 155 */     bind();
/* 156 */     if (this.particles != null) {
/* 157 */       end();
/* 158 */       this.particleChannels.resetIds();
/*     */     } 
/* 160 */     allocateChannels(this.emitter.maxParticleCount);
/*     */     
/* 162 */     this.emitter.init();
/* 163 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 164 */       influencer.init(); }
/* 165 */      this.renderer.init();
/*     */   }
/*     */   
/*     */   protected void allocateChannels(int maxParticleCount) {
/* 169 */     this.particles = new ParallelArray(maxParticleCount);
/*     */     
/* 171 */     this.emitter.allocateChannels();
/* 172 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 173 */       influencer.allocateChannels(); }
/* 174 */      this.renderer.allocateChannels();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void bind() {
/* 179 */     this.emitter.set(this);
/* 180 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 181 */       influencer.set(this); }
/* 182 */      this.renderer.set(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 187 */     this.emitter.start();
/* 188 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 189 */       influencer.start(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void reset() {
/* 194 */     end();
/* 195 */     start();
/*     */   }
/*     */ 
/*     */   
/*     */   public void end() {
/* 200 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 201 */       influencer.end(); }
/* 202 */      this.emitter.end();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void activateParticles(int startIndex, int count) {
/* 208 */     this.emitter.activateParticles(startIndex, count);
/* 209 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 210 */       influencer.activateParticles(startIndex, count); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void killParticles(int startIndex, int count) {
/* 216 */     this.emitter.killParticles(startIndex, count);
/* 217 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 218 */       influencer.killParticles(startIndex, count); }
/*     */   
/*     */   }
/*     */   
/*     */   public void update() {
/* 223 */     update(Gdx.graphics.getDeltaTime());
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(float deltaTime) {
/* 228 */     setTimeStep(deltaTime);
/* 229 */     this.emitter.update();
/* 230 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 231 */       influencer.update(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void draw() {
/* 236 */     if (this.particles.size > 0) {
/* 237 */       this.renderer.update();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ParticleController copy() {
/* 243 */     Emitter emitter = (Emitter)this.emitter.copy();
/* 244 */     Influencer[] influencers = new Influencer[this.influencers.size];
/* 245 */     int i = 0;
/* 246 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 247 */       influencers[i++] = (Influencer)influencer.copy(); }
/*     */     
/* 249 */     return new ParticleController(new String(this.name), emitter, (ParticleControllerRenderer<?, ?>)this.renderer.copy(), influencers);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 254 */     this.emitter.dispose();
/* 255 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 256 */       influencer.dispose(); }
/*     */   
/*     */   }
/*     */   
/*     */   public BoundingBox getBoundingBox() {
/* 261 */     if (this.boundingBox == null) this.boundingBox = new BoundingBox(); 
/* 262 */     calculateBoundingBox();
/* 263 */     return this.boundingBox;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void calculateBoundingBox() {
/* 268 */     this.boundingBox.clr();
/* 269 */     ParallelArray.FloatChannel positionChannel = this.particles.<ParallelArray.FloatChannel>getChannel(ParticleChannels.Position);
/* 270 */     for (int pos = 0, c = positionChannel.strideSize * this.particles.size; pos < c; pos += positionChannel.strideSize) {
/* 271 */       this.boundingBox.ext(positionChannel.data[pos + 0], positionChannel.data[pos + 1], positionChannel.data[pos + 2]);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private <K extends Influencer> int findIndex(Class<K> type) {
/* 278 */     for (int i = 0; i < this.influencers.size; i++) {
/* 279 */       Influencer influencer = (Influencer)this.influencers.get(i);
/* 280 */       if (ClassReflection.isAssignableFrom(type, influencer.getClass())) {
/* 281 */         return i;
/*     */       }
/*     */     } 
/* 284 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public <K extends Influencer> K findInfluencer(Class<K> influencerClass) {
/* 289 */     int index = findIndex(influencerClass);
/* 290 */     return (index > -1) ? (K)this.influencers.get(index) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public <K extends Influencer> void removeInfluencer(Class<K> type) {
/* 295 */     int index = findIndex(type);
/* 296 */     if (index > -1) this.influencers.removeIndex(index);
/*     */   
/*     */   }
/*     */   
/*     */   public <K extends Influencer> boolean replaceInfluencer(Class<K> type, K newInfluencer) {
/* 301 */     int index = findIndex(type);
/* 302 */     if (index > -1) {
/* 303 */       this.influencers.insert(index, newInfluencer);
/* 304 */       this.influencers.removeIndex(index + 1);
/* 305 */       return true;
/*     */     } 
/* 307 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(Json json) {
/* 312 */     json.writeValue("name", this.name);
/* 313 */     json.writeValue("emitter", this.emitter, Emitter.class);
/* 314 */     json.writeValue("influencers", this.influencers, Array.class, Influencer.class);
/* 315 */     json.writeValue("renderer", this.renderer, ParticleControllerRenderer.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public void read(Json json, JsonValue jsonMap) {
/* 320 */     this.name = (String)json.readValue("name", String.class, jsonMap);
/* 321 */     this.emitter = (Emitter)json.readValue("emitter", Emitter.class, jsonMap);
/* 322 */     this.influencers.addAll((Array)json.readValue("influencers", Array.class, Influencer.class, jsonMap));
/* 323 */     this.renderer = (ParticleControllerRenderer<?, ?>)json.readValue("renderer", ParticleControllerRenderer.class, jsonMap);
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(AssetManager manager, ResourceData data) {
/* 328 */     this.emitter.save(manager, data);
/* 329 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 330 */       influencer.save(manager, data); }
/* 331 */      this.renderer.save(manager, data);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(AssetManager manager, ResourceData data) {
/* 336 */     this.emitter.load(manager, data);
/* 337 */     for (Array.ArrayIterator<Influencer> arrayIterator = this.influencers.iterator(); arrayIterator.hasNext(); ) { Influencer influencer = arrayIterator.next();
/* 338 */       influencer.load(manager, data); }
/* 339 */      this.renderer.load(manager, data);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\ParticleController.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */