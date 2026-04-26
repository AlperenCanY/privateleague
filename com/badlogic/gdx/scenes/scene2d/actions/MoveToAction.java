/*     */ package com.badlogic.gdx.scenes.scene2d.actions;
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
/*     */ public class MoveToAction
/*     */   extends TemporalAction
/*     */ {
/*     */   private float startX;
/*     */   private float startY;
/*     */   private float endX;
/*     */   private float endY;
/*  26 */   private int alignment = 12;
/*     */   
/*     */   protected void begin() {
/*  29 */     this.startX = this.target.getX(this.alignment);
/*  30 */     this.startY = this.target.getY(this.alignment);
/*     */   }
/*     */   
/*     */   protected void update(float percent) {
/*     */     float x, y;
/*  35 */     if (percent == 0.0F) {
/*  36 */       x = this.startX;
/*  37 */       y = this.startY;
/*  38 */     } else if (percent == 1.0F) {
/*  39 */       x = this.endX;
/*  40 */       y = this.endY;
/*     */     } else {
/*  42 */       x = this.startX + (this.endX - this.startX) * percent;
/*  43 */       y = this.startY + (this.endY - this.startY) * percent;
/*     */     } 
/*  45 */     this.target.setPosition(x, y, this.alignment);
/*     */   }
/*     */   
/*     */   public void reset() {
/*  49 */     super.reset();
/*  50 */     this.alignment = 12;
/*     */   }
/*     */   
/*     */   public void setStartPosition(float x, float y) {
/*  54 */     this.startX = x;
/*  55 */     this.startY = y;
/*     */   }
/*     */   
/*     */   public void setPosition(float x, float y) {
/*  59 */     this.endX = x;
/*  60 */     this.endY = y;
/*     */   }
/*     */   
/*     */   public void setPosition(float x, float y, int alignment) {
/*  64 */     this.endX = x;
/*  65 */     this.endY = y;
/*  66 */     this.alignment = alignment;
/*     */   }
/*     */   
/*     */   public float getX() {
/*  70 */     return this.endX;
/*     */   }
/*     */   
/*     */   public void setX(float x) {
/*  74 */     this.endX = x;
/*     */   }
/*     */   
/*     */   public float getY() {
/*  78 */     return this.endY;
/*     */   }
/*     */   
/*     */   public void setY(float y) {
/*  82 */     this.endY = y;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getStartX() {
/*  87 */     return this.startX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getStartY() {
/*  92 */     return this.startY;
/*     */   }
/*     */   
/*     */   public int getAlignment() {
/*  96 */     return this.alignment;
/*     */   }
/*     */   
/*     */   public void setAlignment(int alignment) {
/* 100 */     this.alignment = alignment;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\MoveToAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */