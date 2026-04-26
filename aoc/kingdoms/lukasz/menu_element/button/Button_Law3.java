/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.LawsManager;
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
/*     */ public class Button_Law3
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*  22 */   public List<String> sLines = new ArrayList<>();
/*  23 */   public int iLineSize = 0;
/*     */   
/*     */   public int lawID;
/*     */   public int lawID2;
/*     */   
/*     */   public Button_Law3(String sText2, String sDesc, int iPosX, int iPosY, int nWidth, int imageID, int lawID, int lawID2) {
/*  29 */     init(sText2, CFG.FONT_REGULAR, 0, iPosX, iPosY, nWidth, getButtonHeight(), true, true, false, false);
/*     */     
/*  31 */     this.lawID = lawID;
/*  32 */     this.lawID2 = lawID2;
/*  33 */     this.imageID = imageID;
/*     */     
/*  35 */     String[] words = sDesc.split(" ");
/*     */     
/*  37 */     int textPosX = 0;
/*  38 */     int maxW = getInnerWidth() - CFG.PADDING * 4;
/*     */     
/*  40 */     String currentLine = "";
/*     */     
/*  42 */     int tWidth = 0;
/*  43 */     int tHeight = 0;
/*     */     
/*  45 */     for (int i = 0, iSize = words.length; i < iSize; i++) {
/*  46 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), words[i] + " ");
/*  47 */       tWidth = (int)Renderer.glyphLayout.width;
/*     */       
/*  49 */       textPosX += tWidth;
/*     */       
/*  51 */       if (textPosX < maxW) {
/*  52 */         currentLine = currentLine + words[i] + " ";
/*     */       } else {
/*     */         
/*  55 */         this.sLines.add(currentLine);
/*     */         
/*  57 */         currentLine = words[i] + " ";
/*  58 */         textPosX = tWidth;
/*     */       } 
/*     */     } 
/*     */     
/*  62 */     if (currentLine.length() > 0) {
/*  63 */       this.sLines.add(currentLine);
/*     */     }
/*     */     
/*  66 */     if (this.sLines.size() > 0 && ((String)this.sLines.get(0)).length() > 0) {
/*  67 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sLines.get(0));
/*  68 */       tHeight = (int)Renderer.glyphLayout.height;
/*     */     } 
/*     */     
/*  71 */     this.iLineSize = this.sLines.size();
/*     */ 
/*     */     
/*  74 */     setHeight(Math.max(getButtonHeight(), getButtonHeight() / 2 + CFG.PADDING * 3 + tHeight * this.sLines.size() + (this.sLines.size() - 1) * CFG.PADDING * 2));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  79 */     if (getIsHovered() || isActive) {
/*  80 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/*  83 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/*  84 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  86 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 1.0F : 0.75F));
/*  87 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getButtonHeight(), getHeight(), 1.0F);
/*  88 */     oSB.setColor(Color.WHITE);
/*     */     
/*  90 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  91 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  93 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.35F));
/*  94 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  96 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  97 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/* 100 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 101 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 102 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/* 104 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 105 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 107 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/* 108 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/* 111 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 112 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 113 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 115 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F));
/* 116 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 117 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 120 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 121 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 122 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 124 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F));
/* 125 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 126 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 128 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 129 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, (getButtonHeight() - CFG.PADDING * 3) / 2, 1.0F);
/* 130 */     oSB.setColor(Color.WHITE);
/*     */     
/* 132 */     drawImage(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   protected void drawImage(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 136 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 138 */     ((Image)LawsManager.lawsImages.get(this.imageID)).getTexture().bind(1);
/* 139 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 141 */     ImageManager.getImage(Images.lawMask).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */     
/* 143 */     oSB.flush();
/* 144 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 146 */     ImageManager.getImage(Images.lawOver).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 151 */     Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + getInnerPosX() + CFG.PADDING * 3 + iTranslateX, getPosY() + getButtonHeight() / 4 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */     
/* 153 */     for (int i = 0; i < this.iLineSize; i++) {
/* 154 */       Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sLines.get(i), getPosX() + getInnerPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getButtonHeight() / 2 + CFG.PADDING + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, Colors.getColorButtonHover(isActive, getIsHovered()));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getButtonHeight() {
/* 160 */     return ((Image)LawsManager.lawsImages.get(0)).getHeight() + getPaddingIMG() * 2;
/*     */   }
/*     */   
/*     */   public static int getPaddingIMG() {
/* 164 */     return CFG.PADDING + CFG.PADDING / 2;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 168 */     return getPaddingIMG() * 2 + ((Image)LawsManager.lawsImages.get(this.imageID)).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 172 */     return getWidth() - getInnerPosX();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 177 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 182 */     return this.lawID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 187 */     return this.lawID2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 192 */     this.menuElementHover = LawsManager.getHover(this.lawID, this.lawID2);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Law3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */