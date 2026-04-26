/*     */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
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
/*     */ public class MenuElement_HoverElement_Type_Button_TextBonus
/*     */   implements MenuElement_HoverElement_Type
/*     */ {
/*     */   public String sText;
/*     */   public int iTextWidth;
/*     */   public int iTextHeight;
/*     */   public String sText2;
/*     */   public int iTextWidth2;
/*     */   public int iTextHeight2;
/*     */   public Color oColor;
/*     */   public Color oColorBonus;
/*  25 */   public int fontID = 0;
/*  26 */   public int fontID2 = 0;
/*     */   
/*     */   public int imageID;
/*     */   
/*     */   public int iconWidth;
/*     */   
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button_TextBonus(String sText, String sText2, int imageID, int fontID, Color nColorBonus) {
/*  36 */     init(sText, sText2, imageID, fontID, CFG.FONT_BOLD_SMALL, Colors.BUTTON_TEXT_BRIGHT, nColorBonus);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button_TextBonus(String sText, String sText2, int imageID, int fontID, int fontID2, Color nColorBonus) {
/*  40 */     init(sText, sText2, imageID, fontID, fontID2, Colors.BUTTON_TEXT_BRIGHT, nColorBonus);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button_TextBonus(String sText, String sText2, int imageID, int fontID, int fontID2, Color nColorLeft, Color nColorBonus) {
/*  44 */     init(sText, sText2, imageID, fontID, fontID2, nColorLeft, nColorBonus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init(String sText, String sText2, int imageID, int nFontID, int fontID2, Color oColor, Color nColorBonus) {
/*  50 */     this.sText = sText;
/*  51 */     this.sText2 = sText2;
/*  52 */     this.imageID = imageID;
/*  53 */     this.oColor = oColor;
/*  54 */     this.oColorBonus = nColorBonus;
/*  55 */     this.fontID = nFontID;
/*  56 */     this.fontID2 = fontID2;
/*     */     
/*  58 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*  59 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*  60 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  62 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID2), sText2);
/*  63 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*  64 */     this.iTextHeight2 = (int)Renderer.glyphLayout.height;
/*     */     
/*  66 */     this.maxIconWidth = ImageManager.getImage(Images.gold).getWidth();
/*     */     
/*  68 */     float iconScale = getImageScale(imageID) * 1.1F;
/*  69 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  70 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*  77 */     nPosY += getPaddingY();
/*     */     
/*  79 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F * nAlpha));
/*  80 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, iMaxWidth, getHeight2(), 1.0F * nAlpha);
/*  81 */     oSB.setColor(Color.WHITE);
/*     */     
/*  83 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F * nAlpha));
/*  84 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2(), 1.0F * nAlpha);
/*  85 */     oSB.setColor(Color.WHITE);
/*     */     
/*  87 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F * nAlpha));
/*  88 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*     */     
/*  90 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F * nAlpha));
/*  91 */     Images.gradientXY.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*     */     
/*  93 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  94 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*  95 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/*  97 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F * nAlpha));
/*  98 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 2, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*  99 */     Images.gradientFull.draw(oSB, nPosX, nPosY + 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/* 101 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*     */     
/* 103 */     ImageManager.getImage(this.imageID).draw(oSB, nPosX + (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2, nPosY + (getHeight2() - this.iconHeight) / 2, this.iconWidth, this.iconHeight);
/*     */     
/* 105 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX + this.maxIconWidth + CFG.PADDING * 4, nPosY + (getHeight2() - this.iTextHeight) / 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/* 106 */     Renderer.drawText(oSB, this.fontID2, this.sText2, nPosX + this.maxIconWidth + this.iTextWidth + CFG.PADDING * 4, nPosY + (getHeight2() - this.iTextHeight) / 2, new Color(this.oColorBonus.r, this.oColorBonus.g, this.oColorBonus.b, nAlpha));
/*     */     
/* 108 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 115 */     return this.iTextWidth + this.iTextWidth2 + this.maxIconWidth + CFG.PADDING * 6;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 120 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   public int getPaddingY() {
/* 124 */     return CFG.PADDING;
/*     */   }
/*     */   
/*     */   public int getHeight2() {
/* 128 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 132 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Button_TextBonus.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */