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
/*     */ public class ButtonStatsBudget
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   public boolean row;
/*     */   
/*     */   public ButtonStatsBudget(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, boolean row) {
/*  22 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  24 */     this.imageID = imageID;
/*  25 */     this.row = row;
/*  26 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  28 */     float iconScale = Math.min(1.0F, getImageScale(imageID) * 1.1F);
/*  29 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  30 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  32 */     if (getWidth() < maxIconWidth + CFG.PADDING * 4 + getTextWidth()) {
/*  33 */       setWidth(maxIconWidth + CFG.PADDING * 4 + getTextWidth());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  39 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  40 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  42 */     if (this.row) {
/*  43 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/*  44 */       Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1);
/*  45 */       Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1, false, true);
/*     */       
/*  47 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_TITLE_BLUE.r, Colors.COLOR_GRADIENT_TITLE_BLUE.g, Colors.COLOR_GRADIENT_TITLE_BLUE.b, 0.35F));
/*  48 */       Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1);
/*  49 */       Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1, false, true);
/*     */     } else {
/*     */       
/*  52 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/*  53 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  54 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*     */     } 
/*     */     
/*  57 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  58 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*  59 */     oSB.setColor(Color.WHITE);
/*     */     
/*  61 */     if (isActive || getIsHovered()) {
/*  62 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.325F));
/*  63 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     } 
/*     */ 
/*     */     
/*  67 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  68 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight());
/*  69 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + this.maxIconWidth + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight(), true, false);
/*     */     
/*  71 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight());
/*     */     
/*  73 */     oSB.setColor(new Color(Colors.COLOR_BOX_GOLD.r, Colors.COLOR_BOX_GOLD.g, Colors.COLOR_BOX_GOLD.b, 0.5F));
/*  74 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/*  75 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*     */     
/*  77 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 - 2 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/*  78 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 - 2 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*     */     
/*  80 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/*  81 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 2 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/*  82 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 2 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*     */     
/*  84 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 - 3 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/*  85 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 - 3 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*  86 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  90 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  95 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/*  97 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 101 */     return (CFG.TEXT_HEIGHT + CFG.PADDING) / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 105 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsBudget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */