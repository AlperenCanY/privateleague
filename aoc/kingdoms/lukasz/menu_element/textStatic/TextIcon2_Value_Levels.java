/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class TextIcon2_Value_Levels
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int id;
/*     */   public int iLevel;
/*  22 */   protected static long lTimeAnimation = 0L;
/*  23 */   protected static int animationState = 0;
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public TextIcon2_Value_Levels(String sText, int fontID, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int id, int iLevel) {
/*  27 */     init(sText, fontID, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*  28 */     this.imageID = imageID;
/*     */ 
/*     */     
/*  31 */     this.iLevel = iLevel;
/*  32 */     this.id = id;
/*     */     
/*  34 */     float iconScale = getScale();
/*     */     
/*  36 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  37 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScale() {
/*  42 */     float iconScale = Math.min(1.0F, getImageScale(this.imageID));
/*     */     
/*  44 */     if (this.iLevel == 0) {
/*  45 */       iconScale *= 0.5F;
/*  46 */     } else if (this.iLevel == 1) {
/*  47 */       iconScale *= 0.75F;
/*     */     } 
/*     */     
/*  50 */     return iconScale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getColor_gradientXY() {
/*  62 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*     */   }
/*     */   
/*     */   public static Color getColor_gradientFull() {
/*  66 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  71 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/*  72 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  73 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/*  74 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*  75 */     oSB.setColor(Color.WHITE);
/*     */     
/*  77 */     oSB.setColor(getColor_gradientXY());
/*  78 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*     */     
/*  80 */     oSB.setColor(getColor_gradientFull());
/*  81 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/*  82 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  83 */     oSB.setColor(Color.WHITE);
/*     */     
/*  85 */     if (getIsHovered() || isActive) {
/*  86 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  87 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  88 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  91 */     oSB.setColor(1.0F, 1.0F, 1.0F, isLeveLActive() ? 1.0F : (getIsHovered() ? 0.3F : 0.15F));
/*  92 */     ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*  93 */     oSB.setColor(Color.WHITE);
/*     */     
/*  95 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - getTextH() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */     
/*  97 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  98 */       if (animationState == 0) {
/*  99 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 101 */         oSB.setColor(ButtonGame.getColorLine());
/* 102 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 103 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 105 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 106 */           animationState++;
/* 107 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 111 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 113 */         oSB.setColor(ButtonGame.getColorLine());
/* 114 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 115 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 117 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 118 */           animationState = 0;
/* 119 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 123 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isLeveLActive() {
/* 128 */     return false;
/*     */   }
/*     */   
/*     */   public int getTextH() {
/* 132 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public int getImageID() {
/* 136 */     return this.imageID;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 140 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 145 */     return this.id;
/*     */   }
/*     */   
/*     */   public final float getImageScale(int iImageID) {
/* 149 */     return (getHeight() - CFG.PADDING * 2) / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 154 */     super.setIsHovered(isHovered);
/*     */     
/* 156 */     lTimeAnimation = CFG.currentTimeMillis;
/* 157 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Value_Levels.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */