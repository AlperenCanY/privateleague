/*     */ package com.badlogic.gdx.scenes.scene2d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.reflect.ClassReflection;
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
/*     */ public class BaseDrawable
/*     */   implements Drawable
/*     */ {
/*     */   @Null
/*     */   private String name;
/*     */   private float leftWidth;
/*     */   private float rightWidth;
/*     */   private float topHeight;
/*     */   private float bottomHeight;
/*     */   private float minWidth;
/*     */   private float minHeight;
/*     */   
/*     */   public BaseDrawable() {}
/*     */   
/*     */   public BaseDrawable(Drawable drawable) {
/*  34 */     if (drawable instanceof BaseDrawable) this.name = ((BaseDrawable)drawable).getName(); 
/*  35 */     this.leftWidth = drawable.getLeftWidth();
/*  36 */     this.rightWidth = drawable.getRightWidth();
/*  37 */     this.topHeight = drawable.getTopHeight();
/*  38 */     this.bottomHeight = drawable.getBottomHeight();
/*  39 */     this.minWidth = drawable.getMinWidth();
/*  40 */     this.minHeight = drawable.getMinHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(Batch batch, float x, float y, float width, float height) {}
/*     */   
/*     */   public float getLeftWidth() {
/*  47 */     return this.leftWidth;
/*     */   }
/*     */   
/*     */   public void setLeftWidth(float leftWidth) {
/*  51 */     this.leftWidth = leftWidth;
/*     */   }
/*     */   
/*     */   public float getRightWidth() {
/*  55 */     return this.rightWidth;
/*     */   }
/*     */   
/*     */   public void setRightWidth(float rightWidth) {
/*  59 */     this.rightWidth = rightWidth;
/*     */   }
/*     */   
/*     */   public float getTopHeight() {
/*  63 */     return this.topHeight;
/*     */   }
/*     */   
/*     */   public void setTopHeight(float topHeight) {
/*  67 */     this.topHeight = topHeight;
/*     */   }
/*     */   
/*     */   public float getBottomHeight() {
/*  71 */     return this.bottomHeight;
/*     */   }
/*     */   
/*     */   public void setBottomHeight(float bottomHeight) {
/*  75 */     this.bottomHeight = bottomHeight;
/*     */   }
/*     */   
/*     */   public void setPadding(float topHeight, float leftWidth, float bottomHeight, float rightWidth) {
/*  79 */     setTopHeight(topHeight);
/*  80 */     setLeftWidth(leftWidth);
/*  81 */     setBottomHeight(bottomHeight);
/*  82 */     setRightWidth(rightWidth);
/*     */   }
/*     */   
/*     */   public float getMinWidth() {
/*  86 */     return this.minWidth;
/*     */   }
/*     */   
/*     */   public void setMinWidth(float minWidth) {
/*  90 */     this.minWidth = minWidth;
/*     */   }
/*     */   
/*     */   public float getMinHeight() {
/*  94 */     return this.minHeight;
/*     */   }
/*     */   
/*     */   public void setMinHeight(float minHeight) {
/*  98 */     this.minHeight = minHeight;
/*     */   }
/*     */   
/*     */   public void setMinSize(float minWidth, float minHeight) {
/* 102 */     setMinWidth(minWidth);
/* 103 */     setMinHeight(minHeight);
/*     */   }
/*     */   @Null
/*     */   public String getName() {
/* 107 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(@Null String name) {
/* 111 */     this.name = name;
/*     */   }
/*     */   @Null
/*     */   public String toString() {
/* 115 */     if (this.name == null) return ClassReflection.getSimpleName(getClass()); 
/* 116 */     return this.name;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\BaseDrawable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */