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
/*     */ public class ButtonGame_Style
/*     */   extends Button
/*     */ {
/*  14 */   protected static long lTimeAnimation = 0L;
/*  15 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*  18 */   public long lTimeAnimation2 = 0L;
/*  19 */   public int animationState2 = 0;
/*  20 */   public final int ANIMATION_T2 = 1500;
/*     */   
/*  22 */   public int iCurrent = 0;
/*     */   
/*     */   public ButtonGame_Style(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/*  25 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT2, isClickable, true, false, false);
/*  26 */     this.lTimeAnimation2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public ButtonGame_Style(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, int nHeight, boolean isClickable) {
/*  31 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable, true, false, false);
/*  32 */     this.lTimeAnimation2 = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public ButtonGame_Style(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean checkBox) {
/*  36 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT2, isClickable, true, true, checkBox);
/*  37 */     this.lTimeAnimation2 = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static Color getColorGradient() {
/*  41 */     return Colors.COLOR_GRADIENT_OVER_BLUE;
/*     */   }
/*     */   
/*     */   public static Color getColorGradient2() {
/*  45 */     return Colors.COLOR_GRADIENT;
/*     */   }
/*     */   
/*     */   public static float getAlpha() {
/*  49 */     return 0.55F;
/*     */   }
/*     */   
/*     */   public static float getAlpha2() {
/*  53 */     return 0.4F;
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  57 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  62 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  63 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  64 */     oSB.setColor(Color.WHITE);
/*     */     
/*  66 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  67 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  68 */     oSB.setColor(Color.WHITE);
/*     */     
/*  70 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  71 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  73 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  74 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  76 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  77 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  78 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  80 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  81 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  82 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 174 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/* 175 */       if (animationState == 0) {
/* 176 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 178 */         oSB.setColor(getColorLine());
/* 179 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 180 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 182 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 183 */           animationState++;
/* 184 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 188 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 190 */         oSB.setColor(getColorLine());
/* 191 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 192 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 194 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 195 */           animationState = 0;
/* 196 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 200 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 203 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 208 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/* 211 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*     */   
/*     */   protected static final Color getColorLine() {
/* 214 */     return colorLine;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 219 */     super.setIsHovered(isHovered);
/*     */     
/* 221 */     lTimeAnimation = CFG.currentTimeMillis;
/* 222 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nCurrent) {
/* 227 */     this.iCurrent = nCurrent;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 232 */     return this.iCurrent;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 237 */     if (!getClickable()) {
/* 238 */       return Colors.BUTTON_TEXT_DISABLED;
/*     */     }
/*     */     
/* 241 */     return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame_Style.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */