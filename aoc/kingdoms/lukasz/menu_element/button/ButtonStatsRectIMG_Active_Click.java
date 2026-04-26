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
/*     */ public class ButtonStatsRectIMG_Active_Click
/*     */   extends ButtonStatsRectIMG_Active
/*     */ {
/*  14 */   public int lastValue = -997654;
/*     */   
/*     */   public ButtonStatsRectIMG_Active_Click(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id) {
/*  17 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth + CFG.PADDING, id, CFG.FONT_REGULAR_SMALL);
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG_Active_Click(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, long scale) {
/*  21 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth + CFG.PADDING, id, CFG.FONT_REGULAR_SMALL);
/*     */     
/*  23 */     this.iconWidth = ImageManager.getImage(imageID).getWidth();
/*  24 */     this.iconHeight = ImageManager.getImage(imageID).getHeight();
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG_Active_Click(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, boolean bShort) {
/*  28 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth + CFG.PADDING, id, CFG.FONT_REGULAR_SMALL);
/*     */     
/*  30 */     int tWMax = 0;
/*  31 */     while (this.iTextWidth >= getWidth() - CFG.PADDING * 2 + maxIconWidth && getText().length() > 5 && ++tWMax < 100) {
/*  32 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG_Active_Click(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, int fontID) {
/*  37 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth + CFG.PADDING, id, fontID);
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG_Active_Click(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, float fIconScale) {
/*  41 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth + CFG.PADDING, id, CFG.FONT_REGULAR_SMALL);
/*     */     
/*  43 */     this.iconWidth = ImageManager.getImage(imageID).getWidth();
/*  44 */     this.iconHeight = ImageManager.getImage(imageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  49 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  50 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  51 */     oSB.setColor(Color.WHITE);
/*     */     
/*  53 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  54 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight(), 1.0F);
/*  55 */     oSB.setColor(Color.WHITE);
/*     */     
/*  57 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  58 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*     */     
/*  60 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  61 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*     */     
/*  63 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*  65 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/*  67 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  68 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*  69 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/*  71 */     oSB.setColor(Color.WHITE);
/*     */     
/*  73 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  74 */       if (animationState == 0) {
/*  75 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  77 */         oSB.setColor(ButtonGame.getColorLine());
/*  78 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  79 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  81 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  82 */           animationState++;
/*  83 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  87 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  89 */         oSB.setColor(ButtonGame.getColorLine());
/*  90 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  91 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  93 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  94 */           animationState = 0;
/*  95 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  99 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 105 */     ImageManager.getImage(getImageID()).draw(oSB, getPosX() + (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/* 107 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.maxIconWidth + CFG.PADDING * 2 + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public int getImageID() {
/* 111 */     return this.imageID;
/*     */   }
/*     */   
/*     */   public void setImageID(int imageID) {
/* 115 */     this.imageID = imageID;
/*     */     
/* 117 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 118 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 119 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 123 */     if (isActive) {
/* 124 */       return Colors.BUTTON_TEXT_ACTIVE;
/*     */     }
/* 126 */     if (getIsHovered()) {
/* 127 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 130 */     return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Active_Click.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */