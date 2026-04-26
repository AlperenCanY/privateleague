/*    */ package aoc.kingdoms.lukasz.units;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.ImageRegion;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class Animation_Unit
/*    */ {
/*    */   private ImageRegion animation;
/* 14 */   private int iNumOfFrames = 0;
/*    */   
/* 16 */   public int ANIMATION_FRAME_TIME = 48;
/*    */ 
/*    */   
/*    */   protected Hitbox hitbox;
/*    */ 
/*    */   
/*    */   protected Animation_Unit(String sFilePath, int regionWidth, int regionHeight, Hitbox hitbox, int FRAME_TIME) {
/* 23 */     this.animation = ImageManager.loadImageRegion(sFilePath, regionWidth, regionHeight);
/* 24 */     this.iNumOfFrames = this.animation.getHeight() / this.animation.getRegionHeight();
/*    */     
/* 26 */     this.hitbox = hitbox;
/*    */     
/* 28 */     this.ANIMATION_FRAME_TIME = FRAME_TIME;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void drawFrame(SpriteBatch oSB, int nPosX, int nPosY, int nDirection, int currentFrameID) {
/* 35 */     this.animation.getTextureRegion().setRegion(nDirection * this.animation.getRegionWidth(), currentFrameID * this.animation.getRegionHeight(), this.animation.getRegionWidth(), this.animation.getRegionHeight());
/*    */     
/* 37 */     this.animation.drawRegion(oSB, nPosX + Game.mapCoords.getPosX() - this.animation.getRegionWidth() / 2, nPosY + Game.mapCoords.getPosY() - this.animation.getRegionHeight());
/*    */   }
/*    */   
/*    */   public final void drawFrameHitboxes(SpriteBatch oSB, int nPosX, int nPosY) {
/* 41 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.4F));
/* 42 */     Renderer.drawRect(oSB, nPosX + Game.mapCoords.getPosX() - this.animation.getRegionWidth() / 2 + this.hitbox.getPosX(), nPosY + Game.mapCoords.getPosY() - this.animation.getRegionHeight() + this.hitbox.getPosY(), this.hitbox.getWidth(), this.hitbox.getHeight());
/* 43 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected int getNumOfFrames() {
/* 49 */     return this.iNumOfFrames;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukas\\units\Animation_Unit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */