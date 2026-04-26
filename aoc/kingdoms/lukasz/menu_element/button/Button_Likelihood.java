/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_Likelihood
/*     */   extends Button
/*     */ {
/*     */   public float fPerc;
/*     */   public long lTime;
/*     */   public static final int ANIMATION_TIME = 150;
/*     */   public String sText2;
/*  20 */   public int iText2Width = 0;
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   
/*     */   public Button_Likelihood(String sText, String sText2, int iPosX, int iPosY, int nWidth, int nHeight, float perc, int imageID) {
/*  26 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  28 */     this.fPerc = perc;
/*     */     
/*  30 */     this.sText2 = sText2;
/*  31 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sText2);
/*  32 */     this.iText2Width = (int)Renderer.glyphLayout.width;
/*     */     
/*  34 */     this.imageID = imageID;
/*     */     
/*  36 */     float iconScale = getImageScale(imageID) * 1.1F;
/*  37 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  38 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  40 */     this.lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  46 */     float drawPerc = this.fPerc;
/*     */     
/*  48 */     if (this.lTime + 150L > System.currentTimeMillis()) {
/*  49 */       drawPerc = this.fPerc * (float)(System.currentTimeMillis() - this.lTime) / 150.0F;
/*     */     }
/*     */     
/*  52 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/*  53 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  54 */     oSB.setColor(Color.WHITE);
/*     */     
/*  56 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  57 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  58 */     oSB.setColor(Color.WHITE);
/*     */     
/*  60 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  63 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  66 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  67 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  70 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  71 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  72 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */ 
/*     */     
/*  75 */     oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.375F));
/*  76 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * drawPerc), getHeight(), true, false);
/*     */     
/*  78 */     oSB.setColor(new Color(Colors.HOVER_NEGATIVE.r, Colors.HOVER_NEGATIVE.g, Colors.HOVER_NEGATIVE.b, 0.375F));
/*  79 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + (int)(getWidth() * drawPerc) + iTranslateX, getPosY() + iTranslateY, getWidth() - (int)(getWidth() * drawPerc), getHeight());
/*     */ 
/*     */     
/*  82 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F));
/*  83 */     Images.pix.draw(oSB, getPosX() + (int)(getWidth() * drawPerc) + iTranslateX, getPosY() + iTranslateY, 1, getHeight());
/*     */     
/*  85 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/*  86 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + (int)(getWidth() * drawPerc) + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2);
/*  87 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + (int)(getWidth() * drawPerc) + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2, false, true);
/*     */     
/*  89 */     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.5F));
/*  90 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(getWidth() / 2.0F) + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/*  91 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(getWidth() / 2.0F) + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*     */     
/*  93 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  94 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(getWidth() / 2.0F) - 1 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/*  95 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(getWidth() / 2.0F) - 1 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*  96 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(getWidth() / 2.0F) + 1 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/*  97 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(getWidth() / 2.0F) + 1 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*     */ 
/*     */     
/* 100 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 101 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 103 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 104 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 105 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 107 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/* 108 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 109 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 111 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 112 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 113 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 115 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 116 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 117 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 119 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 124 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() - CFG.PADDING * 2 - getTextWidth() - this.iText2Width - this.iconWidth - CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/* 125 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText2, getPosX() + getWidth() - CFG.PADDING * 2 - this.iText2Width - this.iconWidth - CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */     
/* 127 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 - this.iconWidth + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 131 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Likelihood.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */