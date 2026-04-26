/*     */ package com.badlogic.gdx.maps.tiled.tiles;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.maps.MapObjects;
/*     */ import com.badlogic.gdx.maps.MapProperties;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapTile;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.IntArray;
/*     */ import com.badlogic.gdx.utils.TimeUtils;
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
/*     */ public class AnimatedTiledMapTile
/*     */   implements TiledMapTile
/*     */ {
/*  31 */   private static long lastTiledMapRenderTime = 0L;
/*     */   
/*     */   private int id;
/*     */   
/*  35 */   private TiledMapTile.BlendMode blendMode = TiledMapTile.BlendMode.ALPHA;
/*     */   
/*     */   private MapProperties properties;
/*     */   
/*     */   private MapObjects objects;
/*     */   
/*     */   private StaticTiledMapTile[] frameTiles;
/*     */   
/*     */   private int[] animationIntervals;
/*  44 */   private int frameCount = 0;
/*     */   private int loopDuration;
/*  46 */   private static final long initialTimeOffset = TimeUtils.millis();
/*     */ 
/*     */   
/*     */   public int getId() {
/*  50 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setId(int id) {
/*  55 */     this.id = id;
/*     */   }
/*     */ 
/*     */   
/*     */   public TiledMapTile.BlendMode getBlendMode() {
/*  60 */     return this.blendMode;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlendMode(TiledMapTile.BlendMode blendMode) {
/*  65 */     this.blendMode = blendMode;
/*     */   }
/*     */   
/*     */   public int getCurrentFrameIndex() {
/*  69 */     int currentTime = (int)(lastTiledMapRenderTime % this.loopDuration);
/*     */     
/*  71 */     for (int i = 0; i < this.animationIntervals.length; i++) {
/*  72 */       int animationInterval = this.animationIntervals[i];
/*  73 */       if (currentTime <= animationInterval) return i; 
/*  74 */       currentTime -= animationInterval;
/*     */     } 
/*     */     
/*  77 */     throw new GdxRuntimeException("Could not determine current animation frame in AnimatedTiledMapTile.  This should never happen.");
/*     */   }
/*     */ 
/*     */   
/*     */   public TiledMapTile getCurrentFrame() {
/*  82 */     return this.frameTiles[getCurrentFrameIndex()];
/*     */   }
/*     */ 
/*     */   
/*     */   public TextureRegion getTextureRegion() {
/*  87 */     return getCurrentFrame().getTextureRegion();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTextureRegion(TextureRegion textureRegion) {
/*  92 */     throw new GdxRuntimeException("Cannot set the texture region of AnimatedTiledMapTile.");
/*     */   }
/*     */ 
/*     */   
/*     */   public float getOffsetX() {
/*  97 */     return getCurrentFrame().getOffsetX();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOffsetX(float offsetX) {
/* 102 */     throw new GdxRuntimeException("Cannot set offset of AnimatedTiledMapTile.");
/*     */   }
/*     */ 
/*     */   
/*     */   public float getOffsetY() {
/* 107 */     return getCurrentFrame().getOffsetY();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOffsetY(float offsetY) {
/* 112 */     throw new GdxRuntimeException("Cannot set offset of AnimatedTiledMapTile.");
/*     */   }
/*     */   
/*     */   public int[] getAnimationIntervals() {
/* 116 */     return this.animationIntervals;
/*     */   }
/*     */   
/*     */   public void setAnimationIntervals(int[] intervals) {
/* 120 */     if (intervals.length == this.animationIntervals.length) {
/* 121 */       this.animationIntervals = intervals;
/*     */       
/* 123 */       this.loopDuration = 0;
/* 124 */       for (int i = 0; i < intervals.length; i++) {
/* 125 */         this.loopDuration += intervals[i];
/*     */       }
/*     */     } else {
/*     */       
/* 129 */       throw new GdxRuntimeException("Cannot set " + intervals.length + " frame intervals. The given int[] must have a size of " + this.animationIntervals.length + ".");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MapProperties getProperties() {
/* 136 */     if (this.properties == null) {
/* 137 */       this.properties = new MapProperties();
/*     */     }
/* 139 */     return this.properties;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapObjects getObjects() {
/* 144 */     if (this.objects == null) {
/* 145 */       this.objects = new MapObjects();
/*     */     }
/* 147 */     return this.objects;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateAnimationBaseTime() {
/* 153 */     lastTiledMapRenderTime = TimeUtils.millis() - initialTimeOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimatedTiledMapTile(float interval, Array<StaticTiledMapTile> frameTiles) {
/* 161 */     this.frameTiles = new StaticTiledMapTile[frameTiles.size];
/* 162 */     this.frameCount = frameTiles.size;
/*     */     
/* 164 */     this.loopDuration = frameTiles.size * (int)(interval * 1000.0F);
/* 165 */     this.animationIntervals = new int[frameTiles.size];
/* 166 */     for (int i = 0; i < frameTiles.size; i++) {
/* 167 */       this.frameTiles[i] = (StaticTiledMapTile)frameTiles.get(i);
/* 168 */       this.animationIntervals[i] = (int)(interval * 1000.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimatedTiledMapTile(IntArray intervals, Array<StaticTiledMapTile> frameTiles) {
/* 177 */     this.frameTiles = new StaticTiledMapTile[frameTiles.size];
/* 178 */     this.frameCount = frameTiles.size;
/*     */     
/* 180 */     this.animationIntervals = intervals.toArray();
/* 181 */     this.loopDuration = 0;
/*     */     
/* 183 */     for (int i = 0; i < intervals.size; i++) {
/* 184 */       this.frameTiles[i] = (StaticTiledMapTile)frameTiles.get(i);
/* 185 */       this.loopDuration += intervals.get(i);
/*     */     } 
/*     */   }
/*     */   
/*     */   public StaticTiledMapTile[] getFrameTiles() {
/* 190 */     return this.frameTiles;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\tiles\AnimatedTiledMapTile.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */