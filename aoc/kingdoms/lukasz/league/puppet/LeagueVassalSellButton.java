package aoc.kingdoms.lukasz.league.puppet;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import java.util.ArrayList;
import java.util.List;

public class LeagueVassalSellButton extends ButtonDiplomacy {
  public LeagueVassalSellButton(String text, int imageID, int posX, int posY, int width, int height) {
    super(text, imageID, posX, posY, width, height);
    setClickable(VassalSaleService.hasSellableVassals(Game.player.iCivID));
  }

  public void actionElement() {
    if (!VassalSaleService.hasSellableVassals(Game.player.iCivID)) {
      Game.menuManager.addToast_Error("Satilabilir aktif vasalin yok.");
      return;
    }
    if (!VassalSaleService.isValidBuyer(Game.player.iCivID, InGame_Civ.iActiveCivID)) {
      Game.menuManager.addToast_Error("Bu ulke su an alici olamaz.");
      return;
    }
    DiplomacyOfferManager.openBuyerOffer(InGame_Civ.iActiveCivID);
  }

  public void buildElementHover() {
    List<MenuElement_HoverElement> nElements = new ArrayList<>();
    List<MenuElement_HoverElement_Type> nData = new ArrayList<>();

    nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Vasal Satma", CFG.FONT_BOLD, Colors.HOVER_GOLD));
    nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.imageID, CFG.PADDING, 0));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(new MenuElement_HoverElement_Type_Text("Secili ulkeye, sahip oldugun aktif vasallardan birini para karsiliginda teklif edersin.", CFG.FONT_REGULAR_SMALL));
    nElements.add(new MenuElement_HoverElement(nData, false));
    nData.clear();

    this.menuElementHover = new MenuElement_Hover(nElements);
  }

  public int getSFX() {
    return SoundsManager.SOUND_CLICK_TOP;
  }
}
