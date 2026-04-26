/*     */ package com.badlogic.gdx.utils.viewport;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Camera;
/*     */ import com.badlogic.gdx.graphics.OrthographicCamera;
/*     */ import com.badlogic.gdx.math.Vector2;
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
/*     */ public class ExtendViewport
/*     */   extends Viewport
/*     */ {
/*     */   private float minWorldWidth;
/*     */   private float minWorldHeight;
/*     */   private float maxWorldWidth;
/*     */   private float maxWorldHeight;
/*     */   
/*     */   public ExtendViewport(float minWorldWidth, float minWorldHeight) {
/*  34 */     this(minWorldWidth, minWorldHeight, 0.0F, 0.0F, (Camera)new OrthographicCamera());
/*     */   }
/*     */ 
/*     */   
/*     */   public ExtendViewport(float minWorldWidth, float minWorldHeight, Camera camera) {
/*  39 */     this(minWorldWidth, minWorldHeight, 0.0F, 0.0F, camera);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ExtendViewport(float minWorldWidth, float minWorldHeight, float maxWorldWidth, float maxWorldHeight) {
/*  45 */     this(minWorldWidth, minWorldHeight, maxWorldWidth, maxWorldHeight, (Camera)new OrthographicCamera());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExtendViewport(float minWorldWidth, float minWorldHeight, float maxWorldWidth, float maxWorldHeight, Camera camera) {
/*  52 */     this.minWorldWidth = minWorldWidth;
/*  53 */     this.minWorldHeight = minWorldHeight;
/*  54 */     this.maxWorldWidth = maxWorldWidth;
/*  55 */     this.maxWorldHeight = maxWorldHeight;
/*  56 */     setCamera(camera);
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(int screenWidth, int screenHeight, boolean centerCamera) {
/*  61 */     float worldWidth = this.minWorldWidth;
/*  62 */     float worldHeight = this.minWorldHeight;
/*  63 */     Vector2 scaled = Scaling.fit.apply(worldWidth, worldHeight, screenWidth, screenHeight);
/*     */ 
/*     */     
/*  66 */     int viewportWidth = Math.round(scaled.x);
/*  67 */     int viewportHeight = Math.round(scaled.y);
/*  68 */     if (viewportWidth < screenWidth) {
/*  69 */       float toViewportSpace = viewportHeight / worldHeight;
/*  70 */       float toWorldSpace = worldHeight / viewportHeight;
/*  71 */       float lengthen = (screenWidth - viewportWidth) * toWorldSpace;
/*  72 */       if (this.maxWorldWidth > 0.0F) lengthen = Math.min(lengthen, this.maxWorldWidth - this.minWorldWidth); 
/*  73 */       worldWidth += lengthen;
/*  74 */       viewportWidth += Math.round(lengthen * toViewportSpace);
/*  75 */     } else if (viewportHeight < screenHeight) {
/*  76 */       float toViewportSpace = viewportWidth / worldWidth;
/*  77 */       float toWorldSpace = worldWidth / viewportWidth;
/*  78 */       float lengthen = (screenHeight - viewportHeight) * toWorldSpace;
/*  79 */       if (this.maxWorldHeight > 0.0F) lengthen = Math.min(lengthen, this.maxWorldHeight - this.minWorldHeight); 
/*  80 */       worldHeight += lengthen;
/*  81 */       viewportHeight += Math.round(lengthen * toViewportSpace);
/*     */     } 
/*     */     
/*  84 */     setWorldSize(worldWidth, worldHeight);
/*     */ 
/*     */     
/*  87 */     setScreenBounds((screenWidth - viewportWidth) / 2, (screenHeight - viewportHeight) / 2, viewportWidth, viewportHeight);
/*     */     
/*  89 */     apply(centerCamera);
/*     */   }
/*     */   
/*     */   public float getMinWorldWidth() {
/*  93 */     return this.minWorldWidth;
/*     */   }
/*     */   
/*     */   public void setMinWorldWidth(float minWorldWidth) {
/*  97 */     this.minWorldWidth = minWorldWidth;
/*     */   }
/*     */   
/*     */   public float getMinWorldHeight() {
/* 101 */     return this.minWorldHeight;
/*     */   }
/*     */   
/*     */   public void setMinWorldHeight(float minWorldHeight) {
/* 105 */     this.minWorldHeight = minWorldHeight;
/*     */   }
/*     */   
/*     */   public float getMaxWorldWidth() {
/* 109 */     return this.maxWorldWidth;
/*     */   }
/*     */   
/*     */   public void setMaxWorldWidth(float maxWorldWidth) {
/* 113 */     this.maxWorldWidth = maxWorldWidth;
/*     */   }
/*     */   
/*     */   public float getMaxWorldHeight() {
/* 117 */     return this.maxWorldHeight;
/*     */   }
/*     */   
/*     */   public void setMaxWorldHeight(float maxWorldHeight) {
/* 121 */     this.maxWorldHeight = maxWorldHeight;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\viewport\ExtendViewport.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */