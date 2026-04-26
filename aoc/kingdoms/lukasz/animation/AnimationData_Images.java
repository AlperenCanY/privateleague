/*    */ package aoc.kingdoms.lukasz.animation;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.graphics.Texture;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AnimationData_Images
/*    */ {
/* 16 */   protected List<Image> lAnimation = new ArrayList<>();
/* 17 */   private int iNumOfFrames = 0;
/*    */   
/*    */   protected AnimationData_Type animationType;
/*    */   
/* 21 */   protected int ANIMATION_DURATION = 0;
/* 22 */   protected int ANIMATION_FRAME_TIME = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public AnimationData_Images(String sImagesPath, int numOfImages, AnimationData_Type animationType, int ANIMATION_DURATION, int ANIMATION_FRAME_TIME) {
/* 27 */     for (int i = 0; i < numOfImages; i++) {
/* 28 */       this.lAnimation.add(ImageManager.loadImage(sImagesPath.replaceAll("%03u", "" + i), Texture.TextureFilter.Nearest));
/*    */     }
/*    */     
/* 31 */     this.iNumOfFrames = this.lAnimation.size();
/*    */     
/* 33 */     this.animationType = animationType;
/* 34 */     this.ANIMATION_DURATION = ANIMATION_DURATION;
/* 35 */     this.ANIMATION_FRAME_TIME = ANIMATION_FRAME_TIME;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void drawFrame(SpriteBatch oSB, int nPosX, int nPosY, int currentFrameID) {
/* 41 */     ((Image)this.lAnimation.get(currentFrameID)).draw(oSB, Game.mapCoords.getPosX() + nPosX - ((Image)this.lAnimation.get(currentFrameID)).getWidth() / 2, Game.mapCoords.getPosY() + nPosY - ((Image)this.lAnimation.get(currentFrameID)).getHeight() / 2);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getNumOfFrames() {
/* 47 */     return this.iNumOfFrames;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\animation\AnimationData_Images.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */