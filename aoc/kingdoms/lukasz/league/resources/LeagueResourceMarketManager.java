package aoc.kingdoms.lukasz.league.resources;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LeagueResourceMarketManager {
  public static final String MULTI_RESOURCE_MARKET_PREFIX = "[AOH3_RESOURCE_MARKET];";
  private static final Map<Integer, Offer> offers = new LinkedHashMap<>();
  private static final List<Contract> contracts = new ArrayList<>();

  private LeagueResourceMarketManager() {}

  public static void clearData() {
    offers.clear();
    contracts.clear();
  }

  public static Offer getOffer(int sellerCivID) {
    return offers.get(Integer.valueOf(sellerCivID));
  }

  public static List<Offer> getOffers() {
    return new ArrayList<>(offers.values());
  }

  public static int getMonthlyOilDelta(int civID) {
    int out = 0;
    for (int i = 0; i < contracts.size(); i++) {
      Contract contract = (Contract)contracts.get(i);
      if (contract.sellerCivID == civID) {
        out -= contract.oilPerMonth;
      } else if (contract.buyerCivID == civID) {
        out += contract.oilPerMonth;
      } 
    } 
    return out;
  }

  public static void publishOfferLocal(int sellerCivID, int oilPerMonth, int goldPerMonth) {
    setOffer(sellerCivID, oilPerMonth, goldPerMonth);
    if (SteamMultiManager.lobbyData.lobbyID != null) {
      String payload = (oilPerMonth <= 0 || goldPerMonth <= 0) ? 
        (MULTI_RESOURCE_MARKET_PREFIX + "CLEAR;" + sellerCivID) : 
        (MULTI_RESOURCE_MARKET_PREFIX + "OFFER;" + sellerCivID + ";" + oilPerMonth + ";" + goldPerMonth);
      SteamMultiManager.sendLobbyMessage3(SteamMultiManager.lobbyData.lobbyID, payload);
    } 
  }

  public static boolean buyOfferLocal(int buyerCivID, int sellerCivID) {
    boolean changed = acceptOffer(buyerCivID, sellerCivID);
    if (changed && SteamMultiManager.lobbyData.lobbyID != null) {
      SteamMultiManager.sendLobbyMessage3(SteamMultiManager.lobbyData.lobbyID, MULTI_RESOURCE_MARKET_PREFIX + "BUY;" + buyerCivID + ";" + sellerCivID);
    }
    return changed;
  }

  public static boolean handleHiddenCommand(String message) {
    try {
      if (message == null || !message.startsWith(MULTI_RESOURCE_MARKET_PREFIX)) {
        return false;
      }
      String[] data = message.substring(MULTI_RESOURCE_MARKET_PREFIX.length()).split(";");
      if (data.length <= 0) {
        return true;
      }
      String action = data[0].trim();
      if ("OFFER".equals(action) && data.length >= 4) {
        int sellerCivID = Integer.parseInt(data[1].trim());
        if (sellerCivID != Game.player.iCivID) {
          setOffer(sellerCivID, Integer.parseInt(data[2].trim()), Integer.parseInt(data[3].trim()));
        }
      } else if ("CLEAR".equals(action) && data.length >= 2) {
        int sellerCivID = Integer.parseInt(data[1].trim());
        if (sellerCivID != Game.player.iCivID) {
          offers.remove(Integer.valueOf(sellerCivID));
        }
      } else if ("BUY".equals(action) && data.length >= 3) {
        int buyerCivID = Integer.parseInt(data[1].trim());
        int sellerCivID = Integer.parseInt(data[2].trim());
        if (buyerCivID != Game.player.iCivID) {
          acceptOffer(buyerCivID, sellerCivID);
        }
      } 
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    } 
    return true;
  }

  private static void setOffer(int sellerCivID, int oilPerMonth, int goldPerMonth) {
    removeOfferAndContracts(sellerCivID);
    if (oilPerMonth <= 0 || goldPerMonth <= 0) {
      return;
    }
    offers.put(Integer.valueOf(sellerCivID), new Offer(sellerCivID, oilPerMonth, goldPerMonth));
  }

  private static boolean acceptOffer(int buyerCivID, int sellerCivID) {
    Offer offer = offers.get(Integer.valueOf(sellerCivID));
    if (offer == null || buyerCivID == sellerCivID) {
      return false;
    }
    if (buyerCivID < 0 || buyerCivID >= Game.getCivsSize() || sellerCivID < 0 || sellerCivID >= Game.getCivsSize()) {
      return false;
    }
    if (Game.getCiv(buyerCivID).getNumOfProvinces() <= 0 || Game.getCiv(sellerCivID).getNumOfProvinces() <= 0) {
      return false;
    }

    removeOfferAndContracts(sellerCivID);
    Game.getCiv(sellerCivID).civBonuses.MonthlyIncome += offer.goldPerMonth;
    Game.getCiv(buyerCivID).civBonuses.MonthlyIncome -= offer.goldPerMonth;
    contracts.add(new Contract(sellerCivID, buyerCivID, offer.oilPerMonth, offer.goldPerMonth));
    return true;
  }

  private static void removeOfferAndContracts(int sellerCivID) {
    offers.remove(Integer.valueOf(sellerCivID));
    Iterator<Contract> iterator = contracts.iterator();
    while (iterator.hasNext()) {
      Contract contract = iterator.next();
      if (contract.sellerCivID == sellerCivID) {
        Game.getCiv(contract.sellerCivID).civBonuses.MonthlyIncome -= contract.goldPerMonth;
        Game.getCiv(contract.buyerCivID).civBonuses.MonthlyIncome += contract.goldPerMonth;
        iterator.remove();
      } 
    } 
  }

  public static final class Offer {
    public final int sellerCivID;
    public final int oilPerMonth;
    public final int goldPerMonth;

    public Offer(int sellerCivID, int oilPerMonth, int goldPerMonth) {
      this.sellerCivID = sellerCivID;
      this.oilPerMonth = oilPerMonth;
      this.goldPerMonth = goldPerMonth;
    }
  }

  private static final class Contract {
    private final int sellerCivID;
    private final int buyerCivID;
    private final int oilPerMonth;
    private final int goldPerMonth;

    private Contract(int sellerCivID, int buyerCivID, int oilPerMonth, int goldPerMonth) {
      this.sellerCivID = sellerCivID;
      this.buyerCivID = buyerCivID;
      this.oilPerMonth = oilPerMonth;
      this.goldPerMonth = goldPerMonth;
    }
  }
}
