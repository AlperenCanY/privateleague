/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonStatsRect_Active
/*    */   extends Button
/*    */ {
/* 14 */   protected static long lTimeAnimation = 0L;
/* 15 */   protected static int animationState = 0;
/*    */   protected static final int ANIMATION_T = 1000;
/*    */   
/*    */   public ButtonStatsRect_Active(String sText, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 19 */     init(sText, CFG.FONT_REGULAR_SMALL, -1, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */   
/*    */   public ButtonStatsRect_Active(String sText, int iPosX, int iPosY, int nWidth, int nHeight, int fontID) {
/* 23 */     init(sText, fontID, -1, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */   
/*    */   public ButtonStatsRect_Active(String sText, int posX, int iPosX, int iPosY, int nWidth, int nHeight, int fontID) {
/* 27 */     init(sText, fontID, posX, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 32 */     drawButtonBG_setColor(oSB, iTranslateX, iTranslateY, isActive);
/* 33 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 34 */     oSB.setColor(Color.WHITE);
/*    */     
/* 36 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/* 37 */       if (animationState == 0) {
/* 38 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 40 */         oSB.setColor(ButtonGame.getColorLine());
/* 41 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 42 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */         
/* 44 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 45 */           animationState++;
/* 46 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } else {
/*    */         
/* 50 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 52 */         oSB.setColor(ButtonGame.getColorLine());
/* 53 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 54 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */         
/* 56 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 57 */           animationState = 0;
/* 58 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } 
/*    */       
/* 62 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void drawButtonBG_setColor(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 67 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 71 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 76 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIsHovered(boolean isHovered) {
/* 81 */     super.setIsHovered(isHovered);
/*    */     
/* 83 */     lTimeAnimation = CFG.currentTimeMillis;
/* 84 */     animationState = 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRect_Active.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */