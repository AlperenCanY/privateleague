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
/*     */ public class MenuElement_HoverElement_Type_Button
/*     */   implements MenuElement_HoverElement_Type
/*     */ {
/*     */   private String sText;
/*     */   private int iTextWidth;
/*     */   private int iTextHeight;
/*     */   private Color oColor;
/*  20 */   private int fontID = 0;
/*     */   
/*     */   public int imageID;
/*     */   
/*     */   public int iconWidth;
/*     */   
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button(String sText, int imageID, int fontID) {
/*  30 */     init(sText, imageID, fontID, Colors.BUTTON_TEXT_BRIGHT);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button(String sText, int imageID, int fontID, Color nColor) {
/*  34 */     init(sText, imageID, fontID, nColor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init(String sText, int imageID, int nFontID, Color oColor) {
/*  40 */     this.sText = sText;
/*  41 */     this.imageID = imageID;
/*  42 */     this.oColor = oColor;
/*  43 */     this.fontID = nFontID;
/*     */     
/*  45 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*  46 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*  47 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  49 */     this.maxIconWidth = ImageManager.getImage(Images.gold).getWidth();
/*     */     
/*  51 */     float iconScale = getImageScale(imageID) * 1.1F;
/*  52 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  53 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*  60 */     nPosY += getPaddingY();
/*     */     
/*  62 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F * nAlpha));
/*  63 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, iMaxWidth, getHeight2(), 1.0F * nAlpha);
/*  64 */     oSB.setColor(Color.WHITE);
/*     */     
/*  66 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F * nAlpha));
/*  67 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2(), 1.0F * nAlpha);
/*  68 */     oSB.setColor(Color.WHITE);
/*     */     
/*  70 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F * nAlpha));
/*  71 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*     */     
/*  73 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F * nAlpha));
/*  74 */     Images.gradientXY.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*     */     
/*  76 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  77 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*  78 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/*  80 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F * nAlpha));
/*  81 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 2, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*  82 */     Images.gradientFull.draw(oSB, nPosX, nPosY + 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/*  84 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*     */     
/*  86 */     ImageManager.getImage(this.imageID).draw(oSB, nPosX + (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2, nPosY + (getHeight2() - this.iconHeight) / 2, this.iconWidth, this.iconHeight);
/*     */     
/*  88 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX + this.maxIconWidth + CFG.PADDING * 4, nPosY + (getHeight2() - this.iTextHeight) / 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/*     */     
/*  90 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/*  97 */     return this.iTextWidth + this.maxIconWidth + CFG.PADDING * 6;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 102 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   public int getPaddingY() {
/* 106 */     return CFG.PADDING;
/*     */   }
/*     */   
/*     */   public int getHeight2() {
/* 110 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 114 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Button.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */