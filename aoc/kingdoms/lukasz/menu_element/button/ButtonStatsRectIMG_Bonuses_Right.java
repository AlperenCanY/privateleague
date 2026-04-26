/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonStatsRectIMG_Bonuses_Right
/*     */   extends Button
/*     */ {
/*     */   public String sText_Orginal;
/*     */   public String sText2;
/*     */   public int iTextBonusW;
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   public int fontID2;
/*     */   
/*     */   public ButtonStatsRectIMG_Bonuses_Right() {}
/*     */   
/*     */   public ButtonStatsRectIMG_Bonuses_Right(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/*  37 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*  38 */     this.sText_Orginal = sText;
/*     */     
/*  40 */     this.fontID2 = CFG.FONT_BOLD_SMALL;
/*  41 */     this.imageID = imageID;
/*     */     
/*  43 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  45 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  46 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  47 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  49 */     this.sText2 = sText2;
/*     */     
/*  51 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  52 */     glyphLayout.setText(Renderer.fontMain.get(this.fontID2), sText2);
/*  53 */     this.iTextBonusW = (int)glyphLayout.width;
/*     */     
/*  55 */     int tWMax = 0;
/*  56 */     while (this.iTextWidth >= getWidth() - maxIconWidth + CFG.PADDING * 6 + this.iTextBonusW && getText().length() > 5 && ++tWMax < 100) {
/*  57 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG_Bonuses_Right(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int fontID, int fontID2) {
/*  62 */     init(sText, fontID, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  64 */     this.fontID2 = fontID2;
/*  65 */     this.imageID = imageID;
/*     */     
/*  67 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  69 */     float iconScale = 1.0F;
/*  70 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  71 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  73 */     this.sText2 = sText2;
/*     */     
/*  75 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  76 */     glyphLayout.setText(Renderer.fontMain.get(fontID2), sText2);
/*  77 */     this.iTextBonusW = (int)glyphLayout.width;
/*     */     
/*  79 */     int tWMax = 0;
/*  80 */     while (this.iTextWidth >= getWidth() - maxIconWidth + CFG.PADDING * 9 + this.iTextBonusW && getText().length() > 5 && ++tWMax < 100) {
/*  81 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  89 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  90 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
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
/* 113 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/* 117 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/* 118 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight(), 1.0F);
/*     */     
/* 120 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/* 121 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*     */     
/* 123 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/* 124 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*     */     
/* 126 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 127 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 128 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/* 130 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 131 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 132 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 133 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 137 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 142 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 147 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/* 148 */     Renderer.drawText(oSB, this.fontID2, getText2(), getPosX() + getWidth() - CFG.PADDING * 2 - this.iTextBonusW + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColorBonus());
/*     */   }
/*     */   
/*     */   public String getText2() {
/* 152 */     return this.sText2;
/*     */   }
/*     */   
/*     */   public Color getColorBonus() {
/* 156 */     return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */   }
/*     */   
/*     */   public final float getImageScale(int iImageID) {
/* 160 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 165 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 166 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 168 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(this.sText_Orginal + ": ", this.sText2, this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 169 */     nElements.add(new MenuElement_HoverElement(nData));
/* 170 */     nData.clear();
/*     */     
/* 172 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText2(String sText) {
/* 177 */     this.sText2 = sText;
/*     */     
/* 179 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 180 */     glyphLayout.setText(Renderer.fontMain.get(this.fontID2), this.sText2);
/* 181 */     this.iTextBonusW = (int)glyphLayout.width;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Bonuses_Right.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */