/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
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
/*     */ public class TextIcon2_Economy
/*     */   extends Button {
/*  19 */   protected static long lTimeAnimation = 0L;
/*  20 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   public int imageID;
/*     */   public int iProvinceID;
/*  25 */   public float lastValue = -997654.3F;
/*     */   
/*     */   public float economyPercOfMax;
/*     */   
/*     */   public TextIcon2_Economy(int nProvinceID, String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  30 */     this.iProvinceID = nProvinceID;
/*  31 */     this.imageID = imageID;
/*     */     
/*  33 */     this.economyPercOfMax = Math.max(0.05F, Math.min(1.0F, Game.getProvince(this.iProvinceID).getEconomyWithBonuses() / Game.getMaxEconomy(this.iProvinceID)));
/*     */     
/*  35 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static Color getColor_gradientXY() {
/*  42 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*     */   }
/*     */   
/*     */   public static Color getColor_gradientFull() {
/*  46 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  51 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/*  52 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  54 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/*  55 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*     */     
/*  57 */     if ((Game.getProvince(this.iProvinceID)).iProvinceInvestSize > 0) {
/*  58 */       oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  59 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*     */     } 
/*  61 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  64 */     oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.25F));
/*  65 */     Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, (int)(getWidth() * this.economyPercOfMax), getTextH(), getWidth());
/*     */ 
/*     */     
/*  68 */     oSB.setColor(getColor_gradientXY());
/*  69 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*     */     
/*  71 */     oSB.setColor(getColor_gradientFull());
/*  72 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/*  73 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  74 */     oSB.setColor(Color.WHITE);
/*     */     
/*  76 */     if (getIsHovered() || isActive) {
/*  77 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  78 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  79 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*     */     try {
/*  83 */       if ((Game.getProvince(this.iProvinceID)).iProvinceInvestSize > 0) {
/*  84 */         oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  85 */         Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, (int)(getWidth() * (1.0F - ((ProvinceInvest)(Game.getProvince(this.iProvinceID)).provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(this.iProvinceID)).provinceInvestDaysLeft.get(0)).investTime)), getTextH(), getWidth());
/*  86 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*  88 */     } catch (Exception ex) {
/*  89 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  92 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  93 */       if (animationState == 0) {
/*  94 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  96 */         oSB.setColor(ButtonGame.getColorLine());
/*  97 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  98 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 100 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 101 */           animationState++;
/* 102 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 106 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 108 */         oSB.setColor(ButtonGame.getColorLine());
/* 109 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 110 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 112 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 113 */           animationState = 0;
/* 114 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 118 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 121 */     if (getIsHovered() && (Game.getProvince(this.iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID)) {
/* 122 */       ImageManager.getImage(Game_Calendar.IMG_ECONOMY_UP).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Game_Calendar.IMG_ECONOMY_UP).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(Game_Calendar.IMG_ECONOMY_UP).getHeight() / 2 + iTranslateY);
/*     */     } else {
/* 124 */       ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/*     */     } 
/* 126 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public int getTextH() {
/* 130 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public int getImageID() {
/* 134 */     return this.imageID;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 139 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 144 */     if (this.lastValue != Game.getProvince(this.iProvinceID).getEconomyWithBonuses()) {
/* 145 */       setText("" + CFG.getPrecision2(Game.getProvince(this.iProvinceID).getEconomyWithBonuses(), 10));
/* 146 */       this.lastValue = Game.getProvince(this.iProvinceID).getEconomyWithBonuses();
/*     */     } 
/*     */     
/* 149 */     return super.getTextToDraw();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 154 */     super.setIsHovered(isHovered);
/*     */     
/* 156 */     lTimeAnimation = CFG.currentTimeMillis;
/* 157 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Economy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */