/*    */ package aoc.kingdoms.lukasz.menusInGame;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.View;
/*    */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopDate;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class InGame_HideUI
/*    */   extends Menu
/*    */ {
/*    */   public static boolean addDate = true;
/*    */   
/*    */   public InGame_HideUI() {
/* 25 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 27 */     if (addDate) {
/* 28 */       menuElements.add(new ButtonTopDate(Game_Calendar.getCurrentDate(), 0, InGame.topStatsHeight)
/*    */           {
/*    */             public int getSFX() {
/* 31 */               return Game.gameThread.play ? SoundsManager.SOUND_CLICK_TOP : SoundsManager.PLAY;
/*    */             }
/*    */ 
/*    */             
/*    */             public void actionElement() {
/* 36 */               if (SteamMultiManager.isHost()) {
/* 37 */                 Game.gameThread.play = !Game.gameThread.play;
/* 38 */                 M_GameState.updateGameState();
/*    */               } else {
/*    */                 
/* 41 */                 M_GameState.nonHostPlayPauseAction();
/*    */               } 
/*    */             }
/*    */ 
/*    */             
/*    */             public int getPosX() {
/* 47 */               return CFG.GAME_WIDTH - InGame.getDatePadding() - getWidth();
/*    */             }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/*    */             protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */           });
/*    */     }
/* 57 */     menuElements.add(new Empty(0, 0, CFG.GAME_WIDTH / 4, CFG.GAME_HEIGHT / 4)
/*    */         {
/*    */           public void actionElement() {
/* 60 */             Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/*    */           }
/*    */         });
/* 63 */     ((MenuElement)menuElements.get(menuElements.size() - 1)).setClickable(true);
/*    */     
/* 65 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_HideUI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */