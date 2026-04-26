/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class TextIcon2_Infrastructure
/*     */   extends Button {
/*  18 */   protected static long lTimeAnimation = 0L;
/*  19 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   public int imageID;
/*     */   public int iProvinceID;
/*  24 */   public int lastValue = -997654;
/*  25 */   public int lastValue2 = -997654;
/*     */   
/*     */   public TextIcon2_Infrastructure(int nProvinceID, String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  28 */     this.iProvinceID = nProvinceID;
/*  29 */     this.imageID = imageID;
/*     */     
/*  31 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static Color getColor_gradientXY() {
/*  38 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*     */   }
/*     */   
/*     */   public static Color getColor_gradientFull() {
/*  42 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  47 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/*  48 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  49 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/*  50 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*  51 */     oSB.setColor(Color.WHITE);
/*     */     
/*  53 */     if ((Game.getProvince(this.iProvinceID)).iProvinceDevelopInfrastructureSize > 0) {
/*  54 */       oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  55 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*     */     } 
/*  57 */     oSB.setColor(Color.WHITE);
/*     */     
/*  59 */     oSB.setColor(getColor_gradientXY());
/*  60 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*     */     
/*  62 */     oSB.setColor(getColor_gradientFull());
/*  63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/*  64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  65 */     oSB.setColor(Color.WHITE);
/*     */     
/*  67 */     if (getIsHovered() || isActive) {
/*  68 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  69 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  70 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*     */     try {
/*  74 */       if ((Game.getProvince(this.iProvinceID)).iProvinceDevelopInfrastructureSize > 0) {
/*  75 */         oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  76 */         Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, (int)(getWidth() * (1.0F - ((ProvinceInvest)(Game.getProvince(this.iProvinceID)).provinceDevelopInfrastructureDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(this.iProvinceID)).provinceDevelopInfrastructureDaysLeft.get(0)).investTime)), getTextH(), getWidth());
/*  77 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*  79 */     } catch (Exception ex) {
/*  80 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  83 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  84 */       if (animationState == 0) {
/*  85 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  87 */         oSB.setColor(ButtonGame.getColorLine());
/*  88 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  89 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  91 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  92 */           animationState++;
/*  93 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  97 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  99 */         oSB.setColor(ButtonGame.getColorLine());
/* 100 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 101 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 103 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 104 */           animationState = 0;
/* 105 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 109 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 112 */     if (getIsHovered() && Game.getProvince(this.iProvinceID).getCivID() == Game.player.iCivID) {
/* 113 */       ImageManager.getImage(Images.infrastructureUp).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.infrastructureUp).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(Images.infrastructureUp).getHeight() / 2 + iTranslateY);
/*     */     } else {
/* 115 */       ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/*     */     } 
/*     */     
/* 118 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public int getTextH() {
/* 122 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public int getImageID() {
/* 126 */     return this.imageID;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 131 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 136 */     if (this.lastValue != Game.getProvince(this.iProvinceID).getInfrastructure() || this.lastValue2 != (Game.getProvince(this.iProvinceID)).iInfrastructureMax) {
/* 137 */       setText("" + Game.getProvince(this.iProvinceID).getInfrastructure() + " / " + (Game.getProvince(this.iProvinceID)).iInfrastructureMax);
/* 138 */       this.lastValue = Game.getProvince(this.iProvinceID).getInfrastructure();
/* 139 */       this.lastValue2 = (Game.getProvince(this.iProvinceID)).iInfrastructureMax;
/*     */     } 
/*     */     
/* 142 */     return super.getTextToDraw();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 147 */     super.setIsHovered(isHovered);
/*     */     
/* 149 */     lTimeAnimation = CFG.currentTimeMillis;
/* 150 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Infrastructure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */