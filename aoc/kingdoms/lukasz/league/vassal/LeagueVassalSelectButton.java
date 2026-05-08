package aoc.kingdoms.lukasz.league.vassal;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
import aoc.kingdoms.lukasz.textures.Images;

public class LeagueVassalSelectButton extends ButtonDiplomacy {
  private final int sellerCivID;

  public LeagueVassalSelectButton(int sellerCivID, int width, int height) {
    super("Satilacak Vasal: " + LeagueVassalSale.getSelectedVassalName(sellerCivID), Images.vassal, 0, 0, width, height);
    this.sellerCivID = sellerCivID;
  }

  public void actionElement() {
    LeagueVassalSale.nextVassal(this.sellerCivID);
    Game.menuManager.rebuildInGame_Civ_SavePos();
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}
