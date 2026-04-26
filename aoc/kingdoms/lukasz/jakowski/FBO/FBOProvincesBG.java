/*    */ package aoc.kingdoms.lukasz.jakowski.FBO;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.Texture;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import com.badlogic.gdx.graphics.glutils.FrameBuffer;
/*    */ 
/*    */ 
/*    */ public class FBOProvincesBG
/*    */ {
/* 13 */   public static FrameBuffer fboProvince_PBG = null;
/* 14 */   public static Texture textureProvince_PBG = null;
/*    */   
/* 16 */   public static int fboNumToGenerate_PB = 0;
/*    */   
/* 18 */   public static int lastPosX = -1;
/* 19 */   public static int lastPosY = -1;
/*    */   
/* 21 */   public static int fboPosX = -1;
/* 22 */   public static int fboPosY = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void redrawnProvinces() {
/* 27 */     lastPosX = -9194519;
/*    */   }
/*    */   
/*    */   public static final void disposeProvincesFBO() {
/* 31 */     if (fboProvince_PBG != null) {
/* 32 */       fboProvince_PBG.dispose();
/* 33 */       fboProvince_PBG = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static final void disposeProvincesTexture() {
/* 38 */     if (textureProvince_PBG != null) {
/* 39 */       textureProvince_PBG.dispose();
/* 40 */       textureProvince_PBG = null;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void updateFBO() {
/* 47 */     if (lastPosX == Game.mapCoords.getPosX() && lastPosY == Game.mapCoords.getPosY()) {
/* 48 */       fboNumToGenerate_PB++;
/*    */     } else {
/*    */       
/* 51 */       lastPosX = Game.mapCoords.getPosX();
/* 52 */       lastPosY = Game.mapCoords.getPosY();
/*    */       
/* 54 */       fboNumToGenerate_PB = 0;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void drawPBG(SpriteBatch oSB, float fAlpha) {
/* 61 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/* 62 */     draw(oSB, 0, 0, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, 1.0F, 1.0F, 0.0F, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, false, true);
/* 63 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final void draw(SpriteBatch oSB, int nPosX, int nPosY, int originX, int originY, int nWidth, int nHeight, float scaleX, float scaleY, float rotation, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/* 67 */     oSB.draw(textureProvince_PBG, nPosX, (-nPosY - CFG.GAME_HEIGHT), originX, originY, nWidth, nHeight, scaleX, scaleY, rotation, srcX, srcY, srcWidth, srcHeight, flipX, flipY);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\FBO\FBOProvincesBG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */