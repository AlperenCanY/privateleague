/*     */ package com.badlogic.gdx.maps.tiled.renderers;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.OrthographicCamera;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.maps.MapGroupLayer;
/*     */ import com.badlogic.gdx.maps.MapLayer;
/*     */ import com.badlogic.gdx.maps.MapLayers;
/*     */ import com.badlogic.gdx.maps.MapObject;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMap;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapRenderer;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
/*     */ import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.utils.Disposable;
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
/*     */ 
/*     */ 
/*     */ public abstract class BatchTiledMapRenderer
/*     */   implements TiledMapRenderer, Disposable
/*     */ {
/*     */   protected static final int NUM_VERTICES = 20;
/*     */   protected TiledMap map;
/*     */   protected float unitScale;
/*     */   protected Batch batch;
/*     */   protected Rectangle viewBounds;
/*  68 */   protected Rectangle imageBounds = new Rectangle();
/*     */   
/*     */   protected boolean ownsBatch;
/*     */   
/*  72 */   protected float[] vertices = new float[20];
/*     */   
/*     */   public TiledMap getMap() {
/*  75 */     return this.map;
/*     */   }
/*     */   
/*     */   public void setMap(TiledMap map) {
/*  79 */     this.map = map;
/*     */   }
/*     */   
/*     */   public float getUnitScale() {
/*  83 */     return this.unitScale;
/*     */   }
/*     */   
/*     */   public Batch getBatch() {
/*  87 */     return this.batch;
/*     */   }
/*     */   
/*     */   public Rectangle getViewBounds() {
/*  91 */     return this.viewBounds;
/*     */   }
/*     */   
/*     */   public BatchTiledMapRenderer(TiledMap map) {
/*  95 */     this(map, 1.0F);
/*     */   }
/*     */   
/*     */   public BatchTiledMapRenderer(TiledMap map, float unitScale) {
/*  99 */     this.map = map;
/* 100 */     this.unitScale = unitScale;
/* 101 */     this.viewBounds = new Rectangle();
/* 102 */     this.batch = (Batch)new SpriteBatch();
/* 103 */     this.ownsBatch = true;
/*     */   }
/*     */   
/*     */   public BatchTiledMapRenderer(TiledMap map, Batch batch) {
/* 107 */     this(map, 1.0F, batch);
/*     */   }
/*     */   
/*     */   public BatchTiledMapRenderer(TiledMap map, float unitScale, Batch batch) {
/* 111 */     this.map = map;
/* 112 */     this.unitScale = unitScale;
/* 113 */     this.viewBounds = new Rectangle();
/* 114 */     this.batch = batch;
/* 115 */     this.ownsBatch = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setView(OrthographicCamera camera) {
/* 120 */     this.batch.setProjectionMatrix(camera.combined);
/* 121 */     float width = camera.viewportWidth * camera.zoom;
/* 122 */     float height = camera.viewportHeight * camera.zoom;
/* 123 */     float w = width * Math.abs(camera.up.y) + height * Math.abs(camera.up.x);
/* 124 */     float h = height * Math.abs(camera.up.y) + width * Math.abs(camera.up.x);
/* 125 */     this.viewBounds.set(camera.position.x - w / 2.0F, camera.position.y - h / 2.0F, w, h);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setView(Matrix4 projection, float x, float y, float width, float height) {
/* 130 */     this.batch.setProjectionMatrix(projection);
/* 131 */     this.viewBounds.set(x, y, width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render() {
/* 136 */     beginRender();
/* 137 */     for (MapLayer layer : this.map.getLayers()) {
/* 138 */       renderMapLayer(layer);
/*     */     }
/* 140 */     endRender();
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(int[] layers) {
/* 145 */     beginRender();
/* 146 */     for (int layerIdx : layers) {
/* 147 */       MapLayer layer = this.map.getLayers().get(layerIdx);
/* 148 */       renderMapLayer(layer);
/*     */     } 
/* 150 */     endRender();
/*     */   }
/*     */   
/*     */   protected void renderMapLayer(MapLayer layer) {
/* 154 */     if (!layer.isVisible())
/* 155 */       return;  if (layer instanceof MapGroupLayer) {
/* 156 */       MapLayers childLayers = ((MapGroupLayer)layer).getLayers();
/* 157 */       for (int i = 0; i < childLayers.size(); i++) {
/* 158 */         MapLayer childLayer = childLayers.get(i);
/* 159 */         if (childLayer.isVisible()) {
/* 160 */           renderMapLayer(childLayer);
/*     */         }
/*     */       } 
/* 163 */     } else if (layer instanceof TiledMapTileLayer) {
/* 164 */       renderTileLayer((TiledMapTileLayer)layer);
/* 165 */     } else if (layer instanceof TiledMapImageLayer) {
/* 166 */       renderImageLayer((TiledMapImageLayer)layer);
/*     */     } else {
/* 168 */       renderObjects(layer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderObjects(MapLayer layer) {
/* 175 */     for (MapObject object : layer.getObjects()) {
/* 176 */       renderObject(object);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderObject(MapObject object) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderImageLayer(TiledMapImageLayer layer) {
/* 187 */     Color batchColor = this.batch.getColor();
/* 188 */     float color = Color.toFloatBits(batchColor.r, batchColor.g, batchColor.b, batchColor.a * layer
/*     */ 
/*     */         
/* 191 */         .getOpacity());
/*     */     
/* 193 */     float[] vertices = this.vertices;
/*     */     
/* 195 */     TextureRegion region = layer.getTextureRegion();
/*     */     
/* 197 */     if (region == null) {
/*     */       return;
/*     */     }
/*     */     
/* 201 */     float x = layer.getX();
/* 202 */     float y = layer.getY();
/* 203 */     float x1 = x * this.unitScale;
/* 204 */     float y1 = y * this.unitScale;
/* 205 */     float x2 = x1 + region.getRegionWidth() * this.unitScale;
/* 206 */     float y2 = y1 + region.getRegionHeight() * this.unitScale;
/*     */     
/* 208 */     this.imageBounds.set(x1, y1, x2 - x1, y2 - y1);
/*     */     
/* 210 */     if (this.viewBounds.contains(this.imageBounds) || this.viewBounds.overlaps(this.imageBounds)) {
/* 211 */       float u1 = region.getU();
/* 212 */       float v1 = region.getV2();
/* 213 */       float u2 = region.getU2();
/* 214 */       float v2 = region.getV();
/*     */       
/* 216 */       vertices[0] = x1;
/* 217 */       vertices[1] = y1;
/* 218 */       vertices[2] = color;
/* 219 */       vertices[3] = u1;
/* 220 */       vertices[4] = v1;
/*     */       
/* 222 */       vertices[5] = x1;
/* 223 */       vertices[6] = y2;
/* 224 */       vertices[7] = color;
/* 225 */       vertices[8] = u1;
/* 226 */       vertices[9] = v2;
/*     */       
/* 228 */       vertices[10] = x2;
/* 229 */       vertices[11] = y2;
/* 230 */       vertices[12] = color;
/* 231 */       vertices[13] = u2;
/* 232 */       vertices[14] = v2;
/*     */       
/* 234 */       vertices[15] = x2;
/* 235 */       vertices[16] = y1;
/* 236 */       vertices[17] = color;
/* 237 */       vertices[18] = u2;
/* 238 */       vertices[19] = v1;
/*     */       
/* 240 */       this.batch.draw(region.getTexture(), vertices, 0, 20);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void beginRender() {
/* 246 */     AnimatedTiledMapTile.updateAnimationBaseTime();
/* 247 */     this.batch.begin();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void endRender() {
/* 252 */     this.batch.end();
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 257 */     if (this.ownsBatch)
/* 258 */       this.batch.dispose(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\renderers\BatchTiledMapRenderer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */