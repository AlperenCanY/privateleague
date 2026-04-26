/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Text_Desc3
/*     */   extends Text_Static
/*     */ {
/*  20 */   public List<String> sLines = new ArrayList<>();
/*  21 */   public int iLineSize = 0;
/*     */   
/*     */   public Text_Desc3(String sText, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  24 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  26 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*     */     
/*  28 */     this.iTextPositionX = 0;
/*  29 */     setPosX(iPosX);
/*  30 */     setPosY(iPosY);
/*  31 */     setWidth(iWidth);
/*     */     
/*  33 */     updateTextPosition();
/*     */     
/*  35 */     String[] words = sText.split(" ");
/*     */     
/*  37 */     int textPosX = 0;
/*  38 */     int maxW = iWidth - getPadding() * 2;
/*     */     
/*  40 */     String currentLine = "";
/*     */     int i, iSize;
/*  42 */     for (i = 0, iSize = words.length; i < iSize; i++) {
/*  43 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), words[i] + " ");
/*  44 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/*     */       
/*  46 */       textPosX += this.iTextWidth;
/*     */       
/*  48 */       if (textPosX < maxW) {
/*  49 */         currentLine = currentLine + words[i] + " ";
/*     */       } else {
/*     */         
/*  52 */         if (currentLine.length() > 0) {
/*  53 */           this.sLines.add(currentLine);
/*     */         }
/*     */         
/*  56 */         currentLine = words[i] + " ";
/*  57 */         textPosX = this.iTextWidth;
/*     */       } 
/*     */     } 
/*     */     
/*  61 */     if (currentLine.length() > 0) {
/*  62 */       this.sLines.add(currentLine);
/*     */     }
/*     */     
/*  65 */     if (this.sLines.size() > 0 && ((String)this.sLines.get(0)).length() > 0) {
/*  66 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(0));
/*  67 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */     } else {
/*     */       
/*  70 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/*  72 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), "ABC");
/*  73 */       this.iTextHeight = (int)glyphLayout.height;
/*     */     } 
/*     */     
/*  76 */     this.iLineSize = this.sLines.size();
/*     */     
/*  78 */     for (i = 0; i < this.iLineSize; i++) {
/*  79 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/*  81 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(i));
/*  82 */       if (glyphLayout.width > getWidth()) {
/*  83 */         setWidth((int)glyphLayout.width);
/*     */       }
/*     */     } 
/*     */     
/*  87 */     setHeight(Math.max(iHeight, this.iTextHeight * this.sLines.size() + (this.sLines.size() - 1) * CFG.PADDING * 2 + getPaddingY() * 2));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  92 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  93 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 0.8F);
/*     */     
/*  95 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.175F));
/*  96 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  98 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.3F));
/*  99 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*     */     
/* 101 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
/* 102 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 103 */     oSB.setColor(Color.WHITE);
/*     */     
/* 105 */     int paddingY = (getHeight() - this.iTextHeight * this.sLines.size() + (this.sLines.size() - 1) * CFG.PADDING * 2) / 2;
/*     */     
/* 107 */     for (int i = 0; i < this.iLineSize; i++) {
/* 108 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sLines.get(i), getPosX() + getPadding() + iTranslateX, getPosY() + paddingY + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, getColor(isActive));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 113 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 117 */     if (isActive) {
/* 118 */       return Colors.BUTTON_TEXT_ACTIVE;
/*     */     }
/* 120 */     if (getIsHovered()) {
/* 121 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 124 */     return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */   
/*     */   public final int getPadding() {
/* 128 */     return CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public final int getPaddingY() {
/* 132 */     return CFG.PADDING * 3;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Desc3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */