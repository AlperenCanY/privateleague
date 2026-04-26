/*    */ package aoc.kingdoms.lukasz.menusInGame;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.View;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonPlay;
/*    */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*    */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InGame_GameLost
/*    */   extends Menu
/*    */ {
/*    */   public static final int ANIMATION_TIME = 500;
/* 31 */   public static long lTime = 0L;
/*    */   
/*    */   public InGame_GameLost() {
/* 34 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 36 */     menuElements.add(new ButtonPlay(Game.lang.get("Continue"), 1, -1, CFG.GAME_WIDTH - ImageManager.getImage(Images.buttonPlay).getWidth(), CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight(), false)
/*    */         {
/*    */           public void actionElement() {
/* 39 */             Game.setActiveProvinceID(-1);
/* 40 */             ProvinceBorderManager.clearProvinceBorder();
/*    */             
/* 42 */             MainMenu.canContinue = false;
/*    */             
/* 44 */             Game.menuManager.setViewID(View.MAINMENU);
/*    */           }
/*    */         });
/*    */     
/* 48 */     menuElements.add(new ButtonPlay(Game.lang.get("SpectatorMode"), 1, -1, 0, CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight(), true)
/*    */         {
/*    */           public void actionElement() {
/* 51 */             Game.SPECTATOR_MODE = true;
/* 52 */             Game.player.iCivID = 0;
/*    */             
/* 54 */             Game.setActiveProvinceID(-1);
/* 55 */             ProvinceBorderManager.clearProvinceBorder();
/*    */             
/* 57 */             Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/*    */           }
/*    */         });
/*    */     
/* 61 */     lTime = CFG.currentTimeMillis;
/*    */     
/* 63 */     menuElements.add(new Text_Static(Game.lang.get("YouHaveBeenDefeated"), -1, 0, 0, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT)
/*    */         {
/*    */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 66 */             oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 67 */             Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 68 */             oSB.setColor(Color.WHITE);
/*    */             
/* 70 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*    */           }
/*    */ 
/*    */           
/*    */           protected Color getColor(boolean isActive) {
/* 75 */             return Colors.HOVER_GOLD;
/*    */           }
/*    */         });
/*    */     
/* 79 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 84 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 85 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.BUTTON_HEIGHT / 2);
/*    */ 
/*    */     
/* 88 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.BUTTON_HEIGHT / 2 + iTranslateY, getWidth(), CFG.BUTTON_HEIGHT / 2, false, true);
/*    */     
/* 90 */     oSB.setColor(Color.WHITE);
/*    */ 
/*    */     
/* 93 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_GameLost.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */