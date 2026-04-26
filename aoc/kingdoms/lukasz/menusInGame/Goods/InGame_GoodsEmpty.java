/*    */ package aoc.kingdoms.lukasz.menusInGame.Goods;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class InGame_GoodsEmpty
/*    */   extends Menu
/*    */ {
/*    */   public InGame_GoodsEmpty() {
/* 15 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 17 */     menuElements.add(new Empty(0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT)
/*    */         {
/*    */           public void actionElement() {
/* 20 */             Game.menuManager.setVisibleInGame_Goods(false);
/*    */           }
/*    */         });
/* 23 */     ((MenuElement)menuElements.get(menuElements.size() - 1)).setClickable(true);
/*    */     
/* 25 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onHovered() {
/* 30 */     super.onHovered();
/*    */     
/* 32 */     Game.menuManager.setOrderOfMenu_InGameGoods();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Goods\InGame_GoodsEmpty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */