/*     */ package com.badlogic.gdx.maps;
/*     */ 
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class MapLayer
/*     */ {
/*  23 */   private String name = "";
/*  24 */   private float opacity = 1.0F;
/*     */   private boolean visible = true;
/*     */   private float offsetX;
/*     */   private float offsetY;
/*     */   private float renderOffsetX;
/*     */   private float renderOffsetY;
/*     */   private boolean renderOffsetDirty = true;
/*     */   private MapLayer parent;
/*  32 */   private MapObjects objects = new MapObjects();
/*  33 */   private MapProperties properties = new MapProperties();
/*     */ 
/*     */   
/*     */   public String getName() {
/*  37 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setName(String name) {
/*  42 */     this.name = name;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getOpacity() {
/*  47 */     return this.opacity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOpacity(float opacity) {
/*  52 */     this.opacity = opacity;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getOffsetX() {
/*  57 */     return this.offsetX;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOffsetX(float offsetX) {
/*  62 */     this.offsetX = offsetX;
/*  63 */     invalidateRenderOffset();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getOffsetY() {
/*  68 */     return this.offsetY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOffsetY(float offsetY) {
/*  73 */     this.offsetY = offsetY;
/*  74 */     invalidateRenderOffset();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRenderOffsetX() {
/*  79 */     if (this.renderOffsetDirty) calculateRenderOffsets(); 
/*  80 */     return this.renderOffsetX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRenderOffsetY() {
/*  85 */     if (this.renderOffsetDirty) calculateRenderOffsets(); 
/*  86 */     return this.renderOffsetY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void invalidateRenderOffset() {
/*  91 */     this.renderOffsetDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapLayer getParent() {
/*  96 */     return this.parent;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setParent(MapLayer parent) {
/* 101 */     if (parent == this) throw new GdxRuntimeException("Can't set self as the parent"); 
/* 102 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapObjects getObjects() {
/* 107 */     return this.objects;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isVisible() {
/* 112 */     return this.visible;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 117 */     this.visible = visible;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapProperties getProperties() {
/* 122 */     return this.properties;
/*     */   }
/*     */   
/*     */   protected void calculateRenderOffsets() {
/* 126 */     if (this.parent != null) {
/* 127 */       this.parent.calculateRenderOffsets();
/* 128 */       this.renderOffsetX = this.parent.getRenderOffsetX() + this.offsetX;
/* 129 */       this.renderOffsetY = this.parent.getRenderOffsetY() + this.offsetY;
/*     */     } else {
/* 131 */       this.renderOffsetX = this.offsetX;
/* 132 */       this.renderOffsetY = this.offsetY;
/*     */     } 
/* 134 */     this.renderOffsetDirty = false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\MapLayer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */