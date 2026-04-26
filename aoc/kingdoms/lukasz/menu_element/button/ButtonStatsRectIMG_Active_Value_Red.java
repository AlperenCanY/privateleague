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
/*     */ public class ButtonStatsRectIMG_Active_Value_Red
/*     */   extends Button
/*     */ {
/*  14 */   public float lastValue = -997654.75F;
/*     */   
/*  16 */   protected static long lTimeAnimation = 0L;
/*  17 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   public int id;
/*     */   
/*     */   public ButtonStatsRectIMG_Active_Value_Red(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id) {
/*  28 */     init(sText, CFG.FONT_BOLD_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  30 */     this.imageID = imageID;
/*     */     
/*  32 */     this.id = id;
/*     */     
/*  34 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  36 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  37 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  38 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG_Active_Value_Red(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, int fontID) {
/*  42 */     init(sText, fontID, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  44 */     this.imageID = imageID;
/*     */     
/*  46 */     this.id = id;
/*     */     
/*  48 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  50 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  51 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  52 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  57 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG_RED.r, Colors.COLOR_STATS_RECT_BG_RED.g, Colors.COLOR_STATS_RECT_BG_RED.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  58 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  59 */     oSB.setColor(Color.WHITE);
/*     */     
/*  61 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG_RED_OVER.r, Colors.COLOR_STATS_RECT_BG_RED_OVER.g, Colors.COLOR_STATS_RECT_BG_RED_OVER.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/*  62 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*  63 */     oSB.setColor(Color.WHITE);
/*     */     
/*  65 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  66 */       if (animationState == 0) {
/*  67 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  69 */         oSB.setColor(ButtonGame.getColorLine());
/*  70 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  71 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  77 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  78 */           animationState++;
/*  79 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  83 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  85 */         oSB.setColor(ButtonGame.getColorLine());
/*  86 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  87 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  92 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  93 */           animationState = 0;
/*  94 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  98 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 103 */     return clickable ? (isActive ? 0.95F : (isHovered ? 0.9F : 0.8F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 108 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() - (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/* 110 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 114 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 119 */     if (isActive)
/* 120 */       return Colors.BUTTON_TEXT_ACTIVE; 
/* 121 */     if (getIsHovered()) {
/* 122 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 125 */     return Colors.HOVER_GOLD;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 130 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 135 */     super.setIsHovered(isHovered);
/*     */     
/* 137 */     lTimeAnimation = CFG.currentTimeMillis;
/* 138 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Active_Value_Red.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */