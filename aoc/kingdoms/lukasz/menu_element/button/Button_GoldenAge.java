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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_GoldenAge
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int progressIcon;
/*     */   public int progressIcon2;
/*     */   public int titleH;
/*     */   public int maxIconWidth;
/*     */   public String sProgressLeft;
/*     */   public String sProgressRight;
/*     */   public int iProgressLeftW;
/*     */   public int iProgressH;
/*     */   public String sProgressLeft2;
/*     */   public String sProgressRight2;
/*     */   public int iProgressLeftW2;
/*     */   public String sLevel;
/*     */   public int iLevelW;
/*     */   
/*     */   public Button_GoldenAge(String sText, int iPosX, int iPosY, int nWidth, int imageID, int progressIcon, int progressIcon2, String sProgressLeft, String sProgressRight, String sProgressLeft2, String sProgressRight2, String sLevel) {
/*  38 */     this.progressIcon = progressIcon;
/*  39 */     this.progressIcon2 = progressIcon2;
/*  40 */     this.imageID = imageID;
/*     */     
/*  42 */     this.maxIconWidth = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4;
/*     */     
/*  44 */     this.titleH = Math.max(ImageManager.getImage(imageID).getHeight(), CFG.TEXT_HEIGHT);
/*     */     
/*  46 */     init(sText, CFG.FONT_REGULAR, 0, iPosX, iPosY, nWidth, getButtonHeight2(), true, true, false, false);
/*     */     
/*  48 */     this.sProgressLeft = sProgressLeft;
/*  49 */     this.sProgressRight = sProgressRight;
/*     */     
/*  51 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sProgressLeft);
/*  52 */     this.iProgressLeftW = (int)Renderer.glyphLayout.width;
/*  53 */     this.iProgressH = (int)Renderer.glyphLayout.height;
/*     */ 
/*     */     
/*  56 */     this.sProgressLeft2 = sProgressLeft2;
/*  57 */     this.sProgressRight2 = sProgressRight2;
/*     */     
/*  59 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sProgressLeft2);
/*  60 */     this.iProgressLeftW2 = (int)Renderer.glyphLayout.width;
/*     */     
/*  62 */     this.sLevel = sLevel;
/*  63 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sLevel);
/*  64 */     this.iLevelW = (int)Renderer.glyphLayout.width;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  69 */     if (getIsHovered() || isActive) {
/*  70 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/*  73 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/*  74 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  76 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  77 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  79 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.35F));
/*  80 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  82 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  83 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  86 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  87 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  88 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*  90 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  91 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  93 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/*  94 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/*  97 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  98 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  99 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 101 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F));
/* 102 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 103 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 106 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 107 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 108 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 110 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F));
/* 111 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 112 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 114 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 115 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getWidth() - CFG.PADDING * 2, this.titleH + CFG.PADDING * 4, 1.0F);
/* 116 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.3F));
/* 117 */     Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getWidth() - CFG.PADDING * 2, this.titleH + CFG.PADDING * 4);
/* 118 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/* 121 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.45F));
/* 122 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + iTranslateY, getWidth() - CFG.PADDING * 2, getStatH(), 1.0F);
/* 123 */     oSB.setColor(Color.WHITE);
/*     */     
/* 125 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 126 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + iTranslateY, this.maxIconWidth, getStatH(), 1.0F);
/* 127 */     oSB.setColor(Color.WHITE);
/*     */     
/* 129 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.45F));
/* 130 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + getStatH() + CFG.PADDING + iTranslateY, getWidth() - CFG.PADDING * 2, getStatH(), 1.0F);
/* 131 */     oSB.setColor(Color.WHITE);
/*     */     
/* 133 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 134 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + getStatH() + CFG.PADDING + iTranslateY, this.maxIconWidth, getStatH(), 1.0F);
/* 135 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 140 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - (getTextWidth() + ImageManager.getImage(this.imageID).getWidth() + CFG.PADDING * 2) / 2 + iTranslateX, getPosY() + this.titleH / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + CFG.PADDING * 3 + iTranslateY);
/*     */     
/* 142 */     Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + getWidth() / 2 - (getTextWidth() + ImageManager.getImage(this.imageID).getWidth() + CFG.PADDING * 2) / 2 + ImageManager.getImage(this.imageID).getWidth() + CFG.PADDING * 2 + iTranslateX, getPosY() + this.titleH / 2 - getTextHeight() / 2 + CFG.PADDING * 3 + iTranslateY, getColor(isActive));
/*     */     
/* 144 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sLevel, getPosX() + getWidth() - CFG.PADDING * 2 - this.iLevelW + iTranslateX, getPosY() + this.titleH / 2 - this.iProgressH / 2 + CFG.PADDING * 3 + iTranslateY, Colors.HOVER_RIGHT3);
/*     */     
/* 146 */     ImageManager.getImage(this.progressIcon).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - ImageManager.getImage(this.progressIcon).getWidth() / 2 + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + getStatH() / 2 - ImageManager.getImage(this.progressIcon).getHeight() / 2 + iTranslateY);
/* 147 */     ImageManager.getImage(this.progressIcon2).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - ImageManager.getImage(this.progressIcon2).getWidth() / 2 + iTranslateX, getPosY() + this.titleH + getStatH() + CFG.PADDING + CFG.PADDING * 6 + getStatH() / 2 - ImageManager.getImage(this.progressIcon2).getHeight() / 2 + iTranslateY);
/*     */     
/* 149 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sProgressLeft, getPosX() + this.maxIconWidth + CFG.PADDING * 3 + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + getStatH() / 2 - this.iProgressH / 2 + iTranslateY, getColor(isActive));
/* 150 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sProgressRight, getPosX() + this.maxIconWidth + CFG.PADDING * 3 + this.iProgressLeftW + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + getStatH() / 2 - this.iProgressH / 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */     
/* 152 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sProgressLeft2, getPosX() + this.maxIconWidth + CFG.PADDING * 3 + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + getStatH() + CFG.PADDING + getStatH() / 2 - this.iProgressH / 2 + iTranslateY, getColor(isActive));
/* 153 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sProgressRight2, getPosX() + this.maxIconWidth + CFG.PADDING * 3 + this.iProgressLeftW2 + iTranslateX, getPosY() + this.titleH + CFG.PADDING * 6 + getStatH() + CFG.PADDING + getStatH() / 2 - this.iProgressH / 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 159 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   public int getButtonHeight2() {
/* 163 */     return this.titleH + CFG.PADDING * 8 + getStatH() * 2;
/*     */   }
/*     */   
/*     */   public int getStatH() {
/* 167 */     return this.titleH + CFG.PADDING * 4;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_GoldenAge.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */