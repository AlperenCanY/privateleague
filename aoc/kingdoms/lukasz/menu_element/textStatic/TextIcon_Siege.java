/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class TextIcon_Siege
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int maxWidth;
/*  21 */   public long lTimeAnimation = 0L;
/*  22 */   public int animationState = 0;
/*  23 */   public final int ANIMATION_T = 1500;
/*     */   
/*  25 */   public float lastValue = -989566.75F;
/*     */   
/*     */   public String sText2;
/*     */   
/*     */   public int iTextWidth2;
/*  30 */   public String sText3 = "";
/*     */   
/*     */   public int iTextWidth3;
/*     */   
/*     */   public int iTextHeight3;
/*     */   
/*     */   private int iSiegeWidth;
/*     */   private int iSiegeHeight;
/*     */   private int iFortWidth;
/*     */   private int iFortHeight;
/*     */   public int iProvinceID;
/*     */   
/*     */   public TextIcon_Siege(String sText2, int iProvinceID, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int maxWidth) {
/*  43 */     init(null, CFG.FONT_REGULAR, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  45 */     this.iProvinceID = iProvinceID;
/*  46 */     this.imageID = imageID;
/*  47 */     this.maxWidth = maxWidth;
/*     */     
/*  49 */     this.lTimeAnimation = CFG.currentTimeMillis;
/*     */     
/*  51 */     this.sText2 = sText2;
/*  52 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText2);
/*  53 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */     
/*  55 */     this.iSiegeWidth = (int)(ImageManager.getImage(Images.siege).getWidth() * getImageScale(Images.siege));
/*  56 */     this.iSiegeHeight = (int)(ImageManager.getImage(Images.siege).getHeight() * getImageScale(Images.siege));
/*     */     
/*  58 */     this.iFortWidth = (int)(ImageManager.getImage(Game_Calendar.IMG_FORT_DEFENSE).getWidth() * getImageScale(Game_Calendar.IMG_FORT_DEFENSE));
/*  59 */     this.iFortHeight = (int)(ImageManager.getImage(Game_Calendar.IMG_FORT_DEFENSE).getHeight() * getImageScale(Game_Calendar.IMG_FORT_DEFENSE));
/*     */     
/*  61 */     getTextToDraw();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  66 */     int tX = getPosX();
/*  67 */     int tWidth = getWidth();
/*     */     
/*  69 */     if (DiplomacyManager.inAnimation) {
/*  70 */       tWidth = (int)(getWidth() * DiplomacyManager.fAnimationPerc);
/*  71 */       tX = tX + getWidth() / 2 - tWidth / 2;
/*     */     } 
/*     */     
/*  74 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.25F));
/*  75 */     Renderer.drawBox(oSB, Images.statsRectBG, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight(), 1.0F);
/*  76 */     oSB.setColor(Color.WHITE);
/*     */     
/*  78 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.25F));
/*  79 */     Renderer.drawBox(oSB, Images.statsRectBG, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight(), 1.0F);
/*     */     
/*  81 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.2F));
/*  82 */     Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight());
/*     */     
/*  84 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.25F));
/*  85 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight());
/*     */     
/*  87 */     int progressWidth = (int)Math.max(1.0F, tWidth * Game.getProvince(this.iProvinceID).getSiegeProgress());
/*  88 */     oSB.setColor(Color.WHITE);
/*     */     
/*  90 */     if (DiplomacyManager.inAnimation) {
/*  91 */       oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.65F * (1.0F - DiplomacyManager.fAnimationPerc)));
/*  92 */       Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, progressWidth, getHeight());
/*  93 */       oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.45F + 0.6F * (1.0F - DiplomacyManager.fAnimationPerc)));
/*     */     } else {
/*  95 */       oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.45F));
/*     */     } 
/*  97 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, progressWidth, getHeight());
/*     */ 
/*     */     
/* 100 */     if (this.animationState >= 0) {
/* 101 */       if (this.animationState == 0) {
/* 102 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - this.lTimeAnimation) / 1500.0F, 1.0F);
/*     */         
/* 104 */         oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.55F * (1.0F - drawPerc)));
/* 105 */         Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, progressWidth, getHeight() / 2);
/*     */         
/* 107 */         if (this.lTimeAnimation < CFG.currentTimeMillis - 1500L) {
/* 108 */           this.animationState++;
/* 109 */           this.lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 113 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - this.lTimeAnimation) / 1500.0F, 1.0F);
/*     */         
/* 115 */         oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.55F * drawPerc));
/* 116 */         Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, progressWidth, getHeight() / 2);
/*     */         
/* 118 */         if (this.lTimeAnimation < CFG.currentTimeMillis - 1500L) {
/* 119 */           this.animationState = 0;
/* 120 */           this.lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 124 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 127 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 128 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, CFG.PADDING * 2, false, true);
/* 129 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, tWidth, CFG.PADDING * 2);
/*     */     
/* 131 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 132 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight(), 1.0F);
/*     */     
/* 134 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 135 */     Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, tWidth, 1);
/* 136 */     Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, 1);
/*     */     
/* 138 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public Color getColorBar() {
/* 142 */     return DiplomacyManager.COLOR_RED;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 147 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - this.iTextWidth3 / 2 - CFG.PADDING - this.iSiegeWidth + iTranslateX, getPosY() + getHeight() / 2 - (this.iTextHeight + this.iTextHeight3 + CFG.PADDING) / 2 + CFG.PADDING + this.iTextHeight + iTranslateY, this.iSiegeWidth, this.iSiegeHeight);
/* 148 */     ImageManager.getImage(Game_Calendar.IMG_FORT_DEFENSE).draw(oSB, getPosX() + getWidth() / 2 + this.iTextWidth3 / 2 + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - (this.iTextHeight + this.iTextHeight3 + CFG.PADDING) / 2 + CFG.PADDING + this.iTextHeight + iTranslateY, this.iFortWidth, this.iFortHeight);
/*     */ 
/*     */     
/* 151 */     Renderer.drawText(oSB, this.fontID, this.sText2, getPosX() + getWidth() / 2 - (this.iTextWidth + this.iTextWidth2) / 2 + iTranslateX, getPosY() + getHeight() / 2 - (this.iTextHeight + this.iTextHeight3 + CFG.PADDING) / 2 + iTranslateY, getColor(isActive));
/* 152 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - (this.iTextWidth + this.iTextWidth2) / 2 + this.iTextWidth2 + iTranslateX, getPosY() + getHeight() / 2 - (this.iTextHeight + this.iTextHeight3 + CFG.PADDING) / 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */ 
/*     */     
/* 155 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText3, getPosX() + getWidth() / 2 - this.iTextWidth3 / 2 + iTranslateX, getPosY() + getHeight() / 2 - (this.iTextHeight + this.iTextHeight3 + CFG.PADDING) / 2 + CFG.PADDING + this.iTextHeight + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 161 */     if (this.iProvinceID >= 0 && Game.getProvinceData4(this.iProvinceID).getSiegeProgress() != this.lastValue) {
/* 162 */       this.lastValue = Game.getProvinceData4(this.iProvinceID).getSiegeProgress();
/* 163 */       setText("" + CFG.getPrecision2(Game.getProvince(this.iProvinceID).getSiegeProgress() * 100.0F, 1) + "%");
/*     */       
/* 165 */       this.sText3 = "" + CFG.getPrecision2(Game.getProvinceData4(this.iProvinceID).getSiegeProgress(), 1) + " / " + Game.getProvince(this.iProvinceID).getFortDefense();
/* 166 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sText3);
/* 167 */       this.iTextWidth3 = (int)Renderer.glyphLayout.width;
/* 168 */       this.iTextHeight3 = (int)Renderer.glyphLayout.height;
/*     */     } 
/*     */     
/* 171 */     return this.sText;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 175 */     return CFG.TEXT_HEIGHT_SMALL / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon_Siege.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */