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
/*    */ public class Text_Title_v2
/*    */   extends Text_Static
/*    */ {
/*    */   public Text_Title_v2(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 16 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 18 */     this.fontID = CFG.FONT_REGULAR_SMALL;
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
/*    */   public Text_Title_v2(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 32 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 34 */     this.fontID = fontID;
/*    */     
/* 36 */     this.iTextPositionX = iTextPositionX;
/* 37 */     setPosX(iPosX);
/* 38 */     setPosY(iPosY);
/* 39 */     setWidth(iWidth);
/* 40 */     setHeight(iHeight);
/*    */     
/* 42 */     setText(sText);
/*    */     
/* 44 */     updateTextPosition();
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 49 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/* 50 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 51 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 52 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 53 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/* 54 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 56 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 57 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*    */     
/* 59 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/* 60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*    */     
/* 63 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 64 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 65 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*    */     
/* 67 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 68 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*    */     
/* 70 */     oSB.setColor(Color.WHITE);
/*    */     
/* 72 */     drawText(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*    */   }
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 76 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 81 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Title_v2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */