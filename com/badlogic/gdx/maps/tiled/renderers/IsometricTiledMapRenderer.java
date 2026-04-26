/*     */ package com.badlogic.gdx.maps.tiled.renderers;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMap;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapTile;
/*     */ import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.math.Vector3;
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
/*     */ public class IsometricTiledMapRenderer
/*     */   extends BatchTiledMapRenderer
/*     */ {
/*     */   private Matrix4 isoTransform;
/*     */   private Matrix4 invIsotransform;
/*  36 */   private Vector3 screenPos = new Vector3();
/*     */   
/*  38 */   private Vector2 topRight = new Vector2();
/*  39 */   private Vector2 bottomLeft = new Vector2();
/*  40 */   private Vector2 topLeft = new Vector2();
/*  41 */   private Vector2 bottomRight = new Vector2();
/*     */   
/*     */   public IsometricTiledMapRenderer(TiledMap map) {
/*  44 */     super(map);
/*  45 */     init();
/*     */   }
/*     */   
/*     */   public IsometricTiledMapRenderer(TiledMap map, Batch batch) {
/*  49 */     super(map, batch);
/*  50 */     init();
/*     */   }
/*     */   
/*     */   public IsometricTiledMapRenderer(TiledMap map, float unitScale) {
/*  54 */     super(map, unitScale);
/*  55 */     init();
/*     */   }
/*     */   
/*     */   public IsometricTiledMapRenderer(TiledMap map, float unitScale, Batch batch) {
/*  59 */     super(map, unitScale, batch);
/*  60 */     init();
/*     */   }
/*     */ 
/*     */   
/*     */   private void init() {
/*  65 */     this.isoTransform = new Matrix4();
/*  66 */     this.isoTransform.idt();
/*     */ 
/*     */     
/*  69 */     this.isoTransform.scale((float)(Math.sqrt(2.0D) / 2.0D), (float)(Math.sqrt(2.0D) / 4.0D), 1.0F);
/*  70 */     this.isoTransform.rotate(0.0F, 0.0F, 1.0F, -45.0F);
/*     */ 
/*     */     
/*  73 */     this.invIsotransform = new Matrix4(this.isoTransform);
/*  74 */     this.invIsotransform.inv();
/*     */   }
/*     */   
/*     */   private Vector3 translateScreenToIso(Vector2 vec) {
/*  78 */     this.screenPos.set(vec.x, vec.y, 0.0F);
/*  79 */     this.screenPos.mul(this.invIsotransform);
/*     */     
/*  81 */     return this.screenPos;
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderTileLayer(TiledMapTileLayer layer) {
/*  86 */     Color batchColor = this.batch.getColor();
/*  87 */     float color = Color.toFloatBits(batchColor.r, batchColor.g, batchColor.b, batchColor.a * layer.getOpacity());
/*     */     
/*  89 */     float tileWidth = layer.getTileWidth() * this.unitScale;
/*  90 */     float tileHeight = layer.getTileHeight() * this.unitScale;
/*     */     
/*  92 */     float layerOffsetX = layer.getRenderOffsetX() * this.unitScale;
/*     */     
/*  94 */     float layerOffsetY = -layer.getRenderOffsetY() * this.unitScale;
/*     */     
/*  96 */     float halfTileWidth = tileWidth * 0.5F;
/*  97 */     float halfTileHeight = tileHeight * 0.5F;
/*     */ 
/*     */ 
/*     */     
/* 101 */     this.topRight.set(this.viewBounds.x + this.viewBounds.width - layerOffsetX, this.viewBounds.y - layerOffsetY);
/*     */     
/* 103 */     this.bottomLeft.set(this.viewBounds.x - layerOffsetX, this.viewBounds.y + this.viewBounds.height - layerOffsetY);
/*     */     
/* 105 */     this.topLeft.set(this.viewBounds.x - layerOffsetX, this.viewBounds.y - layerOffsetY);
/*     */     
/* 107 */     this.bottomRight.set(this.viewBounds.x + this.viewBounds.width - layerOffsetX, this.viewBounds.y + this.viewBounds.height - layerOffsetY);
/*     */ 
/*     */     
/* 110 */     int row1 = (int)((translateScreenToIso(this.topLeft)).y / tileWidth) - 2;
/* 111 */     int row2 = (int)((translateScreenToIso(this.bottomRight)).y / tileWidth) + 2;
/*     */     
/* 113 */     int col1 = (int)((translateScreenToIso(this.bottomLeft)).x / tileWidth) - 2;
/* 114 */     int col2 = (int)((translateScreenToIso(this.topRight)).x / tileWidth) + 2;
/*     */     
/* 116 */     for (int row = row2; row >= row1; row--) {
/* 117 */       for (int col = col1; col <= col2; col++) {
/* 118 */         float x = col * halfTileWidth + row * halfTileWidth;
/* 119 */         float y = row * halfTileHeight - col * halfTileHeight;
/*     */         
/* 121 */         TiledMapTileLayer.Cell cell = layer.getCell(col, row);
/* 122 */         if (cell != null) {
/* 123 */           TiledMapTile tile = cell.getTile();
/*     */           
/* 125 */           if (tile != null) {
/* 126 */             boolean flipX = cell.getFlipHorizontally();
/* 127 */             boolean flipY = cell.getFlipVertically();
/* 128 */             int rotations = cell.getRotation();
/*     */             
/* 130 */             TextureRegion region = tile.getTextureRegion();
/*     */             
/* 132 */             float x1 = x + tile.getOffsetX() * this.unitScale + layerOffsetX;
/* 133 */             float y1 = y + tile.getOffsetY() * this.unitScale + layerOffsetY;
/* 134 */             float x2 = x1 + region.getRegionWidth() * this.unitScale;
/* 135 */             float y2 = y1 + region.getRegionHeight() * this.unitScale;
/*     */             
/* 137 */             float u1 = region.getU();
/* 138 */             float v1 = region.getV2();
/* 139 */             float u2 = region.getU2();
/* 140 */             float v2 = region.getV();
/*     */             
/* 142 */             this.vertices[0] = x1;
/* 143 */             this.vertices[1] = y1;
/* 144 */             this.vertices[2] = color;
/* 145 */             this.vertices[3] = u1;
/* 146 */             this.vertices[4] = v1;
/*     */             
/* 148 */             this.vertices[5] = x1;
/* 149 */             this.vertices[6] = y2;
/* 150 */             this.vertices[7] = color;
/* 151 */             this.vertices[8] = u1;
/* 152 */             this.vertices[9] = v2;
/*     */             
/* 154 */             this.vertices[10] = x2;
/* 155 */             this.vertices[11] = y2;
/* 156 */             this.vertices[12] = color;
/* 157 */             this.vertices[13] = u2;
/* 158 */             this.vertices[14] = v2;
/*     */             
/* 160 */             this.vertices[15] = x2;
/* 161 */             this.vertices[16] = y1;
/* 162 */             this.vertices[17] = color;
/* 163 */             this.vertices[18] = u2;
/* 164 */             this.vertices[19] = v1;
/*     */             
/* 166 */             if (flipX) {
/* 167 */               float temp = this.vertices[3];
/* 168 */               this.vertices[3] = this.vertices[13];
/* 169 */               this.vertices[13] = temp;
/* 170 */               temp = this.vertices[8];
/* 171 */               this.vertices[8] = this.vertices[18];
/* 172 */               this.vertices[18] = temp;
/*     */             } 
/* 174 */             if (flipY) {
/* 175 */               float temp = this.vertices[4];
/* 176 */               this.vertices[4] = this.vertices[14];
/* 177 */               this.vertices[14] = temp;
/* 178 */               temp = this.vertices[9];
/* 179 */               this.vertices[9] = this.vertices[19];
/* 180 */               this.vertices[19] = temp;
/*     */             } 
/* 182 */             if (rotations != 0) {
/* 183 */               float f1; float tempU; float tempV; float f4; float f3; float f2; switch (rotations) {
/*     */                 case 1:
/* 185 */                   f1 = this.vertices[4];
/* 186 */                   this.vertices[4] = this.vertices[9];
/* 187 */                   this.vertices[9] = this.vertices[14];
/* 188 */                   this.vertices[14] = this.vertices[19];
/* 189 */                   this.vertices[19] = f1;
/*     */                   
/* 191 */                   f4 = this.vertices[3];
/* 192 */                   this.vertices[3] = this.vertices[8];
/* 193 */                   this.vertices[8] = this.vertices[13];
/* 194 */                   this.vertices[13] = this.vertices[18];
/* 195 */                   this.vertices[18] = f4;
/*     */                   break;
/*     */                 
/*     */                 case 2:
/* 199 */                   tempU = this.vertices[3];
/* 200 */                   this.vertices[3] = this.vertices[13];
/* 201 */                   this.vertices[13] = tempU;
/* 202 */                   tempU = this.vertices[8];
/* 203 */                   this.vertices[8] = this.vertices[18];
/* 204 */                   this.vertices[18] = tempU;
/* 205 */                   f3 = this.vertices[4];
/* 206 */                   this.vertices[4] = this.vertices[14];
/* 207 */                   this.vertices[14] = f3;
/* 208 */                   f3 = this.vertices[9];
/* 209 */                   this.vertices[9] = this.vertices[19];
/* 210 */                   this.vertices[19] = f3;
/*     */                   break;
/*     */                 
/*     */                 case 3:
/* 214 */                   tempV = this.vertices[4];
/* 215 */                   this.vertices[4] = this.vertices[19];
/* 216 */                   this.vertices[19] = this.vertices[14];
/* 217 */                   this.vertices[14] = this.vertices[9];
/* 218 */                   this.vertices[9] = tempV;
/*     */                   
/* 220 */                   f2 = this.vertices[3];
/* 221 */                   this.vertices[3] = this.vertices[18];
/* 222 */                   this.vertices[18] = this.vertices[13];
/* 223 */                   this.vertices[13] = this.vertices[8];
/* 224 */                   this.vertices[8] = f2;
/*     */                   break;
/*     */               } 
/*     */             
/*     */             } 
/* 229 */             this.batch.draw(region.getTexture(), this.vertices, 0, 20);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\renderers\IsometricTiledMapRenderer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */