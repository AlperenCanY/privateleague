/*     */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MenuElement_HoverElement_Type_TextTitle_BG
/*     */   implements MenuElement_HoverElement_Type
/*     */ {
/*     */   private String sText;
/*     */   private int iTextWidth;
/*     */   private int iTextHeight;
/*     */   private Color oColor;
/*  20 */   private int fontID = 0;
/*     */   
/*  22 */   protected static long lTimeAnimation = 0L;
/*  23 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 2000;
/*     */ 
/*     */   
/*     */   public MenuElement_HoverElement_Type_TextTitle_BG(String sText) {
/*  29 */     init(sText, 0, Colors.HOVER_LEFT);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_TextTitle_BG(String sText, int fontID) {
/*  33 */     init(sText, fontID, Colors.HOVER_LEFT);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_TextTitle_BG(String sText, Color nColor) {
/*  37 */     init(sText, 0, nColor);
/*     */   }
/*     */   
/*     */   public MenuElement_HoverElement_Type_TextTitle_BG(String sText, int fontID, Color nColor) {
/*  41 */     init(sText, fontID, nColor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init(String sText, int nFontID, Color oColor) {
/*  47 */     this.sText = sText;
/*  48 */     this.oColor = oColor;
/*  49 */     this.fontID = nFontID;
/*     */     
/*  51 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*  52 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*  53 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*  60 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F * nAlpha));
/*  61 */     Images.pix.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/*  62 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F * nAlpha));
/*  63 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/*  64 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F * nAlpha));
/*  65 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/*     */     
/*  67 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F * nAlpha));
/*  68 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING * 2);
/*     */     
/*  70 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F * nAlpha));
/*  71 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*  72 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2 - 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */     
/*  74 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F * nAlpha));
/*  75 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*  76 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2 - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*     */     
/*  78 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.15F * nAlpha));
/*  79 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING);
/*  80 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING, false, true);
/*     */     
/*  82 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY - CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING, false, true);
/*  83 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY - CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING);
/*     */     
/*  85 */     if (animationState >= 0) {
/*  86 */       if (animationState == 0) {
/*  87 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 2000.0F, 1.0F);
/*     */         
/*  89 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.075F * nAlpha));
/*     */         
/*  91 */         Images.line_32_off1.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight() - 2, (int)((iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2) * drawPerc), 1);
/*     */         
/*  93 */         if (lTimeAnimation < CFG.currentTimeMillis - 2000L) {
/*  94 */           animationState++;
/*  95 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  99 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 2000.0F, 1.0F);
/*     */         
/* 101 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.075F * nAlpha));
/*     */         
/* 103 */         Images.line_32_off1.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos() + (int)((iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2) * drawPerc), nPosY + getHeight() - 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2 - (int)((iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2) * drawPerc), 1);
/*     */         
/* 105 */         if (lTimeAnimation < CFG.currentTimeMillis - 2000L) {
/* 106 */           animationState = 0;
/* 107 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 111 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 114 */     oSB.setColor(Color.WHITE);
/*     */     
/* 116 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX, nPosY + getHeight() / 2 - this.iTextHeight / 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 121 */     return this.iTextWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 126 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/*     */   }
/*     */   
/*     */   public int getHeight2() {
/* 130 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_TextTitle_BG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */