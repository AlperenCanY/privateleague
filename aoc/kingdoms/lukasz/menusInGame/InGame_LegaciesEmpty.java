/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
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
/*     */ public class InGame_LegaciesEmpty
/*     */   extends Menu
/*     */ {
/*     */   public InGame_LegaciesEmpty() {
/*  33 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  35 */     menuElements.add(new Text_Static(GameValues.text.VERSION, CFG.FONT_REGULAR_SMALL, -1, CFG.GAME_WIDTH - CFG.BUTTON_HEIGHT3, 0, CFG.BUTTON_HEIGHT3, CFG.BUTTON_HEIGHT3)
/*     */         {
/*     */           public void actionElement() {
/*  38 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_LegaciesEmpty.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_LegaciesEmpty.this.getMenuPosY(), getWidth(), getHeight())
/*     */                 {
/*     */                   public Color getColor() {
/*  41 */                     return DiplomacyManager.COLOR_WAR;
/*     */                   }
/*     */                 });
/*     */             
/*  45 */             Game.addSimpleTask(new Game.SimpleTask("loadBackground")
/*     */                 {
/*     */                   public void update() {
/*  48 */                     InitGame.loadBackground();
/*     */                     
/*  50 */                     MainMenu.bgTIME = System.currentTimeMillis();
/*  51 */                     MainMenu.bgTIME_CHANGE = System.currentTimeMillis();
/*  52 */                     MainMenu.bgAlpha = 0.0F;
/*     */                   }
/*     */                 });
/*     */           }
/*     */         });
/*     */     
/*  58 */     menuElements.add(new Empty(0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/*  61 */             Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/*     */           }
/*     */         });
/*  64 */     ((MenuElement)menuElements.get(menuElements.size() - 1)).setClickable(true);
/*     */     
/*  66 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  71 */     if (MainMenu.bgAlpha < 1.0F) {
/*  72 */       oSB.setColor(0.0F, 0.0F, 0.0F, 1.0F);
/*  73 */       Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/*  75 */       MainMenu.bgAlpha = Math.min(1.0F, (float)(CFG.currentTimeMillis - MainMenu.bgTIME) / GameValues.text.MAIN_MENU_BG_ANIMATION_TIME);
/*     */     } 
/*     */     
/*  78 */     oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F * MainMenu.bgAlpha));
/*  79 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*  80 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, MainMenu.bgAlpha));
/*     */     
/*  82 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  84 */     InitGame.background.getTexture().bind(1);
/*  85 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  87 */     ImageManager.getImage(Images.gradientHorizontal2).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*  88 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/*  90 */     oSB.flush();
/*  91 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  93 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F * MainMenu.bgAlpha));
/*     */     
/*  95 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, iTranslateX, 0, CFG.LEFT_MENU_WIDTH / 2, CFG.GAME_HEIGHT);
/*  96 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, CFG.GAME_WIDTH - CFG.LEFT_MENU_WIDTH / 2 + iTranslateX, 0, CFG.LEFT_MENU_WIDTH / 2, CFG.GAME_HEIGHT, true, false);
/*     */     
/*  98 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, 0, CFG.GAME_WIDTH, CFG.LEFT_MENU_WIDTH / 2);
/*  99 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, 0 + CFG.GAME_HEIGHT - CFG.LEFT_MENU_WIDTH / 2, CFG.GAME_WIDTH, CFG.LEFT_MENU_WIDTH / 2, false, true);
/*     */     
/* 101 */     oSB.setColor(Color.WHITE);
/*     */     
/* 103 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.65F * MainMenu.bgAlpha));
/*     */     
/* 105 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 109 */     oSB.setColor(Color.WHITE);
/*     */     
/* 111 */     oSB.setColor(MainMenu.sparksColors);
/* 112 */     MenuManager.sparksAnimation.draw2(oSB, iTranslateX, CFG.GAME_HEIGHT - Images.sparkHeight + iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight);
/* 113 */     MenuManager.sparksAnimationHover.draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight, false, true);
/* 114 */     oSB.setColor(Color.WHITE);
/*     */     
/* 116 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 121 */     super.onHovered();
/*     */     
/* 123 */     Game.menuManager.setOrderOfMenu_InGameLegacies();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_LegaciesEmpty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */