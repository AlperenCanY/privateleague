/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class Text_TitleBlue
/*     */   extends Text_Static
/*     */ {
/*     */   public Text_TitleBlue(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  16 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  18 */     this.fontID = CFG.FONT_BOLD;
/*     */     
/*  20 */     this.iTextPositionX = iTextPositionX;
/*  21 */     setPosX(iPosX);
/*  22 */     setPosY(iPosY);
/*  23 */     setWidth(iWidth);
/*  24 */     setHeight(iHeight);
/*     */     
/*  26 */     setText(sText);
/*     */     
/*  28 */     updateTextPosition();
/*     */   }
/*     */   
/*     */   public Text_TitleBlue(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int fontID) {
/*  32 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  34 */     this.fontID = fontID;
/*     */     
/*  36 */     this.iTextPositionX = iTextPositionX;
/*  37 */     setPosX(iPosX);
/*  38 */     setPosY(iPosY);
/*  39 */     setWidth(iWidth);
/*  40 */     setHeight(iHeight);
/*     */     
/*  42 */     setText(sText);
/*     */     
/*  44 */     int tWMax = 0;
/*  45 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/*  46 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */     
/*  49 */     updateTextPosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  54 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/*  55 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  56 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/*  57 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  58 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/*  59 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  61 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*  62 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */ 
/*     */     
/*  65 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/*  66 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*  67 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*     */     
/*  69 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  70 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  71 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  73 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/*  74 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*     */     
/*  76 */     drawLines(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */     
/*  78 */     oSB.setColor(Color.WHITE);
/*     */     
/*  80 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  84 */     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.35F));
/*     */     
/*  86 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth() / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1, true, false);
/*  87 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() / 2 + getTextWidth() / 2 + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth() / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  92 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/*  97 */     this.sText = sText;
/*     */     
/*     */     try {
/* 100 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 102 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 103 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */       
/* 105 */       if (getHeight() < this.iTextHeight) {
/* 106 */         setHeight(this.iTextHeight);
/*     */       }
/* 108 */     } catch (Exception ex) {
/* 109 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_TitleBlue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */