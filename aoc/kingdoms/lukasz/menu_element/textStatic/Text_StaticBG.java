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
/*    */ public class Text_StaticBG
/*    */   extends Text_Static
/*    */ {
/*    */   public Text_StaticBG(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 15 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 17 */     this.iTextPositionX = iTextPositionX;
/* 18 */     setPosX(iPosX);
/* 19 */     setPosY(iPosY);
/* 20 */     setWidth(iWidth);
/* 21 */     setHeight(iHeight);
/*    */     
/* 23 */     setText(sText);
/*    */     
/* 25 */     if (getWidth() < this.iTextWidth) {
/* 26 */       setWidth(this.iTextWidth);
/*    */     }
/*    */     
/* 29 */     updateTextPosition();
/*    */   }
/*    */   
/*    */   public Text_StaticBG(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 33 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 35 */     this.fontID = fontID;
/*    */     
/* 37 */     this.iTextPositionX = iTextPositionX;
/* 38 */     setPosX(iPosX);
/* 39 */     setPosY(iPosY);
/* 40 */     setWidth(iWidth);
/* 41 */     setHeight(iHeight);
/*    */     
/* 43 */     setText(sText);
/*    */     
/* 45 */     updateTextPosition();
/*    */     
/* 47 */     int tWMax = 0;
/* 48 */     while (this.iTextWidth >= getWidth() - ((iTextPositionX > 0) ? iTextPositionX : 0) && getText().length() > 5 && ++tWMax < 100) {
/* 49 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 55 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 56 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 57 */     oSB.setColor(Color.WHITE);
/*    */     
/* 59 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 64 */     return this.sText;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 68 */     if (isActive) {
/* 69 */       return Colors.BUTTON_TEXT_ACTIVE;
/*    */     }
/* 71 */     if (getIsHovered()) {
/* 72 */       return Colors.BUTTON_TEXT_HOVERED;
/*    */     }
/*    */     
/* 75 */     return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setText(String sText) {
/* 80 */     this.sText = sText;
/*    */     
/*    */     try {
/* 83 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*    */       
/* 85 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 86 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*    */       
/* 88 */       if (getHeight() < this.iTextHeight) {
/* 89 */         setHeight(this.iTextHeight);
/*    */       }
/* 91 */     } catch (Exception ex) {
/* 92 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */