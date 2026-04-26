/*     */ package com.badlogic.gdx.maps.tiled.renderers;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMap;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapTile;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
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
/*     */ public class IsometricStaggeredTiledMapRenderer
/*     */   extends BatchTiledMapRenderer
/*     */ {
/*     */   public IsometricStaggeredTiledMapRenderer(TiledMap map) {
/*  32 */     super(map);
/*     */   }
/*     */   
/*     */   public IsometricStaggeredTiledMapRenderer(TiledMap map, Batch batch) {
/*  36 */     super(map, batch);
/*     */   }
/*     */   
/*     */   public IsometricStaggeredTiledMapRenderer(TiledMap map, float unitScale) {
/*  40 */     super(map, unitScale);
/*     */   }
/*     */   
/*     */   public IsometricStaggeredTiledMapRenderer(TiledMap map, float unitScale, Batch batch) {
/*  44 */     super(map, unitScale, batch);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderTileLayer(TiledMapTileLayer layer) {
/*  49 */     Color batchColor = this.batch.getColor();
/*  50 */     float color = Color.toFloatBits(batchColor.r, batchColor.g, batchColor.b, batchColor.a * layer.getOpacity());
/*     */     
/*  52 */     int layerWidth = layer.getWidth();
/*  53 */     int layerHeight = layer.getHeight();
/*     */     
/*  55 */     float layerOffsetX = layer.getRenderOffsetX() * this.unitScale;
/*     */     
/*  57 */     float layerOffsetY = -layer.getRenderOffsetY() * this.unitScale;
/*     */     
/*  59 */     float layerTileWidth = layer.getTileWidth() * this.unitScale;
/*  60 */     float layerTileHeight = layer.getTileHeight() * this.unitScale;
/*     */     
/*  62 */     float layerTileWidth50 = layerTileWidth * 0.5F;
/*  63 */     float layerTileHeight50 = layerTileHeight * 0.5F;
/*     */     
/*  65 */     int minX = Math.max(0, (int)((this.viewBounds.x - layerTileWidth50 - layerOffsetX) / layerTileWidth));
/*  66 */     int maxX = Math.min(layerWidth, (int)((this.viewBounds.x + this.viewBounds.width + layerTileWidth + layerTileWidth50 - layerOffsetX) / layerTileWidth));
/*     */ 
/*     */     
/*  69 */     int minY = Math.max(0, (int)((this.viewBounds.y - layerTileHeight - layerOffsetY) / layerTileHeight));
/*  70 */     int maxY = Math.min(layerHeight, (int)((this.viewBounds.y + this.viewBounds.height + layerTileHeight - layerOffsetY) / layerTileHeight50));
/*     */ 
/*     */     
/*  73 */     for (int y = maxY - 1; y >= minY; y--) {
/*  74 */       float offsetX = (y % 2 == 1) ? layerTileWidth50 : 0.0F;
/*  75 */       for (int x = maxX - 1; x >= minX; x--) {
/*  76 */         TiledMapTileLayer.Cell cell = layer.getCell(x, y);
/*  77 */         if (cell != null) {
/*  78 */           TiledMapTile tile = cell.getTile();
/*     */           
/*  80 */           if (tile != null) {
/*  81 */             boolean flipX = cell.getFlipHorizontally();
/*  82 */             boolean flipY = cell.getFlipVertically();
/*  83 */             int rotations = cell.getRotation();
/*  84 */             TextureRegion region = tile.getTextureRegion();
/*     */             
/*  86 */             float x1 = x * layerTileWidth - offsetX + tile.getOffsetX() * this.unitScale + layerOffsetX;
/*  87 */             float y1 = y * layerTileHeight50 + tile.getOffsetY() * this.unitScale + layerOffsetY;
/*  88 */             float x2 = x1 + region.getRegionWidth() * this.unitScale;
/*  89 */             float y2 = y1 + region.getRegionHeight() * this.unitScale;
/*     */             
/*  91 */             float u1 = region.getU();
/*  92 */             float v1 = region.getV2();
/*  93 */             float u2 = region.getU2();
/*  94 */             float v2 = region.getV();
/*     */             
/*  96 */             this.vertices[0] = x1;
/*  97 */             this.vertices[1] = y1;
/*  98 */             this.vertices[2] = color;
/*  99 */             this.vertices[3] = u1;
/* 100 */             this.vertices[4] = v1;
/*     */             
/* 102 */             this.vertices[5] = x1;
/* 103 */             this.vertices[6] = y2;
/* 104 */             this.vertices[7] = color;
/* 105 */             this.vertices[8] = u1;
/* 106 */             this.vertices[9] = v2;
/*     */             
/* 108 */             this.vertices[10] = x2;
/* 109 */             this.vertices[11] = y2;
/* 110 */             this.vertices[12] = color;
/* 111 */             this.vertices[13] = u2;
/* 112 */             this.vertices[14] = v2;
/*     */             
/* 114 */             this.vertices[15] = x2;
/* 115 */             this.vertices[16] = y1;
/* 116 */             this.vertices[17] = color;
/* 117 */             this.vertices[18] = u2;
/* 118 */             this.vertices[19] = v1;
/*     */             
/* 120 */             if (flipX) {
/* 121 */               float temp = this.vertices[3];
/* 122 */               this.vertices[3] = this.vertices[13];
/* 123 */               this.vertices[13] = temp;
/* 124 */               temp = this.vertices[8];
/* 125 */               this.vertices[8] = this.vertices[18];
/* 126 */               this.vertices[18] = temp;
/*     */             } 
/*     */             
/* 129 */             if (flipY) {
/* 130 */               float temp = this.vertices[4];
/* 131 */               this.vertices[4] = this.vertices[14];
/* 132 */               this.vertices[14] = temp;
/* 133 */               temp = this.vertices[9];
/* 134 */               this.vertices[9] = this.vertices[19];
/* 135 */               this.vertices[19] = temp;
/*     */             } 
/*     */             
/* 138 */             if (rotations != 0) {
/* 139 */               float f1; float tempU; float tempV; float f4; float f3; float f2; switch (rotations) {
/*     */                 case 1:
/* 141 */                   f1 = this.vertices[4];
/* 142 */                   this.vertices[4] = this.vertices[9];
/* 143 */                   this.vertices[9] = this.vertices[14];
/* 144 */                   this.vertices[14] = this.vertices[19];
/* 145 */                   this.vertices[19] = f1;
/*     */                   
/* 147 */                   f4 = this.vertices[3];
/* 148 */                   this.vertices[3] = this.vertices[8];
/* 149 */                   this.vertices[8] = this.vertices[13];
/* 150 */                   this.vertices[13] = this.vertices[18];
/* 151 */                   this.vertices[18] = f4;
/*     */                   break;
/*     */                 
/*     */                 case 2:
/* 155 */                   tempU = this.vertices[3];
/* 156 */                   this.vertices[3] = this.vertices[13];
/* 157 */                   this.vertices[13] = tempU;
/* 158 */                   tempU = this.vertices[8];
/* 159 */                   this.vertices[8] = this.vertices[18];
/* 160 */                   this.vertices[18] = tempU;
/* 161 */                   f3 = this.vertices[4];
/* 162 */                   this.vertices[4] = this.vertices[14];
/* 163 */                   this.vertices[14] = f3;
/* 164 */                   f3 = this.vertices[9];
/* 165 */                   this.vertices[9] = this.vertices[19];
/* 166 */                   this.vertices[19] = f3;
/*     */                   break;
/*     */                 
/*     */                 case 3:
/* 170 */                   tempV = this.vertices[4];
/* 171 */                   this.vertices[4] = this.vertices[19];
/* 172 */                   this.vertices[19] = this.vertices[14];
/* 173 */                   this.vertices[14] = this.vertices[9];
/* 174 */                   this.vertices[9] = tempV;
/*     */                   
/* 176 */                   f2 = this.vertices[3];
/* 177 */                   this.vertices[3] = this.vertices[18];
/* 178 */                   this.vertices[18] = this.vertices[13];
/* 179 */                   this.vertices[13] = this.vertices[8];
/* 180 */                   this.vertices[8] = f2;
/*     */                   break;
/*     */               } 
/*     */             
/*     */             } 
/* 185 */             this.batch.draw(region.getTexture(), this.vertices, 0, 20);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\renderers\IsometricStaggeredTiledMapRenderer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */