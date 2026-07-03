package aoc.kingdoms.lukasz.league.ui;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.league.diplomacy.LeagueCoalitionManager;
import aoc.kingdoms.lukasz.league.organization.LeagueOrganizationManager;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.MenuManager;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.textures.Images;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class LeagueInvitePopup extends Menu {
  public static final int MODE_ORGANIZATION = 0;
  public static final int MODE_COALITION = 1;
  private static final List<Integer> selectedCivs = new ArrayList<>();

  private final int mode;
  private final int ownerCivID;
  private final int targetCivID;

  public LeagueInvitePopup(int mode, int ownerCivID, int targetCivID) {
    this.mode = mode;
    this.ownerCivID = ownerCivID;
    this.targetCivID = targetCivID;
    selectedCivs.clear();

    List<MenuElement> elements = new ArrayList<>();
    int width = Math.min(CFG.GAME_WIDTH - CFG.PADDING * 4, CFG.BUTTON_WIDTH * 3);
    int height = Math.min(CFG.GAME_HEIGHT - CFG.PADDING * 4, CFG.BUTTON_HEIGHT2 * 13);
    int x = CFG.GAME_WIDTH / 2 - width / 2;
    int y = CFG.GAME_HEIGHT / 2 - height / 2;
    int buttonY = CFG.PADDING;

    elements.add(new ButtonGame(mode == MODE_ORGANIZATION ? "Te\u015fkilat kur" : "Koalisyon kur", CFG.FONT_BOLD, -1, CFG.PADDING, buttonY, width - CFG.PADDING * 2, CFG.BUTTON_HEIGHT2, false));
    buttonY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;
    elements.add(new ButtonGame(mode == MODE_ORGANIZATION ? "Davet edilecek \u00fclkeleri se\u00e7" : "Koalisyona \u00e7a\u011fr\u0131lacak \u00fclkeleri se\u00e7", CFG.FONT_REGULAR, -1, CFG.PADDING, buttonY, width - CFG.PADDING * 2, CFG.BUTTON_HEIGHT2, false));
    buttonY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;

    int added = 0;
    for (int civID = 1; civID < Game.getCivsSize() && added < 8; civID++) {
      if (canShowCiv(civID)) {
        final int selectedID = civID;
        elements.add(new ButtonGame(Game.getCiv(civID).getCivName(), CFG.FONT_REGULAR, -1, CFG.PADDING, buttonY, width - CFG.PADDING * 2, true, true) {
          public void actionElement() {
            LeagueInvitePopup.toggle(selectedID);
            setCurrent(LeagueInvitePopup.isSelected(selectedID) ? 1 : 0);
          }
        });
        buttonY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;
        added++;
      }
    }

    if (added == 0) {
      elements.add(new ButtonGame("Uygun \u00fclke yok", CFG.FONT_REGULAR, -1, CFG.PADDING, buttonY, width - CFG.PADDING * 2, CFG.BUTTON_HEIGHT2, false));
      buttonY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;
    }

    elements.add(new ButtonGame("Davet g\u00f6nder", CFG.FONT_BOLD, -1, CFG.PADDING, buttonY, width - CFG.PADDING * 2, CFG.BUTTON_HEIGHT2, true) {
      public void actionElement() {
        LeagueInvitePopup.this.confirm();
      }
    });
    buttonY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;
    elements.add(new ButtonGame("Kapat", CFG.FONT_REGULAR, -1, CFG.PADDING, buttonY, width - CFG.PADDING * 2, CFG.BUTTON_HEIGHT2, true) {
      public void actionElement() {
        Game.menuManager.setVisibleInGame_PopUp(false);
      }
    });

    initMenu(null, x, y, width, height, elements, true, false, true, true);
  }

  public static void openOrganization(int ownerCivID) {
    open(new LeagueInvitePopup(MODE_ORGANIZATION, ownerCivID, -1));
  }

  public static void openCoalition(int ownerCivID, int targetCivID) {
    open(new LeagueInvitePopup(MODE_COALITION, ownerCivID, targetCivID));
  }

  private static void open(Menu menu) {
    try {
      Field menusField = MenuManager.class.getDeclaredField("menus");
      menusField.setAccessible(true);
      List<List<Menu>> menus = (List<List<Menu>>)menusField.get(Game.menuManager);
      List<Menu> inGameMenus = menus.get(Game.menuManager.IN_GAME);
      inGameMenus.set(Game.menuManager.IN_GAME_POP_UP, menu);
      menu.setVisible(true);
      Game.menuManager.addMenuToOrderAtTheTop(Game.menuManager.IN_GAME_POP_UP);
    } catch (Exception exception) {
      menu.setVisible(true);
    }
  }

  private boolean canShowCiv(int civID) {
    if (civID == this.ownerCivID || civID == this.targetCivID || Game.getCiv(civID).getNumOfProvinces() <= 0) {
      return false;
    }
    if (this.mode == MODE_ORGANIZATION) {
      return true;
    }
    return true;
  }

  private void confirm() {
    if (this.mode == MODE_ORGANIZATION) {
      LeagueOrganizationManager.createOrganizationWithMembers(this.ownerCivID, new ArrayList<>(selectedCivs));
    } else {
      LeagueCoalitionManager.createCoalitionAgainst(this.ownerCivID, this.targetCivID, new ArrayList<>(selectedCivs));
    }
    Game.menuManager.setVisibleInGame_PopUp(false);
  }

  private static void toggle(int civID) {
    Integer id = Integer.valueOf(civID);
    if (selectedCivs.contains(id)) {
      selectedCivs.remove(id);
    } else {
      selectedCivs.add(id);
    }
  }

  private static boolean isSelected(int civID) {
    return selectedCivs.contains(Integer.valueOf(civID));
  }
}