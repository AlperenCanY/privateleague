/*     */ package aoc.kingdoms.lukasz.menusInGame.Info;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_InfoTop;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_Info_2
/*     */   extends Menu
/*     */ {
/*  23 */   public static int iCivID = 0;
/*  24 */   public static int iCivID2 = 0;
/*     */   
/*  26 */   public static int TIME_IN_VIEW = 3500;
/*     */   
/*  28 */   public final int ANIMATION_TIME = 225;
/*  29 */   public long lTime = 0L;
/*     */   
/*     */   public static int iInfoY;
/*     */   
/*     */   public static boolean hideAnimation = false;
/*     */   
/*  35 */   public static float fAnimationPerc = 1.0F;
/*  36 */   public static int iAnimationWidth = 1;
/*     */   
/*     */   public InGame_Info_2(String sText, String sText2) {
/*  39 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  41 */     iInfoY = ButtonFlag.getButtonHeight() + CFG.PADDING * 4;
/*     */     
/*  43 */     menuElements.add(new Text_InfoTop(sText, CFG.FONT_REGULAR, -1, CFG.GAME_WIDTH / 2 - getInfoBoxWidth() / 2, iInfoY, 
/*     */           
/*  45 */           ImageManager.getImage(Images.infoBox2).getWidth(), 
/*  46 */           ImageManager.getImage(Images.infoBox2).getHeight() * 3 / 5)
/*     */         {
/*     */           public void actionElement() {
/*  49 */             InGame_Info_2.this.setVisible(false);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/*  54 */             if (isActive)
/*  55 */               return new Color(Colors.COLOR_TOP_STATS_ACTIVE.r, Colors.COLOR_TOP_STATS_ACTIVE.g, Colors.COLOR_TOP_STATS_ACTIVE.b, 1.0F * InGame_Info_2.fAnimationPerc); 
/*  56 */             if (getIsHovered()) {
/*  57 */               return new Color(Colors.COLOR_TOP_STATS_HOVER.r, Colors.COLOR_TOP_STATS_HOVER.g, Colors.COLOR_TOP_STATS_HOVER.b, 1.0F * InGame_Info_2.fAnimationPerc);
/*     */             }
/*     */             
/*  60 */             return new Color(Colors.COLOR_INFO_BOX2.r, Colors.COLOR_INFO_BOX2.g, Colors.COLOR_INFO_BOX2.b, 1.0F * InGame_Info_2.fAnimationPerc);
/*     */           }
/*     */         });
/*     */     
/*  64 */     menuElements.add(new Text_InfoTop(sText2, CFG.FONT_REGULAR_SMALL, -1, CFG.GAME_WIDTH / 2 - getInfoBoxWidth() / 2, iInfoY + 
/*  65 */           ImageManager.getImage(Images.infoBox2).getHeight() / 2, 
/*  66 */           ImageManager.getImage(Images.infoBox2).getWidth(), 
/*  67 */           ImageManager.getImage(Images.infoBox2).getHeight() / 2)
/*     */         {
/*     */           protected Color getColor(boolean isActive)
/*     */           {
/*  71 */             if (isActive)
/*  72 */               return new Color(Colors.COLOR_TOP_STATS_ACTIVE.r, Colors.COLOR_TOP_STATS_ACTIVE.g, Colors.COLOR_TOP_STATS_ACTIVE.b, 1.0F * InGame_Info_2.fAnimationPerc); 
/*  73 */             if (getIsHovered()) {
/*  74 */               return new Color(Colors.COLOR_TOP_STATS_HOVER.r, Colors.COLOR_TOP_STATS_HOVER.g, Colors.COLOR_TOP_STATS_HOVER.b, 1.0F * InGame_Info_2.fAnimationPerc);
/*     */             }
/*     */             
/*  77 */             return new Color(Colors.COLOR_INFO_BOX2_BOT.r, Colors.COLOR_INFO_BOX2_BOT.g, Colors.COLOR_INFO_BOX2_BOT.b, 1.0F * InGame_Info_2.fAnimationPerc);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  82 */             InGame_Info_2.this.setVisible(false);
/*     */           }
/*     */         });
/*     */     
/*  86 */     InGame_Info.imgID = Images.infoLegacy;
/*     */     
/*  88 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, false);
/*     */     
/*  90 */     Game.soundsManager.playSound(SoundsManager.INFO_BOX);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  95 */     if (hideAnimation) {
/*  96 */       if (this.lTime + 225L >= CFG.currentTimeMillis) {
/*  97 */         fAnimationPerc = 1.0F - (float)(CFG.currentTimeMillis - this.lTime) / 225.0F;
/*  98 */         fAnimationPerc = Math.max(0.0F, fAnimationPerc);
/*     */       } else {
/* 100 */         fAnimationPerc = 0.0F;
/* 101 */         setVisible(false);
/*     */       } 
/*     */       
/* 104 */       iAnimationWidth = (int)(ImageManager.getImage(Images.infoBox2).getWidth() * fAnimationPerc);
/*     */     } else {
/*     */       
/* 107 */       if (this.lTime + 225L >= CFG.currentTimeMillis) {
/* 108 */         fAnimationPerc = (float)(CFG.currentTimeMillis - this.lTime) / 225.0F;
/* 109 */         fAnimationPerc = Math.min(1.0F, fAnimationPerc);
/*     */       } else {
/* 111 */         fAnimationPerc = 1.0F;
/*     */       } 
/*     */       
/* 114 */       iAnimationWidth = (int)(ImageManager.getImage(Images.infoBox2).getWidth() * fAnimationPerc);
/*     */       
/* 116 */       if (this.lTime + TIME_IN_VIEW <= CFG.currentTimeMillis) {
/* 117 */         hideAnimation = true;
/* 118 */         this.lTime = CFG.currentTimeMillis;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 123 */     drawInfoBox(oSB, CFG.GAME_WIDTH / 2 - getInfoBoxWidthTotalAnimation() / 2, iInfoY);
/*     */     
/* 125 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawInfoBox(SpriteBatch oSB, int iX, int iY) {
/* 130 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F * fAnimationPerc));
/* 131 */     Images.gradientXY.draw(oSB, iX, iY - getInfoBoxHeightTotal() / 4, getInfoBoxWidthTotalAnimation(), getInfoBoxHeightTotal() / 2 + getInfoBoxHeightTotal() / 4);
/* 132 */     Images.gradientXY.draw(oSB, iX, iY + getInfoBoxHeightTotal() / 2, getInfoBoxWidthTotalAnimation(), getInfoBoxHeightTotal() * 3 / 4, false, true);
/* 133 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/* 136 */     if (hideAnimation) {
/* 137 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * fAnimationPerc));
/*     */     }
/*     */     
/* 140 */     ImageManager.getImage(InGame_Info.imgID).draw(oSB, iX + getInfoBoxWidthTotalAnimation() / 2 - (int)(ImageManager.getImage(InGame_Info.imgID).getWidth() * (0.5F + 0.5F * fAnimationPerc) / 2.0F), iY + 
/* 141 */         getInfoBoxHeightTotal() / 2 - (int)(ImageManager.getImage(InGame_Info.imgID).getHeight() * (0.5F + 0.5F * fAnimationPerc) / 2.0F), 
/* 142 */         (int)(ImageManager.getImage(InGame_Info.imgID).getWidth() * (0.5F + 0.5F * fAnimationPerc)), 
/* 143 */         (int)(ImageManager.getImage(InGame_Info.imgID).getHeight() * (0.5F + 0.5F * fAnimationPerc)));
/*     */ 
/*     */     
/* 146 */     ImageManager.getImage(Images.infoBox2).draw(oSB, iX, iY, iAnimationWidth, ImageManager.getImage(Images.infoBox2).getHeight());
/*     */     
/* 148 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getInfoBoxWidth() {
/* 192 */     return ImageManager.getImage(Images.infoBox2).getWidth();
/*     */   }
/*     */   
/*     */   public int getInfoBoxHeightTotal() {
/* 196 */     return ImageManager.getImage(Images.infoBox2).getHeight();
/*     */   }
/*     */   
/*     */   public int getInfoBoxWidthTotalAnimation() {
/* 200 */     return iAnimationWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 205 */     super.setVisible(visible);
/*     */     
/* 207 */     if (visible) {
/* 208 */       this.lTime = CFG.currentTimeMillis;
/* 209 */       hideAnimation = false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Info\InGame_Info_2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */