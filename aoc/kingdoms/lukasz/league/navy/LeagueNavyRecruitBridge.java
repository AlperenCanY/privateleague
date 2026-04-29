package aoc.kingdoms.lukasz.league.navy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.MenuManager;
import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy;
import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy;
import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy_Battlefield;
import java.lang.reflect.Field;
import java.util.List;

public class LeagueNavyRecruitBridge {
  private static Field menusField;

  @SuppressWarnings("unchecked")
  private static List<Menu> getInGameMenus() throws Exception {
    if (menusField == null) {
      menusField = MenuManager.class.getDeclaredField("menus");
      menusField.setAccessible(true);
    }
    List<List<Menu>> menus = (List<List<Menu>>)menusField.get(Game.menuManager);
    return menus.get(Game.menuManager.IN_GAME);
  }

  public static void showRecruitMenu() {
    try {
      List<Menu> inGameMenus = getInGameMenus();
      Game.menuManager.inCreateNewArmy = false;
      InGame_RecruitNavy.key = null;
      inGameMenus.set(Game.menuManager.IN_GAME_RECRUIT_ARMY, new InGame_RecruitNavy());
      Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY);
      inGameMenus.get(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD).setVisible(false);
      inGameMenus.get(Game.menuManager.IN_GAME_RECRUIT_ARMY).setVisible(true);
      Game.menuManager.hideMenus_RecruitArmy(true);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void showNewArmyMenu() {
    try {
      List<Menu> inGameMenus = getInGameMenus();
      Game.menuManager.inCreateNewArmy = true;
      InGame_RecruitNavy.key = null;
      inGameMenus.set(Game.menuManager.IN_GAME_RECRUIT_ARMY, new InGame_RecruitNavy_NewArmy());
      if (InGame_RecruitNavy_NewArmy_Battlefield.autoVisible) {
        inGameMenus.set(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD, new InGame_RecruitNavy_NewArmy_Battlefield());
        inGameMenus.get(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD).setVisible(true);
      } else {
        inGameMenus.get(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD).setVisible(false);
      }
      Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD);
      Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY);
      inGameMenus.get(Game.menuManager.IN_GAME_RECRUIT_ARMY).setVisible(true);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void rebuildNewArmyBattlefield() {
    try {
      List<Menu> inGameMenus = getInGameMenus();
      inGameMenus.set(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD, new InGame_RecruitNavy_NewArmy_Battlefield());
      inGameMenus.get(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD).setVisible(true);
      Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY_BATTLEFIELD);
      Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_RECRUIT_ARMY);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
