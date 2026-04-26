/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menus.NewGame.NewGameCiv;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class Text_Desc_SimpleNewGame
/*    */   extends Text_Desc
/*    */ {
/*    */   public Text_Desc_SimpleNewGame(String sText, int iPosX, int iPosY, int iWidth) {
/* 17 */     super(sText, iPosX, iPosY, iWidth);
/*    */     
/* 19 */     if (!NewGameCiv.expandCivDesc) {
/* 20 */       if (this.iLineSize > 3) {
/* 21 */         this.iLineSize = Math.min(this.iLineSize, 3);
/* 22 */         this.sLines.set(this.iLineSize - 1, (String)this.sLines.get(this.iLineSize - 1) + "..");
/*    */       } 
/*    */       
/* 25 */       setHeight(this.iTextHeight * this.iLineSize + (this.iLineSize - 1) * CFG.PADDING * 2 + getPaddingY() * 2);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 31 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 32 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 0.8F);
/*    */     
/* 34 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/* 35 */     ImageManager.getImage(Images.activeSort).draw(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.activeSort).getWidth() - ImageManager.getImage(Images.activeSort).getWidth() / 2 + iTranslateX, getPosY() + getHeight() - ImageManager.getImage(Images.activeSort).getHeight() / 2 + iTranslateY, false, NewGameCiv.expandCivDesc);
/* 36 */     oSB.setColor(Color.WHITE);
/*    */     
/* 38 */     for (int i = 0; i < this.iLineSize; i++) {
/* 39 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sLines.get(i), getPosX() + getPadding() + iTranslateX, getPosY() + getPaddingY() + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, getColor(isActive));
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 46 */     if (isActive) {
/* 47 */       return Colors.BUTTON_TEXT_ACTIVE;
/*    */     }
/* 49 */     if (getIsHovered()) {
/* 50 */       return Colors.BUTTON_TEXT_HOVERED;
/*    */     }
/*    */     
/* 53 */     return getClickable() ? Colors.BUTTON_TEXT_DESC_SIMPLE : Colors.BUTTON_TEXT_DISABLED;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Desc_SimpleNewGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */