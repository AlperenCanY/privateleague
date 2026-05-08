package aoc.kingdoms.lukasz.league.vassal;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import java.util.List;

public class LeagueVassalSaleButtons {
  public static void inject(List<MenuElement> buttons, int width, int height) {
    try {
      int sellerCivID = Game.player.iCivID;
      int buyerCivID = InGame_Civ.iActiveCivID;
      if (buttons == null || sellerCivID <= 0 || buyerCivID <= 0 || sellerCivID == buyerCivID) {
        return;
      }
      if (Game.getCiv(buyerCivID).getPuppetOfCivID() == sellerCivID) {
        buttons.add(new LeagueVassalAnnexButton(sellerCivID, buyerCivID, width, height));
      }
      if (Game.getCiv(sellerCivID).diplomacy.iVassalsSize > 0) {
        buttons.add(new LeagueVassalSelectButton(sellerCivID, width, height));
        buttons.add(new LeagueVassalSellButton(sellerCivID, buyerCivID, width, height));
      }
    } catch (Exception ex) {
      aoc.kingdoms.lukasz.jakowski.CFG.exceptionStack(ex);
    }
  }
}
