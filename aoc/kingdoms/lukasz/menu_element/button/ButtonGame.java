/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class ButtonGame
/*     */   extends Button
/*     */ {
/*  14 */   public static long lTimeAnimation = 0L;
/*  15 */   public static int animationState = 0;
/*     */   
/*     */   public static final int ANIMATION_T = 1000;
/*  18 */   public int iCurrent = 0;
/*     */   
/*     */   public ButtonGame(String sText, int iPosX, int iPosY, int nWidth, int nHeight) {
/*  21 */     init(sText, CFG.FONT_REGULAR, -1, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT2, true, true, false, false);
/*     */   }
/*     */   
/*     */   public ButtonGame(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/*  25 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT2, isClickable, true, false, false);
/*     */   }
/*     */   
/*     */   public ButtonGame(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, int nHeight, boolean isClickable) {
/*  29 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable, true, false, false);
/*     */   }
/*     */   
/*     */   public ButtonGame(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean checkBox) {
/*  33 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT2, isClickable, true, true, checkBox);
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  38 */     if ((isActive || getIsHovered()) && getClickable()) {
/*  39 */       Renderer.drawBox(oSB, getButtonBG_Active(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  40 */       oSB.setColor(Colors.COLOR_GRADIENT_HOVER);
/*     */     } else {
/*  42 */       Renderer.drawBox(oSB, getButtonBG(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  43 */       oSB.setColor(Colors.COLOR_GRADIENT);
/*     */     } 
/*     */     
/*  46 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + 2 + iTranslateY, getWidth(), getHeight() - 4);
/*     */     
/*  48 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
/*  49 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 3 + iTranslateY, getWidth(), 1);
/*  50 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  53 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  54 */       if (animationState == 0) {
/*  55 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  57 */         oSB.setColor(getColorLine());
/*  58 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  59 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  65 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  66 */           animationState++;
/*  67 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  71 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  73 */         oSB.setColor(getColorLine());
/*  74 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  75 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  80 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  81 */           animationState = 0;
/*  82 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  86 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getButtonBG() {
/*  91 */     return Images.buttonGame;
/*     */   }
/*     */   
/*     */   public int getButtonBG_Active() {
/*  95 */     return Images.buttonGameH;
/*     */   }
/*     */   
/*  98 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*     */   
/*     */   public static final Color getColorLine() {
/* 101 */     return colorLine;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 106 */     super.setIsHovered(isHovered);
/*     */     
/* 108 */     lTimeAnimation = CFG.currentTimeMillis;
/* 109 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nCurrent) {
/* 114 */     this.iCurrent = nCurrent;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 119 */     return this.iCurrent;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */