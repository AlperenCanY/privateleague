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
/*     */ public class ButtonStatsRectIMG_Active
/*     */   extends Button
/*     */ {
/*  14 */   protected static long lTimeAnimation = 0L;
/*  15 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   public int id;
/*     */   
/*     */   public ButtonStatsRectIMG_Active(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id) {
/*  26 */     init(sText, CFG.FONT_BOLD_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  28 */     this.imageID = imageID;
/*     */     
/*  30 */     this.id = id;
/*     */     
/*  32 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  34 */     float iconScale = getImageScale(imageID) * 1.25F;
/*  35 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  36 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG_Active(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, int fontID) {
/*  40 */     init(sText, fontID, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  42 */     this.imageID = imageID;
/*     */     
/*  44 */     this.id = id;
/*     */     
/*  46 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  48 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  49 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  50 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  55 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  56 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  57 */     oSB.setColor(Color.WHITE);
/*     */     
/*  59 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/*  60 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*  61 */     oSB.setColor(Color.WHITE);
/*     */     
/*  63 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  64 */       if (animationState == 0) {
/*  65 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  67 */         oSB.setColor(ButtonGame.getColorLine());
/*  68 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  69 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  71 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  72 */           animationState++;
/*  73 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  77 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  79 */         oSB.setColor(ButtonGame.getColorLine());
/*  80 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  81 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  83 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  84 */           animationState = 0;
/*  85 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  89 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  94 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  99 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() - (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/* 101 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   protected final float getImageScale(int iImageID) {
/* 105 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 110 */     if (isActive)
/* 111 */       return Colors.BUTTON_TEXT_ACTIVE; 
/* 112 */     if (getIsHovered()) {
/* 113 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 116 */     return Colors.HOVER_GOLD;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 121 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 126 */     super.setIsHovered(isHovered);
/*     */     
/* 128 */     lTimeAnimation = CFG.currentTimeMillis;
/* 129 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Active.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */