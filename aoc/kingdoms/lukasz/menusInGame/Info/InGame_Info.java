/*     */ package aoc.kingdoms.lukasz.menusInGame.Info;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_InfoTop;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Info
/*     */   extends Menu
/*     */ {
/*  26 */   public static int iCivID = 0;
/*  27 */   public static int iCivID2 = 0;
/*     */   
/*  29 */   public static int TIME_IN_VIEW = 3500;
/*     */   
/*  31 */   public final int ANIMATION_TIME = 225;
/*  32 */   public long lTime = 0L;
/*     */   
/*     */   public static int iInfoY;
/*     */   
/*     */   public static boolean hideAnimation = false;
/*     */   
/*  38 */   public static float fAnimationPerc = 1.0F;
/*  39 */   public static int iAnimationWidth = 1;
/*     */   
/*     */   public static int imgID;
/*     */   
/*     */   public InGame_Info(String sText, String sText2) {
/*  44 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  46 */     iInfoY = ButtonFlag.getButtonHeight() + CFG.PADDING * 4;
/*     */     
/*  48 */     menuElements.add(new Text_InfoTop(sText, CFG.FONT_REGULAR, -1, CFG.GAME_WIDTH / 2 - getInfoBoxWidth() / 2, iInfoY + 
/*  49 */           ImageManager.getImage(Images.infoTop).getHeight(), 
/*  50 */           ImageManager.getImage(Images.infoBox).getWidth(), 
/*  51 */           ImageManager.getImage(Images.infoBox).getHeight() * 3 / 5)
/*     */         {
/*     */           public void actionElement() {
/*  54 */             InGame_Info.this.setVisible(false);
/*     */           }
/*     */         });
/*     */     
/*  58 */     menuElements.add(new Text_InfoTop(sText2, CFG.FONT_REGULAR_SMALL, -1, CFG.GAME_WIDTH / 2 - getInfoBoxWidth() / 2, iInfoY + 
/*  59 */           ImageManager.getImage(Images.infoTop).getHeight() + ImageManager.getImage(Images.infoBox).getHeight() / 2, 
/*  60 */           ImageManager.getImage(Images.infoBox).getWidth(), 
/*  61 */           ImageManager.getImage(Images.infoBox).getHeight() / 2)
/*     */         {
/*     */           protected Color getColor(boolean isActive)
/*     */           {
/*  65 */             if (isActive)
/*  66 */               return new Color(Colors.COLOR_TOP_STATS_ACTIVE.r, Colors.COLOR_TOP_STATS_ACTIVE.g, Colors.COLOR_TOP_STATS_ACTIVE.b, 1.0F * InGame_Info.fAnimationPerc); 
/*  67 */             if (getIsHovered()) {
/*  68 */               return new Color(Colors.COLOR_TOP_STATS_HOVER.r, Colors.COLOR_TOP_STATS_HOVER.g, Colors.COLOR_TOP_STATS_HOVER.b, 1.0F * InGame_Info.fAnimationPerc);
/*     */             }
/*     */             
/*  71 */             return new Color(Colors.COLOR_INFO_BOX.r, Colors.COLOR_INFO_BOX.g, Colors.COLOR_INFO_BOX.b, 1.0F * InGame_Info.fAnimationPerc);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  76 */             InGame_Info.this.setVisible(false);
/*     */           }
/*     */         });
/*     */     
/*  80 */     imgID = Images.infoLegacy;
/*     */     
/*  82 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, false);
/*     */     
/*  84 */     Game.soundsManager.playSound(SoundsManager.INFO_BOX);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  89 */     if (hideAnimation) {
/*  90 */       if (this.lTime + 225L >= CFG.currentTimeMillis) {
/*  91 */         fAnimationPerc = 1.0F - (float)(CFG.currentTimeMillis - this.lTime) / 225.0F;
/*  92 */         fAnimationPerc = Math.max(0.0F, fAnimationPerc);
/*     */       } else {
/*  94 */         fAnimationPerc = 0.0F;
/*  95 */         setVisible(false);
/*     */       } 
/*     */       
/*  98 */       iAnimationWidth = (int)(ImageManager.getImage(Images.infoBox).getWidth() * fAnimationPerc);
/*     */     } else {
/*     */       
/* 101 */       if (this.lTime + 225L >= CFG.currentTimeMillis) {
/* 102 */         fAnimationPerc = (float)(CFG.currentTimeMillis - this.lTime) / 225.0F;
/* 103 */         fAnimationPerc = Math.min(1.0F, fAnimationPerc);
/*     */       } else {
/* 105 */         fAnimationPerc = 1.0F;
/*     */       } 
/*     */       
/* 108 */       iAnimationWidth = (int)(ImageManager.getImage(Images.infoBox).getWidth() * fAnimationPerc);
/*     */       
/* 110 */       if (this.lTime + TIME_IN_VIEW <= CFG.currentTimeMillis) {
/* 111 */         hideAnimation = true;
/* 112 */         this.lTime = CFG.currentTimeMillis;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 117 */     drawInfoBox(oSB, CFG.GAME_WIDTH / 2 - getInfoBoxWidthTotalAnimation() / 2, iInfoY);
/*     */     
/* 119 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawInfoBox(SpriteBatch oSB, int iX, int iY) {
/* 124 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F * fAnimationPerc));
/* 125 */     Images.gradientXY.draw(oSB, iX, iY - getInfoBoxHeightTotal() / 4, getInfoBoxWidthTotalAnimation(), getInfoBoxHeightTotal() / 2 + getInfoBoxHeightTotal() / 4);
/* 126 */     Images.gradientXY.draw(oSB, iX, iY + getInfoBoxHeightTotal() / 2, getInfoBoxWidthTotalAnimation(), getInfoBoxHeightTotal() * 3 / 4, false, true);
/* 127 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/* 130 */     if (hideAnimation) {
/* 131 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * fAnimationPerc));
/*     */     }
/*     */     
/* 134 */     ImageManager.getImage(imgID).draw(oSB, iX + getInfoBoxWidthTotalAnimation() / 2 - (int)(ImageManager.getImage(imgID).getWidth() * (0.5F + 0.5F * fAnimationPerc) / 2.0F), iY + 
/* 135 */         getInfoBoxHeightTotal() / 2 - (int)(ImageManager.getImage(imgID).getHeight() * (0.5F + 0.5F * fAnimationPerc) / 2.0F), 
/* 136 */         (int)(ImageManager.getImage(imgID).getWidth() * (0.5F + 0.5F * fAnimationPerc)), 
/* 137 */         (int)(ImageManager.getImage(imgID).getHeight() * (0.5F + 0.5F * fAnimationPerc)));
/*     */     
/* 139 */     ImageManager.getImage(Images.infoLeft).draw(oSB, iX, iY);
/* 140 */     ImageManager.getImage(Images.infoTop).draw(oSB, iX + ImageManager.getImage(Images.infoLeft).getWidth(), iY, iAnimationWidth, ImageManager.getImage(Images.infoTop).getHeight());
/* 141 */     ImageManager.getImage(Images.infoBox).draw(oSB, iX + ImageManager.getImage(Images.infoLeft).getWidth(), iY + ImageManager.getImage(Images.infoTop).getHeight(), iAnimationWidth, ImageManager.getImage(Images.infoBox).getHeight());
/* 142 */     ImageManager.getImage(Images.infoBot).draw(oSB, iX + ImageManager.getImage(Images.infoLeft).getWidth(), iY + ImageManager.getImage(Images.infoTop).getHeight() + ImageManager.getImage(Images.infoBox).getHeight(), iAnimationWidth, ImageManager.getImage(Images.infoBot).getHeight());
/* 143 */     ImageManager.getImage(Images.infoRight).draw(oSB, iX + ImageManager.getImage(Images.infoLeft).getWidth() + iAnimationWidth, iY);
/*     */     
/* 145 */     oSB.setColor(Color.WHITE);
/*     */     
/* 147 */     if (iCivID != 0) {
/* 148 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 150 */       if (iCivID < 0) {
/* 151 */         ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*     */       } else {
/* 153 */         Game.getCiv(iCivID).getFlag().getTexture().bind(1);
/*     */       } 
/*     */       
/* 156 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 158 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F * fAnimationPerc));
/*     */       
/* 160 */       ImageManager.getImage(Images.infoMaskLeft).draw(oSB, iX, iY, 
/*     */ 
/*     */           
/* 163 */           ImageManager.getImage(Images.infoMaskLeft).getWidth(), ImageManager.getImage(Images.infoMaskLeft).getHeight());
/*     */       
/* 165 */       oSB.flush();
/* 166 */       oSB.setShader(Renderer.shaderDefault);
/*     */     } 
/* 168 */     oSB.setColor(Color.WHITE);
/*     */     
/* 170 */     if (iCivID2 != 0) {
/* 171 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 173 */       if (iCivID2 < 0) {
/* 174 */         ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*     */       } else {
/* 176 */         Game.getCiv(iCivID2).getFlag().getTexture().bind(1);
/*     */       } 
/*     */       
/* 179 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 181 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F * fAnimationPerc));
/*     */       
/* 183 */       ImageManager.getImage(Images.infoMaskRight).draw(oSB, iX + 
/* 184 */           getInfoBoxWidthTotalAnimation() - ImageManager.getImage(Images.infoMaskRight).getWidth(), iY, 
/*     */           
/* 186 */           ImageManager.getImage(Images.infoMaskRight).getWidth(), ImageManager.getImage(Images.infoMaskRight).getHeight());
/*     */       
/* 188 */       oSB.flush();
/* 189 */       oSB.setShader(Renderer.shaderDefault);
/*     */     } 
/*     */     
/* 192 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public int getInfoBoxWidth() {
/* 196 */     return ImageManager.getImage(Images.infoBox).getWidth();
/*     */   }
/*     */   
/*     */   public int getInfoBoxWidthTotal() {
/* 200 */     return ImageManager.getImage(Images.infoLeft).getWidth() + ImageManager.getImage(Images.infoBox).getWidth() + ImageManager.getImage(Images.infoRight).getWidth();
/*     */   }
/*     */   
/*     */   public int getInfoBoxHeightTotal() {
/* 204 */     return ImageManager.getImage(Images.infoLeft).getHeight();
/*     */   }
/*     */   
/*     */   public int getInfoBoxWidthTotalAnimation() {
/* 208 */     return ImageManager.getImage(Images.infoLeft).getWidth() + iAnimationWidth + ImageManager.getImage(Images.infoRight).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 213 */     super.setVisible(visible);
/*     */     
/* 215 */     if (visible) {
/* 216 */       this.lTime = CFG.currentTimeMillis;
/* 217 */       hideAnimation = false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Info\InGame_Info.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */