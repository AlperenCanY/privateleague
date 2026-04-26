/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ReligionTitle;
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
/*     */ public class ButtonReligion2
/*     */   extends Button
/*     */ {
/*     */   public int religionID;
/*     */   public int imgWidth;
/*     */   public int imgHeight;
/*     */   
/*     */   public ButtonReligion2(int religionID, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  30 */     this.religionID = religionID;
/*  31 */     init((Game.religionManager.getReligion(religionID)).Name, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, iWidth, iHeight, true, true, false, false);
/*     */     
/*  33 */     if (ImageManager.getImage(Images.population).getHeight() < ((Image)Game.religionManager.religionImages.get(religionID)).getHeight()) {
/*  34 */       float fScale = ImageManager.getImage(Images.population).getHeight() / ((Image)Game.religionManager.religionImages.get(religionID)).getHeight();
/*  35 */       this.imgWidth = (int)(((Image)Game.religionManager.religionImages.get(religionID)).getWidth() * fScale);
/*  36 */       this.imgHeight = (int)(((Image)Game.religionManager.religionImages.get(religionID)).getHeight() * fScale);
/*     */     } else {
/*     */       
/*  39 */       this.imgWidth = ((Image)Game.religionManager.religionImages.get(religionID)).getWidth();
/*  40 */       this.imgHeight = ((Image)Game.religionManager.religionImages.get(religionID)).getHeight();
/*     */     } 
/*     */   }
/*     */   
/*     */   public ButtonReligion2(int religionID, int iPosX, int iPosY, int iWidth, int iHeight, boolean x) {
/*  45 */     this.religionID = religionID;
/*  46 */     init((Game.religionManager.getReligion(religionID)).Name, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, iWidth, iHeight, true, true, false, false);
/*     */     
/*  48 */     this.imgWidth = ((Image)Game.religionManager.religionImages.get(religionID)).getWidth();
/*  49 */     this.imgHeight = ((Image)Game.religionManager.religionImages.get(religionID)).getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  55 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  56 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  57 */     oSB.setColor(Color.WHITE);
/*     */     
/*  59 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/*  60 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), getTextHeightBG());
/*     */     
/*  62 */     oSB.setColor(TextIcon2.getColor_gradientFull());
/*  63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), 1);
/*  64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  65 */     oSB.setColor(Color.WHITE);
/*     */     
/*  67 */     if (getIsHovered() || isActive) {
/*  68 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  69 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  70 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  76 */     ((Image)Game.religionManager.religionImages.get(this.religionID)).draw(oSB, getPosX() + getWidth() / 2 - this.imgWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeightBG()) / 2 - this.imgHeight / 2 + iTranslateY, this.imgWidth, this.imgHeight);
/*     */     
/*  78 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.TEXT_HEIGHT / 2 - getTextHeight() / 2 - CFG.PADDING + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public static int getTextHeightBG() {
/*  82 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  87 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  88 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  90 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Religion") + ": ", CFG.FONT_BOLD));
/*  91 */     nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.religionManager.getReligion(this.religionID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  92 */     nData.add(new MenuElement_HoverElement_Type_ReligionTitle(this.religionID, CFG.PADDING, 0));
/*  93 */     nElements.add(new MenuElement_HoverElement(nData));
/*  94 */     nData.clear();
/*     */     
/*  96 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 100 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 105 */     return this.religionID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonReligion2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */