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
/*     */ public class Text_Desc
/*     */   extends Text_Static
/*     */ {
/*  20 */   public List<String> sLines = new ArrayList<>();
/*  21 */   public int iLineSize = 0;
/*     */   
/*     */   public Text_Desc(String sText, int iPosX, int iPosY, int iWidth) {
/*  24 */     init(sText, iPosX, iPosY, iWidth, CFG.FONT_REGULAR_SMALL);
/*     */   }
/*     */   
/*     */   public Text_Desc(String sText, int iPosX, int iPosY, int iWidth, int nFontID) {
/*  28 */     init(sText, iPosX, iPosY, iWidth, nFontID);
/*     */   }
/*     */   
/*     */   public void init(String sText, int iPosX, int iPosY, int iWidth, int nFontID) {
/*  32 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  34 */     this.fontID = nFontID;
/*     */     
/*  36 */     this.iTextPositionX = 0;
/*  37 */     setPosX(iPosX);
/*  38 */     setPosY(iPosY);
/*  39 */     setWidth(iWidth);
/*     */     
/*  41 */     updateTextPosition();
/*     */     
/*  43 */     String[] words = sText.split(" ");
/*     */     
/*  45 */     int textPosX = 0;
/*  46 */     int maxW = iWidth - getPadding() * 2;
/*     */     
/*  48 */     String currentLine = "";
/*     */     int i, iSize;
/*  50 */     for (i = 0, iSize = words.length; i < iSize; i++) {
/*  51 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/*  53 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), words[i] + " ");
/*  54 */       this.iTextWidth = (int)glyphLayout.width;
/*     */       
/*  56 */       textPosX += this.iTextWidth;
/*     */       
/*  58 */       if (textPosX < maxW) {
/*  59 */         currentLine = currentLine + words[i] + " ";
/*     */       } else {
/*     */         
/*  62 */         if (currentLine.length() > 0) {
/*  63 */           this.sLines.add(currentLine);
/*     */         }
/*     */         
/*  66 */         currentLine = words[i] + " ";
/*  67 */         textPosX = this.iTextWidth;
/*     */       } 
/*     */     } 
/*     */     
/*  71 */     if (currentLine.length() > 0) {
/*  72 */       this.sLines.add(currentLine);
/*     */     }
/*     */     
/*  75 */     if (this.sLines.size() > 0 && ((String)this.sLines.get(0)).length() > 0) {
/*  76 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/*  78 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(0));
/*  79 */       this.iTextHeight = (int)glyphLayout.height;
/*     */     } else {
/*     */       
/*  82 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/*  84 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), "ABC");
/*  85 */       this.iTextHeight = (int)glyphLayout.height;
/*     */     } 
/*     */     
/*  88 */     this.iLineSize = this.sLines.size();
/*     */     
/*  90 */     for (i = 0; i < this.iLineSize; i++) {
/*  91 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/*  93 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(i));
/*  94 */       if (glyphLayout.width > getWidth()) {
/*  95 */         setWidth((int)glyphLayout.width);
/*     */       }
/*     */     } 
/*     */     
/*  99 */     setHeight(this.iTextHeight * this.sLines.size() + (this.sLines.size() - 1) * CFG.PADDING * 2 + getPaddingY() * 2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 104 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 105 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 0.8F);
/*     */     
/* 107 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.175F));
/* 108 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 110 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.3F));
/* 111 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*     */     
/* 113 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
/* 114 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 115 */     oSB.setColor(Color.WHITE);
/*     */     
/* 117 */     for (int i = 0; i < this.iLineSize; i++) {
/* 118 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sLines.get(i), getPosX() + getPadding() + iTranslateX, getPosY() + getPaddingY() + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, getColor(isActive));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 123 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 127 */     if (isActive) {
/* 128 */       return Colors.BUTTON_TEXT_ACTIVE;
/*     */     }
/* 130 */     if (getIsHovered()) {
/* 131 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 134 */     return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */   
/*     */   public final int getPadding() {
/* 138 */     return CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public final int getPaddingY() {
/* 142 */     return CFG.PADDING * 3;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Desc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */