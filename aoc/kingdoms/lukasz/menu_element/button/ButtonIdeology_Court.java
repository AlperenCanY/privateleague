/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonIdeology_Court
/*     */   extends Button
/*     */ {
/*     */   public int ideologyID;
/*     */   public int imgWidth;
/*     */   public int imgHeight;
/*     */   
/*     */   public ButtonIdeology_Court(int ideologyID, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  29 */     this.ideologyID = ideologyID;
/*     */     
/*  31 */     init((Game.ideologiesManager.getIdeology(ideologyID)).Name, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, iWidth, iHeight, true, true, false, false);
/*     */     
/*  33 */     if (ImageManager.getImage(Images.population).getHeight() < ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight()) {
/*  34 */       float fScale = ImageManager.getImage(Images.population).getHeight() / ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight();
/*  35 */       this.imgWidth = (int)(((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getWidth() * fScale);
/*  36 */       this.imgHeight = (int)(((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight() * fScale);
/*     */     } else {
/*     */       
/*  39 */       this.imgWidth = ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getWidth();
/*  40 */       this.imgHeight = ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight();
/*     */     } 
/*     */     
/*  43 */     int tWMax = 0;
/*  44 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/*  45 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  51 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  52 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  54 */     oSB.setColor(Color.WHITE);
/*     */     
/*  56 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/*  57 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), getTextHeightBG());
/*     */     
/*  59 */     oSB.setColor(new Color((TextIcon2.getColor_gradientFull()).r, (TextIcon2.getColor_gradientFull()).g, (TextIcon2.getColor_gradientFull()).b, 0.9F));
/*  60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), 1);
/*  61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  62 */     oSB.setColor(Color.WHITE);
/*     */     
/*  64 */     if (getIsHovered() || isActive) {
/*  65 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  66 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  67 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  73 */     ((Image)Game.ideologiesManager.ideologiesImages.get(this.ideologyID)).draw(oSB, getPosX() + getWidth() / 2 - this.imgWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeightBG()) / 2 - this.imgHeight / 2 + iTranslateY, this.imgWidth, this.imgHeight);
/*     */     
/*  75 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - getTextHeightBG() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public static int getTextHeightBG() {
/*  79 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  84 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  85 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  87 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Government") + ": ", CFG.FONT_BOLD));
/*  88 */     nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.ideologiesManager.getIdeology(this.ideologyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  89 */     nElements.add(new MenuElement_HoverElement(nData));
/*  90 */     nData.clear();
/*     */     
/*  92 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  96 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 101 */     return this.ideologyID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonIdeology_Court.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */