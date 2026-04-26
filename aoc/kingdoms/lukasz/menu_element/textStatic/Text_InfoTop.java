/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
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
/*    */ public class Text_InfoTop
/*    */   extends Text_Static
/*    */ {
/*    */   public Color colorText;
/*    */   public Color colorTextHover;
/*    */   public Color colorTextActive;
/*    */   
/*    */   public Text_InfoTop(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 50 */     this.colorText = new Color(0.17254902F, 0.09019608F, 0.05490196F, 1.0F);
/* 51 */     this.colorTextHover = new Color(0.11764706F, 0.039215688F, 0.023529412F, 1.0F);
/* 52 */     this.colorTextActive = new Color(0.08235294F, 0.023529412F, 0.007843138F, 1.0F); this.typeOfElement = MenuElement_Type.TEXT; this.fontID = CFG.FONT_BOLD; this.iTextPositionX = iTextPositionX; setPosX(iPosX); setPosY(iPosY); setWidth(iWidth); setHeight(iHeight); setText(sText); updateTextPosition(); } public Text_InfoTop(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) { this.colorText = new Color(0.17254902F, 0.09019608F, 0.05490196F, 1.0F); this.colorTextHover = new Color(0.11764706F, 0.039215688F, 0.023529412F, 1.0F); this.colorTextActive = new Color(0.08235294F, 0.023529412F, 0.007843138F, 1.0F); this.typeOfElement = MenuElement_Type.TEXT; this.fontID = fontID; this.iTextPositionX = iTextPositionX; setPosX(iPosX); setPosY(iPosY); setWidth(iWidth);
/*    */     setHeight(iHeight);
/*    */     setText(sText);
/*    */     updateTextPosition(); }
/* 56 */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) { Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + (getHeight() - this.iTextHeight) / 2 + iTranslateY, getColor(isActive)); } protected Color getColor(boolean isActive) { if (isActive)
/* 57 */       return new Color(this.colorTextActive.r, this.colorTextActive.g, this.colorTextActive.b, 1.0F * InGame_Info.fAnimationPerc); 
/* 58 */     if (getIsHovered()) {
/* 59 */       return new Color(this.colorTextHover.r, this.colorTextHover.g, this.colorTextHover.b, 1.0F * InGame_Info.fAnimationPerc);
/*    */     }
/*    */     
/* 62 */     return new Color(this.colorText.r, this.colorText.g, this.colorText.b, 1.0F * InGame_Info.fAnimationPerc); }
/*    */ 
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_InfoTop.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */