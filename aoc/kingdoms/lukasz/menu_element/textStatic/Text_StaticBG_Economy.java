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
/*     */ public class Text_StaticBG_Economy
/*     */   extends Text_StaticBG
/*     */ {
/*  17 */   protected static long lTimeAnimation = 0L;
/*  18 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   public int id;
/*  22 */   public float lastValue = -997654.3F;
/*     */   
/*  24 */   public float percOfMax = 0.0F;
/*     */   
/*  26 */   public static Color progressBarBG = new Color(0.09803922F, 0.09803922F, 0.15686275F, 0.5F);
/*  27 */   public static Color progressBar = new Color(0.0F, 0.60784316F, 0.3529412F, 0.5F);
/*     */   
/*     */   public Text_StaticBG_Economy(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/*  30 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*     */     
/*  32 */     this.id = id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  37 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  38 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  40 */     if ((Game.getProvince(this.id)).iProvinceInvestSize > 0) {
/*  41 */       oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  42 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */       
/*  44 */       oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  45 */       Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * (1.0F - ((ProvinceInvest)(Game.getProvince(this.id)).provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(this.id)).provinceInvestDaysLeft.get(0)).investTime)), getHeight(), getWidth());
/*  46 */       oSB.setColor(Color.WHITE);
/*     */       
/*  48 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.2F));
/*  49 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  50 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  53 */     oSB.setColor(progressBarBG);
/*  54 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, 1.0F);
/*  55 */     oSB.setColor(progressBar);
/*  56 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, (int)(getWidth() * this.percOfMax), CFG.PADDING, 1.0F);
/*  57 */     oSB.setColor(Color.WHITE);
/*     */     
/*  59 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  60 */       if (animationState == 0) {
/*  61 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  63 */         oSB.setColor(ButtonGame.getColorLine());
/*  64 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  65 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  67 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  68 */           animationState++;
/*  69 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  73 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  75 */         oSB.setColor(ButtonGame.getColorLine());
/*  76 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  77 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  79 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  80 */           animationState = 0;
/*  81 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  85 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  88 */     oSB.setColor(Color.WHITE);
/*     */     
/*  90 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/*  95 */     if (this.lastValue != Game.getProvince(this.id).getEconomyWithBonuses()) {
/*  96 */       setText("" + CFG.getPrecision2(Game.getProvince(this.id).getEconomyWithBonuses(), 100));
/*  97 */       this.lastValue = Game.getProvince(this.id).getEconomyWithBonuses();
/*     */       
/*  99 */       this.percOfMax = Math.min(1.0F, Math.max(0.15F, Game.getProvince(this.id).getEconomyWithBonuses() / Game.getMaxEconomy(this.id)));
/*     */     } 
/*     */     
/* 102 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 107 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 112 */     super.setIsHovered(isHovered);
/*     */     
/* 114 */     lTimeAnimation = CFG.currentTimeMillis;
/* 115 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Economy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */