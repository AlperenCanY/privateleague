/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class TextIcon_Diplomacy
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int maxWidth;
/*  19 */   public long lTimeAnimation = 0L;
/*  20 */   public int animationState = 0;
/*  21 */   public final int ANIMATION_T = 1500;
/*     */   
/*     */   public TextIcon_Diplomacy(int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int maxWidth) {
/*  24 */     init(null, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*  25 */     this.imageID = imageID;
/*  26 */     this.maxWidth = maxWidth;
/*     */     
/*  28 */     this.lTimeAnimation = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  33 */     int tX = getPosX();
/*  34 */     int tWidth = getWidth();
/*     */     
/*  36 */     if (DiplomacyManager.inAnimation) {
/*  37 */       tWidth = (int)(getWidth() * DiplomacyManager.fAnimationPerc);
/*  38 */       tX = tX + getWidth() / 2 - tWidth / 2;
/*     */     } 
/*     */     
/*  41 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/*  42 */     Renderer.drawBox(oSB, Images.statsRectBG, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight(), 1.0F);
/*  43 */     oSB.setColor(Color.WHITE);
/*     */     
/*  45 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  46 */     Renderer.drawBox(oSB, Images.statsRectBG, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight(), 1.0F);
/*     */     
/*  48 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  49 */     Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight());
/*     */     
/*  51 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  52 */     Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight());
/*     */     
/*  54 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  55 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight());
/*     */     
/*  57 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  58 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight());
/*     */     
/*  60 */     if (DiplomacyManager.inAnimation) {
/*  61 */       oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.65F * (1.0F - DiplomacyManager.fAnimationPerc)));
/*  62 */       Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight());
/*  63 */       oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.45F + 0.6F * (1.0F - DiplomacyManager.fAnimationPerc)));
/*     */     } else {
/*  65 */       oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.45F));
/*     */     } 
/*  67 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight());
/*     */ 
/*     */     
/*  70 */     if (this.animationState >= 0) {
/*  71 */       if (this.animationState == 0) {
/*  72 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - this.lTimeAnimation) / 1500.0F, 1.0F);
/*     */         
/*  74 */         oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.55F * (1.0F - drawPerc)));
/*  75 */         Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, tWidth, getHeight() / 2);
/*     */         
/*  77 */         if (this.lTimeAnimation < CFG.currentTimeMillis - 1500L) {
/*  78 */           this.animationState++;
/*  79 */           this.lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  83 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - this.lTimeAnimation) / 1500.0F, 1.0F);
/*     */         
/*  85 */         oSB.setColor(new Color((getColorBar()).r, (getColorBar()).g, (getColorBar()).b, 0.55F * drawPerc));
/*  86 */         Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, tWidth, getHeight() / 2);
/*     */         
/*  88 */         if (this.lTimeAnimation < CFG.currentTimeMillis - 1500L) {
/*  89 */           this.animationState = 0;
/*  90 */           this.lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  94 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  97 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  98 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, CFG.PADDING * 2, false, true);
/*  99 */     Images.gradientXY.draw(oSB, tX + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, tWidth, CFG.PADDING * 2);
/*     */     
/* 101 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 102 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, tX + iTranslateX, getPosY() + iTranslateY, tWidth, getHeight(), 1.0F);
/*     */     
/* 104 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 105 */     Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, tWidth, 1);
/* 106 */     Images.gradientFull.draw(oSB, tX + iTranslateX, getPosY() + iTranslateY, tWidth, 1);
/*     */     
/* 108 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public Color getColorBar() {
/* 112 */     return DiplomacyManager.COLOR_RED;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 117 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeHovered() {
/* 122 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon_Diplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */