/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class TextIcon3
/*    */   extends Button
/*    */ {
/*    */   public String sTextBonus;
/*    */   public int iTextBonusW;
/*    */   public int iTextBonusH;
/*    */   public int imageID;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/*    */   
/*    */   public TextIcon3(String sText, String sTextBonus, int imageID, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 31 */     init(sText, CFG.FONT_REGULAR, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 33 */     this.imageID = imageID;
/*    */     
/* 35 */     float iconScale = getImageScale(imageID);
/* 36 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 37 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */     
/* 39 */     this.sTextBonus = sTextBonus;
/*    */     
/* 41 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), sTextBonus);
/*    */     
/* 43 */     this.iTextBonusW = (int)Renderer.glyphLayout.width;
/* 44 */     this.iTextBonusH = (int)Renderer.glyphLayout.height;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 49 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 50 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 51 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 56 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - (this.iconWidth + CFG.PADDING + getTextWidth() + this.iTextBonusW) / 2 + CFG.PADDING + getTextWidth() + this.iTextBonusW + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 58 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - (this.iconWidth + CFG.PADDING + getTextWidth() + this.iTextBonusW) / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/* 59 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD, this.sTextBonus, getPosX() + getWidth() / 2 - (this.iconWidth + CFG.PADDING + getTextWidth() + this.iTextBonusW) / 2 + this.iTextWidth + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, Colors.COLOR_TEXT_MODIFIER_POSITIVE);
/*    */   }
/*    */ 
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 64 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 69 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 70 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 72 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getText()));
/* 73 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(this.sTextBonus, Colors.HOVER_GOLD));
/* 74 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(this.imageID, CFG.PADDING, 0));
/* 75 */     nElements.add(new MenuElement_HoverElement(nData));
/* 76 */     nData.clear();
/*    */     
/* 78 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */