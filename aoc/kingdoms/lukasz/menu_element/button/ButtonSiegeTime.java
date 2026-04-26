/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceSiege;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonSiegeTime
/*    */   extends Button
/*    */ {
/* 17 */   public int lastValue = -89594215;
/*    */   
/*    */   public String sText2;
/*    */   public int iTextWidth2;
/*    */   
/*    */   public ButtonSiegeTime(String sText, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 23 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 25 */     this.sText2 = Game.lang.get("MaximumSiegeTime") + ": ";
/* 26 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sText2);
/* 27 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*    */     
/* 29 */     getTextToDraw();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 38 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 39 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() * 2, false, true);
/* 40 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 41 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 45 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 50 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText2, getPosX() + getWidth() / 2 - (getTextWidth() + this.iTextWidth2) / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/* 51 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - (getTextWidth() + this.iTextWidth2) / 2 + this.iTextWidth2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, Colors.getColorTopStats3(isActive, getIsHovered()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 57 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 62 */     if (Game.battleManager.isBattleInProvince(InGame_ProvinceSiege.iProvinceID)) {
/* 63 */       if (this.lastValue != -999888) {
/* 64 */         setText(Game.lang.get("ArmyIsFightingInABattle"));
/* 65 */         this.lastValue = -999888;
/*    */       }
/*    */     
/*    */     }
/* 69 */     else if (SiegeManager.getSiegeDaysLeft(InGame_ProvinceSiege.iProvinceID) != this.lastValue) {
/* 70 */       this.lastValue = SiegeManager.getSiegeDaysLeft(InGame_ProvinceSiege.iProvinceID);
/* 71 */       setText("" + Game.lang.get("DaysX", Math.min(99999, this.lastValue)));
/*    */     } 
/*    */ 
/*    */     
/* 75 */     return super.getTextToDraw();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonSiegeTime.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */