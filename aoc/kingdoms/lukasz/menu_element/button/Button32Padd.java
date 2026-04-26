/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_MapModes;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class Button32Padd
/*     */   extends Button
/*     */ {
/*  16 */   protected static long lTimeAnimation = 0L;
/*  17 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public int iconImageID;
/*     */   public int imgX;
/*     */   public int imgY;
/*     */   public int imgWidth;
/*     */   public int imgHeight;
/*     */   
/*     */   public Button32Padd(int iconImageID) {
/*  28 */     this.iconImageID = iconImageID;
/*  29 */     init(this.sText, this.fontID, 0, 0, 0, ImageManager.getImage(iconImageID).getWidth() + CFG.PADDING * 2, ImageManager.getImage(iconImageID).getHeight() + CFG.PADDING * 2, true, true, false, false);
/*     */     
/*  31 */     updateImgWH();
/*     */   }
/*     */   
/*     */   public Button32Padd(int iconImageID, int nPosX, int nPosY) {
/*  35 */     this.iconImageID = iconImageID;
/*  36 */     init(this.sText, this.fontID, 0, nPosX, nPosY, ImageManager.getImage(iconImageID).getWidth() + CFG.PADDING * 2, ImageManager.getImage(iconImageID).getHeight() + CFG.PADDING * 2, true, true, false, false);
/*     */     
/*  38 */     updateImgWH();
/*     */   }
/*     */   
/*     */   public Button32Padd(int iconImageID, int nPosX, int nPosY, int nH) {
/*  42 */     this.iconImageID = iconImageID;
/*  43 */     init(this.sText, this.fontID, 0, nPosX, nPosY, ImageManager.getImage(iconImageID).getWidth() + CFG.PADDING * 2, nH, true, true, false, false);
/*     */     
/*  45 */     updateImgWH();
/*     */   }
/*     */   
/*     */   public void updateImgWH() {
/*  49 */     this.imgWidth = (int)(ImageManager.getImage(this.iconImageID).getWidth() * imgScale());
/*  50 */     this.imgHeight = (int)(ImageManager.getImage(this.iconImageID).getHeight() * imgScale());
/*     */     
/*  52 */     this.imgX = getWidth() / 2 - this.imgWidth / 2;
/*  53 */     this.imgY = (ImageManager.getImage(this.iconImageID).getHeight() - this.imgHeight) / 2 + CFG.PADDING;
/*     */   }
/*     */   
/*     */   public float imgScale() {
/*  57 */     return 0.85F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  62 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/*  63 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */ 
/*     */ 
/*     */     
/*  67 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  70 */     if ((isActive || getIsHovered()) && getClickable()) {
/*  71 */       oSB.setColor(COLOR_BUTTON_MENU_HOVER_BG);
/*     */       
/*  73 */       if (getIsHovered() || isActive) {
/*  74 */         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  75 */         Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  76 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*     */     } 
/*     */     
/*  80 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  81 */       if (animationState == 0) {
/*  82 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  84 */         oSB.setColor(ButtonGame.getColorLine());
/*  85 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  86 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  88 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  89 */           animationState++;
/*  90 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  94 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  96 */         oSB.setColor(ButtonGame.getColorLine());
/*  97 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  98 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 100 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 101 */           animationState = 0;
/* 102 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 106 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 109 */     oSB.setColor(getColor(isActive));
/* 110 */     ImageManager.getImage(this.iconImageID).draw(oSB, getPosX() + this.imgX + iTranslateX, getPosY() + this.imgY + iTranslateY, this.imgWidth, this.imgHeight, false, getFlipY());
/* 111 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */   
/* 119 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*     */   
/*     */   protected static final Color getColorLine() {
/* 122 */     return colorLine;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 127 */     return InGame_MapModes.maxWidth + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 132 */     return ImageManager.getImage(this.iconImageID).getHeight() + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 136 */     return ImageManager.getImage(Images.mapModesCivs).getHeight() + CFG.PADDING * 2;
/*     */   }
/*     */   
/* 139 */   public static final Color buttonColor = new Color(0.627451F, 0.50980395F, 0.29411766F, 1.0F);
/* 140 */   public static final Color buttonColor2 = new Color(0.627451F, 0.50980395F, 0.29411766F, 0.75F);
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 144 */     if (isActive)
/* 145 */       return Colors.COLOR_TOP_STATS_ACTIVE; 
/* 146 */     if (getIsHovered()) {
/* 147 */       return Colors.COLOR_TOP_STATS_HOVER;
/*     */     }
/*     */     
/* 150 */     return isActiveView() ? Colors.COLOR_TOP_STATS : buttonColor2;
/*     */   }
/*     */   
/*     */   public boolean isActiveView() {
/* 154 */     return false;
/*     */   }
/*     */   
/*     */   public boolean getFlipY() {
/* 158 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 164 */     super.setIsHovered(isHovered);
/*     */     
/* 166 */     lTimeAnimation = CFG.currentTimeMillis;
/* 167 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 172 */     return isActiveView() ? SoundsManager.MAP_MODE1 : SoundsManager.MAP_MODE0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button32Padd.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */