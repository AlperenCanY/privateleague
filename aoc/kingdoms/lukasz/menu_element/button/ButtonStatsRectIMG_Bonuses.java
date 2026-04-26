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
/*     */ 
/*     */ 
/*     */ public class ButtonStatsRectIMG_Bonuses
/*     */   extends Button
/*     */ {
/*     */   public String sText2;
/*     */   public int iTextBonusW;
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   public int fontID2;
/*     */   
/*     */   public ButtonStatsRectIMG_Bonuses() {}
/*     */   
/*     */   public ButtonStatsRectIMG_Bonuses(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/*  38 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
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
/*  55 */     if (getWidth() < maxIconWidth + CFG.PADDING * 4 + getTextWidth()) {
/*  56 */       setWidth(maxIconWidth + CFG.PADDING * 4 + getTextWidth());
/*     */     }
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG_Bonuses(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int fontID, int fontID2) {
/*  61 */     init(sText, fontID, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  63 */     this.fontID2 = fontID2;
/*  64 */     this.imageID = imageID;
/*     */     
/*  66 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  68 */     float iconScale = getImageScale(imageID) * 1.25F;
/*  69 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  70 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  72 */     this.sText2 = sText2;
/*     */     
/*  74 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  75 */     glyphLayout.setText(Renderer.fontMain.get(fontID2), sText2);
/*  76 */     this.iTextBonusW = (int)glyphLayout.width;
/*     */     
/*  78 */     if (getWidth() < maxIconWidth + CFG.PADDING * 4 + getTextWidth()) {
/*  79 */       setWidth(maxIconWidth + CFG.PADDING * 4 + getTextWidth());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  87 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  88 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  89 */     oSB.setColor(Color.WHITE);
/*     */     
/*  91 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/*  92 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*  93 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  97 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 102 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 107 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/* 108 */     Renderer.drawText(oSB, this.fontID2, getText2(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColorBonus());
/*     */   }
/*     */   
/*     */   public String getText2() {
/* 112 */     return this.sText2;
/*     */   }
/*     */   
/*     */   public Color getColorBonus() {
/* 116 */     return Colors.getColorPositive(getIsHovered(), getIsHovered());
/*     */   }
/*     */   
/*     */   public final float getImageScale(int iImageID) {
/* 120 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 125 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 126 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 128 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(getText(), this.sText2, this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 129 */     nElements.add(new MenuElement_HoverElement(nData));
/* 130 */     nData.clear();
/*     */     
/* 132 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText2(String sText) {
/* 137 */     this.sText2 = sText;
/*     */     
/* 139 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 140 */     glyphLayout.setText(Renderer.fontMain.get(this.fontID2), this.sText2);
/* 141 */     this.iTextBonusW = (int)glyphLayout.width;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Bonuses.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */