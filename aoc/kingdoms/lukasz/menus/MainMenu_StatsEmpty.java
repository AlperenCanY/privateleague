/*    */ package aoc.kingdoms.lukasz.menus;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.View;
/*    */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class MainMenu_StatsEmpty
/*    */   extends Menu
/*    */ {
/*    */   public MainMenu_StatsEmpty() {
/* 16 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 18 */     menuElements.add(new Empty(0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT)
/*    */         {
/*    */           public void actionElement() {
/* 21 */             MainMenu_Stats.disposeFlags();
/* 22 */             Game.menuManager.setViewID(View.MAINMENU);
/*    */           }
/*    */         });
/* 25 */     ((MenuElement)menuElements.get(menuElements.size() - 1)).setClickable(true);
/*    */     
/* 27 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onHovered() {
/* 32 */     super.onHovered();
/*    */     
/* 34 */     Game.menuManager.setOrderOfMenu_MainMenu_Stats();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\MainMenu_StatsEmpty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */