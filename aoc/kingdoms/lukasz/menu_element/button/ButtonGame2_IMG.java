/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class ButtonGame2_IMG
/*     */   extends Button
/*     */ {
/*  13 */   protected static long lTimeAnimation = 0L;
/*  14 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*  17 */   public int iCurrent = 0;
/*     */   
/*     */   public int imgID;
/*     */   
/*     */   public ButtonGame2_IMG(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int imgID) {
/*  22 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT, isClickable, true, false, false);
/*  23 */     this.imgID = imgID;
/*     */   }
/*     */   
/*     */   public ButtonGame2_IMG(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int buttonH, int imgID) {
/*  27 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, buttonH, isClickable, true, false, false);
/*  28 */     this.imgID = imgID;
/*     */   }
/*     */   
/*  31 */   public static Color colorGradient = new Color(0.09803922F, 0.15686275F, 0.23529412F, 0.4F);
/*  32 */   public static Color colorGradientHover = new Color(0.19607843F, 0.13725491F, 0.11764706F, 0.75F);
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  36 */     if ((isActive || getIsHovered()) && getClickable()) {
/*  37 */       Renderer.drawBox(oSB, getButtonBG_Active(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  38 */       oSB.setColor(colorGradientHover);
/*     */     } else {
/*  40 */       Renderer.drawBox(oSB, getButtonBG(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  41 */       oSB.setColor(colorGradient);
/*     */     } 
/*     */     
/*  44 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + 2 + iTranslateY, getWidth(), getHeight() - 4);
/*     */     
/*  46 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
/*  47 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 3 + iTranslateY, getWidth(), 1);
/*  48 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  51 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  52 */       if (animationState == 0) {
/*  53 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  55 */         oSB.setColor(getColorLine());
/*  56 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  57 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  59 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  60 */           animationState++;
/*  61 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  65 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  67 */         oSB.setColor(getColorLine());
/*  68 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  69 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  71 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  72 */           animationState = 0;
/*  73 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  77 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  83 */     ImageManager.getImage(this.imgID).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imgID).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imgID).getHeight() / 2 + iTranslateY);
/*     */   }
/*     */   
/*     */   public int getButtonBG() {
/*  87 */     return Images.buttonGame;
/*     */   }
/*     */   
/*     */   public int getButtonBG_Active() {
/*  91 */     return Images.buttonGameH;
/*     */   }
/*     */   
/*  94 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*     */   
/*     */   protected static final Color getColorLine() {
/*  97 */     return colorLine;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 102 */     super.setIsHovered(isHovered);
/*     */     
/* 104 */     lTimeAnimation = CFG.currentTimeMillis;
/* 105 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nCurrent) {
/* 110 */     this.iCurrent = nCurrent;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 115 */     return this.iCurrent;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame2_IMG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */