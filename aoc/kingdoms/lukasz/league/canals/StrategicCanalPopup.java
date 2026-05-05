package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanalBlockedCountries;
import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanals;
import com.badlogic.gdx.Gdx;
import java.lang.reflect.Field;
import java.util.List;

public final class StrategicCanalPopup {
  public static final int MENU_ID = 903;
  private static int lastProvinceId = -1;
  private static String lastCanalId = null;

  private StrategicCanalPopup() {}

  public static void open(Menu menu) {
    try {
      Field menusField = Game.menuManager.getClass().getDeclaredField("menus");
      menusField.setAccessible(true);
      List<?> menus = (List<?>)menusField.get(Game.menuManager);
      List<Menu> inGameMenus = (List<Menu>)menus.get(Game.menuManager.IN_GAME);
      inGameMenus.set(Game.menuManager.IN_GAME_POP_UP, menu);
      inGameMenus.get(Game.menuManager.IN_GAME_POP_UP).setVisible(true);
      Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_POP_UP);
      aoc.kingdoms.lukasz.menu.MenuManager.IN_GAME_POP_UP_MENU_ID = MENU_ID;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      Game.menuManager.addToast_Error("Stratejik kanal penceresi acilamadi.");
    }
  }

  public static void close() {
    lastProvinceId = -1;
    lastCanalId = null;
    Game.menuManager.setVisibleInGame_PopUp(false);
  }

  public static void refreshCurrent() {
    try {
      if (aoc.kingdoms.lukasz.menu.MenuManager.IN_GAME_POP_UP_MENU_ID != MENU_ID || lastCanalId == null || lastCanalId.length() == 0) {
        return;
      }
      Field menusField = Game.menuManager.getClass().getDeclaredField("menus");
      menusField.setAccessible(true);
      List<?> menus = (List<?>)menusField.get(Game.menuManager);
      List<Menu> inGameMenus = (List<Menu>)menus.get(Game.menuManager.IN_GAME);
      Menu current = inGameMenus.get(Game.menuManager.IN_GAME_POP_UP);
      InGame_StrategicCanals.preferredCanalId = lastCanalId;
      if (current instanceof InGame_StrategicCanalBlockedCountries) {
        open(new InGame_StrategicCanalBlockedCountries(lastCanalId));
      } else {
        open(new InGame_StrategicCanals());
      } 
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static void maybeOpenForProvince(int provinceId) {
    final int targetProvinceId = provinceId;
    final int playerCivId = Game.player.iCivID;
    StrategicCanalManager.UpdateCanalControllers();
    StrategicCanal canal = StrategicCanalManager.getCanalByProvince(targetProvinceId);
    int provinceOwner = -1;
    try {
      if (targetProvinceId >= 0 && targetProvinceId < Game.getProvincesSize() && Game.getProvince(targetProvinceId) != null) {
        provinceOwner = Game.getProvince(targetProvinceId).getCivID();
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    boolean canOpen = (canal != null && (canal.controllerCountryId == playerCivId || provinceOwner == playerCivId));
    if (!canOpen) {
      if (aoc.kingdoms.lukasz.menu.MenuManager.IN_GAME_POP_UP_MENU_ID == MENU_ID) {
        close();
      }
      return;
    }
    if (aoc.kingdoms.lukasz.menu.MenuManager.IN_GAME_POP_UP_MENU_ID == MENU_ID && provinceId == lastProvinceId && canal.id.equals(lastCanalId)) {
      return;
    }
    final String targetCanalId = canal.id;
    lastProvinceId = targetProvinceId;
    lastCanalId = targetCanalId;
    InGame_StrategicCanals.preferredCanalId = targetCanalId;
    StrategicCanalPopup.open(new InGame_StrategicCanals());
    Gdx.app.postRunnable(() -> {
          StrategicCanal currentCanal = StrategicCanalManager.getCanalByProvince(targetProvinceId);
          if (currentCanal == null || !targetCanalId.equals(currentCanal.id)) {
            return;
          }
          StrategicCanalPopup.lastProvinceId = targetProvinceId;
          StrategicCanalPopup.lastCanalId = targetCanalId;
          InGame_StrategicCanals.preferredCanalId = targetCanalId;
          StrategicCanalPopup.open(new InGame_StrategicCanals());
        });
  }

}
