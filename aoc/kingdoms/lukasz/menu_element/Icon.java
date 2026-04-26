/*    */ package aoc.kingdoms.lukasz.menu_element;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Icon
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int id;
/*    */   
/*    */   public Icon(int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int id) {
/* 21 */     this.imageID = imageID;
/* 22 */     this.id = id;
/*    */     
/* 24 */     init("", CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */   
/*    */   public static Color getColor_gradientXY() {
/* 33 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*    */   }
/*    */   
/*    */   public static Color getColor_gradientFull() {
/* 37 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*    */   }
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 60 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
/* 61 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2);
/* 62 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth(), getHeight() / 2, false, true);
/*    */     
/* 64 */     if (InGame_CourtOptions.iActiveID == this.id) {
/* 65 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 1.0F));
/* 66 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 67 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth(), getHeight() / 2);
/*    */     } 
/*    */     
/* 70 */     if (getIsHovered() || isActive) {
/* 71 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.85F));
/* 72 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     } 
/*    */     
/* 75 */     oSB.setColor(Color.WHITE);
/*    */     
/* 77 */     ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 81 */     return this.imageID;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\Icon.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */