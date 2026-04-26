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
/*    */ public class Text_Advantage
/*    */   extends Text_Static
/*    */ {
/*    */   public Text_Advantage(String sText, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 16 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 18 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/* 19 */     this.iTextPositionX = CFG.PADDING * 2;
/* 20 */     setPosX(iPosX);
/* 21 */     setPosY(iPosY);
/* 22 */     setWidth(iWidth);
/* 23 */     setHeight(iHeight);
/*    */     
/* 25 */     setText(sText);
/* 26 */     updateTextPosition();
/*    */     
/* 28 */     int tWMax = 0;
/* 29 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/* 30 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 36 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/* 37 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 39 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 40 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*    */     
/* 42 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/* 43 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 44 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*    */     
/* 46 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 47 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*    */ 
/*    */ 
/*    */     
/* 51 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 52 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 53 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*    */     
/* 55 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 56 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*    */     
/* 58 */     oSB.setColor(Color.WHITE);
/*    */     
/* 60 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 65 */     return this.sText;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 69 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setText(String sText) {
/* 74 */     this.sText = sText;
/*    */     
/*    */     try {
/* 77 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*    */       
/* 79 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 80 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*    */       
/* 82 */       if (getHeight() < this.iTextHeight) {
/* 83 */         setHeight(this.iTextHeight);
/*    */       }
/* 85 */     } catch (Exception ex) {
/* 86 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Advantage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */