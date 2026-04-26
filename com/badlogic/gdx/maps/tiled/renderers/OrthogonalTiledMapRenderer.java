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
/*     */ public class OrthogonalTiledMapRenderer
/*     */   extends BatchTiledMapRenderer
/*     */ {
/*     */   public OrthogonalTiledMapRenderer(TiledMap map) {
/*  51 */     super(map);
/*     */   }
/*     */   
/*     */   public OrthogonalTiledMapRenderer(TiledMap map, Batch batch) {
/*  55 */     super(map, batch);
/*     */   }
/*     */   
/*     */   public OrthogonalTiledMapRenderer(TiledMap map, float unitScale) {
/*  59 */     super(map, unitScale);
/*     */   }
/*     */   
/*     */   public OrthogonalTiledMapRenderer(TiledMap map, float unitScale, Batch batch) {
/*  63 */     super(map, unitScale, batch);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderTileLayer(TiledMapTileLayer layer) {
/*  68 */     Color batchColor = this.batch.getColor();
/*  69 */     float color = Color.toFloatBits(batchColor.r, batchColor.g, batchColor.b, batchColor.a * layer.getOpacity());
/*     */     
/*  71 */     int layerWidth = layer.getWidth();
/*  72 */     int layerHeight = layer.getHeight();
/*     */     
/*  74 */     float layerTileWidth = layer.getTileWidth() * this.unitScale;
/*  75 */     float layerTileHeight = layer.getTileHeight() * this.unitScale;
/*     */     
/*  77 */     float layerOffsetX = layer.getRenderOffsetX() * this.unitScale;
/*     */     
/*  79 */     float layerOffsetY = -layer.getRenderOffsetY() * this.unitScale;
/*     */     
/*  81 */     int col1 = Math.max(0, (int)((this.viewBounds.x - layerOffsetX) / layerTileWidth));
/*  82 */     int col2 = Math.min(layerWidth, (int)((this.viewBounds.x + this.viewBounds.width + layerTileWidth - layerOffsetX) / layerTileWidth));
/*     */ 
/*     */     
/*  85 */     int row1 = Math.max(0, (int)((this.viewBounds.y - layerOffsetY) / layerTileHeight));
/*  86 */     int row2 = Math.min(layerHeight, (int)((this.viewBounds.y + this.viewBounds.height + layerTileHeight - layerOffsetY) / layerTileHeight));
/*     */ 
/*     */     
/*  89 */     float y = row2 * layerTileHeight + layerOffsetY;
/*  90 */     float xStart = col1 * layerTileWidth + layerOffsetX;
/*  91 */     float[] vertices = this.vertices;
/*     */     
/*  93 */     for (int row = row2; row >= row1; row--) {
/*  94 */       float x = xStart;
/*  95 */       for (int col = col1; col < col2; col++) {
/*  96 */         TiledMapTileLayer.Cell cell = layer.getCell(col, row);
/*  97 */         if (cell == null) {
/*  98 */           x += layerTileWidth;
/*     */         } else {
/*     */           
/* 101 */           TiledMapTile tile = cell.getTile();
/*     */           
/* 103 */           if (tile != null) {
/* 104 */             boolean flipX = cell.getFlipHorizontally();
/* 105 */             boolean flipY = cell.getFlipVertically();
/* 106 */             int rotations = cell.getRotation();
/*     */             
/* 108 */             TextureRegion region = tile.getTextureRegion();
/*     */             
/* 110 */             float x1 = x + tile.getOffsetX() * this.unitScale;
/* 111 */             float y1 = y + tile.getOffsetY() * this.unitScale;
/* 112 */             float x2 = x1 + region.getRegionWidth() * this.unitScale;
/* 113 */             float y2 = y1 + region.getRegionHeight() * this.unitScale;
/*     */             
/* 115 */             float u1 = region.getU();
/* 116 */             float v1 = region.getV2();
/* 117 */             float u2 = region.getU2();
/* 118 */             float v2 = region.getV();
/*     */             
/* 120 */             vertices[0] = x1;
/* 121 */             vertices[1] = y1;
/* 122 */             vertices[2] = color;
/* 123 */             vertices[3] = u1;
/* 124 */             vertices[4] = v1;
/*     */             
/* 126 */             vertices[5] = x1;
/* 127 */             vertices[6] = y2;
/* 128 */             vertices[7] = color;
/* 129 */             vertices[8] = u1;
/* 130 */             vertices[9] = v2;
/*     */             
/* 132 */             vertices[10] = x2;
/* 133 */             vertices[11] = y2;
/* 134 */             vertices[12] = color;
/* 135 */             vertices[13] = u2;
/* 136 */             vertices[14] = v2;
/*     */             
/* 138 */             vertices[15] = x2;
/* 139 */             vertices[16] = y1;
/* 140 */             vertices[17] = color;
/* 141 */             vertices[18] = u2;
/* 142 */             vertices[19] = v1;
/*     */             
/* 144 */             if (flipX) {
/* 145 */               float temp = vertices[3];
/* 146 */               vertices[3] = vertices[13];
/* 147 */               vertices[13] = temp;
/* 148 */               temp = vertices[8];
/* 149 */               vertices[8] = vertices[18];
/* 150 */               vertices[18] = temp;
/*     */             } 
/* 152 */             if (flipY) {
/* 153 */               float temp = vertices[4];
/* 154 */               vertices[4] = vertices[14];
/* 155 */               vertices[14] = temp;
/* 156 */               temp = vertices[9];
/* 157 */               vertices[9] = vertices[19];
/* 158 */               vertices[19] = temp;
/*     */             } 
/* 160 */             if (rotations != 0) {
/* 161 */               float f1; float tempU; float tempV; float f4; float f3; float f2; switch (rotations) {
/*     */                 case 1:
/* 163 */                   f1 = vertices[4];
/* 164 */                   vertices[4] = vertices[9];
/* 165 */                   vertices[9] = vertices[14];
/* 166 */                   vertices[14] = vertices[19];
/* 167 */                   vertices[19] = f1;
/*     */                   
/* 169 */                   f4 = vertices[3];
/* 170 */                   vertices[3] = vertices[8];
/* 171 */                   vertices[8] = vertices[13];
/* 172 */                   vertices[13] = vertices[18];
/* 173 */                   vertices[18] = f4;
/*     */                   break;
/*     */                 
/*     */                 case 2:
/* 177 */                   tempU = vertices[3];
/* 178 */                   vertices[3] = vertices[13];
/* 179 */                   vertices[13] = tempU;
/* 180 */                   tempU = vertices[8];
/* 181 */                   vertices[8] = vertices[18];
/* 182 */                   vertices[18] = tempU;
/* 183 */                   f3 = vertices[4];
/* 184 */                   vertices[4] = vertices[14];
/* 185 */                   vertices[14] = f3;
/* 186 */                   f3 = vertices[9];
/* 187 */                   vertices[9] = vertices[19];
/* 188 */                   vertices[19] = f3;
/*     */                   break;
/*     */                 
/*     */                 case 3:
/* 192 */                   tempV = vertices[4];
/* 193 */                   vertices[4] = vertices[19];
/* 194 */                   vertices[19] = vertices[14];
/* 195 */                   vertices[14] = vertices[9];
/* 196 */                   vertices[9] = tempV;
/*     */                   
/* 198 */                   f2 = vertices[3];
/* 199 */                   vertices[3] = vertices[18];
/* 200 */                   vertices[18] = vertices[13];
/* 201 */                   vertices[13] = vertices[8];
/* 202 */                   vertices[8] = f2;
/*     */                   break;
/*     */               } 
/*     */             
/*     */             } 
/* 207 */             this.batch.draw(region.getTexture(), vertices, 0, 20);
/*     */           } 
/* 209 */           x += layerTileWidth;
/*     */         } 
/* 211 */       }  y -= layerTileHeight;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\renderers\OrthogonalTiledMapRenderer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */