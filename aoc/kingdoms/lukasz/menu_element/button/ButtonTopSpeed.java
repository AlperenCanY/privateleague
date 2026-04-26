/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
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
/*     */ public class ButtonTopSpeed
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   
/*     */   public ButtonTopSpeed(int imageID, int iPosY, int nHeight) {
/*  27 */     this.imageID = imageID;
/*     */     
/*  29 */     init(this.sText, 0, this.iTextPositionX, 0, iPosY, CFG.isDesktop() ? (nHeight * 4 / 5) : nHeight, nHeight, true, true, false, false);
/*     */   }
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
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  48 */     if (getIsHovered() || isActive) {
/*  49 */       oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.5F));
/*     */       
/*  51 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  52 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */       
/*  54 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  60 */     oSB.setColor(getColor(isActive));
/*  61 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY);
/*  62 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static int getPaddingX() {
/*  66 */     return CFG.PADDING * 4;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  71 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  76 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  77 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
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
/*  89 */     if (this.imageID == Images.minus) {
/*  90 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DecreaseSpeed"), Colors.HOVER_GOLD));
/*     */     } else {
/*     */       
/*  93 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("IncreaseSpeed"), Colors.HOVER_GOLD));
/*     */     } 
/*     */     
/*  96 */     nElements.add(new MenuElement_HoverElement(nData));
/*  97 */     nData.clear();
/*     */ 
/*     */     
/* 100 */     if (CFG.isDesktop()) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 105 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL));
/* 106 */       nData.add(new MenuElement_HoverElement_Type_Text((this.imageID == Images.minus) ? "-" : "+", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 107 */       nElements.add(new MenuElement_HoverElement(nData));
/* 108 */       nData.clear();
/*     */     } 
/*     */     
/* 111 */     this.menuElementHover = new MenuElement_Hover(nElements, !CFG.isDesktop());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonTopSpeed.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */