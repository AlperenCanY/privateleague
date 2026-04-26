/*    */ package aoc.kingdoms.lukasz.jakowski;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.animation.AnimationData_Images;
/*    */ import aoc.kingdoms.lukasz.animation.AnimationOnce_Images;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ public class AnimationManager
/*    */ {
/*    */   public static final String IMAGE_REPLACE = "%03u";
/*    */   public AnimationData_Images animationMove;
/*    */   
/*    */   protected final void loadAnimations() {}
/*    */   
/* 30 */   private List<AnimationOnce_Images> animationOnceImages = new ArrayList<>();
/* 31 */   private int animationOnceImagesSize = 0;
/*    */   
/*    */   public final void addAnimationOnce(AnimationOnce_Images nAnimationOnceImages) {
/* 34 */     this.animationOnceImages.add(nAnimationOnceImages);
/* 35 */     this.animationOnceImagesSize = this.animationOnceImages.size();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void update() {
/* 41 */     for (int i = this.animationOnceImages.size() - 1; i >= 0; i--) {
/* 42 */       ((AnimationOnce_Images)this.animationOnceImages.get(i)).update();
/*    */       
/* 44 */       if (((AnimationOnce_Images)this.animationOnceImages.get(i)).getAnimationFinished()) {
/* 45 */         this.animationOnceImages.remove(i);
/*    */       }
/*    */     } 
/*    */     
/* 49 */     this.animationOnceImagesSize = this.animationOnceImages.size();
/*    */   }
/*    */   
/*    */   public final void draw(SpriteBatch oSB) {
/* 53 */     for (int i = 0; i < this.animationOnceImagesSize; i++) {
/* 54 */       ((AnimationOnce_Images)this.animationOnceImages.get(i)).draw(oSB);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public final void drawScaled(SpriteBatch oSB) {
/* 60 */     for (int i = this.clickAnimations.size() - 1; i >= 0; i--) {
/* 61 */       if (CFG.currentTimeMillis < ((ClickAnimation)this.clickAnimations.get(i)).clickTime + this.clickAnimationDuration) {
/* 62 */         oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.5F * (1.0F - (float)(CFG.currentTimeMillis - ((ClickAnimation)this.clickAnimations.get(i)).clickTime) / this.clickAnimationDuration)));
/*    */         
/* 64 */         ImageManager.getImage(Images.click).draw(oSB, 
/* 65 */             (int)((Game.mapCoords.getPosX() - ((ClickAnimation)this.clickAnimations.get(i)).clickPosX) * Game.mapScale.getCurrentScale()), 
/* 66 */             (int)((Game.mapCoords.getPosY() - ((ClickAnimation)this.clickAnimations.get(i)).clickPosY) * Game.mapScale.getCurrentScale()));
/*    */         
/* 68 */         oSB.setColor(Color.WHITE);
/*    */       } else {
/*    */         
/* 71 */         this.clickAnimations.remove(i);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/* 78 */   public List<ClickAnimation> clickAnimations = new ArrayList<>();
/*    */   
/* 80 */   public int clickAnimationDuration = 425;
/*    */   
/*    */   public class ClickAnimation {
/* 83 */     public long clickTime = 0L;
/*    */     
/* 85 */     public int clickPosX = 0;
/* 86 */     public int clickPosY = 0;
/*    */     
/*    */     public ClickAnimation(int nX, int nY) {
/* 89 */       this.clickTime = CFG.currentTimeMillis;
/* 90 */       this.clickPosX = Game.mapCoords.getPosX() - (int)(nX / Game.mapScale.getCurrentScale()) + ImageManager.getImage(Images.click).getWidth() / 2;
/* 91 */       this.clickPosY = Game.mapCoords.getPosY() - (int)(nY / Game.mapScale.getCurrentScale()) + ImageManager.getImage(Images.click).getHeight() / 2;
/*    */     }
/*    */   }
/*    */   
/*    */   public void clickAnimation(int nX, int nY) {
/* 96 */     this.clickAnimations.add(new ClickAnimation(nX, nY));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AnimationManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */