/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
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
/*     */ public class ButtonStatsRectIMG
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   
/*     */   public ButtonStatsRectIMG(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/*  29 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  31 */     this.imageID = imageID;
/*     */     
/*  33 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  35 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  36 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  37 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  39 */     int tWMax = 0;
/*  40 */     while (this.iTextWidth > getWidth() - maxIconWidth + CFG.PADDING * 2 - ((this.iTextPositionX > 0) ? this.iTextPositionX : 0) && getText().length() > 5 && ++tWMax < 100) {
/*  41 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */   
/*     */   public ButtonStatsRectIMG(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int fontID) {
/*  46 */     init(sText, fontID, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  48 */     this.imageID = imageID;
/*     */     
/*  50 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  52 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  53 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  54 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  56 */     int tWMax = 0;
/*  57 */     while (this.iTextWidth > getWidth() - maxIconWidth + CFG.PADDING * 2 - ((this.iTextPositionX > 0) ? this.iTextPositionX : 0) && getText().length() > 5 && ++tWMax < 100) {
/*  58 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  64 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  65 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  67 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/*  68 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*  69 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  73 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  78 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/*  80 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/*  84 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  89 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  94 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  95 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  97 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(getText(), "", this.imageID, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  98 */     nElements.add(new MenuElement_HoverElement(nData));
/*  99 */     nData.clear();
/*     */     
/* 101 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */