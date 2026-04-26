/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonWonderProvince;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class TextIcon2_Nuke
/*    */   extends TextIcon2
/*    */ {
/* 13 */   protected static long lTimeAnimation = 0L;
/* 14 */   protected static int animationState = 0;
/*    */   protected static final int ANIMATION_T = 1000;
/*    */   
/*    */   public TextIcon2_Nuke(String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 18 */     super(sText, imageID, nPosX, nPosY, nWidth, nHeight);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 23 */     super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*    */ 
/*    */     
/* 26 */     if (animationState >= 0) {
/* 27 */       if (animationState == 0) {
/* 28 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 30 */         oSB.setColor(ButtonWonderProvince.getColorLine());
/* 31 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 32 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */         
/* 34 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 35 */           animationState++;
/* 36 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } else {
/*    */         
/* 40 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 42 */         oSB.setColor(ButtonWonderProvince.getColorLine());
/* 43 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 44 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */         
/* 46 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 47 */           animationState = 0;
/* 48 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } 
/*    */       
/* 52 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Nuke.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */