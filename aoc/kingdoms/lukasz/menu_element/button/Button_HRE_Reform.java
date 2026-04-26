/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.LawsManager;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.HREManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_HRE_Reform
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*  23 */   public List<String> sLines = new ArrayList<>();
/*  24 */   public int iLineSize = 0;
/*     */   
/*     */   public int reformID;
/*     */   
/*     */   public Button_HRE_Reform(String sText2, String sDesc, int iPosX, int iPosY, int nWidth, int imageID, int reformID) {
/*  29 */     init(sText2, CFG.FONT_REGULAR, 0, iPosX, iPosY, nWidth, getButtonHeight(), true, true, false, false);
/*     */     
/*  31 */     this.reformID = reformID;
/*  32 */     this.imageID = imageID;
/*     */     
/*  34 */     String[] words = sDesc.split(" ");
/*     */     
/*  36 */     int textPosX = 0;
/*  37 */     int maxW = getInnerWidth() - CFG.PADDING * 4;
/*     */     
/*  39 */     String currentLine = "";
/*     */     
/*  41 */     int tWidth = 0;
/*  42 */     int tHeight = 0;
/*     */     
/*  44 */     for (int i = 0, iSize = words.length; i < iSize; i++) {
/*  45 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), words[i] + " ");
/*  46 */       tWidth = (int)Renderer.glyphLayout.width;
/*     */       
/*  48 */       textPosX += tWidth;
/*     */       
/*  50 */       if (textPosX < maxW) {
/*  51 */         currentLine = currentLine + words[i] + " ";
/*     */       } else {
/*     */         
/*  54 */         this.sLines.add(currentLine);
/*     */         
/*  56 */         currentLine = words[i] + " ";
/*  57 */         textPosX = tWidth;
/*     */       } 
/*     */     } 
/*     */     
/*  61 */     if (currentLine.length() > 0) {
/*  62 */       this.sLines.add(currentLine);
/*     */     }
/*     */     
/*  65 */     if (this.sLines.size() > 0 && ((String)this.sLines.get(0)).length() > 0) {
/*  66 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sLines.get(0));
/*  67 */       tHeight = (int)Renderer.glyphLayout.height;
/*     */     } 
/*     */     
/*  70 */     this.iLineSize = this.sLines.size();
/*     */ 
/*     */     
/*  73 */     setHeight(Math.max(getButtonHeight(), getButtonHeight() / 2 + CFG.PADDING * 3 + tHeight * this.sLines.size() + (this.sLines.size() - 1) * CFG.PADDING * 2));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  78 */     if (getIsHovered() || isActive) {
/*  79 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/*  82 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/*  83 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  85 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 1.0F : 0.75F));
/*  86 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getButtonHeight(), getHeight(), 1.0F);
/*  87 */     oSB.setColor(Color.WHITE);
/*     */     
/*  89 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  90 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  92 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.35F));
/*  93 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  95 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  96 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  99 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 100 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 101 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/* 103 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 104 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 106 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/* 107 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/* 110 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 111 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 112 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 114 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F));
/* 115 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 116 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 119 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 120 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 121 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 123 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F));
/* 124 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 125 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 127 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 128 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, (getButtonHeight() - CFG.PADDING * 3) / 2, 1.0F);
/* 129 */     oSB.setColor(Color.WHITE);
/*     */     
/* 131 */     drawImage(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   protected void drawImage(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 135 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 137 */     ((Image)HREManager.reformsIMG.get(this.reformID)).getTexture().bind(1);
/* 138 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 140 */     ImageManager.getImage(Images.lawMask).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */     
/* 142 */     oSB.flush();
/* 143 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 145 */     ImageManager.getImage(Images.lawOver).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 150 */     Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + getInnerPosX() + CFG.PADDING * 3 + iTranslateX, getPosY() + getButtonHeight() / 4 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */     
/* 152 */     for (int i = 0; i < this.iLineSize; i++) {
/* 153 */       Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sLines.get(i), getPosX() + getInnerPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getButtonHeight() / 2 + CFG.PADDING + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, Colors.getColorButtonHover(isActive, getIsHovered()));
/*     */     }
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 158 */     return ((Image)HREManager.reformsIMG.get(0)).getHeight() + getPaddingIMG() * 2;
/*     */   }
/*     */   
/*     */   public static int getPaddingIMG() {
/* 162 */     return CFG.PADDING + CFG.PADDING / 2;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 166 */     return getPaddingIMG() * 2 + ((Image)LawsManager.lawsImages.get(this.imageID)).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 170 */     return getWidth() - getInnerPosX();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 175 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 180 */     return this.reformID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_HRE_Reform.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */