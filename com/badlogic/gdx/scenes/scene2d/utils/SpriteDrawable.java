/*    */ package com.badlogic.gdx.scenes.scene2d.utils;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.Batch;
/*    */ import com.badlogic.gdx.graphics.g2d.Sprite;
/*    */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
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
/*    */ public class SpriteDrawable
/*    */   extends BaseDrawable
/*    */   implements TransformDrawable
/*    */ {
/*    */   private Sprite sprite;
/*    */   
/*    */   public SpriteDrawable() {}
/*    */   
/*    */   public SpriteDrawable(Sprite sprite) {
/* 34 */     setSprite(sprite);
/*    */   }
/*    */   
/*    */   public SpriteDrawable(SpriteDrawable drawable) {
/* 38 */     super(drawable);
/* 39 */     setSprite(drawable.sprite);
/*    */   }
/*    */   
/*    */   public void draw(Batch batch, float x, float y, float width, float height) {
/* 43 */     Color spriteColor = this.sprite.getColor();
/* 44 */     float oldColor = spriteColor.toFloatBits();
/* 45 */     this.sprite.setColor(spriteColor.mul(batch.getColor()));
/*    */     
/* 47 */     this.sprite.setRotation(0.0F);
/* 48 */     this.sprite.setScale(1.0F, 1.0F);
/* 49 */     this.sprite.setBounds(x, y, width, height);
/* 50 */     this.sprite.draw(batch);
/*    */     
/* 52 */     this.sprite.setPackedColor(oldColor);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(Batch batch, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/* 58 */     Color spriteColor = this.sprite.getColor();
/* 59 */     float oldColor = spriteColor.toFloatBits();
/* 60 */     this.sprite.setColor(spriteColor.mul(batch.getColor()));
/*    */     
/* 62 */     this.sprite.setOrigin(originX, originY);
/* 63 */     this.sprite.setRotation(rotation);
/* 64 */     this.sprite.setScale(scaleX, scaleY);
/* 65 */     this.sprite.setBounds(x, y, width, height);
/* 66 */     this.sprite.draw(batch);
/*    */     
/* 68 */     this.sprite.setPackedColor(oldColor);
/*    */   }
/*    */   
/*    */   public void setSprite(Sprite sprite) {
/* 72 */     this.sprite = sprite;
/* 73 */     setMinWidth(sprite.getWidth());
/* 74 */     setMinHeight(sprite.getHeight());
/*    */   }
/*    */   
/*    */   public Sprite getSprite() {
/* 78 */     return this.sprite;
/*    */   }
/*    */ 
/*    */   
/*    */   public SpriteDrawable tint(Color tint) {
/*    */     Sprite newSprite;
/* 84 */     if (this.sprite instanceof TextureAtlas.AtlasSprite) {
/* 85 */       TextureAtlas.AtlasSprite atlasSprite = new TextureAtlas.AtlasSprite((TextureAtlas.AtlasSprite)this.sprite);
/*    */     } else {
/* 87 */       newSprite = new Sprite(this.sprite);
/* 88 */     }  newSprite.setColor(tint);
/* 89 */     newSprite.setSize(getMinWidth(), getMinHeight());
/* 90 */     SpriteDrawable drawable = new SpriteDrawable(newSprite);
/* 91 */     drawable.setLeftWidth(getLeftWidth());
/* 92 */     drawable.setRightWidth(getRightWidth());
/* 93 */     drawable.setTopHeight(getTopHeight());
/* 94 */     drawable.setBottomHeight(getBottomHeight());
/* 95 */     return drawable;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\SpriteDrawable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */