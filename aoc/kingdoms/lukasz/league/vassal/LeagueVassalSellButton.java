package aoc.kingdoms.lukasz.league.vassal;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
import aoc.kingdoms.lukasz.textures.Images;

public class LeagueVassalSellButton extends ButtonDiplomacy {
  private final int sellerCivID;
  private final int buyerCivID;

  public LeagueVassalSellButton(int sellerCivID, int buyerCivID, int width, int height) {
    super("Vasali Sat -> " + Game.getCiv(buyerCivID).getCivName(), Images.vassal, 0, 0, width, height);
    this.sellerCivID = sellerCivID;
    this.buyerCivID = buyerCivID;
  }

  public void actionElement() {
    if (LeagueVassalSale.requestSellSelectedVassal(this.sellerCivID, this.buyerCivID)) {
      Game.menuManager.rebuildInGame_Civ_SavePos();
    }
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}
