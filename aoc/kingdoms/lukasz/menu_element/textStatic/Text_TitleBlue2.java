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
/*    */ public class Text_TitleBlue2
/*    */   extends Text_Static
/*    */ {
/*    */   public Text_TitleBlue2(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 16 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 18 */     this.fontID = CFG.FONT_BOLD;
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
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 34 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/* 35 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 36 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/* 37 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 38 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 39 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 41 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 42 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*    */ 
/*    */     
/* 45 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/* 46 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 47 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*    */     
/* 49 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 50 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 51 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*    */     
/* 53 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 54 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*    */     
/* 56 */     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.35F));
/*    */     
/* 58 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getTextWidth() + CFG.PADDING * 4 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth() - getTextWidth() - CFG.PADDING * 6, 1);
/* 59 */     oSB.setColor(Color.WHITE);
/*    */     
/* 61 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 66 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_TitleBlue2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */