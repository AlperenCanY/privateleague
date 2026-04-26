/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class ButtonStatsBudget_Balance
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public String sText2;
/*     */   public int iTextWidth2;
/*     */   public int iTextHeight2;
/*  22 */   public float lastValue = -997654.3F;
/*     */   
/*  24 */   public Color nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  25 */   public Color nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  26 */   public Color nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */   
/*     */   public ButtonStatsBudget_Balance(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight) {
/*  29 */     init(sText, CFG.FONT_REGULAR, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  31 */     this.imageID = imageID;
/*  32 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  33 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  34 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  36 */     setText2(sText2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  41 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  42 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  44 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.45F));
/*  45 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  47 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.8F));
/*  48 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  50 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  51 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  52 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  56 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  61 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - (getTextWidth() + this.iTextWidth2 + this.iconWidth) / 2 + getTextWidth() + this.iTextWidth2 + CFG.PADDING + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/*  63 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - (getTextWidth() + this.iTextWidth2 + this.iconWidth) / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor2(isActive));
/*     */     
/*  65 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD, getText2(), getPosX() + getWidth() / 2 - (getTextWidth() + this.iTextWidth2 + this.iconWidth) / 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight2 / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/*  69 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   protected Color getColor2(boolean isActive) {
/*  73 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  78 */     if (isActive) {
/*  79 */       return this.nColorA;
/*     */     }
/*  81 */     if (getIsHovered()) {
/*  82 */       return this.nColorH;
/*     */     }
/*     */     
/*  85 */     return getClickable() ? this.nColor : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */   
/*     */   public String getText2() {
/*  89 */     if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(Game.player.iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) {
/*  90 */       float fGold = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(Game.player.iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth;
/*  91 */       setText2(((fGold > 0.0F) ? "+" : "") + ((fGold >= 1000.0F) ? CFG.getNumberWithSpaces("" + (int)fGold) : CFG.getPrecision2(fGold, (fGold >= 100.0F) ? 10 : 100)));
/*  92 */       this.lastValue = fGold;
/*     */       
/*  94 */       if (fGold == 0.0F) {
/*  95 */         this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  96 */         this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  97 */         this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  98 */       } else if (fGold > 0.0F) {
/*  99 */         this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 100 */         this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 101 */         this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */       } else {
/* 103 */         this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 104 */         this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 105 */         this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */       } 
/*     */     } 
/*     */     
/* 109 */     return this.sText2;
/*     */   }
/*     */   
/*     */   public final void setText2(String sText2) {
/* 113 */     this.sText2 = sText2;
/* 114 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), sText2);
/*     */     
/* 116 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/* 117 */     this.iTextHeight2 = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsBudget_Balance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */