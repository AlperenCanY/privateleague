/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ButtonStatsRectIMG_Bonuses2_Value
/*    */   extends Button
/*    */ {
/*    */   public String sText2;
/*    */   public int iTextBonusW;
/*    */   public int imageID;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/*    */   public int maxIconWidth;
/* 30 */   public int iValue = -9548424;
/*    */   
/*    */   public ButtonStatsRectIMG_Bonuses2_Value(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/* 33 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 35 */     this.imageID = imageID;
/*    */     
/* 37 */     this.maxIconWidth = maxIconWidth;
/*    */     
/* 39 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 40 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 41 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */     
/* 43 */     this.sText2 = sText2;
/* 44 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), sText2);
/* 45 */     this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 50 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 51 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 52 */     oSB.setColor(Color.WHITE);
/*    */     
/* 54 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/* 55 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/* 56 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 60 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 65 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 67 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/* 68 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColorBonus());
/*    */   }
/*    */   
/*    */   public Color getColorBonus() {
/* 72 */     return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*    */   }
/*    */   
/*    */   public final float getImageScale(int iImageID) {
/* 76 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 81 */     return this.sText2;
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 86 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 87 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 89 */     nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD));
/* 90 */     nData.add(new MenuElement_HoverElement_Type_Text(this.sText2, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 91 */     nData.add(new MenuElement_HoverElement_Type_Image(this.imageID, CFG.PADDING, 0));
/* 92 */     nElements.add(new MenuElement_HoverElement(nData));
/* 93 */     nData.clear();
/*    */     
/* 95 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Bonuses2_Value.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */