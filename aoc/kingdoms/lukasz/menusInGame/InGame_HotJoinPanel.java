package aoc.kingdoms.lukasz.menusInGame;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.button.Button;
import java.util.ArrayList;
import java.util.List;

public class InGame_HotJoinPanel extends Menu {
  private static final int COUNTRY_SLOTS = 48;
  private static final int STATUS_ID = 0;
  private static final int COUNTRIES_START = 1;
  private static final int READY_ID = COUNTRIES_START + COUNTRY_SLOTS;
  private static final int EXIT_ID = READY_ID + 1;

  public InGame_HotJoinPanel() {
    List<MenuElement> elements = new ArrayList<>();
    int panelWidth = CFG.LEFT_MENU_WIDTH;
    elements.add(new Button("Hot-Join", CFG.FONT_REGULAR_SMALL, CFG.PADDING, 0, 0, panelWidth - CFG.PADDING * 2, false));
    for (int i = 0; i < COUNTRY_SLOTS; i++) {
      elements.add(buildCountryButton(i, -1));
    }
    elements.add(new Button("Hazir", CFG.FONT_BOLD_SMALL, -1, 0, CFG.BUTTON_HEIGHT * (COUNTRY_SLOTS + 1), panelWidth / 2 - CFG.PADDING, true) {
          public void actionElement() {
            HotJoinManager.requestReady();
          }
        });
    elements.add(new Button("Cikis", CFG.FONT_BOLD_SMALL, -1, panelWidth / 2 + CFG.PADDING, CFG.BUTTON_HEIGHT * (COUNTRY_SLOTS + 1), panelWidth / 2 - CFG.PADDING, true) {
          public void actionElement() {
            HotJoinManager.requestCancel();
          }
        });
    initMenu(new MenuTitle("Hot-Join", CFG.BUTTON_HEIGHT, false, false), CFG.GAME_WIDTH - panelWidth - CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING, panelWidth, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3, elements, false, false);
    refresh();
  }

  private Button buildCountryButton(final int slot, final int civID) {
    return new Button("---", CFG.FONT_REGULAR_SMALL, CFG.PADDING, 0, CFG.BUTTON_HEIGHT * (slot + 1), CFG.LEFT_MENU_WIDTH - CFG.PADDING * 2, true) {
        public void actionElement() {
          if (civID > 0) {
            HotJoinManager.requestCountrySelection(civID);
          }
        }
      };
  }

  public void refresh() {
    Button status = (Button)getMenuElement(STATUS_ID);
    status.setText(HotJoinManager.getClientStatusText());
    List<Integer> countries = HotJoinManager.getClientAvailableCountries();
    int selected = HotJoinManager.getPendingClientCountryId();
    for (int i = 0; i < COUNTRY_SLOTS; i++) {
      int menuId = COUNTRIES_START + i;
      if (i < countries.size()) {
        final int civID = ((Integer)countries.get(i)).intValue();
        Button button = buildCountryButton(i, civID);
        String text = Game.getCiv(civID).getCivName();
        if (selected == civID) {
          text = "[Secili] " + text;
        }
        button.setText(text);
        button.setVisible(true);
        setMenuElement(menuId, button);
      } else {
        getMenuElement(menuId).setVisible(false);
      }
    }
    getMenuElement(READY_ID).setClickable(HotJoinManager.isClientSnapshotReady() && HotJoinManager.getPendingClientCountryId() > 0);
    getMenuElement(EXIT_ID).setClickable(true);
    setVisible(HotJoinManager.isClientPanelVisible());
    updateScrollable();
  }

  public void actionCloseMenu() {
    HotJoinManager.requestCancel();
  }
}
