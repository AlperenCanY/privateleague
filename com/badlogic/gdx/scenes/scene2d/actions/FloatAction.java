/*    */ package com.badlogic.gdx.scenes.scene2d.actions;
/*    */ 
/*    */ import com.badlogic.gdx.math.Interpolation;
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
/*    */ 
/*    */ 
/*    */ public class FloatAction
/*    */   extends TemporalAction
/*    */ {
/*    */   private float start;
/*    */   private float end;
/*    */   private float value;
/*    */   
/*    */   public FloatAction() {
/* 30 */     this.start = 0.0F;
/* 31 */     this.end = 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public FloatAction(float start, float end) {
/* 36 */     this.start = start;
/* 37 */     this.end = end;
/*    */   }
/*    */ 
/*    */   
/*    */   public FloatAction(float start, float end, float duration) {
/* 42 */     super(duration);
/* 43 */     this.start = start;
/* 44 */     this.end = end;
/*    */   }
/*    */ 
/*    */   
/*    */   public FloatAction(float start, float end, float duration, @Null Interpolation interpolation) {
/* 49 */     super(duration, interpolation);
/* 50 */     this.start = start;
/* 51 */     this.end = end;
/*    */   }
/*    */   
/*    */   protected void begin() {
/* 55 */     this.value = this.start;
/*    */   }
/*    */   
/*    */   protected void update(float percent) {
/* 59 */     if (percent == 0.0F) {
/* 60 */       this.value = this.start;
/* 61 */     } else if (percent == 1.0F) {
/* 62 */       this.value = this.end;
/*    */     } else {
/* 64 */       this.value = this.start + (this.end - this.start) * percent;
/*    */     } 
/*    */   }
/*    */   
/*    */   public float getValue() {
/* 69 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setValue(float value) {
/* 74 */     this.value = value;
/*    */   }
/*    */   
/*    */   public float getStart() {
/* 78 */     return this.start;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setStart(float start) {
/* 83 */     this.start = start;
/*    */   }
/*    */   
/*    */   public float getEnd() {
/* 87 */     return this.end;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setEnd(float end) {
/* 92 */     this.end = end;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\FloatAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */