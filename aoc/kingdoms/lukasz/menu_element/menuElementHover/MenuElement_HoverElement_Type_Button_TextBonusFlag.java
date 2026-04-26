/*     */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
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
/*     */ 
/*     */ 
/*     */ public class MenuElement_HoverElement_Type_Button_TextBonusFlag
/*     */   implements MenuElement_HoverElement_Type
/*     */ {
/*     */   private String sText;
/*     */   private int iTextWidth;
/*     */   private int iTextHeight;
/*     */   private String sText2;
/*     */   private int iTextWidth2;
/*     */   private int iTextHeight2;
/*     */   private Color oColor;
/*     */   private Color oColorBonus;
/*  26 */   private int fontID = 0;
/*  27 */   private int fontID2 = 0;
/*     */   
/*     */   public int imageID;
/*     */   
/*     */   public int iconWidth;
/*     */   
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button_TextBonusFlag(String sText, String sText2, int imageID, int fontID, Color nColorBonus) {
/*  37 */     init(sText, sText2, imageID, fontID, CFG.FONT_BOLD_SMALL, Colors.BUTTON_TEXT_BRIGHT, nColorBonus);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button_TextBonusFlag(String sText, String sText2, int imageID, int fontID, int fontID2, Color nColorBonus) {
/*  41 */     init(sText, sText2, imageID, fontID, fontID2, Colors.BUTTON_TEXT_BRIGHT, nColorBonus);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button_TextBonusFlag(String sText, String sText2, int imageID, int fontID, int fontID2, Color nColorLeft, Color nColorBonus) {
/*  45 */     init(sText, sText2, imageID, fontID, fontID2, nColorLeft, nColorBonus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init(String sText, String sText2, int imageID, int nFontID, int fontID2, Color oColor, Color nColorBonus) {
/*  51 */     this.sText = sText;
/*  52 */     this.sText2 = sText2;
/*  53 */     this.imageID = imageID;
/*  54 */     this.oColor = oColor;
/*  55 */     this.oColorBonus = nColorBonus;
/*  56 */     this.fontID = nFontID;
/*  57 */     this.fontID2 = fontID2;
/*     */     
/*  59 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*  60 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*  61 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  63 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID2), sText2);
/*  64 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*  65 */     this.iTextHeight2 = (int)Renderer.glyphLayout.height;
/*     */     
/*  67 */     this.maxIconWidth = ImageManager.getImage(Images.gold).getWidth();
/*     */     
/*  69 */     float iconScale = getImageScale(Images.flag_rect) * 1.1F;
/*  70 */     this.iconWidth = (int)(ImageManager.getImage(Images.flag_rect).getWidth() * iconScale);
/*  71 */     this.iconHeight = (int)(ImageManager.getImage(Images.flag_rect).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*  78 */     nPosY += getPaddingY();
/*     */     
/*  80 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F * nAlpha));
/*  81 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, iMaxWidth, getHeight2(), 1.0F * nAlpha);
/*  82 */     oSB.setColor(Color.WHITE);
/*     */     
/*  84 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F * nAlpha));
/*  85 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2(), 1.0F * nAlpha);
/*  86 */     oSB.setColor(Color.WHITE);
/*     */     
/*  88 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F * nAlpha));
/*  89 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*     */     
/*  91 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F * nAlpha));
/*  92 */     Images.gradientXY.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*     */     
/*  94 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  95 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*  96 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/*  98 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F * nAlpha));
/*  99 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 2, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 100 */     Images.gradientFull.draw(oSB, nPosX, nPosY + 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/* 102 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*     */     
/* 104 */     Game.getCiv(this.imageID).getFlag().draw(oSB, nPosX + (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2, nPosY + (getHeight2() - this.iconHeight) / 2, this.iconWidth, this.iconHeight);
/* 105 */     ImageManager.getImage(Images.flag_rect).draw(oSB, nPosX + (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2, nPosY + (getHeight2() - this.iconHeight) / 2, this.iconWidth, this.iconHeight);
/*     */     
/* 107 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX + this.maxIconWidth + CFG.PADDING * 4, nPosY + (getHeight2() - this.iTextHeight) / 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/* 108 */     Renderer.drawText(oSB, this.fontID2, this.sText2, nPosX + this.maxIconWidth + this.iTextWidth + CFG.PADDING * 4, nPosY + (getHeight2() - this.iTextHeight) / 2, new Color(this.oColorBonus.r, this.oColorBonus.g, this.oColorBonus.b, nAlpha));
/*     */     
/* 110 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 117 */     return this.iTextWidth + this.iTextWidth2 + this.maxIconWidth + CFG.PADDING * 6;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 122 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   public int getPaddingY() {
/* 126 */     return CFG.PADDING;
/*     */   }
/*     */   
/*     */   public int getHeight2() {
/* 130 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 134 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Button_TextBonusFlag.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */