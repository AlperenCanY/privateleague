/*      */ package com.badlogic.gdx.graphics.g2d;
/*      */ 
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.math.MathUtils;
/*      */ import com.badlogic.gdx.math.Rectangle;
/*      */ import com.badlogic.gdx.math.collision.BoundingBox;
/*      */ import com.badlogic.gdx.utils.Array;
/*      */ import java.io.BufferedReader;
/*      */ import java.io.IOException;
/*      */ import java.io.Writer;
/*      */ import java.util.Arrays;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ParticleEmitter
/*      */ {
/*      */   private static final int UPDATE_SCALE = 1;
/*      */   private static final int UPDATE_ANGLE = 2;
/*      */   private static final int UPDATE_ROTATION = 4;
/*      */   private static final int UPDATE_VELOCITY = 8;
/*      */   private static final int UPDATE_WIND = 16;
/*      */   private static final int UPDATE_GRAVITY = 32;
/*      */   private static final int UPDATE_TINT = 64;
/*      */   private static final int UPDATE_SPRITE = 128;
/*   41 */   private RangedNumericValue delayValue = new RangedNumericValue();
/*   42 */   private IndependentScaledNumericValue lifeOffsetValue = new IndependentScaledNumericValue();
/*   43 */   private RangedNumericValue durationValue = new RangedNumericValue();
/*   44 */   private IndependentScaledNumericValue lifeValue = new IndependentScaledNumericValue();
/*   45 */   private ScaledNumericValue emissionValue = new ScaledNumericValue();
/*   46 */   private ScaledNumericValue xScaleValue = new ScaledNumericValue();
/*   47 */   private ScaledNumericValue yScaleValue = new ScaledNumericValue();
/*   48 */   private ScaledNumericValue rotationValue = new ScaledNumericValue();
/*   49 */   private ScaledNumericValue velocityValue = new ScaledNumericValue();
/*   50 */   private ScaledNumericValue angleValue = new ScaledNumericValue();
/*   51 */   private ScaledNumericValue windValue = new ScaledNumericValue();
/*   52 */   private ScaledNumericValue gravityValue = new ScaledNumericValue();
/*   53 */   private ScaledNumericValue transparencyValue = new ScaledNumericValue();
/*   54 */   private GradientColorValue tintValue = new GradientColorValue();
/*   55 */   private RangedNumericValue xOffsetValue = new ScaledNumericValue();
/*   56 */   private RangedNumericValue yOffsetValue = new ScaledNumericValue();
/*   57 */   private ScaledNumericValue spawnWidthValue = new ScaledNumericValue();
/*   58 */   private ScaledNumericValue spawnHeightValue = new ScaledNumericValue();
/*   59 */   private SpawnShapeValue spawnShapeValue = new SpawnShapeValue();
/*      */   
/*      */   private RangedNumericValue[] xSizeValues;
/*      */   
/*      */   private RangedNumericValue[] ySizeValues;
/*      */   private RangedNumericValue[] motionValues;
/*      */   private float accumulator;
/*      */   private Array<Sprite> sprites;
/*   67 */   private SpriteMode spriteMode = SpriteMode.single; private Particle[] particles;
/*      */   private int minParticleCount;
/*   69 */   private int maxParticleCount = 4; private float x; private float y; private String name; private Array<String> imagePaths; private int activeCount; private boolean[] active; private boolean firstUpdate;
/*      */   private boolean flipX;
/*      */   private boolean flipY;
/*      */   private int updateFlags;
/*      */   private boolean allowCompletion;
/*      */   private BoundingBox bounds;
/*      */   private int emission;
/*      */   private int emissionDiff;
/*      */   private int emissionDelta;
/*      */   private int lifeOffset;
/*      */   private int lifeOffsetDiff;
/*      */   private int life;
/*      */   private int lifeDiff;
/*      */   private float spawnWidth;
/*      */   private float spawnWidthDiff;
/*      */   private float spawnHeight;
/*      */   private float spawnHeightDiff;
/*   86 */   public float duration = 1.0F; public float durationTimer;
/*      */   private float delay;
/*      */   private float delayTimer;
/*      */   private boolean attached;
/*      */   private boolean continuous;
/*      */   private boolean aligned;
/*      */   private boolean behind;
/*      */   private boolean additive = true;
/*      */   private boolean premultipliedAlpha = false;
/*      */   boolean cleansUpBlendFunction = true;
/*      */   
/*      */   public ParticleEmitter() {
/*   98 */     initialize();
/*      */   }
/*      */   
/*      */   public ParticleEmitter(BufferedReader reader) throws IOException {
/*  102 */     initialize();
/*  103 */     load(reader);
/*      */   }
/*      */   
/*      */   public ParticleEmitter(ParticleEmitter emitter) {
/*  107 */     this.sprites = new Array(emitter.sprites);
/*  108 */     this.name = emitter.name;
/*  109 */     this.imagePaths = new Array(emitter.imagePaths);
/*  110 */     setMaxParticleCount(emitter.maxParticleCount);
/*  111 */     this.minParticleCount = emitter.minParticleCount;
/*  112 */     this.delayValue.load(emitter.delayValue);
/*  113 */     this.durationValue.load(emitter.durationValue);
/*  114 */     this.emissionValue.load(emitter.emissionValue);
/*  115 */     this.lifeValue.load(emitter.lifeValue);
/*  116 */     this.lifeOffsetValue.load(emitter.lifeOffsetValue);
/*  117 */     this.xScaleValue.load(emitter.xScaleValue);
/*  118 */     this.yScaleValue.load(emitter.yScaleValue);
/*  119 */     this.rotationValue.load(emitter.rotationValue);
/*  120 */     this.velocityValue.load(emitter.velocityValue);
/*  121 */     this.angleValue.load(emitter.angleValue);
/*  122 */     this.windValue.load(emitter.windValue);
/*  123 */     this.gravityValue.load(emitter.gravityValue);
/*  124 */     this.transparencyValue.load(emitter.transparencyValue);
/*  125 */     this.tintValue.load(emitter.tintValue);
/*  126 */     this.xOffsetValue.load(emitter.xOffsetValue);
/*  127 */     this.yOffsetValue.load(emitter.yOffsetValue);
/*  128 */     this.spawnWidthValue.load(emitter.spawnWidthValue);
/*  129 */     this.spawnHeightValue.load(emitter.spawnHeightValue);
/*  130 */     this.spawnShapeValue.load(emitter.spawnShapeValue);
/*  131 */     this.attached = emitter.attached;
/*  132 */     this.continuous = emitter.continuous;
/*  133 */     this.aligned = emitter.aligned;
/*  134 */     this.behind = emitter.behind;
/*  135 */     this.additive = emitter.additive;
/*  136 */     this.premultipliedAlpha = emitter.premultipliedAlpha;
/*  137 */     this.cleansUpBlendFunction = emitter.cleansUpBlendFunction;
/*  138 */     this.spriteMode = emitter.spriteMode;
/*  139 */     setPosition(emitter.getX(), emitter.getY());
/*      */   }
/*      */   
/*      */   private void initialize() {
/*  143 */     this.sprites = new Array();
/*  144 */     this.imagePaths = new Array();
/*  145 */     this.durationValue.setAlwaysActive(true);
/*  146 */     this.emissionValue.setAlwaysActive(true);
/*  147 */     this.lifeValue.setAlwaysActive(true);
/*  148 */     this.xScaleValue.setAlwaysActive(true);
/*  149 */     this.transparencyValue.setAlwaysActive(true);
/*  150 */     this.spawnShapeValue.setAlwaysActive(true);
/*  151 */     this.spawnWidthValue.setAlwaysActive(true);
/*  152 */     this.spawnHeightValue.setAlwaysActive(true);
/*      */   }
/*      */   
/*      */   public void setMaxParticleCount(int maxParticleCount) {
/*  156 */     this.maxParticleCount = maxParticleCount;
/*  157 */     this.active = new boolean[maxParticleCount];
/*  158 */     this.activeCount = 0;
/*  159 */     this.particles = new Particle[maxParticleCount];
/*      */   }
/*      */   
/*      */   public void addParticle() {
/*  163 */     int activeCount = this.activeCount;
/*  164 */     if (activeCount == this.maxParticleCount)
/*  165 */       return;  boolean[] active = this.active;
/*  166 */     for (int i = 0, n = active.length; i < n; i++) {
/*  167 */       if (!active[i]) {
/*  168 */         activateParticle(i);
/*  169 */         active[i] = true;
/*  170 */         this.activeCount = activeCount + 1;
/*      */         break;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void addParticles(int count) {
/*  177 */     count = Math.min(count, this.maxParticleCount - this.activeCount);
/*  178 */     if (count == 0)
/*  179 */       return;  boolean[] active = this.active;
/*  180 */     int index = 0, n = active.length;
/*      */     
/*  182 */     for (int i = 0; i < count;) {
/*  183 */       for (; index < n; i++) {
/*  184 */         if (!active[index]) {
/*  185 */           activateParticle(index);
/*  186 */           active[index++] = true;
/*      */         } else {
/*      */           index++; continue;
/*      */         } 
/*      */       } 
/*      */     } 
/*  192 */     this.activeCount += count;
/*      */   }
/*      */   
/*      */   public void update(float delta) {
/*  196 */     this.accumulator += delta * 1000.0F;
/*  197 */     if (this.accumulator < 1.0F)
/*  198 */       return;  int deltaMillis = (int)this.accumulator;
/*  199 */     this.accumulator -= deltaMillis;
/*      */     
/*  201 */     if (this.delayTimer < this.delay) {
/*  202 */       this.delayTimer += deltaMillis;
/*      */     } else {
/*  204 */       boolean done = false;
/*  205 */       if (this.firstUpdate) {
/*  206 */         this.firstUpdate = false;
/*  207 */         addParticle();
/*      */       } 
/*      */       
/*  210 */       if (this.durationTimer < this.duration) {
/*  211 */         this.durationTimer += deltaMillis;
/*      */       }
/*  213 */       else if (!this.continuous || this.allowCompletion) {
/*  214 */         done = true;
/*      */       } else {
/*  216 */         restart();
/*      */       } 
/*      */       
/*  219 */       if (!done) {
/*  220 */         this.emissionDelta += deltaMillis;
/*  221 */         float emissionTime = this.emission + this.emissionDiff * this.emissionValue.getScale(this.durationTimer / this.duration);
/*  222 */         if (emissionTime > 0.0F) {
/*  223 */           emissionTime = 1000.0F / emissionTime;
/*  224 */           if (this.emissionDelta >= emissionTime) {
/*  225 */             int emitCount = (int)(this.emissionDelta / emissionTime);
/*  226 */             emitCount = Math.min(emitCount, this.maxParticleCount - this.activeCount);
/*  227 */             this.emissionDelta = (int)(this.emissionDelta - emitCount * emissionTime);
/*  228 */             this.emissionDelta = (int)(this.emissionDelta % emissionTime);
/*  229 */             addParticles(emitCount);
/*      */           } 
/*      */         } 
/*  232 */         if (this.activeCount < this.minParticleCount) addParticles(this.minParticleCount - this.activeCount);
/*      */       
/*      */       } 
/*      */     } 
/*  236 */     boolean[] active = this.active;
/*  237 */     int activeCount = this.activeCount;
/*  238 */     Particle[] particles = this.particles;
/*  239 */     for (int i = 0, n = active.length; i < n; i++) {
/*  240 */       if (active[i] && !updateParticle(particles[i], delta, deltaMillis)) {
/*  241 */         active[i] = false;
/*  242 */         activeCount--;
/*      */       } 
/*      */     } 
/*  245 */     this.activeCount = activeCount;
/*      */   }
/*      */   
/*      */   public void draw(Batch batch) {
/*  249 */     if (this.premultipliedAlpha) {
/*  250 */       batch.setBlendFunction(1, 771);
/*  251 */     } else if (this.additive) {
/*  252 */       batch.setBlendFunction(770, 1);
/*      */     } else {
/*  254 */       batch.setBlendFunction(770, 771);
/*      */     } 
/*  256 */     Particle[] particles = this.particles;
/*  257 */     boolean[] active = this.active;
/*      */     
/*  259 */     for (int i = 0, n = active.length; i < n; i++) {
/*  260 */       if (active[i]) particles[i].draw(batch);
/*      */     
/*      */     } 
/*  263 */     if (this.cleansUpBlendFunction && (this.additive || this.premultipliedAlpha)) {
/*  264 */       batch.setBlendFunction(770, 771);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void draw(Batch batch, float delta) {
/*  271 */     this.accumulator += delta * 1000.0F;
/*  272 */     if (this.accumulator < 1.0F) {
/*  273 */       draw(batch);
/*      */       return;
/*      */     } 
/*  276 */     int deltaMillis = (int)this.accumulator;
/*  277 */     this.accumulator -= deltaMillis;
/*      */     
/*  279 */     if (this.premultipliedAlpha) {
/*  280 */       batch.setBlendFunction(1, 771);
/*  281 */     } else if (this.additive) {
/*  282 */       batch.setBlendFunction(770, 1);
/*      */     } else {
/*  284 */       batch.setBlendFunction(770, 771);
/*      */     } 
/*      */     
/*  287 */     Particle[] particles = this.particles;
/*  288 */     boolean[] active = this.active;
/*  289 */     int activeCount = this.activeCount;
/*  290 */     for (int i = 0, n = active.length; i < n; i++) {
/*  291 */       if (active[i]) {
/*  292 */         Particle particle = particles[i];
/*  293 */         if (updateParticle(particle, delta, deltaMillis)) {
/*  294 */           particle.draw(batch);
/*      */         } else {
/*  296 */           active[i] = false;
/*  297 */           activeCount--;
/*      */         } 
/*      */       } 
/*      */     } 
/*  301 */     this.activeCount = activeCount;
/*      */     
/*  303 */     if (this.cleansUpBlendFunction && (this.additive || this.premultipliedAlpha)) {
/*  304 */       batch.setBlendFunction(770, 771);
/*      */     }
/*  306 */     if (this.delayTimer < this.delay) {
/*  307 */       this.delayTimer += deltaMillis;
/*      */       
/*      */       return;
/*      */     } 
/*  311 */     if (this.firstUpdate) {
/*  312 */       this.firstUpdate = false;
/*  313 */       addParticle();
/*      */     } 
/*      */     
/*  316 */     if (this.durationTimer < this.duration) {
/*  317 */       this.durationTimer += deltaMillis;
/*      */     } else {
/*  319 */       if (!this.continuous || this.allowCompletion)
/*  320 */         return;  restart();
/*      */     } 
/*      */     
/*  323 */     this.emissionDelta += deltaMillis;
/*  324 */     float emissionTime = this.emission + this.emissionDiff * this.emissionValue.getScale(this.durationTimer / this.duration);
/*  325 */     if (emissionTime > 0.0F) {
/*  326 */       emissionTime = 1000.0F / emissionTime;
/*  327 */       if (this.emissionDelta >= emissionTime) {
/*  328 */         int emitCount = (int)(this.emissionDelta / emissionTime);
/*  329 */         emitCount = Math.min(emitCount, this.maxParticleCount - activeCount);
/*  330 */         this.emissionDelta = (int)(this.emissionDelta - emitCount * emissionTime);
/*  331 */         this.emissionDelta = (int)(this.emissionDelta % emissionTime);
/*  332 */         addParticles(emitCount);
/*      */       } 
/*      */     } 
/*  335 */     if (activeCount < this.minParticleCount) addParticles(this.minParticleCount - activeCount); 
/*      */   }
/*      */   
/*      */   public void start() {
/*  339 */     this.firstUpdate = true;
/*  340 */     this.allowCompletion = false;
/*  341 */     restart();
/*      */   }
/*      */   
/*      */   public void reset() {
/*  345 */     this.emissionDelta = 0;
/*  346 */     this.durationTimer = this.duration;
/*  347 */     boolean[] active = this.active;
/*  348 */     for (int i = 0, n = active.length; i < n; i++)
/*  349 */       active[i] = false; 
/*  350 */     this.activeCount = 0;
/*  351 */     start();
/*      */   }
/*      */   
/*      */   private void restart() {
/*  355 */     this.delay = this.delayValue.active ? this.delayValue.newLowValue() : 0.0F;
/*  356 */     this.delayTimer = 0.0F;
/*      */     
/*  358 */     this.durationTimer -= this.duration;
/*  359 */     this.duration = this.durationValue.newLowValue();
/*      */     
/*  361 */     this.emission = (int)this.emissionValue.newLowValue();
/*  362 */     this.emissionDiff = (int)this.emissionValue.newHighValue();
/*  363 */     if (!this.emissionValue.isRelative()) this.emissionDiff -= this.emission;
/*      */     
/*  365 */     if (!this.lifeValue.independent) generateLifeValues();
/*      */     
/*  367 */     if (!this.lifeOffsetValue.independent) generateLifeOffsetValues();
/*      */     
/*  369 */     this.spawnWidth = this.spawnWidthValue.newLowValue();
/*  370 */     this.spawnWidthDiff = this.spawnWidthValue.newHighValue();
/*  371 */     if (!this.spawnWidthValue.isRelative()) this.spawnWidthDiff -= this.spawnWidth;
/*      */     
/*  373 */     this.spawnHeight = this.spawnHeightValue.newLowValue();
/*  374 */     this.spawnHeightDiff = this.spawnHeightValue.newHighValue();
/*  375 */     if (!this.spawnHeightValue.isRelative()) this.spawnHeightDiff -= this.spawnHeight;
/*      */     
/*  377 */     this.updateFlags = 0;
/*  378 */     if (this.angleValue.active && this.angleValue.timeline.length > 1) this.updateFlags |= 0x2; 
/*  379 */     if (this.velocityValue.active) this.updateFlags |= 0x8; 
/*  380 */     if (this.xScaleValue.timeline.length > 1) this.updateFlags |= 0x1; 
/*  381 */     if (this.yScaleValue.active && this.yScaleValue.timeline.length > 1) this.updateFlags |= 0x1; 
/*  382 */     if (this.rotationValue.active && this.rotationValue.timeline.length > 1) this.updateFlags |= 0x4; 
/*  383 */     if (this.windValue.active) this.updateFlags |= 0x10; 
/*  384 */     if (this.gravityValue.active) this.updateFlags |= 0x20; 
/*  385 */     if (this.tintValue.timeline.length > 1) this.updateFlags |= 0x40; 
/*  386 */     if (this.spriteMode == SpriteMode.animated) this.updateFlags |= 0x80; 
/*      */   }
/*      */   
/*      */   protected Particle newParticle(Sprite sprite) {
/*  390 */     return new Particle(sprite);
/*      */   }
/*      */   
/*      */   protected Particle[] getParticles() {
/*  394 */     return this.particles;
/*      */   }
/*      */   private void activateParticle(int index) {
/*      */     float width, height, radiusX, radiusY, scaleY, radius2;
/*  398 */     Sprite sprite = null;
/*  399 */     switch (this.spriteMode) {
/*      */       case square:
/*      */       case ellipse:
/*  402 */         sprite = (Sprite)this.sprites.first();
/*      */         break;
/*      */       case line:
/*  405 */         sprite = (Sprite)this.sprites.random();
/*      */         break;
/*      */     } 
/*      */     
/*  409 */     Particle particle = this.particles[index];
/*  410 */     if (particle == null) {
/*  411 */       this.particles[index] = particle = newParticle(sprite);
/*  412 */       particle.flip(this.flipX, this.flipY);
/*      */     } else {
/*  414 */       particle.set(sprite);
/*      */     } 
/*      */     
/*  417 */     float percent = this.durationTimer / this.duration;
/*  418 */     int updateFlags = this.updateFlags;
/*      */     
/*  420 */     if (this.lifeValue.independent) generateLifeValues();
/*      */     
/*  422 */     if (this.lifeOffsetValue.independent) generateLifeOffsetValues();
/*      */     
/*  424 */     particle.currentLife = particle.life = this.life + (int)(this.lifeDiff * this.lifeValue.getScale(percent));
/*      */     
/*  426 */     if (this.velocityValue.active) {
/*  427 */       particle.velocity = this.velocityValue.newLowValue();
/*  428 */       particle.velocityDiff = this.velocityValue.newHighValue();
/*  429 */       if (!this.velocityValue.isRelative()) particle.velocityDiff -= particle.velocity;
/*      */     
/*      */     } 
/*  432 */     particle.angle = this.angleValue.newLowValue();
/*  433 */     particle.angleDiff = this.angleValue.newHighValue();
/*  434 */     if (!this.angleValue.isRelative()) particle.angleDiff -= particle.angle; 
/*  435 */     float angle = 0.0F;
/*  436 */     if ((updateFlags & 0x2) == 0) {
/*  437 */       angle = particle.angle + particle.angleDiff * this.angleValue.getScale(0.0F);
/*  438 */       particle.angle = angle;
/*  439 */       particle.angleCos = MathUtils.cosDeg(angle);
/*  440 */       particle.angleSin = MathUtils.sinDeg(angle);
/*      */     } 
/*      */     
/*  443 */     float spriteWidth = sprite.getWidth();
/*  444 */     float spriteHeight = sprite.getHeight();
/*      */     
/*  446 */     particle.xScale = this.xScaleValue.newLowValue() / spriteWidth;
/*  447 */     particle.xScaleDiff = this.xScaleValue.newHighValue() / spriteWidth;
/*  448 */     if (!this.xScaleValue.isRelative()) particle.xScaleDiff -= particle.xScale;
/*      */     
/*  450 */     if (this.yScaleValue.active) {
/*  451 */       particle.yScale = this.yScaleValue.newLowValue() / spriteHeight;
/*  452 */       particle.yScaleDiff = this.yScaleValue.newHighValue() / spriteHeight;
/*  453 */       if (!this.yScaleValue.isRelative()) particle.yScaleDiff -= particle.yScale; 
/*  454 */       particle.setScale(particle.xScale + particle.xScaleDiff * this.xScaleValue.getScale(0.0F), particle.yScale + particle.yScaleDiff * this.yScaleValue
/*  455 */           .getScale(0.0F));
/*      */     } else {
/*  457 */       particle.setScale(particle.xScale + particle.xScaleDiff * this.xScaleValue.getScale(0.0F));
/*      */     } 
/*      */     
/*  460 */     if (this.rotationValue.active) {
/*  461 */       particle.rotation = this.rotationValue.newLowValue();
/*  462 */       particle.rotationDiff = this.rotationValue.newHighValue();
/*  463 */       if (!this.rotationValue.isRelative()) particle.rotationDiff -= particle.rotation; 
/*  464 */       float rotation = particle.rotation + particle.rotationDiff * this.rotationValue.getScale(0.0F);
/*  465 */       if (this.aligned) rotation += angle; 
/*  466 */       particle.setRotation(rotation);
/*      */     } 
/*      */     
/*  469 */     if (this.windValue.active) {
/*  470 */       particle.wind = this.windValue.newLowValue();
/*  471 */       particle.windDiff = this.windValue.newHighValue();
/*  472 */       if (!this.windValue.isRelative()) particle.windDiff -= particle.wind;
/*      */     
/*      */     } 
/*  475 */     if (this.gravityValue.active) {
/*  476 */       particle.gravity = this.gravityValue.newLowValue();
/*  477 */       particle.gravityDiff = this.gravityValue.newHighValue();
/*  478 */       if (!this.gravityValue.isRelative()) particle.gravityDiff -= particle.gravity;
/*      */     
/*      */     } 
/*  481 */     float[] color = particle.tint;
/*  482 */     if (color == null) particle.tint = color = new float[3]; 
/*  483 */     float[] temp = this.tintValue.getColor(0.0F);
/*  484 */     color[0] = temp[0];
/*  485 */     color[1] = temp[1];
/*  486 */     color[2] = temp[2];
/*      */     
/*  488 */     particle.transparency = this.transparencyValue.newLowValue();
/*  489 */     particle.transparencyDiff = this.transparencyValue.newHighValue() - particle.transparency;
/*      */ 
/*      */     
/*  492 */     float x = this.x;
/*  493 */     if (this.xOffsetValue.active) x += this.xOffsetValue.newLowValue(); 
/*  494 */     float y = this.y;
/*  495 */     if (this.yOffsetValue.active) y += this.yOffsetValue.newLowValue(); 
/*  496 */     switch (this.spawnShapeValue.shape) {
/*      */       case square:
/*  498 */         width = this.spawnWidth + this.spawnWidthDiff * this.spawnWidthValue.getScale(percent);
/*  499 */         height = this.spawnHeight + this.spawnHeightDiff * this.spawnHeightValue.getScale(percent);
/*  500 */         x += MathUtils.random(width) - width / 2.0F;
/*  501 */         y += MathUtils.random(height) - height / 2.0F;
/*      */         break;
/*      */       
/*      */       case ellipse:
/*  505 */         width = this.spawnWidth + this.spawnWidthDiff * this.spawnWidthValue.getScale(percent);
/*  506 */         height = this.spawnHeight + this.spawnHeightDiff * this.spawnHeightValue.getScale(percent);
/*  507 */         radiusX = width / 2.0F;
/*  508 */         radiusY = height / 2.0F;
/*  509 */         if (radiusX == 0.0F || radiusY == 0.0F)
/*  510 */           break;  scaleY = radiusX / radiusY;
/*  511 */         if (this.spawnShapeValue.edges) {
/*      */           float spawnAngle;
/*  513 */           switch (this.spawnShapeValue.side) {
/*      */             case square:
/*  515 */               spawnAngle = -MathUtils.random(179.0F);
/*      */               break;
/*      */             case ellipse:
/*  518 */               spawnAngle = MathUtils.random(179.0F);
/*      */               break;
/*      */             default:
/*  521 */               spawnAngle = MathUtils.random(360.0F);
/*      */               break;
/*      */           } 
/*  524 */           float cosDeg = MathUtils.cosDeg(spawnAngle);
/*  525 */           float sinDeg = MathUtils.sinDeg(spawnAngle);
/*  526 */           x += cosDeg * radiusX;
/*  527 */           y += sinDeg * radiusX / scaleY;
/*  528 */           if ((updateFlags & 0x2) == 0) {
/*  529 */             particle.angle = spawnAngle;
/*  530 */             particle.angleCos = cosDeg;
/*  531 */             particle.angleSin = sinDeg;
/*      */           }  break;
/*      */         } 
/*  534 */         radius2 = radiusX * radiusX;
/*      */         while (true) {
/*  536 */           float px = MathUtils.random(width) - radiusX;
/*  537 */           float py = MathUtils.random(width) - radiusX;
/*  538 */           if (px * px + py * py <= radius2) {
/*  539 */             x += px;
/*  540 */             y += py / scaleY;
/*      */             break;
/*      */           } 
/*      */         } 
/*      */         break;
/*      */ 
/*      */       
/*      */       case line:
/*  548 */         width = this.spawnWidth + this.spawnWidthDiff * this.spawnWidthValue.getScale(percent);
/*  549 */         height = this.spawnHeight + this.spawnHeightDiff * this.spawnHeightValue.getScale(percent);
/*  550 */         if (width != 0.0F) {
/*  551 */           float lineX = width * MathUtils.random();
/*  552 */           x += lineX;
/*  553 */           y += lineX * height / width; break;
/*      */         } 
/*  555 */         y += height * MathUtils.random();
/*      */         break;
/*      */     } 
/*      */ 
/*      */     
/*  560 */     particle.setBounds(x - spriteWidth / 2.0F, y - spriteHeight / 2.0F, spriteWidth, spriteHeight);
/*      */     
/*  562 */     int offsetTime = (int)(this.lifeOffset + this.lifeOffsetDiff * this.lifeOffsetValue.getScale(percent));
/*  563 */     if (offsetTime > 0) {
/*  564 */       if (offsetTime >= particle.currentLife) offsetTime = particle.currentLife - 1; 
/*  565 */       updateParticle(particle, offsetTime / 1000.0F, offsetTime);
/*      */     } 
/*      */   }
/*      */   private boolean updateParticle(Particle particle, float delta, int deltaMillis) {
/*      */     float[] color;
/*  570 */     int life = particle.currentLife - deltaMillis;
/*  571 */     if (life <= 0) return false; 
/*  572 */     particle.currentLife = life;
/*      */     
/*  574 */     float percent = 1.0F - particle.currentLife / particle.life;
/*  575 */     int updateFlags = this.updateFlags;
/*      */     
/*  577 */     if ((updateFlags & 0x1) != 0) {
/*  578 */       if (this.yScaleValue.active) {
/*  579 */         particle.setScale(particle.xScale + particle.xScaleDiff * this.xScaleValue.getScale(percent), particle.yScale + particle.yScaleDiff * this.yScaleValue
/*  580 */             .getScale(percent));
/*      */       } else {
/*  582 */         particle.setScale(particle.xScale + particle.xScaleDiff * this.xScaleValue.getScale(percent));
/*      */       } 
/*      */     }
/*      */     
/*  586 */     if ((updateFlags & 0x8) != 0) {
/*  587 */       float velocityX, velocityY, velocity = (particle.velocity + particle.velocityDiff * this.velocityValue.getScale(percent)) * delta;
/*      */ 
/*      */       
/*  590 */       if ((updateFlags & 0x2) != 0) {
/*  591 */         float angle = particle.angle + particle.angleDiff * this.angleValue.getScale(percent);
/*  592 */         velocityX = velocity * MathUtils.cosDeg(angle);
/*  593 */         velocityY = velocity * MathUtils.sinDeg(angle);
/*  594 */         if ((updateFlags & 0x4) != 0) {
/*  595 */           float rotation = particle.rotation + particle.rotationDiff * this.rotationValue.getScale(percent);
/*  596 */           if (this.aligned) rotation += angle; 
/*  597 */           particle.setRotation(rotation);
/*      */         } 
/*      */       } else {
/*  600 */         velocityX = velocity * particle.angleCos;
/*  601 */         velocityY = velocity * particle.angleSin;
/*  602 */         if (this.aligned || (updateFlags & 0x4) != 0) {
/*  603 */           float rotation = particle.rotation + particle.rotationDiff * this.rotationValue.getScale(percent);
/*  604 */           if (this.aligned) rotation += particle.angle; 
/*  605 */           particle.setRotation(rotation);
/*      */         } 
/*      */       } 
/*      */       
/*  609 */       if ((updateFlags & 0x10) != 0) {
/*  610 */         velocityX += (particle.wind + particle.windDiff * this.windValue.getScale(percent)) * delta;
/*      */       }
/*  612 */       if ((updateFlags & 0x20) != 0) {
/*  613 */         velocityY += (particle.gravity + particle.gravityDiff * this.gravityValue.getScale(percent)) * delta;
/*      */       }
/*  615 */       particle.translate(velocityX, velocityY);
/*      */     }
/*  617 */     else if ((updateFlags & 0x4) != 0) {
/*  618 */       particle.setRotation(particle.rotation + particle.rotationDiff * this.rotationValue.getScale(percent));
/*      */     } 
/*      */ 
/*      */     
/*  622 */     if ((updateFlags & 0x40) != 0) {
/*  623 */       color = this.tintValue.getColor(percent);
/*      */     } else {
/*  625 */       color = particle.tint;
/*      */     } 
/*  627 */     if (this.premultipliedAlpha) {
/*  628 */       float alphaMultiplier = this.additive ? 0.0F : 1.0F;
/*  629 */       float a = particle.transparency + particle.transparencyDiff * this.transparencyValue.getScale(percent);
/*  630 */       particle.setColor(color[0] * a, color[1] * a, color[2] * a, a * alphaMultiplier);
/*      */     } else {
/*  632 */       particle.setColor(color[0], color[1], color[2], particle.transparency + particle.transparencyDiff * this.transparencyValue
/*  633 */           .getScale(percent));
/*      */     } 
/*      */     
/*  636 */     if ((updateFlags & 0x80) != 0) {
/*  637 */       int frame = Math.min((int)(percent * this.sprites.size), this.sprites.size - 1);
/*  638 */       if (particle.frame != frame) {
/*  639 */         Sprite sprite = (Sprite)this.sprites.get(frame);
/*  640 */         float prevSpriteWidth = particle.getWidth();
/*  641 */         float prevSpriteHeight = particle.getHeight();
/*  642 */         particle.setRegion(sprite);
/*  643 */         particle.setSize(sprite.getWidth(), sprite.getHeight());
/*  644 */         particle.setOrigin(sprite.getOriginX(), sprite.getOriginY());
/*  645 */         particle.translate((prevSpriteWidth - sprite.getWidth()) / 2.0F, (prevSpriteHeight - sprite.getHeight()) / 2.0F);
/*  646 */         particle.frame = frame;
/*      */       } 
/*      */     } 
/*      */     
/*  650 */     return true;
/*      */   }
/*      */   
/*      */   private void generateLifeValues() {
/*  654 */     this.life = (int)this.lifeValue.newLowValue();
/*  655 */     this.lifeDiff = (int)this.lifeValue.newHighValue();
/*  656 */     if (!this.lifeValue.isRelative()) this.lifeDiff -= this.life; 
/*      */   }
/*      */   
/*      */   private void generateLifeOffsetValues() {
/*  660 */     this.lifeOffset = this.lifeOffsetValue.active ? (int)this.lifeOffsetValue.newLowValue() : 0;
/*  661 */     this.lifeOffsetDiff = (int)this.lifeOffsetValue.newHighValue();
/*  662 */     if (!this.lifeOffsetValue.isRelative()) this.lifeOffsetDiff -= this.lifeOffset; 
/*      */   }
/*      */   
/*      */   public void setPosition(float x, float y) {
/*  666 */     if (this.attached) {
/*  667 */       float xAmount = x - this.x;
/*  668 */       float yAmount = y - this.y;
/*  669 */       boolean[] active = this.active;
/*  670 */       for (int i = 0, n = active.length; i < n; i++) {
/*  671 */         if (active[i]) this.particles[i].translate(xAmount, yAmount); 
/*      */       } 
/*  673 */     }  this.x = x;
/*  674 */     this.y = y;
/*      */   }
/*      */   
/*      */   public void setSprites(Array<Sprite> sprites) {
/*  678 */     this.sprites = sprites;
/*  679 */     if (sprites.size == 0)
/*  680 */       return;  for (int i = 0, n = this.particles.length; i < n; i++) {
/*  681 */       float percent; Particle particle = this.particles[i];
/*  682 */       if (particle == null)
/*  683 */         break;  Sprite sprite = null;
/*  684 */       switch (this.spriteMode) {
/*      */         case square:
/*  686 */           sprite = (Sprite)sprites.first();
/*      */           break;
/*      */         case line:
/*  689 */           sprite = (Sprite)sprites.random();
/*      */           break;
/*      */         case ellipse:
/*  692 */           percent = 1.0F - particle.currentLife / particle.life;
/*  693 */           particle.frame = Math.min((int)(percent * sprites.size), sprites.size - 1);
/*  694 */           sprite = (Sprite)sprites.get(particle.frame);
/*      */           break;
/*      */       } 
/*  697 */       particle.setRegion(sprite);
/*  698 */       particle.setOrigin(sprite.getOriginX(), sprite.getOriginY());
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setSpriteMode(SpriteMode spriteMode) {
/*  703 */     this.spriteMode = spriteMode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preAllocateParticles() {
/*  711 */     if (this.sprites.isEmpty())
/*  712 */       throw new IllegalStateException("ParticleEmitter.setSprites() must have been called before preAllocateParticles()"); 
/*  713 */     for (int index = 0; index < this.particles.length; index++) {
/*  714 */       Particle particle = this.particles[index];
/*  715 */       if (particle == null) {
/*  716 */         this.particles[index] = particle = newParticle((Sprite)this.sprites.first());
/*  717 */         particle.flip(this.flipX, this.flipY);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void allowCompletion() {
/*  726 */     this.allowCompletion = true;
/*  727 */     this.durationTimer = this.duration;
/*      */   }
/*      */   
/*      */   public Array<Sprite> getSprites() {
/*  731 */     return this.sprites;
/*      */   }
/*      */   
/*      */   public SpriteMode getSpriteMode() {
/*  735 */     return this.spriteMode;
/*      */   }
/*      */   
/*      */   public String getName() {
/*  739 */     return this.name;
/*      */   }
/*      */   
/*      */   public void setName(String name) {
/*  743 */     this.name = name;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getLife() {
/*  747 */     return this.lifeValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getXScale() {
/*  751 */     return this.xScaleValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getYScale() {
/*  755 */     return this.yScaleValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getRotation() {
/*  759 */     return this.rotationValue;
/*      */   }
/*      */   
/*      */   public GradientColorValue getTint() {
/*  763 */     return this.tintValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getVelocity() {
/*  767 */     return this.velocityValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getWind() {
/*  771 */     return this.windValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getGravity() {
/*  775 */     return this.gravityValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getAngle() {
/*  779 */     return this.angleValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getEmission() {
/*  783 */     return this.emissionValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getTransparency() {
/*  787 */     return this.transparencyValue;
/*      */   }
/*      */   
/*      */   public RangedNumericValue getDuration() {
/*  791 */     return this.durationValue;
/*      */   }
/*      */   
/*      */   public RangedNumericValue getDelay() {
/*  795 */     return this.delayValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getLifeOffset() {
/*  799 */     return this.lifeOffsetValue;
/*      */   }
/*      */   
/*      */   public RangedNumericValue getXOffsetValue() {
/*  803 */     return this.xOffsetValue;
/*      */   }
/*      */   
/*      */   public RangedNumericValue getYOffsetValue() {
/*  807 */     return this.yOffsetValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getSpawnWidth() {
/*  811 */     return this.spawnWidthValue;
/*      */   }
/*      */   
/*      */   public ScaledNumericValue getSpawnHeight() {
/*  815 */     return this.spawnHeightValue;
/*      */   }
/*      */   
/*      */   public SpawnShapeValue getSpawnShape() {
/*  819 */     return this.spawnShapeValue;
/*      */   }
/*      */   
/*      */   public boolean isAttached() {
/*  823 */     return this.attached;
/*      */   }
/*      */   
/*      */   public void setAttached(boolean attached) {
/*  827 */     this.attached = attached;
/*      */   }
/*      */   
/*      */   public boolean isContinuous() {
/*  831 */     return this.continuous;
/*      */   }
/*      */   
/*      */   public void setContinuous(boolean continuous) {
/*  835 */     this.continuous = continuous;
/*      */   }
/*      */   
/*      */   public boolean isAligned() {
/*  839 */     return this.aligned;
/*      */   }
/*      */   
/*      */   public void setAligned(boolean aligned) {
/*  843 */     this.aligned = aligned;
/*      */   }
/*      */   
/*      */   public boolean isAdditive() {
/*  847 */     return this.additive;
/*      */   }
/*      */   
/*      */   public void setAdditive(boolean additive) {
/*  851 */     this.additive = additive;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean cleansUpBlendFunction() {
/*  857 */     return this.cleansUpBlendFunction;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCleansUpBlendFunction(boolean cleansUpBlendFunction) {
/*  869 */     this.cleansUpBlendFunction = cleansUpBlendFunction;
/*      */   }
/*      */   
/*      */   public boolean isBehind() {
/*  873 */     return this.behind;
/*      */   }
/*      */   
/*      */   public void setBehind(boolean behind) {
/*  877 */     this.behind = behind;
/*      */   }
/*      */   
/*      */   public boolean isPremultipliedAlpha() {
/*  881 */     return this.premultipliedAlpha;
/*      */   }
/*      */   
/*      */   public void setPremultipliedAlpha(boolean premultipliedAlpha) {
/*  885 */     this.premultipliedAlpha = premultipliedAlpha;
/*      */   }
/*      */   
/*      */   public int getMinParticleCount() {
/*  889 */     return this.minParticleCount;
/*      */   }
/*      */   
/*      */   public void setMinParticleCount(int minParticleCount) {
/*  893 */     this.minParticleCount = minParticleCount;
/*      */   }
/*      */   
/*      */   public int getMaxParticleCount() {
/*  897 */     return this.maxParticleCount;
/*      */   }
/*      */   
/*      */   public boolean isComplete() {
/*  901 */     if (this.continuous && !this.allowCompletion) return false; 
/*  902 */     if (this.delayTimer < this.delay) return false; 
/*  903 */     return (this.durationTimer >= this.duration && this.activeCount == 0);
/*      */   }
/*      */   
/*      */   public float getPercentComplete() {
/*  907 */     if (this.delayTimer < this.delay) return 0.0F; 
/*  908 */     return Math.min(1.0F, this.durationTimer / this.duration);
/*      */   }
/*      */   
/*      */   public float getX() {
/*  912 */     return this.x;
/*      */   }
/*      */   
/*      */   public float getY() {
/*  916 */     return this.y;
/*      */   }
/*      */   
/*      */   public int getActiveCount() {
/*  920 */     return this.activeCount;
/*      */   }
/*      */   
/*      */   public Array<String> getImagePaths() {
/*  924 */     return this.imagePaths;
/*      */   }
/*      */   
/*      */   public void setImagePaths(Array<String> imagePaths) {
/*  928 */     this.imagePaths = imagePaths;
/*      */   }
/*      */   
/*      */   public void setFlip(boolean flipX, boolean flipY) {
/*  932 */     this.flipX = flipX;
/*  933 */     this.flipY = flipY;
/*  934 */     if (this.particles == null)
/*  935 */       return;  for (int i = 0, n = this.particles.length; i < n; i++) {
/*  936 */       Particle particle = this.particles[i];
/*  937 */       if (particle != null) particle.flip(flipX, flipY); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void flipY() {
/*  942 */     this.angleValue.setHigh(-this.angleValue.getHighMin(), -this.angleValue.getHighMax());
/*  943 */     this.angleValue.setLow(-this.angleValue.getLowMin(), -this.angleValue.getLowMax());
/*      */     
/*  945 */     this.gravityValue.setHigh(-this.gravityValue.getHighMin(), -this.gravityValue.getHighMax());
/*  946 */     this.gravityValue.setLow(-this.gravityValue.getLowMin(), -this.gravityValue.getLowMax());
/*      */     
/*  948 */     this.windValue.setHigh(-this.windValue.getHighMin(), -this.windValue.getHighMax());
/*  949 */     this.windValue.setLow(-this.windValue.getLowMin(), -this.windValue.getLowMax());
/*      */     
/*  951 */     this.rotationValue.setHigh(-this.rotationValue.getHighMin(), -this.rotationValue.getHighMax());
/*  952 */     this.rotationValue.setLow(-this.rotationValue.getLowMin(), -this.rotationValue.getLowMax());
/*      */     
/*  954 */     this.yOffsetValue.setLow(-this.yOffsetValue.getLowMin(), -this.yOffsetValue.getLowMax());
/*      */   }
/*      */ 
/*      */   
/*      */   public BoundingBox getBoundingBox() {
/*  959 */     if (this.bounds == null) this.bounds = new BoundingBox();
/*      */     
/*  961 */     Particle[] particles = this.particles;
/*  962 */     boolean[] active = this.active;
/*  963 */     BoundingBox bounds = this.bounds;
/*      */     
/*  965 */     bounds.inf();
/*  966 */     for (int i = 0, n = active.length; i < n; i++) {
/*  967 */       if (active[i]) {
/*  968 */         Rectangle r = particles[i].getBoundingRectangle();
/*  969 */         bounds.ext(r.x, r.y, 0.0F);
/*  970 */         bounds.ext(r.x + r.width, r.y + r.height, 0.0F);
/*      */       } 
/*      */     } 
/*  973 */     return bounds;
/*      */   }
/*      */   
/*      */   protected RangedNumericValue[] getXSizeValues() {
/*  977 */     if (this.xSizeValues == null) {
/*  978 */       this.xSizeValues = new RangedNumericValue[3];
/*  979 */       this.xSizeValues[0] = this.xScaleValue;
/*  980 */       this.xSizeValues[1] = this.spawnWidthValue;
/*  981 */       this.xSizeValues[2] = this.xOffsetValue;
/*      */     } 
/*  983 */     return this.xSizeValues;
/*      */   }
/*      */   
/*      */   protected RangedNumericValue[] getYSizeValues() {
/*  987 */     if (this.ySizeValues == null) {
/*  988 */       this.ySizeValues = new RangedNumericValue[3];
/*  989 */       this.ySizeValues[0] = this.yScaleValue;
/*  990 */       this.ySizeValues[1] = this.spawnHeightValue;
/*  991 */       this.ySizeValues[2] = this.yOffsetValue;
/*      */     } 
/*  993 */     return this.ySizeValues;
/*      */   }
/*      */   
/*      */   protected RangedNumericValue[] getMotionValues() {
/*  997 */     if (this.motionValues == null) {
/*  998 */       this.motionValues = new RangedNumericValue[3];
/*  999 */       this.motionValues[0] = this.velocityValue;
/* 1000 */       this.motionValues[1] = this.windValue;
/* 1001 */       this.motionValues[2] = this.gravityValue;
/*      */     } 
/* 1003 */     return this.motionValues;
/*      */   }
/*      */ 
/*      */   
/*      */   public void scaleSize(float scale) {
/* 1008 */     if (scale == 1.0F)
/* 1009 */       return;  scaleSize(scale, scale);
/*      */   }
/*      */ 
/*      */   
/*      */   public void scaleSize(float scaleX, float scaleY) {
/* 1014 */     if (scaleX == 1.0F && scaleY == 1.0F)
/* 1015 */       return;  for (RangedNumericValue value : getXSizeValues())
/* 1016 */       value.scale(scaleX); 
/* 1017 */     for (RangedNumericValue value : getYSizeValues()) {
/* 1018 */       value.scale(scaleY);
/*      */     }
/*      */   }
/*      */   
/*      */   public void scaleMotion(float scale) {
/* 1023 */     if (scale == 1.0F)
/* 1024 */       return;  for (RangedNumericValue value : getMotionValues()) {
/* 1025 */       value.scale(scale);
/*      */     }
/*      */   }
/*      */   
/*      */   public void matchSize(ParticleEmitter template) {
/* 1030 */     matchXSize(template);
/* 1031 */     matchYSize(template);
/*      */   }
/*      */ 
/*      */   
/*      */   public void matchXSize(ParticleEmitter template) {
/* 1036 */     RangedNumericValue[] values = getXSizeValues();
/* 1037 */     RangedNumericValue[] templateValues = template.getXSizeValues();
/* 1038 */     for (int i = 0; i < values.length; i++) {
/* 1039 */       values[i].set(templateValues[i]);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void matchYSize(ParticleEmitter template) {
/* 1045 */     RangedNumericValue[] values = getYSizeValues();
/* 1046 */     RangedNumericValue[] templateValues = template.getYSizeValues();
/* 1047 */     for (int i = 0; i < values.length; i++) {
/* 1048 */       values[i].set(templateValues[i]);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void matchMotion(ParticleEmitter template) {
/* 1054 */     RangedNumericValue[] values = getMotionValues();
/* 1055 */     RangedNumericValue[] templateValues = template.getMotionValues();
/* 1056 */     for (int i = 0; i < values.length; i++) {
/* 1057 */       values[i].set(templateValues[i]);
/*      */     }
/*      */   }
/*      */   
/*      */   public void save(Writer output) throws IOException {
/* 1062 */     output.write(this.name + "\n");
/* 1063 */     output.write("- Delay -\n");
/* 1064 */     this.delayValue.save(output);
/* 1065 */     output.write("- Duration - \n");
/* 1066 */     this.durationValue.save(output);
/* 1067 */     output.write("- Count - \n");
/* 1068 */     output.write("min: " + this.minParticleCount + "\n");
/* 1069 */     output.write("max: " + this.maxParticleCount + "\n");
/* 1070 */     output.write("- Emission - \n");
/* 1071 */     this.emissionValue.save(output);
/* 1072 */     output.write("- Life - \n");
/* 1073 */     this.lifeValue.save(output);
/* 1074 */     output.write("- Life Offset - \n");
/* 1075 */     this.lifeOffsetValue.save(output);
/* 1076 */     output.write("- X Offset - \n");
/* 1077 */     this.xOffsetValue.save(output);
/* 1078 */     output.write("- Y Offset - \n");
/* 1079 */     this.yOffsetValue.save(output);
/* 1080 */     output.write("- Spawn Shape - \n");
/* 1081 */     this.spawnShapeValue.save(output);
/* 1082 */     output.write("- Spawn Width - \n");
/* 1083 */     this.spawnWidthValue.save(output);
/* 1084 */     output.write("- Spawn Height - \n");
/* 1085 */     this.spawnHeightValue.save(output);
/* 1086 */     output.write("- X Scale - \n");
/* 1087 */     this.xScaleValue.save(output);
/* 1088 */     output.write("- Y Scale - \n");
/* 1089 */     this.yScaleValue.save(output);
/* 1090 */     output.write("- Velocity - \n");
/* 1091 */     this.velocityValue.save(output);
/* 1092 */     output.write("- Angle - \n");
/* 1093 */     this.angleValue.save(output);
/* 1094 */     output.write("- Rotation - \n");
/* 1095 */     this.rotationValue.save(output);
/* 1096 */     output.write("- Wind - \n");
/* 1097 */     this.windValue.save(output);
/* 1098 */     output.write("- Gravity - \n");
/* 1099 */     this.gravityValue.save(output);
/* 1100 */     output.write("- Tint - \n");
/* 1101 */     this.tintValue.save(output);
/* 1102 */     output.write("- Transparency - \n");
/* 1103 */     this.transparencyValue.save(output);
/* 1104 */     output.write("- Options - \n");
/* 1105 */     output.write("attached: " + this.attached + "\n");
/* 1106 */     output.write("continuous: " + this.continuous + "\n");
/* 1107 */     output.write("aligned: " + this.aligned + "\n");
/* 1108 */     output.write("additive: " + this.additive + "\n");
/* 1109 */     output.write("behind: " + this.behind + "\n");
/* 1110 */     output.write("premultipliedAlpha: " + this.premultipliedAlpha + "\n");
/* 1111 */     output.write("spriteMode: " + this.spriteMode.toString() + "\n");
/* 1112 */     output.write("- Image Paths -\n");
/* 1113 */     for (Array.ArrayIterator<String> arrayIterator = this.imagePaths.iterator(); arrayIterator.hasNext(); ) { String imagePath = arrayIterator.next();
/* 1114 */       output.write(imagePath + "\n"); }
/*      */     
/* 1116 */     output.write("\n");
/*      */   }
/*      */   
/*      */   public void load(BufferedReader reader) throws IOException {
/*      */     try {
/* 1121 */       this.name = readString(reader, "name");
/* 1122 */       reader.readLine();
/* 1123 */       this.delayValue.load(reader);
/* 1124 */       reader.readLine();
/* 1125 */       this.durationValue.load(reader);
/* 1126 */       reader.readLine();
/* 1127 */       setMinParticleCount(readInt(reader, "minParticleCount"));
/* 1128 */       setMaxParticleCount(readInt(reader, "maxParticleCount"));
/* 1129 */       reader.readLine();
/* 1130 */       this.emissionValue.load(reader);
/* 1131 */       reader.readLine();
/* 1132 */       this.lifeValue.load(reader);
/* 1133 */       reader.readLine();
/* 1134 */       this.lifeOffsetValue.load(reader);
/* 1135 */       reader.readLine();
/* 1136 */       this.xOffsetValue.load(reader);
/* 1137 */       reader.readLine();
/* 1138 */       this.yOffsetValue.load(reader);
/* 1139 */       reader.readLine();
/* 1140 */       this.spawnShapeValue.load(reader);
/* 1141 */       reader.readLine();
/* 1142 */       this.spawnWidthValue.load(reader);
/* 1143 */       reader.readLine();
/* 1144 */       this.spawnHeightValue.load(reader);
/* 1145 */       String line = reader.readLine();
/* 1146 */       if (line.trim().equals("- Scale -")) {
/* 1147 */         this.xScaleValue.load(reader);
/* 1148 */         this.yScaleValue.setActive(false);
/*      */       } else {
/* 1150 */         this.xScaleValue.load(reader);
/* 1151 */         reader.readLine();
/* 1152 */         this.yScaleValue.load(reader);
/*      */       } 
/* 1154 */       reader.readLine();
/* 1155 */       this.velocityValue.load(reader);
/* 1156 */       reader.readLine();
/* 1157 */       this.angleValue.load(reader);
/* 1158 */       reader.readLine();
/* 1159 */       this.rotationValue.load(reader);
/* 1160 */       reader.readLine();
/* 1161 */       this.windValue.load(reader);
/* 1162 */       reader.readLine();
/* 1163 */       this.gravityValue.load(reader);
/* 1164 */       reader.readLine();
/* 1165 */       this.tintValue.load(reader);
/* 1166 */       reader.readLine();
/* 1167 */       this.transparencyValue.load(reader);
/* 1168 */       reader.readLine();
/* 1169 */       this.attached = readBoolean(reader, "attached");
/* 1170 */       this.continuous = readBoolean(reader, "continuous");
/* 1171 */       this.aligned = readBoolean(reader, "aligned");
/* 1172 */       this.additive = readBoolean(reader, "additive");
/* 1173 */       this.behind = readBoolean(reader, "behind");
/*      */ 
/*      */       
/* 1176 */       line = reader.readLine();
/* 1177 */       if (line.startsWith("premultipliedAlpha")) {
/* 1178 */         this.premultipliedAlpha = readBoolean(line);
/* 1179 */         line = reader.readLine();
/*      */       } 
/* 1181 */       if (line.startsWith("spriteMode")) {
/* 1182 */         this.spriteMode = SpriteMode.valueOf(readString(line));
/* 1183 */         line = reader.readLine();
/*      */       } 
/*      */       
/* 1186 */       Array<String> imagePaths = new Array();
/* 1187 */       while ((line = reader.readLine()) != null && !line.isEmpty()) {
/* 1188 */         imagePaths.add(line);
/*      */       }
/* 1190 */       setImagePaths(imagePaths);
/* 1191 */     } catch (RuntimeException ex) {
/* 1192 */       if (this.name == null) throw ex; 
/* 1193 */       throw new RuntimeException("Error parsing emitter: " + this.name, ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   static String readString(String line) throws IOException {
/* 1198 */     return line.substring(line.indexOf(":") + 1).trim();
/*      */   }
/*      */   
/*      */   static String readString(BufferedReader reader, String name) throws IOException {
/* 1202 */     String line = reader.readLine();
/* 1203 */     if (line == null) throw new IOException("Missing value: " + name); 
/* 1204 */     return readString(line);
/*      */   }
/*      */   
/*      */   static boolean readBoolean(String line) throws IOException {
/* 1208 */     return Boolean.parseBoolean(readString(line));
/*      */   }
/*      */   
/*      */   static boolean readBoolean(BufferedReader reader, String name) throws IOException {
/* 1212 */     return Boolean.parseBoolean(readString(reader, name));
/*      */   }
/*      */   
/*      */   static int readInt(BufferedReader reader, String name) throws IOException {
/* 1216 */     return Integer.parseInt(readString(reader, name));
/*      */   }
/*      */   
/*      */   static float readFloat(BufferedReader reader, String name) throws IOException {
/* 1220 */     return Float.parseFloat(readString(reader, name));
/*      */   }
/*      */   
/*      */   public static class Particle
/*      */     extends Sprite {
/*      */     protected int life;
/*      */     protected int currentLife;
/*      */     protected float xScale;
/*      */     protected float xScaleDiff;
/*      */     protected float yScale;
/*      */     protected float yScaleDiff;
/*      */     protected float rotation;
/*      */     protected float rotationDiff;
/*      */     protected float velocity;
/*      */     protected float velocityDiff;
/*      */     protected float angle;
/*      */     
/*      */     public Particle(Sprite sprite) {
/* 1238 */       super(sprite);
/*      */     }
/*      */     protected float angleDiff; protected float angleCos; protected float angleSin; protected float transparency; protected float transparencyDiff; protected float wind; protected float windDiff; protected float gravity; protected float gravityDiff; protected float[] tint;
/*      */     protected int frame; }
/*      */   
/*      */   public static class ParticleValue { boolean active;
/*      */     boolean alwaysActive;
/*      */     
/*      */     public void setAlwaysActive(boolean alwaysActive) {
/* 1247 */       this.alwaysActive = alwaysActive;
/*      */     }
/*      */     
/*      */     public boolean isAlwaysActive() {
/* 1251 */       return this.alwaysActive;
/*      */     }
/*      */     
/*      */     public boolean isActive() {
/* 1255 */       return (this.alwaysActive || this.active);
/*      */     }
/*      */     
/*      */     public void setActive(boolean active) {
/* 1259 */       this.active = active;
/*      */     }
/*      */     
/*      */     public void save(Writer output) throws IOException {
/* 1263 */       if (!this.alwaysActive) {
/* 1264 */         output.write("active: " + this.active + "\n");
/*      */       } else {
/* 1266 */         this.active = true;
/*      */       } 
/*      */     }
/*      */     public void load(BufferedReader reader) throws IOException {
/* 1270 */       if (!this.alwaysActive) {
/* 1271 */         this.active = ParticleEmitter.readBoolean(reader, "active");
/*      */       } else {
/* 1273 */         this.active = true;
/*      */       } 
/*      */     }
/*      */     public void load(ParticleValue value) {
/* 1277 */       this.active = value.active;
/* 1278 */       this.alwaysActive = value.alwaysActive;
/*      */     } }
/*      */ 
/*      */   
/*      */   public static class NumericValue extends ParticleValue {
/*      */     private float value;
/*      */     
/*      */     public float getValue() {
/* 1286 */       return this.value;
/*      */     }
/*      */     
/*      */     public void setValue(float value) {
/* 1290 */       this.value = value;
/*      */     }
/*      */     
/*      */     public void save(Writer output) throws IOException {
/* 1294 */       super.save(output);
/* 1295 */       if (!this.active)
/* 1296 */         return;  output.write("value: " + this.value + "\n");
/*      */     }
/*      */     
/*      */     public void load(BufferedReader reader) throws IOException {
/* 1300 */       super.load(reader);
/* 1301 */       if (!this.active)
/* 1302 */         return;  this.value = ParticleEmitter.readFloat(reader, "value");
/*      */     }
/*      */     
/*      */     public void load(NumericValue value) {
/* 1306 */       load(value);
/* 1307 */       this.value = value.value;
/*      */     } }
/*      */   
/*      */   public static class RangedNumericValue extends ParticleValue {
/*      */     private float lowMin;
/*      */     private float lowMax;
/*      */     
/*      */     public float newLowValue() {
/* 1315 */       return this.lowMin + (this.lowMax - this.lowMin) * MathUtils.random();
/*      */     }
/*      */     
/*      */     public void setLow(float value) {
/* 1319 */       this.lowMin = value;
/* 1320 */       this.lowMax = value;
/*      */     }
/*      */     
/*      */     public void setLow(float min, float max) {
/* 1324 */       this.lowMin = min;
/* 1325 */       this.lowMax = max;
/*      */     }
/*      */     
/*      */     public float getLowMin() {
/* 1329 */       return this.lowMin;
/*      */     }
/*      */     
/*      */     public void setLowMin(float lowMin) {
/* 1333 */       this.lowMin = lowMin;
/*      */     }
/*      */     
/*      */     public float getLowMax() {
/* 1337 */       return this.lowMax;
/*      */     }
/*      */     
/*      */     public void setLowMax(float lowMax) {
/* 1341 */       this.lowMax = lowMax;
/*      */     }
/*      */ 
/*      */     
/*      */     public void scale(float scale) {
/* 1346 */       this.lowMin *= scale;
/* 1347 */       this.lowMax *= scale;
/*      */     }
/*      */     
/*      */     public void set(RangedNumericValue value) {
/* 1351 */       this.lowMin = value.lowMin;
/* 1352 */       this.lowMax = value.lowMax;
/*      */     }
/*      */     
/*      */     public void save(Writer output) throws IOException {
/* 1356 */       super.save(output);
/* 1357 */       if (!this.active)
/* 1358 */         return;  output.write("lowMin: " + this.lowMin + "\n");
/* 1359 */       output.write("lowMax: " + this.lowMax + "\n");
/*      */     }
/*      */     
/*      */     public void load(BufferedReader reader) throws IOException {
/* 1363 */       super.load(reader);
/* 1364 */       if (!this.active)
/* 1365 */         return;  this.lowMin = ParticleEmitter.readFloat(reader, "lowMin");
/* 1366 */       this.lowMax = ParticleEmitter.readFloat(reader, "lowMax");
/*      */     }
/*      */     
/*      */     public void load(RangedNumericValue value) {
/* 1370 */       load(value);
/* 1371 */       this.lowMax = value.lowMax;
/* 1372 */       this.lowMin = value.lowMin;
/*      */     }
/*      */   }
/*      */   
/*      */   public static class ScaledNumericValue extends RangedNumericValue {
/* 1377 */     private float[] scaling = new float[] { 1.0F };
/* 1378 */     float[] timeline = new float[] { 0.0F }; private float highMin;
/*      */     private float highMax;
/*      */     private boolean relative;
/*      */     
/*      */     public float newHighValue() {
/* 1383 */       return this.highMin + (this.highMax - this.highMin) * MathUtils.random();
/*      */     }
/*      */     
/*      */     public void setHigh(float value) {
/* 1387 */       this.highMin = value;
/* 1388 */       this.highMax = value;
/*      */     }
/*      */     
/*      */     public void setHigh(float min, float max) {
/* 1392 */       this.highMin = min;
/* 1393 */       this.highMax = max;
/*      */     }
/*      */     
/*      */     public float getHighMin() {
/* 1397 */       return this.highMin;
/*      */     }
/*      */     
/*      */     public void setHighMin(float highMin) {
/* 1401 */       this.highMin = highMin;
/*      */     }
/*      */     
/*      */     public float getHighMax() {
/* 1405 */       return this.highMax;
/*      */     }
/*      */     
/*      */     public void setHighMax(float highMax) {
/* 1409 */       this.highMax = highMax;
/*      */     }
/*      */     
/*      */     public void scale(float scale) {
/* 1413 */       super.scale(scale);
/* 1414 */       this.highMin *= scale;
/* 1415 */       this.highMax *= scale;
/*      */     }
/*      */     
/*      */     public void set(ParticleEmitter.RangedNumericValue value) {
/* 1419 */       if (value instanceof ScaledNumericValue) {
/* 1420 */         set((ScaledNumericValue)value);
/*      */       } else {
/* 1422 */         super.set(value);
/*      */       } 
/*      */     }
/*      */     public void set(ScaledNumericValue value) {
/* 1426 */       super.set(value);
/* 1427 */       this.highMin = value.highMin;
/* 1428 */       this.highMax = value.highMax;
/* 1429 */       if (this.scaling.length != value.scaling.length) {
/* 1430 */         this.scaling = Arrays.copyOf(value.scaling, value.scaling.length);
/*      */       } else {
/* 1432 */         System.arraycopy(value.scaling, 0, this.scaling, 0, this.scaling.length);
/* 1433 */       }  if (this.timeline.length != value.timeline.length) {
/* 1434 */         this.timeline = Arrays.copyOf(value.timeline, value.timeline.length);
/*      */       } else {
/* 1436 */         System.arraycopy(value.timeline, 0, this.timeline, 0, this.timeline.length);
/* 1437 */       }  this.relative = value.relative;
/*      */     }
/*      */     
/*      */     public float[] getScaling() {
/* 1441 */       return this.scaling;
/*      */     }
/*      */     
/*      */     public void setScaling(float[] values) {
/* 1445 */       this.scaling = values;
/*      */     }
/*      */     
/*      */     public float[] getTimeline() {
/* 1449 */       return this.timeline;
/*      */     }
/*      */     
/*      */     public void setTimeline(float[] timeline) {
/* 1453 */       this.timeline = timeline;
/*      */     }
/*      */     
/*      */     public boolean isRelative() {
/* 1457 */       return this.relative;
/*      */     }
/*      */     
/*      */     public void setRelative(boolean relative) {
/* 1461 */       this.relative = relative;
/*      */     }
/*      */     
/*      */     public float getScale(float percent) {
/* 1465 */       int endIndex = -1;
/* 1466 */       float[] timeline = this.timeline;
/* 1467 */       int n = timeline.length;
/* 1468 */       for (int i = 1; i < n; i++) {
/* 1469 */         float t = timeline[i];
/* 1470 */         if (t > percent) {
/* 1471 */           endIndex = i;
/*      */           break;
/*      */         } 
/*      */       } 
/* 1475 */       if (endIndex == -1) return this.scaling[n - 1]; 
/* 1476 */       float[] scaling = this.scaling;
/* 1477 */       int startIndex = endIndex - 1;
/* 1478 */       float startValue = scaling[startIndex];
/* 1479 */       float startTime = timeline[startIndex];
/* 1480 */       return startValue + (scaling[endIndex] - startValue) * (percent - startTime) / (timeline[endIndex] - startTime);
/*      */     }
/*      */     
/*      */     public void save(Writer output) throws IOException {
/* 1484 */       super.save(output);
/* 1485 */       if (!this.active)
/* 1486 */         return;  output.write("highMin: " + this.highMin + "\n");
/* 1487 */       output.write("highMax: " + this.highMax + "\n");
/* 1488 */       output.write("relative: " + this.relative + "\n");
/* 1489 */       output.write("scalingCount: " + this.scaling.length + "\n"); int i;
/* 1490 */       for (i = 0; i < this.scaling.length; i++)
/* 1491 */         output.write("scaling" + i + ": " + this.scaling[i] + "\n"); 
/* 1492 */       output.write("timelineCount: " + this.timeline.length + "\n");
/* 1493 */       for (i = 0; i < this.timeline.length; i++)
/* 1494 */         output.write("timeline" + i + ": " + this.timeline[i] + "\n"); 
/*      */     }
/*      */     
/*      */     public void load(BufferedReader reader) throws IOException {
/* 1498 */       super.load(reader);
/* 1499 */       if (!this.active)
/* 1500 */         return;  this.highMin = ParticleEmitter.readFloat(reader, "highMin");
/* 1501 */       this.highMax = ParticleEmitter.readFloat(reader, "highMax");
/* 1502 */       this.relative = ParticleEmitter.readBoolean(reader, "relative");
/* 1503 */       this.scaling = new float[ParticleEmitter.readInt(reader, "scalingCount")]; int i;
/* 1504 */       for (i = 0; i < this.scaling.length; i++)
/* 1505 */         this.scaling[i] = ParticleEmitter.readFloat(reader, "scaling" + i); 
/* 1506 */       this.timeline = new float[ParticleEmitter.readInt(reader, "timelineCount")];
/* 1507 */       for (i = 0; i < this.timeline.length; i++)
/* 1508 */         this.timeline[i] = ParticleEmitter.readFloat(reader, "timeline" + i); 
/*      */     }
/*      */     
/*      */     public void load(ScaledNumericValue value) {
/* 1512 */       load(value);
/* 1513 */       this.highMax = value.highMax;
/* 1514 */       this.highMin = value.highMin;
/* 1515 */       this.scaling = new float[value.scaling.length];
/* 1516 */       System.arraycopy(value.scaling, 0, this.scaling, 0, this.scaling.length);
/* 1517 */       this.timeline = new float[value.timeline.length];
/* 1518 */       System.arraycopy(value.timeline, 0, this.timeline, 0, this.timeline.length);
/* 1519 */       this.relative = value.relative;
/*      */     }
/*      */   }
/*      */   
/*      */   public static class IndependentScaledNumericValue extends ScaledNumericValue {
/*      */     boolean independent;
/*      */     
/*      */     public boolean isIndependent() {
/* 1527 */       return this.independent;
/*      */     }
/*      */     
/*      */     public void setIndependent(boolean independent) {
/* 1531 */       this.independent = independent;
/*      */     }
/*      */     
/*      */     public void set(ParticleEmitter.RangedNumericValue value) {
/* 1535 */       if (value instanceof IndependentScaledNumericValue) {
/* 1536 */         set((IndependentScaledNumericValue)value);
/*      */       } else {
/* 1538 */         super.set(value);
/*      */       } 
/*      */     }
/*      */     public void set(ParticleEmitter.ScaledNumericValue value) {
/* 1542 */       if (value instanceof IndependentScaledNumericValue) {
/* 1543 */         set((IndependentScaledNumericValue)value);
/*      */       } else {
/* 1545 */         super.set(value);
/*      */       } 
/*      */     }
/*      */     public void set(IndependentScaledNumericValue value) {
/* 1549 */       super.set(value);
/* 1550 */       this.independent = value.independent;
/*      */     }
/*      */     
/*      */     public void save(Writer output) throws IOException {
/* 1554 */       super.save(output);
/* 1555 */       output.write("independent: " + this.independent + "\n");
/*      */     }
/*      */     
/*      */     public void load(BufferedReader reader) throws IOException {
/* 1559 */       super.load(reader);
/*      */       
/* 1561 */       if (reader.markSupported())
/* 1562 */         reader.mark(100); 
/* 1563 */       String line = reader.readLine();
/* 1564 */       if (line == null) throw new IOException("Missing value: independent"); 
/* 1565 */       if (line.contains("independent")) {
/* 1566 */         this.independent = Boolean.parseBoolean(ParticleEmitter.readString(line));
/* 1567 */       } else if (reader.markSupported()) {
/* 1568 */         reader.reset();
/*      */       }
/*      */       else {
/*      */         
/* 1572 */         String errorMessage = "The loaded particle effect descriptor file uses an old invalid format. Please download the latest version of the Particle Editor tool and recreate the file by loading and saving it again.";
/*      */ 
/*      */         
/* 1575 */         Gdx.app.error("ParticleEmitter", errorMessage);
/* 1576 */         throw new IOException(errorMessage);
/*      */       } 
/*      */     }
/*      */     
/*      */     public void load(IndependentScaledNumericValue value) {
/* 1581 */       load(value);
/* 1582 */       this.independent = value.independent;
/*      */     }
/*      */   }
/*      */   
/*      */   public static class GradientColorValue extends ParticleValue {
/* 1587 */     private static float[] temp = new float[4];
/*      */     
/* 1589 */     private float[] colors = new float[] { 1.0F, 1.0F, 1.0F };
/* 1590 */     float[] timeline = new float[] { 0.0F };
/*      */     
/*      */     public GradientColorValue() {
/* 1593 */       this.alwaysActive = true;
/*      */     }
/*      */     
/*      */     public float[] getTimeline() {
/* 1597 */       return this.timeline;
/*      */     }
/*      */     
/*      */     public void setTimeline(float[] timeline) {
/* 1601 */       this.timeline = timeline;
/*      */     }
/*      */ 
/*      */     
/*      */     public float[] getColors() {
/* 1606 */       return this.colors;
/*      */     }
/*      */ 
/*      */     
/*      */     public void setColors(float[] colors) {
/* 1611 */       this.colors = colors;
/*      */     }
/*      */     
/*      */     public float[] getColor(float percent) {
/* 1615 */       int startIndex = 0, endIndex = -1;
/* 1616 */       float[] timeline = this.timeline;
/* 1617 */       int n = timeline.length;
/* 1618 */       for (int i = 1; i < n; i++) {
/* 1619 */         float t = timeline[i];
/* 1620 */         if (t > percent) {
/* 1621 */           endIndex = i;
/*      */           break;
/*      */         } 
/* 1624 */         startIndex = i;
/*      */       } 
/* 1626 */       float startTime = timeline[startIndex];
/* 1627 */       startIndex *= 3;
/* 1628 */       float r1 = this.colors[startIndex];
/* 1629 */       float g1 = this.colors[startIndex + 1];
/* 1630 */       float b1 = this.colors[startIndex + 2];
/* 1631 */       if (endIndex == -1) {
/* 1632 */         temp[0] = r1;
/* 1633 */         temp[1] = g1;
/* 1634 */         temp[2] = b1;
/* 1635 */         return temp;
/*      */       } 
/* 1637 */       float factor = (percent - startTime) / (timeline[endIndex] - startTime);
/* 1638 */       endIndex *= 3;
/* 1639 */       temp[0] = r1 + (this.colors[endIndex] - r1) * factor;
/* 1640 */       temp[1] = g1 + (this.colors[endIndex + 1] - g1) * factor;
/* 1641 */       temp[2] = b1 + (this.colors[endIndex + 2] - b1) * factor;
/* 1642 */       return temp;
/*      */     }
/*      */     
/*      */     public void save(Writer output) throws IOException {
/* 1646 */       super.save(output);
/* 1647 */       if (!this.active)
/* 1648 */         return;  output.write("colorsCount: " + this.colors.length + "\n"); int i;
/* 1649 */       for (i = 0; i < this.colors.length; i++)
/* 1650 */         output.write("colors" + i + ": " + this.colors[i] + "\n"); 
/* 1651 */       output.write("timelineCount: " + this.timeline.length + "\n");
/* 1652 */       for (i = 0; i < this.timeline.length; i++)
/* 1653 */         output.write("timeline" + i + ": " + this.timeline[i] + "\n"); 
/*      */     }
/*      */     
/*      */     public void load(BufferedReader reader) throws IOException {
/* 1657 */       super.load(reader);
/* 1658 */       if (!this.active)
/* 1659 */         return;  this.colors = new float[ParticleEmitter.readInt(reader, "colorsCount")]; int i;
/* 1660 */       for (i = 0; i < this.colors.length; i++)
/* 1661 */         this.colors[i] = ParticleEmitter.readFloat(reader, "colors" + i); 
/* 1662 */       this.timeline = new float[ParticleEmitter.readInt(reader, "timelineCount")];
/* 1663 */       for (i = 0; i < this.timeline.length; i++)
/* 1664 */         this.timeline[i] = ParticleEmitter.readFloat(reader, "timeline" + i); 
/*      */     }
/*      */     
/*      */     public void load(GradientColorValue value) {
/* 1668 */       load(value);
/* 1669 */       this.colors = new float[value.colors.length];
/* 1670 */       System.arraycopy(value.colors, 0, this.colors, 0, this.colors.length);
/* 1671 */       this.timeline = new float[value.timeline.length];
/* 1672 */       System.arraycopy(value.timeline, 0, this.timeline, 0, this.timeline.length);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class SpawnShapeValue extends ParticleValue {
/* 1677 */     ParticleEmitter.SpawnShape shape = ParticleEmitter.SpawnShape.point;
/*      */     boolean edges;
/* 1679 */     ParticleEmitter.SpawnEllipseSide side = ParticleEmitter.SpawnEllipseSide.both;
/*      */     
/*      */     public ParticleEmitter.SpawnShape getShape() {
/* 1682 */       return this.shape;
/*      */     }
/*      */     
/*      */     public void setShape(ParticleEmitter.SpawnShape shape) {
/* 1686 */       this.shape = shape;
/*      */     }
/*      */     
/*      */     public boolean isEdges() {
/* 1690 */       return this.edges;
/*      */     }
/*      */     
/*      */     public void setEdges(boolean edges) {
/* 1694 */       this.edges = edges;
/*      */     }
/*      */     
/*      */     public ParticleEmitter.SpawnEllipseSide getSide() {
/* 1698 */       return this.side;
/*      */     }
/*      */     
/*      */     public void setSide(ParticleEmitter.SpawnEllipseSide side) {
/* 1702 */       this.side = side;
/*      */     }
/*      */     
/*      */     public void save(Writer output) throws IOException {
/* 1706 */       super.save(output);
/* 1707 */       if (!this.active)
/* 1708 */         return;  output.write("shape: " + this.shape + "\n");
/* 1709 */       if (this.shape == ParticleEmitter.SpawnShape.ellipse) {
/* 1710 */         output.write("edges: " + this.edges + "\n");
/* 1711 */         output.write("side: " + this.side + "\n");
/*      */       } 
/*      */     }
/*      */     
/*      */     public void load(BufferedReader reader) throws IOException {
/* 1716 */       super.load(reader);
/* 1717 */       if (!this.active)
/* 1718 */         return;  this.shape = ParticleEmitter.SpawnShape.valueOf(ParticleEmitter.readString(reader, "shape"));
/* 1719 */       if (this.shape == ParticleEmitter.SpawnShape.ellipse) {
/* 1720 */         this.edges = ParticleEmitter.readBoolean(reader, "edges");
/* 1721 */         this.side = ParticleEmitter.SpawnEllipseSide.valueOf(ParticleEmitter.readString(reader, "side"));
/*      */       } 
/*      */     }
/*      */     
/*      */     public void load(SpawnShapeValue value) {
/* 1726 */       load(value);
/* 1727 */       this.shape = value.shape;
/* 1728 */       this.edges = value.edges;
/* 1729 */       this.side = value.side;
/*      */     }
/*      */   }
/*      */   
/*      */   public enum SpawnShape {
/* 1734 */     point, line, square, ellipse;
/*      */   }
/*      */   
/*      */   public enum SpawnEllipseSide {
/* 1738 */     both, top, bottom;
/*      */   }
/*      */   
/*      */   public enum SpriteMode {
/* 1742 */     single, random, animated;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\ParticleEmitter.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */