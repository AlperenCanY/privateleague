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
/*     */ public class HexagonalTiledMapRenderer
/*     */   extends BatchTiledMapRenderer
/*     */ {
/*     */   private boolean staggerAxisX = true;
/*     */   private boolean staggerIndexEven = false;
/*  39 */   private float hexSideLength = 0.0F;
/*     */   
/*     */   public HexagonalTiledMapRenderer(TiledMap map) {
/*  42 */     super(map);
/*  43 */     init(map);
/*     */   }
/*     */   
/*     */   public HexagonalTiledMapRenderer(TiledMap map, float unitScale) {
/*  47 */     super(map, unitScale);
/*  48 */     init(map);
/*     */   }
/*     */   
/*     */   public HexagonalTiledMapRenderer(TiledMap map, Batch batch) {
/*  52 */     super(map, batch);
/*  53 */     init(map);
/*     */   }
/*     */   
/*     */   public HexagonalTiledMapRenderer(TiledMap map, float unitScale, Batch batch) {
/*  57 */     super(map, unitScale, batch);
/*  58 */     init(map);
/*     */   }
/*     */   
/*     */   private void init(TiledMap map) {
/*  62 */     String axis = (String)map.getProperties().get("staggeraxis", String.class);
/*  63 */     if (axis != null) {
/*  64 */       if (axis.equals("x")) {
/*  65 */         this.staggerAxisX = true;
/*     */       } else {
/*  67 */         this.staggerAxisX = false;
/*     */       } 
/*     */     }
/*     */     
/*  71 */     String index = (String)map.getProperties().get("staggerindex", String.class);
/*  72 */     if (index != null) {
/*  73 */       if (index.equals("even")) {
/*  74 */         this.staggerIndexEven = true;
/*     */       } else {
/*  76 */         this.staggerIndexEven = false;
/*     */       } 
/*     */     }
/*     */     
/*  80 */     Integer length = (Integer)map.getProperties().get("hexsidelength", Integer.class);
/*  81 */     if (length != null) {
/*  82 */       this.hexSideLength = length.intValue();
/*     */     }
/*  84 */     else if (this.staggerAxisX) {
/*  85 */       length = (Integer)map.getProperties().get("tilewidth", Integer.class);
/*  86 */       if (length != null) {
/*  87 */         this.hexSideLength = 0.5F * length.intValue();
/*     */       } else {
/*  89 */         TiledMapTileLayer tmtl = (TiledMapTileLayer)map.getLayers().get(0);
/*  90 */         this.hexSideLength = 0.5F * tmtl.getTileWidth();
/*     */       } 
/*     */     } else {
/*  93 */       length = (Integer)map.getProperties().get("tileheight", Integer.class);
/*  94 */       if (length != null) {
/*  95 */         this.hexSideLength = 0.5F * length.intValue();
/*     */       } else {
/*  97 */         TiledMapTileLayer tmtl = (TiledMapTileLayer)map.getLayers().get(0);
/*  98 */         this.hexSideLength = 0.5F * tmtl.getTileHeight();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderTileLayer(TiledMapTileLayer layer) {
/* 106 */     Color batchColor = this.batch.getColor();
/* 107 */     float color = Color.toFloatBits(batchColor.r, batchColor.g, batchColor.b, batchColor.a * layer.getOpacity());
/*     */     
/* 109 */     int layerWidth = layer.getWidth();
/* 110 */     int layerHeight = layer.getHeight();
/*     */     
/* 112 */     float layerTileWidth = layer.getTileWidth() * this.unitScale;
/* 113 */     float layerTileHeight = layer.getTileHeight() * this.unitScale;
/*     */     
/* 115 */     float layerOffsetX = layer.getRenderOffsetX() * this.unitScale;
/*     */     
/* 117 */     float layerOffsetY = -layer.getRenderOffsetY() * this.unitScale;
/*     */     
/* 119 */     float layerHexLength = this.hexSideLength * this.unitScale;
/*     */     
/* 121 */     if (this.staggerAxisX) {
/* 122 */       float tileWidthLowerCorner = (layerTileWidth - layerHexLength) / 2.0F;
/* 123 */       float tileWidthUpperCorner = (layerTileWidth + layerHexLength) / 2.0F;
/* 124 */       float layerTileHeight50 = layerTileHeight * 0.5F;
/*     */       
/* 126 */       int row1 = Math.max(0, (int)((this.viewBounds.y - layerTileHeight50 - layerOffsetX) / layerTileHeight));
/* 127 */       int row2 = Math.min(layerHeight, (int)((this.viewBounds.y + this.viewBounds.height + layerTileHeight - layerOffsetX) / layerTileHeight));
/*     */ 
/*     */       
/* 130 */       int col1 = Math.max(0, (int)((this.viewBounds.x - tileWidthLowerCorner - layerOffsetY) / tileWidthUpperCorner));
/* 131 */       int col2 = Math.min(layerWidth, (int)((this.viewBounds.x + this.viewBounds.width + tileWidthUpperCorner - layerOffsetY) / tileWidthUpperCorner));
/*     */ 
/*     */ 
/*     */       
/* 135 */       int colA = (this.staggerIndexEven == ((col1 % 2 == 0))) ? (col1 + 1) : col1;
/* 136 */       int colB = (this.staggerIndexEven == ((col1 % 2 == 0))) ? col1 : (col1 + 1);
/*     */       
/* 138 */       for (int row = row2 - 1; row >= row1; row--) {
/* 139 */         int col; for (col = colA; col < col2; col += 2) {
/* 140 */           renderCell(layer.getCell(col, row), tileWidthUpperCorner * col + layerOffsetX, layerTileHeight50 + layerTileHeight * row + layerOffsetY, color);
/*     */         }
/*     */         
/* 143 */         for (col = colB; col < col2; col += 2) {
/* 144 */           renderCell(layer.getCell(col, row), tileWidthUpperCorner * col + layerOffsetX, layerTileHeight * row + layerOffsetY, color);
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 149 */       float tileHeightLowerCorner = (layerTileHeight - layerHexLength) / 2.0F;
/* 150 */       float tileHeightUpperCorner = (layerTileHeight + layerHexLength) / 2.0F;
/* 151 */       float layerTileWidth50 = layerTileWidth * 0.5F;
/*     */       
/* 153 */       int row1 = Math.max(0, (int)((this.viewBounds.y - tileHeightLowerCorner - layerOffsetX) / tileHeightUpperCorner));
/* 154 */       int row2 = Math.min(layerHeight, (int)((this.viewBounds.y + this.viewBounds.height + tileHeightUpperCorner - layerOffsetX) / tileHeightUpperCorner));
/*     */ 
/*     */       
/* 157 */       int col1 = Math.max(0, (int)((this.viewBounds.x - layerTileWidth50 - layerOffsetY) / layerTileWidth));
/* 158 */       int col2 = Math.min(layerWidth, (int)((this.viewBounds.x + this.viewBounds.width + layerTileWidth - layerOffsetY) / layerTileWidth));
/*     */ 
/*     */       
/* 161 */       float shiftX = 0.0F;
/* 162 */       for (int row = row2 - 1; row >= row1; row--) {
/*     */         
/* 164 */         if (((row % 2 == 0)) == this.staggerIndexEven) {
/* 165 */           shiftX = layerTileWidth50;
/*     */         } else {
/* 167 */           shiftX = 0.0F;
/* 168 */         }  for (int col = col1; col < col2; col++) {
/* 169 */           renderCell(layer.getCell(col, row), layerTileWidth * col + shiftX + layerOffsetX, tileHeightUpperCorner * row + layerOffsetY, color);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderCell(TiledMapTileLayer.Cell cell, float x, float y, float color) {
/* 178 */     if (cell != null) {
/* 179 */       TiledMapTile tile = cell.getTile();
/* 180 */       if (tile != null) {
/* 181 */         if (tile instanceof com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile)
/*     */           return; 
/* 183 */         boolean flipX = cell.getFlipHorizontally();
/* 184 */         boolean flipY = cell.getFlipVertically();
/* 185 */         int rotations = cell.getRotation();
/*     */         
/* 187 */         TextureRegion region = tile.getTextureRegion();
/*     */         
/* 189 */         float x1 = x + tile.getOffsetX() * this.unitScale;
/* 190 */         float y1 = y + tile.getOffsetY() * this.unitScale;
/* 191 */         float x2 = x1 + region.getRegionWidth() * this.unitScale;
/* 192 */         float y2 = y1 + region.getRegionHeight() * this.unitScale;
/*     */         
/* 194 */         float u1 = region.getU();
/* 195 */         float v1 = region.getV2();
/* 196 */         float u2 = region.getU2();
/* 197 */         float v2 = region.getV();
/*     */         
/* 199 */         this.vertices[0] = x1;
/* 200 */         this.vertices[1] = y1;
/* 201 */         this.vertices[2] = color;
/* 202 */         this.vertices[3] = u1;
/* 203 */         this.vertices[4] = v1;
/*     */         
/* 205 */         this.vertices[5] = x1;
/* 206 */         this.vertices[6] = y2;
/* 207 */         this.vertices[7] = color;
/* 208 */         this.vertices[8] = u1;
/* 209 */         this.vertices[9] = v2;
/*     */         
/* 211 */         this.vertices[10] = x2;
/* 212 */         this.vertices[11] = y2;
/* 213 */         this.vertices[12] = color;
/* 214 */         this.vertices[13] = u2;
/* 215 */         this.vertices[14] = v2;
/*     */         
/* 217 */         this.vertices[15] = x2;
/* 218 */         this.vertices[16] = y1;
/* 219 */         this.vertices[17] = color;
/* 220 */         this.vertices[18] = u2;
/* 221 */         this.vertices[19] = v1;
/*     */         
/* 223 */         if (flipX) {
/* 224 */           float temp = this.vertices[3];
/* 225 */           this.vertices[3] = this.vertices[13];
/* 226 */           this.vertices[13] = temp;
/* 227 */           temp = this.vertices[8];
/* 228 */           this.vertices[8] = this.vertices[18];
/* 229 */           this.vertices[18] = temp;
/*     */         } 
/* 231 */         if (flipY) {
/* 232 */           float temp = this.vertices[4];
/* 233 */           this.vertices[4] = this.vertices[14];
/* 234 */           this.vertices[14] = temp;
/* 235 */           temp = this.vertices[9];
/* 236 */           this.vertices[9] = this.vertices[19];
/* 237 */           this.vertices[19] = temp;
/*     */         } 
/* 239 */         if (rotations == 2) {
/* 240 */           float tempU = this.vertices[3];
/* 241 */           this.vertices[3] = this.vertices[13];
/* 242 */           this.vertices[13] = tempU;
/* 243 */           tempU = this.vertices[8];
/* 244 */           this.vertices[8] = this.vertices[18];
/* 245 */           this.vertices[18] = tempU;
/* 246 */           float tempV = this.vertices[4];
/* 247 */           this.vertices[4] = this.vertices[14];
/* 248 */           this.vertices[14] = tempV;
/* 249 */           tempV = this.vertices[9];
/* 250 */           this.vertices[9] = this.vertices[19];
/* 251 */           this.vertices[19] = tempV;
/*     */         } 
/* 253 */         this.batch.draw(region.getTexture(), this.vertices, 0, 20);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\tiled\renderers\HexagonalTiledMapRenderer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */