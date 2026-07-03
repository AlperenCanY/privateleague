package aoc.kingdoms.lukasz.league.diplomacy;

import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.league.ui.LeagueInvitePopup;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;

public class LeagueCoalitionButton extends ButtonDiplomacy {
  private final int fromCivID;
  private final int toCivID;

  public LeagueCoalitionButton(int fromCivID, int toCivID, int width, int height) {
    super("Koalisyon kur", LeagueDiplomacyAssets.getCoalitionImage(), 0, 0, width, height);
    this.fromCivID = fromCivID;
    this.toCivID = toCivID;
    this.iconY -= aoc.kingdoms.lukasz.jakowski.CFG.PADDING * 2;
  }

  public void actionElement() {
    LeagueInvitePopup.openCoalition(this.fromCivID, this.toCivID);
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}
