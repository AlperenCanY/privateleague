/*    */ package aoc.kingdoms.lukasz.league.puppet;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*    */ import java.lang.reflect.Field;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public final class LeagueVassalActionMenu
/*    */ {
/*    */   public static void open(Menu paramMenu, String paramString) {
/*    */     try {
/* 15 */       Field field = Game.menuManager.getClass().getDeclaredField("menus");
/* 16 */       field.setAccessible(true);
/* 17 */       List<List> list = (List)field.get(Game.menuManager);
/* 18 */       List<Menu> list1 = list.get(Game.menuManager.IN_GAME);
/* 19 */       list1.set(Game.menuManager.IN_GAME_CIV, paramMenu);
/* 20 */       Game.menuManager.setVisibleInGame_Civ(true);
/* 21 */       InGame_Civ.enabledByScaleOut = false;
/* 22 */       if (Game.menuManager.getVisibleInGame_CivBonuses()) {
/* 23 */         Game.menuManager.setVisibleInGame_CivBonuses(false);
/*    */       }
/* 25 */     } catch (Exception exception) {
/* 26 */       CFG.exceptionStack(exception);
/* 27 */       Game.menuManager.addToast_Error(paramString);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\LeagueVassalActionMenu.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */