/*    */ package aoc.kingdoms.lukasz.league.puppet.sale;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import java.lang.reflect.Field;
/*    */ import java.util.List;
/*    */ 
/*    */ public final class VassalSalePopup
/*    */ {
/*    */   public static final int MENU_ID_OFFER = 901;
/*    */   public static final int MENU_ID_MESSAGE = 902;
/*    */   
/*    */   public static void open(Menu paramMenu, int paramInt, String paramString) {
/*    */     try {
/* 17 */       Field field = Game.menuManager.getClass().getDeclaredField("menus");
/* 18 */       field.setAccessible(true);
/* 19 */       List<List> list = (List)field.get(Game.menuManager);
/* 20 */       List<Menu> list1 = list.get(Game.menuManager.IN_GAME);
/* 21 */       list1.set(Game.menuManager.IN_GAME_POP_UP, paramMenu);
/* 22 */       ((Menu)list1.get(Game.menuManager.IN_GAME_POP_UP)).setVisible(true);
/* 23 */       Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_POP_UP);
/* 24 */       MenuManager.IN_GAME_POP_UP_MENU_ID = paramInt;
/* 25 */     } catch (Exception exception) {
/* 26 */       CFG.exceptionStack(exception);
/* 27 */       Game.menuManager.addToast_Error(paramString);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void close() {
/* 32 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\sale\VassalSalePopup.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */