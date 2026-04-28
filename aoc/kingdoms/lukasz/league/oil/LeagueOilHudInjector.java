package aoc.kingdoms.lukasz.league.oil;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import java.lang.reflect.Field;
import java.util.List;

public final class LeagueOilHudInjector {
  private LeagueOilHudInjector() {}

  public static void ensureHud() {
    try {
      if (Game.menuManager == null || !Game.menuManager.getInGame()) {
        return;
      }

      Menu inGameMenu = getInGameMenu();
      if (inGameMenu == null) {
        return;
      }

      List<MenuElement> menuElements = getMenuElements(inGameMenu);
      if (menuElements == null) {
        return;
      }

      for (int i = 0; i < menuElements.size(); i++) {
        if (menuElements.get(i) instanceof TextTop_OilHUD) {
          return;
        }
      }

      menuElements.add(new TextTop_OilHUD());
      setIntField(inGameMenu, "iMenuElementsSize", menuElements.size());
      inGameMenu.updateScrollable();
      inGameMenu.updateLanguage();
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  @SuppressWarnings("unchecked")
  private static Menu getInGameMenu() throws Exception {
    Field menusField = getField(Game.menuManager.getClass(), "menus");
    List<List<Menu>> menus = (List<List<Menu>>)menusField.get(Game.menuManager);
    int inGameIndex = getIntField(Game.menuManager, "IN_GAME");
    if (menus == null || inGameIndex < 0 || inGameIndex >= menus.size()) {
      return null;
    }

    List<Menu> inGameMenus = menus.get(inGameIndex);
    if (inGameMenus == null || inGameMenus.isEmpty()) {
      return null;
    }

    return inGameMenus.get(0);
  }

  @SuppressWarnings("unchecked")
  private static List<MenuElement> getMenuElements(Menu menu) throws Exception {
    Field menuElementsField = getField(menu.getClass(), "menuElements");
    return (List<MenuElement>)menuElementsField.get(menu);
  }

  private static int getIntField(Object target, String fieldName) throws Exception {
    Field field = getField(target.getClass(), fieldName);
    return field.getInt(target);
  }

  private static void setIntField(Object target, String fieldName, int value) throws Exception {
    Field field = getField(target.getClass(), fieldName);
    field.setInt(target, value);
  }

  private static Field getField(Class<?> type, String fieldName) throws Exception {
    Class<?> current = type;
    while (current != null) {
      try {
        Field field = current.getDeclaredField(fieldName);
        field.setAccessible(true);
        return field;
      } catch (NoSuchFieldException noSuchFieldException) {
        current = current.getSuperclass();
      }
    }

    throw new NoSuchFieldException(fieldName);
  }
}
