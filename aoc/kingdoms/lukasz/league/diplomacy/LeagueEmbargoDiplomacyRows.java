package aoc.kingdoms.lukasz.league.diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
import java.util.List;

public class LeagueEmbargoDiplomacyRows {
  public static int inject(List<MenuElement> elements, int activeCivID, int posX, int y, int iconOffset, int rowH, int textH, int menuWidth) {
    y = addRow(elements, "Ambargo uyguluyor", LeagueEmbargoManager.getEmbargoesSent(activeCivID), posX, y, iconOffset, rowH, textH, menuWidth, true);
    y = addRow(elements, "Ambargo uygulan\u0131yor", LeagueEmbargoManager.getEmbargoesReceived(activeCivID), posX, y, iconOffset, rowH, textH, menuWidth, false);
    return y;
  }

  private static int addRow(List<MenuElement> elements, String title, List<Integer> civs, int posX, int y, int iconOffset, int rowH, int textH, int menuWidth, boolean arrowFlip) {
    if (civs == null || civs.isEmpty()) {
      return y;
    }
    int flagX = posX + iconOffset + CFG.PADDING;
    int flagY = y + CFG.PADDING / 2;
    int lines = 0;
    for (int i = 0; i < civs.size(); i++) {
      int civID = civs.get(i).intValue();
      if (flagX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
        flagX = posX + iconOffset + CFG.PADDING;
        flagY += rowH;
        lines++;
      }
      elements.add(new ButtonFlag_Diplomacy(civID, flagX, flagY, true, true, arrowFlip));
      flagX += ButtonFlag_Diplomacy.getButtonWidth() + CFG.PADDING;
    }
    elements.add(new TextIcon_Diplomacy(LeagueDiplomacyAssets.getEmbargoImage(), posX, y - CFG.PADDING, rowH, textH + rowH * (lines + 1), menuWidth - posX * 2));
    elements.get(elements.size() - 1).setText(title);
    return y + rowH * (lines + 1);
  }
}