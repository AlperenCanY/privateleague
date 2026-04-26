/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Text_StaticBG_RulerTitle
/*    */   extends Text_Static
/*    */ {
/*    */   public Text_StaticBG_RulerTitle(String sText, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 17 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 19 */     this.fontID = CFG.FONT_REGULAR;
/* 20 */     this.iTextPositionX = CFG.PADDING * 2;
/* 21 */     setPosX(iPosX);
/* 22 */     setPosY(iPosY);
/* 23 */     setWidth(iWidth);
/* 24 */     setHeight(iHeight);
/*    */     
/* 26 */     setText(sText);
/* 27 */     updateTextPosition();
/*    */     
/* 29 */     int tWMax = 0;
/* 30 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/* 31 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 37 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 38 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 39 */     oSB.setColor(Color.WHITE);
/*    */     
/* 41 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.4F));
/* 42 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2, false, true);
/* 43 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth(), getHeight() / 2, false, false);
/*    */     
/* 45 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 46 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 47 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 48 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 49 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 50 */     oSB.setColor(Color.WHITE);
/*    */     
/* 52 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 57 */     return this.sText;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 61 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setText(String sText) {
/* 66 */     this.sText = sText;
/*    */     
/*    */     try {
/* 69 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*    */       
/* 71 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 72 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*    */       
/* 74 */       if (getHeight() < this.iTextHeight) {
/* 75 */         setHeight(this.iTextHeight);
/*    */       }
/* 77 */     } catch (Exception ex) {
/* 78 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_RulerTitle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */