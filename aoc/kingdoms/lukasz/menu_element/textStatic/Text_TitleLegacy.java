/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Text_TitleLegacy
/*     */   extends Text_Static
/*     */ {
/*     */   public String sUnlocked;
/*  26 */   public int iUnlockedWidth = 0;
/*     */   
/*     */   public Text_TitleLegacy(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, String sUnlocked) {
/*  29 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  31 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*     */     
/*  33 */     this.sUnlocked = sUnlocked;
/*  34 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sUnlocked);
/*  35 */     this.iUnlockedWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  37 */     this.iTextPositionX = iTextPositionX;
/*  38 */     setPosX(iPosX);
/*  39 */     setPosY(iPosY);
/*  40 */     setWidth(iWidth);
/*  41 */     setHeight(iHeight);
/*     */     
/*  43 */     setText(sText);
/*     */     
/*  45 */     updateTextPosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  50 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/*  51 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  52 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/*  53 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  54 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/*  55 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  57 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*  58 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*  60 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/*  61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*  62 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*     */     
/*  64 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  65 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  66 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  68 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/*  69 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*     */     
/*  71 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  74 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + CFG.BUTTON_WIDTH / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, getColor(isActive));
/*     */     
/*  76 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sUnlocked, getPosX() + getWidth() - CFG.BUTTON_WIDTH / 2 - this.iUnlockedWidth + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  81 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  86 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  87 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  89 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  90 */     nElements.add(new MenuElement_HoverElement(nData));
/*  91 */     nData.clear();
/*     */     
/*  93 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Unlocked") + ": ", CFG.FONT_REGULAR_SMALL));
/*  94 */     nData.add(new MenuElement_HoverElement_Type_Text(this.sUnlocked, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  95 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/*  96 */     nElements.add(new MenuElement_HoverElement(nData));
/*  97 */     nData.clear();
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
/* 114 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_TitleLegacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */