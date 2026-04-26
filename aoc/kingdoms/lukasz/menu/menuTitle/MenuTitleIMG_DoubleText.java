/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitleIMG_DoubleText
/*    */   extends MenuTitleIMG
/*    */ {
/*    */   public String sText2;
/* 13 */   public int iText2Width = 0;
/*    */   
/*    */   public MenuTitleIMG_DoubleText(String sText, String sText2, boolean moveable, boolean resizable, int imageID) {
/* 16 */     super(sText, moveable, resizable, imageID);
/*    */     
/* 18 */     this.fontID = CFG.FONT_BOLD;
/*    */     
/* 20 */     this.sText2 = sText2;
/*    */     
/* 22 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*    */     
/* 24 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sText2);
/* 25 */     this.iText2Width = (int)glyphLayout.width;
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 30 */     Renderer.drawText(oSB, this.fontID, getText(), nPosX + nWidth / 2 - getTextWidth() / 2, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), getColorText(titleStatus));
/* 31 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText2, nPosX + nWidth / 2 - this.iText2Width / 2, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_DoubleText.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */