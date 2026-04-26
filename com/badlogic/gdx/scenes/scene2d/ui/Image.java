/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.NinePatch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.TransformDrawable;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Scaling;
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
/*     */ public class Image
/*     */   extends Widget
/*     */ {
/*     */   private Scaling scaling;
/*  38 */   private int align = 1;
/*     */   
/*     */   private float imageX;
/*     */   private float imageY;
/*     */   
/*     */   public Image() {
/*  44 */     this((Drawable)null);
/*     */   }
/*     */   private float imageWidth; private float imageHeight;
/*     */   private Drawable drawable;
/*     */   
/*     */   public Image(@Null NinePatch patch) {
/*  50 */     this((Drawable)new NinePatchDrawable(patch), Scaling.stretch, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Image(@Null TextureRegion region) {
/*  56 */     this((Drawable)new TextureRegionDrawable(region), Scaling.stretch, 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public Image(Texture texture) {
/*  61 */     this((Drawable)new TextureRegionDrawable(new TextureRegion(texture)));
/*     */   }
/*     */ 
/*     */   
/*     */   public Image(Skin skin, String drawableName) {
/*  66 */     this(skin.getDrawable(drawableName), Scaling.stretch, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Image(@Null Drawable drawable) {
/*  72 */     this(drawable, Scaling.stretch, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Image(@Null Drawable drawable, Scaling scaling) {
/*  78 */     this(drawable, scaling, 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public Image(@Null Drawable drawable, Scaling scaling, int align) {
/*  83 */     setDrawable(drawable);
/*  84 */     this.scaling = scaling;
/*  85 */     this.align = align;
/*  86 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public void layout() {
/*  90 */     if (this.drawable == null)
/*     */       return; 
/*  92 */     float regionWidth = this.drawable.getMinWidth();
/*  93 */     float regionHeight = this.drawable.getMinHeight();
/*  94 */     float width = getWidth();
/*  95 */     float height = getHeight();
/*     */     
/*  97 */     Vector2 size = this.scaling.apply(regionWidth, regionHeight, width, height);
/*  98 */     this.imageWidth = size.x;
/*  99 */     this.imageHeight = size.y;
/*     */     
/* 101 */     if ((this.align & 0x8) != 0) {
/* 102 */       this.imageX = 0.0F;
/* 103 */     } else if ((this.align & 0x10) != 0) {
/* 104 */       this.imageX = (int)(width - this.imageWidth);
/*     */     } else {
/* 106 */       this.imageX = (int)(width / 2.0F - this.imageWidth / 2.0F);
/*     */     } 
/* 108 */     if ((this.align & 0x2) != 0) {
/* 109 */       this.imageY = (int)(height - this.imageHeight);
/* 110 */     } else if ((this.align & 0x4) != 0) {
/* 111 */       this.imageY = 0.0F;
/*     */     } else {
/* 113 */       this.imageY = (int)(height / 2.0F - this.imageHeight / 2.0F);
/*     */     } 
/*     */   }
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 117 */     validate();
/*     */     
/* 119 */     Color color = getColor();
/* 120 */     batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/*     */     
/* 122 */     float x = getX();
/* 123 */     float y = getY();
/* 124 */     float scaleX = getScaleX();
/* 125 */     float scaleY = getScaleY();
/*     */     
/* 127 */     if (this.drawable instanceof TransformDrawable) {
/* 128 */       float rotation = getRotation();
/* 129 */       if (scaleX != 1.0F || scaleY != 1.0F || rotation != 0.0F) {
/* 130 */         ((TransformDrawable)this.drawable).draw(batch, x + this.imageX, y + this.imageY, getOriginX() - this.imageX, getOriginY() - this.imageY, this.imageWidth, this.imageHeight, scaleX, scaleY, rotation);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 135 */     if (this.drawable != null) this.drawable.draw(batch, x + this.imageX, y + this.imageY, this.imageWidth * scaleX, this.imageHeight * scaleY); 
/*     */   }
/*     */   
/*     */   public void setDrawable(Skin skin, String drawableName) {
/* 139 */     setDrawable(skin.getDrawable(drawableName));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDrawable(@Null Drawable drawable) {
/* 146 */     if (this.drawable == drawable)
/* 147 */       return;  if (drawable != null) {
/* 148 */       if (getPrefWidth() != drawable.getMinWidth() || getPrefHeight() != drawable.getMinHeight()) invalidateHierarchy(); 
/*     */     } else {
/* 150 */       invalidateHierarchy();
/* 151 */     }  this.drawable = drawable;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public Drawable getDrawable() {
/* 156 */     return this.drawable;
/*     */   }
/*     */   
/*     */   public void setScaling(Scaling scaling) {
/* 160 */     if (scaling == null) throw new IllegalArgumentException("scaling cannot be null."); 
/* 161 */     this.scaling = scaling;
/* 162 */     invalidate();
/*     */   }
/*     */   
/*     */   public void setAlign(int align) {
/* 166 */     this.align = align;
/* 167 */     invalidate();
/*     */   }
/*     */   
/*     */   public int getAlign() {
/* 171 */     return this.align;
/*     */   }
/*     */   
/*     */   public float getMinWidth() {
/* 175 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public float getMinHeight() {
/* 179 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 183 */     if (this.drawable != null) return this.drawable.getMinWidth(); 
/* 184 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 188 */     if (this.drawable != null) return this.drawable.getMinHeight(); 
/* 189 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public float getImageX() {
/* 193 */     return this.imageX;
/*     */   }
/*     */   
/*     */   public float getImageY() {
/* 197 */     return this.imageY;
/*     */   }
/*     */   
/*     */   public float getImageWidth() {
/* 201 */     return this.imageWidth;
/*     */   }
/*     */   
/*     */   public float getImageHeight() {
/* 205 */     return this.imageHeight;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 209 */     String name = getName();
/* 210 */     if (name != null) return name; 
/* 211 */     String className = getClass().getName();
/* 212 */     int dotIndex = className.lastIndexOf('.');
/* 213 */     if (dotIndex != -1) className = className.substring(dotIndex + 1); 
/* 214 */     return ((className.indexOf('$') != -1) ? "Image " : "") + className + ": " + this.drawable;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Image.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */