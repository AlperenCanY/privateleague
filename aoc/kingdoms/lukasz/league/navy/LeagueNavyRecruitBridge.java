/*    */ package aoc.kingdoms.lukasz.league.navy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy;
/*    */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy;
/*    */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy_Battlefield;
/*    */ import java.lang.reflect.Field;
/*    */ import java.util.List;
/*    */ 
/*    */ public class LeagueNavyRecruitBridge
/*    */ {
/*    */   private static Field menusField;
/*    */   
/*    */   private static List<Menu> getInGameMenus() throws Exception {
/* 18 */     if (menusField == null) {
/* 19 */       menusField = MenuManager.class.getDeclaredField("menus");
/* 20 */       menusField.setAccessible(true);
/*    */     } 
/* 22 */     List<List<Menu>> list = (List)menusField.get(Game.menuManager);
/* 23 */     return list.get(Game.menuManager.IN_GAME);
/*    */   }
/*    */   
/*    */   public static void showRecruitMenu() {
/*    */     try {
/* 28 */       List<Menu> list = getInGameMenus();
/* 29 */       Game.menuManager.inCreateNewArmy = false;
/* 30 */       InGame_RecruitNavy.key = null;
/* 31 */       list.set(Game.menuManager.IN_GAME_RECRUIT_ARMY, new InGame_RecruitNavy());
/* 32 */       Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY);
/* 33 */       ((Menu)list.get(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(false);
/* 34 */       ((Menu)list.get(Game.menuManager.IN_GAME_RECRUIT_ARMY)).setVisible(true);
/* 35 */       Game.menuManager.hideMenus_RecruitArmy(true);
/* 36 */     } catch (Exception exception) {
/* 37 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void showNewArmyMenu() {
/*    */     try {
/* 43 */       List<Menu> list = getInGameMenus();
/* 44 */       Game.menuManager.inCreateNewArmy = true;
/* 45 */       InGame_RecruitNavy.key = null;
/* 46 */       list.set(Game.menuManager.IN_GAME_RECRUIT_ARMY, new InGame_RecruitNavy_NewArmy());
/* 47 */       if (InGame_RecruitNavy_NewArmy_Battlefield.autoVisible) {
/* 48 */         list.set(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD, new InGame_RecruitNavy_NewArmy_Battlefield());
/* 49 */         ((Menu)list.get(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(true);
/*    */       } else {
/* 51 */         ((Menu)list.get(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(false);
/*    */       } 
/* 53 */       Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD);
/* 54 */       Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY);
/* 55 */       ((Menu)list.get(Game.menuManager.IN_GAME_RECRUIT_ARMY)).setVisible(true);
/* 56 */     } catch (Exception exception) {
/* 57 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void rebuildNewArmyBattlefield() {
/*    */     try {
/* 63 */       List<Menu> list = getInGameMenus();
/* 64 */       list.set(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD, new InGame_RecruitNavy_NewArmy_Battlefield());
/* 65 */       ((Menu)list.get(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(true);
/* 66 */       Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD);
/* 67 */       Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY);
/* 68 */     } catch (Exception exception) {
/* 69 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\navy\LeagueNavyRecruitBridge.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */