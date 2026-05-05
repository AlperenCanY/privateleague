/*    */ package aoc.kingdoms.lukasz.league.puppet.sale;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public abstract class VassalSaleEntryButton extends ButtonStatsRectIMG_Bonuses_Style {
/*    */   private final int vassalCivID;
/*    */   private final boolean selected;
/*    */   
/*    */   public VassalSaleEntryButton(int paramInt1, boolean paramBoolean, String paramString1, String paramString2, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 17 */     super(paramString1, paramString2, Images.diplomacy, paramInt2, paramInt3, paramInt4, paramInt5, CFG.CIV_FLAG_WIDTH + CFG.PADDING * 2);
/* 18 */     this.vassalCivID = paramInt1;
/* 19 */     this.selected = paramBoolean;
/*    */   }
/*    */   
/*    */   protected void drawText(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean) {
/* 23 */     int i = CFG.CIV_FLAG_WIDTH;
/* 24 */     int j = Math.max(1, i * 3 / 5);
/* 25 */     int k = getPosX() + CFG.PADDING * 2 + paramInt1;
/* 26 */     int m = getPosY() + (getHeight() - j) / 2 + paramInt2;
/* 27 */     Game.getCiv(this.vassalCivID).getFlag().draw(paramSpriteBatch, k, m, i, j);
/* 28 */     if (this.selected) {
/* 29 */       paramSpriteBatch.setColor(new Color(0.35F, 0.85F, 0.45F, 0.16F));
/* 30 */       Images.pix.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight());
/* 31 */       paramSpriteBatch.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 34 */     Renderer.drawTextWithShadow(paramSpriteBatch, this.fontID, getTextToDraw(), getPosX() + CFG.CIV_FLAG_WIDTH + CFG.PADDING * 5 + paramInt1, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + paramInt2, getColor(paramBoolean));
/* 35 */     int n = getPosX() + getWidth() - CFG.PADDING * 2 - this.iTextBonusW + paramInt1;
/* 36 */     Renderer.drawTextWithShadow(paramSpriteBatch, CFG.FONT_BOLD_SMALL, this.sText2, n, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + paramInt2, getColorBonus());
/*    */   }
/*    */   
/*    */   public Color getColorBonus() {
/* 40 */     return this.selected ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\sale\VassalSaleEntryButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */