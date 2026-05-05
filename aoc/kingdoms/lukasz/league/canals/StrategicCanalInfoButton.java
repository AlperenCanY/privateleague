/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public abstract class StrategicCanalInfoButton extends ButtonStatsRectIMG_Bonuses_Style {
/*    */   public StrategicCanalInfoButton(String paramString1, String paramString2, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6) {
/* 11 */     super(paramString1, paramString2, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5, paramInt6);
/*    */   }
/*    */   
/*    */   protected void drawText(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean) {
/* 15 */     ImageManager.getImage(this.imageID).draw(paramSpriteBatch, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + paramInt1, getPosY() + (getHeight() - this.iconHeight) / 2 + paramInt2, this.iconWidth, this.iconHeight);
/* 16 */     Renderer.drawTextWithShadow(paramSpriteBatch, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING * 2 + paramInt1, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + paramInt2, getColor(paramBoolean));
/* 17 */     int i = getPosX() + getWidth() - CFG.PADDING * 2 - this.iTextBonusW + paramInt1;
/* 18 */     Renderer.drawTextWithShadow(paramSpriteBatch, CFG.FONT_BOLD_SMALL, this.sText2, i, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + paramInt2, getColorBonus());
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalInfoButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */