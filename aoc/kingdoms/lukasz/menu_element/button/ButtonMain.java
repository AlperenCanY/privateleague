/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonMain
/*    */   extends Button
/*    */ {
/* 13 */   protected static long lTimeAnimation = 0L;
/* 14 */   protected static int animationState = 0;
/*    */   protected static final int ANIMATION_T = 750;
/*    */   
/*    */   public ButtonMain(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/* 18 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT, isClickable, true, false, false);
/*    */   }
/*    */   
/*    */   public ButtonMain(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean checkBox) {
/* 22 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT, isClickable, true, true, checkBox);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 27 */     if ((isActive || getIsHovered()) && getClickable()) {
/* 28 */       oSB.setColor(COLOR_BUTTON_MENU_HOVER_BG);
/* 29 */       Renderer.drawBox(oSB, getButtonBG_Active(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */       
/* 31 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.15F));
/*    */ 
/*    */       
/* 34 */       oSB.setColor(Color.WHITE);
/*    */       
/* 36 */       if (animationState >= 0) {
/* 37 */         if (animationState == 0) {
/* 38 */           float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 750.0F, 1.0F);
/*    */           
/* 40 */           oSB.setColor(getColorLine());
/* 41 */           Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 42 */           Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */           
/* 44 */           if (lTimeAnimation < CFG.currentTimeMillis - 750L) {
/* 45 */             animationState++;
/* 46 */             lTimeAnimation = CFG.currentTimeMillis;
/*    */           } 
/*    */         } else {
/*    */           
/* 50 */           float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 750.0F, 1.0F);
/*    */           
/* 52 */           oSB.setColor(getColorLine());
/* 53 */           Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 54 */           Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */ 
/*    */           
/* 57 */           if (lTimeAnimation < CFG.currentTimeMillis - 750L) {
/* 58 */             animationState = 0;
/* 59 */             lTimeAnimation = CFG.currentTimeMillis;
/*    */           } 
/*    */         } 
/*    */         
/* 63 */         oSB.setColor(Color.WHITE);
/*    */       } 
/*    */     } else {
/*    */       
/* 67 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.9F));
/* 68 */       Renderer.drawBox(oSB, getButtonBG(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 69 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 72 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public int getButtonBG() {
/* 76 */     return Images.buttonMenu;
/*    */   }
/*    */   
/*    */   public int getButtonBG_Active() {
/* 80 */     return Images.buttonMenuH;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIsHovered(boolean isHovered) {
/* 85 */     super.setIsHovered(isHovered);
/*    */     
/* 87 */     lTimeAnimation = CFG.currentTimeMillis;
/* 88 */     animationState = 0;
/*    */   }
/*    */   
/* 91 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*    */   
/*    */   protected static final Color getColorLine() {
/* 94 */     return colorLine;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonMain.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */