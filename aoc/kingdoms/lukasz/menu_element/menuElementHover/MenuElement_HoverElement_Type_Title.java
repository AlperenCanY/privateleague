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
/*     */ public class MenuElement_HoverElement_Type_Title
/*     */   implements MenuElement_HoverElement_Type
/*     */ {
/*  14 */   private static final int fontID = CFG.FONT_BOLD;
/*  15 */   private static final int fontID2 = CFG.FONT_REGULAR_SMALL;
/*     */   
/*     */   private int imageID;
/*     */   
/*     */   private String sText;
/*     */   
/*     */   private String sText2;
/*     */   private String sText3;
/*     */   private String sText4;
/*  24 */   private int iTextWidthMAX = 0;
/*  25 */   public int iTextWidth = 0;
/*  26 */   public int iTextWidth2 = 0;
/*  27 */   public int iTextWidth3 = 0;
/*  28 */   public int iTextWidth4 = 0;
/*  29 */   public int iTextHeight3 = 0;
/*     */   
/*  31 */   public int maxHeight = 0;
/*  32 */   public int iTextY = 0;
/*     */   
/*     */   public Color textColor1;
/*     */   public Color textColor;
/*     */   
/*     */   public MenuElement_HoverElement_Type_Title(int imageID, String nText, String nText2, Color textColor1, String nText3, String nText4, Color textColor) {
/*  38 */     this.imageID = imageID;
/*  39 */     this.sText = nText;
/*  40 */     this.sText2 = nText2;
/*  41 */     this.sText3 = nText3;
/*  42 */     this.sText4 = nText4;
/*     */     
/*  44 */     this.textColor = textColor;
/*  45 */     this.textColor1 = textColor1;
/*     */     
/*  47 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), this.sText);
/*  48 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*  49 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), this.sText2);
/*  50 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */     
/*  52 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID2), this.sText3);
/*  53 */     this.iTextWidth3 = (int)Renderer.glyphLayout.width;
/*  54 */     this.iTextHeight3 = (int)Renderer.glyphLayout.height;
/*     */     
/*  56 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID2), this.sText4);
/*  57 */     this.iTextWidth4 = (int)Renderer.glyphLayout.width;
/*     */     
/*  59 */     this.maxHeight = Math.max(CFG.TEXT_HEIGHT * 2 + CFG.PADDING, ImageManager.getImage(imageID).getHeight());
/*     */     
/*  61 */     this.iTextWidthMAX = Math.max(this.iTextWidth + this.iTextWidth2, this.iTextWidth3 + this.iTextWidth4);
/*     */     
/*  63 */     this.iTextY = getHeight2() / 2 - (CFG.TEXT_HEIGHT * 2 + CFG.PADDING * 2) / 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*  68 */     nPosY -= CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  92 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F * nAlpha));
/*  93 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2(), 1.0F);
/*  94 */     oSB.setColor(Color.WHITE);
/*     */     
/*  96 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F * nAlpha));
/*  97 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2(), 1.0F);
/*  98 */     oSB.setColor(Color.WHITE);
/*     */     
/* 100 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F * nAlpha));
/* 101 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2());
/*     */     
/* 103 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F * nAlpha));
/* 104 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2());
/*     */     
/* 106 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F * nAlpha));
/*     */     
/* 108 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() - CFG.PADDING * 2);
/*     */ 
/*     */     
/* 111 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F * nAlpha));
/* 112 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING * 2, false, true);
/* 113 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - CFG.PADDING * 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING * 2);
/*     */     
/* 115 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.85F * nAlpha));
/* 116 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2(), 1.0F);
/*     */ 
/*     */     
/* 119 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F * nAlpha));
/* 120 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 121 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */     
/* 123 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/* 124 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 125 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */ 
/*     */     
/* 128 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F * nAlpha));
/* 129 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 130 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */     
/* 132 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 133 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 134 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 140 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F * nAlpha));
/* 141 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2(), iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING, false, true);
/*     */     
/* 143 */     iMaxWidth = ImageManager.getImage(this.imageID).getWidth() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 146 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F * nAlpha));
/* 147 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2(), 1.0F);
/* 148 */     oSB.setColor(Color.WHITE);
/*     */     
/* 150 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F * nAlpha));
/* 151 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2(), 1.0F);
/* 152 */     oSB.setColor(Color.WHITE);
/*     */     
/* 154 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F * nAlpha));
/* 155 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2());
/*     */     
/* 157 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F * nAlpha));
/* 158 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2());
/*     */     
/* 160 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F * nAlpha));
/*     */     
/* 162 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() - CFG.PADDING * 2);
/*     */ 
/*     */     
/* 165 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F * nAlpha));
/* 166 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING * 2, false, true);
/* 167 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - CFG.PADDING * 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING * 2);
/*     */     
/* 169 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.85F * nAlpha));
/* 170 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2(), 1.0F);
/*     */ 
/*     */     
/* 173 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F * nAlpha));
/* 174 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 175 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */     
/* 177 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/* 178 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 179 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */ 
/*     */     
/* 182 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F * nAlpha));
/* 183 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 184 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */     
/* 186 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 187 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() - 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 188 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 213 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/* 214 */     ImageManager.getImage(this.imageID).draw(oSB, nPosX + CFG.PADDING, nPosY + getHeight2() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2);
/*     */     
/* 216 */     Renderer.drawText(oSB, fontID, this.sText, nPosX + CFG.PADDING * 7 + ImageManager.getImage(this.imageID).getWidth(), nPosY + this.iTextY, new Color(Colors.COLOR_TOP_STATS.r, Colors.COLOR_TOP_STATS.g, Colors.COLOR_TOP_STATS.b, nAlpha));
/* 217 */     Renderer.drawText(oSB, fontID, this.sText2, nPosX + CFG.PADDING * 7 + this.iTextWidth + ImageManager.getImage(this.imageID).getWidth(), nPosY + this.iTextY, new Color(this.textColor1.r, this.textColor1.g, this.textColor1.b, nAlpha));
/*     */     
/* 219 */     Renderer.drawText(oSB, fontID2, this.sText3, nPosX + CFG.PADDING * 7 + ImageManager.getImage(this.imageID).getWidth(), nPosY + this.iTextY + CFG.TEXT_HEIGHT + CFG.PADDING * 2 + CFG.TEXT_HEIGHT / 2 - this.iTextHeight3 / 2, new Color(Colors.COLOR_TOP_STATS2.r, Colors.COLOR_TOP_STATS2.g, Colors.COLOR_TOP_STATS2.b, nAlpha));
/* 220 */     Renderer.drawText(oSB, fontID2, this.sText4, nPosX + CFG.PADDING * 7 + this.iTextWidth3 + ImageManager.getImage(this.imageID).getWidth(), nPosY + this.iTextY + CFG.TEXT_HEIGHT + CFG.PADDING * 2 + CFG.TEXT_HEIGHT / 2 - this.iTextHeight3 / 2, new Color(this.textColor.r, this.textColor.g, this.textColor.b, nAlpha));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 226 */     return ImageManager.getImage(this.imageID).getWidth() + this.iTextWidthMAX + CFG.PADDING * 8;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 231 */     return this.maxHeight + CFG.PADDING * 5;
/*     */   }
/*     */   
/*     */   public int getHeight2() {
/* 235 */     return this.maxHeight + CFG.PADDING * 7;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Title.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */