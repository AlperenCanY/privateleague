/*    */ package aoc.kingdoms.lukasz.map.province.animation;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProvinceAnimationDot
/*    */ {
/*    */   public int iProvinceID;
/*    */   public Color dotColor;
/*    */   public int posX;
/*    */   public int posY;
/*    */   public static final float ANIMATION_DURATION = 1250.0F;
/* 20 */   public long animationTime = 0L;
/* 21 */   public float fPerc = 1.0F;
/*    */ 
/*    */ 
/*    */   
/*    */   public ProvinceAnimationDot(int nProvinceID, Color nColor) {
/* 26 */     this.iProvinceID = nProvinceID;
/* 27 */     this.dotColor = nColor;
/*    */     
/* 29 */     this.animationTime = CFG.currentTimeMillis;
/*    */     
/* 31 */     if (Game.getProvince(nProvinceID).getCitiesSize() > 0) {
/* 32 */       this.posX = Game.getProvince(nProvinceID).getCity(0).getPosX();
/* 33 */       this.posY = -Game.getProvince(nProvinceID).getCity(0).getPosY();
/*    */     } else {
/* 35 */       this.posX = Game.getProvince(nProvinceID).getCenterX();
/* 36 */       this.posY = -Game.getProvince(nProvinceID).getCenterY();
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean draw(SpriteBatch oSB, float nScale) {
/* 41 */     boolean out = false;
/*    */     
/* 43 */     this.fPerc -= (float)(CFG.currentTimeMillis - this.animationTime) / 1250.0F;
/* 44 */     this.animationTime = CFG.currentTimeMillis;
/*    */     
/* 46 */     if (this.fPerc <= 0.0F) {
/* 47 */       this.fPerc = 0.0F;
/* 48 */       out = true;
/*    */     } 
/*    */     
/* 51 */     if (Game.getProvince(this.iProvinceID).getDrawProvince()) {
/* 52 */       Renderer.shapeDrawer.setColor(new Color(this.dotColor.r, this.dotColor.g, this.dotColor.b, 0.15F * this.fPerc));
/*    */       
/* 54 */       Renderer.shapeDrawer.filledCircle((this.posX + Game.getProvince(this.iProvinceID).getTranslateProvincePosX()) * nScale, (this.posY - Game.mapCoords
/* 55 */           .getPosY()) * nScale, 20.0F * nScale * this.fPerc);
/*    */       
/* 57 */       Renderer.shapeDrawer.setColor(new Color(this.dotColor.r, this.dotColor.g, this.dotColor.b, 0.45F * this.fPerc));
/*    */       
/* 59 */       Renderer.shapeDrawer.filledCircle((this.posX + Game.getProvince(this.iProvinceID).getTranslateProvincePosX()) * nScale, (this.posY - Game.mapCoords
/* 60 */           .getPosY()) * nScale, 14.0F * nScale * this.fPerc);
/*    */     } 
/*    */     
/* 63 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\animation\ProvinceAnimationDot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */