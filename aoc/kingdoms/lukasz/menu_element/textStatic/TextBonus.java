/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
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
/*     */ public class TextBonus
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   public String sText2;
/*     */   public int iTextWidth2;
/*     */   public int iTextHeight2;
/*     */   
/*     */   public TextBonus(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/*  34 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  36 */     this.imageID = imageID;
/*     */     
/*  38 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  40 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  41 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  42 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  44 */     this.sText2 = sText2;
/*  45 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText2);
/*     */     
/*  47 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*  48 */     this.iTextHeight2 = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  53 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  54 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  55 */     oSB.setColor(Color.WHITE);
/*     */     
/*  57 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  58 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*  59 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  63 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  68 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/*  70 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 4 + this.maxIconWidth + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*  71 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText2, getPosX() + CFG.PADDING * 4 + this.maxIconWidth + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, Colors.HOVER_RIGHT);
/*     */   }
/*     */ 
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/*  76 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  81 */     if (isActive) {
/*  82 */       return Colors.BUTTON_TEXT_ACTIVE;
/*     */     }
/*  84 */     if (getIsHovered()) {
/*  85 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/*  88 */     return getClickable() ? Colors.HOVER_LEFT : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  93 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  94 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  96 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD));
/*  97 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(this.sText2, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  98 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(this.imageID, CFG.PADDING, 0));
/*  99 */     nElements.add(new MenuElement_HoverElement(nData));
/* 100 */     nData.clear();
/*     */     
/* 102 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextBonus.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */