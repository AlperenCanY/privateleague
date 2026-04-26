/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_Core
/*     */   extends Text_StaticBG
/*     */ {
/*  18 */   protected static long lTimeAnimation = 0L;
/*  19 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   public int id;
/*     */   
/*     */   public Text_StaticBG_Core(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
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
/*     */     try {
/*  36 */       if ((Game.getProvince(this.id)).coreCreation != null) {
/*  37 */         oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  38 */         Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */         
/*  40 */         oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  41 */         Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * (1.0F - (Game.getProvince(this.id)).coreCreation.daysLeft / (Game.getProvince(this.id)).coreCreation.investTime)), getHeight(), getWidth());
/*  42 */         oSB.setColor(Color.WHITE);
/*     */         
/*  44 */         oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.2F));
/*  45 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  46 */         oSB.setColor(Color.WHITE);
/*     */       }
/*  48 */       else if (Game.getProvince(this.id).haveACore(Game.player.iCivID)) {
/*  49 */         Game.addSimpleTask(new Game.SimpleTask("rebuildCore")
/*     */             {
/*     */               public void update() {
/*  52 */                 Game.menuManager.rebuildInGame_CoreSavePos();
/*  53 */                 Game.menuManager.setVisibleInGame_Court(true);
/*     */                 
/*  55 */                 InGame_Court.lTime = 0L;
/*     */               }
/*     */             });
/*     */       } 
/*  59 */     } catch (Exception ex) {
/*  60 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  63 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  64 */       if (animationState == 0) {
/*  65 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  67 */         oSB.setColor(ButtonGame.getColorLine());
/*  68 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  69 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  71 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  72 */           animationState++;
/*  73 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  77 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  79 */         oSB.setColor(ButtonGame.getColorLine());
/*  80 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  81 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  83 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  84 */           animationState = 0;
/*  85 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  89 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  92 */     oSB.setColor(Color.WHITE);
/*     */     
/*  94 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/*  99 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 104 */     super.setIsHovered(isHovered);
/*     */     
/* 106 */     lTimeAnimation = CFG.currentTimeMillis;
/* 107 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Core.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */