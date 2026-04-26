/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_TitleLegacy2
/*    */   extends Text_Static
/*    */ {
/*    */   public Text_TitleLegacy2(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 16 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 18 */     this.fontID = CFG.FONT_REGULAR;
/*    */     
/* 20 */     this.iTextPositionX = iTextPositionX;
/* 21 */     setPosX(iPosX);
/* 22 */     setPosY(iPosY);
/* 23 */     setWidth(iWidth);
/* 24 */     setHeight(iHeight);
/*    */     
/* 26 */     setText(sText);
/*    */     
/* 28 */     updateTextPosition();
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 33 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.9F));
/* 34 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 35 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER.r, Colors.COLOR_GRADIENT_OVER.g, Colors.COLOR_GRADIENT_OVER.b, 0.5F));
/* 36 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 37 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER.r, Colors.COLOR_GRADIENT_OVER.g, Colors.COLOR_GRADIENT_OVER.b, 0.75F));
/* 38 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 40 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 41 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*    */     
/* 43 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER.r, Colors.COLOR_GRADIENT_OVER.g, Colors.COLOR_GRADIENT_OVER.b, 1.0F));
/* 44 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 45 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*    */     
/* 47 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 48 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 49 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*    */     
/* 51 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 52 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*    */     
/* 54 */     oSB.setColor(Color.WHITE);
/*    */     
/* 56 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + CFG.BUTTON_WIDTH / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 61 */     return Colors.getColorTopStats3(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_TitleLegacy2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */