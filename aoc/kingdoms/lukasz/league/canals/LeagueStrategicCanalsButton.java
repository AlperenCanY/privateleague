package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
import java.util.ArrayList;
import java.util.List;

public class LeagueStrategicCanalsButton extends ButtonDiplomacy {
  public LeagueStrategicCanalsButton(String text, int imageID, int posX, int posY, int width, int height) {
    super(text, imageID, posX, posY, width, height);
    setClickable(StrategicCanalManager.hasControlledCanal(Game.player.iCivID));
  }

  public void actionElement() {
    if (!StrategicCanalManager.hasControlledCanal(Game.player.iCivID)) {
      Game.menuManager.addToast_Error("Kontrol ettigin stratejik kanal yok.");
      return;
    }
    StrategicCanalPopup.open(new aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanals());
  }

  public void buildElementHover() {
    List<MenuElement_HoverElement> nElements = new ArrayList<MenuElement_HoverElement>();
    List<MenuElement_HoverElement_Type> nData = new ArrayList<MenuElement_HoverElement_Type>();
    nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Stratejik Kanallar", CFG.FONT_BOLD, Colors.HOVER_GOLD));
    nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.imageID, CFG.PADDING, 0));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();
    nData.add(new MenuElement_HoverElement_Type_Text("Suveys ve Panama gibi kanallar uzerindeki kontrolunu, gelirlerini ve kararlarini buradan yonetirsin.", CFG.FONT_REGULAR_SMALL));
    nElements.add(new MenuElement_HoverElement(nData, false));
    nData.clear();
    this.menuElementHover = new MenuElement_Hover(nElements);
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}
