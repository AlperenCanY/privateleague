/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class Text_StaticBG_TaxEfficiency
/*     */   extends Text_StaticBG
/*     */ {
/*  17 */   protected static long lTimeAnimation = 0L;
/*  18 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   public int id;
/*  22 */   public float lastValue = -997654.3F;
/*     */   
/*     */   public Text_StaticBG_TaxEfficiency(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/*  25 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*     */     
/*  27 */     this.id = id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  32 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  33 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  35 */     if ((Game.getProvince(this.id)).iProvinceIncreaseTaxEfficiencySize > 0) {
/*  36 */       oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  37 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */       
/*  39 */       oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  40 */       Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * (1.0F - ((ProvinceInvest)(Game.getProvince(this.id)).provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(this.id)).provinceIncreasTaxEfficiencyDaysLeft.get(0)).investTime)), getHeight(), getWidth());
/*  41 */       oSB.setColor(Color.WHITE);
/*     */       
/*  43 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.2F));
/*  44 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  45 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  48 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  49 */       if (animationState == 0) {
/*  50 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  52 */         oSB.setColor(ButtonGame.getColorLine());
/*  53 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  54 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  60 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  61 */           animationState++;
/*  62 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  66 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  68 */         oSB.setColor(ButtonGame.getColorLine());
/*  69 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  70 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  75 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  76 */           animationState = 0;
/*  77 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  81 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  84 */     oSB.setColor(Color.WHITE);
/*     */     
/*  86 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/*  91 */     if (this.lastValue != Game.getProvince(this.id).getTaxEfficiencyWithBonuses()) {
/*  92 */       setText("" + CFG.getPrecision2(Game.getProvince(this.id).getTaxEfficiencyWithBonuses(), 10) + "%");
/*  93 */       this.lastValue = Game.getProvince(this.id).getTaxEfficiencyWithBonuses();
/*     */     } 
/*     */     
/*  96 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 101 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 106 */     super.setIsHovered(isHovered);
/*     */     
/* 108 */     lTimeAnimation = CFG.currentTimeMillis;
/* 109 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_TaxEfficiency.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */