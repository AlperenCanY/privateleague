/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonStatsRect_ArmyPlayer
/*    */   extends Button
/*    */ {
/*    */   public int id;
/*    */   public int imgID;
/*    */   
/*    */   public ButtonStatsRect_ArmyPlayer(String sText, int id, int imgID, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 19 */     init(sText, CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 21 */     this.id = id;
/* 22 */     this.imgID = imgID;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 27 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 28 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 29 */     oSB.setColor(Color.WHITE);
/*    */     
/* 31 */     int imgW = Math.min(ImageManager.getImage(this.imgID).getWidth() / 2, getWidth() / 4);
/*    */     
/* 33 */     ImageManager.getImage(this.imgID).draw2(oSB, getPosX() + getWidth() / 2 - imgW / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imgID).getHeight() / 2 + iTranslateY, imgW, ImageManager.getImage(this.imgID).getHeight(), true, false);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 37 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 42 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 47 */     if (isActive) {
/* 48 */       return Colors.BUTTON_TEXT_ACTIVE;
/*    */     }
/* 50 */     if (getIsHovered()) {
/* 51 */       return Colors.BUTTON_TEXT_HOVERED;
/*    */     }
/*    */     
/* 54 */     return Colors.HOVER_RIGHT2;
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionElement() {
/* 59 */     Game.player.playerData.armyImgID = this.id;
/* 60 */     Game.getCiv(Game.player.iCivID).updateArmyImgID_Player();
/*    */     
/* 62 */     Game.menuManager.addToastGold(Game.lang.get("Done"), Images.v);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRect_ArmyPlayer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */