/*    */ package aoc.kingdoms.lukasz.jakowski.FBO;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.Texture;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import com.badlogic.gdx.graphics.glutils.FrameBuffer;
/*    */ 
/*    */ 
/*    */ public class FBOProvinceNames
/*    */ {
/* 14 */   public static FrameBuffer fboProvince_Names = null;
/* 15 */   public static Texture textureProvince_Names = null;
/*    */   
/* 17 */   public static int fboNumToGenerate_Names = 0;
/*    */   
/* 19 */   public static int lastPosX = -1;
/* 20 */   public static int lastPosY = -1;
/*    */   
/* 22 */   public static int fboPosX = -1;
/* 23 */   public static int fboPosY = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void redrawnProvinceNames() {
/* 28 */     lastPosX = -9194519;
/*    */   }
/*    */   
/*    */   public static final void disposeProvinceNamesFBO() {
/* 32 */     if (fboProvince_Names != null) {
/* 33 */       fboProvince_Names.dispose();
/* 34 */       fboProvince_Names = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static final void disposeProvinceNamesTexture() {
/* 39 */     if (textureProvince_Names != null) {
/* 40 */       textureProvince_Names.dispose();
/* 41 */       textureProvince_Names = null;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void updateFBO() {
/* 48 */     if (lastPosX == Game.mapCoords.getPosX() && lastPosY == Game.mapCoords.getPosY()) {
/* 49 */       fboNumToGenerate_Names++;
/*    */     } else {
/*    */       
/* 52 */       lastPosX = Game.mapCoords.getPosX();
/* 53 */       lastPosY = Game.mapCoords.getPosY();
/*    */       
/* 55 */       fboNumToGenerate_Names = 0;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void drawProvinceNames(SpriteBatch oSB) {
/* 62 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_NAMES_ALPHA * ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA));
/* 63 */     draw(oSB, 0, 0, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, 1.0F, 1.0F, 0.0F, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, false, true);
/* 64 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final void draw(SpriteBatch oSB, int nPosX, int nPosY, int originX, int originY, int nWidth, int nHeight, float scaleX, float scaleY, float rotation, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/* 68 */     oSB.draw(textureProvince_Names, nPosX, (-nPosY - CFG.GAME_HEIGHT), originX, originY, nWidth, nHeight, scaleX, scaleY, rotation, srcX, srcY, srcWidth, srcHeight, flipX, flipY);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\FBO\FBOProvinceNames.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */