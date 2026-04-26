/*    */ package com.badlogic.gdx.scenes.scene2d.utils;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.Texture;
/*    */ import com.badlogic.gdx.graphics.g2d.Batch;
/*    */ import com.badlogic.gdx.graphics.g2d.Sprite;
/*    */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
/*    */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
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
/*    */ public class TextureRegionDrawable
/*    */   extends BaseDrawable
/*    */   implements TransformDrawable
/*    */ {
/*    */   private TextureRegion region;
/*    */   
/*    */   public TextureRegionDrawable() {}
/*    */   
/*    */   public TextureRegionDrawable(Texture texture) {
/* 37 */     setRegion(new TextureRegion(texture));
/*    */   }
/*    */   
/*    */   public TextureRegionDrawable(TextureRegion region) {
/* 41 */     setRegion(region);
/*    */   }
/*    */   
/*    */   public TextureRegionDrawable(TextureRegionDrawable drawable) {
/* 45 */     super(drawable);
/* 46 */     setRegion(drawable.region);
/*    */   }
/*    */   
/*    */   public void draw(Batch batch, float x, float y, float width, float height) {
/* 50 */     batch.draw(this.region, x, y, width, height);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(Batch batch, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/* 55 */     batch.draw(this.region, x, y, originX, originY, width, height, scaleX, scaleY, rotation);
/*    */   }
/*    */   
/*    */   public void setRegion(TextureRegion region) {
/* 59 */     this.region = region;
/* 60 */     if (region != null) {
/* 61 */       setMinWidth(region.getRegionWidth());
/* 62 */       setMinHeight(region.getRegionHeight());
/*    */     } 
/*    */   }
/*    */   
/*    */   public TextureRegion getRegion() {
/* 67 */     return this.region;
/*    */   }
/*    */ 
/*    */   
/*    */   public Drawable tint(Color tint) {
/*    */     Sprite sprite;
/* 73 */     if (this.region instanceof TextureAtlas.AtlasRegion) {
/* 74 */       TextureAtlas.AtlasSprite atlasSprite = new TextureAtlas.AtlasSprite((TextureAtlas.AtlasRegion)this.region);
/*    */     } else {
/* 76 */       sprite = new Sprite(this.region);
/* 77 */     }  sprite.setColor(tint);
/* 78 */     sprite.setSize(getMinWidth(), getMinHeight());
/* 79 */     SpriteDrawable drawable = new SpriteDrawable(sprite);
/* 80 */     drawable.setLeftWidth(getLeftWidth());
/* 81 */     drawable.setRightWidth(getRightWidth());
/* 82 */     drawable.setTopHeight(getTopHeight());
/* 83 */     drawable.setBottomHeight(getBottomHeight());
/* 84 */     return drawable;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\TextureRegionDrawable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */