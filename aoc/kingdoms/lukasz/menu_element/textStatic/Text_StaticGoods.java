/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_StaticGoods
/*    */   extends Text_Static
/*    */ {
/*    */   public Text_StaticGoods(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int iCurrent) {
/* 15 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 17 */     this.iCurrent = iCurrent;
/* 18 */     this.fontID = fontID;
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
/* 33 */     drawBG(oSB, iTranslateX, iTranslateY, isActive);
/*    */     
/* 35 */     Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - this.iTextHeight) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public void drawBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 39 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 40 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() - 1 + getWidth() + iTranslateX, getPosY() + 1 + iTranslateY, 1, getHeight() / 2, false, true);
/* 41 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() - 1 + getWidth() + iTranslateX, getPosY() - 1 + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/* 42 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + getWidth() + iTranslateX, getPosY() + 1 + iTranslateY, 1, getHeight() / 2, false, true);
/* 43 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + getWidth() + iTranslateX, getPosY() - 1 + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*    */     
/* 45 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE3.r, Colors.COLOR_GRADIENT_OVER_BLUE3.g, Colors.COLOR_GRADIENT_OVER_BLUE3.b, 0.9F));
/* 46 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() + iTranslateX, getPosY() + 1 + iTranslateY, 1, getHeight() / 2, false, true);
/* 47 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() + iTranslateX, getPosY() - 1 + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/* 48 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 52 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticGoods.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */