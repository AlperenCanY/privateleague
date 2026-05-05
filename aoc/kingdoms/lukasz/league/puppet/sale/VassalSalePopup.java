package aoc.kingdoms.lukasz.league.puppet.sale;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu.Menu;
import java.lang.reflect.Field;
import java.util.List;

public final class VassalSalePopup {
  public static final int MENU_ID_OFFER = 901;
  public static final int MENU_ID_MESSAGE = 902;

  private VassalSalePopup() {}

  public static void open(Menu menu, int popupMenuID, String errorMessage) {
    try {
      Field menusField = Game.menuManager.getClass().getDeclaredField("menus");
      menusField.setAccessible(true);
      List<?> menus = (List<?>)menusField.get(Game.menuManager);
      List<Menu> inGameMenus = (List<Menu>)menus.get(Game.menuManager.IN_GAME);
      inGameMenus.set(Game.menuManager.IN_GAME_POP_UP, menu);
      inGameMenus.get(Game.menuManager.IN_GAME_POP_UP).setVisible(true);
      Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_POP_UP);
      aoc.kingdoms.lukasz.menu.MenuManager.IN_GAME_POP_UP_MENU_ID = popupMenuID;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      Game.menuManager.addToast_Error(errorMessage);
    }
  }

  public static void close() {
    Game.menuManager.setVisibleInGame_PopUp(false);
  }
}
