/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class TextCores
/*     */   extends Button
/*     */ {
/*  21 */   public List<Integer> lCivID = new ArrayList<>();
/*  22 */   public int iCivsSize = 0;
/*     */   
/*     */   public int flagWidth;
/*     */   
/*     */   public int flagHeight;
/*     */   public int iProvinceID;
/*     */   public boolean drawRed;
/*     */   
/*     */   public TextCores(String sText, List<Integer> tCivs, int nPosX, int nPosY, int nWidth, int nHeight, int iProvinceID, boolean drawRed) {
/*  31 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  33 */     this.iProvinceID = iProvinceID;
/*     */     
/*  35 */     this.lCivID = tCivs;
/*  36 */     this.iCivsSize = this.lCivID.size();
/*     */     
/*  38 */     this.drawRed = drawRed;
/*     */     
/*  40 */     this.flagWidth = (int)(CFG.CIV_FLAG_WIDTH * getImageScale());
/*  41 */     this.flagHeight = (int)(CFG.CIV_FLAG_HEIGHT * getImageScale());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  54 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  55 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  57 */     if (this.drawRed) {
/*  58 */       oSB.setColor(new Color(Colors.HOVER_NEGATIVE.r, Colors.HOVER_NEGATIVE.g, Colors.HOVER_NEGATIVE.b, (Game.getProvince(this.iProvinceID).getCivID() == Game.player.iCivID) ? 0.5F : 0.3F));
/*  59 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     } 
/*     */     
/*  62 */     if (this.iCivsSize != (Game.getProvince(this.iProvinceID)).iCoresSize) {
/*  63 */       this.lCivID.clear();
/*     */       
/*  65 */       for (int j = 0; j < (Game.getProvince(this.iProvinceID)).iCoresSize; j++) {
/*  66 */         this.lCivID.add(Integer.valueOf(Game.getProvince(this.iProvinceID).getCore(j)));
/*     */       }
/*     */       
/*  69 */       this.iCivsSize = this.lCivID.size();
/*     */     } 
/*     */     
/*     */     try {
/*  73 */       if ((Game.getProvince(this.iProvinceID)).coreCreation != null) {
/*  74 */         oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  75 */         Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */         
/*  77 */         oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  78 */         Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * (1.0F - (Game.getProvince(this.iProvinceID)).coreCreation.daysLeft / (Game.getProvince(this.iProvinceID)).coreCreation.investTime)), getHeight(), getWidth());
/*  79 */         oSB.setColor(Color.WHITE);
/*     */         
/*  81 */         oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.2F));
/*  82 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  83 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*  85 */     } catch (Exception ex) {
/*  86 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  89 */     if (getIsHovered() || isActive) {
/*  90 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  91 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  92 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*  94 */     oSB.setColor(Color.WHITE);
/*     */     
/*  96 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */     
/*  98 */     for (int i = 0; i < this.iCivsSize; i++) {
/*     */       try {
/* 100 */         if (((Integer)this.lCivID.get(i)).intValue() >= 0) {
/* 101 */           Game.getCiv(((Integer)this.lCivID.get(i)).intValue()).getFlag().draw(oSB, getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*     */         } else {
/*     */           
/* 104 */           ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*     */         } 
/* 106 */       } catch (IndexOutOfBoundsException e) {
/* 107 */         ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*     */       } 
/* 109 */       ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 115 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   private final float getImageScale() {
/* 119 */     return CFG.TEXT_HEIGHT / CFG.CIV_FLAG_HEIGHT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 124 */     this.menuElementHover = InGame_ProvinceInfo.getHoverCores(this.iProvinceID, true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextCores.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */