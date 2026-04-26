/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitleIMG_Flag_TextRight
/*    */   extends MenuTitleIMG_Flag
/*    */ {
/*    */   public String sRight;
/*    */   public int iTextRightWidth;
/*    */   
/*    */   public MenuTitleIMG_Flag_TextRight(String sText, String sText2, boolean moveable, boolean resizable, int imageID, String sRight) {
/* 19 */     super(sText, sText2, moveable, resizable, imageID);
/*    */     
/* 21 */     this.sRight = sRight;
/* 22 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 23 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sRight);
/*    */     
/* 25 */     this.iTextRightWidth = (int)glyphLayout.width;
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 30 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 31 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX + nWidth - CFG.PADDING * 3 - Images.boxTitleBORDERWIDTH - this.iTextRightWidth, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING - CFG.PADDING, this.iTextRightWidth + CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/*    */     
/* 33 */     super.drawText(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/* 35 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sRight, nPosX + nWidth - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH - this.iTextRightWidth, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_Flag_TextRight.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */