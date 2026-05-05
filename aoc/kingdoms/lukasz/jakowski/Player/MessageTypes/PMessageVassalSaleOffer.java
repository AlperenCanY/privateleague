package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.textures.Images;
import java.util.ArrayList;
import java.util.List;

public class PMessageVassalSaleOffer extends PMessage {
  public final int buyerCivID;
  public final int[] vassalCivIDs;
  public final float askedPrice;
  public final float suggestedPrice;
  public final float acceptanceScore;
  public final int acceptancePercent;

  public PMessageVassalSaleOffer(VassalSaleOffer offer) {
    super(offer.sellerCivID, offer.createdTurnID + 8, (int)offer.askedPrice);
    this.key = offer.offerKey;
    this.buyerCivID = offer.buyerCivID;
    this.vassalCivIDs = offer.vassalCivIDs;
    this.askedPrice = offer.askedPrice;
    this.suggestedPrice = offer.suggestedPrice;
    this.acceptanceScore = offer.acceptanceScore;
    this.acceptancePercent = offer.acceptancePercent;
  }

  public void actionClick() {
    DiplomacyOfferManager.openMessage(this.key);
  }

  public MenuElement_Hover buildElementHover() {
    List<MenuElement_HoverElement> nElements = new ArrayList<MenuElement_HoverElement>();
    List<MenuElement_HoverElement_Type> nData = new ArrayList<MenuElement_HoverElement_Type>();

    nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Vasal Satisi", CFG.FONT_BOLD, Colors.HOVER_GOLD));
    nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Satici", Game.getCiv(this.fromCivID).getCivName(), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Vasal Paketi", VassalSaleService.getOfferVassalSummary(this.vassalCivIDs), Images.vassal, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Fiyat", CFG.getPrecision2(this.askedPrice, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires"), Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    return new MenuElement_Hover(nElements);
  }

  public int getImageID() {
    return Images.vassal;
  }
}
