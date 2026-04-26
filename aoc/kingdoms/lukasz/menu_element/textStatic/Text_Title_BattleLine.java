/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_Title_BattleLine
/*    */   extends Text_Title_v2
/*    */ {
/*    */   public int activeLine;
/*    */   
/*    */   public Text_Title_BattleLine(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int activeLine) {
/* 17 */     super(sText, CFG.FONT_BOLD, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 19 */     this.activeLine = activeLine;
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 24 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.325F));
/* 25 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 26 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.15F));
/* 27 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 28 */     oSB.setColor(Color.WHITE);
/*    */     
/* 30 */     int tX = ImageManager.getImage(Images.battleArmy1).getWidth() + CFG.PADDING * 2;
/*    */     int i;
/* 32 */     for (i = 0; i < 2; i++) {
/* 33 */       oSB.setColor(new Color(Game.getCiv(Game.player.iCivID).getR(), Game.getCiv(Game.player.iCivID).getG(), Game.getCiv(Game.player.iCivID).getB(), (1 == this.activeLine) ? 1.0F : 0.225F));
/* 34 */       Images.pix.draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, ImageManager.getImage(Images.battleArmy0).getWidth(), ImageManager.getImage(Images.battleArmy0).getHeight());
/* 35 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 36 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, ImageManager.getImage(Images.battleArmy0).getWidth(), ImageManager.getImage(Images.battleArmy0).getHeight());
/* 37 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (1 == this.activeLine) ? 1.0F : 0.4F));
/* 38 */       ImageManager.getImage(Images.battleArmy1).draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY);
/* 39 */       tX += ImageManager.getImage(Images.battleArmy0).getWidth() + CFG.PADDING / 2;
/*    */     } 
/*    */     
/* 42 */     for (i = 0; i < 6; i++) {
/* 43 */       oSB.setColor(new Color(Game.getCiv(Game.player.iCivID).getR(), Game.getCiv(Game.player.iCivID).getG(), Game.getCiv(Game.player.iCivID).getB(), (0 == this.activeLine) ? 1.0F : 0.225F));
/* 44 */       Images.pix.draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, ImageManager.getImage(Images.battleArmy0).getWidth(), ImageManager.getImage(Images.battleArmy0).getHeight());
/* 45 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 46 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, ImageManager.getImage(Images.battleArmy0).getWidth(), ImageManager.getImage(Images.battleArmy0).getHeight());
/* 47 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (0 == this.activeLine) ? 1.0F : 0.4F));
/* 48 */       ImageManager.getImage(Images.battleArmy0).draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY);
/* 49 */       tX += ImageManager.getImage(Images.battleArmy0).getWidth() + CFG.PADDING / 2;
/*    */     } 
/*    */     
/* 52 */     for (i = 0; i < 2; i++) {
/* 53 */       oSB.setColor(new Color(Game.getCiv(Game.player.iCivID).getR(), Game.getCiv(Game.player.iCivID).getG(), Game.getCiv(Game.player.iCivID).getB(), (1 == this.activeLine) ? 1.0F : 0.225F));
/* 54 */       Images.pix.draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, ImageManager.getImage(Images.battleArmy0).getWidth(), ImageManager.getImage(Images.battleArmy0).getHeight());
/* 55 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 56 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, ImageManager.getImage(Images.battleArmy0).getWidth(), ImageManager.getImage(Images.battleArmy0).getHeight());
/* 57 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (1 == this.activeLine) ? 1.0F : 0.4F));
/* 58 */       ImageManager.getImage(Images.battleArmy1).draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY);
/* 59 */       tX += ImageManager.getImage(Images.battleArmy0).getWidth() + CFG.PADDING / 2;
/*    */     } 
/*    */     
/* 62 */     tX = ImageManager.getImage(Images.battleArmy1).getWidth() + CFG.PADDING * 2;
/*    */     
/* 64 */     for (i = 0; i < 10; i++) {
/* 65 */       oSB.setColor(new Color(Game.getCiv(Game.player.iCivID).getR(), Game.getCiv(Game.player.iCivID).getG(), Game.getCiv(Game.player.iCivID).getB(), (2 == this.activeLine) ? 1.0F : 0.225F));
/* 66 */       Images.pix.draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING * 2 + ImageManager.getImage(Images.battleArmy0).getHeight() + iTranslateY, ImageManager.getImage(Images.battleArmy0).getWidth(), ImageManager.getImage(Images.battleArmy0).getHeight());
/* 67 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 68 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, ImageManager.getImage(Images.battleArmy0).getWidth(), ImageManager.getImage(Images.battleArmy0).getHeight());
/* 69 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (2 == this.activeLine) ? 1.0F : 0.4F));
/* 70 */       ImageManager.getImage(Images.battleArmy2).draw(oSB, getPosX() + getWidth() - tX + iTranslateX, getPosY() + CFG.PADDING * 2 + ImageManager.getImage(Images.battleArmy0).getHeight() + iTranslateY);
/* 71 */       tX += ImageManager.getImage(Images.battleArmy0).getWidth() + CFG.PADDING / 2;
/*    */     } 
/*    */     
/* 74 */     oSB.setColor(Color.WHITE);
/*    */     
/* 76 */     super.drawText(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 81 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Title_BattleLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */