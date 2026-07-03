package aoc.kingdoms.lukasz.league.vassal;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.league.diplomacy.LeagueCoalitionButton;
import aoc.kingdoms.lukasz.league.diplomacy.LeagueEmbargoButton;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import java.util.List;

public class LeagueVassalSaleButtons {
  public static void inject(List<MenuElement> paramList, int paramInt1, int paramInt2) {
    try {
      int i = Game.player.iCivID;
      int j = InGame_Civ.iActiveCivID;
      if (paramList == null || i <= 0 || j <= 0 || i == j) {
        return;
      }
      paramList.add(new LeagueEmbargoButton(i, j, paramInt1, paramInt2));
      paramList.add(new LeagueCoalitionButton(i, j, paramInt1, paramInt2));
      if (Game.getCiv(j).getPuppetOfCivID() == i) {
        paramList.add(new LeagueVassalAnnexButton(i, j, paramInt1, paramInt2));
      }
      if ((Game.getCiv(i)).diplomacy.iVassalsSize > 0) {
        paramList.add(new LeagueVassalSelectButton(i, paramInt1, paramInt2));
        paramList.add(new LeagueVassalSellButton(i, j, paramInt1, paramInt2));
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }
}