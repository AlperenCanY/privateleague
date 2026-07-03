/*    */ package aoc.kingdoms.lukasz.jakowski.Renderer;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class SparksAnimation
/*    */ {
/* 11 */   public int currentIMG = 0;
/* 12 */   public long ANIMATION_TIME = 0L;
/*    */   
/*    */   public void draw(SpriteBatch oSB, int posX, int posY, int width, int height) {
/* 15 */     ((Image)Images.sparks.get(this.currentIMG)).draw(oSB, posX, posY, width, height);
/*    */     
/* 17 */     updateAnimation();
/*    */   }
/*    */   
/*    */   public void draw(SpriteBatch oSB, int posX, int posY, int width, int height, boolean flipX, boolean flipY) {
/* 21 */     ((Image)Images.sparks.get(this.currentIMG)).draw(oSB, posX, posY, width, height, flipX, flipY);
/*    */     
/* 23 */     updateAnimation();
/*    */   }
/*    */   
/*    */   public void draw2(SpriteBatch oSB, int posX, int posY, int width, int height) {
/* 27 */     ((Image)Images.sparks.get(this.currentIMG)).draw2(oSB, posX, posY, width, height);
/*    */     
/* 29 */     updateAnimation();
/*    */   }
/*    */   
/*    */   public void draw2(SpriteBatch oSB, int posX, int posY, int width, int height, boolean flipX, boolean flipY) {
/* 33 */     ((Image)Images.sparks.get(this.currentIMG)).draw2(oSB, posX, posY, width, height, flipX, flipY);
/*    */     
/* 35 */     updateAnimation();
/*    */   }
/*    */   
/*    */   public void updateAnimation() {
/* 39 */     if (CFG.currentTimeMillis - this.ANIMATION_TIME > 45L) {
/* 40 */       this.ANIMATION_TIME = CFG.currentTimeMillis;
/* 41 */       this.currentIMG++;
/*    */       
/* 43 */       if (this.currentIMG >= Images.SPARKS_SIZE)
/* 44 */         this.currentIMG = 0; 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Renderer\SparksAnimation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */