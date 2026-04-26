/*    */ package com.badlogic.gdx.scenes.scene2d.actions;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.utils.Null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ColorAction
/*    */   extends TemporalAction
/*    */ {
/*    */   private float startR;
/*    */   private float startG;
/*    */   private float startB;
/*    */   private float startA;
/*    */   @Null
/*    */   private Color color;
/* 29 */   private final Color end = new Color();
/*    */   
/*    */   protected void begin() {
/* 32 */     if (this.color == null) this.color = this.target.getColor(); 
/* 33 */     this.startR = this.color.r;
/* 34 */     this.startG = this.color.g;
/* 35 */     this.startB = this.color.b;
/* 36 */     this.startA = this.color.a;
/*    */   }
/*    */   
/*    */   protected void update(float percent) {
/* 40 */     if (percent == 0.0F) {
/* 41 */       this.color.set(this.startR, this.startG, this.startB, this.startA);
/* 42 */     } else if (percent == 1.0F) {
/* 43 */       this.color.set(this.end);
/*    */     } else {
/* 45 */       float r = this.startR + (this.end.r - this.startR) * percent;
/* 46 */       float g = this.startG + (this.end.g - this.startG) * percent;
/* 47 */       float b = this.startB + (this.end.b - this.startB) * percent;
/* 48 */       float a = this.startA + (this.end.a - this.startA) * percent;
/* 49 */       this.color.set(r, g, b, a);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void reset() {
/* 54 */     super.reset();
/* 55 */     this.color = null;
/*    */   }
/*    */   @Null
/*    */   public Color getColor() {
/* 59 */     return this.color;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setColor(@Null Color color) {
/* 65 */     this.color = color;
/*    */   }
/*    */   
/*    */   public Color getEndColor() {
/* 69 */     return this.end;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setEndColor(Color color) {
/* 74 */     this.end.set(color);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\ColorAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */