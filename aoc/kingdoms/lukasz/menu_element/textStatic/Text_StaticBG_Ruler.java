/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_Ruler
/*     */   extends Text_Static
/*     */ {
/*     */   public String sText2;
/*     */   public int iText2Width;
/*     */   
/*     */   public Text_StaticBG_Ruler(String sText, String sText2, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  28 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  30 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*  31 */     this.iTextPositionX = CFG.PADDING * 2;
/*  32 */     setPosX(iPosX);
/*  33 */     setPosY(iPosY);
/*  34 */     setWidth(iWidth);
/*  35 */     setHeight(iHeight);
/*     */     
/*  37 */     this.sText2 = sText2;
/*     */     
/*  39 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText2);
/*     */     
/*  41 */     this.iText2Width = (int)Renderer.glyphLayout.width;
/*     */     
/*  43 */     setText(sText);
/*  44 */     updateTextPosition();
/*     */     
/*  46 */     int tWMax = 0;
/*  47 */     while (this.iTextWidth > getWidth() - this.iText2Width - CFG.PADDING && getText().length() > 5 && ++tWMax < 100) {
/*  48 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  54 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  55 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  57 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/*  58 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - CFG.PADDING * 4 - this.iText2Width + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 4 + this.iText2Width, getHeight(), 1.0F);
/*  59 */     oSB.setColor(Color.WHITE);
/*     */     
/*  61 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.4F));
/*  62 */     Images.gradientXY.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 4 - this.iText2Width + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 4 + this.iText2Width, getHeight() / 2, false, true);
/*  63 */     Images.gradientXY.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 4 - this.iText2Width + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, CFG.PADDING * 4 + this.iText2Width, getHeight() / 2, false, false);
/*     */     
/*  65 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 4 - this.iText2Width + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, CFG.PADDING * 4 + this.iText2Width, 1);
/*  66 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 4 - this.iText2Width + iTranslateX, getPosY() + 1 + iTranslateY, CFG.PADDING * 4 + this.iText2Width, 1);
/*  67 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*  68 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 4 - this.iText2Width + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 4 + this.iText2Width, 1);
/*  69 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 4 - this.iText2Width + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, CFG.PADDING * 4 + this.iText2Width, 1);
/*  70 */     oSB.setColor(Color.WHITE);
/*     */     
/*  72 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*  73 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText2, getPosX() + getWidth() - CFG.PADDING * 2 - this.iText2Width + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor2(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/*  78 */     this.sText = sText;
/*     */     
/*     */     try {
/*  81 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/*  83 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/*  84 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */       
/*  86 */       if (getHeight() < this.iTextHeight) {
/*  87 */         setHeight(this.iTextHeight);
/*     */       }
/*  89 */     } catch (Exception ex) {
/*  90 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  96 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  97 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  99 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 100 */     nElements.add(new MenuElement_HoverElement(nData));
/* 101 */     nData.clear();
/*     */     
/* 103 */     nData.add(new MenuElement_HoverElement_Type_Text(this.sText2, CFG.FONT_REGULAR_SMALL));
/* 104 */     nElements.add(new MenuElement_HoverElement(nData));
/* 105 */     nData.clear();
/*     */     
/* 107 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 111 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   protected Color getColor2(boolean isActive) {
/* 115 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Ruler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */