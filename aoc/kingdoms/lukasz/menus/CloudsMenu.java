/*     */ package aoc.kingdoms.lukasz.menus;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class CloudsMenu
/*     */   extends Menu
/*     */ {
/*  21 */   public static View goToView = View.NEW_GAME;
/*     */   
/*  23 */   public int iAnimationTime = 750;
/*  24 */   public long lTime = 0L;
/*     */   
/*  26 */   public List<CloudAnimation> lClouds = new ArrayList<>();
/*     */   public boolean viewChanged = false;
/*     */   
/*     */   public class CloudAnimation
/*     */   {
/*     */     int iCloudID;
/*     */     int iPosX;
/*     */     int iPosY;
/*     */     float fAlpha;
/*     */     float fRotation;
/*     */     
/*     */     public CloudAnimation(int iCloudID, int iPosX, int iPosY) {
/*  38 */       this.iCloudID = iCloudID;
/*  39 */       this.iPosX = iPosX - ((Image)Game.cloudsAnimation.imageCloud.get(iCloudID)).getWidth() / 2;
/*  40 */       this.iPosY = iPosY - ((Image)Game.cloudsAnimation.imageCloud.get(iCloudID)).getHeight() / 2;
/*  41 */       this.fAlpha = 0.1F + Game.oR.nextInt(250) / 1000.0F;
/*  42 */       this.fRotation = Game.oR.nextInt(360);
/*     */     }
/*     */   }
/*     */   
/*     */   public CloudsMenu() {
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     menuElements.add(new Empty(0, 0, 1, 1));
/*     */     
/*  51 */     this.lTime = CFG.currentTimeMillis;
/*     */     
/*  53 */     if (Game.cloudsAnimation.imageCloud.size() > 0) {
/*  54 */       int i; for (i = 0; i < CFG.GAME_WIDTH / 250; i++) {
/*  55 */         int tCloudID = Game.oR.nextInt(Game.cloudsAnimation.imageCloud.size());
/*  56 */         this.lClouds.add(new CloudAnimation(tCloudID, Game.oR.nextInt(CFG.GAME_WIDTH), Game.oR.nextInt(CFG.GAME_HEIGHT / 4)));
/*  57 */         this.lClouds.add(new CloudAnimation(tCloudID, Game.oR.nextInt(CFG.GAME_WIDTH), CFG.GAME_HEIGHT - Game.oR.nextInt(CFG.GAME_HEIGHT / 4)));
/*     */         
/*  59 */         this.lClouds.add(new CloudAnimation(tCloudID, Game.oR.nextInt(CFG.GAME_WIDTH / 4), Game.oR.nextInt(CFG.GAME_HEIGHT)));
/*  60 */         this.lClouds.add(new CloudAnimation(tCloudID, CFG.GAME_WIDTH - Game.oR.nextInt(CFG.GAME_WIDTH / 4), Game.oR.nextInt(CFG.GAME_HEIGHT)));
/*     */       } 
/*     */       
/*  63 */       for (i = 0; i < CFG.GAME_WIDTH / 600; i++) {
/*  64 */         int tCloudID = Game.oR.nextInt(Game.cloudsAnimation.imageCloud.size());
/*  65 */         this.lClouds.add(new CloudAnimation(tCloudID, Game.oR.nextInt(CFG.GAME_WIDTH), Game.oR.nextInt(CFG.GAME_HEIGHT)));
/*     */       } 
/*     */     } 
/*     */     
/*  69 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  74 */     float fAlpha = Math.min(1.0F, (float)(CFG.currentTimeMillis - this.lTime) / this.iAnimationTime);
/*  75 */     float fPos = fAlpha;
/*     */ 
/*     */     
/*  78 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F * fAlpha));
/*  79 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.BUTTON_HEIGHT / 2);
/*     */ 
/*     */     
/*  82 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.BUTTON_HEIGHT / 2 + iTranslateY, getWidth(), CFG.BUTTON_HEIGHT / 2, false, true);
/*     */     
/*  84 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  87 */     fAlpha = 1.0F - Math.min(1.0F, (float)(CFG.currentTimeMillis - this.lTime) / this.iAnimationTime);
/*     */     
/*  89 */     int gradientH = (int)(CFG.GAME_HEIGHT * 0.2F * fAlpha);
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
/* 109 */     for (int i = this.lClouds.size() - 1; i >= 0; i--) {
/* 110 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, ((CloudAnimation)this.lClouds.get(i)).fAlpha * fAlpha));
/*     */       
/* 112 */       if (((CloudAnimation)this.lClouds.get(i)).iPosX < CFG.GAME_WIDTH / 2) {
/* 113 */         ((Image)Game.cloudsAnimation.imageCloud.get(((CloudAnimation)this.lClouds.get(i)).iCloudID)).draw(oSB, ((CloudAnimation)this.lClouds.get(i)).iPosX - (int)((CFG.GAME_WIDTH / 10) * fPos), ((CloudAnimation)this.lClouds.get(i)).iPosY, 1.0F, ((CloudAnimation)this.lClouds.get(i)).fRotation);
/*     */       } else {
/*     */         
/* 116 */         ((Image)Game.cloudsAnimation.imageCloud.get(((CloudAnimation)this.lClouds.get(i)).iCloudID)).draw(oSB, ((CloudAnimation)this.lClouds.get(i)).iPosX + (int)((CFG.GAME_WIDTH / 10) * fPos), ((CloudAnimation)this.lClouds.get(i)).iPosY, 1.0F, ((CloudAnimation)this.lClouds.get(i)).fRotation);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     oSB.setColor(Color.WHITE);
/* 124 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/* 126 */     if (CFG.currentTimeMillis - this.lTime > this.iAnimationTime && !this.viewChanged) {
/* 127 */       this.lClouds.clear();
/*     */       
/* 129 */       Game.menuManager.setViewID(goToView);
/*     */       
/* 131 */       this.viewChanged = true;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\CloudsMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */