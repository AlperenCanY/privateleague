package aoc.kingdoms.lukasz.league.puppet.sale;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_VassalSaleOffer;
import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageVassalSaleOffer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class DiplomacyOfferManager {
  public static final float DEFAULT_ENTERED_PRICE = 1000.0F;
  public static int activeBuyerCivID = -1;
  public static int lastOpenedBuyerCivID = -1;
  public static float enteredPrice = 0.0F;
  public static boolean enteredPriceCustomized = false;
  private static final Set<Integer> selectedVassalCivIDs = new LinkedHashSet<Integer>();
  private static final Map<String, VassalSaleOffer> pendingOffers = new ConcurrentHashMap<String, VassalSaleOffer>();

  private DiplomacyOfferManager() {}

  public static void openBuyerOffer(int buyerCivID) {
    boolean buyerChanged = activeBuyerCivID != buyerCivID;
    activeBuyerCivID = buyerCivID;
    lastOpenedBuyerCivID = buyerCivID;
    reconcileSelection();
    if (selectedVassalCivIDs.isEmpty()) {
      int defaultVassal = VassalSaleService.getDefaultVassal(Game.player.iCivID);
      if (defaultVassal > 0) {
        selectedVassalCivIDs.add(Integer.valueOf(defaultVassal));
      }
    }
    if (buyerChanged || enteredPrice <= 0.0F) {
      resetEnteredPriceToDefault();
    }
    VassalSalePopup.open(new InGame_VassalSaleOffer(buyerCivID), VassalSalePopup.MENU_ID_OFFER, "Vasal satis penceresi acilamadi.");
  }

  public static void reopenCurrentOffer() {
    if (activeBuyerCivID > 0) {
      openBuyerOffer(activeBuyerCivID);
    }
  }

  public static void openMessage(String key) {
    VassalSalePopup.open(new InGame_MessageVassalSaleOffer(key), VassalSalePopup.MENU_ID_MESSAGE, "Vasal satis teklifi acilamadi.");
  }

  public static void toggleVassal(int vassalCivID) {
    if (selectedVassalCivIDs.contains(Integer.valueOf(vassalCivID))) {
      selectedVassalCivIDs.remove(Integer.valueOf(vassalCivID));
    } else {
      selectedVassalCivIDs.add(Integer.valueOf(vassalCivID));
    }
    if (selectedVassalCivIDs.isEmpty()) {
      enteredPrice = 0.0F;
      enteredPriceCustomized = false;
    } else if (!enteredPriceCustomized || enteredPrice <= 0.0F) {
      resetEnteredPriceToDefault();
    }
  }

  public static boolean isSelected(int vassalCivID) {
    return selectedVassalCivIDs.contains(Integer.valueOf(vassalCivID));
  }

  public static List<Integer> getSelectedVassals() {
    return new ArrayList<Integer>(selectedVassalCivIDs);
  }

  public static void setEnteredPrice(float price) {
    enteredPrice = Math.max(0.0F, price);
    enteredPriceCustomized = true;
  }

  public static void setEnteredPriceSilently(float price) {
    enteredPrice = Math.max(0.0F, price);
    enteredPriceCustomized = false;
  }

  public static void resetEnteredPriceToDefault() {
    setEnteredPriceSilently(DEFAULT_ENTERED_PRICE);
  }

  public static void changeEnteredPrice(float delta) {
    setEnteredPrice(enteredPrice + delta);
  }

  public static void syncSuggestedPrice() {
    List<Integer> selected = getSelectedVassals();
    if (!selected.isEmpty() && activeBuyerCivID > 0) {
      enteredPrice = Math.max(1.0F, VassalValueCalculator.getSuggestedPrice(selected, activeBuyerCivID));
      enteredPriceCustomized = false;
    }
  }

  public static VassalSaleOffer buildCurrentOffer() {
    List<Integer> selected = getSelectedVassals();
    if (selected.isEmpty() || activeBuyerCivID <= 0) {
      return null;
    }
    return VassalSaleService.createOffer(Game.player.iCivID, activeBuyerCivID, selected, enteredPrice);
  }

  public static void registerPendingOffer(VassalSaleOffer offer) {
    if (offer != null) {
      pendingOffers.put(offer.offerKey, offer);
    }
  }

  public static VassalSaleOffer getPendingOffer(String offerKey) {
    return pendingOffers.get(offerKey);
  }

  public static VassalSaleOffer removePendingOffer(String offerKey) {
    return pendingOffers.remove(offerKey);
  }

  public static void clearSelectionIfMatches(int vassalCivID) {
    selectedVassalCivIDs.remove(Integer.valueOf(vassalCivID));
    if (selectedVassalCivIDs.isEmpty()) {
      int defaultVassal = VassalSaleService.getDefaultVassal(Game.player.iCivID);
      if (defaultVassal > 0) {
        selectedVassalCivIDs.add(Integer.valueOf(defaultVassal));
      }
    }
  }

  private static void reconcileSelection() {
    List<Integer> valid = VassalSaleService.getActiveVassals(Game.player.iCivID);
    selectedVassalCivIDs.retainAll(valid);
  }

  public static float parsePrice(String value) {
    try {
      if (value == null || value.trim().length() == 0) {
        return 0.0F;
      }
      return Float.parseFloat(value.trim());
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0.0F;
    }
  }
}
