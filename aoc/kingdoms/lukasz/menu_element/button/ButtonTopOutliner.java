/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Touch;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_Right;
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
/*     */ public class ButtonTopOutliner
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   
/*     */   public ButtonTopOutliner(int iPosY, int nHeight) {
/*  30 */     this.imageID = Images.outliner;
/*     */     
/*  32 */     init(this.sText, 0, this.iTextPositionX, 0, iPosY, ImageManager.getImage(this.imageID).getWidth() + getPaddingX(), nHeight, true, true, false, false);
/*     */   }
/*     */   
/*     */   public ButtonTopOutliner(int iPosX, int iPosY, int nHeight, int imageID) {
/*  36 */     this.imageID = imageID;
/*     */     
/*  38 */     init(this.sText, 0, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(imageID).getWidth() + getPaddingX(), nHeight, true, true, false, false);
/*     */   }
/*     */   
/*     */   public ButtonTopOutliner(int iPosX, int iPosY, int nWidth, int nHeight, int imageID) {
/*  42 */     this.imageID = imageID;
/*     */     
/*  44 */     init(this.sText, 0, this.iTextPositionX, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  49 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.1F));
/*  50 */     Images.gradientFull.draw(oSB, getPosX() + InGame.outlinerExtraX + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), getHeight() - 2);
/*     */     
/*  52 */     Images.gradientXY.draw(oSB, getPosX() + InGame.outlinerExtraX + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), getHeight() - 2);
/*  53 */     Images.gradientXY.draw(oSB, getPosX() + InGame.outlinerExtraX + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), getHeight() - 2, false, true);
/*  54 */     oSB.setColor(Color.WHITE);
/*     */     
/*  56 */     if (getIsHovered() || isActive) {
/*  57 */       oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.5F));
/*     */       
/*  59 */       Images.gradientXY.draw(oSB, getPosX() + InGame.outlinerExtraX + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*  60 */       Images.gradientXY.draw(oSB, getPosX() + InGame.outlinerExtraX + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING);
/*     */       
/*  62 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  68 */     if (!CFG.isDesktop()) {
/*  69 */       if (Touch.selectArmiesMode) {
/*  70 */         oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.15F));
/*     */       } else {
/*     */         
/*  73 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.075F));
/*     */       } 
/*     */       
/*  76 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY, ImageManager.getImage(this.imageID).getHeight(), ImageManager.getImage(this.imageID).getHeight());
/*     */       
/*  78 */       if (Touch.selectArmiesMode) {
/*  79 */         oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.375F));
/*     */       } else {
/*     */         
/*  82 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.275F));
/*     */       } 
/*     */       
/*  85 */       Renderer.drawBox2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY, ImageManager.getImage(this.imageID).getHeight(), ImageManager.getImage(this.imageID).getHeight(), 1.0F);
/*     */     } else {
/*     */       
/*  88 */       oSB.setColor(getColor(isActive));
/*  89 */       ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 + InGame.outlinerExtraX - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY);
/*     */     } 
/*     */     
/*  92 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static int getPaddingX() {
/*  96 */     return CFG.PADDING * 4;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 101 */     return Colors.getColorTopStats_Outliner(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 106 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 107 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 109 */     if (!CFG.isDesktop()) {
/* 110 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SelectMoreThanOneArmy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */     } else {
/*     */       
/* 113 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(InGame_Right.outlinerInView ? Game.lang.get("HidePinned") : Game.lang.get("ShowPinned"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */     } 
/* 115 */     nElements.add(new MenuElement_HoverElement(nData));
/* 116 */     nData.clear();
/*     */     
/* 118 */     this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonTopOutliner.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */