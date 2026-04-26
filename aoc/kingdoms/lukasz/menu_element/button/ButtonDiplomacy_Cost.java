/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ButtonDiplomacy_Cost
/*    */   extends ButtonDiplomacy
/*    */ {
/*    */   public String sValue;
/*    */   public int iTextBonusW;
/*    */   public int iTextBonusH;
/*    */   
/*    */   public ButtonDiplomacy_Cost(String sText, int imageID, int iPosX, int iPosY, int iWidth, int iHeight, String sValue) {
/* 22 */     super(sText, imageID, iPosX, iPosY, iWidth, iHeight);
/*    */ 
/*    */     
/* 25 */     this.sValue = sValue;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 31 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 32 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sValue);
/* 33 */     this.iTextBonusW = (int)glyphLayout.width;
/* 34 */     this.iTextBonusH = (int)glyphLayout.height;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 39 */     if (getClickable()) {
/* 40 */       ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + this.iconY + iTranslateY);
/*    */     } else {
/* 42 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.33F));
/* 43 */       ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + this.iconY + iTranslateY);
/* 44 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 49 */     Renderer.drawTextWithShadowRotated(oSB, CFG.FONT_REGULAR_SMALL, this.sValue, getPosX() + getWidth() - CFG.PADDING * 2 - this.iTextBonusH + iTranslateX, getPosY() + this.iconH - CFG.PADDING + iTranslateY, Colors.HOVER_RIGHT3, 90.0F);
/*    */     
/* 51 */     for (int i = 0; i < this.iLineSize; i++) {
/* 52 */       Renderer.drawText(oSB, this.fontID, this.sLines.get(i), getPosX() + getWidth() / 2 - ((Integer)this.iLinesWidth.get(i)).intValue() / 2 + iTranslateX, getPosY() + this.iY_Text + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, getColor(isActive));
/*    */     }
/*    */   }
/*    */   
/*    */   public final float getImageScale(int iImageID) {
/* 57 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonDiplomacy_Cost.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */