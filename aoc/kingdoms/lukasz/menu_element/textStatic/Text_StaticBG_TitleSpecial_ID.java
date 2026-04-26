/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_StaticBG_TitleSpecial_ID
/*    */   extends Text_StaticBG
/*    */ {
/*    */   public int id;
/*    */   
/*    */   public Text_StaticBG_TitleSpecial_ID(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/* 16 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 18 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 23 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 24 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 26 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 31 */     return this.id;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 35 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_TitleSpecial_ID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */