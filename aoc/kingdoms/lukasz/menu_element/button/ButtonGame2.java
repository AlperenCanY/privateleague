/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class ButtonGame2
/*     */   extends Button
/*     */ {
/*  13 */   protected static long lTimeAnimation = 0L;
/*  14 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*  17 */   public int iCurrent = 0;
/*     */   
/*     */   public ButtonGame2(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/*  20 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT, isClickable, true, false, false);
/*     */   }
/*     */   
/*     */   public ButtonGame2(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int nHeight) {
/*  24 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable, true, false, false);
/*     */   }
/*     */   
/*     */   public ButtonGame2(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int nHeight, boolean checkBox) {
/*  28 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable, true, true, checkBox);
/*     */   }
/*     */   
/*     */   public ButtonGame2(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean checkBox) {
/*  32 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT, isClickable, true, true, checkBox);
/*     */   }
/*     */   
/*  35 */   public static Color colorGradient = new Color(0.09803922F, 0.15686275F, 0.23529412F, 0.4F);
/*  36 */   public static Color colorGradientHover = new Color(0.19607843F, 0.13725491F, 0.11764706F, 0.75F);
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  40 */     if ((isActive || getIsHovered()) && getClickable()) {
/*  41 */       Renderer.drawBox(oSB, getButtonBG_Active(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  42 */       oSB.setColor(colorGradientHover);
/*     */     } else {
/*  44 */       Renderer.drawBox(oSB, getButtonBG(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  45 */       oSB.setColor(colorGradient);
/*     */     } 
/*     */     
/*  48 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + 2 + iTranslateY, getWidth(), getHeight() - 4);
/*     */     
/*  50 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
/*  51 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 3 + iTranslateY, getWidth(), 1);
/*  52 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  55 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  56 */       if (animationState == 0) {
/*  57 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  59 */         oSB.setColor(getColorLine());
/*  60 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  61 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  63 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  64 */           animationState++;
/*  65 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  69 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  71 */         oSB.setColor(getColorLine());
/*  72 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  73 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  75 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  76 */           animationState = 0;
/*  77 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  81 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getButtonBG() {
/*  86 */     return Images.buttonGame;
/*     */   }
/*     */   
/*     */   public int getButtonBG_Active() {
/*  90 */     return Images.buttonGameH;
/*     */   }
/*     */   
/*  93 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*     */   
/*     */   protected static final Color getColorLine() {
/*  96 */     return colorLine;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 101 */     super.setIsHovered(isHovered);
/*     */     
/* 103 */     lTimeAnimation = CFG.currentTimeMillis;
/* 104 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nCurrent) {
/* 109 */     this.iCurrent = nCurrent;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 114 */     return this.iCurrent;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */