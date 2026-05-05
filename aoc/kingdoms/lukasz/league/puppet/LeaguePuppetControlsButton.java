package aoc.kingdoms.lukasz.league.puppet;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import aoc.kingdoms.lukasz.league.puppet.LeaguePuppetControlsMenu;
import java.util.ArrayList;
import java.util.List;

public class LeaguePuppetControlsButton extends ButtonDiplomacy {
  public LeaguePuppetControlsButton(String text, int imageID, int posX, int posY, int width, int height) {
    super(text, imageID, posX, posY, width, height);
  }

  public void actionElement() {
    LeaguePuppetControlsMenu.open();
  }

  public void buildElementHover() {
    List<MenuElement_HoverElement> nElements = new ArrayList<>();
    List<MenuElement_HoverElement_Type> nData = new ArrayList<>();

    nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Puppet Kontrolleri", CFG.FONT_BOLD, Colors.HOVER_GOLD));
    nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.imageID, CFG.PADDING, 0));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(
        Game.getCiv(InGame_Civ.iActiveCivID).getCivName(),
        "",
        InGame_Civ.iActiveCivID,
        CFG.FONT_REGULAR_SMALL,
        CFG.FONT_BOLD_SMALL,
        Colors.HOVER_LEFT,
        Colors.HOVER_GOLD));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(new MenuElement_HoverElement_Type_Text(
        "Bu panelden puppet ulkenin petrolunu kendi ulkene aktarabilirsin.",
        CFG.FONT_REGULAR_SMALL));
    nElements.add(new MenuElement_HoverElement(nData, false));
    nData.clear();

    this.menuElementHover = new MenuElement_Hover(nElements);
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}
