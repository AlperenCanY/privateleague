/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitleIMG_Flag2
/*    */   extends MenuTitleIMG_Flag
/*    */ {
/*    */   public String sText3;
/*    */   public int iTextWidth3;
/*    */   
/*    */   public MenuTitleIMG_Flag2(String sText, String sText2, String sText3, boolean moveable, boolean resizable, int imageID) {
/* 16 */     super(sText, sText2, moveable, resizable, imageID);
/*    */     
/* 18 */     this.sText3 = sText3;
/*    */     
/* 20 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 21 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sText3);
/* 22 */     this.iTextWidth3 = (int)glyphLayout.width;
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 27 */     Renderer.drawText(oSB, this.fontID, getText(), nPosX + this.flagWidth + CFG.PADDING, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), getColorText(titleStatus));
/* 28 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText2, nPosX + this.flagWidth + CFG.PADDING, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*    */     
/* 30 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText3, nPosX + nWidth - this.iTextWidth3 - CFG.PADDING, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_Flag2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */