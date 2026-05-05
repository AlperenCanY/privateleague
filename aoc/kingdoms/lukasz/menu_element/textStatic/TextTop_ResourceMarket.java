package aoc.kingdoms.lukasz.menu_element.textStatic;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketAssets;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
import aoc.kingdoms.lukasz.menusInGame.InGame;
import java.util.ArrayList;
import java.util.List;

public class TextTop_ResourceMarket extends TextTop {
  public TextTop_ResourceMarket(int imageID, String sText, String sText2, int iPosX, int iPosY) {
    super(imageID, sText, sText2, iPosX, iPosY);
    setText("");
    setText2("");
    setWidthOfButton();
  }

  public String getTextToDraw() {
    return "";
  }

  public int getPosX() {
    try {
      MenuElement goldElement = Game.menuManager.getMenuElement(0, 1);
      if (goldElement != null) {
        return goldElement.getPosX() + goldElement.getWidth() + InGame.topStatsPadding;
      }
    } catch (Exception ignored) {
      // During hot-join/load resume the in-game menu can still be empty while top-bar elements initialize.
    }
    return super.getPosX();
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }

  public void actionElement() {
    Game.menuManager.rebuildInGame_GoodsMarketResource();
  }

  public void actionElementPPM() {
    actionElement();
  }

  public boolean getIsActiveButton() {
    return Game.menuManager.getVisibleInGame_GoodsMarket();
  }

  public int getImageID() {
    return LeagueResourceMarketAssets.getMarketButtonImage();
  }

  public void buildElementHover() {
    List<MenuElement_HoverElement> nElements = new ArrayList<>();
    List<MenuElement_HoverElement_Type> nData = new ArrayList<>();

    nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Kaynak Pazari", CFG.FONT_BOLD, Colors.HOVER_GOLD));
    nData.add(
        new MenuElement_HoverElement_Type_ImageTitle_BG(
            LeagueResourceMarketAssets.getMarketButtonImage(), CFG.PADDING, 0));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(
        new MenuElement_HoverElement_Type_Text_Desc(
            "Aylik petrol ve gelir teklifleri olustur, diger oyuncularin tekliflerini satin al.",
            CFG.FONT_REGULAR_SMALL,
            Colors.HOVER_RIGHT2));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    this.menuElementHover = new MenuElement_Hover(nElements);
  }
}
