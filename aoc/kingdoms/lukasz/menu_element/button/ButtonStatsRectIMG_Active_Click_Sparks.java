/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ButtonStatsRectIMG_Active_Click_Sparks
/*    */   extends ButtonStatsRectIMG_Active_Click
/*    */ {
/* 17 */   public SparksAnimation sparksAnimation = new SparksAnimation();
/*    */   
/*    */   public ButtonStatsRectIMG_Active_Click_Sparks(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id) {
/* 20 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth, id);
/*    */   }
/*    */   
/*    */   public ButtonStatsRectIMG_Active_Click_Sparks(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, long scale) {
/* 24 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth, id, scale);
/*    */   }
/*    */   
/*    */   public ButtonStatsRectIMG_Active_Click_Sparks(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, boolean bShort) {
/* 28 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth, id, bShort);
/*    */   }
/*    */   
/*    */   public ButtonStatsRectIMG_Active_Click_Sparks(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, int fontID) {
/* 32 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth, id, fontID);
/*    */   }
/*    */   
/*    */   public ButtonStatsRectIMG_Active_Click_Sparks(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, float fIconScale) {
/* 36 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth, id, fIconScale);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 41 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 42 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 43 */     oSB.setColor(Color.WHITE);
/*    */     
/* 45 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/* 46 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight(), 1.0F);
/* 47 */     oSB.setColor(Color.WHITE);
/*    */     
/* 49 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/* 50 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*    */     
/* 52 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/* 53 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*    */     
/* 55 */     oSB.setColor(MainMenu.sparksColors);
/* 56 */     this.sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 57 */     oSB.setColor(Color.WHITE);
/*    */     
/* 59 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*    */     
/* 63 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 65 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*    */     
/* 67 */     oSB.setColor(Color.WHITE);
/*    */     
/* 69 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/* 70 */       if (animationState == 0) {
/* 71 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 73 */         oSB.setColor(ButtonGame.getColorLine());
/* 74 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 75 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */         
/* 77 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 78 */           animationState++;
/* 79 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } else {
/*    */         
/* 83 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 85 */         oSB.setColor(ButtonGame.getColorLine());
/* 86 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 87 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */         
/* 89 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 90 */           animationState = 0;
/* 91 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } 
/*    */       
/* 95 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Active_Click_Sparks.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */