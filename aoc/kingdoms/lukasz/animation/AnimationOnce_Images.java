/*    */ package aoc.kingdoms.lukasz.animation;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AnimationOnce_Images
/*    */ {
/*    */   private float fPosX;
/*    */   private float fPosY;
/* 15 */   private int currentFrameID = 0;
/*    */   
/*    */   private long ANIMATION_LAST_UPDATE_TIME;
/*    */   
/*    */   private boolean animationFinished = false;
/*    */ 
/*    */   
/*    */   public AnimationOnce_Images(int nPosX, int nPosY) {
/* 23 */     this.fPosX = nPosX;
/* 24 */     this.fPosY = nPosY;
/*    */     
/* 26 */     this.ANIMATION_LAST_UPDATE_TIME = CFG.currentTimeMillis;
/*    */   }
/*    */   
/*    */   public AnimationData_Images getAnimationData_Images() {
/* 30 */     return Game.animationManager.animationMove;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void update() {
/* 36 */     if (CFG.currentTimeMillis > this.ANIMATION_LAST_UPDATE_TIME + (getAnimationData_Images()).ANIMATION_FRAME_TIME) {
/* 37 */       if (++this.currentFrameID >= getAnimationData_Images().getNumOfFrames()) {
/* 38 */         switch ((getAnimationData_Images()).animationType) {
/*    */           case LOOP:
/* 40 */             this.currentFrameID = 0;
/*    */             break;
/*    */           
/*    */           case ONCE:
/* 44 */             this.currentFrameID = 0;
/* 45 */             this.animationFinished = true;
/*    */             break;
/*    */         } 
/*    */ 
/*    */       
/*    */       }
/* 51 */       this.ANIMATION_LAST_UPDATE_TIME = CFG.currentTimeMillis;
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void draw(SpriteBatch oSB) {
/* 56 */     getAnimationData_Images().drawFrame(oSB, getPosX(), getPosY(), this.currentFrameID);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getPosX() {
/* 62 */     return (int)this.fPosX;
/*    */   }
/*    */   
/*    */   public void setPosX(float fPosX) {
/* 66 */     this.fPosX = fPosX;
/*    */   }
/*    */   
/*    */   public int getPosY() {
/* 70 */     return (int)this.fPosY;
/*    */   }
/*    */   
/*    */   public void setPosY(float fPosY) {
/* 74 */     this.fPosY = fPosY;
/*    */   }
/*    */   
/*    */   public boolean getAnimationFinished() {
/* 78 */     return this.animationFinished;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\animation\AnimationOnce_Images.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */