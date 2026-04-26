/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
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
/*     */ public class ButtonStatsRectIMG_Rank
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*  28 */   protected static long lTimeAnimation = 0L;
/*  29 */   protected static int animationState = 0;
/*     */   
/*     */   public ButtonStatsRectIMG_Rank(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/*  32 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  34 */     this.imageID = imageID;
/*     */     
/*  36 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  38 */     float iconScale = getImageScale(imageID) * 1.3F;
/*  39 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  40 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  45 */     iTranslateX = getPosX() + iTranslateX;
/*  46 */     iTranslateY = getPosY() + iTranslateY;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  56 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.65F));
/*  57 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  62 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  63 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  66 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  67 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  68 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY + getHeight() - CFG.PADDING * 2, getWidth(), CFG.PADDING * 2);
/*     */     
/*  70 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  71 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, iTranslateX, iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  73 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  74 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 1, getWidth(), 1);
/*  75 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), 1);
/*     */     
/*  77 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/*  78 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 2, getWidth(), 1);
/*  79 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + 1, getWidth(), 1);
/*     */ 
/*     */     
/*  82 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  83 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 1, getWidth(), 1);
/*  84 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), 1);
/*     */     
/*  86 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  87 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 2, getWidth(), 1);
/*  88 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + 1, getWidth(), 1);
/*     */     
/*  90 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  91 */       if (animationState == 0) {
/*  92 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  94 */         oSB.setColor(ButtonGame.getColorLine());
/*  95 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING, iTranslateY + 1, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  96 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING, iTranslateY + getHeight() - 2, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  98 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  99 */           animationState++;
/* 100 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 104 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 106 */         oSB.setColor(ButtonGame.getColorLine());
/* 107 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc), iTranslateY + 1, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 108 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc), iTranslateY + getHeight() - 2, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 110 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 111 */           animationState = 0;
/* 112 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 116 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 119 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 123 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 128 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/* 130 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 134 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 139 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 144 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 145 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 147 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationRank") + ": ", getText(), this.imageID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 148 */     nElements.add(new MenuElement_HoverElement(nData));
/* 149 */     nData.clear();
/*     */     
/* 151 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 156 */     super.setIsHovered(isHovered);
/*     */     
/* 158 */     lTimeAnimation = CFG.currentTimeMillis;
/* 159 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Rank.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */