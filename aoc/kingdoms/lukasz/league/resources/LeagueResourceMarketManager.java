package aoc.kingdoms.lukasz.league.resources;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LeagueResourceMarketManager {
  public static final String HIDDEN_PREFIX = "[AOH3_RESOURCE_MARKET];";

  private static final Map<Integer, Offer> offers = new LinkedHashMap<>();
  private static final List<Contract> contracts = new ArrayList<>();

  private LeagueResourceMarketManager() {}

  public static final class Offer {
    public final int sellerCivID;
    public int quantity;
    public int oilPerMonth;
    public int goldPerMonth;

    public Offer(int sellerCivID, int quantity, int oilPerMonth, int goldPerMonth) {
      this.sellerCivID = sellerCivID;
      this.quantity = Math.max(1, quantity);
      this.oilPerMonth = Math.max(1, oilPerMonth);
      this.goldPerMonth = Math.max(1, goldPerMonth);
    }
  }

  public static final class Contract {
    public final int sellerCivID;
    public final int buyerCivID;
    public final int oilPerMonth;
    public final int goldPerMonth;

    public Contract(int sellerCivID, int buyerCivID, int oilPerMonth, int goldPerMonth) {
      this.sellerCivID = sellerCivID;
      this.buyerCivID = buyerCivID;
      this.oilPerMonth = Math.max(1, oilPerMonth);
      this.goldPerMonth = Math.max(1, goldPerMonth);
    }
  }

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

  public static List<Contract> getContracts() {
    return new ArrayList<>(contracts);
  }

  public static List<Contract> getContractsForBuyer(int buyerCivID) {
    List<Contract> result = new ArrayList<>();
    for (int i = 0; i < contracts.size(); i++) {
      Contract contract = contracts.get(i);
      if (contract.buyerCivID == buyerCivID) {
        result.add(contract);
      }
    }
    return result;
  }

  public static List<Contract> getContractsForSeller(int sellerCivID) {
    List<Contract> result = new ArrayList<>();
    for (int i = 0; i < contracts.size(); i++) {
      Contract contract = contracts.get(i);
      if (contract.sellerCivID == sellerCivID) {
        result.add(contract);
      }
    }
    return result;
  }

  public static Contract getContract(int buyerCivID, int sellerCivID) {
    for (int i = 0; i < contracts.size(); i++) {
      Contract contract = contracts.get(i);
      if (contract.buyerCivID == buyerCivID && contract.sellerCivID == sellerCivID) {
        return contract;
      }
    }
    return null;
  }

  public static int getMonthlyOilDelta(int civID) {
    int delta = 0;
    for (int i = 0; i < contracts.size(); i++) {
      Contract contract = contracts.get(i);
      if (contract.sellerCivID == civID) {
        delta -= contract.oilPerMonth;
      }
      if (contract.buyerCivID == civID) {
        delta += contract.oilPerMonth;
      }
    }
    return delta;
  }

  public static int getReservedOilFromOffers(int civID) {
    Offer offer = getOffer(civID);
    if (offer == null) {
      return 0;
    }
    return offer.quantity * offer.oilPerMonth;
  }

  public static int getCommittedOilFromContracts(int civID) {
    int committed = 0;
    for (int i = 0; i < contracts.size(); i++) {
      Contract contract = contracts.get(i);
      if (contract.sellerCivID == civID) {
        committed += contract.oilPerMonth;
      }
    }
    return committed;
  }

  private static int getMarketOilCapacity(int civID) {
    int total = Math.max(0, LeagueOilManager.getMonthlyOilFromBuildings(civID));
    try {
      for (int otherCivID = 0; otherCivID < Game.getCivsSize(); otherCivID++) {
        if (otherCivID == civID) {
          continue;
        }
        if (LeagueOilManager.isOilSiphonActive(otherCivID, civID)) {
          return 0;
        }
        if (LeagueOilManager.isOilSiphonActive(civID, otherCivID)) {
          total += Math.max(0, LeagueOilManager.getMonthlyOilFromBuildings(otherCivID));
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return total;
  }

  public static float getNetMonthlyIncome(int civID) {
    try {
      Civilization civ = Game.getCiv(civID);
      return (civ == null) ? 0.0F : civ.getBalance();
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0.0F;
    }
  }

  public static boolean canPublishOffer(int sellerCivID, int quantity, int oilPerMonth, int goldPerMonth) {
    if (sellerCivID < 0 || sellerCivID >= Game.getCivsSize()) {
      return false;
    }
    if (quantity <= 0 || oilPerMonth <= 0 || goldPerMonth <= 0) {
      return false;
    }

    int monthlyOil = getMarketOilCapacity(sellerCivID);
    int activeContracts = getCommittedOilFromContracts(sellerCivID);
    return monthlyOil >= activeContracts + quantity * oilPerMonth;
  }

  public static boolean canBuyOffer(int buyerCivID, int sellerCivID) {
    Offer offer = getOffer(sellerCivID);
    if (offer == null || offer.quantity <= 0) {
      return false;
    }
    if (buyerCivID == sellerCivID || getContract(buyerCivID, sellerCivID) != null) {
      return false;
    }

    float projectedIncome = getNetMonthlyIncome(buyerCivID) - offer.goldPerMonth;
    return (projectedIncome >= 0.0F);
  }

  public static boolean publishOfferLocal(int sellerCivID, int oilPerMonth, int goldPerMonth) {
    return publishOfferLocal(sellerCivID, 1, oilPerMonth, goldPerMonth);
  }

  public static boolean publishOfferLocal(int sellerCivID, int quantity, int oilPerMonth, int goldPerMonth) {
    if (quantity <= 0 || oilPerMonth <= 0 || goldPerMonth <= 0) {
      withdrawOfferLocal(sellerCivID);
      return true;
    }
    if (!canPublishOffer(sellerCivID, quantity, oilPerMonth, goldPerMonth)) {
      return false;
    }

    applyOffer(sellerCivID, quantity, oilPerMonth, goldPerMonth);
    sendHiddenCommand("OFFER;" + sellerCivID + ";" + quantity + ";" + oilPerMonth + ";" + goldPerMonth);
    return true;
  }

  public static boolean withdrawOfferLocal(int sellerCivID) {
    offers.remove(Integer.valueOf(sellerCivID));
    sendHiddenCommand("CLEAR;" + sellerCivID);
    return true;
  }

  public static boolean buyOfferLocal(int buyerCivID, int sellerCivID) {
    if (!canBuyOffer(buyerCivID, sellerCivID)) {
      return false;
    }

    if (!acceptOffer(sellerCivID, buyerCivID)) {
      return false;
    }

    sendHiddenCommand("BUY;" + buyerCivID + ";" + sellerCivID);
    return true;
  }

  public static boolean stopPurchaseLocal(int buyerCivID, int sellerCivID) {
    if (!removeContract(sellerCivID, buyerCivID)) {
      return false;
    }

    sendHiddenCommand("STOP;" + buyerCivID + ";" + sellerCivID);
    return true;
  }

  public static boolean handleHiddenCommand(String command) {
    try {
      if (command == null) {
        return false;
      }
      if (!command.startsWith(HIDDEN_PREFIX)) {
        int hiddenIndex = command.indexOf(HIDDEN_PREFIX);
        if (hiddenIndex <= 0 || command.charAt(hiddenIndex - 1) != ';') {
          return false;
        }
        command = command.substring(hiddenIndex);
      }

      String payload = command.substring(HIDDEN_PREFIX.length());
      String[] data = payload.split(";");
      if (data.length < 2) {
        return true;
      }

      String type = data[0].trim();
      if ("OFFER".equals(type) && data.length >= 5) {
        int sellerCivID = Integer.parseInt(data[1].trim());
        if (sellerCivID != Game.player.iCivID) {
          applyOffer(
              sellerCivID,
              Integer.parseInt(data[2].trim()),
              Integer.parseInt(data[3].trim()),
              Integer.parseInt(data[4].trim()));
        }
        return true;
      }
      if ("CLEAR".equals(type) && data.length >= 2) {
        int sellerCivID = Integer.parseInt(data[1].trim());
        if (sellerCivID != Game.player.iCivID) {
          offers.remove(Integer.valueOf(sellerCivID));
        }
        return true;
      }
      if ("BUY".equals(type) && data.length >= 3) {
        int buyerCivID = Integer.parseInt(data[1].trim());
        int sellerCivID = Integer.parseInt(data[2].trim());
        if (buyerCivID != Game.player.iCivID) {
          acceptOffer(sellerCivID, buyerCivID);
        }
        return true;
      }
      if ("STOP".equals(type) && data.length >= 3) {
        int buyerCivID = Integer.parseInt(data[1].trim());
        int sellerCivID = Integer.parseInt(data[2].trim());
        if (buyerCivID != Game.player.iCivID) {
          removeContract(sellerCivID, buyerCivID);
        }
        return true;
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return true;
    }

    return false;
  }

  private static void applyOffer(int sellerCivID, int quantity, int oilPerMonth, int goldPerMonth) {
    offers.put(Integer.valueOf(sellerCivID), new Offer(sellerCivID, quantity, oilPerMonth, goldPerMonth));
  }

  private static boolean acceptOffer(int sellerCivID, int buyerCivID) {
    Offer offer = getOffer(sellerCivID);
    if (offer == null || offer.quantity <= 0 || getContract(buyerCivID, sellerCivID) != null) {
      return false;
    }

    if (!canPublishOffer(sellerCivID, offer.quantity, offer.oilPerMonth, offer.goldPerMonth)) {
      offers.remove(Integer.valueOf(sellerCivID));
      return false;
    }

    adjustMonthlyIncome(sellerCivID, offer.goldPerMonth);
    adjustMonthlyIncome(buyerCivID, -offer.goldPerMonth);
    contracts.add(new Contract(sellerCivID, buyerCivID, offer.oilPerMonth, offer.goldPerMonth));

    offer.quantity--;
    if (offer.quantity <= 0) {
      offers.remove(Integer.valueOf(sellerCivID));
    }
    return true;
  }

  private static boolean removeContract(int sellerCivID, int buyerCivID) {
    Iterator<Contract> iterator = contracts.iterator();
    while (iterator.hasNext()) {
      Contract contract = iterator.next();
      if (contract.sellerCivID == sellerCivID && contract.buyerCivID == buyerCivID) {
        adjustMonthlyIncome(sellerCivID, -contract.goldPerMonth);
        adjustMonthlyIncome(buyerCivID, contract.goldPerMonth);
        iterator.remove();
        return true;
      }
    }
    return false;
  }

  private static void adjustMonthlyIncome(int civID, int goldDelta) {
    try {
      Civilization civ = Game.getCiv(civID);
      if (civ != null) {
        civ.civBonuses.MonthlyIncome += goldDelta;
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendHiddenCommand(String payload) {
    try {
      if (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null) {
        SteamMultiManager.sendLobbyMessage3(
            SteamMultiManager.lobbyData.lobbyID, HIDDEN_PREFIX + payload);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
