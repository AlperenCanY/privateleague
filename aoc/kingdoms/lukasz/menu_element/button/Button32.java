/*     */ package aoc.kingdoms.lukasz.menu_element.button;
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
/*     */ public class Button32
/*     */   extends Button
/*     */ {
/*     */   public int iconImageID;
/*  16 */   protected static long lTimeAnimation = 0L;
/*  17 */   protected static int animationState = 0;
/*     */   protected static final int ANIMATION_T = 750;
/*     */   
/*     */   public Button32(int iconImageID) {
/*  21 */     this.iconImageID = iconImageID;
/*  22 */     init(this.sText, this.fontID, this.iTextPositionX, 0, 0, ImageManager.getImage(iconImageID).getWidth(), ImageManager.getImage(iconImageID).getHeight(), true, true, false, false);
/*     */   }
/*     */   
/*     */   public Button32(int iconImageID, int nPosX, int nPosY) {
/*  26 */     this.iconImageID = iconImageID;
/*  27 */     init(this.sText, this.fontID, this.iTextPositionX, nPosX, nPosY, ImageManager.getImage(iconImageID).getWidth(), ImageManager.getImage(iconImageID).getHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  32 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.25F));
/*  33 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  34 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  37 */     if ((isActive || getIsHovered()) && getClickable()) {
/*  38 */       oSB.setColor(COLOR_BUTTON_MENU_HOVER_BG);
/*     */       
/*  40 */       if (animationState >= 0) {
/*  41 */         if (animationState == 0) {
/*  42 */           float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 750.0F, 1.0F);
/*     */           
/*  44 */           oSB.setColor(getColorLine());
/*  45 */           Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  46 */           Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */           
/*  48 */           if (lTimeAnimation < CFG.currentTimeMillis - 750L) {
/*  49 */             animationState++;
/*  50 */             lTimeAnimation = CFG.currentTimeMillis;
/*     */           } 
/*     */         } else {
/*     */           
/*  54 */           float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 750.0F, 1.0F);
/*     */           
/*  56 */           oSB.setColor(getColorLine());
/*  57 */           Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  58 */           Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */ 
/*     */           
/*  61 */           if (lTimeAnimation < CFG.currentTimeMillis - 750L) {
/*  62 */             animationState = 0;
/*  63 */             lTimeAnimation = CFG.currentTimeMillis;
/*     */           } 
/*     */         } 
/*     */         
/*  67 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*     */     } 
/*     */     
/*  71 */     oSB.setColor(getColor(isActive));
/*  72 */     ImageManager.getImage(this.iconImageID).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, false, getFlipY());
/*  73 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public int getButtonBG() {
/*  77 */     return Images.buttonMenu;
/*     */   }
/*     */   
/*     */   public int getButtonBG_Active() {
/*  81 */     return Images.buttonMenuH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/*  86 */     super.setIsHovered(isHovered);
/*     */     
/*  88 */     lTimeAnimation = CFG.currentTimeMillis;
/*  89 */     animationState = 0;
/*     */   }
/*     */   
/*  92 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*     */   
/*     */   protected static final Color getColorLine() {
/*  95 */     return colorLine;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 100 */     return ImageManager.getImage(this.iconImageID).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 105 */     return ImageManager.getImage(this.iconImageID).getHeight();
/*     */   }
/*     */   
/* 108 */   public static final Color buttonColor = new Color(0.627451F, 0.50980395F, 0.29411766F, 1.0F);
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 112 */     if (isActive)
/* 113 */       return Colors.COLOR_TOP_STATS_ACTIVE; 
/* 114 */     if (getIsHovered()) {
/* 115 */       return Colors.COLOR_TOP_STATS_HOVER;
/*     */     }
/*     */     
/* 118 */     return isActiveView() ? Colors.COLOR_TOP_STATS : buttonColor;
/*     */   }
/*     */   
/*     */   public boolean isActiveView() {
/* 122 */     return false;
/*     */   }
/*     */   
/*     */   public boolean getFlipY() {
/* 126 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button32.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */