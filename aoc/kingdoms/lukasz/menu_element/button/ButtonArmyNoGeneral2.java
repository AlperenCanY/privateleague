/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonArmyNoGeneral2
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   public boolean canAssign;
/*     */   
/*     */   public ButtonArmyNoGeneral2(String sName, int iCivID, int iPosX, int iPosY, boolean canAssign) {
/*  31 */     init(sName, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.generalFrameBattle).getWidth(), getButtonHeight(), true, true, false, false);
/*  32 */     this.iCivID = iCivID;
/*  33 */     this.canAssign = canAssign;
/*     */     
/*  35 */     int tWMax = 0;
/*  36 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/*  37 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  43 */     if (getIsHovered() || isActive) {
/*  44 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrameBattle).getWidth(), ImageManager.getImage(Images.generalFrameBattle).getHeight());
/*     */     }
/*     */     
/*  47 */     Game.generalManager.noGeneral.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrameBattle).getWidth(), ImageManager.getImage(Images.generalFrameBattle).getHeight());
/*     */     
/*  49 */     ImageManager.getImage(Images.generalFrameBattle).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  51 */     if (getIsHovered() || isActive) {
/*  52 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  53 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrameBattle).getWidth(), ImageManager.getImage(Images.generalFrameBattle).getHeight(), 1.0F);
/*  54 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  57 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  58 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + iTranslateY, getWidth(), getStatsHeight());
/*  59 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + iTranslateY, getWidth(), getStatsHeight(), false, true);
/*  60 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + iTranslateY, 1, getStatsHeight());
/*  61 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - 1 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + iTranslateY, 1, getStatsHeight());
/*  62 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  67 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + CFG.PADDING + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public static int getStatsHeight() {
/*  71 */     return CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  75 */     return ImageManager.getImage(Images.generalFrameBattle).getHeight() + getStatsHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  81 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  82 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  84 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoGeneral"), CFG.FONT_BOLD));
/*  85 */     if (this.iCivID < 0) {
/*  86 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.rebelsFlag, CFG.PADDING, 0));
/*     */     } else {
/*  88 */       nData.add(new MenuElement_HoverElement_Type_FlagTitle(this.iCivID, CFG.PADDING, 0));
/*     */     } 
/*  90 */     nElements.add(new MenuElement_HoverElement(nData));
/*  91 */     nData.clear();
/*     */     
/*  93 */     if (this.canAssign) {
/*  94 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/*  95 */       nElements.add(new MenuElement_HoverElement(nData));
/*  96 */       nData.clear();
/*     */       
/*  98 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SelectGeneralToRecruit"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  99 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.general, CFG.PADDING, 0));
/* 100 */       nElements.add(new MenuElement_HoverElement(nData));
/* 101 */       nData.clear();
/*     */       
/* 103 */       this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */     } else {
/*     */       
/* 106 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyNoGeneral2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */