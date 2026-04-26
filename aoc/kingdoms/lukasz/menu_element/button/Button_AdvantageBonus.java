/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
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
/*     */ public class Button_AdvantageBonus
/*     */   extends Button
/*     */ {
/*     */   public String sText2;
/*     */   public int iTextBonusW;
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*     */   public boolean unlocked;
/*     */   
/*     */   public Button_AdvantageBonus(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, boolean unlocked) {
/*  33 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  35 */     this.imageID = imageID;
/*  36 */     this.unlocked = unlocked;
/*     */     
/*  38 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  40 */     float iconScale = getImageScale(imageID) * 1.2F;
/*  41 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  42 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  44 */     this.sText2 = sText2;
/*  45 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), sText2);
/*  46 */     this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  51 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.3F));
/*  52 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  53 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.65F));
/*  54 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2);
/*     */     
/*  56 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  57 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*  58 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/*  59 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2, false, true);
/*     */     
/*  61 */     if (this.unlocked) {
/*  62 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.35F));
/*  63 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2);
/*  64 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2);
/*     */       
/*  66 */       if (getIsHovered() || isActive) {
/*  67 */         oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.35F));
/*  68 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2);
/*     */       }
/*     */     
/*     */     }
/*  72 */     else if (getIsHovered() || isActive) {
/*  73 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/*  74 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2, false, true);
/*     */     } 
/*     */ 
/*     */     
/*  78 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/*  79 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*  80 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 - 2 + iTranslateY, getWidth(), 1);
/*  81 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*     */     
/*  83 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*  84 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*  85 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*     */     
/*  87 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  88 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  89 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 - 1 + iTranslateY, getWidth(), 1);
/*  90 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  92 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  93 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth(), CFG.PADDING);
/*  94 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  95 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */     
/*  97 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 101 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 106 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - (this.iTextBonusW + this.iconWidth + CFG.PADDING) / 2 + this.iTextBonusW + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 + getHeight() / 4 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 111 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + getHeight() / 4 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/* 112 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD, this.sText2, getPosX() + getWidth() / 2 - (this.iTextBonusW + this.iconWidth + CFG.PADDING) / 2 + iTranslateX, getPosY() + getHeight() / 2 + getHeight() / 4 - this.iTextHeight / 2 + iTranslateY, getColorBonus());
/*     */   }
/*     */   
/*     */   public Color getColorBonus() {
/* 116 */     return getIsHovered() ? Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER : Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */   }
/*     */   
/*     */   public final float getImageScale(int iImageID) {
/* 120 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 125 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 126 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 128 */     nData.add(new MenuElement_HoverElement_Type_Text(getText() + ": ", CFG.FONT_BOLD));
/* 129 */     nData.add(new MenuElement_HoverElement_Type_Text(this.sText2, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 130 */     nData.add(new MenuElement_HoverElement_Type_Image(this.imageID, CFG.PADDING, 0));
/* 131 */     nElements.add(new MenuElement_HoverElement(nData));
/* 132 */     nData.clear();
/*     */     
/* 134 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 138 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_AdvantageBonus.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */