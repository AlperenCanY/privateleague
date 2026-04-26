/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Text_StaticBG_Advisor
/*    */   extends Text_Static
/*    */ {
/*    */   public Text_StaticBG_Advisor(String sText, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 25 */     this.typeOfElement = MenuElement_Type.TEXT;
/*    */     
/* 27 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/* 28 */     this.iTextPositionX = CFG.PADDING * 2;
/* 29 */     setPosX(iPosX);
/* 30 */     setPosY(iPosY);
/* 31 */     setWidth(iWidth);
/* 32 */     setHeight(iHeight);
/*    */     
/* 34 */     setText(sText);
/* 35 */     updateTextPosition();
/*    */     
/* 37 */     int tWMax = 0;
/* 38 */     while (this.iTextWidth > getWidth() - CFG.PADDING * 4 && getText().length() > 4 && ++tWMax < 100) {
/* 39 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 45 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 46 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 47 */     oSB.setColor(Color.WHITE);
/*    */     
/* 49 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 54 */     return this.sText;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setText(String sText) {
/* 59 */     this.sText = sText;
/*    */     
/*    */     try {
/* 62 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*    */       
/* 64 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 65 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*    */       
/* 67 */       if (getHeight() < this.iTextHeight) {
/* 68 */         setHeight(this.iTextHeight);
/*    */       }
/* 70 */     } catch (Exception ex) {
/* 71 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 77 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 78 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 80 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 81 */     nElements.add(new MenuElement_HoverElement(nData));
/* 82 */     nData.clear();
/*    */     
/* 84 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 88 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */   
/*    */   protected Color getColor2(boolean isActive) {
/* 92 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Advisor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */