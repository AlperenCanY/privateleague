package aoc.kingdoms.lukasz.league.puppet;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_VassalAnnexConfirm;
import java.util.ArrayList;
import java.util.List;

public class LeagueVassalAnnexButton extends ButtonDiplomacy {
  public LeagueVassalAnnexButton(String text, int imageID, int posX, int posY, int width, int height) {
    super(text, imageID, posX, posY, width, height);
  }

  public void actionElement() {
    if (!LeagueVassalManager.isPlayersPuppet(InGame_Civ.iActiveCivID)) {
      Game.menuManager.addToast_Error("Bu ulke senin puppetin degil.");
      return;
    }
    LeagueVassalActionMenu.open(new InGame_Civ_VassalAnnexConfirm(), "Vasal ilhaki acilamadi.");
  }

  public void buildElementHover() {
    List<MenuElement_HoverElement> nElements = new ArrayList<>();
    List<MenuElement_HoverElement_Type> nData = new ArrayList<>();

    nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Vasal Ilhaki", CFG.FONT_BOLD, Colors.HOVER_GOLD));
    nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.imageID, CFG.PADDING, 0));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(new MenuElement_HoverElement_Type_Text("Puppet devleti tek onayla dogrudan kendi ulkene katarsin.", CFG.FONT_REGULAR_SMALL));
    nElements.add(new MenuElement_HoverElement(nData, false));
    nData.clear();

    this.menuElementHover = new MenuElement_Hover(nElements);
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}
