/*     */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class MenuElement_HoverElement_Type_Text_Desc
/*     */   implements MenuElement_HoverElement_Type
/*     */ {
/*  18 */   public List<String> sLines = new ArrayList<>();
/*  19 */   public int iLineSize = 0;
/*     */   
/*  21 */   public int iTextWidth = 0;
/*  22 */   public int iTextHeight = 0;
/*     */   
/*     */   private Color oColor;
/*     */   
/*  26 */   private int fontID = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public MenuElement_HoverElement_Type_Text_Desc(String sText) {
/*  31 */     init(sText, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_Text_Desc(String sText, int fontID) {
/*  35 */     init(sText, fontID, Colors.HOVER_LEFT);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_Text_Desc(String sText, Color nColor) {
/*  39 */     init(sText, CFG.FONT_BOLD_SMALL, nColor);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_Text_Desc(String sText, int fontID, Color nColor) {
/*  43 */     init(sText, fontID, nColor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init(String sText, int nFontID, Color oColor) {
/*  49 */     this.oColor = oColor;
/*  50 */     this.fontID = nFontID;
/*     */     
/*  52 */     String[] words = sText.split(" ");
/*     */     
/*  54 */     int textPosX = 0;
/*  55 */     int maxW = (int)(ImageManager.getImage(Images.title1Red).getWidth() * 0.85F);
/*     */     
/*  57 */     String currentLine = "";
/*     */     
/*  59 */     int tTextWidth = 0;
/*     */     int i, iSize;
/*  61 */     for (i = 0, iSize = words.length; i < iSize; i++) {
/*  62 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), words[i] + " ");
/*  63 */       tTextWidth = (int)Renderer.glyphLayout.width;
/*     */       
/*  65 */       textPosX += tTextWidth;
/*     */       
/*  67 */       if (textPosX < maxW) {
/*  68 */         currentLine = currentLine + words[i] + " ";
/*     */         
/*  70 */         this.iTextWidth = Math.max(this.iTextWidth, Math.min(textPosX, maxW));
/*     */       } else {
/*     */         
/*  73 */         this.sLines.add(currentLine);
/*     */         
/*  75 */         currentLine = words[i] + " ";
/*  76 */         textPosX = tTextWidth;
/*     */       } 
/*     */     } 
/*     */     
/*  80 */     if (currentLine.length() > 0) {
/*  81 */       this.sLines.add(currentLine);
/*     */     }
/*     */     
/*  84 */     if (this.sLines.size() > 0 && ((String)this.sLines.get(0)).length() > 0) {
/*  85 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(0));
/*  86 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */     } 
/*     */     
/*  89 */     this.iLineSize = this.sLines.size();
/*     */     
/*  91 */     for (i = 0; i < this.iLineSize; i++) {
/*  92 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/*  94 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(i));
/*  95 */       if (glyphLayout.width > this.iTextWidth) {
/*  96 */         this.iTextWidth = (int)glyphLayout.width;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 105 */     for (int i = 0; i < this.iLineSize; i++) {
/* 106 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sLines.get(i), nPosX, nPosY + CFG.PADDING + CFG.PADDING / 2 + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.9F) / 2.0F) + (this.iTextHeight + CFG.PADDING * 2) * i, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 112 */     return this.iTextWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 117 */     return CFG.PADDING + CFG.TEXT_HEIGHT_SMALL * this.iLineSize + CFG.PADDING * 2 * (this.iLineSize - 1);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Text_Desc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */