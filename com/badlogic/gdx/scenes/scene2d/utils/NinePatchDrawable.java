/*    */ package com.badlogic.gdx.scenes.scene2d.utils;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.Batch;
/*    */ import com.badlogic.gdx.graphics.g2d.NinePatch;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NinePatchDrawable
/*    */   extends BaseDrawable
/*    */   implements TransformDrawable
/*    */ {
/*    */   private NinePatch patch;
/*    */   
/*    */   public NinePatchDrawable() {}
/*    */   
/*    */   public NinePatchDrawable(NinePatch patch) {
/* 40 */     setPatch(patch);
/*    */   }
/*    */   
/*    */   public NinePatchDrawable(NinePatchDrawable drawable) {
/* 44 */     super(drawable);
/* 45 */     this.patch = drawable.patch;
/*    */   }
/*    */   
/*    */   public void draw(Batch batch, float x, float y, float width, float height) {
/* 49 */     this.patch.draw(batch, x, y, width, height);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(Batch batch, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/* 54 */     this.patch.draw(batch, x, y, originX, originY, width, height, scaleX, scaleY, rotation);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setPatch(NinePatch patch) {
/* 60 */     this.patch = patch;
/* 61 */     if (patch != null) {
/* 62 */       setMinWidth(patch.getTotalWidth());
/* 63 */       setMinHeight(patch.getTotalHeight());
/* 64 */       setTopHeight(patch.getPadTop());
/* 65 */       setRightWidth(patch.getPadRight());
/* 66 */       setBottomHeight(patch.getPadBottom());
/* 67 */       setLeftWidth(patch.getPadLeft());
/*    */     } 
/*    */   }
/*    */   
/*    */   public NinePatch getPatch() {
/* 72 */     return this.patch;
/*    */   }
/*    */ 
/*    */   
/*    */   public NinePatchDrawable tint(Color tint) {
/* 77 */     NinePatchDrawable drawable = new NinePatchDrawable(this);
/* 78 */     drawable.patch = new NinePatch(drawable.getPatch(), tint);
/* 79 */     return drawable;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\NinePatchDrawable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */