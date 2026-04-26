/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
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
/*     */ public class TextIcon2_HorizontalSplit
/*     */   extends Button
/*     */ {
/*  22 */   public List<String> sLines = new ArrayList<>();
/*  23 */   public int iLineSize = 0;
/*     */   
/*     */   public int imageID;
/*     */   
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*  30 */   public int iY = 0;
/*  31 */   public int maxWidth = 0;
/*     */   
/*     */   public TextIcon2_HorizontalSplit(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int maxWidth) {
/*  34 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  36 */     this.imageID = imageID;
/*     */     
/*  38 */     this.maxIconWidth = maxIconWidth;
/*  39 */     this.maxWidth = maxWidth;
/*     */     
/*  41 */     this.iconWidth = ImageManager.getImage(imageID).getWidth();
/*  42 */     this.iconHeight = ImageManager.getImage(imageID).getHeight();
/*     */     
/*  44 */     String[] words = sText.split(" ");
/*     */     
/*  46 */     int textPosX = 0;
/*  47 */     int maxW = nWidth - getIconBGWidth() - CFG.PADDING * 2;
/*     */     
/*  49 */     String currentLine = "";
/*     */     
/*  51 */     for (int i = 0, iSize = words.length; i < iSize; i++) {
/*  52 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), words[i] + " ");
/*  53 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/*     */       
/*  55 */       textPosX += this.iTextWidth;
/*     */       
/*  57 */       if (textPosX < maxW) {
/*  58 */         currentLine = currentLine + words[i] + " ";
/*     */       } else {
/*     */         
/*  61 */         this.sLines.add(currentLine);
/*     */         
/*  63 */         currentLine = words[i] + " ";
/*  64 */         textPosX = this.iTextWidth;
/*     */       } 
/*     */     } 
/*     */     
/*  68 */     if (currentLine.length() > 0) {
/*  69 */       this.sLines.add(currentLine);
/*     */     }
/*     */     
/*  72 */     if (this.sLines.size() > 0 && ((String)this.sLines.get(0)).length() > 0) {
/*  73 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(0));
/*  74 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */     } 
/*     */     
/*  77 */     this.iLineSize = Math.min(3, this.sLines.size());
/*     */     
/*  79 */     setHeight(Math.max(getHeight(), CFG.PADDING * 3 + this.iTextHeight * this.iLineSize + CFG.PADDING * 2 * (this.iLineSize - 1)));
/*     */     
/*  81 */     this.iY = getHeight() / 2 - (this.iTextHeight * this.iLineSize + CFG.PADDING * 2 * (this.iLineSize - 1)) / 2;
/*     */   }
/*     */   
/*     */   public int getIconBGWidth() {
/*  85 */     return this.maxIconWidth + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  90 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/*  91 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxWidth, getHeight(), 1.0F);
/*  92 */     oSB.setColor(Color.WHITE);
/*     */     
/*  94 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/*  95 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getIconBGWidth(), getHeight(), 1.0F);
/*  96 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     oSB.setColor(getColor_gradientXY());
/*     */     
/* 108 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, this.maxWidth, 1);
/*     */     
/* 110 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 111 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, this.maxWidth, 1);
/* 112 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Color getColor_gradientXY() {
/* 117 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 121 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 126 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */ 
/*     */ 
/*     */     
/* 130 */     for (int i = 0; i < this.iLineSize; i++) {
/* 131 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sLines.get(i), getPosX() + getIconBGWidth() + CFG.PADDING * 2 + iTranslateX, getPosY() + this.iY + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, getColor(isActive));
/*     */     }
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 136 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 141 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 146 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 147 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 149 */     String tText = "";
/*     */     
/* 151 */     for (int i = 0; i < this.sLines.size(); i++) {
/* 152 */       tText = tText + (String)this.sLines.get(i);
/*     */     }
/*     */     
/* 155 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(tText, "", this.imageID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 156 */     nElements.add(new MenuElement_HoverElement(nData));
/* 157 */     nData.clear();
/*     */     
/* 159 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_HorizontalSplit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */