/*    */ package aoc.kingdoms.lukasz.menu;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ClickAnimation
/*    */ {
/*    */   public int iX;
/*    */   public int iY;
/*    */   public int iWMax;
/*    */   public int iHMax;
/*    */   public static final float ANIMATION_DURATION = 400.0F;
/* 23 */   public long animationTime = 0L;
/* 24 */   public float fPerc = 1.0F;
/*    */   
/*    */   public float extraSpeed;
/*    */ 
/*    */   
/*    */   public static class ClickXY
/*    */   {
/*    */     public float fX;
/*    */     public float fY;
/*    */     public float speedX;
/*    */     public float speedY;
/*    */     public float width;
/*    */     
/*    */     public ClickXY(float fX, float fY, float speedX, float speedY) {
/* 38 */       this.fX = fX;
/* 39 */       this.fY = fY;
/* 40 */       this.speedX = speedX;
/* 41 */       this.speedY = speedY;
/*    */       
/* 43 */       this.width = GameValues.clickAnim.CLICK_WIDTH;
/*    */       
/* 45 */       if (GameValues.clickAnim.CLICK_WIDTH_RANDOM >= 2.0F) {
/* 46 */         this.width += Game.oR.nextInt((int)GameValues.clickAnim.CLICK_WIDTH_RANDOM);
/*    */       }
/*    */     }
/*    */   }
/*    */   
/* 51 */   public List<ClickXY> clickXY = new ArrayList<>();
/* 52 */   public int clickXYSize = 0;
/*    */   
/*    */   public ClickAnimation(int iX, int iY, int iWMax, int iHMax) {
/* 55 */     this.iX = iX;
/* 56 */     this.iY = iY;
/*    */     
/* 58 */     this.iWMax = iWMax;
/* 59 */     this.iHMax = iHMax;
/*    */     
/* 61 */     this.extraSpeed = 1.35F + Game.oR.nextInt(50) / 100.0F;
/*    */     
/* 63 */     this.animationTime = CFG.currentTimeMillis;
/*    */     
/* 65 */     for (int i = GameValues.clickAnim.CLICK_ANIM_X.length - 1; i >= 0; i--) {
/* 66 */       this.clickXY.add(new ClickXY(iWMax * GameValues.clickAnim.CLICK_ANIM_X[i], iHMax * GameValues.clickAnim.CLICK_ANIM_Y[i], GameValues.clickAnim.CLICK_ANIM_SPEED_X[i], GameValues.clickAnim.CLICK_ANIM_SPEED_Y[i]));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 72 */     this.clickXYSize = this.clickXY.size();
/*    */   }
/*    */   
/*    */   public boolean draw(SpriteBatch oSB) {
/* 76 */     boolean out = false;
/*    */     
/* 78 */     this.fPerc -= (float)(CFG.currentTimeMillis - this.animationTime) / 400.0F;
/* 79 */     this.animationTime = CFG.currentTimeMillis;
/*    */     
/* 81 */     if (this.fPerc <= 0.0F) {
/* 82 */       this.fPerc = 0.0F;
/* 83 */       out = true;
/*    */     } 
/*    */     
/* 86 */     Renderer.shapeDrawer.setColor(new Color((getColor()).r, (getColor()).g, (getColor()).b, 0.65F * this.fPerc));
/*    */     
/* 88 */     for (int i = 0; i < this.clickXYSize; i++) {
/* 89 */       Renderer.shapeDrawer.filledCircle((this.iX + (int)((ClickXY)this.clickXY.get(i)).fX), (-this.iY + (int)((ClickXY)this.clickXY.get(i)).fY), ((ClickXY)this.clickXY.get(i)).width * this.fPerc);
/*    */       
/* 91 */       ((ClickXY)this.clickXY.get(i)).fX += ((ClickXY)this.clickXY.get(i)).speedX * this.extraSpeed;
/* 92 */       ((ClickXY)this.clickXY.get(i)).fY += ((ClickXY)this.clickXY.get(i)).speedY * this.extraSpeed * (0.75F + 0.25F * this.fPerc);
/*    */     } 
/*    */     
/* 95 */     return out;
/*    */   }
/*    */   
/*    */   public Color getColor() {
/* 99 */     return ProvinceDraw.progressBar;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\ClickAnimation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */