/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusReligion;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonStatsRectIMG_Religion
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   public int id;
/*     */   
/*     */   public ButtonStatsRectIMG_Religion(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id) {
/*  32 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  34 */     this.imageID = imageID;
/*  35 */     this.id = id;
/*     */     
/*  37 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  39 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  40 */     this.iconWidth = (int)(((Image)Game.religionManager.religionImages.get(imageID)).getWidth() * iconScale);
/*  41 */     this.iconHeight = (int)(((Image)Game.religionManager.religionImages.get(imageID)).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  46 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  47 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  48 */     oSB.setColor(Color.WHITE);
/*     */     
/*  50 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/*  51 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*  52 */     oSB.setColor(Color.WHITE);
/*     */     
/*     */     try {
/*  55 */       if ((Game.getProvince(this.id)).religionConversion != null) {
/*  56 */         oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  57 */         Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */         
/*  59 */         oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  60 */         Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * (1.0F - (Game.getProvince(this.id)).religionConversion.daysLeft / (Game.getProvince(this.id)).religionConversion.investTime)), getHeight(), getWidth());
/*  61 */         oSB.setColor(Color.WHITE);
/*     */         
/*  63 */         oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.2F));
/*  64 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  65 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*  67 */     } catch (Exception ex) {
/*  68 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  73 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  78 */     ((Image)Game.religionManager.religionImages.get(this.imageID)).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/*  80 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/*  84 */     return CFG.TEXT_HEIGHT / ((Image)Game.religionManager.religionImages.get(iImageID)).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  89 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/*  95 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 100 */     return this.imageID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 105 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 106 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 108 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion(Game.lang.get("Religion") + ": ", (Game.religionManager.getReligion(this.imageID)).Name, this.imageID, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 109 */     nElements.add(new MenuElement_HoverElement(nData));
/* 110 */     nData.clear();
/*     */     
/* 112 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Religion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */