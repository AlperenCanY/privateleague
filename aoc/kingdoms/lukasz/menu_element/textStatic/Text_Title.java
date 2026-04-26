/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class Text_Title
/*     */   extends Text_Static
/*     */ {
/*     */   public Text_Title(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  17 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  19 */     this.fontID = CFG.FONT_BOLD;
/*     */     
/*  21 */     this.iTextPositionX = iTextPositionX;
/*  22 */     setPosX(iPosX);
/*  23 */     setPosY(iPosY);
/*  24 */     setWidth(iWidth);
/*  25 */     setHeight(iHeight);
/*     */     
/*  27 */     setText(sText);
/*     */     
/*  29 */     updateTextPosition();
/*     */     
/*  31 */     int tWMax = 0;
/*  32 */     while (this.iTextWidth > getWidth() - ((iTextPositionX > 0) ? iTextPositionX : 0) && getText().length() > 5 && ++tWMax < 100) {
/*  33 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */   
/*     */   public Text_Title(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int fontID) {
/*  38 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  40 */     this.fontID = fontID;
/*     */     
/*  42 */     this.iTextPositionX = iTextPositionX;
/*  43 */     setPosX(iPosX);
/*  44 */     setPosY(iPosY);
/*  45 */     setWidth(iWidth);
/*  46 */     setHeight(iHeight);
/*     */     
/*  48 */     setText(sText);
/*     */     
/*  50 */     updateTextPosition();
/*     */     
/*  52 */     int tWMax = 0;
/*  53 */     while (this.iTextWidth > getWidth() - ((iTextPositionX > 0) ? iTextPositionX : 0) && getText().length() > 5 && ++tWMax < 100) {
/*  54 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  60 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.9F));
/*  61 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  62 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER.r, Colors.COLOR_GRADIENT_OVER.g, Colors.COLOR_GRADIENT_OVER.b, 0.5F));
/*  63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  64 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER.r, Colors.COLOR_GRADIENT_OVER.g, Colors.COLOR_GRADIENT_OVER.b, 0.75F));
/*  65 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  67 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  68 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */ 
/*     */     
/*  71 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER.r, Colors.COLOR_GRADIENT_OVER.g, Colors.COLOR_GRADIENT_OVER.b, 1.0F));
/*  72 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*  73 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*     */     
/*  75 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  76 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  77 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  79 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/*  80 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*     */ 
/*     */     
/*  83 */     drawLines(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */     
/*  85 */     oSB.setColor(Color.WHITE);
/*     */     
/*  87 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  91 */     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.45F));
/*     */     
/*  93 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth() / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1, true, false);
/*  94 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() / 2 + getTextWidth() / 2 + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth() / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  99 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 104 */     this.sText = sText;
/*     */     
/*     */     try {
/* 107 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/* 109 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 111 */       this.iTextWidth = (int)glyphLayout.width;
/* 112 */       this.iTextHeight = (int)glyphLayout.height;
/*     */       
/* 114 */       if (getHeight() < this.iTextHeight) {
/* 115 */         setHeight(this.iTextHeight);
/*     */       }
/* 117 */     } catch (Exception ex) {
/* 118 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Title.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */