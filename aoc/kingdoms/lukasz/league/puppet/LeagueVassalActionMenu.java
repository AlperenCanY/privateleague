package aoc.kingdoms.lukasz.league.puppet;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import java.lang.reflect.Field;
import java.util.List;

public final class LeagueVassalActionMenu {
  private LeagueVassalActionMenu() {}

  public static void open(Menu menu, String errorMessage) {
    try {
      Field menusField = Game.menuManager.getClass().getDeclaredField("menus");
      menusField.setAccessible(true);
      List<?> menus = (List<?>)menusField.get(Game.menuManager);
      List<Menu> inGameMenus = (List<Menu>)menus.get(Game.menuManager.IN_GAME);
      inGameMenus.set(Game.menuManager.IN_GAME_CIV, menu);
      Game.menuManager.setVisibleInGame_Civ(true);
      InGame_Civ.enabledByScaleOut = false;
      if (Game.menuManager.getVisibleInGame_CivBonuses()) {
        Game.menuManager.setVisibleInGame_CivBonuses(false);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      Game.menuManager.addToast_Error(errorMessage);
    }
  }
}
