/*    */ package aoc.kingdoms.lukasz.league.puppet;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_PuppetControls;
/*    */ import java.lang.reflect.Field;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class LeaguePuppetControlsMenu
/*    */ {
/*    */   public static void open() {
/*    */     try {
/* 16 */       Field field = Game.menuManager.getClass().getDeclaredField("menus");
/* 17 */       field.setAccessible(true);
/* 18 */       List<List> list = (List)field.get(Game.menuManager);
/* 19 */       List<InGame_Civ_PuppetControls> list1 = list.get(Game.menuManager.IN_GAME);
/* 20 */       list1.set(Game.menuManager.IN_GAME_CIV, new InGame_Civ_PuppetControls());
/* 21 */       Game.menuManager.setVisibleInGame_Civ(true);
/* 22 */       InGame_Civ.enabledByScaleOut = false;
/* 23 */       if (Game.menuManager.getVisibleInGame_CivBonuses()) {
/* 24 */         Game.menuManager.setVisibleInGame_CivBonuses(false);
/*    */       }
/* 26 */     } catch (Exception exception) {
/* 27 */       CFG.exceptionStack(exception);
/* 28 */       Game.menuManager.addToast_Error("Puppet Kontrolleri acilamadi.");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\LeaguePuppetControlsMenu.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */