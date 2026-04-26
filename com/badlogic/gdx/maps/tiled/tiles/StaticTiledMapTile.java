/*     */ package com.badlogic.gdx.maps.tiled.tiles;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.maps.MapObjects;
/*     */ import com.badlogic.gdx.maps.MapProperties;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapTile;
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
/*     */ public class StaticTiledMapTile
/*     */   implements TiledMapTile
/*     */ {
/*     */   private int id;
/*  29 */   private TiledMapTile.BlendMode blendMode = TiledMapTile.BlendMode.ALPHA;
/*     */   
/*     */   private MapProperties properties;
/*     */   
/*     */   private MapObjects objects;
/*     */   
/*     */   private TextureRegion textureRegion;
/*     */   
/*     */   private float offsetX;
/*     */   
/*     */   private float offsetY;
/*     */ 
/*     */   
/*     */   public int getId() {
/*  43 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setId(int id) {
/*  48 */     this.id = id;
/*     */   }
/*     */ 
/*     */   
/*     */   public TiledMapTile.BlendMode getBlendMode() {
/*  53 */     return this.blendMode;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlendMode(TiledMapTile.BlendMode blendMode) {
/*  58 */     this.blendMode = blendMode;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapProperties getProperties() {
/*  63 */     if (this.properties == null) {
/*  64 */       this.properties = new MapProperties();
/*     */     }
/*  66 */     return this.properties;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapObjects getObjects() {
/*  71 */     if (this.objects == null) {
/*  72 */       this.objects = new MapObjects();
/*     */     }
/*  74 */     return this.objects;
/*     */   }
/*     */ 
/*     */   
/*     */   public TextureRegion getTextureRegion() {
/*  79 */     return this.textureRegion;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTextureRegion(TextureRegion textureRegion) {
/*  84 */     this.textureRegion = textureRegion;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getOffsetX() {
/*  89 */     return this.offsetX;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOffsetX(float offsetX) {
/*  94 */     this.offsetX = offsetX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getOffsetY() {
/*  99 */     return this.offsetY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOffsetY(float offsetY) {
/* 104 */     this.offsetY = offsetY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StaticTiledMapTile(TextureRegion textureRegion) {
/* 111 */     this.textureRegion = textureRegion;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StaticTiledMapTile(StaticTiledMapTile copy) {
/* 118 */     if (copy.properties != null) {
/* 119 */       getProperties().putAll(copy.properties);
/*     */     }
/* 121 */     this.objects = copy.objects;
/* 122 */     this.textureRegion = copy.textureRegion;
/* 123 */     this.id = copy.id;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\tiles\StaticTiledMapTile.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */