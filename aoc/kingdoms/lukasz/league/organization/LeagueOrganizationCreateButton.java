package aoc.kingdoms.lukasz.league.organization;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.league.ui.LeagueInvitePopup;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
import aoc.kingdoms.lukasz.textures.Images;

public class LeagueOrganizationCreateButton extends ButtonDiplomacy {
  public LeagueOrganizationCreateButton(int width, int height) {
    super("Te\u015fkilat kur", Images.alliance, 0, 0, width, height);
  }

  public void actionElement() {
    LeagueInvitePopup.openOrganization(Game.player.iCivID);
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}