/*     */ package com.badlogic.gdx.scenes.scene2d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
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
/*     */ public class TiledDrawable
/*     */   extends TextureRegionDrawable
/*     */ {
/*  27 */   private final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*  28 */   private float scale = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TiledDrawable(TextureRegion region) {
/*  35 */     super(region);
/*     */   }
/*     */   
/*     */   public TiledDrawable(TextureRegionDrawable drawable) {
/*  39 */     super(drawable);
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float x, float y, float width, float height) {
/*  43 */     float oldColor = batch.getPackedColor();
/*  44 */     batch.setColor(batch.getColor().mul(this.color));
/*     */     
/*  46 */     TextureRegion region = getRegion();
/*  47 */     float regionWidth = region.getRegionWidth() * this.scale, regionHeight = region.getRegionHeight() * this.scale;
/*  48 */     int fullX = (int)(width / regionWidth), fullY = (int)(height / regionHeight);
/*  49 */     float remainingX = width - regionWidth * fullX, remainingY = height - regionHeight * fullY;
/*  50 */     float startX = x, startY = y;
/*  51 */     float endX = x + width - remainingX, endY = y + height - remainingY;
/*  52 */     for (int i = 0; i < fullX; i++) {
/*  53 */       y = startY;
/*  54 */       for (int ii = 0; ii < fullY; ii++) {
/*  55 */         batch.draw(region, x, y, regionWidth, regionHeight);
/*  56 */         y += regionHeight;
/*     */       } 
/*  58 */       x += regionWidth;
/*     */     } 
/*  60 */     Texture texture = region.getTexture();
/*  61 */     float u = region.getU();
/*  62 */     float v2 = region.getV2();
/*  63 */     if (remainingX > 0.0F) {
/*     */       
/*  65 */       float u2 = u + remainingX / texture.getWidth() * this.scale;
/*  66 */       float v = region.getV();
/*  67 */       y = startY;
/*  68 */       for (int ii = 0; ii < fullY; ii++) {
/*  69 */         batch.draw(texture, x, y, remainingX, regionHeight, u, v2, u2, v);
/*  70 */         y += regionHeight;
/*     */       } 
/*     */       
/*  73 */       if (remainingY > 0.0F) {
/*  74 */         v = v2 - remainingY / texture.getHeight() * this.scale;
/*  75 */         batch.draw(texture, x, y, remainingX, remainingY, u, v2, u2, v);
/*     */       } 
/*     */     } 
/*  78 */     if (remainingY > 0.0F) {
/*     */       
/*  80 */       float u2 = region.getU2();
/*  81 */       float v = v2 - remainingY / texture.getHeight() * this.scale;
/*  82 */       x = startX;
/*  83 */       for (int j = 0; j < fullX; j++) {
/*  84 */         batch.draw(texture, x, y, regionWidth, remainingY, u, v2, u2, v);
/*  85 */         x += regionWidth;
/*     */       } 
/*     */     } 
/*     */     
/*  89 */     batch.setPackedColor(oldColor);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(Batch batch, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/*  94 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public Color getColor() {
/*  98 */     return this.color;
/*     */   }
/*     */   
/*     */   public void setScale(float scale) {
/* 102 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/* 106 */     return this.scale;
/*     */   }
/*     */   
/*     */   public TiledDrawable tint(Color tint) {
/* 110 */     TiledDrawable drawable = new TiledDrawable(this);
/* 111 */     drawable.color.set(tint);
/* 112 */     drawable.setLeftWidth(getLeftWidth());
/* 113 */     drawable.setRightWidth(getRightWidth());
/* 114 */     drawable.setTopHeight(getTopHeight());
/* 115 */     drawable.setBottomHeight(getBottomHeight());
/* 116 */     return drawable;
/*     */   }
/*     */   
/*     */   public TiledDrawable() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\TiledDrawable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */