/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.math.collision.BoundingBox;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Writer;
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
/*     */ public class ParticleEffect
/*     */   implements Disposable
/*     */ {
/*     */   private final Array<ParticleEmitter> emitters;
/*     */   private BoundingBox bounds;
/*     */   private boolean ownsTexture;
/*  41 */   protected float xSizeScale = 1.0F;
/*  42 */   protected float ySizeScale = 1.0F;
/*  43 */   protected float motionScale = 1.0F;
/*     */   
/*     */   public ParticleEffect() {
/*  46 */     this.emitters = new Array(8);
/*     */   }
/*     */   
/*     */   public ParticleEffect(ParticleEffect effect) {
/*  50 */     this.emitters = new Array(true, effect.emitters.size);
/*  51 */     for (int i = 0, n = effect.emitters.size; i < n; i++)
/*  52 */       this.emitters.add(newEmitter((ParticleEmitter)effect.emitters.get(i))); 
/*     */   }
/*     */   
/*     */   public void start() {
/*  56 */     for (int i = 0, n = this.emitters.size; i < n; i++) {
/*  57 */       ((ParticleEmitter)this.emitters.get(i)).start();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/*  63 */     reset(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset(boolean resetScaling) {
/*  70 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/*  71 */       ((ParticleEmitter)this.emitters.get(i)).reset(); 
/*  72 */     if (resetScaling && (this.xSizeScale != 1.0F || this.ySizeScale != 1.0F || this.motionScale != 1.0F)) {
/*  73 */       scaleEffect(1.0F / this.xSizeScale, 1.0F / this.ySizeScale, 1.0F / this.motionScale);
/*  74 */       this.xSizeScale = this.ySizeScale = this.motionScale = 1.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void update(float delta) {
/*  79 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/*  80 */       ((ParticleEmitter)this.emitters.get(i)).update(delta); 
/*     */   }
/*     */   
/*     */   public void draw(Batch spriteBatch) {
/*  84 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/*  85 */       ((ParticleEmitter)this.emitters.get(i)).draw(spriteBatch); 
/*     */   }
/*     */   
/*     */   public void draw(Batch spriteBatch, float delta) {
/*  89 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/*  90 */       ((ParticleEmitter)this.emitters.get(i)).draw(spriteBatch, delta); 
/*     */   }
/*     */   
/*     */   public void allowCompletion() {
/*  94 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/*  95 */       ((ParticleEmitter)this.emitters.get(i)).allowCompletion(); 
/*     */   }
/*     */   
/*     */   public boolean isComplete() {
/*  99 */     for (int i = 0, n = this.emitters.size; i < n; i++) {
/* 100 */       ParticleEmitter emitter = (ParticleEmitter)this.emitters.get(i);
/* 101 */       if (!emitter.isComplete()) return false; 
/*     */     } 
/* 103 */     return true;
/*     */   }
/*     */   
/*     */   public void setDuration(int duration) {
/* 107 */     for (int i = 0, n = this.emitters.size; i < n; i++) {
/* 108 */       ParticleEmitter emitter = (ParticleEmitter)this.emitters.get(i);
/* 109 */       emitter.setContinuous(false);
/* 110 */       emitter.duration = duration;
/* 111 */       emitter.durationTimer = 0.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setPosition(float x, float y) {
/* 116 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/* 117 */       ((ParticleEmitter)this.emitters.get(i)).setPosition(x, y); 
/*     */   }
/*     */   
/*     */   public void setFlip(boolean flipX, boolean flipY) {
/* 121 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/* 122 */       ((ParticleEmitter)this.emitters.get(i)).setFlip(flipX, flipY); 
/*     */   }
/*     */   
/*     */   public void flipY() {
/* 126 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/* 127 */       ((ParticleEmitter)this.emitters.get(i)).flipY(); 
/*     */   }
/*     */   
/*     */   public Array<ParticleEmitter> getEmitters() {
/* 131 */     return this.emitters;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParticleEmitter findEmitter(String name) {
/* 136 */     for (int i = 0, n = this.emitters.size; i < n; i++) {
/* 137 */       ParticleEmitter emitter = (ParticleEmitter)this.emitters.get(i);
/* 138 */       if (emitter.getName().equals(name)) return emitter; 
/*     */     } 
/* 140 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void preAllocateParticles() {
/* 145 */     for (Array.ArrayIterator<ParticleEmitter> arrayIterator = this.emitters.iterator(); arrayIterator.hasNext(); ) { ParticleEmitter emitter = arrayIterator.next();
/* 146 */       emitter.preAllocateParticles(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void save(Writer output) throws IOException {
/* 151 */     int index = 0;
/* 152 */     for (int i = 0, n = this.emitters.size; i < n; i++) {
/* 153 */       ParticleEmitter emitter = (ParticleEmitter)this.emitters.get(i);
/* 154 */       if (index++ > 0) output.write("\n"); 
/* 155 */       emitter.save(output);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void load(FileHandle effectFile, FileHandle imagesDir) {
/* 160 */     loadEmitters(effectFile);
/* 161 */     loadEmitterImages(imagesDir);
/*     */   }
/*     */   
/*     */   public void load(FileHandle effectFile, TextureAtlas atlas) {
/* 165 */     load(effectFile, atlas, null);
/*     */   }
/*     */   
/*     */   public void load(FileHandle effectFile, TextureAtlas atlas, String atlasPrefix) {
/* 169 */     loadEmitters(effectFile);
/* 170 */     loadEmitterImages(atlas, atlasPrefix);
/*     */   }
/*     */   
/*     */   public void loadEmitters(FileHandle effectFile) {
/* 174 */     InputStream input = effectFile.read();
/* 175 */     this.emitters.clear();
/* 176 */     BufferedReader reader = null;
/*     */     try {
/* 178 */       reader = new BufferedReader(new InputStreamReader(input), 512);
/*     */       do {
/* 180 */         ParticleEmitter emitter = newEmitter(reader);
/* 181 */         this.emitters.add(emitter);
/* 182 */       } while (reader.readLine() != null);
/*     */     }
/* 184 */     catch (IOException ex) {
/* 185 */       throw new GdxRuntimeException("Error loading effect: " + effectFile, ex);
/*     */     } finally {
/* 187 */       StreamUtils.closeQuietly(reader);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void loadEmitterImages(TextureAtlas atlas) {
/* 192 */     loadEmitterImages(atlas, null);
/*     */   }
/*     */   
/*     */   public void loadEmitterImages(TextureAtlas atlas, String atlasPrefix) {
/* 196 */     for (int i = 0, n = this.emitters.size; i < n; i++) {
/* 197 */       ParticleEmitter emitter = (ParticleEmitter)this.emitters.get(i);
/* 198 */       if ((emitter.getImagePaths()).size != 0) {
/* 199 */         Array<Sprite> sprites = new Array();
/* 200 */         for (Array.ArrayIterator<String> arrayIterator = emitter.getImagePaths().iterator(); arrayIterator.hasNext(); ) { String imagePath = arrayIterator.next();
/* 201 */           String imageName = (new File(imagePath.replace('\\', '/'))).getName();
/* 202 */           int lastDotIndex = imageName.lastIndexOf('.');
/* 203 */           if (lastDotIndex != -1) imageName = imageName.substring(0, lastDotIndex); 
/* 204 */           if (atlasPrefix != null) imageName = atlasPrefix + imageName; 
/* 205 */           Sprite sprite = atlas.createSprite(imageName);
/* 206 */           if (sprite == null) throw new IllegalArgumentException("SpriteSheet missing image: " + imageName); 
/* 207 */           sprites.add(sprite); }
/*     */         
/* 209 */         emitter.setSprites(sprites);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void loadEmitterImages(FileHandle imagesDir) {
/* 214 */     this.ownsTexture = true;
/* 215 */     ObjectMap<String, Sprite> loadedSprites = new ObjectMap(this.emitters.size);
/* 216 */     for (int i = 0, n = this.emitters.size; i < n; i++) {
/* 217 */       ParticleEmitter emitter = (ParticleEmitter)this.emitters.get(i);
/* 218 */       if ((emitter.getImagePaths()).size != 0) {
/* 219 */         Array<Sprite> sprites = new Array();
/* 220 */         for (Array.ArrayIterator<String> arrayIterator = emitter.getImagePaths().iterator(); arrayIterator.hasNext(); ) { String imagePath = arrayIterator.next();
/* 221 */           String imageName = (new File(imagePath.replace('\\', '/'))).getName();
/* 222 */           Sprite sprite = (Sprite)loadedSprites.get(imageName);
/* 223 */           if (sprite == null) {
/* 224 */             sprite = new Sprite(loadTexture(imagesDir.child(imageName)));
/* 225 */             loadedSprites.put(imageName, sprite);
/*     */           } 
/* 227 */           sprites.add(sprite); }
/*     */         
/* 229 */         emitter.setSprites(sprites);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   protected ParticleEmitter newEmitter(BufferedReader reader) throws IOException {
/* 234 */     return new ParticleEmitter(reader);
/*     */   }
/*     */   
/*     */   protected ParticleEmitter newEmitter(ParticleEmitter emitter) {
/* 238 */     return new ParticleEmitter(emitter);
/*     */   }
/*     */   
/*     */   protected Texture loadTexture(FileHandle file) {
/* 242 */     return new Texture(file, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 247 */     if (!this.ownsTexture)
/* 248 */       return;  for (int i = 0, n = this.emitters.size; i < n; i++) {
/* 249 */       ParticleEmitter emitter = (ParticleEmitter)this.emitters.get(i);
/* 250 */       for (Array.ArrayIterator<Sprite> arrayIterator = emitter.getSprites().iterator(); arrayIterator.hasNext(); ) { Sprite sprite = arrayIterator.next();
/* 251 */         sprite.getTexture().dispose(); }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingBox getBoundingBox() {
/* 258 */     if (this.bounds == null) this.bounds = new BoundingBox();
/*     */     
/* 260 */     BoundingBox bounds = this.bounds;
/* 261 */     bounds.inf();
/* 262 */     for (Array.ArrayIterator<ParticleEmitter> arrayIterator = this.emitters.iterator(); arrayIterator.hasNext(); ) { ParticleEmitter emitter = arrayIterator.next();
/* 263 */       bounds.ext(emitter.getBoundingBox()); }
/* 264 */      return bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void scaleEffect(float scaleFactor) {
/* 270 */     scaleEffect(scaleFactor, scaleFactor, scaleFactor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void scaleEffect(float scaleFactor, float motionScaleFactor) {
/* 276 */     scaleEffect(scaleFactor, scaleFactor, motionScaleFactor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void scaleEffect(float xSizeScaleFactor, float ySizeScaleFactor, float motionScaleFactor) {
/* 282 */     this.xSizeScale *= xSizeScaleFactor;
/* 283 */     this.ySizeScale *= ySizeScaleFactor;
/* 284 */     this.motionScale *= motionScaleFactor;
/* 285 */     for (Array.ArrayIterator<ParticleEmitter> arrayIterator = this.emitters.iterator(); arrayIterator.hasNext(); ) { ParticleEmitter particleEmitter = arrayIterator.next();
/* 286 */       particleEmitter.scaleSize(xSizeScaleFactor, ySizeScaleFactor);
/* 287 */       particleEmitter.scaleMotion(motionScaleFactor); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEmittersCleanUpBlendFunction(boolean cleanUpBlendFunction) {
/* 298 */     for (int i = 0, n = this.emitters.size; i < n; i++)
/* 299 */       ((ParticleEmitter)this.emitters.get(i)).setCleansUpBlendFunction(cleanUpBlendFunction); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\ParticleEffect.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */