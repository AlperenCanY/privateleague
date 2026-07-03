package aoc.kingdoms.lukasz.league.organization;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import java.util.List;

public class LeagueOrganizationButtons {
  public static void inject(List<MenuElement> buttons, int width, int height) {
    try {
      if (buttons == null || Game.player == null) {
        return;
      }
      if (Game.player.iCivID > 0 && Game.player.iCivID == InGame_Civ.iActiveCivID) {
        buttons.add(new LeagueOrganizationCreateButton(width, height));
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }
}
