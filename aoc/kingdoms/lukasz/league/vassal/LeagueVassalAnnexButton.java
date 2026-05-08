package aoc.kingdoms.lukasz.league.vassal;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_AnnexVassal;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
import aoc.kingdoms.lukasz.textures.Images;

public class LeagueVassalAnnexButton extends ButtonDiplomacy {
  private final int lordCivID;
  private final int vassalCivID;

  public LeagueVassalAnnexButton(int lordCivID, int vassalCivID, int width, int height) {
    super("Annex Vasal", Images.vassalBig, 0, 0, width, height);
    this.lordCivID = lordCivID;
    this.vassalCivID = vassalCivID;
  }

  public void actionElement() {
    if (M_AnnexVassal.applyAnnexVassal(this.lordCivID, this.vassalCivID, false)) {
      Game.menuManager.rebuildInGame_Civ_SavePos();
    }
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}
