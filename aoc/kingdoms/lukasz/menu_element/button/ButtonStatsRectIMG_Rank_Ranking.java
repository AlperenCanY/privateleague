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
/*    */ 
/*    */ public class ButtonStatsRectIMG_Rank_Ranking
/*    */   extends ButtonStatsRectIMG_Rank
/*    */ {
/*    */   public ButtonStatsRectIMG_Rank_Ranking(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/* 16 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 21 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/* 22 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 23 */     oSB.setColor(Color.WHITE);
/*    */     
/* 25 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/* 26 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 27 */     oSB.setColor(Color.WHITE);
/*    */     
/* 29 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/* 30 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 32 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/* 33 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 35 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/* 36 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */ 
/*    */     
/* 39 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 40 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 41 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*    */     
/* 43 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 44 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 46 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 47 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 48 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*    */     
/* 50 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/* 51 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 52 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*    */ 
/*    */     
/* 55 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 56 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 57 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*    */     
/* 59 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*    */     
/* 63 */     oSB.setColor(Color.WHITE);
/*    */     
/* 65 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/* 66 */       if (animationState == 0) {
/* 67 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 69 */         oSB.setColor(ButtonGame.getColorLine());
/* 70 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING, iTranslateY + 1, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 71 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING, iTranslateY + getHeight() - 2, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */         
/* 73 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 74 */           animationState++;
/* 75 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } else {
/*    */         
/* 79 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 81 */         oSB.setColor(ButtonGame.getColorLine());
/* 82 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc), iTranslateY + 1, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 83 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc), iTranslateY + getHeight() - 2, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */         
/* 85 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 86 */           animationState = 0;
/* 87 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } 
/*    */       
/* 91 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 94 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Rank_Ranking.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */