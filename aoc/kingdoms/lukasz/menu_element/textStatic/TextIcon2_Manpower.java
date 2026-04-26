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
/*     */ public class TextIcon2_Manpower
/*     */   extends Button {
/*  19 */   protected static long lTimeAnimation = 0L;
/*  20 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   public int imageID;
/*     */   public int iProvinceID;
/*  25 */   public float lastValue = -997654.3F;
/*     */   
/*     */   public TextIcon2_Manpower(int nProvinceID, String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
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
/*     */     
/*  52 */     if ((Game.getProvince(this.iProvinceID)).iProvinceIncreaseManpowerSize > 0) {
/*  53 */       oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  54 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*     */     } 
/*  56 */     oSB.setColor(Color.WHITE);
/*     */     
/*  58 */     oSB.setColor(getColor_gradientXY());
/*  59 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*     */     
/*  61 */     oSB.setColor(getColor_gradientFull());
/*  62 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/*  63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  64 */     oSB.setColor(Color.WHITE);
/*     */     
/*  66 */     if (getIsHovered() || isActive) {
/*  67 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  68 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  69 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*     */     try {
/*  73 */       if ((Game.getProvince(this.iProvinceID)).iProvinceIncreaseManpowerSize > 0) {
/*  74 */         oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  75 */         Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, (int)(getWidth() * (1.0F - ((ProvinceInvest)(Game.getProvince(this.iProvinceID)).provinceIncreaseManpowerDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(this.iProvinceID)).provinceIncreaseManpowerDaysLeft.get(0)).investTime)), getTextH(), getWidth());
/*  76 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*  78 */     } catch (Exception ex) {
/*  79 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  82 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  83 */       if (animationState == 0) {
/*  84 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  86 */         oSB.setColor(ButtonGame.getColorLine());
/*  87 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  88 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  90 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  91 */           animationState++;
/*  92 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  96 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  98 */         oSB.setColor(ButtonGame.getColorLine());
/*  99 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 100 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 102 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 103 */           animationState = 0;
/* 104 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 108 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 111 */     if (getIsHovered() && (Game.getProvince(this.iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID)) {
/* 112 */       ImageManager.getImage(Game_Calendar.IMG_MANPOWER_UP).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Game_Calendar.IMG_MANPOWER_UP).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(Game_Calendar.IMG_MANPOWER_UP).getHeight() / 2 + iTranslateY);
/*     */     } else {
/* 114 */       ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/*     */     } 
/* 116 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public int getTextH() {
/* 120 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public int getImageID() {
/* 124 */     return this.imageID;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 129 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 134 */     if (this.lastValue != Game.getProvince(this.iProvinceID).getManpower()) {
/* 135 */       setText("" + CFG.getPrecision2(Game.getProvince(this.iProvinceID).getManpower(), 10));
/* 136 */       this.lastValue = Game.getProvince(this.iProvinceID).getManpower();
/*     */     } 
/*     */     
/* 139 */     return super.getTextToDraw();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 144 */     super.setIsHovered(isHovered);
/*     */     
/* 146 */     lTimeAnimation = CFG.currentTimeMillis;
/* 147 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Manpower.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */