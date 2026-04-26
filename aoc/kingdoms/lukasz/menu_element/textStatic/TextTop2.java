/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class TextTop2
/*     */   extends MenuElement
/*     */ {
/*  16 */   public String sText = null;
/*     */   
/*  18 */   public int iTextWidth = -1;
/*  19 */   public int iTextHeight = -1;
/*     */ 
/*     */   
/*     */   public int iTextPosX;
/*     */   
/*     */   public int imageID;
/*     */ 
/*     */   
/*     */   public TextTop2(int imageID, String sText, int iPosX, int iPosY) {
/*  28 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  30 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*  31 */     this.imageID = imageID;
/*     */     
/*  33 */     setPosX(iPosX);
/*  34 */     setPosY(iPosY);
/*     */     
/*  36 */     setHeight(CFG.TEXT_HEIGHT * 2 + CFG.PADDING * 3);
/*     */     
/*  38 */     setText(sText);
/*     */     
/*  40 */     this.iTextPosX = TextTop.EXTRA_WIDTH_BOX_PADDING + ImageManager.getImage(imageID).getWidth() + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  47 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*     */ 
/*     */ 
/*     */     
/*  51 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  53 */     oSB.setColor(Color.WHITE);
/*     */     
/*  55 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + TextTop.EXTRA_WIDTH_BOX_PADDING + iTranslateX, getPosY() + (getHeight() - ImageManager.getImage(this.imageID).getHeight()) / 2 + iTranslateY);
/*     */     
/*  57 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.iTextPosX + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  62 */     return isActive ? new Color(0.56F, 0.56F, 0.56F, 1.0F) : (getClickable() ? (getIsHovered() ? new Color(0.68F, 0.68F, 0.68F, 1.0F) : new Color(0.82F, 0.82F, 0.82F, 1.0F)) : new Color(0.78F, 0.78F, 0.78F, 0.7F));
/*     */   }
/*     */   
/*     */   protected Color getColor2(boolean isActive) {
/*  66 */     return getColor(isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getText() {
/*  73 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/*  78 */     this.sText = sText;
/*     */     
/*     */     try {
/*  81 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/*  83 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/*  84 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */       
/*  86 */       if (getWidth() < this.iTextWidth + extraWidth()) {
/*  87 */         setWidth(this.iTextWidth + extraWidth());
/*     */       }
/*     */     }
/*  90 */     catch (NullPointerException ex) {
/*  91 */       CFG.exceptionStack(ex);
/*  92 */     } catch (IndexOutOfBoundsException ex) {
/*  93 */       CFG.exceptionStack(ex);
/*  94 */     } catch (IllegalArgumentException ex) {
/*  95 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   public final void setWidthOfButton() {
/*  99 */     setWidth(extraWidth());
/*     */   }
/*     */   
/*     */   public final int extraWidth() {
/* 103 */     return ImageManager.getImage(this.imageID).getWidth() + CFG.PADDING * 2 + TextTop.EXTRA_WIDTH_BOX_PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextWidth() {
/* 108 */     return this.iTextWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 113 */     return this.iTextHeight;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */